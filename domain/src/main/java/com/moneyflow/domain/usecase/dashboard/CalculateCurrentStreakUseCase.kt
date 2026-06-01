package com.moneyflow.domain.usecase.dashboard

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import javax.inject.Inject

class CalculateCurrentStreakUseCase @Inject constructor() {

    operator fun invoke(lastTransactionDateMillis: Long?): Int {
        if (lastTransactionDateMillis == null) return 0

        val lastDate = Instant.ofEpochMilli(lastTransactionDateMillis)
            .atZone(ZoneId.systemDefault())
            .toLocalDate()

        val today = LocalDate.now()
        val yesterday = today.minusDays(1)

        return when {
            lastDate == today || lastDate == yesterday -> 1
            else -> 0
        }
    }
}