package com.nighthaven.app.domain.engine

import com.nighthaven.app.domain.model.NightWindow

/**
 * Pure domain policy eliminating zero-friction "pull the plug" self-sabotage 24/7.
 *
 * - Daytime: 30s calm wait (6x slower than the 5s front door) + 1h/2h temporary pause,
 *   automatically capped at the start of tonight's night window so you never drift into
 *   midnight unprotected.
 * - Night window: 60s calm wait + sober confirmation phrase + 15-minute auto-re-arming pause,
 *   and removing monitored apps is blocked until morning.
 */
object AntiSabotagePolicy {

    const val DAYTIME_WAIT_SECONDS = 30
    const val NIGHT_WAIT_SECONDS = 60
    const val TEMPORARY_PAUSE_MINUTES = 15
    val DAYTIME_PAUSE_OPTIONS_MINUTES = listOf(60, 120)
    const val REQUIRED_PHRASE = "我确认现在并非冲动，仅临时暂停十五分钟"

    fun waitSecondsFor(isNightWindow: Boolean): Int =
        if (isNightWindow) NIGHT_WAIT_SECONDS else DAYTIME_WAIT_SECONDS

    fun requiresDisableGate(
        currentlyEnabled: Boolean,
        targetEnabled: Boolean
    ): Boolean = currentlyEnabled && !targetEnabled

    fun computeEffectivePauseMinutes(
        requestedMinutes: Int,
        isNightWindow: Boolean,
        nowHour: Int,
        nowMinute: Int,
        nightWindow: NightWindow
    ): Int {
        if (isNightWindow) return TEMPORARY_PAUSE_MINUTES
        val safeRequested = requestedMinutes.coerceAtLeast(1)
        val nowTotal = nowHour * 60 + nowMinute
        val startTotal = nightWindow.startHour * 60 + nightWindow.startMinute
        val minutesUntilNightStart = (startTotal - nowTotal).let { diff ->
            if (diff <= 0) diff + 24 * 60 else diff
        }
        return minOf(safeRequested, minutesUntilNightStart).coerceAtLeast(1)
    }

    fun isRemovalBlocked(
        isNightWindow: Boolean,
        beforePackages: Set<String>,
        afterPackages: Set<String>
    ): Boolean = isNightWindow && beforePackages.any { it !in afterPackages }

    fun isGuardActivelyEnforced(
        guardEnabled: Boolean,
        guardPausedUntilMs: Long,
        nowMs: Long
    ): Boolean = guardEnabled && nowMs >= guardPausedUntilMs

    fun remainingPauseMinutes(guardPausedUntilMs: Long, nowMs: Long): Int {
        val diff = guardPausedUntilMs - nowMs
        if (diff <= 0L) return 0
        return ((diff + 59_999L) / 60_000L).toInt()
    }

    fun isPhraseMatched(input: String): Boolean {
        val normRequired = normalize(REQUIRED_PHRASE)
        val normInput = normalize(input)
        return normRequired.isNotEmpty() && normRequired == normInput
    }

    private fun normalize(text: String): String =
        text.replace(Regex("[\\s，。,.！？!?、；;：:\"'“”‘’]"), "")
}
