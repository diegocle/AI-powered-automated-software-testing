package cattegoria1.complessitaModerata;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PrimesTestAi3 {

    @Test
    void isPrimeTest() {
        assertTrue(Primes.isPrime(2));
        assertTrue(Primes.isPrime(3));
        assertTrue(Primes.isPrime(17));
        assertTrue(Primes.isPrime(101));

        assertFalse(Primes.isPrime(1));
        assertFalse(Primes.isPrime(4));
        assertFalse(Primes.isPrime(6));
        assertFalse(Primes.isPrime(8));
        assertFalse(Primes.isPrime(9));
        assertFalse(Primes.isPrime(10));

        // Test per il valore massimo di int
        assertTrue(Primes.isPrime(Integer.MAX_VALUE));

        // Test per il valore minimo di int
        assertFalse(Primes.isPrime(Integer.MIN_VALUE));
    }

    @Test
    void nextPrimeTest() {
        assertEquals(2, Primes.nextPrime(0));
        assertEquals(2, Primes.nextPrime(1));
        assertEquals(2, Primes.nextPrime(2));
        assertEquals(3, Primes.nextPrime(3));
        assertEquals(5, Primes.nextPrime(4));
        assertEquals(7, Primes.nextPrime(6));
        assertEquals(7, Primes.nextPrime(7));
        assertEquals(11, Primes.nextPrime(10));
        assertEquals(13, Primes.nextPrime(12));

        assertThrows(IllegalArgumentException.class, () -> Primes.nextPrime(-1));

        // Test per il valore massimo di int
        assertEquals(Integer.MAX_VALUE, Primes.nextPrime(Integer.MAX_VALUE - 1));
        //aggiunti
        assertEquals(Integer.MAX_VALUE, Primes.nextPrime(Integer.MAX_VALUE - 2));
        assertEquals(Integer.MAX_VALUE, Primes.nextPrime(Integer.MAX_VALUE - 10));
        assertEquals(Integer.MAX_VALUE, Primes.nextPrime(Integer.MAX_VALUE));

        // Test per il valore minimo di int
        assertThrows(IllegalArgumentException.class, () -> Primes.nextPrime(Integer.MIN_VALUE));

        // Test per i numeri multipli di 3
        assertEquals(3, Primes.nextPrime(3));
        assertEquals(7, Primes.nextPrime(6));
        assertEquals(11, Primes.nextPrime(9));
        assertEquals(13, Primes.nextPrime(12));
        assertEquals(17, Primes.nextPrime(15));

        // Test per n % 3 == 1
        assertEquals(5, Primes.nextPrime(5));
        assertEquals(17, Primes.nextPrime(14));

        // Test per n % 3 == 2
        assertEquals(7, Primes.nextPrime(7));
        assertEquals(13, Primes.nextPrime(13));

        //aggiunti
        // Test per numeri molto piccoli
        assertEquals(2, Primes.nextPrime(1));

        // Test per numeri primi
        assertEquals(11, Primes.nextPrime(11));
        assertEquals(17, Primes.nextPrime(17));
        assertEquals(19, Primes.nextPrime(19));

        // Test per numeri composti
        assertEquals(5, Primes.nextPrime(4));
        assertEquals(11, Primes.nextPrime(8));
        assertEquals(13, Primes.nextPrime(12));
        assertEquals(19, Primes.nextPrime(18));
        assertEquals(29, Primes.nextPrime(24));




    }



    @Test
    void primeFactorsTest() {
        List<Integer> factors = Primes.primeFactors(12);
        assertEquals(3, factors.size());
        assertTrue(factors.contains(2));
        assertTrue(factors.contains(3));

        factors = Primes.primeFactors(27);
        assertEquals(3, factors.size());
        assertTrue(factors.contains(3));
        assertTrue(factors.contains(3));

        factors = Primes.primeFactors(17);
        assertEquals(1, factors.size());
        assertTrue(factors.contains(17));

        // Test per il valore massimo di int
        List<Integer> factorsMax = Primes.primeFactors(Integer.MAX_VALUE);
        assertEquals(1, factorsMax.size());
        assertTrue(factorsMax.contains(Integer.MAX_VALUE));

        assertThrows(IllegalArgumentException.class, () -> Primes.primeFactors(1));
    }
}