package com.fpt.swt301.mobile;

/**
 * Core SUT (System Under Test) - identical logic to the other SWT topics.
 * Kept as pure Java so the mobile UI is just a thin wrapper around it.
 */
public class DateTimeChecker {

    public static boolean isLeapYear(int year) {
        if (year < 0) {
            return false;
        }
        if (year % 400 == 0) {
            return true;
        }
        if (year % 100 == 0) {
            return false;
        }
        return year % 4 == 0;
    }

    public static int getDaysInMonth(int month, int year) {
        if (month < 1 || month > 12 || year < 0) {
            return -1; // Invalid month or year
        }

        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                return 31;
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                return isLeapYear(year) ? 29 : 28;
            default:
                return -1;
        }
    }

    public static boolean isValidDate(int day, int month, int year) {
        if (year < 0) {
            return false;
        }
        if (month < 1 || month > 12) {
            return false;
        }
        int daysInMonth = getDaysInMonth(month, year);
        if (day < 1 || day > daysInMonth) {
            return false;
        }
        return true;
    }
}
