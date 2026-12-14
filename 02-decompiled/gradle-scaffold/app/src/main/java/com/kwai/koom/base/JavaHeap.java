package com.kwai.koom.base;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata
public final class JavaHeap {
    public long free;
    public long max;
    public float rate;
    public long total;
    public long used;

    public JavaHeap() {
        this(0L, 0L, 0L, 0L, 0.0f, 31, null);
    }

    public JavaHeap(long j, long j2, long j3, long j4, float f) {
        this.max = j;
        this.total = j2;
        this.free = j3;
        this.used = j4;
        this.rate = f;
    }

    public /* synthetic */ JavaHeap(long j, long j2, long j3, long j4, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, (i & 4) != 0 ? 0L : j3, (i & 8) != 0 ? 0L : j4, (i & 16) != 0 ? 0.0f : f);
    }
}