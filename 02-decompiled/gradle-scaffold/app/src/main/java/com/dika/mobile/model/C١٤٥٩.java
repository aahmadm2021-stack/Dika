package com.dika.mobile.model;

import com.juxiao.library_utils.log.LogUtil;
import com.tencent.bugly.crashreport.CrashReport;
import java.util.Map;

public final class C١٤٥٩ extends CrashReport.CrashHandleCallback {
    public final Map onCrashHandleStart(int i, String str, String str2, String str3) {
        if (2 == i) {
            LogUtil.i("InitModel", "native crash occur");
        } else {
            LogUtil.i("InitModel", "crash occur");
        }
        LogUtil.e("InitModel", str2 + " \n " + str3);
        LogUtil.flushToDisk();
        return null;
    }

    public final byte[] onCrashHandleStart2GetExtraDatas(int i, String str, String str2, String str3) {
        return null;
    }
}