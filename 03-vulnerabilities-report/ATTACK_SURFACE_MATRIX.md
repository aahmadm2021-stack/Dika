# Attack Surface & ADB Verification Matrix — com.dika.mobile

- **Exported Non-Launcher Components**: 14
- **Unprotected (Missing android:permission)**: 8
- **Custom Deep-Link URIs**: 7
- **WebView JS Bridges**: 1

## 1. Exported Component Surface Table
| Risk | Type | Component | Permission | Deep Links / Actions |
| --- | --- | --- | --- | --- |
| HIGH | `service` | `com.netease.nimlib.mixpush.fcm.FCMTokenService` | `(none)` | `com.google.firebase.INSTANCE_ID_EVENT` |
| HIGH | `receiver` | `com.appsflyer.MultipleInstallBroadcastReceiver` | `(none)` | `com.android.vending.INSTALL_REFERRER` |
| LOW | `service` | `com.netease.nimlib.job.NIMJobService` | `android.permission.BIND_JOB_SERVICE` | - |
| HIGH | `activity` | `com.dika.mobile.room.gift.activity.SendGiftActivity` | `(none)` | `com.dika.mobile.ui.EmptyActivity`, `android.intent.action.VIEW` |
| HIGH | `activity` | `com.dika.mobile.ui.RoomNotificationActivity` | `(none)` | `com.dika.mobile.ui.EmptyActivity`, `android.intent.action.VIEW` |
| HIGH | `activity` | `com.dika.mobile.ui.launch.activity.SplashActivity` | `(none)` | `juxiao://*/`, `https://dikalive.app/`, `https://*/`, `https://res.dikalive.com/front/share/share.html`, `https://dika.vchat-onlie.com/front/share/share.html` |
| HIGH | `activity` | `com.dika.mobile.ui.wallet.activity.WalletHalfScreenActivity` | `(none)` | `com.dika.mobile.ui.EmptyActivity`, `android.intent.action.VIEW` |
| LOW | `receiver` | `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `com.google.android.c2dm.permission.SEND` | `com.google.android.c2dm.intent.RECEIVE` |
| HIGH | `activity` | `com.google.firebase.auth.internal.GenericIdpActivity` | `(none)` | `genericidp://firebase.auth/` |
| HIGH | `activity` | `com.google.firebase.auth.internal.RecaptchaActivity` | `(none)` | `recaptcha://firebase.auth/` |
| LOW | `service` | `com.google.android.gms.auth.api.signin.RevocationBoundService` | `com.google.android.gms.auth.api.signin.permission.REVOCATION_NOTIFICATION` | - |
| LOW | `service` | `androidx.work.impl.background.systemjob.SystemJobService` | `android.permission.BIND_JOB_SERVICE` | - |
| LOW | `receiver` | `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `android.permission.DUMP` | `androidx.work.diagnostics.REQUEST_DIAGNOSTICS` |
| LOW | `receiver` | `androidx.profileinstaller.ProfileInstallReceiver` | `android.permission.DUMP` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE` |

## 2. Ready-to-Run ADB Verification Commands
### 1. [HIGH] `service` — `com.netease.nimlib.mixpush.fcm.FCMTokenService`
- **Permission**: `(none)`
```bash
adb shell am startservice -n "com.dika.mobile/com.netease.nimlib.mixpush.fcm.FCMTokenService" -a "com.google.firebase.INSTANCE_ID_EVENT"
```

### 2. [HIGH] `receiver` — `com.appsflyer.MultipleInstallBroadcastReceiver`
- **Permission**: `(none)`
```bash
adb shell am broadcast -n "com.dika.mobile/com.appsflyer.MultipleInstallBroadcastReceiver" -a "com.android.vending.INSTALL_REFERRER"
```

### 3. [LOW] `service` — `com.netease.nimlib.job.NIMJobService`
- **Permission**: `android.permission.BIND_JOB_SERVICE`
```bash
adb shell am startservice -n "com.dika.mobile/com.netease.nimlib.job.NIMJobService"
```

### 4. [HIGH] `activity` — `com.dika.mobile.room.gift.activity.SendGiftActivity`
- **Permission**: `(none)`
```bash
adb shell am start -n "com.dika.mobile/com.dika.mobile.room.gift.activity.SendGiftActivity"
```

### 5. [HIGH] `activity` — `com.dika.mobile.ui.RoomNotificationActivity`
- **Permission**: `(none)`
```bash
adb shell am start -n "com.dika.mobile/com.dika.mobile.ui.RoomNotificationActivity"
```

### 6. [HIGH] `activity` — `com.dika.mobile.ui.launch.activity.SplashActivity`
- **Permission**: `(none)`
```bash
adb shell am start -W -a android.intent.action.VIEW -d "juxiao://test/" "com.dika.mobile"
```

### 7. [HIGH] `activity` — `com.dika.mobile.ui.wallet.activity.WalletHalfScreenActivity`
- **Permission**: `(none)`
```bash
adb shell am start -n "com.dika.mobile/com.dika.mobile.ui.wallet.activity.WalletHalfScreenActivity"
```

### 8. [LOW] `receiver` — `com.google.firebase.iid.FirebaseInstanceIdReceiver`
- **Permission**: `com.google.android.c2dm.permission.SEND`
```bash
adb shell am broadcast -n "com.dika.mobile/com.google.firebase.iid.FirebaseInstanceIdReceiver" -a "com.google.android.c2dm.intent.RECEIVE"
```

### 9. [HIGH] `activity` — `com.google.firebase.auth.internal.GenericIdpActivity`
- **Permission**: `(none)`
```bash
adb shell am start -W -a android.intent.action.VIEW -d "genericidp://firebase.auth/" "com.dika.mobile"
```

### 10. [HIGH] `activity` — `com.google.firebase.auth.internal.RecaptchaActivity`
- **Permission**: `(none)`
```bash
adb shell am start -W -a android.intent.action.VIEW -d "recaptcha://firebase.auth/" "com.dika.mobile"
```

### 11. [LOW] `service` — `com.google.android.gms.auth.api.signin.RevocationBoundService`
- **Permission**: `com.google.android.gms.auth.api.signin.permission.REVOCATION_NOTIFICATION`
```bash
adb shell am startservice -n "com.dika.mobile/com.google.android.gms.auth.api.signin.RevocationBoundService"
```

### 12. [LOW] `service` — `androidx.work.impl.background.systemjob.SystemJobService`
- **Permission**: `android.permission.BIND_JOB_SERVICE`
```bash
adb shell am startservice -n "com.dika.mobile/androidx.work.impl.background.systemjob.SystemJobService"
```

### 13. [LOW] `receiver` — `androidx.work.impl.diagnostics.DiagnosticsReceiver`
- **Permission**: `android.permission.DUMP`
```bash
adb shell am broadcast -n "com.dika.mobile/androidx.work.impl.diagnostics.DiagnosticsReceiver" -a "androidx.work.diagnostics.REQUEST_DIAGNOSTICS"
```

### 14. [LOW] `receiver` — `androidx.profileinstaller.ProfileInstallReceiver`
- **Permission**: `android.permission.DUMP`
```bash
adb shell am broadcast -n "com.dika.mobile/androidx.profileinstaller.ProfileInstallReceiver" -a "androidx.profileinstaller.action.INSTALL_PROFILE"
```

## 3. Exposed WebView `@JavascriptInterface` Bridges
- `com/dika/mobile/room/dialog/C١٦٠٧.java`: `window.androidJsObj` -> `new C١٧١٠(this)`
