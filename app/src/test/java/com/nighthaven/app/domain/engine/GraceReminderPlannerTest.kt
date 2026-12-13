package com.nighthaven.app.domain.engine

import com.nighthaven.app.domain.model.UsageIntention
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GraceReminderPlannerTest {

    @Test
    fun mindless3MinGraceHasOnlySunsetWarningAt2Min() {
        val cues = GraceReminderPlanner.planReminders(
            graceMinutes = 3,
            intention = UsageIntention.MINDLESS,
            studyTopic = "",
            appName = "哔哩哔哩"
        )
        assertEquals(1, cues.size)
        assertEquals(GraceReminderType.SUNSET_WARNING, cues[0].type)
        assertEquals(2 * 60_000L, cues[0].delayMs)
        assertTrue(cues[0].message.contains("60 秒"))
        assertTrue(cues[0].message.contains("哔哩哔哩"))
    }

    @Test
    fun nightStudy30MinHasAnchorAt15MinWithTopicAndSunsetAt29Min() {
        val cues = GraceReminderPlanner.planReminders(
            graceMinutes = 30,
            intention = UsageIntention.STUDY_45,
            studyTopic = "高数微积分",
            appName = "哔哩哔哩"
        )
        assertEquals(2, cues.size)
        assertEquals(GraceReminderType.ANCHOR, cues[0].type)
        assertEquals(15 * 60_000L, cues[0].delayMs)
        assertTrue(cues[0].message.contains("高数微积分"))

        assertEquals(GraceReminderType.SUNSET_WARNING, cues[1].type)
        assertEquals(29 * 60_000L, cues[1].delayMs)
    }

    @Test
    fun dayStudy60MinHasThreeAnchorsAndSunsetAt59Min() {
        val cues = GraceReminderPlanner.planReminders(
            graceMinutes = 60,
            intention = UsageIntention.STUDY_60,
            studyTopic = "",
            appName = "哔哩哔哩"
        )
        assertEquals(4, cues.size)
        assertEquals(listOf(15L, 30L, 45L, 59L), cues.map { it.delayMs / 60_000L })
        assertEquals(GraceReminderType.ANCHOR, cues[0].type)
        assertEquals(GraceReminderType.ANCHOR, cues[1].type)
        assertEquals(GraceReminderType.ANCHOR, cues[2].type)
        assertEquals(GraceReminderType.SUNSET_WARNING, cues[3].type)
    }
}
