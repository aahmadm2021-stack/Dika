package com.dika.mobile.ui.me.user.activity;

import android.os.Bundle;
import android.view.View;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.base.fragment.ViewOnClickListenerC١٤٤٨;
import com.juxiao.androidx.widget.AppToolBar;
import com.netease.nim.uikit.presenter.IPersonalChatView;
import com.netease.nim.uikit.presenter.PersonalChatPresenter;
import com.tongdaxing.erban.databinding.ActivityUserJoinAgencyBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@CreatePresenter(PersonalChatPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 */
public final class UserJoinAgencyActivity extends AbstractViewOnClickListenerC١٤٤٣ implements IPersonalChatView {

    public ActivityUserJoinAgencyBinding f٦٦٤٤;

    public List f٦٦٤٥;

    public String f٦٦٤٦ = "";

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityUserJoinAgencyBinding activityUserJoinAgencyBindingInflate = ActivityUserJoinAgencyBinding.inflate(getLayoutInflater());
        this.f٦٦٤٤ = activityUserJoinAgencyBindingInflate;
        setContentView(activityUserJoinAgencyBindingInflate.getRoot());
        String stringExtra = getIntent().getStringExtra("JOIN_AGENCY_NAME");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f٦٦٤٦ = stringExtra;
        ActivityUserJoinAgencyBinding activityUserJoinAgencyBinding = this.f٦٦٤٤;
        if (activityUserJoinAgencyBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppToolBar appToolBar = activityUserJoinAgencyBinding.toolbar;
        appToolBar.getTvTitle().getPaint().setFakeBoldText(true);
        back(appToolBar);
        ActivityUserJoinAgencyBinding activityUserJoinAgencyBinding2 = this.f٦٦٤٤;
        if (activityUserJoinAgencyBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserJoinAgencyBinding2.tvAgency.setText(this.f٦٦٤٦);
        if (org.slf4j.helpers.ञड़ख़ॡ.अरचॶ(this)) {
            ActivityUserJoinAgencyBinding activityUserJoinAgencyBinding3 = this.f٦٦٤٤;
            if (activityUserJoinAgencyBinding3 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityUserJoinAgencyBinding3.rvType.setGravity(1);
        }
        ActivityUserJoinAgencyBinding activityUserJoinAgencyBinding4 = this.f٦٦٤٤;
        if (activityUserJoinAgencyBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserJoinAgencyBinding4.rvType.setMaxSelectCount(1);
        getMvpPresenter().getAnchorTagList();
        ActivityUserJoinAgencyBinding activityUserJoinAgencyBinding5 = this.f٦٦٤٤;
        if (activityUserJoinAgencyBinding5 != null) {
            activityUserJoinAgencyBinding5.btnJoin.setOnClickListener(new ViewOnClickListenerC١٤٤٨(this, 20));
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    public final void onGetAnchorTagListResult(List list) {
        this.f٦٦٤٥ = list;
        if (list != null) {
            if (list.size() <= 0) {
                list = null;
            }
            if (list != null) {
                C١٦٦٨ r0 = new C١٦٦٨(list, this);
                ActivityUserJoinAgencyBinding activityUserJoinAgencyBinding = this.f٦٦٤٤;
                if (activityUserJoinAgencyBinding != null) {
                    activityUserJoinAgencyBinding.rvType.setAdapter(r0);
                    return;
                } else {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
            }
        }
        finish();
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}