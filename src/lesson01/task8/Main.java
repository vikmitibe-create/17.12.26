package lesson01.task8;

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

    static boolean prime(long n) {
        if (n < 2) return false;
        for (long i = 2; i <= n / i; i++) if (n % i == 0) return false;
        return true;
    }

    public static void main(String[] args) {
        try {
            int a = number("Первая граница"), b = number("Вторая граница");
            for (long i = Math.max(2, Math.min(a, b)); i <= Math.max(a, b); i++) {
                if (prime(i)) System.out.print(i + " ");
            }
            System.out.println();
        } catch (IllegalArgumentException | ArithmeticException | NoSuchElementException e) {
            System.out.println("Ошибка ввода. " + e.getMessage());
        }
    }
}
