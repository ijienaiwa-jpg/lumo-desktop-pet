# 使用说明 · Usage Guide

## 一、直接安装

### Windows
1. 下载 `windows/Lumo-Windows-v2.0.exe`。
2. 双击运行，免安装。

### Android
1. 下载 `android/Lumo-Android-v2.0.apk` 到手机。
2. 允许「安装未知来源应用」后安装（Android 8.0+）。
3. 打开应用，按引导与宠物互动。

> 签名说明：源码包不含私有签名密钥，重新生成的测试证书不能覆盖原签名安装包。真机安装与正式发布前需使用正式证书签名并验证。

## 二、玩法指引

- **查看宠物状态**：打开应用即可看到宠物当前状态与经验。
- **完成每日任务**：进入每日任务，完成后领取星币奖励。
- **星光捕手**：进入小游戏，捕获星光换取奖励。
- **星轨记忆**：查看/记录与宠物的记忆片段。
- **更换配色与装饰**：在设置中选择配色（六款）与装饰（三种）。
- **悬浮宠物**：开启应用内悬浮宠物，调整桌宠尺寸；宠物会自动巡游。

## 三、从源码构建（Android）

环境：JDK 17 + Android SDK 35 + Build Tools 36.0.0。

```powershell
$env:JAVA_HOME = "<JDK 17 路径>"
$env:ANDROID_HOME = "<Android SDK 路径>"
cd android
.\build.ps1
```

`build.ps1` 流程：aapt 打包资源 → javac 编译 Java → d8 转 dex → 生成测试 keystore → apksigner 签名 → zipalign 校验。产物为 `Release/Lumo-Android.apk`。

## 四、已知限制

- Android 2.0 尚未在真机完成安装测试，发布前需真机验证。
- 源码包不含私有签名密钥，测试签名无法覆盖原签名版本。
- Windows 版仅提供可执行文件，源码未包含在本仓库。
