package lesson05.task2;

import java.math.BigInteger;
import java.util.*;
import static lesson05.task2.Main.*;

public class City {
    private String name;
    private String region;
    private String country;
    private long population;
    private String postalCode;
    private String phoneCode;

    public City() { this("", ""); }

    public City(String name, String region) {
        this(name, region, "", 0, "", "");
    }

    public City(String name, String region, String country, long population, String postalCode, String phoneCode) {
        input(name, region, country, population, postalCode, phoneCode);
    }

    public String getName() { return name; }
    public void setName(String value) { name = value; }

    public String getRegion() { return region; }
    public void setRegion(String value) { region = value; }

    public String getCountry() { return country; }
    public void setCountry(String value) { country = value; }

    public long getPopulation() { return population; }
    public void setPopulation(long value) {
        if (value < 0) throw new IllegalArgumentException("Недопустимое значение поля «Население»");
        population = value;
    }

    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String value) { postalCode = value; }

    public String getPhoneCode() { return phoneCode; }
    public void setPhoneCode(String value) { phoneCode = value; }

    public void input(String name, String region, String country, long population, String postalCode, String phoneCode) {
        setName(name);
        setRegion(region);
        setCountry(country);
        setPopulation(population);
        setPostalCode(postalCode);
        setPhoneCode(phoneCode);
    }

    public void input() {
        setName(ask("Город"));
        setRegion(ask("Регион"));
        setCountry(ask("Страна"));
        setPopulation(Long.parseLong(ask("Население")));
        setPostalCode(ask("Почтовый индекс"));
        setPhoneCode(ask("Телефонный код"));
    }

    public void print(String heading) {
        System.out.println(heading);
        print();
    }

    public void print() {
        System.out.println("Город: " + name);
        System.out.println("Регион: " + region);
        System.out.println("Страна: " + country);
        System.out.println("Население: " + population);
        System.out.println("Почтовый индекс: " + postalCode);
        System.out.println("Телефонный код: " + phoneCode);
    }
}
