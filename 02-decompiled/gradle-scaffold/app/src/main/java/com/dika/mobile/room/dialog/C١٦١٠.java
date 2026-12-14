package com.dika.mobile.room.dialog;

import android.content.Context;
import android.content.Intent;
import com.dika.mobile.base.fragment.AbstractC١٤٥١;
import com.dika.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.dika.mobile.ui.me.shopping.dialog.DressUpPreviewUserInfoDialog;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p٢١١.C٣٥٠٩;
import p٢٤٢.C٣٦٨٥;

public final /* synthetic */ class C١٦١٠ implements Function1 {

    public final /* synthetic */ int f٥٨٥٢;

    public final /* synthetic */ AbstractC١٤٥١ f٥٨٥٣;

    public final /* synthetic */ long f٥٨٥٤;

    public /* synthetic */ C١٦١٠(AbstractC١٤٥١ r1, long j, int i) {
        this.f٥٨٥٢ = i;
        this.f٥٨٥٣ = r1;
        this.f٥٨٥٤ = j;
    }

    public final Object invoke(Object obj) {
        long j = this.f٥٨٥٤;
        com.tongdaxing.erban.libcommon.base.ॺलऎऑ r6 = this.f٥٨٥٣;
        Boolean bool = (Boolean) obj;
        switch (this.f٥٨٥٢) {
            case 0:
                C٣٦٨٥ r7 = UserInfoDialog.f٥٦٥٢;
                com.tongdaxing.erban.libcommon.base.ॺलऎऑ r8 = (UserInfoDialog) r6;
                Context context = r8.getContext();
                if (context != null && bool.booleanValue()) {
                    int i = RoomPersonalChatDialog.f٤٣١٦;
                    String strValueOf = String.valueOf(j);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(strValueOf, "sessionId");
                    Intent intent = new Intent(context, RoomPersonalChatDialog.class);
                    intent.putExtra("BUNDLE_SESSION_ID", strValueOf);
                    context.startActivity(intent);
                    r8.dismiss();
                }
                break;
            default:
                C٣٥٠٩ r9 = DressUpPreviewUserInfoDialog.f٦٥٥٧;
                com.tongdaxing.erban.libcommon.base.ॺलऎऑ r10 = (DressUpPreviewUserInfoDialog) r6;
                Context context2 = r10.getContext();
                if (context2 != null && bool.booleanValue()) {
                    int i2 = RoomPersonalChatDialog.f٤٣١٦;
                    String strValueOf2 = String.valueOf(j);
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(strValueOf2, "sessionId");
                    Intent intent2 = new Intent(context2, RoomPersonalChatDialog.class);
                    intent2.putExtra("BUNDLE_SESSION_ID", strValueOf2);
                    context2.startActivity(intent2);
                    r10.dismiss();
                }
                break;
        }
        return Boolean.FALSE;
    }
}