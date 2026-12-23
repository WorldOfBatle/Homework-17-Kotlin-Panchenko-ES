package com.example.homework17

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NavigationTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun bottomNavigation_opensDetailsScreen() {
        onView(withId(R.id.detailsFragment)).perform(click())

        onView(withId(R.id.titleText)).check(matches(isDisplayed()))
        onView(withId(R.id.titleText)).check(matches(withText(R.string.details_title)))
        onView(withId(R.id.hintText)).check(matches(withText(R.string.details_placeholder)))
    }

    @Test
    fun bottomNavigation_opensFiltersScreen() {
        onView(withId(R.id.detailsFragment)).perform(click())
        onView(withId(R.id.filtersFragment)).perform(click())

        onView(withId(R.id.title)).check(matches(isDisplayed()))
        onView(withId(R.id.title)).check(matches(withText(R.string.filters_title)))
    }
}