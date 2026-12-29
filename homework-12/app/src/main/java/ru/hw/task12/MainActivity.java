package ru.hw.task12;

import android.Manifest;
import android.app.*;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.*;
import ru.hw.task12.Agenda.Entry;

public final class MainActivity extends Activity {
    private static final String[] ACCESS = {Manifest.permission.READ_CALENDAR,
            Manifest.permission.WRITE_CALENDAR};
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("d MMMM yyyy",
            Locale.forLanguageTag("ru"));
    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private Agenda agenda;
    private LocalDate date = LocalDate.now();
    private boolean day;
    private int revision;
    private FrameLayout root;
    private LinearLayout body;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        agenda = new Agenda(this);
        if (state != null) {
            date = LocalDate.ofEpochDay(state.getLong("date"));
            day = state.getBoolean("day");
        }
        root = new FrameLayout(this);
        root.setFitsSystemWindows(true);
        setContentView(root);
        if (state == null && !allowed()) requestPermissions(ACCESS, 1);
    }

    private boolean allowed() {
        for (String p : ACCESS) if (checkSelfPermission(p) != PackageManager.PERMISSION_GRANTED) return false;
        return true;
    }

    @Override protected void onResume() {
        super.onResume();
        refresh();
    }

    @Override public void onRequestPermissionsResult(int code, String[] names, int[] results) {
        super.onRequestPermissionsResult(code, names, results);
        refresh();
    }

    @Override protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        out.putLong("date", date.toEpochDay());
        out.putBoolean("day", day);
    }

    @Override protected void onDestroy() {
        revision++;
        io.execute(agenda::close);
        io.shutdown();
        super.onDestroy();
    }

    @Override public void onBackPressed() {
        if (day) {
            day = false;
            refresh();
        } else super.onBackPressed();
    }

    private int dp(int n) {
        return Math.round(n * getResources().getDisplayMetrics().density);
    }

    private LinearLayout column() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(dp(16), dp(12), dp(16), dp(12));
        return l;
    }

    private TextView label(LinearLayout parent, String value, int size) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(0xff143c39);
        t.setPadding(0, dp(5), 0, dp(5));
        parent.addView(t);
        return t;
    }

    private void refresh() {
        int token = ++revision;
        LocalDate first = date.withDayOfMonth(1);
        boolean system = allowed();
        io.execute(() -> {
            try {
                List<Entry> rows = agenda.read(first, system);
                long target = agenda.target;
                runOnUiThread(() -> {
                    if (revision == token) show(rows, target);
                });
            } catch (RuntimeException ex) {
                if (system) {
                    List<Entry> local = agenda.read(first, false);
                    runOnUiThread(() -> {
                        if (revision == token) {
                            message("Системный календарь недоступен");
                            show(local, 0);
                        }
                    });
                } else runOnUiThread(() -> message("Ошибка чтения событий"));
            }
        });
    }

    private void show(List<Entry> rows, long target) {
        root.removeAllViews();
        ScrollView scroll = new ScrollView(this);
        root.addView(scroll);
        body = column();
        scroll.addView(body);
        if (!day) {
            label(body, "Мой календарь", 26);
            CalendarView calendar = new CalendarView(this);
            calendar.setFirstDayOfWeek(Calendar.MONDAY);
            calendar.setDate(date.atTime(12, 0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
            body.addView(calendar, -1, dp(340));
            calendar.setOnDateChangeListener((v, y, m, d) -> open(LocalDate.of(y, m + 1, d)));
            Button selected = new Button(this);
            selected.setText(getString(R.string.open_day, DATE.format(date)));
            selected.setOnClickListener(v -> open(date));
            body.addView(selected);
            String month = date.format(DateTimeFormatter.ofPattern("LLLL yyyy", new Locale("ru")));
            label(body, month + "  ·  Событий: " + rows.size(), 19);
            for (int i = 1; i <= date.lengthOfMonth(); i++) {
                LocalDate when = date.withDayOfMonth(i);
                List<Entry> entries = onDate(rows, when);
                if (entries.isEmpty()) continue;
                TextView t = label(body, i + "   ·   " + entries.size() + "   ·   " + title(entries.get(0)), 16);
                t.setMinHeight(dp(48));
                t.setGravity(Gravity.CENTER_VERTICAL);
                t.setOnClickListener(v -> open(when));
            }
            return;
        }
        Button back = new Button(this);
        back.setText("‹  К календарю");
        back.setOnClickListener(v -> onBackPressed());
        body.addView(back);
        label(body, DATE.format(date), 25);
        label(body, target == 0 ? "Новые события сохраняются на устройстве" :
                "Новые события сохраняются в календаре № " + target, 14);
        List<Entry> entries = onDate(rows, date);
        if (entries.isEmpty()) label(body, "На этот день событий нет", 18);
        for (Entry e : entries) card(e);
        body.addView(new Space(this), -1, dp(90));
        Button add = new Button(this);
        add.setText("+");
        add.setContentDescription("Создать событие");
        add.setTextColor(Color.WHITE);
        add.setTextSize(28);
        add.setPadding(0, 0, 0, 0);
        add.setBackground(shape(0xff006c61, 32));
        add.setElevation(dp(5));
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(dp(60), dp(60),
                Gravity.END | Gravity.BOTTOM);
        params.setMargins(dp(20), dp(20), dp(20), dp(20));
        root.addView(add, params);
        add.setOnClickListener(v -> new Editor(this, date, target, null).show());
    }

    private void open(LocalDate when) {
        date = when;
        day = true;
        refresh();
    }

    private List<Entry> onDate(List<Entry> rows, LocalDate when) {
        List<Entry> result = new ArrayList<>();
        for (Entry e : rows) if (e.overlaps(when, when.plusDays(1))) result.add(e);
        return result;
    }

    private String title(Entry e) {
        return e.title() == null || e.title().isEmpty() ? "Без названия" : e.title();
    }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(dp(radius));
        return bg;
    }

    private void card(Entry e) {
        LinearLayout box = column();
        body.addView(new Space(this), -1, dp(12));
        body.addView(box);
        box.setBackground(shape(Color.WHITE, 16));
        box.addView(new Space(this), -1, dp(2));
        View stripe = new View(this);
        stripe.setBackgroundColor(e.color());
        box.addView(stripe, -1, dp(6));
        label(box, title(e), 20);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd.MM HH:mm").withZone(e.zone());
        label(box, e.allDay() ? "Весь день" : fmt.format(Instant.ofEpochMilli(e.start()))
                + " — " + fmt.format(Instant.ofEpochMilli(e.end())), 16);
        label(box, e.description() == null ? "" : e.description(), 16);
        label(box, "CALENDAR_ID: " + e.calendar() + (e.editable() ? "  ·  Удерживайте для меню"
                : "  ·  Только чтение"), 13);
        if (e.editable()) box.setOnLongClickListener(v -> {
            new AlertDialog.Builder(this).setTitle(title(e))
                    .setItems(new String[]{"Изменить", "Удалить"}, (dialog, index) -> {
                        if (index == 0) new Editor(this, date, e.calendar(), e).show();
                        else new AlertDialog.Builder(this).setMessage("Удалить событие?")
                                .setPositiveButton("Удалить", (d, i) -> save(e, true))
                                .setNegativeButton("Отмена", null).show();
                    }).show();
            return true;
        });
    }

    void save(Entry event, boolean delete) {
        io.execute(() -> {
            boolean ok;
            try {
                ok = agenda.write(event, delete);
            } catch (RuntimeException ex) {
                ok = false;
            }
            boolean success = ok;
            runOnUiThread(() -> {
                if (isDestroyed()) return;
                if (!success) message("Не удалось изменить календарь");
                refresh();
            });
        });
    }

    void message(String text) {
        Toast.makeText(this, text, Toast.LENGTH_LONG).show();
    }
}
