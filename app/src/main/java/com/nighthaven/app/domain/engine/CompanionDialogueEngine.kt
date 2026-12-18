package com.nighthaven.app.domain.engine

import com.nighthaven.app.domain.model.EmotionTag
import com.nighthaven.app.domain.model.NightPostcard
import kotlin.random.Random

/**
 * Offline Finch-inspired Companion & Night-Patrol Postcard Engine.
 * Creates genuine Perceived Presence & Contingent Responsiveness with ZERO server or API cost.
 */
object CompanionDialogueEngine {

    val allPostcards: List<NightPostcard> = listOf(
        NightPostcard(
            id = "pc_01",
            title = "第一次见面 · 深夜里的守夜纸条",
            message = "你好呀，从今晚起我就在这台手机里替你守夜了。不用说话、不用硬撑意志力，关灯后如果觉得有点累或停不下来，长按抱抱我，我会用掌心的微震回应你。",
            signOff = "—— 你的栖夜小火苗"
        ),
        NightPostcard(
            id = "pc_02",
            title = "夜巡带回的小发现 · 窗台上的风",
            message = "你刚才稳稳拉回自己，没有顺着大拇指滑进无限信息流。我趁着安静去窗台转了一圈，晚风很凉，但房间里很暖。明早醒来头脑清醒的感觉，比任何屏幕刺激都踏实。",
            signOff = "—— 守夜回来的小火苗"
        ),
        NightPostcard(
            id = "pc_03",
            title = "写给高强度脑力运转一天的你",
            message = "我知道你白天坐在桌前盯了一整天屏幕，前额叶其实已经耗电见底。大脑深夜想找点低门槛刺激太正常了——你已经很努力了，今晚允许自己合上电脑，安心睡一觉。",
            signOff = "—— 一直在桌角亮着的微光"
        ),
        NightPostcard(
            id = "pc_04",
            title = "关于“不完美也没关系”",
            message = "哪怕哪天晚上还是没忍住点开了，也千万别狠狠骂自己。我不会清零你的记录，也不会对你失望。你只要回到这里抱抱我，我们就把那一页轻轻翻过去。",
            signOff = "—— 永远不评判你的小火苗"
        ),
        NightPostcard(
            id = "pc_05",
            title = "夜巡小纸条 · 真实世界正在等你",
            message = "你每次省下原本耗在刷屏里的半小时，都是在把自己的多巴胺基线和深度专注力一点点养回来。慢慢来，不着急，清醒的白天比深夜屏幕里的刺激踏实一百倍。",
            signOff = "—— 陪你慢慢走的小火苗"
        ),
        NightPostcard(
            id = "pc_06",
            title = "凌晨的安静其实是一种保护",
            message = "四周都安静下来的时候，疲惫和思绪最容易被放大。其实安静并不可怕，把手机贴在掌心感受三下缓慢心跳，让副交感神经接管身体，此刻你非常安全。",
            signOff = "—— 掌心里的守夜火苗"
        ),
        NightPostcard(
            id = "pc_07",
            title = "你正在从被动消费变成主动掌控",
            message = "大多数人只在失控后责怪自己，而你愿意看懂大脑底层机制，用物理摩擦替代消耗意志力。你已经比昨天清醒了一点点，我都在看着呢。",
            signOff = "—— 你的深夜搭档"
        ),
        NightPostcard(
            id = "pc_08",
            title = "给明天早上的预约",
            message = "今晚的夜巡结束了！我已经把你的暖意存好啦。明天白天遇到卡壳或拖延，记得你随时可以回来歇一口气。",
            signOff = "—— 准备陪你入睡的小火苗"
        )
    )

    private val tapBubblesNight = listOf(
        "我在呢，今晚准备关灯了吗？",
        "别着急，先做一次深呼吸。",
        "长按抱抱我，我给你传三下心跳。",
        "今晚不用硬扛意志力，慢下来就好。",
        "手指有点凉吗？把手机握在掌心歇会儿。"
    )

    private val tapBubblesDay = listOf(
        "白天专心推进手头的事，晚上交给我！",
        "我一直在角落里安静待着呢。",
        "脑子紧绷时点我歇 10 秒，别太耗神啦。"
    )

    private val hugBubbles = listOf(
        "抱住啦！感受到了吗，此刻你是安全的。",
        "暖意 +2% ～ 不管今天多累，现在可以放下防备了。",
        "我就静静陪你待着，不需要说话，也不需要紧绷。",
        "被你稳稳握在手里，我也变得更亮了呢。",
        "很好，就这样把肩膀放下来，今晚早点睡吧。"
    )

    fun nextTapBubble(isNight: Boolean, emotion: EmotionTag?, random: Random = Random.Default): String {
        if (emotion == EmotionTag.POST_SLIP_EMPTY) {
            return "没关系的，我一直都在，不准骂自己哦。"
        }
        if (emotion == EmotionTag.JOB_STRESS) {
            return "今天脑力消耗已经够大了，先歇会儿吧。"
        }
        val pool = if (isNight) tapBubblesNight else tapBubblesDay
        return pool[random.nextInt(pool.size)]
    }

    fun nextHugBubble(random: Random = Random.Default): String {
        return hugBubbles[random.nextInt(hugBubbles.size)]
    }

    fun nextUnreadPostcard(collectedIds: Set<String>): NightPostcard? {
        return allPostcards.firstOrNull { it.id !in collectedIds }
    }

    fun findPostcard(id: String?): NightPostcard? {
        if (id.isNullOrBlank()) return null
        return allPostcards.firstOrNull { it.id == id }
    }
}
