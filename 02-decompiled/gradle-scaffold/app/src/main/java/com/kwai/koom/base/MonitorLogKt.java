package com.kwai.koom.base;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata
public final class MonitorLogKt {
    public static final int runIfDebug(Function0<Integer> function0) {
        Intrinsics.checkNotNullParameter(function0, "block");
        if (MonitorBuildConfig.getDEBUG()) {
            return ((Number) function0.invoke()).intValue();
        }
        return -1;
    }
}