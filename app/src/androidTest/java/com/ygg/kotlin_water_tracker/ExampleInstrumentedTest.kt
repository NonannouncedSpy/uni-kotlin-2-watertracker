package com.ygg.kotlin_water_tracker

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.ygg.kotlin_water_tracker.ui.theme.KotlinwatertrackerTheme

import org.junit.Test
import org.junit.runner.RunWith

import org.junit.Assert.*
import org.junit.Rule

class WaterTrackerUiTest {
    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun testAdd() {
        composeTestRule.setContent {
            KotlinwatertrackerTheme {
                WaterTracker()
            }
        }

        composeTestRule.onNodeWithText("+250", substring = true).assertExists() // check if button exists
        composeTestRule.onNodeWithText("0").assertExists() // watercount is initially 0
        composeTestRule.onNodeWithText("+250", substring = true).performClick() // click button
        composeTestRule.onNodeWithText("+250", substring = true).performClick() // click button
        composeTestRule.onNodeWithText("500").assertExists() // watercount now 500
    }

    @Test
    fun testEndDay() {
        composeTestRule.setContent {
            KotlinwatertrackerTheme {
                WaterTracker()
            }
        }

        fun drink(times: Int) {
            for (i in 1..times)
                composeTestRule.onNodeWithText("+250", substring = true).performClick()
        }

        composeTestRule.onNodeWithText("0").assertExists() // watercount is initially 0
        composeTestRule.onNodeWithText("подряд: 0", substring = true).assertExists() // streak initially 0

        drink(6) // drink to 1500
        composeTestRule.onNodeWithText("1500").assertExists() // watercount is 1500

        // case 1 - streak condition met
        composeTestRule.onNodeWithText("Завершить", substring = true).performClick() // click end day
        composeTestRule.onNodeWithText("0").assertExists() // watercount reset
        composeTestRule.onNodeWithText("подряд: 1", substring = true).assertExists() // streak now 1

        drink(3) // drink to less than 1500

        // case 2 - streak condition not met, reset
        composeTestRule.onNodeWithText("Завершить", substring = true).performClick() // click end day
        composeTestRule.onNodeWithText("0").assertExists() // watercount reset
        composeTestRule.onNodeWithText("подряд: 0", substring = true).assertExists() // streak reset
    }
}