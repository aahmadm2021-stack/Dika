package com.dika.mobile.monitor;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import androidx.concurrent.futures.C٠٢٢١;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.blankj.utilcode.util.AbstractC١٢٨٦;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.blankj.utilcode.util.AbstractC١٢٩٧;
import com.blankj.utilcode.util.C١٣٠٤;
import com.dika.mobile.model.log.C١٤٥٦;
import com.juxiao.library_utils.log.LogUtil;
import com.kwai.koom.base.MonitorManager;
import com.kwai.koom.base.loop.LoopMonitor;
import com.kwai.koom.javaoom.monitor.OOMMonitor;
import com.kwai.koom.javaoom.monitor.OOMMonitorConfig;
import com.kwai.koom.nativeoom.leakmonitor.LeakMonitor;
import com.kwai.koom.nativeoom.leakmonitor.LeakMonitorConfig;
import com.tongdaxing.xchat_core.bean.KoomMonitorInfo;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.monitor.IKoomMonitorClient;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.ॿशऔठ;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.छकवध;
import kotlin.थछबॼ;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.आऔङफ;
import kotlinx.coroutines.पखऊय;
import kotlinx.coroutines.ॿञऱआ;
import यअईओ.इॡॵग;
import यअईओ.ॺलऎऑ;

public final class C١٤٦٣ implements IKoomMonitorClient {

    public static volatile KoomMonitorInfo f٤٢٢٧;

    public static final C٠٢٢١ f٤٢٢٨;

    public static final C١٤٦٣ f٤٢٢٩ = new C١٤٦٣();

    public static final AtomicBoolean f٤٢٣١ = new AtomicBoolean(false);

    public static final AtomicBoolean f٤٢٣٠ = new AtomicBoolean(false);

    public static final AtomicBoolean f٤٢٣٢ = new AtomicBoolean(false);

    static {
        ॿञऱआ r0 = पखऊय.ॺलऎऑ();
        इॡॵग r1 = आऔङफ.ओथऱछ;
        f٤٢٢٨ = पखऊय.ओथऱछ(ॿशऔठ.ॺलऎऑ(ॺलऎऑ.ॿशऔठ, r0));
    }

    public static void m٤٠٧٤(KoomMonitorInfo koomMonitorInfo) {
        MonitorManager.addMonitorConfig(new OOMMonitorConfig.Builder().setThreadThreshold(koomMonitorInfo.getJavaThreadThreshold()).setFdThreshold(koomMonitorInfo.getJavaFdThreshold()).setHeapThreshold(koomMonitorInfo.getJavaHeapThreshold()).setVssSizeThreshold(koomMonitorInfo.getJavaVssSizeThreshold()).setMaxOverThresholdCount(koomMonitorInfo.getJavaMaxOverThresholdCount()).setLoopInterval(koomMonitorInfo.getJavaLoopIntervalMs()).setEnableHprofDumpAnalysis(koomMonitorInfo.getJavaEnableHprofAnalysis()).setAnalysisMaxTimesPerVersion(koomMonitorInfo.getJavaAnalysisMaxTimes()).setAnalysisPeriodPerVersion(koomMonitorInfo.getJavaAnalysisPeriodMs()).setHprofUploader(new C١٤٦٢(koomMonitorInfo)).setReportUploader(new C١٤٦٤()).build());
        LogUtil.i("MonitorHelper_Java", "Java Monitor 配置完成");
    }

    public static void m٤٠٧٥(KoomMonitorInfo koomMonitorInfo) {
        MonitorManager.addMonitorConfig(new LeakMonitorConfig.Builder().setLoopInterval(koomMonitorInfo.getNativeLoopIntervalMs()).setMonitorThreshold(koomMonitorInfo.getNativeBlockThresholdBytes()).setNativeHeapAllocatedThreshold(koomMonitorInfo.getNativeHeapThresholdBytes()).setSelectedSoList((String[]) koomMonitorInfo.getNativeSelectedSoList().toArray(new String[0])).setIgnoredSoList((String[]) koomMonitorInfo.getNativeIgnoredSoList().toArray(new String[0])).setEnableLocalSymbolic(koomMonitorInfo.getNativeEnableLocalSymbolic()).setLeakListener(new C١٤٦٤()).build());
        LogUtil.i("MonitorHelper_Native", "Native Monitor 配置完成");
    }

    public static final String m٤٠٧٦() {
        String string;
        String packageName = AbstractC١٢٩٥.m٣٥١٦().getPackageName();
        if (!AbstractC١٢٩٥.m٣٥٠١(packageName)) {
            try {
                PackageManager packageManager = AbstractC١٢٩٥.m٣٥١٦().getPackageManager();
                PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
                string = packageInfo == null ? "" : packageInfo.applicationInfo.loadLabel(packageManager).toString();
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            }
        }
        if (StringsKt.छबऩआ(string)) {
            string = "Dika";
        }
        Intrinsics.checkNotNullExpressionValue(string, "ifBlank(...)");
        String strReplace = new Regex("[\\\\/:*?\"<>|\\s]+").replace(string, "_");
        String str = AbstractC١٢٩٥.m٣٥٢٤();
        if (StringsKt.छबऩआ(str)) {
            str = "unknown";
        }
        Intrinsics.checkNotNullExpressionValue(str, "ifBlank(...)");
        String strReplace2 = new Regex("[\\\\/:*?\"<>|\\s]+").replace(str, "_");
        C١٣٠٤ r2 = AbstractC١٢٨٦.f٣٥٧٩;
        Date date = new Date();
        Map map = (Map) AbstractC١٢٨٦.f٣٥٧٩.get();
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) map.get("yyyy-MM-dd_HH-mm-ss_SSS");
        if (simpleDateFormat == null) {
            simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss_SSS");
            map.put("yyyy-MM-dd_HH-mm-ss_SSS", simpleDateFormat);
        }
        return strReplace + "_" + strReplace2 + "_" + simpleDateFormat.format(date);
    }

    public static final String m٤٠٧٧(long j) {
        String str = String.format("%.2f MB", Arrays.copyOf(new Object[]{Double.valueOf(j / 1048576.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static boolean m٤٠٧٨(File file) {
        return file.exists() && file.isFile() && file.length() > 0;
    }

    public static final void m٤٠٧٩(File file) {
        if (!file.exists() || AbstractC١٢٩٧.m٣٥٣٧(file)) {
            return;
        }
        AbstractC٠٩٨٦.m٢٩٢٥("删除文件失败：", file.getAbsolutePath(), "MonitorHelper");
    }

    public static final void m٤٠٨٠(File file, String str, List list) {
        Object obj;
        if (!m٤٠٧٨(file)) {
            LogUtil.e("MonitorHelper_Java", str + " 文件不存在或为空：" + file.getAbsolutePath());
            return;
        }
        try {
            छकवध r0 = Result.Companion;
            CoreManager.getCore(IFileCore.class).upload(file, 0, new C١٤٥٦(list, str));
            obj = Result.constructor-impl(Unit.ओथऱछ);
        } catch (Throwable th) {
            छकवध r5 = Result.Companion;
            obj = Result.constructor-impl(थछबॼ.ओथऱछ(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            LogUtil.e("MonitorHelper_Java", str.concat(" 上传异常"), th2);
        }
    }

    public static void m٤٠٨١(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!f٤٢٣٢.compareAndSet(false, true)) {
            LogUtil.w("MonitorHelper_Java", "已有手动 Dump 任务正在执行");
        } else {
            पखऊय.ॿऋओह(f٤٢٢٨, (CoroutineContext) null, (CoroutineStart) null, new MonitorHelper$manualDump$1(new File(context.getExternalFilesDir((String) null), AbstractC٠٩٨٦.m٢٩٣٦(System.currentTimeMillis(), "manual_", ".hprof")), null), 3);
        }
    }

    public final void onKoomMonitorConfig(KoomMonitorInfo koomMonitorInfo) {
        Object obj;
        Object obj2;
        Object obj3;
        Log.d("MonitorHelper", "onKoomMonitorConfig");
        if (koomMonitorInfo == null || !koomMonitorInfo.getEnabled()) {
            LogUtil.i("MonitorHelper", "KOOM 远程开关关闭");
            KoomMonitorInfo koomMonitorInfo2 = f٤٢٢٧;
            if (f٤٢٣٠.compareAndSet(true, false)) {
                try {
                    छकवध r0 = Result.Companion;
                    if (koomMonitorInfo2 != null && koomMonitorInfo2.getJavaEnabled()) {
                        OOMMonitor.INSTANCE.stopLoop();
                    }
                    if (koomMonitorInfo2 != null && koomMonitorInfo2.getNativeEnabled() && Process.is64Bit()) {
                        LeakMonitor.INSTANCE.stop();
                    }
                    if (koomMonitorInfo2 != null && koomMonitorInfo2.getThreadEnabled()) {
                        Process.is64Bit();
                    }
                    obj = Result.constructor-impl(Unit.ओथऱछ);
                } catch (Throwable th) {
                    छकवध r1 = Result.Companion;
                    obj = Result.constructor-impl(थछबॼ.ओथऱछ(th));
                }
                if (Result.isSuccess-impl(obj)) {
                    LogUtil.i("MonitorHelper", "KOOM 已停止");
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    LogUtil.e("MonitorHelper", "停止 KOOM 失败", th2);
                }
            }
            LogUtil.flushToDisk();
            return;
        }
        Intrinsics.checkNotNullParameter(koomMonitorInfo, "config");
        if (f٤٢٣١.compareAndSet(false, true)) {
            try {
                छकवध r5 = Result.Companion;
                f٤٢٢٧ = koomMonitorInfo;
                if (koomMonitorInfo.getJavaEnabled()) {
                    m٤٠٧٤(koomMonitorInfo);
                }
                if (koomMonitorInfo.getNativeEnabled() && Process.is64Bit()) {
                    m٤٠٧٥(koomMonitorInfo);
                }
                if (koomMonitorInfo.getThreadEnabled()) {
                    Process.is64Bit();
                }
                if (koomMonitorInfo.getNativeEnabled() && !Process.is64Bit()) {
                    LogUtil.i("MonitorHelper_Native", "当前系统不支持 Native Monitor，sdk=" + Build.VERSION.SDK_INT);
                }
                if (koomMonitorInfo.getThreadEnabled()) {
                    Process.is64Bit();
                    LogUtil.i("MonitorHelper_Thread", "当前系统不支持 Thread Monitor，sdk=" + Build.VERSION.SDK_INT);
                }
                obj2 = Result.constructor-impl(Unit.ओथऱछ);
            } catch (Throwable th3) {
                छकवध r2 = Result.Companion;
                obj2 = Result.constructor-impl(थछबॼ.ओथऱछ(th3));
            }
            if (Result.isSuccess-impl(obj2)) {
                LogUtil.i("MonitorHelper", "KOOM 配置初始化成功");
            }
            Throwable th4 = Result.exceptionOrNull-impl(obj2);
            if (th4 != null) {
                f٤٢٢٧ = null;
                f٤٢٣١.set(false);
                LogUtil.e("MonitorHelper", "KOOM 配置初始化失败", th4);
            }
        } else {
            LogUtil.w("MonitorHelper", "KOOM 已完成初始化，忽略重复调用");
        }
        KoomMonitorInfo koomMonitorInfo3 = f٤٢٢٧;
        if (koomMonitorInfo3 == null) {
            return;
        }
        if (!f٤٢٣١.get()) {
            LogUtil.e("MonitorHelper", "请先调用 MonitorTask.init() 和 MonitorHelper.init()");
            return;
        }
        if (!f٤٢٣٠.compareAndSet(false, true)) {
            LogUtil.w("MonitorHelper", "KOOM 已经启动，忽略重复调用");
            return;
        }
        try {
            छकवध r3 = Result.Companion;
            if (koomMonitorInfo3.getJavaEnabled()) {
                LoopMonitor.startLoop$default(OOMMonitor.INSTANCE, false, false, koomMonitorInfo3.getJavaLoopIntervalMs(), 3, (Object) null);
            }
            if (koomMonitorInfo3.getNativeEnabled() && Process.is64Bit()) {
                LeakMonitor.INSTANCE.start();
            }
            if (koomMonitorInfo3.getThreadEnabled()) {
                Process.is64Bit();
            }
            obj3 = Result.constructor-impl(Unit.ओथऱछ);
        } catch (Throwable th5) {
            छकवध r4 = Result.Companion;
            obj3 = Result.constructor-impl(थछबॼ.ओथऱछ(th5));
        }
        if (Result.isSuccess-impl(obj3)) {
            LogUtil.i("MonitorHelper", "KOOM 启动成功");
        }
        Throwable th6 = Result.exceptionOrNull-impl(obj3);
        if (th6 != null) {
            f٤٢٣٠.set(false);
            LogUtil.e("MonitorHelper", "KOOM 启动失败", th6);
        }
    }
}