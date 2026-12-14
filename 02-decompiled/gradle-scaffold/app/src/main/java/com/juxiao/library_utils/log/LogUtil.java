package com.juxiao.library_utils.log;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.support.v4.media.session.इॡॵग;
import android.text.TextUtils;
import android.util.Log;
import androidx.credentials.provider.ॿशऔठ;
import com.juxiao.library_utils.SystemUtil;
import com.juxiao.library_utils.storage.StorageType;
import com.juxiao.library_utils.storage.StorageUtil;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LogUtil {
    protected static String TAG = "log";
    private static boolean isInitSuccess = false;
    private static boolean isStoreExist = Environment.getExternalStorageState().equalsIgnoreCase("mounted");
    private static String FILE_NAME = "LogUtil.java";
    protected static LogLevel stackTraceLogLevel = LogLevel.LEVEL_WARNING;

    public static void close() {
        LogProxy.close();
    }

    public static void d(Object obj) {
        doLog(3, TAG, obj, null);
    }

    public static void doCustomLog(int i, String str, String str2, boolean z) {
        boolean zIsConsoleLog = XLogProxy.isConsoleLog(i);
        boolean zIsLogToFile = XLogProxy.isLogToFile(i);
        if (zIsConsoleLog || zIsLogToFile) {
            if (str == null) {
                str = TAG;
            }
            LogProxy.logByLevel(i, str, LogProxy.getLogName(), z ? getLogStackTraceElement(4) : null, str2);
        }
    }

    private static void doLog(int i, Object obj, Object obj2, Throwable th) {
        boolean zIsConsoleLog = XLogProxy.isConsoleLog(i);
        boolean zIsLogToFile = XLogProxy.isLogToFile(i);
        if (zIsConsoleLog || zIsLogToFile) {
            LogPrintStackBean logStackTraceElement = i >= stackTraceLogLevel.levelInt ? getLogStackTraceElement(5) : null;
            LogProxy.logByLevel(i, obj != null ? obj.toString() : TAG, LogProxy.getLogName(), logStackTraceElement, msgForTextLog(obj2, th));
        }
    }

    public static void e(Object obj) {
        doLog(6, TAG, obj, null);
    }

    public static void flushToDisk() {
        try {
            LogProxy.flushToDisk();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static LogLevel getLevelForConsole() {
        return LogProxy.getLevelForConsole();
    }

    public static LogLevel getLevelForFile() {
        return LogProxy.getLevelForFile();
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.juxiao.library_utils.log.ओथऱछ] */
    public static LogPrintStackBean getLogStackTraceElement(final int i) {
        StackWalker.StackFrame showStackTraceElement;
        if (Build.VERSION.SDK_INT >= 34) {
            ॿशऔठ.ङछॿश();
            List list = (List) ॿशऔठ.ऍरछय(ॿशऔठ.छऎएध(), (C٠٤٢٠) new Function() { // from class: com.juxiao.library_utils.log.ओथऱछ
                public final Object apply(Object obj) {
                    return LogUtil.lambda$getLogStackTraceElement$0(i, (Stream) obj);
                }
            });
            if (list.isEmpty() || (showStackTraceElement = getShowStackTraceElement(list)) == null) {
                return null;
            }
            return new LogPrintStackBean(ॿशऔठ.फ़घझओ(showStackTraceElement), ॿशऔठ.ढऒॶख़(showStackTraceElement), ॿशऔठ.ॿऋओह(showStackTraceElement), ॿशऔठ.ओथऱछ(showStackTraceElement));
        }
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace == null || stackTrace.length <= i) {
            return null;
        }
        StackTraceElement stackTraceElement = stackTrace[i];
        return new LogPrintStackBean(stackTraceElement.getClassName(), stackTraceElement.getFileName(), stackTraceElement.getMethodName(), stackTraceElement.getLineNumber());
    }

    private static StackWalker.StackFrame getShowStackTraceElement(List<StackWalker.StackFrame> list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            StackWalker.StackFrame stackFrame = ॿशऔठ.अधबह(it.next());
            if (!FILE_NAME.equals(ॿशऔठ.ढऒॶख़(stackFrame))) {
                return stackFrame;
            }
        }
        return null;
    }

    public static LogLevel getStackTraceLogLevel() {
        return stackTraceLogLevel;
    }

    public static void i(Object obj) {
        doLog(4, TAG, obj, null);
    }

    @Deprecated
    public static void init(String str, int i) {
        init((Context) null, str);
        if (i == 2) {
            LogLevel logLevel = LogLevel.LEVEL_VERBOSE;
            setLevelForConsole(logLevel);
            setLevelForFile(logLevel);
            return;
        }
        if (i == 3) {
            LogLevel logLevel2 = LogLevel.LEVEL_DEBUG;
            setLevelForConsole(logLevel2);
            setLevelForFile(logLevel2);
            return;
        }
        if (i == 4) {
            LogLevel logLevel3 = LogLevel.LEVEL_INFO;
            setLevelForConsole(logLevel3);
            setLevelForFile(logLevel3);
        } else if (i == 5) {
            LogLevel logLevel4 = LogLevel.LEVEL_WARNING;
            setLevelForConsole(logLevel4);
            setLevelForFile(logLevel4);
        } else {
            if (i != 6) {
                return;
            }
            LogLevel logLevel5 = LogLevel.LEVEL_ERROR;
            setLevelForConsole(logLevel5);
            setLevelForFile(logLevel5);
        }
    }

    public static void initForceLogDir(Application application, String str, int i) {
        initForceLogDir(application, str);
        if (i == 2) {
            LogLevel logLevel = LogLevel.LEVEL_VERBOSE;
            setLevelForConsole(logLevel);
            setLevelForFile(logLevel);
            return;
        }
        if (i == 3) {
            LogLevel logLevel2 = LogLevel.LEVEL_DEBUG;
            setLevelForConsole(logLevel2);
            setLevelForFile(logLevel2);
            return;
        }
        if (i == 4) {
            LogLevel logLevel3 = LogLevel.LEVEL_INFO;
            setLevelForConsole(logLevel3);
            setLevelForFile(logLevel3);
        } else if (i == 5) {
            LogLevel logLevel4 = LogLevel.LEVEL_WARNING;
            setLevelForConsole(logLevel4);
            setLevelForFile(logLevel4);
        } else {
            if (i != 6) {
                return;
            }
            LogLevel logLevel5 = LogLevel.LEVEL_ERROR;
            setLevelForConsole(logLevel5);
            setLevelForFile(logLevel5);
        }
    }

    @Deprecated
    public static boolean isConsoleFileLog() {
        return LogProxy.getLevelForFile().levelInt != LogLevel.LEVEL_NONE.levelInt;
    }

    @Deprecated
    public static boolean isConsoleLog() {
        return LogProxy.getLevelForConsole().levelInt != LogLevel.LEVEL_NONE.levelInt;
    }

    public static /* synthetic */ List lambda$getLogStackTraceElement$0(int i, Stream stream) {
        return (List) stream.skip(i - 2).limit(5L).collect(Collectors.toList());
    }

    public static String msgForTextLog(Object obj, Throwable th) {
        StringBuilder sb = new StringBuilder();
        if (obj != null) {
            sb.append(obj);
        }
        if (th != null) {
            if (!TextUtils.isEmpty(sb.toString())) {
                sb.append('\n');
            }
            sb.append(Log.getStackTraceString(th));
        }
        return sb.toString();
    }

    @Deprecated
    public static void setConsoleFileLog(boolean z) {
        if (isInitSuccess) {
            LogProxy.setLevelForFile(z ? LogLevel.LEVEL_ALL : LogLevel.LEVEL_NONE);
        } else {
            Log.e(TAG, "please init first");
        }
    }

    @Deprecated
    public static void setConsoleLog(boolean z) {
        LogProxy.setLevelForConsole(z ? LogLevel.LEVEL_ALL : LogLevel.LEVEL_NONE);
    }

    public static void setLevelForConsole(LogLevel logLevel) {
        LogProxy.setLevelForConsole(logLevel);
    }

    public static void setLevelForFile(LogLevel logLevel) {
        if (isInitSuccess) {
            LogProxy.setLevelForFile(logLevel);
        } else {
            Log.e(TAG, "please init first");
        }
    }

    public static void setStackTraceLogLevel(LogLevel logLevel) {
        stackTraceLogLevel = logLevel;
    }

    public static void setTag(String str) {
        TAG = str;
    }

    public static void uncaughtException(Throwable th) {
        if (!isStoreExist || th == null) {
            return;
        }
        LogPrintStackBean logStackTraceElement = getLogStackTraceElement(4);
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        try {
            LogProxy.logByLevel(6, TAG, LogProxy.getUELogName(), logStackTraceElement, stringWriter.toString());
            LogProxy.flushToDisk();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void v(Object obj) {
        doLog(2, TAG, obj, null);
    }

    public static void w(Object obj) {
        doLog(5, TAG, obj, null);
    }

    public static void d(String str, Object obj) {
        doLog(3, str, obj, null);
    }

    public static void e(String str, Object obj) {
        doLog(6, str, obj, null);
    }

    public static void i(String str, Object obj) {
        doLog(4, str, obj, null);
    }

    public static void v(String str, Object obj) {
        doLog(2, str, obj, null);
    }

    public static void w(String str, Object obj) {
        doLog(5, str, obj, null);
    }

    public static void d(String str, Object obj, Throwable th) {
        doLog(3, str, obj, th);
    }

    public static void e(String str, Object obj, Throwable th) {
        doLog(6, str, obj, th);
    }

    public static void i(String str, Object obj, Throwable th) {
        doLog(4, str, obj, th);
    }

    public static void v(String str, Object obj, Throwable th) {
        doLog(2, str, obj, th);
    }

    public static void w(String str, Object obj, Throwable th) {
        doLog(5, str, obj, th);
    }

    public static void init(Context context) {
        init(context, (String) null);
    }

    private static void initForceLogDir(Context context, String str) {
        String str2 = इॡॵग.ऍरछय(str, "/logs");
        isStoreExist = true;
        if (context != null) {
            String processName = SystemUtil.getProcessName(context);
            str = इॡॵग.ङछॿश(str, "/", processName);
            str2 = इॡॵग.ङछॿश(str2, "/", processName);
        }
        if (new File(str).mkdirs()) {
            Log.i(TAG, "initForceLogDir: " + str + " mkdirs succeed.");
        }
        if (new File(str2).mkdirs()) {
            Log.i(TAG, "initForceLogDir: " + str2 + " mkdirs succeed.");
        }
        d(TAG, str);
        d(TAG, str2);
        LogProxy.setLogPath(str);
        LogProxy.setLogCacheFilePath(str2);
        isInitSuccess = true;
    }

    public static void init(Context context, String str) {
        if (context != null && !StorageUtil.isIsInitSuccess()) {
            StorageUtil.init(context, null);
        }
        if (StorageUtil.isIsInitSuccess()) {
            String str2 = StorageUtil.getDirectoryByDirType(StorageType.TYPE_APPLICATION_CACHE) + "logs";
            isStoreExist = StorageUtil.isExternalStorageExist();
            if (TextUtils.isEmpty(str)) {
                str = StorageUtil.getDirectoryByDirType(StorageType.TYPE_LOG);
            }
            if (context != null) {
                String processName = SystemUtil.getProcessName(context);
                if (!SystemUtil.isMainProcess(context, processName)) {
                    str = इॡॵग.ङछॿश(str, "/", processName);
                    str2 = इॡॵग.ङछॿश(str2, "/", processName);
                }
            }
            LogProxy.setLogPath(str);
            LogProxy.setLogCacheFilePath(str2);
            isInitSuccess = true;
            return;
        }
        Log.e(TAG, "please init storageUtil first");
    }
}