package com.example.mytodolist;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.matcher.ViewMatchers;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class MainActivityTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void testAddTask() {
        // Type a task into EditText
        Espresso.onView(ViewMatchers.withId(R.id.editText))
                .perform(ViewActions.typeText("Buy Milk"), ViewActions.closeSoftKeyboard());

        // Click the Add button
        Espresso.onView(ViewMatchers.withId(R.id.button))
                .perform(ViewActions.click());

        // Verify the task appears in the list
        Espresso.onView(ViewMatchers.withText("Buy Milk"))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }
}
