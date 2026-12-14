package com.dika.mobile.room.dialog;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Vibrator;
import com.dika.mobile.room.avroom.adapter.func.RoomBannerAdapter;
import com.dika.mobile.room.gift.adapter.LuckyDrawBannerAdapter;
import com.dika.mobile.room.gift.adapter.LuckyDrawRewardAdapter;
import com.dika.mobile.room.gift.dialog.LuckyDrawDialog;
import com.dika.mobile.room.model.C١٦٢٣;
import com.dika.mobile.room.model.C١٦٢٩;
import com.dika.mobile.ui.launch.activity.SplashActivity;
import com.dika.mobile.ui.me.model.C١٦٤٩;
import com.dika.mobile.ui.me.user.activity.MedalListActivity;
import com.dika.mobile.ui.me.user.adapter.MedalWearListAdapter;
import com.dika.mobile.utils.C١٧٢٠;
import com.dika.mobile.utils.C١٧٢٣;
import com.google.firebase.sessions.ॿऋओह;
import com.kwai.koom.base.CommonConfig;
import com.kwai.koom.base.DefaultInitTask;
import com.kwai.koom.base.MonitorBuildConfig;
import com.kwai.koom.javaoom.monitor.OOMFileManager;
import com.kwai.koom.javaoom.monitor.OOMMonitor;
import com.kwai.koom.javaoom.monitor.OOMMonitorConfig;
import com.kwai.koom.javaoom.monitor.OOMPreferenceManager;
import com.netease.nim.uikit.presenter.PersonalChatPresenter;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ॻक़ॺच.ऄॻऴज;
import ॻक़ॺच.ङऎअइ;

public final /* synthetic */ class C١٥٩٥ implements Function0 {

    public final /* synthetic */ int f٥٨٠٤;

    public /* synthetic */ C١٥٩٥(int i) {
        this.f٥٨٠٤ = i;
    }

    public final Object invoke() {
        switch (this.f٥٨٠٤) {
            case 0:
                ऱॠटऄ.ॺलऎऑ r0 = C١٦٠٧.f٥٨٣٩;
                return new RoomBannerAdapter();
            case 1:
                णॵझऒ.षग़य़ख r1 = LuckyDrawDialog.f٥٨٨٦;
                return new LuckyDrawBannerAdapter();
            case 2:
                return new LuckyDrawRewardAdapter();
            case 3:
                Object systemService = BasicConfig.INSTANCE.getAppContext().getSystemService("vibrator");
                Intrinsics.ॺलऎऑ(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                return (Vibrator) systemService;
            case 4:
                Object systemService2 = BasicConfig.INSTANCE.getAppContext().getSystemService("audio");
                Intrinsics.ॺलऎऑ(systemService2, "null cannot be cast to non-null type android.media.AudioManager");
                return (AudioManager) systemService2;
            case 5:
                return new C١٦٢٩();
            case 6:
                return new C١٦٢٣();
            case 7:
                int i = SplashActivity.f٦٣٤٩;
                return new Handler(Looper.getMainLooper());
            case 8:
                return new C١٦٤٩();
            case 9:
                int i2 = MedalListActivity.f٦٥٨٥;
                return new MedalWearListAdapter();
            case 10:
                return new ArrayList(0);
            case 11:
                C١٧٢٠ r2 = new C١٧٢٠();
                r2.f٧١٨٥ = Thread.getDefaultUncaughtExceptionHandler();
                return r2;
            case 12:
                return new C١٧٢٣();
            case 13:
                ऄॻऴज r3 = ऄॻऴज.ओथऱछ;
                return new ङऎअइ(ॿऋओह.ओथऱछ);
            case 14:
                return CommonConfig.Builder.षग़य़ख();
            case 15:
                return DefaultInitTask.ओथऱछ();
            case 16:
                return Boolean.valueOf(MonitorBuildConfig.षग़य़ख());
            case 17:
                return MonitorBuildConfig.ओथऱछ();
            case 18:
                return MonitorBuildConfig.ञड़ख़ॡ();
            case 19:
                return OOMFileManager.षग़य़ख();
            case 20:
                return OOMFileManager.ओथऱछ();
            case 21:
                return OOMFileManager.इॡॵग();
            case 22:
                return OOMFileManager.ञड़ख़ॡ();
            case 23:
                return OOMFileManager.ॺलऎऑ();
            case 24:
                return OOMMonitor.ओथऱछ();
            case 25:
                return OOMMonitor.ॺलऎऑ();
            case 26:
                return Float.valueOf(OOMMonitorConfig.Builder.षग़य़ख());
            case 27:
                return Integer.valueOf(OOMMonitorConfig.Builder.ओथऱछ());
            case 28:
                return OOMPreferenceManager.ओथऱछ();
            default:
                return PersonalChatPresenter.ओथऱछ();
        }
    }
}