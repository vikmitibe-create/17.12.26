package lesson05.task1;

import java.math.BigInteger;
import java.util.*;
import static lesson05.task1.Main.*;

public class Person {
    private String fullName;
    private String birthDate;
    private String phone;
    private String city;
    private String country;
    private String address;

    public Person() { this("", ""); }

    public Person(String fullName, String birthDate) {
        this(fullName, birthDate, "", "", "", "");
    }

    public Person(String fullName, String birthDate, String phone, String city, String country, String address) {
        input(fullName, birthDate, phone, city, country, address);
    }

    public String getFullName() { return fullName; }
    public void setFullName(String value) { fullName = value; }

    public String getBirthDate() { return birthDate; }
    public void setBirthDate(String value) { birthDate = value; }

    public String getPhone() { return phone; }
    public void setPhone(String value) { phone = value; }

    public String getCity() { return city; }
    public void setCity(String value) { city = value; }

    public String getCountry() { return country; }
    public void setCountry(String value) { country = value; }

    public String getAddress() { return address; }
    public void setAddress(String value) { address = value; }

    public void input(String fullName, String birthDate, String phone, String city, String country, String address) {
        setFullName(fullName);
        setBirthDate(birthDate);
        setPhone(phone);
        setCity(city);
        setCountry(country);
        setAddress(address);
    }

    public void input() {
        setFullName(ask("ФИО"));
        setBirthDate(ask("Дата рождения"));
        setPhone(ask("Телефон"));
        setCity(ask("Город"));
        setCountry(ask("Страна"));
        setAddress(ask("Домашний адрес"));
    }

    public void print(String heading) {
        System.out.println(heading);
        print();
    }

    public void print() {
        System.out.println("ФИО: " + fullName);
        System.out.println("Дата рождения: " + birthDate);
        System.out.println("Телефон: " + phone);
        System.out.println("Город: " + city);
        System.out.println("Страна: " + country);
        System.out.println("Домашний адрес: " + address);
    }
}
