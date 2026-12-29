package part1;

import java.util.Scanner;

public final class Car {
    private String name;
    private String manufacturer;
    private int year;
    private double engineVolume;

    public Car() {
        this("", "", 0, 0);
    }

    public Car(String name) {
        this(name, "", 0, 0);
    }

    public Car(String name, String manufacturer, int year, double engineVolume) {
        input(name, manufacturer, year, engineVolume);
    }

    public void input(String name, String manufacturer, int year, double engineVolume) {
        setName(name);
        setManufacturer(manufacturer);
        setYear(year);
        setEngineVolume(engineVolume);
    }

    public void input(Scanner in) {
        System.out.println("Модель");
        setName(in.nextLine());
        System.out.println("Производитель");
        setManufacturer(in.nextLine());
        System.out.println("Год выпуска");
        setYear(Integer.parseInt(in.nextLine().trim()));
        System.out.println("Объём двигателя");
        setEngineVolume(Double.parseDouble(in.nextLine().trim()));
    }

    public String getName() { return name; }

    public void setName(String value) {
        name = value;
    }

    public String getManufacturer() { return manufacturer; }

    public void setManufacturer(String value) {
        manufacturer = value;
    }

    public int getYear() { return year; }

    public void setYear(int value) {
        if (value < 0) throw new IllegalArgumentException("Год выпуска");
        year = value;
    }

    public double getEngineVolume() { return engineVolume; }

    public void setEngineVolume(double value) {
        if (value < 0 || !Double.isFinite(value)) throw new IllegalArgumentException("Объём двигателя");
        engineVolume = value;
    }

    public void print() {
        System.out.println(this);
    }

    @Override public String toString() {
        return "Модель: " + name
                + ", Производитель: " + manufacturer
                + ", Год выпуска: " + year
                + ", Объём двигателя: " + engineVolume;
    }
}
