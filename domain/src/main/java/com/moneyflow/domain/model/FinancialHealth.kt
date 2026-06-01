package com.moneyflow.domain.model

enum class FinancialHealth(val label: String, val emoji: String) {
    EXCELLENT("Excelente", "🚀"),
    GOOD("Bueno", "✅"),
    REGULAR("Regular", "⚠️"),
    CRITICAL("Crítico", "🔴")
}