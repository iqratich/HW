package part2;

public abstract class Device {
    private final String name, description;

    protected Device(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public abstract void Sound();
    public void Show() { System.out.println(name); }
    public void Desc() { System.out.println(description); }
}
