package com.dika.mobile.ui.me.setting.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.lifecycle.AbstractC٠٧٣٦;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.dika.mobile.ui.me.setting.activity.ResetPwdActivity;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.databinding.ActivityResetPwdBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.ॺटॸऎ;
import p٠٥٨.C٢٦٩٩;
import p٠٥٨.InterfaceC٢٧٠٣;
import p٠٦٤.C٢٧٣٧;
import p١٨٩.InterfaceC٣٣٨٧;
import p٢٣٦.C٣٦٣٦;
import p٢٩١.C٣٩٤٢;
import p٣١٠.AbstractC٤٠٥١;
import p٣١٠.C٤٠٥٨;

@CreatePresenter(MinePresenter.class)
@Metadata
public final class ResetPwdActivity extends AbstractC٤٠٥١ implements InterfaceC٣٣٨٧, InterfaceC٢٧٠٣ {

    public static final /* synthetic */ int f٦٥١١ = 0;

    public final Object f٦٥١٢;

    public ActivityResetPwdBinding f٦٥١٣;

    public final Object f٦٥١٤;

    public CountryInfo f٦٥١٥;

    public C٢٦٩٩ f٦٥١٦;

    public ResetPwdActivity() {
        C٢٧٣٧ r0 = new C٢٧٣٧(this, 27);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f٦٥١٤ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, r0);
        this.f٦٥١٢ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٣٦٣٦(26));
    }

    /* JADX WARN: Code duplicated, block: B:37:0x005d  */
    public static final void m٦١١٤(ResetPwdActivity resetPwdActivity) {
        boolean z;
        ActivityResetPwdBinding activityResetPwdBinding = resetPwdActivity.f٦٥١٣;
        if (activityResetPwdBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        Editable editable = activityResetPwdBinding.phoneEdt.m١٦٨getText();
        if (editable == null || editable.length() == 0) {
            z = false;
        } else {
            ActivityResetPwdBinding activityResetPwdBinding2 = resetPwdActivity.f٦٥١٣;
            if (activityResetPwdBinding2 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            Editable editable2 = activityResetPwdBinding2.codeEdt.m١٦٨getText();
            if (editable2 == null || editable2.length() == 0) {
                z = false;
            } else {
                ActivityResetPwdBinding activityResetPwdBinding3 = resetPwdActivity.f٦٥١٣;
                if (activityResetPwdBinding3 == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                Editable editable3 = activityResetPwdBinding3.inputNewPwdEdt.m١٦٨getText();
                if (editable3 == null || editable3.length() == 0) {
                    z = false;
                } else {
                    ActivityResetPwdBinding activityResetPwdBinding4 = resetPwdActivity.f٦٥١٣;
                    if (activityResetPwdBinding4 == null) {
                        Intrinsics.थछबॼ("_binding");
                        throw null;
                    }
                    Editable editable4 = activityResetPwdBinding4.inputPwdEnsureEdt.m١٦٨getText();
                    if (editable4 == null || editable4.length() == 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
            }
        }
        ActivityResetPwdBinding activityResetPwdBinding5 = resetPwdActivity.f٦٥١٣;
        if (activityResetPwdBinding5 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        DrawableTextView drawableTextView = activityResetPwdBinding5.commitBtn;
        drawableTextView.setEnabled(z);
        drawableTextView.setAlpha(z ? 1.0f : 0.5f);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onActivityResult(int i, int i2, Intent intent) {
        CountryInfo countryInfo;
        if (i == 10001 && i2 == -1) {
            if (intent == null || (countryInfo = (CountryInfo) intent.getParcelableExtra("selectedCountry")) == null) {
                return;
            }
            Intrinsics.checkNotNullParameter(countryInfo, "<set-?>");
            this.f٦٥١٥ = countryInfo;
            DemoCache.saveSelectCountryInfo(countryInfo);
            m٦١٢٠(countryInfo);
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // p٣١٠.AbstractC٤٠٥١, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        String phone;
        super.onCreate(bundle);
        ActivityResetPwdBinding activityResetPwdBindingInflate = ActivityResetPwdBinding.inflate(getLayoutInflater());
        this.f٦٥١٣ = activityResetPwdBindingInflate;
        setContentView(activityResetPwdBindingInflate.getRoot());
        ActivityResetPwdBinding activityResetPwdBinding = this.f٦٥١٣;
        if (activityResetPwdBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i = 0;
        activityResetPwdBinding.back.setOnClickListener(new View.OnClickListener(this) { // from class: ॶहख़फ़.रझॵऋ

            public final /* synthetic */ ResetPwdActivity f١٤٠٧٦;

            {
                this.f١٤٠٧٦ = this;
            }

            public final void onClick(View view) {
                CharSequence charSequence;
                ResetPwdActivity resetPwdActivity = this.f١٤٠٧٦;
                switch (i) {
                    case 0:
                        int i2 = ResetPwdActivity.f٦٥١١;
                        resetPwdActivity.finish();
                        return;
                    case 1:
                        ActivityResetPwdBinding activityResetPwdBinding2 = resetPwdActivity.f٦٥١٣;
                        if (activityResetPwdBinding2 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable = activityResetPwdBinding2.phoneEdt.m١٦٨getText();
                        charSequence = editable != null ? StringsKt.थणतख़(editable) : null;
                        if (charSequence == null || charSequence.length() == 0) {
                            resetPwdActivity.toast(R.string.phone_is_not_empty);
                            return;
                        }
                        SmsFilterInfo smsFilterInfo = resetPwdActivity.m٦١١٦().f١٠٤٦١;
                        if (smsFilterInfo != null) {
                            resetPwdActivity.onFilterSmsSuccess(smsFilterInfo);
                            return;
                        } else {
                            resetPwdActivity.getDialogManager().अधबह();
                            ((MinePresenter) resetPwdActivity.getMvpPresenter()).filterSms(resetPwdActivity.m٦١١٥().getCountryShort(), resetPwdActivity.m٦١١٥().getCountryCode(), charSequence.toString(), 5);
                            return;
                        }
                    default:
                        ActivityResetPwdBinding activityResetPwdBinding3 = resetPwdActivity.f٦٥١٣;
                        if (activityResetPwdBinding3 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable2 = activityResetPwdBinding3.phoneEdt.m١٦٨getText();
                        CharSequence charSequence2 = editable2 != null ? StringsKt.थणतख़(editable2) : null;
                        if (charSequence2 == null || charSequence2.length() == 0) {
                            resetPwdActivity.toast(R.string.phone_is_not_empty);
                            return;
                        }
                        ActivityResetPwdBinding activityResetPwdBinding4 = resetPwdActivity.f٦٥١٣;
                        if (activityResetPwdBinding4 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable3 = activityResetPwdBinding4.codeEdt.m١٦٨getText();
                        CharSequence charSequence3 = editable3 != null ? StringsKt.थणतख़(editable3) : null;
                        if (charSequence3 == null || charSequence3.length() == 0) {
                            resetPwdActivity.toast(R.string.input_verify_code);
                            return;
                        }
                        ActivityResetPwdBinding activityResetPwdBinding5 = resetPwdActivity.f٦٥١٣;
                        if (activityResetPwdBinding5 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable4 = activityResetPwdBinding5.inputNewPwdEdt.m١٦٨getText();
                        CharSequence charSequence4 = editable4 != null ? StringsKt.थणतख़(editable4) : null;
                        ActivityResetPwdBinding activityResetPwdBinding6 = resetPwdActivity.f٦٥١٣;
                        if (activityResetPwdBinding6 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable5 = activityResetPwdBinding6.inputPwdEnsureEdt.m١٦٨getText();
                        charSequence = editable5 != null ? StringsKt.थणतख़(editable5) : null;
                        if (charSequence4 == null || charSequence4.length() == 0 || charSequence == null || charSequence.length() == 0 || !Intrinsics.ओथऱछ(charSequence4.toString(), charSequence.toString())) {
                            resetPwdActivity.toast(R.string.two_passwords_are_different);
                            return;
                        }
                        C٢٦٩٩ r0 = resetPwdActivity.m٦١١٦();
                        String countryCode = resetPwdActivity.m٦١١٥().getCountryCode();
                        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
                        r0.m٨٩٢٧(countryCode, charSequence2.toString(), charSequence3.toString());
                        return;
                }
            }
        });
        ActivityResetPwdBinding activityResetPwdBinding2 = this.f٦٥١٣;
        if (activityResetPwdBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityResetPwdBinding2.title.setText(getString(((Boolean) this.f٦٥١٤.getValue()).booleanValue() ? R.string.new_pwd_tip : R.string.reset_login_password));
        UserInfo userInfo = (UserInfo) this.f٦٥١٢.getValue();
        if (userInfo == null || (phone = userInfo.getPhone()) == null) {
            phone = "";
        }
        if (StringsKt.इरउच(phone, "-", false)) {
            List list = StringsKt.जवसझ(phone, new String[]{"-"});
            String str = (String) list.get(0);
            phone = (String) list.get(1);
            ((MinePresenter) getMvpPresenter()).m٦٠٩٢(str);
        }
        ActivityResetPwdBinding activityResetPwdBinding3 = this.f٦٥١٣;
        if (activityResetPwdBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = activityResetPwdBinding3.phoneEdt;
        appCompatEditText.setText(phone);
        appCompatEditText.setFocusable(false);
        appCompatEditText.setFocusableInTouchMode(false);
        ॺलऎऑ.ओथऱछ(appCompatEditText);
        appCompatEditText.addTextChangedListener(new C٤٠٥٨(this, 2));
        ActivityResetPwdBinding activityResetPwdBinding4 = this.f٦٥١٣;
        if (activityResetPwdBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText2 = activityResetPwdBinding4.codeEdt;
        Intrinsics.ञड़ख़ॡ(appCompatEditText2);
        ॺलऎऑ.षग़य़ख(appCompatEditText2);
        appCompatEditText2.addTextChangedListener(new C٤٠٥٨(this, 3));
        ActivityResetPwdBinding activityResetPwdBinding5 = this.f٦٥١٣;
        if (activityResetPwdBinding5 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityResetPwdBinding5.codeGetTv.setClickable(true);
        ActivityResetPwdBinding activityResetPwdBinding6 = this.f٦٥١٣;
        if (activityResetPwdBinding6 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText3 = activityResetPwdBinding6.inputNewPwdEdt;
        Intrinsics.checkNotNullExpressionValue(appCompatEditText3, "inputNewPwdEdt");
        appCompatEditText3.addTextChangedListener(new C٤٠٥٨(this, 0));
        ActivityResetPwdBinding activityResetPwdBinding7 = this.f٦٥١٣;
        if (activityResetPwdBinding7 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText4 = activityResetPwdBinding7.inputPwdEnsureEdt;
        Intrinsics.checkNotNullExpressionValue(appCompatEditText4, "inputPwdEnsureEdt");
        appCompatEditText4.addTextChangedListener(new C٤٠٥٨(this, 1));
        ActivityResetPwdBinding activityResetPwdBinding8 = this.f٦٥١٣;
        if (activityResetPwdBinding8 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i2 = 1;
        activityResetPwdBinding8.codeGetTv.setOnClickListener(new View.OnClickListener(this) { // from class: ॶहख़फ़.रझॵऋ

            public final /* synthetic */ ResetPwdActivity f١٤٠٧٦;

            {
                this.f١٤٠٧٦ = this;
            }

            public final void onClick(View view) {
                CharSequence charSequence;
                ResetPwdActivity resetPwdActivity = this.f١٤٠٧٦;
                switch (i2) {
                    case 0:
                        int i3 = ResetPwdActivity.f٦٥١١;
                        resetPwdActivity.finish();
                        return;
                    case 1:
                        ActivityResetPwdBinding activityResetPwdBinding9 = resetPwdActivity.f٦٥١٣;
                        if (activityResetPwdBinding9 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable = activityResetPwdBinding9.phoneEdt.m١٦٨getText();
                        charSequence = editable != null ? StringsKt.थणतख़(editable) : null;
                        if (charSequence == null || charSequence.length() == 0) {
                            resetPwdActivity.toast(R.string.phone_is_not_empty);
                            return;
                        }
                        SmsFilterInfo smsFilterInfo = resetPwdActivity.m٦١١٦().f١٠٤٦١;
                        if (smsFilterInfo != null) {
                            resetPwdActivity.onFilterSmsSuccess(smsFilterInfo);
                            return;
                        } else {
                            resetPwdActivity.getDialogManager().अधबह();
                            ((MinePresenter) resetPwdActivity.getMvpPresenter()).filterSms(resetPwdActivity.m٦١١٥().getCountryShort(), resetPwdActivity.m٦١١٥().getCountryCode(), charSequence.toString(), 5);
                            return;
                        }
                    default:
                        ActivityResetPwdBinding activityResetPwdBinding10 = resetPwdActivity.f٦٥١٣;
                        if (activityResetPwdBinding10 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable2 = activityResetPwdBinding10.phoneEdt.m١٦٨getText();
                        CharSequence charSequence2 = editable2 != null ? StringsKt.थणतख़(editable2) : null;
                        if (charSequence2 == null || charSequence2.length() == 0) {
                            resetPwdActivity.toast(R.string.phone_is_not_empty);
                            return;
                        }
                        ActivityResetPwdBinding activityResetPwdBinding11 = resetPwdActivity.f٦٥١٣;
                        if (activityResetPwdBinding11 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable3 = activityResetPwdBinding11.codeEdt.m١٦٨getText();
                        CharSequence charSequence3 = editable3 != null ? StringsKt.थणतख़(editable3) : null;
                        if (charSequence3 == null || charSequence3.length() == 0) {
                            resetPwdActivity.toast(R.string.input_verify_code);
                            return;
                        }
                        ActivityResetPwdBinding activityResetPwdBinding12 = resetPwdActivity.f٦٥١٣;
                        if (activityResetPwdBinding12 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable4 = activityResetPwdBinding12.inputNewPwdEdt.m١٦٨getText();
                        CharSequence charSequence4 = editable4 != null ? StringsKt.थणतख़(editable4) : null;
                        ActivityResetPwdBinding activityResetPwdBinding13 = resetPwdActivity.f٦٥١٣;
                        if (activityResetPwdBinding13 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable5 = activityResetPwdBinding13.inputPwdEnsureEdt.m١٦٨getText();
                        charSequence = editable5 != null ? StringsKt.थणतख़(editable5) : null;
                        if (charSequence4 == null || charSequence4.length() == 0 || charSequence == null || charSequence.length() == 0 || !Intrinsics.ओथऱछ(charSequence4.toString(), charSequence.toString())) {
                            resetPwdActivity.toast(R.string.two_passwords_are_different);
                            return;
                        }
                        C٢٦٩٩ r0 = resetPwdActivity.m٦١١٦();
                        String countryCode = resetPwdActivity.m٦١١٥().getCountryCode();
                        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
                        r0.m٨٩٢٧(countryCode, charSequence2.toString(), charSequence3.toString());
                        return;
                }
            }
        });
        ActivityResetPwdBinding activityResetPwdBinding9 = this.f٦٥١٣;
        if (activityResetPwdBinding9 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i3 = 2;
        activityResetPwdBinding9.commitBtn.setOnClickListener(new View.OnClickListener(this) { // from class: ॶहख़फ़.रझॵऋ

            public final /* synthetic */ ResetPwdActivity f١٤٠٧٦;

            {
                this.f١٤٠٧٦ = this;
            }

            public final void onClick(View view) {
                CharSequence charSequence;
                ResetPwdActivity resetPwdActivity = this.f١٤٠٧٦;
                switch (i3) {
                    case 0:
                        int i4 = ResetPwdActivity.f٦٥١١;
                        resetPwdActivity.finish();
                        return;
                    case 1:
                        ActivityResetPwdBinding activityResetPwdBinding10 = resetPwdActivity.f٦٥١٣;
                        if (activityResetPwdBinding10 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable = activityResetPwdBinding10.phoneEdt.m١٦٨getText();
                        charSequence = editable != null ? StringsKt.थणतख़(editable) : null;
                        if (charSequence == null || charSequence.length() == 0) {
                            resetPwdActivity.toast(R.string.phone_is_not_empty);
                            return;
                        }
                        SmsFilterInfo smsFilterInfo = resetPwdActivity.m٦١١٦().f١٠٤٦١;
                        if (smsFilterInfo != null) {
                            resetPwdActivity.onFilterSmsSuccess(smsFilterInfo);
                            return;
                        } else {
                            resetPwdActivity.getDialogManager().अधबह();
                            ((MinePresenter) resetPwdActivity.getMvpPresenter()).filterSms(resetPwdActivity.m٦١١٥().getCountryShort(), resetPwdActivity.m٦١١٥().getCountryCode(), charSequence.toString(), 5);
                            return;
                        }
                    default:
                        ActivityResetPwdBinding activityResetPwdBinding11 = resetPwdActivity.f٦٥١٣;
                        if (activityResetPwdBinding11 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable2 = activityResetPwdBinding11.phoneEdt.m١٦٨getText();
                        CharSequence charSequence2 = editable2 != null ? StringsKt.थणतख़(editable2) : null;
                        if (charSequence2 == null || charSequence2.length() == 0) {
                            resetPwdActivity.toast(R.string.phone_is_not_empty);
                            return;
                        }
                        ActivityResetPwdBinding activityResetPwdBinding12 = resetPwdActivity.f٦٥١٣;
                        if (activityResetPwdBinding12 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable3 = activityResetPwdBinding12.codeEdt.m١٦٨getText();
                        CharSequence charSequence3 = editable3 != null ? StringsKt.थणतख़(editable3) : null;
                        if (charSequence3 == null || charSequence3.length() == 0) {
                            resetPwdActivity.toast(R.string.input_verify_code);
                            return;
                        }
                        ActivityResetPwdBinding activityResetPwdBinding13 = resetPwdActivity.f٦٥١٣;
                        if (activityResetPwdBinding13 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable4 = activityResetPwdBinding13.inputNewPwdEdt.m١٦٨getText();
                        CharSequence charSequence4 = editable4 != null ? StringsKt.थणतख़(editable4) : null;
                        ActivityResetPwdBinding activityResetPwdBinding14 = resetPwdActivity.f٦٥١٣;
                        if (activityResetPwdBinding14 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable5 = activityResetPwdBinding14.inputPwdEnsureEdt.m١٦٨getText();
                        charSequence = editable5 != null ? StringsKt.थणतख़(editable5) : null;
                        if (charSequence4 == null || charSequence4.length() == 0 || charSequence == null || charSequence.length() == 0 || !Intrinsics.ओथऱछ(charSequence4.toString(), charSequence.toString())) {
                            resetPwdActivity.toast(R.string.two_passwords_are_different);
                            return;
                        }
                        C٢٦٩٩ r0 = resetPwdActivity.m٦١١٦();
                        String countryCode = resetPwdActivity.m٦١١٥().getCountryCode();
                        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
                        r0.m٨٩٢٧(countryCode, charSequence2.toString(), charSequence3.toString());
                        return;
                }
            }
        });
    }

    @Override // p٣١٠.AbstractC٤٠٥١, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        m٦١١٦().m٨٩٢٤();
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void onFilterSmsSuccess(SmsFilterInfo smsFilterInfo) {
        C٢٦٩٩ r0 = m٦١١٦();
        AbstractC٠٧٣٦ lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        ActivityResetPwdBinding activityResetPwdBinding = this.f٦٥١٣;
        if (activityResetPwdBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        r0.m٨٩٢٦(this, lifecycle, activityResetPwdBinding.codeGetTv, getDialogManager(), smsFilterInfo);
        C٢٦٩٩ r9 = m٦١١٦();
        String countryCode = m٦١١٥().getCountryCode();
        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
        ActivityResetPwdBinding activityResetPwdBinding2 = this.f٦٥١٣;
        if (activityResetPwdBinding2 != null) {
            r9.m٨٩٢٥(this, countryCode, StringsKt.थणतख़(String.valueOf(activityResetPwdBinding2.phoneEdt.m١٦٨getText())).toString());
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onResume() {
        super.onResume();
        m٦١٢٠(m٦١١٥());
        showKeyboard(false);
    }

    public final CountryInfo m٦١١٥() {
        CountryInfo countryInfo = this.f٦٥١٥;
        if (countryInfo != null) {
            return countryInfo;
        }
        Intrinsics.थछबॼ("_countryInfo");
        throw null;
    }

    public final C٢٦٩٩ m٦١١٦() {
        C٢٦٩٩ r0 = this.f٦٥١٦;
        if (r0 != null) {
            return r0;
        }
        Intrinsics.थछबॼ("authCodeWrapperFactory");
        throw null;
    }

    @Override // p٠٥٨.InterfaceC٢٧٠٣
    public final void mo٨٩٢٨(String str, String str2, C٣٩٤٢ r13, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "areaCode");
        Intrinsics.checkNotNullParameter(str2, "phoneNumber");
        Intrinsics.checkNotNullParameter(r13, "credential");
        Intrinsics.checkNotNullParameter(str3, "authUid");
        Intrinsics.checkNotNullParameter(str4, "token");
        ActivityResetPwdBinding activityResetPwdBinding = this.f٦٥١٣;
        if (activityResetPwdBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        Editable editable = activityResetPwdBinding.inputNewPwdEdt.m١٦٨getText();
        CharSequence charSequence = editable != null ? StringsKt.थणतख़(editable) : null;
        ActivityResetPwdBinding activityResetPwdBinding2 = this.f٦٥١٣;
        if (activityResetPwdBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        Editable editable2 = activityResetPwdBinding2.inputPwdEnsureEdt.m١٦٨getText();
        CharSequence charSequence2 = editable2 != null ? StringsKt.थणतख़(editable2) : null;
        if (charSequence == null || charSequence.length() == 0 || charSequence2 == null || charSequence2.length() == 0 || !Intrinsics.ओथऱछ(charSequence.toString(), charSequence2.toString())) {
            toast(R.string.two_passwords_are_different);
        } else {
            ((MinePresenter) getMvpPresenter()).m٦٠٩٤(str2, m٦١١٥().getCountryCode(), charSequence.toString(), charSequence2.toString(), r13.getSmsCode(), str3, str4);
        }
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٠٦(CountryInfo countryInfo) {
        if (countryInfo != null) {
            Intrinsics.checkNotNullParameter(countryInfo, "<set-?>");
            this.f٦٥١٥ = countryInfo;
            DemoCache.saveSelectCountryInfo(countryInfo);
            m٦١٢٠(countryInfo);
        }
    }

    @Override // p٠٥٨.InterfaceC٢٧٠٣
    public final void mo٨٩٢٩(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "phone");
        Intrinsics.checkNotNullParameter(str2, "smsCode");
        Intrinsics.checkNotNullParameter(str3, "countryCode");
        ActivityResetPwdBinding activityResetPwdBinding = this.f٦٥١٣;
        if (activityResetPwdBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        Editable editable = activityResetPwdBinding.inputNewPwdEdt.m١٦٨getText();
        CharSequence charSequence = editable != null ? StringsKt.थणतख़(editable) : null;
        ActivityResetPwdBinding activityResetPwdBinding2 = this.f٦٥١٣;
        if (activityResetPwdBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        Editable editable2 = activityResetPwdBinding2.inputPwdEnsureEdt.m١٦٨getText();
        CharSequence charSequence2 = editable2 != null ? StringsKt.थणतख़(editable2) : null;
        if (charSequence == null || charSequence.length() == 0 || charSequence2 == null || charSequence2.length() == 0 || !Intrinsics.ओथऱछ(charSequence.toString(), charSequence2.toString())) {
            toast(R.string.two_passwords_are_different);
        } else {
            ((MinePresenter) getMvpPresenter()).m٦٠٦١(str, str3, charSequence.toString(), charSequence2.toString(), str2);
        }
    }

    public final void m٦١٢٠(CountryInfo countryInfo) {
        ActivityResetPwdBinding activityResetPwdBinding = this.f٦٥١٣;
        if (activityResetPwdBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityResetPwdBinding.tvPhoneCountyCode.setText("+" + countryInfo.getCountryCode());
    }

    @Override // p٣١٠.AbstractC٤٠٥١, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}