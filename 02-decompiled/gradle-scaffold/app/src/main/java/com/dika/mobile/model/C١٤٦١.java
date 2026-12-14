package com.dika.mobile.model;

import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.view.C٠٣٧٠;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.bean.VideoRoomTagInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.initial.ClientConfigure;
import com.tongdaxing.xchat_core.bean.initial.InitCoreClient;
import com.tongdaxing.xchat_core.bean.initial.InitInfo;
import com.tongdaxing.xchat_core.bean.initial.SplashComponent;
import com.tongdaxing.xchat_core.manager.filter.FilterManager;
import com.tongdaxing.xchat_core.manager.sticker.StickerFileManager;
import com.tongdaxing.xchat_core.model.BaseMvpModel;
import com.tongdaxing.xchat_core.room.face.IFaceCore;
import com.tongdaxing.xchat_core.theme.IThemeCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.List;
import java.util.Objects;
import p٠١٨.AbstractC٢٤٤٠;
import मञॽक़.इॡॵग;
import ॽएऐल.ओठउख;

public final class C١٤٦١ extends BaseMvpModel {

    public static C١٤٦١ f٤٢٢١;

    public boolean f٤٢٢٢;

    public C١٤٦٠ f٤٢٢٣;

    public int f٤٢٢٤ = 0;

    public int f٤٢٢٥;

    public C١٤٦١() {
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        this.f٤٢٢٣ = new C١٤٦٠(this, 0);
        if (Build.VERSION.SDK_INT >= 34) {
            AbstractC١٢٩٥.m٣٥١٦().registerReceiver(this.f٤٢٢٣, intentFilter, 4);
        } else {
            AbstractC١٢٩٥.m٣٥١٦().registerReceiver(this.f٤٢٢٣, intentFilter);
        }
    }

    public static void m٤٠٦٩(C١٤٦١ r7, List list) {
        r7.getClass();
        List<VideoRoomTagInfo> homeRoomTagList = DemoCache.getHomeRoomTagList();
        LogUtil.d("InitModel", "parseRoomTagContentChanged -- homeRoomTagList size : " + homeRoomTagList.size());
        if (AbstractC٢٤٤٠.m٨٣٤٨(homeRoomTagList) && AbstractC٢٤٤٠.m٨٣٤٧(list)) {
            LogUtil.d("InitModel", "parseRoomTagContentChanged -- homeRoomTagList size : " + homeRoomTagList.size() + " ; response size : " + list.size());
            DemoCache.putHomeRoomTagList(list);
            CoreManager.notifyClients(InitCoreClient.class, "onInitHomeTabsResult", new Object[0]);
            return;
        }
        if (!AbstractC٢٤٤٠.m٨٣٤٧(list)) {
            LogUtil.d("InitModel", "parseRoomTagContentChanged -- response is null or empty, load local cache.");
            if (AbstractC٢٤٤٠.m٨٣٤٧(homeRoomTagList)) {
                LogUtil.d("InitModel", "parseRoomTagContentChanged -- local cache is valid.");
                return;
            } else {
                LogUtil.d("InitModel", "parseRoomTagContentChanged -- request error, do not put local cache.");
                CoreManager.notifyClients(InitCoreClient.class, "onInitHomeTabsResult", new Object[0]);
                return;
            }
        }
        LogUtil.d("InitModel", "parseRoomTagContentChanged -- response is not null.");
        if (AbstractC٢٤٤٠.m٨٣٤٨(homeRoomTagList)) {
            LogUtil.d("InitModel", "parseRoomTagContentChanged -- homeRoomTagList is null or empty.");
            DemoCache.putHomeRoomTagList(list);
            CoreManager.notifyClients(InitCoreClient.class, "onInitHomeTabsResult", new Object[0]);
            return;
        }
        if (list.size() != homeRoomTagList.size()) {
            LogUtil.d("InitModel", "parseRoomTagContentChanged -- response not equal local cache.");
            DemoCache.putHomeRoomTagList(list);
            CoreManager.notifyClients(InitCoreClient.class, "onInitHomeTabsResult", new Object[0]);
            return;
        }
        LogUtil.d("InitModel", "parseRoomTagContentChanged -- response.size == homeRoomTagList.size.");
        for (int i = 0; i < list.size(); i++) {
            if (!Objects.equals(((VideoRoomTagInfo) list.get(i)).getOnlyStr(), ((VideoRoomTagInfo) homeRoomTagList.get(i)).getOnlyStr())) {
                LogUtil.d("InitModel", "parseRoomTagContentChanged -- changed tab index.");
                DemoCache.putHomeRoomTagList(list);
                CoreManager.notifyClients(InitCoreClient.class, "onInitHomeTabsResult", new Object[0]);
                break;
            }
        }
        LogUtil.d("InitModel", "parseRoomTagContentChanged -- response equal local cache.");
    }

    public static C١٤٦١ m٤٠٧٠() {
        if (f٤٢٢١ == null) {
            synchronized (C١٤٦١.class) {
                try {
                    if (f٤٢٢١ == null) {
                        f٤٢٢١ = new C١٤٦١();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f٤٢٢١;
    }

    public static void m٤٠٧١(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.equals(DemoCache.readSplashPicture()) && AbstractC٠٩٨٦.m٢٩٤٥(str)) {
            return;
        }
        io.reactivex.internal.operators.single.षग़य़ख r3 = new io.reactivex.internal.operators.single.षग़य़ख(new C١٤٥٨(str, 0), 0);
        ओठउख r0 = इॡॵग.षग़य़ख;
        r3.इॡॵग(r0).षग़य़ख(r0).ञड़ख़ॡ(new ConsumerSingleObserver(new C٠٣٧٠(4), new C٠٣٧٠(5)));
    }

    public final void m٤٠٧٢() {
        if (this.f٤٢٢٢) {
            return;
        }
        this.f٤٢٢٢ = true;
        getRequest(UriProvider.getInit(), CommonParamUtil.getDefaultParam(), new HttpRequestCallBack<InitInfo>() { // from class: com.dika.mobile.model.InitModel$3
            public final void onFailure(int i, String str) {
                AbstractC٠٩٨٦.m٢٩١٧(i, "onFailure code=", ", msg=", str, "InitModel");
                this.f٤٢٠٤.f٤٢٢٢ = false;
            }

            public final void onSuccess(String str, Object obj) {
                InitInfo initInfo = (InitInfo) obj;
                C١٤٦١ r3 = this.f٤٢٠٤;
                r3.f٤٢٢٢ = false;
                if (r3.f٤٢٢٣ != null) {
                    AbstractC١٢٩٥.m٣٥١٦().unregisterReceiver(r3.f٤٢٢٣);
                    r3.f٤٢٢٣ = null;
                }
                if (initInfo == null) {
                    return;
                }
                DemoCache.saveInitInfo(initInfo);
                DemoCache.saveInitInfoSavingTime(System.currentTimeMillis());
                SplashComponent splashVo = initInfo.getSplashVo(r3.f٤٢٢٤);
                if (splashVo != null && StringUtils.isEmpty(splashVo.getVggUrl())) {
                    C١٤٦١.m٤٠٧١(splashVo.getPict());
                }
                if (initInfo.getFaceJson() != null) {
                    CoreManager.getCore(IFaceCore.class).onReceiveOnlineFaceJson(initInfo.getFaceJson().getJson());
                }
                DemoCache.saveDressThemeUrl("");
                CoreManager.getCore(IThemeCore.class).getThemeSkinUrl(initInfo.getThemeSkin());
            }
        });
        getRequest(UriProvider.getConfigUrl(), getDefaultParams(), new HttpRequestCallBack<ClientConfigure>() { // from class: com.dika.mobile.model.InitModel$4
            public final void onFailure(int i, String str) {
                AbstractC٠٩٨٦.m٢٩١٧(i, "onFailure code=", ", msg=", str, "InitModel");
                LogUtil.i(str);
            }

            public final void onSuccess(String str, Object obj) {
                ClientConfigure clientConfigure = (ClientConfigure) obj;
                if (clientConfigure == null) {
                    return;
                }
                DemoCache.saveClientConfigure(clientConfigure);
                DemoCache.saveGiftEffectiveThreshold(clientConfigure.getGiftEffectiveThreshold());
                DemoCache.saveBaiShunGameConfigure(clientConfigure.getBaiShunGameConf());
                FirebaseStatisticManager.setUserProperty("newDeviceStatus", String.valueOf(clientConfigure.getNewDeviceStatus()));
                if (DemoCache.readCountryVersionInfo().intValue() != clientConfigure.getCountryVersion() || DemoCache.isReLoadCountryInfo()) {
                    DemoCache.saveCountryVersionInfo(clientConfigure.getCountryVersion());
                    final C١٤٦١ r3 = this.f٤٢٠٥;
                    r3.getClass();
                    r3.getRequest(UriProvider.getCountryList(), CommonParamUtil.getDefaultParam(), new HttpRequestCallBack<List<CountryInfo>>() { // from class: com.dika.mobile.model.InitModel$6
                        public final void onFailure(int i, String str2) {
                            AbstractC٠٩٨٦.m٢٩١٧(i, "onFailure code=", ", msg=", str2, "InitModel");
                            r3.saveUserDefaultCountry();
                        }

                        public final void onSuccess(String str2, Object obj2) {
                            List list = (List) obj2;
                            if (AbstractC٢٤٤٠.m٨٣٤٧(list)) {
                                DemoCache.saveCountryInfo(list);
                                r3.saveUserDefaultCountry();
                            }
                        }
                    });
                }
                StickerFileManager.doRequestStickers();
                FilterManager.doRequestFilters();
            }
        });
        m٤٠٧٣();
    }

    public final void m٤٠٧٣() {
        getRequest(UriProvider.getHomeRoomTagList(), CommonParamUtil.getDefaultParam(), new HttpRequestCallBack<List<VideoRoomTagInfo>>() { // from class: com.dika.mobile.model.InitModel$5
            public final void onFailure(int i, String str) {
                AbstractC٠٩٨٦.m٢٩١٧(i, "onFailure code=", ", msg=", str, "InitModel");
                C١٤٦١ r4 = this.f٤٢٠٦;
                r4.f٤٢٢٥ = 2;
                C١٤٦١.m٤٠٦٩(r4, null);
            }

            public final void onSuccess(String str, Object obj) {
                C١٤٦١ r0 = this.f٤٢٠٦;
                r0.f٤٢٢٥ = 1;
                C١٤٦١.m٤٠٦٩(r0, (List) obj);
            }
        });
    }
}