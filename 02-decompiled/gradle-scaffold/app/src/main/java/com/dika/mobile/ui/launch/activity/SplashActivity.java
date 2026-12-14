package com.dika.mobile.ui.launch.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.lifecycle.AbstractC٠٧٢٣;
import androidx.lifecycle.C٠٧٣١;
import androidx.room.RunnableC٠٩١٢;
import com.dika.mobile.presenter.init.IInitView;
import com.dika.mobile.presenter.init.InitPresenter;
import com.dika.mobile.room.avroom.dialog.game.CountDownTimerC١٤٦٩;
import com.dika.mobile.room.dialog.C١٥٩٥;
import com.dika.mobile.ui.MainActivity;
import com.dika.mobile.ui.login.activity.CompleteInfoActivity;
import com.dika.mobile.ui.login.activity.LoginActivity;
import com.google.android.gms.common.C٢٠٠٧;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.erban.databinding.ActivityMainSplashBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.appsflyer.AppsFlyerEvent;
import com.tongdaxing.xchat_core.auth.IAuthClient;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.turingfd.sdk.pri_mini.ऐसधर;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.ॺटॸऎ;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.आऔङफ;
import kotlinx.coroutines.पखऊय;
import p١٥٢.AbstractC٣١٩٠;
import p٣١٤.AbstractC٤٠٧٦;
import p٣١٤.C٤٠٨٩;
import p٣٣٤.C٤٢١٤;
import यअईओ.इॡॵग;

@CreatePresenter(InitPresenter.class)
@Metadata
public final class SplashActivity extends AbstractC٤٠٧٦ implements IInitView, View.OnClickListener {

    public static final /* synthetic */ int f٦٣٤٩ = 0;

    public boolean f٦٣٥٠;

    public boolean f٦٣٥١;

    public boolean f٦٣٥٢;

    public CountDownTimerC١٤٦٩ f٦٣٥٣;

    public boolean f٦٣٥٤;

    public ActivityMainSplashBinding f٦٣٥٥;

    public Intent f٦٣٥٦;

    public final Object f٦٣٥٧ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C١٥٩٥(7));

    public int f٦٣٥٨;

    public int f٦٣٥٩;

    public long f٦٣٦٠;

    public static final void m٥٩٦٨(SplashActivity splashActivity, boolean z) {
        if (z) {
            splashActivity.m٥٩٧١("5s");
        } else {
            ActivityMainSplashBinding activityMainSplashBinding = splashActivity.f٦٣٥٥;
            if (activityMainSplashBinding == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityMainSplashBinding.tvSkip.setText("");
        }
        splashActivity.f٦٣٥٨ = z ? 5000 : C٢٠٠٧.DRIVE_EXTERNAL_STORAGE_REQUIRED;
        if (z) {
            CountDownTimerC١٤٦٩ r2 = new CountDownTimerC١٤٦٩(splashActivity, 2);
            splashActivity.f٦٣٥٣ = r2;
            r2.start();
        } else {
            CountDownTimerC١٤٦٩ r3 = splashActivity.f٦٣٥٣;
            if (r3 != null) {
                r3.cancel();
            }
            splashActivity.f٦٣٥٣ = null;
        }
        splashActivity.f٦٣٦٠ = System.currentTimeMillis();
        ActivityMainSplashBinding activityMainSplashBinding2 = splashActivity.f٦٣٥٥;
        if (activityMainSplashBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ओठउख(activityMainSplashBinding2.tvSkip, z);
        if (splashActivity.f٦٣٥٢) {
            splashActivity.m٥٩٧٣(splashActivity.m٥٩٧٢(), splashActivity.f٦٣٥٤ ? 0L : (splashActivity.f٦٣٦٠ + ((long) splashActivity.f٦٣٥٨)) - System.currentTimeMillis());
        } else if (splashActivity.f٦٣٥١) {
            splashActivity.m٥٩٧٤();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        final int i = 2;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            Intrinsics.checkNotNullParameter(this, "<this>");
            (i2 >= 31 ? new C٤٢١٤(this) : new C٤٠٨٩(this)).mo١١٣٨٧();
        }
        super.onCreate(bundle);
        if (!isTaskRoot()) {
            Intent intent = getIntent();
            String action = intent.getAction();
            if (intent.hasCategory("android.intent.category.LAUNCHER") && "android.intent.action.MAIN".equals(action)) {
                finish();
                return;
            }
        }
        ((InitPresenter) getMvpPresenter()).updateSplashImageIndex();
        FirebaseStatisticManager.onFirebaseEvent("start_app");
        नखऴॴ.ऌझअच(this, AppsFlyerEvent.open_app);
        if (bundle != null) {
            setIntent(new Intent());
        }
        com.juxiao.androidx.international.utils.ओथऱछ.ओथऱछ(this);
        ActivityMainSplashBinding activityMainSplashBindingInflate = ActivityMainSplashBinding.inflate(getLayoutInflater());
        this.f٦٣٥٥ = activityMainSplashBindingInflate;
        setContentView(activityMainSplashBindingInflate.getRoot());
        ActivityMainSplashBinding activityMainSplashBinding = this.f٦٣٥٥;
        if (activityMainSplashBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i3 = 0;
        activityMainSplashBinding.ivActivity.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.launch.activity.षग़य़ख

            public final /* synthetic */ SplashActivity f٦٣٦٤;

            {
                this.f٦٣٦٤ = this;
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [androidx.lifecycle.मऔॵॸ, com.dika.mobile.ui.launch.activity.SplashActivity] */
            public final void onClick(View view) {
                ?? r1 = this.f٦٣٦٤;
                switch (i3) {
                    case 0:
                        int i4 = SplashActivity.f٦٣٤٩;
                        C٠٧٣١ r2 = AbstractC٠٧٢٣.m٢٢١٤(r1);
                        इॡॵग r3 = आऔङफ.ओथऱछ;
                        पखऊय.ॿऋओह(r2, यअईओ.ॺलऎऑ.ॿशऔठ, (CoroutineStart) null, new SplashActivity$doSkipActivityDetailInfo$1(r1, null), 2);
                        break;
                    case 1:
                        int i5 = SplashActivity.f٦٣٤٩;
                        C٠٧٣١ r4 = AbstractC٠٧٢٣.m٢٢١٤(r1);
                        इॡॵग r5 = आऔङफ.ओथऱछ;
                        पखऊय.ॿऋओह(r4, यअईओ.ॺलऎऑ.ॿशऔठ, (CoroutineStart) null, new SplashActivity$doSkipActivityDetailInfo$1(r1, null), 2);
                        break;
                    default:
                        int i6 = SplashActivity.f٦٣٤٩;
                        r1.m٥٩٦٩();
                        break;
                }
            }
        });
        ActivityMainSplashBinding activityMainSplashBinding2 = this.f٦٣٥٥;
        if (activityMainSplashBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i4 = 1;
        activityMainSplashBinding2.svgaActivity.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.launch.activity.षग़य़ख

            public final /* synthetic */ SplashActivity f٦٣٦٤;

            {
                this.f٦٣٦٤ = this;
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [androidx.lifecycle.मऔॵॸ, com.dika.mobile.ui.launch.activity.SplashActivity] */
            public final void onClick(View view) {
                ?? r1 = this.f٦٣٦٤;
                switch (i4) {
                    case 0:
                        int i5 = SplashActivity.f٦٣٤٩;
                        C٠٧٣١ r2 = AbstractC٠٧٢٣.m٢٢١٤(r1);
                        इॡॵग r3 = आऔङफ.ओथऱछ;
                        पखऊय.ॿऋओह(r2, यअईओ.ॺलऎऑ.ॿशऔठ, (CoroutineStart) null, new SplashActivity$doSkipActivityDetailInfo$1(r1, null), 2);
                        break;
                    case 1:
                        int i6 = SplashActivity.f٦٣٤٩;
                        C٠٧٣١ r4 = AbstractC٠٧٢٣.m٢٢١٤(r1);
                        इॡॵग r5 = आऔङफ.ओथऱछ;
                        पखऊय.ॿऋओह(r4, यअईओ.ॺलऎऑ.ॿशऔठ, (CoroutineStart) null, new SplashActivity$doSkipActivityDetailInfo$1(r1, null), 2);
                        break;
                    default:
                        int i7 = SplashActivity.f٦٣٤٩;
                        r1.m٥٩٦٩();
                        break;
                }
            }
        });
        ActivityMainSplashBinding activityMainSplashBinding3 = this.f٦٣٥٥;
        if (activityMainSplashBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityMainSplashBinding3.tvSkip.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.launch.activity.षग़य़ख

            public final /* synthetic */ SplashActivity f٦٣٦٤;

            {
                this.f٦٣٦٤ = this;
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [androidx.lifecycle.मऔॵॸ, com.dika.mobile.ui.launch.activity.SplashActivity] */
            public final void onClick(View view) {
                ?? r1 = this.f٦٣٦٤;
                switch (i) {
                    case 0:
                        int i5 = SplashActivity.f٦٣٤٩;
                        C٠٧٣١ r2 = AbstractC٠٧٢٣.m٢٢١٤(r1);
                        इॡॵग r3 = आऔङफ.ओथऱछ;
                        पखऊय.ॿऋओह(r2, यअईओ.ॺलऎऑ.ॿशऔठ, (CoroutineStart) null, new SplashActivity$doSkipActivityDetailInfo$1(r1, null), 2);
                        break;
                    case 1:
                        int i6 = SplashActivity.f٦٣٤٩;
                        C٠٧٣١ r4 = AbstractC٠٧٢٣.m٢٢١٤(r1);
                        इॡॵग r5 = आऔङफ.ओथऱछ;
                        पखऊय.ॿऋओह(r4, यअईओ.ॺलऎऑ.ॿशऔठ, (CoroutineStart) null, new SplashActivity$doSkipActivityDetailInfo$1(r1, null), 2);
                        break;
                    default:
                        int i7 = SplashActivity.f٦٣٤٩;
                        r1.m٥٩٦٩();
                        break;
                }
            }
        });
        C٠٧٣١ r6 = AbstractC٠٧٢٣.m٢٢١٤(this);
        इॡॵग r2 = आऔङफ.ओथऱछ;
        पखऊय.ॿऋओह(r6, यअईओ.ॺलऎऑ.ॿशऔठ, (CoroutineStart) null, new SplashActivity$initSplashDrawable$1(this, null), 2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        ((Handler) this.f٦٣٥٧.getValue()).removeCallbacksAndMessages((Object) null);
        CountDownTimerC١٤٦٩ r0 = this.f٦٣٥٣;
        if (r0 != null) {
            r0.cancel();
        }
        this.f٦٣٥٣ = null;
        super.onDestroy();
    }

    @Override // p٣١٤.AbstractC٤٠٧٦, com.dika.mobile.presenter.login.IBaseCertMvpView
    public final void onInitCheckUserInfoSuccess(boolean z) {
        dismissDialog();
        this.f٦٣٥٢ = true;
        this.f٦٣٥٠ = z;
        long j = this.f٦٣٦٠;
        if (j <= 0) {
            return;
        }
        m٥٩٧٣(m٥٩٧٢(), this.f٦٣٥٤ ? 0L : (j + ((long) this.f٦٣٥٨)) - System.currentTimeMillis());
    }

    @CoreEvent(coreClientClass = IAuthClient.class)
    public final void onNeedLogin() {
        this.f٦٣٥١ = true;
        if (this.f٦٣٦٠ <= 0) {
            return;
        }
        m٥٩٧٤();
    }

    @Override // p٣١٤.AbstractC٤٠٧٦, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onResume() {
        super.onResume();
        m٥٩٧٥();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final void m٥٩٦٩() {
        boolean z = this.f٦٣٥٢;
        ?? r1 = this.f٦٣٥٧;
        if (z) {
            ((Handler) r1.getValue()).removeCallbacksAndMessages((Object) null);
            CountDownTimerC١٤٦٩ r0 = this.f٦٣٥٣;
            if (r0 != null) {
                r0.cancel();
            }
            this.f٦٣٥٣ = null;
            this.f٦٣٥٤ = true;
            startActivity(m٥٩٧٢());
            finish();
            return;
        }
        if (this.f٦٣٥١) {
            ((Handler) r1.getValue()).removeCallbacksAndMessages((Object) null);
            CountDownTimerC١٤٦٩ r2 = this.f٦٣٥٣;
            if (r2 != null) {
                r2.cancel();
            }
            this.f٦٣٥٣ = null;
            this.f٦٣٥٤ = true;
            m٥٩٧٤();
        }
    }

    @Override // p٣١٤.AbstractC٤٠٧٦
    public final int mo١١٢١٧() {
        return 1;
    }

    public final void m٥٩٧١(String str) {
        Intrinsics.checkNotNullParameter(str, "timeStr");
        Locale locale = Locale.US;
        String string = getString(R.string.splash_skip_content);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str2 = AbstractC٣١٩٠.m٩٧٩٩(new Object[]{str}, 1, locale, string, "format(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(getColor(R.color.jx));
        int i = StringsKt.पखऊय(str2, str, 0, false, 6);
        int length = str.length() + i;
        if (i < 0 || length > str2.length() || i >= length) {
            ActivityMainSplashBinding activityMainSplashBinding = this.f٦٣٥٥;
            if (activityMainSplashBinding != null) {
                activityMainSplashBinding.tvSkip.setText(spannableStringBuilder);
                return;
            } else {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
        }
        spannableStringBuilder.setSpan(foregroundColorSpan, i, length, 33);
        ActivityMainSplashBinding activityMainSplashBinding2 = this.f٦٣٥٥;
        if (activityMainSplashBinding2 != null) {
            activityMainSplashBinding2.tvSkip.setText(spannableStringBuilder);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    public final Intent m٥٩٧٢() {
        if (this.f٦٣٥٠) {
            return new Intent(this, CompleteInfoActivity.class);
        }
        Intent intent = this.f٦٣٥٦;
        return intent != null ? intent : new Intent(this, MainActivity.class);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final void m٥٩٧٣(Intent intent, long j) {
        Handler handler = (Handler) this.f٦٣٥٧.getValue();
        RunnableC٠٩١٢ r1 = new RunnableC٠٩١٢(10, this, intent);
        if (j <= 0) {
            j = 0;
        }
        handler.postDelayed(r1, j);
    }

    public final void m٥٩٧٤() {
        m٥٩٧٣(new Intent(this, LoginActivity.class), this.f٦٣٥٤ ? 0L : (this.f٦٣٦٠ + ((long) this.f٦٣٥٨)) - System.currentTimeMillis());
    }

    public final void m٥٩٧٥() {
        if (this.f٦٣٥٩ == 0) {
            this.f٦٣٥٩ = 1;
            ((InitPresenter) getMvpPresenter()).init();
            Intent intent = getIntent();
            Uri data = intent != null ? intent.getData() : null;
            if (data == null) {
                LogUtil.d("SchemeDelegate", "data == null");
                ऐसधर.ञड़ख़ॡ = 0L;
                ऐसधर.ॺलऎऑ = 0;
            } else {
                LogUtil.d("SchemeDelegate", "data != null");
                for (String str : data.getQueryParameterNames()) {
                    LogUtil.d("SchemeDelegate", "queryParameter --> key : " + str + " ; value : " + data.getQueryParameter(str));
                }
                String path = data.getPath();
                String queryParameter = (path == null || !StringsKt.इरउच(path, "share.html", false)) ? data.getQueryParameter("roomUid") : data.getQueryParameter("uid");
                if (queryParameter == null) {
                    queryParameter = "0";
                }
                CharSequence queryParameter2 = data.getQueryParameter("roomType");
                CharSequence charSequence = queryParameter2 != null ? queryParameter2 : "0";
                if (TextUtils.isDigitsOnly(queryParameter)) {
                    ऐसधर.ञड़ख़ॡ = Long.parseLong(queryParameter);
                } else {
                    ऐसधर.ञड़ख़ॡ = 0L;
                }
                if (TextUtils.isDigitsOnly(charSequence)) {
                    ऐसधर.ॺलऎऑ = Integer.parseInt(charSequence);
                } else {
                    ऐसधर.ॺलऎऑ = 0;
                }
            }
            ((IAuthCore) CoreManager.getCore(IAuthCore.class)).autoLogin();
            this.f٦٣٥٩ = 2;
        }
    }

    @Override // p٣١٤.AbstractC٤٠٧٦, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}