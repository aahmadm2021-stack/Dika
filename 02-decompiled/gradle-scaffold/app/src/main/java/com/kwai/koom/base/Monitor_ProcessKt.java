package com.kwai.koom.base;

import android.app.ActivityManager;
import android.os.Process;
import java.io.File;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.io.थछबॼ;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata
public final class Monitor_ProcessKt {
    private static volatile Abi mCurrentAbi = Abi.UNKNOWN;
    private static String mProcessName;

    public static final Abi getCurrentAbi() {
        Object objCallStaticMethod$default;
        Integer num;
        Object objCallStaticMethod$default2;
        Boolean bool;
        if (mCurrentAbi != Abi.UNKNOWN) {
            return mCurrentAbi;
        }
        Class<?> cls = Monitor_ReflectKt.toClass("dalvik.system.VMRuntime");
        if (cls != null && (objCallStaticMethod$default2 = Monitor_ReflectKt.callStaticMethod$default(cls, "getRuntime", null, null, 6, null)) != null && (bool = (Boolean) Monitor_ReflectKt.callMethod$default(objCallStaticMethod$default2, "is64Bit", null, null, 6, null)) != null) {
            mCurrentAbi = bool.booleanValue() ? Abi.ARM64_V8A : Abi.ARMEABI_V7A;
            return mCurrentAbi;
        }
        Class<?> cls2 = Monitor_ReflectKt.toClass("sun.misc.Unsafe");
        if (cls2 != null && (objCallStaticMethod$default = Monitor_ReflectKt.callStaticMethod$default(cls2, "getUnsafe", null, null, 6, null)) != null && (num = (Integer) Monitor_ReflectKt.callMethod$default(objCallStaticMethod$default, "addressSize", null, null, 6, null)) != null) {
            mCurrentAbi = num.intValue() == 8 ? Abi.ARM64_V8A : Abi.ARMEABI_V7A;
            return mCurrentAbi;
        }
        try {
            String str = MonitorManager.getApplication().getApplicationInfo().nativeLibraryDir;
            Intrinsics.checkNotNullExpressionValue(str, "nativeLibraryDir");
            mCurrentAbi = StringsKt.इरउच(str, "arm64", false) ? Abi.ARM64_V8A : Abi.ARMEABI_V7A;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return mCurrentAbi;
    }

    public static final String getProcessName() {
        String processNameByAms = mProcessName;
        if (processNameByAms == null) {
            processNameByAms = getProcessNameByAms();
            if (processNameByAms != null) {
                mProcessName = processNameByAms;
            } else {
                processNameByAms = null;
            }
            if (processNameByAms == null) {
                String processNameByProc = getProcessNameByProc();
                if (processNameByProc == null) {
                    return null;
                }
                mProcessName = processNameByProc;
                return processNameByProc;
            }
        }
        return processNameByAms;
    }

    private static final String getProcessNameByAms() {
        try {
            Object systemService = MonitorManager.getApplication().getSystemService("activity");
            Intrinsics.ॺलऎऑ(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            EmptyList<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
            if (runningAppProcesses == null) {
                runningAppProcesses = EmptyList.INSTANCE;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == Process.myPid()) {
                    return runningAppProcessInfo.processName;
                }
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static final String getProcessNameByProc() {
        try {
            return StringsKt.ठचऴउ(थछबॼ.षग़य़ख(new File("/proc/" + Process.myPid() + "/cmdline")), new char[]{' ', 0});
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static final boolean isArm64() {
        return getCurrentAbi() == Abi.ARM64_V8A;
    }

    public static final boolean isMainProcess() {
        return Intrinsics.ओथऱछ(MonitorManager.getApplication().getPackageName(), getProcessName());
    }
}