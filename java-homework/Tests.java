import java.util.Arrays;
import part1.Fraction;
import part2.*;

public class Tests {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }

    public static void main(String[] args) {
        Fraction f = new Fraction(-2, -4);
        check(f.add(1).toString().equals("3/2"));
        check(f.subtract(new Fraction(1, 3)).toString().equals("1/6"));
        check(f.multiply(4).toString().equals("2/1"));
        check(f.divide(new Fraction(3, 5)).toString().equals("5/6"));
        try {
            f.divide(0);
            throw new AssertionError();
        } catch (ArithmeticException expected) {
            check(f.toString().equals("1/2"));
        }

        Product p = new Product("Чай", 10, 20, "EUR");
        p.reducePrice(new Money(1, 50, "EUR"));
        check(p.getWhole() == 8 && p.getCents() == 70);
        try {
            p.reducePrice(new Money(9, 0, "EUR"));
            throw new AssertionError();
        } catch (IllegalArgumentException expected) {
            check(p.getWhole() == 8 && p.getCents() == 70);
        }

        Array a = new Array(4, -2, 0, 4);
        IMath math = a;
        check(math.Max() == 4 && math.Min() == -2 && math.Avg() == 1.5f);
        ISort sorter = a;
        sorter.SortAsc();
        check(Arrays.equals(a.toArray(), new int[]{-2, 0, 4, 4}));
        sorter.SortDesc();
        check(Arrays.equals(a.toArray(), new int[]{4, 4, 0, -2}));
        int[] numbers = {8, 3, -1};
        module01.Main.sort(numbers, false);
        check(Arrays.equals(numbers, new int[]{8, 3, -1}));
        module01.Main.sort(numbers, true);
        check(Arrays.equals(numbers, new int[]{-1, 3, 8}));
        System.out.println("Все проверки пройдены");
    }
}
