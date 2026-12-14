package com.kwai.koom.base;

import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ऎऄगज;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata
public abstract class Monitor<C> {
    private CommonConfig _commonConfig;
    private C _monitorConfig;
    private boolean isInitialized;

    public static /* synthetic */ void throwIfNotInitialized$default(Monitor monitor, Function0 function0, Function0 function1, int i, Object obj) throws UnsupportedOperationException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: throwIfNotInitialized");
        }
        if ((i & 1) != 0) {
            function0 = new Function0<Unit>() { // from class: com.kwai.koom.base.Monitor.throwIfNotInitialized.1
                public /* bridge */ /* synthetic */ Object invoke() throws RuntimeException {
                    m٩٨٢invoke();
                    return Unit.ओथऱछ;
                }

                public final void m٩٨٢invoke() throws RuntimeException {
                    throw new RuntimeException("Monitor is not initialized");
                }
            };
        }
        Intrinsics.checkNotNullParameter(function0, "onDebug");
        Intrinsics.checkNotNullParameter(function1, "onRelease");
        if (monitor.isInitialized()) {
            return;
        }
        if (MonitorBuildConfig.getDEBUG()) {
            function0.invoke();
        } else {
            function1.invoke();
        }
    }

    public final CommonConfig getCommonConfig() {
        CommonConfig commonConfig = this._commonConfig;
        Intrinsics.ञड़ख़ॡ(commonConfig);
        return commonConfig;
    }

    public Map<String, Object> getLogParams() {
        StringBuilder sb = new StringBuilder();
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        Intrinsics.checkNotNullParameter(simpleName, "<this>");
        if (simpleName.length() > 0 && !Character.isLowerCase(simpleName.charAt(0))) {
            StringBuilder sb2 = new StringBuilder();
            String strSubstring = simpleName.substring(0, 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            Intrinsics.ॺलऎऑ(strSubstring, "null cannot be cast to non-null type java.lang.String");
            String lowerCase = strSubstring.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            sb2.append(lowerCase);
            String strSubstring2 = simpleName.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            sb2.append(strSubstring2);
            simpleName = sb2.toString();
        }
        return ऎऄगज.षग़य़ख(new Pair(तचएग.षग़य़ख.ॿशऔठ(simpleName, sb, "ingEnabled"), Boolean.valueOf(isInitialized())));
    }

    public final C getMonitorConfig() {
        C c = this._monitorConfig;
        Intrinsics.ञड़ख़ॡ(c);
        return c;
    }

    public void init(CommonConfig commonConfig, C c) {
        Intrinsics.checkNotNullParameter(commonConfig, "commonConfig");
        this._commonConfig = commonConfig;
        this._monitorConfig = c;
        setInitialized(true);
    }

    public boolean isInitialized() {
        return this.isInitialized;
    }

    public void setInitialized(boolean z) {
        this.isInitialized = z;
    }

    public final boolean syncToInitialized(boolean z) {
        setInitialized(z && isInitialized());
        return z;
    }

    public final void throwIfNotInitialized(Function0<Unit> function0, Function0<Unit> function1) {
        Intrinsics.checkNotNullParameter(function0, "onDebug");
        Intrinsics.checkNotNullParameter(function1, "onRelease");
        if (isInitialized()) {
            return;
        }
        if (MonitorBuildConfig.getDEBUG()) {
            function0.invoke();
        } else {
            function1.invoke();
        }
    }
}