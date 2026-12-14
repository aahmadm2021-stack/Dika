package com.tongdaxing.xchat_core;

import android.text.TextUtils;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.bumptech.glide.AbstractC١٤١٧;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.tencent.mmkv.MMKV;
import com.tongdaxing.xchat_core.auth.AccountInfo;
import com.tongdaxing.xchat_core.auth.FirebaseAuthInfo;
import com.tongdaxing.xchat_core.auth.TicketInfo;
import com.tongdaxing.xchat_core.bean.KoomMonitorInfo;
import com.tongdaxing.xchat_core.bean.VideoRoomTagInfo;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.gift.GiftListInfo;
import com.tongdaxing.xchat_core.bean.home.ContinentsInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.home.FilterResInfo;
import com.tongdaxing.xchat_core.bean.home.StickerResInfo;
import com.tongdaxing.xchat_core.bean.initial.ClientConfigure;
import com.tongdaxing.xchat_core.bean.initial.InitInfo;
import com.tongdaxing.xchat_core.bean.initial.UserClientConfigure;
import com.tongdaxing.xchat_core.bean.room.VideoWaterMarkInfo;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkAutoMatchCacheBean;
import com.tongdaxing.xchat_core.bean.room.biunique.CallMatchPoolDetailInfo;
import com.tongdaxing.xchat_core.bean.room.faceu.FaceUnityConfigure;
import com.tongdaxing.xchat_core.bean.room.game.BaiShunGameConf;
import com.tongdaxing.xchat_core.bean.room.game.GameCocosConfigInfo;
import com.tongdaxing.xchat_core.bean.room.music.RoomModeMusicBean;
import com.tongdaxing.xchat_core.bean.room.settings.AudienceRoomConfig;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateConfig;
import com.tongdaxing.xchat_core.constant.EnvInfo;
import com.tongdaxing.xchat_core.constant.UriSetting;
import com.tongdaxing.xchat_core.pay.bean.FirstChargeActiveInfo;
import com.tongdaxing.xchat_core.resource.ClientResourceAllBean;
import com.tongdaxing.xchat_framework.util.util.JavaUtil;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.tongdaxing.xchat_framework.util.util.VersionUtil;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

public class DemoCache {
    private static final String KEY_ACCOUNT_INFO = "AccountInfo";
    private static final String KEY_AGORA_BUNDLE_PATH = "KEY_AGORA_BUNDLE_PATH";
    private static final String KEY_AI_FACE_PROCESSOR_PATH = "KEY_AI_FACE_PROCESSOR_PATH";
    private static final String KEY_AI_FACE_PROCESSOR_SUCCESS = "KEY_AI_FACE_PROCESSOR_SUCCESS";
    private static final String KEY_AUDIO_PK_MATCH_ROOM_BEAN = "AudioPKMatchRoomBean";
    private static final String KEY_BAISHUN_GAME_CONFIG = "KEY_BAISHUN_GAME_CONFIG";
    private static final String KEY_CALL_MATCH_POOL_DETAIL_INFO = "KEY_CALL_MATCH_POOL_DETAIL_INFO";
    private static final String KEY_CLEAR_SCREEN = "firstClearScreen";
    private static final String KEY_CLIENT_CONFIGURE = "ClientConfigure";
    private static final String KEY_CONTINENTS_LIST = "continentsList";
    private static final String KEY_DEBUG_ENV = "KEY_DEBUG_ENV";
    private static final String KEY_DRESS_THEME = "key_dress_theme";
    private static final String KEY_FACEUNITY_CONFIGURE = "FaceUnityConfigure";
    private static final String KEY_FACE_BEAUTIFICATION_PATH = "KEY_FACE_BEAUTIFICATION_PATH";
    private static final String KEY_FACE_BEAUTIFICATION_SUCCESS = "KEY_FACE_BEAUTIFICATION_SUCCESS";
    private static final String KEY_FACE_BEAUTY_STICKER_NOT_NEW = "FaceBeautyStickerNotNew";
    private static final String KEY_FACE_BEAUTY_STICKER_TIME = "FaceBeautyStickerTime";
    private static final String KEY_FACE_LIST_INFO = "FaceListInfo";
    private static final String KEY_FIREBASE_AUTH_INFO_LIST = "KEY_FIREBASE_AUTH_INFO_LIST";
    private static final String KEY_FIRST_CHARGE_ACTIVE_INFO = "firstChargeActiveInfo";
    private static final String KEY_GAME_COCOS_CONFIG = "GameCocosConfig";
    private static final String KEY_GIFT_EFFECTIVE_THRESHOLD = "GiftEffectiveThreshold";
    private static final String KEY_GIFT_LIST_INFO = "GiftListInfo";
    private static final String KEY_GIFT_TAB_LIST = "GiftTabList";
    private static final String KEY_HAS_CHECK_AD_BANNER = "hasCheckAdBanner";
    private static final String KEY_HAS_CLICK_30_MIC = "KEY_HAS_CLICK_30_MIC";
    private static final String KEY_HAS_CLICK_ROOM_MALL = "KEY_HAS_CLICK_ROOM_MALL";
    private static final String KEY_HAS_CLICK_USER_VISITORS = "hasClickUserVisitors";
    private static final String KEY_HAS_SHOW_BIUNIQUE_DIALOG = "hasShowBiuniqueDialog";
    private static final String KEY_HAS_SHOW_BIUNIQUE_GUIDE = "hasShowBiuniqueGuide";
    private static final String KEY_HAS_SHOW_MONTH_FIRST_CHARGE_DETAIL = "hasShowMonthFirstChargeDetail";
    private static final String KEY_HAS_SHOW_NEWBIE_FIRST_CHARGE_DETAIL = "hasShowNewbieFirstChargeDetail";
    private static final String KEY_HAS_SHOW_VIDEO_LIVE_ANI = "hasShowVideoLiveAni";
    private static final String KEY_HIDE_RISK_CONTENT = "KEY_HIDE_RISK_CONTENT";
    private static final String KEY_HOME_POPULAR_TAG = "KEY_HOME_POPULAR_TAG";
    private static final String KEY_HOME_ROOM_TAG = "homeRoomTags";
    private static final String KEY_INIT_COUNTRY_LIST_INFO = "InitCountryListInfo";
    private static final String KEY_INIT_COUNTRY_VERSION_INFO = "InitCountryVersionInfo";
    private static final String KEY_INIT_DATE = "InitInfo";
    private static final String KEY_INIT_DATE_SAVE_TIME = "InitInfoSavingTime";
    private static final String KEY_INIT_DATE_SPLASH_PICTURE = "InitInfoSplashPicture";
    private static final String KEY_INIT_TURING = "KEY_INIT_TURING";
    private static final String KEY_IS_FIRST_CHARGE = "isFirstCharge";
    private static final String KEY_KOOM_MONITOR_INFO = "KEY_KOOM_MONITOR_INFO";
    private static final String KEY_LOGIN_PHONE = "KEY_LOGIN_PHONE";
    private static final String KEY_NIM_LOGININFO = "KEY_NIM_LOGININFO";
    private static final String KEY_ONLINE_ASSETS_JSON = "KEY_ONLINE_ASSETS_JSON";
    private static final String KEY_PACKAGE_GIFT_LIST_INFO = "PackageGiftListInfo";
    private static final String KEY_PIP_PERMISSION_REQUEST_COUNT = "KEY_PIP_PERMISSION_REQUEST_COUNT";
    private static final String KEY_PREVIEW_THEME = "key_preview_theme";
    private static final String KEY_RELOAD_COUNTRY = "KEY_RELOAD_COUNTRY_1";
    private static final String KEY_ROOM_AUDIENCE_CONFIG = "roomAudienceConfig";
    private static final String KEY_ROOM_FILTER_LIST = "roomFilterList";
    private static final String KEY_ROOM_GAME_TURNTABLE_CONFIG = "roomGameTurntableConfig";
    private static final String KEY_ROOM_MODE_MUSIC = "RoomModeMusic";
    private static final String KEY_ROOM_PUBLIC_GIFT_INFO = "KEY_ROOM_PUBLIC_GIFT_INFO";
    private static final String KEY_ROOM_STICKER_LIST = "roomStickerList";
    private static final String KEY_ROOM_STICKER_VERSION = "roomStickerVersion";
    private static final String KEY_SELECT_COUNTRY_INFO = "selectCountryInfo";
    private static final String KEY_SPLASH_COUNT = "KEY_SPLASH_COUNT";
    private static final String KEY_THEME = "key_theme";
    private static final String KEY_TICKET_INFO = "TicketInfo";
    private static final String KEY_USER_CLIENT_CONFIGURE = "UserClientConfigure";
    private static final String KEY_VIDEO_WATER_MARK_INFO = "KEY_VIDEO_WATER_MARK_INFO";
    private static final String KEY_YOUTUBE_PLAYER_VOLUME = "KEY_YOUTUBE_PLAYER_VOLUME";
    private static final String RECORDING_VOLUME = "recordingVolume";
    private static final String VOLUME = "volume";

    public static void clearFaceBeautyStickerTime() {
        Intrinsics.checkNotNullParameter(KEY_FACE_BEAUTY_STICKER_TIME, "key");
        MMKV.रझॵऋ(AbstractC١٤١٧.f٤٠٥٨).ळउॷठ(0L, KEY_FACE_BEAUTY_STICKER_TIME);
    }

    public static void clearVideoWaterMarkInfo() {
        AbstractC١٤١٧.m٣٨٥٣(KEY_VIDEO_WATER_MARK_INFO);
    }

    public static void click30Mic() {
        AbstractC١٤١٧.m٣٨٧٩(KEY_HAS_CLICK_30_MIC, true);
    }

    public static void clickRoomMall() {
        AbstractC١٤١٧.m٣٨٧٩(KEY_HAS_CLICK_ROOM_MALL, true);
    }

    public static void clickUserVisitors() {
        AbstractC١٤١٧.m٣٨٧٩(KEY_HAS_CLICK_USER_VISITORS, true);
    }

    public static AudioPkAutoMatchCacheBean getAudioPkRoomBean() {
        return (AudioPkAutoMatchCacheBean) AbstractC١٤١٧.m٣٨٦٢(AudioPkAutoMatchCacheBean.class, KEY_AUDIO_PK_MATCH_ROOM_BEAN);
    }

    public static String getAudioPkRoomId() {
        AudioPkAutoMatchCacheBean audioPkRoomBean = getAudioPkRoomBean();
        return (audioPkRoomBean == null || TextUtils.isEmpty(audioPkRoomBean.getRoomId())) ? "" : audioPkRoomBean.getRoomId();
    }

    public static String getCacheOrderNum(long j, String str) {
        return AbstractC١٤١٧.m٣٨٦٦(j + "_" + str, "");
    }

    public static boolean getDebugBoolKey(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        return MMKV.रझॵऋ(AbstractC١٤١٧.f٤٠٥٨).ओथऱछ(str, false);
    }

    public static GameCocosConfigInfo getGameCocosConfig() {
        return (GameCocosConfigInfo) AbstractC١٤١٧.m٣٨٦٢(GameCocosConfigInfo.class, KEY_GAME_COCOS_CONFIG);
    }

    public static List<VideoRoomTagInfo> getHomePopularTag() {
        return AbstractC١٤١٧.m٣٨٥١(VideoRoomTagInfo.class, KEY_HOME_ROOM_TAG);
    }

    public static List<VideoRoomTagInfo> getHomeRoomTagList() {
        return AbstractC١٤١٧.m٣٨٥١(VideoRoomTagInfo.class, KEY_HOME_ROOM_TAG);
    }

    public static List<VideoRoomTagInfo> getHomeSubRoomTagList(int i) {
        List<VideoRoomTagInfo> homeRoomTagList = getHomeRoomTagList();
        if (homeRoomTagList == null) {
            return new ArrayList();
        }
        for (VideoRoomTagInfo videoRoomTagInfo : homeRoomTagList) {
            if (videoRoomTagInfo.getId() == i) {
                return videoRoomTagInfo.getSubRoomTags();
            }
        }
        return new ArrayList();
    }

    public static LoginInfo getNIMLoginInfo() {
        return (LoginInfo) AbstractC١٤١٧.m٣٨٦٢(LoginInfo.class, KEY_NIM_LOGININFO);
    }

    public static ClientResourceAllBean getOnlineResourceData() {
        try {
            return (ClientResourceAllBean) AbstractC١٤١٧.m٣٨٦٢(ClientResourceAllBean.class, KEY_ONLINE_ASSETS_JSON);
        } catch (Exception unused) {
            return null;
        }
    }

    public static int getRecordingVolume() {
        return AbstractC١٤١٧.m٣٨٦١(100, RECORDING_VOLUME);
    }

    public static boolean getRoomGameState() {
        ClientConfigure clientConfigure = readClientConfigure();
        return (clientConfigure == null || "0".equals(clientConfigure.getRoomGame())) ? false : true;
    }

    public static int getSplashImageCount() {
        resetKeyOnNewDay(KEY_SPLASH_COUNT);
        return AbstractC١٤١٧.m٣٨٦١(0, KEY_SPLASH_COUNT);
    }

    public static int getVolume() {
        return AbstractC١٤١٧.m٣٨٦١(50, VOLUME);
    }

    public static boolean hasCheckAdBanner(String str) {
        Map map = (Map) AbstractC١٤١٧.m٣٨٦٢(Map.class, KEY_HAS_CHECK_AD_BANNER);
        if (map == null || map.isEmpty()) {
            map = new HashMap();
        } else {
            String dateTimeString = TimeUtils.getDateTimeString(System.currentTimeMillis(), "yyyy-MM-dd");
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                String str2 = (String) map.get((String) it.next());
                if (str2 == null || str2.isEmpty()) {
                    it.remove();
                } else if (!TimeUtils.getDateTimeString(JavaUtil.str2long(str2), "yyyy-MM-dd").equals(dateTimeString)) {
                    it.remove();
                }
            }
        }
        AbstractC١٤١٧.m٣٨٧٤(map, KEY_HAS_CHECK_AD_BANNER);
        String str3 = (String) map.get(str);
        return (str3 == null || str3.isEmpty()) ? false : true;
    }

    public static boolean hasShowBiuniqueDialog(String str) {
        Map map = (Map) AbstractC١٤١٧.m٣٨٦٢(Map.class, KEY_HAS_SHOW_BIUNIQUE_DIALOG);
        if (map == null || map.isEmpty()) {
            map = new HashMap();
        } else {
            String dateTimeString = TimeUtils.getDateTimeString(System.currentTimeMillis(), "yyyy-MM-dd");
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                String str2 = (String) map.get((String) it.next());
                if (str2 == null || str2.isEmpty()) {
                    it.remove();
                } else if (!TimeUtils.getDateTimeString(JavaUtil.str2long(str2), "yyyy-MM-dd").equals(dateTimeString)) {
                    it.remove();
                }
            }
        }
        AbstractC١٤١٧.m٣٨٧٤(map, KEY_HAS_SHOW_BIUNIQUE_DIALOG);
        String str3 = (String) map.get(str);
        return (str3 == null || str3.isEmpty()) ? false : true;
    }

    public static boolean hasShowMonthFirstChargeDetail(String str) {
        Map map = (Map) AbstractC١٤١٧.m٣٨٦٢(Map.class, KEY_HAS_SHOW_MONTH_FIRST_CHARGE_DETAIL);
        if (map == null || map.isEmpty()) {
            map = new HashMap();
        } else {
            String dateTimeString = TimeUtils.getDateTimeString(System.currentTimeMillis(), "yyyy-MM-dd");
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                String str2 = (String) map.get((String) it.next());
                if (str2 == null || str2.isEmpty()) {
                    it.remove();
                } else if (!TimeUtils.getDateTimeString(JavaUtil.str2long(str2), "yyyy-MM-dd").equals(dateTimeString)) {
                    it.remove();
                }
            }
        }
        AbstractC١٤١٧.m٣٨٧٤(map, KEY_HAS_SHOW_MONTH_FIRST_CHARGE_DETAIL);
        String str3 = (String) map.get(str);
        return (str3 == null || str3.isEmpty()) ? false : true;
    }

    public static boolean hasShowNewbieFirstChargeDetail(String str) {
        Map map = (Map) AbstractC١٤١٧.m٣٨٦٢(Map.class, KEY_HAS_SHOW_NEWBIE_FIRST_CHARGE_DETAIL);
        if (map == null || map.isEmpty()) {
            map = new HashMap();
        } else {
            String dateTimeString = TimeUtils.getDateTimeString(System.currentTimeMillis(), "yyyy-MM-dd");
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                String str2 = (String) map.get((String) it.next());
                if (str2 == null || str2.isEmpty()) {
                    it.remove();
                } else if (!TimeUtils.getDateTimeString(JavaUtil.str2long(str2), "yyyy-MM-dd").equals(dateTimeString)) {
                    it.remove();
                }
            }
        }
        AbstractC١٤١٧.m٣٨٧٤(map, KEY_HAS_SHOW_NEWBIE_FIRST_CHARGE_DETAIL);
        String str3 = (String) map.get(str);
        return (str3 == null || str3.isEmpty()) ? false : true;
    }

    public static boolean hasShowVideoLiveAni(String str) {
        Map map = (Map) AbstractC١٤١٧.m٣٨٦٢(Map.class, KEY_HAS_SHOW_VIDEO_LIVE_ANI);
        if (map == null || map.isEmpty()) {
            map = new HashMap();
        } else {
            String dateTimeString = TimeUtils.getDateTimeString(System.currentTimeMillis(), "yyyy-MM-dd");
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                String str2 = (String) map.get((String) it.next());
                if (str2 == null || str2.isEmpty()) {
                    it.remove();
                } else if (!TimeUtils.getDateTimeString(JavaUtil.str2long(str2), "yyyy-MM-dd").equals(dateTimeString)) {
                    it.remove();
                }
            }
        }
        AbstractC١٤١٧.m٣٨٧٤(map, KEY_HAS_SHOW_VIDEO_LIVE_ANI);
        String str3 = (String) map.get(str);
        return (str3 == null || str3.isEmpty()) ? false : true;
    }

    public static void initTuring() {
        AbstractC١٤١٧.m٣٨٧٩(KEY_INIT_TURING, true);
    }

    public static boolean isFaceBeautyStickerNotNew() {
        return AbstractC١٤١٧.m٣٨٨٠(KEY_FACE_BEAUTY_STICKER_NOT_NEW, false);
    }

    public static boolean isInitTuring() {
        return AbstractC١٤١٧.m٣٨٨٠(KEY_INIT_TURING, false);
    }

    public static boolean isReLoadCountryInfo() {
        if (!AbstractC١٤١٧.m٣٨٨٠(KEY_RELOAD_COUNTRY, true)) {
            return false;
        }
        AbstractC١٤١٧.m٣٨٧٩(KEY_RELOAD_COUNTRY, false);
        return true;
    }

    public static boolean needShowBiuniqueGuide(String str) {
        if (!VersionUtil.getLocalName(AbstractC١٢٩٥.m٣٥١٦()).equals("1.0.6.0")) {
            AbstractC١٤١٧.m٣٨٥٣(KEY_HAS_SHOW_BIUNIQUE_GUIDE);
            return false;
        }
        Map map = (Map) AbstractC١٤١٧.m٣٨٦٢(Map.class, KEY_HAS_SHOW_BIUNIQUE_GUIDE);
        if (map == null || map.isEmpty() || !map.containsKey(str)) {
            HashMap map2 = new HashMap();
            map2.put(str, Boolean.TRUE);
            AbstractC١٤١٧.m٣٨٧٤(map2, KEY_HAS_SHOW_BIUNIQUE_GUIDE);
            return true;
        }
        if (((Boolean) map.get(str)).booleanValue()) {
            return false;
        }
        map.put(str, Boolean.TRUE);
        AbstractC١٤١٧.m٣٨٧٤(map, KEY_HAS_SHOW_BIUNIQUE_GUIDE);
        return true;
    }

    public static void putClearScreenState() {
        AbstractC١٤١٧.m٣٨٧٩(KEY_CLEAR_SCREEN, false);
    }

    public static void putHomeRoomTagList(List<VideoRoomTagInfo> list) {
        AbstractC١٤١٧.m٣٨٧٥(KEY_HOME_ROOM_TAG, list);
    }

    public static String readAgoraBundlePath() {
        return AbstractC١٤١٧.m٣٨٦٦(KEY_AGORA_BUNDLE_PATH, "");
    }

    public static String readAiFaceProcessorPath() {
        return AbstractC١٤١٧.m٣٨٦٦(KEY_AI_FACE_PROCESSOR_PATH, "");
    }

    public static boolean readAiFaceProcessorSuccess() {
        return AbstractC١٤١٧.m٣٨٨٠(KEY_AI_FACE_PROCESSOR_SUCCESS, false);
    }

    public static AudienceRoomConfig readAudienceRoomConfig() {
        AudienceRoomConfig audienceRoomConfig = (AudienceRoomConfig) AbstractC١٤١٧.m٣٨٦٢(AudienceRoomConfig.class, KEY_ROOM_AUDIENCE_CONFIG);
        if (audienceRoomConfig != null) {
            return audienceRoomConfig;
        }
        AudienceRoomConfig audienceRoomConfig2 = new AudienceRoomConfig();
        saveAudienceRoomConfig(audienceRoomConfig2);
        return audienceRoomConfig2;
    }

    public static BaiShunGameConf readBaiShunGameConfigure() {
        return (BaiShunGameConf) AbstractC١٤١٧.m٣٨٦٢(BaiShunGameConf.class, KEY_BAISHUN_GAME_CONFIG);
    }

    public static CallMatchPoolDetailInfo readCallMatchPoolDetailInfo() {
        return (CallMatchPoolDetailInfo) AbstractC١٤١٧.m٣٨٦٢(CallMatchPoolDetailInfo.class, KEY_CALL_MATCH_POOL_DETAIL_INFO);
    }

    public static boolean readClearScreenState() {
        return AbstractC١٤١٧.m٣٨٨٠(KEY_CLEAR_SCREEN, true);
    }

    public static ClientConfigure readClientConfigure() {
        return (ClientConfigure) AbstractC١٤١٧.m٣٨٦٢(ClientConfigure.class, KEY_CLIENT_CONFIGURE);
    }

    public static List<ContinentsInfo> readContinentList() {
        return AbstractC١٤١٧.m٣٨٥١(ContinentsInfo.class, KEY_CONTINENTS_LIST);
    }

    public static List<CountryInfo> readCountryInfo() {
        return AbstractC١٤١٧.m٣٨٥١(CountryInfo.class, KEY_INIT_COUNTRY_LIST_INFO);
    }

    public static Integer readCountryVersionInfo() {
        return Integer.valueOf(AbstractC١٤١٧.m٣٨٦١(0, KEY_INIT_COUNTRY_VERSION_INFO));
    }

    public static AccountInfo readCurrentAccountInfo() {
        AccountInfo accountInfo = (AccountInfo) AbstractC١٤١٧.m٣٨٦٢(AccountInfo.class, KEY_ACCOUNT_INFO);
        return accountInfo != null ? accountInfo : new AccountInfo();
    }

    public static String readDressThemeUrl() {
        return AbstractC١٤١٧.m٣٨٦٦(KEY_DRESS_THEME, "");
    }

    public static EnvInfo readEnvConfig() {
        return (EnvInfo) AbstractC١٤١٧.m٣٨٦٢(EnvInfo.class, KEY_DEBUG_ENV);
    }

    public static String readFaceBeautificationPath() {
        return AbstractC١٤١٧.m٣٨٦٦(KEY_FACE_BEAUTIFICATION_PATH, "");
    }

    public static boolean readFaceBeautificationSuccess() {
        return AbstractC١٤١٧.m٣٨٨٠(KEY_FACE_BEAUTIFICATION_SUCCESS, false);
    }

    public static long readFaceBeautyStickerTime() {
        Intrinsics.checkNotNullParameter(KEY_FACE_BEAUTY_STICKER_TIME, "key");
        return MMKV.रझॵऋ(AbstractC١٤١٧.f٤٠٥٨).ॺलऎऑ(0L, KEY_FACE_BEAUTY_STICKER_TIME);
    }

    public static String readFaceList() {
        Intrinsics.checkNotNullParameter(KEY_FACE_LIST_INFO, "key");
        String str = MMKV.रझॵऋ(AbstractC١٤١٧.f٤٠٥٨).ईॽॺड(KEY_FACE_LIST_INFO, "");
        return str == null ? "" : str;
    }

    public static FaceUnityConfigure readFaceUnityConfigure() {
        return (FaceUnityConfigure) AbstractC١٤١٧.m٣٨٦٢(FaceUnityConfigure.class, KEY_FACEUNITY_CONFIGURE);
    }

    public static List<FirebaseAuthInfo> readFirebaseAuthInfoList() {
        return AbstractC١٤١٧.m٣٨٥١(FirebaseAuthInfo.class, KEY_FIREBASE_AUTH_INFO_LIST);
    }

    public static FirstChargeActiveInfo readFirstChargeActiveInfo() {
        FirstChargeActiveInfo firstChargeActiveInfo = (FirstChargeActiveInfo) AbstractC١٤١٧.m٣٨٦٢(FirstChargeActiveInfo.class, KEY_FIRST_CHARGE_ACTIVE_INFO);
        return firstChargeActiveInfo == null ? new FirstChargeActiveInfo() : firstChargeActiveInfo;
    }

    public static String readFirstChargeActiveMessage() {
        String message;
        return (!readIsFirstCharge() || (message = readFirstChargeActiveInfo().getMessage()) == null || message.isEmpty()) ? "" : "\n".concat(message);
    }

    public static int readGiftEffectiveThreshold() {
        return AbstractC١٤١٧.m٣٨٦١(0, KEY_GIFT_EFFECTIVE_THRESHOLD);
    }

    public static GiftListInfo readGiftList() {
        return (GiftListInfo) AbstractC١٤١٧.m٣٨٦٢(GiftListInfo.class, KEY_GIFT_LIST_INFO);
    }

    public static Map readGiftTab() {
        return (Map) AbstractC١٤١٧.m٣٨٦٢(Map.class, KEY_GIFT_TAB_LIST);
    }

    public static boolean readHasClick30Mic() {
        return AbstractC١٤١٧.m٣٨٨٠(KEY_HAS_CLICK_30_MIC, false);
    }

    public static boolean readHasClickRoomMall() {
        return AbstractC١٤١٧.m٣٨٨٠(KEY_HAS_CLICK_ROOM_MALL, false);
    }

    public static boolean readHasClickUserVisitors() {
        return AbstractC١٤١٧.m٣٨٨٠(KEY_HAS_CLICK_USER_VISITORS, false);
    }

    public static InitInfo readInitInfo() {
        return (InitInfo) AbstractC١٤١٧.m٣٨٦٢(InitInfo.class, KEY_INIT_DATE);
    }

    public static Long readInitInfoSavingTime() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(KEY_INIT_DATE_SAVE_TIME, "key");
        return Long.valueOf(MMKV.रझॵऋ(AbstractC١٤١٧.f٤٠٥٨).ॺलऎऑ(jCurrentTimeMillis, KEY_INIT_DATE_SAVE_TIME));
    }

    public static boolean readIsCanScreenShoot() {
        UserClientConfigure userClientConfigure = readUserClientConfigure();
        if (userClientConfigure == null) {
            return false;
        }
        return userClientConfigure.isCanScreenShoot();
    }

    public static boolean readIsFirstCharge() {
        return AbstractC١٤١٧.m٣٨٨٠(KEY_IS_FIRST_CHARGE, true);
    }

    public static boolean readIsHideRiskContent() {
        return AbstractC١٤١٧.m٣٨٨٠(KEY_HIDE_RISK_CONTENT, true);
    }

    public static KoomMonitorInfo readKoomMonitorInfo() {
        return (KoomMonitorInfo) AbstractC١٤١٧.m٣٨٦٢(KoomMonitorInfo.class, KEY_KOOM_MONITOR_INFO);
    }

    public static String readLoginPhone() {
        return AbstractC١٤١٧.m٣٨٦٦(KEY_LOGIN_PHONE, "");
    }

    public static List<GiftInfo> readPackageGiftList() {
        return AbstractC١٤١٧.m٣٨٥١(GiftInfo.class, KEY_PACKAGE_GIFT_LIST_INFO);
    }

    public static int readPipPermissionRequestCount() {
        return AbstractC١٤١٧.m٣٨٦١(0, KEY_PIP_PERMISSION_REQUEST_COUNT);
    }

    public static String readPreviewThemePath() {
        return AbstractC١٤١٧.m٣٨٦٦(KEY_PREVIEW_THEME, "");
    }

    public static List<FilterResInfo> readRoomFilterList() {
        return AbstractC١٤١٧.m٣٨٥١(FilterResInfo.class, KEY_ROOM_FILTER_LIST);
    }

    public static List<RoomModeMusicBean> readRoomModeMusicInfo() {
        return AbstractC١٤١٧.m٣٨٥١(RoomModeMusicBean.class, KEY_ROOM_MODE_MUSIC);
    }

    public static boolean readRoomPublicGiftInfo() {
        return AbstractC١٤١٧.m٣٨٨٠(KEY_ROOM_PUBLIC_GIFT_INFO, true);
    }

    public static List<StickerResInfo> readRoomStickerList() {
        return AbstractC١٤١٧.m٣٨٥١(StickerResInfo.class, KEY_ROOM_STICKER_LIST);
    }

    public static int readRoomStickerVersion() {
        return AbstractC١٤١٧.m٣٨٦١(0, KEY_ROOM_STICKER_VERSION);
    }

    public static CountryInfo readSelectCountryInfo() {
        return (CountryInfo) AbstractC١٤١٧.m٣٨٦٢(CountryInfo.class, KEY_SELECT_COUNTRY_INFO);
    }

    public static String readSplashPicture() {
        Intrinsics.checkNotNullParameter(KEY_INIT_DATE_SPLASH_PICTURE, "key");
        String str = MMKV.रझॵऋ(AbstractC١٤١٧.f٤٠٥٨).ईॽॺड(KEY_INIT_DATE_SPLASH_PICTURE, "");
        return str == null ? "" : str;
    }

    public static String readThemeUrl() {
        return AbstractC١٤١٧.m٣٨٦٦(KEY_THEME, "");
    }

    public static TicketInfo readTicketInfo() {
        TicketInfo ticketInfo = (TicketInfo) AbstractC١٤١٧.m٣٨٦٢(TicketInfo.class, KEY_TICKET_INFO);
        return ticketInfo == null ? new TicketInfo() : ticketInfo;
    }

    public static TurntableCreateConfig readTurntableCreateConfig() {
        TurntableCreateConfig turntableCreateConfig = (TurntableCreateConfig) AbstractC١٤١٧.m٣٨٦٢(TurntableCreateConfig.class, KEY_ROOM_GAME_TURNTABLE_CONFIG);
        if (turntableCreateConfig != null) {
            return turntableCreateConfig;
        }
        TurntableCreateConfig turntableCreateConfig2 = new TurntableCreateConfig();
        saveTurntableCreateConfig(turntableCreateConfig2);
        return turntableCreateConfig2;
    }

    public static UserClientConfigure readUserClientConfigure() {
        return (UserClientConfigure) AbstractC١٤١٧.m٣٨٦٢(UserClientConfigure.class, KEY_USER_CLIENT_CONFIGURE);
    }

    public static VideoWaterMarkInfo readVideoWaterMarkInfo() {
        return (VideoWaterMarkInfo) AbstractC١٤١٧.m٣٨٦٢(VideoWaterMarkInfo.class, KEY_VIDEO_WATER_MARK_INFO);
    }

    public static int readYoutubePlayerVolume() {
        return AbstractC١٤١٧.m٣٨٦١(60, KEY_YOUTUBE_PLAYER_VOLUME);
    }

    public static void releaseCurrentAccountInfo() {
        AbstractC١٤١٧.m٣٨٥٣(KEY_ACCOUNT_INFO);
    }

    public static void removeNIMLoginInfo() {
        AbstractC١٤١٧.m٣٨٥٣(KEY_NIM_LOGININFO);
    }

    public static void removeOrderNum(long j, String str) {
        AbstractC١٤١٧.m٣٨٥٣(j + "_" + str);
    }

    public static void resetKeyOnNewDay(String str) {
        int i = AbstractC١٤١٧.m٣٨٦١(0, str + "_setDay");
        int i2 = Calendar.getInstance().get(6);
        if (i2 != i) {
            AbstractC١٤١٧.m٣٨٥٣(str);
            AbstractC١٤١٧.m٣٨٦٩(i2, str + "_setDay");
        }
    }

    public static void resetSplashImageCount() {
        AbstractC١٤١٧.m٣٨٦٩(0, KEY_SPLASH_COUNT);
    }

    public static void saveAgoraBundlePath(String str) {
        AbstractC١٤١٧.m٣٨٦٤(KEY_AGORA_BUNDLE_PATH, str);
    }

    public static void saveAiFaceProcessorPath(String str) {
        AbstractC١٤١٧.m٣٨٦٤(KEY_AI_FACE_PROCESSOR_PATH, str);
    }

    public static void saveAiFaceProcessorSuccess(boolean z) {
        AbstractC١٤١٧.m٣٨٧٩(KEY_AI_FACE_PROCESSOR_SUCCESS, z);
    }

    public static boolean saveAudienceRoomConfig(AudienceRoomConfig audienceRoomConfig) {
        return AbstractC١٤١٧.m٣٨٧٤(audienceRoomConfig, KEY_ROOM_AUDIENCE_CONFIG);
    }

    public static void saveAudioPkData(String str) {
        if (TextUtils.isEmpty(str)) {
            AbstractC١٤١٧.m٣٨٧٤(null, KEY_AUDIO_PK_MATCH_ROOM_BEAN);
        } else {
            AbstractC١٤١٧.m٣٨٧٤(new AudioPkAutoMatchCacheBean(System.currentTimeMillis(), str), KEY_AUDIO_PK_MATCH_ROOM_BEAN);
        }
    }

    public static void saveBaiShunGameConfigure(BaiShunGameConf baiShunGameConf) {
        AbstractC١٤١٧.m٣٨٧٤(baiShunGameConf, KEY_BAISHUN_GAME_CONFIG);
    }

    public static void saveCallMatchPoolDetailInfo(CallMatchPoolDetailInfo callMatchPoolDetailInfo) {
        AbstractC١٤١٧.m٣٨٧٤(callMatchPoolDetailInfo, KEY_CALL_MATCH_POOL_DETAIL_INFO);
    }

    public static void saveCheckAdBanner(String str) {
        Map map = (Map) AbstractC١٤١٧.m٣٨٦٢(Map.class, KEY_HAS_CHECK_AD_BANNER);
        if (map == null || map.isEmpty()) {
            map = new HashMap();
        } else {
            String dateTimeString = TimeUtils.getDateTimeString(System.currentTimeMillis(), "yyyy-MM-dd");
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                String str2 = (String) map.get((String) it.next());
                if (str2 == null || str2.isEmpty()) {
                    it.remove();
                } else if (!TimeUtils.getDateTimeString(JavaUtil.str2long(str2), "yyyy-MM-dd").equals(dateTimeString)) {
                    it.remove();
                }
            }
        }
        map.put(str, String.valueOf(System.currentTimeMillis()));
        AbstractC١٤١٧.m٣٨٧٤(map, KEY_HAS_CHECK_AD_BANNER);
    }

    public static void saveClientConfigure(ClientConfigure clientConfigure) {
        AbstractC١٤١٧.m٣٨٧٤(clientConfigure, KEY_CLIENT_CONFIGURE);
    }

    public static boolean saveContinentList(List<ContinentsInfo> list) {
        return AbstractC١٤١٧.m٣٨٧٥(KEY_CONTINENTS_LIST, list);
    }

    public static void saveCountryInfo(List<CountryInfo> list) {
        AbstractC١٤١٧.m٣٨٧٥(KEY_INIT_COUNTRY_LIST_INFO, list);
    }

    public static void saveCountryVersionInfo(int i) {
        AbstractC١٤١٧.m٣٨٦٩(i, KEY_INIT_COUNTRY_VERSION_INFO);
    }

    public static void saveCurrentAccountInfo(AccountInfo accountInfo) {
        AbstractC١٤١٧.m٣٨٧٤(accountInfo, KEY_ACCOUNT_INFO);
    }

    public static void saveDressThemeUrl(String str) {
        AbstractC١٤١٧.m٣٨٦٤(KEY_DRESS_THEME, str);
    }

    public static void saveEnvConfig(UriSetting uriSetting) {
        EnvInfo envConfig = readEnvConfig();
        if (envConfig == null) {
            envConfig = new EnvInfo(uriSetting);
        } else {
            envConfig.setEnv(uriSetting);
        }
        AbstractC١٤١٧.m٣٨٧٤(envConfig, KEY_DEBUG_ENV);
    }

    public static void saveFaceBeautificationPath(String str) {
        AbstractC١٤١٧.m٣٨٦٤(KEY_FACE_BEAUTIFICATION_PATH, str);
    }

    public static void saveFaceBeautificationSuccess(boolean z) {
        AbstractC١٤١٧.m٣٨٧٩(KEY_FACE_BEAUTIFICATION_SUCCESS, z);
    }

    public static void saveFaceBeautyStickerNotNew() {
        AbstractC١٤١٧.m٣٨٧٩(KEY_FACE_BEAUTY_STICKER_NOT_NEW, true);
    }

    public static void saveFaceBeautyStickerTime() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(KEY_FACE_BEAUTY_STICKER_TIME, "key");
        MMKV.रझॵऋ(AbstractC١٤١٧.f٤٠٥٨).ळउॷठ(jCurrentTimeMillis, KEY_FACE_BEAUTY_STICKER_TIME);
    }

    public static void saveFaceList(String str) {
        AbstractC١٤١٧.m٣٨٦٤(KEY_FACE_LIST_INFO, str);
    }

    public static void saveFaceUnityConfigure(FaceUnityConfigure faceUnityConfigure) {
        AbstractC١٤١٧.m٣٨٧٤(faceUnityConfigure, KEY_FACEUNITY_CONFIGURE);
    }

    public static void saveFirebaseAuthInfoList(List<FirebaseAuthInfo> list) {
        AbstractC١٤١٧.m٣٨٧٥(KEY_FIREBASE_AUTH_INFO_LIST, list);
    }

    public static void saveFirstChargeActiveInfo(FirstChargeActiveInfo firstChargeActiveInfo) {
        AbstractC١٤١٧.m٣٨٧٤(firstChargeActiveInfo, KEY_FIRST_CHARGE_ACTIVE_INFO);
    }

    public static void saveGameCocosConfig(GameCocosConfigInfo gameCocosConfigInfo) {
        AbstractC١٤١٧.m٣٨٧٤(gameCocosConfigInfo, KEY_GAME_COCOS_CONFIG);
    }

    public static void saveGiftEffectiveThreshold(int i) {
        AbstractC١٤١٧.m٣٨٦٩(i, KEY_GIFT_EFFECTIVE_THRESHOLD);
    }

    public static void saveGiftList(GiftListInfo giftListInfo) {
        AbstractC١٤١٧.m٣٨٧٤(giftListInfo, KEY_GIFT_LIST_INFO);
    }

    public static void saveGiftTabList(Map<String, String> map) {
        AbstractC١٤١٧.m٣٨٧٤(map, KEY_GIFT_TAB_LIST);
    }

    public static void saveHomePopularTag(List<VideoRoomTagInfo> list) {
        AbstractC١٤١٧.m٣٨٧٥(KEY_HOME_POPULAR_TAG, list);
    }

    public static void saveInitInfo(InitInfo initInfo) {
        AbstractC١٤١٧.m٣٨٧٤(initInfo, KEY_INIT_DATE);
    }

    public static void saveInitInfoSavingTime(long j) {
        Intrinsics.checkNotNullParameter(KEY_INIT_DATE_SAVE_TIME, "key");
        MMKV.रझॵऋ(AbstractC١٤١٧.f٤٠٥٨).ळउॷठ(j, KEY_INIT_DATE_SAVE_TIME);
    }

    public static void saveIsFirstCharge(boolean z) {
        AbstractC١٤١٧.m٣٨٧٩(KEY_IS_FIRST_CHARGE, z);
    }

    public static void saveIsHideRiskContent(boolean z) {
        AbstractC١٤١٧.m٣٨٧٩(KEY_HIDE_RISK_CONTENT, z);
    }

    public static void saveKoomMonitorInfo(KoomMonitorInfo koomMonitorInfo) {
        AbstractC١٤١٧.m٣٨٧٤(koomMonitorInfo, KEY_KOOM_MONITOR_INFO);
    }

    public static void saveLoginPhone(String str) {
        AbstractC١٤١٧.m٣٨٦٤(KEY_LOGIN_PHONE, str);
    }

    public static void saveOnlineResourceData(ClientResourceAllBean clientResourceAllBean) {
        AbstractC١٤١٧.m٣٨٧٤(clientResourceAllBean, KEY_ONLINE_ASSETS_JSON);
    }

    public static void saveOrderNumber(long j, String str, String str2) {
        AbstractC١٤١٧.m٣٨٦٤(j + "_" + str, str2);
    }

    public static void savePackageGiftList(List<GiftInfo> list) {
        AbstractC١٤١٧.m٣٨٧٥(KEY_PACKAGE_GIFT_LIST_INFO, list);
    }

    public static void savePipPermissionRequestCount(int i) {
        AbstractC١٤١٧.m٣٨٦٩(i, KEY_PIP_PERMISSION_REQUEST_COUNT);
    }

    public static void savePreviewThemePath(String str) {
        AbstractC١٤١٧.m٣٨٦٤(KEY_PREVIEW_THEME, str);
    }

    public static void saveRecordingVolume(int i) {
        AbstractC١٤١٧.m٣٨٦٩(i, RECORDING_VOLUME);
    }

    public static boolean saveRoomFilterList(List<FilterResInfo> list) {
        return AbstractC١٤١٧.m٣٨٧٥(KEY_ROOM_FILTER_LIST, list);
    }

    public static void saveRoomModeMusicInfo(List<RoomModeMusicBean> list) {
        AbstractC١٤١٧.m٣٨٧٥(KEY_ROOM_MODE_MUSIC, list);
    }

    public static void saveRoomPublicGiftInfo(boolean z) {
        AbstractC١٤١٧.m٣٨٧٩(KEY_ROOM_PUBLIC_GIFT_INFO, z);
    }

    public static boolean saveRoomStickerList(List<StickerResInfo> list) {
        return AbstractC١٤١٧.m٣٨٧٥(KEY_ROOM_STICKER_LIST, list);
    }

    public static boolean saveRoomStickerVersion(int i) {
        return AbstractC١٤١٧.m٣٨٦٩(i, KEY_ROOM_STICKER_VERSION);
    }

    public static void saveSelectCountryInfo(CountryInfo countryInfo) {
        AbstractC١٤١٧.m٣٨٧٤(countryInfo, KEY_SELECT_COUNTRY_INFO);
    }

    public static void saveShowBiuniqueDialog(String str) {
        Map map = (Map) AbstractC١٤١٧.m٣٨٦٢(Map.class, KEY_HAS_SHOW_BIUNIQUE_DIALOG);
        if (map == null || map.isEmpty()) {
            map = new HashMap();
        } else {
            String dateTimeString = TimeUtils.getDateTimeString(System.currentTimeMillis(), "yyyy-MM-dd");
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                String str2 = (String) map.get((String) it.next());
                if (str2 == null || str2.isEmpty()) {
                    it.remove();
                } else if (!TimeUtils.getDateTimeString(JavaUtil.str2long(str2), "yyyy-MM-dd").equals(dateTimeString)) {
                    it.remove();
                }
            }
        }
        map.put(str, String.valueOf(System.currentTimeMillis()));
        AbstractC١٤١٧.m٣٨٧٤(map, KEY_HAS_SHOW_BIUNIQUE_DIALOG);
    }

    public static void saveShowMonthFirstChargeDetail(String str) {
        Map map = (Map) AbstractC١٤١٧.m٣٨٦٢(Map.class, KEY_HAS_SHOW_MONTH_FIRST_CHARGE_DETAIL);
        if (map == null || map.isEmpty()) {
            map = new HashMap();
        } else {
            String dateTimeString = TimeUtils.getDateTimeString(System.currentTimeMillis(), "yyyy-MM-dd");
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                String str2 = (String) map.get((String) it.next());
                if (str2 == null || str2.isEmpty()) {
                    it.remove();
                } else if (!TimeUtils.getDateTimeString(JavaUtil.str2long(str2), "yyyy-MM-dd").equals(dateTimeString)) {
                    it.remove();
                }
            }
        }
        map.put(str, String.valueOf(System.currentTimeMillis()));
        AbstractC١٤١٧.m٣٨٧٤(map, KEY_HAS_SHOW_MONTH_FIRST_CHARGE_DETAIL);
    }

    public static void saveShowNewbieFirstChargeDetail(String str) {
        Map map = (Map) AbstractC١٤١٧.m٣٨٦٢(Map.class, KEY_HAS_SHOW_NEWBIE_FIRST_CHARGE_DETAIL);
        if (map == null || map.isEmpty()) {
            map = new HashMap();
        } else {
            String dateTimeString = TimeUtils.getDateTimeString(System.currentTimeMillis(), "yyyy-MM-dd");
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                String str2 = (String) map.get((String) it.next());
                if (str2 == null || str2.isEmpty()) {
                    it.remove();
                } else if (!TimeUtils.getDateTimeString(JavaUtil.str2long(str2), "yyyy-MM-dd").equals(dateTimeString)) {
                    it.remove();
                }
            }
        }
        map.put(str, String.valueOf(System.currentTimeMillis()));
        AbstractC١٤١٧.m٣٨٧٤(map, KEY_HAS_SHOW_NEWBIE_FIRST_CHARGE_DETAIL);
    }

    public static void saveShowVideoLiveAni(String str) {
        Map map = (Map) AbstractC١٤١٧.m٣٨٦٢(Map.class, KEY_HAS_SHOW_VIDEO_LIVE_ANI);
        if (map == null || map.isEmpty()) {
            map = new HashMap();
        } else {
            String dateTimeString = TimeUtils.getDateTimeString(System.currentTimeMillis(), "yyyy-MM-dd");
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                String str2 = (String) map.get((String) it.next());
                if (str2 == null || str2.isEmpty()) {
                    it.remove();
                } else if (!TimeUtils.getDateTimeString(JavaUtil.str2long(str2), "yyyy-MM-dd").equals(dateTimeString)) {
                    it.remove();
                }
            }
        }
        map.put(str, String.valueOf(System.currentTimeMillis()));
        AbstractC١٤١٧.m٣٨٧٤(map, KEY_HAS_SHOW_VIDEO_LIVE_ANI);
    }

    public static void saveSplashPicture(String str) {
        AbstractC١٤١٧.m٣٨٦٤(KEY_INIT_DATE_SPLASH_PICTURE, str);
    }

    public static void saveThemeUrl(String str) {
        AbstractC١٤١٧.m٣٨٦٤(KEY_THEME, str);
    }

    public static void saveTicketInfo(TicketInfo ticketInfo) {
        AbstractC١٤١٧.m٣٨٧٤(ticketInfo, KEY_TICKET_INFO);
    }

    public static boolean saveTurntableCreateConfig(TurntableCreateConfig turntableCreateConfig) {
        return AbstractC١٤١٧.m٣٨٧٤(turntableCreateConfig, KEY_ROOM_GAME_TURNTABLE_CONFIG);
    }

    public static void saveUserClientConfigure(UserClientConfigure userClientConfigure) {
        AbstractC١٤١٧.m٣٨٧٤(userClientConfigure, KEY_USER_CLIENT_CONFIGURE);
    }

    public static void saveVideoWaterMarkInfo(VideoWaterMarkInfo videoWaterMarkInfo) {
        AbstractC١٤١٧.m٣٨٧٤(videoWaterMarkInfo, KEY_VIDEO_WATER_MARK_INFO);
    }

    public static void saveVolume(int i) {
        AbstractC١٤١٧.m٣٨٦٩(i, VOLUME);
    }

    public static void saveYoutubePlayerVolume(int i) {
        AbstractC١٤١٧.m٣٨٦٩(i, KEY_YOUTUBE_PLAYER_VOLUME);
    }

    public static void setDebugBoolKey(String str, boolean z) {
        AbstractC١٤١٧.m٣٨٧٩(str, z);
    }

    public static void setNIMLoginInfo(LoginInfo loginInfo) {
        AbstractC١٤١٧.m٣٨٧٤(loginInfo, KEY_NIM_LOGININFO);
    }

    public static void updateSplashImageCount() {
        AbstractC١٤١٧.m٣٨٦٩(AbstractC١٤١٧.m٣٨٦١(-1, KEY_SPLASH_COUNT) + 1, KEY_SPLASH_COUNT);
    }
}