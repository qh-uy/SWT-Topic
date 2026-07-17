package com.fpt.swt301.mobile;

import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.clearText;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

/**
 * UI (instrumented) tests driving the real Android app with Espresso.
 * Runs on an emulator or physical device.
 *
 * Same test-design as the other topics:
 *  - Boundary Value Analysis (29/2 leap, 31/4 invalid...)
 *  - Equivalence Partitioning (valid vs invalid inputs)
 */
@RunWith(AndroidJUnit4.class)
public class DateTimeCheckerEspressoTest {

    private void enterDateAndCheck(String day, String month, String year) {
        onView(withId(R.id.edtDay)).perform(clearText(), typeText(day), closeSoftKeyboard());
        onView(withId(R.id.edtMonth)).perform(clearText(), typeText(month), closeSoftKeyboard());
        onView(withId(R.id.edtYear)).perform(clearText(), typeText(year), closeSoftKeyboard());
        onView(withId(R.id.btnCheck)).perform(click());
    }

    @Test
    public void validLeapDay_showsValid() {
        try (ActivityScenario<MainActivity> scenario = ActivityScenario.launch(MainActivity.class)) {
            enterDateAndCheck("29", "2", "2024");
            onView(withId(R.id.txtResult)).check(matches(withText("VALID")));
        }
    }

    @Test
    public void nonLeapFeb29_showsInvalid() {
        try (ActivityScenario<MainActivity> scenario = ActivityScenario.launch(MainActivity.class)) {
            enterDateAndCheck("29", "2", "2023");
            onView(withId(R.id.txtResult)).check(matches(withText("INVALID")));
        }
    }

    @Test
    public void april31_showsInvalid() {
        try (ActivityScenario<MainActivity> scenario = ActivityScenario.launch(MainActivity.class)) {
            enterDateAndCheck("31", "4", "2023");
            onView(withId(R.id.txtResult)).check(matches(withText("INVALID")));
        }
    }

    @Test
    public void upperBoundary_showsValid() {
        try (ActivityScenario<MainActivity> scenario = ActivityScenario.launch(MainActivity.class)) {
            enterDateAndCheck("31", "12", "2023");
            onView(withId(R.id.txtResult)).check(matches(withText("VALID")));
        }
    }
}
