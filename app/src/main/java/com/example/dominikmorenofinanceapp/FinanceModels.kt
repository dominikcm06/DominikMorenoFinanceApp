package com.example.dominikmorenofinanceapp

import androidx.compose.ui.graphics.Color

data class User(
    val name: String,
    val balance: Double
)

data class SummaryCard(
    val title: String,
    val amount: String,
    val backgroundColor: Color
)

data class Transaction(
    val id: Int,
    val name: String,
    val category: String,
    val amount: Double,
    val time: String,
    val iconUrl: String
)
