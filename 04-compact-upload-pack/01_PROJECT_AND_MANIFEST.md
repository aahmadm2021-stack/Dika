# Flat Upload Pack — Project Config & Manifest (com.dika.mobile)

## 1. Entry Points Summary
- **Package ID**: `com.dika.mobile`
- **Launcher Activity**: `com.dika.mobile.ui.launch.activity.SplashActivity`
- **App Theme**: `@style/i3`
- **Activities (114)**: `com.dika.mobile.ui.launch.activity.SplashActivity`, `com.dika.mobile.room.RoomFrameActivity`, `com.dika.mobile.room.audio.activity.MusicPlayerListActivity`, `com.dika.mobile.room.audio.activity.ScanLocalMusicListActivity`, `com.dika.mobile.room.avroom.activity.AudioRoomBlackListActivity`, `com.dika.mobile.room.avroom.activity.CustomRoomBackgroundActivity`, `com.dika.mobile.room.avroom.activity.RoomChoosePhotoActivity`, `com.dika.mobile.room.avroom.activity.RoomFinishedActivity`, `com.dika.mobile.room.avroom.activity.RoomInviteActivity`, `com.dika.mobile.room.avroom.activity.RoomLevelRecordActivity`, `com.dika.mobile.room.avroom.activity.RoomManagerListActivity`, `com.dika.mobile.room.avroom.activity.RoomPersonalChatDialog`, `com.dika.mobile.room.avroom.activity.RoomPlayTipActivity`, `com.dika.mobile.room.avroom.activity.RoomSelectBackgroundActivity`, `com.dika.mobile.room.avroom.activity.RoomSettingsActivity`, `com.dika.mobile.room.avroom.activity.RoomSettingsByAudienceActivity`, `com.dika.mobile.room.avroom.activity.RoomTopicActivity`, `com.dika.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity`, `com.dika.mobile.room.avroom.activity.redpackage.RoomLuckyBagRecordActivity`, `com.dika.mobile.room.gift.activity.SendGiftActivity`, `com.dika.mobile.ui.BiuniqueGuideActivity`, `com.dika.mobile.ui.MainActivity`, `com.dika.mobile.ui.RoomNotificationActivity`, `com.dika.mobile.ui.ThemePreViewActivity`, `com.dika.mobile.ui.example.DebugToolActivity`

## 2. `AndroidManifest.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:versionCode="1010100"
    android:versionName="1.1.1.0"
    android:installLocation="0"
    android:compileSdkVersion="36"
    android:compileSdkVersionCodename="16"
    android:requiredSplitTypes="base__abi,base__density"
    android:splitTypes=""
    package="com.dika.mobile"
    platformBuildVersionCode="36"
    platformBuildVersionName="16">
  <uses-sdk android:minSdkVersion="24" android:targetSdkVersion="36" />
  <queries>
    <intent>
      <action android:name="android.media.action.IMAGE_CAPTURE" />
    </intent>
    <intent>
      <action android:name="android.intent.action.GET_CONTENT" />
      <data android:mimeType="image/*" />
    </intent>
    <intent>
      <action android:name="android.intent.action.PICK" />
      <data android:mimeType="image/*" />
    </intent>
    <intent>
      <action android:name="com.android.vending.billing.InAppBillingService.BIND" />
    </intent>
    <intent>
      <action android:name="com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND" />
    </intent>
    <intent>
      <action android:name="com.appsflyer.referrer.INSTALL_PROVIDER" />
    </intent>
    <package android:name="com.facebook.katana" />
    <package android:name="com.instagram.android" />
    <package android:name="com.facebook.lite" />
    <package android:name="com.samsung.android.mapsagent" />
    <intent>
      <action android:name="android.intent.action.MAIN" />
    </intent>
    <intent>
      <action android:name="android.intent.action.VIEW" />
    </intent>
  </queries>
  <uses-permission android:name="android.permission.INTERNET" />
  <uses-permission android:name="android.permission.CHANGE_NETWORK_STATE" />
  <uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
  <uses-permission android:name="android.permission.ACCESS_WIFI_STATE" />
  <uses-permission android:name="android.permission.NFC" />
  <uses-permission android:name="android.permission.MANAGE_ACCOUNTS" />
  <uses-permission android:name="android.permission.GET_ACCOUNTS" />
  <uses-permission android:name="android.permission.SYSTEM_ALERT_WINDOW" />
  <uses-permission android:name="android.permission.GET_TASKS" />
  <uses-permission android:name="android.permission.CHANGE_WIFI_STATE" />
  <uses-permission android:name="android.permission.WAKE_LOCK" />
  <uses-permission android:name="android.permission.RECEIVE_BOOT_COMPLETED" />
  <uses-permission android:name="android.permission.FLASHLIGHT" />
  <uses-permission android:name="android.permission.VIBRATE" />
  <uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" />
  <uses-permission android:name="android.permission.READ_MEDIA_AUDIO" />
  <uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" />
  <uses-permission android:name="android.permission.CAMERA" />
  <uses-permission android:name="android.permission.RECORD_AUDIO" />
  <uses-permission android:name="android.permission.READ_PHONE_STATE" />
  <uses-permission android:name="android.permission.BLUETOOTH" android:maxSdkVersion="30" />
  <uses-permission android:name="android.permission.BLUETOOTH_ADMIN" android:maxSdkVersion="30" />
  <uses-permission android:name="android.permission.BLUETOOTH_SCAN" />
  <uses-permission android:name="android.permission.BLUETOOTH_ADVERTISE" />
  <uses-permission android:name="android.permission.BLUETOOTH_CONNECT" />
  <uses-permission android:name="android.permission.MODIFY_AUDIO_SETTINGS" />
  <uses-permission android:name="android.permission.BROADCAST_STICKY" />
  <uses-permission android:name="android.permission.FOREGROUND_SERVICE" />
  <uses-permission android:name="android.permission.POST_NOTIFICATIONS" />
  <uses-permission android:name="android.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK" />
  <uses-permission android:name="com.google.android.gms.permission.AD_ID" />
  <uses-feature android:name="android.hardware.camera" />
  <uses-feature android:name="android.hardware.camera.front" />
  <uses-feature android:name="android.hardware.camera.autofocus" />
  <uses-feature android:glEsVersion="0x20000" android:required="true" />
  <uses-permission android:name="com.google.android.c2dm.permission.RECEIVE" />
  <uses-permission android:name="com.android.vending.BILLING" />
  <uses-permission android:name="com.samsung.android.mapsagent.permission.READ_APP_INFO" />
  <uses-permission android:name="com.huawei.appmarket.service.commondata.permission.GET_COMMON_DATA" />
  <uses-permission android:name="com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE" />
  <permission android:name="com.dika.mobile.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION" android:protectionLevel="0x2" />
  <uses-permission android:name="com.dika.mobile.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION" />
  <uses-permission android:name="com.google.android.providers.gsf.permission.READ_GSERVICES" />
  <uses-permission android:name="com.sec.android.provider.badge.permission.READ" />
  <uses-permission android:name="com.sec.android.provider.badge.permission.WRITE" />
  <uses-permission android:name="com.htc.launcher.permission.READ_SETTINGS" />
  <uses-permission android:name="com.htc.launcher.permission.UPDATE_SHORTCUT" />
  <uses-permission android:name="com.sonyericsson.home.permission.BROADCAST_BADGE" />
  <uses-permission android:name="com.sonymobile.home.permission.PROVIDER_INSERT_BADGE" />
  <uses-permission android:name="com.anddoes.launcher.permission.UPDATE_COUNT" />
  <uses-permission android:name="com.majeur.launcher.permission.UPDATE_BADGE" />
  <uses-permission android:name="com.huawei.android.launcher.permission.CHANGE_BADGE" />
  <uses-permission android:name="com.huawei.android.launcher.permission.READ_SETTINGS" />
  <uses-permission android:name="com.huawei.android.launcher.permission.WRITE_SETTINGS" />
  <uses-permission android:name="android.permission.READ_APP_BADGE" />
  <uses-permission android:name="com.oppo.launcher.permission.READ_SETTINGS" />
  <uses-permission android:name="com.oppo.launcher.permission.WRITE_SETTINGS" />
  <uses-permission android:name="me.everything.badger.permission.BADGE_COUNT_READ" />
  <uses-permission android:name="me.everything.badger.permission.BADGE_COUNT_WRITE" />
  <meta-data android:name="com.juxiao.jni.test" android:value="ca-app-pub-3940256099942544~3347511713" />
  <application
      android:name="com.pairip.application.Application"
      android:theme="@style/i3"
      android:label="@string/bv"
      android:icon="@mipmap/l5"
      android:allowBackup="true"
      android:largeHeap="true"
      android:supportsRtl="true"
      android:extractNativeLibs="true"
      android:fullBackupContent="@xml/a"
      android:usesCleartextTraffic="true"
      android:networkSecurityConfig="@xml/f"
      android:appComponentFactory="androidx.core.app.CoreComponentFactory"
      android:requestLegacyExternalStorage="true"
      android:dataExtractionRules="@xml/b"
      android:allowCrossUidActivitySwitchFromBelow="false">
    <service
        android:name="com.kwai.koom.javaoom.monitor.analysis.HeapAnalysisService"
        android:exported="false"
        android:process=":heap_analysis" />
    <property android:name="android.window.PROPERTY_COMPAT_ALLOW_RESTRICTED_RESIZABILITY" android:value="true" />
    <uses-library android:name="org.apache.http.legacy" android:required="false" />
    <service android:name="com.netease.nimlib.mixpush.fcm.FCMTokenService" android:exported="true">
      <intent-filter>
        <action android:name="com.google.firebase.INSTANCE_ID_EVENT" />
      </intent-filter>
    </service>
    <meta-data android:name="com.google.firebase.messaging.default_notification_color" android:resource="@color/ak" />
    <meta-data android:name="com.google.firebase.messaging.default_notification_icon" android:resource="@mipmap/l5" />
    <receiver android:name="com.appsflyer.MultipleInstallBroadcastReceiver" android:exported="true">
      <intent-filter>
        <action android:name="com.android.vending.INSTALL_REFERRER" />
      </intent-filter>
    </receiver>
    <meta-data android:name="io.branch.sdk.BranchKey" android:value="key_live_pf3sFf2wGM4LyGg1Jcsy7ocmBqo3vsRx" />
    <meta-data android:name="io.branch.sdk.BranchKey.test" android:value="key_test_ebZqtj6tPJ9GvJoZPlJzDpmdEra9ryLP" />
    <service android:name="com.dika.mobile.service.FirebaseMessageService" android:exported="false">
      <intent-filter>
        <action android:name="com.google.firebase.MESSAGING_EVENT" />
      </intent-filter>
    </service>
    <service
        android:name="com.netease.nimlib.service.NimService"
        android:exported="false"
        android:process=":core" />
    <service android:name="com.netease.nimlib.service.NimService$Aux" android:process=":core" />
    <service
        android:name="com.netease.nimlib.job.NIMJobService"
        android:permission="android.permission.BIND_JOB_SERVICE"
        android:exported="true"
        android:process=":core" />
    <receiver
        android:name="com.netease.nimlib.service.NimReceiver"
        android:exported="false"
        android:process=":core">
      <intent-filter>
        <action android:name="android.intent.action.BOOT_COMPLETED" />
        <action android:name="android.net.conn.CONNECTIVITY_CHANGE" />
      </intent-filter>
    </receiver>
    <receiver android:name="com.netease.nimlib.service.ResponseReceiver" />
    <service android:name="com.netease.nimlib.service.ResponseService" />
    <receiver android:name="com.dika.mobile.reciever.IncomingCallReceiver" android:exported="false">
      <intent-filter>
        <action android:name="android.intent.action.PHONE_STATE" />
      </intent-filter>
    </receiver>
    <receiver android:name="com.dika.mobile.reciever.NotificationClickReceiver" />
    <activity
        android:name="com.dika.mobile.room.gift.activity.SendGiftActivity"
        android:theme="@style/o"
        android:exported="true"
        android:launchMode="standard"
        android:configChanges="keyboardHidden|orientation|screenSize">
      <intent-filter>
        <action android:name="com.dika.mobile.ui.EmptyActivity" />
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
      </intent-filter>
    </activity>
    <activity
        android:name="com.dika.mobile.ui.RoomNotificationActivity"
        android:theme="@style/o"
        android:exported="true"
        android:launchMode="standard"
        android:configChanges="keyboardHidden|orientation|screenSize">
      <intent-filter>
        <action android:name="com.dika.mobile.ui.EmptyActivity" />
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
      </intent-filter>
    </activity>
    <activity
        android:name="com.dika.mobile.ui.launch.activity.SplashActivity"
        android:theme="@style/kv"
        android:label="@string/bv"
        android:exported="true"
        android:screenOrientation="portrait">
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.MAIN" />
        <category android:name="android.intent.category.LAUNCHER" />
      </intent-filter>
      <intent-filter>
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="juxiao" />
        <data android:host="dikalive.app" />
      </intent-filter>
      <intent-filter>
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="juxiao" />
        <data android:host="17zkc.app.link" />
      </intent-filter>
      <intent-filter>
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="juxiao" />
        <data android:host="17zkc-alternate.app.link" />
      </intent-filter>
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="https" android:host="dikalive.app" />
      </intent-filter>
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="https" />
        <data android:host="17zkc.app.link" />
      </intent-filter>
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="https" />
        <data android:host="17zkc-alternate.app.link" />
      </intent-filter>
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data
            android:scheme="https"
            android:host="res.dikalive.com"
            android:pathPrefix="/front/share/share.html" />
      </intent-filter>
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data
            android:scheme="https"
            android:host="dika.vchat-onlie.com"
            android:pathPrefix="/front/share/share.html" />
      </intent-filter>
    </activity>
    <provider
        android:name="androidx.startup.InitializationProvider"
        android:exported="false"
        android:authorities="com.dika.mobile.androidx-startup">
      <meta-data android:name="androidx.work.WorkManagerInitializer" android:value="androidx.startup" />
      <meta-data android:name="androidx.emoji2.text.EmojiCompatInitializer" android:value="androidx.startup" />
      <meta-data android:name="androidx.lifecycle.ProcessLifecycleInitializer" android:value="androidx.startup" />
    </provider>
    <provider
        android:name="androidx.core.content.FileProvider"
        android:exported="false"
        android:authorities="com.dika.mobile.fileprovider"
        android:grantUriPermissions="true">
      <meta-data android:name="android.support.FILE_PROVIDER_PATHS" android:resource="@xml/d" />
    </provider>
    <provider
        android:name="com.netease.nimlib.ipc.NIMContentProvider"
        android:exported="false"
        android:process=":core"
        android:authorities="com.dika.mobile.ipc.provider" />
    <activity
        android:name="com.dika.mobile.ui.login.activity.VerificationLoginAuthActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.example.verify.VerificationLoginAuthDebugActivity"
        android:theme="@style/i7"
        android:launchMode="singleTask"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.login.activity.PasswordLoginActivity"
        android:theme="@style/i7"
        android:launchMode="singleTask"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.search.SearchActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.MainActivity"
        android:theme="@style/i7"
        android:launchMode="singleTask"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation|screenSize"
        android:windowSoftInputMode="adjustPan" />
    <activity
        android:name="com.dika.mobile.ui.launch.activity.NimMiddleProcessActivity"
        android:screenOrientation="portrait"
        android:noHistory="true" />
    <activity
        android:name="com.dika.mobile.room.avroom.activity.RoomSettingsActivity"
        android:theme="@style/i2"
        android:label="房间设置"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.room.avroom.activity.RoomSettingsByAudienceActivity"
        android:theme="@style/i7"
        android:label="房间设置"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.room.avroom.activity.RoomManagerListActivity"
        android:theme="@style/i7"
        android:label="管理员"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.room.avroom.activity.AudioRoomBlackListActivity"
        android:theme="@style/i7"
        android:label="黑名单"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.room.audio.activity.MusicPlayerListActivity"
        android:theme="@style/i1"
        android:label="我的播放器"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.room.audio.activity.ScanLocalMusicListActivity"
        android:theme="@style/i1"
        android:label="本地音乐"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.login.activity.ForgetPasswordActivity"
        android:theme="@style/i7"
        android:label="找回密码"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.user.activity.ModifyUserInfoActivity"
        android:theme="@style/i7"
        android:label="修改界面"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.wallet.activity.WalletActivity"
        android:theme="@style/i7"
        android:label="兑换金币"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.wallet.activity.WalletHalfScreenActivity"
        android:theme="@style/uc"
        android:exported="true"
        android:launchMode="standard"
        android:configChanges="keyboardHidden|orientation|screenSize">
      <intent-filter>
        <action android:name="com.dika.mobile.ui.EmptyActivity" />
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
      </intent-filter>
    </activity>
    <activity
        android:name="com.dika.mobile.ui.me.setting.activity.SettingActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.setting.activity.ResetBindPhoneActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.setting.activity.ResetPwdActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.message.activity.AttentionListActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.message.activity.FriendsListActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.setting.activity.AboutActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.setting.activity.TestHelperActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.wallet.activity.BinderPhoneActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.setting.activity.FeedbackActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.web.activity.CommonWebViewActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|screenSize"
        android:windowSoftInputMode="adjustPan" />
    <activity
        android:name="com.dika.mobile.room.avroom.activity.RoomInviteActivity"
        android:theme="@style/i7"
        android:label="抱人上麦用户列表"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.shopping.activity.DressUpMallActivity"
        android:theme="@style/he"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.shopping.activity.DressUpMallBackpackActivity"
        android:theme="@style/hd"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.room.avroom.activity.RoomTopicActivity"
        android:theme="@style/i7"
        android:launchMode="singleTop"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.bills.activity.BillsActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.room.avroom.activity.RoomPlayTipActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.message.activity.BlackListActivity"
        android:theme="@style/i7"
        android:label="黑名单界面"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.rank.activity.RankingChatListActivity"
        android:theme="@style/i7"
        android:label="用户礼物排行"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.room.avroom.activity.RoomPersonalChatDialog"
        android:theme="@style/is"
        android:label=""
        android:launchMode="singleTask"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.dika.mobile.ui.login.activity.LoginActivity"
        android:theme="@style/i7"
        android:launchMode="singleTask"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.room.RoomFrameActivity"
        android:theme="@style/i7"
        android:excludeFromRecents="true"
        android:launchMode="singleTask"
        android:screenOrientation="portrait"
        android:configChanges="orientation|screenLayout|screenSize|smallestScreenSize"
        android:windowSoftInputMode="stateHidden|adjustResize"
        android:supportsPictureInPicture="true" />
    <activity
        android:name="com.dika.mobile.room.avroom.activity.RoomFinishedActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.login.activity.CompleteInfoActivity"
        android:theme="@style/i7"
        android:launchMode="singleTask"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.login.activity.SelectCountryActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.user.activity.MedalListActivity"
        android:theme="@style/hy"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.user.activity.UserInvitationActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.user.activity.InvitationDivisionActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.user.activity.InvitationPeopleActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.user.activity.UserInfoActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.user.activity.UserInfoModifyActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.room.avroom.activity.RoomSelectBackgroundActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.rank.activity.VideoRankListActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.home.activity.RankListActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.setting.activity.LanguageActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.room.avroom.activity.redpackage.RoomLuckyBagRecordActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.user.activity.WatchLiveListActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.room.avroom.activity.CustomRoomBackgroundActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.user.activity.ShareToFriendsActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.user.activity.ShareToFansActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.message.activity.FansListActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.example.DebugToolActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.example.lazyFragment.DebugLazyFragmentActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.user.activity.GiftWallStateEditActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.message.activity.MessageSettingActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.room.avroom.activity.RoomChoosePhotoActivity"
        android:theme="@style/i6"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.message.activity.VisitorsListActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.user.activity.UserJoinAgencyActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.find.activity.FindExerciseActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.find.activity.GiftBroadcastListActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.find.activity.GiftBroadcastRecordListActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.setting.activity.TestDomainActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.ThemePreViewActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.room.avroom.activity.RoomLevelRecordActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.BiuniqueGuideActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.user.activity.MyRelationshipListActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.dika.mobile.ui.me.user.activity.MyRelationshipChangeActivity"
        android:theme="@style/i7"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.netease.nim.uikit.session.activity.PersonalChatActivity"
        android:theme="@style/m"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.team.activity.NormalTeamInfoActivity"
        android:theme="@style/n"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.team.activity.AdvancedTeamInfoActivity"
        android:theme="@style/n"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.team.activity.AdvancedTeamMemberActivity"
        android:theme="@style/n"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.team.activity.AdvancedTeamAnnounceActivity"
        android:theme="@style/n"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.team.activity.AdvancedTeamMemberInfoActivity"
        android:theme="@style/n"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.team.activity.AdvancedTeamNicknameActivity"
        android:theme="@style/n"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.team.activity.AdvancedTeamCreateAnnounceActivity"
        android:theme="@style/n"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.team.activity.TeamPropertySettingActivity"
        android:theme="@style/n"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.contact_selector.activity.ContactSelectActivity"
        android:theme="@style/n"
        android:label="@string/pf"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustPan" />
    <activity
        android:name="com.netease.nim.uikit.ait.selector.AitContactSelectorActivity"
        android:theme="@style/n"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.netease.nim.uikit.common.media.picker.activity.PickImageActivity"
        android:theme="@style/i6"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.netease.nim.uikit.common.media.picker.activity.CropImageActivity"
        android:theme="@style/n"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.netease.nim.uikit.common.media.picker.activity.PickerAlbumPreviewActivity"
        android:theme="@style/i1"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.netease.nim.uikit.common.media.picker.activity.PreviewImageFromLocalActivity"
        android:theme="@style/n"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.common.media.picker.activity.PreviewImageFromCameraActivity"
        android:theme="@style/i1"
        android:label="@string/a3q"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.session.activity.CaptureVideoActivity"
        android:theme="@style/n"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.session.activity.WatchVideoActivity"
        android:theme="@style/h4"
        android:label="@string/bgp"
        android:configChanges="keyboardHidden|orientation|screenSize" />
    <activity
        android:name="com.netease.nim.uikit.session.activity.WatchMessagePictureActivity"
        android:theme="@style/i1"
        android:configChanges="keyboardHidden" />
    <provider
        android:name="com.netease.nim.uikit.common.media.picker.model.GenericFileProvider"
        android:exported="false"
        android:authorities="com.dika.mobile.generic.file.provider"
        android:grantUriPermissions="true">
      <meta-data android:name="android.support.FILE_PROVIDER_PATHS" android:resource="@xml/g" />
    </provider>
    <activity
        android:name="com.tongdaxing.xchat_core.photo.SystemPhotoSelectionActivity"
        android:theme="@style/ky"
        android:exported="false" />
    <meta-data android:name="com.huawei.hms.client.appid" android:value="appid=106785379" />
    <meta-data android:name="com.huawei.hms.client.cpid" android:value="cpid=30086000596310428" />
    <service
        android:name="com.google.android.gms.metadata.ModuleDependencies"
        android:enabled="false"
        android:exported="false">
      <intent-filter>
        <action android:name="com.google.android.gms.metadata.MODULE_DEPENDENCIES" />
      </intent-filter>
      <meta-data android:name="photopicker_activity:0:required" android:value="" />
    </service>
    <activity
        android:name="com.tongdaxing.erban.libcommon.pictureselector.SystemPhotoPickerActivity"
        android:theme="@style/ky"
        android:exported="false" />
    <provider
        android:name="com.luck.picture.lib.basic.PictureFileProvider"
        android:exported="false"
        android:authorities="com.dika.mobile.luckProvider"
        android:grantUriPermissions="true">
      <meta-data android:name="android.support.FILE_PROVIDER_PATHS" android:resource="@xml/h" />
    </provider>
    <service
        android:name="com.luck.picture.lib.service.ForegroundService"
        android:enabled="true"
        android:foregroundServiceType="0x8" />
    <activity
        android:name="com.luck.picture.lib.basic.PictureSelectorSupporterActivity"
        android:theme="@style/ch"
        android:configChanges="keyboardHidden|orientation|screenSize" />
    <activity
        android:name="com.luck.picture.lib.basic.PictureSelectorTransparentActivity"
        android:theme="@style/ia"
        android:configChanges="keyboardHidden|orientation|screenSize" />
    <activity
        android:name="com.yalantis.ucrop.UCropActivity"
        android:theme="@style/p8"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation|screenSize" />
    <activity
        android:name="com.yalantis.ucrop.UCropMultipleActivity"
        android:theme="@style/p8"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation|screenSize" />
    <service
        android:name="com.google.firebase.components.ComponentDiscoveryService"
        android:exported="false"
        android:directBootAware="true">
      <meta-data android:name="com.google.firebase.components:com.google.firebase.crashlytics.FirebaseCrashlyticsKtxRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.crashlytics.CrashlyticsRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.perf.FirebasePerfKtxRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.perf.FirebasePerfRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.sessions.FirebaseSessionsRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.messaging.FirebaseMessagingKtxRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.messaging.FirebaseMessagingRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.remoteconfig.FirebaseRemoteConfigKtxRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.remoteconfig.RemoteConfigRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.installations.FirebaseInstallationsKtxRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.installations.FirebaseInstallationsRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.auth.ktx.FirebaseAuthLegacyRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.appcheck.playintegrity.FirebaseAppCheckPlayIntegrityRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.auth.FirebaseAuthRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.appcheck.FirebaseAppCheckKtxRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.appcheck.FirebaseAppCheckRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.ktx.FirebaseCommonLegacyRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.FirebaseCommonKtxRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.datatransport.TransportRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.abt.component.AbtRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
    </service>
    <service
        android:name="com.google.firebase.sessions.SessionLifecycleService"
        android:enabled="false"
        android:exported="false" />
    <receiver
        android:name="com.google.firebase.iid.FirebaseInstanceIdReceiver"
        android:permission="com.google.android.c2dm.permission.SEND"
        android:exported="true">
      <intent-filter>
        <action android:name="com.google.android.c2dm.intent.RECEIVE" />
      </intent-filter>
      <meta-data android:name="com.google.android.gms.cloudmessaging.FINISHED_AFTER_HANDLED" android:value="true" />
    </receiver>
    <service
        android:name="com.google.firebase.messaging.FirebaseMessagingService"
        android:exported="false"
        android:directBootAware="true">
      <intent-filter android:priority="-500">
        <action android:name="com.google.firebase.MESSAGING_EVENT" />
      </intent-filter>
    </service>
    <activity
        android:name="com.google.firebase.auth.internal.GenericIdpActivity"
        android:theme="@android:style/Theme.Translucent.NoTitleBar"
        android:exported="true"
        android:excludeFromRecents="true"
        android:launchMode="singleTask">
      <intent-filter>
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data
            android:scheme="genericidp"
            android:host="firebase.auth"
            android:path="/" />
      </intent-filter>
    </activity>
    <activity
        android:name="com.google.firebase.auth.internal.RecaptchaActivity"
        android:theme="@android:style/Theme.Translucent.NoTitleBar"
        android:exported="true"
        android:excludeFromRecents="true"
        android:launchMode="singleTask">
      <intent-filter>
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data
            android:scheme="recaptcha"
            android:host="firebase.auth"
            android:path="/" />
      </intent-filter>
    </activity>
    <provider
        android:name="com.google.firebase.provider.FirebaseInitProvider"
        android:exported="false"
        android:authorities="com.dika.mobile.firebaseinitprovider"
        android:initOrder="100"
        android:directBootAware="true" />
    <meta-data android:name="com.google.android.play.billingclient.version" android:value="8.3.0" />
    <activity
        android:name="com.android.billingclient.api.ProxyBillingActivity"
        android:theme="@android:style/Theme.Translucent.NoTitleBar"
        android:exported="false"
        android:configChanges="keyboard|keyboardHidden|orientation|screenLayout|screenSize" />
    <activity
        android:name="com.android.bill
<!-- remaining SDK tags truncated; see gradle-scaffold/app/src/main/AndroidManifest.xml -->
</manifest>
```

## 3. Gradle `app/build.gradle.kts` & `libs.versions.toml`
```kotlin
        plugins {
            id("com.android.application")
            id("org.jetbrains.kotlin.android")
        }

        android {
            namespace = "com.dika.mobile"
            compileSdk = 36

            defaultConfig {
                applicationId = "com.dika.mobile"
                minSdk = 24
                targetSdk = 36
                versionCode = 1010100
                versionName = "1.1.1.0"
                multiDexEnabled = true
            }

            buildFeatures {
                viewBinding = true
                dataBinding = true
            }

            packaging {
                resources {
                    excludes += listOf("/META-INF/{AL2.0,LGPL2.1}")
                }
            }

            sourceSets {
                getByName("main") {
                    jniLibs.srcDirs("src/main/jniLibs")
                }
            }

            compileOptions {
                sourceCompatibility = JavaVersion.VERSION_17
                targetCompatibility = JavaVersion.VERSION_17
            }
            kotlinOptions {
                jvmTarget = "17"
            }
        }

        dependencies {
            implementation("androidx.core:core-ktx:1.13.1")
implementation("androidx.appcompat:appcompat:1.7.1")
implementation("com.google.android.material:material:1.6.1")
implementation("androidx.constraintlayout:constraintlayout:2.2.0-alpha13")
implementation("androidx.recyclerview:recyclerview:1.4.0")
implementation("androidx.viewpager2:viewpager2:1.1.0")
implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.9.4")
implementation("androidx.room:room-runtime:2.7.0")
implementation("androidx.work:work-runtime-ktx:2.11.2")
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
implementation("com.squareup.okhttp3:okhttp:4.12.0")
implementation("com.squareup.retrofit2:retrofit:2.11.0")
implementation("com.google.code.gson:gson:2.11.0")
implementation("com.airbnb.android:lottie:6.6.0")
implementation("com.tencent:mmkv:1.3.9")
implementation(platform("com.google.firebase:firebase-bom:33.7.0"))
implementation("com.google.firebase:firebase-analytics")
implementation("androidx.multidex:multidex:2.0.1")
        }

        tasks.register("unpackFullResourcesIfPresent") {
            val archive = file("src/main/full-resources-archive.zip")
            if (archive.exists()) {
                doLast {
                    copy {
                        from(zipTree(archive))
                        into(file("src/main"))
                    }
                }
            }
        }
        tasks.named("preBuild") { dependsOn("unpackFullResourcesIfPresent") }

```
```toml
# Auto-generated Gradle Version Catalog (recovered from META-INF/*.version & JADX)
# Kotlin bytecode / @Metadata detected
# Detected META-INF library versions:
# androidx.activity:activity = 1.8.0
# androidx.activity:activity-ktx = 1.8.0
# androidx.annotation:annotation-experimental = 1.4.1
# androidx.appcompat:appcompat = 1.7.1
# androidx.appcompat:appcompat-resources = 1.7.1
# androidx.asynclayoutinflater:asynclayoutinflater = 1.0.0
# androidx.browser:browser = 1.4.0
# androidx.cardview:cardview = 1.0.0
# androidx.constraintlayout:constraintlayout = 2.2.0-alpha13
# androidx.coordinatorlayout:coordinatorlayout = 1.1.0
# androidx.core:core = 1.13.1
# androidx.core:core-ktx = 1.13.1
# androidx.core:core-splashscreen = 1.2.0
# androidx.core:core-viewtree = 1.0.0
# androidx.credentials:credentials = 1.2.0-rc01
# androidx.credentials:credentials-play-services-auth = 1.2.0-rc01
# androidx.cursoradapter:cursoradapter = 1.0.0
# androidx.customview:customview = 1.1.0
# androidx.customview:customview-poolingcontainer = 1.0.0
# androidx.databinding:baseAdapters = 8.10.1
# androidx.databinding:databindingKtx = 8.10.1
# androidx.databinding:library = 8.10.1
# androidx.databinding:viewbinding = 8.10.1
# androidx.datastore:datastore = 1.1.7
# androidx.datastore:datastore-core = 1.1.7
# androidx.datastore:datastore-preferences = 1.1.7
# androidx.datastore:datastore-preferences-core = 1.1.7
# androidx.documentfile:documentfile = 1.0.0
# androidx.drawerlayout:drawerlayout = 1.1.1
# androidx.dynamicanimation:dynamicanimation = 1.0.0
# androidx.emoji2:emoji2 = 1.3.0
# androidx.emoji2:emoji2-views-helper = 1.3.0
# androidx.exifinterface:exifinterface = 1.3.6
# androidx.fragment:fragment = 1.5.5
# androidx.fragment:fragment-ktx = 1.5.5
# androidx.interpolator:interpolator = 1.0.0
# androidx.legacy:legacy-support-core-ui = 1.0.0
# androidx.legacy:legacy-support-core-utils = 1.0.0
# androidx.legacy:legacy-support-v4 = 1.0.0
# androidx.lifecycle:lifecycle-extensions = 2.1.0
# androidx.lifecycle:lifecycle-livedata = 2.9.4
# androidx.lifecycle:lifecycle-livedata-core = 2.9.4
# androidx.lifecycle:lifecycle-livedata-core-ktx = 2.9.4
# androidx.lifecycle:lifecycle-process = 2.9.4
# androidx.lifecycle:lifecycle-runtime = 2.9.4
# androidx.lifecycle:lifecycle-runtime-ktx = 2.9.4
# androidx.lifecycle:lifecycle-service = 2.9.4
# androidx.lifecycle:lifecycle-viewmodel = 2.9.4
# androidx.lifecycle:lifecycle-viewmodel-ktx = 2.9.4
# androidx.lifecycle:lifecycle-viewmodel-savedstate = 2.9.4

[versions]
agp = "8.7.3"
kotlin = "2.0.21"
coreKtx = "1.13.1"
appcompat = "1.7.1"
material = "1.6.1"
constraintlayout = "2.2.0-alpha13"
recyclerview = "1.4.0"
viewpager2 = "1.1.0"
lifecycle = "2.9.4"
room = "2.7.0"
work = "2.11.2"
coroutines = "1.9.0"
okhttp = "4.12.0"
retrofit = "2.11.0"
gson = "2.11.0"
lottie = "6.6.0"
agora = "4.4.1"
appsflyer = "6.15.2"
mmkv = "1.3.9"

[libraries]
androidx-core-ktx = { group = "androidx.core", name = "core-ktx", version.ref = "coreKtx" }
androidx-appcompat = { group = "androidx.appcompat", name = "appcompat", version.ref = "appcompat" }
material = { group = "com.google.android.material", name = "material", version.ref = "material" }
constraintlayout = { group = "androidx.constraintlayout", name = "constraintlayout", version.ref = "constraintlayout" }
recyclerview = { group = "androidx.recyclerview", name = "recyclerview", version.ref = "recyclerview" }
viewpager2 = { group = "androidx.viewpager2", name = "viewpager2", version.ref = "viewpager2" }
lifecycle = { group = "androidx.lifecycle", name = "lifecycle-runtime-ktx", version.ref = "lifecycle" }
room = { group = "androidx.room", name = "room-runtime", version.ref = "room" }
work = { group = "androidx.work", name = "work-runtime-ktx", version.ref = "work" }
coroutines = { group = "org.jetbrains.kotlinx", name = "kotlinx-coroutines-android", version.ref = "coroutines" }
okhttp = { group = "com.squareup.okhttp3", name = "okhttp", version.ref = "okhttp" }
retrofit = { group = "com.squareup.retrofit2", name = "retrofit", version.ref = "retrofit" }
gson = { group = "com.google.code.gson", name = "gson", version.ref = "gson" }
lottie = { group = "com.airbnb.android", name = "lottie", version.ref = "lottie" }
agora-rtc = { group = "io.agora.rtc", name = "full-sdk", version.ref = "agora" }
appsflyer = { group = "com.appsflyer", name = "af-android-sdk", version.ref = "appsflyer" }
mmkv = { group = "com.tencent", name = "mmkv", version.ref = "mmkv" }

[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
kotlin-android = { id = "org.jetbrains.kotlin.android", version.ref = "kotlin" }

```
