package part2;

public class Ukulele extends MusicalInstrument {
    public Ukulele(String name, String description) {
        super(name, description);
    }

    @Override public void Sound() { System.out.println("Дзынь-динь"); }

    @Override public void History() {
        System.out.println("Укулеле появилась на Гавайях в XIX веке благодаря португальским переселенцам.");
    }
}
