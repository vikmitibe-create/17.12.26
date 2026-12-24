package lesson05.task6;

import java.math.BigInteger;
import java.util.*;
import static lesson05.task6.Main.*;

public class Car {
    private String name;
    private String manufacturer;
    private int year;
    private double engineVolume;

    public Car() { this("", ""); }

    public Car(String name, String manufacturer) {
        this(name, manufacturer, 1, 1);
    }

    public Car(String name, String manufacturer, int year, double engineVolume) {
        input(name, manufacturer, year, engineVolume);
    }

    public String getName() { return name; }
    public void setName(String value) { name = value; }

    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String value) { manufacturer = value; }

    public int getYear() { return year; }
    public void setYear(int value) {
        if (value <= 0) throw new IllegalArgumentException("Недопустимое значение поля «Год выпуска»");
        year = value;
    }

    public double getEngineVolume() { return engineVolume; }
    public void setEngineVolume(double value) {
        if (!Double.isFinite(value) || value <= 0) throw new IllegalArgumentException("Недопустимое значение поля «Объём двигателя, л»");
        engineVolume = value;
    }

    public void input(String name, String manufacturer, int year, double engineVolume) {
        setName(name);
        setManufacturer(manufacturer);
        setYear(year);
        setEngineVolume(engineVolume);
    }

    public void input() {
        setName(ask("Название автомобиля"));
        setManufacturer(ask("Производитель"));
        setYear(number("Год выпуска"));
        setEngineVolume(Double.parseDouble(ask("Объём двигателя, л").replace(',', '.')));
    }

    public void print(String heading) {
        System.out.println(heading);
        print();
    }

    public void print() {
        System.out.println("Название автомобиля: " + name);
        System.out.println("Производитель: " + manufacturer);
        System.out.println("Год выпуска: " + year);
        System.out.println("Объём двигателя, л: " + engineVolume);
    }
}
