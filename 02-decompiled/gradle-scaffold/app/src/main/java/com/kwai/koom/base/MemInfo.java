package com.kwai.koom.base;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata
public final class MemInfo {
    public long IONHeap;
    public long availableInKb;
    public long cmaTotal;
    public long freeInKb;
    public float rate;
    public long totalInKb;

    public MemInfo() {
        this(0L, 0L, 0L, 0L, 0L, 0.0f, 63, null);
    }

    public MemInfo(long j, long j2, long j3, long j4, long j5, float f) {
        this.totalInKb = j;
        this.freeInKb = j2;
        this.availableInKb = j3;
        this.IONHeap = j4;
        this.cmaTotal = j5;
        this.rate = f;
    }

    public /* synthetic */ MemInfo(long j, long j2, long j3, long j4, long j5, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, (i & 4) != 0 ? 0L : j3, (i & 8) != 0 ? 0L : j4, (i & 16) != 0 ? 0L : j5, (i & 32) != 0 ? 0.0f : f);
    }
}