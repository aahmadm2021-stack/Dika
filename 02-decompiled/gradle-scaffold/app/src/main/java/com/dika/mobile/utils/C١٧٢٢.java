package com.dika.mobile.utils;

import android.content.Context;
import com.blankj.utilcode.util.C١٣٠٧;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nimlib.sdk.RequestCallbackWrapper;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;

public final class C١٧٢٢ extends RequestCallbackWrapper {

    public final /* synthetic */ Context f٧١٨٧;

    public final /* synthetic */ long f٧١٨٨;

    public C١٧٢٢(Context context, long j) {
        this.f٧١٨٧ = context;
        this.f٧١٨٨ = j;
    }

    public final void onResult(int i, Object obj, Throwable th) {
        if (i != 200) {
            C١٣٠٧.m٣٥٤٠(1, BasicConfig.appContext.getString(R.string.data_exception));
            return;
        }
        NimUIKit.startP2PSession(this.f٧١٨٧, this.f٧١٨٨ + "");
    }
}