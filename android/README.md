# Lumo Android 2.0 · 星球伙伴
Android 8.0+ 原生 Java。保留 com.lumo.pet 包名和旧版测试证书签名。
新增三项宠物状态、经验等级、星币、每日任务、星光捕手、星轨记忆、六款配色、三种装饰、自动巡游、桌宠尺寸设置；应用内隐藏悬浮宠物。数据保存于本地 SharedPreferences，不需要网络或账户。
使用 JDK 17 与 Android SDK 35 / Build Tools 36.0.0 按 build.ps1 重新构建。源代码没有包含私有签名密钥，重新生成的测试密钥不能直接覆盖原签名安装包。实际发布前需要正式签名及真机验证。
构建检查：Java、DEX、APK v2/v3 签名和 ZIP 对齐通过，versionCode=2 / versionName=2.0。同一证书指纹可覆盖 1.0。Android 2.0 尚未实际安装到手机测试。
