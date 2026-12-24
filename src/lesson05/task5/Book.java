package lesson05.task5;

import java.math.BigInteger;
import java.util.*;
import static lesson05.task5.Main.*;

public class Book {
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
