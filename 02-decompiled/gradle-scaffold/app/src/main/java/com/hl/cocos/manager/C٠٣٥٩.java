package com.hl.cocos.manager;

import android.support.v4.media.session.इॡॵग;
import android.util.Log;
import androidx.concurrent.futures.अधबह;
import com.hl.cocos.bean.ModularInfo;
import com.hl.cocos.bean.ModularWrapper;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import java.io.File;
import java.io.FileInputStream;
import java.net.URI;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.collections.घसथॼ;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.थछबॼ;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.internal.छकवध;
import kotlinx.coroutines.आऔङफ;
import kotlinx.coroutines.ङऎअइ;
import kotlinx.coroutines.पखऊय;
import यअईओ.ॺलऎऑ;

public final class C٠٣٥٩ implements ङऎअइ {

    public final /* synthetic */ अधबह f١٠٠٠ = पखऊय.ञड़ख़ॡ();

    public static final C٠٣٥٩ f٩٩٩ = new C٠٣٥٩();

    public static final LinkedList f٩٩٧ = new LinkedList();

    public static String f٩٩٨ = "";

    public static final ArrayList f٩٩٦ = new ArrayList();

    public static long m٨٤٨(File file) {
        long j = 0;
        if (file != null && file.exists()) {
            if (file.isFile()) {
                return file.length();
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    j += m٨٤٨(file2);
                }
            }
        }
        return j;
    }

    public static String m٨٤٩() throws NoSuchElementException {
        if (f٩٩٨.length() != 0) {
            return f٩٩٨;
        }
        throw new NoSuchElementException("CocosResManager ROOT_DIR is not initialized, please call initDirPath first.");
    }

    public static final String m٨٥٠(C٠٣٥٩ r3, String str) {
        r3.getClass();
        try {
            File file = new File(str);
            if (file.exists() && file.isFile()) {
                byte[] bArr = new byte[8192];
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                FileInputStream fileInputStream = new FileInputStream(file);
                while (true) {
                    try {
                        int i = fileInputStream.read(bArr);
                        if (i == -1) {
                            Unit unit = Unit.ओथऱछ;
                            fileInputStream.close();
                            byte[] bArrDigest = messageDigest.digest();
                            Intrinsics.ञड़ख़ॡ(bArrDigest);
                            return घसथॼ.घसथॼ(bArrDigest, "", new Function1<Byte, CharSequence>() { // from class: com.hl.cocos.manager.CocosResManager$md5File$2
                                public final CharSequence invoke(byte b) {
                                    String str2 = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                                    return str2;
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return invoke(((Number) obj).byteValue());
                                }
                            }, 30);
                        }
                        messageDigest.update(bArr, 0, i);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            इईजऐ.षग़य़ख.ळउॷठ(fileInputStream, th);
                            throw th2;
                        }
                    }
                    e.printStackTrace();
                    return null;
                }
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void m٨٥١(ModularInfo modularInfo) throws NoSuchElementException {
        String upperCase;
        File file;
        String str;
        String str2;
        String zipUrl = modularInfo.getZipUrl();
        if (zipUrl == null || zipUrl.length() == 0) {
            Log.e("CocosResourceManager", "verifyIntegrityAndDownload -> zipUrl is null or empty.");
            return;
        }
        if (!modularInfo.isZipFile() && !m٨٥٣(zipUrl)) {
            Log.e("CocosResourceManager", "verifyIntegrityAndDownload -> zipUrl not allowed by whitelist: ".concat(zipUrl));
            return;
        }
        String zipMd5 = modularInfo.getZipMd5();
        if (zipMd5 != null) {
            upperCase = zipMd5.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        if (upperCase == null || upperCase.length() == 0) {
            Log.i("CocosResourceManager", "verifyIntegrityAndDownload >> fileName generator file name error!");
            return;
        }
        String str3 = इॡॵग.ऍरछय(m٨٤٩(), upperCase);
        Log.d("CocosResourceManager", "verifyIntegrityAndDownload -> " + modularInfo.getGameName() + " - localFilePath: " + str3);
        try {
            file = new File(str3);
        } catch (Exception e) {
            e.printStackTrace();
            file = null;
        }
        if (file != null && file.exists()) {
            if (file.isDirectory()) {
                Long packageSize = modularInfo.getPackageSize();
                long j = m٨٤٨(file);
                if (packageSize != null && packageSize.longValue() == j) {
                    Log.i("CocosResourceManager", "verifyIntegrityAndDownload -> local file exist and dir whole. " + modularInfo.getGameName());
                    return;
                }
            }
            Log.e("CocosResourceManager", "verifyIntegrityAndDownload -> local files exists, but dir isn't whole, delete all: " + m٨٥٢(file));
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bytes = zipUrl.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            Intrinsics.ञड़ख़ॡ(bArrDigest);
            str = घसथॼ.घसथॼ(bArrDigest, "", new Function1<Byte, CharSequence>() { // from class: com.hl.cocos.manager.CocosResManager$md5String$1
                public final CharSequence invoke(byte b) {
                    String str4 = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    return str4;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke(((Number) obj).byteValue());
                }
            }, 30);
        } catch (Exception e2) {
            e2.printStackTrace();
            str = null;
        }
        if (str != null) {
            String upperCase2 = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            str2 = upperCase2;
        } else {
            str2 = null;
        }
        if (str2 == null || str2.length() == 0) {
            Log.i("CocosResourceManager", "verifyIntegrityAndDownload -> generator zipFileName error.");
            return;
        }
        LinkedList linkedList = f٩٩٧;
        if (linkedList.contains(zipUrl)) {
            Log.d("CocosResourceManager", "parseModularGameList >> remoteBackgroundFile downloading !");
            return;
        }
        Log.i("CocosResourceManager", "verifyIntegrityAndDownload ->  download " + modularInfo.getGameName());
        m٨٥٤();
        linkedList.add(zipUrl);
        String str4 = m٨٤٩();
        C٠٣٥٧ r4 = new C٠٣٥٧(modularInfo, zipUrl, str2);
        Intrinsics.checkNotNullParameter(zipUrl, "fileUrl");
        Intrinsics.checkNotNullParameter(str4, "destDir");
        Intrinsics.checkNotNullParameter(str2, "destFileName");
        यअईओ.इॡॵग r11 = आऔङफ.ओथऱछ;
        पखऊय.ॿऋओह(पखऊय.ओथऱछ(ॺलऎऑ.ॿशऔठ), (CoroutineContext) null, (CoroutineStart) null, new DownloadUtil$download$1(zipUrl, str4, str2, r4, null), 3);
    }

    public static boolean m٨٥٢(File file) {
        File[] fileArrListFiles;
        if (file != null) {
            try {
                if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                    for (File file2 : fileArrListFiles) {
                        if (m٨٥٢(file2)) {
                        }
                    }
                }
                return file.delete();
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
        return false;
    }

    public static boolean m٨٥٣(String str) {
        CharSequence charSequenceSubSequence;
        if (str != null && str.length() != 0) {
            try {
                String host = new URI(str).getHost();
                if (host != null) {
                    String lowerCase = host.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    ArrayList arrayList = f٩٩٦;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        String lowerCase2 = StringsKt.थणतख़((String) obj).toString().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        char[] cArr = {'.'};
                        Intrinsics.checkNotNullParameter(lowerCase2, "<this>");
                        Intrinsics.checkNotNullParameter(cArr, "chars");
                        int length = lowerCase2.length();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                charSequenceSubSequence = "";
                                break;
                            }
                            if (!घसथॼ.थछबॼ(cArr, lowerCase2.charAt(i2))) {
                                charSequenceSubSequence = lowerCase2.subSequence(i2, lowerCase2.length());
                                break;
                            }
                            i2++;
                        }
                        String string = charSequenceSubSequence.toString();
                        if (string.length() != 0) {
                            if (!Intrinsics.ओथऱछ(lowerCase, string)) {
                                if (kotlin.text.ङऎअइ.ळउॷठ(lowerCase, FileAttachment.KEY_DOT + string, false)) {
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return false;
        }
        return true;
    }

    public static void m٨٥٤() {
        try {
            File file = new File(m٨٤٩());
            if (file.exists()) {
                return;
            }
            file.mkdirs();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void m٨٥٥(C٠٣٥٩ r4, ModularWrapper modularWrapper) {
        CocosResManager$downloadGame$1 cocosResManager$downloadGame$1 = new Function1<List<? extends ModularInfo>, Unit>() { // from class: com.hl.cocos.manager.CocosResManager$downloadGame$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<ModularInfo>) obj);
                return Unit.ओथऱछ;
            }

            public final void invoke(List<ModularInfo> list) {
            }
        };
        r4.getClass();
        यअईओ.इॡॵग r1 = आऔङफ.ओथऱछ;
        पखऊय.ॿऋओह(r4, ॺलऎऑ.ॿशऔठ, (CoroutineStart) null, new CocosResManager$downloadGame$2(modularWrapper, r4, cocosResManager$downloadGame$1, null), 2);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof C٠٣٥٩);
    }

    public final CoroutineContext getCoroutineContext() {
        return this.f١٠٠٠.ॿशऔठ;
    }

    public final int hashCode() {
        return -534486377;
    }

    public final String toString() {
        return "CocosResManager";
    }

    /* JADX WARN: Code duplicated, block: B:75:0x012c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0143  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0075, code lost:
    
        if (kotlinx.coroutines.पखऊय.छबऩआ(r10, r12, r1) == r2) goto L٩٥;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0110, code lost:
    
        if (kotlinx.coroutines.पखऊय.छबऩआ(r10, r12, r1) == r2) goto L٩٥;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0126, code lost:
    
        if (kotlinx.coroutines.पखऊय.छबऩआ(r10, r12, r1) == r2) goto L٩٥;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x017e, code lost:
    
        if (kotlinx.coroutines.पखऊय.छबऩआ(r10, r12, r1) == r2) goto L٩٥;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0194, code lost:
    
        if (kotlinx.coroutines.पखऊय.छबऩआ(r10, r12, r1) == r2) goto L٩٥;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m٨٥٦(ModularInfo modularInfo, com.dika.mobile.room.avroom.dialog.game.ञड़ख़ॡ r11, ContinuationImpl continuationImpl) throws IllegalStateException, NoSuchElementException {
        CocosResManager$providerFilePath$1 cocosResManager$providerFilePath$1;
        String upperCase;
        File file;
        C٠٣٥٩ r12;
        ॼॡञळ.ञड़ख़ॡ r13;
        CocosResManager$providerFilePath$8 cocosResManager$providerFilePath$8;
        C٠٣٥٩ r14;
        if (continuationImpl instanceof CocosResManager$providerFilePath$1) {
            cocosResManager$providerFilePath$1 = (CocosResManager$providerFilePath$1) continuationImpl;
            int i = cocosResManager$providerFilePath$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cocosResManager$providerFilePath$1.label = i - Integer.MIN_VALUE;
            } else {
                cocosResManager$providerFilePath$1 = new CocosResManager$providerFilePath$1(this, continuationImpl);
            }
        } else {
            cocosResManager$providerFilePath$1 = new CocosResManager$providerFilePath$1(this, continuationImpl);
        }
        Object obj = cocosResManager$providerFilePath$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (cocosResManager$providerFilePath$1.label) {
            case 0:
                थछबॼ.षग़य़ख(obj);
                if (modularInfo.isZipFile()) {
                    String zipUrl = modularInfo.getZipUrl();
                    if (zipUrl == null || zipUrl.length() == 0) {
                        यअईओ.इॡॵग r10 = आऔङफ.ओथऱछ;
                        ॼॡञळ.ञड़ख़ॡ r15 = छकवध.ओथऱछ;
                        CocosResManager$providerFilePath$3 cocosResManager$providerFilePath$3 = new CocosResManager$providerFilePath$3(r11, null);
                        cocosResManager$providerFilePath$1.label = 2;
                    } else {
                        String zipMd5 = modularInfo.getZipMd5();
                        if (zipMd5 != null) {
                            upperCase = zipMd5.toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        } else {
                            upperCase = null;
                        }
                        if (upperCase == null || upperCase.length() == 0) {
                            यअईओ.इॡॵग r16 = आऔङफ.ओथऱछ;
                            ॼॡञळ.ञड़ख़ॡ r17 = छकवध.ओथऱछ;
                            CocosResManager$providerFilePath$4 cocosResManager$providerFilePath$4 = new CocosResManager$providerFilePath$4(r11, null);
                            cocosResManager$providerFilePath$1.label = 3;
                        } else {
                            try {
                                file = new File(इॡॵग.ऍरछय(m٨٤٩(), upperCase));
                            } catch (Exception e) {
                                e.printStackTrace();
                                file = null;
                            }
                            if (file != null && file.exists()) {
                                if (file.isDirectory()) {
                                    Long packageSize = modularInfo.getPackageSize();
                                    long j = m٨٤٨(file);
                                    if (packageSize != null && packageSize.longValue() == j) {
                                        File[] fileArrListFiles = file.listFiles();
                                        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                                            यअईओ.इॡॵग r18 = आऔङफ.ओथऱछ;
                                            ॼॡञळ.ञड़ख़ॡ r19 = छकवध.ओथऱछ;
                                            CocosResManager$providerFilePath$6 cocosResManager$providerFilePath$6 = new CocosResManager$providerFilePath$6(r11, null);
                                            cocosResManager$providerFilePath$1.label = 5;
                                        } else {
                                            for (File file2 : fileArrListFiles) {
                                                if (file2.isFile() && Intrinsics.ओथऱछ(file2.getName(), "index.html")) {
                                                    यअईओ.इॡॵग r110 = आऔङफ.ओथऱछ;
                                                    ॼॡञळ.ञड़ख़ॡ r111 = छकवध.ओथऱछ;
                                                    CocosResManager$providerFilePath$7 cocosResManager$providerFilePath$7 = new CocosResManager$providerFilePath$7(r11, file2, null);
                                                    cocosResManager$providerFilePath$1.label = 6;
                                                }
                                            }
                                        }
                                    } else {
                                        यअईओ.इॡॵग r112 = आऔङफ.ओथऱछ;
                                        r13 = छकवध.ओथऱछ;
                                        cocosResManager$providerFilePath$8 = new CocosResManager$providerFilePath$8(r11, null);
                                        cocosResManager$providerFilePath$1.L$0 = this;
                                        cocosResManager$providerFilePath$1.L$1 = modularInfo;
                                        cocosResManager$providerFilePath$1.label = 7;
                                        if (पखऊय.छबऩआ(r13, cocosResManager$providerFilePath$8, cocosResManager$providerFilePath$1) != coroutineSingletons) {
                                            r14 = this;
                                            r14.getClass();
                                            m٨٥١(modularInfo);
                                        }
                                    }
                                    break;
                                } else {
                                    यअईओ.इॡॵग r113 = आऔङफ.ओथऱछ;
                                    r13 = छकवध.ओथऱछ;
                                    cocosResManager$providerFilePath$8 = new CocosResManager$providerFilePath$8(r11, null);
                                    cocosResManager$providerFilePath$1.L$0 = this;
                                    cocosResManager$providerFilePath$1.L$1 = modularInfo;
                                    cocosResManager$providerFilePath$1.label = 7;
                                    if (पखऊय.छबऩआ(r13, cocosResManager$providerFilePath$8, cocosResManager$providerFilePath$1) != coroutineSingletons) {
                                        r14 = this;
                                        r14.getClass();
                                        m٨٥١(modularInfo);
                                    }
                                }
                                return Unit.ओथऱछ;
                            }
                            यअईओ.इॡॵग r114 = आऔङफ.ओथऱछ;
                            ॼॡञळ.ञड़ख़ॡ r115 = छकवध.ओथऱछ;
                            CocosResManager$providerFilePath$5 cocosResManager$providerFilePath$5 = new CocosResManager$providerFilePath$5(r11, null);
                            cocosResManager$providerFilePath$1.L$0 = this;
                            cocosResManager$providerFilePath$1.L$1 = modularInfo;
                            cocosResManager$providerFilePath$1.label = 4;
                            if (पखऊय.छबऩआ(r115, cocosResManager$providerFilePath$5, cocosResManager$providerFilePath$1) != coroutineSingletons) {
                                r12 = this;
                                r12.getClass();
                                m٨٥١(modularInfo);
                                return Unit.ओथऱछ;
                            }
                        }
                    }
                    break;
                } else {
                    यअईओ.इॡॵग r116 = आऔङफ.ओथऱछ;
                    ॼॡञळ.ञड़ख़ॡ r117 = छकवध.ओथऱछ;
                    CocosResManager$providerFilePath$2 cocosResManager$providerFilePath$2 = new CocosResManager$providerFilePath$2(r11, null);
                    cocosResManager$providerFilePath$1.label = 1;
                    break;
                }
                return coroutineSingletons;
            case 1:
                थछबॼ.षग़य़ख(obj);
                return Unit.ओथऱछ;
            case 2:
                थछबॼ.षग़य़ख(obj);
                return Unit.ओथऱछ;
            case 3:
                थछबॼ.षग़य़ख(obj);
                return Unit.ओथऱछ;
            case 4:
                modularInfo = (ModularInfo) cocosResManager$providerFilePath$1.L$1;
                r12 = (C٠٣٥٩) cocosResManager$providerFilePath$1.L$0;
                थछबॼ.षग़य़ख(obj);
                r12.getClass();
                m٨٥١(modularInfo);
                return Unit.ओथऱछ;
            case 5:
                थछबॼ.षग़य़ख(obj);
                return Unit.ओथऱछ;
            case 6:
                थछबॼ.षग़य़ख(obj);
                return Unit.ओथऱछ;
            case 7:
                modularInfo = (ModularInfo) cocosResManager$providerFilePath$1.L$1;
                r14 = (C٠٣٥٩) cocosResManager$providerFilePath$1.L$0;
                थछबॼ.षग़य़ख(obj);
                r14.getClass();
                m٨٥١(modularInfo);
                return Unit.ओथऱछ;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        if (m٨٥٦(r6, r7, r0) == r1) goto L٢٨;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        if (kotlinx.coroutines.पखऊय.छबऩआ(r6, r8, r0) == r1) goto L٢٨;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m٨٥٧(ModularInfo modularInfo, com.dika.mobile.room.avroom.dialog.game.ञड़ख़ॡ r7, ContinuationImpl continuationImpl) throws Exception {
        CocosResManager$verifyGame$1 cocosResManager$verifyGame$1;
        if (continuationImpl instanceof CocosResManager$verifyGame$1) {
            cocosResManager$verifyGame$1 = (CocosResManager$verifyGame$1) continuationImpl;
            int i = cocosResManager$verifyGame$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cocosResManager$verifyGame$1.label = i - Integer.MIN_VALUE;
            } else {
                cocosResManager$verifyGame$1 = new CocosResManager$verifyGame$1(this, continuationImpl);
            }
        } else {
            cocosResManager$verifyGame$1 = new CocosResManager$verifyGame$1(this, continuationImpl);
        }
        Object obj = cocosResManager$verifyGame$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = cocosResManager$verifyGame$1.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    r7 = (Function2) cocosResManager$verifyGame$1.L$0;
                    थछबॼ.षग़य़ख(obj);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    थछबॼ.षग़य़ख(obj);
                }
                return Unit.ओथऱछ;
            }
            थछबॼ.षग़य़ख(obj);
            cocosResManager$verifyGame$1.L$0 = r7;
            cocosResManager$verifyGame$1.label = 1;
        } catch (Exception e) {
            if (e instanceof NoSuchElementException) {
                throw e;
            }
            e.printStackTrace();
            यअईओ.इॡॵग r6 = आऔङफ.ओथऱछ;
            ॼॡञळ.ञड़ख़ॡ r8 = छकवध.ओथऱछ;
            CocosResManager$verifyGame$2 cocosResManager$verifyGame$2 = new CocosResManager$verifyGame$2(r7, null);
            cocosResManager$verifyGame$1.L$0 = null;
            cocosResManager$verifyGame$1.label = 2;
        }
        return Unit.ओथऱछ;
    }
}