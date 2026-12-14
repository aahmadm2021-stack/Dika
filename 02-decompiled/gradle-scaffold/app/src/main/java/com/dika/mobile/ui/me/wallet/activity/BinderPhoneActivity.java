package com.dika.mobile.ui.me.wallet.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.lifecycle.AbstractC٠٧٣٦;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.dika.mobile.ui.login.activity.SelectCountryActivity;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.erban.databinding.ActivityBinderPhoneNumberBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p٠٥٣.CountDownTimerC٢٦٩١;
import p٠٥٨.AbstractC٢٧٠٥;
import p٠٥٨.C٢٦٩٩;
import p٠٥٨.InterfaceC٢٧٠٣;
import p١٥٢.AbstractC٣١٩٠;
import p١٨٩.InterfaceC٣٣٨٧;
import p٢٩١.C٣٩٤٢;

@CreatePresenter(MinePresenter.class)
@Metadata
public final class BinderPhoneActivity extends AbstractC١٦٩٧ implements InterfaceC٣٣٨٧, InterfaceC٢٧٠٣ {

    public static final /* synthetic */ int f٦٨١١ = 0;

    public ActivityBinderPhoneNumberBinding f٦٨١٢;

    public boolean f٦٨١٣;

    public int f٦٨١٤;

    public final C١٦٩٩ f٦٨١٥ = new C١٦٩٩(0);

    public CountryInfo f٦٨١٦;

    public C٢٦٩٩ f٦٨١٧;

    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    public static final void m٦٣٦٩(BinderPhoneActivity binderPhoneActivity) {
        boolean z;
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = binderPhoneActivity.f٦٨١٢;
        if (activityBinderPhoneNumberBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        if (StringUtils.isNotEmpty(StringsKt.थणतख़(String.valueOf(activityBinderPhoneNumberBinding.phoneEdt.m١٦٨getText())).toString())) {
            ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding2 = binderPhoneActivity.f٦٨١٢;
            if (activityBinderPhoneNumberBinding2 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            if (StringUtils.isNotEmpty(StringsKt.थणतख़(String.valueOf(activityBinderPhoneNumberBinding2.codeEdt.m١٦٨getText())).toString())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding3 = binderPhoneActivity.f٦٨١٢;
        if (activityBinderPhoneNumberBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        DrawableTextView drawableTextView = activityBinderPhoneNumberBinding3.btnBinderRequest;
        drawableTextView.setEnabled(z);
        drawableTextView.setAlpha(z ? 1.0f : 0.5f);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onActivityResult(int i, int i2, Intent intent) {
        CountryInfo parcelableExtra;
        if (i == 10001 && i2 == -1 && intent != null && (parcelableExtra = intent.getParcelableExtra("selectedCountry")) != null) {
            Intrinsics.checkNotNullParameter(parcelableExtra, "<set-?>");
            this.f٦٨١٦ = parcelableExtra;
            DemoCache.saveSelectCountryInfo(parcelableExtra);
            m٦٣٧٧(parcelableExtra.getCountryCode());
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.ui.me.wallet.activity.AbstractC١٦٩٧, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBindingInflate = ActivityBinderPhoneNumberBinding.inflate(getLayoutInflater());
        this.f٦٨١٢ = activityBinderPhoneNumberBindingInflate;
        setContentView(activityBinderPhoneNumberBindingInflate.getRoot());
        final int i = 0;
        this.f٦٨١٤ = getIntent().getIntExtra("hasBand", 0);
        getIntent().getBooleanExtra("isSetPassword", false);
        final int i2 = 1;
        if (this.f٦٨١٤ == 1) {
            this.f٦٨١٣ = true;
        }
        m٦٣٧١(this.f٦٨١٣);
        try {
            UserInfo currentUserInfo = ((MinePresenter) getMvpPresenter()).getCurrentUserInfo();
            if (currentUserInfo != null) {
                String phone = currentUserInfo.getPhone();
                String phone2 = currentUserInfo.getPhone();
                Intrinsics.checkNotNullExpressionValue(phone2, "getPhone(...)");
                if (StringsKt.इरउच(phone2, "-", false)) {
                    String phone3 = currentUserInfo.getPhone();
                    Intrinsics.checkNotNullExpressionValue(phone3, "getPhone(...)");
                    List list = StringsKt.जवसझ(phone3, new String[]{"-"});
                    String str = (String) list.get(0);
                    phone = (String) list.get(1);
                    ((MinePresenter) getMvpPresenter()).m٦٠٩٢(str);
                }
                ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = this.f٦٨١٢;
                if (activityBinderPhoneNumberBinding == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                activityBinderPhoneNumberBinding.phoneEdt.setText(phone);
            }
        } catch (Exception e) {
            AbstractC٠٩٨٦.m٢٩٢٥("exception_logging e.message=", e.getMessage(), "BinderPhoneActivity");
        }
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding2 = this.f٦٨١٢;
        if (activityBinderPhoneNumberBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = activityBinderPhoneNumberBinding2.phoneEdt;
        appCompatEditText.setFilters(new InputFilter[]{this.f٦٨١٥});
        appCompatEditText.setFocusable(!this.f٦٨١٣);
        appCompatEditText.setFocusableInTouchMode(!this.f٦٨١٣);
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ओथऱछ(appCompatEditText);
        appCompatEditText.addTextChangedListener(new C١٦٩٣(this, i));
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding3 = this.f٦٨١٢;
        if (activityBinderPhoneNumberBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText2 = activityBinderPhoneNumberBinding3.codeEdt;
        Intrinsics.ञड़ख़ॡ(appCompatEditText2);
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.षग़य़ख(appCompatEditText2);
        appCompatEditText2.addTextChangedListener(new C١٦٩٣(this, i2));
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding4 = this.f٦٨١٢;
        if (activityBinderPhoneNumberBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityBinderPhoneNumberBinding4.codeGetTv.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.me.wallet.activity.ञड़ख़ॡ

            public final /* synthetic */ BinderPhoneActivity f٦٨٢٢;

            {
                this.f٦٨٢٢ = this;
            }

            public final void onClick(View view) {
                String str2 = null;
                Context context = this.f٦٨٢٢;
                switch (i) {
                    case 0:
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding5 = context.f٦٨١٢;
                        if (activityBinderPhoneNumberBinding5 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str3 = AbstractC٣١٩٠.m٩٨٠٤(activityBinderPhoneNumberBinding5.phoneEdt);
                        if (str3.length() > 0 && TextUtils.isDigitsOnly(str3)) {
                            str2 = str3;
                        }
                        if (str2 == null) {
                            context.toast(context.getString(R.string.input_correct_phone));
                            return;
                        }
                        SmsFilterInfo smsFilterInfo = context.m٦٣٧٢().f١٠٤٦١;
                        if (smsFilterInfo != null) {
                            context.onFilterSmsSuccess(smsFilterInfo);
                            return;
                        } else {
                            context.getDialogManager().अधबह();
                            ((MinePresenter) context.getMvpPresenter()).filterSms(context.m٦٣٧٠().getCountryShort(), context.m٦٣٧٠().getCountryCode(), str2, 3);
                            return;
                        }
                    case 1:
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding6 = context.f٦٨١٢;
                        if (activityBinderPhoneNumberBinding6 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str4 = AbstractC٣١٩٠.m٩٨٠٤(activityBinderPhoneNumberBinding6.phoneEdt);
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding7 = context.f٦٨١٢;
                        if (activityBinderPhoneNumberBinding7 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str5 = AbstractC٣١٩٠.m٩٨٠٤(activityBinderPhoneNumberBinding7.codeEdt);
                        LogUtil.d("BinderPhoneActivity", "doVerifyInputValid -- phone : " + str4 + " ; smsCode : " + str5);
                        C٢٦٩٩ r0 = context.m٦٣٧٢();
                        String countryCode = context.m٦٣٧٠().getCountryCode();
                        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
                        r0.m٨٩٢٧(countryCode, str4, str5);
                        return;
                    case 2:
                        if (context.f٦٨١٣) {
                            return;
                        }
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    default:
                        int i3 = BinderPhoneActivity.f٦٨١١;
                        context.finish();
                        return;
                }
            }
        });
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding5 = this.f٦٨١٢;
        if (activityBinderPhoneNumberBinding5 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityBinderPhoneNumberBinding5.btnBinderRequest.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.me.wallet.activity.ञड़ख़ॡ

            public final /* synthetic */ BinderPhoneActivity f٦٨٢٢;

            {
                this.f٦٨٢٢ = this;
            }

            public final void onClick(View view) {
                String str2 = null;
                Context context = this.f٦٨٢٢;
                switch (i2) {
                    case 0:
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding6 = context.f٦٨١٢;
                        if (activityBinderPhoneNumberBinding6 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str3 = AbstractC٣١٩٠.m٩٨٠٤(activityBinderPhoneNumberBinding6.phoneEdt);
                        if (str3.length() > 0 && TextUtils.isDigitsOnly(str3)) {
                            str2 = str3;
                        }
                        if (str2 == null) {
                            context.toast(context.getString(R.string.input_correct_phone));
                            return;
                        }
                        SmsFilterInfo smsFilterInfo = context.m٦٣٧٢().f١٠٤٦١;
                        if (smsFilterInfo != null) {
                            context.onFilterSmsSuccess(smsFilterInfo);
                            return;
                        } else {
                            context.getDialogManager().अधबह();
                            ((MinePresenter) context.getMvpPresenter()).filterSms(context.m٦٣٧٠().getCountryShort(), context.m٦٣٧٠().getCountryCode(), str2, 3);
                            return;
                        }
                    case 1:
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding7 = context.f٦٨١٢;
                        if (activityBinderPhoneNumberBinding7 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str4 = AbstractC٣١٩٠.m٩٨٠٤(activityBinderPhoneNumberBinding7.phoneEdt);
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding8 = context.f٦٨١٢;
                        if (activityBinderPhoneNumberBinding8 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str5 = AbstractC٣١٩٠.m٩٨٠٤(activityBinderPhoneNumberBinding8.codeEdt);
                        LogUtil.d("BinderPhoneActivity", "doVerifyInputValid -- phone : " + str4 + " ; smsCode : " + str5);
                        C٢٦٩٩ r0 = context.m٦٣٧٢();
                        String countryCode = context.m٦٣٧٠().getCountryCode();
                        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
                        r0.m٨٩٢٧(countryCode, str4, str5);
                        return;
                    case 2:
                        if (context.f٦٨١٣) {
                            return;
                        }
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    default:
                        int i3 = BinderPhoneActivity.f٦٨١١;
                        context.finish();
                        return;
                }
            }
        });
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding6 = this.f٦٨١٢;
        if (activityBinderPhoneNumberBinding6 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i3 = 2;
        activityBinderPhoneNumberBinding6.tvPhoneCountyCode.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.me.wallet.activity.ञड़ख़ॡ

            public final /* synthetic */ BinderPhoneActivity f٦٨٢٢;

            {
                this.f٦٨٢٢ = this;
            }

            public final void onClick(View view) {
                String str2 = null;
                Context context = this.f٦٨٢٢;
                switch (i3) {
                    case 0:
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding7 = context.f٦٨١٢;
                        if (activityBinderPhoneNumberBinding7 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str3 = AbstractC٣١٩٠.m٩٨٠٤(activityBinderPhoneNumberBinding7.phoneEdt);
                        if (str3.length() > 0 && TextUtils.isDigitsOnly(str3)) {
                            str2 = str3;
                        }
                        if (str2 == null) {
                            context.toast(context.getString(R.string.input_correct_phone));
                            return;
                        }
                        SmsFilterInfo smsFilterInfo = context.m٦٣٧٢().f١٠٤٦١;
                        if (smsFilterInfo != null) {
                            context.onFilterSmsSuccess(smsFilterInfo);
                            return;
                        } else {
                            context.getDialogManager().अधबह();
                            ((MinePresenter) context.getMvpPresenter()).filterSms(context.m٦٣٧٠().getCountryShort(), context.m٦٣٧٠().getCountryCode(), str2, 3);
                            return;
                        }
                    case 1:
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding8 = context.f٦٨١٢;
                        if (activityBinderPhoneNumberBinding8 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str4 = AbstractC٣١٩٠.m٩٨٠٤(activityBinderPhoneNumberBinding8.phoneEdt);
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding9 = context.f٦٨١٢;
                        if (activityBinderPhoneNumberBinding9 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str5 = AbstractC٣١٩٠.m٩٨٠٤(activityBinderPhoneNumberBinding9.codeEdt);
                        LogUtil.d("BinderPhoneActivity", "doVerifyInputValid -- phone : " + str4 + " ; smsCode : " + str5);
                        C٢٦٩٩ r0 = context.m٦٣٧٢();
                        String countryCode = context.m٦٣٧٠().getCountryCode();
                        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
                        r0.m٨٩٢٧(countryCode, str4, str5);
                        return;
                    case 2:
                        if (context.f٦٨١٣) {
                            return;
                        }
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    default:
                        int i4 = BinderPhoneActivity.f٦٨١١;
                        context.finish();
                        return;
                }
            }
        });
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding7 = this.f٦٨١٢;
        if (activityBinderPhoneNumberBinding7 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i4 = 3;
        activityBinderPhoneNumberBinding7.back.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.me.wallet.activity.ञड़ख़ॡ

            public final /* synthetic */ BinderPhoneActivity f٦٨٢٢;

            {
                this.f٦٨٢٢ = this;
            }

            public final void onClick(View view) {
                String str2 = null;
                Context context = this.f٦٨٢٢;
                switch (i4) {
                    case 0:
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding8 = context.f٦٨١٢;
                        if (activityBinderPhoneNumberBinding8 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str3 = AbstractC٣١٩٠.m٩٨٠٤(activityBinderPhoneNumberBinding8.phoneEdt);
                        if (str3.length() > 0 && TextUtils.isDigitsOnly(str3)) {
                            str2 = str3;
                        }
                        if (str2 == null) {
                            context.toast(context.getString(R.string.input_correct_phone));
                            return;
                        }
                        SmsFilterInfo smsFilterInfo = context.m٦٣٧٢().f١٠٤٦١;
                        if (smsFilterInfo != null) {
                            context.onFilterSmsSuccess(smsFilterInfo);
                            return;
                        } else {
                            context.getDialogManager().अधबह();
                            ((MinePresenter) context.getMvpPresenter()).filterSms(context.m٦٣٧٠().getCountryShort(), context.m٦٣٧٠().getCountryCode(), str2, 3);
                            return;
                        }
                    case 1:
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding9 = context.f٦٨١٢;
                        if (activityBinderPhoneNumberBinding9 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str4 = AbstractC٣١٩٠.m٩٨٠٤(activityBinderPhoneNumberBinding9.phoneEdt);
                        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding10 = context.f٦٨١٢;
                        if (activityBinderPhoneNumberBinding10 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str5 = AbstractC٣١٩٠.m٩٨٠٤(activityBinderPhoneNumberBinding10.codeEdt);
                        LogUtil.d("BinderPhoneActivity", "doVerifyInputValid -- phone : " + str4 + " ; smsCode : " + str5);
                        C٢٦٩٩ r0 = context.m٦٣٧٢();
                        String countryCode = context.m٦٣٧٠().getCountryCode();
                        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
                        r0.m٨٩٢٧(countryCode, str4, str5);
                        return;
                    case 2:
                        if (context.f٦٨١٣) {
                            return;
                        }
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    default:
                        int i5 = BinderPhoneActivity.f٦٨١١;
                        context.finish();
                        return;
                }
            }
        });
    }

    @Override // com.dika.mobile.ui.me.wallet.activity.AbstractC١٦٩٧, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        m٦٣٧٢().m٨٩٢٤();
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void onFilterSmsSuccess(SmsFilterInfo smsFilterInfo) {
        C٢٦٩٩ r0 = m٦٣٧٢();
        AbstractC٠٧٣٦ lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = this.f٦٨١٢;
        if (activityBinderPhoneNumberBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        r0.m٨٩٢٦(this, lifecycle, activityBinderPhoneNumberBinding.codeGetTv, getDialogManager(), smsFilterInfo);
        C٢٦٩٩ r9 = m٦٣٧٢();
        String countryCode = m٦٣٧٠().getCountryCode();
        Intrinsics.checkNotNullExpressionValue(countryCode, "getCountryCode(...)");
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding2 = this.f٦٨١٢;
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
        m٦٣٧٧(m٦٣٧٠().getCountryCode());
        showKeyboard(false);
    }

    public final CountryInfo m٦٣٧٠() {
        CountryInfo countryInfo = this.f٦٨١٦;
        if (countryInfo != null) {
            return countryInfo;
        }
        Intrinsics.थछबॼ("_countryInfo");
        throw null;
    }

    public final void m٦٣٧١(boolean z) {
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = this.f٦٨١٢;
        if (activityBinderPhoneNumberBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityBinderPhoneNumberBinding.title.setText(getString(z ? R.string.change_bind_phone : R.string.bind_phone));
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding2 = this.f٦٨١٢;
        if (activityBinderPhoneNumberBinding2 != null) {
            activityBinderPhoneNumberBinding2.btnBinderRequest.setText(getString(z ? R.string.ensure_change : R.string.ensure_bind));
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    public final C٢٦٩٩ m٦٣٧٢() {
        C٢٦٩٩ r0 = this.f٦٨١٧;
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
        if (this.f٦٨١٤ == 1 && this.f٦٨١٣) {
            m٦٣٧٨();
        } else {
            ((MinePresenter) getMvpPresenter()).m٦٠٥٧(str2, r10.getSmsCode(), str, str3, str4);
        }
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٠٦(CountryInfo countryInfo) {
        if (countryInfo != null) {
            Intrinsics.checkNotNullParameter(countryInfo, "<set-?>");
            this.f٦٨١٦ = countryInfo;
            DemoCache.saveSelectCountryInfo(countryInfo);
            m٦٣٧٧(countryInfo.getCountryCode());
        }
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٢٠(String str) {
        Intrinsics.checkNotNullParameter(str, "phone");
        UserInfo cacheLoginUserInfo = CoreManager.getCore(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo != null) {
            cacheLoginUserInfo.setPhone(str);
        }
        toast(getString(R.string.un_bind_phone_success));
        finish();
    }

    @Override // p٠٥٨.InterfaceC٢٧٠٣
    public final void mo٨٩٢٩(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "phone");
        Intrinsics.checkNotNullParameter(str2, "smsCode");
        Intrinsics.checkNotNullParameter(str3, "countryCode");
        if (this.f٦٨١٤ == 1 && this.f٦٨١٣) {
            m٦٣٧٨();
        } else {
            ((MinePresenter) getMvpPresenter()).m٦٠٧١(str, str2, str3);
        }
    }

    public final void m٦٣٧٧(String str) {
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = this.f٦٨١٢;
        if (activityBinderPhoneNumberBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityBinderPhoneNumberBinding.tvPhoneCountyCode.setText("+" + str);
    }

    public final void m٦٣٧٨() {
        dismissDialog();
        this.f٦٨١٣ = false;
        m٦٣٧١(false);
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = this.f٦٨١٢;
        if (activityBinderPhoneNumberBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityBinderPhoneNumberBinding.codeEdt.setText("");
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding2 = this.f٦٨١٢;
        if (activityBinderPhoneNumberBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = activityBinderPhoneNumberBinding2.phoneEdt;
        appCompatEditText.setText("");
        appCompatEditText.setFocusable(true);
        appCompatEditText.setFocusableInTouchMode(true);
        AbstractC٢٧٠٥ r0 = m٦٣٧٢().m٨٩٢٣();
        if (r0 != null) {
            CountDownTimerC٢٦٩١ r1 = r0.f١٠٤٧١;
            if (r1 != null) {
                r1.cancel();
                r1.onFinish();
            }
            r0.f١٠٤٧١ = null;
        }
    }

    @Override // com.dika.mobile.ui.me.wallet.activity.AbstractC١٦٩٧, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}