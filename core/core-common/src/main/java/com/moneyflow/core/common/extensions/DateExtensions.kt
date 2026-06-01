package com.moneyflow.core.common.extensions

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

fun LocalDate.toMonthYearString(): String {
    val month = month.getDisplayName(TextStyle.FULL, Locale("es", "PE"))
    return "${month.replaceFirstChar { it.uppercase() }} $year"
}

fun LocalDate.toShortString(): String =
    format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))

fun LocalDate.toDayMonthString(): String =
    format(DateTimeFormatter.ofPattern("dd MMM", Locale("es", "PE")))