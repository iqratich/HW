package part2;

public class Crocodile extends Animal {
    public Crocodile(String name, double weight) {
        super(name, weight);
    }

    @Override public String move() { return "плывёт"; }
}
