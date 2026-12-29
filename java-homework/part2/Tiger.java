package part2;

public class Tiger extends Animal {
    public Tiger(String name, double weight) {
        super(name, weight);
    }

    @Override public String move() { return "крадётся"; }
}
