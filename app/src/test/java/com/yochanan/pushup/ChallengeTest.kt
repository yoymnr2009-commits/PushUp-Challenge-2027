package com.yochanan.pushup

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class ChallengeTest {
    @Test fun targetsCoverChallengeYear() {
        assertEquals(1, Challenge.targetFor(LocalDate.of(2027, 1, 1)))
        assertEquals(365, Challenge.targetFor(LocalDate.of(2027, 12, 31)))
        assertEquals(1, Challenge.targetFor(LocalDate.of(2026, 12, 31)))
        assertEquals(365, Challenge.targetFor(LocalDate.of(2028, 1, 1)))
    }

    @Test fun dayNumbersAreCalendarBased() {
        assertEquals(1, Challenge.dayNumber(LocalDate.of(2027, 1, 1)))
        assertEquals(2, Challenge.dayNumber(LocalDate.of(2027, 1, 2)))
        assertEquals(32, Challenge.dayNumber(LocalDate.of(2027, 2, 1)))
        assertEquals(365, Challenge.dayNumber(LocalDate.of(2027, 12, 31)))
    }

    @Test fun elbowAngleIsCorrect() {
        assertEquals(90f, PushUpCounter.angle(1f, 0f, 0f, 0f, 0f, 1f), 0.01f)
        assertEquals(180f, PushUpCounter.angle(1f, 0f, 0f, 0f, -1f, 0f), 0.01f)
        assertEquals(180f, PushUpCounter.angle(0f, 0f, 0f, 0f, 0f, 0f), 0.01f)
    }

    @Test fun oneCompleteRepCountsExactlyOnce() {
        var callbacks = 0
        val counter = PushUpCounter(onRep = { callbacks++ })
        assertFalse(counter.update(170f, 170f))
        assertFalse(counter.update(80f, 170f))
        assertTrue(counter.update(170f, 170f))
        assertFalse(counter.update(175f, 170f))
        assertEquals(1, counter.count)
        assertEquals(1, callbacks)
    }

    @Test fun partialRepDoesNotCount() {
        val counter = PushUpCounter(onRep = {})
        counter.update(80f, 170f)
        counter.update(120f, 170f)
        assertEquals(0, counter.count)
    }

    @Test fun badBodyAlignmentDoesNotChangeCounterState() {
        val counter = PushUpCounter(onRep = {})
        assertFalse(counter.update(70f, 120f))
        assertFalse(counter.update(170f, 170f))
        assertEquals(0, counter.count)
    }

    @Test fun resetAndRestoreKeepCountsNonNegative() {
        val counter = PushUpCounter(onRep = {})
        counter.restore(7)
        assertEquals(7, counter.count)
        counter.reset()
        assertEquals(0, counter.count)
        counter.restore(-9)
        assertEquals(0, counter.count)
    }
}
