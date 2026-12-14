package com.kwai.koom.base;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ओठउख;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

@Metadata
public final class Monitor_FileKt {
    public static final int ZIP_FULL_PATH_NAME = 0;
    public static final int ZIP_LAST_PATH_NAME = -1;

    private static final void buildSrcFileList(File file, List<File> list) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                buildSrcFileList(file2, list);
            } else if (file2.isFile()) {
                list.add(file2);
            }
        }
    }

    public static final String readFirstLine(File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charsets.UTF_8), 8192);
        try {
            kotlin.sequences.ओथऱछ r1 = androidx.work.impl.model.ॺलऎऑ.भधगप(bufferedReader);
            Intrinsics.checkNotNullParameter(r1, "<this>");
            Iterator it = r1.iterator();
            String str = (String) (!it.hasNext() ? null : it.next());
            bufferedReader.close();
            return str;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                इईजऐ.षग़य़ख.ळउॷठ(bufferedReader, th);
                throw th2;
            }
        }
    }

    public static final void zipTo(File file, File file2, int i) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(file2, "zipFile");
        if (file.isFile()) {
            ArrayList arrayList = ओठउख.ॺलऎऑ(new File[]{file});
            String absolutePath = file2.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            zipTo((List<? extends File>) arrayList, absolutePath, i);
            return;
        }
        if (file.isDirectory()) {
            ArrayList arrayList2 = new ArrayList();
            buildSrcFileList(file, arrayList2);
            String absolutePath2 = file2.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            zipTo((List<? extends File>) arrayList2, absolutePath2, i);
        }
    }

    public static /* synthetic */ void zipTo$default(File file, File file2, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = -1;
        }
        zipTo(file, file2, i);
    }

    public static /* synthetic */ void zipTo$default(List list, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = -1;
        }
        zipTo((List<? extends File>) list, str, i);
    }

    public static final void zipTo(List<? extends File> list, String str, int i) {
        ZipEntry zipEntry;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(str, "zipFilePath");
        ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(str));
        try {
            for (File file : list) {
                String absolutePath = file.getAbsolutePath();
                if (i == -1) {
                    Intrinsics.ञड़ख़ॡ(absolutePath);
                    String strSubstring = absolutePath.substring(StringsKt.मऔॵॸ(6, absolutePath, "/") + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    zipEntry = new ZipEntry(strSubstring);
                } else {
                    zipEntry = new ZipEntry(absolutePath);
                }
                zipOutputStream.putNextEntry(zipEntry);
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    आजॡॾ.ॺलऎऑ.आऔङफ(fileInputStream, zipOutputStream);
                    fileInputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        इईजऐ.षग़य़ख.ळउॷठ(fileInputStream, th);
                        throw th2;
                    }
                }
            }
            Unit unit = Unit.ओथऱछ;
            zipOutputStream.close();
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                इईजऐ.षग़य़ख.ळउॷठ(zipOutputStream, th3);
                throw th4;
            }
        }
    }
}