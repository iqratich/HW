package ru.hw.task12;

import android.content.*;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.provider.CalendarContract.Calendars;
import android.provider.CalendarContract.Events;
import android.provider.CalendarContract.Instances;
import java.time.*;
import java.util.*;

final class Agenda {
    record Entry(long id, long calendar, String title, String description, boolean allDay,
                 long start, long end, int color, boolean editable) {
        ZoneId zone() {
            return allDay ? ZoneOffset.UTC : ZoneId.systemDefault();
        }

        boolean overlaps(LocalDate from, LocalDate until) {
            return start < until.atStartOfDay(zone()).toInstant().toEpochMilli()
                    && Math.max(start + 1, end) > from.atStartOfDay(zone()).toInstant().toEpochMilli();
        }
    }

    private final ContentResolver resolver;
    private final SQLiteDatabase local;
    private final Set<Long> writable = new LinkedHashSet<>();
    long target;

    Agenda(Context context) {
        resolver = context.getContentResolver();
        local = context.openOrCreateDatabase("agenda.db", 0, null);
        local.execSQL("CREATE TABLE IF NOT EXISTS events (_id INTEGER PRIMARY KEY, calendar_id INTEGER,"
                + " title TEXT, description TEXT, allDay INTEGER, dtstart INTEGER, dtend INTEGER,"
                + " eventColor INTEGER, eventTimezone TEXT)");
    }

    void close() {
        local.close();
    }

    List<Entry> read(LocalDate first, boolean allowed) {
        writable.clear();
        target = 0;
        List<Entry> rows = new ArrayList<>();
        LocalDate until = first.plusMonths(1);
        try (Cursor c = local.rawQuery("SELECT _id,calendar_id,title,description,allDay,"
                + "dtstart,dtend,eventColor FROM events", null)) {
            collect(c, rows, first, until, true);
        }
        if (allowed) {
            try (Cursor c = resolver.query(Calendars.CONTENT_URI, new String[]{Calendars._ID},
                    Calendars.VISIBLE + "=1 AND " + Calendars.CALENDAR_ACCESS_LEVEL + ">=" + Calendars.CAL_ACCESS_CONTRIBUTOR,
                    null, "_id")) {
                while (c != null && c.moveToNext()) writable.add(c.getLong(0));
            }
            if (!writable.isEmpty()) target = writable.iterator().next();
            String[] fields = {Instances.EVENT_ID, Events.CALENDAR_ID, Events.TITLE, Events.DESCRIPTION,
                    Events.ALL_DAY, Instances.BEGIN, Instances.END, Events.EVENT_COLOR,
                    Events.RRULE, Events.RDATE};
            // Include the UTC boundaries of all-day events in every time zone.
            long begin = first.minusDays(1).toEpochDay() * 86400000L;
            long end = until.plusDays(1).toEpochDay() * 86400000L;
            try (Cursor c = Instances.query(resolver, fields, begin, end)) {
                if (c != null) collect(c, rows, first, until, false);
            }
        }
        rows.sort(Comparator.comparingLong(Entry::start));
        return rows;
    }

    private void collect(Cursor c, List<Entry> rows, LocalDate first, LocalDate until, boolean own) {
        while (c.moveToNext()) {
            long calendar = c.getLong(1);
            boolean editable = own || (writable.contains(calendar) && c.isNull(8) && c.isNull(9));
            Entry e = new Entry(c.getLong(0), calendar, c.getString(2), c.getString(3),
                    c.getInt(4) != 0, c.getLong(5), c.getLong(6),
                    c.isNull(7) ? 0xff006c61 : c.getInt(7), editable);
            if (e.overlaps(first, until)) rows.add(e);
        }
    }

    boolean write(Entry e, boolean delete) {
        ContentValues v = new ContentValues();
        v.put(Events.TITLE, e.title());
        v.put(Events.DESCRIPTION, e.description());
        v.put(Events.ALL_DAY, e.allDay() ? 1 : 0);
        v.put(Events.DTSTART, e.start());
        v.put(Events.DTEND, e.end());
        v.put(Events.EVENT_TIMEZONE, e.allDay() ? "UTC" : e.zone().getId());
        v.put(Events.EVENT_COLOR, e.color());
        if (e.id() == 0) v.put(Events.CALENDAR_ID, e.calendar());
        if (e.calendar() == 0) {
            String[] args = {Long.toString(e.id())};
            if (delete) return local.delete("events", "_id=?", args) == 1;
            if (e.id() == 0) return local.insertOrThrow("events", null, v) > 0;
            return local.update("events", v, "_id=?", args) == 1;
        }
        var uri = ContentUris.withAppendedId(Events.CONTENT_URI, e.id());
        if (delete) return resolver.delete(uri, null, null) == 1;
        if (e.id() == 0) return resolver.insert(Events.CONTENT_URI, v) != null;
        return resolver.update(uri, v, null, null) == 1;
    }
}
