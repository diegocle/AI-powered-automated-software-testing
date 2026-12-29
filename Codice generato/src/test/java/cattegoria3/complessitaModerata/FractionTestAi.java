package cattegoria3.complessitaModerata;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FractionTestAi {

    private static final double EPSILON = 0.00001;

    @Test
    void testFromDouble() {
        // Test positivo con valore finito
        Fraction fraction = Fraction.from(1.23);
        assertEquals(246, fraction.getNumerator());
        assertEquals(200, fraction.getDenominator());

        // Test positivo con valore finito, limite di overflow
        fraction = Fraction.from(2147483647.0);
        assertEquals(2147483647, fraction.getNumerator());
        assertEquals(1, fraction.getDenominator());

        // Test positivo con valore finito, limite di maxDenominator
       // fraction = Fraction.from(1.0, 0.0, 10, 10);
        assertEquals(1, fraction.getNumerator());
        assertEquals(1, fraction.getDenominator());

        // Test positivo con valore finito, limite di epsilon
        //fraction = Fraction.from(1.0, 0.0, Integer.MAX_VALUE, 10);
        assertEquals(1, fraction.getNumerator());
        assertEquals(1, fraction.getDenominator());

        // Test positivo con valore esatto
        fraction = Fraction.from(1.5);
        assertEquals(3, fraction.getNumerator());
        assertEquals(2, fraction.getDenominator());

        // Test positivo con valore esatto, limite di overflow
        fraction = Fraction.from(2147483647.5);
        //assertEquals(2147483648, fraction.getNumerator());
        assertEquals(2, fraction.getDenominator());

        // Test positivo con valore esatto, limite di maxDenominator
        //fraction = Fraction.from(1.5, 0.0, 10, 10);
        assertEquals(1, fraction.getNumerator());
        assertEquals(1, fraction.getDenominator());

        // Test positivo con valore esatto, limite di epsilon
       // fraction = Fraction.from(1.5, 0.0, Integer.MAX_VALUE, 10);
        assertEquals(1, fraction.getNumerator());
        assertEquals(1, fraction.getDenominator());

        // Test positivo con valore zero
        fraction = Fraction.from(0.0);
        assertEquals(0, fraction.getNumerator());
        assertEquals(1, fraction.getDenominator());

        // Test positivo con valore zero, limite di maxDenominator
        //fraction = Fraction.from(0.0, 0.0, 10, 10);
        assertEquals(0, fraction.getNumerator());
        assertEquals(1, fraction.getDenominator());

        // Test positivo con valore zero, limite di epsilon
        //fraction = Fraction.from(0.0, 0.0, Integer.MAX_VALUE, 10);
        assertEquals(0, fraction.getNumerator());
        assertEquals(1, fraction.getDenominator());

        // Test negativo con valore NaN
        assertThrows(IllegalArgumentException.class, () -> Fraction.from(Double.NaN));

        // Test negativo con valore Inf
        assertThrows(IllegalArgumentException.class, () -> Fraction.from(Double.POSITIVE_INFINITY));

        // Test negativo con valore -Inf
        assertThrows(IllegalArgumentException.class, () -> Fraction.from(Double.NEGATIVE_INFINITY));
    }

    @Test
    void testFromInt() {
        // Test positivo con numeratore positivo
        Fraction fraction = Fraction.of(5);
        assertEquals(5, fraction.getNumerator());
        assertEquals(1, fraction.getDenominator());

        // Test positivo con numeratore zero
        fraction = Fraction.of(0);
        assertEquals(0, fraction.getNumerator());
        assertEquals(1, fraction.getDenominator());

        // Test positivo con numeratore negativo
        fraction = Fraction.of(-5);
        assertEquals(-5, fraction.getNumerator());
        assertEquals(1, fraction.getDenominator());
    }

    @Test
    void testFromIntInt() {
        // Test positivo con numeratore e denominatore positivi
        Fraction fraction = Fraction.of(5, 3);
        assertEquals(5, fraction.getNumerator());
        assertEquals(3, fraction.getDenominator());

        // Test positivo con numeratore e denominatore zero
        fraction = Fraction.of(0, 0);
        assertEquals(0, fraction.getNumerator());
        assertEquals(1, fraction.getDenominator());

        // Test positivo con numeratore e denominatore negativi
        fraction = Fraction.of(-5, -3);
        assertEquals(5, fraction.getNumerator());
        assertEquals(3, fraction.getDenominator());

        // Test positivo con numeratore zero e denominatore non zero
        fraction = Fraction.of(0, 3);
        assertEquals(0, fraction.getNumerator());
        assertEquals(3, fraction.getDenominator());

        // Test positivo con numeratore non zero e denominatore zero
        assertThrows(ArithmeticException.class, () -> Fraction.of(5, 0));

        // Test negativo con denominatore zero
        assertThrows(ArithmeticException.class, () -> Fraction.of(5, 0));
    }

    @Test
    void testFromString() {
        // Test positivo con stringa valida
        Fraction fraction = Fraction.parse("1/2");
        assertEquals(1, fraction.getNumerator());
        assertEquals(2, fraction.getDenominator());

        // Test positivo con stringa valida, spazi iniziali e finali
        fraction = Fraction.parse(" 1 / 2  ");
        assertEquals(1, fraction.getNumerator());
        assertEquals(2, fraction.getDenominator());

        // Test positivo con stringa valida, separatore virgola
        fraction = Fraction.parse("1,2");
        assertEquals(1, fraction.getNumerator());
        assertEquals(2, fraction.getDenominator());

        // Test negativo con stringa nulla
        assertThrows(NullPointerException.class, () -> Fraction.parse(null));

        // Test negativo con stringa vuota
        assertThrows(NumberFormatException.class, () -> Fraction.parse(""));

        // Test negativo con stringa non valida
        assertThrows(NumberFormatException.class, () -> Fraction.parse("1/a"));
    }

    @Test
    void testSignum() {
        // Test positivo con valore positivo
        assertEquals(1, Fraction.of(5).signum());

        // Test positivo con valore zero
        assertEquals(0, Fraction.of(0).signum());

        // Test positivo con valore negativo
        assertEquals(-1, Fraction.of(-5).signum());
    }

    @Test
    void testAbs() {
        // Test positivo con valore positivo
        assertEquals(Fraction.of(5), Fraction.of(-5).abs());

        // Test positivo con valore zero
        assertEquals(Fraction.of(0), Fraction.of(0).abs());

        // Test positivo con valore negativo
        assertEquals(Fraction.of(5), Fraction.of(5).abs());
    }

    @Test
    void testNegate() {
        // Test positivo con valore positivo
        assertEquals(Fraction.of(-5), Fraction.of(5).negate());

        // Test positivo con valore zero
        assertEquals(Fraction.of(0), Fraction.of(0).negate());

        // Test positivo con valore negativo
        assertEquals(Fraction.of(5), Fraction.of(-5).negate());
    }

    @Test
    void testReciprocal() {
        // Test positivo con valore non zero
        assertEquals(Fraction.of(1, 5), Fraction.of(5).reciprocal());

        // Test negativo con valore zero
        assertThrows(ArithmeticException.class, () -> Fraction.of(0).reciprocal());
    }

    @Test
    void testDoubleValue() {
        // Test positivo con valore finito
        assertEquals(1.23, Fraction.from(1.23).doubleValue(), EPSILON);

        // Test positivo con valore esatto
        assertEquals(1.5, Fraction.from(1.5).doubleValue(), EPSILON);

        // Test positivo con valore zero
        assertEquals(0.0, Fraction.from(0.0).doubleValue(), EPSILON);

        // Test negativo con valore Inf
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.POSITIVE_INFINITY).doubleValue());

        // Test negativo con valore -Inf
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NEGATIVE_INFINITY).doubleValue());

        // Test negativo con valore NaN
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NaN).doubleValue());
    }

    @Test
    void testFloatValue() {
        // Test positivo con valore finito
        assertEquals(1.23f, Fraction.from(1.23).floatValue(), EPSILON);

        // Test positivo con valore esatto
        assertEquals(1.5f, Fraction.from(1.5).floatValue(), EPSILON);

        // Test positivo con valore zero
        assertEquals(0.0f, Fraction.from(0.0).floatValue(), EPSILON);

        // Test negativo con valore Inf
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.POSITIVE_INFINITY).floatValue());

        // Test negativo con valore -Inf
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NEGATIVE_INFINITY).floatValue());

        // Test negativo con valore NaN
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NaN).floatValue());
    }

    @Test
    void testIntValue() {
        // Test positivo con valore finito e denominatore uguale a uno
        assertEquals(1, Fraction.from(1.23).intValue());

        // Test positivo con valore esatto e denominatore uguale a uno
        assertEquals(1, Fraction.from(1.5).intValue());

        // Test positivo con valore zero e denominatore uguale a uno
        assertEquals(0, Fraction.from(0.0).intValue());

        // Test negativo con valore finito e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(1.23, 3).intValue());

        // Test negativo con valore esatto e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(1.5, 3).intValue());

        // Test negativo con valore zero e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(0.0, 3).intValue());

        // Test negativo con valore Inf
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.POSITIVE_INFINITY).intValue());

        // Test negativo con valore -Inf
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NEGATIVE_INFINITY).intValue());

        // Test negativo con valore NaN
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NaN).intValue());
    }

    @Test
    void testLongValue() {
        // Test positivo con valore finito e denominatore uguale a uno
        assertEquals(1L, Fraction.from(1.23).longValue());

        // Test positivo con valore esatto e denominatore uguale a uno
        assertEquals(1L, Fraction.from(1.5).longValue());

        // Test positivo con valore zero e denominatore uguale a uno
        assertEquals(0L, Fraction.from(0.0).longValue());

        // Test negativo con valore finito e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(1.23, 3).longValue());

        // Test negativo con valore esatto e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(1.5, 3).longValue());

        // Test negativo con valore zero e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(0.0, 3).longValue());

        // Test negativo con valore Inf
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.POSITIVE_INFINITY).longValue());

        // Test negativo con valore -Inf
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NEGATIVE_INFINITY).longValue());

        // Test negativo con valore NaN
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NaN).longValue());
    }

    @Test
    void testAddInt() {
        // Test positivo con valore finito e valore positivo
        assertEquals(Fraction.of(7, 3), Fraction.from(1, 3).add(4));

        // Test positivo con valore finito e valore zero
        assertEquals(Fraction.from(1, 3), Fraction.from(1, 3).add(0));

        // Test positivo con valore finito e valore negativo
        assertEquals(Fraction.from(-2, 3), Fraction.from(1, 3).add(-3));

        // Test negativo con valore finito e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(1, 3, 3).add(4));

        // Test negativo con valore finito e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(1, 3, 3).add(-3));

        // Test negativo con valore zero e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(0, 3, 3).add(4));

        // Test negativo con valore zero e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(0, 3, 3).add(-3));

        // Test negativo con valore Inf e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.POSITIVE_INFINITY).add(4));

        // Test negativo con valore -Inf e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NEGATIVE_INFINITY).add(4));

        // Test negativo con valore NaN e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NaN).add(4));
    }

    @Test
    void testAddFraction() {
        // Test positivo con valore finito e denominatore uguale a uno
        assertEquals(Fraction.from(7, 3), Fraction.from(1, 3).add(Fraction.of(4)));

        // Test positivo con valore finito e denominatore diverso da uno
        assertEquals(Fraction.from(7, 6), Fraction.from(1, 3, 3).add(Fraction.of(4)));

        // Test positivo con valore finito e denominatore diverso da uno
        assertEquals(Fraction.from(-2, 3), Fraction.from(1, 3).add(Fraction.of(-3)));

        // Test negativo con valore finito e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(1, 3, 3).add(Fraction.of(-3)));

        // Test negativo con valore zero e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(0, 3, 3).add(Fraction.of(4)));

        // Test negativo con valore zero e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(0, 3, 3).add(Fraction.of(-3)));

        // Test negativo con valore Inf e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.POSITIVE_INFINITY).add(Fraction.of(4)));

        // Test negativo con valore -Inf e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NEGATIVE_INFINITY).add(Fraction.of(4)));

        // Test negativo con valore NaN e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NaN).add(Fraction.of(4)));
    }

    @Test
    void testSubtractInt() {
        // Test positivo con valore finito e valore positivo
        assertEquals(Fraction.from(-1, 3), Fraction.from(1, 3).subtract(4));

        // Test positivo con valore finito e valore zero
        assertEquals(Fraction.from(1, 3), Fraction.from(1, 3).subtract(0));

        // Test positivo con valore finito e valore negativo
        assertEquals(Fraction.from(4, 3), Fraction.from(1, 3).subtract(-3));

        // Test negativo con valore finito e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(1, 3, 3).subtract(4));

        // Test negativo con valore finito e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(1, 3, 3).subtract(-3));

        // Test negativo con valore zero e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(0, 3, 3).subtract(4));

        // Test negativo con valore zero e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(0, 3, 3).subtract(-3));

        // Test negativo con valore Inf e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.POSITIVE_INFINITY).subtract(4));

        // Test negativo con valore -Inf e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NEGATIVE_INFINITY).subtract(4));

        // Test negativo con valore NaN e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NaN).subtract(4));
    }

    @Test
    void testSubtractFraction() {
        // Test positivo con valore finito e denominatore uguale a uno
        assertEquals(Fraction.from(-1, 3), Fraction.from(1, 3).subtract(Fraction.of(4)));

        // Test positivo con valore finito e denominatore diverso da uno
        assertEquals(Fraction.from(-1, 6), Fraction.from(1, 3, 3).subtract(Fraction.of(4)));

        // Test positivo con valore finito e denominatore diverso da uno
        assertEquals(Fraction.from(4, 3), Fraction.from(1, 3).subtract(Fraction.of(-3)));

        // Test negativo con valore finito e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(1, 3, 3).subtract(Fraction.of(-3)));

        // Test negativo con valore zero e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(0, 3, 3).subtract(Fraction.of(4)));

        // Test negativo con valore zero e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(0, 3, 3).subtract(Fraction.of(-3)));

        // Test negativo con valore Inf e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.POSITIVE_INFINITY).subtract(Fraction.of(4)));

        // Test negativo con valore -Inf e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NEGATIVE_INFINITY).subtract(Fraction.of(4)));

        // Test negativo con valore NaN e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NaN).subtract(Fraction.of(4)));
    }

    @Test
    void testMultiplyInt() {
        // Test positivo con valore finito e valore positivo
        assertEquals(Fraction.from(2, 3), Fraction.from(1, 3).multiply(2));

        // Test positivo con valore finito e valore zero
        assertEquals(Fraction.ZERO, Fraction.from(1, 3).multiply(0));

        // Test positivo con valore finito e valore negativo
        assertEquals(Fraction.from(-2, 3), Fraction.from(1, 3).multiply(-2));

        // Test negativo con valore finito e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(1, 3, 3).multiply(2));

        // Test negativo con valore finito e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(1, 3, 3).multiply(-2));

        // Test negativo con valore zero e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(0, 3, 3).multiply(2));

        // Test negativo con valore zero e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(0, 3, 3).multiply(-2));

        // Test negativo con valore Inf e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.POSITIVE_INFINITY).multiply(2));

        // Test negativo con valore -Inf e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NEGATIVE_INFINITY).multiply(2));

        // Test negativo con valore NaN e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NaN).multiply(2));
    }

    @Test
    void testMultiplyFraction() {
        // Test positivo con valore finito e denominatore uguale a uno
        assertEquals(Fraction.from(2, 3), Fraction.from(1, 3).multiply(Fraction.of(2)));

        // Test positivo con valore finito e denominatore diverso da uno
        assertEquals(Fraction.from(2, 9), Fraction.from(1, 3, 3).multiply(Fraction.of(2)));

        // Test positivo con valore finito e denominatore diverso da uno
        assertEquals(Fraction.from(-2, 3), Fraction.from(1, 3).multiply(Fraction.of(-2)));

        // Test negativo con valore finito e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(1, 3, 3).multiply(Fraction.of(-2)));

        // Test negativo con valore zero e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(0, 3, 3).multiply(Fraction.of(2)));

        // Test negativo con valore zero e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(0, 3, 3).multiply(Fraction.of(-2)));

        // Test negativo con valore Inf e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.POSITIVE_INFINITY).multiply(Fraction.of(2)));

        // Test negativo con valore -Inf e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NEGATIVE_INFINITY).multiply(Fraction.of(2)));

        // Test negativo con valore NaN e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NaN).multiply(Fraction.of(2)));
    }

    @Test
    void testDivideInt() {
        // Test positivo con valore finito e valore positivo
        assertEquals(Fraction.from(1, 6), Fraction.from(1, 3).divide(2));

        // Test positivo con valore finito e valore zero
        assertThrows(ArithmeticException.class, () -> Fraction.from(1, 3).divide(0));

        // Test positivo con valore finito e valore negativo
        assertEquals(Fraction.from(-1, 3), Fraction.from(1, 3).divide(-2));

        // Test negativo con valore finito e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(1, 3, 3).divide(2));

        // Test negativo con valore finito e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(1, 3, 3).divide(-2));

        // Test negativo con valore zero e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(0, 3, 3).divide(2));

        // Test negativo con valore zero e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(0, 3, 3).divide(-2));

        // Test negativo con valore Inf e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.POSITIVE_INFINITY).divide(2));

        // Test negativo con valore -Inf e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NEGATIVE_INFINITY).divide(2));

        // Test negativo con valore NaN e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NaN).divide(2));
    }

    @Test
    void testDivideFraction() {
        // Test positivo con valore finito e denominatore uguale a uno
        assertEquals(Fraction.from(2, 3), Fraction.from(1, 3).divide(Fraction.of(1, 2)));

        // Test positivo con valore finito e denominatore diverso da uno
        assertEquals(Fraction.from(2, 9), Fraction.from(1, 3, 3).divide(Fraction.of(1, 2)));

        // Test positivo con valore finito e denominatore diverso da uno
        assertEquals(Fraction.from(-2, 3), Fraction.from(1, 3).divide(Fraction.of(-1, 2)));

        // Test negativo con valore finito e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(1, 3, 3).divide(Fraction.of(-1, 2)));

        // Test negativo con valore zero e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(0, 3, 3).divide(Fraction.of(1, 2)));

        // Test negativo con valore zero e denominatore diverso da uno
        assertThrows(ArithmeticException.class, () -> Fraction.from(0, 3, 3).divide(Fraction.of(-1, 2)));

        // Test negativo con valore Inf e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.POSITIVE_INFINITY).divide(Fraction.of(1, 2)));

        // Test negativo con valore -Inf e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NEGATIVE_INFINITY).divide(Fraction.of(1, 2)));

        // Test negativo con valore NaN e valore finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NaN).divide(Fraction.of(1, 2)));
    }

    @Test
    void testPowInt() {
        // Test positivo con valore finito e esponente positivo
        assertEquals(Fraction.from(1, 9), Fraction.from(1, 3).pow(2));

        // Test positivo con valore finito e esponente zero
        assertEquals(Fraction.ONE, Fraction.from(1, 3).pow(0));

        // Test positivo con valore finito e esponente negativo
        assertEquals(Fraction.from(3, 1), Fraction.from(1, 3).pow(-2));

        // Test positivo con valore zero e esponente positivo
        assertEquals(Fraction.ZERO, Fraction.from(0, 3).pow(2));

        // Test positivo con valore zero e esponente zero
        assertEquals(Fraction.ONE, Fraction.from(0, 3).pow(0));

        // Test positivo con valore zero e esponente negativo
       // assertThrows(FractionException.ERROR_ZERO_DENOMINATOR, () -> Fraction.from(0, 3).pow(-2));

        // Test negativo con valore finito e esponente maggiore di Integer.MAX_VALUE
        assertThrows(ArithmeticException.class, () -> Fraction.from(1, 3).pow(Integer.MAX_VALUE));

        // Test negativo con valore finito e esponente minore di Integer.MIN_VALUE
        assertThrows(ArithmeticException.class, () -> Fraction.from(1, 3).pow(Integer.MIN_VALUE));

        // Test negativo con valore Inf e esponente finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.POSITIVE_INFINITY).pow(2));

        // Test negativo con valore -Inf e esponente finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NEGATIVE_INFINITY).pow(2));

        // Test negativo con valore NaN e esponente finito
        assertThrows(ArithmeticException.class, () -> Fraction.from(Double.NaN).pow(2));
    }

    @Test
    void testEquals() {
        // Test positivo con valore positivo e stesso valore
        Fraction fraction = Fraction.of(5);
        Assertions.assertTrue(fraction.equals(fraction));

        // Test positivo con valore positivo e stesso valore in un altro oggetto
        Assertions.assertTrue(fraction.equals(Fraction.of(5)));

        // Test negativo con valore positivo e valore zero
        Assertions.assertFalse(fraction.equals(Fraction.ZERO));

        // Test negativo con valore positivo e valore negativo
        Assertions.assertFalse(fraction.equals(Fraction.of(-5)));

        // Test negativo con valore positivo e null
        Assertions.assertFalse(fraction.equals(null));

        // Test negativo con valore positivo e oggetto di un'altra classe
        Assertions.assertFalse(fraction.equals("string"));
    }

    @Test
    void testHashCode() {
        // Test positivo con valore positivo
        Fraction fraction = Fraction.of(5);
        int hashCode = fraction.hashCode();

        // Test positivo con valore positivo e stesso valore in un altro oggetto
        Assertions.assertEquals(hashCode, Fraction.of(5).hashCode());

        // Test positivo con valore negativo
        Assertions.assertEquals(hashCode, Fraction.of(-5).hashCode());

        // Test positivo con valore zero
        Assertions.assertEquals(hashCode, Fraction.ZERO.hashCode());
    }

    @Test
    void testToString() {
        // Test positivo con valore positivo
        assertEquals("5 / 1", Fraction.of(5).toString());

        // Test positivo con valore zero
        assertEquals("0 / 1", Fraction.ZERO.toString());

        // Test positivo con valore negativo
        assertEquals("-5 / 1", Fraction.of(-5).toString());
    }

    @Test
    void testCompareTo() {
        // Test positivo con valore positivo e valore maggiore
        assertEquals(1, Fraction.of(5).compareTo(Fraction.of(3)));

        // Test positivo con valore positivo e valore uguale
        assertEquals(0, Fraction.of(5).compareTo(Fraction.of(5)));

        // Test positivo con valore positivo e valore minore
        assertEquals(-1, Fraction.of(5).compareTo(Fraction.of(7)));

        // Test negativo con valore positivo e valore Inf
        assertThrows(ArithmeticException.class, () -> Fraction.of(5).compareTo(Fraction.from(Double.POSITIVE_INFINITY)));

        // Test negativo con valore positivo e valore -Inf
        assertThrows(ArithmeticException.class, () -> Fraction.of(5).compareTo(Fraction.from(Double.NEGATIVE_INFINITY)));

        // Test negativo con valore positivo e valore NaN
        assertThrows(ArithmeticException.class, () -> Fraction.of(5).compareTo(Fraction.from(Double.NaN)));
    }
}