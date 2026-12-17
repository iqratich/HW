package ru.hw.names;

import android.app.Fragment;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class DetailsFragment extends Fragment {
    private static final String NAME = "name";

    static DetailsFragment forName(String name) {
        Bundle args = new Bundle();
        args.putString(NAME, name);
        DetailsFragment fragment = new DetailsFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle state) {
        View root = inflater.inflate(R.layout.details, container, false);
        MainActivity activity = (MainActivity) getActivity();
        NameModel model = activity.findByName(getArguments().getString(NAME));
        TextView name = root.findViewById(R.id.name);
        TextView days = root.findViewById(R.id.days);
        TextView meaning = root.findViewById(R.id.meaning);
        name.setText(model.name);
        days.setText(getString(R.string.days, model.days));
        meaning.setText(model.meaning);
        return root;
    }
}
