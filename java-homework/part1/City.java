package part1;

import java.util.Scanner;

public final class City {
    private String name;
    private String region;
    private String country;
    private long population;
    private String postalCode;
    private String phoneCode;

    public City() {
        this("", "", "", 0, "", "");
    }

    public City(String name) {
        this(name, "", "", 0, "", "");
    }

    public City(String name, String region, String country, long population, String postalCode, String phoneCode) {
        input(name, region, country, population, postalCode, phoneCode);
    }

    public void input(String name, String region, String country, long population, String postalCode, String phoneCode) {
        setName(name);
        setRegion(region);
        setCountry(country);
        setPopulation(population);
        setPostalCode(postalCode);
        setPhoneCode(phoneCode);
    }

    public void input(Scanner in) {
        System.out.println("Город");
        setName(in.nextLine());
        System.out.println("Регион");
        setRegion(in.nextLine());
        System.out.println("Страна");
        setCountry(in.nextLine());
        System.out.println("Население");
        setPopulation(Long.parseLong(in.nextLine().trim()));
        System.out.println("Индекс");
        setPostalCode(in.nextLine());
        System.out.println("Код телефона");
        setPhoneCode(in.nextLine());
    }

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
        if (value < 0) throw new IllegalArgumentException("Население");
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

    public void print() {
        System.out.println(this);
    }

    @Override public String toString() {
        return "Город: " + name
                + ", Регион: " + region
                + ", Страна: " + country
                + ", Население: " + population
                + ", Индекс: " + postalCode
                + ", Код телефона: " + phoneCode;
    }
}
