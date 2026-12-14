package com.dika.mobile.room.gift.dialog;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final /* synthetic */ class C١٦١٨ implements Function1 {

    public final /* synthetic */ int f٥٩١٢;

    public final /* synthetic */ C١٦٢٠ f٥٩١٣;

    public /* synthetic */ C١٦١٨(C١٦٢٠ r1, int i) {
        this.f٥٩١٢ = i;
        this.f٥٩١٣ = r1;
    }

    public final Object invoke(Object obj) {
        switch (this.f٥٩١٢) {
            case 0:
                com.tongdaxing.erban.libcommon.ext.ळउॷठ r4 = (com.tongdaxing.erban.libcommon.ext.ळउॷठ) obj;
                Intrinsics.checkNotNullParameter(r4, "$this$setThrottleClickListener");
                C١٦١٨ r0 = new C١٦١٨(this.f٥٩١٣, 1);
                r4.getClass();
                Intrinsics.checkNotNullParameter(r0, "onThrottleClick");
                r4.ॿशऔठ = r0;
                break;
            default:
                this.f٥٩١٣.dismiss();
                break;
        }
        return Unit.ओथऱछ;
    }
}