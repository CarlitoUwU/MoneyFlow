package com.moneyflow.core.common.extensions

import java.text.NumberFormat
import java.util.Locale

fun Double.toCurrencyString(currency: String = "PEN"): String {
    return when (currency) {
        "PEN" -> "S/ ${String.format(Locale.getDefault(), "%,.2f", this)}"
        "USD" -> "$ ${String.format(Locale.getDefault(), "%,.2f", this)}"
        "EUR" -> "€ ${String.format(Locale.getDefault(), "%,.2f", this)}"
        else  -> "${String.format(Locale.getDefault(), "%,.2f", this)} $currency"
    }
}

fun Double.toPercentString(): String = "${String.format("%.1f", this * 100)}%"