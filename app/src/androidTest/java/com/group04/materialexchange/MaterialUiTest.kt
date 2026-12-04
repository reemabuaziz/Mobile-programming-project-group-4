
package com.group04.materialexchange

import androidx.compose.runtime.*
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.group04.materialexchange.domain.*
import com.group04.materialexchange.ui.screens.HomeFeedScreen
import com.group04.materialexchange.ui.screens.ItemDetailsScreen
import com.group04.materialexchange.ui.theme.ExchangeTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MaterialUiTest {

    @get:Rule
    val rule = createComposeRule()

    private val sampleItem = MaterialItem(
        id = "arduino",
        title = "Arduino Uno R3",
        category = "Boards",
        condition = "Good",
        quantity = 1,
        exchangeType = "Free",
        pickupArea = "Engineering College",
        ownerId = "ahmed",
        ownerName = "Ahmed",
        photo = "arduino",
        description = "Working Arduino board"
    )

    private val secondItem = MaterialItem(
        id = "pla",
        title = "PLA Filament - Black",
        category = "Filament",
        condition = "Like New",
        quantity = 1,
        exchangeType = "Exchange",
        pickupArea = "Library",
        ownerId = "sara",
        ownerName = "Sara",
        photo = "filament"
    )

    private val testData = ExchangeData(
        student = Student(
            "test-user",
            "Test Student",
            "test@iau.edu.sa"
        ),
        listings = listOf(sampleItem, secondItem)
    )

    @Test
    fun openingListingDisplaysCorrectDetails() {
        rule.setContent {
            var selectedItem by remember {
                mutableStateOf<String?>(null)
            }

            ExchangeTheme {
                val itemId = selectedItem

                if (itemId == null) {
                    HomeFeedScreen(testData) {
                        selectedItem = it
                    }
                } else {
                    ItemDetailsScreen(
                        itemId = itemId,
                        data = testData,
                        busy = false,
                        onRequest = { _, _ -> },
                        back = { selectedItem = null },
                        activity = {}
                    )
                }
            }
        }

        rule.onNodeWithText("Arduino Uno R3")
            .performScrollTo()
            .performClick()

        rule.onNodeWithText("Item Details")
            .assertIsDisplayed()

        rule.onNodeWithText("Arduino Uno R3")
            .assertExists()

        rule.onNodeWithText("Category: Boards")
            .assertExists()

        rule.onNodeWithText("Condition: Good")
            .assertExists()

        rule.onNodeWithText("Quantity: 1")
            .assertExists()

        rule.onNodeWithText("Pickup Area: Engineering College")
            .assertExists()

        rule.onNodeWithText("Request Material")
            .performScrollTo()
            .assertIsDisplayed()
    }

    @Test
    fun searchDisplaysMatchingMaterial() {
        rule.setContent {
            ExchangeTheme {
                HomeFeedScreen(testData) {}
            }
        }

        rule.onNodeWithText("Search materials...")
            .performTextInput("Arduino")

        rule.onNodeWithText("Arduino Uno R3")
            .assertExists()

        rule.onNodeWithText("PLA Filament - Black")
            .assertDoesNotExist()

        rule.onNodeWithText("1 materials found")
            .assertExists()
    }
}
