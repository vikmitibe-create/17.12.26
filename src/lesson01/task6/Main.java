package lesson01.task6;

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

    public static void main(String[] args) {
        try {
            int n = number("Число от 1 до 100");
            if (n < 1 || n > 100) throw new IllegalArgumentException("Число вне диапазона");
            if (n % 15 == 0) System.out.println("Fizz Buzz");
            else if (n % 3 == 0) System.out.println("Fizz");
            else if (n % 5 == 0) System.out.println("Buzz");
            else System.out.println(n);
        } catch (IllegalArgumentException | ArithmeticException | NoSuchElementException e) {
            System.out.println("Ошибка ввода. " + e.getMessage());
        }
    }
}
