package com.kwai.koom.javaoom.monitor.analysis;

import android.app.Application;
import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.ResultReceiver;
import android.support.v4.media.session.इॡॵग;
import androidx.credentials.ईॽॺड;
import com.google.android.gms.measurement.internal.ऑओञऴ;
import com.google.firebase.crashlytics.internal.common.C٠٠١٣;
import com.google.gson.C٠٢٣٣;
import com.kwai.koom.base.MonitorLog;
import com.kwai.koom.base.MonitorManager;
import com.kwai.koom.javaoom.monitor.OOMFileManager;
import com.kwai.koom.javaoom.monitor.tracker.model.SystemInfo;
import com.kwai.koom.javaoom.monitor.utils.SizeUnit;
import com.luck.picture.lib.config.FileSizeUnit;
import com.netease.nimlib.report.extension.DualStackEventExtension;
import com.tencent.bugly.proguard.C٠٦٥٦;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.ऎऄगज;
import kotlin.collections.घसथॼ;
import kotlin.collections.सग़मब;
import kotlin.io.थछबॼ;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.छऎएध;
import kotlin.sequences.ढऒॶख़;
import kotlin.text.ङऎअइ;
import kotlin.छकवध;
import kshark.AndroidReferenceMatchers;
import kshark.ApplicationLeak;
import kshark.HprofRecordTag;
import kshark.HprofVersion;
import kshark.LeakTrace;
import kshark.LeakTraceObject;
import kshark.LeakTraceReference;
import kshark.LibraryLeak;
import kshark.OnAnalysisProgressListener;
import kshark.PrimitiveType;
import kshark.internal.ळउॷठ;
import kshark.internal.ॺलऎऑ;
import kshark.internal.ॿशऔठ;
import kshark.ऌझअच;
import kshark.ऎॵवत;
import kshark.ओयॿऒ;
import kshark.घॻऎॠ;
import kshark.ङछॿश;
import kshark.चऐऎर;
import kshark.जवसझ;
import kshark.ञठऐॻ;
import kshark.ठचऴउ;
import kshark.थणतख़;
import kshark.पखऊय;
import kshark.फऄईॺ;
import kshark.वऍइॷ;
import kshark.शळफ़ऒ;
import kshark.ॵडवऎ;
import kshark.ॵॺपॷ;
import kshark.ॺटॸऎ;
import okio.जरॽऎ;
import okio.षग़य़ख;
import top.zibin.luban.io.ओथऱछ;

@Metadata
public final class HeapAnalysisService extends IntentService {
    private static final String ACTIVITY_CLASS_NAME = "android.app.Activity";
    private static final String ANDROIDX_FRAGMENT_CLASS_NAME = "androidx.fragment.app.Fragment";
    public static final String BITMAP_CLASS_NAME = "android.graphics.Bitmap";
    public static final Companion Companion = new Companion(null);
    private static final int DEFAULT_BIG_BITMAP = 1049089;
    private static final int DEFAULT_BIG_OBJECT_ARRAY = 262144;
    private static final int DEFAULT_BIG_PRIMITIVE_ARRAY = 262144;
    private static final String DESTROYED_FIELD_NAME = "mDestroyed";
    private static final String FINISHED_FIELD_NAME = "mFinished";
    private static final String FRAGMENT_MANAGER_FIELD_NAME = "mFragmentManager";
    private static final String FRAGMENT_MCALLED_FIELD_NAME = "mCalled";
    private static final String NATIVE_ALLOCATION_CLASS_NAME = "libcore.util.NativeAllocationRegistry";
    private static final String NATIVE_ALLOCATION_CLEANER_THUNK_CLASS_NAME = "libcore.util.NativeAllocationRegistry$CleanerThunk";
    private static final String NATIVE_FRAGMENT_CLASS_NAME = "android.app.Fragment";
    private static final String OOM_ANALYSIS_EXCEPTION_TAG = "OOMMonitor_Exception";
    private static final String OOM_ANALYSIS_TAG = "OOMMonitor";
    private static final int SAME_CLASS_LEAK_OBJECT_PATH_THRESHOLD = 45;
    private static final String SUPPORT_FRAGMENT_CLASS_NAME = "android.support.v4.app.Fragment";
    private static final String TAG = "OOMMonitor_HeapAnalysisService";
    private static final String WINDOW_CLASS_NAME = "android.view.Window";
    private ऌझअच mHeapGraph;
    private final HeapReport mLeakModel;
    private final Map<Long, String> mLeakReasonTable;
    private final Set<Long> mLeakingObjectIds;

    @Metadata
    public static final class Companion {

        @Metadata
        @Retention(RetentionPolicy.RUNTIME)
        public @interface Info {
            public static final String CURRENT_PAGE = "CURRENT_PAGE";
            public static final C٠٤٣٠Companion Companion = C٠٤٣٠Companion.$$INSTANCE;
            public static final String DEVICE_AVA_MEM = "DEVICE_AVA_MEM";
            public static final String DEVICE_MAX_MEM = "DEVICE_MAX_MEM";
            public static final String FD = "FD";
            public static final String HPROF_FILE = "HPROF_FILE";
            public static final String JAVA_MAX_MEM = "JAVA_MAX_MEM";
            public static final String JAVA_USED_MEM = "JAVA_USED_MEM";
            public static final String JSON_FILE = "JSON_FILE";
            public static final String MANUFACTURE = "MANUFACTURE";
            public static final String MODEL = "MODEL";
            public static final String PSS = "PSS";
            public static final String REASON = "REASON";
            public static final String RESULT_RECEIVER = "RESULT_RECEIVER";
            public static final String ROOT_PATH = "ROOT_PATH";
            public static final String RSS = "RSS";
            public static final String SDK = "SDK";
            public static final String THREAD = "THREAD";
            public static final String TIME = "TIME";
            public static final String USAGE_TIME = "USAGE_TIME";
            public static final String VSS = "VSS";

            @Metadata
            public static final class C٠٤٣٠Companion {
                static final /* synthetic */ C٠٤٣٠Companion $$INSTANCE = new C٠٤٣٠Companion();
                public static final String CURRENT_PAGE = "CURRENT_PAGE";
                public static final String DEVICE_AVA_MEM = "DEVICE_AVA_MEM";
                public static final String DEVICE_MAX_MEM = "DEVICE_MAX_MEM";
                public static final String FD = "FD";
                public static final String HPROF_FILE = "HPROF_FILE";
                public static final String JAVA_MAX_MEM = "JAVA_MAX_MEM";
                public static final String JAVA_USED_MEM = "JAVA_USED_MEM";
                public static final String JSON_FILE = "JSON_FILE";
                public static final String MANUFACTURE = "MANUFACTURE";
                public static final String MODEL = "MODEL";
                public static final String PSS = "PSS";
                public static final String REASON = "REASON";
                public static final String RESULT_RECEIVER = "RESULT_RECEIVER";
                public static final String ROOT_PATH = "ROOT_PATH";
                public static final String RSS = "RSS";
                public static final String SDK = "SDK";
                public static final String THREAD = "THREAD";
                public static final String TIME = "TIME";
                public static final String USAGE_TIME = "USAGE_TIME";
                public static final String VSS = "VSS";

                private C٠٤٣٠Companion() {
                }
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startAnalysisService(Context context, String str, String str2, AnalysisExtraData analysisExtraData, AnalysisReceiver.ResultCallBack resultCallBack) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(analysisExtraData, "extraData");
            MonitorLog.i(HeapAnalysisService.TAG, "startAnalysisService");
            AnalysisReceiver analysisReceiver = new AnalysisReceiver();
            analysisReceiver.setResultCallBack(resultCallBack);
            Intent intent = new Intent(context, HeapAnalysisService.class);
            intent.putExtra("HPROF_FILE", str);
            intent.putExtra("JSON_FILE", str2);
            intent.putExtra("ROOT_PATH", OOMFileManager.INSTANCE.getRootDir().getAbsolutePath());
            intent.putExtra("RESULT_RECEIVER", analysisReceiver);
            SizeUnit.BYTE r7 = SizeUnit.BYTE.INSTANCE;
            SystemInfo systemInfo = SystemInfo.INSTANCE;
            intent.putExtra("JAVA_MAX_MEM", String.valueOf(r7.toMB(systemInfo.getJavaHeap().getMax())));
            intent.putExtra("JAVA_USED_MEM", String.valueOf(r7.toMB(systemInfo.getJavaHeap().getTotal() - systemInfo.getJavaHeap().getFree())));
            SizeUnit.KB kb = SizeUnit.KB.INSTANCE;
            intent.putExtra("DEVICE_MAX_MEM", String.valueOf(kb.toMB(systemInfo.getMemInfo().getTotalInKb())));
            intent.putExtra("DEVICE_AVA_MEM", String.valueOf(kb.toMB(systemInfo.getMemInfo().getAvailableInKb())));
            File[] fileArrListFiles = new File("/proc/self/fd").listFiles();
            intent.putExtra("FD", String.valueOf(fileArrListFiles != null ? fileArrListFiles.length : 0));
            long pss = Debug.getPss();
            MonitorLog.i(HeapAnalysisService.TAG, "startAnalysisService get Pss:" + pss);
            intent.putExtra("PSS", kb.toMB(pss) + "mb");
            intent.putExtra("VSS", kb.toMB(systemInfo.getProcStatus().getVssInKb()) + "mb");
            intent.putExtra("RSS", kb.toMB(systemInfo.getProcStatus().getRssInKb()) + "mb");
            intent.putExtra("THREAD", String.valueOf(systemInfo.getProcStatus().getThread()));
            intent.putExtra("MANUFACTURE", Build.MANUFACTURER.toString());
            intent.putExtra("SDK", String.valueOf(Build.VERSION.SDK_INT));
            intent.putExtra("MODEL", Build.MODEL.toString());
            intent.putExtra("TIME", new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss_SSS", Locale.CHINESE).format(new Date()));
            if (analysisExtraData.getReason() != null) {
                intent.putExtra("REASON", analysisExtraData.getReason());
            }
            if (analysisExtraData.getCurrentPage() != null) {
                intent.putExtra("CURRENT_PAGE", analysisExtraData.getCurrentPage());
            }
            if (analysisExtraData.getUsageSeconds() != null) {
                intent.putExtra("USAGE_TIME", analysisExtraData.getUsageSeconds());
            }
            context.startService(intent);
        }

        private Companion() {
        }
    }

    @Metadata
    public static final class ObjectCounter {
        private int allCnt;
        private int leakCnt;

        public final int getAllCnt() {
            return this.allCnt;
        }

        public final int getLeakCnt() {
            return this.leakCnt;
        }

        public final void setAllCnt(int i) {
            this.allCnt = i;
        }

        public final void setLeakCnt(int i) {
            this.leakCnt = i;
        }
    }

    public HeapAnalysisService() {
        super("HeapAnalysisService");
        this.mLeakModel = new HeapReport();
        this.mLeakingObjectIds = new LinkedHashSet();
        this.mLeakReasonTable = new LinkedHashMap();
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [com.kwai.koom.javaoom.monitor.analysis.HeapAnalysisService$buildIndex$1] */
    private final void buildIndex(String str) throws IllegalArgumentException {
        int size;
        boolean z = false;
        if (str == null || str.length() == 0) {
            return;
        }
        MonitorLog.i(TAG, "start analyze");
        ईॽॺड.ञड़ख़ॡ = new ओयॿऒ() { // from class: com.kwai.koom.javaoom.monitor.analysis.HeapAnalysisService.buildIndex.1
            public void d(String str2) {
                Intrinsics.checkNotNullParameter(str2, DualStackEventExtension.KEY_MESSAGE);
                System.out.println(str2);
            }

            public void d(Throwable th, String str2) {
                Intrinsics.checkNotNullParameter(th, "throwable");
                Intrinsics.checkNotNullParameter(str2, DualStackEventExtension.KEY_MESSAGE);
                System.out.println(str2);
                th.printStackTrace();
            }
        };
        long jCurrentTimeMillis = System.currentTimeMillis();
        File file = new File(str);
        HprofRecordTag[] hprofRecordTagArr = {HprofRecordTag.ROOT_JNI_GLOBAL, HprofRecordTag.ROOT_JNI_LOCAL, HprofRecordTag.ROOT_NATIVE_STACK, HprofRecordTag.ROOT_STICKY_CLASS, HprofRecordTag.ROOT_THREAD_BLOCK, HprofRecordTag.ROOT_THREAD_OBJECT};
        Intrinsics.checkNotNullParameter(hprofRecordTagArr, "elements");
        List list = घसथॼ.भधगप(hprofRecordTagArr);
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(list, "indexedGcRootTypes");
        ऑओञऴ r9 = new ऑओञऴ(file);
        Intrinsics.checkNotNullParameter(r9, "<this>");
        Intrinsics.checkNotNullParameter(list, "indexedGcRootTypes");
        जरॽऎ r8 = षग़य़ख.ॺलऎऑ(षग़य़ख.अधबह(new FileInputStream(file)));
        Intrinsics.checkNotNullExpressionValue(r8, "buffer(...)");
        try {
            Map map = थणतख़.इॡॵग;
            थणतख़ r10 = android.support.v4.media.session.ईॽॺड.ऴइवम(r8);
            r8.close();
            Intrinsics.checkNotNullParameter(r9, "hprofSourceProvider");
            Intrinsics.checkNotNullParameter(r10, "hprofHeader");
            Intrinsics.checkNotNullParameter(list, "indexedGcRootTags");
            Intrinsics.checkNotNullParameter(r9, "hprofSourceProvider");
            Intrinsics.checkNotNullParameter(r10, "hprofHeader");
            C٠٦٥٦ r13 = new C٠٦٥٦(10, r9, r10, z);
            Intrinsics.checkNotNullParameter(r13, "reader");
            Intrinsics.checkNotNullParameter(r10, "hprofHeader");
            Intrinsics.checkNotNullParameter(list, "indexedGcRootTags");
            Ref.LongRef longRef = new Ref.LongRef();
            Ref.LongRef longRef2 = new Ref.LongRef();
            Ref.LongRef longRef3 = new Ref.LongRef();
            Ref.LongRef longRef4 = new Ref.LongRef();
            Ref.IntRef intRef = new Ref.IntRef();
            Ref.IntRef intRef2 = new Ref.IntRef();
            Ref.IntRef intRef3 = new Ref.IntRef();
            Ref.IntRef intRef4 = new Ref.IntRef();
            Ref.IntRef intRef5 = new Ref.IntRef();
            HprofRecordTag hprofRecordTag = HprofRecordTag.CLASS_DUMP;
            HprofRecordTag hprofRecordTag2 = HprofRecordTag.INSTANCE_DUMP;
            HprofRecordTag hprofRecordTag3 = HprofRecordTag.OBJECT_ARRAY_DUMP;
            HprofRecordTag hprofRecordTag4 = HprofRecordTag.PRIMITIVE_ARRAY_DUMP;
            EnumSet enumSetOf = EnumSet.of(hprofRecordTag, hprofRecordTag2, hprofRecordTag3, hprofRecordTag4);
            Intrinsics.checkNotNullExpressionValue(enumSetOf, "of(...)");
            ॿशऔठ r0 = new ॿशऔठ();
            r0.ओथऱछ = intRef;
            r0.ईॽॺड = longRef;
            r0.षग़य़ख = intRef5;
            r0.ञड़ख़ॡ = intRef2;
            r0.रझॵऋ = longRef2;
            r0.ॺलऎऑ = intRef3;
            r0.ॿशऔठ = longRef3;
            r0.इॡॵग = intRef4;
            r0.ळउॷठ = longRef4;
            long j = r13.m١٩٦٥(enumSetOf, r0);
            int i = com.google.firebase.षग़य़ख.ॺटॸऎ(longRef.element);
            int i2 = com.google.firebase.षग़य़ख.ॺटॸऎ(longRef2.element);
            int i3 = com.google.firebase.षग़य़ख.ॺटॸऎ(longRef3.element);
            int i4 = com.google.firebase.षग़य़ख.ॺटॸऎ(longRef4.element);
            kshark.internal.ईॽॺड r27 = new kshark.internal.ईॽॺड(r10.ञड़ख़ॡ == 8, j, intRef.element, intRef2.element, intRef3.element, intRef4.element, i, i2, i3, i4, intRef5.element);
            EnumSet enumSetOf2 = EnumSet.of(HprofRecordTag.STRING_IN_UTF8, new HprofRecordTag[]{HprofRecordTag.LOAD_CLASS, hprofRecordTag, hprofRecordTag2, hprofRecordTag3, hprofRecordTag4});
            Intrinsics.checkNotNullExpressionValue(enumSetOf2, "of(...)");
            HprofRecordTag.Companion.getClass();
            EnumSet enumSetAccess$getRootTags$cp = HprofRecordTag.access$getRootTags$cp();
            Intrinsics.checkNotNullParameter(enumSetAccess$getRootTags$cp, "<this>");
            List list2 = list;
            Intrinsics.checkNotNullParameter(list2, "other");
            LinkedHashSet linkedHashSet = CollectionsKt.ॵडवऎ(enumSetAccess$getRootTags$cp);
            Intrinsics.checkNotNullParameter(linkedHashSet, "<this>");
            Intrinsics.checkNotNullParameter(list2, "elements");
            Intrinsics.checkNotNullParameter(list2, "<this>");
            if (list2 == null) {
                list2 = CollectionsKt.ॵॺपॷ(list2);
            }
            linkedHashSet.retainAll(list2);
            Intrinsics.checkNotNullParameter(enumSetOf2, "<this>");
            Intrinsics.checkNotNullParameter(linkedHashSet, "elements");
            Intrinsics.checkNotNullParameter(linkedHashSet, "<this>");
            Integer numValueOf = linkedHashSet != null ? Integer.valueOf(linkedHashSet.size()) : null;
            if (numValueOf != null) {
                size = enumSetOf2.size() + numValueOf.intValue();
            } else {
                size = enumSetOf2.size() * 2;
            }
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(ऎऄगज.ओथऱछ(size));
            linkedHashSet2.addAll(enumSetOf2);
            सग़मब.ऍरछय(linkedHashSet2, linkedHashSet);
            r13.m١٩٦٥(linkedHashSet2, r27);
            AnonymousClass1 anonymousClass1 = ईॽॺड.ञड़ख़ॡ;
            if (anonymousClass1 != null) {
                anonymousClass1.d("classCount:" + intRef.element + " instanceCount:" + intRef2.element + " objectArrayCount:" + intRef3.element + " primitiveArrayCount:" + intRef4.element);
            }
            Intrinsics.checkNotNullParameter(r10, "hprofHeader");
            int i5 = r27.छकवध;
            byte[] bArr = r27.ॺटॸऎ;
            if (i5 != bArr.length) {
                throw new IllegalArgumentException(("Read " + r27.छकवध + " into fields bytes instead of expected " + bArr.length).toString());
            }
            ळउॷठ r31 = new ळउॷठ(r27.ईॽॺड, r27.ॿशऔठ, r27.ळउॷठ, r27.थछबॼ.ॺलऎऑ(), r27.ऍरछय.ॺलऎऑ(), r27.ङछॿश.ॺलऎऑ(), r27.अधबह.ॺलऎऑ(), r27.छऎएध, i, i2, i3, i4, r10.षग़य़ख != HprofVersion.ANDROID, new kshark.internal.षग़य़ख(r27.इॡॵग, bArr), r27.रझॵऋ);
            Intrinsics.checkNotNullParameter(r9, "hprofSourceProvider");
            Intrinsics.checkNotNullParameter(r10, "hprofHeader");
            this.mHeapGraph = new वऍइॷ(r10, new चऐऎर(new ङछॿश(new FileInputStream(file).getChannel()), r10), r31);
            MonitorLog.i(TAG, "build index cost time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                इईजऐ.षग़य़ख.ळउॷठ(r8, th);
                throw th2;
            }
        }
    }

    private final void buildJson(Intent intent) {
        HeapReport heapReport = this.mLeakModel;
        HeapReport.RunningInfo runningInfo = new HeapReport.RunningInfo();
        runningInfo.jvmMax = intent != null ? intent.getStringExtra("JAVA_MAX_MEM") : null;
        runningInfo.jvmUsed = intent != null ? intent.getStringExtra("JAVA_USED_MEM") : null;
        runningInfo.threadCount = intent != null ? intent.getStringExtra("THREAD") : null;
        runningInfo.fdCount = intent != null ? intent.getStringExtra("FD") : null;
        runningInfo.vss = intent != null ? intent.getStringExtra("VSS") : null;
        runningInfo.pss = intent != null ? intent.getStringExtra("PSS") : null;
        runningInfo.rss = intent != null ? intent.getStringExtra("RSS") : null;
        runningInfo.sdkInt = intent != null ? intent.getStringExtra("SDK") : null;
        runningInfo.manufacture = intent != null ? intent.getStringExtra("MANUFACTURE") : null;
        runningInfo.buildModel = intent != null ? intent.getStringExtra("MODEL") : null;
        runningInfo.usageSeconds = intent != null ? intent.getStringExtra("USAGE_TIME") : null;
        runningInfo.currentPage = intent != null ? intent.getStringExtra("CURRENT_PAGE") : null;
        runningInfo.nowTime = intent != null ? intent.getStringExtra("TIME") : null;
        runningInfo.deviceMemTotal = intent != null ? intent.getStringExtra("DEVICE_MAX_MEM") : null;
        runningInfo.deviceMemAvaliable = intent != null ? intent.getStringExtra("DEVICE_AVA_MEM") : null;
        runningInfo.dumpReason = intent != null ? intent.getStringExtra("REASON") : null;
        MonitorLog.i(TAG, "handle Intent, fdCount:" + runningInfo.fdCount + " pss:" + runningInfo.pss + " rss:" + runningInfo.rss + " vss:" + runningInfo.vss + " threadCount:" + runningInfo.threadCount);
        File fileCreateDumpFile = OOMFileManager.createDumpFile(OOMFileManager.getFdDumpDir());
        if (!fileCreateDumpFile.exists()) {
            fileCreateDumpFile = null;
        }
        runningInfo.fdList = fileCreateDumpFile != null ? थछबॼ.ओथऱछ(fileCreateDumpFile) : null;
        File fileCreateDumpFile2 = OOMFileManager.createDumpFile(OOMFileManager.getThreadDumpDir());
        if (!fileCreateDumpFile2.exists()) {
            fileCreateDumpFile2 = null;
        }
        runningInfo.threadList = fileCreateDumpFile2 != null ? थछबॼ.ओथऱछ(fileCreateDumpFile2) : null;
        OOMFileManager.createDumpFile(OOMFileManager.getFdDumpDir()).delete();
        OOMFileManager.createDumpFile(OOMFileManager.getThreadDumpDir()).delete();
        heapReport.runningInfo = runningInfo;
    }

    private final void fillJsonFile(String str) {
        String str2 = new C٠٢٣٣().m٤٦٤(this.mLeakModel);
        if (str != null) {
            try {
                File file = new File(str);
                Intrinsics.ञड़ख़ॡ(str2);
                थछबॼ.ञड़ख़ॡ(file, str2);
            } catch (IOException e) {
                e.printStackTrace();
                MonitorLog.i(OOM_ANALYSIS_TAG, "JSON write exception: " + str2, true);
                return;
            }
        }
        MonitorLog.i(OOM_ANALYSIS_TAG, "JSON write success: " + str2);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:58:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:86:0x03b8  */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x01f4, please report this as an issue */
    private final void filterLeakingObjects() {
        Pair pair;
        जवसझ r28;
        जवसझ r5;
        जवसझ r6;
        ObjectCounter objectCounterUpdateClassObjectCounterMap;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = "filterLeakingObjects " + Thread.currentThread();
        String str2 = TAG;
        MonitorLog.i(TAG, str);
        वऍइॷ r3 = this.mHeapGraph;
        String str3 = "mHeapGraph";
        if (r3 == null) {
            Intrinsics.थछबॼ("mHeapGraph");
            throw null;
        }
        String str4 = ACTIVITY_CLASS_NAME;
        जवसझ r4 = r3.ॿशऔठ(ACTIVITY_CLASS_NAME);
        वऍइॷ r8 = this.mHeapGraph;
        if (r8 == null) {
            Intrinsics.थछबॼ("mHeapGraph");
            throw null;
        }
        जवसझ r9 = r8.ॿशऔठ(ANDROIDX_FRAGMENT_CLASS_NAME);
        if (r9 == null) {
            वऍइॷ r10 = this.mHeapGraph;
            if (r10 == null) {
                Intrinsics.थछबॼ("mHeapGraph");
                throw null;
            }
            r9 = r10.ॿशऔठ(NATIVE_FRAGMENT_CLASS_NAME);
            if (r9 == null) {
                वऍइॷ r11 = this.mHeapGraph;
                if (r11 == null) {
                    Intrinsics.थछबॼ("mHeapGraph");
                    throw null;
                }
                r9 = r11.ॿशऔठ(SUPPORT_FRAGMENT_CLASS_NAME);
            }
        }
        वऍइॷ r12 = this.mHeapGraph;
        if (r12 == null) {
            Intrinsics.थछबॼ("mHeapGraph");
            throw null;
        }
        String str5 = BITMAP_CLASS_NAME;
        जवसझ r13 = r12.ॿशऔठ(BITMAP_CLASS_NAME);
        वऍइॷ r14 = this.mHeapGraph;
        if (r14 == null) {
            Intrinsics.थछबॼ("mHeapGraph");
            throw null;
        }
        जवसझ r15 = r14.ॿशऔठ(NATIVE_ALLOCATION_CLASS_NAME);
        वऍइॷ r16 = this.mHeapGraph;
        if (r16 == null) {
            Intrinsics.थछबॼ("mHeapGraph");
            throw null;
        }
        जवसझ r17 = r16.ॿशऔठ(NATIVE_ALLOCATION_CLEANER_THUNK_CLASS_NAME);
        वऍइॷ r18 = this.mHeapGraph;
        if (r18 == null) {
            Intrinsics.थछबॼ("mHeapGraph");
            throw null;
        }
        जवसझ r19 = r18.ॿशऔठ(WINDOW_CLASS_NAME);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        वऍइॷ r7 = this.mHeapGraph;
        if (r7 == null) {
            Intrinsics.थछबॼ("mHeapGraph");
            throw null;
        }
        ढऒॶख़ r20 = r7.ॠज़तठ();
        Iterator it = r20.ओथऱछ.iterator();
        while (true) {
            it = it;
            if (!it.hasNext()) {
                break;
            }
            str3 = str3;
            जवसझ r23 = r19;
            ऎॵवत r21 = (ऎॵवत) r20.षग़य़ख.invoke(it.next());
            r20 = r20;
            if (फऄईॺ.ओथऱछ.contains(r21.ॿशऔठ())) {
                it = it;
                str3 = str3;
                r19 = r23;
                r20 = r20;
            } else {
                जवसझ r25 = r17;
                long j = r21.ञड़ख़ॡ.रझॵऋ;
                if (linkedHashMap.get(Long.valueOf(j)) != null) {
                    Object obj = linkedHashMap.get(Long.valueOf(j));
                    Intrinsics.ञड़ख़ॡ(obj);
                    pair = (Pair) obj;
                } else {
                    List list = छऎएध.ळउॷठ(r21.रझॵऋ().ईॽॺड());
                    जवसझ r110 = (जवसझ) CollectionsKt.सग़मब(list.size() - 2, list);
                    long j2 = r110 != null ? r110.ॺलऎऑ : 0L;
                    जवसझ r22 = (जवसझ) CollectionsKt.सग़मब(list.size() - 5, list);
                    pair = new Pair(Long.valueOf(j2), Long.valueOf(r22 != null ? r22.ॺलऎऑ : 0L));
                    linkedHashMap.put(Long.valueOf(j), pair);
                }
                long jLongValue = ((Number) pair.component1()).longValue();
                long jLongValue2 = ((Number) pair.component2()).longValue();
                String str6 = str4;
                long j3 = r21.ॺलऎऑ;
                if (r4 == null || r4.ॺलऎऑ != jLongValue2) {
                    r28 = r4;
                    boolean z = false;
                    if (r9 == null || r9.ॺलऎऑ != jLongValue) {
                        if (r13 == null || r13.ॺलऎऑ != jLongValue) {
                            str2 = str2;
                            str5 = str5;
                            जवसझ r24 = r15;
                            if (r15 == 0 || r24.ॺलऎऑ != jLongValue) {
                                r5 = r25;
                                if (r25 == null || r5.ॺलऎऑ != jLongValue) {
                                    r6 = r23;
                                    if (r23 != null && r6.ॺलऎऑ == jLongValue) {
                                    }
                                    r15 = r24;
                                    r17 = r5;
                                    r19 = r6;
                                } else {
                                    r6 = r23;
                                }
                            } else {
                                r6 = r23;
                                r5 = r25;
                            }
                            updateClassObjectCounterMap(linkedHashMap2, j, false);
                            r15 = r24;
                            r17 = r5;
                            r19 = r6;
                        } else {
                            घॻऎॠ r26 = r21.इॡॵग(str5, "mWidth");
                            घॻऎॠ r111 = r21.इॡॵग(str5, "mHeight");
                            Intrinsics.ञड़ख़ॡ(r26);
                            Integer num = r26.ञड़ख़ॡ.षग़य़ख();
                            Intrinsics.ञड़ख़ॡ(num);
                            int iIntValue = num.intValue();
                            Intrinsics.ञड़ख़ॡ(r111);
                            Integer num2 = r111.ञड़ख़ॡ.षग़य़ख();
                            Intrinsics.ञड़ख़ॡ(num2);
                            int iIntValue2 = num2.intValue();
                            int i = iIntValue * iIntValue2;
                            if (i >= DEFAULT_BIG_BITMAP) {
                                ObjectCounter objectCounterUpdateClassObjectCounterMap2 = updateClassObjectCounterMap(linkedHashMap2, j, true);
                                MonitorLog.e(str2, "suspect leak! bitmap name: " + r21.ॿशऔठ() + " width: " + iIntValue + " height:" + iIntValue2);
                                if (objectCounterUpdateClassObjectCounterMap2.getLeakCnt() <= 45) {
                                    str5 = str5;
                                    this.mLeakingObjectIds.add(Long.valueOf(j3));
                                    this.mLeakReasonTable.put(Long.valueOf(j3), "Bitmap Size Over Threshold, " + iIntValue + 'x' + iIntValue2);
                                    MonitorLog.i(OOM_ANALYSIS_TAG, r21.ॿशऔठ() + " objectId:" + j3);
                                    HeapReport.LeakObject leakObject = new HeapReport.LeakObject();
                                    leakObject.className = r21.ॿशऔठ();
                                    leakObject.size = String.valueOf(i);
                                    leakObject.extDetail = iIntValue + " x " + iIntValue2;
                                    leakObject.objectId = String.valueOf(j3 & 4294967295L);
                                    this.mLeakModel.leakObjects.add(leakObject);
                                } else {
                                    str5 = str5;
                                    str5 = str5;
                                }
                            } else {
                                str5 = str5;
                                str5 = str5;
                            }
                            r19 = r23;
                            r17 = r25;
                            r15 = r15;
                        }
                        r4 = r28;
                        r9 = r9;
                        str2 = str2;
                    } else {
                        घॻऎॠ r112 = r21.इॡॵग(r9.रझॵऋ(), FRAGMENT_MANAGER_FIELD_NAME);
                        if (r112 != null && r112.ञड़ख़ॡ.इॡॵग() == null) {
                            घॻऎॠ r113 = r21.इॡॵग(r9.रझॵऋ(), FRAGMENT_MCALLED_FIELD_NAME);
                            if (r113 != null) {
                                Boolean bool = r113.ञड़ख़ॡ.ओथऱछ();
                                Intrinsics.ञड़ख़ॡ(bool);
                                if (bool.booleanValue()) {
                                    z = true;
                                }
                            }
                            ObjectCounter objectCounterUpdateClassObjectCounterMap3 = updateClassObjectCounterMap(linkedHashMap2, j, z);
                            MonitorLog.i(str2, "fragment name:" + r21.ॿशऔठ() + " isLeak:" + z);
                            if (objectCounterUpdateClassObjectCounterMap3.getLeakCnt() <= 45 && z) {
                                this.mLeakingObjectIds.add(Long.valueOf(j3));
                                this.mLeakReasonTable.put(Long.valueOf(j3), "Fragment Leak");
                                MonitorLog.i(OOM_ANALYSIS_TAG, r21.ॿशऔठ() + " objectId:" + j3);
                            }
                        }
                    }
                    str4 = str6;
                } else {
                    घॻऎॠ r114 = r21.इॡॵग(str6, DESTROYED_FIELD_NAME);
                    Intrinsics.ञड़ख़ॡ(r114);
                    r28 = r4;
                    घॻऎॠ r27 = r21.इॡॵग(str6, FINISHED_FIELD_NAME);
                    Intrinsics.ञड़ख़ॡ(r27);
                    ॵडवऎ r115 = r114.ञड़ख़ॡ;
                    Boolean bool2 = r115.ओथऱछ();
                    Intrinsics.ञड़ख़ॡ(bool2);
                    boolean zBooleanValue = bool2.booleanValue();
                    ॵडवऎ r29 = r27.ञड़ख़ॡ;
                    if (zBooleanValue) {
                        objectCounterUpdateClassObjectCounterMap = updateClassObjectCounterMap(linkedHashMap2, j, true);
                        StringBuilder sb = new StringBuilder("activity name : ");
                        sb.append(r21.ॿशऔठ());
                        sb.append(" mDestroyed:");
                        sb.append(r115.ओथऱछ());
                        sb.append(" mFinished:");
                        sb.append(r29.ओथऱछ());
                        sb.append(" objectId:");
                        str6 = str6;
                        sb.append(j3 & 4294967295L);
                        MonitorLog.i(str2, sb.toString());
                        if (objectCounterUpdateClassObjectCounterMap.getLeakCnt() <= 45) {
                            this.mLeakingObjectIds.add(Long.valueOf(j3));
                            this.mLeakReasonTable.put(Long.valueOf(j3), "Activity Leak");
                            MonitorLog.i(OOM_ANALYSIS_TAG, r21.ॿशऔठ() + " objectId:" + j3);
                        }
                    } else {
                        Boolean bool3 = r29.ओथऱछ();
                        Intrinsics.ञड़ख़ॡ(bool3);
                        if (bool3.booleanValue()) {
                            objectCounterUpdateClassObjectCounterMap = updateClassObjectCounterMap(linkedHashMap2, j, true);
                            StringBuilder sb2 = new StringBuilder("activity name : ");
                            sb2.append(r21.ॿशऔठ());
                            sb2.append(" mDestroyed:");
                            sb2.append(r115.ओथऱछ());
                            sb2.append(" mFinished:");
                            sb2.append(r29.ओथऱछ());
                            sb2.append(" objectId:");
                            str6 = str6;
                            sb2.append(j3 & 4294967295L);
                            MonitorLog.i(str2, sb2.toString());
                            if (objectCounterUpdateClassObjectCounterMap.getLeakCnt() <= 45) {
                                this.mLeakingObjectIds.add(Long.valueOf(j3));
                                this.mLeakReasonTable.put(Long.valueOf(j3), "Activity Leak");
                                MonitorLog.i(OOM_ANALYSIS_TAG, r21.ॿशऔठ() + " objectId:" + j3);
                            }
                        } else {
                            str6 = str6;
                        }
                    }
                }
                it = it;
                str3 = str3;
                r19 = r23;
                r20 = r20;
                r17 = r25;
                str5 = str5;
                r15 = r15;
                r4 = r28;
                str4 = str6;
            }
        }
        String str7 = str3;
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            long jLongValue3 = ((Number) entry.getKey()).longValue();
            ObjectCounter objectCounter = (ObjectCounter) entry.getValue();
            HeapReport.ClassInfo classInfo = new HeapReport.ClassInfo();
            वऍइॷ r30 = this.mHeapGraph;
            if (r30 == null) {
                Intrinsics.थछबॼ(str7);
                throw null;
            }
            जवसझ r31 = r30.ओठउख(jLongValue3);
            जवसझ r32 = r31 instanceof जवसझ ? r31 : null;
            classInfo.className = r32 != null ? r32.रझॵऋ() : null;
            classInfo.instanceCount = String.valueOf(objectCounter.getAllCnt());
            MonitorLog.i(OOM_ANALYSIS_TAG, "leakClass.className: " + classInfo.className + " leakClass.objectCount: " + classInfo.instanceCount);
            this.mLeakModel.classInfos.add(classInfo);
        }
        वऍइॷ r33 = this.mHeapGraph;
        if (r33 == null) {
            Intrinsics.थछबॼ(str7);
            throw null;
        }
        वऍइॷ r34 = r33;
        Ref.IntRef intRef = new Ref.IntRef();
        ळउॷठ r35 = r34.ळउॷठ;
        intRef.element = r35.इॡॵग.ईॽॺड + r35.ॺलऎऑ.ईॽॺड + r35.ईॽॺड.ईॽॺड;
        ढऒॶख़ r36 = छऎएध.ॿशऔठ(छऎएध.ॿशऔठ(r35.रझॵऋ.षग़य़ख(), new ॺलऎऑ(r35, 0)), new ठचऴउ(r34, intRef, 2));
        Iterator it2 = r36.ओथऱछ.iterator();
        while (it2.hasNext()) {
            शळफ़ऒ r37 = (शळफ़ऒ) r36.षग़य़ख.invoke(it2.next());
            int i2 = (int) r37.ञड़ख़ॡ.रझॵऋ;
            if (i2 >= 262144) {
                String str8 = r37.इॡॵग();
                String string = PrimitiveType.values()[r37.ञड़ख़ॡ.ॿशऔठ].toString();
                StringBuilder sb3 = इॡॵग.ॿऋओह(i2, "uspect leak! primitive arrayName:", str8, " size:", " typeName:");
                sb3.append(string);
                sb3.append(", objectId:");
                long j4 = r37.ॺलऎऑ;
                long j5 = j4 & 4294967295L;
                sb3.append(j5);
                sb3.append(", toString:");
                sb3.append(r37);
                MonitorLog.e(OOM_ANALYSIS_TAG, sb3.toString());
                this.mLeakingObjectIds.add(Long.valueOf(j4));
                this.mLeakReasonTable.put(Long.valueOf(j4), "Primitive Array Size Over Threshold, " + i2);
                HeapReport.LeakObject leakObject2 = new HeapReport.LeakObject();
                leakObject2.className = str8;
                leakObject2.size = String.valueOf(i2);
                leakObject2.objectId = String.valueOf(j5);
                this.mLeakModel.leakObjects.add(leakObject2);
            }
        }
        वऍइॷ r38 = this.mHeapGraph;
        if (r38 == null) {
            Intrinsics.थछबॼ(str7);
            throw null;
        }
        वऍइॷ r39 = r38;
        Ref.IntRef intRef2 = new Ref.IntRef();
        ळउॷठ r40 = r39.ळउॷठ;
        intRef2.element = r40.इॡॵग.ईॽॺड + r40.ॺलऎऑ.ईॽॺड;
        ढऒॶख़ r41 = छऎएध.ॿशऔठ(छऎएध.ॿशऔठ(r40.ईॽॺड.षग़य़ख(), new ॺलऎऑ(r40, 2)), new ठचऴउ(r39, intRef2, 0));
        Iterator it3 = r41.ओथऱछ.iterator();
        while (it3.hasNext()) {
            ॵॺपॷ r42 = (ॵॺपॷ) r41.षग़य़ख.invoke(it3.next());
            int i3 = (int) r42.ञड़ख़ॡ.ॿशऔठ;
            if (i3 >= 262144) {
                String str9 = r42.इॡॵग();
                StringBuilder sb4 = इॡॵग.ड़ॴतॿ("object arrayName:", str9, " objectId:");
                long j6 = r42.ॺलऎऑ;
                sb4.append(j6);
                MonitorLog.i(OOM_ANALYSIS_TAG, sb4.toString());
                this.mLeakingObjectIds.add(Long.valueOf(j6));
                HeapReport.LeakObject leakObject3 = new HeapReport.LeakObject();
                leakObject3.className = str9;
                leakObject3.size = String.valueOf(i3);
                leakObject3.objectId = String.valueOf(j6 & 4294967295L);
                this.mLeakModel.leakObjects.add(leakObject3);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        HeapReport.RunningInfo runningInfo = this.mLeakModel.runningInfo;
        if (runningInfo != null) {
            runningInfo.filterInstanceTime = String.valueOf((jCurrentTimeMillis2 - jCurrentTimeMillis) / FileSizeUnit.ACCURATE_KB);
        }
        MonitorLog.i(OOM_ANALYSIS_TAG, "filterLeakingObjects time:" + (((jCurrentTimeMillis2 - jCurrentTimeMillis) * 1.0f) / FileSizeUnit.ACCURATE_KB));
    }

    private final void findPathsToGcRoot() {
        long j;
        String str;
        String str2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ञठऐॻ r3 = new ञठऐॻ(new C٠٠١٣(this, 9));
        ऌझअच r5 = this.mHeapGraph;
        if (r5 == null) {
            Intrinsics.थछबॼ("mHeapGraph");
            throw null;
        }
        AndroidReferenceMatchers.Companion.getClass();
        EnumSet enumSetAllOf = EnumSet.allOf(AndroidReferenceMatchers.class);
        Intrinsics.checkNotNullExpressionValue(enumSetAllOf, "allOf(...)");
        पखऊय r4 = r3.ॺलऎऑ(new ओथऱछ(r5, ॺटॸऎ.ओथऱछ(enumSetAllOf), new ArrayList()), this.mLeakingObjectIds);
        MonitorLog.i(OOM_ANALYSIS_TAG, "---------------------------Application Leak---------------------------------------");
        StringBuilder sb = new StringBuilder("ApplicationLeak size:");
        List list = r4.ओथऱछ;
        sb.append(list.size());
        MonitorLog.i(OOM_ANALYSIS_TAG, sb.toString());
        Iterator it = list.iterator();
        while (true) {
            j = jCurrentTimeMillis;
            if (!it.hasNext()) {
                break;
            }
            ApplicationLeak applicationLeak = (ApplicationLeak) it.next();
            Iterator it2 = it;
            MonitorLog.i(OOM_ANALYSIS_TAG, "shortDescription:" + applicationLeak.getShortDescription() + ", signature:" + applicationLeak.getSignature() + " same leak size:" + applicationLeak.getLeakTraces().size());
            LeakTrace leakTrace = (LeakTrace) applicationLeak.getLeakTraces().get(0);
            LeakTrace.GcRootType gcRootTypeComponent1 = leakTrace.component1();
            List listComponent2 = leakTrace.component2();
            LeakTraceObject leakTraceObjectComponent3 = leakTrace.component3();
            पखऊय r22 = r4;
            String description = gcRootTypeComponent1.getDescription();
            String str3 = "[";
            String str4 = ", declaredClassName:";
            String[] strArr = (String[]) leakTraceObjectComponent3.getLabels().toArray(new String[0]);
            leakTraceObjectComponent3.setLeakingStatusReason(String.valueOf(this.mLeakReasonTable.get(Long.valueOf(leakTraceObjectComponent3.getObjectId()))));
            StringBuilder sb2 = new StringBuilder("GC Root:");
            sb2.append(description);
            sb2.append(", leakObjClazz:");
            sb2.append(leakTraceObjectComponent3.getClassName());
            sb2.append(", leakObjType:");
            sb2.append(leakTraceObjectComponent3.getTypeName());
            sb2.append(", labels:");
            String string = Arrays.toString(strArr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb2.append(string);
            sb2.append(", leaking reason:");
            sb2.append(leakTraceObjectComponent3.getLeakingStatusReason());
            sb2.append(", leaking obj:");
            sb2.append(leakTraceObjectComponent3.getObjectId() & 4294967295L);
            MonitorLog.i(OOM_ANALYSIS_TAG, sb2.toString());
            HeapReport.GCPath gCPath = new HeapReport.GCPath();
            gCPath.instanceCount = Integer.valueOf(applicationLeak.getLeakTraces().size());
            gCPath.leakReason = leakTraceObjectComponent3.getLeakingStatusReason();
            gCPath.gcRoot = description;
            gCPath.signature = applicationLeak.getSignature();
            this.mLeakModel.gcPaths.add(gCPath);
            Iterator it3 = listComponent2.iterator();
            while (it3.hasNext()) {
                LeakTraceReference leakTraceReference = (LeakTraceReference) it3.next();
                String referenceName = leakTraceReference.getReferenceName();
                String className = leakTraceReference.getOriginObject().getClassName();
                String referenceDisplayName = leakTraceReference.getReferenceDisplayName();
                String referenceGenericName = leakTraceReference.getReferenceGenericName();
                String string2 = leakTraceReference.getReferenceType().toString();
                String owningClassName = leakTraceReference.getOwningClassName();
                StringBuilder sb3 = इॡॵग.सग़मब("clazz:", className, ", referenceName:", referenceName, ", referenceDisplayName:");
                तचएग.षग़य़ख.फ़घझओ(sb3, referenceDisplayName, ", referenceGenericName:", referenceGenericName, ", referenceType:");
                sb3.append(string2);
                String str5 = str4;
                sb3.append(str5);
                sb3.append(owningClassName);
                MonitorLog.i(OOM_ANALYSIS_TAG, sb3.toString());
                HeapReport.GCPath.PathItem pathItem = new HeapReport.GCPath.PathItem();
                Iterator it4 = it3;
                LeakTraceObject leakTraceObject = leakTraceObjectComponent3;
                String str6 = str3;
                if (!ङऎअइ.छऎएध(referenceDisplayName, str6, false)) {
                    className = className + '.' + referenceDisplayName;
                }
                pathItem.reference = className;
                pathItem.referenceType = string2;
                pathItem.declaredClass = owningClassName;
                gCPath.path.add(pathItem);
                str3 = str6;
                str4 = str5;
                it3 = it4;
                leakTraceObjectComponent3 = leakTraceObject;
            }
            LeakTraceObject leakTraceObject2 = leakTraceObjectComponent3;
            List<HeapReport.GCPath.PathItem> list2 = gCPath.path;
            HeapReport.GCPath.PathItem pathItem2 = new HeapReport.GCPath.PathItem();
            pathItem2.reference = leakTraceObject2.getClassName();
            pathItem2.referenceType = leakTraceObject2.getTypeName();
            list2.add(pathItem2);
            jCurrentTimeMillis = j;
            it = it2;
            r4 = r22;
        }
        MonitorLog.i(OOM_ANALYSIS_TAG, "=======================================================================");
        MonitorLog.i(OOM_ANALYSIS_TAG, "----------------------------Library Leak--------------------------------------");
        StringBuilder sb4 = new StringBuilder("LibraryLeak size:");
        List list3 = r4.षग़य़ख;
        sb4.append(list3.size());
        MonitorLog.i(OOM_ANALYSIS_TAG, sb4.toString());
        Iterator it5 = list3.iterator();
        if (it5.hasNext()) {
            LibraryLeak libraryLeak = (LibraryLeak) it5.next();
            MonitorLog.i(OOM_ANALYSIS_TAG, "description:" + libraryLeak.getDescription() + ", shortDescription:" + libraryLeak.getShortDescription() + ", pattern:" + libraryLeak.getPattern());
            LeakTrace leakTrace2 = (LeakTrace) libraryLeak.getLeakTraces().get(0);
            LeakTrace.GcRootType gcRootTypeComponent2 = leakTrace2.component1();
            List listComponent3 = leakTrace2.component2();
            LeakTraceObject leakTraceObjectComponent4 = leakTrace2.component3();
            String description2 = gcRootTypeComponent2.getDescription();
            String str7 = "[";
            String str8 = ", declaredClassName:";
            String[] strArr2 = (String[]) leakTraceObjectComponent4.getLabels().toArray(new String[0]);
            leakTraceObjectComponent4.setLeakingStatusReason(String.valueOf(this.mLeakReasonTable.get(Long.valueOf(leakTraceObjectComponent4.getObjectId()))));
            StringBuilder sb5 = new StringBuilder("GC Root:");
            sb5.append(description2);
            sb5.append(", leakClazz:");
            sb5.append(leakTraceObjectComponent4.getClassName());
            sb5.append(", labels:");
            String string3 = Arrays.toString(strArr2);
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            sb5.append(string3);
            sb5.append(", leaking reason:");
            sb5.append(leakTraceObjectComponent4.getLeakingStatusReason());
            MonitorLog.i(OOM_ANALYSIS_TAG, sb5.toString());
            HeapReport.GCPath gCPath2 = new HeapReport.GCPath();
            gCPath2.instanceCount = Integer.valueOf(libraryLeak.getLeakTraces().size());
            gCPath2.leakReason = leakTraceObjectComponent4.getLeakingStatusReason();
            gCPath2.signature = libraryLeak.getSignature();
            gCPath2.gcRoot = description2;
            this.mLeakModel.gcPaths.add(gCPath2);
            Iterator it6 = listComponent3.iterator();
            while (it6.hasNext()) {
                LeakTraceReference leakTraceReference2 = (LeakTraceReference) it6.next();
                String className2 = leakTraceReference2.getOriginObject().getClassName();
                String referenceName2 = leakTraceReference2.getReferenceName();
                String referenceDisplayName2 = leakTraceReference2.getReferenceDisplayName();
                String referenceGenericName2 = leakTraceReference2.getReferenceGenericName();
                String string4 = leakTraceReference2.getReferenceType().toString();
                String owningClassName2 = leakTraceReference2.getOwningClassName();
                StringBuilder sb6 = इॡॵग.सग़मब("clazz:", className2, ", referenceName:", referenceName2, ", referenceDisplayName:");
                तचएग.षग़य़ख.फ़घझओ(sb6, referenceDisplayName2, ", referenceGenericName:", referenceGenericName2, ", referenceType:");
                sb6.append(string4);
                String str9 = str8;
                sb6.append(str9);
                sb6.append(owningClassName2);
                MonitorLog.i(OOM_ANALYSIS_TAG, sb6.toString());
                HeapReport.GCPath.PathItem pathItem3 = new HeapReport.GCPath.PathItem();
                Iterator it7 = it6;
                LeakTraceObject leakTraceObject3 = leakTraceObjectComponent4;
                String str10 = str7;
                if (ङऎअइ.छऎएध(referenceDisplayName2, str10, false)) {
                    str2 = className2;
                } else {
                    str2 = className2 + '.' + referenceDisplayName2;
                }
                pathItem3.reference = str2;
                pathItem3.referenceType = string4;
                pathItem3.declaredClass = owningClassName2;
                gCPath2.path.add(pathItem3);
                str7 = str10;
                str8 = str9;
                leakTraceObjectComponent4 = leakTraceObject3;
                it6 = it7;
            }
            LeakTraceObject leakTraceObject4 = leakTraceObjectComponent4;
            List<HeapReport.GCPath.PathItem> list4 = gCPath2.path;
            HeapReport.GCPath.PathItem pathItem4 = new HeapReport.GCPath.PathItem();
            pathItem4.reference = leakTraceObject4.getClassName();
            pathItem4.referenceType = leakTraceObject4.getTypeName();
            list4.add(pathItem4);
            str = "=======================================================================";
        } else {
            str = "=======================================================================";
        }
        MonitorLog.i(OOM_ANALYSIS_TAG, str);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        HeapReport.RunningInfo runningInfo = this.mLeakModel.runningInfo;
        Intrinsics.ञड़ख़ॡ(runningInfo);
        float f = (jCurrentTimeMillis2 - j) / FileSizeUnit.ACCURATE_KB;
        runningInfo.findGCPathTime = String.valueOf(f);
        MonitorLog.i(OOM_ANALYSIS_TAG, "findPathsToGcRoot cost time: " + f);
    }

    public static final void findPathsToGcRoot$lambda$16(HeapAnalysisService heapAnalysisService, OnAnalysisProgressListener.Step step) {
        Intrinsics.checkNotNullParameter(step, "step");
        MonitorLog.i(TAG, "step:" + step.name() + ", leaking obj size:" + heapAnalysisService.mLeakingObjectIds.size());
    }

    private final ObjectCounter updateClassObjectCounterMap(Map<Long, ObjectCounter> map, long j, boolean z) {
        ObjectCounter objectCounter = (ObjectCounter) map.get(Long.valueOf(j));
        if (objectCounter == null) {
            objectCounter = new ObjectCounter();
            map.put(Long.valueOf(j), objectCounter);
        }
        objectCounter.setAllCnt(objectCounter.getAllCnt() + 1);
        if (z) {
            objectCounter.setLeakCnt(objectCounter.getLeakCnt() + 1);
        }
        return objectCounter;
    }

    public void onCreate() {
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        MonitorManager.ensureCommonConfig(application);
        super.onCreate();
    }

    public void onHandleIntent(Intent intent) {
        Object obj;
        Object obj2;
        Object obj3;
        ResultReceiver resultReceiver = intent != null ? (ResultReceiver) intent.getParcelableExtra("RESULT_RECEIVER") : null;
        String stringExtra = intent != null ? intent.getStringExtra("HPROF_FILE") : null;
        String stringExtra2 = intent != null ? intent.getStringExtra("JSON_FILE") : null;
        OOMFileManager.init(intent != null ? intent.getStringExtra("ROOT_PATH") : null);
        try {
            छकवध r4 = Result.Companion;
            buildIndex(stringExtra);
            obj = Result.constructor-impl(Unit.ओथऱछ);
        } catch (Throwable th) {
            छकवध r5 = Result.Companion;
            obj = Result.constructor-impl(kotlin.थछबॼ.ओथऱछ(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
            MonitorLog.e(OOM_ANALYSIS_EXCEPTION_TAG, "build index exception " + th2.getMessage(), true);
            if (resultReceiver != null) {
                resultReceiver.send(1002, (Bundle) null);
                return;
            }
            return;
        }
        buildJson(intent);
        try {
            filterLeakingObjects();
            obj2 = Result.constructor-impl(Unit.ओथऱछ);
        } catch (Throwable th3) {
            छकवध r2 = Result.Companion;
            obj2 = Result.constructor-impl(kotlin.थछबॼ.ओथऱछ(th3));
        }
        Throwable th4 = Result.exceptionOrNull-impl(obj2);
        if (th4 != null) {
            MonitorLog.i(OOM_ANALYSIS_EXCEPTION_TAG, "find leak objects exception " + th4.getMessage(), true);
            if (resultReceiver != null) {
                resultReceiver.send(1002, (Bundle) null);
                return;
            }
            return;
        }
        try {
            findPathsToGcRoot();
            obj3 = Result.constructor-impl(Unit.ओथऱछ);
        } catch (Throwable th5) {
            छकवध r3 = Result.Companion;
            obj3 = Result.constructor-impl(kotlin.थछबॼ.ओथऱछ(th5));
        }
        Throwable th6 = Result.exceptionOrNull-impl(obj3);
        if (th6 == null) {
            fillJsonFile(stringExtra2);
            if (resultReceiver != null) {
                resultReceiver.send(1001, (Bundle) null);
            }
            System.exit(0);
            return;
        }
        th6.printStackTrace();
        MonitorLog.i(OOM_ANALYSIS_EXCEPTION_TAG, "find gc path exception " + th6.getMessage(), true);
        if (resultReceiver != null) {
            resultReceiver.send(1002, (Bundle) null);
        }
    }
}