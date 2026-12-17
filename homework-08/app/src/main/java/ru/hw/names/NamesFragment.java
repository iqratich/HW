package ru.hw.names;

import android.app.Fragment;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.GridView;

public class NamesFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle state) {
        View root = inflater.inflate(R.layout.names, container, false);
        GridView grid = root.findViewById(R.id.grid);
        MainActivity activity = (MainActivity) getActivity();
        grid.setAdapter(new ArrayAdapter<>(activity, R.layout.cell, activity.getNames()));
        grid.setOnScrollListener(new CellAnimation());
        grid.setOnItemClickListener((parent, view, position, id) -> {
            NameModel selected = (NameModel) parent.getItemAtPosition(position);
            grid.setEnabled(false);
            getFragmentManager().beginTransaction()
                    .setCustomAnimations(R.animator.from_right, R.animator.to_left,
                            R.animator.from_left, R.animator.to_right)
                    .replace(R.id.content, DetailsFragment.forName(selected.name))
                    .addToBackStack(null)
                    .commit();
        });
        return root;
    }
}
