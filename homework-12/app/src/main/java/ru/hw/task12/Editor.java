package ru.hw.task12;

import android.app.*;
import android.widget.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import ru.hw.task12.Agenda.Entry;

final class Editor {
    private static final DateTimeFormatter CLOCK = DateTimeFormatter.ofPattern("HH:mm", Locale.ROOT);
    private final MainActivity screen;
    private final LocalDate date;
    private final long calendar;
    private final Entry original;
    private final LinearLayout form;
    private int color;

    Editor(MainActivity screen, LocalDate date, long calendar, Entry original) {
        this.screen = screen;
        this.date = date;
        this.calendar = calendar;
        this.original = original;
        form = new LinearLayout(screen);
        form.setOrientation(LinearLayout.VERTICAL);
        int pad = Math.round(20 * screen.getResources().getDisplayMetrics().density);
        form.setPadding(pad, 0, pad, pad);
    }

    private EditText field(String hint, String text) {
        EditText input = new EditText(screen);
        input.setHint(hint);
        input.setText(text);
        form.addView(input);
        return input;
    }

    private EditText time(String name, LocalTime value) {
        TextView label = new TextView(screen);
        label.setText(name);
        form.addView(label);
        EditText input = field(name, value.format(CLOCK));
        input.setFocusable(false);
        input.setOnClickListener(v -> {
            LocalTime old = LocalTime.parse(input.getText(), CLOCK);
            new TimePickerDialog(screen, (picker, h, m) ->
                    input.setText(LocalTime.of(h, m).format(CLOCK)),
                    old.getHour(), old.getMinute(), true).show();
        });
        return input;
    }

    void show() {
        boolean edit = original != null;
        EditText title = field("Название", edit ? original.title() : "");
        EditText description = field("Описание", edit ? original.description() : "");
        CheckBox all = new CheckBox(screen);
        all.setText("Весь день");
        form.addView(all);
        boolean timed = edit && !original.allDay();
        EditText start = time("Начало", timed ? local(original.start()) : LocalTime.of(9, 0));
        EditText end = time("Окончание", timed ? local(original.end()) : LocalTime.of(10, 0));
        all.setOnCheckedChangeListener((button, checked) -> {
            start.setEnabled(!checked);
            end.setEnabled(!checked);
        });
        all.setChecked(edit && original.allDay());
        color = edit ? original.color() : 0xff006c61;
        Button palette = new Button(screen);
        palette.setText("Цвет события");
        palette.setTextColor(color);
        form.addView(palette);
        int[] colors = {0xff006c61, 0xff3159c8, 0xff863dbc, 0xffc33659, 0xffc35412};
        palette.setOnClickListener(v -> new AlertDialog.Builder(screen).setTitle("Цвет события")
                .setItems(new String[]{"Бирюзовый", "Синий", "Фиолетовый", "Малиновый", "Оранжевый"},
                        (d, i) -> {
                            color = colors[i];
                            palette.setTextColor(color);
                        }).show());
        ScrollView scroll = new ScrollView(screen);
        scroll.addView(form);
        AlertDialog dialog = new AlertDialog.Builder(screen)
                .setTitle(edit ? "Изменить событие" : "Новое событие")
                .setView(scroll).setPositiveButton("Сохранить", null)
                .setNegativeButton("Отмена", null).show();
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String name = title.getText().toString().trim();
            if (name.isEmpty()) {
                title.setError("Введите название");
                return;
            }
            boolean full = all.isChecked();
            ZoneId zone = full ? ZoneOffset.UTC : ZoneId.systemDefault();
            LocalDate first = edit ? day(original.start()) : date;
            LocalDate last = edit ? day(original.end() - (original.allDay() ? 1 : 0)) : date;
            long from = (full ? first.atStartOfDay() : first.atTime(LocalTime.parse(start.getText(), CLOCK)))
                    .atZone(zone).toInstant().toEpochMilli();
            long to = (full ? last.plusDays(1).atStartOfDay() : last.atTime(LocalTime.parse(end.getText(), CLOCK)))
                    .atZone(zone).toInstant().toEpochMilli();
            if (to <= from) {
                screen.message("Окончание должно быть позже начала");
                return;
            }
            screen.save(new Entry(edit ? original.id() : 0, calendar, name,
                    description.getText().toString(), full, from, to, color, true), false);
            dialog.dismiss();
        });
    }

    private LocalDate day(long millis) {
        return Instant.ofEpochMilli(millis).atZone(original.zone()).toLocalDate();
    }

    private LocalTime local(long millis) {
        return Instant.ofEpochMilli(millis).atZone(original.zone()).toLocalTime();
    }
}
