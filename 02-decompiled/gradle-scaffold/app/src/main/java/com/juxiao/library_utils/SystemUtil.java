package com.juxiao.library_utils;

import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import androidx.appcompat.widget.ईगॶम;
import io.agora.rtc2.video.ओथऱछ;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
public final class SystemUtil {
    public static final SystemUtil INSTANCE = new SystemUtil();

    private SystemUtil() {
    }

    public static final int getAppAliveStatus(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "packageName");
        Object systemService = context.getSystemService("activity");
        Intrinsics.ॺलऎऑ(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        List runningTasks = ((ActivityManager) systemService).getRunningTasks(20);
        if (runningTasks != null && !runningTasks.isEmpty()) {
            ComponentName componentName = ईगॶम.ञड़ख़ॡ((ActivityManager.RunningTaskInfo) runningTasks.get(0));
            if (Intrinsics.ओथऱछ(componentName != null ? componentName.getPackageName() : null, str)) {
                return 1;
            }
            Iterator it = runningTasks.iterator();
            while (it.hasNext()) {
                ComponentName componentName2 = ईगॶम.ञड़ख़ॡ((ActivityManager.RunningTaskInfo) it.next());
                if (Intrinsics.ओथऱछ(componentName2 != null ? componentName2.getPackageName() : null, str)) {
                    return 2;
                }
            }
        }
        return 0;
    }

    private final String getCurrentProcessNameByActivityManager(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        int iMyPid = Process.myPid();
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        int i = 0;
        while (true) {
            i++;
            if (i >= 5) {
                String packageName = context.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                return packageName;
            }
            if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null && !runningAppProcesses.isEmpty()) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        String str = runningAppProcessInfo.processName;
                        Intrinsics.checkNotNullExpressionValue(str, "processName");
                        return str;
                    }
                }
            }
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private final String getCurrentProcessNameByActivityThread() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", (Class[]) null);
            Intrinsics.checkNotNullExpressionValue(declaredMethod, "getDeclaredMethod(...)");
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke((Object) null, new Object[]{new Object[0]});
            Intrinsics.checkNotNullExpressionValue(objInvoke, "invoke(...)");
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return null;
    }

    private final String getCurrentProcessNameByApplication() {
        if (Build.VERSION.SDK_INT >= 28) {
            return ओथऱछ.थछबॼ();
        }
        return null;
    }

    public static final String getProcessName(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SystemUtil systemUtil = INSTANCE;
        String currentProcessNameByApplication = systemUtil.getCurrentProcessNameByApplication();
        if (currentProcessNameByApplication != null && currentProcessNameByApplication.length() != 0) {
            return currentProcessNameByApplication;
        }
        String currentProcessNameByActivityThread = systemUtil.getCurrentProcessNameByActivityThread();
        return (currentProcessNameByActivityThread == null || currentProcessNameByActivityThread.length() == 0) ? systemUtil.getCurrentProcessNameByActivityManager(context) : currentProcessNameByActivityThread;
    }

    public static final boolean inMainProcess(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SystemUtil systemUtil = INSTANCE;
        String currentProcessNameByApplication = systemUtil.getCurrentProcessNameByApplication();
        if (currentProcessNameByApplication != null && currentProcessNameByApplication.length() != 0) {
            return context.getPackageName().equals(currentProcessNameByApplication);
        }
        String currentProcessNameByActivityThread = systemUtil.getCurrentProcessNameByActivityThread();
        if (currentProcessNameByActivityThread != null && currentProcessNameByActivityThread.length() != 0) {
            return context.getPackageName().equals(currentProcessNameByActivityThread);
        }
        return context.getPackageName().equals(systemUtil.getCurrentProcessNameByActivityManager(context));
    }

    public static final boolean isMainProcess(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "processName");
        return Intrinsics.ओथऱछ(context.getPackageName(), str);
    }
}