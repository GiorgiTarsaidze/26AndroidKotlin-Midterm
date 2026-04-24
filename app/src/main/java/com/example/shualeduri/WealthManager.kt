package com.example.shualeduri

class WealthManager {
    val K = 15.0 / 28.0

    fun calculateNetBalance(income: Double, expenses: Double): Double =
        income - expenses

    fun calculateFinalSavings(income: Double, expenses: Double, k: Double): Double =
        (income - expenses) * k
}
