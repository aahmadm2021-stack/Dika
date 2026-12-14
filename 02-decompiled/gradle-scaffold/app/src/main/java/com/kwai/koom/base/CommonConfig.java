package com.kwai.koom.base;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Handler;
import com.dika.mobile.room.dialog.ईॽॺड;
import com.dika.mobile.ui.me.user.activity.जरॽऎ;
import com.kwai.koom.base.loop.LoopThread;
import com.netease.nimlib.abtest.AbstractC٠٤٥٨;
import java.io.File;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.छकवध;
import kotlin.थछबॼ;

@Metadata
public final class CommonConfig {
    private final Application application;
    private final boolean debugMode;
    private final Function0<ExecutorService> executorServiceInvoker;
    private final Function1<String, Unit> loadSoInvoker;
    private final Log log;
    private final Logger logger;
    private final Function0<Handler> loopHandlerInvoker;
    private final Function1<String, File> rootFileInvoker;
    private final boolean sdkVersionMatch;
    private final Function1<String, SharedPreferences> sharedPreferencesInvoker;
    private final Function1<SharedPreferences, Set<String>> sharedPreferencesKeysInvoker;
    private final Function0<String> versionNameInvoker;

    @Metadata
    public static final class Builder {
        private Application mApplication;
        private boolean mDebugMode = true;
        private Function0<String> mDeviceIdInvoker;
        private Function0<? extends ExecutorService> mExecutorServiceInvoker;
        private Function1<? super String, Unit> mLoadSoInvoker;
        private Log mLog;
        private Logger mLogger;
        private Function0<? extends Handler> mLoopHandlerInvoker;
        private Function1<? super String, ? extends File> mRootFileInvoker;
        private boolean mSdkVersionMatch;
        private Function1<? super String, ? extends SharedPreferences> mSharedPreferencesInvoker;
        private Function1<? super SharedPreferences, ? extends Set<String>> mSharedPreferencesKeysInvoker;
        private Function0<String> mVersionNameInvoker;

        public static final File build$lambda$14(Builder builder, String str) {
            Object obj;
            Intrinsics.checkNotNullParameter(str, "it");
            try {
                छकवध r2 = Result.Companion;
                Application application = builder.mApplication;
                if (application == null) {
                    Intrinsics.थछबॼ("mApplication");
                    throw null;
                }
                obj = Result.constructor-impl(application.getExternalFilesDir(""));
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                File filesDir = (File) obj;
                if (filesDir == null) {
                    Application application2 = builder.mApplication;
                    if (application2 == null) {
                        Intrinsics.थछबॼ("mApplication");
                        throw null;
                    }
                    filesDir = application2.getFilesDir();
                }
                File file = new File(filesDir, AbstractC٠٤٥٨.m١٤٥٣("performance/", str));
                file.mkdirs();
                return file;
            } catch (Throwable th) {
                छकवध r3 = Result.Companion;
                obj = Result.constructor-impl(थछबॼ.ओथऱछ(th));
            }
        }

        public static final SharedPreferences build$lambda$15(Builder builder, String str) {
            Intrinsics.checkNotNullParameter(str, "it");
            Application application = builder.mApplication;
            if (application == null) {
                Intrinsics.थछबॼ("mApplication");
                throw null;
            }
            SharedPreferences sharedPreferences = application.getSharedPreferences("performance", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return sharedPreferences;
        }

        public static final Set build$lambda$16(SharedPreferences sharedPreferences) {
            Intrinsics.checkNotNullParameter(sharedPreferences, "it");
            return sharedPreferences.getAll().keySet();
        }

        public static final Unit build$lambda$17(String str) {
            Intrinsics.checkNotNullParameter(str, "it");
            System.loadLibrary(str);
            return Unit.ओथऱछ;
        }

        public static final Handler build$lambda$18() {
            return LoopThread.INSTANCE.getLOOP_HANDLER$koom_monitor_base_StaticCppRelease();
        }

        public final CommonConfig build() {
            Application application = this.mApplication;
            if (application == null) {
                Intrinsics.थछबॼ("mApplication");
                throw null;
            }
            boolean z = this.mDebugMode;
            boolean z2 = this.mSdkVersionMatch;
            Function0<String> function0 = this.mVersionNameInvoker;
            if (function0 == null) {
                Intrinsics.थछबॼ("mVersionNameInvoker");
                throw null;
            }
            Function1<? super String, ? extends File> function1 = this.mRootFileInvoker;
            if (function1 == null) {
                final int i = 0;
                function1 = new Function1(this) { // from class: com.kwai.koom.base.ओथऱछ

                    public final /* synthetic */ CommonConfig.Builder f١٢٦٨;

                    {
                        this.f١٢٦٨ = this;
                    }

                    public final Object invoke(Object obj) {
                        switch (i) {
                            case 0:
                                return CommonConfig.Builder.build$lambda$14(this.f١٢٦٨, (String) obj);
                            default:
                                return CommonConfig.Builder.build$lambda$15(this.f١٢٦٨, (String) obj);
                        }
                    }
                };
            }
            Function1<? super String, ? extends File> function2 = function1;
            Function1<? super String, ? extends SharedPreferences> function3 = this.mSharedPreferencesInvoker;
            if (function3 == null) {
                final int i2 = 1;
                function3 = new Function1(this) { // from class: com.kwai.koom.base.ओथऱछ

                    public final /* synthetic */ CommonConfig.Builder f١٢٦٨;

                    {
                        this.f١٢٦٨ = this;
                    }

                    public final Object invoke(Object obj) {
                        switch (i2) {
                            case 0:
                                return CommonConfig.Builder.build$lambda$14(this.f١٢٦٨, (String) obj);
                            default:
                                return CommonConfig.Builder.build$lambda$15(this.f١٢٦٨, (String) obj);
                        }
                    }
                };
            }
            Function1<? super String, ? extends SharedPreferences> function4 = function3;
            जरॽऎ r0 = this.mSharedPreferencesKeysInvoker;
            if (r0 == null) {
                r0 = new जरॽऎ(4);
            }
            जरॽऎ r4 = r0;
            Logger logger = this.mLogger;
            if (logger == null) {
                logger = new Logger() { // from class: com.kwai.koom.base.CommonConfig$Builder$build$4
                    @Override // com.kwai.koom.base.Logger
                    public void addCustomStatEvent(String str, String str2, boolean z3) {
                        Logger.DefaultImpls.addCustomStatEvent(this, str, str2, z3);
                    }

                    @Override // com.kwai.koom.base.Logger
                    public void addExceptionEvent(String str, int i3) {
                        Logger.DefaultImpls.addExceptionEvent(this, str, i3);
                    }
                };
            }
            Logger logger2 = logger;
            Log log = this.mLog;
            if (log == null) {
                log = new Log() { // from class: com.kwai.koom.base.CommonConfig$Builder$build$5
                    @Override // com.kwai.koom.base.Log
                    public int d(String str, String str2) {
                        return Log.DefaultImpls.d(this, str, str2);
                    }

                    @Override // com.kwai.koom.base.Log
                    public int e(String str, String str2) {
                        return Log.DefaultImpls.e(this, str, str2);
                    }

                    @Override // com.kwai.koom.base.Log
                    public int i(String str, String str2) {
                        return Log.DefaultImpls.i(this, str, str2);
                    }

                    @Override // com.kwai.koom.base.Log
                    public int v(String str, String str2) {
                        return Log.DefaultImpls.v(this, str, str2);
                    }

                    @Override // com.kwai.koom.base.Log
                    public int w(String str, String str2) {
                        return Log.DefaultImpls.w(this, str, str2);
                    }
                };
            }
            Log log2 = log;
            जरॽऎ r1 = this.mLoadSoInvoker;
            if (r1 == null) {
                r1 = new जरॽऎ(5);
            }
            जरॽऎ r10 = r1;
            Function0<? extends ExecutorService> function5 = this.mExecutorServiceInvoker;
            ईॽॺड r2 = this.mLoopHandlerInvoker;
            if (r2 == null) {
                r2 = new ईॽॺड(14);
            }
            return new CommonConfig(application, function2, function4, r4, z, z2, function0, logger2, log2, r10, function5, r2, null);
        }

        public final Builder setApplication(Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            this.mApplication = application;
            return this;
        }

        public final Builder setDebugMode(boolean z) {
            this.mDebugMode = z;
            return this;
        }

        public final Builder setExecutorServiceInvoker(Function0<? extends ExecutorService> function0) {
            Intrinsics.checkNotNullParameter(function0, "executorServiceInvoker");
            this.mExecutorServiceInvoker = function0;
            return this;
        }

        public final Builder setLoadSoInvoker(Function1<? super String, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "LoadSoInvoker");
            this.mLoadSoInvoker = function1;
            return this;
        }

        public final Builder setLog(Log log) {
            Intrinsics.checkNotNullParameter(log, "log");
            this.mLog = log;
            return this;
        }

        public final Builder setLogger(Logger logger) {
            Intrinsics.checkNotNullParameter(logger, "logger");
            this.mLogger = logger;
            return this;
        }

        public final Builder setLoopHandlerInvoker(Function0<? extends Handler> function0) {
            Intrinsics.checkNotNullParameter(function0, "loopHandlerInvoker");
            this.mLoopHandlerInvoker = function0;
            return this;
        }

        public final Builder setRootFileInvoker(Function1<? super String, ? extends File> function1) {
            Intrinsics.checkNotNullParameter(function1, "rootFileInvoker");
            this.mRootFileInvoker = function1;
            return this;
        }

        public final Builder setSdkVersionMatch(boolean z) {
            this.mSdkVersionMatch = z;
            return this;
        }

        public final Builder setSharedPreferencesInvoker(Function1<? super String, ? extends SharedPreferences> function1) {
            Intrinsics.checkNotNullParameter(function1, "sharedPreferencesInvoker");
            this.mSharedPreferencesInvoker = function1;
            return this;
        }

        public final Builder setSharedPreferencesKeysInvoker(Function1<? super SharedPreferences, ? extends Set<String>> function1) {
            Intrinsics.checkNotNullParameter(function1, "sharedPreferencesKeysInvoker");
            this.mSharedPreferencesKeysInvoker = function1;
            return this;
        }

        public final Builder setVersionNameInvoker(Function0<String> function0) {
            Intrinsics.checkNotNullParameter(function0, "versionNameInvoker");
            this.mVersionNameInvoker = function0;
            return this;
        }
    }

    public /* synthetic */ CommonConfig(Application application, Function1 function1, Function1 function2, Function1 function3, boolean z, boolean z2, Function0 function0, Logger logger, Log log, Function1 function4, Function0 function5, Function0 function6, DefaultConstructorMarker defaultConstructorMarker) {
        this(application, function1, function2, function3, z, z2, function0, logger, log, function4, function5, function6);
    }

    public final Application getApplication() {
        return this.application;
    }

    public final boolean getDebugMode$koom_monitor_base_StaticCppRelease() {
        return this.debugMode;
    }

    public final Function0<ExecutorService> getExecutorServiceInvoker$koom_monitor_base_StaticCppRelease() {
        return this.executorServiceInvoker;
    }

    public final Function1<String, Unit> getLoadSoInvoker$koom_monitor_base_StaticCppRelease() {
        return this.loadSoInvoker;
    }

    public final Log getLog$koom_monitor_base_StaticCppRelease() {
        return this.log;
    }

    public final Logger getLogger$koom_monitor_base_StaticCppRelease() {
        return this.logger;
    }

    public final Function0<Handler> getLoopHandlerInvoker$koom_monitor_base_StaticCppRelease() {
        return this.loopHandlerInvoker;
    }

    public final Function1<String, File> getRootFileInvoker() {
        return this.rootFileInvoker;
    }

    public final boolean getSdkVersionMatch$koom_monitor_base_StaticCppRelease() {
        return this.sdkVersionMatch;
    }

    public final Function1<String, SharedPreferences> getSharedPreferencesInvoker() {
        return this.sharedPreferencesInvoker;
    }

    public final Function1<SharedPreferences, Set<String>> getSharedPreferencesKeysInvoker() {
        return this.sharedPreferencesKeysInvoker;
    }

    public final Function0<String> getVersionNameInvoker$koom_monitor_base_StaticCppRelease() {
        return this.versionNameInvoker;
    }

    private CommonConfig(Application application, Function1<? super String, ? extends File> function1, Function1<? super String, ? extends SharedPreferences> function2, Function1<? super SharedPreferences, ? extends Set<String>> function3, boolean z, boolean z2, Function0<String> function0, Logger logger, Log log, Function1<? super String, Unit> function4, Function0<? extends ExecutorService> function5, Function0<? extends Handler> function6) {
        this.application = application;
        this.rootFileInvoker = function1;
        this.sharedPreferencesInvoker = function2;
        this.sharedPreferencesKeysInvoker = function3;
        this.debugMode = z;
        this.sdkVersionMatch = z2;
        this.versionNameInvoker = function0;
        this.logger = logger;
        this.log = log;
        this.loadSoInvoker = function4;
        this.executorServiceInvoker = function5;
        this.loopHandlerInvoker = function6;
    }
}