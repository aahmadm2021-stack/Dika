package com.tongdaxing.xchat_framework;

import android.app.Application;
import android.os.Environment;
import androidx.lifecycle.ऊॽऄर;
import androidx.lifecycle.घढ़ऄऐ;
import androidx.lifecycle.ऩऒऱॴ;
import androidx.lifecycle.क़ॾऌॡ;
import androidx.lifecycle.ढ़ऩक़ख़;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.C٠٤٣٨;
import kotlin.jvm.internal.Intrinsics;
import p٠٣٣.AbstractC١٣٠٧;

@Metadata
public final class BaseApplication implements ऩऒऱॴ {
    public static final BaseApplication INSTANCE = new BaseApplication();
    public static Application app;
    private static ऊॽऄर mAppViewModelStore;
    private static घढ़ऄऐ viewModelFactory;

    private BaseApplication() {
    }

    private final घढ़ऄऐ getAppFactory() throws NullPointerException {
        if (viewModelFactory == null) {
            Application application = getApp();
            Intrinsics.checkNotNullParameter(application, "application");
            if (घढ़ऄऐ.ञड़ख़ॡ == null) {
                Intrinsics.checkNotNullParameter(application, "application");
                घढ़ऄऐ.ञड़ख़ॡ = new घढ़ऄऐ(application);
            }
            घढ़ऄऐ r0 = घढ़ऄऐ.ञड़ख़ॡ;
            Intrinsics.m٩٤٨(r0);
            viewModelFactory = r0;
        }
        घढ़ऄऐ r1 = viewModelFactory;
        Intrinsics.m٩٤٨(r1);
        return r1;
    }

    public final Application getApp() {
        Application application = app;
        if (application != null) {
            return application;
        }
        Intrinsics.m٩٤٩("app");
        throw null;
    }

    public final ढ़ऩक़ख़ getAppViewModelProvider() {
        return new ढ़ऩक़ख़(this, getAppFactory());
    }

    public final String getFaceUnityDownloadPath() {
        String path;
        File externalFilesDir = getApp().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        return (externalFilesDir == null || (path = externalFilesDir.getPath()) == null) ? "" : path;
    }

    public final String getGiftDownloadPath() {
        File externalFilesDir;
        String path;
        Application app2 = getApp();
        return (app2 == null || (externalFilesDir = app2.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS)) == null || (path = externalFilesDir.getPath()) == null) ? "" : path;
    }

    public final <T extends क़ॾऌॡ> T getViewModel(Class<T> modelClass) throws IllegalArgumentException, NullPointerException {
        Intrinsics.checkNotNullParameter(modelClass, "type");
        ढ़ऩक़ख़ appViewModelProvider = getAppViewModelProvider();
        appViewModelProvider.getClass();
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        C٠٤٣٨ modelClass2 = AbstractC١٣٠٧.m٣٤٠٠(modelClass);
        Intrinsics.checkNotNullParameter(modelClass2, "modelClass");
        Intrinsics.checkNotNullParameter(modelClass2, "modelClass");
        String str = modelClass2.m٩٦٦();
        if (str == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return (T) appViewModelProvider.ओथऱछ.छऎएध(modelClass2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
    }

    public ऊॽऄर getViewModelStore() {
        ऊॽऄर r0 = mAppViewModelStore;
        if (r0 != null) {
            return r0;
        }
        Intrinsics.m٩٤٩("mAppViewModelStore");
        throw null;
    }

    public final String getWebViewFileCachePath() {
        String path;
        File cacheDir;
        Application app2 = getApp();
        if (app2 == null || (cacheDir = app2.getCacheDir()) == null || (path = cacheDir.getPath()) == null) {
            path = "";
        }
        return path.concat("/web");
    }

    public final void onCreate(Application app2) throws NullPointerException {
        Intrinsics.checkNotNullParameter(app2, "app");
        INSTANCE.setApp(app2);
        mAppViewModelStore = new ऊॽऄर();
    }

    public final void setApp(Application application) throws NullPointerException {
        Intrinsics.checkNotNullParameter(application, "<set-?>");
        app = application;
    }
}