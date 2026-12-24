package lesson04.task3;

import java.math.BigInteger;
import java.util.*;

public class Main {
    static final Scanner in = new Scanner(System.in);

    static String ask(String prompt) {
        System.out.println(prompt);
        return in.nextLine().trim();
    }

    static int[] array() {
        return Arrays.stream(ask("Целые числа через пробел").split("\\s+"))
                .mapToInt(Integer::parseInt).toArray();
    }

    static <T extends Number> double average(T[] a) {
        if (a.length == 0) throw new IllegalArgumentException("Пустой массив");
        double sum = 0;
        for (T x : a) sum += x.doubleValue();
        return sum / a.length;
    }

    public static void main(String[] args) {
        try {
            Integer[] a = Arrays.stream(array()).boxed().toArray(Integer[]::new);
            System.out.println(average(a));
        } catch (IllegalArgumentException | ArithmeticException | NoSuchElementException e) {
            System.out.println("Ошибка ввода. " + e.getMessage());
        }
    }
}
