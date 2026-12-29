package part1;

import java.util.Scanner;

public final class Book {
    private String title;
    private String author;
    private int year;
    private String publisher;
    private String genre;
    private int pages;

    public Book() {
        this("", "", 0, "", "", 0);
    }

    public Book(String title) {
        this(title, "", 0, "", "", 0);
    }

    public Book(String title, String author, int year, String publisher, String genre, int pages) {
        input(title, author, year, publisher, genre, pages);
    }

    public void input(String title, String author, int year, String publisher, String genre, int pages) {
        setTitle(title);
        setAuthor(author);
        setYear(year);
        setPublisher(publisher);
        setGenre(genre);
        setPages(pages);
    }

    public void input(Scanner in) {
        System.out.println("Название");
        setTitle(in.nextLine());
        System.out.println("ФИО автора");
        setAuthor(in.nextLine());
        System.out.println("Год выпуска");
        setYear(Integer.parseInt(in.nextLine().trim()));
        System.out.println("Издательство");
        setPublisher(in.nextLine());
        System.out.println("Жанр");
        setGenre(in.nextLine());
        System.out.println("Количество страниц");
        setPages(Integer.parseInt(in.nextLine().trim()));
    }

    public String getTitle() { return title; }

    public void setTitle(String value) {
        title = value;
    }

    public String getAuthor() { return author; }

    public void setAuthor(String value) {
        author = value;
    }

    public int getYear() { return year; }

    public void setYear(int value) {
        if (value < 0) throw new IllegalArgumentException("Год выпуска");
        year = value;
    }

    public String getPublisher() { return publisher; }

    public void setPublisher(String value) {
        publisher = value;
    }

    public String getGenre() { return genre; }

    public void setGenre(String value) {
        genre = value;
    }

    public int getPages() { return pages; }

    public void setPages(int value) {
        if (value < 0) throw new IllegalArgumentException("Количество страниц");
        pages = value;
    }

    public void print() {
        System.out.println(this);
    }

    @Override public String toString() {
        return "Название: " + title
                + ", ФИО автора: " + author
                + ", Год выпуска: " + year
                + ", Издательство: " + publisher
                + ", Жанр: " + genre
                + ", Количество страниц: " + pages;
    }
}
