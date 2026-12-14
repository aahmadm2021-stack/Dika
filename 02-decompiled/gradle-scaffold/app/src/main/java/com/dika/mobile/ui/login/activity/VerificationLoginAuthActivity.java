package com.dika.mobile.ui.login.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.lifecycle.AbstractC٠٧٣٦;
import com.dika.mobile.presenter.login.ILoginMvpView;
import com.dika.mobile.presenter.login.LoginPresenter;
import com.dika.mobile.ui.login.activity.SelectCountryActivity;
import com.dika.mobile.ui.login.activity.VerificationLoginAuthActivity;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.databinding.ActivityVerifyLoginBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p٠٥٨.C٢٦٩٩;
import p٠٥٨.InterfaceC٢٧٠٣;
import p٠٦٤.C٢٧٣٠;
import p١٥٢.AbstractC٣١٩٠;
import p٢٩١.C٣٩٤٢;
import p٣١٤.AbstractC٤٠٩١;
import p٣١٤.C٤٠٧١;

@CreatePresenter(LoginPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: VerificationLoginAuthActivity, verificationLoginAuthActivity
 */
public final class VerificationLoginAuthActivity extends AbstractC٤٠٩١ implements ILoginMvpView, InterfaceC٢٧٠٣ {

    public static final /* synthetic */ int f٦٣٨٣ = 0;

    public C٢٦٩٩ f٦٣٨٤;

    public ActivityVerifyLoginBinding f٦٣٨٥;

    public CountryInfo f٦٣٨٦;

    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    public static final void m٦٠٠٣(VerificationLoginAuthActivity verificationLoginAuthActivity) {
        boolean z;
        ActivityVerifyLoginBinding activityVerifyLoginBinding = verificationLoginAuthActivity.f٦٣٨٥;
        if (activityVerifyLoginBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        if (StringUtils.isNotEmpty(StringsKt.थणतख़(String.valueOf(activityVerifyLoginBinding.phoneEdt.m١٦٨getText())).toString())) {
            ActivityVerifyLoginBinding activityVerifyLoginBinding2 = verificationLoginAuthActivity.f٦٣٨٥;
            if (activityVerifyLoginBinding2 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            if (StringUtils.isNotEmpty(StringsKt.थणतख़(String.valueOf(activityVerifyLoginBinding2.codeEdt.m١٦٨getText())).toString())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        ActivityVerifyLoginBinding activityVerifyLoginBinding3 = verificationLoginAuthActivity.f٦٣٨٥;
        if (activityVerifyLoginBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        DrawableTextView drawableTextView = activityVerifyLoginBinding3.nextBtn;
        drawableTextView.setEnabled(z);
        drawableTextView.setAlpha(z ? 1.0f : 0.5f);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onActivityResult(int i, int i2, Intent intent) {
        CountryInfo parcelableExtra;
        if (i == 10001 && i2 == -1 && intent != null && (parcelableExtra = intent.getParcelableExtra("selectedCountry")) != null) {
            Intrinsics.checkNotNullParameter(parcelableExtra, "<set-?>");
            this.f٦٣٨٦ = parcelableExtra;
            DemoCache.saveSelectCountryInfo(parcelableExtra);
            m٦٠٠٨(parcelableExtra.getCountryCode());
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٣١٤.AbstractC٤٠٩١, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityVerifyLoginBinding activityVerifyLoginBindingInflate = ActivityVerifyLoginBinding.inflate(getLayoutInflater());
        this.f٦٣٨٥ = activityVerifyLoginBindingInflate;
        setContentView(activityVerifyLoginBindingInflate.getRoot());
        ActivityVerifyLoginBinding activityVerifyLoginBinding = this.f٦٣٨٥;
        if (activityVerifyLoginBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = activityVerifyLoginBinding.phoneEdt;
        Intrinsics.ञड़ख़ॡ(appCompatEditText);
        ॺलऎऑ.ओथऱछ(appCompatEditText);
        appCompatEditText.addTextChangedListener(new C٤٠٧١(this, 0));
        ActivityVerifyLoginBinding activityVerifyLoginBinding2 = this.f٦٣٨٥;
        if (activityVerifyLoginBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText2 = activityVerifyLoginBinding2.codeEdt;
        Intrinsics.ञड़ख़ॡ(appCompatEditText2);
        ॺलऎऑ.षग़य़ख(appCompatEditText2);
        appCompatEditText2.addTextChangedListener(new C٤٠٧١(this, 1));
        ActivityVerifyLoginBinding activityVerifyLoginBinding3 = this.f٦٣٨٥;
        if (activityVerifyLoginBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i = 0;
        activityVerifyLoginBinding3.back.setOnClickListener(new View.OnClickListener(this) { // from class: ॷॵॺॽ.ऴइवम

            public final /* synthetic */ VerificationLoginAuthActivity f١٤١٧٤;

            {
                this.f١٤١٧٤ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Context context = this.f١٤١٧٤;
                switch (i) {
                    case 0:
                        int i2 = VerificationLoginAuthActivity.f٦٣٨٣;
                        context.finish();
                        return;
                    case 1:
                        int i3 = VerificationLoginAuthActivity.f٦٣٨٣;
                        FirebaseStatisticManager.onFirebaseEvent("login_verification_next_click");
                        ActivityVerifyLoginBinding activityVerifyLoginBinding4 = context.f٦٣٨٥;
                        if (activityVerifyLoginBinding4 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str = AbstractC٣١٩٠.m٩٨٠٤(activityVerifyLoginBinding4.phoneEdt);
                        ActivityVerifyLoginBinding activityVerifyLoginBinding5 = context.f٦٣٨٥;
                        if (activityVerifyLoginBinding5 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str2 = AbstractC٣١٩٠.m٩٨٠٤(activityVerifyLoginBinding5.codeEdt);
                        C٢٦٩٩ r0 = context.m٦٠٠٤();
                        String countryCode = context.m٦٠٠٩().getCountryCode();
                        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
                        r0.m٨٩٢٧(countryCode, str, str2);
                        return;
                    case 2:
                        ActivityVerifyLoginBinding activityVerifyLoginBinding6 = context.f٦٣٨٥;
                        if (activityVerifyLoginBinding6 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable = activityVerifyLoginBinding6.phoneEdt.m١٦٨getText();
                        String string = editable != null ? editable.toString() : null;
                        if (string == null || string.length() == 0) {
                            context.toast(context.getString(R.string.input_correct_phone));
                            return;
                        }
                        if (StringsKt.इरउच(string, " ", false)) {
                            context.toast(context.getString(R.string.input_correct_phone));
                            return;
                        }
                        FirebaseStatisticManager.onFirebaseEvent("login_verification_code_click");
                        SmsFilterInfo smsFilterInfo = context.m٦٠٠٤().f١٠٤٦١;
                        if (smsFilterInfo != null) {
                            context.onFilterSmsSuccess(smsFilterInfo);
                            return;
                        } else {
                            context.getDialogManager().अधबह();
                            ((LoginPresenter) context.getMvpPresenter()).filterSms(context.m٦٠٠٩().getCountryShort(), context.m٦٠٠٩().getCountryCode(), string, 1);
                            return;
                        }
                    case 3:
                        int i4 = VerificationLoginAuthActivity.f٦٣٨٣;
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    default:
                        int i5 = VerificationLoginAuthActivity.f٦٣٨٣;
                        FirebaseStatisticManager.onFirebaseEvent("login_verification_contact_click");
                        C٢٧٣٠.f١٠٥٤٧.getClass();
                        context.showDialogFragment(new C٢٧٣٠());
                        return;
                }
            }
        });
        ActivityVerifyLoginBinding activityVerifyLoginBinding4 = this.f٦٣٨٥;
        if (activityVerifyLoginBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i2 = 1;
        activityVerifyLoginBinding4.nextBtn.setOnClickListener(new View.OnClickListener(this) { // from class: ॷॵॺॽ.ऴइवम

            public final /* synthetic */ VerificationLoginAuthActivity f١٤١٧٤;

            {
                this.f١٤١٧٤ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Context context = this.f١٤١٧٤;
                switch (i2) {
                    case 0:
                        int i3 = VerificationLoginAuthActivity.f٦٣٨٣;
                        context.finish();
                        return;
                    case 1:
                        int i4 = VerificationLoginAuthActivity.f٦٣٨٣;
                        FirebaseStatisticManager.onFirebaseEvent("login_verification_next_click");
                        ActivityVerifyLoginBinding activityVerifyLoginBinding5 = context.f٦٣٨٥;
                        if (activityVerifyLoginBinding5 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str = AbstractC٣١٩٠.m٩٨٠٤(activityVerifyLoginBinding5.phoneEdt);
                        ActivityVerifyLoginBinding activityVerifyLoginBinding6 = context.f٦٣٨٥;
                        if (activityVerifyLoginBinding6 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str2 = AbstractC٣١٩٠.m٩٨٠٤(activityVerifyLoginBinding6.codeEdt);
                        C٢٦٩٩ r0 = context.m٦٠٠٤();
                        String countryCode = context.m٦٠٠٩().getCountryCode();
                        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
                        r0.m٨٩٢٧(countryCode, str, str2);
                        return;
                    case 2:
                        ActivityVerifyLoginBinding activityVerifyLoginBinding7 = context.f٦٣٨٥;
                        if (activityVerifyLoginBinding7 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable = activityVerifyLoginBinding7.phoneEdt.m١٦٨getText();
                        String string = editable != null ? editable.toString() : null;
                        if (string == null || string.length() == 0) {
                            context.toast(context.getString(R.string.input_correct_phone));
                            return;
                        }
                        if (StringsKt.इरउच(string, " ", false)) {
                            context.toast(context.getString(R.string.input_correct_phone));
                            return;
                        }
                        FirebaseStatisticManager.onFirebaseEvent("login_verification_code_click");
                        SmsFilterInfo smsFilterInfo = context.m٦٠٠٤().f١٠٤٦١;
                        if (smsFilterInfo != null) {
                            context.onFilterSmsSuccess(smsFilterInfo);
                            return;
                        } else {
                            context.getDialogManager().अधबह();
                            ((LoginPresenter) context.getMvpPresenter()).filterSms(context.m٦٠٠٩().getCountryShort(), context.m٦٠٠٩().getCountryCode(), string, 1);
                            return;
                        }
                    case 3:
                        int i5 = VerificationLoginAuthActivity.f٦٣٨٣;
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    default:
                        int i6 = VerificationLoginAuthActivity.f٦٣٨٣;
                        FirebaseStatisticManager.onFirebaseEvent("login_verification_contact_click");
                        C٢٧٣٠.f١٠٥٤٧.getClass();
                        context.showDialogFragment(new C٢٧٣٠());
                        return;
                }
            }
        });
        ActivityVerifyLoginBinding activityVerifyLoginBinding5 = this.f٦٣٨٥;
        if (activityVerifyLoginBinding5 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i3 = 2;
        activityVerifyLoginBinding5.codeGetTv.setOnClickListener(new View.OnClickListener(this) { // from class: ॷॵॺॽ.ऴइवम

            public final /* synthetic */ VerificationLoginAuthActivity f١٤١٧٤;

            {
                this.f١٤١٧٤ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Context context = this.f١٤١٧٤;
                switch (i3) {
                    case 0:
                        int i4 = VerificationLoginAuthActivity.f٦٣٨٣;
                        context.finish();
                        return;
                    case 1:
                        int i5 = VerificationLoginAuthActivity.f٦٣٨٣;
                        FirebaseStatisticManager.onFirebaseEvent("login_verification_next_click");
                        ActivityVerifyLoginBinding activityVerifyLoginBinding6 = context.f٦٣٨٥;
                        if (activityVerifyLoginBinding6 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str = AbstractC٣١٩٠.m٩٨٠٤(activityVerifyLoginBinding6.phoneEdt);
                        ActivityVerifyLoginBinding activityVerifyLoginBinding7 = context.f٦٣٨٥;
                        if (activityVerifyLoginBinding7 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str2 = AbstractC٣١٩٠.m٩٨٠٤(activityVerifyLoginBinding7.codeEdt);
                        C٢٦٩٩ r0 = context.m٦٠٠٤();
                        String countryCode = context.m٦٠٠٩().getCountryCode();
                        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
                        r0.m٨٩٢٧(countryCode, str, str2);
                        return;
                    case 2:
                        ActivityVerifyLoginBinding activityVerifyLoginBinding8 = context.f٦٣٨٥;
                        if (activityVerifyLoginBinding8 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable = activityVerifyLoginBinding8.phoneEdt.m١٦٨getText();
                        String string = editable != null ? editable.toString() : null;
                        if (string == null || string.length() == 0) {
                            context.toast(context.getString(R.string.input_correct_phone));
                            return;
                        }
                        if (StringsKt.इरउच(string, " ", false)) {
                            context.toast(context.getString(R.string.input_correct_phone));
                            return;
                        }
                        FirebaseStatisticManager.onFirebaseEvent("login_verification_code_click");
                        SmsFilterInfo smsFilterInfo = context.m٦٠٠٤().f١٠٤٦١;
                        if (smsFilterInfo != null) {
                            context.onFilterSmsSuccess(smsFilterInfo);
                            return;
                        } else {
                            context.getDialogManager().अधबह();
                            ((LoginPresenter) context.getMvpPresenter()).filterSms(context.m٦٠٠٩().getCountryShort(), context.m٦٠٠٩().getCountryCode(), string, 1);
                            return;
                        }
                    case 3:
                        int i6 = VerificationLoginAuthActivity.f٦٣٨٣;
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    default:
                        int i7 = VerificationLoginAuthActivity.f٦٣٨٣;
                        FirebaseStatisticManager.onFirebaseEvent("login_verification_contact_click");
                        C٢٧٣٠.f١٠٥٤٧.getClass();
                        context.showDialogFragment(new C٢٧٣٠());
                        return;
                }
            }
        });
        ActivityVerifyLoginBinding activityVerifyLoginBinding6 = this.f٦٣٨٥;
        if (activityVerifyLoginBinding6 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i4 = 3;
        activityVerifyLoginBinding6.tvPhoneCountyCode.setOnClickListener(new View.OnClickListener(this) { // from class: ॷॵॺॽ.ऴइवम

            public final /* synthetic */ VerificationLoginAuthActivity f١٤١٧٤;

            {
                this.f١٤١٧٤ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Context context = this.f١٤١٧٤;
                switch (i4) {
                    case 0:
                        int i5 = VerificationLoginAuthActivity.f٦٣٨٣;
                        context.finish();
                        return;
                    case 1:
                        int i6 = VerificationLoginAuthActivity.f٦٣٨٣;
                        FirebaseStatisticManager.onFirebaseEvent("login_verification_next_click");
                        ActivityVerifyLoginBinding activityVerifyLoginBinding7 = context.f٦٣٨٥;
                        if (activityVerifyLoginBinding7 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str = AbstractC٣١٩٠.m٩٨٠٤(activityVerifyLoginBinding7.phoneEdt);
                        ActivityVerifyLoginBinding activityVerifyLoginBinding8 = context.f٦٣٨٥;
                        if (activityVerifyLoginBinding8 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str2 = AbstractC٣١٩٠.m٩٨٠٤(activityVerifyLoginBinding8.codeEdt);
                        C٢٦٩٩ r0 = context.m٦٠٠٤();
                        String countryCode = context.m٦٠٠٩().getCountryCode();
                        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
                        r0.m٨٩٢٧(countryCode, str, str2);
                        return;
                    case 2:
                        ActivityVerifyLoginBinding activityVerifyLoginBinding9 = context.f٦٣٨٥;
                        if (activityVerifyLoginBinding9 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable = activityVerifyLoginBinding9.phoneEdt.m١٦٨getText();
                        String string = editable != null ? editable.toString() : null;
                        if (string == null || string.length() == 0) {
                            context.toast(context.getString(R.string.input_correct_phone));
                            return;
                        }
                        if (StringsKt.इरउच(string, " ", false)) {
                            context.toast(context.getString(R.string.input_correct_phone));
                            return;
                        }
                        FirebaseStatisticManager.onFirebaseEvent("login_verification_code_click");
                        SmsFilterInfo smsFilterInfo = context.m٦٠٠٤().f١٠٤٦١;
                        if (smsFilterInfo != null) {
                            context.onFilterSmsSuccess(smsFilterInfo);
                            return;
                        } else {
                            context.getDialogManager().अधबह();
                            ((LoginPresenter) context.getMvpPresenter()).filterSms(context.m٦٠٠٩().getCountryShort(), context.m٦٠٠٩().getCountryCode(), string, 1);
                            return;
                        }
                    case 3:
                        int i7 = VerificationLoginAuthActivity.f٦٣٨٣;
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    default:
                        int i8 = VerificationLoginAuthActivity.f٦٣٨٣;
                        FirebaseStatisticManager.onFirebaseEvent("login_verification_contact_click");
                        C٢٧٣٠.f١٠٥٤٧.getClass();
                        context.showDialogFragment(new C٢٧٣٠());
                        return;
                }
            }
        });
        ActivityVerifyLoginBinding activityVerifyLoginBinding7 = this.f٦٣٨٥;
        if (activityVerifyLoginBinding7 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i5 = 4;
        activityVerifyLoginBinding7.contactUsTv.setOnClickListener(new View.OnClickListener(this) { // from class: ॷॵॺॽ.ऴइवम

            public final /* synthetic */ VerificationLoginAuthActivity f١٤١٧٤;

            {
                this.f١٤١٧٤ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Context context = this.f١٤١٧٤;
                switch (i5) {
                    case 0:
                        int i6 = VerificationLoginAuthActivity.f٦٣٨٣;
                        context.finish();
                        return;
                    case 1:
                        int i7 = VerificationLoginAuthActivity.f٦٣٨٣;
                        FirebaseStatisticManager.onFirebaseEvent("login_verification_next_click");
                        ActivityVerifyLoginBinding activityVerifyLoginBinding8 = context.f٦٣٨٥;
                        if (activityVerifyLoginBinding8 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str = AbstractC٣١٩٠.m٩٨٠٤(activityVerifyLoginBinding8.phoneEdt);
                        ActivityVerifyLoginBinding activityVerifyLoginBinding9 = context.f٦٣٨٥;
                        if (activityVerifyLoginBinding9 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str2 = AbstractC٣١٩٠.m٩٨٠٤(activityVerifyLoginBinding9.codeEdt);
                        C٢٦٩٩ r0 = context.m٦٠٠٤();
                        String countryCode = context.m٦٠٠٩().getCountryCode();
                        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
                        r0.m٨٩٢٧(countryCode, str, str2);
                        return;
                    case 2:
                        ActivityVerifyLoginBinding activityVerifyLoginBinding10 = context.f٦٣٨٥;
                        if (activityVerifyLoginBinding10 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable = activityVerifyLoginBinding10.phoneEdt.m١٦٨getText();
                        String string = editable != null ? editable.toString() : null;
                        if (string == null || string.length() == 0) {
                            context.toast(context.getString(R.string.input_correct_phone));
                            return;
                        }
                        if (StringsKt.इरउच(string, " ", false)) {
                            context.toast(context.getString(R.string.input_correct_phone));
                            return;
                        }
                        FirebaseStatisticManager.onFirebaseEvent("login_verification_code_click");
                        SmsFilterInfo smsFilterInfo = context.m٦٠٠٤().f١٠٤٦١;
                        if (smsFilterInfo != null) {
                            context.onFilterSmsSuccess(smsFilterInfo);
                            return;
                        } else {
                            context.getDialogManager().अधबह();
                            ((LoginPresenter) context.getMvpPresenter()).filterSms(context.m٦٠٠٩().getCountryShort(), context.m٦٠٠٩().getCountryCode(), string, 1);
                            return;
                        }
                    case 3:
                        int i8 = VerificationLoginAuthActivity.f٦٣٨٣;
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    default:
                        int i9 = VerificationLoginAuthActivity.f٦٣٨٣;
                        FirebaseStatisticManager.onFirebaseEvent("login_verification_contact_click");
                        C٢٧٣٠.f١٠٥٤٧.getClass();
                        context.showDialogFragment(new C٢٧٣٠());
                        return;
                }
            }
        });
    }

    @Override // p٣١٤.AbstractC٤٠٩١, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        m٦٠٠٤().m٨٩٢٤();
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.presenter.login.ILoginMvpView
    public final void onFilterSmsSuccess(SmsFilterInfo smsFilterInfo) {
        C٢٦٩٩ r0 = m٦٠٠٤();
        AbstractC٠٧٣٦ lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        ActivityVerifyLoginBinding activityVerifyLoginBinding = this.f٦٣٨٥;
        if (activityVerifyLoginBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        r0.m٨٩٢٦(this, lifecycle, activityVerifyLoginBinding.codeGetTv, getDialogManager(), smsFilterInfo);
        C٢٦٩٩ r9 = m٦٠٠٤();
        String countryCode = m٦٠٠٩().getCountryCode();
        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
        ActivityVerifyLoginBinding activityVerifyLoginBinding2 = this.f٦٣٨٥;
        if (activityVerifyLoginBinding2 != null) {
            r9.m٨٩٢٥(this, countryCode, StringsKt.थणतख़(String.valueOf(activityVerifyLoginBinding2.phoneEdt.m١٦٨getText())).toString());
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // p٣١٤.AbstractC٤٠٧٦, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onResume() {
        super.onResume();
        m٦٠٠٨(m٦٠٠٩().getCountryCode());
        showKeyboard(false);
    }

    public final C٢٦٩٩ m٦٠٠٤() {
        C٢٦٩٩ r0 = this.f٦٣٨٤;
        if (r0 != null) {
            return r0;
        }
        Intrinsics.थछबॼ("authCodeWrapperFactory");
        throw null;
    }

    @Override // p٣١٤.AbstractC٤٠٧٦
    public final int mo١١٢١٧() {
        return 4;
    }

    @Override // p٠٥٨.InterfaceC٢٧٠٣
    public final void mo٨٩٢٨(String str, String str2, C٣٩٤٢ r10, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "areaCode");
        Intrinsics.checkNotNullParameter(str2, "phoneNumber");
        Intrinsics.checkNotNullParameter(r10, "credential");
        Intrinsics.checkNotNullParameter(str3, "authUid");
        Intrinsics.checkNotNullParameter(str4, "token");
        ((IAuthCore) CoreManager.getCore(IAuthCore.class)).phoneLoginByFirebaseAuth(str2, r10.getSmsCode(), str, str3, str4);
    }

    @Override // p٠٥٨.InterfaceC٢٧٠٣
    public final void mo٨٩٢٩(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "phone");
        Intrinsics.checkNotNullParameter(str2, "smsCode");
        Intrinsics.checkNotNullParameter(str3, "countryCode");
        ((IAuthCore) CoreManager.getCore(IAuthCore.class)).phoneLoginByNetEaseAuth(str, str2, str3);
    }

    public final void m٦٠٠٨(String str) {
        ActivityVerifyLoginBinding activityVerifyLoginBinding = this.f٦٣٨٥;
        if (activityVerifyLoginBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityVerifyLoginBinding.tvPhoneCountyCode.setText("+" + str);
    }

    public final CountryInfo m٦٠٠٩() {
        CountryInfo countryInfo = this.f٦٣٨٦;
        if (countryInfo != null) {
            return countryInfo;
        }
        Intrinsics.थछबॼ("countryInfo");
        throw null;
    }

    @Override // p٣١٤.AbstractC٤٠٩١, p٣١٤.AbstractC٤٠٧٦, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}