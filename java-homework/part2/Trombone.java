package part2;

public class Trombone extends MusicalInstrument {
    public Trombone(String name, String description) {
        super(name, description);
    }

    @Override public void Sound() { System.out.println("Па-ра-пам"); }

    @Override public void History() {
        System.out.println("Предки тромбона появились в Европе в XV веке.");
    }
}
