package part1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("1. Человек  2. Город  3. Страна  4. Дробь  5. Книга  6. Автомобиль");
        try {
            switch (in.nextLine().trim()) {
                case "1" -> {
                    Human item = new Human();
                    item.input(in);
                    item.print();
                }
                case "2" -> {
                    City item = new City();
                    item.input(in);
                    item.print();
                }
                case "3" -> {
                    Country item = new Country();
                    item.input(in);
                    item.print();
                }
                case "4" -> {
                    Fraction item = new Fraction();
                    item.input(in);
                    item.print();
                    System.out.println("После прибавления единицы: " + item.add(1));
                }
                case "5" -> {
                    Book item = new Book();
                    item.input(in);
                    item.print();
                }
                case "6" -> {
                    Car item = new Car();
                    item.input(in);
                    item.print();
                }
                default -> System.out.println("Выберите номер от 1 до 6");
            }
        } catch (IllegalArgumentException | ArithmeticException | java.util.NoSuchElementException e) {
            System.out.println("Ошибка ввода: " + e.getMessage());
        }
    }
}
