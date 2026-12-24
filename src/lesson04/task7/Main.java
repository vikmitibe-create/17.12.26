package lesson04.task7;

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

    static <T extends Comparable<? super T>> int binarySearch(T[] a, T key) {
        int left = 0, right = a.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int cmp = a[mid].compareTo(key);
            if (cmp == 0) return mid;
            if (cmp < 0) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        try {
            Integer[] a = Arrays.stream(array()).boxed().toArray(Integer[]::new);
            sort(a);
            System.out.println(Arrays.toString(a));
            int index = binarySearch(a, number("Искомое число"));
            System.out.println(index < 0 ? "Не найдено" : "Индекс в отсортированном массиве: " + index);
        } catch (IllegalArgumentException | ArithmeticException | NoSuchElementException e) {
            System.out.println("Ошибка ввода. " + e.getMessage());
        }
    }
}
