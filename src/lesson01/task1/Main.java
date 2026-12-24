package lesson01.task1;

import java.math.BigInteger;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Fall seven times\nand\nstand up eight");
        } catch (IllegalArgumentException | ArithmeticException | NoSuchElementException e) {
            System.out.println("Ошибка ввода. " + e.getMessage());
        }
    }
}
