package com.dika.mobile.room.gift.dialog;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final /* synthetic */ class C١٦١٧ implements Function1 {

    public final /* synthetic */ int f٥٩١٠;

    public final /* synthetic */ C١٦٢٢ f٥٩١١;

    public /* synthetic */ C١٦١٧(C١٦٢٢ r1, int i) {
        this.f٥٩١٠ = i;
        this.f٥٩١١ = r1;
    }

    public final Object invoke(Object obj) {
        switch (this.f٥٩١٠) {
            case 0:
                com.tongdaxing.erban.libcommon.ext.ळउॷठ r4 = (com.tongdaxing.erban.libcommon.ext.ळउॷठ) obj;
                Intrinsics.checkNotNullParameter(r4, "$this$setThrottleClickListener");
                C١٦١٧ r0 = new C١٦١٧(this.f٥٩١١, 1);
                r4.getClass();
                Intrinsics.checkNotNullParameter(r0, "onThrottleClick");
                r4.ॿशऔठ = r0;
                break;
            default:
                this.f٥٩١١.dismiss();
                break;
        }
        return Unit.ओथऱछ;
    }
}