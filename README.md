# Lumo · 星球伙伴桌宠

[![Platform](https://img.shields.io/badge/platform-Windows%20%7C%20Android-orange.svg)](https://github.com/)
[![Java](https://img.shields.io/badge/Java-8%2B-007396?logo=openjdk)](https://www.java.com)

> Lumo 是一个跨平台的星球伙伴桌面宠物：一只会在桌面/手机上游走、成长、与你互动的小宠物。完全本地运行，无需网络与账号。
> Lumo is a cross-platform planetary companion desktop pet — a little creature that roams, grows and interacts with you. Fully local, no network or account needed.

[简体中文](#简体中文) · [English](#english)

---

## 简体中文

### 应用介绍

Lumo（星球伙伴）是一款轻量的桌面/移动桌宠应用。Android 版为原生 Java 实现，Windows 版为独立可执行文件。宠物以「星球伙伴」为设定，拥有三种状态、经验等级、星币与每日任务系统，还能玩「星光捕手」小游戏、记录「星轨记忆」。所有数据保存在本地 SharedPreferences，不联网、不上传。

### 功能特点

- **宠物养成**：三种宠物状态、经验等级、星币系统，陪伴感强。
- **每日任务**：每日任务与奖励，保持互动。
- **星光捕手**：内置小游戏，捕获星光获得奖励。
- **星轨记忆**：记录与宠物相处的记忆片段。
- **个性装扮**：六款配色、三种装饰。
- **自动巡游**：宠物在屏幕中自动游走，支持桌宠尺寸设置。
- **应用内悬浮宠物**：桌面端可在应用内显示悬浮宠物。
- **完全离线**：数据存于本地，无需账户与网络。

### 下载与安装

| 平台 | 文件 | 说明 |
|---|---|---|
| Windows | `windows/Lumo-Windows-v2.0.exe` | 双击运行，免安装 |
| Android | `android/Lumo-Android-v2.0.apk` | Android 8.0+，需允许安装未知来源 |

> 注意：源码包不含私有签名密钥。重新生成的测试证书不能直接覆盖原签名安装包；实际发布需正式签名与真机验证。Android 2.0 尚未在真机完成安装测试。

### 从源码构建（Android）

需要 JDK 17 与 Android SDK 35 / Build Tools 36.0.0：

```powershell
$env:JAVA_HOME = "<你的 JDK 17 路径>"
$env:ANDROID_HOME = "<你的 Android SDK 路径>"
cd android
.\build.ps1
```

构建脚本会完成 aapt 打包、javac 编译、d8 转 dex、apksigner 签名（测试证书）与 zipalign 校验。

### 目录结构

```
.
├── android/       # Android 2.0 原生 Java 源码（com.lumo.pet）
├── android-v1/    # Android 1.0 初始版本源码
├── windows/       # Windows v2.0 可执行文件
├── screenshots/   # 应用截图
└── docs/          # 介绍 / 功能 / 使用 / 关键词
```

详见 [应用介绍](docs/INTRODUCTION.md)、[功能清单](docs/FEATURES.md)、[使用指南](docs/USAGE.md) 与 [关键词与仓库元数据](docs/KEYWORDS.md)。

### 关键词

桌宠、桌面宠物、桌面挂件、宠物养成、星球伙伴、Lumo、星光捕手、每日任务、Java、Android、Windows、离线应用、开源桌宠 · desktop pet, virtual pet, pet simulator, companion widget, gamification

### 许可证

MIT — 详见 [LICENSE](LICENSE)。

---

## English

### About

Lumo (Planetary Companion) is a lightweight desktop/mobile virtual pet. The Android version is native Java; the Windows version is a standalone executable. The pet has three states, XP levels, star coins, daily quests, a "Starlight Catcher" mini-game and "Star Trail Memories". All data is stored locally in SharedPreferences — no network, no uploads.

### Features

- **Pet care**: three pet states, XP levels, star coins.
- **Daily quests**: daily tasks and rewards.
- **Starlight Catcher**: built-in mini-game.
- **Star Trail Memories**: record moments with your pet.
- **Customization**: six color schemes, three decorations.
- **Auto-roam**: the pet wanders the screen; adjustable pet size.
- **In-app floating pet** on desktop.
- **Fully offline**: local data, no account required.

### Download

| Platform | File | Notes |
|---|---|---|
| Windows | `windows/Lumo-Windows-v2.0.exe` | Standalone, no install |
| Android | `android/Lumo-Android-v2.0.apk` | Android 8.0+, allow unknown sources |

> Note: the source package does not include the private signing key. A regenerated test certificate cannot overwrite the originally signed APK; real release requires proper signing and device testing.

### Build from source (Android)

Requires JDK 17 and Android SDK 35 / Build Tools 36.0.0:

```powershell
$env:JAVA_HOME = "<your JDK 17 path>"
$env:ANDROID_HOME = "<your Android SDK path>"
cd android
.\build.ps1
```

### License

MIT — see [LICENSE](LICENSE).
