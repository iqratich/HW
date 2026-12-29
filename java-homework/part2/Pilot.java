package part2;

public class Pilot extends Human {
    private final String aircraft;

    public Pilot(String name, int age, String aircraft) {
        super(name, age);
        this.aircraft = aircraft;
    }

    @Override public String work() { return "пилотирует " + aircraft; }
}
