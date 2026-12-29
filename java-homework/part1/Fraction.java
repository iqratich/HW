package part1;

import java.math.BigInteger;
import java.util.Scanner;

public final class Fraction {
    private BigInteger numerator, denominator;

    public Fraction() { this(0); }
    public Fraction(long whole) { this(whole, 1); }
    public Fraction(long n, long d) {
        this(BigInteger.valueOf(n), BigInteger.valueOf(d));
    }

    private Fraction(BigInteger n, BigInteger d) { input(n, d); }

    public void input(BigInteger n, BigInteger d) {
        if (d.signum() == 0) throw new ArithmeticException("Знаменатель равен нулю");
        BigInteger divisor = n.gcd(d);
        if (d.signum() < 0) divisor = divisor.negate();
        numerator = n.divide(divisor);
        denominator = d.divide(divisor);
    }

    public void input(Scanner in) {
        System.out.println("Числитель и знаменатель");
        input(in.nextBigInteger(), in.nextBigInteger());
    }

    public BigInteger getNumerator() { return numerator; }
    public BigInteger getDenominator() { return denominator; }

    public Fraction add(Fraction b) {
        return new Fraction(numerator.multiply(b.denominator).add(b.numerator.multiply(denominator)),
                denominator.multiply(b.denominator));
    }

    public Fraction subtract(Fraction b) {
        return add(new Fraction(b.numerator.negate(), b.denominator));
    }

    public Fraction multiply(Fraction b) {
        return new Fraction(numerator.multiply(b.numerator), denominator.multiply(b.denominator));
    }

    public Fraction divide(Fraction b) {
        return multiply(new Fraction(b.denominator, b.numerator));
    }

    public Fraction add(long n) { return add(new Fraction(n)); }
    public Fraction subtract(long n) { return subtract(new Fraction(n)); }
    public Fraction multiply(long n) { return multiply(new Fraction(n)); }
    public Fraction divide(long n) { return divide(new Fraction(n)); }

    public void print() { System.out.println(this); }

    @Override public String toString() { return numerator + "/" + denominator; }
}
