package com.dika.mobile.ui.login.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.dika.mobile.presenter.login.ILoginMvpView;
import com.dika.mobile.presenter.login.LoginPresenter;
import com.dika.mobile.ui.login.activity.LoginActivity;
import com.dika.mobile.ui.login.activity.PasswordLoginActivity;
import com.faceunity.wrapper.faceunity;
import com.google.android.gms.auth.api.signin.C١٨٢١;
import com.google.android.gms.auth.api.signin.C١٨٢٥;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.AbstractC١٨١٨;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC١٩٣٥;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.hi.dhl.binding.databind.ओथऱछ;
import com.juxiao.library_utils.log.LogUtil;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.ActivityLoginMainBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.base.ॺलऎऑ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.user.CheckUpdataBean;
import com.tongdaxing.xchat_core.user.VersionsCore;
import com.tongdaxing.xchat_core.user.VersionsCoreClient;
import com.tongdaxing.xchat_core.utils.ConfigUitls;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ओठउख;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import kotlin.text.StringsKt;
import p٠٦٤.C٢٧٣٠;
import p٠٦٤.C٢٧٤٣;
import p٠٦٤.InterfaceC٢٧٢٩;
import p٠٧١.C٢٧٧٩;
import p١٥٢.AbstractC٣١٩٠;
import p١٧٥.AbstractC٣٣٠١;
import p٢١١.C٣٥٠٨;
import p٢٦٢.DialogInterfaceOnDismissListenerC٣٧٧٨;
import p٣١٤.AbstractC٤٠٧٤;
import p٣١٤.AbstractC٤٠٧٦;
import p٣١٤.C٤٠٨٠;
import p٣١٤.C٤٠٨٣;
import p٣١٤.C٤٠٨٩;
import खऋउद.षग़य़ख;
import ॶऄॡढ.ईॽॺड;

@CreatePresenter(LoginPresenter.class)
@Metadata
public final class LoginActivity extends AbstractC٤٠٧٦ implements ILoginMvpView, InterfaceC٢٧٢٩ {

    public static final /* synthetic */ ऴइवम[] f٦٣٧٣;

    public static final C٣٥٠٨ f٦٣٧٤;

    public final ओथऱछ f٦٣٧٦ = new ओथऱछ(this, R.layout.au);

    public final String f٦٣٧٥ = "third_login";

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(LoginActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityLoginMainBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٦٣٧٣ = new ऴइवम[]{propertyReference1Impl};
        f٦٣٧٤ = new C٣٥٠٨();
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onActivityResult(int i, int i2, Intent intent) {
        C١٨٢٥ r6;
        GoogleSignInAccount googleSignInAccount;
        super.onActivityResult(i, i2, intent);
        षग़य़ख r5 = षग़य़ख.ङछॿश();
        r5.getClass();
        if (i == 123) {
            C٢٧٧٩ r4 = AbstractC١٨١٨.f٧٣٦٤;
            if (intent == null) {
                r6 = new C١٨٢٥(null, Status.RESULT_INTERNAL_ERROR);
            } else {
                Status status = (Status) intent.getParcelableExtra("googleSignInStatus");
                GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
                if (googleSignInAccount2 == null) {
                    if (status == null) {
                        status = Status.RESULT_INTERNAL_ERROR;
                    }
                    r6 = new C١٨٢٥(null, status);
                } else {
                    r6 = new C١٨٢٥(googleSignInAccount2, Status.RESULT_SUCCESS);
                }
            }
            Status status2 = r6.f٧٣٧٨;
            Task taskForException = (!status2.isSuccess() || (googleSignInAccount = r6.f٧٣٧٩) == null) ? Tasks.forException(AbstractC١٩٣٥.m٧٠٠١(status2)) : Tasks.forResult(googleSignInAccount);
            if (taskForException.isSuccessful()) {
                C٤٠٨٩ r7 = (C٤٠٨٩) r5.ळउॷठ;
                if (r7 != null) {
                    LoginActivity loginActivity = (LoginActivity) r7.f١٤١٧٧;
                    loginActivity.getDialogManager().षग़य़ख();
                    if (taskForException.getResult() == null) {
                        return;
                    }
                    GoogleSignInAccount googleSignInAccount3 = (GoogleSignInAccount) taskForException.getResult();
                    String idToken = googleSignInAccount3.getIdToken();
                    String id = googleSignInAccount3.getId();
                    loginActivity.getDialogManager().छऎएध(loginActivity.getString(R.string.logging_in), true, (DialogInterfaceOnDismissListenerC٣٧٧٨) null);
                    ((IAuthCore) CoreManager.getCore(IAuthCore.class)).thirdLogin(idToken, id, "1", 2);
                    return;
                }
                return;
            }
            C٤٠٨٩ r8 = (C٤٠٨٩) r5.ळउॷठ;
            if (r8 != null) {
                Exception exception = taskForException.getException();
                LoginActivity loginActivity2 = (LoginActivity) r8.f١٤١٧٧;
                LogUtil.i(loginActivity2.f٦٣٧٥, "google login error, error msg : " + (exception == null ? " e == null" : exception.getMessage()));
                LogUtil.w("LoginActivity", "exception_logging e.message=" + (exception != null ? exception.getMessage() : null));
                loginActivity2.getDialogManager().षग़य़ख();
                loginActivity2.toast("google  " + loginActivity2.getString(R.string.third_login_fail));
            }
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FirebaseStatisticManager.onFirebaseEvent("access_login_page");
        ActivityLoginMainBinding activityLoginMainBinding = m٥٩٨٨();
        final int i = 0;
        activityLoginMainBinding.ivLoginGoogle.setOnClickListener(new View.OnClickListener(this) { // from class: ॷॵॺॽ.ळउॷठ

            public final /* synthetic */ LoginActivity f١٤١٧٢;

            {
                this.f١٤١٧٢ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Intent intent;
                ॺलऎऑ r0 = this.f١٤١٧٢;
                switch (i) {
                    case 0:
                        C٣٥٠٨ r1 = LoginActivity.f٦٣٧٤;
                        Intrinsics.ञड़ख़ॡ(view);
                        if (!r0.isFinishing() && view.getId() == R.id.a_l) {
                            FirebaseStatisticManager.onFirebaseEvent("login_google_click");
                            षग़य़ख r7 = षग़य़ख.ङछॿश();
                            if (((C١٨٢١) r7.ॿशऔठ) == null) {
                                GoogleSignInOptions googleSignInOptions = षग़य़ख.छकवध;
                                AbstractC١٩٣٥.m٧٠٠٧(googleSignInOptions);
                                r7.ॿशऔठ = new C١٨٢١(r0, AbstractC٣٣٠١.f١٢٣٥٥, googleSignInOptions, new णॵझऒ.षग़य़ख(12));
                            }
                            C١٨٢١ r8 = (C١٨٢١) r7.ॿशऔठ;
                            Context applicationContext = r8.getApplicationContext();
                            int i2 = r8.m٦٨٨٢();
                            int i3 = i2 - 1;
                            if (i2 == 0) {
                                throw null;
                            }
                            if (i3 == 2) {
                                GoogleSignInOptions googleSignInOptions2 = (GoogleSignInOptions) r8.getApiOptions();
                                AbstractC١٨١٨.f٧٣٦٤.m٩٠٥٤("getFallbackSignInIntent()", new Object[0]);
                                intent = AbstractC١٨١٨.m٦٨٨٠(applicationContext, googleSignInOptions2);
                                intent.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
                            } else if (i3 != 3) {
                                GoogleSignInOptions googleSignInOptions3 = (GoogleSignInOptions) r8.getApiOptions();
                                AbstractC١٨١٨.f٧٣٦٤.m٩٠٥٤("getNoImplementationSignInIntent()", new Object[0]);
                                intent = AbstractC١٨١٨.m٦٨٨٠(applicationContext, googleSignInOptions3);
                                intent.setAction("com.google.android.gms.auth.NO_IMPL");
                            } else {
                                intent = AbstractC١٨١٨.m٦٨٨٠(applicationContext, (GoogleSignInOptions) r8.getApiOptions());
                            }
                            r0.startActivityForResult(intent, 123);
                            return;
                        }
                        return;
                    case 1:
                        C٣٥٠٨ r9 = LoginActivity.f٦٣٧٤;
                        FirebaseStatisticManager.onFirebaseEvent("login_phone_click");
                        Intrinsics.checkNotNullParameter(r0, "context");
                        r0.startActivity(new Intent(r0, PasswordLoginActivity.class));
                        return;
                    default:
                        C٣٥٠٨ r10 = LoginActivity.f٦٣٧٤;
                        FirebaseStatisticManager.onFirebaseEvent("login_contact_click");
                        r0.getClass();
                        C٢٧٣٠.f١٠٥٤٧.getClass();
                        r0.showDialogFragment(new C٢٧٣٠());
                        return;
                }
            }
        });
        final int i2 = 1;
        activityLoginMainBinding.ivLoginPhone.setOnClickListener(new View.OnClickListener(this) { // from class: ॷॵॺॽ.ळउॷठ

            public final /* synthetic */ LoginActivity f١٤١٧٢;

            {
                this.f١٤١٧٢ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Intent intent;
                ॺलऎऑ r0 = this.f١٤١٧٢;
                switch (i2) {
                    case 0:
                        C٣٥٠٨ r1 = LoginActivity.f٦٣٧٤;
                        Intrinsics.ञड़ख़ॡ(view);
                        if (!r0.isFinishing() && view.getId() == R.id.a_l) {
                            FirebaseStatisticManager.onFirebaseEvent("login_google_click");
                            षग़य़ख r7 = षग़य़ख.ङछॿश();
                            if (((C١٨٢١) r7.ॿशऔठ) == null) {
                                GoogleSignInOptions googleSignInOptions = षग़य़ख.छकवध;
                                AbstractC١٩٣٥.m٧٠٠٧(googleSignInOptions);
                                r7.ॿशऔठ = new C١٨٢١(r0, AbstractC٣٣٠١.f١٢٣٥٥, googleSignInOptions, new णॵझऒ.षग़य़ख(12));
                            }
                            C١٨٢١ r8 = (C١٨٢١) r7.ॿशऔठ;
                            Context applicationContext = r8.getApplicationContext();
                            int i3 = r8.m٦٨٨٢();
                            int i4 = i3 - 1;
                            if (i3 == 0) {
                                throw null;
                            }
                            if (i4 == 2) {
                                GoogleSignInOptions googleSignInOptions2 = (GoogleSignInOptions) r8.getApiOptions();
                                AbstractC١٨١٨.f٧٣٦٤.m٩٠٥٤("getFallbackSignInIntent()", new Object[0]);
                                intent = AbstractC١٨١٨.m٦٨٨٠(applicationContext, googleSignInOptions2);
                                intent.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
                            } else if (i4 != 3) {
                                GoogleSignInOptions googleSignInOptions3 = (GoogleSignInOptions) r8.getApiOptions();
                                AbstractC١٨١٨.f٧٣٦٤.m٩٠٥٤("getNoImplementationSignInIntent()", new Object[0]);
                                intent = AbstractC١٨١٨.m٦٨٨٠(applicationContext, googleSignInOptions3);
                                intent.setAction("com.google.android.gms.auth.NO_IMPL");
                            } else {
                                intent = AbstractC١٨١٨.m٦٨٨٠(applicationContext, (GoogleSignInOptions) r8.getApiOptions());
                            }
                            r0.startActivityForResult(intent, 123);
                            return;
                        }
                        return;
                    case 1:
                        C٣٥٠٨ r9 = LoginActivity.f٦٣٧٤;
                        FirebaseStatisticManager.onFirebaseEvent("login_phone_click");
                        Intrinsics.checkNotNullParameter(r0, "context");
                        r0.startActivity(new Intent(r0, PasswordLoginActivity.class));
                        return;
                    default:
                        C٣٥٠٨ r10 = LoginActivity.f٦٣٧٤;
                        FirebaseStatisticManager.onFirebaseEvent("login_contact_click");
                        r0.getClass();
                        C٢٧٣٠.f١٠٥٤٧.getClass();
                        r0.showDialogFragment(new C٢٧٣٠());
                        return;
                }
            }
        });
        final int i3 = 2;
        activityLoginMainBinding.tvContactUs.setOnClickListener(new View.OnClickListener(this) { // from class: ॷॵॺॽ.ळउॷठ

            public final /* synthetic */ LoginActivity f١٤١٧٢;

            {
                this.f١٤١٧٢ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                Intent intent;
                ॺलऎऑ r0 = this.f١٤١٧٢;
                switch (i3) {
                    case 0:
                        C٣٥٠٨ r1 = LoginActivity.f٦٣٧٤;
                        Intrinsics.ञड़ख़ॡ(view);
                        if (!r0.isFinishing() && view.getId() == R.id.a_l) {
                            FirebaseStatisticManager.onFirebaseEvent("login_google_click");
                            षग़य़ख r7 = षग़य़ख.ङछॿश();
                            if (((C١٨٢١) r7.ॿशऔठ) == null) {
                                GoogleSignInOptions googleSignInOptions = षग़य़ख.छकवध;
                                AbstractC١٩٣٥.m٧٠٠٧(googleSignInOptions);
                                r7.ॿशऔठ = new C١٨٢١(r0, AbstractC٣٣٠١.f١٢٣٥٥, googleSignInOptions, new णॵझऒ.षग़य़ख(12));
                            }
                            C١٨٢١ r8 = (C١٨٢١) r7.ॿशऔठ;
                            Context applicationContext = r8.getApplicationContext();
                            int i4 = r8.m٦٨٨٢();
                            int i5 = i4 - 1;
                            if (i4 == 0) {
                                throw null;
                            }
                            if (i5 == 2) {
                                GoogleSignInOptions googleSignInOptions2 = (GoogleSignInOptions) r8.getApiOptions();
                                AbstractC١٨١٨.f٧٣٦٤.m٩٠٥٤("getFallbackSignInIntent()", new Object[0]);
                                intent = AbstractC١٨١٨.m٦٨٨٠(applicationContext, googleSignInOptions2);
                                intent.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
                            } else if (i5 != 3) {
                                GoogleSignInOptions googleSignInOptions3 = (GoogleSignInOptions) r8.getApiOptions();
                                AbstractC١٨١٨.f٧٣٦٤.m٩٠٥٤("getNoImplementationSignInIntent()", new Object[0]);
                                intent = AbstractC١٨١٨.m٦٨٨٠(applicationContext, googleSignInOptions3);
                                intent.setAction("com.google.android.gms.auth.NO_IMPL");
                            } else {
                                intent = AbstractC١٨١٨.m٦٨٨٠(applicationContext, (GoogleSignInOptions) r8.getApiOptions());
                            }
                            r0.startActivityForResult(intent, 123);
                            return;
                        }
                        return;
                    case 1:
                        C٣٥٠٨ r9 = LoginActivity.f٦٣٧٤;
                        FirebaseStatisticManager.onFirebaseEvent("login_phone_click");
                        Intrinsics.checkNotNullParameter(r0, "context");
                        r0.startActivity(new Intent(r0, PasswordLoginActivity.class));
                        return;
                    default:
                        C٣٥٠٨ r10 = LoginActivity.f٦٣٧٤;
                        FirebaseStatisticManager.onFirebaseEvent("login_contact_click");
                        r0.getClass();
                        C٢٧٣٠.f١٠٥٤٧.getClass();
                        r0.showDialogFragment(new C٢٧٣٠());
                        return;
                }
            }
        });
        SVGAImageView.ईॽॺड(m٥٩٨٨().svgaLogo, "login/login_welcome.svga", new com.opensource.svgaplayer.ॺलऎऑ(0, 0, 1, 31, false), (Function1) null, (Function1) null, 12);
        String string = getString(R.string.teams_of_service);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R.string.privacy_policy);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(R.string.agreement_start_tips);
        String string4 = getString(R.string.agreement_and_tips);
        StringBuilder sb = new StringBuilder();
        sb.append(string3);
        sb.append(" ");
        sb.append(string);
        sb.append(" ");
        sb.append(string4);
        String str = AbstractC٣١٩٠.m٩٨٠٦(" ", sb, string2);
        SpannableString spannableString = new SpannableString(str);
        int i4 = StringsKt.पखऊय(str, string, 0, false, 6);
        int i5 = StringsKt.पखऊय(str, string2, 0, false, 6);
        C٤٠٨٠ r4 = new C٤٠٨٠(this);
        C٤٠٨٣ r6 = new C٤٠٨٣(this);
        spannableString.setSpan(new ForegroundColorSpan(getColor(R.color.white)), i4, string.length() + i4, 33);
        spannableString.setSpan(new ForegroundColorSpan(getColor(R.color.white)), i5, string2.length() + i5, 33);
        spannableString.setSpan(r4, i4, string.length() + i4, 33);
        spannableString.setSpan(r6, i5, string2.length() + i5, 33);
        m٥٩٨٨().tvAgreementStart.setMovementMethod(LinkMovementMethod.getInstance());
        m٥٩٨٨().tvAgreementStart.setText(spannableString);
        m٥٩٨٨().tvAgreementStart.setHighlightColor(getColor(R.color.transparent));
        षग़य़ख.ङछॿश().ळउॷठ = new C٤٠٨٩(this);
        ArrayList arrayList = ओठउख.ॺलऎऑ(Arrays.copyOf(AbstractC٤٠٧٤.f١٤١٥٣, 3));
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 31) {
            arrayList.add("android.permission.BLUETOOTH_SCAN");
            arrayList.add("android.permission.BLUETOOTH_ADVERTISE");
            arrayList.add("android.permission.BLUETOOTH_CONNECT");
        }
        if (i6 >= 33) {
            arrayList.add("android.permission.POST_NOTIFICATIONS");
        }
        if (i6 < 33) {
            arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        ईॽॺड r0 = new ईॽॺड(this, 6);
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        checkPermission(r0, R.string.ask_again, (String[]) Arrays.copyOf(strArr, strArr.length));
        CoreManager.getCore(VersionsCore.class).checkVersion();
        ConfigUitls.refreshTuringShield();
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        षग़य़ख.ङछॿश().ळउॷठ = null;
        super.onDestroy();
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        moveTaskToBack(true);
        return true;
    }

    @CoreEvent(coreClientClass = VersionsCoreClient.class)
    public final void onVersionUpdateDialog(CheckUpdataBean checkUpdataBean) throws IllegalStateException, IllegalArgumentException {
        C٢٧٤٣.f١٠٥٧٦.getClass();
        C٢٧٤٣ r3 = णॵझऒ.षग़य़ख.रझॵऋ(checkUpdataBean);
        if (r3 != null) {
            r3.f١٠٥٧٨.षग़य़ख(r3, C٢٧٤٣.f١٠٥٧٧[0], this);
            showDialogFragment(r3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void setStatusBar() {
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().clearFlags(faceunity.FUAITYPE_FACEPROCESSOR_DISNEYGAN);
        getWindow().setStatusBarColor(0);
        ViewGroup viewGroupFindViewById = findViewById(android.R.id.content);
        int childCount = viewGroupFindViewById.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ViewGroup childAt = viewGroupFindViewById.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                childAt.setFitsSystemWindows(true);
                childAt.setClipToPadding(true);
            }
        }
        औठशन.ओथऱछ.ॺलऎऑ(this);
    }

    @Override // p٣١٤.AbstractC٤٠٧٦
    public final int mo١١٢١٧() {
        return 2;
    }

    @Override // p٠٦٤.InterfaceC٢٧٢٩
    public final void mo٨٩٦٤(String str) {
        Intrinsics.checkNotNullParameter(str, "downloadUrl");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        startActivity(intent);
        finish();
    }

    public final ActivityLoginMainBinding m٥٩٨٨() {
        return this.f٦٣٧٦.ओथऱछ(this, f٦٣٧٣[0]);
    }

    @Override // p٣١٤.AbstractC٤٠٧٦, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}