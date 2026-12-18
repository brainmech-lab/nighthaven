# 栖夜 · NightHaven

<p align="left">
  <a href="https://github.com/brainmech-lab/nighthaven/actions/workflows/android-ci.yml"><img src="https://github.com/brainmech-lab/nighthaven/actions/workflows/android-ci.yml/badge.svg" alt="Android CI"></a>
  <img src="https://img.shields.io/badge/APK-1.16%20MB-F4B860" alt="APK Size">
  <img src="https://img.shields.io/badge/联网权限-无-7FB69E" alt="Zero Internet Permission">
  <img src="https://img.shields.io/badge/License-MIT-blue" alt="MIT License">
</p>

[English](README.md) | **简体中文**

> **~1.2 MB · 零联网物理隐私 · 100% 保留全面屏手势 · 基于脑科学机制的深夜防沉迷与触觉伴侣**

**栖夜（NightHaven）** 是一款用原生 **Kotlin + Jetpack Compose** 打造的离线优先 Android 开源工具，也是 B 站频道 **「大脑底层机制实验室」** 配套的神经科学自救实验工具。它专为在深夜或高压脑力工作时，容易被高刺激算法信息流劫持、事后陷入多巴胺基线跌破与空虚的大学生与 20–35 岁脑力工作者设计。

它不贩卖焦虑、不做“破功清零”羞耻惩罚，而是用 **“物理递增阻力 + 意图门控放行 + 掌心情感触觉”**，在前额叶电量见底时替你守住睡眠与专注边界。

---

## 核心特性

* **物理级隐私安全屋**：未申请 `INTERNET` 联网权限（系统底层彻底断网），无障碍服务明确关闭屏幕文字读取（`canRetrieveWindowContent="false"`），支持 **JSON 一键导出/恢复本地备份**。
* **零黑屏极限极简桌面（100% 保留全面屏手势）**：不劫持系统 `CATEGORY_HOME`（解决国产 ROM 第三方桌面丢全面屏手势痛点），通过 `TYPE_APPLICATION_OVERLAY` + `fitInsetsTypes = 0` + 全品牌默认桌面动态识别（小米/华为/荣耀/OPPO/vivo/三星/Pixel）实现全屏无缝覆盖与 `<5ms` 零黑屏切换，内置 1.5 秒长按安全退出与来电/急救/语音自动穿透旁路。
* **深夜 3 阶自适应递增阻力 + 意图门控**：白天 8 秒轻提醒不打扰查资料；进入深夜高危时段后按尝试次数阶梯升级（15 秒触觉呼吸 → 20 秒 + 2 道前额叶心算题 → 45 秒清醒手打确认），放行前区分“漫无目的 / 短暂放松 / 刷课学习”，并配 15 分钟无阻塞脉冲锚点与 60 秒温柔退潮提醒。
* **24/7 防自毁冷静锁**：白天关闭需冷静 30 秒且最长暂停至当晚护栏开启前；深夜禁止永久关闭与移出受守护应用，冷静 60 秒并手打确认语后仅临时暂停 15 分钟、到期自动恢复。
* **全机应用自由扩展**：支持扫描手机内全部已安装应用，自由管理「受守护的高刺激信息流应用」与「极简桌面白名单工具」（音频、阅读、学习软件任意添加）。
* **静音「掌心触觉呼吸」（Affective Haptics）**：调动手机线性马达 `VibrationEffect` 合成 4 秒渐强吸气 / 6 秒渐弱吐气波形（轻柔 / 适中 / 沉稳 3 档），配合纯黑宿舍模式与 2 秒长按火苗触觉点燃开场仪式。
* **零惩罚记忆型活火苗 + 24 张脑科学暗光微卡片**：自然眨眼、长按月牙眼抱抱同步心跳、26 颗物理上升火星粒子“烧烦恼”认知卸载仪式、近 7 天本地行为归因统计，以及与 **EP03（睡眠禁区与褪黑素）、EP04（多巴胺 RPE）、EP05（拖延症数学方程）** 对应的 24 张去羞耻脑科学微卡片。
* **极致轻量与低功耗**：R8 全量瘦身后仅约 **1.2 MB**，离屏/切后台自动冻结动画至 `0%` GPU 占用，无障碍仅监听 `typeWindowStateChanged`。

---

## 实机预览

<p align="left">
  <img src="docs/media/04_friction_overlay.png" width="210" alt="深夜第1阶护栏拦截" />
  <img src="docs/media/02_cards_ep03_05.png" width="210" alt="EP03-05 脑科学微卡片" />
  <img src="docs/media/01_home.png" width="210" alt="零惩罚守夜火苗首页" />
  <img src="docs/media/03_guard_privacy.png" width="210" alt="物理断网隐私自证" />
</p>

---

## 下载体验

直接前往 [GitHub Releases](https://github.com/brainmech-lab/nighthaven/releases) 下载最新正式签名 APK（约 1.16 MB）。

## 本地构建与测试

```bash
# 运行全部 10 组（27 项）纯领域层 JVM 单元测试
./gradlew testDebugUnitTest

# 构建 R8 瘦身 Release APK（无 keystore.properties 时自动回退 Debug 签名，开箱即编）
./gradlew assembleRelease
```

架构说明见 [ARCHITECTURE.md](ARCHITECTURE.md)，隐私与安全自证见 [SECURITY.md](SECURITY.md)。

## 开源协议

基于 [MIT License](LICENSE) 开源。欢迎提交 Issue、PR 或分享给同样被深夜算法困扰的朋友。
