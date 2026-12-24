package lesson05.task4;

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
            Fraction item = new Fraction();
            item.input();
            Fraction other = new Fraction();
            other.input();
            System.out.println("Сумма: " + item.add(other));
            System.out.println("Разность: " + item.subtract(other));
            System.out.println("Произведение: " + item.multiply(other));
            System.out.println("Частное: " + item.divide(other));
        } catch (IllegalArgumentException | ArithmeticException | NoSuchElementException e) {
            System.out.println("Ошибка ввода. " + e.getMessage());
        }
    }
}
