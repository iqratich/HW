package ru.hw.names;

import android.view.View;
import android.widget.AbsListView;

final class CellAnimation implements AbsListView.OnScrollListener {
    private int start;
    private int end;

    @Override
    public void onScrollStateChanged(AbsListView grid, int state) {
    }

    @Override
    public void onScroll(AbsListView grid, int first, int count, int total) {
        if (count == 0) {
            return;
        }
        // GridView повторно использует ячейки. Анимируем только новые позиции.
        for (int i = 0; i < count; i++) {
            int position = first + i;
            if (position >= start && position < end) {
                continue;
            }
            View cell = grid.getChildAt(i);
            cell.animate().cancel();
            cell.setAlpha(0f);
            cell.setTranslationY(cell.getHeight() * (position < start ? -0.22f : 0.22f));
            cell.animate().alpha(1f).translationY(0f).setDuration(220).start();
        }
        start = first;
        end = first + count;
    }
}
