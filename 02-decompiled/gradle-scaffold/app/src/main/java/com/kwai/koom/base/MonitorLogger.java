package com.kwai.koom.base;

import com.netease.nimlib.report.extension.DualStackEventExtension;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
public final class MonitorLogger implements Logger {
    public static final MonitorLogger INSTANCE = new MonitorLogger();

    private MonitorLogger() {
    }

    @Override // com.kwai.koom.base.Logger
    public void addCustomStatEvent(String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "key");
        MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_StaticCppRelease().getLogger$koom_monitor_base_StaticCppRelease().addCustomStatEvent(str, str2, z);
    }

    @Override // com.kwai.koom.base.Logger
    public void addExceptionEvent(String str, int i) {
        Intrinsics.checkNotNullParameter(str, DualStackEventExtension.KEY_MESSAGE);
        MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_StaticCppRelease().getLogger$koom_monitor_base_StaticCppRelease().addExceptionEvent(str, i);
    }
}