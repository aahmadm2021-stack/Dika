package com.dika.mobile.ui.example.verify;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import com.dika.mobile.presenter.login.ILoginMvpView;
import com.dika.mobile.presenter.login.LoginPresenter;
import com.dika.mobile.ui.example.verify.VerificationLoginAuthDebugActivity;
import com.dika.mobile.ui.login.activity.SelectCountryActivity;
import com.dika.mobile.ui.me.wallet.activity.C١٦٩٩;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.databinding.ActivityVerifyLoginBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p٠٢٧.AbstractC٢٥٣٩;
import p٠٢٧.C٢٥٤٠;
import p٠٦٤.C٢٧٣٠;
import p١٥٢.AbstractC٣١٩٠;

@CreatePresenter(LoginPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Self / Owner View Signals: wallet
 * Domain Role Signals: VerificationLoginAuthDebugActivity, verificationLoginAuthDebugActivity
 */
public final class VerificationLoginAuthDebugActivity extends AbstractC٢٥٣٩ implements ILoginMvpView {

    public static final /* synthetic */ int f٦٢٦١ = 0;

    public CountryInfo f٦٢٦٣;

    public ActivityVerifyLoginBinding f٦٢٦٤;

    public String f٦٢٦٥ = "";

    public final C١٦٩٩ f٦٢٦٢ = new C١٦٩٩(2);

    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    public static final void m٥٨٤٠(VerificationLoginAuthDebugActivity verificationLoginAuthDebugActivity) {
        boolean z;
        ActivityVerifyLoginBinding activityVerifyLoginBinding = verificationLoginAuthDebugActivity.f٦٢٦٤;
        if (activityVerifyLoginBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        if (StringUtils.isNotEmpty(StringsKt.थणतख़(String.valueOf(activityVerifyLoginBinding.phoneEdt.m١٦٨getText())).toString())) {
            ActivityVerifyLoginBinding activityVerifyLoginBinding2 = verificationLoginAuthDebugActivity.f٦٢٦٤;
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
        ActivityVerifyLoginBinding activityVerifyLoginBinding3 = verificationLoginAuthDebugActivity.f٦٢٦٤;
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
            this.f٦٢٦٣ = parcelableExtra;
            DemoCache.saveSelectCountryInfo(parcelableExtra);
            m٥٨٤١(parcelableExtra.getCountryCode());
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٠٢٧.AbstractC٢٥٣٩, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        final int i = 0;
        final int i2 = 1;
        super.onCreate(bundle);
        ActivityVerifyLoginBinding activityVerifyLoginBindingInflate = ActivityVerifyLoginBinding.inflate(getLayoutInflater());
        this.f٦٢٦٤ = activityVerifyLoginBindingInflate;
        setContentView(activityVerifyLoginBindingInflate.getRoot());
        ActivityVerifyLoginBinding activityVerifyLoginBinding = this.f٦٢٦٤;
        if (activityVerifyLoginBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = activityVerifyLoginBinding.phoneEdt;
        appCompatEditText.setFilters(new InputFilter[]{this.f٦٢٦٢});
        appCompatEditText.addTextChangedListener(new C٢٥٤٠(this, i2));
        ActivityVerifyLoginBinding activityVerifyLoginBinding2 = this.f٦٢٦٤;
        if (activityVerifyLoginBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText2 = activityVerifyLoginBinding2.codeEdt;
        Intrinsics.checkNotNullExpressionValue(appCompatEditText2, "codeEdt");
        appCompatEditText2.addTextChangedListener(new C٢٥٤٠(this, i));
        ActivityVerifyLoginBinding activityVerifyLoginBinding3 = this.f٦٢٦٤;
        if (activityVerifyLoginBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityVerifyLoginBinding3.back.setOnClickListener(new View.OnClickListener(this) { // from class: उॴबट.षग़य़ख

            public final /* synthetic */ VerificationLoginAuthDebugActivity f١٠٠٤٥;

            {
                this.f١٠٠٤٥ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Context context = this.f١٠٠٤٥;
                switch (i) {
                    case 0:
                        int i3 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        context.finish();
                        return;
                    case 1:
                        int i4 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        context.getDialogManager().अधबह();
                        ActivityVerifyLoginBinding activityVerifyLoginBinding4 = context.f٦٢٦٤;
                        if (activityVerifyLoginBinding4 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str = AbstractC٣١٩٠.m٩٨٠٤(activityVerifyLoginBinding4.phoneEdt);
                        IAuthCore iAuthCore = (IAuthCore) CoreManager.getCore(IAuthCore.class);
                        String str2 = context.f٦٢٦٥;
                        CountryInfo countryInfo = context.f٦٢٦٣;
                        if (countryInfo != null) {
                            iAuthCore.phoneLoginByFirebaseDebugAuth(str, str2, countryInfo.getCountryCode());
                            return;
                        } else {
                            Intrinsics.थछबॼ("countryInfo");
                            throw null;
                        }
                    case 2:
                        int i5 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        String strValueOf = String.valueOf(((Math.random() * ((double) 9)) + ((double) 1)) * ((double) 100000));
                        context.f٦٢٦٥ = strValueOf;
                        ActivityVerifyLoginBinding activityVerifyLoginBinding5 = context.f٦٢٦٤;
                        if (activityVerifyLoginBinding5 != null) {
                            activityVerifyLoginBinding5.codeEdt.setText(strValueOf);
                            return;
                        } else {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                    case 3:
                        int i6 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    default:
                        int i7 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        context.getClass();
                        C٢٧٣٠.f١٠٥٤٧.getClass();
                        context.showDialogFragment(new C٢٧٣٠());
                        return;
                }
            }
        });
        ActivityVerifyLoginBinding activityVerifyLoginBinding4 = this.f٦٢٦٤;
        if (activityVerifyLoginBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityVerifyLoginBinding4.nextBtn.setOnClickListener(new View.OnClickListener(this) { // from class: उॴबट.षग़य़ख

            public final /* synthetic */ VerificationLoginAuthDebugActivity f١٠٠٤٥;

            {
                this.f١٠٠٤٥ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Context context = this.f١٠٠٤٥;
                switch (i2) {
                    case 0:
                        int i3 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        context.finish();
                        return;
                    case 1:
                        int i4 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        context.getDialogManager().अधबह();
                        ActivityVerifyLoginBinding activityVerifyLoginBinding5 = context.f٦٢٦٤;
                        if (activityVerifyLoginBinding5 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str = AbstractC٣١٩٠.m٩٨٠٤(activityVerifyLoginBinding5.phoneEdt);
                        IAuthCore iAuthCore = (IAuthCore) CoreManager.getCore(IAuthCore.class);
                        String str2 = context.f٦٢٦٥;
                        CountryInfo countryInfo = context.f٦٢٦٣;
                        if (countryInfo != null) {
                            iAuthCore.phoneLoginByFirebaseDebugAuth(str, str2, countryInfo.getCountryCode());
                            return;
                        } else {
                            Intrinsics.थछबॼ("countryInfo");
                            throw null;
                        }
                    case 2:
                        int i5 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        String strValueOf = String.valueOf(((Math.random() * ((double) 9)) + ((double) 1)) * ((double) 100000));
                        context.f٦٢٦٥ = strValueOf;
                        ActivityVerifyLoginBinding activityVerifyLoginBinding6 = context.f٦٢٦٤;
                        if (activityVerifyLoginBinding6 != null) {
                            activityVerifyLoginBinding6.codeEdt.setText(strValueOf);
                            return;
                        } else {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                    case 3:
                        int i6 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    default:
                        int i7 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        context.getClass();
                        C٢٧٣٠.f١٠٥٤٧.getClass();
                        context.showDialogFragment(new C٢٧٣٠());
                        return;
                }
            }
        });
        ActivityVerifyLoginBinding activityVerifyLoginBinding5 = this.f٦٢٦٤;
        if (activityVerifyLoginBinding5 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i3 = 2;
        activityVerifyLoginBinding5.codeGetTv.setOnClickListener(new View.OnClickListener(this) { // from class: उॴबट.षग़य़ख

            public final /* synthetic */ VerificationLoginAuthDebugActivity f١٠٠٤٥;

            {
                this.f١٠٠٤٥ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Context context = this.f١٠٠٤٥;
                switch (i3) {
                    case 0:
                        int i4 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        context.finish();
                        return;
                    case 1:
                        int i5 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        context.getDialogManager().अधबह();
                        ActivityVerifyLoginBinding activityVerifyLoginBinding6 = context.f٦٢٦٤;
                        if (activityVerifyLoginBinding6 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str = AbstractC٣١٩٠.m٩٨٠٤(activityVerifyLoginBinding6.phoneEdt);
                        IAuthCore iAuthCore = (IAuthCore) CoreManager.getCore(IAuthCore.class);
                        String str2 = context.f٦٢٦٥;
                        CountryInfo countryInfo = context.f٦٢٦٣;
                        if (countryInfo != null) {
                            iAuthCore.phoneLoginByFirebaseDebugAuth(str, str2, countryInfo.getCountryCode());
                            return;
                        } else {
                            Intrinsics.थछबॼ("countryInfo");
                            throw null;
                        }
                    case 2:
                        int i6 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        String strValueOf = String.valueOf(((Math.random() * ((double) 9)) + ((double) 1)) * ((double) 100000));
                        context.f٦٢٦٥ = strValueOf;
                        ActivityVerifyLoginBinding activityVerifyLoginBinding7 = context.f٦٢٦٤;
                        if (activityVerifyLoginBinding7 != null) {
                            activityVerifyLoginBinding7.codeEdt.setText(strValueOf);
                            return;
                        } else {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                    case 3:
                        int i7 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    default:
                        int i8 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        context.getClass();
                        C٢٧٣٠.f١٠٥٤٧.getClass();
                        context.showDialogFragment(new C٢٧٣٠());
                        return;
                }
            }
        });
        ActivityVerifyLoginBinding activityVerifyLoginBinding6 = this.f٦٢٦٤;
        if (activityVerifyLoginBinding6 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i4 = 3;
        activityVerifyLoginBinding6.tvPhoneCountyCode.setOnClickListener(new View.OnClickListener(this) { // from class: उॴबट.षग़य़ख

            public final /* synthetic */ VerificationLoginAuthDebugActivity f١٠٠٤٥;

            {
                this.f١٠٠٤٥ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Context context = this.f١٠٠٤٥;
                switch (i4) {
                    case 0:
                        int i5 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        context.finish();
                        return;
                    case 1:
                        int i6 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        context.getDialogManager().अधबह();
                        ActivityVerifyLoginBinding activityVerifyLoginBinding7 = context.f٦٢٦٤;
                        if (activityVerifyLoginBinding7 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str = AbstractC٣١٩٠.m٩٨٠٤(activityVerifyLoginBinding7.phoneEdt);
                        IAuthCore iAuthCore = (IAuthCore) CoreManager.getCore(IAuthCore.class);
                        String str2 = context.f٦٢٦٥;
                        CountryInfo countryInfo = context.f٦٢٦٣;
                        if (countryInfo != null) {
                            iAuthCore.phoneLoginByFirebaseDebugAuth(str, str2, countryInfo.getCountryCode());
                            return;
                        } else {
                            Intrinsics.थछबॼ("countryInfo");
                            throw null;
                        }
                    case 2:
                        int i7 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        String strValueOf = String.valueOf(((Math.random() * ((double) 9)) + ((double) 1)) * ((double) 100000));
                        context.f٦٢٦٥ = strValueOf;
                        ActivityVerifyLoginBinding activityVerifyLoginBinding8 = context.f٦٢٦٤;
                        if (activityVerifyLoginBinding8 != null) {
                            activityVerifyLoginBinding8.codeEdt.setText(strValueOf);
                            return;
                        } else {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                    case 3:
                        int i8 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    default:
                        int i9 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        context.getClass();
                        C٢٧٣٠.f١٠٥٤٧.getClass();
                        context.showDialogFragment(new C٢٧٣٠());
                        return;
                }
            }
        });
        ActivityVerifyLoginBinding activityVerifyLoginBinding7 = this.f٦٢٦٤;
        if (activityVerifyLoginBinding7 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i5 = 4;
        activityVerifyLoginBinding7.contactUsTv.setOnClickListener(new View.OnClickListener(this) { // from class: उॴबट.षग़य़ख

            public final /* synthetic */ VerificationLoginAuthDebugActivity f١٠٠٤٥;

            {
                this.f١٠٠٤٥ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Context context = this.f١٠٠٤٥;
                switch (i5) {
                    case 0:
                        int i6 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        context.finish();
                        return;
                    case 1:
                        int i7 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        context.getDialogManager().अधबह();
                        ActivityVerifyLoginBinding activityVerifyLoginBinding8 = context.f٦٢٦٤;
                        if (activityVerifyLoginBinding8 == null) {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                        String str = AbstractC٣١٩٠.m٩٨٠٤(activityVerifyLoginBinding8.phoneEdt);
                        IAuthCore iAuthCore = (IAuthCore) CoreManager.getCore(IAuthCore.class);
                        String str2 = context.f٦٢٦٥;
                        CountryInfo countryInfo = context.f٦٢٦٣;
                        if (countryInfo != null) {
                            iAuthCore.phoneLoginByFirebaseDebugAuth(str, str2, countryInfo.getCountryCode());
                            return;
                        } else {
                            Intrinsics.थछबॼ("countryInfo");
                            throw null;
                        }
                    case 2:
                        int i8 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        String strValueOf = String.valueOf(((Math.random() * ((double) 9)) + ((double) 1)) * ((double) 100000));
                        context.f٦٢٦٥ = strValueOf;
                        ActivityVerifyLoginBinding activityVerifyLoginBinding9 = context.f٦٢٦٤;
                        if (activityVerifyLoginBinding9 != null) {
                            activityVerifyLoginBinding9.codeEdt.setText(strValueOf);
                            return;
                        } else {
                            Intrinsics.थछबॼ("_binding");
                            throw null;
                        }
                    case 3:
                        int i9 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        Intrinsics.checkNotNullParameter(context, "fragmentActivity");
                        context.startActivityForResult(new Intent(context, SelectCountryActivity.class), 10001);
                        return;
                    default:
                        int i10 = VerificationLoginAuthDebugActivity.f٦٢٦١;
                        context.getClass();
                        C٢٧٣٠.f١٠٥٤٧.getClass();
                        context.showDialogFragment(new C٢٧٣٠());
                        return;
                }
            }
        });
    }

    @Override // p٣١٤.AbstractC٤٠٧٦, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onResume() {
        super.onResume();
        CountryInfo countryInfo = this.f٦٢٦٣;
        if (countryInfo == null) {
            Intrinsics.थछबॼ("countryInfo");
            throw null;
        }
        m٥٨٤١(countryInfo.getCountryCode());
        showKeyboard(false);
    }

    public final void m٥٨٤١(String str) {
        ActivityVerifyLoginBinding activityVerifyLoginBinding = this.f٦٢٦٤;
        if (activityVerifyLoginBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityVerifyLoginBinding.tvPhoneCountyCode.setText("+" + str);
    }

    @Override // p٣١٤.AbstractC٤٠٧٦
    public final int mo١١٢١٧() {
        return 4;
    }

    @Override // p٠٢٧.AbstractC٢٥٣٩, p٣١٤.AbstractC٤٠٧٦, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}