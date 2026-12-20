public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1. Точка");
        Point a = new Point();
        Point b = new Point(3, 4);
        Point c = new Point(0, 0);
        System.out.println("Расстояние от " + a + " до " + b + " = " + a.distanceTo(b));
        System.out.println("Первая и третья точки равны? " + a.equals(c));
        System.out.println("Создано точек — " + Point.getCount());

        System.out.println("\nЗадача 2. Банковский счёт");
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
