package cattegoria2.complessitaElevata;

import cattegoria1.complessitaElevata.ExtendedBufferedReader;
import org.apache.commons.csv.CSVFormat;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;

import static cattegoria2.complessitaElevata.Constants.END_OF_STREAM;
import static cattegoria2.complessitaElevata.Constants.UNDEFINED;
import static cattegoria2.complessitaElevata.Token.Type.*;

public class LexerTestAi {

    private ExtendedBufferedReader reader;
    private CSVFormat format;
    private Token token = new Token();

    @BeforeEach
    void setUp() throws IOException {
        String input = "test,data\nanother,record\n";
        reader = new ExtendedBufferedReader(new StringReader(input));
        format = CSVFormat.DEFAULT.withIgnoreSurroundingSpaces(true);
    }

    @Test
    void testConstructor() {
        Lexer lexer = new Lexer(format, reader);
        Assertions.assertNotNull(lexer);
    }

    @Test
    void testConstructorNegative() {
        Assertions.assertThrows(NullPointerException.class, () -> new Lexer(format, null));
    }

    @Test
    void testClose() throws IOException {
        Lexer lexer = new Lexer(format, reader);
        lexer.close();
        Assertions.assertTrue(reader.isClosed());
    }

    @Test
    void testCloseNegative() throws IOException {
        Lexer lexer = new Lexer(format, reader);
        lexer.close();
        Assertions.assertThrows(IOException.class, lexer::close);
    }

    @Test
    void testGetCharacterPosition() throws IOException {
        Lexer lexer = new Lexer(format, reader);
        reader.read(); // Consumiamo il primo carattere per verificare che la posizione sia corretta
        Assertions.assertEquals(1, lexer.getCharacterPosition());
    }

    @Test
    void testGetCharacterPositionNegative() throws IOException {
            Lexer lexer = new Lexer(format, reader);
            lexer.close();
            Assertions.assertThrows(IOException.class, lexer::getCharacterPosition);
        }

        @Test
        void testGetCurrentLineNumber() throws IOException {
            Lexer lexer = new Lexer(format, reader);
            reader.read(); // Consumiamo il primo carattere per verificare che il numero di linea sia corretta
            Assertions.assertEquals(1, lexer.getCurrentLineNumber());
        }

        @Test
        void testGetCurrentLineNumberNegative() throws IOException {
            Lexer lexer = new Lexer(format, reader);
            lexer.close();
            Assertions.assertThrows(IOException.class, lexer::getCurrentLineNumber);
        }

        @Test
        void testIsClosed() throws IOException {
            Lexer lexer = new Lexer(format, reader);
            Assertions.assertFalse(lexer.isClosed());
            lexer.close();
            Assertions.assertTrue(lexer.isClosed());
        }

        @Test
        void testIsCommentStart() {
            Assertions.assertFalse(new Lexer(format, reader).isCommentStart('#'));
            Assertions.assertTrue(new Lexer(format, reader).isCommentStart('%'));
        }

        @Test
        void testIsDelimiter() throws IOException {
            Assertions.assertFalse(new Lexer(format, reader).isDelimiter('#'));
            Assertions.assertTrue(new Lexer(format, reader).isDelimiter(','));
        }

        @Test
        void testIsEndOfFile() throws IOException {
            Assertions.assertFalse(new Lexer(format, reader).isEndOfFile('#'));
            Assertions.assertTrue(new Lexer(format, reader).isEndOfFile(END_OF_STREAM));
        }

        @Test
        void testIsEscape() {
            Assertions.assertFalse(new Lexer(format, reader).isEscape('#'));
            Assertions.assertTrue(new Lexer(format, reader).isEscape('\\'));
        }

        @Test
        void testIsEscapeDelimiter() throws IOException {
            Assertions.assertFalse(new Lexer(format, reader).isEscapeDelimiter());
            reader.read();
            reader.lookAhead("[|]".toCharArray());
            reader.read(new char[2]);
            Assertions.assertTrue(new Lexer(format, reader).isEscapeDelimiter());
        }

        @Test
        void testIsMetaChar() {
            Assertions.assertFalse(new Lexer(format, reader).isMetaChar('#'));
            Assertions.assertTrue(new Lexer(format, reader).isMetaChar('\\'));
            Assertions.assertTrue(new Lexer(format, reader).isMetaChar('"'));
            Assertions.assertTrue(new Lexer(format, reader).isMetaChar('%'));
        }

        @Test
        void testIsQuoteChar() {
            Assertions.assertFalse(new Lexer(format, reader).isQuoteChar('#'));
            Assertions.assertTrue(new Lexer(format, reader).isQuoteChar('"'));
        }

        @Test
        void testIsStartOfLine() {
            Assertions.assertTrue(new Lexer(format, reader).isStartOfLine('\n'));
            Assertions.assertTrue(new Lexer(format, reader).isStartOfLine('\r'));
            Assertions.assertTrue(new Lexer(format, reader).isStartOfLine(UNDEFINED));
        }

        @Test
        void testNextToken() throws IOException {
            Lexer lexer = new Lexer(format, reader);
            Token token = new Token();
            token.type = INVALID;
            lexer.nextToken(token);
            Assertions.assertEquals("test", token.content.toString());
            Assertions.assertEquals(TOKEN, token.type);

            token = new Token();
            token.type = INVALID;
            lexer.nextToken(token);
            Assertions.assertEquals("data", token.content.toString());
            Assertions.assertEquals(EOF, token.type);
        }

        @Test
        void testNextTokenNegative() throws IOException {
            Lexer lexer = new Lexer(format, reader);
            reader.close();
            Token token = new Token();
            token.type = INVALID;
            Assertions.assertThrows(IOException.class, () -> lexer.nextToken(token));
        }

        @Test
        void testParseEncapsulatedToken() throws IOException {
            Lexer lexer = new Lexer(format, reader);
            lexer.nextToken(token);
            Assertions.assertEquals("test", token.content.toString());
            Assertions.assertEquals(TOKEN, token.type);

            token = new Token();
            token.type = INVALID;
            lexer.nextToken(token);
            Assertions.assertEquals("data", token.content.toString());
            Assertions.assertEquals(EOF, token.type);
        }

        @Test
        void testParseEncapsulatedTokenNegative() throws IOException {
            reader.read();
            reader.lookAhead("\"test\"\n".toCharArray());
            reader.read(new char[5]);
            reader.read(); // Consumiamo il carattere di fine linea
            reader.close();
            Lexer lexer = new Lexer(format, reader);
            token = new Token();
            token.type = INVALID;
            Assertions.assertThrows(IOException.class, () -> lexer.nextToken(token));
        }

        @Test
        void testParseSimpleToken() throws IOException {
            Lexer lexer = new Lexer(format, reader);
            lexer.nextToken(token);
            Assertions.assertEquals("test", token.content.toString());
            Assertions.assertEquals(TOKEN, token.type);

            token = new Token();
            token.type = INVALID;
            lexer.nextToken(token);
            Assertions.assertEquals("data", token.content.toString());
            Assertions.assertEquals(EOF, token.type);
        }

        @Test
        void testParseSimpleTokenNegative() throws IOException {
            reader.read();
            reader.lookAhead("test,\ndata\n".toCharArray());
            reader.read(new char[4]);
            reader.read(); // Consumiamo il carattere di fine linea
            reader.close();
            Lexer lexer = new Lexer(format, reader);
            token = new Token();
            token.type = INVALID;
            Assertions.assertThrows(IOException.class, () -> lexer.nextToken(token));
        }

        @Test
        void testReadEndOfLine() throws IOException {
            Lexer lexer = new Lexer(format, reader);
            Assertions.assertFalse(lexer.readEndOfLine('#'));
            Assertions.assertTrue(lexer.readEndOfLine('\n'));
            Assertions.assertTrue(lexer.readEndOfLine('\r'));
        }

        @Test
        void testReadEscape() throws IOException {
            Lexer lexer = new Lexer(format, reader);
            Assertions.assertEquals('r', lexer.readEscape());
            Assertions.assertEquals('n', lexer.readEscape());
            Assertions.assertEquals('t', lexer.readEscape());
            Assertions.assertEquals('b', lexer.readEscape());
            Assertions.assertEquals('f', lexer.readEscape());
            Assertions.assertEquals(END_OF_STREAM, lexer.readEscape());
        }

        @Test
        void testReadEscapeNegative() throws IOException {
            reader.read();
            reader.lookAhead("\\\n".toCharArray());
            reader.read(new char[2]);
            reader.close();
            Lexer lexer = new Lexer(format, reader);
            Assertions.assertThrows(IOException.class, lexer::readEscape);
        }

        @Test
        void testTrimTrailingSpaces() {
            StringBuilder buffer = new StringBuilder("  test  ");
            Lexer.trimTrailingSpaces(buffer);
            Assertions.assertEquals("  test", buffer.toString());

            buffer = new StringBuilder("test  ");
            Lexer.trimTrailingSpaces(buffer);
            Assertions.assertEquals("test", buffer.toString());
        }
    }