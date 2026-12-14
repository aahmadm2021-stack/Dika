package com.dika.mobile.ui.me.setting.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.lifecycle.AbstractC٠٧٣٦;
import com.dika.mobile.ui.login.activity.SelectCountryActivity;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.dika.mobile.ui.me.setting.activity.ResetBindPhoneActivity;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.databinding.ActivityBinderPhoneNumberBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p٠٥٨.C٢٦٩٩;
import p٠٥٨.InterfaceC٢٧٠٣;
import p١٨٩.InterfaceC٣٣٨٧;
import p٢٩١.C٣٩٤٢;
import p٣١٠.AbstractC٤٠٥٥;
import p٣١٠.C٤٠٤٦;

@CreatePresenter(MinePresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 */
public final class ResetBindPhoneActivity extends AbstractC٤٠٥٥ implements InterfaceC٣٣٨٧, InterfaceC٢٧٠٣ {

    public static final /* synthetic */ int f٦٥٠٧ = 0;

    public ActivityBinderPhoneNumberBinding f٦٥٠٨;

    public CountryInfo f٦٥٠٩;

    public C٢٦٩٩ f٦٥١٠;

    /* JADX WARN: Code duplicated, block: B:19:0x0031  */
    public static final void m٦١٠٨(ResetBindPhoneActivity resetBindPhoneActivity) {
        boolean z;
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = resetBindPhoneActivity.f٦٥٠٨;
        if (activityBinderPhoneNumberBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        DrawableTextView drawableTextView = activityBinderPhoneNumberBinding.btnBinderRequest;
        Editable editable = activityBinderPhoneNumberBinding.phoneEdt.m١٦٨getText();
        if (editable == null || editable.length() == 0) {
            z = false;
        } else {
            ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding2 = resetBindPhoneActivity.f٦٥٠٨;
            if (activityBinderPhoneNumberBinding2 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            Editable editable2 = activityBinderPhoneNumberBinding2.codeEdt.m١٦٨getText();
            if (editable2 == null || editable2.length() == 0) {
                z = false;
            } else {
                z = true;
            }
        }
        drawableTextView.setEnabled(z);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onActivityResult(int i, int i2, Intent intent) {
        CountryInfo parcelableExtra;
        if (i == 10001 && i2 == -1 && intent != null && (parcelableExtra = intent.getParcelableExtra("selectedCountry")) != null) {
            m٦١١٣();
            Intrinsics.checkNotNullParameter(parcelableExtra, "<set-?>");
            this.f٦٥٠٩ = parcelableExtra;
            DemoCache.saveSelectCountryInfo(parcelableExtra);
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٣١٠.AbstractC٤٠٥٥, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBindingInflate = ActivityBinderPhoneNumberBinding.inflate(getLayoutInflater());
        this.f٦٥٠٨ = activityBinderPhoneNumberBindingInflate;
        setContentView(activityBinderPhoneNumberBindingInflate.getRoot());
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = this.f٦٥٠٨;
        if (activityBinderPhoneNumberBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = activityBinderPhoneNumberBinding.phoneEdt;
        Intrinsics.ञड़ख़ॡ(appCompatEditText);
        ॺलऎऑ.ओथऱछ(appCompatEditText);
        appCompatEditText.addTextChangedListener(new C٤٠٤٦(this, 0));
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding2 = this.f٦٥٠٨;
        if (activityBinderPhoneNumberBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText2 = activityBinderPhoneNumberBinding2.codeEdt;
        Intrinsics.ञड़ख़ॡ(appCompatEditText2);
        ॺलऎऑ.षग़य़ख(appCompatEditText2);
        appCompatEditText2.addTextChangedListener(new C٤٠٤٦(this, 1));
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding3 = this.f٦٥٠٨;
        if (activityBinderPhoneNumberBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i = 0;
        activityBinderPhoneNumberBinding3.back.setOnClickListener(new View.OnClickListener(this) { // from class: ॶहख़फ़.ॺलऎऑ

            public final /* synthetic */ ResetBindPhoneActivity f١٤٠٨٤;

            {
                this.f١٤٠٨٤ = this;
            }

            public final void onClick(View view) {
                Context context = this.f١٤٠٨٤;
                switch (i) {
                    case 0:
                        int i2 = ResetBindPhoneActivity.f٦٥٠٧;
                        context.finish();
                        return;
                    case 1:
                        int i3 = ResetBindPhoneActivity.f٦٥٠٧;
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 2:
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding4 = context.f٦٥٠٨;
                        if (activityBinderPhoneNumberBinding4 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable = activityBinderPhoneNumberBinding4.phoneEdt.m١٦٨getText();
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding5 = context.f٦٥٠٨;
                        if (activityBinderPhoneNumberBinding5 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable2 = activityBinderPhoneNumberBinding5.codeEdt.m١٦٨getText();
                        if (editable == null || editable.length() == 0 || editable2 == null || editable2.length() == 0) {
                            context.toast(context.getString(R.string.message_not_empty));
                            return;
                        }
                        C٢٦٩٩ r0 = context.m٦١١٠();
                        String countryCode = context.m٦١٠٩().getCountryCode();
                        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
                        r0.m٨٩٢٧(countryCode, editable.toString(), editable2.toString());
                        return;
                    default:
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding6 = context.f٦٥٠٨;
                        if (activityBinderPhoneNumberBinding6 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable3 = activityBinderPhoneNumberBinding6.phoneEdt.m١٦٨getText();
                        CharSequence charSequence = editable3 != null ? StringsKt.थणतख़(editable3) : null;
                        if (charSequence == null || charSequence.length() == 0) {
                            context.toast(R.string.phone_is_not_empty);
                            return;
                        }
                        SmsFilterInfo smsFilterInfo = context.m٦١١٠().f١٠٤٦١;
                        if (smsFilterInfo != null) {
                            context.onFilterSmsSuccess(smsFilterInfo);
                            return;
                        } else {
                            context.getDialogManager().अधबह();
                            ((MinePresenter) context.getMvpPresenter()).filterSms(context.m٦١٠٩().getCountryShort(), context.m٦١٠٩().getCountryCode(), charSequence.toString(), 4);
                            return;
                        }
                }
            }
        });
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding4 = this.f٦٥٠٨;
        if (activityBinderPhoneNumberBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i2 = 1;
        activityBinderPhoneNumberBinding4.tvPhoneCountyCode.setOnClickListener(new View.OnClickListener(this) { // from class: ॶहख़फ़.ॺलऎऑ

            public final /* synthetic */ ResetBindPhoneActivity f١٤٠٨٤;

            {
                this.f١٤٠٨٤ = this;
            }

            public final void onClick(View view) {
                Context context = this.f١٤٠٨٤;
                switch (i2) {
                    case 0:
                        int i3 = ResetBindPhoneActivity.f٦٥٠٧;
                        context.finish();
                        return;
                    case 1:
                        int i4 = ResetBindPhoneActivity.f٦٥٠٧;
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 2:
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding5 = context.f٦٥٠٨;
                        if (activityBinderPhoneNumberBinding5 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable = activityBinderPhoneNumberBinding5.phoneEdt.m١٦٨getText();
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding6 = context.f٦٥٠٨;
                        if (activityBinderPhoneNumberBinding6 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable2 = activityBinderPhoneNumberBinding6.codeEdt.m١٦٨getText();
                        if (editable == null || editable.length() == 0 || editable2 == null || editable2.length() == 0) {
                            context.toast(context.getString(R.string.message_not_empty));
                            return;
                        }
                        C٢٦٩٩ r0 = context.m٦١١٠();
                        String countryCode = context.m٦١٠٩().getCountryCode();
                        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
                        r0.m٨٩٢٧(countryCode, editable.toString(), editable2.toString());
                        return;
                    default:
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding7 = context.f٦٥٠٨;
                        if (activityBinderPhoneNumberBinding7 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable3 = activityBinderPhoneNumberBinding7.phoneEdt.m١٦٨getText();
                        CharSequence charSequence = editable3 != null ? StringsKt.थणतख़(editable3) : null;
                        if (charSequence == null || charSequence.length() == 0) {
                            context.toast(R.string.phone_is_not_empty);
                            return;
                        }
                        SmsFilterInfo smsFilterInfo = context.m٦١١٠().f١٠٤٦١;
                        if (smsFilterInfo != null) {
                            context.onFilterSmsSuccess(smsFilterInfo);
                            return;
                        } else {
                            context.getDialogManager().अधबह();
                            ((MinePresenter) context.getMvpPresenter()).filterSms(context.m٦١٠٩().getCountryShort(), context.m٦١٠٩().getCountryCode(), charSequence.toString(), 4);
                            return;
                        }
                }
            }
        });
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding5 = this.f٦٥٠٨;
        if (activityBinderPhoneNumberBinding5 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i3 = 2;
        activityBinderPhoneNumberBinding5.btnBinderRequest.setOnClickListener(new View.OnClickListener(this) { // from class: ॶहख़फ़.ॺलऎऑ

            public final /* synthetic */ ResetBindPhoneActivity f١٤٠٨٤;

            {
                this.f١٤٠٨٤ = this;
            }

            public final void onClick(View view) {
                Context context = this.f١٤٠٨٤;
                switch (i3) {
                    case 0:
                        int i4 = ResetBindPhoneActivity.f٦٥٠٧;
                        context.finish();
                        return;
                    case 1:
                        int i5 = ResetBindPhoneActivity.f٦٥٠٧;
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 2:
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding6 = context.f٦٥٠٨;
                        if (activityBinderPhoneNumberBinding6 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable = activityBinderPhoneNumberBinding6.phoneEdt.m١٦٨getText();
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding7 = context.f٦٥٠٨;
                        if (activityBinderPhoneNumberBinding7 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable2 = activityBinderPhoneNumberBinding7.codeEdt.m١٦٨getText();
                        if (editable == null || editable.length() == 0 || editable2 == null || editable2.length() == 0) {
                            context.toast(context.getString(R.string.message_not_empty));
                            return;
                        }
                        C٢٦٩٩ r0 = context.m٦١١٠();
                        String countryCode = context.m٦١٠٩().getCountryCode();
                        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
                        r0.m٨٩٢٧(countryCode, editable.toString(), editable2.toString());
                        return;
                    default:
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding8 = context.f٦٥٠٨;
                        if (activityBinderPhoneNumberBinding8 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable3 = activityBinderPhoneNumberBinding8.phoneEdt.m١٦٨getText();
                        CharSequence charSequence = editable3 != null ? StringsKt.थणतख़(editable3) : null;
                        if (charSequence == null || charSequence.length() == 0) {
                            context.toast(R.string.phone_is_not_empty);
                            return;
                        }
                        SmsFilterInfo smsFilterInfo = context.m٦١١٠().f١٠٤٦١;
                        if (smsFilterInfo != null) {
                            context.onFilterSmsSuccess(smsFilterInfo);
                            return;
                        } else {
                            context.getDialogManager().अधबह();
                            ((MinePresenter) context.getMvpPresenter()).filterSms(context.m٦١٠٩().getCountryShort(), context.m٦١٠٩().getCountryCode(), charSequence.toString(), 4);
                            return;
                        }
                }
            }
        });
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding6 = this.f٦٥٠٨;
        if (activityBinderPhoneNumberBinding6 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i4 = 3;
        activityBinderPhoneNumberBinding6.codeGetTv.setOnClickListener(new View.OnClickListener(this) { // from class: ॶहख़फ़.ॺलऎऑ

            public final /* synthetic */ ResetBindPhoneActivity f١٤٠٨٤;

            {
                this.f١٤٠٨٤ = this;
            }

            public final void onClick(View view) {
                Context context = this.f١٤٠٨٤;
                switch (i4) {
                    case 0:
                        int i5 = ResetBindPhoneActivity.f٦٥٠٧;
                        context.finish();
                        return;
                    case 1:
                        int i6 = ResetBindPhoneActivity.f٦٥٠٧;
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    case 2:
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding7 = context.f٦٥٠٨;
                        if (activityBinderPhoneNumberBinding7 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable = activityBinderPhoneNumberBinding7.phoneEdt.m١٦٨getText();
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding8 = context.f٦٥٠٨;
                        if (activityBinderPhoneNumberBinding8 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable2 = activityBinderPhoneNumberBinding8.codeEdt.m١٦٨getText();
                        if (editable == null || editable.length() == 0 || editable2 == null || editable2.length() == 0) {
                            context.toast(context.getString(R.string.message_not_empty));
                            return;
                        }
                        C٢٦٩٩ r0 = context.m٦١١٠();
                        String countryCode = context.m٦١٠٩().getCountryCode();
                        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
                        r0.m٨٩٢٧(countryCode, editable.toString(), editable2.toString());
                        return;
                    default:
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding9 = context.f٦٥٠٨;
                        if (activityBinderPhoneNumberBinding9 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        Editable editable3 = activityBinderPhoneNumberBinding9.phoneEdt.m١٦٨getText();
                        CharSequence charSequence = editable3 != null ? StringsKt.थणतख़(editable3) : null;
                        if (charSequence == null || charSequence.length() == 0) {
                            context.toast(R.string.phone_is_not_empty);
                            return;
                        }
                        SmsFilterInfo smsFilterInfo = context.m٦١١٠().f١٠٤٦١;
                        if (smsFilterInfo != null) {
                            context.onFilterSmsSuccess(smsFilterInfo);
                            return;
                        } else {
                            context.getDialogManager().अधबह();
                            ((MinePresenter) context.getMvpPresenter()).filterSms(context.m٦١٠٩().getCountryShort(), context.m٦١٠٩().getCountryCode(), charSequence.toString(), 4);
                            return;
                        }
                }
            }
        });
    }

    @Override // p٣١٠.AbstractC٤٠٥٥, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        m٦١١٠().m٨٩٢٤();
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void onFilterSmsSuccess(SmsFilterInfo smsFilterInfo) {
        C٢٦٩٩ r0 = m٦١١٠();
        AbstractC٠٧٣٦ lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = this.f٦٥٠٨;
        if (activityBinderPhoneNumberBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        r0.m٨٩٢٦(this, lifecycle, activityBinderPhoneNumberBinding.codeGetTv, getDialogManager(), smsFilterInfo);
        C٢٦٩٩ r9 = m٦١١٠();
        String countryCode = m٦١٠٩().getCountryCode();
        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding2 = this.f٦٥٠٨;
        if (activityBinderPhoneNumberBinding2 != null) {
            r9.m٨٩٢٥(this, countryCode, StringsKt.थणतख़(String.valueOf(activityBinderPhoneNumberBinding2.phoneEdt.m١٦٨getText())).toString());
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onResume() {
        super.onResume();
        m٦١١٣();
    }

    public final CountryInfo m٦١٠٩() {
        CountryInfo countryInfo = this.f٦٥٠٩;
        if (countryInfo != null) {
            return countryInfo;
        }
        Intrinsics.थछबॼ("countryInfo");
        throw null;
    }

    public final C٢٦٩٩ m٦١١٠() {
        C٢٦٩٩ r0 = this.f٦٥١٠;
        if (r0 != null) {
            return r0;
        }
        Intrinsics.थछबॼ("authCodeWrapperFactory");
        throw null;
    }

    @Override // p٠٥٨.InterfaceC٢٧٠٣
    public final void mo٨٩٢٨(String str, String str2, C٣٩٤٢ r10, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "areaCode");
        Intrinsics.checkNotNullParameter(str2, "phoneNumber");
        Intrinsics.checkNotNullParameter(r10, "credential");
        Intrinsics.checkNotNullParameter(str3, "authUid");
        Intrinsics.checkNotNullParameter(str4, "token");
        ((MinePresenter) getMvpPresenter()).m٦٠٥٧(str2, r10.getSmsCode(), str, str3, str4);
    }

    @Override // p٠٥٨.InterfaceC٢٧٠٣
    public final void mo٨٩٢٩(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "phone");
        Intrinsics.checkNotNullParameter(str2, "smsCode");
        Intrinsics.checkNotNullParameter(str3, "countryCode");
        ((MinePresenter) getMvpPresenter()).m٦٠٧١(str, str2, str3);
    }

    public final void m٦١١٣() {
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = this.f٦٥٠٨;
        if (activityBinderPhoneNumberBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityBinderPhoneNumberBinding.tvPhoneCountyCode.setText("+" + m٦١٠٩().getCountryCode());
    }

    @Override // p٣١٠.AbstractC٤٠٥٥, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}