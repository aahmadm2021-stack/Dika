package com.dika.mobile.monitor;

import androidx.room.C٠٩٤٨;
import com.juxiao.library_utils.log.LogUtil;
import com.kwai.koom.javaoom.monitor.OOMReportUploader;
import com.kwai.koom.nativeoom.leakmonitor.LeakListener;
import java.io.File;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.पखऊय;

public final class C١٤٦٤ implements OOMReportUploader, LeakListener {
    public void onLeak(Collection collection) {
        Intrinsics.checkNotNullParameter(collection, "leaks");
        if (collection.isEmpty()) {
            return;
        }
        LogUtil.e("MonitorHelper_Native", CollectionsKt.इरउच((Iterable) collection, "\n", (String) null, (String) null, new C٠٩٤٨(15), 30));
    }

    public void upload(File file, String str) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(str, "content");
        पखऊय.ॿऋओह(C١٤٦٣.f٤٢٢٨, (CoroutineContext) null, (CoroutineStart) null, new MonitorHelper$uploadReport$1(file, str, null), 3);
    }
}