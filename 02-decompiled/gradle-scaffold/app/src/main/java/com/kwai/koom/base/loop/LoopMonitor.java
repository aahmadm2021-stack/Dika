package com.kwai.koom.base.loop;

import android.os.Handler;
import com.kwai.koom.base.Monitor;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata
public abstract class LoopMonitor<C> extends Monitor<C> implements Callable<LoopState> {
    public static final Companion Companion = new Companion(null);
    private static final long DEFAULT_LOOP_INTERVAL = 1000;
    private volatile boolean mIsLoopStopped = true;
    private final LoopMonitor$mLoopRunnable$1 mLoopRunnable = new Runnable(this) { // from class: com.kwai.koom.base.loop.LoopMonitor$mLoopRunnable$1
        final /* synthetic */ LoopMonitor<C> this$0;

        {
            this.this$0 = this;
        }

        public void run() {
            if (Intrinsics.ओथऱछ(this.this$0.call(), LoopMonitor.LoopState.Terminate.INSTANCE) || ((LoopMonitor) this.this$0).mIsLoopStopped) {
                return;
            }
            this.this$0.getLoopHandler().removeCallbacks(this);
            this.this$0.getLoopHandler().postDelayed(this, this.this$0.getLoopInterval());
        }
    };

    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata
    public static abstract class LoopState {

        @Metadata
        public static final class Continue extends LoopState {
            public static final Continue INSTANCE = new Continue();

            private Continue() {
                super(null);
            }
        }

        @Metadata
        public static final class Terminate extends LoopState {
            public static final Terminate INSTANCE = new Terminate();

            private Terminate() {
                super(null);
            }
        }

        public /* synthetic */ LoopState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private LoopState() {
        }
    }

    public static /* synthetic */ void startLoop$default(LoopMonitor loopMonitor, boolean z, boolean z2, long j, int i, Object obj) throws UnsupportedOperationException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startLoop");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            j = 0;
        }
        loopMonitor.startLoop(z, z2, j);
    }

    public Handler getLoopHandler() {
        return (Handler) getCommonConfig().getLoopHandlerInvoker$koom_monitor_base_StaticCppRelease().invoke();
    }

    public long getLoopInterval() {
        return 1000L;
    }

    public void startLoop(boolean z, boolean z2, long j) {
        if (z) {
            getLoopHandler().removeCallbacks(this.mLoopRunnable);
        }
        if (z2) {
            getLoopHandler().postAtFrontOfQueue(this.mLoopRunnable);
        } else {
            getLoopHandler().postDelayed(this.mLoopRunnable, j);
        }
        this.mIsLoopStopped = false;
    }

    public void stopLoop() {
        this.mIsLoopStopped = true;
        getLoopHandler().removeCallbacks(this.mLoopRunnable);
    }
}