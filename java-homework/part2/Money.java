package part2;

import java.math.BigDecimal;

public class Money {
    private long whole;
    private int cents;
    private final String currency;

    public Money(long whole, int cents, String currency) {
        this.currency = currency;
        setWhole(whole);
        setCents(cents);
    }

    public long getWhole() { return whole; }
    public int getCents() { return cents; }
    public String getCurrency() { return currency; }

    public final void setWhole(long value) {
        if (value < 0) throw new IllegalArgumentException("Отрицательная сумма");
        whole = value;
    }

    public final void setCents(int value) {
        if (value < 0 || value > 99) throw new IllegalArgumentException("Допустимо от 0 до 99");
        cents = value;
    }

    public BigDecimal amount() {
        return BigDecimal.valueOf(whole).add(BigDecimal.valueOf(cents, 2));
    }

    public void print() { System.out.println(this); }

    @Override public String toString() { return amount().toPlainString() + " " + currency; }
}
