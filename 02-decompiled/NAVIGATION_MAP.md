# خريطة المانيفست والشاشات وإعداداتها الكاملة والتنقل — com.dika.mobile

- **شاشة البداية (Launcher Activity)**: `com.dika.mobile.ui.launch.activity.SplashActivity`
- **Application Class**: `com.pairip.application.Application`
- **App Theme الافتراضي**: `@style/i3`

## 1. الصلاحيات (55)
- `android.permission.INTERNET`
- `android.permission.CHANGE_NETWORK_STATE`
- `android.permission.ACCESS_NETWORK_STATE`
- `android.permission.ACCESS_WIFI_STATE`
- `android.permission.NFC`
- `android.permission.MANAGE_ACCOUNTS`
- `android.permission.GET_ACCOUNTS`
- `android.permission.SYSTEM_ALERT_WINDOW`
- `android.permission.GET_TASKS`
- `android.permission.CHANGE_WIFI_STATE`
- `android.permission.WAKE_LOCK`
- `android.permission.RECEIVE_BOOT_COMPLETED`
- `android.permission.FLASHLIGHT`
- `android.permission.VIBRATE`
- `android.permission.READ_EXTERNAL_STORAGE`
- `android.permission.READ_MEDIA_AUDIO`
- `android.permission.WRITE_EXTERNAL_STORAGE`
- `android.permission.CAMERA`
- `android.permission.RECORD_AUDIO`
- `android.permission.READ_PHONE_STATE`
- `android.permission.BLUETOOTH`
- `android.permission.BLUETOOTH_ADMIN`
- `android.permission.BLUETOOTH_SCAN`
- `android.permission.BLUETOOTH_ADVERTISE`
- `android.permission.BLUETOOTH_CONNECT`
- `android.permission.MODIFY_AUDIO_SETTINGS`
- `android.permission.BROADCAST_STICKY`
- `android.permission.FOREGROUND_SERVICE`
- `android.permission.POST_NOTIFICATIONS`
- `android.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK`
- `com.google.android.gms.permission.AD_ID`
- `com.google.android.c2dm.permission.RECEIVE`
- `com.android.vending.BILLING`
- `com.samsung.android.mapsagent.permission.READ_APP_INFO`
- `com.huawei.appmarket.service.commondata.permission.GET_COMMON_DATA`
- `com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE`
- `com.dika.mobile.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.google.android.providers.gsf.permission.READ_GSERVICES`
- `com.sec.android.provider.badge.permission.READ`
- `com.sec.android.provider.badge.permission.WRITE`
- `com.htc.launcher.permission.READ_SETTINGS`
- `com.htc.launcher.permission.UPDATE_SHORTCUT`
- `com.sonyericsson.home.permission.BROADCAST_BADGE`
- `com.sonymobile.home.permission.PROVIDER_INSERT_BADGE`
- `com.anddoes.launcher.permission.UPDATE_COUNT`
- `com.majeur.launcher.permission.UPDATE_BADGE`
- `com.huawei.android.launcher.permission.CHANGE_BADGE`
- `com.huawei.android.launcher.permission.READ_SETTINGS`
- `com.huawei.android.launcher.permission.WRITE_SETTINGS`
- `android.permission.READ_APP_BADGE`
- `com.oppo.launcher.permission.READ_SETTINGS`
- `com.oppo.launcher.permission.WRITE_SETTINGS`
- `me.everything.badger.permission.BADGE_COUNT_READ`
- `me.everything.badger.permission.BADGE_COUNT_WRITE`
- `com.android.vending.CHECK_LICENSE`

## 2. الشاشات وإعدادات المانيفست الكاملة (Activities — 114)
| الشاشة (Activity) | Theme | LaunchMode | Orientation | SoftInput | ConfigChanges | Exported | DeepLinks |
| --- | --- | --- | --- | --- | --- | --- | --- |
| `com.dika.mobile.ui.launch.activity.SplashActivity` **(LAUNCHER)** | `@style/kv` | standard | portrait | - | - | true | juxiao://, https://dikalive.app, https://, https://res.dikalive.com/front/share/share.html, https://dika.vchat-onlie.com/front/share/share.html |
| `com.dika.mobile.room.RoomFrameActivity` | `@style/i7` | singleTask | portrait | stateHidden|adjustResize | orientation|screenLayout|screenSize|smallestScreenSize | default | - |
| `com.dika.mobile.room.audio.activity.MusicPlayerListActivity` | `@style/i1` | standard | portrait | - | - | default | - |
| `com.dika.mobile.room.audio.activity.ScanLocalMusicListActivity` | `@style/i1` | standard | portrait | - | - | default | - |
| `com.dika.mobile.room.avroom.activity.AudioRoomBlackListActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.room.avroom.activity.CustomRoomBackgroundActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.room.avroom.activity.RoomChoosePhotoActivity` | `@style/i6` | standard | portrait | - | - | default | - |
| `com.dika.mobile.room.avroom.activity.RoomFinishedActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.room.avroom.activity.RoomInviteActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.room.avroom.activity.RoomLevelRecordActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.room.avroom.activity.RoomManagerListActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.room.avroom.activity.RoomPersonalChatDialog` | `@style/is` | singleTask | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.dika.mobile.room.avroom.activity.RoomPlayTipActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.room.avroom.activity.RoomSelectBackgroundActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.room.avroom.activity.RoomSettingsActivity` | `@style/i2` | standard | portrait | - | - | default | - |
| `com.dika.mobile.room.avroom.activity.RoomSettingsByAudienceActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.room.avroom.activity.RoomTopicActivity` | `@style/i7` | singleTop | portrait | - | - | default | - |
| `com.dika.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.room.avroom.activity.redpackage.RoomLuckyBagRecordActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.room.gift.activity.SendGiftActivity` | `@style/o` | standard | unspecified | - | keyboardHidden|orientation|screenSize | true | - |
| `com.dika.mobile.ui.BiuniqueGuideActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.MainActivity` | `@style/i7` | singleTask | portrait | adjustPan | keyboardHidden|orientation|screenSize | default | - |
| `com.dika.mobile.ui.RoomNotificationActivity` | `@style/o` | standard | unspecified | - | keyboardHidden|orientation|screenSize | true | - |
| `com.dika.mobile.ui.ThemePreViewActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.example.DebugToolActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.example.lazyFragment.DebugLazyFragmentActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.example.verify.VerificationLoginAuthDebugActivity` | `@style/i7` | singleTask | portrait | - | - | default | - |
| `com.dika.mobile.ui.find.activity.FindExerciseActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.find.activity.GiftBroadcastListActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.find.activity.GiftBroadcastRecordListActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.home.activity.RankListActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.launch.activity.NimMiddleProcessActivity` | `@style/i3` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.login.activity.CompleteInfoActivity` | `@style/i7` | singleTask | portrait | - | - | default | - |
| `com.dika.mobile.ui.login.activity.ForgetPasswordActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.login.activity.LoginActivity` | `@style/i7` | singleTask | portrait | - | - | default | - |
| `com.dika.mobile.ui.login.activity.PasswordLoginActivity` | `@style/i7` | singleTask | portrait | - | - | default | - |
| `com.dika.mobile.ui.login.activity.SelectCountryActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.login.activity.VerificationLoginAuthActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.bills.activity.BillsActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.setting.activity.AboutActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.setting.activity.FeedbackActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.setting.activity.LanguageActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.setting.activity.ResetBindPhoneActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.setting.activity.ResetPwdActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.setting.activity.SettingActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.setting.activity.TestDomainActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.setting.activity.TestHelperActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.shopping.activity.DressUpMallActivity` | `@style/he` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.shopping.activity.DressUpMallBackpackActivity` | `@style/hd` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.user.activity.GiftWallStateEditActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.user.activity.InvitationDivisionActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.user.activity.InvitationPeopleActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.user.activity.MedalListActivity` | `@style/hy` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.user.activity.ModifyUserInfoActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.user.activity.MyRelationshipChangeActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.user.activity.MyRelationshipListActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.user.activity.ShareToFansActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.user.activity.ShareToFriendsActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.user.activity.UserInfoActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.user.activity.UserInfoModifyActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.user.activity.UserInvitationActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.user.activity.UserJoinAgencyActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.user.activity.WatchLiveListActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.me.wallet.activity.BinderPhoneActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.message.activity.AttentionListActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.message.activity.BlackListActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.message.activity.FansListActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.message.activity.FriendsListActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.message.activity.MessageSettingActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.message.activity.VisitorsListActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.rank.activity.RankingChatListActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.rank.activity.VideoRankListActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.search.SearchActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.wallet.activity.WalletActivity` | `@style/i7` | standard | portrait | - | - | default | - |
| `com.dika.mobile.ui.wallet.activity.WalletHalfScreenActivity` | `@style/uc` | standard | unspecified | - | keyboardHidden|orientation|screenSize | true | - |
| `com.dika.mobile.ui.web.activity.CommonWebViewActivity` | `@style/i7` | standard | portrait | adjustPan | keyboardHidden|screenSize | default | - |
| `com.android.billingclient.api.ProxyBillingActivity` | `@android:style/Theme.Translucent.NoTitleBar` | standard | unspecified | - | keyboard|keyboardHidden|orientation|screenLayout|screenSize | false | - |
| `com.android.billingclient.api.ProxyBillingActivityV2` | `@android:style/Theme.Translucent.NoTitleBar` | standard | unspecified | - | keyboard|keyboardHidden|orientation|screenLayout|screenSize | false | - |
| `com.blankj.utilcode.util.UtilsTransActivity` | `@style/a` | standard | unspecified | stateAlwaysHidden | keyboardHidden|orientation|screenSize | false | - |
| `com.blankj.utilcode.util.UtilsTransActivity4MainProcess` | `@style/a` | standard | unspecified | stateAlwaysHidden | keyboardHidden|orientation|screenSize | false | - |
| `com.jakewharton.processphoenix.ProcessPhoenix` | `@android:style/Theme.Translucent.NoTitleBar` | standard | unspecified | - | - | false | - |
| `com.luck.picture.lib.basic.PictureSelectorSupporterActivity` | `@style/ch` | standard | unspecified | - | keyboardHidden|orientation|screenSize | default | - |
| `com.luck.picture.lib.basic.PictureSelectorTransparentActivity` | `@style/ia` | standard | unspecified | - | keyboardHidden|orientation|screenSize | default | - |
| `com.netease.nim.uikit.ait.selector.AitContactSelectorActivity` | `@style/n` | standard | portrait | - | - | default | - |
| `com.netease.nim.uikit.common.media.picker.activity.CropImageActivity` | `@style/n` | standard | portrait | - | - | default | - |
| `com.netease.nim.uikit.common.media.picker.activity.PickImageActivity` | `@style/i6` | standard | portrait | - | - | default | - |
| `com.netease.nim.uikit.common.media.picker.activity.PickerAlbumPreviewActivity` | `@style/i1` | standard | portrait | - | - | default | - |
| `com.netease.nim.uikit.common.media.picker.activity.PreviewImageFromCameraActivity` | `@style/i1` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.common.media.picker.activity.PreviewImageFromLocalActivity` | `@style/n` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.contact_selector.activity.ContactSelectActivity` | `@style/n` | standard | portrait | stateHidden|adjustPan | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.session.activity.CaptureVideoActivity` | `@style/n` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.session.activity.PersonalChatActivity` | `@style/m` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.session.activity.WatchMessagePictureActivity` | `@style/i1` | standard | unspecified | - | keyboardHidden | default | - |
| `com.netease.nim.uikit.session.activity.WatchVideoActivity` | `@style/h4` | standard | unspecified | - | keyboardHidden|orientation|screenSize | default | - |
| `com.netease.nim.uikit.team.activity.AdvancedTeamAnnounceActivity` | `@style/n` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.team.activity.AdvancedTeamCreateAnnounceActivity` | `@style/n` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.team.activity.AdvancedTeamInfoActivity` | `@style/n` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.team.activity.AdvancedTeamMemberActivity` | `@style/n` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.team.activity.AdvancedTeamMemberInfoActivity` | `@style/n` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.team.activity.AdvancedTeamNicknameActivity` | `@style/n` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.team.activity.NormalTeamInfoActivity` | `@style/n` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.team.activity.TeamPropertySettingActivity` | `@style/n` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.pairip.licensecheck.LicenseActivity` | `@style/i3` | standard | unspecified | - | - | false | - |
| `com.tongdaxing.erban.libcommon.pictureselector.SystemPhotoPickerActivity` | `@style/ky` | standard | unspecified | - | - | false | - |
| `com.tongdaxing.xchat_core.photo.SystemPhotoSelectionActivity` | `@style/ky` | standard | unspecified | - | - | false | - |
| `com.yalantis.ucrop.UCropActivity` | `@style/p8` | standard | portrait | - | keyboardHidden|orientation|screenSize | default | - |
| `com.yalantis.ucrop.UCropMultipleActivity` | `@style/p8` | standard | portrait | - | keyboardHidden|orientation|screenSize | default | - |
| `androidx.credentials.playservices.HiddenActivity` | `@style/pf` | standard | unspecified | - | keyboardHidden|orientation|screenLayout|screenSize | false | - |
| `com.google.android.gms.auth.api.signin.internal.SignInHubActivity` | `@android:style/Theme.Translucent.NoTitleBar` | standard | unspecified | - | - | false | - |
| `com.google.android.gms.common.api.GoogleApiActivity` | `@android:style/Theme.Translucent.NoTitleBar` | standard | unspecified | - | - | false | - |
| `com.google.android.play.core.common.PlayCoreDialogWrapperActivity` | `@style/rf` | standard | unspecified | - | - | false | - |
| `com.google.firebase.auth.internal.GenericIdpActivity` | `@android:style/Theme.Translucent.NoTitleBar` | singleTask | unspecified | - | - | true | genericidp://firebase.auth/ |
| `com.google.firebase.auth.internal.RecaptchaActivity` | `@android:style/Theme.Translucent.NoTitleBar` | singleTask | unspecified | - | - | true | recaptcha://firebase.auth/ |

## 3. هيكل احتواء الشاشات (Parent Activity -> Tabs / Child Fragments -> Dialogs)
- **`MainActivity`** *(Root Tab Shell)*
  - Hosted Tabs / Child Fragments: `LivePagerFragment`, `MessageListFragment`, `MineFragment`
- **`RoomFrameActivity`**
  - Hosted Tabs / Child Fragments: `LivePreviewFragment`, `AudioRoomDetailFragment`, `VideoRoomMasterDetailFragment`, `VideoRoomSlaveDetailFragment`, `VideoRoomMasterMultiDetailFragment`, `VideoRoomSlaveMultiDetailFragment`, `VideoRoomMasterBiuniqueDetailFragment`, `VideoRoomSlaveBiuniqueDetailFragment`
- **`ThemePreViewActivity`**
  - Hosted Tabs / Child Fragments: `LivePagerFragment`, `MessageListFragment`, `MineFragment`
- **`UserInfoActivity`**
  - Hosted Tabs / Child Fragments: `UserInfoMedalListFragment`, `UserInfoDressUpListFragment`, `UserInfoGiftListFragment`
- **`BillsActivity`**
  - Hosted Tabs / Child Fragments: `BillBaseMvpFragment`
- **`MedalListActivity`**
  - Hosted Tabs / Child Fragments: `MedalListFragment`
- **`RankingChatListActivity`**
  - Hosted Tabs / Child Fragments: `RankingChatListFragment`
- **`SystemPhotoSelectionActivity`**
  - Hosted Tabs / Child Fragments: `SelectionFragment`
- **`VisitorsListActivity`**
  - Hosted Tabs / Child Fragments: `VisitorsListFragment`
- **`RoomSettingsActivity`**
  - Owned Dialogs / BottomSheets: `MultiMicroApplySettingsDialog`
- **`SendGiftActivity`**
  - Owned Dialogs / BottomSheets: `LuckyDrawDialog`
- **`LivePagerFragment`**
  - Hosted Tabs / Child Fragments: `LivePagerNationStreamFragment`, `LivePagerAttentionStreamFragment`, `LivePagerTagStreamFragment`, `LiveSubPagerFragment`
- **`AudioRoomDetailFragment`**
  - Hosted Tabs / Child Fragments: `AudioPkCreatePkDialogFragment`
  - Owned Dialogs / BottomSheets: `AudioPkCreatePkDialogFragment`, `AudioPkInvitedUserDialog`, `RoomModelMusicModeDialog`, `MovieListDialog`, `AudioPkMatchWaitingDialog`, `RoomModeMusicListDialog`, `MultiMicroApplySettingsDialog`, `AudioPkInviteFriendsListDialog`
- **`LiveSubPagerFragment`**
  - Hosted Tabs / Child Fragments: `LivePagerSubRoomListFragment`
- **`PersonalChatFragment`**
  - Hosted Tabs / Child Fragments: `MessageFragment`
- **`AudioPkCreatePkDialogFragment`**
  - Owned Dialogs / BottomSheets: `AudioPkRankDialog`
- **`BillBaseMvpFragment`**
  - Owned Dialogs / BottomSheets: `BillFilterPopupItemAdapter`
- **`DressUpMallItemFragment`**
  - Owned Dialogs / BottomSheets: `DressUpPreviewUserInfoDialog`
- **`LivePreviewFragment`**
  - Owned Dialogs / BottomSheets: `RoomSelectBackgroundDialog`
- **`MedalListFragment`**
  - Owned Dialogs / BottomSheets: `MedalInfoDetailDialog`
- **`MessageListFragment`**
  - Owned Dialogs / BottomSheets: `CustomAlertDialog`
- **`UserInfoMedalListFragment`**
  - Owned Dialogs / BottomSheets: `MedalInfoDetailDialog`
- **`VideoRoomMasterDetailFragment`**
  - Owned Dialogs / BottomSheets: `PaidLiveListDetailDialog`, `PkPreparedStartSearchDialog`, `PkPreparedStartDialog`, `PaidLiveDetailDialog`, `PaidLivePrepareDialog`, `MicroApplyListDialog`
- **`VideoRoomMasterMultiDetailFragment`**
  - Owned Dialogs / BottomSheets: `MultiMicroApplySettingsDialog`
- **`VideoRoomSlaveDetailFragment`**
  - Owned Dialogs / BottomSheets: `PaidLiveListDetailDialog`, `PaidLivePrepareDialog`, `PaidLiveDetailDialog`
- **`VideoRoomSlaveMultiDetailFragment`**
  - Owned Dialogs / BottomSheets: `MultiMicroApplySettingsDialog`

## 4. خرائط التنقل (`res/navigation/*.xml` و Jetpack Compose)
_لا توجد ملفات Navigation Graph (`res/navigation/*.xml`)_


## 5. قوائم التنقل (`res/menu/*.xml` — 2)
- `res/menu/a.xml`: @string/b5a
- `res/menu/b.xml`: @string/bck

## 6. الخدمات والمستقبلات والمزودات
- **Services (24)**: `com.kwai.koom.javaoom.monitor.analysis.HeapAnalysisService`, `com.netease.nimlib.mixpush.fcm.FCMTokenService`, `com.dika.mobile.service.FirebaseMessageService`, `com.netease.nimlib.service.NimService`, `com.netease.nimlib.service.NimService$Aux`, `com.netease.nimlib.job.NIMJobService`, `com.netease.nimlib.service.ResponseService`, `com.google.android.gms.metadata.ModuleDependencies`, `com.luck.picture.lib.service.ForegroundService`, `com.google.firebase.components.ComponentDiscoveryService`, `com.google.firebase.sessions.SessionLifecycleService`, `com.google.firebase.messaging.FirebaseMessagingService`, `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery`, `com.netease.nimlib.service.NimServiceV2`, `androidx.credentials.playservices.CredentialProviderMetadataHolder`, `com.blankj.utilcode.util.MessengerUtils$ServerService`, `com.google.android.gms.measurement.AppMeasurementService`, `com.google.android.gms.measurement.AppMeasurementJobService`, `com.google.android.gms.auth.api.signin.RevocationBoundService`, `androidx.work.multiprocess.RemoteWorkManagerService`, `androidx.work.impl.background.systemjob.SystemJobService`, `androidx.work.impl.foreground.SystemForegroundService`, `androidx.room.MultiInstanceInvalidationService`, `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService`
- **Receivers (12)**: `com.appsflyer.MultipleInstallBroadcastReceiver`, `com.netease.nimlib.service.NimReceiver`, `com.netease.nimlib.service.ResponseReceiver`, `com.dika.mobile.reciever.IncomingCallReceiver`, `com.dika.mobile.reciever.NotificationClickReceiver`, `com.google.firebase.iid.FirebaseInstanceIdReceiver`, `com.google.android.gms.measurement.AppMeasurementReceiver`, `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver`, `androidx.work.impl.background.systemalarm.RescheduleReceiver`, `androidx.work.impl.diagnostics.DiagnosticsReceiver`, `androidx.profileinstaller.ProfileInstallReceiver`, `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver`
- **Providers (9)**: `androidx.startup.InitializationProvider`, `androidx.core.content.FileProvider`, `com.netease.nimlib.ipc.NIMContentProvider`, `com.netease.nim.uikit.common.media.picker.model.GenericFileProvider`, `com.luck.picture.lib.basic.PictureFileProvider`, `com.google.firebase.provider.FirebaseInitProvider`, `com.netease.nimlib.ipc.cp.provider.PreferenceContentProvider`, `com.netease.nimlib.ipc.NIMContentProviderV2`, `com.blankj.utilcode.util.UtilsFileProvider`

## 7. Fragments & Dialogs
- **Fragments (60)**: `com/dika/mobile/base/fragment/AbstractC١٤٤٦.java`, `com/dika/mobile/base/fragment/AbstractC١٤٤٧.java`, `com/dika/mobile/base/fragment/AbstractC١٤٤٩.java`, `com/dika/mobile/base/fragment/AbstractC١٤٥٠.java`, `com/dika/mobile/base/fragment/AbstractC١٤٥١.java`, `com/dika/mobile/base/fragment/AbstractC١٤٥٣.java`, `com/dika/mobile/base/fragment/AbstractC١٤٥٥.java`, `com/dika/mobile/base/fragment/AbstractKeyEventCallbackC١٤٤٤.java`, `com/dika/mobile/base/fragment/AbstractKeyEventCallbackC١٤٤٥.java`, `com/dika/mobile/base/fragment/AbstractKeyEventCallbackC١٤٥٤.java`, `com/dika/mobile/base/fragment/C١٤٥٢.java`, `com/dika/mobile/base/fragment/ViewOnClickListenerC١٤٤٨.java`, `com/dika/mobile/room/avroom/fragment/apply/MultiMicroApplyListFragment.java`, `com/dika/mobile/room/avroom/fragment/apply/MultiMicroInviteListFragment.java`, `com/dika/mobile/room/avroom/fragment/audio/AbstractC١٤٧٧.java`, `com/dika/mobile/room/avroom/fragment/audio/AudioRoomDetailFragment$delayRestoreAudioRoomContentAfterPip$1.java`, `com/dika/mobile/room/avroom/fragment/audio/AudioRoomDetailFragment.java`, `com/dika/mobile/room/avroom/fragment/audio/C١٤٧٤.java`, `com/dika/mobile/room/avroom/fragment/audio/C١٤٧٥.java`, `com/dika/mobile/room/avroom/fragment/audio/C١٤٧٨.java`, `com/dika/mobile/room/avroom/fragment/audio/C١٤٧٩.java`, `com/dika/mobile/room/avroom/fragment/audio/RunnableC١٤٧٣.java`, `com/dika/mobile/room/avroom/fragment/level/RoomLevelContributerRankFragment.java`, `com/dika/mobile/room/avroom/fragment/level/RoomLevelContributionFragment.java`, `com/dika/mobile/room/avroom/fragment/level/RoomLevelRewardFragment$initiate$1$1.java`
- **Dialogs (40)**: `com/dika/mobile/room/avroom/activity/RoomPersonalChatDialog.java`, `com/dika/mobile/room/avroom/adapter/audioPk/AudioPkRankListInDialogAdapter.java`, `com/dika/mobile/room/avroom/dialog/apply/MicroApplyListDialog.java`, `com/dika/mobile/room/avroom/dialog/apply/MicroAudioApplyListDialog.java`, `com/dika/mobile/room/avroom/dialog/apply/MultiMicroApplySettingsDialog.java`, `com/dika/mobile/room/avroom/dialog/background/RoomSelectBackgroundDialog.java`, `com/dika/mobile/room/avroom/dialog/contribute/RoomContributeListDialog.java`, `com/dika/mobile/room/avroom/dialog/game/CountDownTimerC١٤٦٩.java`, `com/dika/mobile/room/avroom/dialog/game/C١٤٦٥.java`, `com/dika/mobile/room/avroom/dialog/game/C١٤٦٧.java`, `com/dika/mobile/room/avroom/dialog/game/RoomGameFuncDialog$onItemClick$1$1.java`, `com/dika/mobile/room/avroom/dialog/game/RoomGameFuncDialog.java`, `com/dika/mobile/room/avroom/dialog/game/RoomGameLevelDialog.java`, `com/dika/mobile/room/avroom/dialog/movie/MovieListDialog.java`, `com/dika/mobile/room/avroom/dialog/movie/MovieUploadDialog.java`, `com/dika/mobile/room/avroom/dialog/multi/MultiUserInfoDialog.java`, `com/dika/mobile/room/avroom/dialog/paid/PaidLiveDetailDialog.java`, `com/dika/mobile/room/avroom/dialog/paid/PaidLiveListDetailDialog.java`, `com/dika/mobile/room/avroom/dialog/paid/PaidLivePrepareDialog.java`, `com/dika/mobile/room/avroom/widget/dialog/AbstractC١٥٢٨.java`

## 8. مسارات الانتقال (Intent / NavController Transitions — 115)
- `NotificationClickReceiver -> RoomNotificationActivity`
- `RoomFrameActivity -> VideoRoomMasterFinishedActivity`
- `RoomFrameActivity -> RoomFinishedActivity`
- `MusicPlayerListActivity -> ScanLocalMusicListActivity`
- `CustomRoomBackgroundActivity -> WalletActivity`
- `RoomSelectBackgroundActivity -> CustomRoomBackgroundActivity`
- `RoomSettingsActivity -> RoomPlayTipActivity`
- `RoomSettingsActivity -> RoomTopicActivity`
- `RoomSettingsActivity -> RoomSelectBackgroundActivity`
- `RoomSelectBackgroundDialog -> CustomRoomBackgroundActivity`
- `AudioRoomDetailFragment -> RoomInviteActivity`
- `AudioRoomDetailFragment -> RoomManagerListActivity`
- `AudioRoomDetailFragment -> RoomPersonalChatDialog`
- `AbstractC١٥٠٤ -> VideoRoomMasterFinishedActivity`
- `RoomGameDetailFragment -> RoomPersonalChatDialog`
- `VideoRoomMasterDetailFragment -> RoomManagerListActivity`
- `VideoRoomMasterMultiDetailFragment -> RoomManagerListActivity`
- `C١٥١٧ -> RoomFrameActivity`
- `LuckyGiftSelectorHeadView -> BillsActivity`
- `AudioMicroView -> RoomTopicActivity`
- `C١٦١٠ -> RoomPersonalChatDialog`
- `SendGiftActivity -> WalletHalfScreenActivity`
- `GiftPagerSelector -> CommonWebViewActivity`
- `VideoCallImpl -> BiuniqueGuideActivity`
- `FirebaseMessageService -> SplashActivity`
- `MainActivity -> CommonWebViewActivity`
- `RoomNotificationActivity -> SplashActivity`
- `RoomNotificationActivity -> MainActivity`
- `ThemePreViewActivity -> WalletActivity`
- `DebugToolActivity -> DebugLazyFragmentActivity`
- `VerificationLoginAuthDebugActivity -> SelectCountryActivity`
- `LivePagerFragment -> SearchActivity`
- `LiveSubPagerFragment -> RankListActivity`
- `SplashActivity$doSkipActivityDetailInfo$1$1$1 -> MainActivity`
- `SplashActivity -> CompleteInfoActivity`
- `SplashActivity -> MainActivity`
- `SplashActivity -> LoginActivity`
- `CompleteInfoActivity -> MainActivity`
- `ForgetPasswordActivity -> SelectCountryActivity`
- `LoginActivity -> PasswordLoginActivity`
- `PasswordLoginActivity -> VerificationLoginAuthActivity`
- `VerificationLoginAuthActivity -> SelectCountryActivity`
- `ResetBindPhoneActivity -> SelectCountryActivity`
- `SettingActivity -> BinderPhoneActivity`
- `SettingActivity -> ResetPwdActivity`
- `SettingActivity -> ResetBindPhoneActivity`
- `DressUpMallActivity -> DressUpMallBackpackActivity`
- `DressUpMallActivity -> GiveAwayGoodsActivity`
- `GiveAwayGoodsActivity -> WalletActivity`
- `DressUpMallItemFragment -> ThemePreViewActivity`
- `C١٦٧٣ -> InvitationPeopleActivity`
- `C١٦٧٣ -> InvitationDivisionActivity`
- `C١٦٨٢ -> UserInfoModifyActivity`
- `MyRelationshipListActivity -> MyRelationshipChangeActivity`
- `UserInfoActivity -> FansListActivity`
- `UserInfoActivity -> AttentionListActivity`
- `UserInfoActivity -> VisitorsListActivity`
- `UserInfoActivity -> MyRelationshipListActivity`
- `UserInfoActivity -> VideoRankListActivity`
- `UserInfoActivity -> WalletActivity`
- `UserInfoModifyActivity -> SelectCountryActivity`
- `UserInfoModifyActivity -> ModifyUserInfoActivity`
- `UserInfoHeadView -> MedalListActivity`
- `BinderPhoneActivity -> SelectCountryActivity`
- `MineFragment -> FriendsListActivity`
- `MineFragment -> AttentionListActivity`
- `MineFragment -> FansListActivity`
- `MineFragment -> WalletActivity`
- `MineFragment -> MedalListActivity`
- `MineFragment -> CommonWebViewActivity`
- `MineFragment -> WatchLiveListActivity`
- `MineFragment -> SettingActivity`
- `MineFragment -> BlackListActivity`
- `MineFragment -> UserInvitationActivity`
- `MessageListFragment -> MessageSettingActivity`
- `JSInterface -> UserInfoModifyActivity`
- `JSInterface -> MainActivity`
- `JSInterface -> SettingActivity`
- `JSInterface -> WalletActivity`
- `HeapAnalysisService -> HeapAnalysisService`
- `LicenseClient -> LicenseActivity`
- `SystemPhotoPickerActivity -> SystemPhotoPickerActivity`
- `SystemPhotoSelectionActivity -> SystemPhotoSelectionActivity`
- `AbstractC٠٠٤٢ -> UserInfoActivity`
- `AbstractC٠٠٧٣ -> DressUpMallActivity`
- `C٢٦٣٤ -> BillsActivity`
- `C٠٩٨٧ -> WalletHalfScreenActivity`
- `C٠٩٩١ -> RoomSettingsActivity`
- `C١١٣٩ -> RoomSettingsByAudienceActivity`
- `C٣٢٦٦ -> FindExerciseActivity`
- `C٣٤١٨ -> GiftBroadcastRecordListActivity`
- `C٣٤٧٧ -> RoomLevelRecordActivity`
- `C٣٥٠٩ -> FeedbackActivity`
- `C٤٠٥٦ -> TestDomainActivity`
- `C٤٠٥٦ -> AboutActivity`
- `C٤٠٥٦ -> LanguageActivity`
- `C٤٠٦٤ -> RoomLuckyBagRecordActivity`
- `AbstractC٢٤٢٧ -> CommonWebViewActivity`
- `AbstractC٢٤٢٧ -> MusicPlayerListActivity`
- `AbstractC١٣٠٧ -> RoomFrameActivity`
