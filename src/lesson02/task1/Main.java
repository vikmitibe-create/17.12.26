package lesson02.task1;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1. Точка");
        Point a = new Point();
        Point b = new Point(3, 4);
        Point c = new Point(0, 0);
        System.out.println("Расстояние от " + a + " до " + b + " = " + a.distanceTo(b));
        System.out.println("Первая и третья точки равны? " + a.equals(c));
        System.out.println("Создано точек — " + Point.getCount());
    }
}
