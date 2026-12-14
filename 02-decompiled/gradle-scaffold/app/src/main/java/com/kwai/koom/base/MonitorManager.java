package com.kwai.koom.base;

import android.app.Application;
import android.os.Build;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ङऎअइ;
import androidx.lifecycle.ठशऄढ़;
import androidx.lifecycle.मऔॵॸ;
import androidx.room.coroutines.इॡॵग;
import com.netease.nimlib.session.MsgDBHelperConstants;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.छकवध;
import kotlin.थछबॼ;
import org.json.JSONObject;

@Metadata
public final class MonitorManager {
    public static final MonitorManager INSTANCE = new MonitorManager();
    private static final ConcurrentHashMap<Class<?>, Monitor<?>> MONITOR_MAP = new ConcurrentHashMap<>();
    public static CommonConfig commonConfig;

    private MonitorManager() {
    }

    public static final <M extends MonitorConfig<?>> MonitorManager addMonitorConfig(M m) throws UnsupportedOperationException, RuntimeException {
        Monitor monitor;
        Intrinsics.checkNotNullParameter(m, MsgDBHelperConstants.MSG_HISTORY_COLUMN_CONFIG);
        MonitorManager monitorManager = INSTANCE;
        Type genericSuperclass = m.getClass().getGenericSuperclass();
        while (genericSuperclass instanceof Class) {
            genericSuperclass = ((Class) genericSuperclass).getGenericSuperclass();
        }
        if (!(genericSuperclass instanceof ParameterizedType)) {
            throw new RuntimeException("config must be parameterized");
        }
        Class cls = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
        Intrinsics.ॺलऎऑ(cls, "null cannot be cast to non-null type java.lang.Class<com.kwai.koom.base.Monitor<M of com.kwai.koom.base.MonitorManager.addMonitorConfig>>");
        Class cls2 = cls;
        if (!MONITOR_MAP.containsKey(cls2)) {
            try {
                Object obj = cls2.getDeclaredField("INSTANCE").get((Object) null);
                Intrinsics.ॺलऎऑ(obj, "null cannot be cast to non-null type com.kwai.koom.base.Monitor<M of com.kwai.koom.base.MonitorManager.addMonitorConfig>");
                monitor = (Monitor) obj;
            } catch (Throwable unused) {
                Object objNewInstance = cls2.newInstance();
                Intrinsics.ॺलऎऑ(objNewInstance, "null cannot be cast to non-null type com.kwai.koom.base.Monitor<M of com.kwai.koom.base.MonitorManager.addMonitorConfig>");
                monitor = (Monitor) objNewInstance;
            }
            MONITOR_MAP.put(cls2, monitor);
            monitor.init(monitorManager.getCommonConfig$koom_monitor_base_StaticCppRelease(), m);
            monitorManager.logMonitorEvent(monitor);
        }
        return monitorManager;
    }

    public static final MonitorManager ensureCommonConfig(Application application) {
        Object obj;
        Intrinsics.checkNotNullParameter(application, "application");
        MonitorManager monitorManager = INSTANCE;
        if (commonConfig == null) {
            try {
                छकवध r2 = Result.Companion;
                obj = Result.constructor-impl(application.getPackageManager().getPackageInfo(application.getPackageName(), 0).versionName);
            } catch (Throwable th) {
                छकवध r3 = Result.Companion;
                obj = Result.constructor-impl(थछबॼ.ओथऱछ(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            String str = (String) obj;
            if (str == null) {
                str = "";
            }
            monitorManager.setCommonConfig$koom_monitor_base_StaticCppRelease(new CommonConfig.Builder().setApplication(application).setVersionNameInvoker(new इॡॵग(str, 15)).setSdkVersionMatch(Build.VERSION.SDK_INT < 37).build());
        }
        return monitorManager;
    }

    public static final Application getApplication() {
        return INSTANCE.getCommonConfig$koom_monitor_base_StaticCppRelease().getApplication();
    }

    public static final <M extends Monitor<?>> M getMonitor(Class<M> cls) {
        Intrinsics.checkNotNullParameter(cls, "clazz");
        Object obj = MONITOR_MAP.get(cls);
        Intrinsics.ॺलऎऑ(obj, "null cannot be cast to non-null type M of com.kwai.koom.base.MonitorManager.getMonitor");
        return (M) obj;
    }

    public static final MonitorManager initCommonConfig(CommonConfig commonConfig2) {
        Intrinsics.checkNotNullParameter(commonConfig2, "commonConfig");
        MonitorManager monitorManager = INSTANCE;
        monitorManager.setCommonConfig$koom_monitor_base_StaticCppRelease(commonConfig2);
        return monitorManager;
    }

    public static final <M extends Monitor<?>> boolean isInitialized(Class<M> cls) {
        Intrinsics.checkNotNullParameter(cls, "clazz");
        return MONITOR_MAP.get(cls) != null;
    }

    private final <C> void logMonitorEvent(Monitor<C> monitor) throws UnsupportedOperationException {
        if (Monitor_ApplicationKt.isForeground(getApplication())) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(monitor.getLogParams());
            Logger.DefaultImpls.addCustomStatEvent$default(MonitorLogger.INSTANCE, "switch-stat", new JSONObject(linkedHashMap).toString(), false, 4, null);
        }
    }

    public static final void onApplicationCreate() {
        Monitor_ApplicationKt.registerApplicationExtension();
        INSTANCE.registerMonitorEventObserver();
    }

    private final void registerMonitorEventObserver() {
        ठशऄढ़.अधबह.थछबॼ.ओथऱछ(new ङऎअइ() { // from class: com.kwai.koom.base.MonitorManager.registerMonitorEventObserver.1
            private boolean mHasLogMonitorEvent;

            private final void logAllMonitorEvent() throws UnsupportedOperationException {
                if (this.mHasLogMonitorEvent) {
                    return;
                }
                this.mHasLogMonitorEvent = true;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = MonitorManager.INSTANCE.getMONITOR_MAP$koom_monitor_base_StaticCppRelease().entrySet().iterator();
                while (it.hasNext()) {
                    linkedHashMap.putAll(((Monitor) ((Map.Entry) it.next()).getValue()).getLogParams());
                }
                Logger.DefaultImpls.addCustomStatEvent$default(MonitorLogger.INSTANCE, "switch-stat", new JSONObject(linkedHashMap).toString(), false, 4, null);
            }

            public void onStateChanged(मऔॵॸ r2, Lifecycle.Event event) throws UnsupportedOperationException {
                Intrinsics.checkNotNullParameter(r2, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_START) {
                    logAllMonitorEvent();
                }
            }
        });
    }

    public final CommonConfig getCommonConfig$koom_monitor_base_StaticCppRelease() {
        CommonConfig commonConfig2 = commonConfig;
        if (commonConfig2 != null) {
            return commonConfig2;
        }
        Intrinsics.थछबॼ("commonConfig");
        throw null;
    }

    public final ConcurrentHashMap<Class<?>, Monitor<?>> getMONITOR_MAP$koom_monitor_base_StaticCppRelease() {
        return MONITOR_MAP;
    }

    public final void setCommonConfig$koom_monitor_base_StaticCppRelease(CommonConfig commonConfig2) {
        Intrinsics.checkNotNullParameter(commonConfig2, "<set-?>");
        commonConfig = commonConfig2;
    }

    public static final String ensureCommonConfig$lambda$3$lambda$2(String str) {
        return str;
    }
}