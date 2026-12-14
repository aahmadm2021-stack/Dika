package com.kwai.koom.base;

import android.os.Build;
import com.dika.mobile.room.dialog.ईॽॺड;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import kotlin.ॿशऔठ;

@Metadata
public final class MonitorBuildConfig {
    public static final MonitorBuildConfig INSTANCE = new MonitorBuildConfig();
    private static final ॿशऔठ DEBUG$delegate = ॺटॸऎ.षग़य़ख(new ईॽॺड(16));
    private static final ॿशऔठ VERSION_NAME$delegate = ॺटॸऎ.षग़य़ख(new ईॽॺड(17));
    private static final ॿशऔठ ROM$delegate = ॺटॸऎ.षग़य़ख(new ईॽॺड(18));

    private MonitorBuildConfig() {
    }

    public static final boolean DEBUG_delegate$lambda$0() {
        return MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_StaticCppRelease().getDebugMode$koom_monitor_base_StaticCppRelease();
    }

    public static final String ROM_delegate$lambda$3() {
        String str = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(str, "MANUFACTURER");
        String upperCase = str.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return Intrinsics.ओथऱछ(upperCase, "HUAWEI") ? "EMUI" : "OTHER";
    }

    public static final String VERSION_NAME_delegate$lambda$1() {
        return (String) MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_StaticCppRelease().getVersionNameInvoker$koom_monitor_base_StaticCppRelease().invoke();
    }

    public static final boolean getDEBUG() {
        return ((Boolean) DEBUG$delegate.getValue()).booleanValue();
    }

    public static final String getROM() {
        return (String) ROM$delegate.getValue();
    }

    public static final String getVERSION_NAME() {
        return (String) VERSION_NAME$delegate.getValue();
    }

    public static /* synthetic */ void getDEBUG$annotations() {
    }

    public static /* synthetic */ void getROM$annotations() {
    }

    public static /* synthetic */ void getVERSION_NAME$annotations() {
    }
}