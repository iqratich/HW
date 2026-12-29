package part2;

public class Main {
    public static void main(String[] args) {
        Human[] people = {new Builder("Анна", 34, "мост"), new Sailor("Илья", 26, "Аврора"),
                new Pilot("Ирина", 39, "Ту-204")};
        for (Human person : people) person.show();

        Animal[] animals = {new Tiger("Тигр Амур", 180), new Crocodile("Крокодил Гена", 240),
                new Kangaroo("Кенгуру Ру", 44)};
        for (Animal animal : animals) animal.show();

        Product tea = new Product("Чай", 10, 20, "EUR");
        tea.print();
        tea.reducePrice(new Money(1, 50, "EUR"));
        tea.print();

        Device[] devices = {new Kettle("Чайник", "Объём 1,7 л"),
                new Microwave("Микроволновка", "Мощность 800 Вт"),
                new Car("Автомобиль", "Седан с бензиновым двигателем"),
                new Steamboat("Пароход", "Колёсное судно с паровой машиной")};
        for (Device device : devices) {
            device.Show();
            device.Desc();
            device.Sound();
        }

        MusicalInstrument[] instruments = {new Violin("Скрипка", "Четыре струны, высокий регистр"),
                new Trombone("Тромбон", "Медный духовой с кулисой"),
                new Ukulele("Укулеле", "Небольшой щипковый инструмент"),
                new Cello("Виолончель", "Смычковый инструмент с низким звучанием")};
        for (MusicalInstrument instrument : instruments) {
            instrument.Show();
            instrument.Desc();
            instrument.Sound();
            instrument.History();
        }

        Array numbers = new Array(5, 0, -2, 3);
        System.out.println(numbers);
        System.out.printf("Максимум %d, минимум %d, среднее %.2f%n",
                numbers.Max(), numbers.Min(), numbers.Avg());
        numbers.SortAsc();
        System.out.println(numbers);
        numbers.SortDesc();
        System.out.println(numbers);
    }
}
