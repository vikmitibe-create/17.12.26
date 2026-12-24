package lesson01.task10;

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

    static int[] array() {
        return Arrays.stream(ask("Целые числа через пробел").split("\\s+"))
                .mapToInt(Integer::parseInt).toArray();
    }

    public static void main(String[] args) {
        try {
            int[] a = array();
            int key = number("Искомое число"), count = 0;
            for (int x : a) if (x == key) count++;
            System.out.println("Количество: " + count);
        } catch (IllegalArgumentException | ArithmeticException | NoSuchElementException e) {
            System.out.println("Ошибка ввода. " + e.getMessage());
        }
    }
}
