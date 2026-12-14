package com.dika.mobile.room.gift.dialog;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final /* synthetic */ class C١٦٢١ implements Function1 {

    public final /* synthetic */ int f٥٩١٦;

    public final /* synthetic */ LuckyDrawRecordDialog f٥٩١٧;

    public /* synthetic */ C١٦٢١(LuckyDrawRecordDialog luckyDrawRecordDialog, int i) {
        this.f٥٩١٦ = i;
        this.f٥٩١٧ = luckyDrawRecordDialog;
    }

    public final Object invoke(Object obj) throws IllegalStateException, IllegalArgumentException {
        switch (this.f٥٩١٦) {
            case 0:
                com.tongdaxing.erban.libcommon.ext.ळउॷठ r4 = (com.tongdaxing.erban.libcommon.ext.ळउॷठ) obj;
                Intrinsics.checkNotNullParameter(r4, "$this$setThrottleClickListener");
                C١٦٢١ r0 = new C١٦٢١(this.f٥٩١٧, 1);
                r4.getClass();
                Intrinsics.checkNotNullParameter(r0, "onThrottleClick");
                r4.ॿशऔठ = r0;
                break;
            default:
                this.f٥٩١٧.dismissAllowingStateLoss();
                break;
        }
        return Unit.ओथऱछ;
    }
}