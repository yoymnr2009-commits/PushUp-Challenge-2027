package com.yochanan.pushup

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate

class ChallengeTest {
    @Test fun targetsCoverChallengeYear() {
        assertEquals(1, Challenge.targetFor(LocalDate.of(2027,1,1)))
        assertEquals(365, Challenge.targetFor(LocalDate.of(2027,12,31)))
        assertEquals(1, Challenge.targetFor(LocalDate.of(2026,12,31)))
    }
    @Test fun elbowAngleIsCorrect() {
        assertEquals(90f, PushUpCounter.angle(1f,0f,0f,0f,0f,1f), 0.01f)
    }
}
