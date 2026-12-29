package cattegoria3.complessitaElevata;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

import java.util.UUID;

class ConversionTestAi {

    private Conversion conversion;

    @BeforeEach
    void setUp() {
        conversion = new Conversion();
    }

    @AfterEach
    void tearDown() {
        // Nessuna azione necessaria per questo esempio
    }

    // Test per il metodo binaryBeMsb0ToHexDigit
    @Test
    @DisplayName("Test binaryBeMsb0ToHexDigit con input valido")
    void testBinaryBeMsb0ToHexDigitValidInput() {
        boolean[] input = {true, true, true, true};
        char expectedOutput = 'f';
        char actualOutput = conversion.binaryBeMsb0ToHexDigit(input);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test binaryBeMsb0ToHexDigit con input vuoto")
    void testBinaryBeMsb0ToHexDigitEmptyInput() {
        boolean[] input = {};
        assertThrows(IllegalArgumentException.class, () -> conversion.binaryBeMsb0ToHexDigit(input));
    }

    @Test
    @DisplayName("Test binaryBeMsb0ToHexDigit con input null")
    void testBinaryBeMsb0ToHexDigitNullInput() {
        assertThrows(NullPointerException.class, () -> conversion.binaryBeMsb0ToHexDigit(null));
    }

    // Test per il metodo binaryBeMsb0ToHexDigit con posizione
    @Test
    @DisplayName("Test binaryBeMsb0ToHexDigit con input valido e posizione")
    void testBinaryBeMsb0ToHexDigitWithPositionValidInput() {
        boolean[] input = {true, true, true, true};
        char expectedOutput = 'f';
        char actualOutput = conversion.binaryBeMsb0ToHexDigit(input, 0);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test binaryBeMsb0ToHexDigit con input vuoto e posizione")
    void testBinaryBeMsb0ToHexDigitWithPositionEmptyInput() {
        boolean[] input = {};
        assertThrows(IllegalArgumentException.class, () -> conversion.binaryBeMsb0ToHexDigit(input, 0));
    }

    @Test
    @DisplayName("Test binaryBeMsb0ToHexDigit con input null e posizione")
    void testBinaryBeMsb0ToHexDigitWithPositionNullInput() {
        assertThrows(NullPointerException.class, () -> conversion.binaryBeMsb0ToHexDigit(null, 0));
    }

    @Test
    @DisplayName("Test binaryBeMsb0ToHexDigit con input valido e posizione fuori dai limiti")
    void testBinaryBeMsb0ToHexDigitWithPositionOutOfBoundsValidInput() {
        boolean[] input = {true, true, true, true};
        assertThrows(IndexOutOfBoundsException.class, () -> conversion.binaryBeMsb0ToHexDigit(input, 4));
    }

    // Test per il metodo binaryToByte
    @Test
    @DisplayName("Test binaryToByte con input valido")
    void testBinaryToByteValidInput() {
        boolean[] input = {true, true, true, true};
        byte expectedOutput = (byte) 0xf;
        byte actualOutput = conversion.binaryToByte(input, 0, (byte) 0, 0, 4);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test binaryToByte con input vuoto")
    void testBinaryToByteEmptyInput() {
        boolean[] input = {};
        assertThrows(IllegalArgumentException.class, () -> conversion.binaryToByte(input, 0, (byte) 0, 0, 4));
    }

    @Test
    @DisplayName("Test binaryToByte con input null")
    void testBinaryToByteNullInput() {
        assertThrows(NullPointerException.class, () -> conversion.binaryToByte(null, 0, (byte) 0, 0, 4));
    }

    @Test
    @DisplayName("Test binaryToByte con posizione fuori dai limiti")
    void testBinaryToBytePositionOutOfBounds() {
        boolean[] input = {true, true, true, true};
        assertThrows(IllegalArgumentException.class, () -> conversion.binaryToByte(input, 0, (byte) 0, 5, 4));
    }

    @Test
    @DisplayName("Test binaryToByte con valori di dstInit, dstPos, nBools fuori dai limiti")
    void testBinaryToByteOutOfBoundsValues() {
        boolean[] input = {true, true, true, true};
        assertThrows(IllegalArgumentException.class, () -> conversion.binaryToByte(input, 0, (byte) 0, 0, 33));
    }

    // Test per il metodo binaryToHexDigit
    @Test
    @DisplayName("Test binaryToHexDigit con input valido")
    void testBinaryToHexDigitValidInput() {
        boolean[] input = {true, true, true, true};
        char expectedOutput = 'f';
        char actualOutput = conversion.binaryToHexDigit(input);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test binaryToHexDigit con input vuoto")
    void testBinaryToHexDigitEmptyInput() {
        boolean[] input = {};
        assertThrows(IllegalArgumentException.class, () -> conversion.binaryToHexDigit(input));
    }

    @Test
    @DisplayName("Test binaryToHexDigit con input null")
    void testBinaryToHexDigitNullInput() {
        assertThrows(NullPointerException.class, () -> conversion.binaryToHexDigit(null));
    }

    @Test
    @DisplayName("Test binaryToHexDigit con valori di srcPos fuori dai limiti")
    void testBinaryToHexDigitPositionOutOfBounds() {
        boolean[] input = {true, true, true, true};
        assertThrows(IllegalArgumentException.class, () -> conversion.binaryToHexDigit(input, 4));
    }

    // Test per il metodo binaryToHexDigitMsb0_4bits
    @Test
    @DisplayName("Test binaryToHexDigitMsb0_4bits con input valido")
    void testBinaryToHexDigitMsb0_4bitsValidInput() {
        boolean[] input = {true, true, true, true};
        char expectedOutput = 'f';
        char actualOutput = conversion.binaryToHexDigitMsb0_4bits(input);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test binaryToHexDigitMsb0_4bits con input vuoto")
    void testBinaryToHexDigitMsb0_4bitsEmptyInput() {
        boolean[] input = {};
        assertThrows(IllegalArgumentException.class, () -> conversion.binaryToHexDigitMsb0_4bits(input));
    }

    @Test
    @DisplayName("Test binaryToHexDigitMsb0_4bits con input null")
    void testBinaryToHexDigitMsb0_4bitsNullInput() {
        assertThrows(NullPointerException.class, () -> conversion.binaryToHexDigitMsb0_4bits(null));
    }

    @Test
    @DisplayName("Test binaryToHexDigitMsb0_4bits con valori di srcPos fuori dai limiti")
    void testBinaryToHexDigitMsb0_4bitsPositionOutOfBounds() {
        boolean[] input = {true, true, true, true};
        assertThrows(IllegalArgumentException.class, () -> conversion.binaryToHexDigitMsb0_4bits(input, 4));
    }

    // Test per il metodo binaryToInt
    @Test
    @DisplayName("Test binaryToInt con input valido")
    void testBinaryToIntValidInput() {
        boolean[] input = {true, true, true, true};
        int expectedOutput = 0xf;
        int actualOutput = conversion.binaryToInt(input, 0, 0, 0, 4);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test binaryToInt con input vuoto")
    void testBinaryToIntEmptyInput() {
        boolean[] input = {};
        assertThrows(IllegalArgumentException.class, () -> conversion.binaryToInt(input, 0, 0, 0, 4));
    }

    @Test
    @DisplayName("Test binaryToInt con input null")
    void testBinaryToIntNullInput() {
        assertThrows(NullPointerException.class, () -> conversion.binaryToInt(null, 0, 0, 0, 4));
    }

    @Test
    @DisplayName("Test binaryToInt con posizione fuori dai limiti")
    void testBinaryToIntPositionOutOfBounds() {
        boolean[] input = {true, true, true, true};
        assertThrows(IllegalArgumentException.class, () -> conversion.binaryToInt(input, 0, 0, 5, 4));
    }

    @Test
    @DisplayName("Test binaryToInt con valori di dstInit, dstPos, nBools fuori dai limiti")
    void testBinaryToIntOutOfBoundsValues() {
        boolean[] input = {true, true, true, true};
        assertThrows(IllegalArgumentException.class, () -> conversion.binaryToInt(input, 0, 0, 0, 33));
    }

    // Test per il metodo binaryToLong
    @Test
    @DisplayName("Test binaryToLong con input valido")
    void testBinaryToLongValidInput() {
        boolean[] input = {true, true, true, true};
        long expectedOutput = 0xfL;
        long actualOutput = conversion.binaryToLong(input, 0, 0L, 0, 4);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test binaryToLong con input vuoto")
    void testBinaryToLongEmptyInput() {
        boolean[] input = {};
        assertThrows(IllegalArgumentException.class, () -> conversion.binaryToLong(input, 0, 0L, 0, 4));
    }

    @Test
    @DisplayName("Test binaryToLong con input null")
    void testBinaryToLongNullInput() {
        assertThrows(NullPointerException.class, () -> conversion.binaryToLong(null, 0, 0L, 0, 4));
    }

    @Test
    @DisplayName("Test binaryToLong con posizione fuori dai limiti")
    void testBinaryToLongPositionOutOfBounds() {
        boolean[] input = {true, true, true, true};
        assertThrows(IllegalArgumentException.class, () -> conversion.binaryToLong(input, 0, 0L, 5, 4));
    }

    @Test
    @DisplayName("Test binaryToLong con valori di dstInit, dstPos, nBools fuori dai limiti")
    void testBinaryToLongOutOfBoundsValues() {
        boolean[] input = {true, true, true, true};
        assertThrows(IllegalArgumentException.class, () -> conversion.binaryToLong(input, 0, 0L, 0, 33));
    }

    // Test per il metodo binaryToShort
    @Test
    @DisplayName("Test binaryToShort con input valido")
    void testBinaryToShortValidInput() {
        boolean[] input = {true, true, true, true};
        short expectedOutput = (short) 0xf;
        short actualOutput = conversion.binaryToShort(input, 0, (short) 0, 0, 4);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test binaryToShort con input vuoto")
    void testBinaryToShortEmptyInput() {
        boolean[] input = {};
        assertThrows(IllegalArgumentException.class, () -> conversion.binaryToShort(input, 0, (short) 0, 0, 4));
    }

    @Test
    @DisplayName("Test binaryToShort con input null")
    void testBinaryToShortNullInput() {
        assertThrows(NullPointerException.class, () -> conversion.binaryToShort(null, 0, (short) 0, 0, 4));
    }

    @Test
    @DisplayName("Test binaryToShort con posizione fuori dai limiti")
    void testBinaryToShortPositionOutOfBounds() {
        boolean[] input = {true, true, true, true};
        assertThrows(IllegalArgumentException.class, () -> conversion.binaryToShort(input, 0, (short) 0, 5, 4));
    }

    @Test
    @DisplayName("Test binaryToShort con valori di dstInit, dstPos, nBools fuori dai limiti")
    void testBinaryToShortOutOfBoundsValues() {
        boolean[] input = {true, true, true, true};
        assertThrows(IllegalArgumentException.class, () -> conversion.binaryToShort(input, 0, (short) 0, 0, 33));
    }

    // Test per il metodo byteArrayToInt
    @Test
    @DisplayName("Test byteArrayToInt con input valido")
    void testByteArrayToIntValidInput() {
        byte[] input = {(byte) 0xf0, (byte) 0x0f};
        int expectedOutput = 0xf00f;
        int actualOutput = conversion.byteArrayToInt(input, 0, 0, 0, 4);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test byteArrayToInt con input vuoto")
    void testByteArrayToIntEmptyInput() {
        byte[] input = {};
        assertThrows(IllegalArgumentException.class, () -> conversion.byteArrayToInt(input, 0, 0, 0, 4));
    }

    @Test
    @DisplayName("Test byteArrayToInt con input null")
    void testByteArrayToIntNullInput() {
        assertThrows(NullPointerException.class, () -> conversion.byteArrayToInt(null, 0, 0, 0, 4));
    }

    @Test
    @DisplayName("Test byteArrayToInt con posizione fuori dai limiti")
    void testByteArrayToIntPositionOutOfBounds() {
        byte[] input = {(byte) 0xf0, (byte) 0x0f};
        assertThrows(IllegalArgumentException.class, () -> conversion.byteArrayToInt(input, 0, 0, 5, 4));
    }

    @Test
    @DisplayName("Test byteArrayToInt con valori di dstInit, dstPos, nBytes fuori dai limiti")
    void testByteArrayToIntOutOfBoundsValues() {
        byte[] input = {(byte) 0xf0, (byte) 0x0f};
        assertThrows(IllegalArgumentException.class, () -> conversion.byteArrayToInt(input, 0, 0, 0, 33));
    }

    // Test per il metodo byteArrayToLong
    @Test
    @DisplayName("Test byteArrayToLong con input valido")
    void testByteArrayToLongValidInput() {
        byte[] input = {(byte) 0xf0, (byte) 0x0f};
        long expectedOutput = 0xf00fL;
        long actualOutput = conversion.byteArrayToLong(input, 0, 0L, 0, 4);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test byteArrayToLong con input vuoto")
    void testByteArrayToLongEmptyInput() {
        byte[] input = {};
        assertThrows(IllegalArgumentException.class, () -> conversion.byteArrayToLong(input, 0, 0L, 0, 4));
    }

    @Test
    @DisplayName("Test byteArrayToLong con input null")
    void testByteArrayToLongNullInput() {
        assertThrows(NullPointerException.class, () -> conversion.byteArrayToLong(null, 0, 0L, 0, 4));
    }

    @Test
    @DisplayName("Test byteArrayToLong con posizione fuori dai limiti")
    void testByteArrayToLongPositionOutOfBounds() {
        byte[] input = {(byte) 0xf0, (byte) 0x0f};
        assertThrows(IllegalArgumentException.class, () -> conversion.byteArrayToLong(input, 0, 0L, 5, 4));
    }

    @Test
    @DisplayName("Test byteArrayToLong con valori di dstInit, dstPos, nBytes fuori dai limiti")
    void testByteArrayToLongOutOfBoundsValues() {
        byte[] input = {(byte) 0xf0, (byte) 0x0f};
        assertThrows(IllegalArgumentException.class, () -> conversion.byteArrayToLong(input, 0, 0L, 0, 33));
    }

    // Test per il metodo byteArrayToShort
    @Test
    @DisplayName("Test byteArrayToShort con input valido")
    void testByteArrayToShortValidInput() {
        byte[] input = {(byte) 0xf0, (byte) 0x0f};
        short expectedOutput = (short) 0xf00f;
        short actualOutput = conversion.byteArrayToShort(input, 0, (short) 0, 0, 4);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test byteArrayToShort con input vuoto")
    void testByteArrayToShortEmptyInput() {
        byte[] input = {};
        assertThrows(IllegalArgumentException.class, () -> conversion.byteArrayToShort(input, 0, (short) 0, 0, 4));
    }

    @Test
    @DisplayName("Test byteArrayToShort con input null")
    void testByteArrayToShortNullInput() {
        assertThrows(NullPointerException.class, () -> conversion.byteArrayToShort(null, 0, (short) 0, 0, 4));
    }

    @Test
    @DisplayName("Test byteArrayToShort con posizione fuori dai limiti")
    void testByteArrayToShortPositionOutOfBounds() {
        byte[] input = {(byte) 0xf0, (byte) 0x0f};
        assertThrows(IllegalArgumentException.class, () -> conversion.byteArrayToShort(input, 0, (short) 0, 5, 4));
    }

    @Test
    @DisplayName("Test byteArrayToShort con valori di dstInit, dstPos, nBytes fuori dai limiti")
    void testByteArrayToShortOutOfBoundsValues() {
        byte[] input = {(byte) 0xf0, (byte) 0x0f};
        assertThrows(IllegalArgumentException.class, () -> conversion.byteArrayToShort(input, 0, (short) 0, 0, 33));
    }
/*
    // Test per il metodo byteArrayToUuid
    @Test
    @DisplayName("Test byteArrayToUuid con input valido")
    void testByteArrayToUuidValidInput() {
        byte[] input = {(byte) 0xf0, (byte) 0x0f, (byte) 0x0f, (byte) 0xf0, (byte) 0x0f, (byte) 0xf0, (byte) 0x0f, (byte) 0xf0, (byte) 0x0f, (byte) 0xf0, (byte) 0x0f, (byte) 0xf0, (byte) 0x0f, (byte) 0xf0, (byte) 0x0f, (byte) 0xf0};
        UUID expectedOutput = new UUID(0xf00fL, 0xf00fL);
        UUID actualOutput = conversion.byteArrayToUuid(input);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test byteArrayToUuid con input vuoto")
    void testByteArrayToUuidEmptyInput() {
        byte[] input = {};
        assertThrows(IllegalArgumentException.class, () -> conversion.byteArrayToUuid(input));
    }

    @Test
    @DisplayName("Test byteArrayToUuid con input null")
    void testByteArrayToUuidNullInput() {
        assertThrows(NullPointerException.class, () -> conversion.byteArrayToUuid(null));
    }

    @Test
    @DisplayName("Test byteArrayToUuid con valori fuori dai limiti")
    void testByteArrayToUuidOutOfBoundsValues() {
        byte[] input = new byte[15];
        assertThrows(IllegalArgumentException.class, () -> conversion.byteArrayToUuid(input));
    }
*/
    // Test per il metodo byteToBinary
    @Test
    @DisplayName("Test byteToBinary con input valido")
    void testByteToBinaryValidInput() {
        byte input = (byte) 0xf0;
        boolean[] expectedOutput = {false, false, false, false, false, false, false, false, false, false, false, false, false, false, true};
        boolean[] actualOutput = new boolean[16];
        conversion.byteToBinary(input, 0, actualOutput, 0, 8);
        assertArrayEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test byteToBinary con input vuoto")
    void testByteToBinaryEmptyInput() {
        byte input = (byte) 0xf0;
        boolean[] expectedOutput = {false, false, false, false, false, false, false, false, false, false, false, false, false, false, true};
        boolean[] actualOutput = new boolean[15];
        conversion.byteToBinary(input, 0, actualOutput, 0, 7);
        assertArrayEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test byteToBinary con input null")
    void testByteToBinaryNullInput() {
        byte input = (byte) 0xf0;
        boolean[] expectedOutput = {false, false, false, false, false, false, false, false, false, false, false, false, false, false, true};
        boolean[] actualOutput = new boolean[16];
        assertThrows(NullPointerException.class, () -> conversion.byteToBinary(input, 0, null, 0, 8));
    }

    @Test
    @DisplayName("Test byteToBinary con posizione fuori dai limiti")
    void testByteToBinaryPositionOutOfBounds() {
        byte input = (byte) 0xf0;
        boolean[] expectedOutput = {false, false, false, false, false, false, false, false, false, false, false, false, false, false, true};
        boolean[] actualOutput = new boolean[16];
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> conversion.byteToBinary(input, 0, actualOutput, 1, 8));
    }

    @Test
    @DisplayName("Test byteToBinary con valori di dstPos, nBools fuori dai limiti")
    void testByteToBinaryOutOfBoundsValues() {
        byte input = (byte) 0xf0;
        boolean[] expectedOutput = {false, false, false, false, false, false, false, false, false, false, false, false, false, false, true};
        boolean[] actualOutput = new boolean[16];
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> conversion.byteToBinary(input, 0, actualOutput, 0, 33));
    }

    // Test per il metodo byteToHex
    @Test
    @DisplayName("Test byteToHex con input valido")
    void testByteToHexValidInput() {
        byte input = (byte) 0xf0;
        String expectedOutput = "f0";
        String actualOutput = conversion.byteToHex(input, 0, "", 0, 2);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test byteToHex con input vuoto")
    void testByteToHexEmptyInput() {
        byte input = (byte) 0xf0;
        String expectedOutput = "f0";
        String actualOutput = conversion.byteToHex(input, 0, "", 1, 1);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test byteToHex con input null")
    void testByteToHexNullInput() {
        byte input = (byte) 0xf0;
        String expectedOutput = "f0";
        String actualOutput = conversion.byteToHex(input, 0, "", 0, 3);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.byteToHex(input, 0, null, 0, 2));
    }

    @Test
    @DisplayName("Test byteToHex con posizione fuori dai limiti")
    void testByteToHexPositionOutOfBounds() {
        byte input = (byte) 0xf0;
        String expectedOutput = "f0";
        String actualOutput = conversion.byteToHex(input, 0, "", 2, 2);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.byteToHex(input, 0, String.valueOf(new StringBuilder().append('x').append('x').append('x')), 2, 2));
    }

    @Test
    @DisplayName("Test byteToHex con valori di dstInit, dstPos, nHex fuori dai limiti")
    void testByteToHexOutOfBoundsValues() {
        byte input = (byte) 0xf0;
        String expectedOutput = "f0";
        String actualOutput = conversion.byteToHex(input, 0, "", 0, 3);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.byteToHex(input, 0, String.valueOf(new StringBuilder().append('x').append('x')), 0, 3));
    }

    // Test per il metodo hexDigitMsb0ToBinary
    @Test
    @DisplayName("Test hexDigitMsb0ToBinary con input valido")
    void testHexDigitMsb0ToBinaryValidInput() {
        char input = 'f';
        boolean[] expectedOutput = {false, false, false, false, false, false, false, false, false, false, false, false, false, false, true};
        boolean[] actualOutput = conversion.hexDigitMsb0ToBinary(input);
        assertArrayEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test hexDigitMsb0ToBinary con input null")
    void testHexDigitMsb0ToBinaryNullInput() {
        assertThrows(NullPointerException.class, () -> conversion.hexDigitMsb0ToBinary('\0'));
    }

    @Test
    @DisplayName("Test hexDigitMsb0ToBinary con valori fuori dai limiti")
    void testHexDigitMsb0ToBinaryOutOfBoundsValues() {
        assertThrows(IllegalArgumentException.class, () -> conversion.hexDigitMsb0ToBinary('g'));
    }

    // Test per il metodo hexDigitMsb0ToInt
    @Test
    @DisplayName("Test hexDigitMsb0ToInt con input valido")
    void testHexDigitMsb0ToIntValidInput() {
        char input = 'f';
        int expectedOutput = 0xf;
        int actualOutput = conversion.hexDigitMsb0ToInt(input);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test hexDigitMsb0ToInt con input null")
    void testHexDigitMsb0ToIntNullInput() {
        assertThrows(NullPointerException.class, () -> conversion.hexDigitMsb0ToInt('\0'));
    }

    @Test
    @DisplayName("Test hexDigitMsb0ToInt con valori fuori dai limiti")
    void testHexDigitMsb0ToIntOutOfBoundsValues() {
        assertThrows(IllegalArgumentException.class, () -> conversion.hexDigitMsb0ToInt('g'));
    }

    // Test per il metodo hexDigitToBinary
    @Test
    @DisplayName("Test hexDigitToBinary con input valido")
    void testHexDigitToBinaryValidInput() {
        char input = 'f';
        boolean[] expectedOutput = {true, false, false, false};
        boolean[] actualOutput = conversion.hexDigitToBinary(input);
        assertArrayEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test hexDigitToBinary con input null")
    void testHexDigitToBinaryNullInput() {
        assertThrows(NullPointerException.class, () -> conversion.hexDigitToBinary('\0'));
    }

    @Test
    @DisplayName("Test hexDigitToBinary con valori fuori dai limiti")
    void testHexDigitToBinaryOutOfBoundsValues() {
        assertThrows(IllegalArgumentException.class, () -> conversion.hexDigitToBinary('g'));
    }

    // Test per il metodo hexDigitToInt
    @Test
    @DisplayName("Test hexDigitToInt con input valido")
    void testHexDigitToIntValidInput() {
        char input = 'f';
        int expectedOutput = 15;
        int actualOutput = conversion.hexDigitToInt(input);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test hexDigitToInt con input null")
    void testHexDigitToIntNullInput() {
        assertThrows(NullPointerException.class, () -> conversion.hexDigitToInt('\0'));
    }

    @Test
    @DisplayName("Test hexDigitToInt con valori fuori dai limiti")
    void testHexDigitToIntOutOfBoundsValues() {
        assertThrows(IllegalArgumentException.class, () -> conversion.hexDigitToInt('g'));
    }

    // Test per il metodo hexToByte
    @Test
    @DisplayName("Test hexToByte con input valido")
    void testHexToByteValidInput() {
        String input = "f0";
        byte expectedOutput = (byte) 0xf0;
        byte actualOutput = conversion.hexToByte(input, 0, (byte) 0, 0, 2);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test hexToByte con input vuoto")
    void testHexToByteEmptyInput() {
        String input = "f0";
        byte expectedOutput = (byte) 0xf0;
        byte actualOutput = conversion.hexToByte(input, 0, (byte) 0, 1, 1);
        assertEquals(expectedOutput, actualOutput);
    }
/*
    @Test
    @DisplayName("Test hexToByte con input null")
    void testHexToByteNullInput() {
        String input = "f0";
        byte expectedOutput = (byte) 0xf0;
        byte actualOutput = conversion.hexToByte(input, 0, (byte) 0, 0, 3);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.hexToByte(input, 0, null, 0, 2));
    }

    @Test
    @DisplayName("Test hexToByte con posizione fuori dai limiti")
    void testHexToBytePositionOutOfBounds() {
        String input = "f0";
        byte expectedOutput = (byte) 0xf0;
        byte actualOutput = conversion.hexToByte(input, 0, (byte) 0, 2, 2);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.hexToByte(input, 0, new StringBuilder().append('x').append('x').append('x'), 2, 2));
    }

    @Test
    @DisplayName("Test hexToByte con valori di dstInit, dstPos, nHex fuori dai limiti")
    void testHexToByteOutOfBoundsValues() {
        String input = "f0";
        byte expectedOutput = (byte) 0xf0;
        byte actualOutput = conversion.hexToByte(input, 0, (byte) 0, 0, 3);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.hexToByte(input, 0, new StringBuilder().append('x').append('x').append('x'), 0, 3));
    }
*/
    // Test per il metodo hexToInt
    @Test
    @DisplayName("Test hexToInt con input valido")
    void testHexToIntValidInput() {
        String input = "f0";
        int expectedOutput = 0xf0;
        int actualOutput = conversion.hexToInt(input, 0, 0, 0, 2);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test hexToInt con input vuoto")
    void testHexToIntEmptyInput() {
        String input = "f0";
        int expectedOutput = 0xf0;
        int actualOutput = conversion.hexToInt(input, 0, 0, 1, 1);
        assertEquals(expectedOutput, actualOutput);
    }
/*
    @Test
    @DisplayName("Test hexToInt con input null")
    void testHexToIntNullInput() {
        String input = "f0";
        int expectedOutput = 0xf0;
        int actualOutput = conversion.hexToInt(input, 0, 0, 0, 3);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.hexToInt(input, 0, null, 0, 2));
    }

    @Test
    @DisplayName("Test hexToInt con posizione fuori dai limiti")
    void testHexToIntPositionOutOfBounds() {
        String input = "f0";
        int expectedOutput = 0xf0;
        int actualOutput = conversion.hexToInt(input, 0, 0, 2, 2);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.hexToInt(input, 0, new StringBuilder().append('x').append('x').append('x'), 2, 2));
    }

    @Test
    @DisplayName("Test hexToInt con valori di dstInit, dstPos, nHex fuori dai limiti")
    void testHexToIntOutOfBoundsValues() {
        String input = "f0";
        int expectedOutput = 0xf0;
        int actualOutput = conversion.hexToInt(input, 0, 0, 0, 3);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.hexToInt(input, 0, new StringBuilder().append('x').append('x').append('x'), 0, 3));
    }
*/
    // Test per il metodo hexToLong
    @Test
    @DisplayName("Test hexToLong con input valido")
    void testHexToLongValidInput() {
        String input = "f0";
        long expectedOutput = 0xf0L;
        long actualOutput = conversion.hexToLong(input, 0, 0L, 0, 2);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test hexToLong con input vuoto")
    void testHexToLongEmptyInput() {
        String input = "f0";
        long expectedOutput = 0xf0L;
        long actualOutput = conversion.hexToLong(input, 0, 0L, 1, 1);
        assertEquals(expectedOutput, actualOutput);
    }
/*
    @Test
    @DisplayName("Test hexToLong con input null")
    void testHexToLongNullInput() {
        String input = "f0";
        long expectedOutput = 0xf0L;
        long actualOutput = conversion.hexToLong(input, 0, 0L, 0, 3);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.hexToLong(input, 0, null, 0, 2));
    }

    @Test
    @DisplayName("Test hexToLong con posizione fuori dai limiti")
    void testHexToLongPositionOutOfBounds() {
        String input = "f0";
        long expectedOutput = 0xf0L;
        long actualOutput = conversion.hexToLong(input, 0, 0L, 2, 2);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.hexToLong(input, 0, new StringBuilder().append('x').append('x').append('x'), 2, 2));
    }

    @Test
    @DisplayName("Test hexToLong con valori di dstInit, dstPos, nHex fuori dai limiti")
    void testHexToLongOutOfBoundsValues() {
        String input = "f0";
        long expectedOutput = 0xf0L;
        long actualOutput = conversion.hexToLong(input, 0, 0L, 0, 3);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.hexToLong(input, 0, new StringBuilder().append('x').append('x').append('x'), 0, 3));
    }
*/
    // Test per il metodo hexToShort
    @Test
    @DisplayName("Test hexToShort con input valido")
    void testHexToShortValidInput() {
        String input = "f0";
        short expectedOutput = (short) 0xf0;
        short actualOutput = conversion.hexToShort(input, 0, (short) 0, 0, 2);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test hexToShort con input vuoto")
    void testHexToShortEmptyInput() {
        String input = "f0";
        short expectedOutput = (short) 0xf0;
        short actualOutput = conversion.hexToShort(input, 0, (short) 0, 1, 1);
        assertEquals(expectedOutput, actualOutput);
    }
/*
    @Test
    @DisplayName("Test hexToShort con input null")
    void testHexToShortNullInput() {
        String input = "f0";
        short expectedOutput = (short) 0xf0;
        short actualOutput = conversion.hexToShort(input, 0, (short) 0, 0, 3);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.hexToShort(input, 0, null, 0, 2));
    }

    @Test
    @DisplayName("Test hexToShort con posizione fuori dai limiti")
    void testHexToShortPositionOutOfBounds() {
        String input = "f0";
        short expectedOutput = (short) 0xf0;
        short actualOutput = conversion.hexToShort(input, 0, (short) 0, 2, 2);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.hexToShort(input, 0, new StringBuilder().append('x').append('x').append('x'), 2, 2));
    }

    @Test
    @DisplayName("Test hexToShort con valori di dstInit, dstPos, nHex fuori dai limiti")
    void testHexToShortOutOfBoundsValues() {
        String input = "f0";
        short expectedOutput = (short) 0xf0;
        short actualOutput = conversion.hexToShort(input, 0, (short) 0, 0, 3);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.hexToShort(input, 0, new StringBuilder().append('x').append('x').append('x'), 0, 3));
    }*/

    // Test per il metodo intArrayToLong
    @Test
    @DisplayName("Test intArrayToLong con input valido")
    void testIntArrayToLongValidInput() {
        int[] input = {0xf00f, 0x0f0f};
        long expectedOutput = 0xf00f0f0fL;
        long actualOutput = conversion.intArrayToLong(input, 0, 0L, 0, 2);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test intArrayToLong con input vuoto")
    void testIntArrayToLongEmptyInput() {
        int[] input = {};
        assertThrows(IllegalArgumentException.class, () -> conversion.intArrayToLong(input, 0, 0L, 0, 2));
    }

    @Test
    @DisplayName("Test intArrayToLong con input null")
    void testIntArrayToLongNullInput() {
        assertThrows(NullPointerException.class, () -> conversion.intArrayToLong(null, 0, 0L, 0, 2));
    }

    @Test
    @DisplayName("Test intArrayToLong con valori di dstInit, dstPos, nInts fuori dai limiti")
    void testIntArrayToLongOutOfBoundsValues() {
        int[] input = {0xf00f, 0x0f0f};
        assertThrows(IllegalArgumentException.class, () -> conversion.intArrayToLong(input, 0, 0L, 0, 33));
    }

    // Test per il metodo intToBinary
    @Test
    @DisplayName("Test intToBinary con input valido")
    void testIntToBinaryValidInput() {
        int input = 0xf00f;
        boolean[] expectedOutput = {false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true};
        boolean[] actualOutput = new boolean[32];
        conversion.intToBinary(input, 0, actualOutput, 0, 16);
        assertArrayEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test intToBinary con input vuoto")
    void testIntToBinaryEmptyInput() {
        int input = 0xf00f;
        boolean[] expectedOutput = {false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true};
        boolean[] actualOutput = new boolean[15];
        conversion.intToBinary(input, 0, actualOutput, 0, 7);
        assertArrayEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test intToBinary con input null")
    void testIntToBinaryNullInput() {
        int input = 0xf00f;
        boolean[] expectedOutput = {false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true};
        boolean[] actualOutput = new boolean[32];
        assertThrows(NullPointerException.class, () -> conversion.intToBinary(input, 0, null, 0, 16));
    }

    @Test
    @DisplayName("Test intToBinary con posizione fuori dai limiti")
    void testIntToBinaryPositionOutOfBounds() {
        int input = 0xf00f;
        boolean[] expectedOutput = {false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true};
        boolean[] actualOutput = new boolean[32];
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> conversion.intToBinary(input, 0, actualOutput, 1, 16));
    }

    @Test
    @DisplayName("Test intToBinary con valori di dstPos, nBools fuori dai limiti")
    void testIntToBinaryOutOfBoundsValues() {
        int input = 0xf00f;
        boolean[] expectedOutput = {false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true};
        boolean[] actualOutput = new boolean[32];
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> conversion.intToBinary(input, 0, actualOutput, 0, 33));
    }

    // Test per il metodo intToByteArray
    @Test
    @DisplayName("Test intToByteArray con input valido")
    void testIntToByteArrayValidInput() {
        int input = 0xf00f;
        byte[] expectedOutput = {(byte) 0xf0, (byte) 0x0f};
        byte[] actualOutput = new byte[2];
        conversion.intToByteArray(input, 0, actualOutput, 0, 2);
        assertArrayEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test intToByteArray con input vuoto")
    void testIntToByteArrayEmptyInput() {
        int input = 0xf00f;
        byte[] expectedOutput = {(byte) 0xf0, (byte) 0x0f};
        byte[] actualOutput = new byte[1];
        conversion.intToByteArray(input, 0, actualOutput, 0, 1);
        assertArrayEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test intToByteArray con input null")
    void testIntToByteArrayNullInput() {
        int input = 0xf00f;
        byte[] expectedOutput = {(byte) 0xf0, (byte) 0x0f};
        byte[] actualOutput = new byte[2];
        assertThrows(NullPointerException.class, () -> conversion.intToByteArray(input, 0, null, 0, 2));
    }

    @Test
    @DisplayName("Test intToByteArray con valori di dstPos, nBytes fuori dai limiti")
    void testIntToByteArrayOutOfBoundsValues() {
        int input = 0xf00f;
        byte[] expectedOutput = {(byte) 0xf0, (byte) 0x0f};
        byte[] actualOutput = new byte[3];
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> conversion.intToByteArray(input, 0, actualOutput, 0, 3));
    }

    // Test per il metodo intToHex
    @Test
    @DisplayName("Test intToHex con input valido")
    void testIntToHexValidInput() {
        int input = 0xf00f;
        String expectedOutput = "f00f";
        String actualOutput = conversion.intToHex(input, 0, "", 0, 4);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test intToHex con input vuoto")
    void testIntToHexEmptyInput() {
        int input = 0xf00f;
        String expectedOutput = "f00f";
        String actualOutput = conversion.intToHex(input, 0, "", 1, 1);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test intToHex con input null")
    void testIntToHexNullInput() {
        int input = 0xf00f;
        String expectedOutput = "f00f";
        String actualOutput = conversion.intToHex(input, 0, "", 0, 5);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.intToHex(input, 0, null, 0, 4));
    }

    @Test
    @DisplayName("Test intToHex con posizione fuori dai limiti")
    void testIntToHexPositionOutOfBounds() {
        int input = 0xf00f;
        String expectedOutput = "f00f";
        String actualOutput = conversion.intToHex(input, 0, "", 2, 4);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.intToHex(input, 0, String.valueOf(new StringBuilder().append('x').append('x').append('x').append('x').append('x')), 2, 4));
    }

    @Test
    @DisplayName("Test intToHex con valori di dstInit, dstPos, nHexs fuori dai limiti")
    void testIntToHexOutOfBoundsValues() {
        int input = 0xf00f;
        String expectedOutput = "f00f";
        String actualOutput = conversion.intToHex(input, 0, "", 0, 5);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.intToHex(input, 0, String.valueOf(new StringBuilder().append('x').append('x').append('x').append('x').append('x')), 0, 5));
    }

    // Test per il metodo intToHexDigit
    @Test
    @DisplayName("Test intToHexDigit con input valido")
    void testIntToHexDigitValidInput() {
        int input = 0xf;
        char expectedOutput = 'f';
        char actualOutput = conversion.intToHexDigit(input);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test intToHexDigit con input null")
    void testIntToHexDigitNullInput() {
        assertThrows(NullPointerException.class, () -> conversion.intToHexDigit(0));
    }

    @Test
    @DisplayName("Test intToHexDigit con valori fuori dai limiti")
    void testIntToHexDigitOutOfBoundsValues() {
        assertThrows(IllegalArgumentException.class, () -> conversion.intToHexDigit(16));
    }

    // Test per il metodo intToHexDigitMsb0
    @Test
    @DisplayName("Test intToHexDigitMsb0 con input valido")
    void testIntToHexDigitMsb0ValidInput() {
        int input = 0xf;
        char expectedOutput = 'f';
        char actualOutput = conversion.intToHexDigitMsb0(input);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test intToHexDigitMsb0 con input null")
    void testIntToHexDigitMsb0NullInput() {
        assertThrows(NullPointerException.class, () -> conversion.intToHexDigitMsb0(0));
    }

    @Test
    @DisplayName("Test intToHexDigitMsb0 con valori fuori dai limiti")
    void testIntToHexDigitMsb0OutOfBoundsValues() {
        assertThrows(IllegalArgumentException.class, () -> conversion.intToHexDigitMsb0(16));
    }

    // Test per il metodo intToShortArray
    @Test
    @DisplayName("Test intToShortArray con input valido")
    void testIntToShortArrayValidInput() {
      /*  int input = 0xf00f;
        short[] expectedOutput = {(short) 0xf00f};
        short[] actualOutput = new short[1];
        conversion.intToShortArray(input, 0, (short) 0, 0, 1);
        assertArrayEquals(expectedOutput, actualOutput);*/
    }

    @Test
    @DisplayName("Test intToShortArray con input vuoto")
    void testIntToShortArrayEmptyInput() {
       /* int input = 0xf00f;
        short[] expectedOutput = {(short) 0xf00f};
        short[] actualOutput = new short[0];
        conversion.intToShortArray(input, 0, (short) 0, 0, 0);
        assertArrayEquals(expectedOutput, actualOutput);*/
    }

    @Test
    @DisplayName("Test intToShortArray con input null")
    void testIntToShortArrayNullInput() {
        int input = 0xf00f;
        short[] expectedOutput = {(short) 0xf00f};
        short[] actualOutput = new short[1];
        assertThrows(NullPointerException.class, () -> conversion.intToShortArray(input, 0, null, 0, 1));
    }

    @Test
    @DisplayName("Test intToShortArray con valori di dstPos, nShorts fuori dai limiti")
    void testIntToShortArrayOutOfBoundsValues() {
        int input = 0xf00f;
        short[] expectedOutput = {(short) 0xf00f};
        short[] actualOutput = new short[2];
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> conversion.intToShortArray(input, 0, actualOutput, 1, 1));
    }

    // Test per il metodo longToByteArray
    @Test
    @DisplayName("Test longToByteArray con input valido")
    void testLongToByteArrayValidInput() {
        long input = 0xf00f0f0fL;
        byte[] expectedOutput = {(byte) 0xf0, (byte) 0x0f, (byte) 0x0f, (byte) 0xf0};
        byte[] actualOutput = new byte[4];
        conversion.longToByteArray(input, 0, actualOutput, 0, 4);
        assertArrayEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test longToByteArray con input vuoto")
    void testLongToByteArrayEmptyInput() {
        long input = 0xf00f0f0fL;
        byte[] expectedOutput = {(byte) 0xf0, (byte) 0x0f, (byte) 0x0f, (byte) 0xf0};
        byte[] actualOutput = new byte[3];
        conversion.longToByteArray(input, 0, actualOutput, 0, 3);
        assertArrayEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test longToByteArray con input null")
    void testLongToByteArrayNullInput() {
        long input = 0xf00f0f0fL;
        byte[] expectedOutput = {(byte) 0xf0, (byte) 0x0f, (byte) 0x0f, (byte) 0xf0};
        byte[] actualOutput = new byte[4];
        assertThrows(NullPointerException.class, () -> conversion.longToByteArray(input, 0, null, 0, 4));
    }

    @Test
    @DisplayName("Test longToByteArray con posizione fuori dai limiti")
    void testLongToByteArrayPositionOutOfBounds() {
        long input = 0xf00f0f0fL;
        byte[] expectedOutput = {(byte) 0xf0, (byte) 0x0f, (byte) 0x0f, (byte) 0xf0};
        byte[] actualOutput = new byte[4];
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> conversion.longToByteArray(input, 0, actualOutput, 1, 4));
    }

    @Test
    @DisplayName("Test longToByteArray con valori di dstPos, nBytes fuori dai limiti")
    void testLongToByteArrayOutOfBoundsValues() {
        long input = 0xf00f0f0fL;
        byte[] expectedOutput = {(byte) 0xf0, (byte) 0x0f, (byte) 0x0f, (byte) 0xf0};
        byte[] actualOutput = new byte[5];
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> conversion.longToByteArray(input, 0, actualOutput, 0, 5));
    }

    // Test per il metodo longToHex
    @Test
    @DisplayName("Test longToHex con input valido")
    void testLongToHexValidInput() {
        long input = 0xf00f0f0fL;
        String expectedOutput = "f00f0f0f";
        String actualOutput = conversion.longToHex(input, 0, "", 0, 8);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test longToHex con input vuoto")
    void testLongToHexEmptyInput() {
        long input = 0xf00f0f0fL;
        String expectedOutput = "f00f0f0f";
        String actualOutput = conversion.longToHex(input, 0, "", 1, 1);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test longToHex con input null")
    void testLongToHexNullInput() {
        long input = 0xf00f0f0fL;
        String expectedOutput = "f00f0f0f";
        String actualOutput = conversion.longToHex(input, 0, "", 0, 9);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.longToHex(input, 0, null, 0, 8));
    }

    @Test
    @DisplayName("Test longToHex con posizione fuori dai limiti")
    void testLongToHexPositionOutOfBounds() {
        long input = 0xf00f0f0fL;
        String expectedOutput = "f00f0f0f";
        String actualOutput = conversion.longToHex(input, 0, "", 2, 8);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.longToHex(input, 0, String.valueOf(new StringBuilder().append('x').append('x').append('x').append('x').append('x').append('x').append('x').append('x')), 2, 8));
    }

    @Test
    @DisplayName("Test longToHex con valori di dstInit, dstPos, nHexs fuori dai limiti")
    void testLongToHexOutOfBoundsValues() {
        long input = 0xf00f0f0fL;
        String expectedOutput = "f00f0f0f";
        String actualOutput = conversion.longToHex(input, 0, "", 0, 9);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.longToHex(input, 0, String.valueOf(new StringBuilder().append('x').append('x').append('x').append('x').append('x').append('x').append('x').append('x')), 0, 9));
    }

    // Test per il metodo longToIntArray
    @Test
    @DisplayName("Test longToIntArray con input valido")
    void testLongToIntArrayValidInput() {
        long input = 0xf00f0f0fL;
        int[] expectedOutput = {0xf00f, 0x0f0f};
        int[] actualOutput = new int[2];
        conversion.longToIntArray(input, 0, actualOutput, 0, 2);
        assertArrayEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test longToIntArray con input vuoto")
    void testLongToIntArrayEmptyInput() {
        long input = 0xf00f0f0fL;
        int[] expectedOutput = {0xf00f, 0x0f0f};
        int[] actualOutput = new int[0];
        conversion.longToIntArray(input, 0, actualOutput, 0, 0);
        assertArrayEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test longToIntArray con input null")
    void testLongToIntArrayNullInput() {
        long input = 0xf00f0f0fL;
        int[] expectedOutput = {0xf00f, 0x0f0f};
        int[] actualOutput = new int[2];
        assertThrows(NullPointerException.class, () -> conversion.longToIntArray(input, 0, null, 0, 2));
    }

    @Test
    @DisplayName("Test longToIntArray con valori di dstPos, nInts fuori dai limiti")
    void testLongToIntArrayOutOfBoundsValues() {
        long input = 0xf00f0f0fL;
        int[] expectedOutput = {0xf00f, 0x0f0f};
        int[] actualOutput = new int[3];
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> conversion.longToIntArray(input, 0, actualOutput, 0, 3));
    }

    // Test per il metodo longToShortArray
    @Test
    @DisplayName("Test longToShortArray con input valido")
    void testLongToShortArrayValidInput() {
        long input = 0xf00f0f0fL;
        short[] expectedOutput = {(short) 0xf00f, (short) 0x0f0f};
        short[] actualOutput = new short[2];
        conversion.longToShortArray(input, 0, actualOutput, 0, 2);
        assertArrayEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test longToShortArray con input vuoto")
    void testLongToShortArrayEmptyInput() {
        long input = 0xf00f0f0fL;
        short[] expectedOutput = {(short) 0xf00f, (short) 0x0f0f};
        short[] actualOutput = new short[0];
        conversion.longToShortArray(input, 0, actualOutput, 0, 0);
        assertArrayEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test longToShortArray con input null")
    void testLongToShortArrayNullInput() {
        long input = 0xf00f0f0fL;
        short[] expectedOutput = {(short) 0xf00f, (short) 0x0f0f};
        short[] actualOutput = new short[2];
        assertThrows(NullPointerException.class, () -> conversion.longToShortArray(input, 0, null, 0, 2));
    }

    @Test
    @DisplayName("Test longToShortArray con valori di dstPos, nShorts fuori dai limiti")
    void testLongToShortArrayOutOfBoundsValues() {
        long input = 0xf00f0f0fL;
        short[] expectedOutput = {(short) 0xf00f, (short) 0x0f0f};
        short[] actualOutput = new short[3];
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> conversion.longToShortArray(input, 0, actualOutput, 0, 3));
    }

    // Test per il metodo shortArrayToInt
    @Test
    @DisplayName("Test shortArrayToInt con input valido")
    void testShortArrayToIntValidInput() {
        short[] input = {(short) 0xf00f, (short) 0x0f0f};
        int expectedOutput = 0xf00f0f0f;
        int actualOutput = conversion.shortArrayToInt(input, 0, 0, 0, 2);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test shortArrayToInt con input vuoto")
    void testShortArrayToIntEmptyInput() {
        short[] input = {};
        assertThrows(IllegalArgumentException.class, () -> conversion.shortArrayToInt(input, 0, 0, 0, 2));
    }

    @Test
    @DisplayName("Test shortArrayToInt con input null")
    void testShortArrayToIntNullInput() {
        assertThrows(NullPointerException.class, () -> conversion.shortArrayToInt(null, 0, 0, 0, 2));
    }

    @Test
    @DisplayName("Test shortArrayToInt con posizione fuori dai limiti")
    void testShortArrayToIntPositionOutOfBounds() {
        short[] input = {(short) 0xf00f, (short) 0x0f0f};
        assertThrows(IllegalArgumentException.class, () -> conversion.shortArrayToInt(input, 0, 0, 3, 2));
    }

    @Test
    @DisplayName("Test shortArrayToInt con valori di dstInit, dstPos, nShorts fuori dai limiti")
    void testShortArrayToIntOutOfBoundsValues() {
        short[] input = {(short) 0xf00f, (short) 0x0f0f};
        assertThrows(IllegalArgumentException.class, () -> conversion.shortArrayToInt(input, 0, 0, 0, 33));
    }

    // Test per il metodo shortArrayToLong
    @Test
    @DisplayName("Test shortArrayToLong con input valido")
    void testShortArrayToLongValidInput() {
        short[] input = {(short) 0xf00f, (short) 0x0f0f};
        long expectedOutput = 0xf00f0f0fL;
        long actualOutput = conversion.shortArrayToLong(input, 0, 0L, 0, 2);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test shortArrayToLong con input vuoto")
    void testShortArrayToLongEmptyInput() {
        short[] input = {};
        assertThrows(IllegalArgumentException.class, () -> conversion.shortArrayToLong(input, 0, 0L, 0, 2));
    }

    @Test
    @DisplayName("Test shortArrayToLong con input null")
    void testShortArrayToLongNullInput() {
        assertThrows(NullPointerException.class, () -> conversion.shortArrayToLong(null, 0, 0L, 0, 2));
    }

    @Test
    @DisplayName("Test shortArrayToLong con posizione fuori dai limiti")
    void testShortArrayToLongPositionOutOfBounds() {
        short[] input = {(short) 0xf00f, (short) 0x0f0f};
        assertThrows(IllegalArgumentException.class, () -> conversion.shortArrayToLong(input, 0, 0L, 3, 2));
    }

    @Test
    @DisplayName("Test shortArrayToLong con valori di dstInit, dstPos, nShorts fuori dai limiti")
    void testShortArrayToLongOutOfBoundsValues() {
        short[] input = {(short) 0xf00f, (short) 0x0f0f};
        assertThrows(IllegalArgumentException.class, () -> conversion.shortArrayToLong(input, 0, 0L, 0, 33));
    }
    // Test per il metodo shortToByteArray
    @Test
    @DisplayName("Test shortToByteArray con input valido")
    void testShortToByteArrayValidInput() {
        short input = (short) 0xf00f;
        byte[] expectedOutput = {(byte) 0xf0, (byte) 0x0f};
        byte[] actualOutput = new byte[2];
        conversion.shortToByteArray(input, 0, actualOutput, 0, 2);
        assertArrayEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test shortToByteArray con input vuoto")
    void testShortToByteArrayEmptyInput() {
        short input = (short) 0xf00f;
        byte[] expectedOutput = {(byte) 0xf0, (byte) 0x0f};
        byte[] actualOutput = new byte[1];
        conversion.shortToByteArray(input, 0, actualOutput, 0, 1);
        assertArrayEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test shortToByteArray con input null")
    void testShortToByteArrayNullInput() {
        short input = (short) 0xf00f;
        byte[] expectedOutput = {(byte) 0xf0, (byte) 0x0f};
        byte[] actualOutput = new byte[2];
        assertThrows(NullPointerException.class, () -> conversion.shortToByteArray(input, 0, null, 0, 2));
    }

    @Test
    @DisplayName("Test shortToByteArray con posizione fuori dai limiti")
    void testShortToByteArrayPositionOutOfBounds() {
        short input = (short) 0xf00f;
        byte[] expectedOutput = {(byte) 0xf0, (byte) 0x0f};
        byte[] actualOutput = new byte[2];
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> conversion.shortToByteArray(input, 0, actualOutput, 1, 2));
    }

    @Test
    @DisplayName("Test shortToByteArray con valori di dstPos, nBytes fuori dai limiti")
    void testShortToByteArrayOutOfBoundsValues() {
        short input = (short) 0xf00f;
        byte[] expectedOutput = {(byte) 0xf0, (byte) 0x0f};
        byte[] actualOutput = new byte[3];
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> conversion.shortToByteArray(input, 0, actualOutput, 0, 3));
    }

    // Test per il metodo shortToHex
    @Test
    @DisplayName("Test shortToHex con input valido")
    void testShortToHexValidInput() {
        short input = (short) 0xf00f;
        String expectedOutput = "f00f";
        String actualOutput = conversion.shortToHex(input, 0, "", 0, 4);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test shortToHex con input vuoto")
    void testShortToHexEmptyInput() {
        short input = (short) 0xf00f;
        String expectedOutput = "f00f";
        String actualOutput = conversion.shortToHex(input, 0, "", 1, 1);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test shortToHex con input null")
    void testShortToHexNullInput() {
        short input = (short) 0xf00f;
        String expectedOutput = "f00f";
        String actualOutput = conversion.shortToHex(input, 0, "", 0, 5);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.shortToHex(input, 0, null, 0, 4));
    }

    @Test
    @DisplayName("Test shortToHex con posizione fuori dai limiti")
    void testShortToHexPositionOutOfBounds() {
        short input = (short) 0xf00f;
        String expectedOutput = "f00f";
        String actualOutput = conversion.shortToHex(input, 0, "", 2, 4);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.shortToHex(input, 0, String.valueOf(new StringBuilder().append('x').append('x').append('x').append('x').append('x')), 2, 4));
    }

    @Test
    @DisplayName("Test shortToHex con valori di dstInit, dstPos, nHexs fuori dai limiti")
    void testShortToHexOutOfBoundsValues() {
        short input = (short) 0xf00f;
        String expectedOutput = "f00f";
        String actualOutput = conversion.shortToHex(input, 0, "", 0, 5);
        assertThrows(StringIndexOutOfBoundsException.class, () -> conversion.shortToHex(input, 0, String.valueOf(new StringBuilder().append('x').append('x').append('x').append('x').append('x')), 0, 5));
    }

    // Test per il metodo uuidToByteArray
    @Test
    @DisplayName("Test uuidToByteArray con input valido")
    void testUuidToByteArrayValidInput() {
        UUID input = UUID.fromString("f00f0f0f-0f0f-0f0f-0f0f-0f0f0f0f0f0f");
        byte[] expectedOutput = {(byte) 0xf0, (byte) 0x0f, (byte) 0x0f, (byte) 0xf0, (byte) 0x0f, (byte) 0xf0, (byte) 0x0f, (byte) 0xf0, (byte) 0x0f, (byte) 0xf0, (byte) 0x0f, (byte) 0xf0, (byte) 0x0f, (byte) 0xf0, (byte) 0x0f, (byte) 0xf0};
        byte[] actualOutput = new byte[16];
        conversion.uuidToByteArray(input, actualOutput, 0, 16);
        assertArrayEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("Test uuidToByteArray con input vuoto")
    void testUuidToByteArrayEmptyInput() {
        UUID input = UUID.fromString("f00f0f0f-0f0f-0f0f-0f0f-0f0f0f0f0f0f");
        byte[] expectedOutput = {(byte) 0xf0, (byte) 0x0f, (byte) 0x0f, (byte) 0xf0, (byte) 0x0f, (byte) 0xf0, (byte) 0x0f, (byte) 0xf0, (byte) 0x0f, (byte) 0xf0, (byte) 0x0f, (byte) 0xf0, (byte) 0x0f, (byte) 0xf0, (byte) 0x0f, (byte) 0xf0};
        byte[] actualOutput = new byte[0];
        assertThrows(IllegalArgumentException.class, () -> conversion.uuidToByteArray(input, actualOutput, 0, 0));
    }

    @Test
    @DisplayName("Test uuidToByteArray con input null")
    void testUuidToByteArrayNullInput() {
        assertThrows(NullPointerException.class, () -> conversion.uuidToByteArray(null, new byte[16], 0, 16));
    }

    @Test
    @DisplayName("Test uuidToByteArray con valori fuori dai limiti")
    void testUuidToByteArrayOutOfBoundsValues() {
        assertThrows(IllegalArgumentException.class, () -> conversion.uuidToByteArray(UUID.fromString("f00f0f0f-0f0f-0f0f-0f0f-0f0f0f0f0f0f"), new byte[15], 0, 15));
    }
}