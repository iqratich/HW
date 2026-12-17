package ru.hw.names;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/** Смещение в долях ширины страницы для ObjectAnimator. */
public class SlidePage extends FrameLayout {
    private float offset;

    public SlidePage(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public void setOffset(float offset) {
        this.offset = offset;
        setTranslationX(offset * getWidth());
    }

    @Override
    protected void onSizeChanged(int width, int height, int oldWidth, int oldHeight) {
        super.onSizeChanged(width, height, oldWidth, oldHeight);
        setTranslationX(offset * width);
    }
}
