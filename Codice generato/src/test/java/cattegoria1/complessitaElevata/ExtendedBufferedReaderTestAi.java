package cattegoria1.complessitaElevata;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import static cattegoria1.complessitaElevata.Constants.*;
import java.io.IOException;
import java.io.StringReader;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class ExtendedBufferedReaderTestAi {

    private ExtendedBufferedReader reader;

    @BeforeEach
    void setUp() {
        // Inizializza un nuovo ExtendedBufferedReader
        reader = new ExtendedBufferedReader(new StringReader("Hello, World!\n"));
    }

    @AfterEach
    void tearDown() throws IOException {
        // Chiudi lo stream dopo ogni test
            reader.close();
    }

    // Test per i metodi della classe

    @Test
    void testClose() throws IOException {
        // Chiama il metodo close()
        reader.close();

        // Verifica che il flusso sia chiuso
        Assertions.assertTrue(reader.isClosed());

        // Verifica che l'ultimo carattere letto sia END_OF_STREAM
        Assertions.assertEquals(END_OF_STREAM, reader.getLastChar());
    }

    @Test
    void testGetCurrentLineNumber() throws IOException {
        // Test con una linea vuota
        Assertions.assertEquals(0, reader.getCurrentLineNumber());

        // Test con una linea di testo
        reader.readLine();
        Assertions.assertEquals(1, reader.getCurrentLineNumber());

        // Test con l'inizio di una nuova linea
        reader.read();
        Assertions.assertEquals(1, reader.getCurrentLineNumber());
    }

    @Test
    void testGetLastChar() throws IOException {
        // Test con una linea vuota
        Assertions.assertEquals(UNDEFINED, reader.getLastChar());

        // Test con una linea di testo
        reader.readLine();
        Assertions.assertEquals('!', reader.getLastChar());

        // Test con l'inizio di una nuova linea
        reader.read();
        Assertions.assertEquals(CR, reader.getLastChar());
    }

    @Test
    void testGetPosition() throws IOException {
        // Test con una linea vuota
        Assertions.assertEquals(0, reader.getPosition());

        // Test con una linea di testo
        reader.readLine();
        Assertions.assertEquals(14, reader.getPosition());

        // Test con l'inizio di una nuova linea
        reader.read();
        Assertions.assertEquals(15, reader.getPosition());
    }

    @Test
    void testLookAhead() throws IOException {
        // Test con una linea vuota
        Assertions.assertEquals(UNDEFINED, reader.lookAhead());

        // Test con una linea di testo
        Assertions.assertEquals('H', reader.lookAhead());

        // Test con l'inizio di una nuova linea
        reader.readLine();
        Assertions.assertEquals(CR, reader.lookAhead());
    }

    @Test
    void testLookAheadCharArray() throws IOException {
        // Test con una linea vuota
        char[] buffer = new char[1];
        reader.lookAhead(buffer);
        Assertions.assertEquals(UNDEFINED, buffer[0]);

        // Test con una linea di testo
        reader.readLine();
        buffer = new char[2];
        reader.lookAhead(buffer);
        Assertions.assertEquals('H', buffer[0]);
        Assertions.assertEquals('e', buffer[1]);

        // Test con l'inizio di una nuova linea
        reader.readLine();
        buffer = new char[2];
        reader.lookAhead(buffer);
        Assertions.assertEquals(CR, buffer[0]);
        Assertions.assertEquals(LF, buffer[1]);
    }

    @Test
    void testLookAheadInt() throws IOException {
        // Test con una linea vuota
        char[] buffer = new char[1];
        reader.lookAhead(1);
        reader.read(buffer, 0, 1);
        Assertions.assertEquals(UNDEFINED, buffer[0]);

        // Test con una linea di testo
        reader.readLine();
        reader.lookAhead(2);
        reader.read(buffer, 0, 2);
        Assertions.assertEquals('H', buffer[0]);
        Assertions.assertEquals('e', buffer[1]);

        // Test con l'inizio di una nuova linea
        reader.readLine();
        reader.lookAhead(2);
        reader.read(buffer, 0, 2);
        Assertions.assertEquals(CR, buffer[0]);
        Assertions.assertEquals(LF, buffer[1]);
    }

    @Test
    void testRead() throws IOException {
        // Test con una linea vuota
        Assertions.assertEquals(UNDEFINED, reader.read());

        // Test con una linea di testo
        Assertions.assertEquals('H', reader.read());
        Assertions.assertEquals('e', reader.read());
        Assertions.assertEquals('l', reader.read());
        Assertions.assertEquals('l', reader.read());
        Assertions.assertEquals('o', reader.read());
        Assertions.assertEquals(',', reader.read());
        Assertions.assertEquals(' ', reader.read());
        Assertions.assertEquals('W', reader.read());
        Assertions.assertEquals('o', reader.read());
        Assertions.assertEquals('r', reader.read());
        Assertions.assertEquals('l', reader.read());
        Assertions.assertEquals('d', reader.read());
        Assertions.assertEquals('!', reader.read());
        Assertions.assertEquals('\n', reader.read());
        Assertions.assertEquals(CR, reader.read());
        Assertions.assertEquals(LF, reader.read());
        Assertions.assertEquals(END_OF_STREAM, reader.read());

        // Test con l'inizio di una nuova linea
        Assertions.assertEquals(CR, reader.read());
        Assertions.assertEquals(LF, reader.read());
        Assertions.assertEquals(END_OF_STREAM, reader.read());
    }

    @Test
    void testReadCharArrayIntInt() throws IOException {
        // Test con una linea vuota
        char[] buffer = new char[1];
        Assertions.assertEquals(0, reader.read(buffer, 0, 1));
        Assertions.assertEquals(UNDEFINED, buffer[0]);

        // Test con una linea di testo
        reader.readLine();
        buffer = new char[2];
        Assertions.assertEquals(2, reader.read(buffer, 0, 2));
        Assertions.assertEquals('H', buffer[0]);
        Assertions.assertEquals('e', buffer[1]);

        // Test con l'inizio di una nuova linea
        reader.readLine();
        buffer = new char[2];
        Assertions.assertEquals(2, reader.read(buffer, 0, 2));
        Assertions.assertEquals(CR, buffer[0]);
        Assertions.assertEquals(LF, buffer[1]);

        // Test con il fine della linea
        reader.readLine();
        buffer = new char[2];
        Assertions.assertEquals(2, reader.read(buffer, 0, 2));
        Assertions.assertEquals(END_OF_STREAM, buffer[0]);
        Assertions.assertEquals(END_OF_STREAM, buffer[1]);
    }

    @Test
    void testReadLine() throws IOException {
        // Test con una linea vuota
        Assertions.assertNull(reader.readLine());

        // Test con una linea di testo
        Assertions.assertEquals("Hello, World!", reader.readLine());
        Assertions.assertNull(reader.readLine());

        // Test con l'inizio di una nuova linea
        reader.read();
        Assertions.assertNull(reader.readLine());
    }


}