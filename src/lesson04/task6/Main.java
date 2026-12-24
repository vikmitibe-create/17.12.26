package lesson04.task6;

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

    static <T extends Comparable<? super T>> void sort(T[] a) {
        for (int i = 1; i < a.length; i++) {
            T value = a[i];
            int j = i;
            while (j > 0 && a[j - 1].compareTo(value) > 0) {
                a[j] = a[j - 1];
                j--;
            }
            a[j] = value;
        }
    }

    public static void main(String[] args) {
        try {
            Integer[] a = Arrays.stream(array()).boxed().toArray(Integer[]::new);
            sort(a);
            System.out.println(Arrays.toString(a));
        } catch (IllegalArgumentException | ArithmeticException | NoSuchElementException e) {
            System.out.println("Ошибка ввода. " + e.getMessage());
        }
    }
}
