package com.tongdaxing.xchat_core.pools;

import kotlin.Metadata;

@Metadata
public final class Pools {

    @Metadata
    public interface Pool<T> {
        T acquire();

        void clear();

        boolean release(T t);
    }

    private Pools() {
    }
}