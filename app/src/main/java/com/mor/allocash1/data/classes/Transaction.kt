package com.mor.allocash1.data.classes

//For every specific transaction that I made
data class Transaction(
    val title: String,
    val amount: Double,
    val category: CategoryType,
    val timestamp: Long = System.currentTimeMillis(),
    val isExpense: Boolean = true,
    val parentAction: String? = null // Title of the budget this transaction belongs to
)