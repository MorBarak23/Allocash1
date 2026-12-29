package com.mor.allocash1.data.local

import com.mor.allocash1.data.classes.Action
import com.mor.allocash1.data.classes.CategoryType
import com.mor.allocash1.data.classes.Transaction
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Test

class ActionDatabaseTest {

    @After
    fun clearDatabase() {
        ActionDatabase.updateActions(emptyList())
        ActionDatabase.updateTransactions(emptyList())
    }

    private fun spent(action: Action) = action.weeklyDetails.sumOf { it.spent }

    @Test
    fun budgetsInTheSameCategory_doNotShareSpending() {
        val bus = Action("Bus", 200.0, category = CategoryType.TRANSPORTATION)
        val fuel = Action("Fuel", 400.0, category = CategoryType.TRANSPORTATION)
        ActionDatabase.updateActions(listOf(bus, fuel))
        ActionDatabase.updateTransactions(
            listOf(
                Transaction("Ticket", 30.0, CategoryType.TRANSPORTATION, parentAction = "Bus"),
                Transaction("Gas station", 120.0, CategoryType.TRANSPORTATION, parentAction = "Fuel")
            )
        )

        assertEquals(30.0, spent(bus), 0.001)
        assertEquals(120.0, spent(fuel), 0.001)
    }

    @Test
    fun transactionWithoutParent_stillCountsByCategory() {
        val food = Action("Food", 500.0, category = CategoryType.FOOD)
        ActionDatabase.updateActions(listOf(food))
        ActionDatabase.updateTransactions(listOf(Transaction("Pizza", 42.0, CategoryType.FOOD)))

        assertEquals(42.0, spent(food), 0.001)
    }

    @Test
    fun incomeIsNotCountedAsSpending() {
        val food = Action("Food", 500.0, category = CategoryType.FOOD)
        ActionDatabase.updateActions(listOf(food))
        ActionDatabase.updateTransactions(
            listOf(Transaction("Refund", 42.0, CategoryType.FOOD, isExpense = false, parentAction = "Food"))
        )

        assertEquals(0.0, spent(food), 0.001)
    }

    @Test
    fun weeklyBudgets_addUpToTheMonthlyBudget() {
        val food = Action("Food", 500.0, category = CategoryType.FOOD)
        ActionDatabase.updateActions(listOf(food))

        assertEquals(500.0, food.weeklyDetails.sumOf { it.total }, 0.001)
    }
}
