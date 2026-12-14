# خريطة أنظمة الغرف، الـ VIP، القنابل، متجر الإطارات والدخوليات، الهدايا، وSVGA — com.dika.mobile

> يمنع هذا التقرير الخلط بين **الغرف الصوتية (Audio/Voice Rooms)** و**غرف البث المرئي (Video Live Rooms)**، ويحدد آلية عمل كل ميزة (VIP، القنابل/صناديق الحظ، **متجر الإطارات والدخوليات**، والهدايا) ومكان ملفات `.svga` ودور كل منها في الشاشات.

- **كلاسات الغرف الصوتية (`Audio/Voice`)**: 33 | **كلاسات البث المرئي (`Video Live`)**: 68
- **كلاسات الـ `VIP / Noble`**: 50 | **موارد VIP المكتشفة**: 2
- **كلاسات القنابل / صناديق الحظ (`Bomb / LuckyBox / RedPacket`)**: 36
- **كلاسات متجر الإطارات والدخوليات (`Mall / DressUp / Frames / Mounts`)**: 78 | **موارد الإطارات والدخوليات**: 0
- **كلاسات الهدايا**: 235 | **ملفات ومراجع `.svga` / `.pag` / الرسوميات**: 150

---

## 1. الفصل الصارم بين أنواع الغرف وآلية عمل كل نوع (Audio vs. Video Rooms)

| وجه المقارنة | أ) الغرف الصوتية (Audio / Voice Room) | ب) غرف الفيديو المباشر (Video Live Room) |
| --- | --- | --- |
| **مكوّن الوسائط (RTC)** | بث صوتي فقط (`enableLocalVideo(false)` / Voice Seats) + مؤثرات BGM وموجات الصوت | كاميرا كاملة (`SurfaceView` / `TextureView` + `setupLocalVideo` + فلاتر تجميل) |
| **آلية التفاعل** | شبكة مقاعد مايك (1 مضيف + مقاعد ضيوف) مع طلب مايك، قفل/فتح المقعد، كتم المايك | بث المضيف الفردي (`Master`) أو فيديو متعدد/PK (`Slave`/`Multi`) + تذاكر بث مدفوعة |
| **أدوار المستخدمين** | صاحب الغرفة (`Master`) -> الضيف على المايك (`OnMic`) -> المشرف (`RoomManager`) -> المستمع -> المحظور | المذيع (`Master`) -> الضيف المشارك (`Slave`) -> المشرف (`RoomManager`) -> المشاهد -> المحظور |
| **الشاشات التابعة حصراً** | `AudioRoomBlackListActivity`, `AudioRoomBlackAdapter`, `MultiMicroApplyAdapter`, `MultiMicroApplySettingsDialog`, `MultiMicroApplyListFragment` | `VideoRoomMasterFinishedActivity`, `PaidLiveDetailAdapter`, `PaidLiveListDetailAdapter`, `PaidLivePrepareAdapter`, `VideoLiveRewardListAdapter` |

### أ) كلاسات وملفات Layout الغرف الصوتية (Audio / Voice Room Only)
| الكلاس | الدور داخل الغرفة الصوتية | الإشارات البرمجية |
| --- | --- | --- |
| `AudioRoomBlackListActivity` | Room Moderator / Banned Control (المشرف / الحظر) | NameMatch |
| `AudioRoomBlackAdapter` | Room Moderator / Banned Control (المشرف / الحظر) | NameMatch |
| `MultiMicroApplyAdapter` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch |
| `MultiMicroApplySettingsDialog` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch |
| `MultiMicroApplyListFragment` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch |
| `MultiMicroInviteListFragment` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch |
| `AudioRoomDetailFragment` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch, micPosition |
| `AudioRoomPipView` | Room Component / Overlay | NameMatch, micPosition |
| `VideoMultiMicroView` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch, micPosition |
| `AudioRoomSlideLayout` | Room Component / Overlay | NameMatch |
| `AudioRoomDetailPresenter` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `AudioRoomOnlineItemBinding` | Room Component / Overlay | NameMatch |
| `FragmentAudioRoomDetailBinding` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `ItemCustomChatRoomBgBinding` | Room Component / Overlay | NameMatch |
| `ItemNormalChatRoomBgBinding` | Room Component / Overlay | NameMatch |
| `LayoutDialogMultiMicroApplyBinding` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch |
| `LayoutDialogMultiMicroSettingsBinding` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch |
| `LayoutMultiMicroApplyListItemBinding` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch |
| `LayoutWidgetAudioRoomMovieControllViewBinding` | Room Component / Overlay | NameMatch |
| `ListItemChatroomAudioPkChallengeBinding` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `ListItemChatroomAudioPkResultBinding` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `ListItemChatroomImageWithMedalBinding` | Room Component / Overlay | NameMatch |
| `ListItemChatroomLuckyBigWinBinding` | Room Component / Overlay | NameMatch |
| `ListItemChatroomMsgBinding` | Room Component / Overlay | NameMatch |
| `ListItemChatroomMsgWithMedalBinding` | Room Component / Overlay | NameMatch |
| `ChatRoomMessage` | Room Component / Overlay | NameMatch |
| `IMChatRoomMember` | Room Component / Overlay | NameMatch |
| `IAudioRoomModeCoreClient` | Room Component / Overlay | NameMatch |
| `GameRoomMusicPlayer` | Room Component / Overlay | NameMatch |
| `AgoraRtcEngine` | Room Component / Overlay | adjustAudioMixingVolume, startAudioMixing |
| `IBaseRtcEngine` | Room Component / Overlay | adjustAudioMixingVolume, startAudioMixing |
| `RtcEngineManager` | Room Moderator / Banned Control (المشرف / الحظر) | adjustAudioMixingVolume, startAudioMixing |
| `PlayerCoreImpl` | Room Component / Overlay | adjustAudioMixingVolume, startAudioMixing |

- **ملفات XML الخاصة بالغرف الصوتية/المايكات (0)**: _None_

### ب) كلاسات وملفات Layout غرف البث المرئي (Video Live Room Only)
| الكلاس | الدور داخل غرفة الفيديو | الإشارات البرمجية |
| --- | --- | --- |
| `VideoRoomMasterFinishedActivity` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `PaidLiveDetailAdapter` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `PaidLiveListDetailAdapter` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `PaidLivePrepareAdapter` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `VideoLiveRewardListAdapter` | Room Component / Overlay | NameMatch |
| `VideoLiveTaskListAdapter` | Room Component / Overlay | NameMatch |
| `VideoRoomClosedAdapter` | Room Component / Overlay | NameMatch |
| `VideoRoomOnlineUserAdapter` | Room Component / Overlay | NameMatch |
| `PaidLiveDetailDialog` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `PaidLiveListDetailDialog` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `PaidLivePrepareDialog` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `VideoRoomMasterBiuniqueDetailFragment` | Room Master / Host (المضيف / المذيع) | NameMatch, switchCamera |
| `VideoRoomMasterDetailFragment` | Room Master / Host (المضيف / المذيع) | NameMatch, switchCamera |
| `VideoRoomMasterMultiDetailFragment` | Room Master / Host (المضيف / المذيع) | NameMatch, switchCamera |
| `VideoRoomSlaveBiuniqueDetailFragment` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch, switchCamera |
| `VideoRoomSlaveDetailFragment` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `VideoRoomSlaveMultiDetailFragment` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch, switchCamera |
| `VideoRoomPipView` | Room Component / Overlay | NameMatch |
| `VideoLiveTaskFloatView` | Room Component / Overlay | NameMatch |
| `VideoRoomOnlineDialog` | Room Component / Overlay | NameMatch |
| `VideoLiveTaskDialog` | Room Component / Overlay | NameMatch |
| `VideoRoomDetailPresenter` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `ActivityVideoRoomMasterFinishedBinding` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `DialogLayoutPaidLiveDetailBinding` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `DialogLayoutPaidLiveListDetailBinding` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `DialogLayoutPaidLivePrepareBinding` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `DialogLiveRoomFaceunityBinding` | Room Component / Overlay | NameMatch |
| `DialogPaidLiveDetailListItemBinding` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `DialogPaidLiveListDetailListItemBinding` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `DialogPaidLivePrepareListItemBinding` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `DialogVideoLiveTaskBinding` | Room Component / Overlay | NameMatch |
| `DialogVideoRoomMasterExitBinding` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `FragmentLivePreviewBinding` | Room Component / Overlay | SurfaceView, surfaceView |
| `FragmentVideoMasterMultiRoomDetailBinding` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `FragmentVideoSlaveMultiRoomDetailBinding` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `GcxkvjqctprbmbobtsdessatiBinding` | Room Component / Overlay | SurfaceView, surfaceView |
| `ItemHomeLiveRoomBinding` | Room Component / Overlay | NameMatch |
| `ItemHomeLiveRoomHotBinding` | Room Component / Overlay | NameMatch |
| `ItemVideoLiveTaskBinding` | Room Component / Overlay | NameMatch |
| `ItemVideoLiveTaskRewardBinding` | Room Component / Overlay | NameMatch |

- **ملفات XML الخاصة بغرف الفيديو والبث المدفوع (13)**: `res/layout/gt.xml`, `res/layout/hr.xml`, `res/layout/kj.xml`, `res/layout/kk.xml`, `res/layout/km.xml`, `res/layout/q3.xml`, `res/layout/r0.xml`, `res/layout/sv.xml`, `res/layout/ue.xml`, `res/layout/vp.xml`, `res/layout/vq.xml`, `res/layout/wc.xml`, `res/layout/wt.xml`

### ج) الطبقات المشتركة داخل الغرفة (Chat / Overlays / Controls)
| الكلاس | الوظيفة |
| --- | --- |
| `IRoomSearchView` | Room Component / Overlay |
| `RoomFrameActivity` | Room Component / Overlay |
| `CustomRoomBackgroundActivity` | Room Component / Overlay |
| `RoomChoosePhotoActivity` | Room Component / Overlay |
| `RoomFinishedActivity` | Room Component / Overlay |
| `RoomInviteActivity` | Room Component / Overlay |
| `RoomLevelRecordActivity` | Room Component / Overlay |
| `RoomManagerListActivity` | Room Moderator / Banned Control (المشرف / الحظر) |
| `RoomPersonalChatDialog` | Room Component / Overlay |
| `RoomPlayTipActivity` | Room Component / Overlay |
| `RoomSelectBackgroundActivity` | Room Component / Overlay |
| `RoomSettingsActivity` | Room Component / Overlay |
| `RoomSettingsByAudienceActivity` | Co-Host / Audience / Viewer (المساعد / المشاهد) |
| `RoomTopicActivity` | Room Component / Overlay |
| `RoomLuckyBagRecordActivity` | Room Component / Overlay |
| `RoomSelectBackgroundDialog` | Room Component / Overlay |
| `RoomContributeListDialog` | Room Component / Overlay |
| `RoomGameFuncDialog` | Room Component / Overlay |
| `RoomGameLevelDialog` | Room Component / Overlay |
| `RoomLevelContributerRankFragment` | Room Component / Overlay |
| `RoomLevelContributionFragment` | Room Component / Overlay |
| `RoomLevelRewardFragment` | Room Component / Overlay |
| `RoomLevelTaskFragment` | Room Component / Overlay |
| `LivePreviewFragment` | Room Component / Overlay |
| `RoomLuckyBagFragment` | Room Component / Overlay |
| `RoomGameDetailFragment` | Co-Host / Audience / Viewer (المساعد / المشاهد) |
| `GameRoomBottomView` | Room Component / Overlay |
| `GameFullTipBannerRoomView` | Room Component / Overlay |
| `CarRoomPlayView` | Room Component / Overlay |
| `RoomLevelContributionHeadView` | Room Component / Overlay |

---

## 2. نظام الـ VIP والنبلاء (الأدوار، الامتيازات، والموارد)
- **دور المشتري/المُهدي (`Buyer/Sender`)**: شاشات الشراء والتجديد وإهداء الـ VIP لصديق.
- **دور حامل الـ VIP (`VIP Holder`)**: شارة المستوى (`vipGrade`/`nobleLevel`)، مركبة دخول `SVGA` عند دخول الغرفة، إطار صورة (`Avatar Frame`)، فقاعة دردشة، وضع التخفي/مكافحة الطرد (`stealth`/`antiKick`) حسب الكود.
- **دور الزائر غير المشترك (`Non-VIP`)**: يرى شارات وامتيازات الـ VIP للآخرين وتظهر له أزرار الترقية/الاشتراك.

| كلاس الـ VIP | الدور / المسؤولية | الحقول والدوال المكتشفة |
| --- | --- | --- |
| `MessageAdapter` | VIP Gating / Badge / Entrance Effect | vipGrade |
| `PkPageDetailView` | VIP Tiers & Privileges Showcase | vipGrade |
| `UserInfoActivity` | VIP Tiers & Privileges Showcase | vipGrade |
| `UserInfoModifyActivity` | VIP Tiers & Privileges Showcase | vipGrade |
| `UserInfoHeadView` | VIP Tiers & Privileges Showcase | vipGrade |
| `AttentionListActivity` | VIP Model / Controller | vipPrivilegeUrl |
| `FansListActivity` | VIP Model / Controller | vipPrivilegeUrl |
| `FriendsListActivity` | VIP Model / Controller | vipPrivilegeUrl |
| `AttentionListAdapter` | VIP Gating / Badge / Entrance Effect | vipGrade |
| `FansListAdapter` | VIP Gating / Badge / Entrance Effect | vipGrade |
| `FriendsListAdapter` | VIP Gating / Badge / Entrance Effect | vipGrade |
| `VisitorsListFragment` | VIP Gating / Badge / Entrance Effect | vipGrade |
| `DialogSvipUpgradeBinding` | VIP Model / Controller | DialogSvipUpgradeBinding |
| `LayoutDialogVipBinding` | VIP Model / Controller | LayoutDialogVipBinding |
| `ListItemOnlineUserVipEmptyBinding` | VIP Model / Controller | ListItemOnlineUserVipEmptyBinding |
| `ListItemOnlineUserVipTitleBinding` | VIP Model / Controller | ListItemOnlineUserVipTitleBinding |
| `ListItemVipOrdinarySeatsEmptyBinding` | VIP Model / Controller | ListItemVipOrdinarySeatsEmptyBinding |
| `ListItemVipOrdinarySeatsTitleBinding` | VIP Model / Controller | ListItemVipOrdinarySeatsTitleBinding |
| `ListItemVipPremiumSeatsEmptyBinding` | VIP Model / Controller | ListItemVipPremiumSeatsEmptyBinding |
| `ListItemVipPremiumSeatsTitleBinding` | VIP Model / Controller | ListItemVipPremiumSeatsTitleBinding |
| `RankingItemInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `HomeRoom` | VIP Gating / Badge / Entrance Effect | vipGrade |
| `RankItemInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `RoomRankInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `MicroApplyInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `RoomClosedInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `RoomLevelInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `LuckyBagInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `LuckyBagRecordInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `PkReadyInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `AttentionNormalInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `AttentionVipInfo` | VIP Tiers & Privileges Showcase | AttentionVipInfo |
| `BaseVipListInfo` | VIP Tiers & Privileges Showcase | BaseVipListInfo |
| `FanNormalInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `FanVipInfo` | VIP Tiers & Privileges Showcase | FanVipInfo |
| `FriendNormalInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `FriendVipInfo` | VIP Tiers & Privileges Showcase | FriendVipInfo |
| `SVipDetailInfo` | VIP Tiers & Privileges Showcase | SVipDetailInfo |
| `SupporterInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `VipDetailInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `VisitorsInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `WatchHistoryInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `VipGradeInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `ReUsedWebSocketManager` | VIP Gating / Badge / Entrance Effect | vipGrade |
| `ShareMemberInfo` | VIP Tiers & Privileges Showcase | vipGrade |

- **ملفات Layout الـ VIP (0)**: _None_
- **موارد وصور VIP في `res/` و`assets/` (2)**: `assets/sticker/sticker_pk_lose/pic/broken_crown.png`, `assets/sticker/sticker_pk_win/pic/crown.png`
- **واجهات VIP API / URLs**: `https://beta.dika.wooyavip.com/`, `https://dika.res.wooyavip.com/`, `wss://dika.im.wooyavip.com/`, `https://dika.game.wooyavip.com`
- **نصوص VIP المستخرجة**: `gn`: "Become SVIP" | `go`: "Become VIP" | `ho`: "bg_user_info_dress_up_vip1" | `hp`: "bg_user_info_dress_up_vip2" | `hq`: "bg_user_info_dress_up_vip3" | `hr`: "bg_user_info_dress_up_vip4" | `hs`: "bg_user_info_dress_up_vip5" | `ht`: "bg_user_info_dress_up_vip6" | `hu`: "bg_user_info_dress_up_vip7" | `hv`: "bg_user_info_dress_up_vip8" | `hw`: "bg_user_info_vip1" | `hx`: "bg_user_info_vip2" | `hy`: "bg_user_info_vip3" | `hz`: "bg_user_info_vip4" | `i0`: "bg_user_info_vip5" | `i1`: "bg_user_info_vip6" | `i2`: "bg_user_info_vip7" | `i3`: "bg_user_info_vip8" | `ry`: "You don't have VIP\n VIP is a symbol of the noble status in this room" | `ud`: "SVIP2 and above can use" | `ue`: "Exclusive SVIP stickers unlocked" | `xr`: "SVIP" | `xs`: "VIP" | `yk`: "Become to VIP to give exclusive gifts." | `a1l`: "ic_user_info_noble_frame_bg_vip1"

---

## 3. نظام القنابل وصناديق الحظ والظرف الأحمر (Bombs / LuckyBox / RedPacket — آلية العمل)
> **تسلسل العمل القياسي في الكود**:
> 1. **الإطلاق/الشحن (`Launch`)**: تفعيل القنبلة/الصندوق عبر إنفاق عملات/هدايا بالغرفة أو شحن عداد التقدم.
> 2. **العد التنازلي والبث (`Countdown & Broadcast`)**: إرسال إشعار Socket/IM لجميع من في الغرفة مع مؤقت عد تنازلي عائم فوق الغرفة.
> 3. **الالتقاط (`Claim / Grab`)**: عند انتهاء العد التنازلي يضغط الحضور لالتقاط المكافأة وفق شروط الأهلية (متابعة/تواجد بالغرفة).
> 4. **التشغيل البصري (`Visuals`)**: تشغيل أنيميشن `.svga` للانفجار/الفتح وعرض قائمة الفائزين.

| كلاس القنبلة / الصندوق | المرحلة في دورة العمل | الإشارات والحقول المكتشفة |
| --- | --- | --- |
| `RoomLuckyBagRecordActivity` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | RoomLuckyBagRecordActivity |
| `RoomBannerAdapter` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | redpacket, LuckyBox |
| `RoomLuckyBagRecordAdapter` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | RoomLuckyBagRecordAdapter |
| `AudioRoomDetailFragment` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | countdown, luckyBag |
| `RunnableC١٤٧٣` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | LuckyBox, redpacket |
| `RoomLuckyBagFragment` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | RoomLuckyBagFragment |
| `WorldLuckyBagFragment` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | WorldLuckyBagFragment |
| `LuckyBagBannerView` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | LuckyBagBannerView |
| `LuckyBagFloatView` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | LuckyBagFloatView |
| `LuckyBagTypeView` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | LuckyBagTypeView |
| `RoomBannerViewPager` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | redpacket, LuckyBox |
| `C١٦٠٧` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `BaseRoomDetailPresenter` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | redpacket, LuckyBox |
| `PrivateChatListAdapter` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | redpacket, LuckyBox |
| `CommonWebViewActivity` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `ActivityLuckyBagRecordListItemBinding` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | ActivityLuckyBagRecordListItemBinding |
| `ActivityLuckyBagRecordListItemHeaderBinding` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | ActivityLuckyBagRecordListItemHeaderBinding |
| `DialogAudioBirthdayBoxGiftBinding` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | DialogAudioBirthdayBoxGiftBinding |
| `DialogLayoutRoomLuckyBagBinding` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | DialogLayoutRoomLuckyBagBinding |
| `DialogLuckyBagReceiveBinding` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | DialogLuckyBagReceiveBinding |
| `DialogLuckyBagReceiveDetailBinding` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | DialogLuckyBagReceiveDetailBinding |
| `FragmentRoomLuckyBagBinding` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | FragmentRoomLuckyBagBinding |
| `FragmentWorldLuckyBagBinding` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | FragmentWorldLuckyBagBinding |
| `LayoutWidgetLuckyBagBannerBinding` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | LayoutWidgetLuckyBagBannerBinding |
| `LayoutWidgetLuckyBagFloatBinding` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | LayoutWidgetLuckyBagFloatBinding |
| `LayoutWidgetLuckyBagTypeBinding` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | LayoutWidgetLuckyBagTypeBinding |
| `RedPacketAttachment` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `ActionDialogInfo` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `RedPacketInfoV2` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `ShareRedBagInfo` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `WebViewInfo` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `RoomLuckyBoxAddGold` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | RoomLuckyBoxAddGold |
| `VideoCallInfo` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | LuckyBox, remainTime |
| `LuckyBagInfo` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | LuckyBagInfo |
| `LuckyBagRecordInfo` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | LuckyBagRecordInfo |
| `ShareCoreImpl` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |

- **ملفات Layout القنابل والصناديق (0)**: _None_
- **أصول القنابل في `res/` و`assets/` (9)**: `assets/images/blue_gift_bomb2_1x.png`, `assets/images/gift_bomb_1x.png`, `assets/images/green_gift_bomb2_1x.png`, `assets/images/orange_gift_bomb2_1x.png`, `assets/images/pink_gift_bomb2_1x.png`, `assets/images/purple_gift_bomb2_1x.png`, `assets/images/red_gift_bomb2_1x.png`, `assets/images/yellow_gift_bomb2_1x.png`, `assets/luckyPound/level_1_boom.svga`
- **واجهات API / URLs للقنابل**: _None_
- **نصوص القنابل المستخرجة**: `ve`: "Bomb" | `azx`: "%s room detonated gift bomb"

---

## 4. نظام الهدايا وملفات `.svga` والرسوميات المتحركة (المكان والدور الدقيق)

### أ) كلاسات الهدايا ولوحة الإرسال
| كلاس الهدية | الدور والمكان | الحقول والدوال المكتشفة |
| --- | --- | --- |
| `MsgViewHolderGift` | Gift Logic / Controller | giftName |
| `PlantBeanPresenter` | Gift DTO / Pricing & Media Model | PlantBeanPresenter |
| `PlantBeanRuleListPresenter` | Gift DTO / Pricing & Media Model | PlantBeanRuleListPresenter |
| `PlantRankListPresenter` | Gift Logic / Controller | PlantRankListPresenter |
| `PlantRewardListPresenter` | Gift Logic / Controller | PlantRewardListPresenter |
| `FindSquarePresenter` | Gift Logic / Controller | FindSquarePresenter |
| `ISendGiftView` | Gift Logic / Controller | ISendGiftView |
| `LuckyDrawPresenter` | Gift Logic / Controller | LuckyDrawPresenter |
| `SendGiftPresenter` | Gift Logic / Controller | giftId |
| `HomePresenter` | Gift Logic / Controller | HomePresenter |
| `MainPresenter` | Gift Logic / Controller | MainPresenter |
| `SearchRoomPresenter` | Gift Logic / Controller | SearchRoomPresenter |
| `InitPresenter` | Gift Logic / Controller | InitPresenter |
| `BaseCertMvpPresenter` | Gift Logic / Controller | BaseCertMvpPresenter |
| `LoginPresenter` | Gift Logic / Controller | LoginPresenter |
| `MainMessagePresenter` | Gift Logic / Controller | MainMessagePresenter |
| `PrivateChatListPresenter` | Gift Logic / Controller | PrivateChatListPresenter |
| `RankListPresenter` | Gift Logic / Controller | RankListPresenter |
| `RankingListPresenter` | Gift Logic / Controller | RankingListPresenter |
| `RedPackagePresenter` | Gift Logic / Controller | RedPackagePresenter |
| `DressUpPresenter` | Gift Logic / Controller | DressUpPresenter |
| `RoomModelBirthdayGiftAdapter` | Gift DTO / Pricing & Media Model | RoomModelBirthdayGiftAdapter |
| `RoomGameLevelDialog` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SVGAImageView, sVGAImageView |
| `GiftBannerView` | Room SVGA / Banner Playback Layer (تشغيل التأثير في الغرفة) | GiftBannerView |
| `GiftEffectsPlayView` | Room SVGA / Banner Playback Layer (تشغيل التأثير في الغرفة) | GiftEffectsPlayView |
| `GiftLazyView` | Gift Logic / Controller | svgaImageview, comboCount |
| `GiftNumAnimateView` | Room SVGA / Banner Playback Layer (تشغيل التأثير في الغرفة) | GiftNumAnimateView |
| `GiftTrackNewView` | Gift Logic / Controller | comboCount |
| `ComboGiftView` | Gift Logic / Controller | ComboGiftView |
| `GiftEffectsView` | Room SVGA / Banner Playback Layer (تشغيل التأثير في الغرفة) | svgaImageview, playGiftVoice |
| `GiftThresholdView` | Gift Logic / Controller | SVGAImageView |
| `LuckyGiftBigWinView` | Gift Logic / Controller | LuckyGiftBigWinView |
| `LuckyGiftFullTipView` | Gift Logic / Controller | LuckyGiftFullTipView |
| `LuckyGiftSelectorHeadView` | Gift Logic / Controller | LuckyGiftSelectorHeadView |
| `LuckyGiftView` | Gift Logic / Controller | LuckyGiftView |
| `LuckyPoundView` | Gift Logic / Controller | SVGAImageView, svgaImageview |
| `LuckyDrawGiftSelectorHeadView` | Gift Logic / Controller | LuckyDrawGiftSelectorHeadView |
| `AudioMicView` | Gift Logic / Controller | SVGAImageView, sVGAImageView |
| `PkPageDetailView` | Gift Logic / Controller | SVGAImageView, sVGAImageView |
| `PersonalChatFragment` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SVGAImageView, sVGAImageView |
| `UserInfoDialog` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SVGAImageView, sVGAImageView |
| `PlantBeansDialog` | Gift Tray / Selection Panel (اختيار وإرسال الهدية) | SVGAImageView, sVGAImageView |
| `SendGiftActivity` | Gift Logic / Controller | SendGiftActivity |
| `GiftAvatarAdapter` | Gift Logic / Controller | GiftAvatarAdapter |
| `GiftType` | Gift Logic / Controller | GiftType |
| `GiftPagerSelector` | Gift Logic / Controller | GiftType, giftType, giftName |
| `GiftTabAdapter` | Gift Logic / Controller | GiftTabAdapter |
| `GiftTabView` | Gift Logic / Controller | GiftTabView |
| `GiftTickLevelView` | Gift Logic / Controller | GiftTickLevelView |
| `GiftTickWalletFloatView` | Gift Logic / Controller | GiftTickWalletFloatView |

- **ملفات Layout الهدايا (0)**: _None_
- **واجهات Gift / SVGA APIs**: `https://res.dikalive.com/gift/`

### ب) الفهرس الدقيق لملفات ومراجع `.svga` و`.pag` وLottie (150)
| المسار أو المرجع | المصدر | الحجم | الدور الوظيفي | المكان داخل التطبيق |
| --- | --- | ---: | --- | --- |
| `assets/giftCount/10.svga` | APK assets/ | 100.5 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/1314.svga` | APK assets/ | 979.3 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/188.svga` | APK assets/ | 199.4 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/520.svga` | APK assets/ | 269.0 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/66.svga` | APK assets/ | 27.1 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/99.svga` | APK assets/ | 76.4 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/loading/loading_audio_pk_matching.svga` | APK assets/ | 0.6 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/local_resource.json` | APK assets/ | 39.3 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/login/login_welcome.svga` | APK assets/ | 2014.2 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/luckyPound/level_1_100.json` | APK assets/ | 14.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_15.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_25.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_35.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_45.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_5.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_60.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_70.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_80.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_90.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_boom.svga` | APK assets/ | 343.4 KB | **Bomb / LuckyBox / Red-Packet Effect** | Room Floating Bomb Countdown -> Claim/Explosion Overlay |
| `assets/luckyPound/level_2_100.json` | APK assets/ | 14.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_15.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_25.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_35.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_45.json` | APK assets/ | 20.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_5.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_60.json` | APK assets/ | 20.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_70.json` | APK assets/ | 20.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_80.json` | APK assets/ | 20.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_2_90.json` | APK assets/ | 20.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_100.json` | APK assets/ | 14.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_15.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_25.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_35.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_45.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_5.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_60.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_70.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_80.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_3_90.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_100.json` | APK assets/ | 14.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_15.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_25.json` | APK assets/ | 20.1 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_35.json` | APK assets/ | 20.1 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_45.json` | APK assets/ | 20.1 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_5.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_60.json` | APK assets/ | 20.1 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_70.json` | APK assets/ | 20.1 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_80.json` | APK assets/ | 20.1 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_4_90.json` | APK assets/ | 20.1 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_100.json` | APK assets/ | 14.1 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_15.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_25.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_35.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_45.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_5.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_60.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_70.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_80.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_5_90.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_100.json` | APK assets/ | 14.1 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_15.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_25.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_35.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_45.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_5.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_60.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_70.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_80.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_6_90.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_100.json` | APK assets/ | 14.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_15.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_25.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_35.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_45.json` | APK assets/ | 20.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_5.json` | APK assets/ | 20.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_60.json` | APK assets/ | 20.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_70.json` | APK assets/ | 20.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_80.json` | APK assets/ | 20.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_7_90.json` | APK assets/ | 20.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/microredwave.svga` | APK assets/ | 1.7 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/minimizeState/audio.svga` | APK assets/ | 1.7 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/onlineState/microredwave.svga` | APK assets/ | 1.7 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/roomGift/ic_room_gift.svga` | APK assets/ | 673.4 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/roomMode/room_pair_success.svga` | APK assets/ | 3435.8 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/roomPk/audio_pk_touzi.svga` | APK assets/ | 544.6 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/roomPk/ic_pk_result_wait.svga` | APK assets/ | 2.4 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/roomPk/pk_approach_countdown.svga` | APK assets/ | 4.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/roomPk/pk_approach_start.svga` | APK assets/ | 381.5 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/roomPlant/plantbean.svga` | APK assets/ | 162.4 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/roomPlant/plantbeanreward.svga` | APK assets/ | 20.3 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/slaveLoading/slave_enter_room_loading.svga` | APK assets/ | 318.7 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/sticker/config.json` | APK assets/ | 0.6 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/sticker/sticker_pk_lose/config.json` | APK assets/ | 0.1 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/sticker/sticker_pk_lose/list-pklose.json` | APK assets/ | 1.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/sticker/sticker_pk_win/config.json` | APK assets/ | 0.1 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/sticker/sticker_pk_win/list-pkwin.json` | APK assets/ | 1.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/supplierconfig.json` | APK assets/ | 0.2 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/user/video_call.svga` | APK assets/ | 1.5 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/video_water_mark_txt.json` | APK assets/ | 0.9 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.opensource.svga` | Code Ref (`DikaLiveApplication`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.tongdaxing.xchat_core.manager.svg.Svga` | Code Ref (`DikaLiveApplication`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.tongdaxing.xchat_core.manager.svg.SVGA` | Code Ref (`InitPresenter`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `com.opensource.svgaplayer.SVGA` | Code Ref (`RoomMovieAdapter`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `minimizeState/audio.svga` | Code Ref (`RoomMovieAdapter`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `fragmentAudioRoomDetailBinding12.svga` | Code Ref (`AudioRoomDetailFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `fragmentVideoSlaveRoomDetailBinding14.svga` | Code Ref (`VideoRoomSlaveDetailFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `fragmentVideoSlaveMultiRoomDetailBinding13.svga` | Code Ref (`VideoRoomSlaveMultiDetailFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.tongdaxing.xchat_core.ext.SVGA` | Code Ref (`ComingMsgView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `layoutWidgetComingMsgBindingInflate.svga` | Code Ref (`ComingMsgView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `layoutWidgetComingMsgBinding.svga` | Code Ref (`ComingMsgView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `slaveLoading/slave_enter_room_loading.svga` | Code Ref (`EnterTransitionView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `layoutWidgetGiftEffectsBinding.svga` | Code Ref (`GiftLazyView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `com.tongdaxing.xchat_core.bean.SVGA` | Code Ref (`GiftEffectsView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `giftCount/10.svga` | Code Ref (`GiftThresholdView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `giftCount/66.svga` | Code Ref (`GiftThresholdView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `giftCount/99.svga` | Code Ref (`GiftThresholdView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `giftCount/188.svga` | Code Ref (`GiftThresholdView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `giftCount/520.svga` | Code Ref (`GiftThresholdView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `giftCount/1314.svga` | Code Ref (`GiftThresholdView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `luckyPound/level_1_boom.svga` | Code Ref (`LuckyPoundView`) | - | **Bomb / LuckyBox / Red-Packet Effect** | Room Floating Bomb Countdown -> Claim/Explosion Overlay |
| `listItemGuestMicroBinding.svga` | Code Ref (`AudioMicNormalLayout`) | - | **Chat Bubble / Mic Wave Effect (فقاعة/موجة)** | Room Chat Item Background / Voice Room Mic Wave Ring |
| `layoutWidgetMultiAudioMicroBinding.svga` | Code Ref (`AudioMicroView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `roomPk/pk_approach_countdown.svga` | Code Ref (`PkPageDetailView`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `roomPk/pk_approach_start.svga` | Code Ref (`PkPageDetailView`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `fragmentPrivateChatBinding2.svga` | Code Ref (`PersonalChatFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `fragmentPrivateChatBinding4.svga` | Code Ref (`PersonalChatFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `onlineState/microredwave.svga` | Code Ref (`PersonalChatFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `fragmentPrivateChatBinding5.svga` | Code Ref (`PersonalChatFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `roomPlant/plantbean.svga` | Code Ref (`PlantBeansDialog`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `dialogBottomGiftRvBinding.svga` | Code Ref (`GiftPagerSelector`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `SVGAParserManager.SVGA` | Code Ref (`StatusBannerAdapter`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `layoutAvatarHeadwearBinding.svga` | Code Ref (`RankListItemAdapter`) | - | **Avatar Frame / Headwear Effect (إطار)** | Avatar Border Overlay (`MineCenter` / `UserInfo` / Room Mic Seat / Chat) |
| `layoutWidgetDynamicViewBinding.svga` | Code Ref (`DynamicView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `activityMainSplashBinding2.svga` | Code Ref (`SplashActivity$initSplashDrawable$1`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `activityMainSplashBinding3.svga` | Code Ref (`SplashActivity$initSplashDrawable$1`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `activityMainSplashBinding5.svga` | Code Ref (`SplashActivity$initSplashDrawable$1`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `activityMainSplashBinding8.svga` | Code Ref (`SplashActivity$initSplashDrawable$1`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `login/login_welcome.svga` | Code Ref (`LoginActivity`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `fragmentMeMainBinding.svga` | Code Ref (`MineFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `layoutWidgetAnimationPlayerViewBindingInflate.svga` | Code Ref (`AnimationPlayerView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `layoutWidgetAnimationPlayerViewBinding.svga` | Code Ref (`AnimationPlayerView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `layoutWidgetThemeItemBinding.svga` | Code Ref (`TabItemView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `layoutWidgetThemeItemBindingInflate.svga` | Code Ref (`ThemeView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.dika.mobile.room.avroom.widget.micro.Svga` | Code Ref (`ActivityDressUpMallBinding`) | - | **Chat Bubble / Mic Wave Effect (فقاعة/موجة)** | Room Chat Item Background / Voice Room Mic Wave Ring |
| `this.svga` | Code Ref (`ActivityLoginMainBinding`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.dika.mobile.room.gift.widget.Pag` | Code Ref (`DialogLayoutMainBannerBinding`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `R.id.svga` | Code Ref (`LayoutRoomHourListItemBinding`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `this.pag` | Code Ref (`AccountInfo`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `layoutWidgetMinimizeBinding.svga` | Code Ref (`C٤٢٧٢`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |

---

## 5. متجر الإطارات والدخوليات والزينة (Frames, Entrances/Mounts & Dress-Up Mall)
> **أدوار المتجر والمقتنيات**:
> - **المشتري / المُهدي (`Buyer / Gifter`)**: يتصفح أقسام المتجر (**إطارات الصورة**، **الدخوليات والمركبات**، **فقاعات الدردشة**، **موجات المايك**)، يعاين الـ `SVGA` أو الإطار قبل الدفع، يحدد المدة (7/15/30 يوم)، ثم يشتري لنفسه (`buyDress`/`buyProp`) أو يهدي لصديق (`giveProp`/`giveFriend`).
> - **المالك / المرتدي (`Owner / Wearer`)**: يدير مقتنياته من الحقيبة/الخزانة (`MyBag` / `Wardrobe`)، يقوم بالارتداء (`wear`/`equip`) أو الخلع (`takeOff`/`unwear`) وتجديد العناصر قبل انتهاء `expireTime`.
> - **الحضور بالغرفة والزائر (`Room Audience / Visitor`)**: يشاهد **الإطار** حول صورة المستخدم في مقاعد المايك والـ Chat والملف الشخصي، وعند دخول المالك للغرفة يُعرض تأثير **الدخولية (`Entrance Mount SVGA`)** تلقائياً للجميع عبر حدث الدخول.
>
> **آلية العمل في 4 خطوات**:
> 1. **العرض والمعاينة (`Preview`)**: تحميل تبويبات المتجر وتجربة أنيميشن الدخولية/الإطار محلياً قبل الشراء.
> 2. **الشراء/الإهداء (`Purchase/Gift`)**: خصم العملات وإضافة العنصر إلى حقيبة المستلم بتاريخ صلاحية (`expireTime`).
> 3. **التجهيز (`Equip/Wear`)**: تعيين `isUsing=1` وتحديث حقول المستخدم (`headwearUrl`, `mountUrl`, `bubbleUrl`).
> 4. **العرض المتزامن (`Room & Profile Sync`)**: بث المعرفات عند دخول الغرفة لتشغيل `.svga` الدخولية ورسم الإطار على الصورة الرمزية.

| كلاس المتجر / الزينة | المرحلة / الدور | الحقول والدوال المكتشفة |
| --- | --- | --- |
| `DressUpPresenter` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headWearList |
| `RoomLevelManagerAdapter` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearUrl, headwearVggUrl |
| `VideoRoomOnlineUserAdapter` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearUrl, headwearVggUrl |
| `C١٥٣٧` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearUrl, Equip |
| `MicroUserInfoView` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearUrl, headwearVggUrl |
| `AudioMicNormalLayout` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `AudioMicroView` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearVggUrl, headwearUrl, headwearVggUrl2, headwearUrl2 |
| `AudioRoomPipView` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearUrl, headwearVggUrl, headwearCustomize, headwearUrl2, headwearVggUrl2 |
| `UserInfoDialog` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearUrl, headwearVggUrl |
| `TurntableCreateDialog` | متجر الزينة والمظهر (Cosmetic Store / Model) | EntranceFeeAdapter, entranceFeeAdapter |
| `RankListItemAdapter` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearUrl, headwearVggUrl, headwearCustomize, Equip |
| `DressUpMallActivity` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, voiceWave |
| `DressUpMallBackpackActivity` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `DressUpMallItemAdapter` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | DressUpMallItemAdapter |
| `DressUpPreviewUserInfoDialog` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearUrl, headwearVggUrl |
| `DressUpMallItemFragment` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `UserInfoActivity` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwear, carUrl, Equip |
| `DressUpWallAdapter` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | DressUpWallAdapter |
| `UserInfoDressUpListFragment` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `UserInfoHeadView` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearUrl, headwearVggUrl, voiceWave |
| `RankingAdapter` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwear_url, headwearVggUrl |
| `VideoRankListAdapter` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearUrl, headwearVggUrl |
| `RecordVoiceBarView` | متجر الزينة والمظهر (Cosmetic Store / Model) | voiceWave |
| `VoiceWaveView` | 4) الظهور الفعلي في الغرفة والملف (Room Avatar Frame / Entrance Mount / Bubble) | VoiceWaveView |
| `WearPreviewView` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearUrl, headwearCustomize |
| `ActivityDressUpMallBackpackBinding` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | ActivityDressUpMallBackpackBinding |
| `ActivityDressUpMallBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | voiceWave |
| `ActivityMyRelationshipChangeBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwear1, headwear2 |
| `DialogAudioPkMatchSuccessBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwear1, headwear2 |
| `DialogAudioPkWaitingMatchBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwear1 |
| `DialogDressUpPreviewEnterBinding` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | DialogDressUpPreviewEnterBinding |
| `DialogDressUpPreviewRoomChatBgBinding` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | DialogDressUpPreviewRoomChatBgBinding |
| `DialogHeadwearDetailBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | DialogHeadwearDetailBinding |
| `DialogShopUseRulesBinding` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | DialogShopUseRulesBinding |
| `DialogTurntableOutBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, avatarFrame |
| `DialogTurntableWinBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, avatarFrame |
| `DressUpMagicIndicatorItemBinding` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | DressUpMagicIndicatorItemBinding |
| `FragmentDressUpMallBinding` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | FragmentDressUpMallBinding |
| `FragmentDressUpMallListItemBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | FragmentDressUpMallListItemBinding |
| `FragmentLayoutRoomLevelInfoBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearFirst, headwearSecond, headwearThird |
| `FragmentLayoutRoomLevelInfoNewBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearFirst, headwearSecond, headwearThird |
| `ItemLuckyDrawBannerBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwear |
| `ItemMyRelationshipBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwear1, headwear2 |
| `ItemMyrelationshipBigBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwear |
| `ItemMyrelationshipSmallBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwear |
| `ItemUserInfoDressupWallContentBinding` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | ItemUserInfoDressupWallContentBinding |
| `LayoutAvatarHeadwearBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | LayoutAvatarHeadwearBinding |
| `LayoutWidgetMyRelationshipBannerBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwear1, headwear2 |
| `LayoutWidgetMyrelationshipViewBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearC1, headwearC2, headwearE1, headwearE2 |
| `LayoutWidgetRandomMatchingSlaveBinding` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwear1 |

- **ملفات Layout المتجر والإطارات والدخوليات (0)**: _None_
- **موارد الإطارات (`Frames / Headwear` — 0)**: _None_
- **موارد الدخوليات والمركبات (`Entrances / Mounts / Cars` — 0)**: _None_
- **موارد الفقاعات والزينة (`Bubbles / Waves / Decor` — 0)**: _None_
- **واجهات Store / DressUp APIs**: `https://h.trace.qq.com/kv?attaid=0f500064192&token=4725229671&carrier=`, `https://cs.android.com/android/_/android/platform/frameworks/base/+/89608118192580ffca026b5dacafa637a556d578`, `https://cs.android.com/android/_/android/platform/frameworks/base/+/1f771846c51148b7cb6283e6dc82a216ffaa5353`, `https://github.com/android/platform_frameworks_base/commit/7a96f3c917e0001ee739b65da37b2fadec7d7765`, `https://github.com/android/platform_frameworks_base/commit/e0bef71662d81caaaa0d7214fb0bef5d39996a69`, `https://github.com/android/platform_frameworks_base/commit/9b5257c9c99c4cb541d8e8e78fb04f008b1a9091`, `https://github.com/android/platform_frameworks_base/commit/af7dcdf35a37d7a7dbaad7d9869c1c91bce2272b`, `https://github.com/android/platform_frameworks_base/commit`, `https://github.com/android/platform_frameworks_base/commit/893d6fe48d37f71e683f722457bea646994a10`, `https://github.com/android/platform_frameworks_base/commit/b3a9bc038d3a218b1dbdf7b5668e3d6c12be5e`, `https://github.com/android/platform_frameworks_base/commit/27db46850b708070452c0ce49daf5f79503fbde6`, `https://github.com/aosp-mirror/platform_frameworks_base/commit/86b326012813f09d8f1de7d6d26c986a909d`
- **نصوص المتجر المستخرجة**: `c4`: "Please give the app album permission so that it can be used normally." | `gs`: "bg_dress_up_mall_top" | `gt`: "bg_dress_up_my_top" | `ho`: "bg_user_info_dress_up_vip1" | `hp`: "bg_user_info_dress_up_vip2" | `hq`: "bg_user_info_dress_up_vip3" | `hr`: "bg_user_info_dress_up_vip4" | `hs`: "bg_user_info_dress_up_vip5" | `ht`: "bg_user_info_dress_up_vip6" | `hu`: "bg_user_info_dress_up_vip7" | `hv`: "bg_user_info_dress_up_vip8" | `i7`: "Mall payout" | `kc`: "Special effects for small gifts in this room have been blocked" | `lo`: "Ride" | `mf`: "Please select the amount of recharge" | `n1`: "Please select the withdrawal amount" | `sc`: "Mall" | `sk`: "You can view and equip the cosmetic items you own on the Inventory page." | `sn`: "Chat bubbles" | `ty`: "The number of diamonds is less than the amount" | `yz`: "Gold coin amount" | `zf`: "In the mall, you can buy headwear,ride and theme." | `zy`: "Headwear" | `a1l`: "ic_user_info_noble_frame_bg_vip1" | `a1m`: "ic_user_info_noble_frame_bg_vip2"
