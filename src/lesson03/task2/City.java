package lesson03.task2;

import java.math.BigInteger;
import java.util.*;
import static lesson03.task2.Main.*;

public class City {
    private String name;
    private String region;
    private String country;
    private long population;
    private String postalCode;
    private String phoneCode;

    public String getName() { return name; }
    public void setName(String value) {
        name = value;
    }

    public String getRegion() { return region; }
    public void setRegion(String value) {
        region = value;
    }

    public String getCountry() { return country; }
    public void setCountry(String value) {
        country = value;
    }

    public long getPopulation() { return population; }
    public void setPopulation(long value) {
        if (value < 0) throw new IllegalArgumentException("Число жителей не может быть отрицательным");
        population = value;
    }

    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String value) {
        postalCode = value;
    }

    public String getPhoneCode() { return phoneCode; }
    public void setPhoneCode(String value) {
        phoneCode = value;
    }

    public void input() {
        setName(ask("Город"));
        setRegion(ask("Регион"));
        setCountry(ask("Страна"));
        setPopulation(Long.parseLong(ask("Население")));
        setPostalCode(ask("Почтовый индекс"));
        setPhoneCode(ask("Телефонный код"));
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
