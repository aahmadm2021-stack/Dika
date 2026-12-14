package com.kwai.koom.base;

import android.os.Build;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.घसथॼ;
import kotlin.jvm.internal.Intrinsics;
import kotlin.छकवध;
import kotlin.थछबॼ;

@Metadata
public final class Monitor_SoKt {
    private static final String TAG = "MonitorSo";

    public static final boolean isSupportArm64() {
        return घसथॼ.अधबह(supportedABIs(), "arm64-v8a");
    }

    public static final void loadSo(String str) {
        Intrinsics.checkNotNullParameter(str, "soName");
        MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_StaticCppRelease().getLoadSoInvoker$koom_monitor_base_StaticCppRelease().invoke(str);
    }

    public static final boolean loadSoQuietly(String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "soName");
        try {
            छकवध r0 = Result.Companion;
            MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_StaticCppRelease().getLoadSoInvoker$koom_monitor_base_StaticCppRelease().invoke(str);
            obj = Result.constructor-impl(Boolean.TRUE);
        } catch (Throwable th) {
            छकवध r1 = Result.Companion;
            obj = Result.constructor-impl(थछबॼ.ओथऱछ(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
            MonitorLog.e(TAG, th2.getMessage() + '\n' + android.util.Log.getStackTraceString(th2));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            obj = Boolean.FALSE;
        }
        return ((Boolean) obj).booleanValue();
    }

    private static final String[] supportedABIs() {
        String[] strArr = Build.SUPPORTED_ABIS;
        Intrinsics.checkNotNullExpressionValue(strArr, "SUPPORTED_ABIS");
        if (strArr.length == 0) {
            String str = Build.CPU_ABI2;
            return (str == null || str.length() == 0) ? new String[]{Build.CPU_ABI} : new String[]{Build.CPU_ABI, str};
        }
        Intrinsics.ञड़ख़ॡ(strArr);
        return strArr;
    }
}