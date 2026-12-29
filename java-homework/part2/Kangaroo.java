package part2;

public class Kangaroo extends Animal {
    public Kangaroo(String name, double weight) {
        super(name, weight);
    }

    @Override public String move() { return "прыгает"; }
}
