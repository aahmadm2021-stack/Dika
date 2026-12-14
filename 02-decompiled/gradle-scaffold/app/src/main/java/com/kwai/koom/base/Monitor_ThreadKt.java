package com.kwai.koom.base;

import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.ईॽॺड;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata
public final class Monitor_ThreadKt {
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());

    public static final void async(long j, Function0<Unit> function0) {
        ExecutorService executorService;
        Intrinsics.checkNotNullParameter(function0, "block");
        if (j != 0) {
            mainHandler.postDelayed(new RunnableC٠٤٢٧(2, function0), j);
            return;
        }
        Function0<ExecutorService> executorServiceInvoker$koom_monitor_base_StaticCppRelease = MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_StaticCppRelease().getExecutorServiceInvoker$koom_monitor_base_StaticCppRelease();
        if (executorServiceInvoker$koom_monitor_base_StaticCppRelease == null || (executorService = (ExecutorService) executorServiceInvoker$koom_monitor_base_StaticCppRelease.invoke()) == null || executorService.submit(new RunnableC٠٤٢٧(3, function0)) == null) {
            ईॽॺड.ओठउख((String) null, new C٠٤٢٩(0, function0), 31);
        }
    }

    public static /* synthetic */ void async$default(long j, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        async(j, function0);
    }

    public static final void async$lambda$2(Function0 function0) {
        ExecutorService executorService;
        Function0<ExecutorService> executorServiceInvoker$koom_monitor_base_StaticCppRelease = MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_StaticCppRelease().getExecutorServiceInvoker$koom_monitor_base_StaticCppRelease();
        if (executorServiceInvoker$koom_monitor_base_StaticCppRelease == null || (executorService = (ExecutorService) executorServiceInvoker$koom_monitor_base_StaticCppRelease.invoke()) == null || executorService.submit(new RunnableC٠٤٢٧(4, function0)) == null) {
            ईॽॺड.ओठउख((String) null, new C٠٤٢٩(1, function0), 31);
        }
    }

    public static final Unit async$lambda$2$lambda$1(Function0 function0) {
        function0.invoke();
        return Unit.ओथऱछ;
    }

    public static final Unit async$lambda$4(Function0 function0) {
        function0.invoke();
        return Unit.ओथऱछ;
    }

    public static final Handler getMainHandler() {
        return mainHandler;
    }

    public static final void postOnMainThread(long j, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "block");
        mainHandler.postDelayed(new RunnableC٠٤٢٧(1, function0), j);
    }

    public static /* synthetic */ void postOnMainThread$default(long j, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        postOnMainThread(j, (Function0<Unit>) function0);
    }

    public static final void removeCallbacks(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        mainHandler.removeCallbacks(runnable);
    }

    public static final void runOnMainThread(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "block");
        if (Intrinsics.ओथऱछ(Looper.myLooper(), Looper.getMainLooper())) {
            function0.invoke();
        } else {
            mainHandler.post(new RunnableC٠٤٢٧(0, function0));
        }
    }

    public static final void postOnMainThread(long j, Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        mainHandler.postDelayed(runnable, j);
    }

    public static /* synthetic */ void postOnMainThread$default(long j, Runnable runnable, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        postOnMainThread(j, runnable);
    }
}