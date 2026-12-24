package lesson03.task4;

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
            Fraction a = new Fraction(), b = new Fraction();
            a.input();
            b.input();
            a.print();
            b.print();
            System.out.println("Сумма: " + a.add(b));
            System.out.println("Разность: " + a.subtract(b));
            System.out.println("Произведение: " + a.multiply(b));
            System.out.println("Частное: " + a.divide(b));
        } catch (IllegalArgumentException | ArithmeticException | NoSuchElementException e) {
            System.out.println("Ошибка ввода. " + e.getMessage());
        }
    }
}
