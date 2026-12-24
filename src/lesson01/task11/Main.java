package lesson01.task11;

import java.math.BigInteger;
import java.util.*;

public class Main {
    static final Scanner in = new Scanner(System.in);

    static String ask(String prompt) {
        System.out.println(prompt);
        return in.nextLine().trim();
    }

    static int number(String prompt) {
        return Integer.parseInt(ask(prompt));
    }

    static long rangeSum(int a, int b) {
        long count = Math.abs((long) b - a) + 1;
        return ((long) a + b) * count / 2;
    }

    public static void main(String[] args) {
        try {
            System.out.println(rangeSum(number("Первая граница"), number("Вторая граница")));
        } catch (IllegalArgumentException | ArithmeticException | NoSuchElementException e) {
            System.out.println("Ошибка ввода. " + e.getMessage());
        }
    }
}
