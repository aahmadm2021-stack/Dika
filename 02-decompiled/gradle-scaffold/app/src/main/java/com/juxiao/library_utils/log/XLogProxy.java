package com.juxiao.library_utils.log;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.support.v4.media.session.इॡॵग;
import android.text.TextUtils;
import android.util.Log;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.tencent.mars.xlog.Xlog;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

class XLogProxy {
    static final String LOG_NAME = "logs";
    private static final int MAX_LOG_LENGTH = 4096;
    static final String UE_LOG_NAME = "uncaught_exception";
    private static final String XLOG_SUFFIX = ".xlog";
    public static boolean loadSuccess = false;
    static String logCacheFileDir = null;
    private static final long logInstancePtr = 0;
    static String logPath = null;
    private static volatile String mCurrentLog = null;
    static Handler mHandler = null;
    private static final long msMaxWait = 3000;
    static LogLevel levelForConsole = LogLevel.LEVEL_NONE;
    static LogLevel levelForFile = LogLevel.LEVEL_INFO;
    private static final Calendar CALENDAR = Calendar.getInstance();
    private static final SimpleDateFormat FORMAT = new SimpleDateFormat("yyyyMMdd", Locale.US);
    private static final Xlog xlog = new Xlog();

    static {
        loadSuccess = false;
        try {
            System.loadLibrary("c++_shared");
            System.loadLibrary("marsxlog");
            loadSuccess = true;
        } catch (Exception e) {
            Log.e("XLogProxy", "loadLibrary error,", e);
        }
        if (loadSuccess) {
            xlog.setConsoleLogOpen(logInstancePtr, false);
        }
    }

    private static Date buildDayDate(int i) {
        Calendar calendar = CALENDAR;
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.add(5, -i);
        return calendar.getTime();
    }

    public static void close() {
        if (loadSuccess) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            mHandler.post(new RunnableC٠٤٢١(countDownLatch, 1));
            try {
                countDownLatch.await(3000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                Log.e("XLogProxy", "close error ", e);
            }
            Log.i("XLogProxy", "close finish");
        }
    }

    private static void closeIfNeed() {
        if (loadSuccess && mCurrentLog != null) {
            xlog.appenderClose();
            mCurrentLog = null;
        }
    }

    public static void flushToDisk() {
        if (loadSuccess) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            mHandler.post(new RunnableC٠٤٢١(countDownLatch, 0));
            try {
                countDownLatch.await(3000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                Log.e("XLogProxy", "flushToDisk error ", e);
            }
            Log.i("XLogProxy", "flushToDisk finish");
        }
    }

    public static LogLevel getLevelForConsole() {
        return levelForConsole;
    }

    public static LogLevel getLevelForFile() {
        return levelForFile;
    }

    public static String getLogFileSuffix() {
        return XLOG_SUFFIX;
    }

    public static String getLogName(int i) {
        return तचएग.षग़य़ख.ईॽॺड("logs_", FORMAT.format(buildDayDate(i)), XLOG_SUFFIX);
    }

    public static String getUEHLogName(int i) {
        return तचएग.षग़य़ख.ईॽॺड("uncaught_exception_", FORMAT.format(buildDayDate(i)), XLOG_SUFFIX);
    }

    public static boolean isConsoleLog(int i) {
        return i >= levelForConsole.levelInt;
    }

    public static boolean isLogToFile(int i) {
        return i >= levelForFile.levelInt;
    }

    public static /* synthetic */ void lambda$close$2(CountDownLatch countDownLatch) {
        closeIfNeed();
        countDownLatch.countDown();
    }

    public static /* synthetic */ void lambda$flushToDisk$1(CountDownLatch countDownLatch) {
        if (mCurrentLog != null) {
            xlog.appenderFlush(logInstancePtr, true);
        }
        countDownLatch.countDown();
    }

    public static /* synthetic */ void lambda$logByLevel$0(String str, int i, LogPrintStackBean logPrintStackBean, String str2, String str3) {
        int lineNumber;
        String str4;
        String str5;
        String methodName;
        int i2;
        if (!str.equals(mCurrentLog)) {
            switchOutputFile(str);
        }
        int iMyPid = Process.myPid();
        long id = Thread.currentThread().getId();
        long id2 = Looper.getMainLooper().getThread().getId();
        boolean zIsConsoleLog = isConsoleLog(i);
        boolean zIsLogToFile = isLogToFile(i);
        String strMsgForConsoleLog = "";
        if (logPrintStackBean != null) {
            String className = logPrintStackBean.getClassName();
            String fileName = logPrintStackBean.getFileName();
            methodName = logPrintStackBean.getMethodName();
            lineNumber = logPrintStackBean.getLineNumber();
            str5 = className;
            str4 = fileName;
        } else {
            lineNumber = 0;
            str4 = "";
            str5 = str4;
            methodName = str5;
        }
        if (zIsConsoleLog) {
            String str6 = methodName;
            int i3 = lineNumber;
            strMsgForConsoleLog = msgForConsoleLog(str4, str5, str6, i3, iMyPid, id, id2, str2);
            i2 = i3;
            methodName = str6;
            iMyPid = iMyPid;
            id = id;
            id2 = id2;
        } else {
            i2 = lineNumber;
        }
        if (i == 2) {
            if (zIsConsoleLog) {
                Log.v(str3, strMsgForConsoleLog);
                return;
            }
            return;
        }
        if (i == 3) {
            if (zIsConsoleLog) {
                Log.d(str3, strMsgForConsoleLog);
            }
            if (zIsLogToFile) {
                Xlog.logWrite2(1, str3, str4, methodName, i2, iMyPid, id, id2, str2);
                return;
            }
            return;
        }
        if (i == 4) {
            if (zIsConsoleLog) {
                Log.i(str3, strMsgForConsoleLog);
            }
            if (zIsLogToFile) {
                Xlog.logWrite2(2, str3, str4, methodName, i2, iMyPid, id, id2, str2);
                return;
            }
            return;
        }
        if (i == 5) {
            if (zIsConsoleLog) {
                Log.w(str3, strMsgForConsoleLog);
            }
            if (zIsLogToFile) {
                Xlog.logWrite2(3, str3, str4, methodName, i2, iMyPid, id, id2, str2);
                return;
            }
            return;
        }
        if (i != 6) {
            return;
        }
        if (zIsConsoleLog) {
            Log.e(str3, strMsgForConsoleLog);
        }
        if (zIsLogToFile) {
            Xlog.logWrite2(4, str3, str4, methodName, i2, iMyPid, id, id2, str2);
        }
    }

    public static void logByLevel(final int i, final String str, final String str2, final LogPrintStackBean logPrintStackBean, final String str3) {
        if (loadSuccess) {
            mHandler.post(new Runnable() { // from class: com.juxiao.library_utils.log.षग़य़ख
                public final void run() {
                    XLogProxy.lambda$logByLevel$0(str2, i, logPrintStackBean, str3, str);
                }
            });
        }
    }

    private static String msgForConsoleLog(String str, String str2, String str3, int i, int i2, long j, long j2, String str4) {
        if (str4 == null) {
            str4 = "";
        }
        if (str4.length() > 4096) {
            str4 = str4.substring(0, 4096) + "......;";
        }
        StringBuilder sb = new StringBuilder("[P:");
        sb.append(i2);
        sb.append("][T:");
        sb.append(j);
        इॡॵग.जरॽऎ(j2, "][MT:", "]at ", sb);
        तचएग.षग़य़ख.फ़घझओ(sb, str2, FileAttachment.KEY_DOT, str3, "(");
        तचएग.षग़य़ख.ओठउख(sb, str, ":", i, ")\n");
        sb.append(str4);
        return sb.toString();
    }

    private static void switchOutputFile(String str) {
        if (TextUtils.isEmpty(logPath) || TextUtils.isEmpty(logCacheFileDir)) {
            Log.e("XLogProxy", "please set log path" + logPath + "," + logCacheFileDir);
            return;
        }
        closeIfNeed();
        File file = new File(logPath);
        if (!file.exists()) {
            if (file.mkdirs()) {
                Log.d("XLogProxy", "make dir success !!! dir " + logPath);
            } else {
                Log.e("XLogProxy", "make dir failed !!! dir " + logPath);
            }
        }
        Xlog.appenderOpen(1, 0, logCacheFileDir, logPath, str, 0, "fd6532c842af643d17c13a486c97e7ca2e0830dd9a0e61e4df010ea06e0c0e9322a4624b56f6658cd647d37fe67d007584bd53064b1e3b696a2e1b6733819dd9");
        mCurrentLog = str;
    }
}