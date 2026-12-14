package com.kwai.koom.base;

import com.netease.nimlib.report.extension.DualStackEventExtension;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
public interface Logger {

    @Metadata
    public static final class DefaultImpls {
        public static void addCustomStatEvent(Logger logger, String str, String str2, boolean z) {
            Intrinsics.checkNotNullParameter(str, "key");
        }

        public static /* synthetic */ void addCustomStatEvent$default(Logger logger, String str, String str2, boolean z, int i, Object obj) throws UnsupportedOperationException {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addCustomStatEvent");
            }
            if ((i & 4) != 0) {
                z = false;
            }
            logger.addCustomStatEvent(str, str2, z);
        }

        public static void addExceptionEvent(Logger logger, String str, int i) {
            Intrinsics.checkNotNullParameter(str, DualStackEventExtension.KEY_MESSAGE);
        }
    }

    @Metadata
    @Retention(RetentionPolicy.SOURCE)
    public @interface ExceptionType {
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int NATIVE_LEAK = 3;
        public static final int OOM = 1;
        public static final int OOM_STACKS = 2;
        public static final int THREAD_STACKS = 4;
        public static final int UNKNOWN_TYPE = 0;

        @Metadata
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int NATIVE_LEAK = 3;
            public static final int OOM = 1;
            public static final int OOM_STACKS = 2;
            public static final int THREAD_STACKS = 4;
            public static final int UNKNOWN_TYPE = 0;

            private Companion() {
            }
        }
    }

    void addCustomStatEvent(String str, String str2, boolean z);

    void addExceptionEvent(String str, int i);
}