package cattegoria1.complessitaBassa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;

import org.junit.jupiter.api.Test;
class CharsetsTestAi {
    @Test
    void testToCharsetWithNonNullCharset() {
        Charset expected = Charset.forName("UTF-8");
        Charset result = Charsets.toCharset(expected);
        assertEquals(expected, result);
    }

    @Test
    void testToCharsetWithNullCharset() {
        Charset defaultCharset = Charset.defaultCharset();
        Charset result = Charsets.toCharset((Charset) null);
        assertEquals(defaultCharset, result);
    }

    @Test
    void testToCharsetWithValidCharsetName() {
        String charsetName = "UTF-8";
        Charset expected = Charset.forName(charsetName);
        Charset result = Charsets.toCharset(charsetName);
        assertEquals(expected, result);
    }

    @Test
    void testToCharsetWithNullCharsetName() {
        Charset defaultCharset = Charset.defaultCharset();
        Charset result = Charsets.toCharset((String) null);
        assertEquals(defaultCharset, result);
    }

    @Test
    void testToCharsetWithInvalidCharsetName() {
        String invalidCharsetName = "invalid-charset";
        assertThrows(UnsupportedCharsetException.class, () -> Charsets.toCharset(invalidCharsetName));
    }

    @Test
    void testToCharsetNameWithNonNullCharsetName() {
        String charsetName = "UTF-8";
        String expected = charsetName;
        String result = Charsets.toCharsetName(charsetName);
        assertEquals(expected, result);
    }

    @Test
    void testToCharsetNameWithNullCharsetName() {
        String defaultCharsetName = Charset.defaultCharset().name();
        String result = Charsets.toCharsetName(null);
        assertEquals(defaultCharsetName, result);
    }
}