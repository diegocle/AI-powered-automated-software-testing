package cattegoria2.complessitaModerata;


import org.jfree.data.time.RegularTimePeriod;
import org.jfree.data.time.TimePeriodFormatException;
import org.jfree.data.time.Year;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MonthTestAi {

    private Month month;
    private Calendar calendar;

    @BeforeEach
    void setUp() {
        calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
    }

    @Test
    @DisplayName("Test constructor with current system time")
    void testConstructorWithCurrentSystemTime() {
        month = new Month();
        assertNotNull(month);
    }

    @Test
    @DisplayName("Test constructor with valid month and year")
    void testConstructorWithValidMonthAndYear() {
        month = new Month(1, 2022);
        assertNotNull(month);
        assertTrue(month.getMonth() == 1 && month.getYearValue() == 2022);
    }

    @Test
    @DisplayName("Test constructor with invalid month")
    void testConstructorWithInvalidMonth() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Month(0, 2022));
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Month(13, 2022));
    }

    @Test
    @DisplayName("Test constructor with valid month and Year object")
    void testConstructorWithValidMonthAndYearObject() {
        Year year = new Year(2022);
        month = new Month(1, year);
        assertNotNull(month);
        assertTrue(month.getMonth() == 1 && month.getYearValue() == 2022);
    }

    @Test
    @DisplayName("Test constructor with invalid month and Year object")
    void testConstructorWithInvalidMonthAndYearObject() {
        Year year = new Year(2022);
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Month(0, year));
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Month(13, year));
    }

    @Test
    @DisplayName("Test constructor with Date object")
    void testConstructorWithDateObject() {
        calendar.set(2022, Calendar.JANUARY, 1, 0, 0, 0);
        Date time = calendar.getTime();
        month = new Month(time);
        assertNotNull(month);
        assertTrue(month.getMonth() == 1 && month.getYearValue() == 2022);
    }

    @Test
    @DisplayName("Test constructor with Date, TimeZone, and Locale")
    void testConstructorWithDateTimeZoneLocale() {
        calendar.set(2022, Calendar.JANUARY, 1, 0, 0, 0);
        Date time = calendar.getTime();
        month = new Month(time, TimeZone.getTimeZone("UTC"), Locale.getDefault());
        assertNotNull(month);
        assertTrue(month.getMonth() == 1 && month.getYearValue() == 2022);
    }

    @Test
    @DisplayName("Test constructor with Date and Calendar")
    void testConstructorWithDateAndCalendar() {
        calendar.set(2022, Calendar.JANUARY, 1, 0, 0, 0);
        Date time = calendar.getTime();
        month = new Month(time, calendar);
        assertNotNull(month);
        assertTrue(month.getMonth() == 1 && month.getYearValue() == 2022);
    }

    @Test
    @DisplayName("Test getYear method")
    void testGetYear() {
        month = new Month(1, 2022);
        Year year = month.getYear();
        assertNotNull(year);
        assertTrue(year.getYear() == 2022);
    }

    @Test
    @DisplayName("Test getYearValue method")
    void testGetYearValue() {
        month = new Month(1, 2022);
        int yearValue = month.getYearValue();
        assertTrue(yearValue == 2022);
    }

    @Test
    @DisplayName("Test getMonth method")
    void testGetMonth() {
        month = new Month(1, 2022);
        int monthValue = month.getMonth();
        assertTrue(monthValue == 1);
    }

    @Test
    @DisplayName("Test getFirstMillisecond method")
    void testGetFirstMillisecond() {
        month = new Month(1, 2022);
        long firstMillisecond = month.getFirstMillisecond();
        assertTrue(firstMillisecond > 0);
    }

    @Test
    @DisplayName("Test getLastMillisecond method")
    void testGetLastMillisecond() {
        month = new Month(1, 2022);
        long lastMillisecond = month.getLastMillisecond();
        assertTrue(lastMillisecond > 0);
    }

    @Test
    @DisplayName("Test peg method")
    void testPeg() {
        month = new Month(1, 2022);
        month.peg(calendar);
        assertTrue(month.getFirstMillisecond() > 0 && month.getLastMillisecond() > 0);
    }

    @Test
    @DisplayName("Test previous method with valid month")
    void testPreviousWithValidMonth() {
        month = new Month(2, 2022);
        RegularTimePeriod previous = month.previous();
        assertNotNull(previous);
        assertTrue(previous instanceof Month && ((Month) previous).getMonth() == 1 && ((Month) previous).getYearValue() == 2022);
    }

    @Test
    @DisplayName("Test previous method with January")
    void testPreviousWithJanuary() {
        month = new Month(1, 2022);
        RegularTimePeriod previous = month.previous();
        assertNotNull(previous);
        assertTrue(previous == null);
    }

    @Test
    @DisplayName("Test next method with valid month")
    void testNextWithValidMonth() {
        month = new Month(11, 2022);
        RegularTimePeriod next = month.next();
        assertNotNull(next);
        assertTrue(next instanceof Month && ((Month) next).getMonth() == 12 && ((Month) next).getYearValue() == 2022);
    }

    @Test
    @DisplayName("Test next method with December")
    void testNextWithDecember() {
        month = new Month(12, 2022);
        RegularTimePeriod next = month.next();
        assertNotNull(next);
        assertTrue(next == null);
    }

    @Test
    @DisplayName("Test getSerialIndex method")
    void testGetSerialIndex() {
        month = new Month(1, 2022);
        long serialIndex = month.getSerialIndex();
        assertTrue(serialIndex == 2022 * 12L + 1);
    }

    @Test
    @DisplayName("Test toString method")
    void testToString() {
        month = new Month(1, 2022);
        String expected = "January 2022";
        String actual = month.toString();
        assertTrue(actual.equals(expected));
    }

    @Test
    @DisplayName("Test equals method with same object")
    void testEqualsWithSameObject() {
        month = new Month(1, 2022);
        boolean result = month.equals(month);
        assertTrue(result);
    }

    @Test
    @DisplayName("Test equals method with different object types")
    void testEqualsWithDifferentObjectTypes() {
        month = new Month(1, 2022);
        boolean result = month.equals("String");
        assertTrue(!result);
    }

    @Test
    @DisplayName("Test equals method with different Month objects")
    void testEqualsWithDifferentMonthObjects() {
        month = new Month(1, 2022);
        Month otherMonth = new Month(2, 2022);
        boolean result = month.equals(otherMonth);
        assertTrue(!result);
    }

    @Test
    @DisplayName("Test equals method with same Month objects")
    void testEqualsWithSameMonthObjects() {
        month = new Month(1, 2022);
        Month otherMonth = new Month(1, 2022);
        boolean result = month.equals(otherMonth);
        assertTrue(result);
    }

    @Test
    @DisplayName("Test hashCode method")
    void testHashCode() {
        month = new Month(1, 2022);
        int hashCode = month.hashCode();
        assertTrue(hashCode > 0);
    }

    @Test
    @DisplayName("Test compareTo method with same Month object")
    void testCompareToWithSameMonthObject() {
        month = new Month(1, 2022);
        int result = month.compareTo(month);
        assertTrue(result == 0);
    }

    @Test
    @DisplayName("Test compareTo method with different Month objects (same year)")
    void testCompareToWithDifferentMonthObjectsSameYear() {
        month = new Month(1, 2022);
        Month otherMonth = new Month(2, 2022);
        int result = month.compareTo(otherMonth);
        assertTrue(result < 0);
    }

    @Test
    @DisplayName("Test compareTo method with different Month objects (different years)")
    void testCompareToWithDifferentMonthObjectsDifferentYears() {
        month = new Month(1, 2022);
        Month otherMonth = new Month(1, 2021);
        int result = month.compareTo(otherMonth);
        assertTrue(result > 0);
    }

    @Test
    @DisplayName("Test compareTo method with RegularTimePeriod object")
    void testCompareToWithRegularTimePeriodObject() {
        month = new Month(1, 2022);
        RegularTimePeriod otherTimePeriod = null;
        int result = month.compareTo(otherTimePeriod);
        assertTrue(result > 0);
    }

    @Test
    @DisplayName("Test compareTo method with non-TimePeriod object")
    void testCompareToWithNonTimePeriodObject() {
        month = new Month(1, 2022);
        String otherObject = "String";
        int result = month.compareTo(otherObject);
        assertTrue(result > 0);
    }

    @Test
    @DisplayName("Test getFirstMillisecond method with supplied Calendar")
    void testGetFirstMillisecondWithSuppliedCalendar() {
        month = new Month(1, 2022);
        long firstMillisecond = month.getFirstMillisecond(calendar);
        assertTrue(firstMillisecond > 0);
    }

    @Test
    @DisplayName("Test getLastMillisecond method with supplied Calendar")
    void testGetLastMillisecondWithSuppliedCalendar() {
        month = new Month(1, 2022);
        long lastMillisecond = month.getLastMillisecond(calendar);
        assertTrue(lastMillisecond > 0);
    }

    @Test
    @DisplayName("Test parseMonth method with valid input")
    void testParseMonthWithValidInput() throws ParseException {
        String input = "2022-01";
        Month parsedMonth = Month.parseMonth(input);
        assertNotNull(parsedMonth);
        assertTrue(parsedMonth.getMonth() == 1 && parsedMonth.getYearValue() == 2022);
    }

    @Test
    @DisplayName("Test parseMonth method with invalid input")
    void testParseMonthWithInvalidInput() {
        String input = "invalid-input";
        Assertions.assertThrows(TimePeriodFormatException.class, () -> Month.parseMonth(input));
    }

    @Test
    @DisplayName("Test parseMonth method with different input formats")
    void testParseMonthWithDifferentInputFormats() throws ParseException {
        String input1 = "2022-01";
        Month parsedMonth1 = Month.parseMonth(input1);
        assertNotNull(parsedMonth1);
        assertTrue(parsedMonth1.getMonth() == 1 && parsedMonth1.getYearValue() == 2022);

        String input2 = "01-2022";
        Month parsedMonth2 = Month.parseMonth(input2);
        assertNotNull(parsedMonth2);
        assertTrue(parsedMonth2.getMonth() == 1 && parsedMonth2.getYearValue() == 2022);

        String input3 = "invalid-input";
        Assertions.assertThrows(TimePeriodFormatException.class, () -> Month.parseMonth(input3));
    }

}