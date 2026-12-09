package ru.hw.people;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.time.LocalDate;
import java.util.List;

final class UserAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final List<UserModel> users;
    private final LocalDate today;

    UserAdapter(Context context, List<UserModel> users, LocalDate today) {
        inflater = LayoutInflater.from(context);
        this.users = users;
        this.today = today;
    }

    @Override public int getCount() { return users.size(); }
    @Override public UserModel getItem(int position) { return users.get(position); }
    @Override public long getItemId(int position) { return position; }
    @Override public boolean isEnabled(int position) { return false; }
    @Override public boolean areAllItemsEnabled() { return false; }

    @Override
    public View getView(int position, View row, ViewGroup parent) {
        RowViews views;
        if (row == null) {
            row = inflater.inflate(R.layout.user_row, parent, false);
            views = new RowViews(row);
            row.setTag(views);
        } else {
            views = (RowViews) row.getTag();
        }
        UserModel user = getItem(position);
        Context context = row.getContext();
        int age = user.ageAt(today);
        views.avatar.setImageResource(user.avatarResource);
        views.name.setText(context.getString(R.string.full_name, user.firstName, user.lastName));
        views.location.setText(context.getString(R.string.location, user.country, user.city));
        views.age.setText(context.getResources().getQuantityString(R.plurals.age, age, age));
        return row;
    }

    private static final class RowViews {
        final ImageView avatar;
        final TextView name;
        final TextView location;
        final TextView age;

        RowViews(View row) {
            avatar = row.findViewById(R.id.avatar);
            name = row.findViewById(R.id.full_name);
            location = row.findViewById(R.id.location);
            age = row.findViewById(R.id.age);
        }
    }
}
