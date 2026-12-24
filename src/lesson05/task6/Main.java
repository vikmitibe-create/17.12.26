package lesson05.task6;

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
            Car item = new Car();
            item.input();
            item.print("Автомобиль");
        } catch (IllegalArgumentException | ArithmeticException | NoSuchElementException e) {
            System.out.println("Ошибка ввода. " + e.getMessage());
        }
    }
}
