package com.nighthaven.app.domain.engine

import com.nighthaven.app.domain.model.UsageIntention

enum class GraceReminderType {
    ANCHOR,
    SUNSET_WARNING
}

data class GraceReminderCue(
    val delayMs: Long,
    val type: GraceReminderType,
    val message: String
)

/**
 * Pure domain planner for dorm-silent mid-session check-ins ("无声脉搏锚点")
 * and 60-second gentle sunset warnings ("60 秒温柔退潮").
 */
object GraceReminderPlanner {

    private const val MINUTE_MS = 60_000L
    private const val ANCHOR_INTERVAL_MINUTES = 15
    private const val MIN_GAP_BEFORE_EXPIRY_MINUTES = 5

    fun planReminders(
        graceMinutes: Int,
        intention: UsageIntention,
        studyTopic: String,
        appName: String
    ): List<GraceReminderCue> {
        if (graceMinutes <= 0) return emptyList()

        val cues = mutableListOf<GraceReminderCue>()
        val isStudySession = intention == UsageIntention.STUDY_45 || intention == UsageIntention.STUDY_60

        // 1. Silent Mid-Session Haptic Anchor every 15 minutes during study sessions (or >=20m sessions)
        if (isStudySession || graceMinutes >= 20) {
            val cleanedTopic = studyTopic.trim()
            val anchorText = if (cleanedTopic.isNotEmpty()) {
                "小火苗轻轻拍了你一下：还在看「$cleanedTopic」吗？"
            } else {
                "小火苗轻轻拍了你一下：还在按计划专注吗？"
            }

            var markMinute = ANCHOR_INTERVAL_MINUTES
            while (markMinute <= graceMinutes - MIN_GAP_BEFORE_EXPIRY_MINUTES) {
                cues.add(
                    GraceReminderCue(
                        delayMs = markMinute * MINUTE_MS,
                        type = GraceReminderType.ANCHOR,
                        message = anchorText
                    )
                )
                markMinute += ANCHOR_INTERVAL_MINUTES
            }
        }

        // 2. 60-Second Gentle Sunset Warning before the curtain falls
        if (graceMinutes >= 2) {
            val safeApp = appName.trim().ifEmpty { "当前应用" }
            cues.add(
                GraceReminderCue(
                    delayMs = (graceMinutes - 1) * MINUTE_MS,
                    type = GraceReminderType.SUNSET_WARNING,
                    message = "还有 60 秒收尾，准备把「$safeApp」放下吧"
                )
            )
        }

        return cues.sortedBy { it.delayMs }
    }
}
