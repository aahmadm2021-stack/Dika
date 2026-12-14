package com.dika.mobile.ui.me.user.activity;

import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.base.fragment.ViewOnClickListenerC١٤٤٨;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.tongdaxing.erban.databinding.ActivityModifyInfoBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p١٨٩.InterfaceC٣٣٨٧;

@CreatePresenter(MinePresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Dual-Mode (Self/Owner vs Other-User/Visitor)
 * Detected Roles: Self vs Other User (Owner vs Visitor)
 */
public final class ModifyUserInfoActivity extends AbstractViewOnClickListenerC١٤٤٣ implements InterfaceC٣٣٨٧ {

    public ActivityModifyInfoBinding f٦٥٩٤;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityModifyInfoBinding activityModifyInfoBindingInflate = ActivityModifyInfoBinding.inflate(getLayoutInflater());
        this.f٦٥٩٤ = activityModifyInfoBindingInflate;
        setContentView(activityModifyInfoBindingInflate.getRoot());
        ActivityModifyInfoBinding activityModifyInfoBinding = this.f٦٥٩٤;
        if (activityModifyInfoBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        back(activityModifyInfoBinding.toolbar);
        ActivityModifyInfoBinding activityModifyInfoBinding2 = this.f٦٥٩٤;
        if (activityModifyInfoBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityModifyInfoBinding2.toolbar.setOnRightBtnClickListener(new ViewOnClickListenerC١٤٤٨(this, 16));
        UserInfo currentUserInfo = ((MinePresenter) getMvpPresenter()).getCurrentUserInfo();
        ActivityModifyInfoBinding activityModifyInfoBinding3 = this.f٦٥٩٤;
        if (activityModifyInfoBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityModifyInfoBinding3.toolbar.setTitle(R.string.signature);
        ActivityModifyInfoBinding activityModifyInfoBinding4 = this.f٦٥٩٤;
        if (activityModifyInfoBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityModifyInfoBinding4.etContent.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(60)});
        String userDesc = currentUserInfo != null ? currentUserInfo.getUserDesc() : null;
        if (userDesc == null || userDesc.length() == 0) {
            return;
        }
        ActivityModifyInfoBinding activityModifyInfoBinding5 = this.f٦٥٩٤;
        if (activityModifyInfoBinding5 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityModifyInfoBinding5.etContent.setText(userDesc);
        try {
            kotlin.छकवध r2 = Result.Companion;
            ActivityModifyInfoBinding activityModifyInfoBinding6 = this.f٦٥٩٤;
            if (activityModifyInfoBinding6 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityModifyInfoBinding6.etContent.setSelection(userDesc.length());
            Result.constructor-impl(Unit.ओथऱछ);
        } catch (Throwable th) {
            kotlin.छकवध r0 = Result.Companion;
            Result.constructor-impl(kotlin.थछबॼ.ओथऱछ(th));
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}