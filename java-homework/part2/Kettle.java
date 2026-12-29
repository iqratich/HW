package part2;

public class Kettle extends Device {
    public Kettle(String name, String description) {
        super(name, description);
    }

    @Override public void Sound() { System.out.println("Фью-ю!"); }
}
