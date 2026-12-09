package ru.hw.people;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ListView;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Random;

public class MainActivity extends Activity {
    private static final String SEED = "seed";
    private static final String DAY = "day";
    private long seed;
    private LocalDate today;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (state == null) {
            seed = new Random().nextLong();
            today = LocalDate.now(ZoneOffset.UTC);
        } else {
            seed = state.getLong(SEED);
            today = LocalDate.ofEpochDay(state.getLong(DAY));
        }
        setContentView(R.layout.activity_main);
        ListView list = findViewById(R.id.users);
        list.setAdapter(new UserAdapter(this, UserGenerator.generate(seed, today), today));
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        super.onSaveInstanceState(state);
        state.putLong(SEED, seed);
        state.putLong(DAY, today.toEpochDay());
    }
}
