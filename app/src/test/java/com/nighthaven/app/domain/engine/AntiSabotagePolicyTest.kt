package com.nighthaven.app.domain.engine

import com.nighthaven.app.domain.model.NightWindow
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AntiSabotagePolicyTest {

    @Test
    fun disablingGuardAlwaysRequiresGateDayAndNight() {
        assertTrue(AntiSabotagePolicy.requiresDisableGate(currentlyEnabled = true, targetEnabled = false))
        assertFalse(AntiSabotagePolicy.requiresDisableGate(currentlyEnabled = false, targetEnabled = true))
        assertEquals(30, AntiSabotagePolicy.waitSecondsFor(isNightWindow = false))
        assertEquals(60, AntiSabotagePolicy.waitSecondsFor(isNightWindow = true))
    }

    @Test
    fun daytimePauseCapsAtNightWindowStart() {
        val nightWindow = NightWindow(22, 30, 6, 0)
        // At 14:00, requesting 120m stays 120m (far from 22:30)
        assertEquals(
            120,
            AntiSabotagePolicy.computeEffectivePauseMinutes(
                requestedMinutes = 120,
                isNightWindow = false,
                nowHour = 14,
                nowMinute = 0,
                nightWindow = nightWindow
            )
        )
        // At 21:45, only 45m left until 22:30 -> 2h request is capped at 45m!
        assertEquals(
            45,
            AntiSabotagePolicy.computeEffectivePauseMinutes(
                requestedMinutes = 120,
                isNightWindow = false,
                nowHour = 21,
                nowMinute = 45,
                nightWindow = nightWindow
            )
        )
        // Inside night window -> always 15m regardless of requested value
        assertEquals(
            15,
            AntiSabotagePolicy.computeEffectivePauseMinutes(
                requestedMinutes = 120,
                isNightWindow = true,
                nowHour = 23,
                nowMinute = 15,
                nightWindow = nightWindow
            )
        )
    }

    @Test
    fun removingMonitoredAppBlockedAtNightButAddingAllowed() {
        val before = setOf("tv.danmaku.bili", "com.ss.android.ugc.aweme")
        val removed = setOf("com.ss.android.ugc.aweme")
        val added = before + "com.xingin.xhs"

        assertTrue(AntiSabotagePolicy.isRemovalBlocked(isNightWindow = true, beforePackages = before, afterPackages = removed))
        assertFalse(AntiSabotagePolicy.isRemovalBlocked(isNightWindow = true, beforePackages = before, afterPackages = added))
        assertFalse(AntiSabotagePolicy.isRemovalBlocked(isNightWindow = false, beforePackages = before, afterPackages = removed))
    }

    @Test
    fun temporaryPauseAutoReArmsWhenExpired() {
        val now = 1_000_000L
        val pausedUntil = now + 15 * 60_000L
        assertFalse(AntiSabotagePolicy.isGuardActivelyEnforced(true, pausedUntil, now + 1_000L))
        assertEquals(15, AntiSabotagePolicy.remainingPauseMinutes(pausedUntil, now + 1_000L))
        assertTrue(AntiSabotagePolicy.isGuardActivelyEnforced(true, pausedUntil, pausedUntil))
        assertEquals(0, AntiSabotagePolicy.remainingPauseMinutes(pausedUntil, pausedUntil))
    }

    @Test
    fun soberPhraseMatchesIgnoringPunctuationAndWhitespace() {
        assertTrue(AntiSabotagePolicy.isPhraseMatched("我确认现在并非冲动，仅临时暂停十五分钟"))
        assertTrue(AntiSabotagePolicy.isPhraseMatched("我确认现在并非冲动 仅临时暂停十五分钟"))
        assertFalse(AntiSabotagePolicy.isPhraseMatched("我确认现在并非冲动"))
    }
}
