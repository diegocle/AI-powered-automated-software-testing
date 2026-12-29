package classiProva;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class CalcolatriceTest {
    @Test
    public void testAddizione() {
        assertEquals(3.0, Calcolatrice.addizione(1.0, 2.0), 0.0);
        assertEquals(-1.0, Calcolatrice.addizione(-2.0, 1.0), 0.0);
        assertEquals(0.0, Calcolatrice.addizione(0.0, 0.0), 0.0);
    }
    @Test
    public void testSottrazione() {
        assertEquals(1.0, Calcolatrice.sottrazione(2.0, 1.0), 0.0);
        assertEquals(3.0, Calcolatrice.sottrazione(4.0, 1.0), 0.0);
        assertEquals(-2.0, Calcolatrice.sottrazione(0.0, 2.0), 0.0);
    }
    @Test
    public void testMoltiplicazione() {
        assertEquals(2.0, Calcolatrice.moltiplicazione(1.0, 2.0), 0.0);
        assertEquals(-2.0, Calcolatrice.moltiplicazione(-1.0, 2.0), 0.0);
        assertEquals(0.0, Calcolatrice.moltiplicazione(0.0, 0.0), 0.0);
    }
    @Test
    public void testDivisione() {
        assertEquals(2.0, Calcolatrice.divisione(4.0, 2.0), 0.0);
        assertEquals(-2.0, Calcolatrice.divisione(-4.0, 2.0), 0.0);
        assertEquals(Double.NaN, Calcolatrice.divisione(4.0, 0.0));
    }

}