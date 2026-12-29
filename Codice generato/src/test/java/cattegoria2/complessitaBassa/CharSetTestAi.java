package cattegoria2.complessitaBassa;

import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Map;
import java.util.HashMap;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.Arrays;

class CharSetTestAi {
    @Test
    void testCharSetInstance() {
        // Test con set vuoto
        CharSet emptyCharSet = CharSet.getInstance(StringUtils.EMPTY);
        Assertions.assertTrue(emptyCharSet.set.isEmpty());

        // Test con set di un carattere
        CharSet singleCharSet = CharSet.getInstance("a");
        Assertions.assertEquals(1, singleCharSet.set.size());
        Assertions.assertTrue(singleCharSet.set.contains(CharRange.is('a')));

        // Test con set di una sequenza di caratteri
        CharSet rangeCharSet = CharSet.getInstance("a-e");
        Assertions.assertEquals(1, rangeCharSet.set.size());
        Assertions.assertTrue(rangeCharSet.set.contains(CharRange.isIn('a', 'e')));

        // Test con set di caratteri negati
        CharSet negatedCharSet = CharSet.getInstance("^a-e");
        Assertions.assertEquals(1, negatedCharSet.set.size());
        Assertions.assertTrue(negatedCharSet.set.contains(CharRange.isNotIn('a', 'e')));

        // Test con set di combinazioni di caratteri
        CharSet combinationCharSet = CharSet.getInstance("a-c^d-f");
        Assertions.assertEquals(2, combinationCharSet.set.size());
        Assertions.assertTrue(combinationCharSet.set.contains(CharRange.isIn('a', 'c')));
        Assertions.assertTrue(combinationCharSet.set.contains(CharRange.isNotIn('d', 'f')));
    }

    @Test
    void testAdd() {
        CharSet charSet = new CharSet();
        charSet.add("a-z");
        Assertions.assertEquals(1, charSet.set.size());
        Assertions.assertTrue(charSet.set.contains(CharRange.is('a')));

        charSet.add("a-c");
        Assertions.assertEquals(2, charSet.set.size());
        Assertions.assertTrue(charSet.set.contains(CharRange.isIn('a', 'c')));

        charSet.add("^a-e");
        Assertions.assertEquals(3, charSet.set.size());
        Assertions.assertTrue(charSet.set.contains(CharRange.isNotIn('a', 'e')));

        charSet.add("a-c^d-f");
        Assertions.assertEquals(4, charSet.set.size());
        Assertions.assertTrue(charSet.set.contains(CharRange.isIn('a', 'c')));
        Assertions.assertTrue(charSet.set.contains(CharRange.isNotIn('d', 'f')));
    }

    @Test
    void testContains() {
        CharSet charSet = new CharSet();
        charSet.add("a-c");
        Assertions.assertTrue(charSet.contains('a'));
        Assertions.assertTrue(charSet.contains('b'));
        Assertions.assertTrue(charSet.contains('c'));
        Assertions.assertFalse(charSet.contains('d'));
        Assertions.assertFalse(charSet.contains('x'));

        charSet.add("^a-e");
        Assertions.assertFalse(charSet.contains('a'));
        Assertions.assertFalse(charSet.contains('b'));
        Assertions.assertFalse(charSet.contains('c'));
        Assertions.assertTrue(charSet.contains('d'));
        Assertions.assertTrue(charSet.contains('f'));
    }

    @Test
    void testEquals() {
        CharSet charSet1 = new CharSet();
        charSet1.add("a-c");

        CharSet charSet2 = new CharSet();
        charSet2.add("a-c");

        Assertions.assertTrue(charSet1.equals(charSet2));

        CharSet charSet3 = new CharSet();
        charSet3.add("a-c");
        charSet3.add("d-f");

        Assertions.assertFalse(charSet1.equals(charSet3));

        CharSet charSet4 = new CharSet();
        charSet4.add("x-y");

        Assertions.assertFalse(charSet1.equals(charSet4));

        CharSet charSet5 = new CharSet();
        charSet5.add("a-c");
        charSet5.add("^d-f");

        Assertions.assertFalse(charSet1.equals(charSet5));
    }

    @Test
    void testGetCharRanges() {
        CharSet charSet = new CharSet();
        charSet.add("a-c");
        charSet.add("^d-f");

        CharRange[] charRanges = charSet.getCharRanges();
        Assertions.assertEquals(2, charRanges.length);
        Assertions.assertTrue(Arrays.stream(charRanges).anyMatch(range -> range.equals(CharRange.isIn('a', 'c'))));
        Assertions.assertTrue(Arrays.stream(charRanges).anyMatch(range -> range.equals(CharRange.isNotIn('d', 'f'))));
    }

    @Test
    void testHashCode() {
        CharSet charSet1 = new CharSet();
        charSet1.add("a-c");

        CharSet charSet2 = new CharSet();
        charSet2.add("a-c");

        Assertions.assertEquals(charSet1.hashCode(), charSet2.hashCode());

        CharSet charSet3 = new CharSet();
        charSet3.add("a-c");
        charSet3.add("d-f");

        Assertions.assertNotEquals(charSet1.hashCode(), charSet3.hashCode());

        CharSet charSet4 = new CharSet();
        charSet4.add("x-y");

        Assertions.assertNotEquals(charSet1.hashCode(), charSet4.hashCode());

        CharSet charSet5 = new CharSet();
        charSet5.add("a-c");
        charSet5.add("^d-f");

        Assertions.assertNotEquals(charSet1.hashCode(), charSet5.hashCode());
    }

    @Test
    void testToString() {
        CharSet charSet = new CharSet();
        charSet.add("a-c");
        charSet.add("^d-f");

        String expected = "[isIn(a, c), isNotIn(d, f)]";
        Assertions.assertEquals(expected, charSet.toString());
    }
}