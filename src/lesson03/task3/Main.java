package lesson03.task3;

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
            Country country = new Country();
            country.input();
            country.print();
        } catch (IllegalArgumentException | ArithmeticException | NoSuchElementException e) {
            System.out.println("Ошибка ввода. " + e.getMessage());
        }
    }
}
