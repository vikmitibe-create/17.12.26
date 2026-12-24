package lesson01.task4;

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
            int h = number("Час от 0 до 23");
            if (h < 0 || h > 23) throw new IllegalArgumentException("Неверный час");
            if (h < 6) System.out.println("Good Night");
            else if (h < 13) System.out.println("Good Morning");
            else if (h < 17) System.out.println("Good Day");
            else System.out.println("Good Evening");
        } catch (IllegalArgumentException | ArithmeticException | NoSuchElementException e) {
            System.out.println("Ошибка ввода. " + e.getMessage());
        }
    }
}
