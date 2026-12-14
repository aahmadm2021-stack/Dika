package com.dika.mobile;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.AbstractActivityC٠٦٤٤;
import com.dika.mobile.room.RoomFrameActivity;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import p٢١١.C٣٥١٣;

public final class C١٧٤١ implements Application.ActivityLifecycleCallbacks {
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        BasicConfig basicConfig = BasicConfig.INSTANCE;
        WeakReference topActivity = basicConfig.getTopActivity();
        if (Intrinsics.ओथऱछ(topActivity != null ? (Activity) topActivity.get() : null, activity)) {
            return;
        }
        basicConfig.setTopActivity(new WeakReference(activity));
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "outState");
    }

    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onUpdateSVip(int i) throws IllegalStateException {
        WeakReference topActivity = BasicConfig.INSTANCE.getTopActivity();
        Activity activity = topActivity != null ? (Activity) topActivity.get() : null;
        if (activity == null) {
            return;
        }
        if (!((activity instanceof RoomFrameActivity) && AvRoomDataManager.get().isMinimize()) && UIUtils.checkActivityValid(activity) && (activity instanceof AbstractActivityC٠٦٤٤)) {
            C٣٥١٣.f١٢٨٠٩.getClass();
            C٣٥١٣ r1 = new C٣٥١٣();
            Bundle bundle = new Bundle();
            bundle.putInt("SVIP_LEVEL", i);
            r1.setArguments(bundle);
            r1.show(((AbstractActivityC٠٦٤٤) activity).getSupportFragmentManager(), C٣٥١٣.class.getSimpleName());
        }
    }
}