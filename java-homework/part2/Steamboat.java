package part2;

public class Steamboat extends Device {
    public Steamboat(String name, String description) {
        super(name, description);
    }

    @Override public void Sound() { System.out.println("Ту-у-у!"); }
}
