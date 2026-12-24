package lesson02.task2;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 2. Банковский счёт");
        BankAccount first = new BankAccount("001", "Евгений", 1000);
        BankAccount second = new BankAccount("002", "Дмитрий", 500);

        try {
            first.deposit(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка пополнения. " + e.getMessage());
        }

        try {
            first.withdraw(1500);
        } catch (InsufficientFundsException e) {
            System.out.println("Ошибка снятия. " + e.getMessage());
        }

        System.out.println("До перевода — " + first + ", " + second);
        try {
            first.transfer(second, 2000);
        } catch (InsufficientFundsException e) {
            System.out.println("Ошибка перевода. " + e.getMessage());
        }
        System.out.println("После отказа — " + first + ", " + second);

        try {
            first.transfer(second, 300);
            System.out.println("После перевода 300 руб. — " + first + ", " + second);
        } catch (InsufficientFundsException e) {
            System.out.println("Ошибка перевода. " + e.getMessage());
        }
    }
}
