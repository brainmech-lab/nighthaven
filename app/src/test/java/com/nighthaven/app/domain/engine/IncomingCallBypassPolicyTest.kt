package com.nighthaven.app.domain.engine

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class IncomingCallBypassPolicyTest {

    @Test
    fun systemInCallAndEmergencyPackagesAlwaysBypass() {
        assertTrue(IncomingCallBypassPolicy.isCallOrEmergencyWindow("com.android.incallui", null))
        assertTrue(IncomingCallBypassPolicy.isCallOrEmergencyWindow("com.android.server.telecom", null))
        assertTrue(IncomingCallBypassPolicy.isCallOrEmergencyWindow("com.android.emergency", null))
        assertTrue(IncomingCallBypassPolicy.isCallOrEmergencyWindow("com.miui.voip", null))
        assertTrue(IncomingCallBypassPolicy.isCallOrEmergencyWindow("com.samsung.android.incallui", null))
    }

    @Test
    fun wechatAndQqVoipCallActivitiesBypass() {
        assertTrue(
            IncomingCallBypassPolicy.isCallOrEmergencyWindow(
                "com.tencent.mm",
                "com.tencent.mm.plugin.voip.ui.VideoActivity"
            )
        )
        assertTrue(
            IncomingCallBypassPolicy.isCallOrEmergencyWindow(
                "com.tencent.mobileqq",
                "com.tencent.av.ui.AVActivity"
            )
        )
    }

    @Test
    fun normalChatAndVideoAppsDoNotFalseTrigger() {
        assertFalse(
            IncomingCallBypassPolicy.isCallOrEmergencyWindow(
                "com.tencent.mm",
                "com.tencent.mm.ui.LauncherUI"
            )
        )
        assertFalse(
            IncomingCallBypassPolicy.isCallOrEmergencyWindow(
                "tv.danmaku.bili",
                "tv.danmaku.bili.MainActivityV2"
            )
        )
        assertFalse(
            IncomingCallBypassPolicy.isCallOrEmergencyWindow(
                "com.nighthaven.app",
                "com.nighthaven.app.MainActivity"
            )
        )
    }
}
