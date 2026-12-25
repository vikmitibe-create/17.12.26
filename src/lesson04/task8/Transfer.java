package lesson04.task8;

import java.io.*;
import java.net.*;
import java.nio.file.*;
import java.util.UUID;
import java.awt.image.BufferedImage;
import javax.imageio.*;
import javax.imageio.stream.ImageInputStream;

public class Transfer {
    static final int PORT = 5050;
    static final InetAddress HOST = InetAddress.getLoopbackAddress();
    static final Path DIR = Path.of("images");
    static final int LIMIT = 10 * 1024 * 1024;

    // Проверяем формат по содержимому до декодирования большой картинки.
    static BufferedImage decode(byte[] data) throws IOException {
        try (ImageInputStream stream = ImageIO.createImageInputStream(new ByteArrayInputStream(data))) {
            var readers = ImageIO.getImageReaders(stream);
            if (!readers.hasNext()) throw new IOException("Файл не является изображением");
            ImageReader reader = readers.next();
            try {
                reader.setInput(stream);
                if ((long) reader.getWidth(0) * reader.getHeight(0) > 16000000)
                    throw new IOException("Допустимо до 16 миллионов пикселей");
                return reader.read(0);
            } finally {
                reader.dispose();
            }
        }
    }

    static byte[] load(Path path) throws IOException {
        try (InputStream input = Files.newInputStream(path)) {
            byte[] data = input.readNBytes(LIMIT + 1);
            if (data.length > LIMIT) throw new IOException("Допустимо до 10 МиБ");
            return data;
        }
    }

    static String send(String name, byte[] data) throws IOException {
        try (Socket socket = new Socket(HOST, PORT)) {
            socket.setSoTimeout(30000);
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            out.writeUTF(name);
            out.writeLong(data.length);
            out.write(data);
            out.flush();
            return new DataInputStream(socket.getInputStream()).readUTF();
        }
    }

    static String receive(DataInputStream in) throws IOException {
        String name = in.readUTF();
        long size = in.readLong();
        if (size <= 0 || size > LIMIT) throw new IOException("Недопустимый размер");
        byte[] data = new byte[(int) size];
        in.readFully(data);
        decode(data);

        // Исходное имя не используется как путь. Сохраняем исходные байты.
        String format;
        try (ImageInputStream stream = ImageIO.createImageInputStream(new ByteArrayInputStream(data))) {
            ImageReader reader = ImageIO.getImageReaders(stream).next();
            format = reader.getFormatName().toLowerCase(java.util.Locale.ROOT);
            reader.dispose();
        }
        Files.createDirectories(DIR);
        Path file = DIR.resolve(System.currentTimeMillis() + "-" + UUID.randomUUID() + "." + format);
        Files.write(file, data, StandardOpenOption.CREATE_NEW);
        System.out.println(name + " -> " + file);
        return file.getFileName().toString();
    }

    static void handle(Socket client, Runnable refresh) {
        try (client) {
            client.setSoTimeout(15000);
            DataOutputStream out = new DataOutputStream(client.getOutputStream());
            String result;
            try {
                result = "Сохранено — " + receive(new DataInputStream(client.getInputStream()));
                refresh.run();
            } catch (IOException | RuntimeException e) {
                result = "Ошибка приёма — " + e.getMessage();
            }
            out.writeUTF(result);
            out.flush();
        } catch (IOException e) {
            System.err.println("Соединение закрыто — " + e.getMessage());
        }
    }

    static void listen(ServerSocket server, Runnable refresh) throws IOException {
        while (!server.isClosed()) {
            Socket client = server.accept();
            new Thread(() -> handle(client, refresh), "client-" + client.getPort()).start();
        }
    }
}
