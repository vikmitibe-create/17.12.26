package lesson02.task2;

import java.util.Objects;

public class BankAccount {
    private final String number;
    private final String owner;
    private double balance;

    public BankAccount(String number, String owner, double balance) {
        if (!Double.isFinite(balance) || balance < 0) {
            throw new IllegalArgumentException("Некорректный начальный баланс");
        }
        this.number = number;
        this.owner = owner;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    private static void checkAmount(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительным числом");
        }
    }

    public void deposit(double amount) {
        checkAmount(amount);
        balance += amount;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        checkAmount(amount);
        if (amount > balance) {
            throw new InsufficientFundsException(
                "На счёте " + number + " доступно " + balance + " руб., требуется " + amount + " руб.");
        }
        balance -= amount;
    }

    public void transfer(BankAccount to, double amount) throws InsufficientFundsException {
        Objects.requireNonNull(to, "Укажите счёт получателя");
        // Если списание вызовет исключение, зачисление не выполнится.
        withdraw(amount);
        to.deposit(amount);
    }

    @Override
    public String toString() {
        return owner + " (счёт " + number + ") — " + balance + " руб.";
    }
}
