package com.nighthaven.app.domain.engine

/**
 * Pure domain classifier that guarantees incoming cellular calls, emergency calls,
 * and VoIP calls (WeChat / QQ / etc.) ALWAYS break through any NightHaven overlay
 * with zero extra permissions (no READ_PHONE_STATE required).
 */
object IncomingCallBypassPolicy {

    private val ALWAYS_BYPASS_PACKAGES = setOf(
        "com.android.incallui",
        "com.android.server.telecom",
        "com.android.phone",
        "com.android.emergency",
        "com.miui.voip",
        "com.google.android.dialer",
        "com.android.dialer"
    )

    private val PACKAGE_KEYWORDS = listOf(
        "incallui",
        "telecom",
        "emergency"
    )

    private val CALL_CLASS_KEYWORDS = listOf(
        "incall",
        "voip",
        "incomingcall",
        "ringactivity",
        "callactivity",
        "avactivity",
        "videochat"
    )

    fun isCallOrEmergencyWindow(packageName: String?, className: String?): Boolean {
        val pkg = packageName?.trim()?.lowercase().orEmpty()
        if (pkg.isEmpty() || pkg == "com.nighthaven.app") return false

        if (pkg in ALWAYS_BYPASS_PACKAGES) return true
        if (PACKAGE_KEYWORDS.any { pkg.contains(it) }) return true

        val cls = className?.trim()?.lowercase().orEmpty()
        if (cls.isNotEmpty() && CALL_CLASS_KEYWORDS.any { cls.contains(it) }) {
            return true
        }

        return false
    }
}
