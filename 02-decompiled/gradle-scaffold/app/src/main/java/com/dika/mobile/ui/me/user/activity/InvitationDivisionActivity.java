package com.dika.mobile.ui.me.user.activity;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.room.coroutines.C٠٨٧٠;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.activity.AbstractC١٤٤٢;
import com.dika.mobile.base.fragment.ViewOnClickListenerC١٤٤٨;
import com.dika.mobile.ui.me.presenter.InvitationPresenter;
import com.dika.mobile.ui.me.user.adapter.InvitationDivisionAdapter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.invitation.InvitationInfo;
import com.tongdaxing.xchat_core.bean.invitation.InvitationPeopleResult;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p١٨٩.InterfaceC٣٣٨٦;

@CreatePresenter(InvitationPresenter.class)
@Metadata
public final class InvitationDivisionActivity extends AbstractC١٤٤٢ implements InterfaceC٣٣٨٦, ॺॵॶॴ.ओथऱछ {

    public static final /* synthetic */ int f٦٥٧٥ = 0;

    public AppCompatTextView f٦٥٧٦;

    public AppCompatTextView f٦٥٧٧;

    public AppCompatImageView f٦٥٧٨;

    public String f٦٥٨٠ = "";

    public final Object f٦٥٧٩ = kotlin.ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٠٨٧٠(this, 6));

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        Object value = this.f٦٥٧٩.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ॶज़ॻट.ओथऱछ) value).ओथऱछ.ढऒॶख़ = null;
        super.onDestroy();
    }

    @Override // p١٨٩.InterfaceC٣٣٨٦
    public final List mo١٠٠٨٣() {
        List<T> data = ((InvitationDivisionAdapter) this.f٤١٦٨).getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        return data;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final String mo٦٤٤٠() {
        String string = getString(R.string.bonus_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤١() {
        ((InvitationPresenter) getMvpPresenter()).m٦٠٣٩(this.f٤١٦٩, this.f٦٥٨٠);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٢() {
        this.f٦٥٧٨ = findViewById(R.id.acf);
        this.f٦٥٧٧ = findViewById(R.id.is);
        this.f٦٥٧٦ = findViewById(R.id.it);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final int mo٦٤٤٣() {
        return R.layout.am;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٢٠٧(Intent intent) {
        if (intent != null) {
            intent.getParcelableExtra("INVITATION_INFO");
        }
    }

    public final void m٦١٩٣(long j) {
        String dateTimeString = TimeUtils.getDateTimeString(j, "yyyy-MM-dd");
        Intrinsics.ञड़ख़ॡ(dateTimeString);
        String strSubstring = dateTimeString.substring(0, StringsKt.मऔॵॸ(6, dateTimeString, "-") + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        this.f٦٥٨٠ = strSubstring + "00";
        this.f٤١٦٩ = 1;
        ((InvitationPresenter) getMvpPresenter()).m٦٠٣٩(this.f٤١٦٩, this.f٦٥٨٠);
    }

    @Override // p١٨٩.InterfaceC٣٣٨٦
    public final void mo١٠٠٨٦(ArrayList arrayList, String str, String str2) throws IllegalStateException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(str, "bonusNew");
        Intrinsics.checkNotNullParameter(str2, "bonusTotal");
        m٣٩٨٦(arrayList);
        AppCompatTextView appCompatTextView = this.f٦٥٧٧;
        if (appCompatTextView == null) {
            Intrinsics.थछबॼ("bonusNum");
            throw null;
        }
        appCompatTextView.setText(str);
        AppCompatTextView appCompatTextView2 = this.f٦٥٧٦;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setText(str2);
        } else {
            Intrinsics.थछबॼ("bonusNumTotal");
            throw null;
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٤() {
        ((InvitationPresenter) getMvpPresenter()).m٦٠٣٩(this.f٤١٦٩, this.f٦٥٨٠);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٦() {
        ((InvitationDivisionAdapter) this.f٤١٦٨).setOnItemClickListener(this);
        AppCompatImageView appCompatImageView = this.f٦٥٧٨;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new ViewOnClickListenerC١٤٤٨(this, 13));
        } else {
            Intrinsics.थछबॼ("ivTime");
            throw null;
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final BaseQuickAdapter mo٦٤٤٧() {
        return new InvitationDivisionAdapter();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }

    @Override // p١٨٩.InterfaceC٣٣٨٦
    public final void mo١٠٠٨٤(boolean z) {
    }

    @Override // p١٨٩.InterfaceC٣٣٨٦
    public final void mo١٠٠٨٥(InvitationPeopleResult invitationPeopleResult) {
    }

    @Override // p١٨٩.InterfaceC٣٣٨٦
    public final void mo١٠٠٨٧(InvitationInfo invitationInfo) {
    }
}