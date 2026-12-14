package com.dika.mobile.room.dialog;

import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.tongdaxing.xchat_core.praise.IPraiseCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p٢٤٢.C٣٦٨٥;
import ॽएऐल.फ़घझओ;

public final /* synthetic */ class C١٥٩٦ implements Function1 {

    public final /* synthetic */ boolean f٥٨٠٥;

    public final /* synthetic */ UserInfoDialog f٥٨٠٦;

    public /* synthetic */ C١٥٩٦(boolean z, UserInfoDialog userInfoDialog) {
        this.f٥٨٠٥ = z;
        this.f٥٨٠٦ = userInfoDialog;
    }

    public final Object invoke(Object obj) {
        Boolean bool = (Boolean) obj;
        C٣٦٨٥ r0 = UserInfoDialog.f٥٦٥٢;
        Intrinsics.checkNotNullParameter(bool, "it");
        if (this.f٥٨٠٥) {
            return फ़घझओ.ओथऱछ(bool);
        }
        IPraiseCore core = CoreManager.getCore(IPraiseCore.class);
        UserInfoDialog userInfoDialog = this.f٥٨٠٦;
        if (core != null) {
            core.isPraised(String.valueOf(userInfoDialog.f٥٦٥٩));
        }
        return ((MinePresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) userInfoDialog).ॿशऔठ.ओथऱछ()).m٦٠٦٧(String.valueOf(userInfoDialog.f٥٦٥٩));
    }
}