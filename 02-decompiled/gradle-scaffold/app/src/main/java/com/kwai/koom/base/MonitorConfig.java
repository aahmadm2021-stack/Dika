package com.kwai.koom.base;

import kotlin.Metadata;

@Metadata
public abstract class MonitorConfig<M> {

    @Metadata
    public interface Builder<C extends MonitorConfig<?>> {
        C build();
    }
}