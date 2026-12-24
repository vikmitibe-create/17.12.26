package lesson01.task3;

import java.math.BigInteger;
import java.util.*;

public class Main {
    static final Scanner in = new Scanner(System.in);

    static String ask(String prompt) {
        System.out.println(prompt);
        return in.nextLine().trim();
    }

    public static void main(String[] args) {
        try {
            String s = ask("Четырёхзначное число");
            if (!s.matches("[1-9][0-9]{3}")) throw new IllegalArgumentException("Нужно четыре цифры");
            System.out.println(new StringBuilder(s).reverse());
        } catch (IllegalArgumentException | ArithmeticException | NoSuchElementException e) {
            System.out.println("Ошибка ввода. " + e.getMessage());
        }
    }
}
