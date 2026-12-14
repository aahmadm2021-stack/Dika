package com.dika.mobile.ui.web.js;

import android.content.ContentValues;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Base64;
import android.util.Log;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.room.RunnableC٠٩١٢;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.blankj.utilcode.util.C١٣٠٧;
import com.bumptech.glide.AbstractC١٤٣٤;
import com.dika.mobile.room.avroom.fragment.audio.RunnableC١٤٧٣;
import com.dika.mobile.ui.MainActivity;
import com.dika.mobile.ui.me.setting.activity.SettingActivity;
import com.dika.mobile.ui.me.shopping.activity.DressUpMallActivity;
import com.dika.mobile.ui.me.user.activity.UserInfoModifyActivity;
import com.dika.mobile.ui.me.wallet.presenter.PayPresenter;
import com.dika.mobile.ui.wallet.activity.WalletActivity;
import com.dika.mobile.ui.web.activity.CommonWebViewActivity;
import com.faceunity.wrapper.faceunity;
import com.juxiao.jni.JniUtils;
import com.juxiao.library_utils.DeviceUuidFactory;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack;
import com.tongdaxing.erban.libcommon.net.rxnet.client.OkHttpManager;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.JsResponseInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.nim.INimMessageCoreClient;
import com.tongdaxing.xchat_core.pay.bean.ChargeItemInfo;
import com.tongdaxing.xchat_core.photo.VideoFileInfo;
import com.tongdaxing.xchat_core.share.ShareInfo;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.UriConfig;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import com.tongdaxing.xchat_framework.util.avd.SimulatorCheckUtil;
import com.tongdaxing.xchat_framework.util.util.JavaUtil;
import com.tongdaxing.xchat_framework.util.util.SignUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import com.tongdaxing.xchat_framework.util.util.VersionUtil;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import com.turingfd.sdk.pri_mini.ऐसधर;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p١٤٥.RunnableC٣١٦٤;
import p١٥٢.AbstractC٣١٩٠;
import p٢٤٥.InterfaceC٣٧٠٨;
import p٢٦١.C٣٧٧٤;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Self / Owner View, Host / Room Owner vs Audience
 * Self / Owner View Signals: currentUid, wallet, WalletActivity
 * Domain Role Signals: isRoomOwner
 */

public final class JSInterface {

    public static final /* synthetic */ int f٦٩٨٠ = 0;

    public final WebView f٦٩٨١;

    public int f٦٩٨٢;

    public final CommonWebViewActivity f٦٩٨٣;

    public boolean f٦٩٨٤ = false;

    public JSInterface(WebView webView, CommonWebViewActivity commonWebViewActivity) {
        this.f٦٩٨١ = webView;
        this.f٦٩٨٣ = commonWebViewActivity;
    }

    public static ArrayMap m٦٥١٥(Map map) {
        ArrayMap arrayMap = new ArrayMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                arrayMap.put((String) entry.getKey(), entry.getValue().toString());
            }
        }
        return arrayMap;
    }

    @JavascriptInterface
    public String buildRequest(String str) {
        try {
            String str2 = JniUtils.षग़य़ख(this.f٦٩٨٣, str);
            LogUtil.e("buildRequest:" + str2);
            return str2;
        } catch (Exception e) {
            AbstractC٠٩٨٦.m٢٩٣٤(e, new StringBuilder("exception_logging e.message="), "JSInterface");
            return null;
        }
    }

    @JavascriptInterface
    public void closeWin() {
        CommonWebViewActivity commonWebViewActivity = this.f٦٩٨٣;
        commonWebViewActivity.runOnUiThread(new RunnableC١٧٠٩(this, 0));
        commonWebViewActivity.finish();
    }

    @JavascriptInterface
    public void controlReturn(int i) {
        this.f٦٩٨٤ = i == 1;
    }

    @JavascriptInterface
    public String encryptSignKey(String str) {
        if (StringUtils.isEmpty(str)) {
            return "";
        }
        try {
            String sign = SignUtils.getSign(str.concat(JniUtils.getDk(this.f٦٩٨٣)));
            LogUtil.d("encryptSignKey : " + sign);
            return sign;
        } catch (Exception e) {
            AbstractC٠٩٨٦.m٢٩٣٤(e, new StringBuilder("exception_logging e.message="), "JSInterface");
            return "";
        }
    }

    @JavascriptInterface
    public String extractResponse(String str) {
        try {
            return JniUtils.ओथऱछ(this.f٦٩٨٣, str);
        } catch (Exception e) {
            AbstractC٠٩٨٦.m٢٩٣٤(e, new StringBuilder("exception_logging e.message="), "JSInterface");
            return null;
        }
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
    public String getCommonParams() {
        return CommonParamUtil.getDefaultParam().toString();
    }

    @JavascriptInterface
    public int getCurrentTimezoneOffsetHours() {
        return (int) TimeUnit.MILLISECONDS.toHours(TimeZone.getDefault().getOffset(System.currentTimeMillis()));
    }

    @JavascriptInterface
    public String getDeviceId() {
        return DeviceUuidFactory.getDeviceId(AbstractC١٢٩٥.m٣٥١٦());
    }

    @JavascriptInterface
    public String getDeviceIsSimulator() {
        return StringUtils.isNotEmpty(SimulatorCheckUtil.getCurrSimulatorEnv()) ? "1" : "0";
    }

    @JavascriptInterface
    public String getLanguage() {
        return AbstractC١٤٣٤.f٤١٥١;
    }

    @JavascriptInterface
    public String getPosition() {
        return String.valueOf(this.f٦٩٨٢);
    }

    @JavascriptInterface
    public long getRoomId() {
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
    public void httpRequest(int i, final String str, String str2, String str3) {
        try {
            ArrayMap arrayMap = m٦٥١٥(JsonParser.toMap(str2));
            ArrayMap defaultParam = CommonParamUtil.getDefaultParam(m٦٥١٥(JsonParser.toMap(str3)));
            defaultParam.put("ticket", ((IAuthCore) AbstractC٠٩٨٦.m٢٩٢٠((IAuthCore) CoreManager.getCore(IAuthCore.class), defaultParam, "uid", IAuthCore.class)).getTicket());
            String strConcat = UriConfig.JAVA_WEB_URL.concat(str);
            if (i == 1) {
                OkHttpManager.getInstance().doPostRequest(strConcat, arrayMap, defaultParam, new MyCallBack<String>() { // from class: com.dika.mobile.ui.web.js.JSInterface.1
                    public final void onError(Exception exc) {
                        LogUtil.w("JSInterface", "onError e=" + exc);
                        JSInterface.this.m٦٥١٧(str, "", exc.getMessage(), true);
                    }

                    public final void onResponse(Object obj) {
                        JSInterface.this.m٦٥١٧(str, (String) obj, "", false);
                    }
                });
            } else {
                OkHttpManager.getInstance().getRequest(strConcat, arrayMap, defaultParam, new MyCallBack<String>() { // from class: com.dika.mobile.ui.web.js.JSInterface.2
                    public final void onError(Exception exc) {
                        LogUtil.w("JSInterface", "onError e=" + exc);
                        JSInterface.this.m٦٥١٧(str, "", exc.getMessage(), true);
                    }

                    public final void onResponse(Object obj) {
                        JSInterface.this.m٦٥١٧(str, (String) obj, "", false);
                    }
                });
            }
        } catch (Exception e) {
            LogUtil.w("JSInterface", "exception_logging e.message=" + e.getMessage());
            m٦٥١٧(str, "", e.getMessage(), true);
        }
    }

    @JavascriptInterface
    public boolean isRoomOwner() {
        return AvRoomDataManager.get().isRoomOwner();
    }

    @JavascriptInterface
    public void onInviteToJoinAgencySuccess(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            long j = jSONObject.getLong("id");
            CoreManager.notifyClients(INimMessageCoreClient.class, "onRefreshLocalMessageList", new Object[]{Long.valueOf(j), jSONObject.getString("uuid")});
        } catch (Exception e) {
            AbstractC٠٩٨٦.m٢٩٣٤(e, new StringBuilder("exception_logging e.message="), "JSInterface");
        }
    }

    @JavascriptInterface
    public void openChargePage() {
        CommonWebViewActivity commonWebViewActivity = this.f٦٩٨٣;
        int i = WalletActivity.f٦٩٦٤;
        आॻख़ऱ.ईॽॺड.ओठउख(commonWebViewActivity, 0, false);
    }

    @JavascriptInterface
    public void openDressUpMallPage() {
        CommonWebViewActivity commonWebViewActivity = this.f٦٩٨٣;
        int i = DressUpMallActivity.f٦٥٢٧;
        नखऴॴ.ञठऐॻ(commonWebViewActivity);
    }

    @JavascriptInterface
    public void openPersonPage(String str) {
        LogUtil.i("JSInterface", "openPersonPage：" + str);
        long jStr2long = JavaUtil.str2long(str);
        if (jStr2long > 0) {
            ऐसधर.यॿळप(this.f٦٩٨٣, jStr2long);
        }
    }

    @JavascriptInterface
    public void openRoom(String str) {
        LogUtil.i("JSInterface", "openRoom：" + str);
        long jStr2long = JavaUtil.str2long(str);
        if (jStr2long > 0) {
            यईमज.ओथऱछ.पखऊय(this.f٦٩٨٣, jStr2long, 6);
        }
    }

    @JavascriptInterface
    public void openSharePage() {
        Log.d("测试H5功能", "openSharePage");
        this.f٦٩٨٣.runOnUiThread(new RunnableC١٧٠٩(this, 1));
    }

    @JavascriptInterface
    public void openSharePageWithInfo(String str) {
        CommonWebViewActivity commonWebViewActivity = this.f٦٩٨٣;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ShareInfo shareInfo = (ShareInfo) JsonParser.fromJson(str, ShareInfo.class);
            if (shareInfo == null) {
                return;
            }
            commonWebViewActivity.runOnUiThread(new RunnableC٠٩١٢(11, this, shareInfo));
        } catch (Exception e) {
            AbstractC٠٩٨٦.m٢٩٣٤(e, new StringBuilder("exception_logging e.message="), "JSInterface");
        }
    }

    @JavascriptInterface
    public void requestImageChooser() {
        this.f٦٩٨٣.m١٠٨٤٥(0, 0, 0);
    }

    @JavascriptInterface
    public void requestImageChooserNoCrop() {
        this.f٦٩٨٣.m١٠٨٤٥(0, 0, 0);
    }

    @JavascriptInterface
    public void requestImageChooserWithCropRate(int i, int i2) {
        this.f٦٩٨٣.m١٠٨٤٥(0, i, i2);
    }

    @JavascriptInterface
    public void requestImageChooserWithType(int i) {
        this.f٦٩٨٣.m١٠٨٤٥(i, 0, 0);
    }

    @JavascriptInterface
    public void requestImageChooserWithTypeNoCrop(int i) {
        this.f٦٩٨٣.m١٠٨٤٥(i, 0, 0);
    }

    @JavascriptInterface
    public void requestImageChooserWithTypeWithCropRate(int i, int i2, int i3) {
        this.f٦٩٨٣.m١٠٨٤٥(i, i2, i3);
    }

    @JavascriptInterface
    public void requestVideo() {
        CommonWebViewActivity commonWebViewActivity = this.f٦٩٨٣;
        VideoFileInfo videoFileInfo = new VideoFileInfo();
        videoFileInfo.type = 1;
        videoFileInfo.setTargetPath("videoRoomAuthVideo" + ((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid() + "-" + System.currentTimeMillis());
        videoFileInfo.maxSecond = 15;
        videoFileInfo.minSecond = 10;
        videoFileInfo.maxLength = 41943040L;
        commonWebViewActivity.runOnUiThread(new RunnableC٣١٦٤(11, commonWebViewActivity, videoFileInfo));
    }

    @JavascriptInterface
    public void requestVideoWithInfo(String str) {
        CommonWebViewActivity commonWebViewActivity = this.f٦٩٨٣;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            VideoFileInfo videoFileInfo = (VideoFileInfo) JsonParser.fromJson(str, VideoFileInfo.class);
            if (videoFileInfo != null) {
                commonWebViewActivity.runOnUiThread(new RunnableC٣١٦٤(11, commonWebViewActivity, videoFileInfo));
            }
        } catch (Exception e) {
            AbstractC٠٩٨٦.m٢٩٣٤(e, new StringBuilder("requestVideoWithInfo e.message="), "JSInterface");
        }
    }

    @JavascriptInterface
    public void saveImageToAlbums(String str) {
        String[] strArrSplit = str.split(",");
        if (strArrSplit.length < 2) {
            return;
        }
        CommonWebViewActivity commonWebViewActivity = this.f٦٩٨٣;
        byte[] bArrDecode = Base64.decode(strArrSplit[1], 2);
        try {
            BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length).compress(Bitmap.CompressFormat.JPEG, 100, commonWebViewActivity.getContentResolver().openOutputStream(commonWebViewActivity.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new ContentValues())));
            C١٣٠٧.m٣٥٤٠(0, commonWebViewActivity.getString(R.string.save_success));
        } catch (Exception e) {
            LogUtil.w("JSInterface", "exception_logging e.message=" + e.getMessage());
            C١٣٠٧.m٣٥٤٠(0, commonWebViewActivity.getString(R.string.picture_save_fail));
        }
    }

    @JavascriptInterface
    public void setupNavigationBarBackgroundColor(String str) {
        CommonWebViewActivity commonWebViewActivity = this.f٦٩٨٣;
        try {
            String string = new JSONObject(str).getString("color");
            if (commonWebViewActivity.m٦٥١٣() != null) {
                commonWebViewActivity.runOnUiThread(new RunnableC١٧٠٨(this, string, 1));
            }
        } catch (Exception e) {
            AbstractC٠٩٨٦.m٢٩٣٤(e, new StringBuilder("exception_logging ex.message="), "JSInterface");
        }
    }

    @JavascriptInterface
    public void setupNavigationBarItemStyle(String str) {
        CommonWebViewActivity commonWebViewActivity = this.f٦٩٨٣;
        try {
            int i = new JSONObject(str).getInt("style");
            if (commonWebViewActivity.m٦٥١٣() != null) {
                commonWebViewActivity.runOnUiThread(new RunnableC١٧١٤(this, i, 0));
            }
        } catch (Exception e) {
            AbstractC٠٩٨٦.m٢٩٣٤(e, new StringBuilder("exception_logging ex.message="), "JSInterface");
        }
    }

    @JavascriptInterface
    public void setupNavigationBarRightItem(String str) {
        CommonWebViewActivity commonWebViewActivity = this.f٦٩٨٣;
        if (commonWebViewActivity.isFinishing() || commonWebViewActivity.isDestroyed()) {
            return;
        }
        commonWebViewActivity.runOnUiThread(new RunnableC١٧٠٨(this, str, 0));
    }

    @JavascriptInterface
    public void showOpenLifeVerifyDialog(String str) {
        CommonWebViewActivity commonWebViewActivity = this.f٦٩٨٣;
        try {
            if (!StringUtils.isEmpty(str) && UIUtils.checkActivityValid(commonWebViewActivity)) {
                Json json = Json.parse(str);
                commonWebViewActivity.runOnUiThread(new RunnableC١٧١٢(this, json.num("realNameStatus"), json.num("laborUnionStatus"), 0));
            }
        } catch (Exception e) {
            AbstractC٠٩٨٦.m٢٩٣٤(e, new StringBuilder("showOpenLifeVerifyDialog e.message="), "JSInterface");
        }
    }

    @JavascriptInterface
    public void showShareButton(boolean z) {
        CommonWebViewActivity commonWebViewActivity = this.f٦٩٨٣;
        if (commonWebViewActivity.m٦٥١٣() != null) {
            commonWebViewActivity.runOnUiThread(new RunnableC١٤٧٣(this, z, 4));
        }
    }

    @JavascriptInterface
    public void skipBindPhone() {
        CommonWebViewActivity commonWebViewActivity = this.f٦٩٨٣;
        commonWebViewActivity.getDialogManager().अधबह();
        final PayPresenter payPresenter = (PayPresenter) commonWebViewActivity.getMvpPresenter();
        C٣٧٧٤ r1 = payPresenter.m٦٤١٧();
        HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.dika.mobile.ui.me.wallet.presenter.PayPresenter$isPhone$1
            public final void onFailure(int i, String str) {
                AbstractC٠٩٨٦.m٢٩١٧(i, "onFailure code=", ", msg=", str, "PayPresenter");
                InterfaceC٣٧٠٨ r4 = (InterfaceC٣٧٠٨) payPresenter.getMvpView();
                if (r4 != null) {
                    r4.dismissDialog();
                    r4.mo١٠٨٤٤();
                }
            }

            public final void onSuccess(String str, Object obj) {
                InterfaceC٣٧٠٨ r2 = (InterfaceC٣٧٠٨) payPresenter.getMvpView();
                if (r2 != null) {
                    r2.dismissDialog();
                    r2.mo١٠٨٤٢();
                }
            }
        };
        r1.getRequest(UriProvider.isPhones(), r1.getDefaultParams(), httpRequestCallBack);
    }

    @JavascriptInterface
    public void skipRoomFrame(String str) {
        try {
            if (StringUtils.isEmpty(str)) {
                return;
            }
            CommonWebViewActivity commonWebViewActivity = this.f٦٩٨٣;
            if (UIUtils.checkActivityValid(commonWebViewActivity)) {
                Json json = Json.parse(str);
                long jNum_l = json.num_l("roomUid");
                int iNum = json.num("roomType");
                int iNum2 = json.num("gameType");
                json.str("avatar");
                if (jNum_l != -1 && iNum != -1) {
                    Intrinsics.checkNotNullParameter(commonWebViewActivity, "activityContext");
                    यईमज.ओथऱछ.छबऩआ(commonWebViewActivity, jNum_l, iNum, iNum2, 96);
                }
            }
        } catch (Exception e) {
            AbstractC٠٩٨٦.m٢٩٣٤(e, new StringBuilder("exception_logging e.message="), "JSInterface");
        }
    }

    @JavascriptInterface
    public void skipToEditPersonalInfo() {
        long currentUid = ((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid();
        CommonWebViewActivity commonWebViewActivity = this.f٦٩٨٣;
        int i = UserInfoModifyActivity.f٦٦٢٩;
        Intrinsics.checkNotNullParameter(commonWebViewActivity, "context");
        Intent intent = new Intent(commonWebViewActivity, UserInfoModifyActivity.class);
        intent.putExtra("USER_ID", currentUid);
        commonWebViewActivity.startActivity(intent);
    }

    @JavascriptInterface
    public void skipToHome() {
        int i = MainActivity.f٦٢٣٦;
        CommonWebViewActivity commonWebViewActivity = this.f٦٩٨٣;
        Intrinsics.checkNotNullParameter(commonWebViewActivity, "context");
        Intent intent = new Intent(commonWebViewActivity, MainActivity.class);
        intent.putExtra("index", 0);
        commonWebViewActivity.startActivity(intent);
    }

    @JavascriptInterface
    public void skipToSetting() {
        CommonWebViewActivity commonWebViewActivity = this.f٦٩٨٣;
        commonWebViewActivity.startActivity(new Intent(commonWebViewActivity, SettingActivity.class));
    }

    public final void m٦٥١٦(String str) {
        this.f٦٩٨١.evaluateJavascript(AbstractC٣١٩٠.m٩٧٨٥("onImageChooserResult('", str, "')"), new C١٧١١(0));
    }

    public final void m٦٥١٧(String str, String str2, String str3, boolean z) {
        JsResponseInfo jsResponseInfo = new JsResponseInfo();
        jsResponseInfo.setUrlController(str);
        jsResponseInfo.setRequestError(z);
        jsResponseInfo.setBodyString(str2);
        jsResponseInfo.setErrorMsg(str3);
        this.f٦٩٨١.evaluateJavascript(AbstractC٣١٩٠.m٩٧٨٥("onHttpResponse(", JsonParser.toJson(jsResponseInfo), ")"), new C١٧١١(0));
    }

    public final void m٦٥١٨(String str) {
        this.f٦٩٨١.evaluateJavascript(AbstractC٣١٩٠.m٩٧٨٥("onVideoChooserResult('", str, "')"), new C١٧١١(0));
    }

    @JavascriptInterface
    public void openChargePage(String str) {
        CommonWebViewActivity commonWebViewActivity = this.f٦٩٨٣;
        if (TextUtils.isEmpty(str)) {
            LogUtil.d("JSInterface", "openChargePage >> data error : " + str);
            return;
        }
        try {
            Json json = Json.parse(str);
            String str2 = json.str("productId");
            if (json.boo("arouse") && StringUtils.isNotEmpty(str2)) {
                ChargeItemInfo chargeItemInfo = new ChargeItemInfo();
                chargeItemInfo.setChargeProdId(str2);
                commonWebViewActivity.f٦٨٣٣ = chargeItemInfo;
                commonWebViewActivity.m٦٣٩١();
                return;
            }
            LogUtil.d("JSInterface", "openChargePage startFromWeb");
            int i = WalletActivity.f٦٩٦٤;
            Intrinsics.checkNotNullParameter(commonWebViewActivity, "context");
            Intent intent = new Intent(commonWebViewActivity, WalletActivity.class);
            intent.putExtra("RECHARGE_TYPE", 0);
            intent.setFlags(faceunity.FUAITYPE_HUMAN_PROCESSOR_SEGMENTATION);
            intent.putExtra("REQ_TYPE", "web");
            commonWebViewActivity.startActivity(intent);
        } catch (Exception e) {
            AbstractC٠٩٨٦.m٢٩٣٤(e, new StringBuilder("exception_logging e.message="), "JSInterface");
        }
    }
}