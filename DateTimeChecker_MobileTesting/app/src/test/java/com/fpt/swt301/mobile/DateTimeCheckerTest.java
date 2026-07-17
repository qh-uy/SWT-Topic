package com.fpt.swt301.mobile;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Local unit tests for the core logic (JVM, no device needed).
 * Mirrors the Unit Testing topic so the core logic is proven
 * before it is exercised through the mobile UI with Espresso.
 */
public class DateTimeCheckerTest {

    @Test
    public void testIsLeapYear_DivisibleBy400() {
        assertTrue(DateTimeChecker.isLeapYear(2000));
    }

    @Test
    public void testIsLeapYear_DivisibleBy100ButNot400() {
        assertFalse(DateTimeChecker.isLeapYear(1900));
    }

    @ParameterizedTest(name = "Date: {0}/{1}/{2} -> Valid: {3}")
    @CsvSource({
            "1, 1, 2023, true",
            "31, 12, 2023, true",
            "29, 2, 2024, true",
            "28, 2, 2023, true",
            "32, 1, 2023, false",
            "0, 1, 2023, false",
            "31, 4, 2023, false",
            "29, 2, 2023, false",
            "15, 13, 2023, false",
            "15, 0, 2023, false",
            "15, 5, -2023, false"
    })
    public void testIsValidDate(int day, int month, int year, boolean expectedValid) {
        assertEquals(expectedValid, DateTimeChecker.isValidDate(day, month, year));
    }
}
