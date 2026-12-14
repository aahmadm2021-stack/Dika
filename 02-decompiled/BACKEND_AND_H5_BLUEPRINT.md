# المخطط الشامل للخادم الخلفي وصفحات H5 وإعادة البناء — com.dika.mobile

> يجمع هذا الدليل **كل مسارات الـ APIs** (بما فيها دوال `UriProvider.concat` و`Retrofit` و`WebSocket`)، **الحقول البرمجية للـ DTOs حتى بدون `@SerializedName`**، **جداول حالات `switch` ومفاتيح `JSONObject` المستعادة من البايت-كود (`dexlib2`)**، **بروتوكول الزمن الحقيقي (WebSocket / IM Attachments)**، و**خريطة صفحات H5 وجسر `JavascriptInterface`** بالإضافة إلى توليد نواة خادم حقيقي جاهز في `05-real-backend-starter/`.

- **إجمالي المسارات ونقاط الاتصال المكتشفة**: 266 (بما فيها دوال `UriProvider` و`Retrofit` و`WS`)
- **نطاقات الخادم الأساسية (Server Hosts)**: 17
- **نماذج البيانات المستخرجة (`DTOs / Beans / JSONObject`)**: 383
- **كلاسات أحداث السوكيت والزمن الحقيقي**: 47 | **جداول `switch` المستعادة من البايت-كود**: 217
- **روابط وصفحات H5 / دوال JSBridge**: 68 رابط H5 · 83 دالة جسر (`WebView`)

---

## 1. خوادم التطبيق الأساسية والنطاقات المكتشفة (Base Servers & Hosts)
- **`DEFAULT_FLAG_URL`** = `https://pic.vchat-onlie.com/country/flag/ic_pakistan.png`
- **`ACCESS_URL`** = `https://res.dikalive.com`
- **`IM_RELEASE_MAIN_URL`** = `wss://im.dikalive.com`
- **`IM_URL`** = `wss://im.dikalive.com`
- **`JAVA_WEB_CDN_RELEASE_MAIN_URL`** = `https://res.dikalive.com`
- **`JAVA_WEB_CDN_URL`** = `https://res.dikalive.com`
- **`JAVA_WEB_GAME_URL`** = `https://game.dikalive.com`
- **`JAVA_WEB_RELEASE_MAIN_URL`** = `https://www.dikalive.com`
- **`JAVA_WEB_URL`** = `https://www.dikalive.com`
- **`LODO_SERVER_URL`** = `https://game-res.dikalive.com/dika`

- **النطاقات غير التابعة للـ SDKs (17)**: `beta.dika.wooyavip.com`, `beta.games.shijianline.cn`, `dika-eee6a-default-rtdb.firebaseio.com`, `dika.game.wooyavip.com`, `dika.im.wooyavip.com`, `dika.res.wooyavip.com`, `game-res.dikalive.com`, `game.dikalive.com`, `hule.games.dikalive.com`, `im.dikalive.com`, `pic.vchat-onlie.com`, `profile.csdnimg.cn`, `res.dikachat.com`, `res.dikalive.com`, `www.dikalive.com`, `www.slf4j.org`, `www.turingfraud.net:30013`
- **ترويسات الأمان والتوقيع (`Headers / Auth / Sign`)**: `Signature (DikaLiveApplication)`, `signature (DikaLiveApplication)`, `sign (MsgViewHolderThankLetter)`, `sign (TurntableCreateDialog)`, `ticket (GiftPagerSelector)`, `ticket (C١٦٢٧)`, `ticket (VideoCallImpl)`, `token (VerificationLoginAuthActivity)`, `signature (ModifyUserInfoActivity)`, `token (AbstractC١٦٩٨)`, `sign (JSInterface)`, `ticket (JSInterface)`, `encrypt (CocosResManager$unzipCocosZipFile$1)`, `signature (HeapAnalysisService)`, `signature (HeapReport)`, `Signature (LicenseResponseHelper)`, `signature (LicenseResponseHelper)`, `sign (LicenseResponseHelper)`, `sign (LayoutMsgViewHolderThankLetterBinding)`, `ticket (UriProvider)`, `token (UriProvider)`, `Ticket (AuthCoreImpl)`, `ticket (AuthCoreImpl)`, `token (FirebaseAuthManager)`, `timestamp (IMChatRoomMember)`

---

## 2. كامل مسارات الـ APIs مقسمة حسب النظام (266)
### General / Other (104)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `POST/HTTP` | `https://res.dikalive.com/front/agreement/policy.html` | `BaseUrl` |
| `HTTP` | `https://res.dikalive.com/front/slyder/index.html` | `BaseUrl` |
| `HTTP` | `https://res.dikalive.com/front/luckFruit/index.html` | `BaseUrl` |
| `HTTP` | `https://res.dikalive.com/front/luckWheel/index.html` | `BaseUrl` |
| `HTTP` | `https://res.dikalive.com/front/roulette/index.html` | `BaseUrl` |
| `HTTP` | `https://res.dikalive.com/front/luckChair/index.html` | `BaseUrl` |
| `HTTP` | `https://res.dikalive.com/front/invite/index.html` | `BaseUrl` |
| `HTTP` | `https://res.dikalive.com/front/invite/rule.html?lang=` | `BaseUrl` |
| `HTTP` | `https://res.dikalive.com/front/real_name/index.html` | `BaseUrl` |
| `HTTP` | `path/web` | `BaseApplication` |
| `GET` | `UriProvider.getNewUserWelfare()` | `MsgViewHolderNewUserWelfare -> MsgViewHolderNewUserWelfare` |
| `GET/HTTP` | `UriProvider.getInit()` | `C١٤٦١` |
| `GET/HTTP` | `UriProvider.getCountryList()` | `C١٤٦١` |
| `GET/HTTP` | `UriProvider.getHomeRoomTagList()` | `C١٤٦١` |
| `GET/HTTP` | `UriProvider.getPoundCfg()` | `PlantBeanPresenter` |
| `GET/HTTP` | `UriProvider.getPlantBeanRuleList()` | `PlantBeanRuleListPresenter` |
| `GET/HTTP` | `UriProvider.getHomeTopInfo()` | `HomePresenter` |
| `GET/HTTP` | `UriProvider.getNewUserRewards()` | `MainPresenter` |
| `GET/HTTP` | `UriProvider.getResourceAll()` | `MainPresenter` |
| `POST/HTTP` | `UriProvider.deleteVisitedRecord()` | `MainMessagePresenter` |
| `GET/HTTP` | `UriProvider.getMyVisitorList()` | `MainMessagePresenter` |
| `GET/HTTP` | `UriProvider.getVisitedList()` | `MainMessagePresenter` |
| `GET/HTTP` | `UriProvider.getCustomInfo()` | `CustomRoomBackgroundActivity` |
| `GET/HTTP` | `UriProvider.getClosedInfo()` | `RoomFinishedActivity` |
| `GET/HTTP` | `UriProvider.getLiveRoomFinish()` | `VideoRoomMasterFinishedActivity` |
| `GET/HTTP` | `UriProvider.queryBlockedLive()` | `VideoRoomMasterFinishedActivity` |
| `GET/HTTP` | `UriProvider.getRoomModeCpInfo()` | `AudioRoomDetailFragment` |
| `GET/HTTP` | `UriProvider.getPairingTime()` | `AudioRoomDetailFragment` |
| `GET/HTTP` | `UriProvider.getFreeBarrages()` | `InputMsgView` |
| `GET/HTTP` | `UriProvider.getSearchList()` | `C١٥٧٩` |
| `GET/HTTP` | `UriProvider.getEnterRoomFailReport()` | `C١٦٢٧` |
| `GET/HTTP` | `UriProvider.getRoomMovieList()` | `C١٦٢٩` |
| `GET/HTTP` | `UriProvider.getBirthdayProgress()` | `AudioRoomDetailPresenter` |
| `GET/HTTP` | `UriProvider.getRoomBackList()` | `CustomRoomBackgroundPresenter` |
| `GET/HTTP` | `UriProvider.getRoomMoviePlayerInfo()` | `BaseRoomDetailPresenter` |
| `GET/HTTP` | `UriProvider.getGoogleTranslate()` | `BaseRoomDetailPresenter` |
| `GET/HTTP` | `UriProvider.getBaishunGameCode()` | `BaseRoomDetailPresenter` |
| `GET/HTTP` | `UriProvider.getRoomIllegal()` | `BaseRoomDetailPresenter` |
| `GET/HTTP` | `UriProvider.getUserRoomRole()` | `BaseRoomDetailPresenter` |
| `GET/HTTP` | `UriProvider.checkImages()` | `BaseRoomDetailPresenter` |
| `GET/HTTP` | `UriProvider.getBarrageSend()` | `BaseRoomDetailPresenter` |
| `GET` | `UriProvider.biuniqueMatch()` | `C١٦٣٩ -> C١٦٣٩` |
| `GET` | `UriProvider.biuniqueRoomCallDetailSubmit()` | `VideoCallImpl -> VideoCallImpl` |
| `GET` | `UriProvider.biuniqueRoomCallEnd()` | `VideoCallImpl -> VideoCallImpl` |
| `GET` | `UriProvider.biuniqueRoomCallStart()` | `VideoCallImpl -> VideoCallImpl (DTO: CallStartInfo)` |
| `GET` | `UriProvider.biuniqueCancelMatch()` | `VideoCallImpl -> VideoCallImpl` |
| `GET` | `UriProvider.biuniqueRoomRefuseCall()` | `VideoCallImpl -> VideoCallImpl` |
| `GET` | `UriProvider.callMatchRecommend()` | `VideoCallImpl -> VideoCallImpl (DTO: CallMatchRecommendInfo)` |
| `GET` | `UriProvider.biuniqueRoomCallAccept()` | `VideoCallImpl -> VideoCallImpl (DTO: CallMatchInfo)` |
| `GET` | `UriProvider.biuniqueMatchPoolDetail()` | `VideoCallImpl -> VideoCallImpl (DTO: CallMatchPoolDetailInfo)` |
| `GET` | `UriProvider.biuniqueRoomNotifyInCall()` | `VideoCallImpl -> VideoCallImpl` |
| `GET` | `UriProvider.biuniqueRoomCallSuccess()` | `VideoCallImpl -> VideoCallImpl (DTO: CallMatchInfo)` |
| `GET/HTTP` | `UriProvider.getGameSeasonInfo()` | `GamePresenter` |
| `GET/HTTP` | `UriProvider.getPkRecommendList()` | `PkViewPresenter` |
| `GET/HTTP` | `UriProvider.getInviteFollowList()` | `PkViewPresenter` |

### 11) Rankings, Events & H5 Pages (35)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `GET/HTTP` | `https://res.dikalive.com/build/index.html#/rankRewardNew` | `BaseUrl.getRankListRuleUrl()` |
| `GET/HTTP` | `https://res.dikalive.com/front/luckdrawRank/index.html` | `BaseUrl` |
| `GET/HTTP` | `https://res.dikalive.com/front/luckdrawRank/ruleIndex.html` | `BaseUrl` |
| `HTTP` | `https://res.dikalive.com/front/taskCenter/index.html` | `BaseUrl` |
| `H5/GET` | `BaseUrl.getMissionCenterUrl()` | `ViewOnClickListenerC١٤٤٨` |
| `H5/GET` | `BaseUrl.getInvitationContentUrl()` | `ViewOnClickListenerC١٤٤٨` |
| `H5/GET` | `BaseUrl.getRelationshipRuleUrl()` | `ViewOnClickListenerC١٤٤٨` |
| `GET/HTTP` | `UriProvider.getLotteryActivityPage()` | `MsgViewHolderLottery` |
| `H5/GET` | `UriProvider.getConfigUrl()` | `C١٤٦١` |
| `GET/HTTP` | `UriProvider.getPopUpBanner()` | `MainPresenter` |
| `GET/HTTP` | `UriProvider.getSignInMissions()` | `MainPresenter` |
| `HTTP` | `UriProvider.postSignInMission()` | `MainPresenter` |
| `GET/HTTP` | `UriProvider.getRankList()` | `RankListPresenter` |
| `GET/HTTP` | `UriProvider.getRankAreaList()` | `RankListPresenter` |
| `GET/HTTP` | `UriProvider.getRankingList()` | `RankingListPresenter` |
| `H5/GET` | `BaseUrl.getGameSeasonUrl()` | `C١٤٦٥` |
| `H5/GET` | `BaseUrl.getUserAgreementUrl()` | `LivePreviewFragment` |
| `H5/GET` | `BaseUrl.getRoomHourlyRankRuleUrl()` | `C١٤٨٨` |
| `H5/GET` | `BaseUrl.getGameLuckFruitUrl()` | `RoomGameDetailFragment` |
| `H5/GET` | `BaseUrl.getDikaStarTaskUrl()` | `StarTaskFloatView` |
| `H5/GET` | `BaseUrl.getGameTurntableRuleUrl()` | `TurntableCreateDialog` |
| `H5/GET` | `BaseUrl.getGameTurntableRankUrl()` | `TurntableCreateDialog` |
| `GET/HTTP` | `UriProvider.getRoomMissionReward()` | `BaseRoomDetailPresenter` |
| `GET/HTTP` | `UriProvider.getRoomMissionRank()` | `BaseRoomDetailPresenter` |
| `GET/HTTP` | `UriProvider.getRoomMission()` | `BaseRoomDetailPresenter` |
| `GET/HTTP` | `UriProvider.getRankingXCList()` | `MinePresenter` |
| `H5/GET` | `BaseUrl.getPointsCenterUrl()` | `MineFragment` |
| `H5/GET` | `BaseUrl.getSuperSystemUrl()` | `MineFragment` |
| `GET/HTTP` | `UriProvider.getActivityBanner()` | `FindInfomationModel` |
| `GET/HTTP` | `UriProvider.getActivityBannerMerge()` | `FindInfomationModel` |
| `H5/GET` | `BaseUrl.getHallFameUrl()` | `C٠٧٦٧` |
| `H5/GET` | `BaseUrl.getRoomModelRuleUrl()` | `C٢٥٢٣` |
| `H5/GET` | `BaseUrl.getRealNameUrl()` | `C٣٥٧٩` |
| `H5/GET` | `BaseUrl.getChildSafetyPolicyUrl()` | `C٤٠٥٦` |
| `H5/GET` | `BaseUrl.getPrivateAgreementUrl()` | `C٤٠٨٣` |

### 1) Auth, Account & Security (25)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `GET/HTTP` | `https://res.dikalive.com/front/AnchorAuthentication/gonghui.html` | `BaseUrl.getAnchorAuthenticationJoinAgencyUrl()` |
| `GET/HTTP` | `https://res.dikalive.com/front/AnchorAuthentication/gonghuiSecondary.html?secondary=true` | `BaseUrl.getJoinAgencyUrl()` |
| `HTTP` | `https://res.dikalive.com/front/AnchorAuthentication/index.html` | `BaseUrl` |
| `POST/HTTP` | `UriProvider.modifyPwdByFirebaseAuth()` | `LoginPresenter` |
| `POST/HTTP` | `UriProvider.modifyPwdByNetEaseAuth()` | `LoginPresenter` |
| `H5/GET` | `BaseUrl.getAnchorAuthenticationUrl()` | `LivePreviewFragment` |
| `GET/HTTP` | `UriProvider.getlockMicroPhone()` | `BaseRoomDetailPresenter` |
| `POST/HTTP` | `UriProvider.binderPhoneByFirebaseAuth()` | `MinePresenter` |
| `GET/HTTP` | `UriProvider.checkPwdV2()` | `MinePresenter` |
| `HTTP` | `UriProvider.userSetPwdByNetEaseAuth()` | `MinePresenter` |
| `POST/HTTP` | `UriProvider.binderPhoneByNetEaseAuth()` | `MinePresenter` |
| `GET/HTTP` | `UriProvider.getFocusMsgSwitch()` | `MinePresenter` |
| `GET/HTTP` | `UriProvider.checkPwd()` | `MinePresenter` |
| `HTTP` | `UriProvider.userSetPwdByFirebaseAuth()` | `MinePresenter` |
| `POST` | `UriProvider.getAccLogoutUrl()` | `AuthCoreImpl -> AuthCoreImpl` |
| `GET` | `UriProvider.getConfigureAfterLoginUrl()` | `AuthCoreImpl -> AuthCoreImpl (DTO: UserClientConfigure)` |
| `POST` | `UriProvider.getLoginResourceUrl()` | `AuthCoreImpl -> AuthCoreImpl` |
| `POST` | `UriProvider.getAccPhoneLoginByFirebaseAuth()` | `AuthCoreImpl -> AuthCoreImpl` |
| `POST` | `UriProvider.getAccPhoneLoginByDebugTestAuth()` | `AuthCoreImpl -> AuthCoreImpl` |
| `POST` | `UriProvider.getAccPhoneLoginUrl()` | `AuthCoreImpl -> AuthCoreImpl` |
| `GET` | `UriProvider.getAuthTicket()` | `AuthCoreImpl -> AuthCoreImpl` |
| `POST` | `UriProvider.thirdLogin()` | `AuthCoreImpl -> AuthCoreImpl` |
| `GET` | `UriProvider.getQiNiuRequestToken()` | `FileStorageCoreImpl -> FileStorageCoreImpl (DTO: String)` |
| `GET` | `UriProvider.roomAgoraToken()` | `AgoraRtcEngine -> AgoraRtcEngine` |
| `POST` | `UriProvider.userSmsStateUpload()` | `C٢٧٠٦ -> C٢٧٠٦` |

### 8) User Profile, Badges, Levels & Social (24)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `HTTP` | `https://res.dikalive.com/front/medalRule/index.html` | `BaseUrl` |
| `GET/HTTP` | `UriProvider.getRoomAttentionById()` | `HomePresenter` |
| `GET/HTTP` | `UriProvider.getUserBlacklist()` | `MainMessagePresenter` |
| `GET/HTTP` | `UriProvider.removeUserBlacklist()` | `MainMessagePresenter` |
| `GET/HTTP` | `UriProvider.getCheckBlacklist()` | `PrivateChatListPresenter` |
| `GET/HTTP` | `UriProvider.getAllFans()` | `DressUpPresenter` |
| `GET` | `UriProvider.getUserExperInfo()` | `GiftPagerSelector -> GiftPagerSelector (DTO: UserExperInfo)` |
| `H5/GET` | `BaseUrl.getUserUpgradeRewardUrl()` | `GiftPagerSelector` |
| `H5/GET` | `BaseUrl.getMyLevelUrl()` | `GiftPagerSelector` |
| `GET/HTTP` | `UriProvider.getRoomLevelContributionRank()` | `BaseRoomDetailPresenter` |
| `GET/HTTP` | `UriProvider.getRoomLevelRewardRecord()` | `BaseRoomDetailPresenter` |
| `GET/HTTP` | `UriProvider.getRoomLevelInfo()` | `BaseRoomDetailPresenter` |
| `GET/HTTP` | `UriProvider.getRoomLevelTaskList()` | `BaseRoomDetailPresenter` |
| `GET/HTTP` | `UriProvider.getRoomLevelGoldRewardInfo()` | `BaseRoomDetailPresenter` |
| `GET/HTTP` | `UriProvider.getMedalList()` | `C١٦٥١` |
| `GET/HTTP` | `UriProvider.getHaveMedalList()` | `MinePresenter` |
| `GET/HTTP` | `UriProvider.getMedalDetail()` | `MinePresenter` |
| `POST` | `UriProvider.addRoomBlackList()` | `IMNetEaseManager -> IMNetEaseManager` |
| `POST` | `UriProvider.addUserBlackList()` | `IMNetEaseManager -> IMNetEaseManager` |
| `POST` | `UriProvider.checkAttention()` | `RoomAttentionCoreImpl -> RoomAttentionCoreImpl` |
| `POST` | `UriProvider.deleteAttention()` | `RoomAttentionCoreImpl -> RoomAttentionCoreImpl` |
| `POST` | `UriProvider.roomAttention()` | `RoomAttentionCoreImpl -> RoomAttentionCoreImpl` |
| `GET/HTTP` | `UriProvider.fetchRoomBlackList()` | `RoomBaseModel` |
| `H5/GET` | `BaseUrl.getRoomLevelRuleUrl()` | `C٣٤٧٧` |

### 9) Wallet, Recharge & Agency (15)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `H5/GET` | `BaseUrl.getFirstChargeUrl()` | `GiftPagerSelector` |
| `GET/HTTP` | `UriProvider.getInviteAgencyList()` | `PkViewPresenter` |
| `GET/HTTP` | `UriProvider.getWalletInfos()` | `MinePresenter` |
| `GET/HTTP` | `UriProvider.getRechargeShareInfo()` | `UserInvitationActivity` |
| `GET/HTTP` | `UriProvider.checkOrderV5()` | `AbstractC١٦٩٨` |
| `GET/HTTP` | `UriProvider.checkOrder()` | `AbstractC١٦٩٨` |
| `H5/GET` | `BaseUrl.getAgentWalletUrl()` | `MineFragment` |
| `H5/GET` | `BaseUrl.getWithdrawalOrderUrl()` | `MineFragment` |
| `H5/GET` | `BaseUrl.getAgentRechargeUrl()` | `MineFragment` |
| `H5/GET` | `BaseUrl.getAgencyCenterUrl()` | `MineFragment` |
| `H5/GET` | `BaseUrl.getAgencyListUrl()` | `MineFragment` |
| `GET/HTTP` | `UriProvider.checkWeeklyChargePop()` | `ChargePresenter` |
| `GET/HTTP` | `UriProvider.getChargeList()` | `ChargePresenter` |
| `GET/HTTP` | `UriProvider.getChargeBanner()` | `ChargePresenter` |
| `GET` | `UriProvider.getFirstChargeInfo()` | `PayCoreImpl -> PayCoreImpl (DTO: FirstChargeActiveInfo)` |

### 5) Bombs, LuckyBoxes & Games (12)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `GET/HTTP` | `UriProvider.getPoundEggFreeTimes()` | `PlantBeanPresenter` |
| `GET/HTTP` | `UriProvider.getPoundEggRank()` | `PlantRankListPresenter` |
| `GET/HTTP` | `UriProvider.getPoundEggRewords()` | `PlantRewardListPresenter` |
| `GET/HTTP` | `UriProvider.getPoundEggRewordRecord()` | `PlantRewardListPresenter` |
| `GET/HTTP` | `UriProvider.getLuckyDrawBroadcast()` | `LuckyDrawPresenter` |
| `GET/HTTP` | `UriProvider.getLuckyDrawInfo()` | `LuckyDrawPresenter` |
| `GET/HTTP` | `UriProvider.getLuckyDrawRecord()` | `LuckyDrawPresenter` |
| `GET/HTTP` | `UriProvider.getRoomLuckyDetailList()` | `RedPackagePresenter` |
| `H5/GET` | `BaseUrl.getLuckyPoundHalfRuleUrl()` | `LuckyPoundView` |
| `GET` | `UriProvider.getLuckyGiftReturnGold()` | `GiftPagerSelector -> GiftPagerSelector (DTO: Double)` |
| `POST/HTTP` | `UriProvider.createRoomLuckyBag()` | `BaseRoomDetailPresenter` |
| `POST` | `UriProvider.getShareRedPacket()` | `ShareCoreImpl -> ShareCoreImpl` |

### 6) Gifts, Backpack & SVGA (12)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `POST/HTTP` | `UriProvider.sendGiftV3()` | `SendGiftPresenter` |
| `GET` | `UriProvider.getGiftInHallOfFame()` | `GiftPagerSelector -> GiftPagerSelector (DTO: InHallOfFameInfo)` |
| `GET` | `UriProvider.getBirthdayUnlockGift()` | `GiftPagerSelector -> GiftPagerSelector (DTO: RoomModelBirthdayGiftLockInfo)` |
| `POST/HTTP` | `UriProvider.sendWholeGiftV4()` | `C١٦٢٧` |
| `POST/HTTP` | `UriProvider.sendGiftV4()` | `C١٦٢٧` |
| `GET/HTTP` | `UriProvider.getRedBagDialogType()` | `BaseRoomDetailPresenter` |
| `GET/HTTP` | `UriProvider.getGiftCarListAll()` | `MinePresenter` |
| `HTTP` | `UriProvider.postGiftWallHide()` | `MinePresenter` |
| `GET` | `UriProvider.getPackageGiftList()` | `GiftCoreImpl -> GiftCoreImpl` |
| `GET/HTTP` | `UriProvider.getGiftList()` | `GiftCoreImpl` |
| `GET/HTTP` | `UriProvider.getGiftBroadCastList()` | `FindInfomationModel` |
| `GET/HTTP` | `UriProvider.getGiftBroadCastPersonalRecord()` | `FindInfomationModel` |

### 10) Family, Club & Moments (Dynamic) (12)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `GET/HTTP` | `UriProvider.getCountryVideoRoom()` | `HomePresenter` |
| `GET/HTTP` | `UriProvider.getHomeVideoRoom()` | `HomePresenter` |
| `GET/HTTP` | `UriProvider.getTagVideoRoom()` | `HomePresenter` |
| `GET/HTTP` | `UriProvider.getVideoRoomContinents()` | `HomePresenter` |
| `H5/GET` | `BaseUrl.getVideoWaterMarkIconUrl()` | `VideoWaterMarkTxtBgAdapter` |
| `H5/GET` | `BaseUrl.getVideoWaterMarkBgUrl()` | `VideoWaterMarkView` |
| `H5/GET` | `BaseUrl.getGuildRankUrl()` | `C١٦٠١` |
| `GET/HTTP` | `UriProvider.getVideoLiveMissionRule()` | `BaseRoomDetailPresenter` |
| `GET/HTTP` | `UriProvider.getVideoLiveMissionTask()` | `BaseRoomDetailPresenter` |
| `GET/HTTP` | `UriProvider.getVideoLiveMissionReward()` | `BaseRoomDetailPresenter` |
| `GET` | `UriProvider.biuniqueRoomUserVideoCallPrice()` | `VideoCallImpl -> VideoCallImpl (DTO: CallPriceInfo)` |
| `GET/HTTP` | `UriProvider.getVideoChannel()` | `VideoRoomDetailPresenter` |

### 2) Voice/Audio Room, Mic & PK (10)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `GET/HTTP` | `UriProvider.getAudioRoomContributeList()` | `RankingListPresenter` |
| `H5/GET` | `BaseUrl.getAudioPkRuleUrl()` | `AudioRoomDetailFragment` |
| `H5/GET` | `BaseUrl.getGameSeatUrl()` | `RoomGameDetailFragment` |
| `GET/HTTP` | `UriProvider.getAudioPKHomeData()` | `AudioPkCreatePkDialogFragment` |
| `GET/HTTP` | `UriProvider.getAudioPKRankData()` | `AudioPkRankDialog` |
| `GET/HTTP` | `UriProvider.getMultiConnectMicroApplyList()` | `C١٦٢٧` |
| `HTTP` | `UriProvider.postHangOutConnectMic()` | `C١٦٢٧` |
| `GET/HTTP` | `UriProvider.getMicApplyList()` | `C١٦٢٧` |
| `GET/HTTP` | `UriProvider.getAudioPkFriendsList()` | `AudioPkPresenter` |
| `GET/HTTP` | `UriProvider.getLianMicroStatus()` | `VideoRoomDetailPresenter` |

### 4) VIP & Noble System (9)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `GET/HTTP` | `UriProvider.getSvipUpgradePopup()` | `MainPresenter` |
| `GET/HTTP` | `UriProvider.getFollowListWithVip()` | `MainMessagePresenter` |
| `GET/HTTP` | `UriProvider.getFansListWithVip()` | `MainMessagePresenter` |
| `GET/HTTP` | `UriProvider.getFriendListWithVip()` | `MainMessagePresenter` |
| `H5/GET` | `BaseUrl.getVipPrivilegeUrl()` | `VideoRoomOnlineDialog` |
| `H5/GET` | `BaseUrl.getSVipPrivilegeUrl()` | `MineFragment` |
| `HTTP` | `UriProvider.fetchRoomMembersWithVip()` | `RoomBaseModel` |
| `GET` | `UriProvider.getVipGrade()` | `VipCoreImpl -> VipCoreImpl (DTO: VipGradeInfo)` |
| `POST` | `UriProvider.vipPurse()` | `VipCoreImpl -> VipCoreImpl` |

### 3) Live Rooms & Moderation (4)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `HTTP` | `https://res.dikalive.com/front/anchor_record/index.html` | `BaseUrl` |
| `H5/GET` | `BaseUrl.getAnchorStarTaskUrl()` | `AbstractC١٥٠٤` |
| `GET/HTTP` | `UriProvider.getLaborCenterAnchorInfo()` | `MinePresenter` |
| `H5/GET` | `BaseUrl.getAnchorRecordUrl()` | `MineFragment` |

### Real-Time Socket / IM (2)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `WS` | `wss://im.dikalive.com/` | `C٠٧٥٨` |
| `WS` | `wss://dika.im.wooyavip.com/` | `UriProvider` |

### 7) Store (Frames, Entrances & Themes) (2)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `GET/HTTP` | `UriProvider.getHeadwearListAll()` | `MinePresenter` |
| `GET/HTTP` | `UriProvider.getWearMedals()` | `MinePresenter` |

---

## 3. أحداث الزمن الحقيقي والغرف (WebSocket / IM Attachments & Switch Dispatchers)
| الكلاس / الحدث | الدور في الخلفية | الحقول / المعرفات |
| --- | --- | --- |
| `MsgAttachment` | IM / Socket Payload | - |
| `RoomQueueMsgAttachment` | Mic Seat Queue & Lock/Mute | is_manager: boolean, micPosition: int, roomQueueInfo: RoomQueueInfo, uid: String |
| `AgencyInviteAttachment` | IM / Socket Payload | laborUnionAvatar: String, laborUnionId: long, laborUnionName: String, presidentUid: long |
| `AudioPKInviteAttachment` | Room PK Battle Sync | avatar: String, countdown: long, guildName: String, inviteUid: String, roomId: int |
| `AudioPKPanelInfoAttachment` | Room PK Battle Sync | countdown: long, end: long, giftUrl: String, guildRank: int, inviteMode: boolean |
| `AudioPairResultAttachment` | IM / Socket Payload | roomPairResultInfo: RoomPairResultInfo |
| `AudioPairStartAttachment` | IM / Socket Payload | roomPairInfo: RoomPairInfo |
| `AudioPkNormalAttachment` | Room PK Battle Sync | roomId: int |
| `AudioPkPickInfoAttachment` | Room PK Battle Sync | avatar: String, nick: String, roomId: int |
| `AudioPkRejectedAttachment` | Room PK Battle Sync | inviteUid: long, invitedUserNick: String, reason: int, roomId: int |
| `BurstGiftAttachment` | Gift / Barrage Broadcast | avatar: String, giftId: int, giftName: String, giftNum: int, giftType: int |
| `CustomAttachment` | IM / Socket Payload | CUSTOM_MSG_FIRST_TYPE_BIUNIQUE_FIRST: int, CUSTOM_MSG_FIRST_TYPE_BIUNIQUE_SECOND: int, CUSTOM_MSG_FIRST_TYPE_COUPLE_NOTIFY: int, CUSTOM_MSG_FIRST_TYPE_COUPLE_NOTIFY_ADD: int, CUSTOM_MSG_FIRST_TYPE_COUPLE_NOTIFY_REMOVE: int |
| `CustomFullServiceAttachment` | IM / Socket Payload | uid: String, url: String |
| `FaceAttachment` | IM / Socket Payload | faceReceiveInfos: List<FaceReceiveInfo>, uid: long |
| `GameFullBannerAttachment` | IM / Socket Payload | avatar: String, bgVggUrl: String, count: int, erbanNo: Long, gameConfigId: int |
| `GiftAttachment` | Gift / Barrage Broadcast | giftReceiveInfo: GiftReceiveInfo |
| `IMCustomAttachment` | IM / Socket Payload | CUSTOM_HTML_FIRST: int, CUSTOM_HTML_SECOND_PUB_OFF: int, CUSTOM_HTML_SECOND_PUB_ON: int, CUSTOM_MSG_COUPLE_UP_MICRO_FIRST: int, CUSTOM_MSG_COUPLE_UP_MICRO_SECOND: int |
| `ImageAttachment` | IM / Socket Payload | image: String, uid: long |
| `LetterAttachment` | IM / Socket Payload | awards: List<LetterRewardInfo>, content: String, letterType: int, name: String, preface: String |
| `LotteryBoxAttachment` | IM / Socket Payload | count: int, giftName: String, goldPrice: int, isFull: boolean, nick: String |
| `LuckyGiftAttachment` | Gift / Barrage Broadcast | MIN_PROPORTION: int, avatar: String, comboId: long, gear: Integer, giftAnim: GiftAnim |
| `MicInListAttachment` | Mic Seat Queue & Lock/Mute | params: String |
| `NewUserWelfareAttachment` | IM / Socket Payload | giftCarName: String, isGet: boolean, message: String |
| `NoticeAttachment` | IM / Socket Payload | desc: String, picUrl: String, skipType: int, title: String, webUrl: String |
| `OpenRoomNotiAttachment` | Room Join / Exit / Settings | avatar: String, nick: String, roomType: int, uid: long |
| `RedPacketAttachment` | Bomb / RedPacket / LuckyBox | redPacketInfo: RedPacketInfoV2 |
| `RoomCoupleUpMicroAttachment` | Mic Seat Queue & Lock/Mute | ownerNick: String, ownerUid: String, targetNick: String, targetNicks: List<String>, targetUid: String |
| `RoomHtmlTextAttachment` | Room Join / Exit / Settings | html: String |
| `RoomMatchAttachment` | Room Join / Exit / Settings | isShowd: boolean, nick: String, uid: long |
| `RoomMessageRetractAttachment` | Room Join / Exit / Settings | messageId: String |
| `RoomMicListStateUpdateAttachment` | Mic Seat Queue & Lock/Mute | data: Json |
| `RoomModeBirthdayAwardAttachment` | Room Join / Exit / Settings | roomModelBirthdayAwardInfo: RoomModelBirthdayAwardInfo |
| `RoomModeDateUpdateCpAttachment` | Room Join / Exit / Settings | cpInfo: RoomCpInfo |
| `RoomMovieAttachment` | Room Join / Exit / Settings | roomMovieInfo: RoomMovieInfo |
| `RoomRelationshipAttachment` | Room Join / Exit / Settings | recUserAvatar: String, recUserId: long, recUserNickName: String, relationshipType: int, sendUserAvatar: String |
| `RoomRuleAttachment` | Room Join / Exit / Settings | rule: String |
| `RoomTipAttachment` | Room Join / Exit / Settings | nick: String, targetNick: String, targetUid: long, uid: long |
| `RoomTurntableAttachment` | Room Join / Exit / Settings | turntableDetails: TurntableDetails |
| `ShareFansAttachment` | IM / Socket Payload | avatar: String, nick: String, roomId: long, roomTitle: String, roomUid: long |
| `TipMsgGoAttentionAttachment` | IM / Socket Payload | isAttention: boolean, stayTime: int, uid: long |
| `CallStateAttachment` | IM / Socket Payload | message: String, type: int |
| `LotteryAttachment` | IM / Socket Payload | - |
| `NimGiftAttachment` | Gift / Barrage Broadcast | charmLevel: int, experLevel: int, giftRecieveInfo: GiftReceiveInfo, uid: String |
| `RoomToastAttachment` | Room Join / Exit / Settings | content: String |
| `SysMsgNewFansAttachment` | IM / Socket Payload | avatar: String, nick: String, uid: long |
| `ReUsedWebSocketManager` | IM / Socket Payload | IM_STATE_LOGGING: int, IM_STATE_LOGIN_NOT: int, IM_STATE_LOGIN_SUCCESS: int, TAG: String, INSTANCE: ReUsedWebSocketManager |
| `WebSocketManager` | IM / Socket Payload | lock: Object, socketActionHandler: Handler, INSTANCE: WebSocketManager, TAG: String |

### جداول أكواد الرسائل (`switch` Cases المستعادة من `dexlib2` / الكود)
| الموزّع (`Dispatcher`) | أرقام الحالات (`case`) | المعالجات أو مفاتيح JSON |
| --- | --- | --- |
| `ङछॿश.shouldDumpInternalState()` | `-645125871, 100470631, 472614934, 1159329357, 1455016274` | - |
| `ञड़ख़ॡ.onClick()` | `0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23` | VisitorsListFragment.ऌफ़ओर, UserInfoMedalListFragment.ऌफ़ओर, रझॵऋ.onReloadData, UserInfoGiftListFragment.ऌफ़ओर, UserInfoDressUpListFragment.एवहक, षग़य़ख.getDialogManager, षग़य़ख.showDialogFragment, GiftWallStateEditActivity.ऐॡऋध |
| `ओथऱछ.onFail()` | `0, 1` | षग़य़ख.onSuccess, षग़य़ख.ओथऱछ |
| `ओथऱछ.onSuccess()` | `0, 1` | षग़य़ख.onSuccess, ञड़ख़ॡ.षग़य़ख, षग़य़ख.ओथऱछ |
| `षग़य़ख.onReceive()` | `0, 1, 2, 3, -1886648615, -54942926, 948344062, 1019184907` | CommonWebViewActivity.ऑओञऴ, ॺलऎऑ.इॡॵग |
| `DressUpPresenter.getDressUpData()` | `0, 1, 2, 3, 4, 5, 6, 7, 8` | DressUpPresenter.getDressUpModel |
| `DressUpPresenter.giveGift()` | `0, 1, 2, 3, 4, 5, 6, 7, 8` | DressUpPresenter.getDressUpModel |
| `ओथऱछ.invoke()` | `0, 1, 2, 3, 4` | - |
| `षग़य़ख.onFinish()` | `0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13` | ओथऱछ.dismiss, GiftPagerSelector.ढऒॶख़, GiftPagerSelector.ङछॿश, ळउॷठ.dismiss, AudioPkInvitedUserDialog.ॡरख़ण, SplashActivity.खतमज़, SplashActivity.ॽपझम, RoomGameFuncDialog.ओॠग़ऊ |
| `षग़य़ख.onTick()` | `0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13` | AudioPkInvitedUserDialog.ॡरख़ण, RoomLevelDialog.ॡरख़ण, VideoLiveTaskDialog.ॡरख़ण, SplashActivity.खतमज़, RoomGameFuncDialog.ओॠग़ऊ |
| `ईॽॺड.ञचसव()` | `2, 3, 4, 5, 6, 7` | IVideoCall.joinMatchPool |
| `ईॽॺड.फवॵअ()` | `1, 34, 41, 53, 68, 72, 96, 102, 120, 126, 130, 132, 137, 158, 9, 10, 11, 12, 100022, 100023, 100024, 100025, 100026, 100027` | RoomEvent.getEvent, RoomEvent.getAccount, AvRoomDataManager.get, AvRoomDataManager.isOwner, ईॽॺड.toast, AvRoomDataManager.isOnMic, AvRoomDataManager.getMicPosition, RoomEvent.getRoomInfo |
| `AudioRoomDetailFragment.कछऔऎ()` | `1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17` | RoomFunctionBean.getFunctionType, IMNetEaseManager.get, IMNetEaseManager.exitRoom, ईॽॺड.finish, AudioRoomDetailFragment.ऌफ़ओर, AvRoomDataManager.get, AvRoomDataManager.getCurrentRoomInfo, RoomInfo.getRoomId |
| `AudioRoomDetailFragment.फवॵअ()` | `9, 10, 11, 12, 138, 139, 140, 141, 142, 143, 144, 145, 146, 1, 2, 3, 4, 5, 6, 7, 8` | RoomEvent.getEvent, AvRoomDataManager.get, AvRoomDataManager.getCurrentRoomMovieInfo, RoomMovieInfo.getId, RoomEvent.getMovieSeekProcess, RoomMovieInfo.getDuration, BaseRoomDetailPresenter.ऐसधर, RoomEvent.getMovieTotalProcess |
| `इॡॵग.onClick()` | `0, 1` | BaseRoomDetailPresenter.ऊॽऄर |
| `ओथऱछ.run()` | `0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10` | TestDomainActivity.ऐॡऋध, GiftTickLevelView.ऍरछय, GiftTickLevelView.ङछॿश, CommonWebViewActivity.कळढ़ध, ऍरछय.invoke, AudioMicroView.setRoomApplyUpMic |
| `ञड़ख़ॡ.onClick()` | `0, 1, 2, 3, 4, 5, 6, 7, 8` | AudioRoomDetailFragment.ॸघऊभ, AvRoomDataManager.get, AvRoomDataManager.setMinimize, ईॽॺड.finish, AudioPkHelper.hasInitiatePk, ईॽॺड.toast, IMNetEaseManager.get, IMNetEaseManager.exitRoom |
| `रझॵऋ.onClick()` | `0, 1, 2` | RoomMicInfo.isMicMute, BaseRoomDetailPresenter.णढ़ॾऒ |
| `ॺलऎऑ.onClick()` | `0, 1, 2` | IMChatRoomMember.getLongAccount |
| `ॺलऎऑ.फवॵअ()` | `64, 65, 66` | RoomEvent.getEvent, RoomEvent.getRenderBundle, AvRoomDataManager.get, AvRoomDataManager.getMicPosition, AvRoomDataManager.isOwner, AvRoomDataManager.isRoomOwner, AvRoomDataManager.isBiuniqueVideoRoom, CheckFaceAble.Companion.getInstance |
| `RoomGameDetailFragment.धडणआ()` | `1, 2, 3, 4, 5, 6` | ॺलऎऑ.धडणआ, ClearScreenPointView.अधबह, ईॽॺड.checkActivityValid, RoomInfo.getGameType, RoomInfo.getRoomId, LoadTransitionView.अधबह, RoomInfo.getGameRoomBgPics, GameRoomMicroView.setupGameRoomMicroView |
| `VideoRoomMasterBiuniqueDetailFragment.कछऔऎ()` | `1, 2, 3, 4, 5, 6, 7` | RoomFunctionBean.getFunctionType, AvRoomDataManager.get, AvRoomDataManager.isRoomOwner, AvRoomDataManager.isRoomAdmin, AvRoomDataManager.getCurrentRoomInfo, RoomInfo.isClosedPublicChatSwitch, AvRoomDataManager.getBlockPublicChatInfo, MusicPlayerView.अधबह |
| `VideoRoomMasterDetailFragment.कछऔऎ()` | `1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13` | RoomFunctionBean.getFunctionType, AvRoomDataManager.get, AvRoomDataManager.hasMemberInPk, ईॽॺड.getDialogManager, VideoMasterBottomView.घसथॼ, AvRoomDataManager.isRoomOwner, AvRoomDataManager.isRoomAdmin, रझॵऋ.ञड़ख़ॡ |
| `VideoRoomMasterDetailFragment.फवॵअ()` | `54, 55, 56, 57, 104, 105, 106, 107` | RoomEvent.getEvent, VideoRoomMasterDetailFragment.ज़ऐघग, VideoRoomMasterDetailFragment.ईसऱढ, VideoRoomMasterDetailFragment.ऴड़ऋल, VideoWaterMarkView.भधगप, AvRoomDataManager.get, AvRoomDataManager.getDelayHandler, RoomEvent.getRoomMicroApplyInfo |
| `VideoRoomMasterMultiDetailFragment.कछऔऎ()` | `1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12` | RoomFunctionBean.getFunctionType, VideoRoomMasterMultiDetailFragment.ऌफ़ओर, RoomFunctionBean.getImgRes, AvRoomDataManager.get, AvRoomDataManager.getCurrentRoomInfo, RoomInfo.isClosedPublicChatSwitch, AvRoomDataManager.getBlockPublicChatInfo, MusicPlayerView.अधबह |
| `VideoRoomMasterMultiDetailFragment.फवॵअ()` | `55, 56, 57` | RoomEvent.getEvent, RoomEvent.getRoomMicroApplyInfo, VideoRoomMasterMultiDetailFragment.ॺटॸऎ, ॺलऎऑ.ॼढयड़, RoomEvent.getRoomId, RoomEvent.getClientType, रझॵऋ.ञड़ख़ॡ, RoomInfo.getRoomId |
| `VideoRoomSlaveBiuniqueDetailFragment.कछऔऎ()` | `1, 2, 3, 4, 5, 6` | RoomFunctionBean.getFunctionType, AvRoomDataManager.get, AvRoomDataManager.isRoomAdmin, AvRoomDataManager.getCurrentRoomInfo, RoomInfo.isClosedPublicChatSwitch, AvRoomDataManager.getBlockPublicChatInfo |
| `VideoRoomSlaveDetailFragment.कछऔऎ()` | `1, 2, 3, 4, 5, 6, 7, 8` | RoomFunctionBean.getFunctionType, VideoRoomSlaveDetailFragment.ऌफ़ओर, AvRoomDataManager.get, AvRoomDataManager.isRoomAdmin, रझॵऋ.ञड़ख़ॡ, AvRoomDataManager.isStaredPkState, ईॽॺड.toast, RoomInfo.isOpenFeeRoom |
| `VideoRoomSlaveMultiDetailFragment.कछऔऎ()` | `1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12` | RoomFunctionBean.getFunctionType, VideoRoomSlaveMultiDetailFragment.ऌफ़ओर, AvRoomDataManager.get, AvRoomDataManager.isRoomAdmin, VideoRoomSlaveMultiDetailFragment.ज़ऐघग, RoomFunctionBean.getImgRes, AvRoomDataManager.getCurrentRoomInfo, RoomInfo.isClosedPublicChatSwitch |
| `VideoRoomSlaveMultiDetailFragment.फवॵअ()` | `54, 55, 56, 57` | RoomEvent.getEvent, RoomEvent.getRoomMicroApplyInfo, VideoRoomSlaveMultiDetailFragment.ॺटॸऎ, RoomEvent.isLianMicroAgree, RoomEvent.getReason_msg, AvRoomDataManager.get, AvRoomDataManager.setApplyMicroInMultiVideoRoom, VideoRoomSlaveMultiDetailFragment.ईसऱढ |

---

## 4. نماذج البيانات وجداول قاعدة البيانات المستنتجة (DTOs & DB Schema — 383)
> كل نموذج هنا يمثل عقد JSON متوقع بين التطبيق والخادم الخلفي وجدولاً مكافئاً في قاعدة البيانات.

### `BlackListInfo` (8) User Profile, Badges, Levels & Social)
- `endRow`: `int`
- `firstPage`: `int`
- `hasNextPage`: `boolean`
- `hasPreviousPage`: `boolean`
- `isFirstPage`: `boolean`
- `isLastPage`: `boolean`
- `lastPage`: `int`
- `list`: `List<ListBean>`
- `navigateFirstPage`: `int`
- `navigateLastPage`: `int`
- `navigatePages`: `int`
- `navigatepageNums`: `List<Integer>`
- `nextPage`: `int`
- `pageNum`: `int`
- `pageSize`: `int`
- `pages`: `int`
- `prePage`: `int`
- `size`: `int`
- `startRow`: `int`
- `total`: `int`
- `avatar`: `String`
- `blackId`: `int`
- `blacklistUid`: `int`
- `createTime`: `long`

### `DressUpInfo` (7) Store (Frames, Entrances & Themes))
- `allowPurse`: `boolean`
- `backgroundPicUrl`: `String`
- `bubbleId`: `int`
- `bubbleName`: `String`
- `carCustomize`: `List<SVGADynamicEntityInfo>`
- `carId`: `int`
- `carName`: `String`
- `color`: `String`
- `createTime`: `long`
- `daysRemaining`: `String`
- `effectiveTime`: `String`
- `entryEffectId`: `int`
- `entryEffectName`: `String`
- `floatScreenId`: `int`
- `floatScreenName`: `String`
- `goldPrice`: `int`
- `hasVapPic`: `boolean`
- `hasVggPic`: `boolean`
- `headwearCustomize`: `List<SVGADynamicEntityInfo>`
- `headwearId`: `int`
- `headwearName`: `String`
- `homeDecorationId`: `int`
- `homeDecorationName`: `String`
- `infoCardId`: `int`

### `GiftBroadcastInfo` (6) Gifts, Backpack & SVGA)
- `gameId`: `int`
- `gear`: `int`
- `giftId`: `int`
- `giftName`: `List<String>`
- `giftNum`: `int`
- `goldNum`: `int`
- `id`: `long`
- `original`: `int`
- `outputGold`: `int`
- `picUrl`: `String`
- `proportion`: `int`
- `receiveCountry`: `String`
- `receiveHeadwearCustomize`: `List<SVGADynamicEntityInfo>`
- `receiveHeadwearUrl`: `String`
- `receiveHeadwearVggUrl`: `String`
- `receivedAvatar`: `String`
- `receivedNick`: `String`
- `receivedNo`: `long`
- `receivedUid`: `long`
- `roomType`: `int`
- `roomUid`: `long`
- `sendAvatar`: `String`
- `sendCountry`: `String`
- `sendHeadwearCustomize`: `List<SVGADynamicEntityInfo>`

### `GiftInfo` (6) Gifts, Backpack & SVGA)
- `celebrityErbanNo`: `long`
- `displayable`: `boolean`
- `gifFile`: `String`
- `gifUrl`: `String`
- `giftCustomName`: `String`
- `giftId`: `int`
- `giftName`: `String`
- `giftNum`: `int`
- `giftType`: `int`
- `giftUrl`: `String`
- `goldPrice`: `int`
- `hasEffect`: `boolean`
- `hasGifPic`: `boolean`
- `hasLatest`: `boolean`
- `hasTimeLimit`: `boolean`
- `hasVapPic`: `boolean`
- `hasVggPic`: `boolean`
- `isAdaptiveGift`: `boolean`
- `isLuckyGift`: `boolean`
- `isNobleGift`: `boolean`
- `isVoice`: `boolean`
- `luckyGiftTips`: `String`
- `picUrl`: `String`
- `relationshipType`: `int`

### `GiftReceiveInfo` (6) Gifts, Backpack & SVGA)
- `avatar`: `String`
- `bigGift`: `int`
- `comboCount`: `long`
- `comboFrequencyCount`: `long`
- `comboId`: `long`
- `giftId`: `int`
- `giftInfo`: `GiftInfo`
- `giftNum`: `int`
- `giftSendTime`: `long`
- `headwearName`: `String`
- `headwearUrl`: `String`
- `headwearVggUrl`: `String`
- `isRelatedToMe`: `boolean`
- `isWholeMic`: `boolean`
- `isWholeRoom`: `boolean`
- `nick`: `String`
- `personCount`: `int`
- `roomId`: `String`
- `roomIdList`: `List<Integer>`
- `roomType`: `int`
- `svipAnonymousEnable`: `boolean`
- `svipLv`: `int`
- `targetAvatar`: `String`
- `targetNick`: `String`

### `RankItemInfo` (11) Rankings, Events & H5 Pages)
- `age`: `int`
- `avatar`: `String`
- `charmLevel`: `int`
- `charmLevelPic`: `String`
- `countryIcon`: `String`
- `distance`: `double`
- `erbanNo`: `long`
- `experLevel`: `int`
- `experLevelPic`: `String`
- `gameDrawable`: `int`
- `gameType`: `int`
- `gender`: `int`
- `hasPrettyErbanNo`: `boolean`
- `headwearCustomize`: `List<SVGADynamicEntityInfo>`
- `headwearUrl`: `String`
- `headwearVggUrl`: `String`
- `hideNo`: `boolean`
- `itemType`: `int`
- `livingRoomType`: `int`
- `medalList`: `List<String>`
- `nick`: `String`
- `noLevel`: `int`
- `recordTime`: `long`
- `roomOpenFlag`: `boolean`

### `RoomEvent` (11) Rankings, Events & H5 Pages)
- `account`: `String`
- `audioMicroVolumeExceptionUid`: `String`
- `barrageMsg`: `String`
- `blockInfo`: `BlockInfo`
- `chatRoomMember`: `IMChatRoomMember`
- `clientType`: `String`
- `code`: `int`
- `feeRoomReceiveSum`: `int`
- `freeMicroState`: `boolean`
- `fullScreenText`: `String`
- `giftId`: `int`
- `homeRoom`: `HomeRoom`
- `isBanSendMsg`: `boolean`
- `isLianMicroAgree`: `boolean`
- `isMovieRestartPlay`: `boolean`
- `isSwitchMicroPos`: `boolean`
- `json`: `String`
- `localMoviePlaybackEnded`: `boolean`
- `luckyBagInfo`: `LuckyBagInfo`
- `luckyPoundBannerInfo`: `LuckyPoundBannerInfo`
- `mChatRoomMessage`: `ChatRoomMessage`
- `messageId`: `String`
- `micPositionList`: `List<RtcVolumeInfo>`
- `micType`: `int`

### `ComboGiftVoInfo` (6) Gifts, Backpack & SVGA)
- `avatar`: `String`
- `comboCount`: `long`
- `comboFrequencyCount`: `long`
- `comboId`: `String`
- `content`: `String`
- `currentNum`: `int`
- `giftAnim`: `GiftAnim`
- `giftId`: `long`
- `giftSendTime`: `long`
- `giftUrl`: `String`
- `headwearUrl`: `String`
- `headwearVggUrl`: `String`
- `ignoreComboCount`: `int`
- `isApiRequest`: `boolean`
- `nick`: `String`
- `relationshipType`: `int`
- `startTime`: `long`
- `svipAnonymousEnable`: `boolean`
- `svipLv`: `int`
- `targetAvatar`: `String`
- `targetNick`: `String`
- `uid`: `long`
- `useGiftPurseGold`: `int`

### `VideoCallInfo` (10) Family, Club & Moments (Dynamic))
- `anchorMsg`: `String`
- `anchorUid`: `long`
- `avatar`: `String`
- `callId`: `long`
- `callPrice`: `long`
- `closeType`: `int`
- `gender`: `int`
- `goldRecordType`: `int`
- `id`: `long`
- `matchUid`: `long`
- `msg`: `String`
- `nick`: `String`
- `point`: `long`
- `price`: `long`
- `refuseType`: `int`
- `remainTime`: `long`
- `second`: `int`
- `settingPrice`: `long`
- `state`: `int`
- `time`: `long`
- `type`: `int`

### `AudioPkInfoDTO` (2) Voice/Audio Room, Mic & PK)
- `avatar`: `String`
- `giftUrl`: `String`
- `goldReward`: `double`
- `guildGroup`: `String`
- `guildId`: `String`
- `guildName`: `String`
- `guildUrl`: `String`
- `initiatorUid`: `long`
- `integral`: `int`
- `joinCount`: `int`
- `nick`: `String`
- `rank`: `int`
- `rankText`: `String`
- `result`: `int`
- `rewardList`: `List<AudioPkTopInfo>`
- `roomId`: `int`
- `top`: `List<AudioPkTopInfo>`
- `userNo`: `String`
- `value`: `double`
- `winRate`: `int`

### `LuckyGiftAttachment` (5) Bombs, LuckyBoxes & Games)
- `avatar`: `String`
- `comboId`: `long`
- `gear`: `Integer`
- `giftAnim`: `GiftAnim`
- `giftName`: `String`
- `giftPicUrl`: `String`
- `headwearCustomize`: `List<SVGADynamicEntityInfo>`
- `headwearUrl`: `String`
- `headwearVggUrl`: `String`
- `nick`: `String`
- `outputGold`: `double`
- `playSoundEffect`: `Boolean`
- `proportion`: `double`
- `roomType`: `int`
- `roomUid`: `long`
- `showBigWin`: `Boolean`
- `showRebateInfo`: `Boolean`
- `svipAnonymousEnable`: `boolean`
- `svipLv`: `int`
- `uid`: `long`

### `RankingItemInfo` (11) Rankings, Events & H5 Pages)
- `avatar`: `String`
- `charmLevel`: `int`
- `charmLevelPic`: `String`
- `ctrbUid`: `long`
- `diamondSum`: `String`
- `experLevel`: `int`
- `experLevelPic`: `String`
- `gender`: `int`
- `goldSum`: `int`
- `headwearCustomize`: `List<SVGADynamicEntityInfo>`
- `headwearVggUrl`: `String`
- `headwear_url`: `String`
- `nick`: `String`
- `rankingAvatarId`: `int`
- `sumGold`: `long`
- `svipAnonymousEnable`: `boolean`
- `svipLv`: `int`
- `videoRoomExperLevel`: `int`
- `videoRoomExperLevelPic`: `String`
- `vipGrade`: `int`

### `LuckyPoundBannerInfo` (5) Bombs, LuckyBoxes & Games)
- `avatar`: `String`
- `giftName`: `String`
- `grade`: `String`
- `nick`: `String`
- `roomId`: `long`
- `roomType`: `int`
- `roomUid`: `long`
- `showEgg`: `boolean`
- `time`: `int`
- `timestamp`: `long`
- `title`: `String`
- `type`: `int`
- `uid`: `long`
- `url`: `String`
- `rocketWater`: `String`
- `rocketTime`: `String`
- `rocketGrade`: `String`
- `blastGrade`: `String`

### `GameFullBannerAttachment` (11) Rankings, Events & H5 Pages)
- `avatar`: `String`
- `bgVggUrl`: `String`
- `count`: `int`
- `erbanNo`: `Long`
- `gameConfigId`: `int`
- `gameType`: `int`
- `giftName`: `String`
- `giftNum`: `int`
- `headwearCustomize`: `List<SVGADynamicEntityInfo>`
- `headwearUrl`: `String`
- `headwearVggUrl`: `String`
- `isFull`: `boolean`
- `nick`: `String`
- `picUrl`: `String`
- `rewardType`: `int`
- `totalGold`: `int`
- `uid`: `long`

### `LuckyBagInfo` (5) Bombs, LuckyBoxes & Games)
- `avatar`: `String`
- `bagNum`: `int`
- `bagStatus`: `int`
- `bagType`: `String`
- `gold`: `int`
- `grabBagNum`: `int`
- `hadGrab`: `boolean`
- `itemType`: `int`
- `luckyBagsId`: `long`
- `nick`: `String`
- `recordTime`: `long`
- `remainSecond`: `int`
- `roomType`: `int`
- `roomUid`: `long`
- `totalGold`: `long`
- `uid`: `long`
- `vipGrade`: `int`

### `RoomRankInfo` (11) Rankings, Events & H5 Pages)
- `avatar`: `String`
- `charmLevel`: `int`
- `charmLevelPic`: `String`
- `ctrbUid`: `long`
- `diamondSum`: `String`
- `experLevel`: `int`
- `experLevelPic`: `String`
- `gender`: `int`
- `headwearCustomize`: `List<SVGADynamicEntityInfo>`
- `headwearUrl`: `String`
- `headwearVggUrl`: `String`
- `nick`: `String`
- `videoRoomExperLevel`: `int`
- `videoRoomExperLevelPic`: `String`
- `vipGrade`: `int`
- `goldSum`: `int`
- `sumGold`: `int`

### `AudioPKPanelInfoAttachment` (2) Voice/Audio Room, Mic & PK)
- `countdown`: `long`
- `end`: `long`
- `giftUrl`: `String`
- `guildRank`: `int`
- `inviteMode`: `boolean`
- `join`: `int`
- `opponentJoin`: `int`
- `opponentWinRate`: `double`
- `pkId`: `int`
- `preTime`: `long`
- `rank`: `int`
- `rewardList`: `List<AudioPkTopInfo>`
- `start`: `long`
- `toUserInfo`: `AudioPkInfoDTO`
- `userInfo`: `AudioPkInfoDTO`
- `winRate`: `double`

### `RoomLevelInfo` (8) User Profile, Badges, Levels & Social)
- `avatar`: `String`
- `currentExp`: `int`
- `erbanNo`: `long`
- `hasPrettyErbanNo`: `boolean`
- `managers`: `List<RoomLevelManagerInfo>`
- `noLevel`: `int`
- `rankVoList`: `List<RoomLevelContributionItemInfo>`
- `roomDesc`: `String`
- `roomLv`: `int`
- `roomLvIcon`: `String`
- `roomNotice`: `String`
- `roomType`: `int`
- `roomUid`: `long`
- `title`: `String`
- `totalExp`: `int`
- `vipGrade`: `int`

### `VideoRoomTagInfo` (10) Family, Club & Moments (Dynamic))
- `children`: `String`
- `createTime`: `long`
- `defPic`: `String`
- `description`: `String`
- `id`: `int`
- `isHot`: `int`
- `istop`: `boolean`
- `name`: `String`
- `optPic`: `String`
- `pict`: `String`
- `seq`: `int`
- `status`: `boolean`
- `subRoomTags`: `List<VideoRoomTagInfo>`
- `tmpint`: `int`
- `tmpstr`: `String`
- `type`: `int`

### `AsyncTaskScanMusicFile` (11) Rankings, Events & H5 Pages)
- `AUDIO_SUFFIX_MP3`: `String`
- `audioUri`: `Uri`
- `countDowns`: `Set<CountDownLatch>`
- `donwloadPaths`: `List<String>`
- `lastScannedSongs`: `List<LocalMusicInfo>`
- `localSongs`: `List<LocalMusicInfo>`
- `mCallback`: `ScanMediaCallback`
- `minAudioDuration`: `int`
- `minPercentInterval`: `float`
- `percent`: `float`
- `previousNotifyPercent`: `float`
- `projections`: `String[]`
- `message`: `String`
- `total`: `int`
- `countDownLatch`: `CountDownLatch`

### `CommonParamUtil` (General / Other (JSONObject Recovered))
- `os`: `JsonKey`
- `osVersion`: `JsonKey`
- `app`: `JsonKey`
- `ispType`: `JsonKey`
- `netType`: `JsonKey`
- `model`: `JsonKey`
- `appVersion`: `JsonKey`
- `appCode`: `JsonKey`
- `language`: `JsonKey`
- `deviceId`: `JsonKey`
- `isSimulator`: `JsonKey`
- `simulatorName`: `JsonKey`
- `systemLanguage`: `JsonKey`
- `channel`: `JsonKey`
- `simCountry`: `JsonKey`

### `MedalInfo` (8) User Profile, Badges, Levels & Social)
- `details`: `String`
- `effectiveTime`: `String`
- `getTime`: `long`
- `grade`: `int`
- `have`: `boolean`
- `id`: `int`
- `isVipPit`: `boolean`
- `medalCustomize`: `List<SVGADynamicEntityInfo>`
- `name`: `String`
- `pit`: `int`
- `state`: `boolean`
- `type`: `int`
- `url`: `String`
- `urlMin`: `String`
- `vggUrl`: `String`

### `Missions` (11) Rankings, Events & H5 Pages)
- `beginnerMissions`: `List<BeginnerMissions>`
- `checkInMissions`: `List<CheckInMissions>`
- `continuousMissions`: `List<ContinuousMissions>`
- `dailyMissions`: `List<DailyMissions>`
- `mcoinNum`: `int`
- `completeDate`: `String`
- `freebiesId`: `int`
- `freebiesType`: `int`
- `mcoinAmount`: `int`
- `missionId`: `int`
- `missionName`: `String`
- `missionStatus`: `int`
- `needDays`: `int`
- `picUrl`: `String`
- `scheme`: `String`

### `AbstractC١٦٩٨` (8) User Profile, Badges, Levels & Social (JSONObject Recovered))
- `af_uid`: `JsonKey`
- `af_date`: `JsonKey`
- `af_event`: `JsonKey`
- `af_is_first`: `JsonKey`
- `af_is_debug`: `JsonKey`
- `purchaseState`: `JsonKey`
- `obfuscatedAccountId`: `JsonKey`
- `obfuscatedProfileId`: `JsonKey`
- `type`: `JsonKey`
- `signtureData`: `JsonKey`
- `signture`: `JsonKey`
- `orderId`: `JsonKey`

### `AttentionInfo` (8) User Profile, Badges, Levels & Social)
- `avatar`: `String`
- `fansNum`: `long`
- `gender`: `int`
- `inRoom`: `boolean`
- `nick`: `String`
- `operatorStatus`: `int`
- `title`: `String`
- `type`: `int`
- `uid`: `long`
- `uidList`: `List<Long>`
- `userInRoom`: `RoomInfo`
- `valid`: `boolean`

### `AttentionNormalInfo` (8) User Profile, Badges, Levels & Social)
- `avatar`: `String`
- `erbanNo`: `long`
- `gender`: `int`
- `isFollow`: `boolean`
- `nick`: `String`
- `roomType`: `int`
- `roomUid`: `long`
- `svipAnonymousEnable`: `boolean`
- `svipLv`: `int`
- `uid`: `long`
- `vggUrl`: `String`
- `vipGrade`: `int`

### `BurstGiftAttachment` (6) Gifts, Backpack & SVGA)
- `avatar`: `String`
- `giftId`: `int`
- `giftName`: `String`
- `giftNum`: `int`
- `giftType`: `int`
- `nick`: `String`
- `picUrl`: `String`
- `sendAvatar`: `String`
- `sendNick`: `String`
- `sendUid`: `long`
- `uid`: `long`
- `vggUrl`: `String`

### `FriendInfo` (8) User Profile, Badges, Levels & Social)
- `avatar`: `String`
- `fansNum`: `long`
- `gender`: `int`
- `inRoom`: `boolean`
- `nick`: `String`
- `operatorStatus`: `int`
- `title`: `String`
- `type`: `int`
- `uid`: `long`
- `uidList`: `List<Long>`
- `userInRoom`: `RoomInfo`
- `valid`: `boolean`

### `FriendNormalInfo` (8) User Profile, Badges, Levels & Social)
- `avatar`: `String`
- `erbanNo`: `long`
- `gender`: `int`
- `isFollow`: `boolean`
- `nick`: `String`
- `roomType`: `int`
- `roomUid`: `long`
- `svipAnonymousEnable`: `boolean`
- `svipLv`: `int`
- `uid`: `long`
- `vggUrl`: `String`
- `vipGrade`: `int`

### `RoomLevelManagerInfo` (8) User Profile, Badges, Levels & Social)
- `account`: `long`
- `age`: `int`
- `avatar`: `String`
- `charm_level_pic`: `String`
- `countryFlag`: `String`
- `gender`: `int`
- `headwear_customize`: `List<SVGADynamicEntityInfo>`
- `headwear_url`: `String`
- `headwear_vgg_url`: `String`
- `nick`: `String`
- `video_room_exper_level_pic`: `String`
- `vip`: `VipDetailInfo`

### `CoupleInfo` (8) User Profile, Badges, Levels & Social)
- `gender1`: `int`
- `gender2`: `int`
- `head1`: `String`
- `head2`: `String`
- `isTop`: `boolean`
- `nick1`: `String`
- `nick2`: `String`
- `rank`: `int`
- `sweet`: `String`
- `uid1`: `long`
- `uid2`: `long`

### `GameNotifyBannerBean` (11) Rankings, Events & H5 Pages)
- `avatar`: `String`
- `bgVggUrl`: `String`
- `gameConfigId`: `int`
- `giftName`: `String`
- `giftNum`: `int`
- `headwearCustomize`: `List<SVGADynamicEntityInfo>`
- `headwearUrl`: `String`
- `headwearVggUrl`: `String`
- `nick`: `String`
- `rewardType`: `int`
- `totalGold`: `int`

### `LuckyPoundConfigure` (5) Bombs, LuckyBoxes & Games)
- `grade1`: `int`
- `grade10`: `int`
- `grade2`: `int`
- `grade3`: `int`
- `grade4`: `int`
- `grade5`: `int`
- `grade6`: `int`
- `grade7`: `int`
- `grade8`: `int`
- `grade9`: `int`
- `show`: `int`

### `RoomLevelGearRewardRecordItemVO` (8) User Profile, Badges, Levels & Social)
- `avatar`: `String`
- `contributePercentage`: `String`
- `contributeRatio`: `double`
- `erbanNo`: `long`
- `itemType`: `int`
- `name`: `String`
- `nick`: `String`
- `rewardAmount`: `double`
- `rewardAmountUnit`: `String`
- `rewardType`: `int`
- `uid`: `long`

### `ActionDialogInfo` (1) Auth, Account & Security)
- `actAlertVersion`: `String`
- `actId`: `int`
- `actName`: `String`
- `alertWin`: `boolean`
- `alertWinLoc`: `String`
- `alertWinPic`: `String`
- `skipType`: `int`
- `skipUrl`: `String`
- `isContainsWebCDN`: `boolean`
- `withoutDomainUrl`: `String`

### `MedalWallInfo` (8) User Profile, Badges, Levels & Social)
- `details`: `String`
- `grade`: `int`
- `have`: `boolean`
- `id`: `int`
- `medalCustomize`: `List<SVGADynamicEntityInfo>`
- `name`: `String`
- `time`: `long`
- `type`: `int`
- `url`: `String`
- `vggUrl`: `String`

### `ChargeItemInfo` (9) Wallet, Recharge & Agency)
- `channel`: `int`
- `chargeProdId`: `String`
- `giftGoldNum`: `int`
- `isSelected`: `boolean`
- `money`: `double`
- `prodDesc`: `String`
- `prodName`: `String`
- `prodNameNew`: `String`
- `specialDesc`: `String`

### `EggGiftInfo` (5) Bombs, LuckyBoxes & Games)
- `createTime`: `long`
- `giftId`: `int`
- `giftName`: `String`
- `giftNum`: `int`
- `giftType`: `int`
- `goldCost`: `int`
- `goldPrice`: `int`
- `picUrl`: `String`
- `vggUrl`: `String`

### `MicroApplyInfo` (2) Voice/Audio Room, Mic & PK)
- `avatar`: `String`
- `experLevel`: `int`
- `gender`: `int`
- `hasOperator`: `boolean`
- `nick`: `String`
- `score`: `int`
- `type`: `int`
- `uid`: `long`
- `vipGrade`: `int`

### `RoomLevelContributionRankItemInfo` (8) User Profile, Badges, Levels & Social)
- `avatar`: `String`
- `diffTotalNum`: `double`
- `diffTotalNumUnit`: `String`
- `erbanNo`: `long`
- `nick`: `String`
- `seqNo`: `int`
- `totalNum`: `double`
- `totalNumUnit`: `String`
- `uid`: `long`

### `UserExperInfo` (8) User Profile, Badges, Levels & Social)
- `avatar`: `String`
- `exp`: `long`
- `leftGoldNum`: `long`
- `levelName`: `String`
- `levelPercent`: `double`
- `levelPic`: `String`
- `levelSeq`: `int`
- `maxLevel`: `boolean`
- `uid`: `long`

### `VipDetailInfo` (4) VIP & Noble System)
- `hasAntiKick`: `boolean`
- `hasAntiMute`: `boolean`
- `hasEntranceEffect`: `boolean`
- `hasVipGift`: `boolean`
- `hasVipSeat`: `boolean`
- `vggUrl`: `String`
- `vipGrade`: `int`
- `vipName`: `String`
- `vipPic`: `String`

### `AudioPKInviteAttachment` (2) Voice/Audio Room, Mic & PK)
- `avatar`: `String`
- `countdown`: `long`
- `guildName`: `String`
- `inviteUid`: `String`
- `roomId`: `int`
- `uid`: `long`
- `userNick`: `String`
- `userNo`: `String`

### `AudioPkRankInfo` (2) Voice/Audio Room, Mic & PK)
- `countdown`: `long`
- `inMatching`: `Boolean`
- `inPk`: `Boolean`
- `now`: `long`
- `rankList`: `List<AudioPkRankItemBean>`
- `self`: `AudioPkRankItemBean`
- `title`: `String`
- `lastTitle`: `String`

### `BanAnchorInfo` (3) Live Rooms & Moderation)
- `blockId`: `int`
- `date`: `long`
- `details`: `String`
- `endDate`: `long`
- `errmsg`: `String`
- `reason`: `String`
- `reasonCode`: `int`
- `type`: `String`

### `BannerInfo` (11) Rankings, Events & H5 Pages)
- `active`: `boolean`
- `bannerCustomize`: `List<SVGADynamicEntityInfo>`
- `bannerId`: `int`
- `bannerName`: `String`
- `bannerPic`: `String`
- `skipType`: `int`
- `skipUri`: `String`
- `vggUrl`: `String`

### `FirstChargeInfo` (9) Wallet, Recharge & Agency)
- `awards`: `List<FirstChargeRewardInfo>`
- `chargeProdId`: `String`
- `completed`: `boolean`
- `desc`: `String`
- `gear`: `int`
- `price`: `String`
- `received`: `boolean`
- `showUp`: `boolean`

### `LuckyBagRecordInfo` (5) Bombs, LuckyBoxes & Games)
- `avatar`: `String`
- `bagNum`: `int`
- `grabBagNum`: `int`
- `nick`: `String`
- `records`: `List<LuckyBagInfo>`
- `totalGold`: `int`
- `uid`: `long`
- `vipGrade`: `int`

### `LuckyDrawGetRewardItemInfo` (5) Bombs, LuckyBoxes & Games)
- `broadcast`: `boolean`
- `count`: `int`
- `giftId`: `long`
- `goldValue`: `int`
- `icon`: `String`
- `name`: `String`
- `prizeId`: `int`
- `rewardType`: `int`

### `LuckyDrawRecordInfo` (5) Bombs, LuckyBoxes & Games)
- `count`: `int`
- `giftId`: `long`
- `goldValue`: `int`
- `icon`: `String`
- `name`: `String`
- `prizeId`: `int`
- `rewardType`: `int`
- `time`: `long`

### `RoomLuckyTips` (5) Bombs, LuckyBoxes & Games)
- `avatar`: `String`
- `golds`: `long`
- `html`: `String`
- `msg`: `String`
- `nick`: `String`
- `notShowUids`: `List<Long>`
- `roomId`: `long`
- `roomUserNick`: `String`

### `UserExperienceUpdateInfo` (8) User Profile, Badges, Levels & Social)
- `charmLevelPic`: `String`
- `charmLevelSeq`: `int`
- `experienceLevelPic`: `String`
- `experienceLevelSeq`: `int`
- `msg`: `String`
- `uid`: `int`
- `videoRoomLevelPic`: `String`
- `videoRoomLevelSeq`: `int`

### `WalletInfo` (9) Wallet, Recharge & Agency)
- `amount`: `int`
- `depositNum`: `int`
- `diamondNum`: `double`
- `goldNum`: `double`
- `isFirstCharge`: `boolean`
- `isFirstChargeMonthly`: `boolean`
- `redbeanNum`: `double`
- `uid`: `long`

### `WeekFirstChargeInfo` (9) Wallet, Recharge & Agency)
- `amount`: `double`
- `channel`: `int`
- `chargeGold`: `long`
- `chargeProdId`: `String`
- `money`: `double`
- `prodDesc`: `String`
- `rewards`: `List<WeekFirstChargeRewardInfo>`
- `totalGold`: `long`

### `AnchorMissionInfo` (3) Live Rooms & Moderation)
- `hasNextMission`: `boolean`
- `missionId`: `int`
- `nextDiamondNum`: `long`
- `nextLiveTime`: `long`
- `nextMissionId`: `int`
- `roomAvatarIcon`: `String`
- `starIcon`: `String`

### `AudioPkHomeInfo` (2) Voice/Audio Room, Mic & PK)
- `inMatching`: `Boolean`
- `inPk`: `Boolean`
- `integral`: `int`
- `joinCount`: `int`
- `rank`: `int`
- `rankText`: `String`
- `winRate`: `int`

### `C١٢٣٠` (General / Other (JSONObject Recovered))
- `project`: `JsonKey`
- `namespace`: `JsonKey`
- `lastKnownVersionNumber`: `JsonKey`
- `last_template_version`: `JsonKey`
- `appId`: `JsonKey`
- `sdkVersion`: `JsonKey`
- `appInstanceId`: `JsonKey`

### `FansInfo` (8) User Profile, Badges, Levels & Social)
- `avatar`: `String`
- `erbanNo`: `long`
- `isMyFriend`: `boolean`
- `isSelect`: `boolean`
- `nick`: `String`
- `uid`: `long`
- `valid`: `boolean`

### `FirstChargeRewardInfo` (9) Wallet, Recharge & Agency)
- `count`: `int`
- `giftId`: `int`
- `name`: `String`
- `picUrl`: `String`
- `type`: `String`
- `vapUrl`: `String`
- `vggUrl`: `String`

### `GiftWallInfo` (6) Gifts, Backpack & SVGA)
- `giftId`: `int`
- `giftName`: `String`
- `hide`: `int`
- `itemType`: `int`
- `picUrl`: `String`
- `receiveCount`: `int`
- `uid`: `long`

### `MedalDetailInfo` (8) User Profile, Badges, Levels & Social)
- `detail`: `String`
- `grade`: `int`
- `medalCustomize`: `List<SVGADynamicEntityInfo>`
- `name`: `String`
- `time`: `long`
- `url`: `String`
- `vggUrl`: `String`

### `RoomLevelGearRewardRecordVO` (8) User Profile, Badges, Levels & Social)
- `contributorPrizePool`: `double`
- `date`: `String`
- `gear`: `int`
- `levelIcon`: `String`
- `recordList`: `List<RoomLevelGearRewardRecordItemVO>`
- `roomOwnerGoldReward`: `double`
- `totalGoldPrizePool`: `double`

### `SVipDetailInfo` (4) VIP & Noble System)
- `haveSvipAnonymousPrivilege`: `boolean`
- `haveSvipEmojiPrivilege`: `boolean`
- `haveSvipEntryRoomPrivilege`: `boolean`
- `haveSvipGiftPrivilege`: `boolean`
- `svipAnonymousEnable`: `boolean`
- `svipExpireTime`: `Long`
- `svipLv`: `int`

### `AudioPkRankItemBean` (2) Voice/Audio Room, Mic & PK)
- `avatar`: `String`
- `erbanNo`: `long`
- `index`: `int`
- `integral`: `String`
- `nick`: `String`
- `uid`: `long`

### `GiftWallNewInfo` (6) Gifts, Backpack & SVGA)
- `giftId`: `int`
- `giftName`: `String`
- `hide`: `int`
- `picUrl`: `String`
- `receiveCount`: `int`
- `uid`: `long`

---

## 5. خريطة صفحات H5 وجسر JavaScript (`WebView` + `@JavascriptInterface`)
> **لماذا لا توجد ملفات XML لصفحات VIP/المستويات/الفعاليات؟** لأن التطبيق يعرضها كصفحات ويب H5 عبر `WebView` تتخاطب مع التطبيق عبر دوال `@JavascriptInterface` أدناه. لإعادة بنائها 100%: حوّل كل رابط H5 إلى شاشة Native تستقبل نفس الـ DTOs أو أنشئ صفحة HTML محلية في `assets/h5/` تنادي نفس دوال الجسر.

- **شاشات WebView المكتشفة (21)**: `AudioRoomDetailFragment`, `LivePreviewFragment`, `RoomGameDetailFragment`, `PersonalChatFragment`, `VideoRoomOnlineDialog`, `AudioPkCreatePkDialogFragment`, `MainActivity`, `RankListActivity`, `UserInfoActivity`, `MineFragment`, `AttentionListActivity`, `FansListActivity`, `FriendsListActivity`, `VisitorsListFragment`, `CommonWebViewActivity`, `JSInterface`, `CocosWebViewGameDialog$Companion$startGame$1`, `CocosWebViewGameDialog$Companion$startGame$2`, `CocosWebViewGameDialog$initWebView$1`, `ActivityCommonWebViewBinding`
- **ملفات HTML المحلية داخل `assets/` (0)**: _None (تُحمَّل صفحات H5 عن بُعد من خادم التطبيق)_
- **روابط ومسارات H5 المكتشفة (68)**:
- `about:blank`
- `https://res.dikalive.com/build/index.html#/rankRewardNew`
- `https://res.dikalive.com/front/AnchorAuthentication/gonghui.html`
- `https://res.dikalive.com/front/AnchorAuthentication/gonghuiSecondary.html?secondary=true`
- `https://res.dikalive.com/front/AnchorAuthentication/index.html`
- `https://res.dikalive.com/front/anchor_record/index.html`
- `https://res.dikalive.com/front/medalRule/index.html`
- `https://res.dikalive.com/front/agreement/policy.html`
- `https://res.dikalive.com/front/slyder/index.html`
- `https://res.dikalive.com/front/luckFruit/index.html`
- `https://res.dikalive.com/front/luckWheel/index.html`
- `https://res.dikalive.com/front/roulette/index.html`
- `https://res.dikalive.com/front/luckChair/index.html`
- `https://res.dikalive.com/front/luckdrawRank/index.html`
- `https://res.dikalive.com/front/luckdrawRank/ruleIndex.html`
- `https://res.dikalive.com/front/invite/index.html`
- `https://res.dikalive.com/front/invite/rule.html?lang=`
- `https://res.dikalive.com/front/taskCenter/index.html`
- `https://res.dikalive.com/front/real_name/index.html`
- `http://www.slf4j.org/codes.html#loggerNameMismatch`
- `http://www.slf4j.org/codes.html#StaticLoggerBinder`
- `http://www.slf4j.org/codes.html#version_mismatch`
- `http://www.slf4j.org/codes.html#multiple_bindings`
- `http://www.slf4j.org/codes.html#unsuccessfulInit`
- `http://www.slf4j.org/codes.html#replay`
- `http://www.slf4j.org/codes.html#substituteLogger`
- `BaseUrl.getMissionCenterUrl()`
- `BaseUrl.getInvitationContentUrl()`
- `BaseUrl.getRelationshipRuleUrl()`
- `UriProvider.getConfigUrl()`
- `BaseUrl.getVideoWaterMarkIconUrl()`
- `BaseUrl.getGameSeasonUrl()`
- `BaseUrl.getAudioPkRuleUrl()`
- `BaseUrl.getAnchorAuthenticationUrl()`
- `BaseUrl.getUserAgreementUrl()`
- `BaseUrl.getAnchorStarTaskUrl()`
- `BaseUrl.getRoomHourlyRankRuleUrl()`
- `BaseUrl.getGameLuckFruitUrl()`
- `BaseUrl.getGameSeatUrl()`
- `BaseUrl.getLuckyPoundHalfRuleUrl()`
- `BaseUrl.getDikaStarTaskUrl()`
- `BaseUrl.getVideoWaterMarkBgUrl()`
- `BaseUrl.getGuildRankUrl()`
- `BaseUrl.getVipPrivilegeUrl()`
- `BaseUrl.getGameTurntableRuleUrl()`

### دوال جسر JavaScript (`@JavascriptInterface`)
| اسم الجسر في JS (`window.<name>`) | كلاس Android | الدالة المتاحة لصفحة H5 |
| --- | --- | --- |
| `androidJsObj` | `LudoGameView` | `(inspect @JavascriptInterface / WebView bridge class)` |
| `androidJsObj` | `C١٦٠٧` | `(inspect @JavascriptInterface / WebView bridge class)` |
| `C١٧١٠` | `C١٧١٠` | `String canClose()` |
| `C١٧١٠` | `C١٧١٠` | `void closeLoadingView()` |
| `C١٧١٠` | `C١٧١٠` | `void closeWin()` |
| `C١٧١٠` | `C١٧١٠` | `String getAppName()` |
| `C١٧١٠` | `C١٧١٠` | `String getAppVersion()` |
| `C١٧١٠` | `C١٧١٠` | `String getArea()` |
| `C١٧١٠` | `C١٧١٠` | `String getDeviceId()` |
| `C١٧١٠` | `C١٧١٠` | `String getDeviceIsSimulator()` |
| `C١٧١٠` | `C١٧١٠` | `String getGameConfig()` |
| `C١٧١٠` | `C١٧١٠` | `String getLanguage()` |
| `C١٧١٠` | `C١٧١٠` | `long getPlayRoomId()` |
| `C١٧١٠` | `C١٧١٠` | `String getPosition()` |
| `C١٧١٠` | `C١٧١٠` | `long getRoomId()` |
| `C١٧١٠` | `C١٧١٠` | `long getRoomType()` |
| `C١٧١٠` | `C١٧١٠` | `String getTicket()` |
| `C١٧١٠` | `C١٧١٠` | `String getUid()` |
| `C١٧١٠` | `C١٧١٠` | `String getUserPhoneNumber()` |
| `C١٧١٠` | `C١٧١٠` | `boolean isRoomOwner()` |
| `C١٧١٠` | `C١٧١٠` | `void openChargePage()` |
| `C١٧١٠` | `C١٧١٠` | `void openDressUpMallPage()` |
| `C١٧١٠` | `C١٧١٠` | `void openPersonPage(String str)` |
| `C١٧١٠` | `C١٧١٠` | `void openRoom(String str)` |
| `C١٧١٠` | `C١٧١٠` | `void showFullScreenWebView(String str)` |
| `C١٧١٠` | `C١٧١٠` | `void showGiftDialog()` |
| `C١٧١٠` | `C١٧١٠` | `void showLoadingView()` |
| `C١٧١٣` | `C١٧١٣` | `void destroy(String str)` |
| `C١٧١٣` | `C١٧١٣` | `void gameLoaded(String str)` |
| `C١٧١٣` | `C١٧١٣` | `void gameRecharge(String str)` |
| `C١٧١٣` | `C١٧١٣` | `void getConfig(String str)` |
| `C١٧١٣` | `C١٧١٣` | `String getGameConfig()` |
| `C١٧١٣` | `C١٧١٣` | `String getLanguage()` |
| `C١٧١٣` | `C١٧١٣` | `long getRoomId()` |
| `C١٧١٣` | `C١٧١٣` | `String getUid()` |
| `C١٧١٥` | `C١٧١٥` | `String canClose()` |
| `C١٧١٥` | `C١٧١٥` | `Unit closeLudoGamePage()` |
| `C١٧١٥` | `C١٧١٥` | `Unit closeWin()` |
| `C١٧١٥` | `C١٧١٥` | `String getAppName()` |
| `C١٧١٥` | `C١٧١٥` | `String getGameConfig()` |
| `C١٧١٥` | `C١٧١٥` | `long getPlayRoomId()` |
| `C١٧١٥` | `C١٧١٥` | `long getRoomId()` |
| `C١٧١٥` | `C١٧١٥` | `long getRoomType()` |
| `C١٧١٥` | `C١٧١٥` | `String getTicket()` |
| `C١٧١٥` | `C١٧١٥` | `String getUid()` |
| `C١٧١٥` | `C١٧١٥` | `boolean isRoomOwner()` |
| `C١٧١٥` | `C١٧١٥` | `Unit openPaymentPage()` |
| `JSInterface` | `JSInterface` | `String buildRequest(String str)` |
| `JSInterface` | `JSInterface` | `void closeWin()` |
| `JSInterface` | `JSInterface` | `void controlReturn(int i)` |
| `JSInterface` | `JSInterface` | `String encryptSignKey(String str)` |
| `JSInterface` | `JSInterface` | `String extractResponse(String str)` |
| `JSInterface` | `JSInterface` | `String getAppVersion()` |
| `JSInterface` | `JSInterface` | `String getArea()` |
| `JSInterface` | `JSInterface` | `String getCommonParams()` |
| `JSInterface` | `JSInterface` | `int getCurrentTimezoneOffsetHours()` |
| `JSInterface` | `JSInterface` | `String getDeviceId()` |
| `JSInterface` | `JSInterface` | `String getDeviceIsSimulator()` |
| `JSInterface` | `JSInterface` | `String getLanguage()` |
| `JSInterface` | `JSInterface` | `String getPosition()` |


