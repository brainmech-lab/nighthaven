package com.nighthaven.app.domain.engine

import com.nighthaven.app.domain.model.CardCategory
import com.nighthaven.app.domain.model.EmotionTag
import com.nighthaven.app.domain.model.MicroCard

/**
 * Curated, evidence-based, non-preachy dark-mode neuroscience micro-cards (24 cards)
 * aligned with 「大脑底层机制实验室」EP03 (Sleep & Melatonin), EP04 (Dopamine RPE),
 * EP05 (Procrastination Math), and nervous-system recovery for students & knowledge workers.
 */
object MicroCardLibrary {

    val allCards: List<MicroCard> = listOf(
        // === 1. EP04 · 多巴胺与 RPE ===
        MicroCard(
            id = "ep04_01",
            category = CardCategory.ALGORITHM_HOOK,
            title = "你不是“喜欢”刷，而是大脑被“想要”劫持了",
            summary = "神经科学家 Kent Berridge 发现：多巴胺不负责快乐，只负责焦虑的渴望。",
            body = "大脑里的「想要（Wanting）」和「喜欢（Liking）」是两套独立回路。高频刷短视频与信息流会让渴望回路高度敏化，而真实满足感却持续钝化。这就是为什么你明知道刷完只会空虚，大拇指却还是忍不住点开——你在追逐一个根本不会兑现的预期。",
            microAction = "默念一句：我现在感受到的不是快乐，只是多巴胺在拉警报。",
            targetEmotions = setOf(EmotionTag.BORED_DRIFT, EmotionTag.POST_SLIP_EMPTY)
        ),
        MicroCard(
            id = "ep04_02",
            category = CardCategory.ALGORITHM_HOOK,
            title = "刷完反而更空虚？这是多巴胺 RPE 的数学惩罚",
            summary = "奖赏预测误差（RPE）归零后，多巴胺会直接跌破你的情绪基线。",
            body = "大脑用「实际结果 − 预期结果（RPE）」来决定释放多少多巴胺。连续刷屏时，大脑对高刺激的预期越抬越高，一旦刷到普通内容，RPE 立刻转负，多巴胺分泌跌破静息基线。你感到的不是“没刷够”，而是基线跌穿后的神经性空洞。",
            microAction = "在 RPE 已经转负的此刻立刻退出，比再刷 15 分钟后退出容易十倍。",
            targetEmotions = setOf(EmotionTag.POST_SLIP_EMPTY, EmotionTag.BORED_DRIFT)
        ),
        MicroCard(
            id = "ep04_03",
            category = CardCategory.ALGORITHM_HOOK,
            title = "为什么“再滑一个就睡”永远停不下来？",
            summary = "可变比率强化——无限推荐流本质上是装在口袋里的老虎机。",
            body = "行为心理学证实：不确定的奖赏比确定的奖赏成瘾性强得多。每次上滑，你可能看到无聊内容，也可能突然刷到爆款或强刺激画面。正是这种不可预测性把你锁死在「下一个说不定更好看」的循环里，而且信息流刻意抹掉了所有自然停止点。",
            microAction = "不要等“刷够了再关”，现在就锁屏，把手机放到够不到的位置。",
            targetEmotions = setOf(EmotionTag.BORED_DRIFT, EmotionTag.EXHAUSTED)
        ),
        MicroCard(
            id = "ep04_04",
            category = CardCategory.ALGORITHM_HOOK,
            title = "混合型 App 是最隐蔽的特洛伊木马",
            summary = "你本来只是去查一道题或搜一篇笔记，怎么半小时后进了推荐流？",
            body = "纯娱乐软件有清晰的心理边界，但 B 站、小红书、抖音把硬核学习内容和高刺激信息流装在同一个 App 里。当你深夜疲惫、前额叶自控力见底时，首页的一个封面就能瞬间完成劫持。这不是你自制力差，是环境摩擦太低。",
            microAction = "白天走意图放行查资料，深夜默认把混合型 App 视为高危区交给护栏。",
            targetEmotions = setOf(EmotionTag.BORED_DRIFT, EmotionTag.JOB_STRESS)
        ),
        MicroCard(
            id = "ep04_05",
            category = CardCategory.ALGORITHM_HOOK,
            title = "冲动是一阵 90 秒的海浪，不喂食点击就会自己退潮",
            summary = "ACT 接纳承诺疗法核心技术：冲动冲浪（Urge Surfing）。",
            body = "试图用意志力和冲动硬刚（“我绝对不能看”），反而会触发心理学上的反弹效应。神经学观察显示，绝大多数强烈冲动如果不被喂食，会在 90 秒到 5 分钟内自然达峰并回落。你不需要打败它，只需要像冲浪一样稳稳踩在浪头上等它过去。",
            microAction = "打开栖夜「掌心触觉呼吸」，闭眼跟着线性马达微震撑过 90 秒。",
            targetEmotions = setOf(EmotionTag.BORED_DRIFT, EmotionTag.LONELY, EmotionTag.EXHAUSTED)
        ),
        MicroCard(
            id = "ep04_06",
            category = CardCategory.ALGORITHM_HOOK,
            title = "警惕“羞耻感闭环”：自我厌恶才是复发的燃料",
            summary = "心理学家 Joshua Grubbs 研究发现：越自责，越容易再次失控刷屏。",
            body = "很多人以为狠狠骂自己“真没用、又浪费两小时”能长记性。但大脑的真实运作恰恰相反：自我厌恶是一种剧烈的负面情绪，而大脑最熟练的“情绪止痛药”正好就是刷手机。于是陷入死循环：失控 → 自我厌恶 → 痛苦想逃避 → 再次点开。",
            microAction = "今晚守住一条铁律：哪怕刷超了，也绝不骂自己，只客观记录触发情绪。",
            targetEmotions = setOf(EmotionTag.POST_SLIP_EMPTY)
        ),

        // === 2. EP03 · 睡眠禁区与节律 ===
        MicroCard(
            id = "ep03_01",
            category = CardCategory.INTIMACY_SCIENCE,
            title = "明明很累却睡不着？你可能撞上了「睡眠禁区」",
            summary = "睡前 2–3 小时是昼夜节律唤醒度最高峰（Wake Maintenance Zone）。",
            body = "控制睡眠的有两股力量：白天不断累积的腺苷「睡眠压力（Process S）」和生物钟驱动的「清醒信号（Process C）」。在习惯入睡前约 2–3 小时，生物钟会发出当天最强的清醒脉冲。此时硬逼自己躺下只会越躺越精神，进而焦虑抓起手机。",
            microAction = "在睡眠禁区里不要硬憋入睡，切到低亮极简桌面听播客或做 1 分钟触觉呼吸等困意降临。",
            targetEmotions = setOf(EmotionTag.EXHAUSTED, EmotionTag.JOB_STRESS)
        ),
        MicroCard(
            id = "ep03_02",
            category = CardCategory.INTIMACY_SCIENCE,
            title = "褪黑素不是“安眠药”，它只是大脑的「黑暗发令枪」",
            summary = "它只负责通知身体“天黑了”，并不能直接把你敲晕。",
            body = "松果体分泌的褪黑素负责同步昼夜节律相位，而真正让你眼皮打架的是白天清醒时累积的腺苷压力。如果睡前一边吃褪黑素一边刷高情绪密度的短视频，交感神经持续飙升，发令枪响了身体却还在赛跑，结果就是既困又亢奋。",
            microAction = "把睡前 60 分钟设为「低唤醒降档期」：调暗屏幕，停止输入任何争论或反转类信息。",
            targetEmotions = setOf(EmotionTag.EXHAUSTED, EmotionTag.BORED_DRIFT)
        ),
        MicroCard(
            id = "ep03_03",
            category = CardCategory.INTIMACY_SCIENCE,
            title = "关灯刷手机 15 分钟，为什么会把困意整个冲散？",
            summary = "黑暗中放大的瞳孔 + 屏幕蓝光，会直接向视交叉上核发送“天亮了”信号。",
            body = "视网膜上的内在光敏神经节细胞（ipRGC）对蓝绿光极其敏感。在全黑房间里直视发光屏幕，哪怕只是看 15 分钟，也会迅速抑制褪黑素分泌并把生物钟相位往后推迟，让你直接错过今晚最舒服的睡眠列车。",
            microAction = "把手机切到纯黑宿舍模式，闭眼靠掌心微震代替眼睛盯屏幕。",
            targetEmotions = setOf(EmotionTag.EXHAUSTED, EmotionTag.LONELY)
        ),
        MicroCard(
            id = "ep03_04",
            category = CardCategory.INTIMACY_SCIENCE,
            title = "白天靠咖啡续命，晚上为什么还债？",
            summary = "咖啡因的半衰期约 5–7 小时，它只是暂时捂住了腺苷受体的耳朵。",
            body = "咖啡因并不会真正消除疲劳，它只是占住大脑的腺苷受体，让你暂时感觉不到困。下午 4 点的一杯冰美式，到了晚上 11 点体内仍残留近一半浓度，不仅拉长入睡潜伏期，还会悄悄削减深睡期比例，让你明天醒来更疲惫。",
            microAction = "如果今晚脑子异常清醒，记下今天最后一杯咖啡/奶茶的时间，明天往前挪 2 小时。",
            targetEmotions = setOf(EmotionTag.EXHAUSTED, EmotionTag.JOB_STRESS)
        ),
        MicroCard(
            id = "ep03_05",
            category = CardCategory.INTIMACY_SCIENCE,
            title = "睡前最怕的不是累，是「报复性熬夜刷屏」",
            summary = "白天觉得时间不属于自己，晚上就想用刷手机夺回控制感。",
            body = "心理学把这叫「报复性睡前拖延」：一整天被工作、需求、备考压着走，到了深夜 11 点，大脑抗议“今天一点都没属于我自己”，于是抓起手机狂刷。但算法信息流并没有给你自由，只是透支了你明天的注意力，让你明天更焦虑。",
            microAction = "每天睡前留出 15 分钟真正属于自己的低刺激放松（看闲书/拉伸/触觉呼吸），合法满足大脑。",
            targetEmotions = setOf(EmotionTag.JOB_STRESS, EmotionTag.EXHAUSTED)
        ),
        MicroCard(
            id = "ep03_06",
            category = CardCategory.INTIMACY_SCIENCE,
            title = "闭眼握住手机：为什么触觉比看屏幕更能安抚失眠？",
            summary = "缓慢的线性马达微震能绕过胡思乱想的皮层，直接发送安全信号。",
            body = "情感触觉学（Affective Haptics）研究发现，模拟 4 秒吸气 / 6 秒吐气或低频心跳的温和触觉节律，能够直接激活副交感神经，向神经系统传递「此刻环境安全、可以降档」的具身信号。在安静房间里闭眼跟随掌心微震，比盯着屏幕更容易自然入睡。",
            microAction = "切换到栖夜「纯黑宿舍模式」，把手机贴在掌心闭眼呼吸 60 秒。",
            targetEmotions = setOf(EmotionTag.EXHAUSTED, EmotionTag.LONELY)
        ),

        // === 3. EP05 · 拖延与前额叶 ===
        MicroCard(
            id = "ep05_01",
            category = CardCategory.STRESS_RECOVERY,
            title = "拖延不是懒，是「时间贴现数学方程」算出来的必然",
            summary = "动机动能 = (期望 × 价值) ÷ (冲动 × 延迟)。",
            body = "心理学家 Piers Steel 的时间动机理论指出：大脑天生对“立刻兑现的小奖赏（刷手机）”赋予极高权重，对“几天后才见效的大回报（写报告/复习）”大幅打折。当分子里的把握感低、分母里的延迟长时，大脑会理性地算出“现在刷手机更划算”。",
            microAction = "不要用意志力对抗方程：把分心 App 交给护栏拉高获取延迟，把眼前任务缩到 2 分钟可见结果。",
            targetEmotions = setOf(EmotionTag.JOB_STRESS, EmotionTag.BORED_DRIFT)
        ),
        MicroCard(
            id = "ep05_02",
            category = CardCategory.STRESS_RECOVERY,
            title = "拖延的真相不是时间管理，而是「杏仁核情绪劫持」",
            summary = "你在逃避的不是任务本身，而是任务带来的挫败感与不确定性。",
            body = "神经影像研究发现，拖延者面对棘手任务时，大脑的威胁检测中心（杏仁核）会把它识别成痛苦源，促使你立刻转向刷手机来换取瞬时情绪修复。所以越是看重、越怕做不好的事，反而越容易打开手机逃避。",
            microAction = "诚实说出那句卡住你的话：“我不是不想干，我只是怕开头写得很烂。”说完情绪阻力立刻减半。",
            targetEmotions = setOf(EmotionTag.JOB_STRESS, EmotionTag.POST_SLIP_EMPTY)
        ),
        MicroCard(
            id = "ep05_03",
            category = CardCategory.STRESS_RECOVERY,
            title = "前额叶在 23 点后会自动掉线，别拿它硬扛算法",
            summary = "理性决策与自控靠前额叶，但前额叶是最耗能、最早下班的脑区。",
            body = "你在白天能冷静写代码、做分析，不代表你在深夜 0:30 也能靠意志力抵挡顶尖推荐算法。深夜靠的从来不是“我再咬牙坚持一下”，而是提前布好的物理边界：护栏递增阻力 + 防手贱冷静锁，把决策外包给系统。",
            microAction = "承认今晚前额叶已经下班了，停止做任何复杂纠结，把决定留给明早清醒的大脑。",
            targetEmotions = setOf(EmotionTag.EXHAUSTED, EmotionTag.JOB_STRESS)
        ),
        MicroCard(
            id = "ep05_04",
            category = CardCategory.STRESS_RECOVERY,
            title = "用「2 分钟最小启动动作」击穿启动摩擦",
            summary = "物理学里的静摩擦力永远大于滑动摩擦力，大脑也一样。",
            body = "让你迟迟不动手的往往不是整个任务，而是脑海里那个过于宏大的画面（“写完三千字报告”）。只要你把启动动作压小到毫无痛苦——比如“只打开文档写下 3 个小标题”——一旦进入行动状态，前额叶就会接管并顺着惯性滑下去。",
            microAction = "现在在脑海里定一个明天白天 2 分钟就能做完的极小动作，今晚就可以放心去睡。",
            targetEmotions = setOf(EmotionTag.JOB_STRESS, EmotionTag.BORED_DRIFT)
        ),
        MicroCard(
            id = "ep05_05",
            category = CardCategory.STRESS_RECOVERY,
            title = "警惕「注意力残留」：切出去看 30 秒也会毁掉深度状态",
            summary = "商学院学者 Sophie Leroy 发现，每次切屏大脑需要十余分钟才能回神。",
            body = "你以为写累了切去小红书或 B 站看 1 分钟只是休息，但大脑的认知带宽并不会瞬间切换干净——前一个视频里的情绪和碎片会像残影一样粘在工作记忆里，让你回到正事时觉得异常吃力，进而更想继续刷。",
            microAction = "需要深度专注时一键进入栖夜「极简桌面」，只保留必要工具，彻底切断顺手切屏路径。",
            targetEmotions = setOf(EmotionTag.BORED_DRIFT, EmotionTag.JOB_STRESS)
        ),
        MicroCard(
            id = "ep05_06",
            category = CardCategory.STRESS_RECOVERY,
            title = "把「消费多巴胺」切回「创造多巴胺」",
            summary = "低门槛被动消费带来空虚，小步主动创造带来持久掌控感。",
            body = "被动刷信息流给你的是廉价、短暂、事后跌穿基线的多巴胺；而推进一个小问题、写完一段清晰笔记、按时睡饱一觉，给你的是高尊严、可持续的内源性掌控感。今晚省下来的这 1 小时，明天就能变成你真实能力里的一块砖。",
            microAction = "关掉信息流，把今晚省下的精力留给明天那个真正想推进的小目标。",
            targetEmotions = setOf(EmotionTag.JOB_STRESS, EmotionTag.POST_SLIP_EMPTY)
        ),

        // === 4. 神经减压与情绪急救 ===
        MicroCard(
            id = "calm_01",
            category = CardCategory.SOCIAL_MICRO_STEP,
            title = "生理性叹息：30 秒把紧绷的神经拉回副交感模式",
            summary = "斯坦福神经生物学家 Andrew Huberman 团队临床实证的最快降压呼吸法。",
            body = "方法极其简单且完全静音：用鼻子吸气至八分满，再紧接着用鼻子短促补吸一口（把塌陷的肺泡彻底撑开、加速排出二氧化碳），然后用嘴极慢、极轻地把气完全吐空。只需重复 2–3 次，心率就会出现可测量的下降。",
            microAction = "现在就静音做 3 次“双吸一长呼”，感受双肩自然往下沉。",
            targetEmotions = setOf(EmotionTag.JOB_STRESS, EmotionTag.EXHAUSTED)
        ),
        MicroCard(
            id = "calm_02",
            category = CardCategory.SOCIAL_MICRO_STEP,
            title = "HALT 四字急救：先排查生理漏洞，再谈自律",
            summary = "Hungry / Angry / Lonely / Tired——80% 的刷屏冲动藏在这四个状态里。",
            body = "在临床行为干预中，HALT 是最经典的触发扫描表。每当你觉得“莫名其妙就想刷点刺激的”，八成不是你意志崩溃，而是你太累了（Tired）、压力憋太久（Angry/Stressed）或者太孤单（Lonely）。把底层需求认出来，冲动就失去了一半威力。",
            microAction = "停下来问自己一句：我现在最缺的其实是睡眠、放松，还是被人理解？",
            targetEmotions = setOf(EmotionTag.JOB_STRESS, EmotionTag.EXHAUSTED, EmotionTag.LONELY)
        ),
        MicroCard(
            id = "calm_03",
            category = CardCategory.SOCIAL_MICRO_STEP,
            title = "别用「拟社会陪伴」透支真实的连接感",
            summary = "刷评论区与直播间给的是零风险的模拟热闹，但关屏后孤独感会反扑。",
            body = "深夜独处时点开热闹的弹幕、评论区或直播，大脑其实是在寻找「有人气陪着」的安全感。但屏幕里的互动是单向的，一旦关屏，落差反而让寂静变得更刺耳。真正能缓解底层孤独的，是白天哪怕 2 分钟的真实人类善意交换。",
            microAction = "诚实承认此刻只是有点孤单；明天白天给一位很久没聊的朋友发句简单的问候。",
            targetEmotions = setOf(EmotionTag.LONELY, EmotionTag.POST_SLIP_EMPTY)
        ),
        MicroCard(
            id = "calm_04",
            category = CardCategory.SOCIAL_MICRO_STEP,
            title = "睡前脑子停不下来？用「认知卸载」把反刍倒出去",
            summary = "大脑不断循环担忧，是因为怕你忘记未完成的事项（蔡格尼克效应）。",
            body = "越想在床上把所有未决事项想清楚，工作记忆越过载，交感神经越兴奋。临床心理学证明，把脑海里盘旋的 1 件事具象地写下来或做一次简短的收尾仪式，能向大脑发出“这件事已经妥善存档，明天再处理”的关机信号。",
            microAction = "回到首页点「睡前卸压」，用半句话把最压着你的事烧成火星，然后合上盖子。",
            targetEmotions = setOf(EmotionTag.JOB_STRESS, EmotionTag.EXHAUSTED)
        ),
        MicroCard(
            id = "calm_05",
            category = CardCategory.SOCIAL_MICRO_STEP,
            title = "用「零额外耗时」的日常微连接给情绪充电",
            summary = "忙到没空社交时，把日常接触变成微小的真实互动就足够有效。",
            body = "高压工作或备考期，强迫自己去参加耗时的聚会并不现实。你可以用「顺路微连接」：和同事/室友聊两句今天的小发现、对便利店员或快递员真诚说声谢谢、在技术或学习社区认真回答一个问题。每天 2 分钟的真实善意交换，就能显著稳住情绪底盘。",
            microAction = "明天白天，挑一个你本来就要遇到的人，多说一句轻松自然的日常寒暄。",
            targetEmotions = setOf(EmotionTag.LONELY, EmotionTag.JOB_STRESS)
        ),
        MicroCard(
            id = "calm_06",
            category = CardCategory.SOCIAL_MICRO_STEP,
            title = "保护好你的多巴胺基线，才能重新尝出平淡日子的甜",
            summary = "减少深夜垃圾刺激不是苦行，而是把大脑的感知灵敏度养回来。",
            body = "如果大脑每晚都习惯了秒切几十个高饱和度、强情绪反转的短视频，现实中一次平淡的散步、一本好书、一场安静的聊天就会显得“太慢、太无聊”。你每一次忍住不点开，都是在把感受真实世界美好的分辨率重新养回来。",
            microAction = "把今晚的每一次停手，都看作在为明天的清醒与好心情充值。",
            targetEmotions = setOf(EmotionTag.BORED_DRIFT, EmotionTag.LONELY, EmotionTag.POST_SLIP_EMPTY)
        )
    )

    fun recommendForEmotion(emotion: EmotionTag?, readIds: Set<String>): MicroCard {
        val pool = if (emotion != null) {
            allCards.filter { emotion in it.targetEmotions }.ifEmpty { allCards }
        } else {
            allCards
        }
        val unread = pool.filter { it.id !in readIds }
        return (unread.ifEmpty { pool }).first()
    }

    fun filterByCategory(category: CardCategory?): List<MicroCard> {
        return if (category == null) allCards else allCards.filter { it.category == category }
    }
}
