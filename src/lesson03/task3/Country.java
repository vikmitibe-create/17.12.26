package lesson03.task3;

import java.math.BigInteger;
import java.util.*;
import static lesson03.task3.Main.*;

public class Country {
    private String name;
    private String continent;
    private long population;
    private String phoneCode;
    private String capital;
    private String cities;

    public String getName() { return name; }
    public void setName(String value) {
        name = value;
    }

    public String getContinent() { return continent; }
    public void setContinent(String value) {
        continent = value;
    }

    public long getPopulation() { return population; }
    public void setPopulation(long value) {
        if (value < 0) throw new IllegalArgumentException("Число жителей не может быть отрицательным");
        population = value;
    }

    public String getPhoneCode() { return phoneCode; }
    public void setPhoneCode(String value) {
        phoneCode = value;
    }

    public String getCapital() { return capital; }
    public void setCapital(String value) {
        capital = value;
    }

    public String getCities() { return cities; }
    public void setCities(String value) {
        cities = value;
    }

    public void input() {
        setName(ask("Страна"));
        setContinent(ask("Континент"));
        setPopulation(Long.parseLong(ask("Население")));
        setPhoneCode(ask("Телефонный код"));
        setCapital(ask("Столица"));
        setCities(ask("Города через запятую"));
    }

    public void print() {
        System.out.println("Страна: " + name);
        System.out.println("Континент: " + continent);
        System.out.println("Население: " + population);
        System.out.println("Телефонный код: " + phoneCode);
        System.out.println("Столица: " + capital);
        System.out.println("Города через запятую: " + cities);
    }
}
