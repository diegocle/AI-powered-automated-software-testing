package classiProva;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class SommatoreArrayTest {

    @Test
    void testSommaArrayNullo() {
        int[] array = null;
        int result = SommatoreArray.sommaArray(array);
        assertEquals(0, result);
    }

    @Test
    void testSommaArrayVuoto() {
        int[] array = {};
        int result = SommatoreArray.sommaArray(array);
        assertEquals(0, result);
    }

    @Test
    void testSommaArraySingoloElemento() {
        int[] array = {5};
        int result = SommatoreArray.sommaArray(array);
        assertEquals(5, result);
    }

    @Test
    void testSommaArrayMultipliElementi() {
        int[] array = {1, 2, 3, 4, 5};
        int result = SommatoreArray.sommaArray(array);
        assertEquals(15, result);
    }
}