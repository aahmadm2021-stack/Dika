package com.kwai.koom.base.loop;

import android.os.Handler;
import android.os.HandlerThread;
import kotlin.Metadata;

@Metadata
public final class LoopThread extends HandlerThread {
    public static final LoopThread INSTANCE;
    private static final Handler LOOP_HANDLER;

    static {
        LoopThread loopThread = new LoopThread();
        INSTANCE = loopThread;
        loopThread.start();
        LOOP_HANDLER = new Handler(loopThread.getLooper());
    }

    private LoopThread() {
        super("LoopThread", 10);
    }

    public final Handler getLOOP_HANDLER$koom_monitor_base_StaticCppRelease() {
        return LOOP_HANDLER;
    }
}