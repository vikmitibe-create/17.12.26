package lesson01.task12;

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

    static BigInteger factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("Факториал отрицательного числа не определён");
        BigInteger result = BigInteger.ONE;
        for (long i = 2; i <= n; i++) result = result.multiply(BigInteger.valueOf(i));
        return result;
    }

    static BigInteger[] factorials(int[] a) {
        BigInteger[] result = new BigInteger[a.length];
        for (int i = 0; i < a.length; i++) result[i] = factorial(a[i]);
        return result;
    }

    public static void main(String[] args) {
        try {
            System.out.println(Arrays.toString(factorials(array())));
        } catch (IllegalArgumentException | ArithmeticException | NoSuchElementException e) {
            System.out.println("Ошибка ввода. " + e.getMessage());
        }
    }
}
