# 随手备忘 QuickMemo 1.0

## 效果展示

<p align="center">
  <img src="app/fig2.jpg" width="300" alt="随手备忘效果图 1" />
  <img src="app/fig1.jpg" width="300" alt="随手备忘效果图 2" />
</p>

原生 Android Java 桌面备忘录。不需要账号、网络权限、广告 SDK 或第三方运行库。最低 Android 6.0 (API 23)。

## 功能
- 透明背景、白字、可调整大小的桌面列表小组件；最新编辑的记录排在最上面。
- 桌面右上角 ＋ 直接打开编辑页面，点击条目直接编辑；点击标题进入全部备忘。
- 第一行显示为标题，后续正文显示最多三行预览，支持列表滚动。
- SQLite 本地保存；保存或删除后通知桌面刷新。返回时若有修改会询问保存。
- 无网络权限，未启用云备份。卸载会删除本地记录。当前版本不含导出、同步、语音或拍照。

## 编译
JDK 17、Gradle 8.9、Android SDK Platform 35、Build Tools 35.0.0。命令：gradle :app:assembleDebug。输出 app/build/outputs/apk/debug/app-debug.apk。

## GitHub Actions 安装
进入 Actions，选择 Build Android APK。成功后在 Artifacts 下载 QuickMemo-APK ZIP，解压其中的 APK 安装。首次 push 会触发构建，也可手动触发。不同构建机生成的 debug key 可能不同，无法覆盖安装另一密钥签名的版本；升级前注意数据安全，目前没有备份导出功能。

## 手机上使用
打开一次应用，再回桌面，长按空白区域或双指捏合，进入窗口小工具/小组件，添加「随手备忘」。拖动边缘调整大小。不同 EMUI/MagicOS/Android 启动器支持情况可能不同，尤其是桌面列表滚动及刷新。

## 验证状态
首次编译和实机测试待完成。建议安装后开启飞行模式，测试新建、编辑、删除、桌面滚动、重启后保存是否存在。
