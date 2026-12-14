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

---

## خريطة الأدوار الكاملة ومنظور العرض (Roles & Perspectives Matrix)
- **إجمالي الكلاسات**: 234 | **مزدوج (Self/Other)**: 14 | **Master/Slave/Host**: 85 | **مشرفون/حظر**: 23 | **عائلة/نادي**: 1 | **وكالة/مشاهير**: 4 | **PK**: 9 | **VIP/CP**: 40

### فصل شارات المستخدم السبع (Gender/Age ≠ UserLevel ≠ RoomLevel ≠ VIP ≠ Medals)
| نوع الشارة | القاعدة | الإشارات في الكود |
| --- | --- | --- |
| **1) شارة النوع والعمر (Gender & Age Pill)** | كبسولة صغيرة بجانب الاسم للذكر/الأنثى + العمر — لا تدمجها مع المستوى أو VIP | gender (RoomHourRankListAdapter), gender (RoomContributeRankListAdapter), isMale (AudioMicView), gender (AudioRoomPipView), Birthday (GiftType), gender (BiuniqueGuideActivity), age (g8.xml), age (gg.xml) |
| **2) شارة مستوى الحساب / الثروة / الجاذبية (User / Wealth / Charm Level)** | مستوى إنفاق أو جاذبية الحساب الشخصي (`createLevelUrl` / `Wealth` / `Charm` / `Exper`) — منفصل تماماً عن النوع ومستوى الغرفة | UserExperInfo (GiftPagerSelector), getGrade (MedalListFragment), getGrade (UserInfoMedalListFragment), wealthLevel (GameListInfo), charmLevel (RankingItemInfo), experLevel (RankingItemInfo) |
| **3) شارة مستوى الغرفة (Room Level)** | مستوى الغرفة نفسه من هدايا الحضور — لا يُخلط بمستوى حساب المستخدم | RoomLevelContributerRankFragment (AbstractC١٤٥٠), RoomLevelRecordAdapter (RoomLevelRecordActivity), RoomLevelTimeAdapter (RoomLevelRecordActivity), RoomLevelGearRewardRecordItemVO (RoomLevelRecordActivity), RoomLevelGearRewardRecordVO (RoomLevelRecordActivity), RoomLevelTimeInfo (RoomLevelRecordActivity), RoomLevelTaskFloatView (g8.xml), RoomLevelContributionHeadView (hf.xml) |
| **4) شارة مستوى المنشورات/اللحظات (Dynamic Level)** | مستوى تفاعل المنشورات فقط (`DynamicLevelHelpActivity`) | _None_ |
| **5) شارة الـ VIP والنبلاء (VIP / Noble)** | اشتراك مدفوع بامتيازات (`vipGrade`, `nobleLevel`, `loadNobleIcon`) — منفصل عن مستوى الثروة المجاني | VipDetailInfo (AudioRoomBlackAdapter), VipDetailInfo (RoomLevelManagerAdapter), VipDetailInfo (MessageAdapter), vipGrade (MessageAdapter), vipDetailInfo (MessageAdapter), VipDetailInfo (RoomManagerListAdapter) |
| **6) شارة الوكالة / المشاهير / الرسمية (Agency / Celebrity / Official)** | اعتماد وكيل شحن أو مضيف وكالة أو شخصية مشهورة (`isAgent`, `isGuildManager`, `svga_user_info_agent`) | isGuildManager (RankListPresenter), isGuildManager (C١٦٠١), isGuildManager (PersonalChatFragment), isGuildManager (UserInfoDialog), isGuildManager (DressUpPreviewUserInfoDialog), isGuildManager (C١٦٨٨) |
| **7) الميداليات وشارات الإهداء (Medals & WearBadges)** | ميداليات إنجاز أو هدايا قابلة للارتداء (`WearBadgeView`, `UserBadgeView2`, `MedalWall`, `setupGiftBadgeView`) | MedalListActivity (ViewOnClickListenerC١٤٤٨), MedalListActivity (C١٥٩٥), MedalWallInfo (MinePresenter), MedalListActivity (C١٦٦٠), medalListActivity (C١٦٦٠), MedalListActivity (C١٦٨٦), WearBadgeView (k6.xml), WearBadgeView (x3.xml) |

### أزواج الشاشات المتقابلة حسب الدور (لا تخلط بينها!)
| المجال | الدور 1 | الدور 2 |
| --- | --- | --- |
| البث المدفوع (Ticket Flow) | Host Setup (Prepare): `PaidLivePrepareAdapter` | Viewer / Ticket Purchase: `PaidLiveDetailAdapter` |
| البث المدفوع (Ticket Flow) | Host Setup (Prepare): `PaidLivePrepareDialog` | Viewer / Ticket Purchase: `PaidLiveDetailDialog` |
| غرفة البث (Host vs Co-Host) | Master / Host: `VideoRoomMasterBiuniqueDetailFragment` | Slave / Co-Host: `VideoRoomSlaveBiuniqueDetailFragment` |
| غرفة البث (Host vs Co-Host) | Master / Host: `VideoRoomMasterDetailFragment` | Slave / Co-Host: `VideoRoomSlaveDetailFragment` |
| غرفة البث (Host vs Co-Host) | Master / Host: `VideoRoomMasterMultiDetailFragment` | Slave / Co-Host: `VideoRoomSlaveMultiDetailFragment` |
| الملف الشخصي (Self vs Visitor) | للمستخدم نفسه (Owner): `ModifyUserInfoActivity / UserInfoModifyActivity` | لمستخدم آخر (Visitor): `UserInfoActivity / ModifyUserInfoActivity` |
| رقابة الغرفة (Moderation) | المشرفون والتحذير: `RoomManagerListActivity, RoomManagerListAdapter` | المحظورون / القائمة السوداء: `AudioRoomBlackListActivity, RoomBlackPresenter` |

### شاشات العرض المزدوج (Self vs Visitor)
| الشاشة | للمستخدم نفسه (Self) | لمستخدم آخر (Other) |
| --- | --- | --- |
| `DressUpPresenter` | getCurrentUserId | targetUid |
| `MessageAdapter` | isOwner | Blacklist |
| `AudioRoomDetailFragment` | isOwner | targetUid |
| `AudioMicroView` | isOwner | ivFollow |
| `VideoMultiMicroView` | isOwner | targetUid |
| `PkDetailInfoView` | isOwner | ivFollow |
| `BaseRoomDetailPresenter` | getCurrentUserId | targetUid |
| `VideoCallImpl` | wallet, WalletHalfScreenActivity, WalletInfo | targetUid, otherUid |
| `MainActivity` | getCurrentUserId, wallet, logout | SendGiftActivity, SendGiftClass |
| `MinePresenter` | getCurrentUserId, WalletInfo, walletInfo | toUid, otherUid, targetUid |
| `ModifyUserInfoActivity` | - | - |
| `UserInfoActivity` | getCurrentUserId, wallet, WalletActivity | ivFollow |
| `GiftReceiveInfo` | currentUid | targetUid |
| `AvRoomDataManager` | isOwner | Blacklist |

### ملفات XML التي تحوي عناصر أدوار
| `res/layout/b2.xml` | Self/Owner UI controls | btn_edit |
| `res/layout/by.xml` | Domain Role Layout | master |
| `res/layout/fu.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/fx.xml` | Domain Role Layout | master |
| `res/layout/gj.xml` | Domain Role Layout | Slave |
| `res/layout/hh.xml` | Domain Role Layout | Master |
| `res/layout/hi.xml` | Domain Role Layout | Master |
| `res/layout/hj.xml` | Domain Role Layout | Master |
| `res/layout/hl.xml` | Domain Role Layout | Slave |
| `res/layout/hm.xml` | Domain Role Layout | Slave |
| `res/layout/hn.xml` | Domain Role Layout | Slave |
| `res/layout/k6.xml` | Other-User/Visitor UI controls | tv_follow |
| `res/layout/nd.xml` | Domain Role Layout | master |
| `res/layout/ne.xml` | Domain Role Layout | master |
| `res/layout/nf.xml` | Domain Role Layout | master |

---

## أنظمة الغرف (صوت/فيديو)، الـ VIP، القنابل، متجر الإطارات والدخوليات، والهدايا/SVGA
- **الغرف**: صوتية (`33` كلاس) مقابل فيديو مباشر (`68` كلاس)
- **VIP/Noble**: `50` كلاس، `2` مورد | **القنابل/صناديق الحظ**: `36` كلاس | **متجر الإطارات والدخوليات**: `78` كلاس، `0` مورد | **الهدايا وSVGA**: `235` كلاس، `150` ملف/مرجع `.svga`

### فصل الغرف الصوتية عن الفيديو (قاعدة منع الخلط)
- **صوتية (Audio/Mic Grid)**: `AudioRoomBlackListActivity`, `AudioRoomBlackAdapter`, `MultiMicroApplyAdapter`, `MultiMicroApplySettingsDialog`, `MultiMicroApplyListFragment`, `MultiMicroInviteListFragment`, `AudioRoomDetailFragment`, `AudioRoomPipView`
- **فيديو (Camera/Master-Slave/PK)**: `VideoRoomMasterFinishedActivity`, `PaidLiveDetailAdapter`, `PaidLiveListDetailAdapter`, `PaidLivePrepareAdapter`, `VideoLiveRewardListAdapter`, `VideoLiveTaskListAdapter`, `VideoRoomClosedAdapter`, `VideoRoomOnlineUserAdapter`

### VIP (الأدوار والموارد)
- `MessageAdapter` -> VIP Gating / Badge / Entrance Effect
- `PkPageDetailView` -> VIP Tiers & Privileges Showcase
- `UserInfoActivity` -> VIP Tiers & Privileges Showcase
- `UserInfoModifyActivity` -> VIP Tiers & Privileges Showcase
- `UserInfoHeadView` -> VIP Tiers & Privileges Showcase
- `AttentionListActivity` -> VIP Model / Controller
- `FansListActivity` -> VIP Model / Controller
- `FriendsListActivity` -> VIP Model / Controller

### القنابل وصناديق الحظ (آلية العمل)
- `RoomLuckyBagRecordActivity` -> 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split)
- `RoomBannerAdapter` -> 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast)
- `RoomLuckyBagRecordAdapter` -> 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split)
- `AudioRoomDetailFragment` -> 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast)
- `RunnableC١٤٧٣` -> 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State)
- `RoomLuckyBagFragment` -> 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split)
- `WorldLuckyBagFragment` -> 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split)
- `LuckyBagBannerView` -> 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast)

### متجر الإطارات والدخوليات (الأدوار والآلية)
- `DressUpPresenter` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `RoomLevelManagerAdapter` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `VideoRoomOnlineUserAdapter` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `C١٥٣٧` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `MicroUserInfoView` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `AudioMicNormalLayout` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `AudioMicroView` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `AudioRoomPipView` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `UserInfoDialog` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `TurntableCreateDialog` -> متجر الزينة والمظهر (Cosmetic Store / Model)

### أبرز ملفات ومراجع `.svga` ومكانها
| المرجع / المسار | الدور | المكان |
| --- | --- | --- |
| `assets/giftCount/10.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/1314.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/188.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/520.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/66.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/99.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/loading/loading_audio_pk_matching.svga` | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/local_resource.json` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/login/login_welcome.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/luckyPound/level_1_100.json` | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_15.json` | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_25.json` | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_35.json` | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_45.json` | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_5.json` | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_60.json` | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_70.json` | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_80.json` | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_90.json` | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_boom.svga` | Bomb / LuckyBox / Red-Packet Effect | Room Floating Bomb Countdown -> Claim/Explosion Overlay |

---

## المخطط الدقيق للغرفة الصوتية: الشاشات، الإعدادات، والأيقونات (`02-decompiled/AUDIO_VOICE_ROOM_BLUEPRINT.md`)
- **الإحصاء**: `73` شاشة/حوار غرفة صوتية | `39` ملف XML | `75` أيقونة/Drawable | `15` عنصر إعدادات وتحكم

| شاشة / حوار الغرفة الصوتية | المنطقة | الدور | الـ XML المرتبط |
| --- | --- | --- | --- |
| `AgoraRtcEngine` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | Dual Role (Host/Admin vs On-Mic vs Listener) | `-` |
| `AudioPkCreatePkDialogFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | All Room Participants | `res/layout/g5.xml` |
| `AudioPkInviteFriendsListDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/di.xml` |
| `AudioPkInvitedUserDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/d0.xml` |
| `AudioPkMatchWaitingDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/d4.xml` |
| `AudioRoomDetailFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | Dual Role (Host/Admin vs On-Mic vs Listener) | `-` |
| `AudioRoomDetailPresenter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `AudioRoomPipView` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | Dual Role (Host/Admin vs On-Mic vs Listener) | `-` |
| `AudioRoomSlideLayout` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `FragmentAudioRoomDetailBinding` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/g8.xml` |
| `IAudioRoomModeCoreClient` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `IBaseRtcEngine` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `LayoutWidgetAudioRoomMovieControllViewBinding` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/o7.xml` |
| `MovieListDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | Dual Role (Host/Admin vs On-Mic vs Listener) | `res/layout/mc.xml` |
| `MultiRoomInviteAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/n4.xml` |
| `PlayerCoreImpl` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | Room Owner / Admin Gated | `-` |
| `RtcDisplayView` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `LayoutDialogMultiMicroApplyBinding` | 2) شبكة المقاعد والمايكات (Boss + Multi-Mic Grid & Item) | Host Accepts/Rejects <-> Listener Requests Mic | `res/layout/m5.xml` |
| `MultiMicroApplyAdapter` | 2) شبكة المقاعد والمايكات (Boss + Multi-Mic Grid & Item) | Host Accepts/Rejects <-> Listener Requests Mic | `res/layout/n3.xml` |
| `MultiMicroInviteListFragment` | 2) شبكة المقاعد والمايكات (Boss + Multi-Mic Grid & Item) | On-Mic Speaker <-> Listener View | `-` |
| `VideoMultiMicroView` | 2) شبكة المقاعد والمايكات (Boss + Multi-Mic Grid & Item) | Dual Role (Host/Admin vs On-Mic vs Listener) | `-` |
| `AudioRoomBlackAdapter` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/qr.xml` |

### إعدادات الغرفة الصوتية المكتشفة
- `roomPwd` (Java Room Config) — `-` in `RoomSettingsActivity`
- `adjustAudioMixingVolume` (RTC Audio SDK) — `-` in `AgoraRtcEngine`
- `enableAudioVolumeIndication` (RTC Audio SDK) — `-` in `AgoraRtcEngine`
- `setChannelProfile` (RTC Audio SDK) — `-` in `AgoraRtcEngine`
- `setAudioProfile` (RTC Audio SDK) — `-` in `AgoraRtcEngine`
- `startAudioMixing` (RTC Audio SDK) — `-` in `AgoraRtcEngine`
- `adjustAudioMixingVolume` (RTC Audio SDK) — `-` in `IBaseRtcEngine`
- `startAudioMixing` (RTC Audio SDK) — `-` in `IBaseRtcEngine`
- `adjustAudioMixingVolume` (RTC Audio SDK) — `-` in `RtcEngineManager`
- `startAudioMixing` (RTC Audio SDK) — `-` in `RtcEngineManager`
- `adjustAudioMixingVolume` (RTC Audio SDK) — `-` in `PlayerCoreImpl`
- `startAudioMixing` (RTC Audio SDK) — `-` in `PlayerCoreImpl`
- `roomPwd` (Java Room Config) — `-` in `RoomSettingsModel`
- `roomNotice` (Java Room Config) — `-` in `RoomSettingsModel`
- `roomPwd` (Java Room Config) — `-` in `RoomSettingsPresenter`

### أيقونات الغرفة الصوتية حسب المكان
- **1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) (12)**: `@mipmap/a11`, `@mipmap/a5_`, `@mipmap/a5a`, `@mipmap/o5`, `@mipmap/o6`, `@mipmap/oa`, `@mipmap/od`, `@mipmap/oe`, `@mipmap/of`, `@mipmap/og`, `@mipmap/oh`, `@mipmap/oi`
- **2) الشريط العلوي (Top Bar / Minimize / Close / Rank) (2)**: `@mipmap/j4`, `@mipmap/uw`
- **3) الشريط السفلي (Bottom Toolbar / Gift / Music / More) (3)**: `@mipmap/a0n`, `@mipmap/a0o`, `@mipmap/a0p`
- **5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) (58)**: `@mipmap/a0q`, `@mipmap/a10`, `@mipmap/a4a`, `@mipmap/a55`, `@mipmap/a59`, `@mipmap/a5i`, `@mipmap/a5j`, `@mipmap/a5l`, `@mipmap/a5m`, `@mipmap/a68`, `@mipmap/a6b`, `@drawable/d5`, `@mipmap/d_`, `@drawable/dc`, `@drawable/er`

- **نقاط API الغرفة الصوتية**: `https://dev.to/pyricau/beware-packagemanager-leaks-223g`

---

## إعادة بناء الخادم الخلفي وصفحات H5 (`02-decompiled/BACKEND_AND_H5_BLUEPRINT.md`)
- **الإجمالي**: `266` مسار API (`UriProvider` + `Retrofit` + `WS`) | `383` نموذج `DTO/Bean/JSONObject` | `47` حدث WebSocket/IM | `217` جدول `switch` | `83` دالة JSBridge
- **خوادم التطبيق الأساسية**: `DEFAULT_FLAG_URL=https://pic.vchat-onlie.com/country/flag/ic_pakistan.png`, `ACCESS_URL=https://res.dikalive.com`, `IM_RELEASE_MAIN_URL=wss://im.dikalive.com`, `IM_URL=wss://im.dikalive.com`, `JAVA_WEB_CDN_RELEASE_MAIN_URL=https://res.dikalive.com`, `JAVA_WEB_CDN_URL=https://res.dikalive.com`, `JAVA_WEB_GAME_URL=https://game.dikalive.com`, `JAVA_WEB_RELEASE_MAIN_URL=https://www.dikalive.com`
- **المصادقة والترويسات**: `Signature (DikaLiveApplication)`, `signature (DikaLiveApplication)`, `sign (MsgViewHolderThankLetter)`, `sign (TurntableCreateDialog)`, `ticket (GiftPagerSelector)`, `ticket (C١٦٢٧)`, `ticket (VideoCallImpl)`, `token (VerificationLoginAuthActivity)`, `signature (ModifyUserInfoActivity)`, `token (AbstractC١٦٩٨)`

### توزيع المسارات حسب الأنظمة
- **General / Other (104)**: `POST/HTTP front/agreement/policy.html`, `HTTP front/slyder/index.html`, `HTTP front/luckFruit/index.html`, `HTTP front/luckWheel/index.html`, `HTTP front/roulette/index.html`, `HTTP front/luckChair/index.html`
- **11) Rankings, Events & H5 Pages (35)**: `GET/HTTP build/index.html#/rankRewardNew`, `GET/HTTP front/luckdrawRank/index.html`, `GET/HTTP front/luckdrawRank/ruleIndex.html`, `HTTP front/taskCenter/index.html`, `H5/GET BaseUrl.getMissionCenterUrl()`, `H5/GET BaseUrl.getInvitationContentUrl()`
- **1) Auth, Account & Security (25)**: `GET/HTTP front/AnchorAuthentication/gonghui.html`, `GET/HTTP front/AnchorAuthentication/gonghuiSecondary.html?secondary=true`, `HTTP front/AnchorAuthentication/index.html`, `POST/HTTP UriProvider.modifyPwdByFirebaseAuth()`, `POST/HTTP UriProvider.modifyPwdByNetEaseAuth()`, `H5/GET BaseUrl.getAnchorAuthenticationUrl()`
- **8) User Profile, Badges, Levels & Social (24)**: `HTTP front/medalRule/index.html`, `GET/HTTP UriProvider.getRoomAttentionById()`, `GET/HTTP UriProvider.getUserBlacklist()`, `GET/HTTP UriProvider.removeUserBlacklist()`, `GET/HTTP UriProvider.getCheckBlacklist()`, `GET/HTTP UriProvider.getAllFans()`
- **9) Wallet, Recharge & Agency (15)**: `H5/GET BaseUrl.getFirstChargeUrl()`, `GET/HTTP UriProvider.getInviteAgencyList()`, `GET/HTTP UriProvider.getWalletInfos()`, `GET/HTTP UriProvider.getRechargeShareInfo()`, `GET/HTTP UriProvider.checkOrderV5()`, `GET/HTTP UriProvider.checkOrder()`
- **5) Bombs, LuckyBoxes & Games (12)**: `GET/HTTP UriProvider.getPoundEggFreeTimes()`, `GET/HTTP UriProvider.getPoundEggRank()`, `GET/HTTP UriProvider.getPoundEggRewords()`, `GET/HTTP UriProvider.getPoundEggRewordRecord()`, `GET/HTTP UriProvider.getLuckyDrawBroadcast()`, `GET/HTTP UriProvider.getLuckyDrawInfo()`
- **6) Gifts, Backpack & SVGA (12)**: `POST/HTTP UriProvider.sendGiftV3()`, `GET UriProvider.getGiftInHallOfFame()`, `GET UriProvider.getBirthdayUnlockGift()`, `POST/HTTP UriProvider.sendWholeGiftV4()`, `POST/HTTP UriProvider.sendGiftV4()`, `GET/HTTP UriProvider.getRedBagDialogType()`
- **10) Family, Club & Moments (Dynamic) (12)**: `GET/HTTP UriProvider.getCountryVideoRoom()`, `GET/HTTP UriProvider.getHomeVideoRoom()`, `GET/HTTP UriProvider.getTagVideoRoom()`, `GET/HTTP UriProvider.getVideoRoomContinents()`, `H5/GET BaseUrl.getVideoWaterMarkIconUrl()`, `H5/GET BaseUrl.getVideoWaterMarkBgUrl()`
- **2) Voice/Audio Room, Mic & PK (10)**: `GET/HTTP UriProvider.getAudioRoomContributeList()`, `H5/GET BaseUrl.getAudioPkRuleUrl()`, `H5/GET BaseUrl.getGameSeatUrl()`, `GET/HTTP UriProvider.getAudioPKHomeData()`, `GET/HTTP UriProvider.getAudioPKRankData()`, `GET/HTTP UriProvider.getMultiConnectMicroApplyList()`
- **4) VIP & Noble System (9)**: `GET/HTTP UriProvider.getSvipUpgradePopup()`, `GET/HTTP UriProvider.getFollowListWithVip()`, `GET/HTTP UriProvider.getFansListWithVip()`, `GET/HTTP UriProvider.getFriendListWithVip()`, `H5/GET BaseUrl.getVipPrivilegeUrl()`, `H5/GET BaseUrl.getSVipPrivilegeUrl()`
- **3) Live Rooms & Moderation (4)**: `HTTP front/anchor_record/index.html`, `H5/GET BaseUrl.getAnchorStarTaskUrl()`, `GET/HTTP UriProvider.getLaborCenterAnchorInfo()`, `H5/GET BaseUrl.getAnchorRecordUrl()`
- **Real-Time Socket / IM (2)**: `WS `, `WS `
- **7) Store (Frames, Entrances & Themes) (2)**: `GET/HTTP UriProvider.getHeadwearListAll()`, `GET/HTTP UriProvider.getWearMedals()`

### أكواد رسائل Socket المستعادة (`dexlib2 switch`)
- `ङछॿश.shouldDumpInternalState`: cases `[-645125871, 100470631, 472614934, 1159329357, 1455016274]`
- `ञड़ख़ॡ.onClick`: cases `[0, 1, 2, 3, 4, 5, 6, 7, 8, 9]`
- `ओथऱछ.onFail`: cases `[0, 1]`
- `ओथऱछ.onSuccess`: cases `[0, 1]`
- `षग़य़ख.onReceive`: cases `[0, 1, 2, 3, -1886648615, -54942926, 948344062, 1019184907]`
- `DressUpPresenter.getDressUpData`: cases `[0, 1, 2, 3, 4, 5, 6, 7, 8]`
- `DressUpPresenter.giveGift`: cases `[0, 1, 2, 3, 4, 5, 6, 7, 8]`
- `ओथऱछ.invoke`: cases `[0, 1, 2, 3, 4]`

### جسر صفحات H5 والـ WebView
- **JS Bridges**: `androidJsObj.()`, `androidJsObj.()`, `C١٧١٠.String canClose()`, `C١٧١٠.void closeLoadingView()`, `C١٧١٠.void closeWin()`, `C١٧١٠.String getAppName()`, `C١٧١٠.String getAppVersion()`, `C١٧١٠.String getArea()`, `C١٧١٠.String getDeviceId()`, `C١٧١٠.String getDeviceIsSimulator()`
- **H5 Endpoints/URLs**: `about:blank`, `https://res.dikalive.com/build/index.html#/rankRewardNew`, `https://res.dikalive.com/front/AnchorAuthentication/gonghui.html`, `https://res.dikalive.com/front/AnchorAuthentication/gonghuiSecondary.html?secondary=true`, `https://res.dikalive.com/front/AnchorAuthentication/index.html`, `https://res.dikalive.com/front/anchor_record/index.html`, `https://res.dikalive.com/front/medalRule/index.html`, `https://res.dikalive.com/front/agreement/policy.html`, `https://res.dikalive.com/front/slyder/index.html`, `https://res.dikalive.com/front/luckFruit/index.html`

---

## نواة الخادم الخلفي الحقيقي المولّدة تلقائياً (`05-real-backend-starter/`)
- **المكوّنات**: Node.js + Express + `better-sqlite3` (21 SQL tables) + JWT Auth + WebSocket (`/ws`) + Local H5 (1 pages) مع ربط `266` مسار API.

---

# خريطة الـ APIs، نماذج البيانات، وقواعد التخزين — com.dika.mobile

## 1. الروابط المكتشفة (80)
### أ) روابط الخلفية المحتملة للتطبيق (38)
- `https://dika-eee6a-default-rtdb.firebaseio.com`
- `https://www.turingfraud.net:30013`
- `https://res.dikalive.com/`
- `https://pic.vchat-onlie.com/country/flag/ic_pakistan.png`
- `https://www.dikalive.com/`
- `wss://im.dikalive.com/`
- `https://game-res.dikalive.com/dika`
- `https://game.dikalive.com`
- `https://beta.dika.wooyavip.com/`
- `https://dika.res.wooyavip.com/`
- `wss://dika.im.wooyavip.com/`
- `https://beta.games.shijianline.cn/dika`
- `https://dika.game.wooyavip.com`
- `https://hule.games.dikalive.com/Dika-web/betslots/?ver=1.0.2`
- `https://res.dikachat.com/mark/bg/bg_video_water_mark_txt`
- `https://res.dikachat.com/mark/icon/ic_video_water_mark_txt_`
- `https://res.dikachat.com/face/advanced-beauty.zip`
- `https://res.dikalive.com/config/ai_face_processor3.bundle`
- `https://res.dikalive.com/config/face_beautification3.bundle`
- `https://res.dikalive.com/gift/`
- `http://ns.adobe.com/xap/1.0/`
- `https://square.github.io/leakcanary/recipes/#using-leakcanary-with-obfuscated-apps`
- `https://squ.re/leaks.`
- `https://square.github.io/leakcanary/fundamentals-how-leakcanary-works/#4-categorizing-leaks`
- `https://code.google.com/p/android/issues/detail?id=173689`
- `https://code.google.com/p/android/issues/detail?id=172659`
- `https://dev.to/pyricau/beware-packagemanager-leaks-223g`
- `https://code.google.com/p/android/issues/detail?id=152173`
- `https://code.google.com/p/android/issues/detail?id=198852`
- `https://code.google.com/p/android/issues/detail?id=188551`
- `https://code.google.com/p/android/issues/detail?id=171190`
- `https://issuetracker.google.com/issues/139738913`
- `https://code.google.com/p/android/issues/detail?id=171830`
- `https://code.google.com/p/android/issues/detail?id=173788`
- `https://code.google.com/p/android/issues/detail?id=172542`
- `https://issuetracker.google.com/issues/129250419`
- `https://code.google.com/p/android/issues/detail?id=173789`
- `https://issuetracker.google.com/issues/112792715`

### ب) روابط WebSocket (2)
- `wss://im.dikalive.com/`
- `wss://dika.im.wooyavip.com/`

### ج) روابط SDKs الخارجية (42)
- `https://www.googleapis.com/youtube/v3/videos?part=snippet,contentDetails&id=`
- `https://www.baidu.com/`
- `https://profile.csdnimg.cn/F/7/B/1_hmily_lcq`
- `https://firebaseinstallations.googleapis.com/v1/`
- `https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/`
- `https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin`
- `https://firebaseremoteconfigrealtime.googleapis.com/v1/projects/`
- `https://github.com/TooTallNate/Java-WebSocket/wiki/Lost-connection-detection`
- `http://www.slf4j.org/codes.html#loggerNameMismatch`
- `http://www.slf4j.org/codes.html#StaticLoggerBinder`
- `http://www.slf4j.org/codes.html#version_mismatch`
- `http://www.slf4j.org/codes.html#multiple_bindings`
- `http://www.slf4j.org/codes.html#unsuccessfulInit`
- `http://www.slf4j.org/codes.html#replay`
- `http://www.slf4j.org/codes.html#substituteLogger`
- `https://h.trace.qq.com/kv?attaid=0f500064192&token=4725229671&carrier=`
- `https://github.com/square/leakcanary/issues`
- `https://gist.github.com/andaag/b05ab66ed0f06167d6e0`
- `https://github.com/square/leakcanary/issues/177`
- `https://github.com/square/leakcanary/issues/177#issuecomment-222724283`
- `https://cs.android.com/android/_/android/platform/frameworks/base/+/89608118192580ffca026b5dacafa637a556d578`
- `https://cs.android.com/android/_/android/platform/frameworks/base/+/1f771846c51148b7cb6283e6dc82a216ffaa5353`
- `https://github.com/android/platform_frameworks_base/commit/7a96f3c917e0001ee739b65da37b2fadec7d7765`
- `https://gist.github.com/jankovd/891d96f476f7a9ce24e2`
- `https://github.com/square/leakcanary/issues/32`
- `https://gist.github.com/cypressious/91c4fb1455470d803a602838dfcd5774`
- `https://github.com/android/platform_frameworks_base/commit/e0bef71662d81caaaa0d7214fb0bef5d39996a69`
- `https://github.com/square/leakcanary/issues/696#issuecomment-296420756`
- `https://gist.github.com/pyricau/4df64341cc978a7de414`
- `https://github.com/square/leakcanary/issues/1#issuecomment-100579429`
- `https://github.com/android/platform_frameworks_base/commit/9b5257c9c99c4cb541d8e8e78fb04f008b1a9091`
- `https://github.com/square/leakcanary/issues/1819`
- `https://github.com/square/leakcanary/issues/1#issue-74450184`
- `https://gist.github.com/jankovd/a210460b814c04d500eb12025902d60d`
- `https://github.com/android/platform_frameworks_base/commit/af7dcdf35a37d7a7dbaad7d9869c1c91bce2272b`
- `https://github.com/android/platform_frameworks_base/commit`
- `https://github.com/android/platform_frameworks_base/commit/893d6fe48d37f71e683f722457bea646994a10`
- `https://github.com/android/platform_frameworks_base/commit/b3a9bc038d3a218b1dbdf7b5668e3d6c12be5e`
- `https://github.com/square/leakcanary/issues/1210`
- `https://github.com/android/platform_frameworks_base/commit/27db46850b708070452c0ce49daf5f79503fbde6`

## 2. واجهات Retrofit / HTTP (260)
- `[WS] wss://im.dikalive.com/ -> C٠٧٥٨ (Real-Time Socket / IM)`
- `[WS] wss://dika.im.wooyavip.com/ -> UriProvider (Real-Time Socket / IM)`
- `[GET/HTTP] https://res.dikalive.com/build/index.html#/rankRewardNew -> BaseUrl.getRankListRuleUrl() (11) Rankings, Events & H5 Pages)`
- `[GET/HTTP] https://res.dikalive.com/front/AnchorAuthentication/gonghui.html -> BaseUrl.getAnchorAuthenticationJoinAgencyUrl() (1) Auth, Account & Security)`
- `[GET/HTTP] https://res.dikalive.com/front/AnchorAuthentication/gonghuiSecondary.html?secondary=true -> BaseUrl.getJoinAgencyUrl() (1) Auth, Account & Security)`
- `[HTTP] https://res.dikalive.com/front/AnchorAuthentication/index.html -> BaseUrl (1) Auth, Account & Security)`
- `[HTTP] https://res.dikalive.com/front/anchor_record/index.html -> BaseUrl (3) Live Rooms & Moderation)`
- `[HTTP] https://res.dikalive.com/front/medalRule/index.html -> BaseUrl (8) User Profile, Badges, Levels & Social)`
- `[POST/HTTP] https://res.dikalive.com/front/agreement/policy.html -> BaseUrl (General / Other)`
- `[HTTP] https://res.dikalive.com/front/slyder/index.html -> BaseUrl (General / Other)`
- `[HTTP] https://res.dikalive.com/front/luckFruit/index.html -> BaseUrl (General / Other)`
- `[HTTP] https://res.dikalive.com/front/luckWheel/index.html -> BaseUrl (General / Other)`
- `[HTTP] https://res.dikalive.com/front/roulette/index.html -> BaseUrl (General / Other)`
- `[HTTP] https://res.dikalive.com/front/luckChair/index.html -> BaseUrl (General / Other)`
- `[GET/HTTP] https://res.dikalive.com/front/luckdrawRank/index.html -> BaseUrl (11) Rankings, Events & H5 Pages)`
- `[GET/HTTP] https://res.dikalive.com/front/luckdrawRank/ruleIndex.html -> BaseUrl (11) Rankings, Events & H5 Pages)`
- `[HTTP] https://res.dikalive.com/front/invite/index.html -> BaseUrl (General / Other)`
- `[HTTP] https://res.dikalive.com/front/invite/rule.html?lang= -> BaseUrl (General / Other)`
- `[HTTP] https://res.dikalive.com/front/taskCenter/index.html -> BaseUrl (11) Rankings, Events & H5 Pages)`
- `[HTTP] https://res.dikalive.com/front/real_name/index.html -> BaseUrl (General / Other)`
- `[HTTP] path/web -> BaseApplication (General / Other)`
- `[H5/GET] BaseUrl.getMissionCenterUrl() -> ViewOnClickListenerC١٤٤٨ (11) Rankings, Events & H5 Pages)`
- `[H5/GET] BaseUrl.getInvitationContentUrl() -> ViewOnClickListenerC١٤٤٨ (11) Rankings, Events & H5 Pages)`
- `[H5/GET] BaseUrl.getRelationshipRuleUrl() -> ViewOnClickListenerC١٤٤٨ (11) Rankings, Events & H5 Pages)`
- `[GET/HTTP] UriProvider.getLotteryActivityPage() -> MsgViewHolderLottery (11) Rankings, Events & H5 Pages)`
- `[GET] UriProvider.getNewUserWelfare() -> MsgViewHolderNewUserWelfare -> MsgViewHolderNewUserWelfare (General / Other)`
- `[GET/HTTP] UriProvider.getInit() -> C١٤٦١ (General / Other)`
- `[H5/GET] UriProvider.getConfigUrl() -> C١٤٦١ (11) Rankings, Events & H5 Pages)`
- `[GET/HTTP] UriProvider.getCountryList() -> C١٤٦١ (General / Other)`
- `[GET/HTTP] UriProvider.getHomeRoomTagList() -> C١٤٦١ (General / Other)`
- `[GET/HTTP] UriProvider.getPoundCfg() -> PlantBeanPresenter (General / Other)`
- `[GET/HTTP] UriProvider.getPoundEggFreeTimes() -> PlantBeanPresenter (5) Bombs, LuckyBoxes & Games)`
- `[GET/HTTP] UriProvider.getPlantBeanRuleList() -> PlantBeanRuleListPresenter (General / Other)`
- `[GET/HTTP] UriProvider.getPoundEggRank() -> PlantRankListPresenter (5) Bombs, LuckyBoxes & Games)`
- `[GET/HTTP] UriProvider.getPoundEggRewords() -> PlantRewardListPresenter (5) Bombs, LuckyBoxes & Games)`
- `[GET/HTTP] UriProvider.getPoundEggRewordRecord() -> PlantRewardListPresenter (5) Bombs, LuckyBoxes & Games)`
- `[GET/HTTP] UriProvider.getLuckyDrawBroadcast() -> LuckyDrawPresenter (5) Bombs, LuckyBoxes & Games)`
- `[GET/HTTP] UriProvider.getLuckyDrawInfo() -> LuckyDrawPresenter (5) Bombs, LuckyBoxes & Games)`
- `[GET/HTTP] UriProvider.getLuckyDrawRecord() -> LuckyDrawPresenter (5) Bombs, LuckyBoxes & Games)`
- `[POST/HTTP] UriProvider.sendGiftV3() -> SendGiftPresenter (6) Gifts, Backpack & SVGA)`
- `[GET/HTTP] UriProvider.getCountryVideoRoom() -> HomePresenter (10) Family, Club & Moments (Dynamic))`
- `[GET/HTTP] UriProvider.getHomeTopInfo() -> HomePresenter (General / Other)`
- `[GET/HTTP] UriProvider.getHomeVideoRoom() -> HomePresenter (10) Family, Club & Moments (Dynamic))`
- `[GET/HTTP] UriProvider.getRoomAttentionById() -> HomePresenter (8) User Profile, Badges, Levels & Social)`
- `[GET/HTTP] UriProvider.getTagVideoRoom() -> HomePresenter (10) Family, Club & Moments (Dynamic))`
- `[GET/HTTP] UriProvider.getVideoRoomContinents() -> HomePresenter (10) Family, Club & Moments (Dynamic))`
- `[GET/HTTP] UriProvider.getNewUserRewards() -> MainPresenter (General / Other)`
- `[GET/HTTP] UriProvider.getPopUpBanner() -> MainPresenter (11) Rankings, Events & H5 Pages)`
- `[GET/HTTP] UriProvider.getResourceAll() -> MainPresenter (General / Other)`
- `[GET/HTTP] UriProvider.getSignInMissions() -> MainPresenter (11) Rankings, Events & H5 Pages)`
- `[GET/HTTP] UriProvider.getSvipUpgradePopup() -> MainPresenter (4) VIP & Noble System)`
- `[HTTP] UriProvider.postSignInMission() -> MainPresenter (11) Rankings, Events & H5 Pages)`
- `[POST/HTTP] UriProvider.modifyPwdByFirebaseAuth() -> LoginPresenter (1) Auth, Account & Security)`
- `[POST/HTTP] UriProvider.modifyPwdByNetEaseAuth() -> LoginPresenter (1) Auth, Account & Security)`
- `[POST/HTTP] UriProvider.deleteVisitedRecord() -> MainMessagePresenter (General / Other)`
- `[GET/HTTP] UriProvider.getFollowListWithVip() -> MainMessagePresenter (4) VIP & Noble System)`
- `[GET/HTTP] UriProvider.getUserBlacklist() -> MainMessagePresenter (8) User Profile, Badges, Levels & Social)`
- `[GET/HTTP] UriProvider.getFansListWithVip() -> MainMessagePresenter (4) VIP & Noble System)`
- `[GET/HTTP] UriProvider.getFriendListWithVip() -> MainMessagePresenter (4) VIP & Noble System)`
- `[GET/HTTP] UriProvider.getMyVisitorList() -> MainMessagePresenter (General / Other)`
- `[GET/HTTP] UriProvider.getVisitedList() -> MainMessagePresenter (General / Other)`
- `[GET/HTTP] UriProvider.removeUserBlacklist() -> MainMessagePresenter (8) User Profile, Badges, Levels & Social)`
- `[GET/HTTP] UriProvider.getCheckBlacklist() -> PrivateChatListPresenter (8) User Profile, Badges, Levels & Social)`
- `[GET/HTTP] UriProvider.getRankList() -> RankListPresenter (11) Rankings, Events & H5 Pages)`
- `[GET/HTTP] UriProvider.getRankAreaList() -> RankListPresenter (11) Rankings, Events & H5 Pages)`
- `[GET/HTTP] UriProvider.getAudioRoomContributeList() -> RankingListPresenter (2) Voice/Audio Room, Mic & PK)`
- `[GET/HTTP] UriProvider.getRankingList() -> RankingListPresenter (11) Rankings, Events & H5 Pages)`
- `[GET/HTTP] UriProvider.getRoomLuckyDetailList() -> RedPackagePresenter (5) Bombs, LuckyBoxes & Games)`
- `[GET/HTTP] UriProvider.getAllFans() -> DressUpPresenter (8) User Profile, Badges, Levels & Social)`
- `[GET/HTTP] UriProvider.getCustomInfo() -> CustomRoomBackgroundActivity (General / Other)`
- `[GET/HTTP] UriProvider.getClosedInfo() -> RoomFinishedActivity (General / Other)`
- `[GET/HTTP] UriProvider.getLiveRoomFinish() -> VideoRoomMasterFinishedActivity (General / Other)`
- `[GET/HTTP] UriProvider.queryBlockedLive() -> VideoRoomMasterFinishedActivity (General / Other)`
- `[H5/GET] BaseUrl.getVideoWaterMarkIconUrl() -> VideoWaterMarkTxtBgAdapter (10) Family, Club & Moments (Dynamic))`
- `[H5/GET] BaseUrl.getGameSeasonUrl() -> C١٤٦٥ (11) Rankings, Events & H5 Pages)`
- `[GET/HTTP] UriProvider.getRoomModeCpInfo() -> AudioRoomDetailFragment (General / Other)`
- `[GET/HTTP] UriProvider.getPairingTime() -> AudioRoomDetailFragment (General / Other)`
- `[H5/GET] BaseUrl.getAudioPkRuleUrl() -> AudioRoomDetailFragment (2) Voice/Audio Room, Mic & PK)`
- `[H5/GET] BaseUrl.getAnchorAuthenticationUrl() -> LivePreviewFragment (1) Auth, Account & Security)`
- `[H5/GET] BaseUrl.getUserAgreementUrl() -> LivePreviewFragment (11) Rankings, Events & H5 Pages)`
- `[H5/GET] BaseUrl.getAnchorStarTaskUrl() -> AbstractC١٥٠٤ (3) Live Rooms & Moderation)`
- `[H5/GET] BaseUrl.getRoomHourlyRankRuleUrl() -> C١٤٨٨ (11) Rankings, Events & H5 Pages)`
- `[H5/GET] BaseUrl.getGameLuckFruitUrl() -> RoomGameDetailFragment (11) Rankings, Events & H5 Pages)`
- `[H5/GET] BaseUrl.getGameSeatUrl() -> RoomGameDetailFragment (2) Voice/Audio Room, Mic & PK)`
- `[H5/GET] BaseUrl.getLuckyPoundHalfRuleUrl() -> LuckyPoundView (5) Bombs, LuckyBoxes & Games)`
- `[GET/HTTP] UriProvider.getFreeBarrages() -> InputMsgView (General / Other)`
- `[GET/HTTP] UriProvider.getSearchList() -> C١٥٧٩ (General / Other)`
- `[H5/GET] BaseUrl.getDikaStarTaskUrl() -> StarTaskFloatView (11) Rankings, Events & H5 Pages)`
- `[H5/GET] BaseUrl.getVideoWaterMarkBgUrl() -> VideoWaterMarkView (10) Family, Club & Moments (Dynamic))`
- `[H5/GET] BaseUrl.getGuildRankUrl() -> C١٦٠١ (10) Family, Club & Moments (Dynamic))`
- `[H5/GET] BaseUrl.getVipPrivilegeUrl() -> VideoRoomOnlineDialog (4) VIP & Noble System)`
- `[GET/HTTP] UriProvider.getAudioPKHomeData() -> AudioPkCreatePkDialogFragment (2) Voice/Audio Room, Mic & PK)`
- `[GET/HTTP] UriProvider.getAudioPKRankData() -> AudioPkRankDialog (2) Voice/Audio Room, Mic & PK)`
- `[H5/GET] BaseUrl.getGameTurntableRuleUrl() -> TurntableCreateDialog (11) Rankings, Events & H5 Pages)`
- `[H5/GET] BaseUrl.getGameTurntableRankUrl() -> TurntableCreateDialog (11) Rankings, Events & H5 Pages)`
- `[GET] UriProvider.getLuckyGiftReturnGold() -> GiftPagerSelector -> GiftPagerSelector (DTO: Double) (5) Bombs, LuckyBoxes & Games)`
- `[GET] UriProvider.getUserExperInfo() -> GiftPagerSelector -> GiftPagerSelector (DTO: UserExperInfo) (8) User Profile, Badges, Levels & Social)`
- `[GET] UriProvider.getGiftInHallOfFame() -> GiftPagerSelector -> GiftPagerSelector (DTO: InHallOfFameInfo) (6) Gifts, Backpack & SVGA)`
- `[GET] UriProvider.getBirthdayUnlockGift() -> GiftPagerSelector -> GiftPagerSelector (DTO: RoomModelBirthdayGiftLockInfo) (6) Gifts, Backpack & SVGA)`
- `[H5/GET] BaseUrl.getUserUpgradeRewardUrl() -> GiftPagerSelector (8) User Profile, Badges, Levels & Social)`
- `[H5/GET] BaseUrl.getMyLevelUrl() -> GiftPagerSelector (8) User Profile, Badges, Levels & Social)`
- `[H5/GET] BaseUrl.getFirstChargeUrl() -> GiftPagerSelector (9) Wallet, Recharge & Agency)`
- `[GET/HTTP] UriProvider.getMultiConnectMicroApplyList() -> C١٦٢٧ (2) Voice/Audio Room, Mic & PK)`
- `[HTTP] UriProvider.postHangOutConnectMic() -> C١٦٢٧ (2) Voice/Audio Room, Mic & PK)`
- `[POST/HTTP] UriProvider.sendWholeGiftV4() -> C١٦٢٧ (6) Gifts, Backpack & SVGA)`
- `[POST/HTTP] UriProvider.sendGiftV4() -> C١٦٢٧ (6) Gifts, Backpack & SVGA)`
- `[GET/HTTP] UriProvider.getEnterRoomFailReport() -> C١٦٢٧ (General / Other)`
- `[GET/HTTP] UriProvider.getMicApplyList() -> C١٦٢٧ (2) Voice/Audio Room, Mic & PK)`
- `[GET/HTTP] UriProvider.getRoomMovieList() -> C١٦٢٩ (General / Other)`
- `[GET/HTTP] UriProvider.getBirthdayProgress() -> AudioRoomDetailPresenter (General / Other)`
- `[GET/HTTP] UriProvider.getRoomBackList() -> CustomRoomBackgroundPresenter (General / Other)`
- `[GET/HTTP] UriProvider.getAudioPkFriendsList() -> AudioPkPresenter (2) Voice/Audio Room, Mic & PK)`
- `[GET/HTTP] UriProvider.getRoomMoviePlayerInfo() -> BaseRoomDetailPresenter (General / Other)`
- `[GET/HTTP] UriProvider.getVideoLiveMissionRule() -> BaseRoomDetailPresenter (10) Family, Club & Moments (Dynamic))`
- `[GET/HTTP] UriProvider.getlockMicroPhone() -> BaseRoomDetailPresenter (1) Auth, Account & Security)`
- `[GET/HTTP] UriProvider.getGoogleTranslate() -> BaseRoomDetailPresenter (General / Other)`
- `[POST/HTTP] UriProvider.createRoomLuckyBag() -> BaseRoomDetailPresenter (5) Bombs, LuckyBoxes & Games)`
- `[GET/HTTP] UriProvider.getRoomLevelContributionRank() -> BaseRoomDetailPresenter (8) User Profile, Badges, Levels & Social)`
- `[GET/HTTP] UriProvider.getBaishunGameCode() -> BaseRoomDetailPresenter (General / Other)`
- `[GET/HTTP] UriProvider.getVideoLiveMissionTask() -> BaseRoomDetailPresenter (10) Family, Club & Moments (Dynamic))`

## 3. نماذج DTOs (79)
### `BlackListInfo`
- `endRow: int`
- `firstPage: int`
- `hasNextPage: boolean`
- `hasPreviousPage: boolean`
- `isFirstPage: boolean`
- `isLastPage: boolean`
- `lastPage: int`
- `list: List<ListBean>`
- `navigateFirstPage: int`
- `navigateLastPage: int`
- `navigatePages: int`
- `navigatepageNums: List<Integer>`
- `nextPage: int`
- `pageNum: int`
- `pageSize: int`
- `pages: int`
- `prePage: int`
- `size: int`
- `startRow: int`
- `total: int`
- `avatar: String`
- `blackId: int`
- `blacklistUid: int`
- `createTime: long`

### `DressUpInfo`
- `allowPurse: boolean`
- `backgroundPicUrl: String`
- `bubbleId: int`
- `bubbleName: String`
- `carCustomize: List<SVGADynamicEntityInfo>`
- `carId: int`
- `carName: String`
- `color: String`
- `createTime: long`
- `daysRemaining: String`
- `effectiveTime: String`
- `entryEffectId: int`
- `entryEffectName: String`
- `floatScreenId: int`
- `floatScreenName: String`
- `goldPrice: int`
- `hasVapPic: boolean`
- `hasVggPic: boolean`
- `headwearCustomize: List<SVGADynamicEntityInfo>`
- `headwearId: int`
- `headwearName: String`
- `homeDecorationId: int`
- `homeDecorationName: String`
- `infoCardId: int`

### `GiftBroadcastInfo`
- `gameId: int`
- `gear: int`
- `giftId: int`
- `giftName: List<String>`
- `giftNum: int`
- `goldNum: int`
- `id: long`
- `original: int`
- `outputGold: int`
- `picUrl: String`
- `proportion: int`
- `receiveCountry: String`
- `receiveHeadwearCustomize: List<SVGADynamicEntityInfo>`
- `receiveHeadwearUrl: String`
- `receiveHeadwearVggUrl: String`
- `receivedAvatar: String`
- `receivedNick: String`
- `receivedNo: long`
- `receivedUid: long`
- `roomType: int`
- `roomUid: long`
- `sendAvatar: String`
- `sendCountry: String`
- `sendHeadwearCustomize: List<SVGADynamicEntityInfo>`

### `GiftInfo`
- `celebrityErbanNo: long`
- `displayable: boolean`
- `gifFile: String`
- `gifUrl: String`
- `giftCustomName: String`
- `giftId: int`
- `giftName: String`
- `giftNum: int`
- `giftType: int`
- `giftUrl: String`
- `goldPrice: int`
- `hasEffect: boolean`
- `hasGifPic: boolean`
- `hasLatest: boolean`
- `hasTimeLimit: boolean`
- `hasVapPic: boolean`
- `hasVggPic: boolean`
- `isAdaptiveGift: boolean`
- `isLuckyGift: boolean`
- `isNobleGift: boolean`
- `isVoice: boolean`
- `luckyGiftTips: String`
- `picUrl: String`
- `relationshipType: int`

### `GiftReceiveInfo`
- `avatar: String`
- `bigGift: int`
- `comboCount: long`
- `comboFrequencyCount: long`
- `comboId: long`
- `giftId: int`
- `giftInfo: GiftInfo`
- `giftNum: int`
- `giftSendTime: long`
- `headwearName: String`
- `headwearUrl: String`
- `headwearVggUrl: String`
- `isRelatedToMe: boolean`
- `isWholeMic: boolean`
- `isWholeRoom: boolean`
- `nick: String`
- `personCount: int`
- `roomId: String`
- `roomIdList: List<Integer>`
- `roomType: int`
- `svipAnonymousEnable: boolean`
- `svipLv: int`
- `targetAvatar: String`
- `targetNick: String`

### `RankItemInfo`
- `age: int`
- `avatar: String`
- `charmLevel: int`
- `charmLevelPic: String`
- `countryIcon: String`
- `distance: double`
- `erbanNo: long`
- `experLevel: int`
- `experLevelPic: String`
- `gameDrawable: int`
- `gameType: int`
- `gender: int`
- `hasPrettyErbanNo: boolean`
- `headwearCustomize: List<SVGADynamicEntityInfo>`
- `headwearUrl: String`
- `headwearVggUrl: String`
- `hideNo: boolean`
- `itemType: int`
- `livingRoomType: int`
- `medalList: List<String>`
- `nick: String`
- `noLevel: int`
- `recordTime: long`
- `roomOpenFlag: boolean`

### `RoomEvent`
- `account: String`
- `audioMicroVolumeExceptionUid: String`
- `barrageMsg: String`
- `blockInfo: BlockInfo`
- `chatRoomMember: IMChatRoomMember`
- `clientType: String`
- `code: int`
- `feeRoomReceiveSum: int`
- `freeMicroState: boolean`
- `fullScreenText: String`
- `giftId: int`
- `homeRoom: HomeRoom`
- `isBanSendMsg: boolean`
- `isLianMicroAgree: boolean`
- `isMovieRestartPlay: boolean`
- `isSwitchMicroPos: boolean`
- `json: String`
- `localMoviePlaybackEnded: boolean`
- `luckyBagInfo: LuckyBagInfo`
- `luckyPoundBannerInfo: LuckyPoundBannerInfo`
- `mChatRoomMessage: ChatRoomMessage`
- `messageId: String`
- `micPositionList: List<RtcVolumeInfo>`
- `micType: int`

### `ComboGiftVoInfo`
- `avatar: String`
- `comboCount: long`
- `comboFrequencyCount: long`
- `comboId: String`
- `content: String`
- `currentNum: int`
- `giftAnim: GiftAnim`
- `giftId: long`
- `giftSendTime: long`
- `giftUrl: String`
- `headwearUrl: String`
- `headwearVggUrl: String`
- `ignoreComboCount: int`
- `isApiRequest: boolean`
- `nick: String`
- `relationshipType: int`
- `startTime: long`
- `svipAnonymousEnable: boolean`
- `svipLv: int`
- `targetAvatar: String`
- `targetNick: String`
- `uid: long`
- `useGiftPurseGold: int`

### `VideoCallInfo`
- `anchorMsg: String`
- `anchorUid: long`
- `avatar: String`
- `callId: long`
- `callPrice: long`
- `closeType: int`
- `gender: int`
- `goldRecordType: int`
- `id: long`
- `matchUid: long`
- `msg: String`
- `nick: String`
- `point: long`
- `price: long`
- `refuseType: int`
- `remainTime: long`
- `second: int`
- `settingPrice: long`
- `state: int`
- `time: long`
- `type: int`

### `AudioPkInfoDTO`
- `avatar: String`
- `giftUrl: String`
- `goldReward: double`
- `guildGroup: String`
- `guildId: String`
- `guildName: String`
- `guildUrl: String`
- `initiatorUid: long`
- `integral: int`
- `joinCount: int`
- `nick: String`
- `rank: int`
- `rankText: String`
- `result: int`
- `rewardList: List<AudioPkTopInfo>`
- `roomId: int`
- `top: List<AudioPkTopInfo>`
- `userNo: String`
- `value: double`
- `winRate: int`

### `LuckyGiftAttachment`
- `avatar: String`
- `comboId: long`
- `gear: Integer`
- `giftAnim: GiftAnim`
- `giftName: String`
- `giftPicUrl: String`
- `headwearCustomize: List<SVGADynamicEntityInfo>`
- `headwearUrl: String`
- `headwearVggUrl: String`
- `nick: String`
- `outputGold: double`
- `playSoundEffect: Boolean`
- `proportion: double`
- `roomType: int`
- `roomUid: long`
- `showBigWin: Boolean`
- `showRebateInfo: Boolean`
- `svipAnonymousEnable: boolean`
- `svipLv: int`
- `uid: long`

### `RankingItemInfo`
- `avatar: String`
- `charmLevel: int`
- `charmLevelPic: String`
- `ctrbUid: long`
- `diamondSum: String`
- `experLevel: int`
- `experLevelPic: String`
- `gender: int`
- `goldSum: int`
- `headwearCustomize: List<SVGADynamicEntityInfo>`
- `headwearVggUrl: String`
- `headwear_url: String`
- `nick: String`
- `rankingAvatarId: int`
- `sumGold: long`
- `svipAnonymousEnable: boolean`
- `svipLv: int`
- `videoRoomExperLevel: int`
- `videoRoomExperLevelPic: String`
- `vipGrade: int`

### `LuckyPoundBannerInfo`
- `avatar: String`
- `giftName: String`
- `grade: String`
- `nick: String`
- `roomId: long`
- `roomType: int`
- `roomUid: long`
- `showEgg: boolean`
- `time: int`
- `timestamp: long`
- `title: String`
- `type: int`
- `uid: long`
- `url: String`
- `rocketWater: String`
- `rocketTime: String`
- `rocketGrade: String`
- `blastGrade: String`

### `GameFullBannerAttachment`
- `avatar: String`
- `bgVggUrl: String`
- `count: int`
- `erbanNo: Long`
- `gameConfigId: int`
- `gameType: int`
- `giftName: String`
- `giftNum: int`
- `headwearCustomize: List<SVGADynamicEntityInfo>`
- `headwearUrl: String`
- `headwearVggUrl: String`
- `isFull: boolean`
- `nick: String`
- `picUrl: String`
- `rewardType: int`
- `totalGold: int`
- `uid: long`

### `LuckyBagInfo`
- `avatar: String`
- `bagNum: int`
- `bagStatus: int`
- `bagType: String`
- `gold: int`
- `grabBagNum: int`
- `hadGrab: boolean`
- `itemType: int`
- `luckyBagsId: long`
- `nick: String`
- `recordTime: long`
- `remainSecond: int`
- `roomType: int`
- `roomUid: long`
- `totalGold: long`
- `uid: long`
- `vipGrade: int`

### `RoomRankInfo`
- `avatar: String`
- `charmLevel: int`
- `charmLevelPic: String`
- `ctrbUid: long`
- `diamondSum: String`
- `experLevel: int`
- `experLevelPic: String`
- `gender: int`
- `headwearCustomize: List<SVGADynamicEntityInfo>`
- `headwearUrl: String`
- `headwearVggUrl: String`
- `nick: String`
- `videoRoomExperLevel: int`
- `videoRoomExperLevelPic: String`
- `vipGrade: int`
- `goldSum: int`
- `sumGold: int`

### `AudioPKPanelInfoAttachment`
- `countdown: long`
- `end: long`
- `giftUrl: String`
- `guildRank: int`
- `inviteMode: boolean`
- `join: int`
- `opponentJoin: int`
- `opponentWinRate: double`
- `pkId: int`
- `preTime: long`
- `rank: int`
- `rewardList: List<AudioPkTopInfo>`
- `start: long`
- `toUserInfo: AudioPkInfoDTO`
- `userInfo: AudioPkInfoDTO`
- `winRate: double`

### `RoomLevelInfo`
- `avatar: String`
- `currentExp: int`
- `erbanNo: long`
- `hasPrettyErbanNo: boolean`
- `managers: List<RoomLevelManagerInfo>`
- `noLevel: int`
- `rankVoList: List<RoomLevelContributionItemInfo>`
- `roomDesc: String`
- `roomLv: int`
- `roomLvIcon: String`
- `roomNotice: String`
- `roomType: int`
- `roomUid: long`
- `title: String`
- `totalExp: int`
- `vipGrade: int`

### `VideoRoomTagInfo`
- `children: String`
- `createTime: long`
- `defPic: String`
- `description: String`
- `id: int`
- `isHot: int`
- `istop: boolean`
- `name: String`
- `optPic: String`
- `pict: String`
- `seq: int`
- `status: boolean`
- `subRoomTags: List<VideoRoomTagInfo>`
- `tmpint: int`
- `tmpstr: String`
- `type: int`

### `CommonParamUtil`
- `os: JsonKey`
- `osVersion: JsonKey`
- `app: JsonKey`
- `ispType: JsonKey`
- `netType: JsonKey`
- `model: JsonKey`
- `appVersion: JsonKey`
- `appCode: JsonKey`
- `language: JsonKey`
- `deviceId: JsonKey`
- `isSimulator: JsonKey`
- `simulatorName: JsonKey`
- `systemLanguage: JsonKey`
- `channel: JsonKey`
- `simCountry: JsonKey`

### `MedalInfo`
- `details: String`
- `effectiveTime: String`
- `getTime: long`
- `grade: int`
- `have: boolean`
- `id: int`
- `isVipPit: boolean`
- `medalCustomize: List<SVGADynamicEntityInfo>`
- `name: String`
- `pit: int`
- `state: boolean`
- `type: int`
- `url: String`
- `urlMin: String`
- `vggUrl: String`

### `Missions`
- `beginnerMissions: List<BeginnerMissions>`
- `checkInMissions: List<CheckInMissions>`
- `continuousMissions: List<ContinuousMissions>`
- `dailyMissions: List<DailyMissions>`
- `mcoinNum: int`
- `completeDate: String`
- `freebiesId: int`
- `freebiesType: int`
- `mcoinAmount: int`
- `missionId: int`
- `missionName: String`
- `missionStatus: int`
- `needDays: int`
- `picUrl: String`
- `scheme: String`

### `AbstractC١٦٩٨`
- `af_uid: JsonKey`
- `af_date: JsonKey`
- `af_event: JsonKey`
- `af_is_first: JsonKey`
- `af_is_debug: JsonKey`
- `purchaseState: JsonKey`
- `obfuscatedAccountId: JsonKey`
- `obfuscatedProfileId: JsonKey`
- `type: JsonKey`
- `signtureData: JsonKey`
- `signture: JsonKey`
- `orderId: JsonKey`

### `AttentionInfo`
- `avatar: String`
- `fansNum: long`
- `gender: int`
- `inRoom: boolean`
- `nick: String`
- `operatorStatus: int`
- `title: String`
- `type: int`
- `uid: long`
- `uidList: List<Long>`
- `userInRoom: RoomInfo`
- `valid: boolean`

### `AttentionNormalInfo`
- `avatar: String`
- `erbanNo: long`
- `gender: int`
- `isFollow: boolean`
- `nick: String`
- `roomType: int`
- `roomUid: long`
- `svipAnonymousEnable: boolean`
- `svipLv: int`
- `uid: long`
- `vggUrl: String`
- `vipGrade: int`

### `BurstGiftAttachment`
- `avatar: String`
- `giftId: int`
- `giftName: String`
- `giftNum: int`
- `giftType: int`
- `nick: String`
- `picUrl: String`
- `sendAvatar: String`
- `sendNick: String`
- `sendUid: long`
- `uid: long`
- `vggUrl: String`

### `FriendInfo`
- `avatar: String`
- `fansNum: long`
- `gender: int`
- `inRoom: boolean`
- `nick: String`
- `operatorStatus: int`
- `title: String`
- `type: int`
- `uid: long`
- `uidList: List<Long>`
- `userInRoom: RoomInfo`
- `valid: boolean`

### `FriendNormalInfo`
- `avatar: String`
- `erbanNo: long`
- `gender: int`
- `isFollow: boolean`
- `nick: String`
- `roomType: int`
- `roomUid: long`
- `svipAnonymousEnable: boolean`
- `svipLv: int`
- `uid: long`
- `vggUrl: String`
- `vipGrade: int`

### `RoomLevelManagerInfo`
- `account: long`
- `age: int`
- `avatar: String`
- `charm_level_pic: String`
- `countryFlag: String`
- `gender: int`
- `headwear_customize: List<SVGADynamicEntityInfo>`
- `headwear_url: String`
- `headwear_vgg_url: String`
- `nick: String`
- `video_room_exper_level_pic: String`
- `vip: VipDetailInfo`

### `CoupleInfo`
- `gender1: int`
- `gender2: int`
- `head1: String`
- `head2: String`
- `isTop: boolean`
- `nick1: String`
- `nick2: String`
- `rank: int`
- `sweet: String`
- `uid1: long`
- `uid2: long`

### `GameNotifyBannerBean`
- `avatar: String`
- `bgVggUrl: String`
- `gameConfigId: int`
- `giftName: String`
- `giftNum: int`
- `headwearCustomize: List<SVGADynamicEntityInfo>`
- `headwearUrl: String`
- `headwearVggUrl: String`
- `nick: String`
- `rewardType: int`
- `totalGold: int`

### `LuckyPoundConfigure`
- `grade1: int`
- `grade10: int`
- `grade2: int`
- `grade3: int`
- `grade4: int`
- `grade5: int`
- `grade6: int`
- `grade7: int`
- `grade8: int`
- `grade9: int`
- `show: int`

### `RoomLevelGearRewardRecordItemVO`
- `avatar: String`
- `contributePercentage: String`
- `contributeRatio: double`
- `erbanNo: long`
- `itemType: int`
- `name: String`
- `nick: String`
- `rewardAmount: double`
- `rewardAmountUnit: String`
- `rewardType: int`
- `uid: long`

### `ActionDialogInfo`
- `actAlertVersion: String`
- `actId: int`
- `actName: String`
- `alertWin: boolean`
- `alertWinLoc: String`
- `alertWinPic: String`
- `skipType: int`
- `skipUrl: String`
- `isContainsWebCDN: boolean`
- `withoutDomainUrl: String`

### `MedalWallInfo`
- `details: String`
- `grade: int`
- `have: boolean`
- `id: int`
- `medalCustomize: List<SVGADynamicEntityInfo>`
- `name: String`
- `time: long`
- `type: int`
- `url: String`
- `vggUrl: String`

### `ChargeItemInfo`
- `channel: int`
- `chargeProdId: String`
- `giftGoldNum: int`
- `isSelected: boolean`
- `money: double`
- `prodDesc: String`
- `prodName: String`
- `prodNameNew: String`
- `specialDesc: String`

### `EggGiftInfo`
- `createTime: long`
- `giftId: int`
- `giftName: String`
- `giftNum: int`
- `giftType: int`
- `goldCost: int`
- `goldPrice: int`
- `picUrl: String`
- `vggUrl: String`

### `MicroApplyInfo`
- `avatar: String`
- `experLevel: int`
- `gender: int`
- `hasOperator: boolean`
- `nick: String`
- `score: int`
- `type: int`
- `uid: long`
- `vipGrade: int`

### `RoomLevelContributionRankItemInfo`
- `avatar: String`
- `diffTotalNum: double`
- `diffTotalNumUnit: String`
- `erbanNo: long`
- `nick: String`
- `seqNo: int`
- `totalNum: double`
- `totalNumUnit: String`
- `uid: long`

### `UserExperInfo`
- `avatar: String`
- `exp: long`
- `leftGoldNum: long`
- `levelName: String`
- `levelPercent: double`
- `levelPic: String`
- `levelSeq: int`
- `maxLevel: boolean`
- `uid: long`

### `VipDetailInfo`
- `hasAntiKick: boolean`
- `hasAntiMute: boolean`
- `hasEntranceEffect: boolean`
- `hasVipGift: boolean`
- `hasVipSeat: boolean`
- `vggUrl: String`
- `vipGrade: int`
- `vipName: String`
- `vipPic: String`

### `AudioPKInviteAttachment`
- `avatar: String`
- `countdown: long`
- `guildName: String`
- `inviteUid: String`
- `roomId: int`
- `uid: long`
- `userNick: String`
- `userNo: String`

### `AudioPkRankInfo`
- `countdown: long`
- `inMatching: Boolean`
- `inPk: Boolean`
- `now: long`
- `rankList: List<AudioPkRankItemBean>`
- `self: AudioPkRankItemBean`
- `title: String`
- `lastTitle: String`

### `BanAnchorInfo`
- `blockId: int`
- `date: long`
- `details: String`
- `endDate: long`
- `errmsg: String`
- `reason: String`
- `reasonCode: int`
- `type: String`

### `BannerInfo`
- `active: boolean`
- `bannerCustomize: List<SVGADynamicEntityInfo>`
- `bannerId: int`
- `bannerName: String`
- `bannerPic: String`
- `skipType: int`
- `skipUri: String`
- `vggUrl: String`

### `FirstChargeInfo`
- `awards: List<FirstChargeRewardInfo>`
- `chargeProdId: String`
- `completed: boolean`
- `desc: String`
- `gear: int`
- `price: String`
- `received: boolean`
- `showUp: boolean`

### `LuckyBagRecordInfo`
- `avatar: String`
- `bagNum: int`
- `grabBagNum: int`
- `nick: String`
- `records: List<LuckyBagInfo>`
- `totalGold: int`
- `uid: long`
- `vipGrade: int`

### `LuckyDrawGetRewardItemInfo`
- `broadcast: boolean`
- `count: int`
- `giftId: long`
- `goldValue: int`
- `icon: String`
- `name: String`
- `prizeId: int`
- `rewardType: int`

### `LuckyDrawRecordInfo`
- `count: int`
- `giftId: long`
- `goldValue: int`
- `icon: String`
- `name: String`
- `prizeId: int`
- `rewardType: int`
- `time: long`

### `RoomLuckyTips`
- `avatar: String`
- `golds: long`
- `html: String`
- `msg: String`
- `nick: String`
- `notShowUids: List<Long>`
- `roomId: long`
- `roomUserNick: String`

### `UserExperienceUpdateInfo`
- `charmLevelPic: String`
- `charmLevelSeq: int`
- `experienceLevelPic: String`
- `experienceLevelSeq: int`
- `msg: String`
- `uid: int`
- `videoRoomLevelPic: String`
- `videoRoomLevelSeq: int`

### `WalletInfo`
- `amount: int`
- `depositNum: int`
- `diamondNum: double`
- `goldNum: double`
- `isFirstCharge: boolean`
- `isFirstChargeMonthly: boolean`
- `redbeanNum: double`
- `uid: long`

### `WeekFirstChargeInfo`
- `amount: double`
- `channel: int`
- `chargeGold: long`
- `chargeProdId: String`
- `money: double`
- `prodDesc: String`
- `rewards: List<WeekFirstChargeRewardInfo>`
- `totalGold: long`

### `AnchorMissionInfo`
- `hasNextMission: boolean`
- `missionId: int`
- `nextDiamondNum: long`
- `nextLiveTime: long`
- `nextMissionId: int`
- `roomAvatarIcon: String`
- `starIcon: String`

### `AudioPkHomeInfo`
- `inMatching: Boolean`
- `inPk: Boolean`
- `integral: int`
- `joinCount: int`
- `rank: int`
- `rankText: String`
- `winRate: int`

### `C١٢٣٠`
- `project: JsonKey`
- `namespace: JsonKey`
- `lastKnownVersionNumber: JsonKey`
- `last_template_version: JsonKey`
- `appId: JsonKey`
- `sdkVersion: JsonKey`
- `appInstanceId: JsonKey`

### `FansInfo`
- `avatar: String`
- `erbanNo: long`
- `isMyFriend: boolean`
- `isSelect: boolean`
- `nick: String`
- `uid: long`
- `valid: boolean`

### `FirstChargeRewardInfo`
- `count: int`
- `giftId: int`
- `name: String`
- `picUrl: String`
- `type: String`
- `vapUrl: String`
- `vggUrl: String`

### `GiftWallInfo`
- `giftId: int`
- `giftName: String`
- `hide: int`
- `itemType: int`
- `picUrl: String`
- `receiveCount: int`
- `uid: long`

### `MedalDetailInfo`
- `detail: String`
- `grade: int`
- `medalCustomize: List<SVGADynamicEntityInfo>`
- `name: String`
- `time: long`
- `url: String`
- `vggUrl: String`

## 4. قواعد البيانات (Room & SQLite)


- `SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1`
- `SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name`
- `SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?`
- `CREATE INDEX events_backend_id on events(context_id)`
- `ALTER TABLE transport_contexts ADD COLUMN extras BLOB`
- `DROP INDEX contexts_backend_priority`
- `ALTER TABLE events ADD COLUMN payload_encoding TEXT`
- `ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1`
- `DROP TABLE IF EXISTS event_payloads`
- `DROP TABLE IF EXISTS log_event_dropped`
- `DROP TABLE IF EXISTS global_log_event_state`
- `CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)`
- `ALTER TABLE events ADD COLUMN product_id INTEGER`
- `ALTER TABLE events ADD COLUMN pseudonymous_id TEXT`
- `ALTER TABLE events ADD COLUMN experiment_ids_clear_blob BLOB`
- `ALTER TABLE events ADD COLUMN experiment_ids_encrypted_blob BLOB`
- `PRAGMA busy_timeout=0;`
- `DROP TABLE events`
- `DROP TABLE event_metadata`
- `DROP TABLE transport_contexts`
- `CREATE TABLE lookupDB (host TEXT PRIMARY KEY,result TEXT)`
- `DROP TABLE IF EXISTS lookupDB`
- `SELECT log_source, reason, events_dropped_count FROM log_event_dropped`
- `SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name`
- `SELECT 1 FROM events WHERE context_id = ? LIMIT 1`
- `SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?`

## 5. مفاتيح التخزين المحلي (SharedPreferences / MMKV — 50)
- `proxy_retention`
- `internal_share_data`
- `userLanguage`
- `performance`
- `KEY_AGORA_BUNDLE_PATH`
- `KEY_AI_FACE_PROCESSOR_PATH`
- `KEY_AI_FACE_PROCESSOR_SUCCESS`
- `KEY_BAISHUN_GAME_CONFIG`
- `KEY_CALL_MATCH_POOL_DETAIL_INFO`
- `KEY_DEBUG_ENV`
- `KEY_FACE_BEAUTIFICATION_PATH`
- `KEY_FACE_BEAUTIFICATION_SUCCESS`
- `KEY_FIREBASE_AUTH_INFO_LIST`
- `KEY_HAS_CLICK_30_MIC`
- `KEY_HAS_CLICK_ROOM_MALL`
- `KEY_HIDE_RISK_CONTENT`
- `KEY_HOME_POPULAR_TAG`
- `KEY_INIT_TURING`
- `KEY_KOOM_MONITOR_INFO`
- `KEY_LOGIN_PHONE`
- `KEY_NIM_LOGININFO`
- `KEY_ONLINE_ASSETS_JSON`
- `KEY_PIP_PERMISSION_REQUEST_COUNT`
- `KEY_RELOAD_COUNTRY_1`
- `KEY_ROOM_PUBLIC_GIFT_INFO`
- `KEY_SPLASH_COUNT`
- `KEY_VIDEO_WATER_MARK_INFO`
- `KEY_YOUTUBE_PLAYER_VOLUME`
- `BuglySdkInfos`
- `b218ad913b`
- `proxy_notification_initialized`
- `bnc_timeout`
- `bnc_connect_timeout`
- `HTTPDNSFile`
- `httpdnsIps_timestamp`
- `httpdnsIps`
- `httpType`
- `bnc_branch_view_use_`
- `com.google.firebase.crashlytics`
- `existing_instance_identifier`
- `com.google.firebase.auth.internal.ProcessDeathHelper`
- `statusCode`
- `statusMessage`
- `timestamp`
- `firebaseAppName`
- `bnc_is_full_app_conversion`
- `USER_CANCELLED`
- `TOKEN_EXPIRED`
- `USER_NOT_FOUND`
- `USER_DISABLED`

## 6. Manifest `<meta-data>` و `BuildConfig`
- `com.juxiao.jni.test` = `ca-app-pub-3940256099942544~3347511713`
- `com.google.firebase.messaging.default_notification_color` = `@color/ak`
- `com.google.firebase.messaging.default_notification_icon` = `@mipmap/l5`
- `io.branch.sdk.BranchKey` = `key_live_pf3sFf2wGM4LyGg1Jcsy7ocmBqo3vsRx`
- `io.branch.sdk.BranchKey.test` = `key_test_ebZqtj6tPJ9GvJoZPlJzDpmdEra9ryLP`
- `androidx.work.WorkManagerInitializer` = `androidx.startup`
- `androidx.emoji2.text.EmojiCompatInitializer` = `androidx.startup`
- `androidx.lifecycle.ProcessLifecycleInitializer` = `androidx.startup`
- `android.support.FILE_PROVIDER_PATHS` = `@xml/d`
- `android.support.FILE_PROVIDER_PATHS` = `@xml/g`
- `com.huawei.hms.client.appid` = `appid=106785379`
- `com.huawei.hms.client.cpid` = `cpid=30086000596310428`
- `android.support.FILE_PROVIDER_PATHS` = `@xml/h`
- `com.google.firebase.components:com.google.firebase.crashlytics.FirebaseCrashlyticsKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.crashlytics.CrashlyticsRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.perf.FirebasePerfKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.perf.FirebasePerfRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.sessions.FirebaseSessionsRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.messaging.FirebaseMessagingKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.messaging.FirebaseMessagingRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.remoteconfig.FirebaseRemoteConfigKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.remoteconfig.RemoteConfigRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.installations.FirebaseInstallationsKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.installations.FirebaseInstallationsRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.auth.ktx.FirebaseAuthLegacyRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.appcheck.playintegrity.FirebaseAppCheckPlayIntegrityRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.auth.FirebaseAuthRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.appcheck.FirebaseAppCheckKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.appcheck.FirebaseAppCheckRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.ktx.FirebaseCommonLegacyRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.FirebaseCommonKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.datatransport.TransportRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.abt.component.AbtRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.android.gms.cloudmessaging.FINISHED_AFTER_HANDLED` = `true`
- `com.google.android.play.billingclient.version` = `8.3.0`
- `backend:com.google.android.datatransport.cct.CctBackendFactory` = `cct`
- `com.bumptech.glide.integration.okhttp3.OkHttpGlideModule` = `GlideModule`
- `androidx.credentials.CREDENTIAL_PROVIDER_KEY` = `androidx.credentials.playservices.CredentialProviderPlayServicesImpl`
- `android.support.FILE_PROVIDER_PATHS` = `@xml/n`
- `com.juxiao.library_utils.BuildConfig.BUILD_TYPE`
- `com.juxiao.library_utils.BuildConfig.DEBUG`
- `com.juxiao.library_utils.BuildConfig.LIBRARY_PACKAGE_NAME`
- `com.kwai.koom.base.MonitorBuildConfig.INSTANCE`
- `com.tongdaxing.xchat_core.BuildConfig.BUILD_TYPE`
- `com.tongdaxing.xchat_core.BuildConfig.DEBUG`
- `com.tongdaxing.xchat_core.BuildConfig.LIBRARY_PACKAGE_NAME`
- `com.tongdaxing.xchat_framework.BuildConfig.BUILD_TYPE`
- `com.tongdaxing.xchat_framework.BuildConfig.DEBUG`
- `com.tongdaxing.xchat_framework.BuildConfig.IS_DEBUG`
- `com.tongdaxing.xchat_framework.BuildConfig.IS_RELEASE`
- `com.tongdaxing.xchat_framework.BuildConfig.LIBRARY_PACKAGE_NAME`

## 7. تفكيك التطبيقات الهجينة (React Native / Flutter / Capacitor / Unity)
- **الأطر الهجينة المكتشفة**: _Native Java/Kotlin only_
- **ملفات الأصول الهجينة المفحوصة**: 0
- **مسارات API الهجينة المستخرجة (0)**:
- None

---

# تقرير فصل كود التطبيق عن مكتبات الطرف الثالث — com.dika.mobile

- **إجمالي الكلاسات المحللة عبر JADX/DEX**: 24462
- **ملفات Java النظيفة داخل `gradle-scaffold/app/src/main/java/`**: 2632
- **كلاسات R8 المعزولة في `r8-obfuscated-bundles/`**: 2618
- **المكتبات المكتشفة في `build.gradle.kts`**: agora-rtc, appcompat, appsflyer, constraintlayout, core-ktx, coroutines, databinding, firebase-auth, firebase-core, gson, hilt, lifecycle, lottie, material, mmkv, okhttp, recyclerview, retrofit, room, viewpager2, work

## 1. حزم التطبيق الأساسية (First-Party)
| الحزمة | عدد الكلاسات |
| --- | ---: |
| First-Party (com.dika.mobile) | 1168 |

## 2. مكتبات الطرف الثالث والتعتيم (Third-Party & R8)
| المكتبة / المزود | عدد الكلاسات |
| --- | ---: |
| Other / Partner Packages | 5569 |
| Google / Firebase / Play Services | 4756 |
| NetEase IM (NIM) | 4072 |
| R8 / ProGuard Obfuscated Packages | 3152 |
| AndroidX / Jetpack | 1902 |
| Kotlin / Coroutines | 1033 |
| Agora RTC / Voice / Video | 951 |
| Storage (MMKV / Realm / SQLCipher) | 579 |
| Networking (OkHttp / Retrofit / Gson) | 553 |
| AppsFlyer / Analytics | 425 |
| Media / UI Libraries | 302 |

## 3. إصدارات المكتبات من `META-INF/*.version`
- `androidx.activity:activity` -> `1.8.0`
- `androidx.activity:activity-ktx` -> `1.8.0`
- `androidx.annotation:annotation-experimental` -> `1.4.1`
- `androidx.appcompat:appcompat` -> `1.7.1`
- `androidx.appcompat:appcompat-resources` -> `1.7.1`
- `androidx.asynclayoutinflater:asynclayoutinflater` -> `1.0.0`
- `androidx.browser:browser` -> `1.4.0`
- `androidx.cardview:cardview` -> `1.0.0`
- `androidx.constraintlayout:constraintlayout` -> `2.2.0-alpha13`
- `androidx.coordinatorlayout:coordinatorlayout` -> `1.1.0`
- `androidx.core:core` -> `1.13.1`
- `androidx.core:core-ktx` -> `1.13.1`
- `androidx.core:core-splashscreen` -> `1.2.0`
- `androidx.core:core-viewtree` -> `1.0.0`
- `androidx.credentials:credentials` -> `1.2.0-rc01`
- `androidx.credentials:credentials-play-services-auth` -> `1.2.0-rc01`
- `androidx.cursoradapter:cursoradapter` -> `1.0.0`
- `androidx.customview:customview` -> `1.1.0`
- `androidx.customview:customview-poolingcontainer` -> `1.0.0`
- `androidx.databinding:baseAdapters` -> `8.10.1`
- `androidx.databinding:databindingKtx` -> `8.10.1`
- `androidx.databinding:library` -> `8.10.1`
- `androidx.databinding:viewbinding` -> `8.10.1`
- `androidx.datastore:datastore` -> `1.1.7`
- `androidx.datastore:datastore-core` -> `1.1.7`
- `androidx.datastore:datastore-preferences` -> `1.1.7`
- `androidx.datastore:datastore-preferences-core` -> `1.1.7`
- `androidx.documentfile:documentfile` -> `1.0.0`
- `androidx.drawerlayout:drawerlayout` -> `1.1.1`
- `androidx.dynamicanimation:dynamicanimation` -> `1.0.0`
- `androidx.emoji2:emoji2` -> `1.3.0`
- `androidx.emoji2:emoji2-views-helper` -> `1.3.0`
- `androidx.exifinterface:exifinterface` -> `1.3.6`
- `androidx.fragment:fragment` -> `1.5.5`
- `androidx.fragment:fragment-ktx` -> `1.5.5`
- `androidx.interpolator:interpolator` -> `1.0.0`
- `androidx.legacy:legacy-support-core-ui` -> `1.0.0`
- `androidx.legacy:legacy-support-core-utils` -> `1.0.0`
- `androidx.legacy:legacy-support-v4` -> `1.0.0`
- `androidx.lifecycle:lifecycle-extensions` -> `2.1.0`
- `androidx.lifecycle:lifecycle-livedata` -> `2.9.4`
- `androidx.lifecycle:lifecycle-livedata-core` -> `2.9.4`
- `androidx.lifecycle:lifecycle-livedata-core-ktx` -> `2.9.4`
- `androidx.lifecycle:lifecycle-process` -> `2.9.4`
- `androidx.lifecycle:lifecycle-runtime` -> `2.9.4`
- `androidx.lifecycle:lifecycle-runtime-ktx` -> `2.9.4`
- `androidx.lifecycle:lifecycle-service` -> `2.9.4`
- `androidx.lifecycle:lifecycle-viewmodel` -> `2.9.4`
- `androidx.lifecycle:lifecycle-viewmodel-ktx` -> `2.9.4`
- `androidx.lifecycle:lifecycle-viewmodel-savedstate` -> `2.9.4`
- `androidx.loader:loader` -> `1.0.0`
- `androidx.localbroadcastmanager:localbroadcastmanager` -> `1.0.0`
- `androidx.media:media` -> `1.0.0`
- `androidx.print:print` -> `1.0.0`
- `androidx.profileinstaller:profileinstaller` -> `1.4.1`
- `androidx.recyclerview:recyclerview` -> `1.4.0`
- `androidx.room:room-runtime` -> `2.7.0`
- `androidx.room:room-rxjava2` -> `2.7.0`
- `androidx.savedstate:savedstate` -> `1.3.1`
- `androidx.savedstate:savedstate-ktx` -> `1.3.1`

---

# تقرير المكتبات الأصلية وواجهات JNI وفحص الحماية الثنائية ELF — com.dika.mobile

- **عدد ملفات `.so`**: 37
- **استدعاءات `System.loadLibrary`**: 6
- **دوال `native` المصرح بها في JADX**: 54

## 1. جدول الحماية الثنائية لمكتبات `.so` (NX / RELRO / PIE / Stack Canary)
| المكتبة | المعمارية | NX | RELRO | PIE | Stack Canary | الحجم |
| --- | --- | --- | --- | --- | --- | ---: |
| `lib/arm64-v8a/libBugly.so` | ELF64 | Yes | FULL | Yes | Yes | 186 KB |
| `lib/arm64-v8a/libBugly_Native.so` | ELF64 | Yes | FULL | Yes | Yes | 194 KB |
| `lib/arm64-v8a/libCNamaSDK.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 9212 KB |
| `lib/arm64-v8a/libagora-fdkaac.so` | ELF64 | Yes | FULL | Yes | Yes | 705 KB |
| `lib/arm64-v8a/libagora-ffmpeg.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 6793 KB |
| `lib/arm64-v8a/libagora-rtc-sdk.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 28765 KB |
| `lib/arm64-v8a/libagora-soundtouch.so` | ELF64 | Yes | FULL | Yes | Yes | 193 KB |
| `lib/arm64-v8a/libagora_clear_vision_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 9458 KB |
| `lib/arm64-v8a/libagora_content_inspect_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 1675 KB |
| `lib/arm64-v8a/libagora_video_encoder_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 578 KB |
| `lib/arm64-v8a/libaosl.so` | ELF64 | Yes | FULL | Yes | Yes | 580 KB |
| `lib/arm64-v8a/libc++_shared.so` | ELF64 | Yes | FULL | Yes | Yes | 914 KB |
| `lib/arm64-v8a/libconscrypt_jni.so` | ELF64 | Yes | FULL | Yes | Yes | 2054 KB |
| `lib/arm64-v8a/libdatastore_shared_counter.so` | ELF64 | Yes | FULL | Yes | Yes | 6 KB |
| `lib/arm64-v8a/libdikaandroid.so` | ELF64 | Yes | FULL | Yes | Yes | 82 KB |
| `lib/arm64-v8a/libfuai.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 7886 KB |
| `lib/arm64-v8a/libglide-webp.so` | ELF64 | Yes | FULL | Yes | Yes | 402 KB |
| `lib/arm64-v8a/libhigh_available_android.so` | ELF64 | Yes | FULL | Yes | Yes | 1858 KB |
| `lib/arm64-v8a/libhttpdns.so` | ELF64 | Yes | FULL | Yes | Yes | 255 KB |
| `lib/arm64-v8a/libkoom-fast-dump.so` | ELF64 | Yes | FULL | Yes | Yes | 339 KB |
| `lib/arm64-v8a/libkoom-native.so` | ELF64 | Yes | FULL | Yes | Yes | 833 KB |
| `lib/arm64-v8a/libkoom-strip-dump.so` | ELF64 | Yes | FULL | Yes | Yes | 332 KB |
| `lib/arm64-v8a/libkoom-thread.so` | ELF64 | Yes | FULL | Yes | Yes | 910 KB |
| `lib/arm64-v8a/libkwai-android-base.so` | ELF64 | Yes | FULL | Yes | Yes | 1024 KB |
| `lib/arm64-v8a/libkwai-unwind.so` | ELF64 | Yes | FULL | Yes | Yes | 591 KB |
| `lib/arm64-v8a/libmarsxlog.so` | ELF64 | Yes | FULL | Yes | Yes | 658 KB |
| `lib/arm64-v8a/libmmkv.so` | ELF64 | Yes | FULL | Yes | Yes | 583 KB |
| `lib/arm64-v8a/libmp3lame.so` | ELF64 | Yes | FULL | Yes | Yes | 226 KB |
| `lib/arm64-v8a/libndklib-common.so` | ELF64 | Yes | FULL | Yes | No | 35 KB |
| `lib/arm64-v8a/libne_audio.so` | ELF64 | Yes | FULL | Yes | Yes | 1570 KB |
| `lib/arm64-v8a/libpl_droidsonroids_gif.so` | ELF64 | Yes | FULL | Yes | Yes | 41 KB |
| `lib/arm64-v8a/librealm-jni.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 8327 KB |
| `lib/arm64-v8a/libtraceroute.so` | ELF64 | Yes | FULL | Yes | Yes | 91 KB |
| `lib/arm64-v8a/libturingpri_mini.so` | ELF64 | Yes | FULL | Yes | Yes | 305 KB |
| `lib/arm64-v8a/libvideo_dec.so` | ELF64 | Yes | FULL | Yes | Yes | 1183 KB |
| `lib/arm64-v8a/libvideo_enc.so` | ELF64 | Yes | FULL | Yes | Yes | 1366 KB |
| `lib/arm64-v8a/libxhook_lib.so` | ELF64 | Yes | FULL | Yes | Yes | 349 KB |

## 2. تفاصيل مكتبات `.so` ورموز JNI
### `lib/arm64-v8a/libBugly.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libBugly_Native.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libCNamaSDK.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (60)**: `Java_com_faceunity_wrapper_faceunity_00024AvatarInfo_initJniFiledIDs`, `Java_com_faceunity_wrapper_faceunity_00024RotatedImage_initJniFiledIDs`, `Java_com_faceunity_wrapper_faceunity_00024SplitViewInfo_initJniFiledIDs`, `Java_com_faceunity_wrapper_faceunity_fuAuthCountWithAPIName`, `Java_com_faceunity_wrapper_faceunity_fuAvatarBindItems`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToCurrentFBO`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToImage___3F_3F_3F_3FIIII_3IIII_3B`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToImage___3F_3F_3F_3F_3FIIII_3IIII_3B`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToTextureWithTrans`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToTexture___3F_3F_3F_3FIIII_3II`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToTexture___3F_3F_3F_3F_3FIIII_3II`, `Java_com_faceunity_wrapper_faceunity_fuAvatarUnbindItems`, `Java_com_faceunity_wrapper_faceunity_fuBeautifyImage`, `Java_com_faceunity_wrapper_faceunity_fuBindItems`, `Java_com_faceunity_wrapper_faceunity_fuBindItemsToInstance`, `Java_com_faceunity_wrapper_faceunity_fuBindItemsToScene`, `Java_com_faceunity_wrapper_faceunity_fuCheckDebugItem`, `Java_com_faceunity_wrapper_faceunity_fuCheckGLError`, `Java_com_faceunity_wrapper_faceunity_fuClearCacheResource`, `Java_com_faceunity_wrapper_faceunity_fuClearItemTriggerListener`, `Java_com_faceunity_wrapper_faceunity_fuClearReadbackRelated`, `Java_com_faceunity_wrapper_faceunity_fuCreateEGLContext`, `Java_com_faceunity_wrapper_faceunity_fuCreateInstance`, `Java_com_faceunity_wrapper_faceunity_fuCreateItemFromPackage`, `Java_com_faceunity_wrapper_faceunity_fuCreateScene`

### `lib/arm64-v8a/libagora-fdkaac.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora-ffmpeg.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora-rtc-sdk.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (60)**: `Java_io_agora_utils_DnsParseRequest_rteNativeResolveDoneCallback`, `JNI_OnLoad`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioManager_nativeNotifyRecordingStateChanged`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioManager_nativeNotifyPlayoutVolumeChange`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioRecord_nativeCacheDirectBufferAddress`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioRecord_nativeDataIsRecorded`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioTrack_nativeCacheDirectBufferAddress`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioTrack_nativeGetPlayoutData`, `Java_io_agora_base_internal_Histogram_nativeCreateCounts`, `Java_io_agora_base_internal_Histogram_nativeCreateEnumeration`, `Java_io_agora_base_internal_Histogram_nativeAddSample`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyConnectionTypeChanged`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkConnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkDisconnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfActiveNetworkList`, `Java_io_agora_base_internal_JniCommon_nativeAddRef`, `Java_io_agora_base_internal_JniCommon_nativeReleaseRef`, `Java_io_agora_base_internal_JniCommon_nativeAllocateByteBuffer`, `Java_io_agora_base_internal_JniCommon_nativeFreeByteBuffer`, `Java_io_agora_base_internal_Logging_nativeEnableLogToDebugOutput`, `Java_io_agora_base_internal_Logging_nativeEnableLogThreads`, `Java_io_agora_base_internal_Logging_nativeEnableLogTimeStamps`, `Java_io_agora_base_internal_Logging_nativeLog`, `Java_io_agora_musiccontentcenter_internal_AgoraMusicPlayerImpl_nativeOpen`, `Java_io_agora_musiccontentcenter_internal_AgoraMusicPlayerImpl_nativeOpenWithUrl`

### `lib/arm64-v8a/libagora-soundtouch.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora_clear_vision_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora_content_inspect_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora_video_encoder_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (17)**: `JNI_OnLoad`, `Java_io_agora_utils_DnsParseRequest_rteNativeResolveDoneCallback`, `Java_io_agora_base_internal_Histogram_nativeCreateCounts`, `Java_io_agora_base_internal_Histogram_nativeCreateEnumeration`, `Java_io_agora_base_internal_Histogram_nativeAddSample`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyConnectionTypeChanged`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkConnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkDisconnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfActiveNetworkList`, `Java_io_agora_base_internal_JniCommon_nativeAddRef`, `Java_io_agora_base_internal_JniCommon_nativeReleaseRef`, `Java_io_agora_base_internal_JniCommon_nativeAllocateByteBuffer`, `Java_io_agora_base_internal_JniCommon_nativeFreeByteBuffer`, `Java_io_agora_base_internal_Logging_nativeEnableLogToDebugOutput`, `Java_io_agora_base_internal_Logging_nativeEnableLogThreads`, `Java_io_agora_base_internal_Logging_nativeEnableLogTimeStamps`, `Java_io_agora_base_internal_Logging_nativeLog`

### `lib/arm64-v8a/libaosl.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `JNI_OnLoad`, `Java_aosl_lib_aosllog_setlogmethod`

### `lib/arm64-v8a/libc++_shared.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libconscrypt_jni.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libdatastore_shared_counter.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (4)**: `Java_androidx_datastore_core_NativeSharedCounter_nativeTruncateFile`, `Java_androidx_datastore_core_NativeSharedCounter_nativeCreateSharedCounter`, `Java_androidx_datastore_core_NativeSharedCounter_nativeGetCounterValue`, `Java_androidx_datastore_core_NativeSharedCounter_nativeIncrementAndGetCounterValue`

### `lib/arm64-v8a/libdikaandroid.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (6)**: `Java_com_juxiao_jni_JniUtils_getAgoraKey`, `Java_com_juxiao_jni_JniUtils_getAk`, `Java_com_juxiao_jni_JniUtils_getAkIv`, `Java_com_juxiao_jni_JniUtils_getDk`, `Java_com_juxiao_jni_JniUtils_getEk`, `Java_com_juxiao_jni_JniUtils_getNetEaseKey`

### `lib/arm64-v8a/libfuai.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libglide-webp.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libhigh_available_android.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (38)**: `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetCurrentLinkAddress`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetCurrentLinkAddressEx`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetDesc`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLBSResponse`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkAddress`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkAddressEx`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkCount`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkCountEx`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSDL`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSDLList`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSList`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetName`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeInit`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeNotifyAddressSucceed`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeRegisterCallback`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeUpdate`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeUpdateEx`, `Java_com_netease_nim_highavailable_HighAvailableNetworkCommunicator_nativeNotifyConnectionTypeChanged`, `Java_com_netease_nim_highavailable_HighAvailableNetworkCommunicator_nativeSetConnectionTypeQuery`, `JNI_OnLoad`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeCreateHAvailableObject`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeExitHAvailableEnvironment`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeGetBusinessService`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeGetHAvailableNetworkCommunicator`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeGetHAvailableObject`

### `lib/arm64-v8a/libhttpdns.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `Java_com_tencent_msdk_dns_base_jni_Jni_getNetworkStack`, `Java_com_tencent_msdk_dns_base_jni_Jni_sendToUnity`

### `lib/arm64-v8a/libkoom-fast-dump.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `Java_com_kwai_koom_fastdump_ForkJvmHeapDumper_nativeInit`, `Java_com_kwai_koom_fastdump_ForkJvmHeapDumper_forkDump`

### `lib/arm64-v8a/libkoom-native.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libkoom-strip-dump.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `Java_com_kwai_koom_javaoom_hprof_ForkStripHeapDumper_initStripDump`, `Java_com_kwai_koom_javaoom_hprof_ForkStripHeapDumper_hprofName`

### `lib/arm64-v8a/libkoom-thread.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (8)**: `JNI_OnLoad`, `Java_com_kwai_performance_overhead_thread_monitor_NativeHandler_disableJavaStack`, `Java_com_kwai_performance_overhead_thread_monitor_NativeHandler_disableNativeStack`, `Java_com_kwai_performance_overhead_thread_monitor_NativeHandler_start`, `Java_com_kwai_performance_overhead_thread_monitor_NativeHandler_refresh`, `Java_com_kwai_performance_overhead_thread_monitor_NativeHandler_stop`, `Java_com_kwai_performance_overhead_thread_monitor_NativeHandler_setThreadLeakDelay`, `Java_com_kwai_performance_overhead_thread_monitor_NativeHandler_enableNativeLog`

### `lib/arm64-v8a/libkwai-android-base.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libkwai-unwind.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libmarsxlog.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (15)**: `JNI_OnLoad`, `Java_com_tencent_mars_xlog_Xlog_appenderClose`, `Java_com_tencent_mars_xlog_Xlog_appenderFlush`, `Java_com_tencent_mars_xlog_Xlog_appenderOpen`, `Java_com_tencent_mars_xlog_Xlog_getLogLevel`, `Java_com_tencent_mars_xlog_Xlog_getXlogInstance`, `Java_com_tencent_mars_xlog_Xlog_logWrite`, `Java_com_tencent_mars_xlog_Xlog_logWrite2`, `Java_com_tencent_mars_xlog_Xlog_newXlogInstance`, `Java_com_tencent_mars_xlog_Xlog_releaseXlogInstance`, `Java_com_tencent_mars_xlog_Xlog_setAppenderMode`, `Java_com_tencent_mars_xlog_Xlog_setConsoleLogOpen`, `Java_com_tencent_mars_xlog_Xlog_setLogLevel`, `Java_com_tencent_mars_xlog_Xlog_setMaxAliveTime`, `Java_com_tencent_mars_xlog_Xlog_setMaxFileSize`

### `lib/arm64-v8a/libmmkv.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libmp3lame.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (4)**: `Java_com_czt_mp3recorder_util_LameUtil_init`, `Java_com_czt_mp3recorder_util_LameUtil_encode`, `Java_com_czt_mp3recorder_util_LameUtil_flush`, `Java_com_czt_mp3recorder_util_LameUtil_close`

### `lib/arm64-v8a/libndklib-common.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=false)
- **JNI Exports (6)**: `Java_com_juxiao_jni_JniUtils_getAgoraKey`, `Java_com_juxiao_jni_JniUtils_getAk`, `Java_com_juxiao_jni_JniUtils_getAkIv`, `Java_com_juxiao_jni_JniUtils_getDk`, `Java_com_juxiao_jni_JniUtils_getEk`, `Java_com_juxiao_jni_JniUtils_getNetEaseKey`

### `lib/arm64-v8a/libne_audio.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (3)**: `Java_com_netease_share_media_internal_audio_AudioProcessModule_Create`, `Java_com_netease_share_media_internal_audio_AudioProcessModule_Free`, `Java_com_netease_share_media_internal_audio_AudioProcessModule_Process`

### `lib/arm64-v8a/libpl_droidsonroids_gif.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (44)**: `Java_pl_droidsonroids_gif_GifInfoHandle_renderFrame`, `Java_pl_droidsonroids_gif_GifInfoHandle_reset`, `Java_pl_droidsonroids_gif_GifInfoHandle_setSpeedFactor`, `Java_pl_droidsonroids_gif_GifInfoHandle_seekToTime`, `Java_pl_droidsonroids_gif_GifInfoHandle_seekToFrame`, `Java_pl_droidsonroids_gif_GifInfoHandle_saveRemainder`, `Java_pl_droidsonroids_gif_GifInfoHandle_restoreRemainder`, `Java_pl_droidsonroids_gif_GifInfoHandle_free`, `Java_pl_droidsonroids_gif_GifInfoHandle_openFile`, `Java_pl_droidsonroids_gif_GifInfoHandle_openByteArray`, `Java_pl_droidsonroids_gif_GifInfoHandle_openDirectByteBuffer`, `Java_pl_droidsonroids_gif_GifInfoHandle_openStream`, `Java_pl_droidsonroids_gif_GifInfoHandle_extractNativeFileDescriptor`, `Java_pl_droidsonroids_gif_GifInfoHandle_createTempNativeFileDescriptor`, `Java_pl_droidsonroids_gif_GifInfoHandle_openNativeFileDescriptor`, `Java_pl_droidsonroids_gif_GifInfoHandle_setOptions`, `JNI_OnLoad`, `Java_pl_droidsonroids_gif_GifInfoHandle_getComment`, `Java_pl_droidsonroids_gif_GifInfoHandle_isAnimationCompleted`, `Java_pl_droidsonroids_gif_GifInfoHandle_getLoopCount`, `Java_pl_droidsonroids_gif_GifInfoHandle_setLoopCount`, `Java_pl_droidsonroids_gif_GifInfoHandle_getDuration`, `Java_pl_droidsonroids_gif_GifInfoHandle_getSourceLength`, `Java_pl_droidsonroids_gif_GifInfoHandle_getCurrentPosition`, `Java_pl_droidsonroids_gif_GifInfoHandle_getMetadataByteCount`

### `lib/arm64-v8a/librealm-jni.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (60)**: `Java_io_realm_RealmQuery_nativeSerializeQuery`, `Java_io_realm_internal_CheckedRow_nativeGetColumnCount`, `Java_io_realm_internal_UncheckedRow_nativeGetColumnCount`, `Java_io_realm_internal_CheckedRow_nativeGetColumnKey`, `Java_io_realm_internal_UncheckedRow_nativeGetColumnKey`, `Java_io_realm_internal_CheckedRow_nativeGetColumnType`, `Java_io_realm_internal_UncheckedRow_nativeGetColumnType`, `Java_io_realm_internal_CheckedRow_nativeGetLong`, `Java_io_realm_internal_UncheckedRow_nativeGetLong`, `Java_io_realm_internal_CheckedRow_nativeGetBoolean`, `Java_io_realm_internal_UncheckedRow_nativeGetBoolean`, `Java_io_realm_internal_CheckedRow_nativeGetFloat`, `Java_io_realm_internal_UncheckedRow_nativeGetFloat`, `Java_io_realm_internal_CheckedRow_nativeGetDouble`, `Java_io_realm_internal_UncheckedRow_nativeGetDouble`, `Java_io_realm_internal_CheckedRow_nativeGetTimestamp`, `Java_io_realm_internal_UncheckedRow_nativeGetTimestamp`, `Java_io_realm_internal_CheckedRow_nativeGetString`, `Java_io_realm_internal_UncheckedRow_nativeGetString`, `Java_io_realm_internal_CheckedRow_nativeGetByteArray`, `Java_io_realm_internal_UncheckedRow_nativeGetByteArray`, `Java_io_realm_internal_CheckedRow_nativeGetLink`, `Java_io_realm_internal_UncheckedRow_nativeGetLink`, `Java_io_realm_internal_CheckedRow_nativeIsNullLink`, `Java_io_realm_internal_UncheckedRow_nativeIsNullLink`

### `lib/arm64-v8a/libtraceroute.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `JNI_OnLoad`, `Java_com_netease_nimlib_net_trace_TraceRoute_execute`

### `lib/arm64-v8a/libturingpri_mini.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libvideo_dec.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libvideo_enc.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libxhook_lib.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (4)**: `Java_com_kuaishou_xhook_NativeHandler_refresh`, `Java_com_kuaishou_xhook_NativeHandler_clear`, `Java_com_kuaishou_xhook_NativeHandler_enableDebug`, `Java_com_kuaishou_xhook_NativeHandler_enableSigSegvProtection`

## 3. نقاط التحميل (`System.loadLibrary`)
- `com.czt.mp3recorder.util.LameUtil calls System.loadLibrary("mp3lame")`
- `com.dika.mobile.DikaLiveApplication calls System.loadLibrary("turingpri_mini")`
- `com.juxiao.jni.JniUtils calls System.loadLibrary("dikaandroid")`
- `com.juxiao.library_utils.log.XLogProxy calls System.loadLibrary("c++_shared")`
- `com.juxiao.library_utils.log.XLogProxy calls System.loadLibrary("marsxlog")`
- `pl.droidsonroids.gif.GifInfoHandle calls System.loadLibrary("pl_droidsonroids_gif")`

## 4. الدوال الأصلية (`native`)
- `com.czt.mp3recorder.util.LameUtil -> native void close()`
- `com.czt.mp3recorder.util.LameUtil -> native int encode(short[] sArr, short[] sArr2, int i, byte[] bArr)`
- `com.czt.mp3recorder.util.LameUtil -> native int flush(byte[] bArr)`
- `com.czt.mp3recorder.util.LameUtil -> native void init(int i, int i2, int i3, int i4, int i5)`
- `com.juxiao.jni.JniUtils -> native String getAk(Object obj)`
- `com.juxiao.jni.JniUtils -> native String getAkIv(Object obj)`
- `com.juxiao.jni.JniUtils -> native String getDk(Object obj)`
- `com.kwai.koom.fastdump.ForkJvmHeapDumper -> native boolean forkDump(String str, boolean z)`
- `com.kwai.koom.fastdump.ForkJvmHeapDumper -> native void nativeInit()`
- `com.kwai.koom.javaoom.hprof.ForkStripHeapDumper -> native void hprofName(String str)`
- `com.kwai.koom.javaoom.hprof.ForkStripHeapDumper -> native void initStripDump()`
- `com.kwai.koom.nativeoom.leakmonitor.LeakMonitor -> native long nativeGetAllocIndex()`
- `com.kwai.koom.nativeoom.leakmonitor.LeakMonitor -> native void nativeGetLeakAllocs(Map<String, LeakRecord> map)`
- `com.kwai.koom.nativeoom.leakmonitor.LeakMonitor -> native boolean nativeInstallMonitor(String[] strArr, String[] strArr2, boolean z)`
- `com.kwai.koom.nativeoom.leakmonitor.LeakMonitor -> native void nativeSetMonitorThreshold(int i)`
- `com.kwai.koom.nativeoom.leakmonitor.LeakMonitor -> native void nativeUninstallMonitor()`
- `com.kwai.performance.overhead.thread.monitor.NativeHandler -> native void disableJavaStack()`
- `com.kwai.performance.overhead.thread.monitor.NativeHandler -> native void disableNativeStack()`
- `com.kwai.performance.overhead.thread.monitor.NativeHandler -> native void enableNativeLog()`
- `com.kwai.performance.overhead.thread.monitor.NativeHandler -> native void refresh()`
- `com.kwai.performance.overhead.thread.monitor.NativeHandler -> native void setThreadLeakDelay(long j)`
- `com.kwai.performance.overhead.thread.monitor.NativeHandler -> native void start()`
- `com.kwai.performance.overhead.thread.monitor.NativeHandler -> native void stop()`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> a90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map, Map<Integer, String> map2, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> b90_D97A2DB9093760EF(SparseArray<Object> sparseArray, byte[] bArr, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> c90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> d90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> e90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> f90_D97A2DB9093760EF(SparseArray<Object> sparseArray, byte[] bArr, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> g90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> h90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> i90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map, Object obj, Object obj2, Object obj3)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native String j90_D97A2DB9093760EF()`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native byte[] k90_D97A2DB9093760EF(byte[] bArr)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native void l90_D97A2DB9093760EF(InvocationHandler invocationHandler, AtomicReference<Object> atomicReference, ClassLoader classLoader)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> m90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native void onServiceConnected(ComponentName componentName, IBinder iBinder)`
- `com.turingfd.sdk.pri_mini.TNative$bb -> native void m1()`
- `com.turingfd.sdk.pri_mini.TNative$bb -> native void m2()`
- `pl.droidsonroids.gif.GifInfoHandle -> native int createTempNativeFileDescriptor()`
- `pl.droidsonroids.gif.GifInfoHandle -> native int extractNativeFileDescriptor(FileDescriptor fileDescriptor, boolean z)`
- `pl.droidsonroids.gif.GifInfoHandle -> native void free(long j)`
- `pl.droidsonroids.gif.GifInfoHandle -> native long getAllocationByteCount(long j)`
- `pl.droidsonroids.gif.GifInfoHandle -> native int getDuration(long j)`
- `pl.droidsonroids.gif.GifInfoHandle -> native int getHeight(long j)`
- `pl.droidsonroids.gif.GifInfoHandle -> native int getLoopCount(long j)`
- `pl.droidsonroids.gif.GifInfoHandle -> native long getMetadataByteCount(long j)`
- `pl.droidsonroids.gif.GifInfoHandle -> native int getNumberOfFrames(long j)`
- `pl.droidsonroids.gif.GifInfoHandle -> native int getWidth(long j)`
- `pl.droidsonroids.gif.GifInfoHandle -> native long openByteArray(byte[] bArr)`
- `pl.droidsonroids.gif.GifInfoHandle -> native long openDirectByteBuffer(ByteBuffer byteBuffer)`
- `pl.droidsonroids.gif.GifInfoHandle -> native long openFile(String str)`
- `pl.droidsonroids.gif.GifInfoHandle -> native long openNativeFileDescriptor(int i, long j)`
- `pl.droidsonroids.gif.GifInfoHandle -> native long openStream(InputStream inputStream)`

---

# Smart R8 / ProGuard Behavior Map — com.dika.mobile

- **Total Quarantined R8 Classes**: 2618
- **High-Signal Functional Classes Identified**: 120

## 1. Behavioral Category Breakdown
| Functional Role | R8 Classes |
| --- | ---: |
| Helper / Model | 2351 |
| Networking / API | 62 |
| UI / Navigation | 38 |
| WebView / JS Bridge | 29 |
| Crypto / TLS | 24 |
| Storage / Prefs / MMKV | 16 |
| SQL / Room DB | 8 |

## 2. Obfuscated Class Role Index
| R8 Class Path | Detected Role(s) | Key Signals / URLs |
| --- | --- | --- |
| `p٠٠١/C١٢١٧.java` | Networking / API | - |
| `p٠٠١/C١٢١٨.java` | Networking / API | - |
| `p٠٠١/C١٢٢٠.java` | Networking / API | - |
| `p٠٠١/C١٢٢١.java` | Networking / API | - |
| `p٠٠٢/C٠٧٨٤.java` | UI / Navigation | - |
| `p٠٠٢/C٠٧٨٥.java` | UI / Navigation | - |
| `p٠٠٣/C٢٣٥٦.java` | Crypto / TLS | - |
| `p٠٠٦/C٠٧٩٥.java` | UI / Navigation | - |
| `p٠٠٦/C٠٧٩٨.java` | Storage / Prefs / MMKV | Key/Pref: bnc_branch_view_use_ |
| `p٠٠٨/C٢٤٠٢.java` | Networking / API | URL: http://ns.adobe.com/xap/1.0/\u0000 |
| `p٠٠٩/C١٢٣٨.java` | UI / Navigation | - |
| `p٠١٦/C٢٤٣١.java` | UI / Navigation | - |
| `p٠١٧/C٢٤٣٣.java` | WebView / JS Bridge | WebView API usage |
| `p٠١٧/C٢٤٣٦.java` | WebView / JS Bridge | WebView API usage |
| `p٠١٧/C٢٤٣٧.java` | WebView / JS Bridge | WebView API usage |
| `p٠١٩/C٢٤٤٢.java` | Crypto / TLS | - |
| `p٠٢٠/C٠٨٥٥.java` | WebView / JS Bridge | WebView API usage |
| `p٠٢٠/C٠٨٥٦.java` | WebView / JS Bridge | WebView API usage |
| `p٠٢٠/C٠٨٥٩.java` | WebView / JS Bridge | WebView API usage |
| `p٠٢٠/C٠٨٦٠.java` | WebView / JS Bridge | WebView API usage |
| `p٠٢١/C٢٥٠٠.java` | Networking / API | URL: https://res.dikalive.com/ |
| `p٠٢٥/C١٢٧٠.java` | Networking / API | - |
| `p٠٢٦/C١٢٧١.java` | Networking / API | - |
| `p٠٢٦/C١٢٧٢.java` | Networking / API | - |
| `p٠٢٦/C٢٥٢٣.java` | WebView / JS Bridge | WebView API usage |
| `p٠٣٠/C٠٩٢٦.java` | WebView / JS Bridge, Storage / Prefs / MMKV, UI / Navigation | WebView API usage; Key/Pref: proxy_notification_initialized |
| `p٠٣١/C٠٩٢٧.java` | Networking / API, Crypto / TLS | Crypto: Cipher.getInstance("DES/ECB/PKCS5Padding" |
| `p٠٣١/C٠٩٢٨.java` | Networking / API | - |
| `p٠٣١/C٢٥٧٩.java` | UI / Navigation | - |
| `p٠٣٧/C٠٩٤٩.java` | Networking / API | - |
| `p٠٣٧/C٢٦٣٤.java` | Networking / API, UI / Navigation | - |
| `p٠٣٨/C٠٩٥٠.java` | Crypto / TLS | - |
| `p٠٣٨/C٢٦٥٣.java` | WebView / JS Bridge | WebView API usage |
| `p٠٤١/C١٣٣٤.java` | Networking / API | - |
| `p٠٤٧/C١٣٥٢.java` | Networking / API | - |
| `p٠٤٧/C١٣٥٣.java` | Networking / API | - |
| `p٠٤٧/C١٣٥٤.java` | Networking / API | - |
| `p٠٤٧/C١٣٥٥.java` | Networking / API | - |
| `p٠٤٧/C١٣٥٦.java` | Networking / API | - |
| `p٠٤٧/C١٣٥٧.java` | Networking / API | - |
| `p٠٤٩/C١٣٦٢.java` | Networking / API, Crypto / TLS | - |
| `p٠٤٩/C٢٦٧٧.java` | Networking / API, Storage / Prefs / MMKV | Key/Pref: bnc_timeout |
| `p٠٥١/C٠٩٨٤.java` | Networking / API | URL: https://firebaseinstallations.googleapis.com/v1/ |
| `p٠٥١/C٢٦٨٢.java` | SQL / Room DB | SQLite / Room access |
| `p٠٥١/C٢٦٨٩.java` | SQL / Room DB | SQLite / Room access |
| `p٠٥٢/C٠٩٨٧.java` | Crypto / TLS, UI / Navigation | - |
| `p٠٥٤/C٠٩٩١.java` | UI / Navigation | - |
| `p٠٥٨/C٢٧٠٦.java` | Networking / API | - |
| `p٠٦٢/C١٤٦٥.java` | Networking / API | - |
| `p٠٦٤/C٢٧٤٣.java` | Networking / API, WebView / JS Bridge | URL: https://www.baidu.com/; WebView API usage |
| `p٠٧٠/C٢٧٧٦.java` | Crypto / TLS | - |
| `p٠٧١/C١١٢٦.java` | SQL / Room DB | SQLite / Room access |
| `p٠٧٤/C١١٣١.java` | UI / Navigation | - |
| `p٠٧٥/C١١٣٩.java` | UI / Navigation | - |
| `p٠٧٦/C٢٨٢٧.java` | Storage / Prefs / MMKV | Key/Pref: com.google.firebase.crashlytics |
| `p٠٨٠/C١١٥١.java` | Networking / API | - |
| `p٠٩١/C١١٨٣.java` | Networking / API | - |
| `p٠٩٥/C٢٩١٦.java` | UI / Navigation | - |
| `p١٠٩/C١٢٢٩.java` | Networking / API, UI / Navigation | URL: https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/ |
| `p١٠٩/C١٢٣٠.java` | Networking / API | URL: https://firebaseremoteconfigrealtime.googleapis.com/v1/projects/ |
| `p١٠٩/C١٢٣٣.java` | Storage / Prefs / MMKV | Key/Pref: num_failed_fetches |
| `p١٠٩/C١٢٣٤.java` | Networking / API | - |
| `p١٠٩/C١٢٤١.java` | Networking / API | - |
| `p١١٥/C٣٠٤٣.java` | Crypto / TLS | - |
| `p١١٥/C٣٠٤٤.java` | Crypto / TLS | - |
| `p١١٥/C٣٠٤٦.java` | Crypto / TLS | - |
| `p١١٦/C٣٠٤٧.java` | UI / Navigation | - |
| `p١٢١/C٣٠٧٠.java` | Networking / API | - |
| `p١٢٨/C٣٠٩٢.java` |