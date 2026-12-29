package part2;

public abstract class Animal {
    protected final String name;
    protected final double weight;

    protected Animal(String name, double weight) {
        if (!(weight > 0)) throw new IllegalArgumentException("Масса");
        this.name = name;
        this.weight = weight;
    }

    public abstract String move();

    public void show() {
        System.out.println(name + " (" + weight + " кг) " + move());
    }
}
