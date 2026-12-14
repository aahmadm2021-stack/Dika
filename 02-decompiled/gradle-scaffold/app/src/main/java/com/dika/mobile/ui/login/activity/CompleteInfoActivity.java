package com.dika.mobile.ui.login.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import androidx.appcompat.widget.C٠١١٣;
import com.appsflyer.AFInAppEventType;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.presenter.login.ILoginMvpView;
import com.dika.mobile.presenter.login.LoginPresenter;
import com.dika.mobile.ui.MainActivity;
import com.dika.mobile.ui.login.activity.CompleteInfoActivity;
import com.juxiao.androidx.widget.DrawableTextView;
import com.ruffian.library.widget.REditText;
import com.tongdaxing.erban.databinding.ActivityCompleteInfoBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.ॺटॸऎ;
import kotlin.ॿशऔठ;
import p٣٠٢.C٤٠١٨;

@CreatePresenter(LoginPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: getCurrentUserId
 */
public final class CompleteInfoActivity extends AbstractViewOnClickListenerC١٤٤٣ implements ILoginMvpView {

    public static final /* synthetic */ int f٦٣٦٦ = 0;

    public int f٦٣٦٧ = 1;

    public final ॿशऔठ f٦٣٦٨ = ॺटॸऎ.षग़य़ख(new C٤٠١٨(this, 9));

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intrinsics.checkNotNullParameter(this, "context");
        HashMap map = new HashMap();
        map.put("registration_time", Long.valueOf(System.currentTimeMillis()));
        नखऴॴ.आऔङफ(this, AFInAppEventType.COMPLETE_REGISTRATION, map);
        UserInfo currentUserInfo = ((LoginPresenter) getMvpPresenter()).getCurrentUserInfo();
        String userNick = currentUserInfo != null ? currentUserInfo.getUserNick() : null;
        if (userNick != null && !StringsKt.छबऩआ(userNick)) {
            REditText rEditText = m٥٩٧٧().edInput;
            UserInfo currentUserInfo2 = ((LoginPresenter) getMvpPresenter()).getCurrentUserInfo();
            String userNick2 = currentUserInfo2 != null ? currentUserInfo2.getUserNick() : null;
            if (userNick2 == null) {
                userNick2 = "";
            }
            rEditText.setText(userNick2);
        }
        m٥٩٧٨(this.f٦٣٦٧);
        final int i = 0;
        m٥٩٧٧().tvMaleBg.setOnClickListener(new View.OnClickListener(this) { // from class: ॷॵॺॽ.षग़य़ख

            public final /* synthetic */ CompleteInfoActivity f١٤١٧٦;

            {
                this.f١٤١٧٦ = this;
            }

            public final void onClick(View view) {
                CompleteInfoActivity completeInfoActivity = this.f١٤١٧٦;
                switch (i) {
                    case 0:
                        if (completeInfoActivity.f٦٣٦٧ != 1) {
                            completeInfoActivity.m٥٩٧٨(1);
                            break;
                        }
                        break;
                    case 1:
                        if (completeInfoActivity.f٦٣٦٧ != 2) {
                            completeInfoActivity.m٥٩٧٨(2);
                            break;
                        }
                        break;
                    default:
                        int i2 = CompleteInfoActivity.f٦٣٦٦;
                        UserInfo userInfo = new UserInfo();
                        userInfo.setNick(String.valueOf(completeInfoActivity.m٥٩٧٧().edInput.m١٦٨getText()));
                        userInfo.setGender(completeInfoActivity.f٦٣٦٧);
                        userInfo.setUid(((LoginPresenter) completeInfoActivity.getMvpPresenter()).getCurrentUserId());
                        userInfo.setNewRegister(true);
                        CoreManager.getCore(IUserCore.class).requestUpdateUserInfo(userInfo);
                        break;
                }
            }
        });
        final int i2 = 1;
        m٥٩٧٧().tvFemaleBg.setOnClickListener(new View.OnClickListener(this) { // from class: ॷॵॺॽ.षग़य़ख

            public final /* synthetic */ CompleteInfoActivity f١٤١٧٦;

            {
                this.f١٤١٧٦ = this;
            }

            public final void onClick(View view) {
                CompleteInfoActivity completeInfoActivity = this.f١٤١٧٦;
                switch (i2) {
                    case 0:
                        if (completeInfoActivity.f٦٣٦٧ != 1) {
                            completeInfoActivity.m٥٩٧٨(1);
                            break;
                        }
                        break;
                    case 1:
                        if (completeInfoActivity.f٦٣٦٧ != 2) {
                            completeInfoActivity.m٥٩٧٨(2);
                            break;
                        }
                        break;
                    default:
                        int i3 = CompleteInfoActivity.f٦٣٦٦;
                        UserInfo userInfo = new UserInfo();
                        userInfo.setNick(String.valueOf(completeInfoActivity.m٥٩٧٧().edInput.m١٦٨getText()));
                        userInfo.setGender(completeInfoActivity.f٦٣٦٧);
                        userInfo.setUid(((LoginPresenter) completeInfoActivity.getMvpPresenter()).getCurrentUserId());
                        userInfo.setNewRegister(true);
                        CoreManager.getCore(IUserCore.class).requestUpdateUserInfo(userInfo);
                        break;
                }
            }
        });
        final int i3 = 2;
        m٥٩٧٧().dtvConfirm.setOnClickListener(new View.OnClickListener(this) { // from class: ॷॵॺॽ.षग़य़ख

            public final /* synthetic */ CompleteInfoActivity f١٤١٧٦;

            {
                this.f١٤١٧٦ = this;
            }

            public final void onClick(View view) {
                CompleteInfoActivity completeInfoActivity = this.f١٤١٧٦;
                switch (i3) {
                    case 0:
                        if (completeInfoActivity.f٦٣٦٧ != 1) {
                            completeInfoActivity.m٥٩٧٨(1);
                            break;
                        }
                        break;
                    case 1:
                        if (completeInfoActivity.f٦٣٦٧ != 2) {
                            completeInfoActivity.m٥٩٧٨(2);
                            break;
                        }
                        break;
                    default:
                        int i4 = CompleteInfoActivity.f٦٣٦٦;
                        UserInfo userInfo = new UserInfo();
                        userInfo.setNick(String.valueOf(completeInfoActivity.m٥٩٧٧().edInput.m١٦٨getText()));
                        userInfo.setGender(completeInfoActivity.f٦٣٦٧);
                        userInfo.setUid(((LoginPresenter) completeInfoActivity.getMvpPresenter()).getCurrentUserId());
                        userInfo.setNewRegister(true);
                        CoreManager.getCore(IUserCore.class).requestUpdateUserInfo(userInfo);
                        break;
                }
            }
        });
        m٥٩٧٧().edInput.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(30)});
        REditText rEditText2 = m٥٩٧٧().edInput;
        Intrinsics.checkNotNullExpressionValue(rEditText2, "edInput");
        rEditText2.addTextChangedListener(new C٠١١٣(this, 4));
        m٥٩٧٩();
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfoUpdate(UserInfo userInfo) {
        FirebaseStatisticManager.onFirebaseEvent(this.f٦٣٦٧ == 1 ? "choose_gender_male" : "choose_gender_female");
        BranchTrackManager.completeRegistration(userInfo);
        Intrinsics.checkNotNullParameter(this, "context");
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(603979776);
        startActivity(intent);
        dismissDialog();
        finish();
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfoUpdateError(String str) {
        dismissDialog();
        toast(str);
    }

    public final ActivityCompleteInfoBinding m٥٩٧٧() {
        return (ActivityCompleteInfoBinding) this.f٦٣٦٨.getValue();
    }

    public final void m٥٩٧٨(int i) {
        this.f٦٣٦٧ = i;
        if (i == 1) {
            m٥٩٧٧().tvMale.setSelected(true);
            m٥٩٧٧().tvMaleBg.setSelected(true);
            m٥٩٧٧().tvFemale.setSelected(false);
            m٥٩٧٧().tvFemaleBg.setSelected(false);
            return;
        }
        m٥٩٧٧().tvFemale.setSelected(true);
        m٥٩٧٧().tvFemaleBg.setSelected(true);
        m٥٩٧٧().tvMale.setSelected(false);
        m٥٩٧٧().tvMaleBg.setSelected(false);
    }

    public final void m٥٩٧٩() {
        boolean z = StringsKt.छबऩआ(String.valueOf(m٥٩٧٧().edInput.m١٦٨getText()));
        DrawableTextView drawableTextView = m٥٩٧٧().dtvConfirm;
        drawableTextView.setEnabled(!z);
        drawableTextView.setAlpha(!z ? 1.0f : 0.5f);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}