package com.dika.mobile.ui.web.activity;

import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebView;
import com.dika.mobile.model.C١٤٦٠;
import com.dika.mobile.ui.me.wallet.presenter.ChargePresenter;
import com.dika.mobile.ui.web.js.C١٧١١;
import com.dika.mobile.ui.web.js.JSInterface;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.erban.databinding.ActivityCommonWebViewBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.bean.redpacket.WebViewInfo;
import com.tongdaxing.xchat_core.share.IShareCore;
import com.tongdaxing.xchat_core.share.PlatformName;
import com.tongdaxing.xchat_core.share.ShareInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٠٩٠.RunnableC٢٩٠٢;
import p١٤٥.RunnableC٣١٦٤;
import p١٨٥.C٣٣٤٢;
import p٢٦٢.AbstractC٣٧٧٩;
import p٣٢٩.C٤٢٠٨;
import p٣٢٩.InterfaceC٤٢٠٥;

@CreatePresenter(ChargePresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Bomb / LuckyBox Trigger & Claim
 * Detected Roles: Bomb / LuckyBox / Red-Packet Mechanics
 * Self / Owner View Signals: wallet
 * Domain Role Signals: redpacket
 */
public final class CommonWebViewActivity extends AbstractC٣٧٧٩ implements InterfaceC٤٢٠٥ {

    public static final /* synthetic */ int f٦٩٧٤ = 0;

    public int f٦٩٧٥;

    public int f٦٩٧٦;

    public ActivityCommonWebViewBinding f٦٩٧٩;

    public final RunnableC٢٩٠٢ f٦٩٧٨ = new RunnableC٢٩٠٢(this, 10);

    public final C١٤٦٠ f٦٩٧٧ = new C١٤٦٠(this, 4);

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final boolean onBackPressedHandled() {
        m١٠٨٤٣();
        if (!m١٠٨٤٣().f٦٩٨٤) {
            return false;
        }
        JSInterface jSInterface = m١٠٨٤٣();
        jSInterface.f٦٩٨١.evaluateJavascript("userReturn()", new C١٧١١(0));
        return true;
    }

    @Override // p٢٦٢.AbstractC٣٧٧٩, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        super.onDestroy();
        C١٤٦٠ r0 = this.f٦٩٧٧;
        if (r0 != null) {
            C٣٣٤٢.m١٠٠٣٣(this).m١٠٠٣٦(r0);
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        Integer numValueOf = keyEvent != null ? Integer.valueOf(keyEvent.getSource()) : null;
        if (numValueOf == null || numValueOf.intValue() != 257) {
            return super.onKeyDown(i, keyEvent);
        }
        if (i != 4) {
            return true;
        }
        m١٠٨٤٣();
        if (m١٠٨٤٣().f٦٩٨٤) {
            m١٠٨٤٣().f٦٩٨١.evaluateJavascript("userReturn()", new C١٧١١(0));
            return true;
        }
        ActivityCommonWebViewBinding activityCommonWebViewBinding = this.f٦٩٧٩;
        if (activityCommonWebViewBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        if (!activityCommonWebViewBinding.webview.canGoBack()) {
            return super.onKeyDown(i, keyEvent);
        }
        ActivityCommonWebViewBinding activityCommonWebViewBinding2 = this.f٦٩٧٩;
        if (activityCommonWebViewBinding2 != null) {
            activityCommonWebViewBinding2.webview.goBack();
            return true;
        }
        Intrinsics.थछबॼ("_binding");
        throw null;
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onResume() {
        super.onResume();
        JSInterface jSInterface = m١٠٨٤٣();
        jSInterface.f٦٩٨١.evaluateJavascript("onWebViewWillAppear()", new C١٧١١(0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٣٢٩.InterfaceC٤٢٠٥
    public final void mo١١٣٧٥(PlatformName platformName, ShareInfo shareInfo) {
        Intrinsics.checkNotNullParameter(platformName, "platform");
        CoreManager.getCore(IShareCore.class).shareInfo(this, shareInfo, platformName);
    }

    public final void m٦٥١٠() throws IllegalStateException, IllegalArgumentException {
        Log.d("测试H5功能", "shareCurrentWebView");
        WebViewInfo webViewInfo = this.f١٣٥٦٦;
        if (webViewInfo != null) {
            ShareInfo shareInfo = new ShareInfo();
            shareInfo.text = webViewInfo.getTitle();
            shareInfo.linkUrl = webViewInfo.getShowUrl();
            C٤٢٠٨ r0 = new C٤٢٠٨(shareInfo, 4);
            r0.m١١٣٧٩(this);
            showDialogFragment(r0);
        }
    }

    public final void m٦٥١١() {
        m١٠٨٤٣();
        if (m١٠٨٤٣().f٦٩٨٤) {
            JSInterface jSInterface = m١٠٨٤٣();
            jSInterface.f٦٩٨١.evaluateJavascript("userReturn()", new C١٧١١(0));
            return;
        }
        ActivityCommonWebViewBinding activityCommonWebViewBinding = this.f٦٩٧٩;
        if (activityCommonWebViewBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        if (!activityCommonWebViewBinding.webview.canGoBack()) {
            finish();
            return;
        }
        ActivityCommonWebViewBinding activityCommonWebViewBinding2 = this.f٦٩٧٩;
        if (activityCommonWebViewBinding2 != null) {
            activityCommonWebViewBinding2.webview.goBack();
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // p٢٦٢.AbstractC٣٧٧٩
    public final WebView mo١٠٨٤١() {
        ActivityCommonWebViewBinding activityCommonWebViewBinding = this.f٦٩٧٩;
        if (activityCommonWebViewBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        WebView webView = activityCommonWebViewBinding.webview;
        Intrinsics.checkNotNullExpressionValue(webView, "webview");
        return webView;
    }

    public final AppToolBar m٦٥١٣() {
        ActivityCommonWebViewBinding activityCommonWebViewBinding = this.f٦٩٧٩;
        if (activityCommonWebViewBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppToolBar appToolBar = activityCommonWebViewBinding.toolbar;
        Intrinsics.checkNotNullExpressionValue(appToolBar, "toolbar");
        return appToolBar;
    }

    @Override // com.dika.mobile.ui.me.wallet.activity.AbstractC١٦٩٨
    public final void mo٦٥١٤(String str) {
        Intrinsics.checkNotNullParameter(str, "result");
        runOnUiThread(new RunnableC٣١٦٤(12, this, str));
    }

    @Override // p٢٦٢.AbstractC٣٧٧٩, com.dika.mobile.ui.me.wallet.activity.AbstractC١٦٩٨, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}