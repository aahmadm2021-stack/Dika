package com.hl.cocos.container;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.dika.mobile.room.dialog.ॿशऔठ;
import com.netease.nim.uikit.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p٠٤٤.AbstractC٠٩٦٢;
import इॡॵग.ङऎअइ;
import घसथॼ.ईॽॺड;

@Metadata
public final class C٠٣٥٤ extends ङऎअइ {

    public static final C٠٣٥٥ f٩٨٦ = new C٠٣٥٥();

    public boolean f٩٨٧;

    public boolean f٩٨٨;

    public String f٩٨٩ = "";

    public String f٩٩٠;

    public String f٩٩١;

    public WebView f٩٩٢;

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        View viewInflate = window != null ? layoutInflater.inflate(R.layout.layout_webview_bottom_sheet, window.findViewById(android.R.id.content), false) : layoutInflater.inflate(R.layout.layout_webview_bottom_sheet, viewGroup, false);
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
            window.getAttributes().dimAmount = 0.0f;
            Context contextRequireContext = requireContext();
            window.setLayout(-1, contextRequireContext != null ? contextRequireContext.getResources().getDisplayMetrics().heightPixels : 0);
        }
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        return viewInflate;
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.ऴइवम*/.onDestroyView();
        this.f٩٨٨ = true;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
        super/*androidx.fragment.app.ऴइवम*/.onDismiss(dialogInterface);
    }

    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        m٨٤٥(view);
    }

    public final void m٨٤٥(View view) {
        WebView webViewFindViewById = view.findViewById(R.id.webview);
        this.f٩٩٢ = webViewFindViewById;
        Intrinsics.ञड़ख़ॡ(webViewFindViewById);
        webViewFindViewById.setBackgroundColor(0);
        view.findViewById(AbstractC٠٩٦٢.cl_bg_web).setOnClickListener(new com.dika.mobile.base.fragment.ञड़ख़ॡ(this, 27));
        String str = this.f٩٩٠;
        WebView webView = this.f٩٩٢;
        Intrinsics.ञड़ख़ॡ(webView);
        webView.setBackgroundColor(0);
        Log.d("CocosWebViewGameDialog", "setRatio: ratio=" + str);
        if (str == null || StringsKt.छबऩआ(str)) {
            ईॽॺड layoutParams = webView.getLayoutParams();
            Intrinsics.ॺलऎऑ(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ईॽॺड r6 = layoutParams;
            ((ViewGroup.MarginLayoutParams) r6).height = -1;
            ((ViewGroup.MarginLayoutParams) r6).width = -1;
            webView.setLayoutParams(r6);
        } else {
            ईॽॺड layoutParams2 = webView.getLayoutParams();
            Intrinsics.ॺलऎऑ(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ईॽॺड r3 = layoutParams2;
            r3.छबऩआ = str;
            webView.setLayoutParams(r3);
        }
        WebView webView2 = this.f٩٩٢;
        Intrinsics.ञड़ख़ॡ(webView2);
        WebSettings settings = webView2.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
        settings.setJavaScriptEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setTextZoom(100);
        settings.setDomStorageEnabled(false);
        settings.setCacheMode(2);
        settings.setAllowFileAccess(true);
        try {
            settings.setUserAgentString(settings.getUserAgentString() + this.f٩٨٩);
        } catch (Exception unused) {
        }
        webView2.setBackgroundColor(0);
        settings.setAllowFileAccessFromFileURLs(this.f٩٨٧);
        settings.setAllowUniversalAccessFromFileURLs(this.f٩٨٧);
        webView2.setWebViewClient(new ॿशऔठ(this, 1));
        WebView webView3 = this.f٩٩٢;
        if (webView3 != null) {
            webView3.setWebChromeClient(new WebChromeClient());
        }
        WebView webView4 = this.f٩٩٢;
        if (webView4 != null) {
            String str2 = this.f٩٩١;
            if (str2 == null) {
                str2 = "";
            }
            webView4.loadUrl(str2);
        }
    }
}