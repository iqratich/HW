package ru.hw.people;

import java.time.Instant;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneOffset;

public final class UserModel {
    final int avatarResource;
    final String firstName;
    final String lastName;
    final long birthDateUtcMillis;
    final String country;
    final String city;

    UserModel(int avatarResource, String firstName, String lastName,
              long birthDateUtcMillis, String country, String city) {
        this.avatarResource = avatarResource;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDateUtcMillis = birthDateUtcMillis;
        this.country = country;
        this.city = city;
    }

    int ageAt(LocalDate date) {
        LocalDate birthday = Instant.ofEpochMilli(birthDateUtcMillis)
                .atOffset(ZoneOffset.UTC).toLocalDate();
        return Period.between(birthday, date).getYears();
    }
}
