package part2;

import java.math.BigDecimal;

public class Product extends Money {
    private final String name;

    public Product(String name, long whole, int cents, String currency) {
        super(whole, cents, currency);
        this.name = name;
    }

    public void reducePrice(Money discount) {
        if (!getCurrency().equals(discount.getCurrency()))
            throw new IllegalArgumentException("Валюты различаются");
        BigDecimal price = amount().subtract(discount.amount());
        if (price.signum() < 0) throw new IllegalArgumentException("Скидка больше цены");
        setWhole(price.longValue());
        setCents(price.remainder(BigDecimal.ONE).movePointRight(2).intValueExact());
    }

    @Override public String toString() { return name + " — " + super.toString(); }
}
