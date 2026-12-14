# خريطة الأدوار وطرق الظهور حسب المستخدم — com.dika.mobile

> يوضح هذا التقرير كل شاشة أو كلاس يتغير سلوكه أو مظهره حسب **دور المستخدم** (المالك مقابل الزائر، المضيف `Master` مقابل المساعد `Slave` والجمهور، المشرف والمحظور، هرم العائلة والنادي، الوكالة والمشاهير، قائد PK مقابل المتحدي، VIP/CP، وتوثيق الهاتف)، ويفصل بين **الشارات السبع لهوية المستخدم**.
> كما تمت إضافة تعليقات توضيحية `[ROLE: ...]` و`[ROLE-UI: ...]` مباشرة داخل ملفات `.java` النظيفة في `gradle-scaffold/app/src/main/java/`.

- **إجمالي الكلاسات ذات الأدوار المكتشفة**: 234 (+ 20 في R8)
- **شاشات العرض المزدوج (المالك مقابل مستخدم آخر)**: 14
- **شاشات المضيف `Master` / المساعد `Slave` / الجمهور**: 85
- **شاشات المشرفين والحظر والرقابة**: 23
- **شاشات العائلة / النادي (القائد، المشرف، العضو، المتقدم)**: 1
- **شاشات الوكالة / الوكلاء / المشاهير**: 4
- **شاشات تحدي PK (القائد مقابل المتحدي)**: 9
- **شاشات VIP / CP / البث المدفوع**: 40
- **شاشات التحقق وتوثيق الحساب مقابل الزائر**: 12

## 0. مصفوفة فصل شارات هوية المستخدم (7 Independent Badge Types — DO NOT MERGE!)
> **قاعدة حاسمة**: لا تدمج شارة **النوع/العمر** مع **مستوى الحساب/الثروة** أو **مستوى الغرفة** أو **الـ VIP** أو **الميداليات**؛ كل واحدة لها مصدر بيانات وأيقونة مستقلة:

| نوع الشارة | القاعدة البصرية ومنع الخلط | المعرفات والملفات المكتشفة في الكود |
| --- | --- | --- |
| **1) شارة النوع والعمر (Gender & Age Pill)** | كبسولة صغيرة بجانب الاسم للذكر/الأنثى + العمر — لا تدمجها مع المستوى أو VIP | gender (RoomHourRankListAdapter), gender (RoomContributeRankListAdapter), isMale (AudioMicView), gender (AudioRoomPipView), Birthday (GiftType), gender (BiuniqueGuideActivity), age (g8.xml), age (gg.xml) |
| **2) شارة مستوى الحساب / الثروة / الجاذبية (User / Wealth / Charm Level)** | مستوى إنفاق أو جاذبية الحساب الشخصي (`createLevelUrl` / `Wealth` / `Charm` / `Exper`) — منفصل تماماً عن النوع ومستوى الغرفة | UserExperInfo (GiftPagerSelector), getGrade (MedalListFragment), getGrade (UserInfoMedalListFragment), wealthLevel (GameListInfo), charmLevel (RankingItemInfo), experLevel (RankingItemInfo) |
| **3) شارة مستوى الغرفة (Room Level)** | مستوى الغرفة نفسه من هدايا الحضور — لا يُخلط بمستوى حساب المستخدم | RoomLevelContributerRankFragment (AbstractC١٤٥٠), RoomLevelRecordAdapter (RoomLevelRecordActivity), RoomLevelTimeAdapter (RoomLevelRecordActivity), RoomLevelGearRewardRecordItemVO (RoomLevelRecordActivity), RoomLevelGearRewardRecordVO (RoomLevelRecordActivity), RoomLevelTimeInfo (RoomLevelRecordActivity), RoomLevelTaskFloatView (g8.xml), RoomLevelContributionHeadView (hf.xml) |
| **4) شارة مستوى المنشورات/اللحظات (Dynamic Level)** | مستوى تفاعل المنشورات فقط (`DynamicLevelHelpActivity`) | _None_ |
| **5) شارة الـ VIP والنبلاء (VIP / Noble)** | اشتراك مدفوع بامتيازات (`vipGrade`, `nobleLevel`, `loadNobleIcon`) — منفصل عن مستوى الثروة المجاني | VipDetailInfo (AudioRoomBlackAdapter), VipDetailInfo (RoomLevelManagerAdapter), VipDetailInfo (MessageAdapter), vipGrade (MessageAdapter), vipDetailInfo (MessageAdapter), VipDetailInfo (RoomManagerListAdapter) |
| **6) شارة الوكالة / المشاهير / الرسمية (Agency / Celebrity / Official)** | اعتماد وكيل شحن أو مضيف وكالة أو شخصية مشهورة (`isAgent`, `isGuildManager`, `svga_user_info_agent`) | isGuildManager (RankListPresenter), isGuildManager (C١٦٠١), isGuildManager (PersonalChatFragment), isGuildManager (UserInfoDialog), isGuildManager (DressUpPreviewUserInfoDialog), isGuildManager (C١٦٨٨) |
| **7) الميداليات وشارات الإهداء (Medals & WearBadges)** | ميداليات إنجاز أو هدايا قابلة للارتداء (`WearBadgeView`, `UserBadgeView2`, `MedalWall`, `setupGiftBadgeView`) | MedalListActivity (ViewOnClickListenerC١٤٤٨), MedalListActivity (C١٥٩٥), MedalWallInfo (MinePresenter), MedalListActivity (C١٦٦٠), medalListActivity (C١٦٦٠), MedalListActivity (C١٦٨٦), WearBadgeView (k6.xml), WearBadgeView (x3.xml) |


## 1. الشاشات المتقابلة لنفس الميزة حسب الدور (Paired Role-Screen Contrast)
| الميزة / المجال | منظور الدور الأول | منظور الدور المقابل |
| --- | --- | --- |
| البث المدفوع (Ticket Flow) | **Host Setup (Prepare)**: `PaidLivePrepareAdapter` | **Viewer / Ticket Purchase**: `PaidLiveDetailAdapter` |
| البث المدفوع (Ticket Flow) | **Host Setup (Prepare)**: `PaidLivePrepareDialog` | **Viewer / Ticket Purchase**: `PaidLiveDetailDialog` |
| غرفة البث (Host vs Co-Host) | **Master / Host**: `VideoRoomMasterBiuniqueDetailFragment` | **Slave / Co-Host**: `VideoRoomSlaveBiuniqueDetailFragment` |
| غرفة البث (Host vs Co-Host) | **Master / Host**: `VideoRoomMasterDetailFragment` | **Slave / Co-Host**: `VideoRoomSlaveDetailFragment` |
| غرفة البث (Host vs Co-Host) | **Master / Host**: `VideoRoomMasterMultiDetailFragment` | **Slave / Co-Host**: `VideoRoomSlaveMultiDetailFragment` |
| الملف الشخصي (Self vs Visitor) | **للمستخدم نفسه (Owner)**: `ModifyUserInfoActivity / UserInfoModifyActivity` | **لمستخدم آخر (Visitor)**: `UserInfoActivity / ModifyUserInfoActivity` |
| رقابة الغرفة (Moderation) | **المشرفون والتحذير**: `RoomManagerListActivity, RoomManagerListAdapter` | **المحظورون / القائمة السوداء**: `AudioRoomBlackListActivity, RoomBlackPresenter` |

## 2. شاشات العرض المزدوج داخل نفس الشاشة (Self / Owner vs. Other-User / Visitor)
| الشاشة / الكلاس | عناصر ظهورها للمستخدم نفسه (Self) | عناصر ظهورها لمستخدم آخر (Visitor) | أبرز شرط في الكود |
| --- | --- | --- | --- |
| `DressUpPresenter` | getCurrentUserId | targetUid | - |
| `MessageAdapter` | isOwner | Blacklist | L1065 [VIP / CP / Paid]: if (vipDetailInfo == null || (vipPicResources |
| `AudioRoomDetailFragment` | isOwner | targetUid | L780 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner( |
| `AudioMicroView` | isOwner | ivFollow | L347 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner( |
| `VideoMultiMicroView` | isOwner | targetUid | L424 [Self vs Other]: if (AvRoomDataManager.get().isOwner(account)) {  |
| `PkDetailInfoView` | isOwner | ivFollow | L348 [Self vs Other]: if (this.f٥٤٣١ != 1 || AvRoomDataManager.get().i |
| `BaseRoomDetailPresenter` | getCurrentUserId | targetUid | L388 [Host / Master / Slave]: if (roomInfo == null || !(AvRoomDataMana |
| `VideoCallImpl` | wallet, WalletHalfScreenActivity, WalletInfo, walletInfo | targetUid, otherUid | - |
| `MainActivity` | getCurrentUserId, wallet, logout | SendGiftActivity, SendGiftClass | - |
| `MinePresenter` | getCurrentUserId, WalletInfo, walletInfo | toUid, otherUid, targetUid | - |
| `ModifyUserInfoActivity` | - | - | - |
| `UserInfoActivity` | getCurrentUserId, wallet, WalletActivity | ivFollow | L944 [VIP / CP / Paid]: if (vipGrade2 <= vipGrade) { // [ROLE: VIP / C |
| `GiftReceiveInfo` | currentUid | targetUid | - |
| `AvRoomDataManager` | isOwner | Blacklist | L399 [Host / Master / Slave]: if (isRoomOwner(j)) { // [ROLE: Host / M |

## 3. تصنيف الأدوار المتخصصة داخل الحزمة

### أ) المضيف (Master) مقابل المساعد (Slave) والجمهور (85)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `C١٧٣٢` | Host vs Audience | isRoomOwner, getCurrentUserId |
| `ViewOnClickListenerC١٤٤٨` | Host vs Audience | PaidLiveDetailDialog, paidLiveDetailDialog, getCurrentUserId |
| `RoomFrameActivity` | Host vs Audience | isRoomOwner, isOwner, myUid, settings |
| `RoomSelectBackgroundActivity` | Host vs Audience | isRoomOwner |
| `RoomSettingsActivity` | Host vs Audience | MultiMicroApplySettingsDialog, isRoomOwner, settings |
| `RoomSettingsByAudienceActivity` | Co-Host / Slave / Audience View | settings |
| `VideoRoomMasterFinishedActivity` | Video Live Room — Host / Master | Video Live Room — Host / Master |
| `RoomLevelManagerAdapter` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | isRoomOwner, headwearUrl, headwearVggUrl |
| `MessageAdapter` | Dual-Mode (Self/Owner vs Other-User/Visitor) | isRoomOwner, Blacklist, isManager, vipGrade, isOwner |
| `RoomMovieAdapter` | Host vs Audience | isRoomOwner |
| `MultiMicroApplyAdapter` | Audio/Voice Room (Mic Seat System) | MultiMicroApplyAdapter, isOwner |
| `PaidLiveDetailAdapter` | Video Live Room — Co-Host / Slave | PaidLiveDetailAdapter |
| `PaidLiveListDetailAdapter` | Host vs Audience | PaidLiveListDetailAdapter |
| `PaidLivePrepareAdapter` | Video Live Room — Host / Master | PaidLivePrepareAdapter |
| `VideoLiveTaskListAdapter` | Host vs Audience | isRoomOwner |
| `MicroApplyListDialog` | Host vs Audience | micPosition |
| `MicroAudioApplyListDialog` | Host vs Audience | MultiMicroApplyAdapter |
| `MultiMicroApplySettingsDialog` | Audio/Voice Room (Mic Seat System) | MultiMicroApplySettingsDialog, multiMicroApplySettingsDialog |
| `MovieListDialog` | Host vs Audience | isRoomOwner |
| `PaidLiveDetailDialog` | Video Live Room — Co-Host / Slave | PaidLiveDetailAdapter, PaidLiveDetailDialog, PaidLiveDetailDialogDelegate, paidLiveDetailDialog |
| `PaidLiveListDetailDialog` | Host vs Audience | PaidLiveListDetailAdapter, PaidLiveListDetailDialog |
| `PaidLivePrepareDialog` | Video Live Room — Host / Master | PaidLivePrepareAdapter, PaidLivePrepareDialog, PaidLivePrepareDialogDelegate, paidLivePrepareAdapter, paidLivePrepareDialog |
| `MultiMicroApplyListFragment` | Audio/Voice Room (Mic Seat System) | MultiMicroApplyAdapter, MultiMicroApplyListFragment |
| `AudioRoomDetailFragment` | Dual-Mode (Self/Owner vs Other-User/Visitor) | MultiMicroApplySettingsDialog, micPosition, isRoomOwner, RoomManagerListActivity, isManager |
| `LivePreviewFragment` | Host vs Audience | isRoomOwner, getCurrentUserId |
| `AbstractC١٥٠٤` | Host vs Audience | isRoomOwner, micPosition, getCurrentUserId, isOwner |
| `C١٤٩٥` | Moderator / Ban / Blacklist Control | micPosition, Blacklist, RoomManagerListActivity, RoomManagerPresenter |
| `VideoRoomMasterBiuniqueDetailFragment` | Video Live Room — Host / Master | isRoomOwner, micPosition, isOwner |
| `VideoRoomMasterDetailFragment` | Video Live Room — Host / Master | PaidLiveDetailDialog, PaidLiveListDetailDialog, PaidLivePrepareDialog, paidLiveDetailDialog, paidLivePrepareDialog |
| `VideoRoomMasterMultiDetailFragment` | Video Live Room — Host / Master | MultiMicroApplySettingsDialog, RoomManagerListActivity |


### ب) مشرفو الغرف والمحظورون (Moderator & Blacklist) (23)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `AudioRoomBlackListActivity` | Audio/Voice Room (Mic Seat System) | RoomBlackPresenter |
| `RoomManagerListActivity` | Moderator / Ban / Blacklist Control | RoomManagerListAdapter, RoomManagerPresenter, Blacklist, RoomManagerListActivity |
| `MessageAdapter` | Dual-Mode (Self/Owner vs Other-User/Visitor) | isRoomOwner, Blacklist, isManager, vipGrade, isOwner |
| `RoomManagerListAdapter` | Moderator / Ban / Blacklist Control | Blacklist, RoomManagerListAdapter |
| `VideoRoomOnlineUserAdapter` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | isManager, headwearUrl, headwearVggUrl |
| `AudioRoomDetailFragment` | Dual-Mode (Self/Owner vs Other-User/Visitor) | MultiMicroApplySettingsDialog, micPosition, isRoomOwner, RoomManagerListActivity, isManager |
| `C١٤٩٥` | Moderator / Ban / Blacklist Control | micPosition, Blacklist, RoomManagerListActivity, RoomManagerPresenter |
| `VideoRoomMasterDetailFragment` | Video Live Room — Host / Master | PaidLiveDetailDialog, PaidLiveListDetailDialog, PaidLivePrepareDialog, paidLiveDetailDialog, paidLivePrepareDialog |
| `VideoRoomMasterMultiDetailFragment` | Video Live Room — Host / Master | MultiMicroApplySettingsDialog, RoomManagerListActivity |
| `AudioMicView` | Moderator / Ban / Blacklist Control | isRoomOwner, Blacklist, isManager |
| `BlackListActivity` | Moderator / Ban / Blacklist Control | Blacklist |
| `IMChatRoomMember` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | isManager, headwear_customize, headwear_name, headwear_url, headwear_vgg_url |
| `RoomManagers` | Moderator / Ban / Blacklist Control | Blacklist, RoomManagers, roomManagerVersion |
| `RoomQueueMsgAttachment` | Moderator / Ban / Blacklist Control | micPosition, Blacklist, isManager |
| `RoomUserRoleBean` | Moderator / Ban / Blacklist Control | Blacklist, roleType |
| `AvRoomDataManager` | Dual-Mode (Self/Owner vs Other-User/Visitor) | isRoomOwner, Blacklist, isManager, roomManagerVersion, isOwner |
| `FriendDataCache` | Moderator / Ban / Blacklist Control | Blacklist, blackList |
| `C٠٧٧٩` | Moderator / Ban / Blacklist Control | Blacklist, RoomManagerPresenter |
| `RoomBlackPresenter` | Moderator / Ban / Blacklist Control | Blacklist, RoomBlackPresenter |
| `RoomManagerPresenter` | Moderator / Ban / Blacklist Control | Blacklist, RoomManagerPresenter |
| `IRoomBlackView` | Moderator / Ban / Blacklist Control | Blacklist |
| `IRoomManagerView` | Moderator / Ban / Blacklist Control | Blacklist |
| `IMKey` | Moderator / Ban / Blacklist Control | Blacklist, roomManagerVersion |


### ج) العائلة والنادي (Leader / Admin / Member / Applicant) (1)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `UserInfoGuildView` | Family / Club Role Hierarchy | Family / Club Role Hierarchy |


### د) الوكالة والوكلاء والمشاهير (Agency / Agent / Celebrity) (4)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `UserJoinAgencyActivity` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity Role |
| `UserInfoHeadView` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | isAgent, headwearUrl, headwearVggUrl, vipGrade, tvEdit |
| `MineFragment` | Agency / Agent / Celebrity Role | isAnchor, isAgent, getCurrentUserId, wallet, WalletActivity |
| `UserInfo` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | isAnchor, isAgent, carUrl, headwearCustomize, headwearName |


### هـ) تحدي PK (Leader vs Challenger) (9)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `AudioRoomDetailFragment` | Dual-Mode (Self/Owner vs Other-User/Visitor) | MultiMicroApplySettingsDialog, micPosition, isRoomOwner, RoomManagerListActivity, isManager |
| `PkPreparedStartFriendItemFragment` | PK Leader vs Competitor | Challenger, PkPreparedStartFriendItemFragment |
| `C١٤٨٨` | PK Leader vs Competitor | PkPreparedStartSearchDialog, Challenger, pkPreparedStartSearchDialog |
| `VideoRoomMasterDetailFragment` | Video Live Room — Host / Master | PaidLiveDetailDialog, PaidLiveListDetailDialog, PaidLivePrepareDialog, paidLiveDetailDialog, paidLivePrepareDialog |
| `C١٥٧٩` | PK Leader vs Competitor | Challenger, PkPreparedStartSearchDialog, pkPreparedStartSearchDialog |
| `PkPreparedStartDialog` | PK Leader vs Competitor | Challenger, PkPreparedStartDialog |
| `PkPreparedStartSearchDialog` | PK Leader vs Competitor | Challenger, PkPreparedStartSearchDialog |
| `VideoRoomDetailPresenter` | PK Leader vs Competitor | micPosition, Challenger, pkInvite, pkInviteAgree |
| `AudioPkHelper` | PK Leader vs Competitor | isRoomOwner, Challenger, pkInviteAttachment, pkInviteTime |


### و) VIP و CP والغرف المدفوعة (40)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `ViewOnClickListenerC١٤٤٨` | Host vs Audience | PaidLiveDetailDialog, paidLiveDetailDialog, getCurrentUserId |
| `MessageAdapter` | Dual-Mode (Self/Owner vs Other-User/Visitor) | isRoomOwner, Blacklist, isManager, vipGrade, isOwner |
| `PaidLiveDetailAdapter` | Video Live Room — Co-Host / Slave | PaidLiveDetailAdapter |
| `PaidLiveListDetailAdapter` | Host vs Audience | PaidLiveListDetailAdapter |
| `PaidLivePrepareAdapter` | Video Live Room — Host / Master | PaidLivePrepareAdapter |
| `PaidLiveDetailDialog` | Video Live Room — Co-Host / Slave | PaidLiveDetailAdapter, PaidLiveDetailDialog, PaidLiveDetailDialogDelegate, paidLiveDetailDialog |
| `PaidLiveListDetailDialog` | Host vs Audience | PaidLiveListDetailAdapter, PaidLiveListDetailDialog |
| `PaidLivePrepareDialog` | Video Live Room — Host / Master | PaidLivePrepareAdapter, PaidLivePrepareDialog, PaidLivePrepareDialogDelegate, paidLivePrepareAdapter, paidLivePrepareDialog |
| `VideoRoomMasterDetailFragment` | Video Live Room — Host / Master | PaidLiveDetailDialog, PaidLiveListDetailDialog, PaidLivePrepareDialog, paidLiveDetailDialog, paidLivePrepareDialog |
| `VideoRoomSlaveDetailFragment` | Video Live Room — Co-Host / Slave | PaidLiveDetailDialog, PaidLiveListDetailDialog, PaidLivePrepareDialog, paidLivePrepareDialog, paidLiveDetailDialog |
| `ViewOnClickListenerC١٤٩٩` | Host vs Audience | PaidLiveDetailDialog, paidLiveDetailDialog |
| `PkPageDetailView` | Host vs Audience | isRoomOwner, micPosition, vipGrade |
| `UserInfoActivity` | Dual-Mode (Self/Owner vs Other-User/Visitor) | isRoomOwner, headwear, carUrl, Equip, vipGrade |
| `UserInfoModifyActivity` | VIP / CP / Paid Tier | vipGrade |
| `UserInfoHeadView` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | isAgent, headwearUrl, headwearVggUrl, vipGrade, tvEdit |
| `AttentionListAdapter` | VIP / CP / Paid Tier | vipGrade |
| `FansListAdapter` | VIP / CP / Paid Tier | vipGrade, isFollow |
| `FriendsListAdapter` | VIP / CP / Paid Tier | vipGrade |
| `VisitorsListFragment` | VIP / CP / Paid Tier | vipGrade |
| `RankingItemInfo` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | headwearCustomize, headwearVggUrl, headwear_url, vipGrade |
| `HomeRoom` | VIP / CP / Paid Tier | vipGrade |
| `RankItemInfo` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | headwearCustomize, headwearUrl, headwearVggUrl, vipGrade |
| `RoomRankInfo` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | headwearCustomize, headwearUrl, headwearVggUrl, vipGrade |
| `MicroApplyInfo` | VIP / CP / Paid Tier | vipGrade |
| `RoomClosedInfo` | VIP / CP / Paid Tier | vipGrade |
| `RoomLevelInfo` | VIP / CP / Paid Tier | vipGrade |
| `LuckyBagInfo` | VIP / CP / Paid Tier | vipGrade |
| `LuckyBagRecordInfo` | VIP / CP / Paid Tier | vipGrade |
| `PkReadyInfo` | VIP / CP / Paid Tier | vipGrade |
| `AttentionNormalInfo` | VIP / CP / Paid Tier | vipGrade, isFollow |


### ز) التحقق وتوثيق الهاتف والحساب (12)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `InitPresenter` | Auth / Verified / Guest Gated | BaseCertMvpPresenter |
| `BaseCertMvpPresenter` | Auth / Verified / Guest Gated | BaseCertMvpPresenter |
| `IBaseCertMvpView` | Auth / Verified / Guest Gated | Auth / Verified / Guest Gated |
| `LoginPresenter` | Auth / Verified / Guest Gated | BaseCertMvpPresenter |
| `RoomNotificationActivity` | Auth / Verified / Guest Gated | isLogin |
| `VerificationLoginAuthDebugActivity` | Self / Owner Perspective | VerificationLoginAuthDebugActivity, verificationLoginAuthDebugActivity, wallet |
| `PasswordLoginActivity` | Auth / Verified / Guest Gated | VerificationLoginAuthActivity |
| `VerificationLoginAuthActivity` | Auth / Verified / Guest Gated | VerificationLoginAuthActivity, verificationLoginAuthActivity |
| `ResetBindPhoneActivity` | Auth / Verified / Guest Gated | Auth / Verified / Guest Gated |
| `C١٦٦٠` | Self / Owner Perspective | VerificationLoginAuthDebugActivity, VerificationLoginAuthActivity, verificationLoginAuthDebugActivity, verificationLoginAuthActivity, wallet |
| `AuthCoreImpl` | Self / Owner Perspective | isLogin, logout |
| `IAuthCore` | Self / Owner Perspective | isLogin, logout |


## 4. ملفات Layout المرتبطة بأدوار المشاهد (Role UI IDs)
| ملف الـ XML | نمط العرض | المعرفات المكتشفة |
| --- | --- | --- |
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
| `res/layout/ng.xml` | Domain Role Layout | slave |
| `res/layout/nh.xml` | Domain Role Layout | slave |
| `res/layout/x3.xml` | Other-User/Visitor UI controls | tv_follow |

## 5. الفهرس الكامل للأدوار والصلاحيات في الكود (254)
| المسار | نمط الظهور | الأدوار المكتشفة |
| --- | --- | --- |
| `com/dika/mobile/C١٧٣٢.java` | Host vs Audience | Self / Owner View, Host / Room Owner vs Audience |
| `com/dika/mobile/base/fragment/ViewOnClickListenerC١٤٤٨.java` | Host vs Audience | Self / Owner View, Host / Room Owner vs Audience, VIP / Noble / CP Couple / Paid Access |
| `com/dika/mobile/presenter/gift/SendGiftPresenter.java` | Other-User / Visitor Perspective | Other User / Visitor View |
| `com/dika/mobile/presenter/init/InitPresenter.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/dika/mobile/presenter/login/BaseCertMvpPresenter.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/dika/mobile/presenter/login/IBaseCertMvpView.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/dika/mobile/presenter/login/LoginPresenter.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/dika/mobile/presenter/message/MainMessagePresenter.java` | Other-User / Visitor Perspective | Other User / Visitor View |
| `com/dika/mobile/presenter/shopping/DressUpPresenter.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor), Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/dika/mobile/room/RoomFrameActivity.java` | Host vs Audience | Self / Owner View, Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/activity/AudioRoomBlackListActivity.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats), Room Moderator / Banned / Blacklisted |
| `com/dika/mobile/room/avroom/activity/RoomInviteActivity.java` | Self / Owner Perspective | Self / Owner View |
| `com/dika/mobile/room/avroom/activity/RoomManagerListActivity.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted |
| `com/dika/mobile/room/avroom/activity/RoomSelectBackgroundActivity.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/activity/RoomSettingsActivity.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/activity/RoomSettingsByAudienceActivity.java` | Co-Host / Slave / Audience View | Room Slave / Co-Host / Audience Perspective |
| `com/dika/mobile/room/avroom/activity/VideoRoomMasterFinishedActivity.java` | Video Live Room — Host / Master | Video Live Room (Camera / Stream), Room Master / Host Perspective |
| `com/dika/mobile/room/avroom/adapter/func/RoomBannerAdapter.java` | Bomb / LuckyBox Trigger & Claim | Bomb / LuckyBox / Red-Packet Mechanics |
| `com/dika/mobile/room/avroom/adapter/level/RoomLevelManagerAdapter.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Host / Room Owner vs Audience, Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/dika/mobile/room/avroom/adapter/message/MessageAdapter.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor), Host / Room Owner vs Audience, Room Moderator / Banned / Blacklisted, VIP / Noble / CP Couple / Paid Access |
| `com/dika/mobile/room/avroom/adapter/movie/RoomMovieAdapter.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/adapter/multi/MultiMicroApplyAdapter.java` | Audio/Voice Room (Mic Seat System) | Self / Owner View, Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/adapter/paid/PaidLiveDetailAdapter.java` | Video Live Room — Co-Host / Slave | Video Live Room (Camera / Stream), Room Slave / Co-Host / Audience Perspective, VIP / Noble / CP Couple / Paid Access |
| `com/dika/mobile/room/avroom/adapter/paid/PaidLiveListDetailAdapter.java` | Host vs Audience | Video Live Room (Camera / Stream), Host / Room Owner vs Audience, VIP / Noble / CP Couple / Paid Access |
| `com/dika/mobile/room/avroom/adapter/paid/PaidLivePrepareAdapter.java` | Video Live Room — Host / Master | Video Live Room (Camera / Stream), Room Master / Host Perspective, VIP / Noble / CP Couple / Paid Access |
| `com/dika/mobile/room/avroom/adapter/set/RoomManagerListAdapter.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted |
| `com/dika/mobile/room/avroom/adapter/video/VideoLiveTaskListAdapter.java` | Host vs Audience | Video Live Room (Camera / Stream), Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/adapter/video/VideoRoomOnlineUserAdapter.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Video Live Room (Camera / Stream), Room Moderator / Banned / Blacklisted, Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/dika/mobile/room/avroom/dialog/apply/MicroApplyListDialog.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/dialog/apply/MicroAudioApplyListDialog.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/dialog/apply/MultiMicroApplySettingsDialog.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/dialog/movie/MovieListDialog.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/dialog/paid/PaidLiveDetailDialog.java` | Video Live Room — Co-Host / Slave | Video Live Room (Camera / Stream), Room Slave / Co-Host / Audience Perspective, VIP / Noble / CP Couple / Paid Access |
| `com/dika/mobile/room/avroom/dialog/paid/PaidLiveListDetailDialog.java` | Host vs Audience | Video Live Room (Camera / Stream), Host / Room Owner vs Audience, VIP / Noble / CP Couple / Paid Access |
| `com/dika/mobile/room/avroom/dialog/paid/PaidLivePrepareDialog.java` | Video Live Room — Host / Master | Video Live Room (Camera / Stream), Room Master / Host Perspective, VIP / Noble / CP Couple / Paid Access |
| `com/dika/mobile/room/avroom/fragment/apply/MultiMicroApplyListFragment.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/fragment/apply/MultiMicroInviteListFragment.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/dika/mobile/room/avroom/fragment/audio/AudioRoomDetailFragment.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor), Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience, Room Moderator / Banned / Blacklisted, PK Team Leader vs Challenger |
| `com/dika/mobile/room/avroom/fragment/audio/RunnableC١٤٧٣.java` | Bomb / LuckyBox Trigger & Claim | Bomb / LuckyBox / Red-Packet Mechanics |
| `com/dika/mobile/room/avroom/fragment/pk/PkPreparedStartFriendItemFragment.java` | PK Leader vs Competitor | PK Team Leader vs Challenger |
| `com/dika/mobile/room/avroom/fragment/prepare/LivePreviewFragment.java` | Host vs Audience | Self / Owner View, Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/fragment/video/AbstractC١٥٠٤.java` | Host vs Audience | Self / Owner View, Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/fragment/video/C١٤٨٨.java` | PK Leader vs Competitor | PK Team Leader vs Challenger |
| `com/dika/mobile/room/avroom/fragment/video/C١٤٩٥.java` | Moderator / Ban / Blacklist Control | Host / Room Owner vs Audience, Room Moderator / Banned / Blacklisted |
| `com/dika/mobile/room/avroom/fragment/video/RoomGameDetailFragment.java` | Self / Owner Perspective | Self / Owner View |
| `com/dika/mobile/room/avroom/fragment/video/VideoRoomMasterBiuniqueDetailFragment.java` | Video Live Room — Host / Master | Self / Owner View, Video Live Room (Camera / Stream), Room Master / Host Perspective |
| `com/dika/mobile/room/avroom/fragment/video/VideoRoomMasterDetailFragment.java` | Video Live Room — Host / Master | Video Live Room (Camera / Stream), Room Master / Host Perspective, Room Moderator / Banned / Blacklisted, PK Team Leader vs Challenger, VIP / Noble / CP Couple / Paid Access |
| `com/dika/mobile/room/avroom/fragment/video/VideoRoomMasterMultiDetailFragment.java` | Video Live Room — Host / Master | Video Live Room (Camera / Stream), Room Master / Host Perspective, Room Moderator / Banned / Blacklisted |
| `com/dika/mobile/room/avroom/fragment/video/VideoRoomSlaveBiuniqueDetailFragment.java` | Video Live Room — Co-Host / Slave | Self / Owner View, Video Live Room (Camera / Stream), Room Slave / Co-Host / Audience Perspective |
| `com/dika/mobile/room/avroom/fragment/video/VideoRoomSlaveDetailFragment.java` | Video Live Room — Co-Host / Slave | Self / Owner View, Video Live Room (Camera / Stream), Room Slave / Co-Host / Audience Perspective, VIP / Noble / CP Couple / Paid Access |
| `com/dika/mobile/room/avroom/fragment/video/VideoRoomSlaveMultiDetailFragment.java` | Video Live Room — Co-Host / Slave | Self / Owner View, Video Live Room (Camera / Stream), Room Slave / Co-Host / Audience Perspective |
| `com/dika/mobile/room/avroom/fragment/video/ViewOnClickListenerC١٤٩٩.java` | Host vs Audience | Host / Room Owner vs Audience, VIP / Noble / CP Couple / Paid Access |
| `com/dika/mobile/room/avroom/other/C١٥١٠.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/widget/biunique/BiuniquePriceView.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/widget/bottom/AudioBottomView.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/widget/dialog/C١٥٣٠.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/widget/gift/GiftTrackNewView.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/widget/gift/combo/C١٥٣٧.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/dika/mobile/room/avroom/widget/link/MicroUserInfoView.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Other User / Visitor View, Host / Room Owner vs Audience, Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/dika/mobile/room/avroom/widget/micro/AudioMicNormalLayout.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Host / Room Owner vs Audience, Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/dika/mobile/room/avroom/widget/micro/AudioMicView.java` | Moderator / Ban / Blacklist Control | Host / Room Owner vs Audience, Room Moderator / Banned / Blacklisted |
| `com/dika/mobile/room/avroom/widget/micro/AudioMicroView.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor), Host / Room Owner vs Audience, Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/dika/mobile/room/avroom/widget/micro/AudioRoomPipView.java` | Audio/Voice Room (Mic Seat System) | Self / Owner View, Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience, Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/dika/mobile/room/avroom/widget/micro/VideoBiuniqueMicroView.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/widget/micro/VideoMicroView.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/widget/micro/VideoMultiMicroView.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor), Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/widget/micro/VideoRoomPipView.java` | Self / Owner Perspective | Self / Owner View, Video Live Room (Camera / Stream) |
| `com/dika/mobile/room/avroom/widget/msg/InputMsgView.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/widget/pk/PkCountDownTimerView.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/dika/mobile/room/avroom/widget/pk/PkDetailInfoView.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor) |
| `com/dika/mobile/room/avroom/widget/pk/PkPageDetailView.java` | Host vs Audience | Host / Room Owner vs Audience, VIP / Noble / CP Couple / Paid Access |
| `com/dika/mobile/room/avroom/widget/room/C١٥٧٩.java` | PK Leader vs Competitor | PK Team Leader vs Challenger |
| `com/dika/mobile/room/avroom/widget/room/RoomBannerViewPager.java` | Bomb / LuckyBox Trigger & Claim | Bomb / LuckyBox / Red-Packet Mechanics |
| `com/dika/mobile/room/avroom/widget/room/VideoLiveTaskFloatView.java` | Auth / Verified / Guest Gated | Video Live Room (Camera / Stream) |
| `com/dika/mobile/room/dialog/C١٦٠٧.java` | Bomb / LuckyBox Trigger & Claim | Bomb / LuckyBox / Red-Packet Mechanics |
| `com/dika/mobile/room/dialog/UserInfoDialog.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Host / Room Owner vs Audience, Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/dika/mobile/room/dialog/VideoRoomOnlineDialog.java` | Auth / Verified / Guest Gated | Video Live Room (Camera / Stream) |
| `com/dika/mobile/room/dialog/audioPk/AudioPkRankDialog.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/dika/mobile/room/dialog/level/RoomLevelDialog.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/dika/mobile/room/dialog/pk/PkPreparedStartDialog.java` | PK Leader vs Competitor | PK Team Leader vs Challenger |
| `com/dika/mobile/room/dialog/pk/PkPreparedStartSearchDialog.java` | PK Leader vs Competitor | PK Team Leader vs Challenger |
| `com/dika/mobile/room/dialog/roomModel/RoomModelDialog.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/dika/mobile/room/dialog/videoLiveTask/VideoLiveTaskDialog.java` | Host vs Audience | Video Live Room (Camera / Stream), Host / Room Owner vs Audience |
| `com/dika/mobile/room/gift/adapter/GiftAvatarAdapter.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/dika/mobile/room/gift/widget/GiftPagerSelector.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/dika/mobile/room/model/C١٦٢٧.java` | Other-User / Visitor Perspective | Other User / Visitor View |
| `com/dika/mobile/room/presenter/audio/AudioRoomDetailPresenter.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/dika/mobile/room/presenter/base/BaseRoomDetailPresenter.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor), Host / Room Owner vs Audience, Bomb / LuckyBox / Red-Packet Mechanics |
| `com/dika/mobile/room/presenter/base/C١٦٣٣.java` | Self / Owner Perspective | Self / Owner View |
| `com/dika/mobile/room/presenter/biunique/VideoCallImpl.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor), Host / Room Owner vs Audience |
| `com/dika/mobile/room/presenter/frame/RoomFramePresenter.java` | Host vs Audience | Self / Owner View, Host / Room Owner vs Audience |
| `com/dika/mobile/room/presenter/game/GamePresenter.java` | Other-User / Visitor Perspective | Other User / Visitor View |
| `com/dika/mobile/room/presenter/video/MicroApplyListPresenter.java` | Self / Owner Perspective | Self / Owner View |
| `com/dika/mobile/room/presenter/video/VideoRoomDetailPresenter.java` | PK Leader vs Competitor | Video Live Room (Camera / Stream), Host / Room Owner vs Audience, PK Team Leader vs Challenger |
| `com/dika/mobile/ui/MainActivity.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor) |
| `com/dika/mobile/ui/RoomNotificationActivity.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/dika/mobile/ui/example/verify/VerificationLoginAuthDebugActivity.java` | Self / Owner Perspective | Authenticated / Verified / Phone-Bound vs Guest |
| `com/dika/mobile/ui/home/adpater/RankListItemAdapter.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/dika/mobile/ui/login/activity/CompleteInfoActivity.java` | Self / Owner Perspective | Self / Owner View |
| `com/dika/mobile/ui/login/activity/PasswordLoginActivity.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/dika/mobile/ui/login/activity/VerificationLoginAuthActivity.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/dika/mobile/ui/me/model/C١٦٥١.java` | Other-User / Visitor Perspective | Other User / Visitor View |
| `com/dika/mobile/ui/me/presenter/MinePresenter.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor) |
| `com/dika/mobile/ui/me/setting/activity/ResetBindPhoneActivity.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/dika/mobile/ui/me/shopping/activity/DressUpMallActivity.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/dika/mobile/ui/me/shopping/activity/DressUpMallBackpackActivity.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/dika/mobile/ui/me/shopping/dialog/DressUpPreviewUserInfoDialog.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Self / Owner View, Host / Room Owner vs Audience, Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/dika/mobile/ui/me/shopping/fragment/DressUpMallItemFragment.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/dika/mobile/ui/me/user/activity/C١٦٦٠.java` | Self / Owner Perspective | Authenticated / Verified / Phone-Bound vs Guest |
| `com/dika/mobile/ui/me/user/activity/GiftWallStateEditActivity.java` | Self / Owner Perspective | Self / Owner View |
| `com/dika/mobile/ui/me/user/activity/ModifyUserInfoActivity.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor) |
| `com/dika/mobile/ui/me/user/activity/MyRelationshipListActivity.java` | Self / Owner Perspective | Self / Owner View |
| `com/dika/mobile/ui/me/user/activity/UserInfoActivity.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor), Host / Room Owner vs Audience, Store Buyer / Gifter vs Wearer (Frames & Entrances), VIP / Noble / CP Couple / Paid Access |
| `com/dika/mobile/ui/me/user/activity/UserInfoModifyActivity.java` | VIP / CP / Paid Tier | Self / Owner View, VIP / Noble / CP Couple / Paid Access |
| `com/dika/mobile/ui/me/user/activity/UserJoinAgencyActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/dika/mobile/ui/me/user/fragment/UserInfoDressUpListFragment.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/dika/mobile/ui/me/user/widget/UserInfoGuildView.java` | Family / Club Role Hierarchy | Family / Club Hierarchy (Leader vs Admin vs Member) |
| `com/dika/mobile/ui/me/user/widget/UserInfoHeadView.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Self / Owner View, Agency / Agent / Celebrity / Official, Store Buyer / Gifter vs Wearer (Frames & Entrances), VIP / Noble / CP Couple / Paid Access |
| `com/dika/mobile/ui/me/wallet/fragment/MineFragment.java` | Agency / Agent / Celebrity Role | Self / Owner View, Host / Room Owner vs Audience, Agency / Agent / Celebrity / Official |
| `com/dika/mobile/ui/message/activity/BlackListActivity.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted |
