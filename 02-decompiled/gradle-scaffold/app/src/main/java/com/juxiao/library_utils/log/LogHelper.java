package com.juxiao.library_utils.log;

import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class LogHelper {
    private static final int DEFAULT_TIME = 7;
    private static final String LOG_ZIP_FILE_NAME = "logsZip.zip";
    private static volatile LogHelper instance;

    private LogHelper() {
    }

    private File compressFile(List<File> list) {
        if (list.size() <= 0) {
            return null;
        }
        byte[] bArr = new byte[1024];
        try {
            String str = LogProxy.getLogPath() + "/logsZip.zip";
            LogUtil.v("compressFile", "zipPath = ".concat(str));
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(str));
            for (File file2 : list) {
                if (file2 != null && file2.exists()) {
                    zipOutputStream.putNextEntry(new ZipEntry(file2.getName()));
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i <= 0) {
                            break;
                        }
                        zipOutputStream.write(bArr, 0, i);
                    }
                    fileInputStream.close();
                }
            }
            zipOutputStream.closeEntry();
            zipOutputStream.close();
            return file;
        } catch (Exception e) {
            LogUtil.e("compressFile", "compress logs file error = " + e.getMessage());
            return null;
        }
    }

    public static List<String> getDefaultLogFilePath() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 7; i++) {
            arrayList.add(LogProxy.getLogPath() + "/" + LogProxy.getLogName(i));
            arrayList.add(LogProxy.getLogPath() + "/" + LogProxy.getUEHLogName(i));
        }
        return arrayList;
    }

    public static LogHelper getInstance() {
        if (instance == null) {
            synchronized (LogHelper.class) {
                try {
                    if (instance == null) {
                        instance = new LogHelper();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    public static List<String> getLogFilePath(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 1; i2 <= i; i2++) {
            int i3 = i2 - 1;
            arrayList.add(LogProxy.getLogPath() + "/" + LogProxy.getLogName(i3));
            arrayList.add(LogProxy.getLogPath() + "/" + LogProxy.getUEHLogName(i3));
        }
        return arrayList;
    }

    public File getLogFile() {
        return getLogFile(false, getDefaultLogFilePath());
    }

    public File getLogFile(boolean z, List<String> list) {
        try {
            LogProxy.flushToDisk();
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                for (String str : list) {
                    if (!TextUtils.isEmpty(str)) {
                        File file = new File(str);
                        if (file.exists() && !file.isDirectory()) {
                            arrayList.add(file);
                        }
                    }
                }
            }
            Pattern patternCompile = z ? Pattern.compile("^.*(\\" + LogProxy.getLogFileSuffix() + "$)") : null;
            File[] fileArrListFiles = new File(LogProxy.getLogPath()).listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (patternCompile != null && patternCompile.matcher(file2.getName()).matches()) {
                        arrayList.add(file2);
                    } else if (file2.isFile() && file2.getName().contains(".dmp")) {
                        arrayList.add(file2);
                    }
                }
            }
            return compressFile(arrayList);
        } catch (Exception e) {
            LogUtil.e("getLog", "compress logs file error = " + e);
            return null;
        }
    }
}