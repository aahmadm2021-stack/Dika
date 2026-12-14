package com.juxiao.library_utils.log;

import android.os.Handler;
import android.os.HandlerThread;

class LogProxy {
    static {
        HandlerThread handlerThread = new HandlerThread("LogThread");
        handlerThread.setPriority(1);
        handlerThread.start();
        XLogProxy.mHandler = new Handler(handlerThread.getLooper());
    }

    public static void close() {
        XLogProxy.close();
    }

    public static void flushToDisk() {
        XLogProxy.flushToDisk();
    }

    public static LogLevel getLevelForConsole() {
        return XLogProxy.levelForConsole;
    }

    public static LogLevel getLevelForFile() {
        return XLogProxy.levelForFile;
    }

    public static String getLogCacheFilePath() {
        return XLogProxy.logCacheFileDir;
    }

    public static String getLogFileSuffix() {
        return XLogProxy.getLogFileSuffix();
    }

    public static String getLogName() {
        return "logs";
    }

    public static String getLogPath() {
        return XLogProxy.logPath;
    }

    public static String getUEHLogName(int i) {
        return XLogProxy.getUEHLogName(i);
    }

    public static String getUELogName() {
        return "uncaught_exception";
    }

    public static void logByLevel(int i, String str, String str2, LogPrintStackBean logPrintStackBean, String str3) {
        XLogProxy.logByLevel(i, str, str2, logPrintStackBean, str3);
    }

    public static void setLevelForConsole(LogLevel logLevel) {
        XLogProxy.levelForConsole = logLevel;
    }

    public static void setLevelForFile(LogLevel logLevel) {
        XLogProxy.levelForFile = logLevel;
    }

    public static void setLogCacheFilePath(String str) {
        XLogProxy.logCacheFileDir = str;
    }

    public static void setLogPath(String str) {
        XLogProxy.logPath = str;
    }

    public static String getLogName(int i) {
        return XLogProxy.getLogName(i);
    }
}