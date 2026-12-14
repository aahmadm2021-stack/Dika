package com.dika.mobile.ui.me.user.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import androidx.work.impl.C١١٠٤;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.base.fragment.ViewOnClickListenerC١٤٤٨;
import com.dika.mobile.ui.me.model.C١٦٤٩;
import com.dika.mobile.ui.me.presenter.InvitationPresenter;
import com.tongdaxing.erban.databinding.ActivityUserInvitationBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.bean.invitation.InvitationInfo;
import com.tongdaxing.xchat_core.bean.invitation.InvitationPeopleResult;
import com.tongdaxing.xchat_core.share.IShareCore;
import com.tongdaxing.xchat_core.share.PlatformName;
import com.tongdaxing.xchat_core.share.ShareInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p١٨٩.InterfaceC٣٣٨٦;
import p٢١١.InterfaceC٣٥٠٦;
import p٢١١.ViewOnClickListenerC٣٥٠٧;
import p٣٢٩.InterfaceC٤٢٠٥;

@CreatePresenter(InvitationPresenter.class)
@Metadata
public final class UserInvitationActivity extends AbstractViewOnClickListenerC١٤٤٣ implements InterfaceC٣٣٨٦, InterfaceC٤٢٠٥, InterfaceC٣٥٠٦ {

    public static final /* synthetic */ int f٦٦٤٠ = 0;

    public ViewOnClickListenerC٣٥٠٧ f٦٦٤١;

    public ActivityUserInvitationBinding f٦٦٤٢;

    public InvitationInfo f٦٦٤٣;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityUserInvitationBinding activityUserInvitationBindingInflate = ActivityUserInvitationBinding.inflate(getLayoutInflater());
        this.f٦٦٤٢ = activityUserInvitationBindingInflate;
        setContentView(activityUserInvitationBindingInflate.getRoot());
        ActivityUserInvitationBinding activityUserInvitationBinding = this.f٦٦٤٢;
        if (activityUserInvitationBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        back(activityUserInvitationBinding.toolbar);
        findViewById(R.id.a73).setOnClickListener(new ViewOnClickListenerC١٤٤٨(this, 19));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(findViewById(R.id.as2), new C١٦٧٣(this, 0));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(findViewById(R.id.as1), new C١٦٧٣(this, 1));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(findViewById(R.id.a6r), new C١٦٧٣(this, 2));
        ActivityUserInvitationBinding activityUserInvitationBinding2 = this.f٦٦٤٢;
        if (activityUserInvitationBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserInvitationBinding2.toolbar.setOnRightTitleClickListener(new C١١٠٤(this, 26));
        ActivityUserInvitationBinding activityUserInvitationBinding3 = this.f٦٦٤٢;
        if (activityUserInvitationBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(activityUserInvitationBinding3.tvMyInvitationCode, new C١٦٧٣(this, 3));
        getDialogManager().अधबह();
        final InvitationPresenter invitationPresenter = (InvitationPresenter) getMvpPresenter();
        C١٦٤٩ r0 = (C١٦٤٩) invitationPresenter.f٦٤١٢.getValue();
        HttpRequestCallBack<InvitationInfo> httpRequestCallBack = new HttpRequestCallBack<InvitationInfo>() { // from class: com.dika.mobile.ui.me.presenter.InvitationPresenter$loadRechargeShareInfo$1
            public final void onFailure(int i, String str) {
                AbstractC٠٩٨٦.m٢٩١٧(i, "onFailure code=", ", msg=", str, "InvitationPresenter");
                InterfaceC٣٣٨٦ r4 = (InterfaceC٣٣٨٦) invitationPresenter.getMvpView();
                if (r4 != null) {
                    r4.dismissDialog();
                    r4.toast(str);
                }
            }

            public final void onSuccess(String str, Object obj) {
                InvitationInfo invitationInfo = (InvitationInfo) obj;
                InterfaceC٣٣٨٦ r1 = (InterfaceC٣٣٨٦) invitationPresenter.getMvpView();
                if (r1 != null) {
                    r1.dismissDialog();
                    r1.mo١٠٠٨٧(invitationInfo);
                }
            }
        };
        r0.getClass();
        Intrinsics.checkNotNullParameter(httpRequestCallBack, "callback");
        r0.getRequest(UriProvider.getRechargeShareInfo(), r0.getDefaultParams(), httpRequestCallBack);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٣٢٩.InterfaceC٤٢٠٥
    public final void mo١١٣٧٥(PlatformName platformName, ShareInfo shareInfo) {
        Intrinsics.checkNotNullParameter(platformName, "platform");
        IShareCore core = CoreManager.getCore(IShareCore.class);
        if (core != null) {
            core.shareInfo(this, shareInfo, platformName);
        }
    }

    @Override // p١٨٩.InterfaceC٣٣٨٦
    public final List mo١٠٠٨٣() {
        return new ArrayList();
    }

    @Override // p١٨٩.InterfaceC٣٣٨٦
    public final void mo١٠٠٨٤(boolean z) {
        ViewOnClickListenerC٣٥٠٧ r0 = this.f٦٦٤١;
        if (r0 != null) {
            if (z) {
                r0.dismiss();
                return;
            }
            EditText editText = r0.f١٢٧٩٥;
            if (editText != null) {
                editText.setText("");
            }
        }
    }

    @Override // p١٨٩.InterfaceC٣٣٨٦
    public final void mo١٠٠٨٦(ArrayList arrayList, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "bonusNew");
        Intrinsics.checkNotNullParameter(str2, "bonusTotal");
    }

    @Override // p١٨٩.InterfaceC٣٣٨٦
    public final void mo١٠٠٨٧(InvitationInfo invitationInfo) {
        if (invitationInfo != null) {
            this.f٦٦٤٣ = invitationInfo;
            ActivityUserInvitationBinding activityUserInvitationBinding = this.f٦٦٤٢;
            if (activityUserInvitationBinding == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityUserInvitationBinding.invitationNum.setText(invitationInfo.getBonusTotal());
            ActivityUserInvitationBinding activityUserInvitationBinding2 = this.f٦٦٤٢;
            if (activityUserInvitationBinding2 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityUserInvitationBinding2.tvMyInvitationCode.setText(invitationInfo.getCode());
            ActivityUserInvitationBinding activityUserInvitationBinding3 = this.f٦٦٤٢;
            if (activityUserInvitationBinding3 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityUserInvitationBinding3.invitationP.setText(String.valueOf(invitationInfo.getNumberTotal()));
            ActivityUserInvitationBinding activityUserInvitationBinding4 = this.f٦٦٤٢;
            if (activityUserInvitationBinding4 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            AppCompatTextView appCompatTextView = activityUserInvitationBinding4.todayInvitationNum;
            String string = getString(R.string.divide_today);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{invitationInfo.getBonus()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            appCompatTextView.setText(str);
            ActivityUserInvitationBinding activityUserInvitationBinding5 = this.f٦٦٤٢;
            if (activityUserInvitationBinding5 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            AppCompatTextView appCompatTextView2 = activityUserInvitationBinding5.todayInvitationP;
            String string2 = getString(R.string.invitation_persons_today);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{String.valueOf(invitationInfo.getNumber())}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            appCompatTextView2.setText(str2);
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }

    @Override // p١٨٩.InterfaceC٣٣٨٦
    public final void mo١٠٠٨٥(InvitationPeopleResult invitationPeopleResult) {
    }
}