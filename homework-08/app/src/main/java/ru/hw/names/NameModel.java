package ru.hw.names;

public final class NameModel {
    public final String name;
    public final String days;
    public final String meaning;

    NameModel(String name, String days, String meaning) {
        this.name = name;
        this.days = days;
        this.meaning = meaning;
    }

    @Override
    public String toString() {
        return name;
    }
}
