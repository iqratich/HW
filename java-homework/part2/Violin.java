package part2;

public class Violin extends MusicalInstrument {
    public Violin(String name, String description) {
        super(name, description);
    }

    @Override public void Sound() { System.out.println("И-и-и"); }

    @Override public void History() {
        System.out.println("Скрипка приобрела современную форму в Северной Италии в XVI веке.");
    }
}
