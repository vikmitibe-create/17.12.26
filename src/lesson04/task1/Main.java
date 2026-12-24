package lesson04.task1;

import java.math.BigInteger;
import java.util.*;

public class Main {
    static final Scanner in = new Scanner(System.in);

    static String ask(String prompt) {
        System.out.println(prompt);
        return in.nextLine().trim();
    }

    static int[] array() {
        return Arrays.stream(ask("Целые числа через пробел").split("\\s+"))
                .mapToInt(Integer::parseInt).toArray();
    }

    static <T extends Comparable<? super T>> T maxOfThree(T a, T b, T c) {
        T best = a.compareTo(b) >= 0 ? a : b;
        return best.compareTo(c) >= 0 ? best : c;
    }

    public static void main(String[] args) {
        try {
            Integer[] a = Arrays.stream(array()).boxed().toArray(Integer[]::new);
            if (a.length != 3) throw new IllegalArgumentException("Нужно три числа");
            System.out.println(maxOfThree(a[0], a[1], a[2]));
        } catch (IllegalArgumentException | ArithmeticException | NoSuchElementException e) {
            System.out.println("Ошибка ввода. " + e.getMessage());
        }
    }
}
