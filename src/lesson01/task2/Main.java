package lesson01.task2;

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
            double a = Double.parseDouble(ask("Первое число").replace(',', '.'));
            double b = Double.parseDouble(ask("Второе число").replace(',', '.'));
            System.out.println("Сумма: " + (a + b));
            System.out.println("Разность: " + (a - b));
            System.out.println("Произведение: " + a * b);
        } catch (IllegalArgumentException | ArithmeticException | NoSuchElementException e) {
            System.out.println("Ошибка ввода. " + e.getMessage());
        }
    }
}
