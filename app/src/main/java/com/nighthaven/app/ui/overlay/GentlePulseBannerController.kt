package com.nighthaven.app.ui.overlay

import android.content.Context
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.view.animation.AccelerateInterpolator
import android.view.animation.DecelerateInterpolator
import android.widget.LinearLayout
import android.widget.TextView
import com.nighthaven.app.domain.engine.GraceReminderType
import com.nighthaven.app.platform.AffectiveHapticsEngine
import com.nighthaven.app.platform.HapticIntensity

/**
 * Ultra-lightweight, non-blocking floating pill for mid-session check-ins ("无声脉搏锚点")
 * and 60-second sunset warnings ("60 秒温柔退潮").
 *
 * Uses FLAG_NOT_FOCUSABLE | FLAG_NOT_TOUCHABLE so it NEVER pauses video playback,
 * NEVER dismisses keyboards, and NEVER blocks touch gestures.
 */
object GentlePulseBannerController {

    private val mainHandler = Handler(Looper.getMainLooper())
    private var windowManager: WindowManager? = null
    private var activeView: View? = null
    private var autoDismissRunnable: Runnable? = null

    private const val DISPLAY_DURATION_MS = 3800L

    fun show(
        context: Context,
        type: GraceReminderType,
        message: String,
        hapticsEnabled: Boolean
    ) {
        val appContext = context.applicationContext
        if (Looper.myLooper() == Looper.getMainLooper()) {
            showOnMain(appContext, type, message, hapticsEnabled)
        } else {
            mainHandler.post { showOnMain(appContext, type, message, hapticsEnabled) }
        }
    }

    fun dismiss() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            removeImmediately()
        } else {
            mainHandler.post { removeImmediately() }
        }
    }

    private fun showOnMain(
        appContext: Context,
        type: GraceReminderType,
        message: String,
        hapticsEnabled: Boolean
    ) {
        if (!Settings.canDrawOverlays(appContext)) return

        // Replace any existing pill cleanly
        removeImmediately()

        if (hapticsEnabled) {
            val haptics = AffectiveHapticsEngine(appContext)
            when (type) {
                GraceReminderType.ANCHOR -> haptics.playWarmHeartbeat(HapticIntensity.GENTLE)
                GraceReminderType.SUNSET_WARNING -> haptics.playGentleSunsetFade(HapticIntensity.GENTLE)
            }
        }

        val density = appContext.resources.displayMetrics.density
        fun dp(value: Float): Int = (value * density).toInt()

        val accentColor = when (type) {
            GraceReminderType.ANCHOR -> Color.parseColor("#F0B46E")        // CandleAmber
            GraceReminderType.SUNSET_WARNING -> Color.parseColor("#9EB3A2") // CalmSage
        }
        val borderColor = when (type) {
            GraceReminderType.ANCHOR -> Color.parseColor("#66F0B46E")
            GraceReminderType.SUNSET_WARNING -> Color.parseColor("#669EB3A2")
        }

        val pillBackground = GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = density * 28f
            setColor(Color.parseColor("#E6141821")) // Translucent Obsidian
            setStroke(dp(1f), borderColor)
        }

        val dotDrawable = GradientDrawable().apply {
            shape = GradientDrawable.OVAL
            setColor(accentColor)
        }

        val dotView = View(appContext).apply {
            background = dotDrawable
            layoutParams = LinearLayout.LayoutParams(dp(8f), dp(8f)).apply {
                marginEnd = dp(10f)
            }
        }

        val textView = TextView(appContext).apply {
            text = message
            setTextColor(Color.parseColor("#EFE9E1")) // WarmLinen
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f)
            typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
            maxLines = 2
        }

        val pillContainer = LinearLayout(appContext).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            background = pillBackground
            setPadding(dp(16f), dp(10f), dp(18f), dp(10f))
            elevation = density * 8f
            addView(dotView)
            addView(textView)
            alpha = 0f
            translationY = -density * 18f
        }

        val wm = appContext.getSystemService(Context.WINDOW_SERVICE) as WindowManager
        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE or
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.CENTER_HORIZONTAL
            y = dp(46f)
        }

        val added = runCatching {
            wm.addView(pillContainer, params)
            windowManager = wm
            activeView = pillContainer
            true
        }.getOrDefault(false)

        if (!added) return

        pillContainer.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(260L)
            .setInterpolator(DecelerateInterpolator())
            .start()

        val dismissTask = Runnable {
            val view = activeView ?: return@Runnable
            view.animate()
                .alpha(0f)
                .translationY(-density * 14f)
                .setDuration(280L)
                .setInterpolator(AccelerateInterpolator())
                .withEndAction { removeImmediately() }
                .start()
        }
        autoDismissRunnable = dismissTask
        mainHandler.postDelayed(dismissTask, DISPLAY_DURATION_MS)
    }

    private fun removeImmediately() {
        autoDismissRunnable?.let { mainHandler.removeCallbacks(it) }
        autoDismissRunnable = null
        val view = activeView
        val wm = windowManager
        activeView = null
        if (view != null && wm != null) {
            runCatching {
                view.animate().cancel()
                wm.removeViewImmediate(view)
            }
        }
    }
}
