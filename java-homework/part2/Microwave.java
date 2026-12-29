package part2;

public class Microwave extends Device {
    public Microwave(String name, String description) {
        super(name, description);
    }

    @Override public void Sound() { System.out.println("Дзинь!"); }
}
