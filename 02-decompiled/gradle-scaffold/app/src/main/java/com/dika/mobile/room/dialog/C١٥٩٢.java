package com.dika.mobile.room.dialog;

import com.tongdaxing.xchat_core.bean.user.UserInfo;
import kotlin.jvm.internal.Intrinsics;
import p٢٤٢.C٣٦٨٥;

public final class C١٥٩٢ implements InterfaceC١٦٠٠ {

    public final /* synthetic */ UserInfoDialog f٥٨٠٠;

    public C١٥٩٢(UserInfoDialog userInfoDialog) {
        this.f٥٨٠٠ = userInfoDialog;
    }

    @Override // com.dika.mobile.room.dialog.InterfaceC١٦٠٠
    public final void mo١٠٦٨٣(UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        C٣٦٨٥ r0 = UserInfoDialog.f٥٦٥٢;
        InterfaceC١٦٠٠ r1 = this.f٥٨٠٠.m٥٣٤٥();
        if (r1 != null) {
            r1.mo١٠٦٨٣(userInfo);
        }
    }

    @Override // com.dika.mobile.room.dialog.InterfaceC١٦٠٠
    public final void mo١٠٦٩١(String str, String str2) {
        C٣٦٨٥ r0 = UserInfoDialog.f٥٦٥٢;
        UserInfoDialog userInfoDialog = this.f٥٨٠٠;
        InterfaceC١٦٠٠ r1 = userInfoDialog.m٥٣٤٥();
        if (r1 != null) {
            r1.mo١٠٦٩١(str, str2);
        }
        userInfoDialog.dismiss();
    }

    @Override // com.dika.mobile.room.dialog.InterfaceC١٦٠٠
    public final void mo١٠٧٣٦(long j, String str) {
        Intrinsics.checkNotNullParameter(str, "nickName");
        C٣٦٨٥ r0 = UserInfoDialog.f٥٦٥٢;
        InterfaceC١٦٠٠ r1 = this.f٥٨٠٠.m٥٣٤٥();
        if (r1 != null) {
            r1.mo١٠٧٣٦(j, str);
        }
    }

    @Override // com.dika.mobile.room.dialog.InterfaceC١٦٠٠
    public final void mo١٠٧٤٠(long j, String str) {
        Intrinsics.checkNotNullParameter(str, "userIcon");
        C٣٦٨٥ r0 = UserInfoDialog.f٥٦٥٢;
        InterfaceC١٦٠٠ r1 = this.f٥٨٠٠.m٥٣٤٥();
        if (r1 != null) {
            r1.mo١٠٧٤٠(j, str);
        }
    }
}