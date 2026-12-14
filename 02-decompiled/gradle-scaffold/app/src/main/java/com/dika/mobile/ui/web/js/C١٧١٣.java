package com.dika.mobile.ui.web.js;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.fragment.app.AbstractActivityC٠٦٤٤;
import androidx.work.AbstractC١١٧٣;
import androidx.work.impl.utils.RunnableC١٠٧٣;
import com.bumptech.glide.AbstractC١٤٣٤;
import com.dika.mobile.ui.wallet.activity.WalletActivity;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.game.BSGameConfig;
import com.tongdaxing.xchat_core.bean.room.game.BSGetConfigData;
import com.tongdaxing.xchat_core.bean.room.game.BaiShunGameConf;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import org.json.JSONObject;
import p٠١٧.C٢٤٣٦;

public final class C١٧١٣ {

    public String f٧٠٠٣;

    public String f٧٠٠٤;

    public final C٢٤٣٦ f٧٠٠٥;

    public final AbstractActivityC٠٦٤٤ f٧٠٠٦;

    public int f٧٠٠٧;

    public final WebView f٧٠٠٨;

    public long f٧٠٠٩;

    public C١٧١٣(WebView webView, C٢٤٣٦ r2) {
        this.f٧٠٠٨ = webView;
        this.f٧٠٠٥ = r2;
        this.f٧٠٠٦ = r2.getActivity();
    }

    @JavascriptInterface
    public void destroy(String str) throws IllegalStateException, IllegalArgumentException {
        C٢٤٣٦ r2 = this.f٧٠٠٥;
        if (r2.isAdded()) {
            r2.dismissAllowingStateLoss();
        }
    }

    @JavascriptInterface
    public void gameLoaded(String str) throws IllegalStateException {
        C٢٤٣٦ r2 = this.f٧٠٠٥;
        if (r2.isAdded()) {
            r2.hideStatus();
        }
    }

    @JavascriptInterface
    public void gameRecharge(String str) {
        AbstractActivityC٠٦٤٤ r2 = this.f٧٠٠٦;
        if (r2 != null) {
            int i = WalletActivity.f٦٩٦٤;
            आॻख़ऱ.ईॽॺड.ओठउख(r2, 0, false);
        }
    }

    @JavascriptInterface
    public void getConfig(String str) {
        try {
            String strOptString = new JSONObject(str).optString("jsCallback");
            JSONObject jSONObject = new JSONObject(this.f٧٠٠٤);
            String string = jSONObject.has("goldUrl") ? jSONObject.getString("goldUrl") : "";
            BaiShunGameConf baiShunGameConfigure = DemoCache.readBaiShunGameConfigure();
            if (baiShunGameConfigure == null) {
                return;
            }
            BSGetConfigData bSGetConfigData = new BSGetConfigData();
            bSGetConfigData.setAppChannel(baiShunGameConfigure.getAppChannel());
            bSGetConfigData.setAppId(baiShunGameConfigure.getAppid());
            bSGetConfigData.setGameMode("2");
            bSGetConfigData.setGsp(baiShunGameConfigure.getGsp());
            bSGetConfigData.setCode(this.f٧٠٠٣);
            bSGetConfigData.setRoomId(String.valueOf(getRoomId()));
            bSGetConfigData.setUserId(getUid());
            BSGameConfig bSGameConfig = new BSGameConfig();
            bSGameConfig.setCurrencyIcon(string);
            bSGameConfig.setSceneMode(this.f٧٠٠٧);
            bSGetConfigData.setGameConfig(bSGameConfig);
            bSGetConfigData.setLanguage(AbstractC١١٧٣.m٣٢٣٣());
            this.f٧٠٠٨.post(new RunnableC١٠٧٣(8, this, strOptString + "(" + new com.google.gson.ईॽॺड().रझॵऋ(bSGetConfigData) + ")", false));
        } catch (Exception e) {
            LogUtil.i("BaiShun", "getConfig error = " + e.getMessage());
        }
    }

    @JavascriptInterface
    public String getGameConfig() {
        return this.f٧٠٠٤;
    }

    @JavascriptInterface
    public String getLanguage() {
        return AbstractC١٤٣٤.f٤١٥١;
    }

    @JavascriptInterface
    public long getRoomId() {
        long j = this.f٧٠٠٩;
        if (j > 0) {
            return j;
        }
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        if (roomInfo == null) {
            return -1L;
        }
        return roomInfo.getRoomId();
    }

    @JavascriptInterface
    public String getUid() {
        return String.valueOf(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid());
    }
}