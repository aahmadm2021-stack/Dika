package com.kwai.koom.base;

import android.app.Application;
import android.os.Build;
import com.dika.mobile.room.dialog.ईॽॺड;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
public final class DefaultInitTask implements InitTask {
    public static final DefaultInitTask INSTANCE = new DefaultInitTask();

    private DefaultInitTask() {
    }

    public static final String init$lambda$0() {
        return "1.0.0";
    }

    @Override // com.kwai.koom.base.InitTask
    public void init(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        MonitorManager.initCommonConfig(new CommonConfig.Builder().setApplication(application).setVersionNameInvoker(new ईॽॺड(15)).setSdkVersionMatch(Build.VERSION.SDK_INT <= 36).build());
        MonitorManager.onApplicationCreate();
    }
}