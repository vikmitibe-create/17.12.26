package lesson01.task9;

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

    public static void main(String[] args) {
        try {
            int[] a = array();
            long sum = 0;
            for (int x : a) sum += x;
            System.out.println(Arrays.toString(a));
            System.out.println("Сумма: " + sum + ", среднее: " + (double) sum / a.length);
        } catch (IllegalArgumentException | ArithmeticException | NoSuchElementException e) {
            System.out.println("Ошибка ввода. " + e.getMessage());
        }
    }
}
