import java.math.BigInteger;
import java.util.*;

public class HW {
    static final Scanner in = new Scanner(System.in);

    static String ask(String prompt) {
        System.out.println(prompt);
        return in.nextLine().trim();
    }

    static int number(String prompt) {
        return Integer.parseInt(ask(prompt));
    }

    public static void main(String[] args) {
        while (true) {
            try {
                int task = number("1 — Человек, 2 — Город, 3 — Страна, 4 — Дробь, 5 — Книга, 6 — Автомобиль, 0 — Выход");
                switch (task) {
                    case 0 -> { return; }
                    case 1 -> {
                        Person item = new Person();
                        item.input();
                        item.print("Человек");
                    }
                    case 2 -> {
                        City item = new City();
                        item.input();
                        item.print("Город");
                    }
                    case 3 -> {
                        Country item = new Country();
                        item.input();
                        item.print("Страна");
                    }
                    case 4 -> {
                        Fraction item = new Fraction();
                        item.input();
                        Fraction other = new Fraction();
                        other.input();
                        System.out.println("Сумма: " + item.add(other));
                        System.out.println("Разность: " + item.subtract(other));
                        System.out.println("Произведение: " + item.multiply(other));
                        System.out.println("Частное: " + item.divide(other));
                    }
                    case 5 -> {
                        Book item = new Book();
                        item.input();
                        item.print("Книга");
                    }
                    case 6 -> {
                        Car item = new Car();
                        item.input();
                        item.print("Автомобиль");
                    }
                    default -> System.out.println("Выберите номер от 0 до 6");
                }
            } catch (NumberFormatException e) {
                System.out.println("Неверный формат числа");
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.out.println(e.getMessage());
            } catch (NoSuchElementException e) {
                return;
            }
        }
    }

    // Задание 1. Человек
    public static class Person {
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

    // Задание 2. Город
    public static class City {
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

    // Задание 3. Страна
    public static class Country {
        private String name;
        private String continent;
        private long population;
        private String phoneCode;
        private String capital;
        private String cities;

        public Country() { this("", ""); }

        public Country(String name, String continent) {
            this(name, continent, 0, "", "", "");
        }

        public Country(String name, String continent, long population, String phoneCode, String capital, String cities) {
            input(name, continent, population, phoneCode, capital, cities);
        }

        public String getName() { return name; }
        public void setName(String value) { name = value; }

        public String getContinent() { return continent; }
        public void setContinent(String value) { continent = value; }

        public long getPopulation() { return population; }
        public void setPopulation(long value) {
            if (value < 0) throw new IllegalArgumentException("Недопустимое значение поля «Население»");
            population = value;
        }

        public String getPhoneCode() { return phoneCode; }
        public void setPhoneCode(String value) { phoneCode = value; }

        public String getCapital() { return capital; }
        public void setCapital(String value) { capital = value; }

        public String getCities() { return cities; }
        public void setCities(String value) { cities = value; }

        public void input(String name, String continent, long population, String phoneCode, String capital, String cities) {
            setName(name);
            setContinent(continent);
            setPopulation(population);
            setPhoneCode(phoneCode);
            setCapital(capital);
            setCities(cities);
        }

        public void input() {
            setName(ask("Страна"));
            setContinent(ask("Континент"));
            setPopulation(Long.parseLong(ask("Население")));
            setPhoneCode(ask("Телефонный код"));
            setCapital(ask("Столица"));
            setCities(ask("Города через запятую"));
        }

        public void print(String heading) {
            System.out.println(heading);
            print();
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

    // Задание 4. Дробь
    public static class Fraction {
        private BigInteger numerator = BigInteger.ZERO;
        private BigInteger denominator = BigInteger.ONE;

        public Fraction() {}

        public Fraction(long n) { this(n, 1); }

        public Fraction(long n, long d) {
            this(BigInteger.valueOf(n), BigInteger.valueOf(d));
        }

        public Fraction(BigInteger n, BigInteger d) {
            setDenominator(d);
            BigInteger gcd = n.gcd(d);
            numerator = n.divide(gcd);
            denominator = d.divide(gcd);
            if (denominator.signum() < 0) {
                numerator = numerator.negate();
                denominator = denominator.negate();
            }
        }

        public BigInteger getNumerator() { return numerator; }
        public BigInteger getDenominator() { return denominator; }
        public void setNumerator(BigInteger n) { numerator = n; }
        public void setDenominator(BigInteger d) {
            if (d.signum() == 0) throw new IllegalArgumentException("Нулевой знаменатель");
            denominator = d;
        }

        public void input() {
            input(new BigInteger(ask("Числитель")), new BigInteger(ask("Знаменатель")));
        }

        public void input(BigInteger n, BigInteger d) {
            Fraction reduced = new Fraction(n, d);
            numerator = reduced.numerator;
            denominator = reduced.denominator;
        }

        public void print() { System.out.println(this); }

        @Override
        public String toString() { return numerator + "/" + denominator; }

        public Fraction add(Fraction b) {
            BigInteger n = numerator.multiply(b.denominator).add(b.numerator.multiply(denominator));
            return new Fraction(n, denominator.multiply(b.denominator));
        }

        public Fraction subtract(Fraction b) {
            BigInteger n = numerator.multiply(b.denominator).subtract(b.numerator.multiply(denominator));
            return new Fraction(n, denominator.multiply(b.denominator));
        }

        public Fraction multiply(Fraction b) {
            return new Fraction(numerator.multiply(b.numerator), denominator.multiply(b.denominator));
        }

        public Fraction divide(Fraction b) {
            if (b.numerator.signum() == 0) throw new ArithmeticException("Деление на ноль");
            return new Fraction(numerator.multiply(b.denominator), denominator.multiply(b.numerator));
        }

        public Fraction add(long n) { return add(new Fraction(n)); }
        public Fraction subtract(long n) { return subtract(new Fraction(n)); }
        public Fraction multiply(long n) { return multiply(new Fraction(n)); }
        public Fraction divide(long n) { return divide(new Fraction(n)); }
    }

    // Задание 5. Книга
    public static class Book {
        private String title;
        private String author;
        private int year;
        private String publisher;
        private String genre;
        private int pages;

        public Book() { this("", ""); }

        public Book(String title, String author) {
            this(title, author, 1, "", "", 1);
        }

        public Book(String title, String author, int year, String publisher, String genre, int pages) {
            input(title, author, year, publisher, genre, pages);
        }

        public String getTitle() { return title; }
        public void setTitle(String value) { title = value; }

        public String getAuthor() { return author; }
        public void setAuthor(String value) { author = value; }

        public int getYear() { return year; }
        public void setYear(int value) {
            if (value <= 0) throw new IllegalArgumentException("Недопустимое значение поля «Год выпуска»");
            year = value;
        }

        public String getPublisher() { return publisher; }
        public void setPublisher(String value) { publisher = value; }

        public String getGenre() { return genre; }
        public void setGenre(String value) { genre = value; }

        public int getPages() { return pages; }
        public void setPages(int value) {
            if (value <= 0) throw new IllegalArgumentException("Недопустимое значение поля «Количество страниц»");
            pages = value;
        }

        public void input(String title, String author, int year, String publisher, String genre, int pages) {
            setTitle(title);
            setAuthor(author);
            setYear(year);
            setPublisher(publisher);
            setGenre(genre);
            setPages(pages);
        }

        public void input() {
            setTitle(ask("Название"));
            setAuthor(ask("ФИО автора"));
            setYear(number("Год выпуска"));
            setPublisher(ask("Издательство"));
            setGenre(ask("Жанр"));
            setPages(number("Количество страниц"));
        }

        public void print(String heading) {
            System.out.println(heading);
            print();
        }

        public void print() {
            System.out.println("Название: " + title);
            System.out.println("ФИО автора: " + author);
            System.out.println("Год выпуска: " + year);
            System.out.println("Издательство: " + publisher);
            System.out.println("Жанр: " + genre);
            System.out.println("Количество страниц: " + pages);
        }
    }

    // Задание 6. Автомобиль
    public static class Car {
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
}
