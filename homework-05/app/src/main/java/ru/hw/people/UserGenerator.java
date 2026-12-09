package ru.hw.people;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

final class UserGenerator {
    private static final int COUNT = 100;
    private static final int MIN_AGE = 14;
    private static final int MAX_AGE = 99;
    private static final int[] AVATARS = {
            R.drawable.avatar_1, R.drawable.avatar_2, R.drawable.avatar_3,
            R.drawable.avatar_4, R.drawable.avatar_5
    };
    private static final String[] FIRST_NAMES = {
            "Alex", "Sasha", "Morgan", "Robin", "Taylor",
            "Sam", "Charlie", "Jamie", "Avery", "Jordan"
    };
    private static final String[] LAST_NAMES = {
            "Reed", "Woods", "Lee", "Chen", "Martin",
            "Allen", "Rivera", "Kim", "Campbell", "Dubois"
    };
    private static final String[] COUNTRIES = { "Canada", "Ireland", "New Zealand" };
    private static final String[][] CITIES = {
            { "Toronto", "Vancouver", "Montréal", "Calgary", "Ottawa" },
            { "Dublin", "Cork", "Galway", "Limerick", "Waterford" },
            { "Auckland", "Wellington", "Christchurch", "Dunedin", "Hamilton" }
    };

    static List<UserModel> generate(long seed, LocalDate today) {
        Random random = new Random(seed);
        List<UserModel> users = new ArrayList<>(COUNT);
        long firstDay = today.minusYears(MAX_AGE + 1).plusDays(1).toEpochDay();
        long lastDay = today.minusYears(MIN_AGE).toEpochDay();
        int dateCount = Math.toIntExact(lastDay - firstDay + 1);
        for (int i = 0; i < COUNT; i++) {
            int countryIndex = random.nextInt(COUNTRIES.length);
            long birthday = LocalDate.ofEpochDay(firstDay + random.nextInt(dateCount))
                    .atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
            users.add(new UserModel(
                    AVATARS[random.nextInt(AVATARS.length)],
                    pick(FIRST_NAMES, random), pick(LAST_NAMES, random), birthday,
                    COUNTRIES[countryIndex], pick(CITIES[countryIndex], random)));
        }
        return users;
    }

    private static String pick(String[] values, Random random) {
        return values[random.nextInt(values.length)];
    }
}
