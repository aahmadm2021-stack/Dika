package com.dika.mobile.room.gift.dialog;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final /* synthetic */ class C١٦١٣ implements Function1 {

    public final /* synthetic */ int f٥٩٠١;

    public final /* synthetic */ C١٦١٤ f٥٩٠٢;

    public /* synthetic */ C١٦١٣(C١٦١٤ r1, int i) {
        this.f٥٩٠١ = i;
        this.f٥٩٠٢ = r1;
    }

    public final Object invoke(Object obj) {
        switch (this.f٥٩٠١) {
            case 0:
                com.tongdaxing.erban.libcommon.ext.ळउॷठ r4 = (com.tongdaxing.erban.libcommon.ext.ळउॷठ) obj;
                Intrinsics.checkNotNullParameter(r4, "$this$setThrottleClickListener");
                C١٦١٣ r0 = new C١٦١٣(this.f٥٩٠٢, 1);
                r4.getClass();
                Intrinsics.checkNotNullParameter(r0, "onThrottleClick");
                r4.ॿशऔठ = r0;
                break;
            default:
                this.f٥٩٠٢.dismiss();
                break;
        }
        return Unit.ओथऱछ;
    }
}