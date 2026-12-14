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
import com.dika.mobile.ui.login.activity.ForgetPasswordActivity;
import com.dika.mobile.ui.login.activity.SelectCountryActivity;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.databinding.ActivityForgetPswBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p٠٥٨.C٢٦٩٩;
import p٠٥٨.InterfaceC٢٧٠٣;
import p١٥٢.AbstractC٣١٩٠;
import p٢٩١.C٣٩٤٢;
import p٣١٤.AbstractC٤٠٧٣;
import p٣١٤.C٤٠٩٠;

@CreatePresenter(LoginPresenter.class)
@Metadata
public final class ForgetPasswordActivity extends AbstractC٤٠٧٣ implements ILoginMvpView, InterfaceC٢٧٠٣ {

    public static final /* synthetic */ int f٦٣٦٩ = 0;

    public ActivityForgetPswBinding f٦٣٧٠;

    public CountryInfo f٦٣٧١;

    public C٢٦٩٩ f٦٣٧٢;

    /* JADX WARN: Code duplicated, block: B:37:0x005d  */
    public static final void m٥٩٨٠(ForgetPasswordActivity forgetPasswordActivity) {
        boolean z;
        ActivityForgetPswBinding activityForgetPswBinding = forgetPasswordActivity.f٦٣٧٠;
        if (activityForgetPswBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        Editable editable = activityForgetPswBinding.phoneEdt.m١٦٨getText();
        if (editable == null || editable.length() == 0) {
            z = false;
        } else {
            ActivityForgetPswBinding activityForgetPswBinding2 = forgetPasswordActivity.f٦٣٧٠;
            if (activityForgetPswBinding2 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            Editable editable2 = activityForgetPswBinding2.codeEdt.m١٦٨getText();
            if (editable2 == null || editable2.length() == 0) {
                z = false;
            } else {
                ActivityForgetPswBinding activityForgetPswBinding3 = forgetPasswordActivity.f٦٣٧٠;
                if (activityForgetPswBinding3 == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                Editable editable3 = activityForgetPswBinding3.etPassword.m١٦٨getText();
                if (editable3 == null || editable3.length() == 0) {
                    z = false;
                } else {
                    ActivityForgetPswBinding activityForgetPswBinding4 = forgetPasswordActivity.f٦٣٧٠;
                    if (activityForgetPswBinding4 == null) {
                        Intrinsics.थछबॼ("_binding");
                        throw null;
                    }
                    Editable editable4 = activityForgetPswBinding4.etPasswordAgain.m١٦٨getText();
                    if (editable4 == null || editable4.length() == 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
            }
        }
        ActivityForgetPswBinding activityForgetPswBinding5 = forgetPasswordActivity.f٦٣٧٠;
        if (activityForgetPswBinding5 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        DrawableTextView drawableTextView = activityForgetPswBinding5.btnModify;
        drawableTextView.setEnabled(z);
        drawableTextView.setAlpha(z ? 1.0f : 0.5f);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onActivityResult(int i, int i2, Intent intent) {
        CountryInfo parcelableExtra;
        if (i == 10001 && i2 == -1 && intent != null && (parcelableExtra = intent.getParcelableExtra("selectedCountry")) != null) {
            Intrinsics.checkNotNullParameter(parcelableExtra, "<set-?>");
            this.f٦٣٧١ = parcelableExtra;
            DemoCache.saveSelectCountryInfo(parcelableExtra);
            m٥٩٨٥(parcelableExtra.getCountryCode());
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٣١٤.AbstractC٤٠٧٣, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityForgetPswBinding activityForgetPswBindingInflate = ActivityForgetPswBinding.inflate(getLayoutInflater());
        this.f٦٣٧٠ = activityForgetPswBindingInflate;
        setContentView(activityForgetPswBindingInflate.getRoot());
        ActivityForgetPswBinding activityForgetPswBinding = this.f٦٣٧٠;
        if (activityForgetPswBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = activityForgetPswBinding.codeEdt;
        Intrinsics.ञड़ख़ॡ(appCompatEditText);
        ॺलऎऑ.षग़य़ख(appCompatEditText);
        appCompatEditText.addTextChangedListener(new C٤٠٩٠(this, 1));
        ActivityForgetPswBinding activityForgetPswBinding2 = this.f٦٣٧٠;
        if (activityForgetPswBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText2 = activityForgetPswBinding2.phoneEdt;
        Intrinsics.ञड़ख़ॡ(appCompatEditText2);
        ॺलऎऑ.ओथऱछ(appCompatEditText2);
        appCompatEditText2.addTextChangedListener(new C٤٠٩٠(this, 2));
        ActivityForgetPswBinding activityForgetPswBinding3 = this.f٦٣٧٠;
        if (activityForgetPswBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText3 = activityForgetPswBinding3.etPassword;
        Intrinsics.checkNotNullExpressionValue(appCompatEditText3, "etPassword");
        appCompatEditText3.addTextChangedListener(new C٤٠٩٠(this, 0));
        ActivityForgetPswBinding activityForgetPswBinding4 = this.f٦٣٧٠;
        if (activityForgetPswBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i = 0;
        activityForgetPswBinding4.codeGetTv.setOnClickListener(new View.OnClickListener(this) { // from class: ॷॵॺॽ.ञड़ख़ॡ

            public final /* synthetic */ ForgetPasswordActivity f١٤١٦١;

            {
                this.f١٤١٦١ = this;
            }

            public final void onClick(View view) {
                String string;
                Context context = this.f١٤١٦١;
                switch (i) {
                    case 0:
                        ActivityForgetPswBinding activityForgetPswBinding5 = context.f٦٣٧٠;
                        if (activityForgetPswBinding5 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str = AbstractC٣١٩٠.m٩٨٠٤(activityForgetPswBinding5.phoneEdt);
                        String str2 = str.length() > 0 ? str : null;
                        if (str2 == null) {
                            context.toast(context.getString(R.string.input_correct_phone));
                            return;
                        }
                        SmsFilterInfo smsFilterInfo = context.m٥٩٨٢().f١٠٤٦١;
                        if (smsFilterInfo != null) {
                            context.onFilterSmsSuccess(smsFilterInfo);
                            return;
                        } else {
                            context.getDialogManager().अधबह();
                            ((LoginPresenter) context.getMvpPresenter()).filterSms(context.m٥٩٨١().getCountryShort(), context.m٥٩٨١().getCountryCode(), str2, 2);
                            return;
                        }
                    case 1:
                        int i2 = ForgetPasswordActivity.f٦٣٦٩;
                        context.finish();
                        return;
                    case 2:
                        int i3 = ForgetPasswordActivity.f٦٣٦٩;
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    default:
                        ActivityForgetPswBinding activityForgetPswBinding6 = context.f٦٣٧٠;
                        if (activityForgetPswBinding6 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str3 = AbstractC٣١٩٠.m٩٨٠٤(activityForgetPswBinding6.phoneEdt);
                        ActivityForgetPswBinding activityForgetPswBinding7 = context.f٦٣٧٠;
                        if (activityForgetPswBinding7 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str4 = AbstractC٣١٩٠.m٩٨٠٤(activityForgetPswBinding7.etPassword);
                        ActivityForgetPswBinding activityForgetPswBinding8 = context.f٦٣٧٠;
                        if (activityForgetPswBinding8 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str5 = AbstractC٣١٩٠.m٩٨٠٤(activityForgetPswBinding8.etPasswordAgain);
                        ActivityForgetPswBinding activityForgetPswBinding9 = context.f٦٣٧٠;
                        if (activityForgetPswBinding9 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str6 = AbstractC٣١٩٠.m٩٨٠٤(activityForgetPswBinding9.codeEdt);
                        if (!StringUtils.isNotEmpty(str6)) {
                            context.toast(context.getString(R.string.register_code_empty));
                            return;
                        }
                        if (StringUtils.isEmpty(str4) || str4.length() < 6) {
                            string = context.getString(R.string.register_check_password);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        } else if (!str4.equals(str5)) {
                            string = context.getString(R.string.two_passwords_are_different);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        } else if (StringUtils.isEmpty(str3)) {
                            string = context.getString(R.string.register_fill_phone);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        } else {
                            string = "";
                        }
                        if (string.length() != 0) {
                            context.toast(string);
                            return;
                        }
                        C٢٦٩٩ r0 = context.m٥٩٨٢();
                        String countryCode = context.m٥٩٨١().getCountryCode();
                        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
                        r0.m٨٩٢٧(countryCode, str3, str6);
                        return;
                }
            }
        });
        ActivityForgetPswBinding activityForgetPswBinding5 = this.f٦٣٧٠;
        if (activityForgetPswBinding5 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i2 = 1;
        activityForgetPswBinding5.back.setOnClickListener(new View.OnClickListener(this) { // from class: ॷॵॺॽ.ञड़ख़ॡ

            public final /* synthetic */ ForgetPasswordActivity f١٤١٦١;

            {
                this.f١٤١٦١ = this;
            }

            public final void onClick(View view) {
                String string;
                Context context = this.f١٤١٦١;
                switch (i2) {
                    case 0:
                        ActivityForgetPswBinding activityForgetPswBinding6 = context.f٦٣٧٠;
                        if (activityForgetPswBinding6 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str = AbstractC٣١٩٠.m٩٨٠٤(activityForgetPswBinding6.phoneEdt);
                        String str2 = str.length() > 0 ? str : null;
                        if (str2 == null) {
                            context.toast(context.getString(R.string.input_correct_phone));
                            return;
                        }
                        SmsFilterInfo smsFilterInfo = context.m٥٩٨٢().f١٠٤٦١;
                        if (smsFilterInfo != null) {
                            context.onFilterSmsSuccess(smsFilterInfo);
                            return;
                        } else {
                            context.getDialogManager().अधबह();
                            ((LoginPresenter) context.getMvpPresenter()).filterSms(context.m٥٩٨١().getCountryShort(), context.m٥٩٨١().getCountryCode(), str2, 2);
                            return;
                        }
                    case 1:
                        int i3 = ForgetPasswordActivity.f٦٣٦٩;
                        context.finish();
                        return;
                    case 2:
                        int i4 = ForgetPasswordActivity.f٦٣٦٩;
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    default:
                        ActivityForgetPswBinding activityForgetPswBinding7 = context.f٦٣٧٠;
                        if (activityForgetPswBinding7 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str3 = AbstractC٣١٩٠.m٩٨٠٤(activityForgetPswBinding7.phoneEdt);
                        ActivityForgetPswBinding activityForgetPswBinding8 = context.f٦٣٧٠;
                        if (activityForgetPswBinding8 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str4 = AbstractC٣١٩٠.m٩٨٠٤(activityForgetPswBinding8.etPassword);
                        ActivityForgetPswBinding activityForgetPswBinding9 = context.f٦٣٧٠;
                        if (activityForgetPswBinding9 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str5 = AbstractC٣١٩٠.m٩٨٠٤(activityForgetPswBinding9.etPasswordAgain);
                        ActivityForgetPswBinding activityForgetPswBinding10 = context.f٦٣٧٠;
                        if (activityForgetPswBinding10 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str6 = AbstractC٣١٩٠.m٩٨٠٤(activityForgetPswBinding10.codeEdt);
                        if (!StringUtils.isNotEmpty(str6)) {
                            context.toast(context.getString(R.string.register_code_empty));
                            return;
                        }
                        if (StringUtils.isEmpty(str4) || str4.length() < 6) {
                            string = context.getString(R.string.register_check_password);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        } else if (!str4.equals(str5)) {
                            string = context.getString(R.string.two_passwords_are_different);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        } else if (StringUtils.isEmpty(str3)) {
                            string = context.getString(R.string.register_fill_phone);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        } else {
                            string = "";
                        }
                        if (string.length() != 0) {
                            context.toast(string);
                            return;
                        }
                        C٢٦٩٩ r0 = context.m٥٩٨٢();
                        String countryCode = context.m٥٩٨١().getCountryCode();
                        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
                        r0.m٨٩٢٧(countryCode, str3, str6);
                        return;
                }
            }
        });
        ActivityForgetPswBinding activityForgetPswBinding6 = this.f٦٣٧٠;
        if (activityForgetPswBinding6 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i3 = 2;
        activityForgetPswBinding6.tvPhoneCountyCode.setOnClickListener(new View.OnClickListener(this) { // from class: ॷॵॺॽ.ञड़ख़ॡ

            public final /* synthetic */ ForgetPasswordActivity f١٤١٦١;

            {
                this.f١٤١٦١ = this;
            }

            public final void onClick(View view) {
                String string;
                Context context = this.f١٤١٦١;
                switch (i3) {
                    case 0:
                        ActivityForgetPswBinding activityForgetPswBinding7 = context.f٦٣٧٠;
                        if (activityForgetPswBinding7 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str = AbstractC٣١٩٠.m٩٨٠٤(activityForgetPswBinding7.phoneEdt);
                        String str2 = str.length() > 0 ? str : null;
                        if (str2 == null) {
                            context.toast(context.getString(R.string.input_correct_phone));
                            return;
                        }
                        SmsFilterInfo smsFilterInfo = context.m٥٩٨٢().f١٠٤٦١;
                        if (smsFilterInfo != null) {
                            context.onFilterSmsSuccess(smsFilterInfo);
                            return;
                        } else {
                            context.getDialogManager().अधबह();
                            ((LoginPresenter) context.getMvpPresenter()).filterSms(context.m٥٩٨١().getCountryShort(), context.m٥٩٨١().getCountryCode(), str2, 2);
                            return;
                        }
                    case 1:
                        int i4 = ForgetPasswordActivity.f٦٣٦٩;
                        context.finish();
                        return;
                    case 2:
                        int i5 = ForgetPasswordActivity.f٦٣٦٩;
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    default:
                        ActivityForgetPswBinding activityForgetPswBinding8 = context.f٦٣٧٠;
                        if (activityForgetPswBinding8 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str3 = AbstractC٣١٩٠.m٩٨٠٤(activityForgetPswBinding8.phoneEdt);
                        ActivityForgetPswBinding activityForgetPswBinding9 = context.f٦٣٧٠;
                        if (activityForgetPswBinding9 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str4 = AbstractC٣١٩٠.m٩٨٠٤(activityForgetPswBinding9.etPassword);
                        ActivityForgetPswBinding activityForgetPswBinding10 = context.f٦٣٧٠;
                        if (activityForgetPswBinding10 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str5 = AbstractC٣١٩٠.m٩٨٠٤(activityForgetPswBinding10.etPasswordAgain);
                        ActivityForgetPswBinding activityForgetPswBinding11 = context.f٦٣٧٠;
                        if (activityForgetPswBinding11 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str6 = AbstractC٣١٩٠.m٩٨٠٤(activityForgetPswBinding11.codeEdt);
                        if (!StringUtils.isNotEmpty(str6)) {
                            context.toast(context.getString(R.string.register_code_empty));
                            return;
                        }
                        if (StringUtils.isEmpty(str4) || str4.length() < 6) {
                            string = context.getString(R.string.register_check_password);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        } else if (!str4.equals(str5)) {
                            string = context.getString(R.string.two_passwords_are_different);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        } else if (StringUtils.isEmpty(str3)) {
                            string = context.getString(R.string.register_fill_phone);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        } else {
                            string = "";
                        }
                        if (string.length() != 0) {
                            context.toast(string);
                            return;
                        }
                        C٢٦٩٩ r0 = context.m٥٩٨٢();
                        String countryCode = context.m٥٩٨١().getCountryCode();
                        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
                        r0.m٨٩٢٧(countryCode, str3, str6);
                        return;
                }
            }
        });
        ActivityForgetPswBinding activityForgetPswBinding7 = this.f٦٣٧٠;
        if (activityForgetPswBinding7 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i4 = 3;
        activityForgetPswBinding7.btnModify.setOnClickListener(new View.OnClickListener(this) { // from class: ॷॵॺॽ.ञड़ख़ॡ

            public final /* synthetic */ ForgetPasswordActivity f١٤١٦١;

            {
                this.f١٤١٦١ = this;
            }

            public final void onClick(View view) {
                String string;
                Context context = this.f١٤١٦١;
                switch (i4) {
                    case 0:
                        ActivityForgetPswBinding activityForgetPswBinding8 = context.f٦٣٧٠;
                        if (activityForgetPswBinding8 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str = AbstractC٣١٩٠.m٩٨٠٤(activityForgetPswBinding8.phoneEdt);
                        String str2 = str.length() > 0 ? str : null;
                        if (str2 == null) {
                            context.toast(context.getString(R.string.input_correct_phone));
                            return;
                        }
                        SmsFilterInfo smsFilterInfo = context.m٥٩٨٢().f١٠٤٦١;
                        if (smsFilterInfo != null) {
                            context.onFilterSmsSuccess(smsFilterInfo);
                            return;
                        } else {
                            context.getDialogManager().अधबह();
                            ((LoginPresenter) context.getMvpPresenter()).filterSms(context.m٥٩٨١().getCountryShort(), context.m٥٩٨١().getCountryCode(), str2, 2);
                            return;
                        }
                    case 1:
                        int i5 = ForgetPasswordActivity.f٦٣٦٩;
                        context.finish();
                        return;
                    case 2:
                        int i6 = ForgetPasswordActivity.f٦٣٦٩;
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    default:
                        ActivityForgetPswBinding activityForgetPswBinding9 = context.f٦٣٧٠;
                        if (activityForgetPswBinding9 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str3 = AbstractC٣١٩٠.m٩٨٠٤(activityForgetPswBinding9.phoneEdt);
                        ActivityForgetPswBinding activityForgetPswBinding10 = context.f٦٣٧٠;
                        if (activityForgetPswBinding10 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str4 = AbstractC٣١٩٠.m٩٨٠٤(activityForgetPswBinding10.etPassword);
                        ActivityForgetPswBinding activityForgetPswBinding11 = context.f٦٣٧٠;
                        if (activityForgetPswBinding11 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str5 = AbstractC٣١٩٠.m٩٨٠٤(activityForgetPswBinding11.etPasswordAgain);
                        ActivityForgetPswBinding activityForgetPswBinding12 = context.f٦٣٧٠;
                        if (activityForgetPswBinding12 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str6 = AbstractC٣١٩٠.m٩٨٠٤(activityForgetPswBinding12.codeEdt);
                        if (!StringUtils.isNotEmpty(str6)) {
                            context.toast(context.getString(R.string.register_code_empty));
                            return;
                        }
                        if (StringUtils.isEmpty(str4) || str4.length() < 6) {
                            string = context.getString(R.string.register_check_password);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        } else if (!str4.equals(str5)) {
                            string = context.getString(R.string.two_passwords_are_different);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        } else if (StringUtils.isEmpty(str3)) {
                            string = context.getString(R.string.register_fill_phone);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        } else {
                            string = "";
                        }
                        if (string.length() != 0) {
                            context.toast(string);
                            return;
                        }
                        C٢٦٩٩ r0 = context.m٥٩٨٢();
                        String countryCode = context.m٥٩٨١().getCountryCode();
                        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
                        r0.m٨٩٢٧(countryCode, str3, str6);
                        return;
                }
            }
        });
    }

    @Override // p٣١٤.AbstractC٤٠٧٣, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        m٥٩٨٢().m٨٩٢٤();
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.presenter.login.ILoginMvpView
    public final void onFilterSmsSuccess(SmsFilterInfo smsFilterInfo) {
        C٢٦٩٩ r0 = m٥٩٨٢();
        AbstractC٠٧٣٦ lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        ActivityForgetPswBinding activityForgetPswBinding = this.f٦٣٧٠;
        if (activityForgetPswBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        r0.m٨٩٢٦(this, lifecycle, activityForgetPswBinding.codeGetTv, getDialogManager(), smsFilterInfo);
        C٢٦٩٩ r9 = m٥٩٨٢();
        String countryCode = m٥٩٨١().getCountryCode();
        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
        ActivityForgetPswBinding activityForgetPswBinding2 = this.f٦٣٧٠;
        if (activityForgetPswBinding2 != null) {
            r9.m٨٩٢٥(this, countryCode, StringsKt.थणतख़(String.valueOf(activityForgetPswBinding2.phoneEdt.m١٦٨getText())).toString());
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onResume() {
        super.onResume();
        m٥٩٨٥(m٥٩٨١().getCountryCode());
        showKeyboard(false);
    }

    public final CountryInfo m٥٩٨١() {
        CountryInfo countryInfo = this.f٦٣٧١;
        if (countryInfo != null) {
            return countryInfo;
        }
        Intrinsics.थछबॼ("countryInfo");
        throw null;
    }

    public final C٢٦٩٩ m٥٩٨٢() {
        C٢٦٩٩ r0 = this.f٦٣٧٢;
        if (r0 != null) {
            return r0;
        }
        Intrinsics.थछबॼ("authCodeWrapperFactory");
        throw null;
    }

    @Override // p٠٥٨.InterfaceC٢٧٠٣
    public final void mo٨٩٢٨(String str, String str2, C٣٩٤٢ r12, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "areaCode");
        Intrinsics.checkNotNullParameter(str2, "phoneNumber");
        Intrinsics.checkNotNullParameter(r12, "credential");
        Intrinsics.checkNotNullParameter(str3, "authUid");
        Intrinsics.checkNotNullParameter(str4, "token");
        ActivityForgetPswBinding activityForgetPswBinding = this.f٦٣٧٠;
        if (activityForgetPswBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        Editable editable = activityForgetPswBinding.etPassword.m١٦٨getText();
        CharSequence charSequence = editable != null ? StringsKt.थणतख़(editable) : null;
        if (charSequence != null && charSequence.length() != 0) {
            ((LoginPresenter) getMvpPresenter()).requestResetPwdByFirebaseAuth(str2, r12.getSmsCode(), charSequence.toString(), str, str3, str4);
        } else {
            toast(R.string.register_check_password);
            dismissDialog();
        }
    }

    @Override // p٠٥٨.InterfaceC٢٧٠٣
    public final void mo٨٩٢٩(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "phone");
        Intrinsics.checkNotNullParameter(str2, "smsCode");
        Intrinsics.checkNotNullParameter(str3, "countryCode");
        ActivityForgetPswBinding activityForgetPswBinding = this.f٦٣٧٠;
        if (activityForgetPswBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        Editable editable = activityForgetPswBinding.etPassword.m١٦٨getText();
        CharSequence charSequence = editable != null ? StringsKt.थणतख़(editable) : null;
        if (charSequence != null && charSequence.length() != 0) {
            ((LoginPresenter) getMvpPresenter()).requestResetPwdByNetEaseAuth(str, str2, charSequence.toString(), str3);
        } else {
            toast(R.string.register_check_password);
            dismissDialog();
        }
    }

    public final void m٥٩٨٥(String str) {
        ActivityForgetPswBinding activityForgetPswBinding = this.f٦٣٧٠;
        if (activityForgetPswBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityForgetPswBinding.tvPhoneCountyCode.setText("+" + str);
    }

    @Override // p٣١٤.AbstractC٤٠٧٣, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}