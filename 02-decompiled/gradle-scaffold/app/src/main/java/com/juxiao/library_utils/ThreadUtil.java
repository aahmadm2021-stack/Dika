package com.juxiao.library_utils;

import android.os.Handler;
import android.os.Looper;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class ThreadUtil {
    private static final Handler HANDLER = new Handler(Looper.getMainLooper());
    private static final String TAG = "ThreadUtil";
    private static ThreadPool mThreadPool;

    public static class ThreadPool {
        private final int corePoolSize;
        private ThreadPoolExecutor executor;
        private final long keepAliveTime;
        private final int maximumPoolSize;

        public /* synthetic */ ThreadPool(int i, int i2) {
            this(i, i2, 60L);
        }

        public void cancel(Runnable runnable) {
            ThreadPoolExecutor executor = getExecutor();
            executor.getQueue().remove(runnable);
            executor.remove(runnable);
        }

        public void execute(Runnable runnable) {
            getExecutor().execute(runnable);
        }

        public ThreadPoolExecutor getExecutor() {
            if (this.executor == null) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.corePoolSize, this.maximumPoolSize, this.keepAliveTime, TimeUnit.SECONDS, new LinkedBlockingDeque(RoomEvent.ROOM_TURNTABLE_BANNER), FixedThreadFactory.newInstance(), new ThreadPoolExecutor.DiscardOldestPolicy());
                this.executor = threadPoolExecutor;
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return this.executor;
        }

        private ThreadPool(int i, int i2, long j) {
            this.corePoolSize = i;
            this.maximumPoolSize = i2;
            this.keepAliveTime = j;
        }
    }

    private ThreadUtil() {
    }

    public static void cancelThread(Runnable runnable) {
        getThreadPool().cancel(runnable);
    }

    public static ThreadPool getThreadPool() {
        if (mThreadPool == null) {
            synchronized (ThreadUtil.class) {
                try {
                    if (mThreadPool == null) {
                        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                        mThreadPool = new ThreadPool(iAvailableProcessors, iAvailableProcessors * 2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mThreadPool;
    }

    public static void runInThread(Runnable runnable) {
        getThreadPool().execute(runnable);
    }

    public static void runOnUiThread(Runnable runnable) {
        Thread threadCurrentThread = Thread.currentThread();
        Handler handler = HANDLER;
        if (threadCurrentThread == handler.getLooper().getThread()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }
}