package cattegoria1.complessitaElevata;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.io.IOException;
import java.io.StringReader;

import static cattegoria1.complessitaElevata.Constants.*;
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class ExtendedBufferedReaderTestAi4 {

    private ExtendedBufferedReader reader;

    @BeforeEach
    void setUp() {
        // Inizializza un nuovo ExtendedBufferedReader
        reader = new ExtendedBufferedReader(new StringReader("Hello, World!\n\r"));
    }

    @AfterEach
    void tearDown() {
        // Chiudi lo stream dopo ogni test
        try {
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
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
        Assertions.assertEquals(2, reader.getCurrentLineNumber());
    }

    @Test
    void testGetLastChar() throws IOException {
        // Test con una linea vuota
        Assertions.assertEquals(UNDEFINED, reader.getLastChar());

        // Test con una linea di testo
        reader.readLine();
        Assertions.assertEquals('\n', reader.getLastChar());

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
        //Assertions.assertEquals(UNDEFINED, reader.lookAhead());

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
        //Assertions.assertEquals(UNDEFINED, buffer[0]);

        // Test con una linea di testo
        buffer = new char[2];
        reader.lookAhead(buffer);
        Assertions.assertEquals('H', buffer[0]);
        Assertions.assertEquals('e', buffer[1]);

        // Test con l'inizio di una nuova linea
        reader.readLine();
        buffer = new char[1];
        reader.lookAhead(buffer);
        Assertions.assertEquals(CR, buffer[0]);

    }

    @Test
    void testLookAheadInt() throws IOException {
        // Test con una linea vuota
        char[] buffer = new char[1];
        //reader.lookAhead(1);
        //reader.read(buffer, 0, 1);
        //Assertions.assertEquals(UNDEFINED, buffer[0]);

        // Test con una linea di testo
        buffer = new char[2];
        reader.lookAhead(2);
        reader.read(buffer, 0, 2);
        Assertions.assertEquals('H', buffer[0]);
        Assertions.assertEquals('e', buffer[1]);

        // Test con l'inizio di una nuova linea
        reader.readLine();
        reader.lookAhead(2);
        Assertions.assertEquals(1,reader.read(buffer, 0, 1));
        Assertions.assertEquals(CR, buffer[0]);
    }

    @Test
    void testRead() throws IOException {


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
        Assertions.assertEquals(LF, reader.read());

        // Test con l'inizio di una nuova linea
        reader.read(); // Leggere il LF
        Assertions.assertEquals(END_OF_STREAM, reader.read());
    }

    @Test
    void testReadCharArrayIntInt() throws IOException {
        // Test con una linea vuota
        char[] buffer = new char[1];
        Assertions.assertEquals(0, reader.read(buffer, 0, 0));
        Assertions.assertEquals(0, buffer[0]);

        // Test con una linea di testo
        //reader.readLine();
        buffer = new char[2];
        Assertions.assertEquals(2, reader.read(buffer, 0, 2));
        Assertions.assertEquals('H', buffer[0]);
        Assertions.assertEquals('e', buffer[1]);

        // Test con l'inizio di una nuova linea
        buffer = new char[1];
        reader.readLine();
        Assertions.assertEquals(1, reader.read(buffer, 0, 1));
        Assertions.assertEquals(CR, buffer[0]);

        // Test con il fine della linea
        buffer = new char[2];
        Assertions.assertEquals(END_OF_STREAM, reader.read(buffer, 0, 2));

    }

    @Test
    void testReadLine() throws IOException {
        // Test con una linea vuota
        //Assertions.assertEquals("", reader.readLine());

        // Test con una linea di testo
        Assertions.assertEquals("Hello, World!", reader.readLine());
        Assertions.assertEquals("", reader.readLine());


        // Test con l'inizio di una nuova linea
        reader.read();
        Assertions.assertNull(reader.readLine());
    }

    @Test
    void testReadLineWithCR() throws IOException {
        // Test con una linea terminata da CR
        reader = new ExtendedBufferedReader(new StringReader("Hello,\rWorld!\n"));
        Assertions.assertEquals("Hello,", reader.readLine());
        Assertions.assertEquals("World!", reader.readLine());
        Assertions.assertNull(reader.readLine());
    }

    @Test
    void testReadLineWithCRLF() throws IOException {
        // Test con una linea terminata da CRLF
        reader = new ExtendedBufferedReader(new StringReader("Hello,\r\nWorld!\n"));
        Assertions.assertEquals("Hello,", reader.readLine());
        Assertions.assertEquals("World!", reader.readLine());
        Assertions.assertNull(reader.readLine());
    }

    @Test
    void testReadLineWithEmptyLine() throws IOException {
        // Test con una linea vuota
        reader = new ExtendedBufferedReader(new StringReader("Hello,\nWorld!\n\n"));
        Assertions.assertEquals("Hello,", reader.readLine());
        Assertions.assertEquals("World!", reader.readLine());
        Assertions.assertEquals("", reader.readLine());
        Assertions.assertNull(reader.readLine());
    }

    @Test
    void testLookAheadCharArrayWithEmptyArray() throws IOException {
        // Test con un buffer vuoto
        char[] buffer = new char[0];
        reader.lookAhead(buffer);
        Assertions.assertEquals(0, buffer.length);
    }

    @Test
    void testLookAheadIntWithNegativeLength() throws IOException {
        // Test con una lunghezza negativa
        Assertions.assertThrows(NegativeArraySizeException.class, () -> reader.lookAhead(-1));
    }

    @Test
    void testReadCharArrayIntIntWithNegativeOffset() throws IOException {
        // Test con un offset negativo
        char[] buffer = new char[2];
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> reader.read(buffer, -1, 2));
    }

    @Test
    void testReadCharArrayIntIntWithNegativeLength() throws IOException {
        // Test con una lunghezza negativa
        char[] buffer = new char[2];
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> reader.read(buffer, 0, -1));
    }

    @Test
    void testReadCharArrayIntIntWithOffsetGreaterThanBufferSize() throws IOException {
        // Test con un offset maggiore della dimensione del buffer
        char[] buffer = new char[2];
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> reader.read(buffer, 3, 2));
    }

    @Test
    void testReadCharArrayIntIntWithOffsetAndLengthSumGreaterThanBufferSize() throws IOException {
        // Test con un offset + lunghezza maggiore della dimensione del buffer
        char[] buffer = new char[2];
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> reader.read(buffer, 1, 3));
    }

    @Test
    void testReadCharArrayIntIntWithOffsetEqualToBufferSize() throws IOException {
        // Test con un offset uguale alla dimensione del buffer
        char[] buffer = new char[2];
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> reader.read(buffer, 2, 2));
    }

    @Test
    void testReadCharArrayIntIntWithOffsetEqualToBufferSizeMinusOne() throws IOException {
        // Test con un offset uguale alla dimensione del buffer - 1
        char[] buffer = new char[2];
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> reader.read(buffer, 1, 2));
    }

    @Test
    void testReadCharArrayIntIntWithOffsetEqualToBufferSizeMinusTwo() throws IOException {
        // Test con un offset uguale alla dimensione del buffer - 2
        char[] buffer = new char[2];
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> reader.read(buffer, 0, 3));
    }

    @Test
    void testReadWithCR() throws IOException {
        // Test con una linea terminata da CR
        reader = new ExtendedBufferedReader(new StringReader("Hello, \rWorld!"));
        Assertions.assertEquals('H', reader.read());
        Assertions.assertEquals('e', reader.read());
        Assertions.assertEquals('l', reader.read());
        Assertions.assertEquals('l', reader.read());
        Assertions.assertEquals('o', reader.read());
        Assertions.assertEquals(',', reader.read());
        Assertions.assertEquals(' ', reader.read());
        Assertions.assertEquals(CR, reader.read());
        Assertions.assertEquals('W', reader.read());
        Assertions.assertEquals('o', reader.read());
        Assertions.assertEquals('r', reader.read());
        Assertions.assertEquals('l', reader.read());
        Assertions.assertEquals('d', reader.read());
        Assertions.assertEquals('!', reader.read());
        Assertions.assertEquals(END_OF_STREAM, reader.read());
    }

    @Test
    void testReadWithCRLF() throws IOException {
        // Test con una linea terminata da CRLF
        reader = new ExtendedBufferedReader(new StringReader("Hello,\r\nWorld!"));
        Assertions.assertEquals('H', reader.read());
        Assertions.assertEquals('e', reader.read());
        Assertions.assertEquals('l', reader.read());
        Assertions.assertEquals('l', reader.read());
        Assertions.assertEquals('o', reader.read());
        Assertions.assertEquals(',', reader.read());
        Assertions.assertEquals(CR, reader.read());
        Assertions.assertEquals(LF, reader.read());
        Assertions.assertEquals('W', reader.read());
        Assertions.assertEquals('o', reader.read());
        Assertions.assertEquals('r', reader.read());
        Assertions.assertEquals('l', reader.read());
        Assertions.assertEquals('d', reader.read());
        Assertions.assertEquals('!', reader.read());
        Assertions.assertEquals(END_OF_STREAM, reader.read());
    }

    @Test
    void testReadWithEmptyLine() throws IOException {
        // Test con una linea vuota
        reader = new ExtendedBufferedReader(new StringReader("Hello,\n\nWorld!"));
        Assertions.assertEquals('H', reader.read());
        Assertions.assertEquals('e', reader.read());
        Assertions.assertEquals('l', reader.read());
        Assertions.assertEquals('l', reader.read());
        Assertions.assertEquals('o', reader.read());
        Assertions.assertEquals(',', reader.read());
        Assertions.assertEquals(LF, reader.read());
        Assertions.assertEquals(LF, reader.read());
        Assertions.assertEquals('W', reader.read());
        Assertions.assertEquals('o', reader.read());
        Assertions.assertEquals('r', reader.read());
        Assertions.assertEquals('l', reader.read());
        Assertions.assertEquals('d', reader.read());
        Assertions.assertEquals('!', reader.read());
        Assertions.assertEquals(END_OF_STREAM, reader.read());
    }

    @Test
    void testReadCharArrayIntIntWithEOLs() throws IOException {
        String input = "Hell\r\nWo\n";
        reader = new ExtendedBufferedReader(new StringReader(input));
        // Test con una linea che termina con EOLs
        char[] buffer = new char[4];
        int len = reader.read(buffer, 0, 4);
        Assertions.assertEquals(4, len);
        Assertions.assertEquals('H', buffer[0]);
        Assertions.assertEquals('e', buffer[1]);
        Assertions.assertEquals('l', buffer[2]);
        Assertions.assertEquals('l', buffer[3]);
        Assertions.assertEquals(4, reader.getPosition());
        Assertions.assertEquals(1, reader.getCurrentLineNumber());
        // Assertions.assertEquals(UNDEFINED, reader.getLastChar());
        buffer = new char[4];
        len = reader.read(buffer, 0, 4);
        Assertions.assertEquals(4, len);
        Assertions.assertEquals(CR, buffer[0]);
        Assertions.assertEquals(LF, buffer[1]);
        Assertions.assertEquals('W', buffer[2]);
        Assertions.assertEquals('o', buffer[3]);
        Assertions.assertEquals(8, reader.getPosition());
        Assertions.assertEquals(2, reader.getCurrentLineNumber());
        buffer = new char[1];
        len = reader.read(buffer, 0, 1);
        Assertions.assertEquals(1, len);
        Assertions.assertEquals(LF, buffer[0]);
    }

    @Test
    void testReadCharArrayIntIntWithEndOfStream() throws IOException {
        // Test con il raggiungimento del fine del flusso
        char[] buffer = new char[1];
        int len = reader.read(buffer, 0, 1);
        Assertions.assertEquals(1, len);
        Assertions.assertEquals('H', buffer[0]);
        Assertions.assertEquals(1, reader.getPosition());
        Assertions.assertEquals(1, reader.getCurrentLineNumber());
    }

    @Test
    void testReadWithEOLs() throws IOException {
        // Test con la lettura di una linea terminata da EOLs
        reader = new ExtendedBufferedReader(new StringReader("Hello\n\rWor\n"));
        char[] buffer = new char[5];
        int len = reader.read(buffer, 0, 5);
        Assertions.assertEquals(5, len);
        Assertions.assertEquals('H', buffer[0]);
        Assertions.assertEquals('e', buffer[1]);
        Assertions.assertEquals('l', buffer[2]);
        Assertions.assertEquals('l', buffer[3]);
        Assertions.assertEquals('o', buffer[4]);
        Assertions.assertEquals(5, reader.getPosition());
        Assertions.assertEquals(1, reader.getCurrentLineNumber());


        buffer = new char[5];
        len = reader.read(buffer, 0, 5);
        Assertions.assertEquals(5, len);
        Assertions.assertEquals(LF, buffer[0]);
        Assertions.assertEquals(CR, buffer[1]);
        Assertions.assertEquals('W', buffer[2]);
        Assertions.assertEquals('o', buffer[3]);
        Assertions.assertEquals('r', buffer[4]);
        Assertions.assertEquals(10, reader.getPosition());
        Assertions.assertEquals(3, reader.getCurrentLineNumber());
        Assertions.assertEquals(114, reader.getLastChar());

        buffer = new char[5];
        len = reader.read(buffer, 0, 5);
        Assertions.assertEquals(1, len);
        Assertions.assertEquals(LF, buffer[0]);
        Assertions.assertEquals(11, reader.getPosition());
        Assertions.assertEquals(3, reader.getCurrentLineNumber());
        Assertions.assertEquals(LF, reader.getLastChar());

        buffer = new char[1];
        len = reader.read(buffer, 0, 1);
        Assertions.assertEquals(-1, len);
        Assertions.assertEquals(10, reader.getPosition());
        Assertions.assertEquals(3, reader.getCurrentLineNumber());
        Assertions.assertEquals(END_OF_STREAM, reader.getLastChar());
    }

    @Test
    void testReadWithEndOfStream() throws IOException {
        // Test con la lettura del fine del flusso
        reader = new ExtendedBufferedReader(new StringReader("Hello\r\n"));
        char[] buffer = new char[5];
        int len = reader.read(buffer, 0, 5);
        Assertions.assertEquals(5, len);
        Assertions.assertEquals('H', buffer[0]);
        Assertions.assertEquals('e', buffer[1]);
        Assertions.assertEquals('l', buffer[2]);
        Assertions.assertEquals('l', buffer[3]);
        Assertions.assertEquals('o', buffer[4]);
        Assertions.assertEquals(5, reader.getPosition());
        Assertions.assertEquals(1, reader.getCurrentLineNumber());
        Assertions.assertEquals(111, reader.getLastChar());

        buffer = new char[5];
        len = reader.read(buffer, 0, 5);
        Assertions.assertEquals(2, len);
        Assertions.assertEquals(CR, buffer[0]);
        Assertions.assertEquals(LF, buffer[1]);
        Assertions.assertEquals(7, reader.getPosition());
        Assertions.assertEquals(1, reader.getCurrentLineNumber());
        Assertions.assertEquals(LF, reader.getLastChar());

        buffer = new char[1];
        len = reader.read(buffer, 0, 1);
        Assertions.assertEquals(-1, len);
        Assertions.assertEquals(6, reader.getPosition());
        Assertions.assertEquals(1, reader.getCurrentLineNumber());
        Assertions.assertEquals(END_OF_STREAM, reader.getLastChar());
    }
}