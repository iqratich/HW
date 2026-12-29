package part1;

import java.util.Scanner;

public final class Human {
    private String fullName;
    private String birthDate;
    private String phone;
    private String city;
    private String country;
    private String address;

    public Human() {
        this("", "", "", "", "", "");
    }

    public Human(String fullName) {
        this(fullName, "", "", "", "", "");
    }

    public Human(String fullName, String birthDate, String phone, String city, String country, String address) {
        input(fullName, birthDate, phone, city, country, address);
    }

    public void input(String fullName, String birthDate, String phone, String city, String country, String address) {
        setFullName(fullName);
        setBirthDate(birthDate);
        setPhone(phone);
        setCity(city);
        setCountry(country);
        setAddress(address);
    }

    public void input(Scanner in) {
        System.out.println("ФИО");
        setFullName(in.nextLine());
        System.out.println("Дата рождения");
        setBirthDate(in.nextLine());
        System.out.println("Телефон");
        setPhone(in.nextLine());
        System.out.println("Город");
        setCity(in.nextLine());
        System.out.println("Страна");
        setCountry(in.nextLine());
        System.out.println("Адрес");
        setAddress(in.nextLine());
    }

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

    public void print() {
        System.out.println(this);
    }

    @Override public String toString() {
        return "ФИО: " + fullName
                + ", Дата рождения: " + birthDate
                + ", Телефон: " + phone
                + ", Город: " + city
                + ", Страна: " + country
                + ", Адрес: " + address;
    }
}
