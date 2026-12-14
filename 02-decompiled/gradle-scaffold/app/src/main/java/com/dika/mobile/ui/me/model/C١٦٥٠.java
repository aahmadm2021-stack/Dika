package com.dika.mobile.ui.me.model;

import androidx.concurrent.futures.C٠٢٢١;
import com.dika.mobile.room.presenter.base.C١٦٣٣;
import com.tongdaxing.xchat_core.model.BaseMvpModel;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ङऎअइ;
import kotlinx.coroutines.पखऊय;

public final class C١٦٥٠ extends BaseMvpModel implements ङऎअइ {

    public C١٦٣٣ f٦٤٠٩;

    public boolean f٦٤١٠;

    public final /* synthetic */ C٠٢٢١ f٦٤٠٨ = पखऊय.ञड़ख़ॡ();

    public final String f٦٤١١ = "UserVoiceModel";

    public final CoroutineContext getCoroutineContext() {
        return this.f٦٤٠٨.f٧٥٠;
    }

    public final void m٦٠٣٣(C١٦٣٣ r2, String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        this.f٦٤٠٩ = r2;
        com.tongdaxing.erban.libcommon.ext.ओथऱछ.ओथऱछ(this, com.tongdaxing.erban.libcommon.ext.ओथऱछ.ओथऱछ, new UserVoiceModel$uploadVoiceFile$1(this, str, null));
    }
}