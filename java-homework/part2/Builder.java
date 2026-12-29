package part2;

public class Builder extends Human {
    private final String project;

    public Builder(String name, int age, String project) {
        super(name, age);
        this.project = project;
    }

    @Override public String work() { return "строит " + project; }
}
