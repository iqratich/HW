package part2;

public class Sailor extends Human {
    private final String ship;

    public Sailor(String name, int age, String ship) {
        super(name, age);
        this.ship = ship;
    }

    @Override public String work() { return "служит на судне " + ship; }
}
