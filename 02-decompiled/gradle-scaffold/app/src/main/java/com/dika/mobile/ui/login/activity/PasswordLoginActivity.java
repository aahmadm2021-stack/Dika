package com.dika.mobile.ui.login.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import com.dika.mobile.presenter.login.ILoginMvpView;
import com.dika.mobile.presenter.login.LoginPresenter;
import com.dika.mobile.ui.login.activity.PasswordLoginActivity;
import com.dika.mobile.ui.login.activity.VerificationLoginAuthActivity;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.databinding.ActivityPwdLoginBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p١٥٢.AbstractC٣١٩٠;
import p٢٦٢.DialogInterfaceOnDismissListenerC٣٧٧٨;
import p٣١٤.AbstractC٤٠٨٥;
import p٣١٤.C٤٠٨٢;
import p٣١٤.ViewOnClickListenerC٤٠٧٠;
import p٣١٤.ViewOnClickListenerC٤٠٧٩;
import p٣١٤.ViewOnClickListenerC٤٠٨٤;

@CreatePresenter(LoginPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: VerificationLoginAuthActivity
 */
public final class PasswordLoginActivity extends AbstractC٤٠٨٥ implements ILoginMvpView {

    public static final /* synthetic */ int f٦٣٧٧ = 0;

    public ActivityPwdLoginBinding f٦٣٧٨;

    public CountryInfo f٦٣٧٩;

    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    public static final void m٥٩٨٩(PasswordLoginActivity passwordLoginActivity) {
        boolean z;
        ActivityPwdLoginBinding activityPwdLoginBinding = passwordLoginActivity.f٦٣٧٨;
        if (activityPwdLoginBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        if (StringUtils.isNotEmpty(StringsKt.थणतख़(String.valueOf(activityPwdLoginBinding.phoneEdt.m١٦٨getText())).toString())) {
            ActivityPwdLoginBinding activityPwdLoginBinding2 = passwordLoginActivity.f٦٣٧٨;
            if (activityPwdLoginBinding2 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            if (StringUtils.isNotEmpty(StringsKt.थणतख़(String.valueOf(activityPwdLoginBinding2.pwdEdt.m١٦٨getText())).toString())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        ActivityPwdLoginBinding activityPwdLoginBinding3 = passwordLoginActivity.f٦٣٧٨;
        if (activityPwdLoginBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        DrawableTextView drawableTextView = activityPwdLoginBinding3.nextBtn;
        drawableTextView.setEnabled(z);
        drawableTextView.setAlpha(z ? 1.0f : 0.5f);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onActivityResult(int i, int i2, Intent intent) {
        CountryInfo parcelableExtra;
        if (i == 10001 && i2 == -1 && intent != null && (parcelableExtra = intent.getParcelableExtra("selectedCountry")) != null) {
            Intrinsics.checkNotNullParameter(parcelableExtra, "<set-?>");
            this.f٦٣٧٩ = parcelableExtra;
            DemoCache.saveSelectCountryInfo(parcelableExtra);
            m٥٩٩٠(parcelableExtra.getCountryCode());
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٣١٤.AbstractC٤٠٨٥, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityPwdLoginBinding activityPwdLoginBindingInflate = ActivityPwdLoginBinding.inflate(getLayoutInflater());
        this.f٦٣٧٨ = activityPwdLoginBindingInflate;
        setContentView(activityPwdLoginBindingInflate.getRoot());
        ActivityPwdLoginBinding activityPwdLoginBinding = this.f٦٣٧٨;
        if (activityPwdLoginBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i = 0;
        activityPwdLoginBinding.back.setOnClickListener(new View.OnClickListener(this) { // from class: ॷॵॺॽ.ङछॿश

            public final /* synthetic */ PasswordLoginActivity f١٤١٥٦;

            {
                this.f١٤١٥٦ = this;
            }

            public final void onClick(View view) {
                PasswordLoginActivity passwordLoginActivity = this.f١٤١٥٦;
                switch (i) {
                    case 0:
                        int i2 = PasswordLoginActivity.f٦٣٧٧;
                        passwordLoginActivity.finish();
                        return;
                    case 1:
                        int i3 = PasswordLoginActivity.f٦٣٧٧;
                        FirebaseStatisticManager.onFirebaseEvent("login_verification_click");
                        Intrinsics.checkNotNullParameter(passwordLoginActivity, "context");
                        passwordLoginActivity.startActivity(new Intent(passwordLoginActivity, VerificationLoginAuthActivity.class));
                        return;
                    default:
                        ActivityPwdLoginBinding activityPwdLoginBinding2 = passwordLoginActivity.f٦٣٧٨;
                        if (activityPwdLoginBinding2 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str = AbstractC٣١٩٠.m٩٨٠٤(activityPwdLoginBinding2.phoneEdt);
                        ActivityPwdLoginBinding activityPwdLoginBinding3 = passwordLoginActivity.f٦٣٧٨;
                        if (activityPwdLoginBinding3 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str2 = AbstractC٣١٩٠.m٩٨٠٤(activityPwdLoginBinding3.pwdEdt);
                        if (str.length() > 12) {
                            passwordLoginActivity.toast(passwordLoginActivity.getString(R.string.account_number_must_than_12_byte));
                            return;
                        }
                        if (str2.length() < 6) {
                            passwordLoginActivity.toast(passwordLoginActivity.getString(R.string.pwd_number_must_than_6_byte));
                            return;
                        }
                        FirebaseStatisticManager.onFirebaseEvent("login_password_next_click");
                        passwordLoginActivity.getDialogManager().छऎएध(passwordLoginActivity.getString(R.string.logging_in), true, (DialogInterfaceOnDismissListenerC٣٧٧٨) null);
                        DemoCache.saveLoginPhone(str);
                        IAuthCore iAuthCore = (IAuthCore) CoreManager.getCore(IAuthCore.class);
                        CountryInfo countryInfo = passwordLoginActivity.f٦٣٧٩;
                        if (countryInfo != null) {
                            iAuthCore.login(str, str2, countryInfo.getCountryCode(), 3);
                            return;
                        } else {
                            Intrinsics.थछबॼ("countryInfo");
                            throw null;
                        }
                }
            }
        });
        ActivityPwdLoginBinding activityPwdLoginBinding2 = this.f٦٣٧٨;
        if (activityPwdLoginBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i2 = 1;
        activityPwdLoginBinding2.tvRegister.setOnClickListener(new View.OnClickListener(this) { // from class: ॷॵॺॽ.ङछॿश

            public final /* synthetic */ PasswordLoginActivity f١٤١٥٦;

            {
                this.f١٤١٥٦ = this;
            }

            public final void onClick(View view) {
                PasswordLoginActivity passwordLoginActivity = this.f١٤١٥٦;
                switch (i2) {
                    case 0:
                        int i3 = PasswordLoginActivity.f٦٣٧٧;
                        passwordLoginActivity.finish();
                        return;
                    case 1:
                        int i4 = PasswordLoginActivity.f٦٣٧٧;
                        FirebaseStatisticManager.onFirebaseEvent("login_verification_click");
                        Intrinsics.checkNotNullParameter(passwordLoginActivity, "context");
                        passwordLoginActivity.startActivity(new Intent(passwordLoginActivity, VerificationLoginAuthActivity.class));
                        return;
                    default:
                        ActivityPwdLoginBinding activityPwdLoginBinding3 = passwordLoginActivity.f٦٣٧٨;
                        if (activityPwdLoginBinding3 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str = AbstractC٣١٩٠.m٩٨٠٤(activityPwdLoginBinding3.phoneEdt);
                        ActivityPwdLoginBinding activityPwdLoginBinding4 = passwordLoginActivity.f٦٣٧٨;
                        if (activityPwdLoginBinding4 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str2 = AbstractC٣١٩٠.m٩٨٠٤(activityPwdLoginBinding4.pwdEdt);
                        if (str.length() > 12) {
                            passwordLoginActivity.toast(passwordLoginActivity.getString(R.string.account_number_must_than_12_byte));
                            return;
                        }
                        if (str2.length() < 6) {
                            passwordLoginActivity.toast(passwordLoginActivity.getString(R.string.pwd_number_must_than_6_byte));
                            return;
                        }
                        FirebaseStatisticManager.onFirebaseEvent("login_password_next_click");
                        passwordLoginActivity.getDialogManager().छऎएध(passwordLoginActivity.getString(R.string.logging_in), true, (DialogInterfaceOnDismissListenerC٣٧٧٨) null);
                        DemoCache.saveLoginPhone(str);
                        IAuthCore iAuthCore = (IAuthCore) CoreManager.getCore(IAuthCore.class);
                        CountryInfo countryInfo = passwordLoginActivity.f٦٣٧٩;
                        if (countryInfo != null) {
                            iAuthCore.login(str, str2, countryInfo.getCountryCode(), 3);
                            return;
                        } else {
                            Intrinsics.थछबॼ("countryInfo");
                            throw null;
                        }
                }
            }
        });
        ActivityPwdLoginBinding activityPwdLoginBinding3 = this.f٦٣٧٨;
        if (activityPwdLoginBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityPwdLoginBinding3.phoneEdt.setText(DemoCache.readLoginPhone());
        ActivityPwdLoginBinding activityPwdLoginBinding4 = this.f٦٣٧٨;
        if (activityPwdLoginBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = activityPwdLoginBinding4.phoneEdt;
        Intrinsics.checkNotNullExpressionValue(appCompatEditText, "phoneEdt");
        appCompatEditText.addTextChangedListener(new C٤٠٨٢(this, 0));
        ActivityPwdLoginBinding activityPwdLoginBinding5 = this.f٦٣٧٨;
        if (activityPwdLoginBinding5 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText2 = activityPwdLoginBinding5.pwdEdt;
        Intrinsics.checkNotNullExpressionValue(appCompatEditText2, "pwdEdt");
        appCompatEditText2.addTextChangedListener(new C٤٠٨٢(this, 1));
        ActivityPwdLoginBinding activityPwdLoginBinding6 = this.f٦٣٧٨;
        if (activityPwdLoginBinding6 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = activityPwdLoginBinding6.forgetPwdTv;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new ViewOnClickListenerC٤٠٧٠(appCompatTextView, this));
        }
        ActivityPwdLoginBinding activityPwdLoginBinding7 = this.f٦٣٧٨;
        if (activityPwdLoginBinding7 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView2 = activityPwdLoginBinding7.contactUsTv;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setOnClickListener(new ViewOnClickListenerC٤٠٧٩(appCompatTextView2, this));
        }
        ActivityPwdLoginBinding activityPwdLoginBinding8 = this.f٦٣٧٨;
        if (activityPwdLoginBinding8 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView3 = activityPwdLoginBinding8.tvPhoneCountyCode;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setOnClickListener(new ViewOnClickListenerC٤٠٨٤(appCompatTextView3, this));
        }
        ActivityPwdLoginBinding activityPwdLoginBinding9 = this.f٦٣٧٨;
        if (activityPwdLoginBinding9 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i3 = 2;
        activityPwdLoginBinding9.nextBtn.setOnClickListener(new View.OnClickListener(this) { // from class: ॷॵॺॽ.ङछॿश

            public final /* synthetic */ PasswordLoginActivity f١٤١٥٦;

            {
                this.f١٤١٥٦ = this;
            }

            public final void onClick(View view) {
                PasswordLoginActivity passwordLoginActivity = this.f١٤١٥٦;
                switch (i3) {
                    case 0:
                        int i4 = PasswordLoginActivity.f٦٣٧٧;
                        passwordLoginActivity.finish();
                        return;
                    case 1:
                        int i5 = PasswordLoginActivity.f٦٣٧٧;
                        FirebaseStatisticManager.onFirebaseEvent("login_verification_click");
                        Intrinsics.checkNotNullParameter(passwordLoginActivity, "context");
                        passwordLoginActivity.startActivity(new Intent(passwordLoginActivity, VerificationLoginAuthActivity.class));
                        return;
                    default:
                        ActivityPwdLoginBinding activityPwdLoginBinding10 = passwordLoginActivity.f٦٣٧٨;
                        if (activityPwdLoginBinding10 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str = AbstractC٣١٩٠.m٩٨٠٤(activityPwdLoginBinding10.phoneEdt);
                        ActivityPwdLoginBinding activityPwdLoginBinding11 = passwordLoginActivity.f٦٣٧٨;
                        if (activityPwdLoginBinding11 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str2 = AbstractC٣١٩٠.m٩٨٠٤(activityPwdLoginBinding11.pwdEdt);
                        if (str.length() > 12) {
                            passwordLoginActivity.toast(passwordLoginActivity.getString(R.string.account_number_must_than_12_byte));
                            return;
                        }
                        if (str2.length() < 6) {
                            passwordLoginActivity.toast(passwordLoginActivity.getString(R.string.pwd_number_must_than_6_byte));
                            return;
                        }
                        FirebaseStatisticManager.onFirebaseEvent("login_password_next_click");
                        passwordLoginActivity.getDialogManager().छऎएध(passwordLoginActivity.getString(R.string.logging_in), true, (DialogInterfaceOnDismissListenerC٣٧٧٨) null);
                        DemoCache.saveLoginPhone(str);
                        IAuthCore iAuthCore = (IAuthCore) CoreManager.getCore(IAuthCore.class);
                        CountryInfo countryInfo = passwordLoginActivity.f٦٣٧٩;
                        if (countryInfo != null) {
                            iAuthCore.login(str, str2, countryInfo.getCountryCode(), 3);
                            return;
                        } else {
                            Intrinsics.थछबॼ("countryInfo");
                            throw null;
                        }
                }
            }
        });
    }

    @Override // p٣١٤.AbstractC٤٠٧٦, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onResume() {
        super.onResume();
        CountryInfo countryInfo = this.f٦٣٧٩;
        if (countryInfo == null) {
            Intrinsics.थछबॼ("countryInfo");
            throw null;
        }
        m٥٩٩٠(countryInfo.getCountryCode());
        showKeyboard(false);
    }

    public final void m٥٩٩٠(String str) {
        ActivityPwdLoginBinding activityPwdLoginBinding = this.f٦٣٧٨;
        if (activityPwdLoginBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityPwdLoginBinding.tvPhoneCountyCode.setText("+" + str);
    }

    @Override // p٣١٤.AbstractC٤٠٧٦
    public final int mo١١٢١٧() {
        return 3;
    }

    @Override // p٣١٤.AbstractC٤٠٨٥, p٣١٤.AbstractC٤٠٧٦, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}