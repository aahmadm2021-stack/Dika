package com.dika.mobile.ui.web.js;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import androidx.fragment.app.AbstractActivityC٠٦٤٤;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.appsflyer.internal.RunnableC١٢٧١;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.bumptech.glide.AbstractC١٤٣٤;
import com.dika.mobile.base.fragment.AbstractC١٤٥٣;
import com.dika.mobile.ui.me.shopping.activity.DressUpMallActivity;
import com.dika.mobile.ui.wallet.activity.WalletActivity;
import com.dika.mobile.ui.web.activity.CommonWebViewActivity;
import com.juxiao.library_utils.DeviceUuidFactory;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.JavaUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import com.tongdaxing.xchat_framework.util.util.VersionUtil;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import com.turingfd.sdk.pri_mini.ऐसधर;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import kotlin.jvm.internal.Intrinsics;
import p٠١٥.AbstractC٢٤٢٧;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Self / Owner View Signals: wallet, WalletActivity
 * Domain Role Signals: isRoomOwner
 */

public final class C١٧١٠ {

    public final AbstractC١٤٥٣ f٦٩٩٤;

    public long f٦٩٩٥;

    public final AbstractActivityC٠٦٤٤ f٦٩٩٦;

    public String f٦٩٩٧;

    public C١٧١٠(AbstractC١٤٥٣ r1) {
        this.f٦٩٩٤ = r1;
        this.f٦٩٩٦ = r1.getActivity();
    }

    @JavascriptInterface
    public String canClose() {
        return "0";
    }

    @JavascriptInterface
    public void closeLoadingView() throws IllegalStateException {
        AbstractC١٤٥٣ r0 = this.f٦٩٩٤;
        if (r0 == null || !r0.isAdded()) {
            return;
        }
        r0.hideStatus();
    }

    @JavascriptInterface
    public void closeWin() throws IllegalStateException, IllegalArgumentException {
        AbstractC١٤٥٣ r0 = this.f٦٩٩٤;
        if (r0 == null || !r0.isAdded()) {
            return;
        }
        r0.dismissAllowingStateLoss();
    }

    @JavascriptInterface
    public String getAppName() {
        return "Dika";
    }

    @JavascriptInterface
    public String getAppVersion() {
        return String.valueOf(VersionUtil.getLocalName(AbstractC١٢٩٥.m٣٥١٦()));
    }

    @JavascriptInterface
    public String getArea() {
        return AbstractC١٤٣٤.f٤١٥٠;
    }

    @JavascriptInterface
    public String getDeviceId() {
        return DeviceUuidFactory.getDeviceId(AbstractC١٢٩٥.m٣٥١٦());
    }

    @JavascriptInterface
    public String getDeviceIsSimulator() {
        String networkOperatorName;
        String str = Build.FINGERPRINT;
        if (!str.startsWith("generic") && !str.toLowerCase().contains("vbox") && !str.toLowerCase().contains("test-keys")) {
            String str2 = Build.MODEL;
            if (!str2.contains("google_sdk") && !str2.contains("Emulator") && !str2.contains("Android SDK built for x86") && !Build.MANUFACTURER.contains("Genymotion") && ((!Build.BRAND.startsWith("generic") || !Build.DEVICE.startsWith("generic")) && !"google_sdk".equals(Build.PRODUCT))) {
                TelephonyManager telephonyManager = (TelephonyManager) AbstractC١٢٩٥.m٣٥١٦().getSystemService("phone");
                String lowerCase = "";
                if (telephonyManager == null || (networkOperatorName = telephonyManager.getNetworkOperatorName()) == null) {
                    networkOperatorName = "";
                }
                if (!networkOperatorName.toLowerCase().equals("android")) {
                    Intent intent = new Intent();
                    intent.setData(Uri.parse("tel:123456"));
                    intent.setAction("android.intent.action.DIAL");
                    if (intent.resolveActivity(AbstractC١٢٩٥.m٣٥١٦().getPackageManager()) != null) {
                        try {
                            Process processStart = new ProcessBuilder(new String[]{"/system/bin/cat", "/proc/cpuinfo"}).start();
                            StringBuilder sb = new StringBuilder();
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream(), "utf-8"));
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb.append(line);
                            }
                            bufferedReader.close();
                            lowerCase = sb.toString().toLowerCase();
                        } catch (IOException unused) {
                        }
                        if (!lowerCase.contains("intel") && !lowerCase.contains("amd")) {
                            return "0";
                        }
                    }
                }
            }
        }
        return "1";
    }

    @JavascriptInterface
    public String getGameConfig() {
        return this.f٦٩٩٧;
    }

    @JavascriptInterface
    public String getLanguage() {
        return AbstractC١٤٣٤.f٤١٥١;
    }

    @JavascriptInterface
    public long getPlayRoomId() {
        long j = this.f٦٩٩٥;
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
    public String getPosition() {
        return String.valueOf(0);
    }

    @JavascriptInterface
    public long getRoomId() {
        long j = this.f٦٩٩٥;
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
    public long getRoomType() {
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        if (roomInfo == null) {
            return -1L;
        }
        return roomInfo.getRoomType();
    }

    @JavascriptInterface
    public String getTicket() {
        return ((IAuthCore) CoreManager.getCore(IAuthCore.class)).getTicket();
    }

    @JavascriptInterface
    public String getUid() {
        return String.valueOf(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid());
    }

    @JavascriptInterface
    public String getUserPhoneNumber() {
        UserInfo cacheLoginUserInfo = CoreManager.getCore(IUserCore.class).getCacheLoginUserInfo();
        return (cacheLoginUserInfo == null || TextUtils.isEmpty(cacheLoginUserInfo.getPhone()) || cacheLoginUserInfo.getPhone().equals(String.valueOf(cacheLoginUserInfo.getErbanNo()))) ? "" : cacheLoginUserInfo.getPhone();
    }

    @JavascriptInterface
    public boolean isRoomOwner() {
        return AvRoomDataManager.get().isRoomOwner();
    }

    @JavascriptInterface
    public void openChargePage() {
        AbstractActivityC٠٦٤٤ r0 = this.f٦٩٩٦;
        if (r0 != null) {
            int i = WalletActivity.f٦٩٦٤;
            आॻख़ऱ.ईॽॺड.ओठउख(r0, 0, false);
        }
    }

    @JavascriptInterface
    public void openDressUpMallPage() {
        AbstractActivityC٠٦٤٤ r0 = this.f٦٩٩٦;
        if (r0 == null || !UIUtils.checkActivityValid(r0)) {
            return;
        }
        int i = DressUpMallActivity.f٦٥٢٧;
        नखऴॴ.ञठऐॻ(r0);
    }

    @JavascriptInterface
    public void openPersonPage(String str) {
        AbstractActivityC٠٦٤٤ r0 = this.f٦٩٩٦;
        if (r0 == null || !UIUtils.checkActivityValid(r0)) {
            return;
        }
        long jStr2long = JavaUtil.str2long(str);
        if (jStr2long > 0) {
            ऐसधर.यॿळप(r0, jStr2long);
        }
    }

    @JavascriptInterface
    public void openRoom(String str) {
        AbstractActivityC٠٦٤٤ r0 = this.f٦٩٩٦;
        if (r0 == null || !UIUtils.checkActivityValid(r0)) {
            return;
        }
        long jStr2long = JavaUtil.str2long(str);
        if (jStr2long > 0) {
            यईमज.ओथऱछ.पखऊय(r0, jStr2long, 6);
        }
    }

    @JavascriptInterface
    public void showFullScreenWebView(String str) {
        AbstractActivityC٠٦٤٤ r0 = this.f٦٩٩٦;
        if (r0 == null || !UIUtils.checkActivityValid(r0) || StringUtils.isEmpty(str)) {
            return;
        }
        int i = CommonWebViewActivity.f٦٩٧٤;
        AbstractC٢٤٢٧.m٨٢٤٢(r0, str);
    }

    @JavascriptInterface
    public void showGiftDialog() throws IllegalStateException, IllegalArgumentException {
        AbstractActivityC٠٦٤٤ r0 = this.f٦٩٩٦;
        if (r0 == null || !UIUtils.checkActivityValid(r0)) {
            return;
        }
        AbstractC١٤٥٣ r1 = this.f٦٩٩٤;
        if (r1 != null && r1.isAdded()) {
            r1.dismissAllowingStateLoss();
        }
        r0.runOnUiThread(new RunnableC١٢٧١(1));
    }

    @JavascriptInterface
    public void showLoadingView() throws IllegalStateException, IllegalArgumentException {
        AbstractC١٤٥٣ r0 = this.f٦٩٩٤;
        if (r0 == null || !r0.isAdded()) {
            return;
        }
        r0.showLoading();
    }

    @JavascriptInterface
    public void skipRoomFrame(String str) {
        AbstractActivityC٠٦٤٤ r0;
        try {
            if (!StringUtils.isEmpty(str) && (r0 = this.f٦٩٩٦) != null && UIUtils.checkActivityValid(r0)) {
                Json json = Json.parse(str);
                long jNum_l = json.num_l("roomUid");
                int iNum = json.num("roomType");
                int iNum2 = json.num("gameType");
                json.str("avatar");
                if (jNum_l != -1 && iNum != -1) {
                    AbstractActivityC٠٦٤٤ r1 = this.f٦٩٩٦;
                    Intrinsics.checkNotNullParameter(r1, "activityContext");
                    यईमज.ओथऱछ.छबऩआ(r1, jNum_l, iNum, iNum2, 96);
                }
            }
        } catch (Exception e) {
            AbstractC٠٩٨٦.m٢٩٣٤(e, new StringBuilder("exception_logging e.message="), "ActiveJSInterface");
        }
    }
}