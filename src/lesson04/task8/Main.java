package lesson04.task8;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.*;
import java.net.*;
import java.nio.file.*;
import java.util.concurrent.Callable;
import java.util.function.Consumer;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            if (args.length == 0 || args[0].equals("server")) server();
            if (args.length == 0 || args[0].equals("client")) client();
        });
    }

    static JFrame window(String title, int x) {
        JFrame frame = new JFrame(title);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setBounds(x, 90, 490, 430);
        JPanel panel = new JPanel(new BorderLayout(10, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        frame.setContentPane(panel);
        return frame;
    }

    // Долгая операция выполняется в фоне, обновление окна — в потоке Swing.
    static <T> void background(Callable<T> work, Consumer<T> success, JLabel status) {
        new Thread(() -> {
            try {
                T result = work.call();
                SwingUtilities.invokeLater(() -> success.accept(result));
            } catch (Exception e) {
                SwingUtilities.invokeLater(() -> status.setText("Ошибка — " + e.getMessage()));
            }
        }).start();
    }

    static ImageIcon preview(byte[] bytes) throws IOException {
        var image = Transfer.decode(bytes);
        double k = Math.min(1, Math.min(425.0 / image.getWidth(), 265.0 / image.getHeight()));
        return new ImageIcon(image.getScaledInstance(Math.max(1, (int)(image.getWidth() * k)),
                Math.max(1, (int)(image.getHeight() * k)), Image.SCALE_SMOOTH));
    }

    static void client() {
        JFrame frame = window("Клиент • Отправка изображений", 540);
        JLabel status = new JLabel("Выберите изображение");
        JLabel picture = new JLabel("Предпросмотр", SwingConstants.CENTER);
        JButton choose = new JButton("Выбрать файл");
        JButton send = new JButton("Отправить");
        send.setEnabled(false);
        JPanel buttons = new JPanel();
        buttons.add(choose);
        buttons.add(send);
        frame.add(buttons, BorderLayout.NORTH);
        frame.add(picture);
        frame.add(status, BorderLayout.SOUTH);
        JFileChooser dialog = new JFileChooser();
        dialog.setFileFilter(new FileNameExtensionFilter("Изображения", "jpg", "jpeg", "png", "gif", "bmp"));
        choose.addActionListener(event -> {
            if (dialog.showOpenDialog(frame) != JFileChooser.APPROVE_OPTION) return;
            File file = dialog.getSelectedFile();
            send.setEnabled(false);
            picture.setIcon(null);
            picture.setText("");
            status.setText("Загрузка…");
            for (var listener : send.getActionListeners()) send.removeActionListener(listener);
            background(() -> {
                byte[] data = Transfer.load(file.toPath());
                ImageIcon icon = preview(data);
                return new Selection(data, icon);
            }, selection -> {
                if (!file.equals(dialog.getSelectedFile())) return;
                picture.setIcon(selection.icon());
                status.setText(file.getName() + " • " + selection.data().length + " байт");
                send.setEnabled(true);
                send.addActionListener(e -> {
                    status.setText("Отправка…");
                    background(() -> Transfer.send(file.getName(), selection.data()), status::setText, status);
                });
            }, status);
        });
        frame.setVisible(true);
    }

    static void server() {
        JFrame frame = window("Сервер • Папка images", 30);
        JLabel status = new JLabel("Запуск…");
        JList<String> files = new JList<>();
        files.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JButton update = new JButton("Обновить список");
        frame.add(update, BorderLayout.NORTH);
        frame.add(new JScrollPane(files));
        frame.add(status, BorderLayout.SOUTH);
        // Обновления идут по очереди, чтобы старый список не затёр новый.
        var updates = java.util.concurrent.Executors.newSingleThreadExecutor();
        Runnable refresh = () -> updates.execute(() -> {
            try {
                Files.createDirectories(Transfer.DIR);
                try (var paths = Files.list(Transfer.DIR)) {
                    String[] names = paths.filter(Files::isRegularFile).map(p -> p.getFileName().toString())
                            .sorted().toArray(String[]::new);
                    SwingUtilities.invokeLater(() -> files.setListData(names));
                }
            } catch (IOException ex) {
                SwingUtilities.invokeLater(() -> status.setText(ex.getMessage()));
            }
        });
        update.addActionListener(e -> refresh.run());
        files.addListSelectionListener(e -> {
            String name = files.getSelectedValue();
            if (e.getValueIsAdjusting() || name == null) return;
            files.clearSelection();
            background(() -> new ImageIcon(Transfer.decode(Transfer.load(Transfer.DIR.resolve(name)))), icon -> {
                JFrame view = new JFrame(name);
                view.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                view.add(new JScrollPane(new JLabel(icon)));
                view.setSize(760, 540);
                view.setLocationRelativeTo(frame);
                view.setVisible(true);
            }, status);
        });
        frame.setVisible(true);
        refresh.run();
        new Thread(() -> {
            try (ServerSocket server = new ServerSocket(Transfer.PORT, 20, Transfer.HOST)) {
                SwingUtilities.invokeLater(() -> status.setText("TCP • локальный порт " + Transfer.PORT));
                Transfer.listen(server, refresh);
            } catch (IOException e) {
                SwingUtilities.invokeLater(() -> status.setText("Ошибка сервера — " + e.getMessage()));
            }
        }, "server").start();
    }
}
