package lesson03.task4;

import java.math.BigInteger;
import java.util.*;
import static lesson03.task4.Main.*;

public class Fraction {
    private BigInteger numerator = BigInteger.ZERO;
    private BigInteger denominator = BigInteger.ONE;

    Fraction() {}

    Fraction(BigInteger n, BigInteger d) {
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
        setNumerator(new BigInteger(ask("Числитель")));
        setDenominator(new BigInteger(ask("Знаменатель")));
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
}
