package com.kwai.koom.base;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
public final class MonitorLog {
    public static final MonitorLog INSTANCE = new MonitorLog();

    private MonitorLog() {
    }

    public static final int d(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(str2, "msg");
        return MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_StaticCppRelease().getLog$koom_monitor_base_StaticCppRelease().d(str, str2);
    }

    public static final int e(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(str2, "msg");
        return MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_StaticCppRelease().getLog$koom_monitor_base_StaticCppRelease().e(str, str2);
    }

    public static final int i(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(str2, "msg");
        return MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_StaticCppRelease().getLog$koom_monitor_base_StaticCppRelease().i(str, str2);
    }

    public static final int v(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(str2, "msg");
        return MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_StaticCppRelease().getLog$koom_monitor_base_StaticCppRelease().v(str, str2);
    }

    public static final int w(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(str2, "msg");
        return MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_StaticCppRelease().getLog$koom_monitor_base_StaticCppRelease().w(str, str2);
    }

    public static final int d(String str, String str2, boolean z) throws UnsupportedOperationException {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(str2, "msg");
        if (z) {
            str3 = str;
            str4 = str2;
            Logger.DefaultImpls.addCustomStatEvent$default(MonitorLogger.INSTANCE, str3, str4, false, 4, null);
        } else {
            str3 = str;
            str4 = str2;
        }
        return d(str3, str4);
    }

    public static final int e(String str, String str2, boolean z) {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(str2, "msg");
        if (z) {
            str3 = str;
            str4 = str2;
            Logger.DefaultImpls.addCustomStatEvent$default(MonitorLogger.INSTANCE, str3, str4, false, 4, null);
        } else {
            str3 = str;
            str4 = str2;
        }
        return e(str3, str4);
    }

    public static final int i(String str, String str2, boolean z) {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(str2, "msg");
        if (z) {
            str3 = str;
            str4 = str2;
            Logger.DefaultImpls.addCustomStatEvent$default(MonitorLogger.INSTANCE, str3, str4, false, 4, null);
        } else {
            str3 = str;
            str4 = str2;
        }
        return i(str3, str4);
    }

    public static final int v(String str, String str2, boolean z) throws UnsupportedOperationException {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(str2, "msg");
        if (z) {
            str3 = str;
            str4 = str2;
            Logger.DefaultImpls.addCustomStatEvent$default(MonitorLogger.INSTANCE, str3, str4, false, 4, null);
        } else {
            str3 = str;
            str4 = str2;
        }
        return v(str3, str4);
    }

    public static final int w(String str, String str2, boolean z) throws UnsupportedOperationException {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(str2, "msg");
        if (z) {
            str3 = str;
            str4 = str2;
            Logger.DefaultImpls.addCustomStatEvent$default(MonitorLogger.INSTANCE, str3, str4, false, 4, null);
        } else {
            str3 = str;
            str4 = str2;
        }
        return w(str3, str4);
    }
}