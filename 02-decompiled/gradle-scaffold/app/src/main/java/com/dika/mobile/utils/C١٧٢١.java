package com.dika.mobile.utils;

import androidx.lifecycle.AbstractC٠٧٢٣;
import androidx.lifecycle.InterfaceC٠٧٢٠;
import com.tongdaxing.xchat_core.im.message.IIMMessageCore;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.पखऊय;
import kotlinx.coroutines.मळझॵ;

public final class C١٧٢١ {

    public मळझॵ f٧١٨٦;

    public final void m٦٥٨٣(InterfaceC٠٧٢٠ r3, IIMMessageCore iIMMessageCore, Function1 function1) {
        Intrinsics.checkNotNullParameter(r3, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(iIMMessageCore, "messageCore");
        Intrinsics.checkNotNullParameter(function1, "onResult");
        मळझॵ r0 = this.f٧١٨٦;
        if (r0 != null) {
            r0.cancel((CancellationException) null);
        }
        this.f٧١٨٦ = पखऊय.ॿऋओह(AbstractC٠٧٢٣.m٢٢١٤(r3), (CoroutineContext) null, (CoroutineStart) null, new LatestUnreadCountLoader$load$1(function1, iIMMessageCore, null), 3);
    }
}