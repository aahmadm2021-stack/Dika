package com.dika.mobile.ui.me.user.activity;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.activity.AbstractC١٤٤٢;
import com.dika.mobile.base.fragment.ViewOnClickListenerC١٤٤٨;
import com.dika.mobile.ui.me.presenter.InvitationPresenter;
import com.dika.mobile.ui.me.user.adapter.InvitationPeopleAdapter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.invitation.InvitationInfo;
import com.tongdaxing.xchat_core.bean.invitation.InvitationPeopleInfo;
import com.tongdaxing.xchat_core.bean.invitation.InvitationPeopleResult;
import com.tongdaxing.xchat_core.share.IShareCore;
import com.tongdaxing.xchat_core.share.PlatformName;
import com.tongdaxing.xchat_core.share.ShareInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p١٨٩.InterfaceC٣٣٨٦;
import p٣٢٩.InterfaceC٤٢٠٥;

@CreatePresenter(InvitationPresenter.class)
@Metadata
public final class InvitationPeopleActivity extends AbstractC١٤٤٢ implements InterfaceC٣٣٨٦, InterfaceC٤٢٠٥ {

    public TextView f٦٥٨١;

    public InvitationInfo f٦٥٨٢;

    public TextView f٦٥٨٣;

    public DrawableTextView f٦٥٨٤;

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        InvitationPeopleInfo invitationPeopleInfo;
        if (m٣٩٧٤() || (invitationPeopleInfo = (InvitationPeopleInfo) ((InvitationPeopleAdapter) this.f٤١٦٨).getData().get(i)) == null) {
            return;
        }
        ऐसधर.यॿळप(this, invitationPeopleInfo.getUid());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٣٢٩.InterfaceC٤٢٠٥
    public final void mo١١٣٧٥(PlatformName platformName, ShareInfo shareInfo) {
        IShareCore core;
        Intrinsics.checkNotNullParameter(platformName, "platform");
        if (shareInfo == null || (core = CoreManager.getCore(IShareCore.class)) == null) {
            return;
        }
        core.shareInfo(this, shareInfo, platformName);
    }

    @Override // p١٨٩.InterfaceC٣٣٨٦
    public final List mo١٠٠٨٣() {
        return new ArrayList();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final String mo٦٤٤٠() {
        String string = getString(R.string.invitation_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤١() {
        ((InvitationPresenter) getMvpPresenter()).m٦٠٤٠(this.f٤١٦٩);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٢() {
        this.f٦٥٨١ = findViewById(R.id.a77);
        this.f٦٥٨٤ = findViewById(R.id.a73);
        this.f٦٥٨٣ = findViewById(R.id.a78);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final int mo٦٤٤٣() {
        return R.layout.an;
    }

    @Override // p١٨٩.InterfaceC٣٣٨٦
    public final void mo١٠٠٨٥(InvitationPeopleResult invitationPeopleResult) throws IllegalStateException, IllegalArgumentException {
        if (invitationPeopleResult == null) {
            TextView textView = this.f٦٥٨١;
            if (textView != null) {
                textView.setText("0");
            }
            TextView textView2 = this.f٦٥٨٣;
            if (textView2 != null) {
                textView2.setText("0");
            }
            m٣٩٦٧(getString(R.string.invitation_no_data), 0, null);
            return;
        }
        m٣٩٦٧(getString(R.string.invitation_no_data), 0, invitationPeopleResult.getRecordList());
        TextView textView3 = this.f٦٥٨١;
        if (textView3 != null) {
            textView3.setText(String.valueOf(invitationPeopleResult.getInvitationNew()));
        }
        TextView textView4 = this.f٦٥٨٣;
        if (textView4 != null) {
            textView4.setText(String.valueOf(invitationPeopleResult.getInvitationTotal()));
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٢٠٧(Intent intent) {
        this.f٦٥٨٢ = intent != null ? (InvitationInfo) intent.getParcelableExtra("INVITATION_INFO") : null;
    }

    @Override // p١٨٩.InterfaceC٣٣٨٦
    public final void mo١٠٠٨٦(ArrayList arrayList, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "bonusNew");
        Intrinsics.checkNotNullParameter(str2, "bonusTotal");
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٤() {
        ((InvitationPresenter) getMvpPresenter()).m٦٠٤٠(this.f٤١٦٩);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٦() {
        ((InvitationPeopleAdapter) this.f٤١٦٨).setOnItemClickListener(this);
        DrawableTextView drawableTextView = this.f٦٥٨٤;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new ViewOnClickListenerC١٤٤٨(this, 14));
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final BaseQuickAdapter mo٦٤٤٧() {
        return new InvitationPeopleAdapter();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }

    @Override // p١٨٩.InterfaceC٣٣٨٦
    public final void mo١٠٠٨٤(boolean z) {
    }

    @Override // p١٨٩.InterfaceC٣٣٨٦
    public final void mo١٠٠٨٧(InvitationInfo invitationInfo) {
    }
}