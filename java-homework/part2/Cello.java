package part2;

public class Cello extends MusicalInstrument {
    public Cello(String name, String description) {
        super(name, description);
    }

    @Override public void Sound() { System.out.println("Ву-у-ум"); }

    @Override public void History() {
        System.out.println("Виолончель возникла в Италии в XVI веке как басовый инструмент скрипичного семейства.");
    }
}
