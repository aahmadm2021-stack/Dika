package com.dika.mobile.model.log;

import androidx.concurrent.futures.C٠٢٢١;
import com.tongdaxing.xchat_core.manager.log.LogEvent;
import com.tongdaxing.xchat_core.model.BaseMvpModel;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ङऎअइ;
import kotlinx.coroutines.पखऊय;

public final class C١٤٥٧ extends BaseMvpModel implements ङऎअइ {

    public final /* synthetic */ C٠٢٢١ f٤٢١٢ = पखऊय.ञड़ख़ॡ();

    public boolean f٤٢١٣;

    public final CoroutineContext getCoroutineContext() {
        return this.f٤٢١٢.f٧٥٠;
    }

    public final void m٤٠٦٥(boolean z) {
        this.f٤٢١٣ = false;
        पखऊय.ॿशऔठ(this, (CancellationException) null);
    }

    public final void m٤٠٦٦(LogEvent logEvent) {
        Intrinsics.checkNotNullParameter(logEvent, "logEvent");
        com.tongdaxing.erban.libcommon.ext.ओथऱछ.ओथऱछ(this, com.tongdaxing.erban.libcommon.ext.ओथऱछ.ओथऱछ, new LogModels$uploadLog$1(this, logEvent, null));
    }
}