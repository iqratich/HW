package part2;

import java.util.Arrays;

public class Array implements IMath, ISort {
    private final int[] values;

    public Array(int... values) {
        if (values.length == 0) throw new IllegalArgumentException("Пустой массив");
        this.values = values.clone();
    }

    @Override public int Max() { return Arrays.stream(values).max().orElseThrow(); }
    @Override public int Min() { return Arrays.stream(values).min().orElseThrow(); }
    @Override public float Avg() { return (float) Arrays.stream(values).average().orElseThrow(); }

    @Override public void SortAsc() { Arrays.sort(values); }

    @Override public void SortDesc() {
        SortAsc();
        for (int i = 0, j = values.length - 1; i < j; i++, j--) {
            int temp = values[i];
            values[i] = values[j];
            values[j] = temp;
        }
    }

    public int[] toArray() { return values.clone(); }
    @Override public String toString() { return Arrays.toString(values); }
}
