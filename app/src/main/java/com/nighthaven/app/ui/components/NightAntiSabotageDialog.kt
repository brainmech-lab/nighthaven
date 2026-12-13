package com.nighthaven.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.nighthaven.app.domain.engine.AntiSabotagePolicy
import com.nighthaven.app.domain.model.NightWindow
import com.nighthaven.app.ui.theme.NightPalette
import kotlinx.coroutines.delay
import java.time.LocalDateTime

/**
 * 24/7 Anti-Sabotage Calm Lock replacing instant permanent disable:
 * - Daytime: 30s calm countdown + 1h/2h temporary pause, capped at tonight's night-window start.
 * - Night:   60s calm countdown + sober phrase typing + 15m auto-re-arming temporary pause.
 */
@Composable
fun NightAntiSabotageDialog(
    isNightWindow: Boolean,
    nightWindow: NightWindow,
    onKeepGuarding: () -> Unit,
    onConfirmTemporaryPause: (effectiveMinutes: Int) -> Unit
) {
    val waitTotal = AntiSabotagePolicy.waitSecondsFor(isNightWindow)
    var secondsLeft by remember(isNightWindow) { mutableIntStateOf(waitTotal) }
    var phraseInput by remember { mutableStateOf("") }
    var selectedDaytimeMinutes by remember {
        mutableIntStateOf(AntiSabotagePolicy.DAYTIME_PAUSE_OPTIONS_MINUTES.first())
    }

    LaunchedEffect(isNightWindow) {
        while (secondsLeft > 0) {
            delay(1000L)
            secondsLeft -= 1
        }
    }

    val now = LocalDateTime.now()
    val effectiveMinutes = AntiSabotagePolicy.computeEffectivePauseMinutes(
        requestedMinutes = if (isNightWindow) AntiSabotagePolicy.TEMPORARY_PAUSE_MINUTES else selectedDaytimeMinutes,
        isNightWindow = isNightWindow,
        nowHour = now.hour,
        nowMinute = now.minute,
        nightWindow = nightWindow
    )

    val canPause = if (isNightWindow) {
        secondsLeft == 0 && AntiSabotagePolicy.isPhraseMatched(phraseInput)
    } else {
        secondsLeft == 0
    }

    val nightStartLabel = "%02d:%02d".format(nightWindow.startHour, nightWindow.startMinute)

    Dialog(
        onDismissRequest = onKeepGuarding,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(NightPalette.DeepSurface)
                .padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = if (isNightWindow) "深夜防自毁冷静锁" else "冷静 30 秒 · 拒绝一键断电",
                color = if (isNightWindow) NightPalette.GentleCoral else NightPalette.CandleAmber,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = if (isNightWindow) {
                    "凌晨的失眠和暴躁会让人想一把拔掉电源。为了防止 1 分钟冲动演变成 2 小时失控，深夜窗口内禁止永久关闭——冷静 ${AntiSabotagePolicy.NIGHT_WAIT_SECONDS} 秒并输入确认语后，仅临时暂停 ${AntiSabotagePolicy.TEMPORARY_PAUSE_MINUTES} 分钟，到期自动恢复。"
                } else {
                    "白天直接打开应用走「刷课 45/60 分钟」只需要 5 秒，无需拔掉总电源。如确有临时需要，冷静 ${AntiSabotagePolicy.DAYTIME_WAIT_SECONDS} 秒后可选择临时暂停，且最晚在今晚 $nightStartLabel 自动强制恢复守护，绝不留裸奔进深夜的漏洞。"
                },
                color = NightPalette.MutedAsh,
                fontSize = 13.sp,
                lineHeight = 19.sp
            )

            if (isNightWindow) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(NightPalette.ElevatedCard)
                        .padding(12.dp)
                ) {
                    Text(
                        text = AntiSabotagePolicy.REQUIRED_PHRASE,
                        color = NightPalette.WarmLinen,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                OutlinedTextField(
                    value = phraseInput,
                    onValueChange = { phraseInput = it },
                    placeholder = { Text("逐字输入上方清醒确认语…", color = NightPalette.MutedAsh, fontSize = 13.sp) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = NightPalette.CandleAmber,
                        unfocusedBorderColor = NightPalette.SubtleBorder,
                        focusedTextColor = NightPalette.WarmLinen,
                        unfocusedTextColor = NightPalette.WarmLinen
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    AntiSabotagePolicy.DAYTIME_PAUSE_OPTIONS_MINUTES.forEach { optionMin ->
                        val selected = selectedDaytimeMinutes == optionMin
                        val optionLabel = if (optionMin >= 60) "暂停 ${optionMin / 60} 小时" else "暂停 ${optionMin} 分钟"
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    if (selected) NightPalette.CandleAmber.copy(alpha = 0.22f)
                                    else NightPalette.ElevatedCard
                                )
                                .clickable { selectedDaytimeMinutes = optionMin }
                                .padding(vertical = 12.dp),
                            contentAlignment = androidx.compose.ui.Alignment.Center
                        ) {
                            Text(
                                text = optionLabel,
                                color = if (selected) NightPalette.CandleAmber else NightPalette.WarmLinen,
                                fontSize = 13.sp,
                                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
                            )
                        }
                    }
                }
                if (effectiveMinutes < selectedDaytimeMinutes) {
                    Text(
                        text = "提示：已自动截断至 $effectiveMinutes 分钟，确保今晚 $nightStartLabel 准时恢复深夜守护。",
                        color = NightPalette.CalmSage,
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(2.dp))

            Button(
                onClick = onKeepGuarding,
                colors = ButtonDefaults.buttonColors(
                    containerColor = NightPalette.CandleAmber,
                    contentColor = Color(0xFF1A1208)
                ),
                shape = RoundedCornerShape(100.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Text(
                    text = if (isNightWindow) "算了，继续守护今晚" else "算了，保持守护（走正门更快）",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            OutlinedButton(
                onClick = { onConfirmTemporaryPause(effectiveMinutes) },
                enabled = canPause,
                shape = RoundedCornerShape(100.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(46.dp)
            ) {
                val durationLabel = if (effectiveMinutes >= 60 && effectiveMinutes % 60 == 0) {
                    "${effectiveMinutes / 60} 小时"
                } else {
                    "$effectiveMinutes 分钟"
                }
                val label = when {
                    secondsLeft > 0 -> "先停一停，深呼吸（还剩 ${secondsLeft} 秒）"
                    isNightWindow && !canPause -> "请完整对照输入上方确认语"
                    else -> "仅临时暂停 $durationLabel（到期自动恢复）"
                }
                Text(
                    text = label,
                    color = if (canPause) NightPalette.GentleCoral else NightPalette.SubtleBorder,
                    fontSize = 13.sp
                )
            }
        }
    }
}
