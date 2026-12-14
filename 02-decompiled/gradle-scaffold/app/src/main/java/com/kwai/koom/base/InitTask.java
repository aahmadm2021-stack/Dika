package com.kwai.koom.base;

import android.app.Application;
import kotlin.Metadata;

@Metadata
public interface InitTask {
    void init(Application application);
}