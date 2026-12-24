package lesson05.task4;

import java.math.BigInteger;
import java.util.*;
import static lesson05.task4.Main.*;

public class Fraction {
    private BigInteger numerator = BigInteger.ZERO;
    private BigInteger denominator = BigInteger.ONE;

    public Fraction() {}

    public Fraction(long n) { this(n, 1); }

    public Fraction(long n, long d) {
        this(BigInteger.valueOf(n), BigInteger.valueOf(d));
    }

    public Fraction(BigInteger n, BigInteger d) {
        setDenominator(d);
        BigInteger gcd = n.gcd(d);
        numerator = n.divide(gcd);
        denominator = d.divide(gcd);
        if (denominator.signum() < 0) {
            numerator = numerator.negate();
            denominator = denominator.negate();
        }
    }

    public BigInteger getNumerator() { return numerator; }
    public BigInteger getDenominator() { return denominator; }
    public void setNumerator(BigInteger n) { numerator = n; }
    public void setDenominator(BigInteger d) {
        if (d.signum() == 0) throw new IllegalArgumentException("Нулевой знаменатель");
        denominator = d;
    }

    public void input() {
        input(new BigInteger(ask("Числитель")), new BigInteger(ask("Знаменатель")));
    }

    public void input(BigInteger n, BigInteger d) {
        Fraction reduced = new Fraction(n, d);
        numerator = reduced.numerator;
        denominator = reduced.denominator;
    }

    public void print() { System.out.println(this); }

    @Override
    public String toString() { return numerator + "/" + denominator; }

    public Fraction add(Fraction b) {
        BigInteger n = numerator.multiply(b.denominator).add(b.numerator.multiply(denominator));
        return new Fraction(n, denominator.multiply(b.denominator));
    }

    public Fraction subtract(Fraction b) {
        BigInteger n = numerator.multiply(b.denominator).subtract(b.numerator.multiply(denominator));
        return new Fraction(n, denominator.multiply(b.denominator));
    }

    public Fraction multiply(Fraction b) {
        return new Fraction(numerator.multiply(b.numerator), denominator.multiply(b.denominator));
    }

    public Fraction divide(Fraction b) {
        if (b.numerator.signum() == 0) throw new ArithmeticException("Деление на ноль");
        return new Fraction(numerator.multiply(b.denominator), denominator.multiply(b.numerator));
    }

    public Fraction add(long n) { return add(new Fraction(n)); }
    public Fraction subtract(long n) { return subtract(new Fraction(n)); }
    public Fraction multiply(long n) { return multiply(new Fraction(n)); }
    public Fraction divide(long n) { return divide(new Fraction(n)); }
}
