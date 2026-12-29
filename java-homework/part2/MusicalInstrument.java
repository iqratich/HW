package part2;

public abstract class MusicalInstrument {
    private final String name, description;

    protected MusicalInstrument(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public void Show() { System.out.println(name); }
    public void Desc() { System.out.println(description); }
    public abstract void Sound();
    public abstract void History();
}
