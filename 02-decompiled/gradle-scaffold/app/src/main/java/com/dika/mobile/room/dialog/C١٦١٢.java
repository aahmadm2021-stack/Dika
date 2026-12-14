package com.dika.mobile.room.dialog;

import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.room.C٠٩٢٥;
import com.bumptech.glide.AbstractC١٤١٧;
import com.dika.mobile.room.avroom.widget.game.WebGameView;
import com.google.android.gms.auth.api.signin.internal.C١٨١٤;
import com.google.android.gms.measurement.internal.C٢٠٨٨;
import com.google.android.material.internal.C٢٢٥٨;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import kotlin.jvm.internal.Intrinsics;
import p٠١٧.C٢٤٣٣;
import p٠١٧.C٢٤٣٦;
import p٠١٧.C٢٤٣٧;
import p٠٢٠.C٢٤٦٢;
import p٠٢٠.DialogInterfaceC٢٤٨٨;

public final class C١٦١٢ extends WebViewClient {

    public final /* synthetic */ int f٥٨٥٧;

    public final /* synthetic */ Object f٥٨٥٨;

    public /* synthetic */ C١٦١٢(Object obj, int i) {
        this.f٥٨٥٧ = i;
        this.f٥٨٥٨ = obj;
    }

    public void onPageFinished(WebView webView, String str) throws IllegalStateException {
        switch (this.f٥٨٥٧) {
            case 0:
                Intrinsics.checkNotNullParameter(webView, "view");
                Intrinsics.checkNotNullParameter(str, "url");
                super.onPageFinished(webView, str);
                ((C١٦٠٧) this.f٥٨٥٨).hideStatus();
                break;
            case 1:
            default:
                super.onPageFinished(webView, str);
                break;
            case 2:
                super.onPageFinished(webView, str);
                ((C٢٤٣٦) this.f٥٨٥٨).hideStatus();
                break;
            case 3:
                super.onPageFinished(webView, str);
                ((C٢٤٣٧) this.f٥٨٥٨).hideStatus();
                break;
            case 4:
                super.onPageFinished(webView, str);
                C٢٤٣٣ r2 = (C٢٤٣٣) this.f٥٨٥٨;
                if (r2.f٩٤٩٦) {
                    r2.hideStatus();
                }
                break;
        }
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) throws IllegalStateException, IllegalArgumentException {
        switch (this.f٥٨٥٧) {
            case 0:
                Intrinsics.checkNotNullParameter(webView, "view");
                Intrinsics.checkNotNullParameter(str, "url");
                super.onPageStarted(webView, str, bitmap);
                ((C١٦٠٧) this.f٥٨٥٨).showLoading();
                break;
            case 1:
            default:
                super.onPageStarted(webView, str, bitmap);
                break;
            case 2:
                super.onPageStarted(webView, str, bitmap);
                ((C٢٤٣٦) this.f٥٨٥٨).showLoading();
                break;
            case 3:
                super.onPageStarted(webView, str, bitmap);
                ((C٢٤٣٧) this.f٥٨٥٨).showLoading();
                break;
            case 4:
                super.onPageStarted(webView, str, bitmap);
                C٢٤٣٣ r2 = (C٢٤٣٣) this.f٥٨٥٨;
                if (r2.f٩٤٩٦) {
                    r2.showLoading();
                }
                break;
        }
    }

    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        int i = 20;
        Object obj = this.f٥٨٥٨;
        switch (this.f٥٨٥٧) {
            case 0:
                Intrinsics.checkNotNullParameter(webResourceError, "error");
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceError.getErrorCode() == -2) {
                    ऱॠटऄ.ॺलऎऑ r6 = C١٦٠٧.f٥٨٣٩;
                    C١٦٠٧ r2 = (C١٦٠٧) obj;
                    if (r2.f٩٤٩٥ && NetworkUtils.isNetworkStrictlyAvailable(r2.f٤١٩٤)) {
                        Object obj2 = com.tongdaxing.erban.libcommon.net.ॺलऎऑ.ळउॷठ;
                        AbstractC١٤١٧.m٣٨٥٦().षग़य़ख(3, new C١٨١٤(r2, i));
                        break;
                    }
                }
                break;
            case 1:
            default:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                break;
            case 2:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceError.getErrorCode() == -2) {
                    C٢٤٣٦ r3 = (C٢٤٣٦) obj;
                    if (r3.f٩٥١٢ && NetworkUtils.isNetworkStrictlyAvailable(r3.f٤١٩٤)) {
                        Object obj3 = com.tongdaxing.erban.libcommon.net.ॺलऎऑ.ळउॷठ;
                        AbstractC١٤١٧.m٣٨٥٦().षग़य़ख(3, new C٢٠٨٨(this, 24));
                        break;
                    }
                }
                break;
            case 3:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceError.getErrorCode() == -2) {
                    C٢٤٣٧ r4 = (C٢٤٣٧) obj;
                    if (r4.f٩٥١٧ && NetworkUtils.isNetworkStrictlyAvailable(r4.f٤١٩٤)) {
                        Object obj4 = com.tongdaxing.erban.libcommon.net.ॺलऎऑ.ळउॷठ;
                        AbstractC١٤١٧.m٣٨٥٦().षग़य़ख(3, new C٢٢٥٨(this, i));
                        break;
                    }
                }
                break;
            case 4:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceError.getErrorCode() == -2) {
                    C٢٤٣٣ r5 = (C٢٤٣٣) obj;
                    if (r5.f٩٤٩٥ && NetworkUtils.isNetworkStrictlyAvailable(r5.f٤١٩٤)) {
                        Object obj5 = com.tongdaxing.erban.libcommon.net.ॺलऎऑ.ळउॷठ;
                        AbstractC١٤١٧.m٣٨٥٦().षग़य़ख(3, new C٢٠٨٨(this, 25));
                        break;
                    }
                }
                break;
        }
    }

    public final void onReceivedSslError(WebView webView, final SslErrorHandler sslErrorHandler, SslError sslError) {
        switch (this.f٥٨٥٧) {
            case 0:
                Intrinsics.checkNotNullParameter(webView, "view");
                Intrinsics.checkNotNullParameter(sslErrorHandler, "handler");
                Intrinsics.checkNotNullParameter(sslError, "error");
                C١٦٠٧ r0 = (C١٦٠٧) this.f٥٨٥٨;
                LogUtil.d(r0.f٥٨٤٣, sslError.toString());
                C٠٩٢٥ r7 = new C٠٩٢٥(r0.f٤١٩٤);
                r7.m٢٧٧٣();
                final int i = 0;
                r7.m٢٧٧٠(webView.getContext().getResources().getString(R.string.continue_to), new DialogInterface.OnClickListener() { // from class: com.dika.mobile.room.dialog.रझॵऋ
                    public final void onClick(DialogInterface dialogInterface, int i2) {
                        SslErrorHandler sslErrorHandler2 = sslErrorHandler;
                        switch (i) {
                            case 0:
                                ऱॠटऄ.ॺलऎऑ r2 = C١٦٠٧.f٥٨٣٩;
                                sslErrorHandler2.proceed();
                                break;
                            default:
                                ऱॠटऄ.ॺलऎऑ r3 = C١٦٠٧.f٥٨٣٩;
                                sslErrorHandler2.cancel();
                                break;
                        }
                    }
                });
                final int i2 = 1;
                r7.m٢٧٧٥(webView.getContext().getResources().getString(R.string.la), new DialogInterface.OnClickListener() { // from class: com.dika.mobile.room.dialog.रझॵऋ
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        SslErrorHandler sslErrorHandler2 = sslErrorHandler;
                        switch (i2) {
                            case 0:
                                ऱॠटऄ.ॺलऎऑ r2 = C١٦٠٧.f٥٨٣٩;
                                sslErrorHandler2.proceed();
                                break;
                            default:
                                ऱॠटऄ.ॺलऎऑ r3 = C١٦٠٧.f٥٨٣٩;
                                sslErrorHandler2.cancel();
                                break;
                        }
                    }
                });
                DialogInterfaceC٢٤٨٨ r5 = r7.m٢٧٦٩();
                Intrinsics.checkNotNullExpressionValue(r5, "create(...)");
                if (r0.checkActivityValid()) {
                    r5.show();
                }
                break;
            case 1:
                Intrinsics.checkNotNullParameter(webView, "view");
                Intrinsics.checkNotNullParameter(sslErrorHandler, "handler");
                Intrinsics.checkNotNullParameter(sslError, "error");
                com.hl.cocos.container.ञड़ख़ॡ r8 = (com.hl.cocos.container.ञड़ख़ॡ) this.f٥٨٥٨;
                if (r8.थछबॼ) {
                    sslErrorHandler.cancel();
                } else {
                    try {
                        r8.थछबॼ = true;
                        C٠٩٢٥ r9 = new C٠٩٢٥(webView.getContext());
                        ((C٢٤٦٢) r9.f٢٤٥٣).f٩٧٦٣ = "warning error ssl cert invalid";
                        r9.m٢٧٧٠("ok", new com.hl.cocos.container.ओथऱछ(sslErrorHandler, 0));
                        r9.m٢٧٧٥(webView.getContext().getResources().getString(android.R.string.cancel), new com.hl.cocos.container.ओथऱछ(sslErrorHandler, 1));
                        DialogInterfaceC٢٤٨٨ r6 = r9.m٢٧٦٩();
                        Intrinsics.checkNotNullExpressionValue(r6, "create(...)");
                        r6.show();
                    } catch (Exception unused) {
                        sslErrorHandler.cancel();
                        return;
                    }
                }
                break;
            case 2:
                C٢٤٣٦ r1 = (C٢٤٣٦) this.f٥٨٥٨;
                r1.getClass();
                LogUtil.d("WebViewStatusDialog", sslError.toString());
                C٠٩٢٥ r10 = new C٠٩٢٥(r1.f٤١٩٤);
                r10.m٢٧٧٣();
                r10.m٢٧٧٠(webView.getContext().getResources().getString(R.string.continue_to), new com.hl.cocos.container.ओथऱछ(sslErrorHandler, 2));
                r10.m٢٧٧٥(webView.getContext().getResources().getString(R.string.la), new com.hl.cocos.container.ओथऱछ(sslErrorHandler, 3));
                DialogInterfaceC٢٤٨٨ r11 = r10.m٢٧٦٩();
                if (r1.checkActivityValid()) {
                    r11.show();
                }
                break;
            case 3:
                C٢٤٣٧ r2 = (C٢٤٣٧) this.f٥٨٥٨;
                r2.getClass();
                LogUtil.d("WebViewStatusDialog", sslError.toString());
                C٠٩٢٥ r12 = new C٠٩٢٥(r2.f٤١٩٤);
                r12.m٢٧٧٣();
                r12.m٢٧٧٠(webView.getContext().getResources().getString(R.string.continue_to), new com.hl.cocos.container.ओथऱछ(sslErrorHandler, 4));
                r12.m٢٧٧٥(webView.getContext().getResources().getString(R.string.la), new com.hl.cocos.container.ओथऱछ(sslErrorHandler, 5));
                DialogInterfaceC٢٤٨٨ r13 = r12.m٢٧٦٩();
                if (r2.checkActivityValid()) {
                    r13.show();
                }
                break;
            case 4:
                C٢٤٣٣ r3 = (C٢٤٣٣) this.f٥٨٥٨;
                r3.getClass();
                LogUtil.d("WebViewStatusDialog", sslError.toString());
                C٠٩٢٥ r14 = new C٠٩٢٥(r3.f٤١٩٤);
                r14.m٢٧٧٣();
                r14.m٢٧٧٠(webView.getContext().getResources().getString(R.string.continue_to), new com.hl.cocos.container.ओथऱछ(sslErrorHandler, 6));
                r14.m٢٧٧٥(webView.getContext().getResources().getString(R.string.la), new com.hl.cocos.container.ओथऱछ(sslErrorHandler, 7));
                DialogInterfaceC٢٤٨٨ r15 = r14.m٢٧٦٩();
                if (r3.checkActivityValid()) {
                    r15.show();
                }
                break;
            default:
                WebGameView webGameView = (WebGameView) this.f٥٨٥٨;
                C٠٩٢٥ r16 = new C٠٩٢٥(webGameView.getContext());
                r16.m٢٧٧٣();
                r16.m٢٧٧٠(webGameView.getContext().getResources().getString(R.string.continue_to), new com.hl.cocos.container.ओथऱछ(sslErrorHandler, 10));
                r16.m٢٧٧٥(webGameView.getContext().getResources().getString(R.string.la), new com.hl.cocos.container.ओथऱछ(sslErrorHandler, 11));
                r16.m٢٧٦٩().show();
                break;
        }
    }

    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        C١٦٠٧ r3;
        WebView webView2;
        C٢٤٣٦ r4;
        WebView webView3;
        C٢٤٣٧ r5;
        WebView webView4;
        C٢٤٣٣ r6;
        WebView webView5;
        switch (this.f٥٨٥٧) {
            case 0:
                Intrinsics.checkNotNullParameter(webView, "view");
                Intrinsics.checkNotNullParameter(renderProcessGoneDetail, "detail");
                if (Build.VERSION.SDK_INT < 26 || (webView2 = (r3 = (C١٦٠٧) this.f٥٨٥٨).f٩٤٩٩) == null || !Intrinsics.ओथऱछ(webView2, webView)) {
                    return false;
                }
                ViewGroup parent = r3.f٩٤٩٩.getParent();
                Intrinsics.ॺलऎऑ(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                parent.removeView(r3.f٩٤٩٩);
                r3.f٩٤٩٩.destroy();
                return true;
            case 1:
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            case 2:
                if (Build.VERSION.SDK_INT < 26 || (webView3 = (r4 = (C٢٤٣٦) this.f٥٨٥٨).f٩٥١٣) == null || !webView3.equals(webView)) {
                    return false;
                }
                ViewGroup parent2 = r4.f٩٥١٣.getParent();
                if (parent2 != null) {
                    parent2.removeView(r4.f٩٥١٣);
                }
                r4.f٩٥١٣.destroy();
                return true;
            case 3:
                if (Build.VERSION.SDK_INT < 26 || (webView4 = (r5 = (C٢٤٣٧) this.f٥٨٥٨).f٩٥٢٤) == null || !webView4.equals(webView)) {
                    return false;
                }
                ViewGroup parent3 = r5.f٩٥٢٤.getParent();
                if (parent3 != null) {
                    parent3.removeView(r5.f٩٥٢٤);
                }
                r5.f٩٥٢٤.destroy();
                return true;
            case 4:
                if (Build.VERSION.SDK_INT < 26 || (webView5 = (r6 = (C٢٤٣٣) this.f٥٨٥٨).f٩٤٩٩) == null || !webView5.equals(webView)) {
                    return false;
                }
                ViewGroup parent4 = r6.f٩٤٩٩.getParent();
                if (parent4 != null) {
                    parent4.removeView(r6.f٩٤٩٩);
                }
                r6.f٩٤٩٩.destroy();
                return true;
            case 5:
                Intrinsics.checkNotNullParameter(webView, "view");
                if (Build.VERSION.SDK_INT >= 26) {
                    WebGameView webGameView = (WebGameView) this.f٥٨٥٨;
                    if (Intrinsics.ओथऱछ(webGameView, webView)) {
                        ViewGroup parent5 = webGameView.getParent();
                        if (parent5 != null) {
                            parent5.removeView(webGameView);
                        }
                        Intrinsics.ञड़ख़ॡ(webGameView);
                        webGameView.destroy();
                        return true;
                    }
                }
                return false;
        }
    }
}