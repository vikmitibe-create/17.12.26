import java.math.BigInteger;
import java.util.*;

// Запуск из IntelliJ IDEA — конфигурация Practice.
// Из папки src: java 20.12.26.java
class Practice {
    static final Scanner in = new Scanner(System.in);

    static String ask(String prompt) {
        System.out.println(prompt);
        return in.nextLine().trim();
    }

    static int number(String prompt) {
        return Integer.parseInt(ask(prompt));
    }

    static int[] array() {
        return Arrays.stream(ask("Целые числа через пробел").split("\\s+"))
                .mapToInt(Integer::parseInt).toArray();
    }

    public static void main(String[] args) {
        while (true) {
            try {
                int module = number("1 — основы, 2 — ООП (часть 1), 3 — ООП (часть 3), 0 — выход");
                if (module == 0) return;
                switch (module) {
                    case 1 -> basics(number("Номер задания 1–12"));
                    case 2 -> objects(number("Номер задания 1–4"));
                    case 3 -> generics(number("Номер задания 1–7"));
                    default -> System.out.println("Нет такого модуля");
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: проверьте формат числа");
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.out.println("Ошибка: " + e.getMessage());
            } catch (NoSuchElementException e) {
                return;
            }
        }
    }

    // Модуль 1
    static void basics(int task) {
        switch (task) {
            case 1 -> System.out.println("Fall seven times\nand\nstand up eight");
            case 2 -> {
                double a = Double.parseDouble(ask("Первое число").replace(',', '.'));
                double b = Double.parseDouble(ask("Второе число").replace(',', '.'));
                System.out.println("Сумма: " + (a + b));
                System.out.println("Разность: " + (a - b));
                System.out.println("Произведение: " + a * b);
            }
            case 3 -> {
                String s = ask("Четырёхзначное число");
                if (!s.matches("[1-9][0-9]{3}")) throw new IllegalArgumentException("Нужно четыре цифры");
                System.out.println(new StringBuilder(s).reverse());
            }
            case 4 -> {
                int h = number("Час от 0 до 23");
                if (h < 0 || h > 23) throw new IllegalArgumentException("Неверный час");
                if (h < 6) System.out.println("Good Night");
                else if (h < 13) System.out.println("Good Morning");
                else if (h < 17) System.out.println("Good Day");
                else System.out.println("Good Evening");
            }
            case 5 -> {
                String s = ask("Шестизначное число");
                if (!s.matches("[1-9][0-9]{5}")) throw new IllegalArgumentException("Нужно шестизначное число");
                int left = 0, right = 0;
                for (int i = 0; i < 3; i++) {
                    left += s.charAt(i) - '0';
                    right += s.charAt(i + 3) - '0';
                }
                System.out.println(left == right ? "Счастливое" : "Несчастливое");
            }
            case 6 -> {
                int n = number("Число от 1 до 100");
                if (n < 1 || n > 100) throw new IllegalArgumentException("Число вне диапазона");
                if (n % 15 == 0) System.out.println("Fizz Buzz");
                else if (n % 3 == 0) System.out.println("Fizz");
                else if (n % 5 == 0) System.out.println("Buzz");
                else System.out.println(n);
            }
            case 7 -> System.out.println(factorial(number("Число для факториала")));
            case 8 -> {
                int a = number("Первая граница"), b = number("Вторая граница");
                for (long i = Math.max(2, Math.min(a, b)); i <= Math.max(a, b); i++) {
                    if (prime(i)) System.out.print(i + " ");
                }
                System.out.println();
            }
            case 9 -> {
                int[] a = array();
                long sum = 0;
                for (int x : a) sum += x;
                System.out.println(Arrays.toString(a));
                System.out.println("Сумма: " + sum + ", среднее: " + (double) sum / a.length);
            }
            case 10 -> {
                int[] a = array();
                int key = number("Искомое число"), count = 0;
                for (int x : a) if (x == key) count++;
                System.out.println("Количество: " + count);
            }
            case 11 -> System.out.println(rangeSum(number("Первая граница"), number("Вторая граница")));
            case 12 -> System.out.println(Arrays.toString(factorials(array())));
            default -> System.out.println("Нет такого задания");
        }
    }

    static BigInteger factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("Факториал отрицательного числа не определён");
        BigInteger result = BigInteger.ONE;
        for (long i = 2; i <= n; i++) result = result.multiply(BigInteger.valueOf(i));
        return result;
    }

    static boolean prime(long n) {
        if (n < 2) return false;
        for (long i = 2; i <= n / i; i++) if (n % i == 0) return false;
        return true;
    }

    static long rangeSum(int a, int b) {
        long count = Math.abs((long) b - a) + 1;
        return ((long) a + b) * count / 2;
    }

    static BigInteger[] factorials(int[] a) {
        BigInteger[] result = new BigInteger[a.length];
        for (int i = 0; i < a.length; i++) result[i] = factorial(a[i]);
        return result;
    }

    // Модуль 2, часть 1
    static void objects(int task) {
        switch (task) {
            case 1 -> {
                Person person = new Person();
                person.input();
                person.print();
            }
            case 2 -> {
                City city = new City();
                city.input();
                city.print();
            }
            case 3 -> {
                Country country = new Country();
                country.input();
                country.print();
            }
            case 4 -> {
                Fraction a = new Fraction(), b = new Fraction();
                a.input();
                b.input();
                a.print();
                b.print();
                System.out.println("Сумма: " + a.add(b));
                System.out.println("Разность: " + a.subtract(b));
                System.out.println("Произведение: " + a.multiply(b));
                System.out.println("Частное: " + a.divide(b));
            }
            default -> System.out.println("Нет такого задания");
        }
    }

    static class Person {
        private String fullName;
        private String birthDate;
        private String phone;
        private String city;
        private String country;
        private String address;

        public String getFullName() { return fullName; }
        public void setFullName(String value) {
            fullName = value;
        }

        public String getBirthDate() { return birthDate; }
        public void setBirthDate(String value) {
            birthDate = value;
        }

        public String getPhone() { return phone; }
        public void setPhone(String value) {
            phone = value;
        }

        public String getCity() { return city; }
        public void setCity(String value) {
            city = value;
        }

        public String getCountry() { return country; }
        public void setCountry(String value) {
            country = value;
        }

        public String getAddress() { return address; }
        public void setAddress(String value) {
            address = value;
        }

        public void input() {
            setFullName(ask("ФИО"));
            setBirthDate(ask("Дата рождения"));
            setPhone(ask("Телефон"));
            setCity(ask("Город"));
            setCountry(ask("Страна"));
            setAddress(ask("Домашний адрес"));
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

    static class City {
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

    static class Country {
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

    static class Fraction {
        private BigInteger numerator = BigInteger.ZERO;
        private BigInteger denominator = BigInteger.ONE;

        Fraction() {}

        Fraction(BigInteger n, BigInteger d) {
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
            setNumerator(new BigInteger(ask("Числитель")));
            setDenominator(new BigInteger(ask("Знаменатель")));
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
    }

    // Модуль 2, часть 3. Обобщённые методы
    static <T extends Comparable<? super T>> T maxOfThree(T a, T b, T c) {
        T best = a.compareTo(b) >= 0 ? a : b;
        return best.compareTo(c) >= 0 ? best : c;
    }

    static <T extends Comparable<? super T>> T minOfFive(T a, T b, T c, T d, T e) {
        T best = a;
        for (T x : List.of(b, c, d, e)) if (x.compareTo(best) < 0) best = x;
        return best;
    }

    static <T extends Number> double average(T[] a) {
        if (a.length == 0) throw new IllegalArgumentException("Пустой массив");
        double sum = 0;
        for (T x : a) sum += x.doubleValue();
        return sum / a.length;
    }

    static <T extends Comparable<? super T>> T maximum(T[] a) {
        if (a.length == 0) throw new IllegalArgumentException("Пустой массив");
        T best = a[0];
        for (T x : a) if (x.compareTo(best) > 0) best = x;
        return best;
    }

    static <T extends Comparable<? super T>> T minimum(T[] a) {
        if (a.length == 0) throw new IllegalArgumentException("Пустой массив");
        T best = a[0];
        for (T x : a) if (x.compareTo(best) < 0) best = x;
        return best;
    }

    // Сортировка вставками
    static <T extends Comparable<? super T>> void sort(T[] a) {
        for (int i = 1; i < a.length; i++) {
            T value = a[i];
            int j = i;
            while (j > 0 && a[j - 1].compareTo(value) > 0) {
                a[j] = a[j - 1];
                j--;
            }
            a[j] = value;
        }
    }

    // Массив должен быть упорядочен по возрастанию.
    static <T extends Comparable<? super T>> int binarySearch(T[] a, T key) {
        int left = 0, right = a.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int cmp = a[mid].compareTo(key);
            if (cmp == 0) return mid;
            if (cmp < 0) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    static void generics(int task) {
        if (task < 1 || task > 7) throw new IllegalArgumentException("Нет такого задания");
        if (task == 1) System.out.println("Введите ровно три числа");
        if (task == 2) System.out.println("Введите ровно пять чисел");
        Integer[] a = Arrays.stream(array()).boxed().toArray(Integer[]::new);
        switch (task) {
            case 1 -> {
                if (a.length != 3) throw new IllegalArgumentException("Нужно три числа");
                System.out.println(maxOfThree(a[0], a[1], a[2]));
            }
            case 2 -> {
                if (a.length != 5) throw new IllegalArgumentException("Нужно пять чисел");
                System.out.println(minOfFive(a[0], a[1], a[2], a[3], a[4]));
            }
            case 3 -> System.out.println(average(a));
            case 4 -> System.out.println(maximum(a));
            case 5 -> System.out.println(minimum(a));
            case 6 -> {
                sort(a);
                System.out.println(Arrays.toString(a));
            }
            case 7 -> {
                sort(a);
                System.out.println(Arrays.toString(a));
                int index = binarySearch(a, number("Искомое число"));
                System.out.println(index < 0 ? "Не найдено" : "Индекс в отсортированном массиве: " + index);
            }
        }
    }
}
