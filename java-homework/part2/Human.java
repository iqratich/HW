package part2;

public class Human {
    private final String name;
    private final int age;

    public Human(String name, int age) {
        if (age < 0) throw new IllegalArgumentException("Возраст");
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String work() { return "работает"; }

    public void show() {
        System.out.println(name + " (" + age + ") " + work());
    }
}
