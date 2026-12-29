package part1;

import java.util.Scanner;

public final class Country {
    private String name;
    private String continent;
    private long population;
    private String phoneCode;
    private String capital;
    private String cities;

    public Country() {
        this("", "", 0, "", "", "");
    }

    public Country(String name) {
        this(name, "", 0, "", "", "");
    }

    public Country(String name, String continent, long population, String phoneCode, String capital, String cities) {
        input(name, continent, population, phoneCode, capital, cities);
    }

    public void input(String name, String continent, long population, String phoneCode, String capital, String cities) {
        setName(name);
        setContinent(continent);
        setPopulation(population);
        setPhoneCode(phoneCode);
        setCapital(capital);
        setCities(cities);
    }

    public void input(Scanner in) {
        System.out.println("Страна");
        setName(in.nextLine());
        System.out.println("Континент");
        setContinent(in.nextLine());
        System.out.println("Население");
        setPopulation(Long.parseLong(in.nextLine().trim()));
        System.out.println("Код телефона");
        setPhoneCode(in.nextLine());
        System.out.println("Столица");
        setCapital(in.nextLine());
        System.out.println("Города");
        setCities(in.nextLine());
    }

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
        if (value < 0) throw new IllegalArgumentException("Население");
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

    public void print() {
        System.out.println(this);
    }

    @Override public String toString() {
        return "Страна: " + name
                + ", Континент: " + continent
                + ", Население: " + population
                + ", Код телефона: " + phoneCode
                + ", Столица: " + capital
                + ", Города: " + cities;
    }
}
