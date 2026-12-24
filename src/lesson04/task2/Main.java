package lesson04.task2;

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

    static <T extends Comparable<? super T>> T minOfFive(T a, T b, T c, T d, T e) {
        T best = a;
        for (T x : List.of(b, c, d, e)) if (x.compareTo(best) < 0) best = x;
        return best;
    }

    public static void main(String[] args) {
        try {
            Integer[] a = Arrays.stream(array()).boxed().toArray(Integer[]::new);
            if (a.length != 5) throw new IllegalArgumentException("Нужно пять чисел");
            System.out.println(minOfFive(a[0], a[1], a[2], a[3], a[4]));
        } catch (IllegalArgumentException | ArithmeticException | NoSuchElementException e) {
            System.out.println("Ошибка ввода. " + e.getMessage());
        }
    }
}
