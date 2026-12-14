# المخطط التفصيلي الكامل للغرفة الصوتية (Audio / Voice Room 1:1 Blueprint) — com.dika.mobile

> يحتوي هذا الملف على كل **شاشات وحوارات الغرفة الصوتية**، **طوبولوجيا مقاعد المايك**، **جميع الإعدادات والمؤثرات الصوتية**، **كل الأيقونات والـ Drawables موزعة حسب مكانها في الواجهة**، مع **ملفات XML الكاملة بعد فك الرموز**.

- **إجمالي شاشات ومكونات الغرفة الصوتية**: 73 | **ملفات XML الخاصة بالغرفة**: 39
- **إجمالي الأيقونات والرسوميات المستخدمة في الغرفة**: 75 | **عناصر الإعدادات والتحكم بالصوت**: 15

---

## 1. شاشات، تبويبات، وحوارات الغرفة الصوتية (Screen-by-Screen & Role Map)
| الكلاس | المنطقة داخل الغرفة الصوتية | الدور / الصلاحية | ملف الـ XML المرتبط | عناصر النقر / IDs |
| --- | --- | --- | --- | --- |
| `AgoraRtcEngine` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | Dual Role (Host/Admin vs On-Mic vs Listener) | `-` | - |
| `AudioPkCreatePkDialogFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | All Room Participants | `res/layout/g5.xml` | - |
| `AudioPkInviteFriendsListDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/di.xml` | - |
| `AudioPkInvitedUserDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/d0.xml` | - |
| `AudioPkMatchWaitingDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/d4.xml` | - |
| `AudioRoomDetailFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | Dual Role (Host/Admin vs On-Mic vs Listener) | `-` | - |
| `AudioRoomDetailPresenter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `AudioRoomPipView` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | Dual Role (Host/Admin vs On-Mic vs Listener) | `-` | - |
| `AudioRoomSlideLayout` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `FragmentAudioRoomDetailBinding` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/g8.xml` | abg |
| `IAudioRoomModeCoreClient` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `IBaseRtcEngine` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `LayoutWidgetAudioRoomMovieControllViewBinding` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/o7.xml` | - |
| `MovieListDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | Dual Role (Host/Admin vs On-Mic vs Listener) | `res/layout/mc.xml` | - |
| `MultiRoomInviteAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/n4.xml` | - |
| `PlayerCoreImpl` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | Room Owner / Admin Gated | `-` | - |
| `RtcDisplayView` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `LayoutDialogMultiMicroApplyBinding` | 2) شبكة المقاعد والمايكات (Boss + Multi-Mic Grid & Item) | Host Accepts/Rejects <-> Listener Requests Mic | `res/layout/m5.xml` | - |
| `MultiMicroApplyAdapter` | 2) شبكة المقاعد والمايكات (Boss + Multi-Mic Grid & Item) | Host Accepts/Rejects <-> Listener Requests Mic | `res/layout/n3.xml` | - |
| `MultiMicroInviteListFragment` | 2) شبكة المقاعد والمايكات (Boss + Multi-Mic Grid & Item) | On-Mic Speaker <-> Listener View | `-` | - |
| `VideoMultiMicroView` | 2) شبكة المقاعد والمايكات (Boss + Multi-Mic Grid & Item) | Dual Role (Host/Admin vs On-Mic vs Listener) | `-` | - |
| `AudioRoomBlackAdapter` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/qr.xml` | - |
| `AudioRoomBlackListActivity` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` | - |
| `AudioRoomOnlineItemBinding` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | All Room Participants | `res/layout/c4.xml` | - |
| `FragmentLayoutRoomRankListBinding` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | All Room Participants | `res/layout/gr.xml` | - |
| `IRoomBlackView` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` | - |
| `IRoomManagerView` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` | - |
| `LayoutDialogVideoRoomOnlineBinding` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | All Room Participants | `res/layout/me.xml` | - |
| `ListItemRoomBlackBinding` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/qr.xml` | - |
| `RoomBlackPresenter` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` | - |
| `RoomManagerListActivity` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` | - |
| `RoomManagerListAdapter` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/qt.xml` | - |
| `RoomManagerPresenter` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` | - |
| `RoomManagers` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` | - |
| `RoomRankHeadView` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | All Room Participants | `-` | - |
| `RoomRankIndicatorBinding` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | All Room Participants | `res/layout/vn.xml` | - |
| `RoomRankInfo` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | All Room Participants | `-` | - |
| `RtcEngineManager` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` | - |
| `VideoRoomOnlineDialog` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | All Room Participants | `res/layout/me.xml` | - |
| `VideoRoomOnlineItemBinding` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | All Room Participants | `res/layout/wu.xml` | - |
| `VideoRoomOnlineUserAdapter` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Room Owner / Admin Gated | `res/layout/qm.xml` | - |
| `ViewRoomRankHeadBinding` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | All Room Participants | `res/layout/x2.xml` | iv_first_headwear, iv_second_headwear, iv_third_headwear |
| `ChatRoomMessage` | 4) الدردشة العامة وبانرات الدخول (Public Chat & Join Banner) | All Room Participants | `-` | - |
| `IMChatRoomMember` | 4) الدردشة العامة وبانرات الدخول (Public Chat & Join Banner) | Room Owner / Admin Gated | `-` | - |
| `ListItemChatroomAudioPkChallengeBinding` | 4) الدردشة العامة وبانرات الدخول (Public Chat & Join Banner) | All Room Participants | `res/layout/q8.xml` | - |
| `ListItemChatroomAudioPkResultBinding` | 4) الدردشة العامة وبانرات الدخول (Public Chat & Join Banner) | All Room Participants | `res/layout/q9.xml` | - |
| `ListItemChatroomImageWithMedalBinding` | 4) الدردشة العامة وبانرات الدخول (Public Chat & Join Banner) | All Room Participants | `res/layout/q_.xml` | - |
| `ListItemChatroomLuckyBigWinBinding` | 4) الدردشة العامة وبانرات الدخول (Public Chat & Join Banner) | All Room Participants | `res/layout/qa.xml` | - |
| `ListItemChatroomMsgBinding` | 4) الدردشة العامة وبانرات الدخول (Public Chat & Join Banner) | All Room Participants | `res/layout/qb.xml` | - |
| `ListItemChatroomMsgWithMedalBinding` | 4) الدردشة العامة وبانرات الدخول (Public Chat & Join Banner) | All Room Participants | `res/layout/qc.xml` | - |
| `MessageView` | 4) الدردشة العامة وبانرات الدخول (Public Chat & Join Banner) | All Room Participants | `-` | - |
| `RoomPersonalChatDialog` | 4) الدردشة العامة وبانرات الدخول (Public Chat & Join Banner) | All Room Participants | `-` | - |
| `ActivityCustomRoomBackgroundBinding` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | All Room Participants | `res/layout/a8.xml` | - |
| `ActivityRoomSettingBinding` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/bh.xml` | - |
| `ActivityRoomSettingsByAudienceBinding` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/bi.xml` | - |
| `CustomRoomBackgroundActivity` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | All Room Participants | `-` | - |
| `CustomRoomBackgroundPresenter` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | All Room Participants | `-` | - |
| `DialogLayoutUploadCustomRoomBackgroundBinding` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | All Room Participants | `res/layout/eo.xml` | - |
| `IRoomSettingView` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` | - |
| `ItemCustomChatRoomBgBinding` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | All Room Participants | `res/layout/i9.xml` | - |
| `ItemNormalChatRoomBgBinding` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | All Room Participants | `res/layout/j3.xml` | abg |
| `LayoutDialogMultiMicroSettingsBinding` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/m6.xml` | - |
| `MultiMicroApplySettingsDialog` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/m6.xml` | - |
| `RoomSettingsActivity` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/bh.xml` | - |
| `RoomSettingsByAudienceActivity` | 6) إعدادات الغرفة والتخصيص (Settings, Name, Notice, Password, BG) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/bi.xml` | - |

---

## 2. طوبولوجيا مقاعد المايك وآلية التفاعل (Mic Grid & Seat States)
- لم يظهر `spanCount` رقمي صريح في XML — راجع `RecyclerView` / `ConstraintLayout` في قوالب XML بالأسفل.
- **حالات المقعد القياسية**: `Empty (+)` (فارغ/انضم للمايك) | `Locked` (مقفل من المالك/المشرف) | `Host / Boss Seat (#0)` (كرسي المضيف بتاج/إطار خاص) | `Occupied + Avatar Frame` (مستخدم على المايك + إطار) | `Speaking Wave/Ripple` (حلقة نبض صوتي) | `Muted` (أيقونة كتم المايك).

---

## 3. إعدادات الغرفة الصوتية وإعدادات الـ Audio SDK
| المعرف / الحقل | المصدر / النوع | النص أو الوظيفة | الملف |
| --- | --- | --- | --- |
| `roomPwd` | Java Room Config | - | `RoomSettingsActivity` |
| `adjustAudioMixingVolume` | RTC Audio SDK | - | `AgoraRtcEngine` |
| `enableAudioVolumeIndication` | RTC Audio SDK | - | `AgoraRtcEngine` |
| `setChannelProfile` | RTC Audio SDK | - | `AgoraRtcEngine` |
| `setAudioProfile` | RTC Audio SDK | - | `AgoraRtcEngine` |
| `startAudioMixing` | RTC Audio SDK | - | `AgoraRtcEngine` |
| `adjustAudioMixingVolume` | RTC Audio SDK | - | `IBaseRtcEngine` |
| `startAudioMixing` | RTC Audio SDK | - | `IBaseRtcEngine` |
| `adjustAudioMixingVolume` | RTC Audio SDK | - | `RtcEngineManager` |
| `startAudioMixing` | RTC Audio SDK | - | `RtcEngineManager` |
| `adjustAudioMixingVolume` | RTC Audio SDK | - | `PlayerCoreImpl` |
| `startAudioMixing` | RTC Audio SDK | - | `PlayerCoreImpl` |
| `roomPwd` | Java Room Config | - | `RoomSettingsModel` |
| `roomNotice` | Java Room Config | - | `RoomSettingsModel` |
| `roomPwd` | Java Room Config | - | `RoomSettingsPresenter` |

- **واجهات API الغرفة الصوتية (1)**: `https://dev.to/pyricau/beware-packagemanager-leaks-223g`
- **نصوص الغرفة الصوتية والإعدادات (`strings.xml`)**: `y`: "Voice search" | `a3`: "Dika voice chat，very delicate voice" | `am`: "Whether to pay %s gold coins to become a room member" | `ao`: "Add to blacklist? He will not be able to enter this room after joining" | `as`: "Are you sure add to room blacklist?He can not enter after adding" | `at`: "Add to the room blacklist" | `ax`: "You have no room to manage" | `ba`: "All In The Room" | `bb`: "All mic" | `bd`: "All Room User" | `bf`: "You have started broadcasting this type of live room." | `bq`: "Password" | `c0`: "Applying" | `c1`: "%s is applying" | `cm`: "Request Mic" | `cn`: "The host is not accepting applications to be on the microphone for the time being" | `cp`: "Mic requests are disabled." | `cq`: "No mic requests yet." | `ct`: "Apply to be on the microphone" | `cx`: "Do you want to exit the current room and enter the live page?" | `d1`: "Return to Default Mic Position" | `d8`: "Room ranking" | `d_`: "Invitable Friend Room：%d" | `da`: "Only show friend rooms available for PK now" | `dj`: "Searching for a matching room" | `dk`: "Get ready and cheer for your room!" | `e_`: "ROOM CHALLENGE" | `ea`: "Fight for the Room" | `eb`: "Invite another room and cheer for your own room" | `fj`: "Ban up mic" | `fk`: "Your microphone access has been banned. For details, please contact the official." | `fl`: "The user you invited has been banned from using the microphone. Please try again later." | `fn`: "You have been banned from speaking on the microphone" | `hn`: "bg_room_game_func" | `j1`: "The initiator has not entered the room" | `j2`: "The recipient has not entered the room." | `j3`: "You have blocked this user" | `j4`: "You have been blocked by this user" | `kc`: "Special effects for small gifts in this room have been blocked" | `kl`: "Please take a mic first"

---

## 4. فهرس أيقونات الغرفة الصوتية موزعة حسب المكان (Icons & Drawables by UI Slot)
| المرجع (`@drawable`/`@mipmap`) | المكان داخل الغرفة | النوع / المواصفات | المسار على القرص | مستخدم في |
| --- | --- | --- | --- | --- |
| `@mipmap/a11` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi/a11.webp | MultiMicroApplyListFragment.java, MultiMicroInviteListFragment.java |
| `@mipmap/a5_` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi/a5_.webp | MultiMicroApplyAdapter.java, RoomRankHeadView.java, MultiRoomInviteAdapter.java |
| `@mipmap/a5a` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi/a5a.webp | MultiMicroApplyAdapter.java, RoomRankHeadView.java, MultiRoomInviteAdapter.java |
| `@mipmap/o5` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxhdpi/o5.png, res/drawable-xxhdpi/o5.png | m6.xml, MultiMicroApplySettingsDialog.java |
| `@mipmap/o6` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxhdpi/o6.png, res/drawable-xxhdpi/o6.png | MultiMicroApplySettingsDialog.java |
| `@mipmap/oa` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxhdpi/oa.png, res/drawable-xxhdpi/oa.png | MultiMicroApplySettingsDialog.java |
| `@mipmap/od` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi/od.webp, res/drawable-xxhdpi/od.png | MultiMicroApplySettingsDialog.java |
| `@mipmap/oe` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML | res/mipmap-xxhdpi/oe.webp, res/drawable/oe.xml | m6.xml, MultiMicroApplySettingsDialog.java |
| `@mipmap/of` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi/of.webp | MultiMicroApplySettingsDialog.java |
| `@mipmap/og` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Drawable XML | res/mipmap-xxhdpi/og.png, res/drawable/og.xml | MultiMicroApplySettingsDialog.java |
| `@mipmap/oh` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML | res/mipmap-xxhdpi/oh.png, res/drawable/oh.xml | m6.xml, MultiMicroApplySettingsDialog.java |
| `@mipmap/oi` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Selector XML | res/mipmap-xxhdpi/oi.png, res/drawable/oi.xml | MultiMicroApplySettingsDialog.java |
| `@mipmap/j4` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | WebP Bitmap | res/mipmap-xxhdpi/j4.webp, res/drawable-xhdpi/j4.png | CustomRoomBackgroundActivity.java |
| `@mipmap/uw` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | WebP Bitmap | res/mipmap-xxhdpi/uw.webp | a8.xml, CustomRoomBackgroundActivity.java |
| `@mipmap/a0n` | 3) الشريط السفلي (Bottom Toolbar / Gift / Music / More) | WebP Bitmap | res/mipmap-xxhdpi/a0n.webp | RoomModelMusicModeDialog.java |
| `@mipmap/a0o` | 3) الشريط السفلي (Bottom Toolbar / Gift / Music / More) | WebP Bitmap | res/mipmap-xxhdpi/a0o.webp | ej.xml, RoomModelMusicModeDialog.java |
| `@mipmap/a0p` | 3) الشريط السفلي (Bottom Toolbar / Gift / Music / More) | WebP Bitmap | res/mipmap-xxhdpi/a0p.webp | RoomModelMusicModeDialog.java |
| `@mipmap/a0q` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/a0q.webp | qn.xml |
| `@mipmap/a10` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/a10.webp | qa.xml |
| `@mipmap/a4a` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/a4a.webp | ei.xml |
| `@mipmap/a55` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | PNG Bitmap | res/mipmap-xxhdpi/a55.png | vn.xml |
| `@mipmap/a59` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | PNG Bitmap | res/mipmap-xxhdpi/a59.png | j3.xml |
| `@mipmap/a5i` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | PNG Bitmap | res/mipmap-xxhdpi/a5i.png | a8.xml, eo.xml |
| `@mipmap/a5j` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | PNG Bitmap | res/mipmap-xxhdpi/a5j.png | a8.xml |
| `@mipmap/a5l` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | PNG Bitmap | res/mipmap-xxhdpi/a5l.png | a8.xml |
| `@mipmap/a5m` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | PNG Bitmap | res/mipmap-xxhdpi/a5m.png | a8.xml |
| `@mipmap/a68` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/a68.webp | x2.xml |
| `@mipmap/a6b` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/a6b.webp | qt.xml, q9.xml, x2.xml |
| `@drawable/d5` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Shape XML · r=@dimen/ff | res/mipmap-xxhdpi/d5.webp, res/drawable/d5.xml | qc.xml |
| `@mipmap/d_` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Shape XML · r=@dimen/ff | res/mipmap-xxhdpi/d_.png, res/drawable/d_.xml | qa.xml |
| `@drawable/dc` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Shape XML | res/mipmap-xxhdpi/dc.webp, res/drawable/dc.xml | ej.xml |
| `@drawable/er` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Drawable XML | res/mipmap-xxhdpi/er.webp, res/drawable/er.xml | qq.xml |
| `@drawable/es` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Drawable XML | res/mipmap-xxhdpi/es.webp, res/drawable/es.xml | g5.xml, d0.xml, d4.xml, di.xml |
| `@drawable/fd` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Drawable XML | res/mipmap-xxhdpi/fd.webp, res/drawable/fd.xml | bh.xml |
| `@drawable/fh` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Drawable XML | res/mipmap-xxhdpi/fh.webp, res/drawable/fh.xml | qq.xml, g5.xml |
| `@mipmap/fq` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Drawable XML | res/mipmap-xxhdpi/fq.webp, res/drawable/fq.xml | x2.xml |
| `@mipmap/fr` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Drawable XML | res/mipmap-xxhdpi/fr.webp, res/drawable/fr.xml | x2.xml |
| `@mipmap/fs` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Drawable XML | res/mipmap-xxhdpi/fs.webp, res/drawable/fs.xml | x2.xml |
| `@mipmap/gv` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | PNG Bitmap | res/mipmap-xxhdpi/gv.png | me.xml |
| `@drawable/gz` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Shape XML · #ffefa83c | res/mipmap-xxhdpi/gz.webp, res/drawable/gz.xml | o7.xml |
| `@drawable/h8` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Shape XML · r=@dimen/ls | res/mipmap-xxhdpi/h8.png, res/drawable/h8.xml | eo.xml |
| `@mipmap/hh` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/hh.webp, res/drawable-hdpi/hh.png | gr.xml |
| `@mipmap/ht` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/ht.webp | g5.xml |
| `@mipmap/i0` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/i0.webp, res/drawable-xxhdpi/i0.webp | qm.xml |
| `@mipmap/i1` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/i1.webp, res/drawable-xxhdpi/i1.webp | q8.xml |
| `@mipmap/i5` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/i5.webp, res/drawable-xxhdpi/i5.png | g5.xml |
| `@mipmap/ii` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | PNG Bitmap | res/mipmap-xxhdpi/ii.png, res/drawable-xhdpi/ii.webp | m6.xml |
| `@mipmap/ij` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/ij.webp, res/drawable-xhdpi/ij.webp | di.xml |
| `@mipmap/kg` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxxhdpi/kg.webp, res/drawable-xhdpi/kg.png | a8.xml |
| `@mipmap/la` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Selector XML | res/mipmap-xxhdpi/la.webp, res/drawable/la.xml | g8.xml, AudioRoomDetailFragment.java |
| `@mipmap/nw` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/nw.webp, res/drawable-xxhdpi/nw.png | o7.xml |
| `@mipmap/ny` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/ny.webp, res/drawable-xxhdpi/ny.png | o7.xml |
| `@mipmap/o1` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/o1.webp, res/drawable-xxhdpi/o1.png | o7.xml |
| `@mipmap/o2` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/o2.webp, res/drawable-xxhdpi/o2.png | mc.xml |
| `@mipmap/o7` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | PNG Bitmap | res/mipmap-xxhdpi/o7.png, res/drawable-xxhdpi/o7.png | m5.xml |
| `@mipmap/ob` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/ob.webp, res/drawable-xxhdpi/ob.png | m6.xml |
| `@mipmap/ou` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Shape XML · r=5dp | res/mipmap-xxhdpi/ou.png, res/drawable/ou.xml | g5.xml |
| `@mipmap/pj` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/pj.webp, res/drawable-xxhdpi/pj.png | qp.xml |
| `@drawable/qt` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Shape XML · #ffcbcbcb · r=@dimen/en | res/mipmap-xxhdpi/qt.webp, res/drawable/qt.xml | a8.xml |
| `@drawable/ro` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Shape XML · #269aaff7 · r=@dimen/i1 | res/mipmap-xxhdpi/ro.webp, res/drawable/ro.xml | g5.xml |
| `@mipmap/s2` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Shape XML | res/mipmap-xxhdpi/s2.png, res/drawable/s2.xml | i9.xml |
| `@mipmap/s3` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Shape XML · r=15dp | res/mipmap-xxhdpi/s3.webp, res/drawable/s3.xml | j3.xml |
| `@drawable/se` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Shape XML · r=@dimen/f5 | res/mipmap-xxhdpi/se.webp, res/drawable/se.xml | qm.xml |
| `@mipmap/t` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | Drawable XML | res/mipmap-xxhdpi/t.png, res/anim/t.xml, res/drawable/t.xml | g5.xml |
| `@mipmap/tk` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/tk.webp | mc.xml |
| `@mipmap/tp` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | PNG Bitmap | res/mipmap-xxhdpi/tp.png | me.xml |
| `@mipmap/tq` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/tq.webp, res/mipmap-ar-xxhdpi/tq.webp, res/mipmap-vi-xxhdpi/tq.webp | me.xml |
| `@mipmap/ua` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/ua.webp | g8.xml |
| `@mipmap/uv` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/uv.webp | qc.xml |
| `@mipmap/x5` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/x5.webp | o7.xml |
| `@mipmap/xj` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/xj.webp | g5.xml |
| `@mipmap/xl` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/xl.webp | g5.xml |
| `@mipmap/xv` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/xv.webp | q8.xml, d0.xml, d4.xml |
| `@mipmap/yh` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/yh.webp | g5.xml |
| `@mipmap/yk` | 5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) | WebP Bitmap | res/mipmap-xxhdpi/yk.webp | g5.xml |

- **مؤثرات وأنيميشن الغرفة الصوتية (`.svga`/Lottie/Waves — 5)**: `assets/loading/loading_audio_pk_matching.svga`, `assets/microredwave.svga`, `assets/minimizeState/audio.svga`, `assets/onlineState/microredwave.svga`, `assets/roomPk/audio_pk_touzi.svga`

---

## 5. ملفات XML الكاملة للغرفة الصوتية ومقاعد المايك والإعدادات (39)
### `res/layout/a8.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_custom_room_background_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasLine="true"
      app:title="@string/r0 /* "Customize theme" */" />
  <androidx.core.widget.NestedScrollView
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:fillViewport="true">
    <androidx.constraintlayout.widget.ConstraintLayout android:layout_width="match_parent" android:layout_height="match_parent">
      <View
          android:id="@id/bei"
          android:layout_width="match_parent"
          android:layout_height="@dimen/ho /* 230dp */"
          android:background="@drawable/qt"
          android:layout_marginLeft="@dimen/fy /* 15dp */"
          android:layout_marginTop="@dimen/iz /* 30dp */"
          android:layout_marginRight="@dimen/fy /* 15dp */"
          android:layout_marginHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toTopOf="ani" />
      <androidx.constraintlayout.widget.Group
          android:id="@id/a11"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          app:constraint_referenced_ids="iv_upload_state, tv_upload_state" />
      <androidx.appcompat.widget.AppCompatImageView
          android:id="@id/iv_upload_state"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:src="@mipmap/uw"
          app:layout_constraintBottom_toTopOf="@id/tv_upload_state"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toTopOf="@id/bei"
          app:layout_constraintVertical_chainStyle="ane" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_upload_state"
          android:layout_width="@dimen/el /* 0dp */"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fy /* 15dp */"
          android:textColor="@color/a8v /* #FF8E899A */"
          android:gravity="center"
          android:layout_marginLeft="@dimen/iz /* 30dp */"
          android:layout_marginTop="@dimen/ff /* 13dp */"
          android:layout_marginRight="@dimen/iz /* 30dp */"
          android:text="@string/bdz /* "Choose your theme" */"
          android:textDirection="locale"
          android:layout_marginHorizontal="@dimen/iz /* 30dp */"
          app:layout_constraintBottom_toBottomOf="@id/bei"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/iv_upload_state" />
      <androidx.appcompat.widget.AppCompatImageView
          android:id="@id/abb"
          android:layout_width="@dimen/i2 /* 250dp */"
          android:layout_height="445dp"
          android:visibility="gone"
          android:layout_marginTop="@dimen/iz /* 30dp */"
          android:scaleType="centerCrop"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toTopOf="ani" />
      <Space
          android:id="@id/awf"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/abb"
          app:layout_goneMarginTop="@dimen/ia /* 260dp */" />
      <com.juxiao.androidx.widget.DrawableTextView
          android:id="@id/bby"
          android:layout_width="match_parent"
          android:layout_height="@dimen/kv /* 50dp */"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:layout_marginLeft="@dimen/i1 /* 25dp */"
          android:layout_marginTop="@dimen/hg /* 22dp */"
          android:layout_marginRight="@dimen/i1 /* 25dp */"
          android:layout_marginHorizontal="@dimen/i1 /* 25dp */"
          app:d_radius="@dimen/i1 /* 25dp */"
          app:drawableType="avb"
          app:layout_constraintTop_toBottomOf="@id/awf"
          app:solidColor="@color/a4m /* #FF7D53FF */" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/bc0"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/zg /* 14sp */"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:text="@string/bdh /* "Upload" */"
          app:layout_constraintBottom_toTopOf="@id/bbz"
          app:layout_constraintEnd_toEndOf="@id/bby"
          app:layout_constraintStart_toStartOf="@id/bby"
          app:layout_constraintTop_toTopOf="@id/bby"
          app:layout_constraintVertical_chainStyle="ane" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/bbz"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/f5 /* 12dp */"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:gravity="center"
          android:layout_marginTop="@dimen/ku /* 5dp */"
          android:drawablePadding="@dimen/k9 /* 4dp */"
          android:drawableStart="@mipmap/kg"
          app:layout_constraintBottom_toBottomOf="@id/bby"
          app:layout_constraintEnd_toEndOf="@id/bby"
          app:layout_constraintStart_toStartOf="@id/bby"
          app:layout_constraintTop_toBottomOf="@id/bc0" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_rule_title"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/h5 /* 20dp */"
          android:textStyle="bold"
          android:textColor="@color/a4m /* #FF7D53FF */"
          android:layout_marginTop="@dimen/hu /* 24dp */"
          android:text="@string/bdr /* "How to upload theme" */"
          android:drawablePadding="@dimen/ku /* 5dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/bby" />
      <androidx.appcompat.widget.AppCompatImageView
          android:id="@id/iv_first"
          android:layout_width="@dimen/l2 /* 56dp */"
          android:layout_height="@dimen/l2 /* 56dp */"
          android:layout_marginLeft="@dimen/hu /* 24dp */"
          android:layout_marginTop="@dimen/iz /* 30dp */"
          android:layout_marginRight="@dimen/hu /* 24dp */"
          android:src="@mipmap/a5i"
          android:layout_marginHorizontal="@dimen/hu /* 24dp */"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/tv_rule_title" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/b61"
          android:layout_width="@dimen/el /* 0dp */"
          android:layout_height="wrap_content"
          android:textSize="@dimen/gg /* 17dp */"
          android:textStyle="bold"
          android:textColor="@color/a8u /* #FF15073F */"
          android:gravity="start"
          android:text="@string/bdl /* "Choose Image" */"
          android:layout_marginStart="@dimen/io /* 28dp */"
          android:layout_marginEnd="@dimen/hu /* 24dp */"
          android:layout_toEndOf="@id/iv_first"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toEndOf="@id/iv_first"
          app:layout_constraintTop_toTopOf="@id/iv_first" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/hint_first"
          android:layout_width="@dimen/el /* 0dp */"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fy /* 15dp */"
          android:textColor="@color/a8v /* #FF8E899A */"
          android:paddingBottom="@dimen/iz /* 30dp */"
          android:layout_marginTop="@dimen/ku /* 5dp */"
          android:text="@string/bdm /* "Please choose the image you wish to upload" */"
          android:layout_marginStart="@dimen/io /* 28dp */"
          android:layout_marginEnd="@dimen/hu /* 24dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toEndOf="@id/iv_first"
          app:layout_constraintTop_toBottomOf="@id/b61" />
      <androidx.constraintlayout.widget.Barrier
          android:id="@id/f4"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          app:barrierDirection="iv"
          app:constraint_referenced_ids="iv_first,hint_first" />
      <androidx.appcompat.widget.AppCompatImageView
          android:id="@id/iv_second"
          android:layout_width="@dimen/l2 /* 56dp */"
          android:layout_height="@dimen/l2 /* 56dp */"
          android:layout_marginLeft="@dimen/hu /* 24dp */"
          android:layout_marginTop="@dimen/ku /* 5dp */"
          android:layout_marginRight="@dimen/hu /* 24dp */"
          android:src="@mipmap/a5l"
          android:layout_marginHorizontal="@dimen/hu /* 24dp */"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/f4" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/b_u"
          android:layout_width="@dimen/el /* 0dp */"
          android:layout_height="wrap_content"
          android:textSize="@dimen/gg /* 17dp */"
          android:textStyle="bold"
          android:textColor="@color/a8u /* #FF15073F */"
          android:gravity="start"
          android:text="@string/bdp /* "Upload Image" */"
          android:layout_marginStart="@dimen/io /* 28dp */"
          android:layout_marginEnd="@dimen/hu /* 24dp */"
          android:layout_toEndOf="@id/iv_first"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toEndOf="@id/iv_second"
          app:layout_constraintTop_toTopOf="@id/iv_second" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/hint_second"
          android:layout_width="@dimen/el /* 0dp */"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fy /* 15dp */"
          android:textColor="@color/a8v /* #FF8E899A */"
          android:paddingBottom="@dimen/iz /* 30dp */"
          android:layout_marginTop="@dimen/ku /* 5dp */"
          android:text="@string/bdq /* "Choose the image to upload, this operation will confirm gold coins deduction." */"
          android:layout_marginStart="@dimen/io /* 28dp */"
          android:layout_marginEnd="@dimen/hu /* 24dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toEndOf="@id/iv_second"
          app:layout_constraintTop_toBottomOf="@id/b_u" />
      <androidx.constraintlayout.widget.Barrier
          android:id="@id/f7"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          app:barrierDirection="iv"
          app:constraint_referenced_ids="iv_second,hint_second" />
      <androidx.appcompat.widget.AppCompatImageView
          android:id="@id/iv_third"
          android:layout_width="@dimen/l2 /* 56dp */"
          android:layout_height="@dimen/l2 /* 56dp */"
          android:layout_marginLeft="@dimen/hu /* 24dp */"
          android:layout_marginTop="@dimen/ku /* 5dp */"
          android:layout_marginRight="@dimen/hu /* 24dp */"
          android:src="@mipmap/a5m"
          android:layout_marginHorizontal="@dimen/hu /* 24dp */"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/f7" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/bao"
          android:layout_width="@dimen/el /* 0dp */"
          android:layout_height="wrap_content"
          android:textSize="@dimen/gg /* 17dp */"
          android:textStyle="bold"
          android:textColor="@color/a8u /* #FF15073F */"
          android:gravity="start"
          android:text="@string/bds /* "Review in progress" */"
          android:layout_marginStart="@dimen/io /* 28dp */"
          android:layout_marginEnd="@dimen/hu /* 24dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toEndOf="@id/iv_third"
          app:layout_constraintTop_toTopOf="@id/iv_third" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/hint_third"
          android:layout_width="@dimen/el /* 0dp */"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fy /* 15dp */"
          android:textColor="@color/a8v /* #FF8E899A */"
          android:paddingBottom="@dimen/iz /* 30dp */"
          android:layout_marginTop="@dimen/ku /* 5dp */"
          android:text="@string/bdt"
          android:layout_marginStart="@dimen/io /* 28dp */"
          android:layout_marginEnd="@dimen/hu /* 24dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app
```

### `res/layout/bh.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_room_setting_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasRightTitle="true"
      app:rightTitle="@string/b50 /* "Save" */"
      app:rightTitleColor="@color/a4m /* #FF7D53FF */"
      app:rightTitleSize="@dimen/gg /* 17dp */"
      app:title="@string/b3o /* "Room setting" */" />
  <androidx.core.widget.NestedScrollView
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:fillViewport="true"
      android:overScrollMode="never">
    <androidx.constraintlayout.widget.ConstraintLayout android:layout_width="match_parent" android:layout_height="wrap_content">
      <View
          android:id="@id/g1"
          android:layout_width="match_parent"
          android:layout_height="0dp"
          android:background="@color/a9t /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/aq5"
          app:layout_constraintTop_toTopOf="@id/al5" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/al5"
          android:layout_width="wrap_content"
          android:layout_height="@dimen/l7 /* 60dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:gravity="center"
          android:layout_marginTop="@dimen/fp /* 14dp */"
          android:text="@string/b2d /* "Room name" */"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toTopOf="ani" />
      <androidx.appcompat.widget.AppCompatEditText
          android:id="@id/al3"
          android:layout_width="0dp"
          android:layout_height="@dimen/l7 /* 60dp */"
          android:textSize="@dimen/fp /* 14dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:textColorHint="@color/a8v /* #FF8E899A */"
          android:background="@null"
          android:paddingLeft="@dimen/fy /* 15dp */"
          android:paddingRight="@dimen/fy /* 15dp */"
          android:hint="@string/aox /* "Please set the room title" */"
          android:maxLength="15"
          android:textCursorDrawable="@null"
          android:layout_marginStart="15dp"
          android:layout_marginEnd="@dimen/fy /* 15dp */"
          android:layout_toEndOf="@id/al5"
          android:paddingHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintBottom_toBottomOf="@id/al5"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toEndOf="@id/al5"
          app:layout_constraintTop_toTopOf="@id/al5" />
      <View
          android:layout_width="match_parent"
          android:layout_height="@dimen/mc /* 0.5dp */"
          android:background="@color/t4 /* #FFEEEEEE */"
          app:layout_constraintBottom_toBottomOf="@id/al5" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/aq5"
          android:layout_width="wrap_content"
          android:layout_height="@dimen/l7 /* 60dp */"
          android:textSize="14dp"
          android:textColor="@color/a8u /* #FF15073F */"
          android:gravity="center"
          android:text="@string/al7 /* "Password" */"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/al5" />
      <androidx.appcompat.widget.AppCompatEditText
          android:id="@id/aq3"
          android:layout_width="0dp"
          android:layout_height="@dimen/l7 /* 60dp */"
          android:textSize="@dimen/fp /* 14dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:textColorHint="@color/a8v /* #FF8E899A */"
          android:background="@null"
          android:paddingLeft="@dimen/fy /* 15dp */"
          android:paddingRight="@dimen/fy /* 15dp */"
          android:hint="@string/aow /* "Please set the room password" */"
          android:maxLength="8"
          android:inputType="number"
          android:textCursorDrawable="@null"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          android:layout_marginEnd="@dimen/fy /* 15dp */"
          android:layout_toEndOf="@id/aq5"
          android:paddingHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintBottom_toBottomOf="@id/aq5"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toEndOf="@id/aq5"
          app:layout_constraintTop_toTopOf="@id/aq5" />
      <View
          android:layout_width="match_parent"
          android:layout_height="@dimen/mc /* 0.5dp */"
          android:background="@color/t4 /* #FFEEEEEE */"
          app:layout_constraintBottom_toBottomOf="@id/aq5" />
      <View
          android:id="@id/g2"
          android:layout_width="match_parent"
          android:layout_height="0dp"
          android:background="@color/a9t /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/as6"
          app:layout_constraintTop_toTopOf="@id/bg_layout" />
      <View
          android:id="@id/blank"
          android:layout_width="match_parent"
          android:layout_height="@dimen/fp /* 14dp */"
          app:layout_constraintTop_toBottomOf="@id/aq5" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/bg_layout"
          android:layout_width="match_parent"
          android:layout_height="@dimen/l7 /* 60dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:gravity="center_vertical"
          android:paddingLeft="@dimen/fy /* 15dp */"
          android:paddingRight="@dimen/fy /* 15dp */"
          android:text="@string/awn /* "Theme" */"
          android:drawableEnd="@drawable/fd"
          android:paddingHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintTop_toBottomOf="@id/blank" />
      <View
          android:id="@id/bg_layout_line"
          android:layout_width="match_parent"
          android:layout_height="@dimen/mc /* 0.5dp */"
          android:background="@color/t4 /* #FFEEEEEE */"
          app:layout_constraintBottom_toBottomOf="@id/bg_layout" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/vn"
          android:layout_width="match_parent"
          android:layout_height="@dimen/l7 /* 60dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:gravity="center_vertical"
          android:paddingLeft="@dimen/fy /* 15dp */"
          android:paddingRight="@dimen/fy /* 15dp */"
          android:text="@string/awm /* "Cover Photo of the Room" */"
          android:drawableEnd="@drawable/fd"
          android:paddingHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintTop_toBottomOf="@id/bg_layout" />
      <View
          android:layout_width="match_parent"
          android:layout_height="@dimen/mc /* 0.5dp */"
          android:background="@color/t4 /* #FFEEEEEE */"
          app:layout_constraintBottom_toBottomOf="@id/vn" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_title_room_model"
          android:layout_width="0dp"
          android:layout_height="@dimen/l7 /* 60dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:gravity="center_vertical"
          android:text="@string/b12 /* "Room mode" */"
          android:layout_weight="1"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          app:layout_constraintEnd_toStartOf="@id/tv_room_model"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/vn" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/tv_room_model"
          android:layout_width="wrap_content"
          android:layout_height="@dimen/l7 /* 60dp */"
          android:textSize="@dimen/fp /* 14dp */"
          android:textColor="@color/a4m /* #FF7D53FF */"
          android:gravity="center_vertical"
          android:layout_marginEnd="@dimen/gm /* 18dp */"
          app:layout_constraintBottom_toBottomOf="@id/tv_title_room_model"
          app:layout_constraintEnd_toStartOf="@id/ic_room_model"
          app:layout_constraintTop_toTopOf="@id/tv_title_room_model" />
      <ImageView
          android:id="@id/ic_room_model"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:src="@drawable/fd"
          android:layout_marginEnd="@dimen/fy /* 15dp */"
          app:layout_constraintBottom_toBottomOf="@id/tv_title_room_model"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintTop_toTopOf="@id/tv_title_room_model" />
      <View
          android:id="@id/room_model_line"
          android:layout_width="match_parent"
          android:layout_height="@dimen/mc /* 0.5dp */"
          android:background="@color/t4 /* #FFEEEEEE */"
          app:layout_constraintBottom_toBottomOf="@id/tv_room_model" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/b_a"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fp /* 14dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:layout_marginTop="@dimen/hg /* 22dp */"
          android:text="@string/b3s /* "Room entry information" */"
          android:textDirection="locale"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/tv_room_model" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/au6"
          style="@style/kx"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/g8 /* 16dp */"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:layout_marginEnd="@dimen/iy /* 3dp */"
          app:kswBackColor="@color/a81"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="@dimen/ls /* 8dp */"
          app:kswTextOff="@string/nn /* "OFF" */"
          app:kswTextOn="@string/akq /* "ON" */"
          app:kswThumbColor="@color/a9t /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/b_a"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintTop_toTopOf="@id/b_a" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/b_b"
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:textSize="@dimen/f5 /* 12dp */"
          android:textColor="@color/a8v /* #FF8E899A */"
          android:layout_marginLeft="@dimen/fy /* 15dp */"
          android:layout_marginTop="@dimen/f5 /* 12dp */"
          android:layout_marginRight="@dimen/fy /* 15dp */"
          android:text="@string/b3t /* "Including room entry barrage, room entry banner and car special effects." */"
          android:lineSpacingExtra="@dimen/k9 /* 4dp */"
          android:textDirection="locale"
          android:layout_marginHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/b_a" />
      <View
          android:id="@id/aeu"
          android:layout_width="match_parent"
          android:layout_height="@dimen/mc /* 0.5dp */"
          android:background="@color/t4 /* #FFEEEEEE */"
          android:layout_marginTop="@dimen/gm /* 18dp */"
          app:layout_constraintTop_toBottomOf="@id/b_b" />
      <TextView
          android:id="@id/tv_small_gift_effect"
          android:layout_width="0dp"
          android:layout_height="@dimen/l7 /* 60dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:gravity="center_vertical"
          android:text="@string/bek /* "Small gift special effects" */"
          android:layout_weight="1"
          android:layout_centerVertical="true"
          android:layout_marginStart="15dp"
          app:layout_constraintEnd_toStartOf="@id/sb_small_gift_effect"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/aeu" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/sb_small_gift_effect"
          style="@style/kx"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/g8 /* 16dp */"
          android:textColor="#ffffffff"
          android:checked="false"
          android:layout_centerVertical="true"
          android:layout_alignParentEnd="true"
          app:kswBackColor="@color/a81"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="@dimen/ls /* 8dp */"
          app:kswTextOff="@string/nn /* "OFF" */"
          app:kswTextOn="@string/akq /* "ON" */"
          app:kswThumbColor="@color/a9t /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/tv_small_gift_effect"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintTop_toT
```

### `res/layout/bi.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_room_settings_by_audience_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/p"
      app:hasLine="true"
      app:title="@string/a7g /* "Room setting" */" />
  <androidx.core.widget.NestedScrollView
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:fillViewport="true">
    <androidx.constraintlayout.widget.ConstraintLayout android:layout_width="match_parent" android:layout_height="match_parent">
      <com.juxiao.androidx.widget.DrawableTextView
          android:id="@id/b3h"
          android:layout_width="match_parent"
          android:layout_height="@dimen/l9 /* 62dp */"
          android:background="@color/og /* #FFFCFCFC */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toTopOf="ani" />
      <androidx.appcompat.widget.AppCompatTextView
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/g8 /* 16dp */"
          android:textStyle="bold"
          android:textColor="@color/c6 /* #FF333333 */"
          android:text="@string/b3q /* "All notifications" */"
          android:textDirection="locale"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          app:layout_constraintBottom_toBottomOf="@id/b3h"
          app:layout_constraintStart_toStartOf="@id/b3h"
          app:layout_constraintTop_toTopOf="@id/b3h" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/au0"
          style="@style/kx"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/g8 /* 16dp */"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:tag="binding_1"
          android:layout_marginEnd="@dimen/iy /* 3dp */"
          app:kswBackColor="@color/a81"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="@dimen/ls /* 8dp */"
          app:kswTextOff="@string/nn /* "OFF" */"
          app:kswTextOn="@string/akq /* "ON" */"
          app:kswThumbColor="@color/a9t /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/b3h"
          app:layout_constraintEnd_toEndOf="@id/b3h"
          app:layout_constraintTop_toTopOf="@id/b3h" />
      <androidx.appcompat.widget.AppCompatTextView
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fp /* 14dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:text="@string/b3r /* "Lucky Gift Notification" */"
          android:textDirection="locale"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          app:layout_constraintBottom_toBottomOf="@id/beg"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/b3h" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/au2"
          style="@style/kx"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/g8 /* 16dp */"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:tag="binding_2"
          android:layout_marginEnd="@dimen/iy /* 3dp */"
          app:kswBackColor="@color/a81"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="@dimen/ls /* 8dp */"
          app:kswTextOff="@string/nn /* "OFF" */"
          app:kswTextOn="@string/akq /* "ON" */"
          app:kswThumbColor="@color/a9t /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/beg"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintTop_toBottomOf="@id/b3h" />
      <View
          android:id="@id/beg"
          android:layout_width="match_parent"
          android:layout_height="@dimen/em /* 1dp */"
          android:background="@color/mu /* #FFF5F5F5 */"
          android:layout_marginLeft="@dimen/fy /* 15dp */"
          android:layout_marginTop="@dimen/l9 /* 62dp */"
          android:layout_marginRight="@dimen/fy /* 15dp */"
          android:layout_marginHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/b3h" />
      <androidx.appcompat.widget.AppCompatTextView
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fp /* 14dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:text="@string/b3u /* "Gift Announcement" */"
          android:textDirection="locale"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          app:layout_constraintBottom_toBottomOf="@id/ben"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/beg" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/au3"
          style="@style/kx"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/g8 /* 16dp */"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:tag="binding_3"
          android:layout_marginEnd="@dimen/iy /* 3dp */"
          app:kswBackColor="@color/a81"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="@dimen/ls /* 8dp */"
          app:kswTextOff="@string/nn /* "OFF" */"
          app:kswTextOn="@string/akq /* "ON" */"
          app:kswThumbColor="@color/a9t /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/ben"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintTop_toBottomOf="@id/beg" />
      <View
          android:id="@id/ben"
          android:layout_width="match_parent"
          android:layout_height="@dimen/em /* 1dp */"
          android:background="@color/mu /* #FFF5F5F5 */"
          android:layout_marginLeft="@dimen/fy /* 15dp */"
          android:layout_marginTop="@dimen/l9 /* 62dp */"
          android:layout_marginRight="@dimen/fy /* 15dp */"
          android:layout_marginHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/beg" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/b_a"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fp /* 14dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:layout_marginTop="@dimen/hg /* 22dp */"
          android:text="@string/b3s /* "Room entry information" */"
          android:textDirection="locale"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/ben" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/au6"
          style="@style/kx"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/g8 /* 16dp */"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:tag="binding_4"
          android:layout_marginEnd="@dimen/iy /* 3dp */"
          app:kswBackColor="@color/a81"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="@dimen/ls /* 8dp */"
          app:kswTextOff="@string/nn /* "OFF" */"
          app:kswTextOn="@string/akq /* "ON" */"
          app:kswThumbColor="@color/a9t /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/b_a"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintTop_toTopOf="@id/b_a" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/b_b"
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:textSize="@dimen/f5 /* 12dp */"
          android:textColor="@color/a8v /* #FF8E899A */"
          android:layout_marginLeft="@dimen/fy /* 15dp */"
          android:layout_marginTop="@dimen/f5 /* 12dp */"
          android:layout_marginRight="@dimen/fy /* 15dp */"
          android:text="@string/b3t /* "Including room entry barrage, room entry banner and car special effects." */"
          android:lineSpacingExtra="@dimen/k9 /* 4dp */"
          android:textDirection="locale"
          android:layout_marginHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/b_a" />
      <View
          android:id="@id/bf8"
          android:layout_width="match_parent"
          android:layout_height="@dimen/em /* 1dp */"
          android:background="@color/mu /* #FFF5F5F5 */"
          android:layout_marginLeft="@dimen/fy /* 15dp */"
          android:layout_marginTop="@dimen/gm /* 18dp */"
          android:layout_marginRight="@dimen/fy /* 15dp */"
          android:layout_marginHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/b_b" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/b6h"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fp /* 14dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:layout_marginTop="@dimen/hg /* 22dp */"
          android:text="@string/b3v /* "Gift special effects" */"
          android:textDirection="locale"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/bf8" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/au4"
          style="@style/kx"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/g8 /* 16dp */"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:tag="binding_5"
          android:layout_marginEnd="@dimen/iy /* 3dp */"
          app:kswBackColor="@color/a81"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="@dimen/ls /* 8dp */"
          app:kswTextOff="@string/nn /* "OFF" */"
          app:kswTextOn="@string/akq /* "ON" */"
          app:kswThumbColor="@color/a9t /* #FFFFFFFF */"
          app:layout_constraintBottom_toBottomOf="@id/b6h"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintTop_toTopOf="@id/b6h" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/b6i"
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:textSize="@dimen/f5 /* 12dp */"
          android:textColor="@color/a8v /* #FF8E899A */"
          android:layout_marginLeft="@dimen/fy /* 15dp */"
          android:layout_marginTop="@dimen/f5 /* 12dp */"
          android:layout_marginRight="@dimen/fy /* 15dp */"
          android:text="@string/b3w /* "Including gift trajectory and gift special effects." */"
          android:lineSpacingExtra="@dimen/k9 /* 4dp */"
          android:textDirection="locale"
          android:layout_marginHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/b6h" />
      <View
          android:id="@id/beo"
          android:layout_width="match_parent"
          android:layout_height="@dimen/em /* 1dp */"
          android:background="@color/mu /* #FFF5F5F5 */"
          android:layout_marginLeft="@dimen/fy /* 15dp */"
          android:layout_marginTop="@dimen/gm /* 18dp */"
          android:layout_marginRight="@dimen/fy /* 15dp */"
          android:layout_marginHorizontal="@dimen/fy /* 15dp */"
          app:layout_constraintEnd_toEndOf="ani"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/b6i" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/b9m"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/fp /* 14dp */"
          android:textColor="@color/a8u /* #FF15073F */"
          android:layout_marginTop="@dimen/hg /* 22dp */"
          android:text="@string/b3x /* "Game notifications" */"
          android:textDirection="locale"
          android:layout_marginStart="@dimen/fy /* 15dp */"
          app:layout_constraintStart_toStartOf="ani"
          app:layout_constraintTop_toBottomOf="@id/beo" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/au5"
          style="@style/kx"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dime
```

### `res/layout/c4.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="@dimen/io /* 28dp */"
    android:layout_height="@dimen/iz /* 30dp */">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_avatar"
      android:layout_width="@dimen/i_ /* 26dp */"
      android:layout_height="@dimen/i_ /* 26dp */"
      android:layout_gravity="bottom|center_horizontal" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/a7h"
      android:layout_width="@dimen/io /* 28dp */"
      android:layout_height="@dimen/iz /* 30dp */"
      android:layout_gravity="center_horizontal"
      android:contentDescription="@null" />
</FrameLayout>
```

### `res/layout/d0.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom"
    android:tag="layout/dialog_audio_pk_invite_to_pk_0">
  <com.google.android.material.imageview.ShapeableImageView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@drawable/es"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="@id/tv_title"
      app:shapeAppearanceOverlay="@style/ub" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_title"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/gm /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingTop="@dimen/g8 /* 16dp */"
      android:paddingBottom="@dimen/l4 /* 58dp */"
      android:text="@string/de /* "Invite friends" */"
      android:textDirection="locale"
      app:layout_constraintBottom_toTopOf="@id/a5d" />
  <ImageView
      android:id="@id/a5d"
      android:layout_width="@dimen/ln /* 76dp */"
      android:layout_height="@dimen/ln /* 76dp */"
      android:layout_gravity="center"
      android:layout_marginBottom="@dimen/f5 /* 12dp */"
      app:layout_constraintBottom_toTopOf="@id/ok"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <ImageView
      android:id="@id/a5g"
      android:layout_width="@dimen/ln /* 76dp */"
      android:layout_height="@dimen/ln /* 76dp */"
      android:layout_gravity="center"
      android:src="@mipmap/xv"
      app:layout_constraintCircle="@id/a5d" />
  <com.dika.mobile.ui.widget.FancyTextView
      android:id="@id/ok"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/gm /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:layout_marginBottom="@dimen/l6 /* 6dp */"
      app:fakeBoldText="true"
      app:layout_constraintBottom_toTopOf="@id/b71"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <com.dika.mobile.ui.widget.PrettyIDView
      android:id="@id/b71"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:ellipsize="end"
      android:gravity="center"
      android:layout_marginTop="@dimen/ls /* 8dp */"
      android:layout_marginBottom="@dimen/g8 /* 16dp */"
      android:singleLine="true"
      android:layout_marginStart="@dimen/l6 /* 6dp */"
      app:layout_constraintBottom_toTopOf="@id/bas"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:piv_noLevelColor="@color/a_2 /* #80FFFFFF */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/bas"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/hg /* 22dp */"
      android:paddingTop="@dimen/k9 /* 4dp */"
      android:paddingRight="@dimen/hg /* 22dp */"
      android:paddingBottom="@dimen/k9 /* 4dp */"
      android:layout_marginBottom="@dimen/g5 /* 156dp */"
      android:paddingHorizontal="@dimen/hg /* 22dp */"
      android:paddingVertical="@dimen/k9 /* 4dp */"
      app:d_radius="@dimen/ig /* 27dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintWidth_max="bgo"
      app:solidColor="@color/a9v /* #1AFFFFFF */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/b0d"
      android:layout_width="0dp"
      android:layout_height="@dimen/kh /* 42dp */"
      android:textSize="@dimen/fp /* 14dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/lm /* 75dp */"
      android:text="@string/dg /* "Reject" */"
      android:layout_marginStart="@dimen/hn /* 23dp */"
      app:d_radius="@dimen/ha /* 21dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toStartOf="@id/b04"
      app:layout_constraintStart_toStartOf="ani"
      app:solidColor="@color/a9w /* #26FFFFFF */"
      app:strikeColor="@color/a9x /* #33FFFFFF */"
      app:strikeWidth="@dimen/em /* 1dp */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/b04"
      android:layout_width="0dp"
      android:layout_height="@dimen/kh /* 42dp */"
      android:textSize="@dimen/fp /* 14dp */"
      android:textStyle="bold"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/lm /* 75dp */"
      android:text="@string/dc /* "Agree" */"
      android:layout_marginStart="@dimen/g8 /* 16dp */"
      android:layout_marginEnd="@dimen/hn /* 23dp */"
      app:d_radius="@dimen/ha /* 21dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/b0d"
      app:solidColor="@color/a9u /* #CCFFFFFF */"
      app:strikeColor="@color/a9t /* #FFFFFFFF */"
      app:strikeWidth="@dimen/em /* 1dp */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/d4.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom">
  <com.google.android.material.imageview.ShapeableImageView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@drawable/es"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="@id/tv_title"
      app:shapeAppearanceOverlay="@style/ub" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_title"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/gm /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingTop="@dimen/g8 /* 16dp */"
      android:paddingBottom="@dimen/ku /* 5dp */"
      android:text="@string/dn /* "Matching..." */"
      android:textDirection="locale"
      app:layout_constraintBottom_toTopOf="@id/bb9" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/bb9"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a_2 /* #80FFFFFF */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/k_ /* 40dp */"
      android:text="@string/ed /* "Please wait in line." */"
      android:textDirection="locale"
      app:layout_constraintBottom_toTopOf="@id/ec" />
  <ImageView
      android:id="@id/ec"
      android:layout_width="@dimen/ln /* 76dp */"
      android:layout_height="@dimen/ln /* 76dp */"
      android:layout_marginBottom="@dimen/ls /* 8dp */"
      app:layout_constraintBottom_toTopOf="@id/alm"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <ImageView
      android:id="@id/a1m"
      android:layout_width="@dimen/ln /* 76dp */"
      android:layout_height="@dimen/ln /* 76dp */"
      android:src="@mipmap/xv"
      app:layout_constraintCircle="@id/ec" />
  <TextView
      android:id="@id/alm"
      android:layout_width="@dimen/fm /* 136dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:ellipsize="end"
      android:gravity="center"
      android:layout_marginBottom="@dimen/k_ /* 40dp */"
      android:singleLine="true"
      app:layout_constraintBottom_toTopOf="@id/p5"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <View
      android:id="@id/blank"
      android:layout_width="@dimen/k0 /* 375dp */"
      android:layout_height="@dimen/k0 /* 375dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <com.dika.mobile.ui.widget.FancyTextView
      android:id="@id/p5"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/lz /* 86dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      app:fakeBoldText="true"
      app:layout_constraintCircle="@id/blank" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/di.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom">
  <View
      android:id="@id/i6"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <com.google.android.material.imageview.ShapeableImageView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@drawable/es"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="@id/tv_title"
      app:shapeAppearanceOverlay="@style/ub" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_title"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/gm /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingTop="@dimen/g8 /* 16dp */"
      android:paddingBottom="@dimen/ku /* 5dp */"
      android:text="@string/de /* "Invite friends" */"
      android:textDirection="locale"
      app:layout_constraintBottom_toTopOf="@id/bb9"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/bb9"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a_2 /* #80FFFFFF */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/kf /* 415dp */"
      android:textDirection="locale"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/btn_back"
      android:layout_width="@dimen/hu /* 24dp */"
      android:layout_height="@dimen/hu /* 24dp */"
      android:layout_marginTop="@dimen/g8 /* 16dp */"
      android:src="@mipmap/ij"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/g0" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="@dimen/kf /* 415dp */"
      android:orientation="vertical"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani">
    <androidx.swiperefreshlayout.widget.SwipeRefreshLayout
        android:id="@id/awv"
        android:layout_width="match_parent"
        android:layout_height="match_parent">
      <androidx.recyclerview.widget.RecyclerView
          android:id="@id/at6"
          android:layout_width="match_parent"
          android:layout_height="match_parent"
          android:scrollbars="0x0"
          android:overScrollMode="never" />
    </androidx.swiperefreshlayout.widget.SwipeRefreshLayout>
  </com.tongdaxing.erban.libcommon.common.widget.StatusLayout>
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/ei.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom">
  <View
      android:id="@id/i6"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/g0"
      app:layout_constraintTop_toTopOf="ani" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="@dimen/k0 /* 375dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:leftTopRadius="@dimen/g8 /* 16dp */"
      app:rightTopRadius="@dimen/g8 /* 16dp */"
      app:solidColor="@color/ak /* #FF000000 */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_title"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/h5 /* 20dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingTop="@dimen/h5 /* 20dp */"
      android:paddingBottom="@dimen/h5 /* 20dp */"
      android:text="@string/b1j /* "Default music" */"
      android:textDirection="locale"
      android:paddingVertical="@dimen/h5 /* 20dp */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/g0" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/kf"
      android:layout_width="@dimen/io /* 28dp */"
      android:layout_height="@dimen/io /* 28dp */"
      android:layout_margin="@dimen/h5 /* 20dp */"
      android:src="@mipmap/a4a"
      app:layout_constraintBottom_toBottomOf="@id/tv_title"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="@id/tv_title" />
  <androidx.recyclerview.widget.RecyclerView
      android:id="@id/at3"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toBottomOf="@id/tv_title" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/ej.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom">
  <View
      android:id="@id/i6"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/g0"
      app:layout_constraintTop_toTopOf="ani" />
  <View
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@drawable/dc"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="@id/tv_title" />
  <TextView
      android:id="@id/tv_title"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/gm /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center"
      android:paddingTop="@dimen/hu /* 24dp */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:text="@string/b1k /* "Mode control" */"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/hd"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <ImageView
      android:id="@id/a4i"
      android:layout_width="@dimen/lx /* 84dp */"
      android:layout_height="@dimen/lx /* 84dp */"
      app:layout_constraintBottom_toBottomOf="@id/hd"
      app:layout_constraintEnd_toEndOf="@id/hd"
      app:layout_constraintStart_toStartOf="@id/hd"
      app:layout_constraintTop_toTopOf="@id/hd" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/agy"
      android:layout_width="@dimen/lx /* 84dp */"
      android:layout_height="@dimen/lx /* 84dp */"
      android:alpha="0.4"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="@id/hd"
      app:layout_constraintEnd_toEndOf="@id/hd"
      app:layout_constraintStart_toStartOf="@id/hd"
      app:layout_constraintTop_toTopOf="@id/hd"
      app:solidColor="@color/bx /* #FF1A1A1A */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/hd"
      android:layout_width="@dimen/lz /* 86dp */"
      android:layout_height="@dimen/lz /* 86dp */"
      android:visibility="invisible"
      android:layout_marginTop="@dimen/gg /* 17dp */"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toTopOf="@id/al0"
      app:layout_constraintEnd_toStartOf="@id/he"
      app:layout_constraintStart_toStartOf="ani"
      app:solidColor="@color/a8t /* #00000000 */"
      app:strikeColor="@color/a4m /* #FF7D53FF */"
      app:strikeWidth="@dimen/h4 /* 2dp */" />
  <TextView
      android:id="@id/al0"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/gm /* 18dp */"
      android:text="@string/b1g /* "Default" */"
      app:layout_constraintBottom_toTopOf="@id/btn_cancel"
      app:layout_constraintEnd_toEndOf="@id/hd"
      app:layout_constraintStart_toStartOf="@id/hd" />
  <ImageView
      android:id="@id/a4j"
      android:layout_width="@dimen/lx /* 84dp */"
      android:layout_height="@dimen/lx /* 84dp */"
      android:src="@mipmap/a0o"
      app:layout_constraintBottom_toBottomOf="@id/he"
      app:layout_constraintEnd_toEndOf="@id/he"
      app:layout_constraintStart_toStartOf="@id/he"
      app:layout_constraintTop_toTopOf="@id/he" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/agz"
      android:layout_width="@dimen/lx /* 84dp */"
      android:layout_height="@dimen/lx /* 84dp */"
      android:alpha="0.4"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="@id/he"
      app:layout_constraintEnd_toEndOf="@id/he"
      app:layout_constraintStart_toStartOf="@id/he"
      app:layout_constraintTop_toTopOf="@id/he"
      app:solidColor="@color/bx /* #FF1A1A1A */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/he"
      android:layout_width="@dimen/lz /* 86dp */"
      android:layout_height="@dimen/lz /* 86dp */"
      android:visibility="invisible"
      android:layout_marginTop="@dimen/gg /* 17dp */"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toTopOf="@id/al1"
      app:layout_constraintEnd_toStartOf="@id/hf"
      app:layout_constraintStart_toEndOf="@id/hd"
      app:solidColor="@color/a8t /* #00000000 */"
      app:strikeColor="@color/a4m /* #FF7D53FF */"
      app:strikeWidth="@dimen/h4 /* 2dp */" />
  <TextView
      android:id="@id/al1"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/gm /* 18dp */"
      android:text="@string/b1h /* "Lyrical" */"
      app:layout_constraintBottom_toTopOf="@id/btn_cancel"
      app:layout_constraintEnd_toEndOf="@id/he"
      app:layout_constraintStart_toStartOf="@id/he" />
  <ImageView
      android:id="@id/a4k"
      android:layout_width="@dimen/lx /* 84dp */"
      android:layout_height="@dimen/lx /* 84dp */"
      app:layout_constraintBottom_toBottomOf="@id/hf"
      app:layout_constraintEnd_toEndOf="@id/hf"
      app:layout_constraintStart_toStartOf="@id/hf"
      app:layout_constraintTop_toTopOf="@id/hf" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/ah0"
      android:layout_width="@dimen/lx /* 84dp */"
      android:layout_height="@dimen/lx /* 84dp */"
      android:alpha="0.4"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="@id/hf"
      app:layout_constraintEnd_toEndOf="@id/hf"
      app:layout_constraintStart_toStartOf="@id/hf"
      app:layout_constraintTop_toTopOf="@id/hf"
      app:solidColor="@color/bx /* #FF1A1A1A */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/hf"
      android:layout_width="@dimen/lz /* 86dp */"
      android:layout_height="@dimen/lz /* 86dp */"
      android:visibility="invisible"
      android:layout_marginTop="@dimen/gg /* 17dp */"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toTopOf="@id/al2"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/he"
      app:solidColor="@color/a8t /* #00000000 */"
      app:strikeColor="@color/a4m /* #FF7D53FF */"
      app:strikeWidth="@dimen/h4 /* 2dp */" />
  <TextView
      android:id="@id/al2"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/gm /* 18dp */"
      android:text="@string/b1i /* "Rock" */"
      app:layout_constraintBottom_toTopOf="@id/btn_cancel"
      app:layout_constraintEnd_toEndOf="@id/hf"
      app:layout_constraintStart_toStartOf="@id/hf" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/btn_cancel"
      android:layout_width="132dp"
      android:layout_height="@dimen/kr /* 48dp */"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/kv /* 50dp */"
      android:text="@string/la /* "Cancel" */"
      android:textDirection="locale"
      app:d_radius="@dimen/i_ /* 26dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toStartOf="@id/kl"
      app:layout_constraintStart_toStartOf="ani"
      app:solidColor="@color/mv /* #FFF6F5F7 */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/kl"
      android:layout_width="132dp"
      android:layout_height="@dimen/kr /* 48dp */"
      android:textSize="@dimen/gm /* 18dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:text="@string/os /* "Confirm" */"
      app:d_radius="@dimen/i_ /* 26dp */"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/btn_cancel"
      app:layout_constraintTop_toTopOf="@id/btn_cancel"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/eo.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/asm"
    android:layout_width="@dimen/ip /* 280dp */"
    android:layout_height="wrap_content"
    android:gravity="center_horizontal"
    android:layout_gravity="center"
    android:orientation="vertical"
    android:background="@drawable/h8"
    android:minHeight="156dp">
  <androidx.appcompat.widget.AppCompatImageView
      android:layout_width="@dimen/eo /* 100dp */"
      android:layout_height="@dimen/eo /* 100dp */"
      android:layout_marginTop="@dimen/k_ /* 40dp */"
      android:src="@mipmap/a5i" />
  <androidx.appcompat.widget.AppCompatTextView
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/gg /* 17dp */"
      android:textStyle="bold"
      android:textColor="@color/a8u /* #FF15073F */"
      android:layout_marginTop="8dp"
      android:text="@string/bdw /* "Upload success" */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/bab"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textColor="@color/nl /* #FFABB4BC */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginTop="8dp"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:text="@string/bdx"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/je"
      android:layout_width="@dimen/f6 /* 120dp */"
      android:layout_height="@dimen/k_ /* 40dp */"
      android:textSize="@dimen/fy /* 15dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginTop="@dimen/h5 /* 20dp */"
      android:layout_marginBottom="@dimen/iz /* 30dp */"
      android:text="@string/ajv /* "Confirm" */"
      app:d_radius="@dimen/h5 /* 20dp */"
      app:drawableType="avb"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
</LinearLayout>
```

### `res/layout/g5.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom"
    android:tag="layout/fragment_audio_pk_create_pk_dialog_0">
  <com.google.android.material.imageview.ShapeableImageView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@drawable/es"
      android:layout_marginTop="-16dp"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="@id/a5k"
      app:shapeAppearanceOverlay="@style/ub" />
  <ImageView
      android:id="@id/a5k"
      android:layout_width="@dimen/hu /* 24dp */"
      android:layout_height="@dimen/hu /* 24dp */"
      android:layout_marginBottom="@dimen/h5 /* 20dp */"
      android:src="@mipmap/yh"
      android:layout_marginStart="@dimen/g8 /* 16dp */"
      app:layout_constraintBottom_toTopOf="@id/b37"
      app:layout_constraintStart_toStartOf="ani" />
  <ImageView
      android:id="@id/btn_close"
      android:layout_width="@dimen/hu /* 24dp */"
      android:layout_height="@dimen/hu /* 24dp */"
      android:padding="@dimen/k9 /* 4dp */"
      android:layout_marginTop="@dimen/g8 /* 16dp */"
      android:src="@mipmap/ht"
      android:layout_marginEnd="@dimen/g8 /* 16dp */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="@id/g0" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/a2_"
      android:layout_width="@dimen/ll /* 74dp */"
      android:layout_height="@dimen/ll /* 74dp */"
      android:src="@mipmap/xj"
      android:layout_marginEnd="@dimen/iz /* 30dp */"
      app:layout_constraintBottom_toBottomOf="@id/b39"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="@id/b37" />
  <TextView
      android:id="@id/b37"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:layout_marginLeft="@dimen/hn /* 23dp */"
      android:layout_marginRight="@dimen/hn /* 23dp */"
      android:layout_marginBottom="@dimen/ls /* 8dp */"
      android:text="@string/e_ /* "ROOM CHALLENGE" */"
      android:layout_marginHorizontal="@dimen/hn /* 23dp */"
      app:layout_constraintBottom_toTopOf="@id/b38"
      app:layout_constraintEnd_toStartOf="@id/a2_"
      app:layout_constraintStart_toStartOf="ani" />
  <com.dika.mobile.ui.widget.FancyTextView
      android:id="@id/b38"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/hu /* 24dp */"
      android:textStyle="bold|italic"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:paddingLeft="@dimen/h4 /* 2dp */"
      android:paddingRight="@dimen/h4 /* 2dp */"
      android:layout_marginLeft="@dimen/hn /* 23dp */"
      android:layout_marginRight="@dimen/hn /* 23dp */"
      android:layout_marginBottom="@dimen/k9 /* 4dp */"
      android:text="@string/ea /* "Fight for the Room" */"
      android:shadowColor="@color/dp /* #FF002DFB */"
      android:shadowRadius="10"
      android:layout_marginHorizontal="@dimen/hn /* 23dp */"
      android:paddingHorizontal="@dimen/h4 /* 2dp */"
      app:endColor="@color/dj /* #CCF8FAFF */"
      app:fakeBoldText="true"
      app:layout_constraintBottom_toTopOf="@id/b39"
      app:layout_constraintEnd_toStartOf="@id/a2_"
      app:layout_constraintStart_toStartOf="ani"
      app:startColor="@color/a9t /* #FFFFFFFF */" />
  <TextView
      android:id="@id/b39"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/en /* 10dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:layout_marginLeft="@dimen/hn /* 23dp */"
      android:layout_marginRight="@dimen/hn /* 23dp */"
      android:layout_marginBottom="@dimen/io /* 28dp */"
      android:text="@string/eb /* "Invite another room and cheer for your own room" */"
      android:layout_marginHorizontal="@dimen/hn /* 23dp */"
      app:layout_constraintBottom_toTopOf="@id/aep"
      app:layout_constraintEnd_toStartOf="@id/a2_"
      app:layout_constraintStart_toStartOf="ani" />
  <View
      android:id="@id/aep"
      android:layout_width="match_parent"
      android:layout_height="@dimen/em /* 1dp */"
      android:background="@color/fc /* #FF3F569C */"
      android:layout_marginLeft="@dimen/hu /* 24dp */"
      android:layout_marginRight="@dimen/hu /* 24dp */"
      android:layout_marginBottom="@dimen/g8 /* 16dp */"
      android:layout_marginHorizontal="@dimen/hu /* 24dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_num_1" />
  <View
      android:id="@id/aeq"
      android:layout_width="@dimen/em /* 1dp */"
      android:layout_height="@dimen/hu /* 24dp */"
      android:background="@color/fc /* #FF3F569C */"
      app:layout_constraintBottom_toBottomOf="@id/aes"
      app:layout_constraintStart_toStartOf="@id/tv_num_title_2"
      app:layout_constraintTop_toTopOf="@id/aep" />
  <View
      android:id="@id/aer"
      android:layout_width="@dimen/em /* 1dp */"
      android:layout_height="@dimen/hu /* 24dp */"
      android:background="@color/fc /* #FF3F569C */"
      app:layout_constraintBottom_toBottomOf="@id/aes"
      app:layout_constraintEnd_toEndOf="@id/tv_num_title_2"
      app:layout_constraintTop_toTopOf="@id/aep" />
  <TextView
      android:id="@id/tv_num_1"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/gm /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/h4 /* 2dp */"
      android:text="0"
      android:singleLine="true"
      android:layout_marginStart="@dimen/hu /* 24dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_num_title_1"
      app:layout_constraintEnd_toStartOf="@id/tv_num_2"
      app:layout_constraintStart_toStartOf="ani" />
  <TextView
      android:id="@id/tv_num_2"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/gm /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/h4 /* 2dp */"
      android:text="0"
      android:singleLine="true"
      app:layout_constraintBottom_toTopOf="@id/tv_num_title_2"
      app:layout_constraintEnd_toStartOf="@id/b8l"
      app:layout_constraintStart_toEndOf="@id/tv_num_1" />
  <TextView
      android:id="@id/b8l"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/gm /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/h4 /* 2dp */"
      android:text="0"
      android:singleLine="true"
      android:layout_marginEnd="@dimen/hu /* 24dp */"
      app:layout_constraintBottom_toTopOf="@id/b8r"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/tv_num_2" />
  <TextView
      android:id="@id/tv_num_title_1"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/m2 /* 9dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/g8 /* 16dp */"
      android:text="@string/dq /* "Scores" */"
      android:singleLine="true"
      android:layout_marginStart="@dimen/hu /* 24dp */"
      app:layout_constraintBottom_toTopOf="@id/aes"
      app:layout_constraintEnd_toStartOf="@id/tv_num_title_2"
      app:layout_constraintStart_toStartOf="ani" />
  <TextView
      android:id="@id/tv_num_title_2"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/m2 /* 9dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/g8 /* 16dp */"
      android:text="@string/dr /* "Matches" */"
      android:singleLine="true"
      app:layout_constraintBottom_toTopOf="@id/aes"
      app:layout_constraintEnd_toStartOf="@id/b8r"
      app:layout_constraintStart_toEndOf="@id/tv_num_title_1" />
  <TextView
      android:id="@id/b8r"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/m2 /* 9dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginBottom="@dimen/g8 /* 16dp */"
      android:text="@string/ds /* "Win Rate" */"
      android:singleLine="true"
      android:layout_marginEnd="@dimen/hu /* 24dp */"
      app:layout_constraintBottom_toTopOf="@id/aes"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/tv_num_title_2" />
  <View
      android:id="@id/aes"
      android:layout_width="match_parent"
      android:layout_height="@dimen/em /* 1dp */"
      android:background="@color/fc /* #FF3F569C */"
      android:layout_marginLeft="@dimen/hu /* 24dp */"
      android:layout_marginRight="@dimen/hu /* 24dp */"
      android:layout_marginBottom="@dimen/h5 /* 20dp */"
      android:layout_marginHorizontal="@dimen/hu /* 24dp */"
      app:layout_constraintBottom_toTopOf="@id/g5" />
  <com.tongdaxing.erban.libcommon.widget.DrawableView
      android:id="@id/g5"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l4 /* 58dp */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:layout_marginBottom="@dimen/f5 /* 12dp */"
      android:alpha="0.15"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:d_radius="@dimen/f5 /* 12dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toTopOf="@id/gi"
      app:solidColor="@color/h3 /* #FF9AAFF7 */" />
  <com.tongdaxing.erban.libcommon.widget.DrawableView
      android:id="@id/gi"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l4 /* 58dp */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:layout_marginBottom="@dimen/h5 /* 20dp */"
      android:alpha="0.15"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:d_radius="@dimen/f5 /* 12dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toTopOf="@id/id"
      app:solidColor="@color/h3 /* #FF9AAFF7 */" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/a2d"
      android:layout_width="@dimen/hu /* 24dp */"
      android:layout_height="@dimen/hu /* 24dp */"
      android:src="@mipmap/ou"
      android:layout_marginEnd="@dimen/gg /* 17dp */"
      app:layout_constraintBottom_toBottomOf="@id/g5"
      app:layout_constraintEnd_toEndOf="@id/g5"
      app:layout_constraintTop_toTopOf="@id/g5" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/a2u"
      android:layout_width="@dimen/hu /* 24dp */"
      android:layout_height="@dimen/hu /* 24dp */"
      android:src="@mipmap/ou"
      android:layout_marginEnd="@dimen/gg /* 17dp */"
      app:layout_constraintBottom_toBottomOf="@id/gi"
      app:layout_constraintEnd_toEndOf="@id/gi"
      app:layout_constraintTop_toTopOf="@id/gi" />
  <ImageView
      android:id="@id/h4"
      android:layout_width="@dimen/k2 /* 38dp */"
      android:layout_height="@dimen/k2 /* 38dp */"
      android:background="@mipmap/t"
      android:layout_marginStart="@dimen/fp /* 14dp */"
      app:layout_constraintBottom_toBottomOf="@id/g5"
      app:layout_constraintStart_toStartOf="@id/g5"
      app:layout_constraintTop_toTopOf="@id/g5" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/a5x"
      android:layout_width="@dimen/k2 /* 38dp */"
      android:layout_height="@dimen/k2 /* 38dp */"
      android:visibility="gone"
      android:src="@mipmap/yk"
      app:layout_constraintCircle="@id/h4" />
  <com.opensource.svgaplayer.SVGAImageView
      android:id="@id/axy"
      android:layout_width="@dimen/k2 /* 38dp */"
      android:layout_height="@dimen/k2 /* 38dp */"
      android:background="@drawable/ro"
      android:visibility="gone"
      android:layout_marginStart="@dimen/fp /* 14dp */"
      app:autoPlay="true"
      app:clearsAfterDetached="true"
      app:clearsAfterStop="true"
      app:layout_constraintCircle="@id/h4"
      app:loopCount="0"
      app:source="roomPk/audio_pk_touzi.svga" />
  <TextView
      android:id="@id/b3s"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:text="@string/di /* "Random match" */"
      android:layout_marginStart="@dimen/le /* 68dp */"
      app:layout_constraintBottom_toTopOf="@id/b3t"
      app:layout_constraintEnd_toStartOf="@id/a2d"
      app:layout_constraintStart_toStartOf="@id/g5"
      app:layout_constr
```

### `res/layout/g8.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<com.dika.mobile.room.avroom.widget.room.RoomConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/nk"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/abg"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:visibility="visible"
      android:src="@mipmap/la"
      android:scaleType="fitXY"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <com.dika.mobile.ui.widget.AnimationPlayerView
      android:id="@id/do"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:visibility="gone"
      android:contentDescription="@null"
      app:iconAsPlaceholder="true"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:loops="0"
      app:scaleType="vk" />
  <androidx.legacy.widget.Space
      android:id="@id/awg"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <com.dika.mobile.room.avroom.widget.micro.AudioMicroView
      android:id="@id/aj3"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      app:layout_constraintBottom_toTopOf="@id/ait"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/awg" />
  <com.dika.mobile.room.avroom.widget.movie.YoutubeView
      android:id="@id/bhb"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:visibility="gone" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/bbk"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/m2 /* 9dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="end"
      android:paddingLeft="@dimen/ku /* 5dp */"
      android:paddingRight="@dimen/ku /* 5dp */"
      android:alpha="0.4"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/ls /* 8dp */"
      android:paddingHorizontal="@dimen/ku /* 5dp */"
      app:d_radius="@dimen/ku /* 5dp */"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toBottomOf="@id/awg"
      app:solidColor="@color/ar /* #66000000 */" />
  <com.dika.mobile.room.avroom.widget.bottom.AudioBottomView
      android:id="@id/iz"
      android:layout_width="match_parent"
      android:layout_height="@dimen/l1 /* 55dp */"
      android:layout_marginBottom="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <androidx.constraintlayout.widget.Guideline
      android:id="@id/a07"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:orientation="horizontal"
      app:layout_constraintGuide_percent="0.4" />
  <View
      android:id="@id/sp_msg_blank"
      android:layout_width="match_parent"
      android:layout_height="1dp"
      android:background="@color/pt /* #CCFA3C55 */"
      android:visibility="gone"
      app:layout_constraintBottom_toBottomOf="@id/a07" />
  <View
      android:id="@id/sp_msg_top"
      android:layout_width="match_parent"
      android:layout_height="1dp"
      app:layout_constraintBottom_toBottomOf="@id/aj3"
      app:layout_constraintStart_toStartOf="ani" />
  <androidx.legacy.widget.Space
      android:id="@id/aw3"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:layout_constraintBottom_toTopOf="@id/iz"
      app:layout_constraintStart_toStartOf="ani" />
  <androidx.constraintlayout.widget.Barrier
      android:id="@id/f6"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:barrierDirection="b25"
      app:constraint_referenced_ids="sp_msg_blank,sp_msg_top" />
  <com.dika.mobile.room.avroom.widget.room.AudioRoomSlideLayout
      android:id="@id/avr"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:paddingBottom="@dimen/en /* 10dp */"
      android:layout_marginTop="118dp"
      app:layout_constraintBottom_toTopOf="@id/iz"
      app:layout_constraintTop_toBottomOf="@id/awg" />
  <com.dika.mobile.room.avroom.widget.msg.MessageView
      android:id="@id/ait"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:layout_marginTop="@dimen/en /* 10dp */"
      android:layout_marginBottom="@dimen/en /* 10dp */"
      android:layout_marginStart="@dimen/ls /* 8dp */"
      android:layout_marginVertical="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/aw3"
      app:layout_constraintTop_toBottomOf="@id/aj3" />
  <androidx.constraintlayout.widget.ConstraintLayout
      android:id="@id/nl"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/iz"
      app:layout_constraintTop_toTopOf="ani">
    <com.dika.mobile.room.avroom.widget.audioPk.AudioPkFloatView
        android:id="@id/e5"
        android:layout_width="@dimen/kv /* 50dp */"
        android:layout_height="@dimen/kr /* 48dp */"
        android:visibility="gone"
        android:layout_marginBottom="@dimen/ku /* 5dp */"
        android:scaleType="fitXY"
        android:contentDescription="@null"
        android:layout_marginEnd="@dimen/fy /* 15dp */"
        app:layout_constraintBottom_toTopOf="@id/agi"
        app:layout_constraintEnd_toEndOf="ani" />
    <com.dika.mobile.room.avroom.widget.game.LudoGameFloatView
        android:id="@id/agi"
        android:layout_width="@dimen/l1 /* 55dp */"
        android:layout_height="@dimen/l1 /* 55dp */"
        android:padding="@dimen/ku /* 5dp */"
        android:visibility="gone"
        android:scaleType="fitXY"
        android:contentDescription="@null"
        android:layout_marginStart="@dimen/fy /* 15dp */"
        android:layout_marginEnd="@dimen/l6 /* 6dp */"
        app:layout_constraintBottom_toTopOf="@id/ag9"
        app:layout_constraintEnd_toEndOf="ani" />
    <com.dika.mobile.room.avroom.widget.redpackage.LuckyBagFloatView
        android:id="@id/ag9"
        android:layout_width="@dimen/l7 /* 60dp */"
        android:layout_height="@dimen/l7 /* 60dp */"
        android:visibility="gone"
        android:layout_marginEnd="@dimen/ls /* 8dp */"
        app:layout_constraintBottom_toTopOf="@id/b2r"
        app:layout_constraintEnd_toEndOf="ani" />
    <com.dika.mobile.room.avroom.widget.turntable.TurntableFloatView
        android:id="@id/b2r"
        android:layout_width="@dimen/lh /* 70dp */"
        android:layout_height="wrap_content"
        android:visibility="gone"
        android:layout_marginEnd="@dimen/ku /* 5dp */"
        app:layout_constraintBottom_toTopOf="@id/age"
        app:layout_constraintEnd_toEndOf="ani" />
    <com.dika.mobile.room.avroom.widget.lucky.LuckyPoundView
        android:id="@id/age"
        android:layout_width="@dimen/lh /* 70dp */"
        android:layout_height="@dimen/lt /* 80dp */"
        android:visibility="gone"
        android:layout_marginEnd="@dimen/ku /* 5dp */"
        app:layout_constraintBottom_toTopOf="@id/asc"
        app:layout_constraintEnd_toEndOf="ani" />
    <com.dika.mobile.room.avroom.widget.level.RoomLevelTaskFloatView
        android:id="@id/asc"
        android:layout_width="@dimen/la /* 64dp */"
        android:layout_height="@dimen/la /* 64dp */"
        android:visibility="gone"
        android:layout_marginEnd="@dimen/ku /* 5dp */"
        app:layout_constraintBottom_toTopOf="@id/a3u"
        app:layout_constraintEnd_toEndOf="ani" />
    <com.dika.mobile.room.avroom.widget.room.RoomBannerViewPager
        android:id="@id/a3u"
        android:layout_width="@dimen/kr /* 48dp */"
        android:layout_height="@dimen/kr /* 48dp */"
        android:visibility="gone"
        android:layout_marginEnd="@dimen/g8 /* 16dp */"
        app:bvp_indicator_radius="@dimen/ku /* 5dp */"
        app:bvp_indicator_slide_mode="bgl"
        app:bvp_indicator_style="nb"
        app:bvp_page_style="akg"
        app:bvp_scroll_duration="450"
        app:layout_constraintBottom_toTopOf="@id/a3y"
        app:layout_constraintEnd_toEndOf="ani" />
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/a3y"
        android:layout_width="@dimen/kr /* 48dp */"
        android:layout_height="@dimen/kr /* 48dp */"
        android:visibility="gone"
        android:src="@mipmap/ua"
        android:layout_marginEnd="@dimen/g8 /* 16dp */"
        app:layout_constraintBottom_toBottomOf="ani"
        app:layout_constraintEnd_toEndOf="ani" />
  </androidx.constraintlayout.widget.ConstraintLayout>
  <com.dika.mobile.room.avroom.widget.audioPk.AudioPkPanelView
      android:id="@id/e6"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      android:scaleType="fitXY"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/l6 /* 6dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <com.dika.mobile.room.avroom.widget.msg.MessageOperationView
      android:id="@id/air"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:visibility="gone" />
  <com.dika.mobile.room.avroom.widget.enter.ComingMsgView
      android:id="@id/nw"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:visibility="gone"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <com.dika.mobile.room.avroom.widget.gift.GiftLazyView
      android:id="@id/zw"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
  <com.dika.mobile.room.avroom.widget.redpackage.LuckyBagBannerView
      android:id="@id/ag_"
      android:layout_width="@dimen/jm /* 345dp */"
      android:layout_height="@dimen/kj /* 44dp */"
      android:visibility="gone"
      android:layout_marginTop="@dimen/kr /* 48dp */"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/awg" />
  <com.dika.mobile.room.avroom.widget.couple.CoupleBannerView
      android:id="@id/p8"
      android:layout_width="@dimen/jm /* 345dp */"
      android:layout_height="@dimen/kv /* 50dp */"
      android:visibility="gone"
      android:layout_marginTop="@dimen/l2 /* 56dp */"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/awg" />
  <com.dika.mobile.room.avroom.widget.lucky.LuckyGiftFullTipView
      android:id="@id/axv"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:visibility="visible"
      android:translationZ="1dp"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/awg" />
  <com.dika.mobile.room.avroom.widget.lucky.LuckyGiftBigWinView
      android:id="@id/agb"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/fq /* 140dp */"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <com.dika.mobile.room.avroom.widget.lucky.LuckyPoundBannerView
      android:id="@id/agf"
      android:layout_width="345dp"
      android:layout_height="@dimen/kk /* 45dp */"
      android:visibility="gone"
      android:layout_marginTop="@dimen/lt /* 80dp */"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/awg" />
  <co
```

### `res/layout/gr.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/fragment_layout_room_rank_list_0">
  <View
      android:id="@id/blank_top"
      android:layout_width="match_parent"
      android:layout_height="@dimen/kv /* 50dp */"
      app:layout_constraintTop_toTopOf="ani" />
  <View
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@color/a4m /* #FF7D53FF */"
      app:layout_constraintBottom_toTopOf="@id/ax9"
      app:layout_constraintTop_toTopOf="ani" />
  <ImageView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:background="@mipmap/hh"
      android:visibility="gone"
      app:layout_constraintTop_toBottomOf="@id/blank_top" />
  <com.dika.mobile.ui.widget.RoomRankHeadView
      android:id="@id/a1g"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:visibility="gone"
      app:layout_constraintBottom_toBottomOf="@id/g0" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:id="@id/ax9"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:orientation="vertical"
      android:background="@color/a9t /* #FFFFFFFF */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toBottomOf="@id/g0">
    <androidx.swiperefreshlayout.widget.SwipeRefreshLayout
        android:id="@id/awv"
        android:layout_width="match_parent"
        android:layout_height="match_parent">
      <androidx.recyclerview.widget.RecyclerView
          android:id="@id/at6"
          android:layout_width="match_parent"
          android:layout_height="match_parent"
          android:scrollbars="0x0"
          android:overScrollMode="never" />
    </androidx.swiperefreshlayout.widget.SwipeRefreshLayout>
  </com.tongdaxing.erban.libcommon.common.widget.StatusLayout>
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/i9.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:padding="@dimen/ku /* 5dp */">
  <com.juxiao.androidx.widget.DrawableTextView
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:d_radius="@dimen/f5 /* 12dp */"
      app:drawableType="avb"
      app:layout_constraintDimensionRatio="328:580"
      app:layout_constraintTop_toTopOf="ani"
      app:solidColor="@color/d4 /* #1AAB92F7 */" />
  <com.tongdaxing.erban.libcommon.widget.image.RtlImageView
      android:id="@id/icon"
      android:layout_width="@dimen/io /* 28dp */"
      android:layout_height="@dimen/io /* 28dp */"
      android:src="@mipmap/s2"
      app:layout_constraintBottom_toTopOf="@id/b1g"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:layout_constraintVertical_chainStyle="ane" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b1g"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textStyle="bold"
      android:textColor="@color/a4m /* #FF7D53FF */"
      android:layout_marginTop="@dimen/l6 /* 6dp */"
      android:text="@string/awv /* "More themes" */"
      android:textDirection="locale"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/icon" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/j3.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:padding="@dimen/ku /* 5dp */">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView
      android:id="@id/abg"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:padding="@dimen/em /* 1dp */"
      android:scaleType="fitXY"
      app:layout_constraintDimensionRatio="328:580"
      app:layout_constraintTop_toTopOf="ani"
      app:shapeAppearance="@style/ko"
      app:strokeColor="@color/a9t /* #FFFFFFFF */"
      app:strokeWidth="@dimen/h4 /* 2dp */" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/a_s"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/hu /* 24dp */"
      android:visibility="gone"
      android:layout_margin="@dimen/ey /* 11dp */"
      android:adjustViewBounds="true"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/ac2"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      android:layout_margin="@dimen/ey /* 11dp */"
      android:src="@mipmap/a59"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/en /* 10dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:paddingLeft="@dimen/ls /* 8dp */"
      android:paddingTop="@dimen/ku /* 5dp */"
      android:paddingRight="@dimen/ls /* 8dp */"
      android:paddingBottom="@dimen/ku /* 5dp */"
      android:visibility="gone"
      android:layout_margin="@dimen/ey /* 11dp */"
      android:drawablePadding="@dimen/iy /* 3dp */"
      android:drawableStart="@mipmap/s3"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/ls /* 8dp */"
      android:paddingVertical="@dimen/ku /* 5dp */"
      app:d_radius="@dimen/fp /* 14dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:solidColor="@color/bp /* #3315073F */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/m5.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom"
    android:tag="layout/layout_dialog_multi_micro_apply_0">
  <View
      android:id="@id/i6"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/g0"
      app:layout_constraintTop_toTopOf="ani" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="@id/magic_indicator"
      app:leftTopRadius="@dimen/gm /* 18dp */"
      app:rightTopRadius="@dimen/gm /* 18dp */" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/aby"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/en /* 10dp */"
      android:src="@mipmap/o7"
      android:layout_marginEnd="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="@id/magic_indicator"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="@id/magic_indicator" />
  <com.dika.mobile.ui.widget.magicindicator.MagicIndicator
      android:id="@id/magic_indicator"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/kv /* 50dp */"
      android:paddingTop="@dimen/en /* 10dp */"
      android:layout_marginBottom="@dimen/jv /* 360dp */"
      android:layout_marginStart="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
  <com.dika.mobile.ui.widget.RtlViewPagerFixed
      android:id="@id/viewpager"
      android:layout_width="match_parent"
      android:layout_height="@dimen/jv /* 360dp */"
      android:overScrollMode="never"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/magic_indicator" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/m6.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom"
    android:tag="layout/layout_dialog_multi_micro_settings_0">
  <View
      android:id="@id/i6"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/g0"
      app:layout_constraintTop_toTopOf="ani" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/tv_title"
      app:leftTopRadius="@dimen/f5 /* 12dp */"
      app:rightTopRadius="@dimen/f5 /* 12dp */" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/abz"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:src="@mipmap/ii"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="@id/tv_title"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/tv_title" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_title"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/gm /* 18dp */"
      android:textStyle="bold"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center"
      android:paddingTop="@dimen/io /* 28dp */"
      android:paddingBottom="@dimen/io /* 28dp */"
      android:layout_marginBottom="@dimen/lg /* 7dp */"
      android:text="@string/b6d /* "Setting" */"
      android:textDirection="locale"
      android:paddingVertical="@dimen/io /* 28dp */"
      app:layout_constraintBottom_toTopOf="@id/b3r" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/t0"
      android:layout_width="match_parent"
      android:layout_height="@dimen/kn /* 46dp */"
      android:textSize="@dimen/fy /* 15dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginLeft="@dimen/k6 /* 39dp */"
      android:layout_marginRight="@dimen/k6 /* 39dp */"
      android:layout_marginBottom="@dimen/io /* 28dp */"
      android:text="@string/b50 /* "Save" */"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/k6 /* 39dp */"
      app:d_radius="@dimen/ig /* 27dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/abv"
      android:layout_width="@dimen/eo /* 100dp */"
      android:layout_height="@dimen/m3 /* 90dp */"
      android:layout_marginBottom="@dimen/i_ /* 26dp */"
      android:src="@mipmap/ob"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/t0"
      app:layout_constraintStart_toStartOf="ani" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b_q"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/ey /* 11dp */"
      android:textColor="@color/np /* #FFB1B1B1 */"
      android:layout_marginBottom="@dimen/m2 /* 9dp */"
      android:text="@string/a7a /* "4 seats" */"
      android:textDirection="locale"
      app:layout_constraintBottom_toBottomOf="@id/abv"
      app:layout_constraintEnd_toEndOf="@id/abv"
      app:layout_constraintStart_toStartOf="@id/abv" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/abx"
      android:layout_width="@dimen/eo /* 100dp */"
      android:layout_height="@dimen/m3 /* 90dp */"
      android:layout_marginBottom="@dimen/i_ /* 26dp */"
      android:src="@mipmap/oh"
      app:layout_constraintBottom_toTopOf="@id/t0"
      app:layout_constraintEnd_toStartOf="@id/abw"
      app:layout_constraintStart_toEndOf="@id/abv" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b_s"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/ey /* 11dp */"
      android:textColor="@color/np /* #FFB1B1B1 */"
      android:layout_marginBottom="@dimen/m2 /* 9dp */"
      android:text="@string/a7d /* "6 seats" */"
      android:textDirection="locale"
      app:layout_constraintBottom_toBottomOf="@id/abx"
      app:layout_constraintEnd_toEndOf="@id/abx"
      app:layout_constraintStart_toStartOf="@id/abx" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/abw"
      android:layout_width="@dimen/eo /* 100dp */"
      android:layout_height="@dimen/m3 /* 90dp */"
      android:layout_marginBottom="@dimen/i_ /* 26dp */"
      android:src="@mipmap/oe"
      android:layout_marginEnd="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/t0"
      app:layout_constraintEnd_toEndOf="ani" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b_r"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/ey /* 11dp */"
      android:textColor="@color/np /* #FFB1B1B1 */"
      android:layout_marginBottom="@dimen/m2 /* 9dp */"
      android:text="@string/a7c /* "9 seats" */"
      android:textDirection="locale"
      app:layout_constraintBottom_toBottomOf="@id/abw"
      app:layout_constraintEnd_toEndOf="@id/abw"
      app:layout_constraintStart_toStartOf="@id/abw" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b_t"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:layout_marginBottom="@dimen/gm /* 18dp */"
      android:text="@string/b3g /* "Room Seat" */"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/abv"
      app:layout_constraintStart_toStartOf="ani" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/a9v"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:src="@mipmap/o5"
      android:layout_marginEnd="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="@id/b3u"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="@id/b3r" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b3r"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textStyle="bold"
      android:textColor="@color/a8u /* #FF15073F */"
      android:layout_marginBottom="@dimen/ku /* 5dp */"
      android:text="@string/ei /* "Automatically Connect" */"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/b3u"
      app:layout_constraintStart_toStartOf="ani" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b3u"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a8v /* #FF8E899A */"
      android:layout_marginBottom="@dimen/kh /* 42dp */"
      android:text="@string/ba2 /* "The audience in your room can connect freely" */"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      android:layout_marginEnd="@dimen/k_ /* 40dp */"
      app:layout_constraintBottom_toTopOf="@id/b_t"
      app:layout_constraintEnd_toStartOf="@id/a9v"
      app:layout_constraintStart_toStartOf="ani" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/mc.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/layout_dialog_room_movie_list_0">
  <View
      android:id="@id/i6"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/g0"
      app:layout_constraintTop_toTopOf="ani" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="538dp"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintDimensionRatio=".66"
      app:leftTopRadius="@dimen/g8 /* 16dp */"
      app:rightTopRadius="@dimen/g8 /* 16dp */"
      app:solidColor="@color/a9t /* #FFFFFFFF */" />
  <TextView
      android:id="@id/b8j"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textStyle="bold"
      android:textColor="@color/a8u /* #FF15073F */"
      android:layout_marginTop="@dimen/h5 /* 20dp */"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/g0" />
  <ImageView
      android:id="@id/k0"
      android:layout_width="@dimen/ju /* 36dp */"
      android:layout_height="@dimen/ju /* 36dp */"
      android:padding="@dimen/en /* 10dp */"
      android:src="@mipmap/tk"
      android:layout_marginEnd="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/b8j"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="@id/b8j" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="@dimen/el /* 0dp */"
      android:orientation="vertical"
      android:layout_marginTop="@dimen/en /* 10dp */"
      android:layout_marginBottom="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toTopOf="@id/ll"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/b8j"
      app:layout_goneMarginBottom="@dimen/iz /* 30dp */">
    <androidx.swiperefreshlayout.widget.SwipeRefreshLayout
        android:id="@id/awv"
        android:layout_width="match_parent"
        android:layout_height="match_parent">
      <androidx.recyclerview.widget.RecyclerView
          android:id="@id/at6"
          android:layout_width="match_parent"
          android:layout_height="match_parent"
          android:scrollbars="0x0"
          android:overScrollMode="never" />
    </androidx.swiperefreshlayout.widget.SwipeRefreshLayout>
  </com.tongdaxing.erban.libcommon.common.widget.StatusLayout>
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/ll"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/ju /* 36dp */"
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/i_ /* 26dp */"
      android:paddingRight="@dimen/i_ /* 26dp */"
      android:visibility="gone"
      android:layout_marginBottom="@dimen/iz /* 30dp */"
      android:text="@string/b0q /* "upload" */"
      android:drawablePadding="@dimen/en /* 10dp */"
      android:drawableStart="@mipmap/o2"
      android:paddingHorizontal="@dimen/i_ /* 26dp */"
      app:d_radius="@dimen/ju /* 36dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/me.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="bottom">
  <View
      android:id="@id/i6"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/ho"
      app:layout_constraintTop_toTopOf="ani" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/ho"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:src="@mipmap/tq"
      android:scaleType="fitXY"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="@id/blank_top"
      app:layout_constraintDimensionRatio="375:96" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/a95"
      android:layout_width="@dimen/kn /* 46dp */"
      android:layout_height="@dimen/kn /* 46dp */"
      android:padding="@dimen/ey /* 11dp */"
      android:layout_marginBottom="-10dp"
      android:src="@mipmap/tp"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/k9 /* 4dp */"
      app:layout_constraintBottom_toTopOf="@id/ho"
      app:layout_constraintEnd_toEndOf="ani" />
  <View
      android:id="@id/blank_top"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintDimensionRatio="343:18"
      app:layout_constraintTop_toTopOf="@id/ay3" />
  <androidx.swiperefreshlayout.widget.SwipeRefreshLayout
      android:id="@id/ay3"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:background="@mipmap/gv"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintDimensionRatio="375:368">
    <androidx.recyclerview.widget.RecyclerView
        android:id="@id/atc"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:overScrollMode="never" />
  </androidx.swiperefreshlayout.widget.SwipeRefreshLayout>
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/mt.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="@dimen/jf /* 33dp */"
    android:tag="layout/layout_mic_apply_tips_0">
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/g0"
      android:layout_width="0dp"
      android:layout_height="@dimen/jf /* 33dp */"
      app:drawableType="a0g"
      app:endColor="#ff922ce2"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:leftBottomRadius="@dimen/fy /* 15dp */"
      app:leftTopRadius="@dimen/fy /* 15dp */"
      app:startColor="#ffc44dfa" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/bbc"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/ey /* 11dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:layout_marginLeft="@dimen/ku /* 5dp */"
      android:layout_marginRight="@dimen/ku /* 5dp */"
      android:text="@string/a73 /* "Living apply" */"
      android:layout_marginHorizontal="@dimen/ku /* 5dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/iv_avatar"
      app:layout_constraintTop_toTopOf="ani" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView
      android:id="@id/iv_avatar"
      android:layout_width="@dimen/hu /* 24dp */"
      android:layout_height="@dimen/hu /* 24dp */"
      android:padding="@dimen/mc /* 0.5dp */"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/ku /* 5dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:shapeAppearance="@style/km"
      app:strokeColor="@color/a9t /* #FFFFFFFF */"
      app:strokeWidth="@dimen/em /* 1dp */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/n3.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="@dimen/lh /* 70dp */"
    android:paddingTop="@dimen/l6 /* 6dp */">
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_avatar"
      android:layout_width="@dimen/kc /* 41dp */"
      android:layout_height="@dimen/kc /* 41dp */"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/av_"
      android:layout_width="@dimen/fp /* 14dp */"
      android:layout_height="@dimen/fp /* 14dp */"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="@id/iv_avatar"
      app:layout_constraintEnd_toEndOf="@id/iv_avatar" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_nick"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:ellipsize="end"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/en /* 10dp */"
      android:layout_marginEnd="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/b7s"
      app:layout_constraintEnd_toStartOf="@id/tv_reject"
      app:layout_constraintStart_toEndOf="@id/iv_avatar"
      app:layout_constraintTop_toTopOf="@id/iv_avatar" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b7s"
      android:layout_width="@dimen/el /* 0dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/en /* 10dp */"
      android:textColor="@color/a8v /* #FF8E899A */"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/iv_avatar"
      app:layout_constraintStart_toEndOf="@id/iv_avatar"
      app:layout_constraintTop_toBottomOf="@id/tv_nick" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_reject"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:gravity="center"
      android:padding="@dimen/ls /* 8dp */"
      android:visibility="gone"
      android:minWidth="@dimen/l7 /* 60dp */"
      android:text="@string/auc /* "Reject" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/ls /* 8dp */"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toStartOf="@id/b4f"
      app:layout_constraintTop_toTopOf="ani"
      app:solidColor="@color/jm /* #FFF6F5F7 */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/b4f"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/ls /* 8dp */"
      android:paddingTop="@dimen/ls /* 8dp */"
      android:paddingRight="@dimen/ls /* 8dp */"
      android:paddingBottom="@dimen/ls /* 8dp */"
      android:visibility="gone"
      android:minWidth="@dimen/l7 /* 60dp */"
      android:text="@string/p7 /* "Connect" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/ls /* 8dp */"
      android:paddingHorizontal="@dimen/ls /* 8dp */"
      android:paddingVertical="@dimen/ls /* 8dp */"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toStartOf="@id/tv_cancel"
      app:layout_constraintTop_toTopOf="ani"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_cancel"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/ls /* 8dp */"
      android:paddingTop="@dimen/ls /* 8dp */"
      android:paddingRight="@dimen/ls /* 8dp */"
      android:paddingBottom="@dimen/ls /* 8dp */"
      android:visibility="gone"
      android:minWidth="@dimen/l7 /* 60dp */"
      android:text="@string/la /* "Cancel" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/h5 /* 20dp */"
      android:paddingHorizontal="@dimen/ls /* 8dp */"
      android:paddingVertical="@dimen/ls /* 8dp */"
      app:d_radius="@dimen/g8 /* 16dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/mc /* 0.5dp */"
      android:background="@color/o3 /* #FFECECEC */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/n4.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="@dimen/lh /* 70dp */"
    android:orientation="vertical"
    android:paddingTop="@dimen/l6 /* 6dp */">
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_avatar"
      android:layout_width="@dimen/kc /* 41dp */"
      android:layout_height="@dimen/kc /* 41dp */"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/av_"
      android:layout_width="@dimen/fp /* 14dp */"
      android:layout_height="@dimen/fp /* 14dp */"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="@id/iv_avatar"
      app:layout_constraintEnd_toEndOf="@id/iv_avatar" />
  <TextView
      android:id="@id/b7u"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:ellipsize="end"
      android:layout_marginLeft="@dimen/en /* 10dp */"
      android:layout_marginRight="@dimen/en /* 10dp */"
      android:singleLine="true"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toStartOf="@id/b78"
      app:layout_constraintStart_toEndOf="@id/iv_avatar"
      app:layout_constraintTop_toTopOf="ani" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/b78"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/ls /* 8dp */"
      android:paddingTop="@dimen/ku /* 5dp */"
      android:paddingRight="@dimen/ls /* 8dp */"
      android:paddingBottom="@dimen/ku /* 5dp */"
      android:visibility="visible"
      android:minWidth="@dimen/l7 /* 60dp */"
      android:text="@string/a4x /* "Invite" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/h5 /* 20dp */"
      android:layout_alignParentEnd="true"
      android:paddingHorizontal="@dimen/ls /* 8dp */"
      android:paddingVertical="@dimen/ku /* 5dp */"
      app:d_radius="@dimen/h5 /* 20dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toStartOf="@id/b7b"
      app:layout_constraintTop_toTopOf="ani"
      app:solidColor="@color/a4m /* #FF7D53FF */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/b7b"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/bo /* #FF15073F */"
      android:gravity="center"
      android:paddingLeft="@dimen/ls /* 8dp */"
      android:paddingTop="@dimen/ku /* 5dp */"
      android:paddingRight="@dimen/ls /* 8dp */"
      android:paddingBottom="@dimen/ku /* 5dp */"
      android:visibility="gone"
      android:minWidth="@dimen/l7 /* 60dp */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/h5 /* 20dp */"
      android:paddingHorizontal="@dimen/ls /* 8dp */"
      android:paddingVertical="@dimen/ku /* 5dp */"
      app:d_radius="@dimen/h5 /* 20dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:solidColor="@color/jm /* #FFF6F5F7 */" />
  <View
      android:id="@id/bez"
      android:layout_width="match_parent"
      android:layout_height="@dimen/mc /* 0.5dp */"
      android:background="@color/o3 /* #FFECECEC */"
      android:layout_marginLeft="@dimen/h5 /* 20dp */"
      android:layout_marginRight="@dimen/h5 /* 20dp */"
      android:layout_marginHorizontal="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/o7.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <View
      android:id="@id/ang"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:background="@color/at /* #99000000 */"
      android:focusable="true"
      android:clickable="true" />
  <FrameLayout
      android:id="@id/ox"
      android:layout_width="match_parent"
      android:layout_height="match_parent">
    <com.juxiao.androidx.widget.DrawableTextView
        android:id="@id/gw"
        android:layout_width="match_parent"
        android:layout_height="@dimen/la /* 64dp */"
        android:layout_gravity="top"
        app:angle="af"
        app:drawableType="a0g"
        app:endColor="@color/a8t /* #00000000 */"
        app:startColor="@color/at /* #99000000 */" />
    <com.juxiao.androidx.widget.DrawableTextView
        android:id="@id/gv"
        android:layout_width="match_parent"
        android:layout_height="@dimen/la /* 64dp */"
        android:layout_gravity="bottom"
        app:angle="g"
        app:drawableType="a0g"
        app:endColor="@color/a8t /* #00000000 */"
        app:startColor="@color/at /* #99000000 */" />
    <FrameLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginStart="@dimen/f5 /* 12dp */"
        android:layout_marginEnd="@dimen/kj /* 44dp */">
      <com.dika.mobile.room.avroom.widget.rank.MarqueeTextView
          android:id="@id/tv_title"
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:textSize="@dimen/f5 /* 12dp */"
          android:textStyle="bold"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:ellipsize="marquee"
          android:layout_gravity="top"
          android:focusable="true"
          android:focusableInTouchMode="true"
          android:layout_marginTop="@dimen/ls /* 8dp */"
          android:text="DIKA"
          android:lines="1"
          android:singleLine="true"
          android:freezesText="true"
          android:marqueeRepeatLimit="-1"
          android:importantForAccessibility="no"
          android:textDirection="locale" />
    </FrameLayout>
    <LinearLayout
        android:id="@id/xu"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:gravity="center"
        android:layout_gravity="center_vertical"
        android:orientation="vertical"
        android:visibility="gone">
      <ImageView
          android:id="@id/ic_hint"
          android:layout_width="@dimen/hu /* 24dp */"
          android:layout_height="@dimen/hu /* 24dp */"
          android:layout_gravity="center"
          android:src="@mipmap/nw" />
      <TextView
          android:id="@id/tv_hint"
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:textSize="@dimen/f5 /* 12dp */"
          android:textColor="@color/hk /* #FFBCB6B4 */"
          android:gravity="center"
          android:layout_marginLeft="@dimen/g8 /* 16dp */"
          android:layout_marginTop="@dimen/ls /* 8dp */"
          android:layout_marginRight="@dimen/g8 /* 16dp */"
          android:text="@string/b11 /* "Video loading timed out. Please disable your proxy settings." */"
          android:layout_marginHorizontal="@dimen/g8 /* 16dp */" />
    </LinearLayout>
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/ls"
        android:layout_width="@dimen/kh /* 42dp */"
        android:layout_height="@dimen/kh /* 42dp */"
        android:layout_gravity="center"
        android:visibility="invisible"
        android:clickable="true" />
    <LinearLayout
        android:id="@id/xc"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_gravity="bottom"
        android:orientation="horizontal"
        android:layout_marginBottom="@dimen/m2 /* 9dp */">
      <com.dika.mobile.room.avroom.widget.movie.YoutubePlayerSeekbar
          android:id="@id/auz"
          android:layout_width="0dp"
          android:layout_height="wrap_content"
          android:layout_gravity="center"
          android:paddingLeft="@dimen/h4 /* 2dp */"
          android:paddingTop="@dimen/l6 /* 6dp */"
          android:paddingRight="@dimen/h4 /* 2dp */"
          android:paddingBottom="@dimen/l6 /* 6dp */"
          android:maxHeight="@dimen/h4 /* 2dp */"
          android:progressDrawable="@drawable/gz"
          android:minHeight="@dimen/h4 /* 2dp */"
          android:layout_weight="1"
          android:paddingHorizontal="@dimen/h4 /* 2dp */"
          android:paddingVertical="@dimen/l6 /* 6dp */" />
      <TextView
          android:id="@id/bas"
          android:layout_width="@dimen/l7 /* 60dp */"
          android:layout_height="@dimen/fy /* 15dp */"
          android:textSize="@dimen/ls /* 8dp */"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:gravity="center_vertical"
          android:layout_gravity="center"
          android:autoSizeTextType="1"
          android:autoSizeStepGranularity="@dimen/h4 /* 2dp */"
          android:autoSizeMinTextSize="@dimen/l6 /* 6dp */"
          android:autoSizeMaxTextSize="@dimen/ls /* 8dp */" />
      <ImageView
          android:id="@id/lq"
          android:layout_width="@dimen/h5 /* 20dp */"
          android:layout_height="@dimen/h5 /* 20dp */"
          android:layout_gravity="center"
          android:padding="@dimen/k9 /* 4dp */"
          android:src="@mipmap/x5"
          android:layout_marginEnd="@dimen/f5 /* 12dp */" />
    </LinearLayout>
    <androidx.appcompat.widget.AppCompatSeekBar
        android:id="@id/bfr"
        style="@style/hz"
        android:layout_width="@dimen/eo /* 100dp */"
        android:layout_height="@dimen/iz /* 30dp */"
        android:layout_gravity="end|bottom"
        android:focusable="true"
        android:visibility="gone"
        android:layout_marginBottom="@dimen/lh /* 70dp */"
        android:maxHeight="@dimen/h4 /* 2dp */"
        android:max="100"
        android:progress="60"
        android:progressDrawable="@drawable/gz"
        android:minHeight="@dimen/h4 /* 2dp */"
        android:thumb="@mipmap/o1"
        android:thumbOffset="0dp"
        android:layout_weight="1"
        android:rotation="270"
        android:layout_marginEnd="-27dp" />
    <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
        android:id="@id/ke"
        android:layout_width="@dimen/h5 /* 20dp */"
        android:layout_height="@dimen/h5 /* 20dp */"
        android:layout_gravity="end|top"
        android:layout_marginTop="@dimen/ls /* 8dp */"
        android:src="@mipmap/ny"
        android:layout_marginEnd="@dimen/f5 /* 12dp */" />
    <com.dika.mobile.ui.widget.OrbitLoadingView
        android:id="@id/a3a"
        android:layout_width="@dimen/lt /* 80dp */"
        android:layout_height="@dimen/lt /* 80dp */"
        android:layout_gravity="center"
        android:visibility="gone"
        app:olv_color="@color/a9t /* #FFFFFFFF */"
        app:olv_size="40dp"
        app:olv_speed="1500" />
  </FrameLayout>
  <com.dika.mobile.room.avroom.widget.movie.YoutubePlayerProgressbar
      android:id="@id/apd"
      android:layout_width="match_parent"
      android:layout_height="@dimen/em /* 1dp */"
      android:layout_gravity="bottom"
      android:alpha="0" />
</FrameLayout>
```

### `res/layout/q8.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
  <com.tongdaxing.erban.libcommon.widget.DrawableView
      android:id="@id/g0"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:alpha="0.3"
      app:d_radius="@dimen/f5 /* 12dp */"
      app:drawableType="a0g"
      app:endColor="@color/f5 /* #FF3356DF */"
      app:layout_constraintBottom_toBottomOf="@id/tv_title"
      app:layout_constraintTop_toTopOf="@id/tv_title"
      app:startColor="@color/ht /* #FFC33D47 */" />
  <TextView
      android:id="@id/tv_title"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:paddingTop="@dimen/k9 /* 4dp */"
      android:paddingBottom="@dimen/k9 /* 4dp */"
      android:layout_marginLeft="@dimen/ls /* 8dp */"
      android:layout_marginRight="@dimen/ls /* 8dp */"
      android:minHeight="@dimen/kh /* 42dp */"
      android:text="@string/do /* "%1$s has initiated a PK.\nLet's join the PK!" */"
      android:layout_marginHorizontal="@dimen/ls /* 8dp */"
      android:paddingVertical="@dimen/k9 /* 4dp */"
      app:layout_constraintEnd_toStartOf="@id/kd"
      app:layout_constraintStart_toEndOf="@id/bdb"
      app:layout_constraintTop_toTopOf="ani" />
  <ImageView
      android:id="@id/bdb"
      android:layout_width="@dimen/ja /* 32dp */"
      android:layout_height="@dimen/ja /* 32dp */"
      android:layout_gravity="center"
      android:scaleType="centerCrop"
      android:layout_marginStart="@dimen/ls /* 8dp */"
      app:layout_constraintBottom_toBottomOf="@id/tv_title"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/tv_title" />
  <ImageView
      android:id="@id/bdf"
      android:layout_width="@dimen/ja /* 32dp */"
      android:layout_height="@dimen/ja /* 32dp */"
      android:layout_gravity="center"
      android:src="@mipmap/xv"
      android:scaleType="centerCrop"
      app:layout_constraintCircle="@id/bdb" />
  <ImageView
      android:id="@id/kd"
      android:layout_width="@dimen/kr /* 48dp */"
      android:layout_height="@dimen/h5 /* 20dp */"
      android:layout_gravity="center"
      android:src="@mipmap/i1"
      android:layout_marginEnd="@dimen/f5 /* 12dp */"
      app:layout_constraintBottom_toBottomOf="@id/tv_title"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="@id/tv_title" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/q9.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:padding="@dimen/ls /* 8dp */">
  <TextView
      android:id="@id/tv_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:text="@string/d3 /* "PK" */"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <TextView
      android:id="@id/ba8"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:layout_marginStart="@dimen/ku /* 5dp */"
      app:layout_constraintBaseline_toBaselineOf="@id/tv_title"
      app:layout_constraintStart_toEndOf="@id/tv_title" />
  <TextView
      android:id="@id/tv_reward_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/li /* #FFFFE181 */"
      android:text="@string/du /* "points+" */"
      android:layout_marginStart="@dimen/ku /* 5dp */"
      app:layout_constraintBaseline_toBaselineOf="@id/tv_title"
      app:layout_constraintStart_toEndOf="@id/ba8" />
  <TextView
      android:id="@id/tv_point"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/li /* #FFFFE181 */"
      app:layout_constraintBaseline_toBaselineOf="@id/tv_title"
      app:layout_constraintStart_toEndOf="@id/tv_reward_title" />
  <ImageView
      android:id="@id/a5n"
      android:layout_width="@dimen/g8 /* 16dp */"
      android:layout_height="@dimen/g8 /* 16dp */"
      android:layout_gravity="center"
      android:src="@mipmap/a6b"
      android:scaleType="centerCrop"
      app:layout_constraintBottom_toBottomOf="@id/adu"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/adu" />
  <com.dika.mobile.room.avroom.widget.audioPk.AudioPkProgressBarLayout
      android:id="@id/adu"
      android:layout_width="@dimen/fd /* 128dp */"
      android:layout_height="@dimen/fy /* 15dp */"
      android:layout_marginTop="@dimen/k9 /* 4dp */"
      android:layout_marginStart="@dimen/ku /* 5dp */"
      app:common_pb_height="15dp"
      app:layout_constraintStart_toEndOf="@id/a5n"
      app:layout_constraintTop_toBottomOf="@id/tv_title"
      app:showNum="true" />
  <ImageView
      android:id="@id/a5m"
      android:layout_width="@dimen/g8 /* 16dp */"
      android:layout_height="@dimen/g8 /* 16dp */"
      android:layout_gravity="center"
      android:src="@mipmap/a6b"
      android:scaleType="centerCrop"
      android:layout_marginStart="@dimen/ku /* 5dp */"
      app:layout_constraintStart_toEndOf="@id/adu"
      app:layout_constraintTop_toTopOf="@id/a5n" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/q_.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="vertical">
  <com.tongdaxing.erban.libcommon.widget.EmojiNickNameView
      android:id="@id/tv_nick"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/yl /* 14sp */"
      android:textStyle="bold"
      android:textColor="@color/a4m /* #FF7D53FF */"
      android:paddingLeft="@dimen/ls /* 8dp */"
      android:paddingRight="@dimen/ls /* 8dp */"
      android:lineSpacingExtra="@dimen/em /* 1dp */"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/ls /* 8dp */" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/a_e"
      android:layout_width="@dimen/eo /* 100dp */"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/k9 /* 4dp */" />
</LinearLayout>
```

### `res/layout/qa.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:background="@mipmap/d_"
    android:paddingLeft="@dimen/en /* 10dp */"
    android:paddingRight="@dimen/en /* 10dp */"
    android:paddingHorizontal="@dimen/en /* 10dp */">
  <TextView
      android:id="@id/tv_content"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:textSize="@dimen/f5 /* 12dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:paddingTop="@dimen/en /* 10dp */"
      android:paddingBottom="@dimen/en /* 10dp */"
      android:text="1111111111111111111"
      android:layout_marginEnd="@dimen/lm /* 75dp */"
      android:paddingVertical="@dimen/en /* 10dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <ImageView
      android:id="@id/icon"
      android:layout_width="@dimen/lc /* 66dp */"
      android:layout_height="@dimen/lc /* 66dp */"
      android:layout_marginTop="@dimen/h4 /* 2dp */"
      android:layout_marginBottom="@dimen/h4 /* 2dp */"
      android:src="@mipmap/a10"
      android:layout_marginVertical="@dimen/h4 /* 2dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/qb.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<com.juxiao.androidx.widget.EmojiTextView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/tv_content"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:textSize="@dimen/yk /* 12sp */"
    android:textStyle="bold"
    android:textColor="@color/hb /* #FFFFA8A8 */"
    android:padding="@dimen/ls /* 8dp */"
    android:lineSpacingExtra="@dimen/em /* 1dp */"
    android:textDirection="locale" />
```

### `res/layout/qc.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="vertical">
  <com.tongdaxing.erban.libcommon.widget.EmojiNickNameView
      android:id="@id/tv_nick"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/yl /* 14sp */"
      android:textStyle="bold"
      android:textColor="@color/a4m /* #FF7D53FF */"
      android:paddingLeft="@dimen/ls /* 8dp */"
      android:paddingRight="@dimen/ls /* 8dp */"
      android:lineSpacingExtra="@dimen/em /* 1dp */"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/ls /* 8dp */" />
  <FrameLayout
      android:id="@id/v0"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:orientation="horizontal">
    <LinearLayout
        android:id="@id/xg"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:gravity="center"
        android:orientation="vertical"
        android:background="@drawable/d5"
        android:minHeight="@dimen/ju /* 36dp */"
        android:layout_marginEnd="@dimen/h5 /* 20dp */">
      <com.juxiao.androidx.widget.EmojiTextView
          android:id="@id/tv_content"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/yl /* 14sp */"
          android:textStyle="bold"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:layout_gravity="start|center_vertical"
          android:lineSpacingExtra="@dimen/em /* 1dp */" />
      <View
          android:id="@id/line"
          android:layout_width="match_parent"
          android:layout_height="@dimen/em /* 1dp */"
          android:background="@color/a9t /* #FFFFFFFF */"
          android:visibility="gone"
          android:layout_marginTop="@dimen/ku /* 5dp */"
          android:alpha="0.3" />
      <com.juxiao.androidx.widget.EmojiTextView
          android:id="@id/b4l"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/yl /* 14sp */"
          android:textStyle="bold"
          android:textColor="@color/a9t /* #FFFFFFFF */"
          android:layout_gravity="start|center_vertical"
          android:visibility="gone"
          android:layout_marginTop="@dimen/ku /* 5dp */"
          android:lineSpacingExtra="@dimen/em /* 1dp */" />
    </LinearLayout>
    <ImageView
        android:id="@id/ack"
        android:layout_width="@dimen/h5 /* 20dp */"
        android:layout_height="@dimen/h5 /* 20dp */"
        android:layout_gravity="end|bottom"
        android:visibility="visible"
        android:src="@mipmap/uv" />
    <ProgressBar
        android:id="@id/b2f"
        style="@style/a49"
        android:layout_width="@dimen/h5 /* 20dp */"
        android:layout_height="@dimen/h5 /* 20dp */"
        android:layout_gravity="end|bottom"
        android:padding="@dimen/iy /* 3dp */"
        android:visibility="gone"
        android:layout_centerInParent="true" />
  </FrameLayout>
</LinearLayout>
```

### `res/layout/qm.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:paddingLeft="@dimen/h5 /* 20dp */"
    android:paddingTop="@dimen/l6 /* 6dp */"
    android:paddingRight="@dimen/h5 /* 20dp */"
    android:paddingBottom="@dimen/l6 /* 6dp */"
    android:paddingHorizontal="@dimen/h5 /* 20dp */"
    android:paddingVertical="@dimen/l6 /* 6dp */">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/acv"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:background="@drawable/se"
      android:scaleType="fitXY"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintDimensionRatio="335:72"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <com.dika.mobile.ui.widget.WearPreviewView
      android:id="@id/iv_avatar"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:layout_marginStart="@dimen/l6 /* 6dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintDimensionRatio="1:1"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/tv_nick"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textStyle="bold"
      android:textColor="@color/a8u /* #FF15073F */"
      android:ellipsize="end"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/ku /* 5dp */"
      android:layout_marginEnd="@dimen/eo /* 100dp */"
      app:layout_constraintBottom_toTopOf="@id/y2"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/iv_avatar"
      app:layout_constraintTop_toTopOf="@id/iv_avatar"
      app:layout_constraintVertical_chainStyle="ane" />
  <androidx.constraintlayout.widget.ConstraintLayout
      android:id="@id/y2"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginStart="@dimen/ku /* 5dp */"
      app:layout_constraintBottom_toBottomOf="@id/iv_avatar"
      app:layout_constraintStart_toEndOf="@id/iv_avatar"
      app:layout_constraintTop_toBottomOf="@id/tv_nick">
    <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
        android:id="@id/a_r"
        android:layout_width="@dimen/gm /* 18dp */"
        android:layout_height="@dimen/gm /* 18dp */"
        android:visibility="gone"
        android:src="@mipmap/i0"
        app:layout_constraintBottom_toBottomOf="ani"
        app:layout_constraintStart_toStartOf="ani"
        app:layout_constraintTop_toTopOf="ani" />
    <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
        android:id="@id/iv_user_level"
        android:layout_width="@dimen/ha /* 21dp */"
        android:layout_height="@dimen/ha /* 21dp */"
        android:visibility="gone"
        android:layout_marginTop="@dimen/h4 /* 2dp */"
        android:contentDescription="@null"
        android:layout_marginStart="@dimen/k9 /* 4dp */"
        app:layout_constraintBottom_toBottomOf="ani"
        app:layout_constraintStart_toEndOf="@id/a_r"
        app:layout_constraintTop_toTopOf="ani"
        app:layout_goneMarginStart="@dimen/el /* 0dp */" />
  </androidx.constraintlayout.widget.ConstraintLayout>
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/acu"
      android:layout_width="@dimen/kh /* 42dp */"
      android:layout_height="@dimen/gm /* 18dp */"
      android:visibility="gone"
      android:layout_marginTop="@dimen/h4 /* 2dp */"
      android:layout_marginEnd="@dimen/h4 /* 2dp */"
      app:layout_constraintEnd_toEndOf="@id/acv"
      app:layout_constraintTop_toTopOf="ani" />
  <View
      android:id="@id/bej"
      android:layout_width="match_parent"
      android:layout_height="@dimen/mc /* 0.5dp */"
      android:background="#ffececec"
      android:visibility="gone"
      app:layout_constraintBottom_toBottomOf="ani" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/qn.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.AppCompatTextView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:textSize="@dimen/f5 /* 12dp */"
    android:textColor="@color/a8v /* #FF8E899A */"
    android:gravity="center_horizontal"
    android:layout_marginTop="@dimen/f5 /* 12dp */"
    android:layout_marginBottom="@dimen/h5 /* 20dp */"
    android:text="@string/aid /* "No data" */"
    android:drawablePadding="@dimen/f5 /* 12dp */"
    android:textDirection="locale"
    app:drawableTopCompat="@mipmap/a0q" />
```

### `res/layout/qo.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.AppCompatTextView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/b4o"
    android:layout_width="match_parent"
    android:layout_height="@dimen/l0 /* 54dp */"
    android:textSize="@dimen/fp /* 14dp */"
    android:textStyle="bold"
    android:textColor="@color/a8u /* #FF15073F */"
    android:gravity="center_vertical"
    android:paddingLeft="@dimen/h5 /* 20dp */"
    android:paddingRight="@dimen/h5 /* 20dp */"
    android:textDirection="locale"
    android:paddingHorizontal="@dimen/h5 /* 20dp */" />
```

### `res/layout/qp.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.AppCompatTextView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="@dimen/eo /* 100dp */"
    android:textSize="@dimen/f5 /* 12dp */"
    android:textColor="@color/a8v /* #FF8E899A */"
    android:gravity="center_horizontal"
    android:layout_marginTop="@dimen/f5 /* 12dp */"
    android:layout_marginBottom="@dimen/h5 /* 20dp */"
    android:text="@string/x5 /* "Get one!" */"
    android:drawablePadding="@dimen/f5 /* 12dp */"
    android:textDirection="locale"
    app:drawableTopCompat="@mipmap/pj" />
```

### `res/layout/qq.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="@dimen/kv /* 50dp */">
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b4o"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textStyle="bold"
      android:textColor="@color/a8u /* #FF15073F */"
      android:layout_gravity="start|center_vertical"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/h5 /* 20dp */" />
  <TextView
      android:id="@id/b40"
      android:layout_width="@dimen/f0 /* 112dp */"
      android:layout_height="@dimen/hu /* 24dp */"
      android:textSize="@dimen/fp /* 14dp */"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="end|center_vertical"
      android:layout_gravity="end|center_vertical"
      android:background="@drawable/er"
      android:text="@string/go /* "Become VIP" */"
      android:drawableEnd="@drawable/fh"
      android:layout_marginEnd="@dimen/fy /* 15dp */" />
</FrameLayout>
```

### `res/layout/qr.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="@dimen/lt /* 80dp */"
    android:orientation="horizontal">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/a5o"
      android:layout_width="@dimen/kv /* 50dp */"
      android:layout_height="@dimen/kv /* 50dp */"
      android:layout_marginStart="@dimen/fy /* 15dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/bc1"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fy /* 15dp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:ellipsize="end"
      android:layout_marginLeft="@dimen/fy /* 15dp */"
      android:layout_marginRight="@dimen/fy /* 15dp */"
      android:singleLine="true"
      android:layout_marginHorizontal="@dimen/fy /* 15dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toStartOf="@id/arc"
      app:layout_constraintStart_toEndOf="@id/a5o"
      app:layout_constraintTop_toTopOf="ani" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/arc"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/ff /* 13dp */"
      android:textColor="@color/a4m /* #FF7D53FF */"
      android:gravity="center"
      android:paddingLeft="@dimen/h5 /* 20dp */"
      android:paddingTop="@dimen/l6 /* 6dp */"
      android:paddingRight="@dimen/h5 /* 20dp */"
      android:paddingBottom="@dimen/l6 /* 6dp */"
      android:text="@string/av6 /* "Remove" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/fy /* 15dp */"
      android:paddingHorizontal="@dimen/h5 /* 20dp */"
      android:paddingVertical="@dimen/l6 /* 6dp */"
      app:d_radius="@dimen/ig /* 27dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:strikeColor="@color/a4m /* #FF7D53FF */"
      app:strikeWidth="1dp" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/qt.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="@dimen/lt /* 80dp */"
    android:orientation="horizontal"
    android:background="@color/a9t /* #FFFFFFFF */">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/eb"
      android:layout_width="@dimen/kr /* 48dp */"
      android:layout_height="@dimen/kr /* 48dp */"
      android:src="@mipmap/a6b"
      android:scaleType="fitXY"
      android:layout_marginStart="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/all"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/zi /* 16sp */"
      android:textColor="@color/a8u /* #FF15073F */"
      android:ellipsize="end"
      android:layout_marginLeft="@dimen/g8 /* 16dp */"
      android:layout_marginTop="@dimen/h4 /* 2dp */"
      android:layout_marginRight="@dimen/g8 /* 16dp */"
      android:lines="1"
      android:singleLine="true"
      android:layout_marginHorizontal="@dimen/g8 /* 16dp */"
      app:layout_constraintEnd_toStartOf="@id/ard"
      app:layout_constraintStart_toEndOf="@id/eb"
      app:layout_constraintTop_toTopOf="@id/eb" />
  <com.dika.mobile.ui.widget.PrettyIDView
      android:id="@id/b71"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/f5 /* 12dp */"
      android:ellipsize="marquee"
      android:gravity="center"
      android:layout_marginTop="@dimen/k9 /* 4dp */"
      android:singleLine="true"
      android:marqueeRepeatLimit="-1"
      app:layout_constraintEnd_toStartOf="@id/iv_user_level"
      app:layout_constraintHorizontal_bias="0"
      app:layout_constraintHorizontal_chainStyle="ane"
      app:layout_constraintStart_toStartOf="@id/all"
      app:layout_constraintTop_toBottomOf="@id/all"
      app:layout_constraintWidth_max="bgo"
      app:piv_noLevelColor="@color/nm /* #FFADADAD */" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_user_level"
      android:layout_width="@dimen/ha /* 21dp */"
      android:layout_height="@dimen/ha /* 21dp */"
      android:visibility="gone"
      android:layout_marginTop="@dimen/h4 /* 2dp */"
      android:scaleType="fitXY"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/k9 /* 4dp */"
      android:layout_marginEnd="@dimen/g8 /* 16dp */"
      app:layout_constraintBottom_toBottomOf="@id/b71"
      app:layout_constraintEnd_toStartOf="@id/ard"
      app:layout_constraintStart_toEndOf="@id/b71"
      app:layout_constraintTop_toTopOf="@id/b71"
      app:layout_goneMarginStart="@dimen/h5 /* 20dp */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/ard"
      android:layout_width="@dimen/m8 /* 95dp */"
      android:layout_height="@dimen/io /* 28dp */"
      android:textColor="@color/a4m /* #FF7D53FF */"
      android:gravity="center"
      android:scaleType="center"
      android:text="@string/av6 /* "Remove" */"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/g8 /* 16dp */"
      android:layout_alignParentEnd="true"
      app:d_radius="@dimen/fp /* 14dp */"
      app:drawableType="avb"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintTop_toTopOf="ani"
      app:strikeColor="@color/a4m /* #FF7D53FF */"
      app:strikeWidth="@dimen/em /* 1dp */" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/em /* 1dp */"
      android:background="@color/di /* #FFF6F6F6 */"
      android:layout_marginStart="@dimen/m1 /* 88dp */"
      android:layout_marginEnd="@dimen/h5 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="ani" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/vn.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/a6i"
    android:layout_width="match_parent"
    android:layout_height="@dimen/kh /* 42dp */"
    android:gravity="center"
    android:paddingLeft="@dimen/ls /* 8dp */"
    android:paddingTop="@dimen/h4 /* 2dp */"
    android:paddingRight="@dimen/ls /* 8dp */"
    android:paddingBottom="@dimen/h4 /* 2dp */"
    android:paddingHorizontal="@dimen/ls /* 8dp */"
    android:paddingVertical="@dimen/h4 /* 2dp */">
  <ImageView
      android:id="@id/beq"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginBottom="-2dp"
      android:src="@mipmap/a55"
      app:layout_constraintBottom_toBottomOf="@id/b8c"
      app:layout_constraintEnd_toEndOf="@id/b8c"
      app:layout_constraintStart_toStartOf="@id/b8c"
      app:tint="@color/d5 /* #FFAB92F7 */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/b8c"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/g8 /* 16dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginTop="@dimen/em /* 1dp */"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/wu.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="@dimen/k_ /* 40dp */"
    android:layout_height="@dimen/k_ /* 40dp */">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/eb"
      android:layout_width="@dimen/iz /* 30dp */"
      android:layout_height="@dimen/iz /* 30dp */"
      android:layout_gravity="center" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/a7h"
      android:layout_width="@dimen/gg /* 17dp */"
      android:layout_height="@dimen/fy /* 15dp */"
      android:layout_gravity="left"
      android:visibility="gone"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/ku /* 5dp */" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/a_a"
      android:layout_width="@dimen/k_ /* 40dp */"
      android:layout_height="@dimen/k_ /* 40dp */"
      android:layout_gravity="center"
      android:visibility="gone" />
</FrameLayout>
```

### `res/layout/x2.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
  <com.juxiao.androidx.widget.DrawableTextView
      android:layout_width="match_parent"
      android:layout_height="@dimen/f5 /* 12dp */"
      android:layout_marginTop="@dimen/i1 /* 25dp */"
      android:contentDescription="@null"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/a7p"
      app:leftTopRadius="@dimen/f5 /* 12dp */"
      app:rightTopRadius="@dimen/f5 /* 12dp */"
      app:solidColor="@color/a9t /* #FFFFFFFF */" />
  <androidx.legacy.widget.Space
      android:id="@id/awc"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toStartOf="@id/awd"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/a7m"
      android:layout_width="@dimen/l5 /* 59dp */"
      android:layout_height="@dimen/l5 /* 59dp */"
      android:layout_gravity="center"
      android:layout_marginTop="@dimen/l6 /* 6dp */"
      android:src="@mipmap/a6b"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="@id/iv_first_headwear"
      app:layout_constraintEnd_toEndOf="@id/iv_first_headwear"
      app:layout_constraintStart_toStartOf="@id/iv_first_headwear"
      app:layout_constraintTop_toTopOf="@id/iv_first_headwear" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_first_headwear"
      android:layout_width="@dimen/fh /* 131dp */"
      android:layout_height="@dimen/ly /* 85dp */"
      android:layout_gravity="center"
      android:src="@mipmap/fq"
      android:contentDescription="@null"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="ani" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/a7n"
      android:layout_width="@dimen/gm /* 18dp */"
      android:layout_height="@dimen/gm /* 18dp */"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/h4 /* 2dp */"
      app:layout_constraintBottom_toBottomOf="@id/a7o"
      app:layout_constraintEnd_toStartOf="@id/a7o"
      app:layout_constraintHorizontal_chainStyle="ane"
      app:layout_constraintStart_toEndOf="@id/awc"
      app:layout_constraintTop_toTopOf="@id/a7o" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/a7o"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:gravity="start"
      android:layout_marginTop="@dimen/fp /* 14dp */"
      android:maxWidth="@dimen/eo /* 100dp */"
      android:singleLine="true"
      android:textDirection="locale"
      app:layout_constraintEnd_toStartOf="@id/awd"
      app:layout_constraintStart_toEndOf="@id/a7n"
      app:layout_constraintTop_toBottomOf="@id/iv_first_headwear" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/a7q"
      android:layout_width="@dimen/ha /* 21dp */"
      android:layout_height="@dimen/ha /* 21dp */"
      android:visibility="gone"
      android:layout_marginTop="@dimen/lg /* 7dp */"
      android:scaleType="centerCrop"
      android:contentDescription="@string/t7"
      app:layout_constraintEnd_toStartOf="@id/awd"
      app:layout_constraintHorizontal_chainStyle="ane"
      app:layout_constraintStart_toEndOf="@id/awc"
      app:layout_constraintTop_toBottomOf="@id/a7o" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/a7p"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:paddingLeft="@dimen/en /* 10dp */"
      android:paddingTop="@dimen/k9 /* 4dp */"
      android:paddingRight="@dimen/en /* 10dp */"
      android:paddingBottom="@dimen/k9 /* 4dp */"
      android:layout_marginTop="@dimen/lg /* 7dp */"
      android:drawablePadding="@dimen/k9 /* 4dp */"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/en /* 10dp */"
      android:paddingVertical="@dimen/k9 /* 4dp */"
      app:d_radius="@dimen/h5 /* 20dp */"
      app:drawableStartCompat="@mipmap/a68"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="@id/a7m"
      app:layout_constraintStart_toStartOf="@id/a7m"
      app:layout_constraintTop_toBottomOf="@id/a7q"
      app:solidColor="#26ffffff" />
  <androidx.legacy.widget.Space
      android:id="@id/awd"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:layout_constraintBottom_toBottomOf="ani"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/awc"
      app:layout_constraintTop_toTopOf="ani" />
  <androidx.constraintlayout.widget.Group
      android:id="@id/a0w"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      app:constraint_referenced_ids="item_header_second_avatar_civ, iv_second_headwear, item_header_second_gender, item_header_second_name_tv, item_header_second_user_level_view, item_header_second_num_tv" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/item_header_second_avatar_civ"
      android:layout_width="@dimen/kz /* 53dp */"
      android:layout_height="@dimen/kz /* 53dp */"
      android:layout_gravity="center"
      android:layout_marginTop="@dimen/em /* 1dp */"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="@id/iv_second_headwear"
      app:layout_constraintEnd_toEndOf="@id/iv_second_headwear"
      app:layout_constraintStart_toStartOf="@id/iv_second_headwear"
      app:layout_constraintTop_toTopOf="@id/iv_second_headwear" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_second_headwear"
      android:layout_width="@dimen/eq /* 102dp */"
      android:layout_height="@dimen/ln /* 76dp */"
      android:layout_marginTop="@dimen/h5 /* 20dp */"
      android:src="@mipmap/fr"
      android:contentDescription="@null"
      app:layout_constraintEnd_toStartOf="@id/awc"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/iv_first_headwear" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/item_header_second_gender"
      android:layout_width="@dimen/fy /* 15dp */"
      android:layout_height="@dimen/fp /* 14dp */"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/h4 /* 2dp */"
      app:layout_constraintBottom_toBottomOf="@id/item_header_second_name_tv"
      app:layout_constraintEnd_toStartOf="@id/item_header_second_name_tv"
      app:layout_constraintHorizontal_chainStyle="ane"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toTopOf="@id/item_header_second_name_tv" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/item_header_second_name_tv"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:layout_marginTop="@dimen/iy /* 3dp */"
      android:maxWidth="@dimen/eo /* 100dp */"
      android:singleLine="true"
      android:textDirection="locale"
      app:layout_constraintBaseline_toBaselineOf="@id/a7o"
      app:layout_constraintEnd_toStartOf="@id/awc"
      app:layout_constraintStart_toEndOf="@id/item_header_second_gender" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/item_header_second_user_level_view"
      android:layout_width="@dimen/ha /* 21dp */"
      android:layout_height="@dimen/ha /* 21dp */"
      android:visibility="gone"
      android:layout_marginTop="@dimen/lg /* 7dp */"
      android:scaleType="centerCrop"
      android:contentDescription="@string/t7"
      app:layout_constraintEnd_toStartOf="@id/awc"
      app:layout_constraintStart_toStartOf="ani"
      app:layout_constraintTop_toBottomOf="@id/item_header_second_name_tv" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/item_header_second_num_tv"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:paddingLeft="@dimen/en /* 10dp */"
      android:paddingTop="@dimen/k9 /* 4dp */"
      android:paddingRight="@dimen/en /* 10dp */"
      android:paddingBottom="@dimen/k9 /* 4dp */"
      android:layout_marginTop="@dimen/lg /* 7dp */"
      android:drawablePadding="@dimen/k9 /* 4dp */"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/en /* 10dp */"
      android:paddingVertical="@dimen/k9 /* 4dp */"
      app:d_radius="@dimen/h5 /* 20dp */"
      app:drawableStartCompat="@mipmap/a68"
      app:drawableType="avb"
      app:layout_constraintEnd_toEndOf="@id/item_header_second_avatar_civ"
      app:layout_constraintStart_toStartOf="@id/item_header_second_avatar_civ"
      app:layout_constraintTop_toBottomOf="@id/item_header_second_user_level_view"
      app:solidColor="#26ffffff" />
  <androidx.constraintlayout.widget.Group
      android:id="@id/a0z"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      app:constraint_referenced_ids="item_header_third_avatar_civ, iv_third_headwear, item_header_third_gender, item_header_third_name_tv, item_header_third_user_level_view, item_header_third_num_tv" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/item_header_third_avatar_civ"
      android:layout_width="@dimen/kx /* 51dp */"
      android:layout_height="@dimen/kx /* 51dp */"
      android:layout_gravity="center"
      android:layout_marginTop="@dimen/h4 /* 2dp */"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="@id/iv_third_headwear"
      app:layout_constraintEnd_toEndOf="@id/iv_third_headwear"
      app:layout_constraintStart_toStartOf="@id/iv_third_headwear"
      app:layout_constraintTop_toTopOf="@id/iv_third_headwear" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_third_headwear"
      android:layout_width="@dimen/m5 /* 92dp */"
      android:layout_height="@dimen/lh /* 70dp */"
      android:layout_marginTop="@dimen/hg /* 22dp */"
      android:src="@mipmap/fs"
      android:contentDescription="@null"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/awd"
      app:layout_constraintTop_toTopOf="@id/iv_first_headwear" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/item_header_third_gender"
      android:layout_width="@dimen/fy /* 15dp */"
      android:layout_height="@dimen/fp /* 14dp */"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/h4 /* 2dp */"
      app:layout_constraintBottom_toBottomOf="@id/item_header_third_name_tv"
      app:layout_constraintEnd_toStartOf="@id/item_header_third_name_tv"
      app:layout_constraintHorizontal_chainStyle="ane"
      app:layout_constraintStart_toEndOf="@id/awd"
      app:layout_constraintTop_toTopOf="@id/item_header_third_name_tv" />
  <com.tongdaxing.erban.libcommon.widget.NickNameView
      android:id="@id/item_header_third_name_tv"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/fp /* 14dp */"
      android:textStyle="bold"
      android:textColor="@color/a9t /* #FFFFFFFF */"
      android:layout_marginTop="@dimen/l6 /* 6dp */"
      android:maxWidth="@dimen/eo /* 100dp */"
      android:singleLine="true"
      android:textDirection="locale"
      app:layout_constraintBaseline_toBaselineOf="@id/a7o"
      app:layout_constraintEnd_toEndOf="ani"
      app:layout_constraintStart_toEndOf="@id/item_header_third_gender" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/item_header_third_user_level_view"
      android:layout_width="@dimen/ha /* 21dp */"
      android:layout_height="@dimen/ha /* 21dp */"
      android:visibility="gone"
      a
```
