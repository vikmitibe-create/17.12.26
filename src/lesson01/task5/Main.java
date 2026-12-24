package lesson01.task5;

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
            String s = ask("Шестизначное число");
            if (!s.matches("[1-9][0-9]{5}")) throw new IllegalArgumentException("Нужно шестизначное число");
            int left = 0, right = 0;
            for (int i = 0; i < 3; i++) {
                left += s.charAt(i) - '0';
                right += s.charAt(i + 3) - '0';
            }
            System.out.println(left == right ? "Счастливое" : "Несчастливое");
        } catch (IllegalArgumentException | ArithmeticException | NoSuchElementException e) {
            System.out.println("Ошибка ввода. " + e.getMessage());
        }
    }
}
