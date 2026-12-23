package com.yochanan.pushup

import java.time.LocalDate
import java.time.temporal.ChronoUnit

object Challenge {
    val start: LocalDate = LocalDate.of(2027, 1, 1)
    val end: LocalDate = LocalDate.of(2027, 12, 31)
    fun dayNumber(date: LocalDate): Int = (ChronoUnit.DAYS.between(start, date) + 1).toInt()
    fun targetFor(date: LocalDate): Int = dayNumber(date).coerceIn(1, 365)
    fun isDone(date: LocalDate, store: Store): Boolean = store.count(date) >= targetFor(date)
    fun totalDone(store: Store, today: LocalDate = LocalDate.now()): Int {
        val last = minOf(today, end)
        if (last < start) return 0
        return generateSequence(start) { it.plusDays(1) }.takeWhile { it <= last }.sumOf { store.count(it) }
    }
    fun streak(store: Store, today: LocalDate = LocalDate.now()): Int {
        var cursor = if (isDone(today, store)) today else today.minusDays(1)
        var result = 0
        while (cursor >= start && cursor <= end && isDone(cursor, store)) {
            result++
            cursor = cursor.minusDays(1)
        }
        return result
    }
}
