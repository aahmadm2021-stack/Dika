package com.kwai.koom.base;

import android.app.ActivityManager;
import android.content.Context;
import com.luck.picture.lib.config.FileSizeUnit;
import com.tongdaxing.xchat_framework.util.avd.SimulatorCheckUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.ङऎअइ;
import kotlin.छकवध;
import kotlin.थछबॼ;

@Metadata
public final class Monitor_SystemKt {
    private static Integer mCpuCoreCount;
    private static Double mCpuMaxFreq;
    private static Long mRamTotalSize;
    private static final Regex VSS_REGEX = new Regex("VmSize:\\s*(\\d+)\\s*kB");
    private static final Regex RSS_REGEX = new Regex("VmRSS:\\s*(\\d+)\\s*kB");
    private static final Regex THREADS_REGEX = new Regex("Threads:\\s*(\\d+)\\s*");
    private static final Regex MEM_TOTAL_REGEX = new Regex("MemTotal:\\s*(\\d+)\\s*kB");
    private static final Regex MEM_FREE_REGEX = new Regex("MemFree:\\s*(\\d+)\\s*kB");
    private static final Regex MEM_AVA_REGEX = new Regex("MemAvailable:\\s*(\\d+)\\s*kB");
    private static final Regex MEM_CMA_REGEX = new Regex("CmaTotal:\\s*(\\d+)\\s*kB");
    private static final Regex MEM_ION_REGEX = new Regex("ION_heap:\\s*(\\d+)\\s*kB");
    public static ProcessStatus lastProcessStatus = new ProcessStatus();
    public static MemInfo lastMemInfo = new MemInfo(0, 0, 0, 0, 0, 0.0f, 63, null);
    public static JavaHeap lastJavaHeap = new JavaHeap(0, 0, 0, 0, 0.0f, 31, null);

    public static final int getCpuCoreCount() {
        Object obj;
        final int i = 0;
        Integer num = mCpuCoreCount;
        if (num != null) {
            return num.intValue();
        }
        try {
            छकवध r1 = Result.Companion;
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new FileFilter() { // from class: com.kwai.koom.base.षग़य़ख
                public final boolean accept(File file) {
                    switch (i) {
                        case 0:
                            return Monitor_SystemKt.getCpuCoreCount$lambda$6$lambda$5(file);
                        default:
                            return SimulatorCheckUtil.ओथऱछ(file);
                    }
                }
            });
            obj = Result.constructor-impl(Integer.valueOf(fileArrListFiles != null ? fileArrListFiles.length : 0));
        } catch (Throwable th) {
            छकवध r2 = Result.Companion;
            obj = Result.constructor-impl(थछबॼ.ओथऱछ(th));
        }
        Integer numValueOf = Integer.valueOf(Runtime.getRuntime().availableProcessors());
        if (Result.isFailure-impl(obj)) {
            obj = numValueOf;
        }
        Number number = (Number) obj;
        mCpuCoreCount = Integer.valueOf(number.intValue());
        return number.intValue();
    }

    public static final boolean getCpuCoreCount$lambda$6$lambda$5(File file) {
        return Pattern.matches("cpu[0-9]+", file.getName());
    }

    public static final double getCpuMaxFreq() {
        Object obj;
        String string;
        Double d = mCpuMaxFreq;
        if (d != null) {
            return d.doubleValue();
        }
        try {
            छकवध r2 = Result.Companion;
            String firstLine = Monitor_FileKt.readFirstLine(new File("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq"));
            obj = Result.constructor-impl(Double.valueOf(((firstLine == null || (string = StringsKt.थणतख़(firstLine).toString()) == null) ? 0.0d : Double.parseDouble(string)) / ((double) FileSizeUnit.ACCURATE_KB)));
        } catch (Throwable th) {
            छकवध r3 = Result.Companion;
            obj = Result.constructor-impl(थछबॼ.ओथऱछ(th));
        }
        Double dValueOf = Double.valueOf(0.0d);
        if (Result.isFailure-impl(obj)) {
            obj = dValueOf;
        }
        Number number = (Number) obj;
        mCpuMaxFreq = Double.valueOf(number.doubleValue());
        return number.doubleValue();
    }

    public static final JavaHeap getJavaHeap() {
        JavaHeap javaHeap = new JavaHeap(0L, 0L, 0L, 0L, 0.0f, 31, null);
        javaHeap.max = Runtime.getRuntime().maxMemory();
        javaHeap.total = Runtime.getRuntime().totalMemory();
        long jFreeMemory = Runtime.getRuntime().freeMemory();
        javaHeap.free = jFreeMemory;
        long j = javaHeap.total - jFreeMemory;
        javaHeap.used = j;
        javaHeap.rate = (j * 1.0f) / javaHeap.max;
        lastJavaHeap = javaHeap;
        return javaHeap;
    }

    public static final MemInfo getMemoryInfo() {
        MemInfo memInfo = new MemInfo(0L, 0L, 0L, 0L, 0L, 0.0f, 63, null);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File("/proc/meminfo")), Charsets.UTF_8), 8192);
        try {
            for (String str : androidx.work.impl.model.ॺलऎऑ.भधगप(bufferedReader)) {
                if (ङऎअइ.छऎएध(str, "MemTotal", false)) {
                    memInfo.totalInKb = matchValue(MEM_TOTAL_REGEX, str);
                } else if (ङऎअइ.छऎएध(str, "MemFree", false)) {
                    memInfo.freeInKb = matchValue(MEM_FREE_REGEX, str);
                } else if (ङऎअइ.छऎएध(str, "MemAvailable", false)) {
                    memInfo.availableInKb = matchValue(MEM_AVA_REGEX, str);
                } else if (ङऎअइ.छऎएध(str, "CmaTotal", false)) {
                    memInfo.cmaTotal = matchValue(MEM_CMA_REGEX, str);
                } else if (ङऎअइ.छऎएध(str, "ION_heap", false)) {
                    memInfo.IONHeap = matchValue(MEM_ION_REGEX, str);
                }
            }
            Unit unit = Unit.ओथऱछ;
            bufferedReader.close();
            memInfo.rate = (memInfo.availableInKb * 1.0f) / memInfo.totalInKb;
            lastMemInfo = memInfo;
            return memInfo;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                इईजऐ.षग़य़ख.ळउॷठ(bufferedReader, th);
                throw th2;
            }
        }
    }

    public static final ProcessStatus getProcessStatus() {
        ProcessStatus processStatus = new ProcessStatus();
        try {
            छकवध r1 = Result.Companion;
            File file = new File("/proc/self/status");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charsets.UTF_8), 8192);
            try {
                for (String str : androidx.work.impl.model.ॺलऎऑ.भधगप(bufferedReader)) {
                    if (processStatus.vssKbSize != 0 && processStatus.rssKbSize != 0 && processStatus.threadsCount != 0) {
                        lastProcessStatus = processStatus;
                        bufferedReader.close();
                        return processStatus;
                    }
                    if (ङऎअइ.छऎएध(str, "VmSize", false)) {
                        processStatus.vssKbSize = matchValue(VSS_REGEX, str);
                    } else if (ङऎअइ.छऎएध(str, "VmRSS", false)) {
                        processStatus.rssKbSize = matchValue(RSS_REGEX, str);
                    } else if (ङऎअइ.छऎएध(str, "Threads", false)) {
                        processStatus.threadsCount = matchValue(THREADS_REGEX, str);
                    }
                }
                Unit unit = Unit.ओथऱछ;
                bufferedReader.close();
                Result.constructor-impl(Unit.ओथऱछ);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    इईजऐ.षग़य़ख.ळउॷठ(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            छकवध r2 = Result.Companion;
            Result.constructor-impl(थछबॼ.ओथऱछ(th3));
        }
        lastProcessStatus = processStatus;
        return processStatus;
    }

    public static final long getRamAvailableSize(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        Object systemService = context.getSystemService("activity");
        Intrinsics.ॺलऎऑ(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    public static final long getRamTotalSize() {
        long j;
        Long l = mRamTotalSize;
        if (l != null) {
            return l.longValue();
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File("/proc/meminfo")), Charsets.UTF_8), 8192);
        try {
            for (String str : androidx.work.impl.model.ॺलऎऑ.भधगप(bufferedReader)) {
                if (StringsKt.इरउच(str, "MemTotal", false)) {
                    String[] strArr = (String[]) new Regex("\\s+").split(str, 0).toArray(new String[0]);
                    j = Long.parseLong(1 < strArr.length ? strArr[1] : "0") << 10;
                    bufferedReader.close();
                    mRamTotalSize = Long.valueOf(j);
                    return j;
                }
            }
            j = 0;
            bufferedReader.close();
            mRamTotalSize = Long.valueOf(j);
            return j;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                इईजऐ.षग़य़ख.ळउॷठ(bufferedReader, th);
                throw th2;
            }
        }
    }

    private static final long matchValue(Regex regex, String str) {
        String str2;
        MatchResult matchResultMatchEntire = regex.matchEntire(StringsKt.थणतख़(str).toString());
        if (matchResultMatchEntire == null || (str2 = (String) CollectionsKt.सग़मब(1, matchResultMatchEntire.ओथऱछ())) == null) {
            return 0L;
        }
        return Long.parseLong(str2);
    }
}