package com.example.mediatekformationmobile;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.pressBack;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.mediatekformationmobile.view.MainActivity;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Scénario fonctionnel : navigation depuis le menu vers les listes.
 */
@RunWith(AndroidJUnit4.class)
public class NavigationInstrumentedTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule = new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void menuPermetOuvrirLesFormationsEtLesFavoris() {
        onView(withId(R.id.btnFormations)).perform(click());
        onView(withId(R.id.txtFiltre)).check(matches(isDisplayed()));
        onView(withId(R.id.lstFormations)).check(matches(isDisplayed()));

        pressBack();

        onView(withId(R.id.btnFavoris)).perform(click());
        onView(withId(R.id.txtFiltre)).check(matches(isDisplayed()));
        onView(withId(R.id.lstFormations)).check(matches(isDisplayed()));
    }
}
