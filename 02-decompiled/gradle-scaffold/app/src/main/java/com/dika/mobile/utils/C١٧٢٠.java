package com.dika.mobile.utils;

import android.os.Process;
import android.util.Log;
import com.dika.mobile.room.dialog.C١٥٩٥;
import com.juxiao.library_utils.log.LogUtil;
import java.util.concurrent.TimeoutException;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;

public final class C١٧٢٠ implements Thread.UncaughtExceptionHandler {

    public static final Object f٧١٨٤ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.SYNCHRONIZED, new C١٥٩٥(11));

    public Thread.UncaughtExceptionHandler f٧١٨٥;

    public final void uncaughtException(Thread thread, Throwable th) throws RuntimeException {
        Intrinsics.checkNotNullParameter(thread, "thread");
        Intrinsics.checkNotNullParameter(th, "ex");
        LogUtil.e("uncaughtException", th.getMessage());
        LogUtil.uncaughtException(th);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f٧١٨٥;
        if (uncaughtExceptionHandler != null) {
            if ((Intrinsics.ओथऱछ(thread.getName(), "FinalizerWatchdogDaemon") && (th instanceof TimeoutException)) || uncaughtExceptionHandler == null) {
                return;
            }
            uncaughtExceptionHandler.uncaughtException(thread, th);
            return;
        }
        try {
            Thread.sleep(3000L);
        } catch (InterruptedException e) {
            Log.e("CrashUncaughtHandler", "error : ", e);
        }
        Process.killProcess(Process.myPid());
        System.exit(1);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }
}