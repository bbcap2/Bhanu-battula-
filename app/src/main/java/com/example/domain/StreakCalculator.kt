package com.example.domain

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

data class StreakUpdate(
    val streakDays: Long,
    val longestStreak: Long,
    val todayIsoDate: String
)

object StreakCalculator {
    private fun formatter() = SimpleDateFormat("yyyy-MM-dd", Locale.US)

    fun calculateNextStreak(
        currentStreak: Long,
        longestStreak: Long,
        lastPracticeDate: String?,
        referenceDate: Date = Date()
    ): StreakUpdate {
        val fmt = formatter()
        val todayIso = fmt.format(referenceDate)
        val cal = Calendar.getInstance().apply {
            time = referenceDate
            add(Calendar.DAY_OF_YEAR, -1)
        }
        val yesterdayIso = fmt.format(cal.time)

        val nextStreak = when (lastPracticeDate) {
            todayIso -> currentStreak.coerceAtLeast(1L)
            yesterdayIso -> currentStreak + 1L
            else -> 1L
        }
        val nextLongest = maxOf(longestStreak, nextStreak)
        return StreakUpdate(
            streakDays = nextStreak,
            longestStreak = nextLongest,
            todayIsoDate = todayIso
        )
    }

    fun calculateLessonXp(baseXp: Int, scorePercent: Int): Int {
        val bonus = if (scorePercent >= 100) 20 else if (scorePercent >= 65) 10 else 0
        return (baseXp + bonus).coerceAtLeast(0)
    }

    fun formatCountdown(totalDurationSeconds: Int, elapsedSeconds: Int): String {
        val remaining = (totalDurationSeconds - elapsedSeconds).coerceAtLeast(0)
        return "%d:%02d".format(remaining / 60, remaining % 60)
    }
}
