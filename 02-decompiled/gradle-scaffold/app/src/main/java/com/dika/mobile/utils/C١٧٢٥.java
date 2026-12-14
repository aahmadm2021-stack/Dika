package com.dika.mobile.utils;

import com.blankj.utilcode.util.C١٣٠٧;
import com.netease.nimlib.sdk.RequestCallbackWrapper;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import kotlin.jvm.functions.Function1;

public final class C١٧٢٥ extends RequestCallbackWrapper {

    public final /* synthetic */ Function1 f٧١٩٢;

    public C١٧٢٥(Function1 function1) {
        this.f٧١٩٢ = function1;
    }

    public final void onResult(int i, Object obj, Throwable th) {
        if (i == 200) {
            this.f٧١٩٢.invoke(Boolean.TRUE);
        } else {
            this.f٧١٩٢.invoke(Boolean.FALSE);
            C١٣٠٧.m٣٥٤٠(1, BasicConfig.appContext.getString(R.string.data_exception));
        }
    }
}