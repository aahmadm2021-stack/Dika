package com.dika.mobile.monitor;

import com.kwai.koom.javaoom.monitor.OOMHprofUploader;
import com.tongdaxing.xchat_core.bean.KoomMonitorInfo;
import java.io.File;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.पखऊय;

public final class C١٤٦٢ implements OOMHprofUploader {

    public final /* synthetic */ KoomMonitorInfo f٤٢٢٦;

    public C١٤٦٢(KoomMonitorInfo koomMonitorInfo) {
        this.f٤٢٢٦ = koomMonitorInfo;
    }

    public final void upload(File file, OOMHprofUploader.HprofType hprofType) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(hprofType, "type");
        if (this.f٤٢٢٦.getJavaUploadHprof()) {
            पखऊय.ॿऋओह(C١٤٦٣.f٤٢٢٨, (CoroutineContext) null, (CoroutineStart) null, new MonitorHelper$uploadHprof$1(file, hprofType, null), 3);
        } else {
            C١٤٦٣.m٤٠٧٩(file);
        }
    }
}