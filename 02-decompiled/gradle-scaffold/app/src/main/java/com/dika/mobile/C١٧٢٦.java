package com.dika.mobile;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.core.view.AbstractC٠٣٠٣;
import androidx.core.view.AbstractC٠٣١٨;
import androidx.core.view.AbstractC٠٣٦٠;
import androidx.core.view.C٠٣٦٥;
import androidx.core.view.InterfaceC٠٣١٢;
import androidx.fragment.app.RunnableC٠٦٦٢;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.dika.mobile.ui.launch.activity.SplashActivity;
import com.tencent.bugly.proguard.aa;
import com.tencent.bugly.proguard.ak;
import com.tencent.bugly.proguard.al;
import com.tencent.bugly.proguard.s;
import com.tongdaxing.xchat_core.constant.Dimens;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import p٠١٨.AbstractC٢٤٤٠;

public final class C١٧٢٦ implements Application.ActivityLifecycleCallbacks {

    public final /* synthetic */ int f٧١٩٣;

    public final void onActivityCreated(final Activity activity, Bundle bundle) {
        View decorView;
        switch (this.f٧١٩٣) {
            case 0:
                Intrinsics.checkNotNullParameter(activity, "activity");
                if ((activity instanceof SplashActivity) || Build.VERSION.SDK_INT < 35) {
                    Dimens dimens = Dimens.INSTANCE;
                    dimens.setDecorViewPaddingBottom(0);
                    dimens.setNewInsetsBottom(0);
                    break;
                } else {
                    Window window = activity.getWindow();
                    if (window != null && (decorView = window.getDecorView()) != null) {
                        final int paddingLeft = decorView.getPaddingLeft();
                        final int paddingTop = decorView.getPaddingTop();
                        final int paddingRight = decorView.getPaddingRight();
                        final int paddingBottom = decorView.getPaddingBottom();
                        final int i = AbstractC٢٤٤٠.m٨٣٣٩(AbstractC١٢٩٥.m٣٥١٦(), 20.0f);
                        final int i2 = AbstractC٢٤٤٠.m٨٣٣٩(AbstractC١٢٩٥.m٣٥١٦(), 5.0f);
                        InterfaceC٠٣١٢ r0 = new InterfaceC٠٣١٢() { // from class: com.dika.mobile.ङछॿश
                            @Override // androidx.core.view.InterfaceC٠٣١٢
                            public final C٠٣٦٥ mo٩١٧٢(View view, C٠٣٦٥ r6) {
                                Intrinsics.checkNotNullParameter(view, "view");
                                Intrinsics.checkNotNullParameter(r6, "insets");
                                int i3 = activity.isInPictureInPictureMode() ? 0 : r6.f١٠٧٧.mo١١٠٢(2).f١٣٧٠٠;
                                Integer numValueOf = Integer.valueOf(i3);
                                if (i3 <= i) {
                                    numValueOf = null;
                                }
                                int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                                Dimens dimens2 = Dimens.INSTANCE;
                                dimens2.setNewInsetsBottom(i3);
                                dimens2.setDecorViewPaddingBottom(iIntValue > 0 ? iIntValue + i2 : 0);
                                view.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom + iIntValue);
                                return r6;
                            }
                        };
                        WeakHashMap weakHashMap = AbstractC٠٣٠٣.f٩٩٦;
                        AbstractC٠٣٦٠.m١٠٦٤(decorView, r0);
                        AbstractC٠٣١٨.m٨٧٠(decorView);
                        break;
                    }
                }
                break;
            case 1:
                String name = activity.getClass().getName();
                if (s.b() == null || s.b().getName().equals(name)) {
                    al.c(">>> %s onCreated <<<", new Object[]{name});
                    aa aaVarB = aa.b();
                    if (aaVarB != null) {
                        aaVarB.L.add(s.a(name, "onCreated"));
                    }
                }
                break;
            default:
                थॺञऋ.षग़य़ख.ओथऱछ("%s.onCreate", new Object[]{activity});
                Iterator it = ॸॷॡॾ.ओथऱछ.ओथऱछ.iterator();
                while (it.hasNext()) {
                    ((षफ़ऄअ.ॺलऎऑ) it.next()).getClass();
                }
                break;
        }
    }

    public final void onActivityDestroyed(Activity activity) {
        switch (this.f٧١٩٣) {
            case 0:
                Intrinsics.checkNotNullParameter(activity, "activity");
                break;
            case 1:
                String name = activity.getClass().getName();
                if (s.b() == null || s.b().getName().equals(name)) {
                    al.c(">>> %s onDestroyed <<<", new Object[]{name});
                    aa aaVarB = aa.b();
                    if (aaVarB != null) {
                        aaVarB.L.add(s.a(name, "onDestroyed"));
                    }
                }
                break;
            default:
                थॺञऋ.षग़य़ख.ओथऱछ("%s.onDestroy", new Object[]{activity});
                Iterator it = ॸॷॡॾ.ओथऱछ.ओथऱछ.iterator();
                while (it.hasNext()) {
                    ((षफ़ऄअ.ॺलऎऑ) it.next()).getClass();
                }
                break;
        }
    }

    public final void onActivityPaused(Activity activity) {
        switch (this.f٧١٩٣) {
            case 0:
                Intrinsics.checkNotNullParameter(activity, "activity");
                break;
            case 1:
                String name = activity.getClass().getName();
                if (s.b() == null || s.b().getName().equals(name)) {
                    al.c(">>> %s onPaused <<<", new Object[]{name});
                    aa aaVarB = aa.b();
                    if (aaVarB != null) {
                        aaVarB.L.add(s.a(name, "onPaused"));
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        aaVarB.A = jCurrentTimeMillis;
                        aaVarB.B = jCurrentTimeMillis - aaVarB.z;
                        s.c(jCurrentTimeMillis);
                        if (aaVarB.B < 0) {
                            aaVarB.B = 0L;
                        }
                        aaVarB.y = "background";
                        break;
                    }
                }
                break;
            default:
                थॺञऋ.षग़य़ख.ओथऱछ("%s.onPause", new Object[]{activity});
                Iterator it = ॸॷॡॾ.ओथऱछ.ओथऱछ.iterator();
                while (it.hasNext()) {
                    ((षफ़ऄअ.ॺलऎऑ) it.next()).getClass();
                }
                break;
        }
    }

    public final void onActivityResumed(Activity activity) {
        switch (this.f٧١٩٣) {
            case 0:
                Intrinsics.checkNotNullParameter(activity, "activity");
                break;
            case 1:
                String name = activity.getClass().getName();
                if (s.b() == null || s.b().getName().equals(name)) {
                    al.c(">>> %s onResumed <<<", new Object[]{name});
                    aa aaVarB = aa.b();
                    if (aaVarB != null) {
                        aaVarB.L.add(s.a(name, "onResumed"));
                        aaVarB.y = name;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        aaVarB.z = jCurrentTimeMillis;
                        aaVarB.C = jCurrentTimeMillis - s.c();
                        long jD = aaVarB.z - s.d();
                        if (jD > (s.e() > 0 ? s.e() : s.f())) {
                            aaVarB.c();
                            s.g();
                            al.a("[session] launch app one times (app in background %d seconds and over %d seconds)", new Object[]{Long.valueOf(jD / 1000), Long.valueOf(s.f() / 1000)});
                            if (s.h() % s.i() != 0) {
                                s.b.a(4, false);
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                if (jCurrentTimeMillis2 - s.k() > s.l()) {
                                    s.b(jCurrentTimeMillis2);
                                    al.a("add a timer to upload hot start user info", new Object[0]);
                                    if (s.j()) {
                                        ak.a().a(new RunnableC٠٦٦٢(2, (Object) s.b, (Object) null, true), s.l());
                                    }
                                }
                            } else {
                                s.b.a(4, s.j());
                            }
                        }
                        break;
                    }
                }
                break;
            default:
                थॺञऋ.षग़य़ख.ओथऱछ("%s.onResume", new Object[]{activity});
                Iterator it = ॸॷॡॾ.ओथऱछ.ओथऱछ.iterator();
                while (it.hasNext()) {
                    ((षफ़ऄअ.ॺलऎऑ) it.next()).getClass();
                }
                break;
        }
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        switch (this.f٧١٩٣) {
            case 0:
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(bundle, "outState");
                break;
            case 1:
                break;
            default:
                थॺञऋ.षग़य़ख.ओथऱछ("%s.onSaveInstanceState", new Object[]{activity});
                Iterator it = ॸॷॡॾ.ओथऱछ.ओथऱछ.iterator();
                while (it.hasNext()) {
                    ((षफ़ऄअ.ॺलऎऑ) it.next()).getClass();
                }
                break;
        }
    }

    public final void onActivityStarted(Activity activity) {
        switch (this.f٧١٩٣) {
            case 0:
                Intrinsics.checkNotNullParameter(activity, "activity");
                break;
            case 1:
                al.c(">>> %s onStart <<<", new Object[]{activity.getClass().getName()});
                aa.b().a(activity.hashCode(), true);
                break;
            default:
                थॺञऋ.षग़य़ख.ओथऱछ("%s.onStart", new Object[]{activity});
                Iterator it = ॸॷॡॾ.ओथऱछ.ओथऱछ.iterator();
                while (it.hasNext()) {
                    ((षफ़ऄअ.ॺलऎऑ) it.next()).getClass();
                }
                break;
        }
    }

    public final void onActivityStopped(Activity activity) {
        switch (this.f٧١٩٣) {
            case 0:
                Intrinsics.checkNotNullParameter(activity, "activity");
                break;
            case 1:
                al.c(">>> %s onStop <<<", new Object[]{activity.getClass().getName()});
                aa.b().a(activity.hashCode(), false);
                break;
            default:
                थॺञऋ.षग़य़ख.ओथऱछ("%s.onStop", new Object[]{activity});
                Iterator it = ॸॷॡॾ.ओथऱछ.ओथऱछ.iterator();
                while (it.hasNext()) {
                    ((षफ़ऄअ.ॺलऎऑ) it.next()).getClass();
                    ऄरॷस.षग़य़ख.षग़य़ख.execute(षफ़ऄअ.इॡॵग.षग़य़ख);
                }
                break;
        }
    }

    private final void m٦٥٨٦(Activity activity, Bundle bundle) {
    }
}