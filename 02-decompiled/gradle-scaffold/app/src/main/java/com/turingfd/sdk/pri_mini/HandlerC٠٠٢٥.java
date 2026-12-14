package com.turingfd.sdk.pri_mini;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.tongdaxing.xchat_framework.coremanager.IAppInfoCore;
import com.tongdaxing.xchat_framework.http_image.http.Request;
import io.agora.base.internal.voiceengine.earmonitor.HardwareEarMonitorUtils;
import io.agora.rtc2.internal.Marshallable;
import io.agora.rtc2.internal.RtcEngineEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.reflect.AbstractC٠٤٧١;
import org.slf4j.Marker;
import org.slf4j.helpers.AbstractC١١٥٣;
import p٠٣٣.AbstractC١٣٠٧;
import top.zibin.luban.io.C١٢١٠;

public final class HandlerC٠٠٢٥ extends Handler {

    public final C٠٠٤٤ f٤٢;

    public final int f٤٣;

    public final com.tencent.bugly.proguard.ङऎअइ f٤٤;

    public int f٤٥;

    public final आॻख़ऱ.ईॽॺड f٤٦;

    public int f٤٧;

    public final Hickory f٤٨;

    public HandlerC٠٠٢٥(Looper looper, C٠٠٤٤ r2, com.tencent.bugly.proguard.ङऎअइ r3, int i) {
        super(looper);
        this.f٤٧ = 1;
        this.f٤٥ = 1;
        this.f٤٦ = new आॻख़ऱ.ईॽॺड();
        this.f٤٢ = r2;
        Hickory hickory = new Hickory();
        this.f٤٨ = hickory;
        hickory.f = 90;
        this.f٤٤ = r3;
        this.f٤٣ = i;
    }

    public final void handleMessage(Message message) {
        Context context;
        Context context2;
        int i = message.what;
        if (i == 1) {
            System.currentTimeMillis();
            synchronized (AbstractC٠٠٤٢.class) {
                context = AbstractC٠٠٤٢.f١٠٧;
            }
            if (TextUtils.isEmpty(AbstractC٠٠٢٤.m١٣٦(context))) {
                m١٣٧(context);
                return;
            }
            return;
        }
        if (i != 2) {
            return;
        }
        C٠٠٦٧ r6 = (C٠٠٦٧) message.obj;
        C١٢١٠ r0 = r6.f١٧٠;
        synchronized (AbstractC٠٠٤٢.class) {
            context2 = AbstractC٠٠٤٢.f١٠٧;
        }
        if (TextUtils.isEmpty(AbstractC٠٠٢٤.m١٣٦(context2))) {
            C٠٠٩٨ r1 = m١٣٧(context2);
            if (r1.f٢٧٥ != 0) {
                r0.m٣٢٣٥(r1);
                return;
            }
        }
        C٠٠٩٨ r2 = m١٣٨(context2, r6);
        आॻख़ऱ.ईॽॺड r3 = r6.f١٧١;
        int i2 = 0;
        if (r3 == null) {
            r3 = this.f٤٦;
        }
        while (i2 < this.f٤٣ && r3.m٣١١(r2)) {
            i2++;
            r2 = m١٣٨(context2, r6);
        }
        r6.f١٧٠.m٣٢٣٥(r2);
    }

    /* JADX WARN: Code duplicated, block: B:214:0x031a  */
    /* JADX WARN: Code duplicated, block: B:221:0x0342  */
    /* JADX WARN: Code duplicated, block: B:223:0x034e  */
    /* JADX WARN: Code duplicated, block: B:225:0x0356  */
    /* JADX WARN: Code duplicated, block: B:262:0x0120 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x0335 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:56:0x0119  */
    /* JADX WARN: Code duplicated, block: B:61:0x0132  */
    /* JADX WARN: Code duplicated, block: B:62:0x0133 A[Catch: all -> 0x013b, TRY_LEAVE, TryCatch #18 {all -> 0x013b, blocks: (B:59:0x0120, B:62:0x0133), top: B:262:0x0120 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x013d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0165 A[Catch: all -> 0x01a7, TryCatch #8 {all -> 0x01a7, blocks: (B:67:0x015b, B:69:0x0165, B:70:0x016c), top: B:247:0x015b }] */
    /* JADX WARN: Code duplicated, block: B:74:0x018a A[Catch: all -> 0x01a6, TryCatch #6 {all -> 0x01a6, blocks: (B:72:0x0180, B:74:0x018a, B:75:0x0191), top: B:243:0x0180 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:95:0x01dd  */
    /* JADX WARN: Code restructure failed: missing block: B:309:?, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C٠٠٩٨ m١٣٧(Context context) {
        int i;
        long j;
        String string;
        int iIntValue;
        File[] fileArrListFiles;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String string2;
        C٠٠٦٧ r2;
        C٠٠٩٨ r0;
        Norma norma;
        CharSequence charSequence;
        CharSequence[] charSequenceArrSplit;
        File rootDirectory;
        File dataDirectory;
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader;
        System.currentTimeMillis();
        String str8 = AbstractC٠٠٢٤.f٣٩;
        AtomicReference atomicReference = AbstractC٠٠٥٢.f١٣٦;
        int i2 = -1;
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            i = displayMetrics.widthPixels;
        } catch (Throwable unused) {
            i = -1;
        }
        try {
            WindowManager windowManager2 = (WindowManager) context.getSystemService("window");
            DisplayMetrics displayMetrics2 = new DisplayMetrics();
            windowManager2.getDefaultDisplay().getMetrics(displayMetrics2);
            i2 = displayMetrics2.heightPixels;
        } catch (Throwable unused2) {
        }
        if (i < i2) {
            int i3 = i;
            i = i2;
            i2 = i3;
        }
        Csuper csuper = new Csuper();
        csuper.L = "";
        csuper.d = IAppInfoCore.BANNED_ALL;
        csuper.e = IAppInfoCore.BANNED_ALL;
        csuper.f = 92;
        csuper.g = "D97A2DB9093760EF";
        csuper.h = 90;
        StringBuilder sb = AbstractC١٣٠٧.m٣٣٩٩("");
        sb.append(com.bumptech.glide.ॺलऎऑ.रझॵऋ);
        csuper.i = sb.toString();
        csuper.j = 2;
        csuper.k = 201;
        csuper.l = false;
        try {
            csuper.m = context.getPackageName();
        } catch (Throwable unused3) {
        }
        csuper.o = Build.VERSION.SDK_INT;
        csuper.q = (short) 2052;
        csuper.r = 1;
        CharSequence charSequence2 = null;
        try {
            throw null;
        } catch (Exception unused4) {
            int i4 = AbstractC٠٠٦٢.f١٦٣;
            csuper.V = "";
            StringBuilder sb2 = AbstractC١٣٠٧.m٣٣٩٩("");
            long j2 = AbstractC١١٥٣.f٢٨٣١;
            long blockSize = 0;
            try {
                if (-1 == j2) {
                    try {
                        inputStreamReader = new InputStreamReader(new FileInputStream("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq"), Request.DEFAULT_PARAMS_ENCODING);
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader);
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    inputStreamReader.close();
                                    bufferedReader.close();
                                    try {
                                        inputStreamReader.close();
                                        bufferedReader.close();
                                    } catch (IOException e) {
                                        आजॡॾ.ॺलऎऑ.ङऎअइ(e.getMessage());
                                        आजॡॾ.ॺलऎऑ.इरउच(e);
                                    }
                                    j2 = 0;
                                } else {
                                    String strTrim = line.trim();
                                    j = strTrim.length() > 0 ? Long.parseLong(strTrim) : 0L;
                                    try {
                                        inputStreamReader.close();
                                        bufferedReader.close();
                                    } catch (IOException e2) {
                                        e = e2;
                                        आजॡॾ.ॺलऎऑ.ङऎअइ(e.getMessage());
                                        आजॡॾ.ॺलऎऑ.इरउच(e);
                                        j2 = j;
                                        AbstractC١١٥٣.f٢٨٣١ = j2;
                                        sb2.append(j2);
                                        string = sb2.toString();
                                        if (string == null) {
                                            string = "";
                                        }
                                        csuper.t = string;
                                        if (AbstractC١١٥٣.f٢٨٢٧ == null) {
                                            try {
                                                fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new androidx.multidex.षग़य़ख(1));
                                                if (fileArrListFiles == null) {
                                                    AbstractC١١٥٣.f٢٨٢٧ = Integer.valueOf(fileArrListFiles.length);
                                                    iIntValue = AbstractC١١٥٣.f٢٨٢٧.intValue();
                                                }
                                            } catch (Throwable unused5) {
                                            }
                                            iIntValue = 1;
                                        } else {
                                            iIntValue = AbstractC١١٥٣.f٢٨٢٧.intValue();
                                        }
                                        csuper.u = iIntValue;
                                        csuper.v = i + Marker.ANY_MARKER + i2;
                                        rootDirectory = Environment.getRootDirectory();
                                        if (!rootDirectory.exists()) {
                                            rootDirectory = new File("/system");
                                        }
                                        StatFs statFs = new StatFs(rootDirectory.getPath());
                                        long blockSize2 = ((long) statFs.getBlockSize()) * ((long) statFs.getBlockCount());
                                        try {
                                            dataDirectory = Environment.getDataDirectory();
                                            if (!dataDirectory.exists()) {
                                                dataDirectory = new File("/data");
                                            }
                                            StatFs statFs2 = new StatFs(dataDirectory.getPath());
                                            blockSize = ((long) statFs2.getBlockSize()) * ((long) statFs2.getBlockCount());
                                        } catch (Throwable unused6) {
                                        }
                                        blockSize += blockSize2;
                                        csuper.x = blockSize;
                                        str = Build.BRAND;
                                        if (str == null) {
                                            str = "";
                                        }
                                        csuper.z = str;
                                        str2 = Build.VERSION.INCREMENTAL;
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        csuper.A = str2;
                                        str3 = Build.VERSION.RELEASE;
                                        if (str3 == null) {
                                            str3 = "";
                                        }
                                        csuper.B = str3;
                                        csuper.P = "1.0.0";
                                        csuper.Q = 1;
                                        csuper.R = "";
                                        str4 = Build.MANUFACTURER;
                                        if (str4 == null) {
                                            str4 = "UNKNOWN";
                                        }
                                        csuper.E = str4;
                                        csuper.H = 0;
                                        csuper.I = 0;
                                        str5 = Build.DEVICE;
                                        if (str5 == null) {
                                            str5 = "";
                                        }
                                        csuper.S = str5;
                                        str6 = Build.BOARD;
                                        if (str6 == null) {
                                            str6 = "";
                                        }
                                        csuper.T = str6;
                                        throw null;
                                    }
                                    j2 = j;
                                    AbstractC١١٥٣.f٢٨٣١ = j2;
                                }
                            } catch (IOException unused7) {
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (bufferedReader != null) {
                                    j = 0;
                                    bufferedReader.close();
                                } else {
                                    j = 0;
                                }
                                j2 = j;
                                AbstractC١١٥٣.f٢٨٣١ = j2;
                                sb2.append(j2);
                                string = sb2.toString();
                                if (string == null) {
                                    string = "";
                                }
                                csuper.t = string;
                                if (AbstractC١١٥٣.f٢٨٢٧ == null) {
                                    fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new androidx.multidex.षग़य़ख(1));
                                    if (fileArrListFiles == null) {
                                        AbstractC١١٥٣.f٢٨٢٧ = Integer.valueOf(fileArrListFiles.length);
                                        iIntValue = AbstractC١١٥٣.f٢٨٢٧.intValue();
                                    }
                                    iIntValue = 1;
                                } else {
                                    iIntValue = AbstractC١١٥٣.f٢٨٢٧.intValue();
                                }
                                csuper.u = iIntValue;
                                csuper.v = i + Marker.ANY_MARKER + i2;
                                rootDirectory = Environment.getRootDirectory();
                                if (!rootDirectory.exists()) {
                                    rootDirectory = new File("/system");
                                }
                                StatFs statFs3 = new StatFs(rootDirectory.getPath());
                                long blockSize3 = ((long) statFs3.getBlockSize()) * ((long) statFs3.getBlockCount());
                                dataDirectory = Environment.getDataDirectory();
                                if (!dataDirectory.exists()) {
                                    dataDirectory = new File("/data");
                                }
                                StatFs statFs4 = new StatFs(dataDirectory.getPath());
                                blockSize = ((long) statFs4.getBlockSize()) * ((long) statFs4.getBlockCount());
                                blockSize += blockSize3;
                                csuper.x = blockSize;
                                str = Build.BRAND;
                                if (str == null) {
                                    str = "";
                                }
                                csuper.z = str;
                                str2 = Build.VERSION.INCREMENTAL;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                csuper.A = str2;
                                str3 = Build.VERSION.RELEASE;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                csuper.B = str3;
                                csuper.P = "1.0.0";
                                csuper.Q = 1;
                                csuper.R = "";
                                str4 = Build.MANUFACTURER;
                                if (str4 == null) {
                                    str4 = "UNKNOWN";
                                }
                                csuper.E = str4;
                                csuper.H = 0;
                                csuper.I = 0;
                                str5 = Build.DEVICE;
                                if (str5 == null) {
                                    str5 = "";
                                }
                                csuper.S = str5;
                                str6 = Build.BOARD;
                                if (str6 == null) {
                                    str6 = "";
                                }
                                csuper.T = str6;
                                throw null;
                            } catch (Throwable unused8) {
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (bufferedReader != null) {
                                    j = 0;
                                    bufferedReader.close();
                                } else {
                                    j = 0;
                                }
                                j2 = j;
                                AbstractC١١٥٣.f٢٨٣١ = j2;
                                sb2.append(j2);
                                string = sb2.toString();
                                if (string == null) {
                                    string = "";
                                }
                                csuper.t = string;
                                if (AbstractC١١٥٣.f٢٨٢٧ == null) {
                                    fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new androidx.multidex.षग़य़ख(1));
                                    if (fileArrListFiles == null) {
                                        AbstractC١١٥٣.f٢٨٢٧ = Integer.valueOf(fileArrListFiles.length);
                                        iIntValue = AbstractC١١٥٣.f٢٨٢٧.intValue();
                                    }
                                    iIntValue = 1;
                                } else {
                                    iIntValue = AbstractC١١٥٣.f٢٨٢٧.intValue();
                                }
                                csuper.u = iIntValue;
                                csuper.v = i + Marker.ANY_MARKER + i2;
                                rootDirectory = Environment.getRootDirectory();
                                if (!rootDirectory.exists()) {
                                    rootDirectory = new File("/system");
                                }
                                StatFs statFs5 = new StatFs(rootDirectory.getPath());
                                long blockSize4 = ((long) statFs5.getBlockSize()) * ((long) statFs5.getBlockCount());
                                dataDirectory = Environment.getDataDirectory();
                                if (!dataDirectory.exists()) {
                                    dataDirectory = new File("/data");
                                }
                                StatFs statFs6 = new StatFs(dataDirectory.getPath());
                                blockSize = ((long) statFs6.getBlockSize()) * ((long) statFs6.getBlockCount());
                                blockSize += blockSize4;
                                csuper.x = blockSize;
                                str = Build.BRAND;
                                if (str == null) {
                                    str = "";
                                }
                                csuper.z = str;
                                str2 = Build.VERSION.INCREMENTAL;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                csuper.A = str2;
                                str3 = Build.VERSION.RELEASE;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                csuper.B = str3;
                                csuper.P = "1.0.0";
                                csuper.Q = 1;
                                csuper.R = "";
                                str4 = Build.MANUFACTURER;
                                if (str4 == null) {
                                    str4 = "UNKNOWN";
                                }
                                csuper.E = str4;
                                csuper.H = 0;
                                csuper.I = 0;
                                str5 = Build.DEVICE;
                                if (str5 == null) {
                                    str5 = "";
                                }
                                csuper.S = str5;
                                str6 = Build.BOARD;
                                if (str6 == null) {
                                    str6 = "";
                                }
                                csuper.T = str6;
                                throw null;
                            }
                        } catch (IOException unused9) {
                            bufferedReader = null;
                        } catch (Throwable unused10) {
                            bufferedReader = null;
                        }
                    } catch (IOException unused11) {
                        bufferedReader = null;
                        inputStreamReader = null;
                    } catch (Throwable unused12) {
                        bufferedReader = null;
                        inputStreamReader = null;
                    }
                }
            } catch (IOException e3) {
                e = e3;
                j = 0;
            }
            sb2.append(j2);
            string = sb2.toString();
            if (string == null) {
                string = "";
            }
            csuper.t = string;
            if (AbstractC١١٥٣.f٢٨٢٧ == null) {
                fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new androidx.multidex.षग़य़ख(1));
                if (fileArrListFiles == null) {
                    AbstractC١١٥٣.f٢٨٢٧ = Integer.valueOf(fileArrListFiles.length);
                    iIntValue = AbstractC١١٥٣.f٢٨٢٧.intValue();
                }
                iIntValue = 1;
            } else {
                iIntValue = AbstractC١١٥٣.f٢٨٢٧.intValue();
            }
            csuper.u = iIntValue;
            csuper.v = i + Marker.ANY_MARKER + i2;
            try {
                rootDirectory = Environment.getRootDirectory();
                if (!rootDirectory.exists()) {
                    rootDirectory = new File("/system");
                }
                StatFs statFs7 = new StatFs(rootDirectory.getPath());
                long blockSize5 = ((long) statFs7.getBlockSize()) * ((long) statFs7.getBlockCount());
                dataDirectory = Environment.getDataDirectory();
                if (!dataDirectory.exists()) {
                    dataDirectory = new File("/data");
                }
                StatFs statFs8 = new StatFs(dataDirectory.getPath());
                blockSize = ((long) statFs8.getBlockSize()) * ((long) statFs8.getBlockCount());
                blockSize += blockSize5;
            } catch (Throwable unused13) {
            }
            csuper.x = blockSize;
            str = Build.BRAND;
            if (str == null) {
                str = "";
            }
            csuper.z = str;
            str2 = Build.VERSION.INCREMENTAL;
            if (str2 == null) {
                str2 = "";
            }
            csuper.A = str2;
            str3 = Build.VERSION.RELEASE;
            if (str3 == null) {
                str3 = "";
            }
            csuper.B = str3;
            csuper.P = "1.0.0";
            csuper.Q = 1;
            csuper.R = "";
            str4 = Build.MANUFACTURER;
            if (str4 == null) {
                str4 = "UNKNOWN";
            }
            csuper.E = str4;
            csuper.H = 0;
            csuper.I = 0;
            str5 = Build.DEVICE;
            if (str5 == null) {
                str5 = "";
            }
            csuper.S = str5;
            str6 = Build.BOARD;
            if (str6 == null) {
                str6 = "";
            }
            csuper.T = str6;
            try {
                throw null;
            } catch (Exception unused14) {
                csuper.U = "";
                try {
                    throw null;
                } catch (Exception unused15) {
                    csuper.W = "";
                    try {
                        throw null;
                    } catch (Exception unused16) {
                        csuper.X = "";
                        try {
                            throw null;
                        } catch (Exception unused17) {
                            csuper.Y = "";
                            try {
                                str7 = (String) Class.forName("android.os.Build").getMethod("getRadioVersion", (Class[]) null).invoke((Object) null, (Object[]) null);
                            } catch (Throwable th) {
                                आजॡॾ.ॺलऎऑ.ङऎअइ(th);
                                str7 = "";
                            }
                            if (str7 == null) {
                                str7 = "";
                            }
                            csuper.Z = str7;
                            try {
                                throw null;
                            } catch (Exception unused18) {
                                csuper.F = "";
                                try {
                                    throw null;
                                } catch (Exception unused19) {
                                    csuper.b0 = "";
                                    try {
                                        throw null;
                                    } catch (Exception unused20) {
                                        csuper.G = "";
                                        try {
                                            throw null;
                                        } catch (Exception unused21) {
                                            csuper.C = "";
                                            try {
                                                throw null;
                                            } catch (Exception unused22) {
                                                csuper.D = "";
                                                try {
                                                    FileInputStream fileInputStream = new FileInputStream("/proc/version");
                                                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(fileInputStream), Marshallable.PROTO_PACKET_SIZE);
                                                    StringBuilder sb3 = new StringBuilder("");
                                                    while (true) {
                                                        try {
                                                            try {
                                                                String line2 = bufferedReader2.readLine();
                                                                if (line2 == null) {
                                                                    break;
                                                                }
                                                                sb3.append(line2);
                                                            } catch (Throwable th2) {
                                                                try {
                                                                    आजॡॾ.ॺलऎऑ.ङऎअइ(th2);
                                                                    bufferedReader2.close();
                                                                } catch (Throwable th3) {
                                                                    try {
                                                                        bufferedReader2.close();
                                                                    } catch (Throwable th4) {
                                                                        आजॡॾ.ॺलऎऑ.ङऎअइ(th4);
                                                                    }
                                                                    try {
                                                                        fileInputStream.close();
                                                                        throw th3;
                                                                    } catch (Throwable th5) {
                                                                        आजॡॾ.ॺलऎऑ.ङऎअइ(th5);
                                                                        throw th3;
                                                                    }
                                                                }
                                                            }
                                                        } catch (Throwable th6) {
                                                            आजॡॾ.ॺलऎऑ.ङऎअइ(th6);
                                                        }
                                                    }
                                                    bufferedReader2.close();
                                                    try {
                                                        fileInputStream.close();
                                                    } catch (Throwable th7) {
                                                        आजॡॾ.ॺलऎऑ.ङऎअइ(th7);
                                                    }
                                                    string2 = sb3.toString();
                                                } catch (Throwable th8) {
                                                    आजॡॾ.ॺलऎऑ.ङऎअइ(th8);
                                                    string2 = "";
                                                }
                                                if (string2 == null) {
                                                    string2 = "";
                                                }
                                                csuper.c0 = string2;
                                                csuper.J = false;
                                                csuper.d0 = 0;
                                                try {
                                                    String str9 = Build.MANUFACTURER;
                                                    if (!TextUtils.isEmpty(str9)) {
                                                        String lowerCase = str9.toLowerCase(Locale.ENGLISH);
                                                        try {
                                                            if (lowerCase.contains(HardwareEarMonitorUtils.MANUFACTURER_HUAWEI) || lowerCase.contains(HardwareEarMonitorUtils.MANUFACTURER_XIAOMI)) {
                                                                throw null;
                                                            }
                                                            if (lowerCase.contains("gionee")) {
                                                                try {
                                                                    throw null;
                                                                } catch (Exception unused23) {
                                                                    if (TextUtils.isEmpty("")) {
                                                                        throw null;
                                                                    }
                                                                    charSequence2 = "";
                                                                    csuper.e0 = charSequence2 != null ? charSequence2 : "";
                                                                    C٠٠٣٤ r1 = new C٠٠٣٤(1, RtcEngineEvent.EvtType.EVT_LOOKUP_CHANNEL_SUCCESS, 0);
                                                                    r1.f٨٤ = csuper;
                                                                    r1.f٧٩ = new Fig();
                                                                    r2 = new C٠٠٦٧(r1);
                                                                    synchronized (AbstractC٠٠٤٢.class) {
                                                                        r0 = m١٣٨(AbstractC٠٠٤٢.f١٠٧, r2);
                                                                        if (r0.f٢٧٥ == 0) {
                                                                            return r0;
                                                                        }
                                                                        norma = com.google.firebase.षग़य़ख.षग़य़ख(r0.f٢٧٨, r2.f١٦٨);
                                                                        if (norma instanceof Fig) {
                                                                            return C٠٠٩٨.m٣٣٧(-11);
                                                                        }
                                                                        AbstractC٠٠٢٤.m١٣٥(context, ((Fig) norma).a);
                                                                        return r0;
                                                                    }
                                                                }
                                                            }
                                                            if (lowerCase.contains("vivo")) {
                                                                try {
                                                                    try {
                                                                        throw null;
                                                                    } catch (Exception unused24) {
                                                                        if (TextUtils.isEmpty("") || TextUtils.isEmpty("")) {
                                                                            throw null;
                                                                        }
                                                                        charSequence = "_";
                                                                        charSequence2 = charSequence;
                                                                        csuper.e0 = charSequence2 != null ? charSequence2 : "";
                                                                        C٠٠٣٤ r3 = new C٠٠٣٤(1, RtcEngineEvent.EvtType.EVT_LOOKUP_CHANNEL_SUCCESS, 0);
                                                                        r3.f٨٤ = csuper;
                                                                        r3.f٧٩ = new Fig();
                                                                        r2 = new C٠٠٦٧(r3);
                                                                        synchronized (AbstractC٠٠٤٢.class) {
                                                                            r0 = m١٣٨(AbstractC٠٠٤٢.f١٠٧, r2);
                                                                            if (r0.f٢٧٥ == 0) {
                                                                                return r0;
                                                                            }
                                                                            norma = com.google.firebase.षग़य़ख.षग़य़ख(r0.f٢٧٨, r2.f١٦٨);
                                                                            if (norma instanceof Fig) {
                                                                                return C٠٠٩٨.m٣٣٧(-11);
                                                                            }
                                                                            AbstractC٠٠٢٤.m١٣٥(context, ((Fig) norma).a);
                                                                            return r0;
                                                                        }
                                                                    }
                                                                } catch (Exception unused25) {
                                                                    throw null;
                                                                }
                                                            }
                                                            if (lowerCase.contains("meizu")) {
                                                                throw null;
                                                            }
                                                            if (lowerCase.contains("lenovo")) {
                                                                try {
                                                                    throw null;
                                                                } catch (Exception unused26) {
                                                                    charSequence = (TextUtils.isEmpty("") || (charSequenceArrSplit = "".split("_")) == null || charSequenceArrSplit.length <= 0) ? null : charSequenceArrSplit[0];
                                                                    if (TextUtils.isEmpty(charSequence)) {
                                                                        throw null;
                                                                    }
                                                                    charSequence2 = charSequence;
                                                                    csuper.e0 = charSequence2 != null ? charSequence2 : "";
                                                                    C٠٠٣٤ r4 = new C٠٠٣٤(1, RtcEngineEvent.EvtType.EVT_LOOKUP_CHANNEL_SUCCESS, 0);
                                                                    r4.f٨٤ = csuper;
                                                                    r4.f٧٩ = new Fig();
                                                                    r2 = new C٠٠٦٧(r4);
                                                                    synchronized (AbstractC٠٠٤٢.class) {
                                                                        r0 = m١٣٨(AbstractC٠٠٤٢.f١٠٧, r2);
                                                                        if (r0.f٢٧٥ == 0) {
                                                                            return r0;
                                                                        }
                                                                        norma = com.google.firebase.षग़य़ख.षग़य़ख(r0.f٢٧٨, r2.f١٦٨);
                                                                        if (norma instanceof Fig) {
                                                                            return C٠٠٩٨.m٣٣٧(-11);
                                                                        }
                                                                        AbstractC٠٠٢٤.m١٣٥(context, ((Fig) norma).a);
                                                                        return r0;
                                                                    }
                                                                }
                                                            }
                                                            if (lowerCase.contains("letv")) {
                                                                throw null;
                                                            }
                                                        } catch (Exception unused27) {
                                                        }
                                                        charSequence2 = "";
                                                    }
                                                } catch (Exception e4) {
                                                    आजॡॾ.ॺलऎऑ.ङऎअइ(e4);
                                                }
                                                csuper.e0 = charSequence2 != null ? charSequence2 : "";
                                                C٠٠٣٤ r5 = new C٠٠٣٤(1, RtcEngineEvent.EvtType.EVT_LOOKUP_CHANNEL_SUCCESS, 0);
                                                r5.f٨٤ = csuper;
                                                r5.f٧٩ = new Fig();
                                                r2 = new C٠٠٦٧(r5);
                                                synchronized (AbstractC٠٠٤٢.class) {
                                                    r0 = m١٣٨(AbstractC٠٠٤٢.f١٠٧, r2);
                                                    if (r0.f٢٧٥ == 0) {
                                                        return r0;
                                                    }
                                                    norma = com.google.firebase.षग़य़ख.षग़य़ख(r0.f٢٧٨, r2.f١٦٨);
                                                    if (norma instanceof Fig) {
                                                        return C٠٠٩٨.m٣٣٧(-11);
                                                    }
                                                    AbstractC٠٠٢٤.m١٣٥(context, ((Fig) norma).a);
                                                    return r0;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01c6 A[PHI: r8
      0x01c6: PHI (r8v5 com.google.android.gms.cloudmessaging.छऎएध) = 
      (r8v4 com.google.android.gms.cloudmessaging.छऎएध)
      (r8v4 com.google.android.gms.cloudmessaging.छऎएध)
      (r8v11 com.google.android.gms.cloudmessaging.छऎएध)
     binds: [B:87:0x0188, B:89:0x018b, B:101:0x01bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:114:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:116:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:120:0x01e7 A[Catch: UnsupportedEncodingException -> 0x01f2, TryCatch #1 {UnsupportedEncodingException -> 0x01f2, blocks: (B:117:0x01dd, B:121:0x01ed, B:120:0x01e7), top: B:169:0x01dd }] */
    /* JADX WARN: Code duplicated, block: B:124:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:135:0x0208  */
    /* JADX WARN: Code duplicated, block: B:148:0x0229  */
    /* JADX WARN: Code duplicated, block: B:182:0x0234 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:? A[LOOP:0: B:147:0x0227->B:183:?, LOOP_END, SYNTHETIC] */
    public final C٠٠٩٨ m١٣٨(Context context, C٠٠٦٧ r18) {
        com.google.android.gms.cloudmessaging.छऎएध r8;
        int i;
        byte[] bArr;
        C٠٠٩٨ r5;
        Gooseberry gooseberry;
        byte[] bArr2;
        int i2;
        byte[] bArr3;
        Ginkgo ginkgo;
        ArrayList<Flat> arrayList;
        int size;
        int i3;
        Flat flat;
        String str;
        byte[] bytes;
        byte[] bArr4;
        int i4 = r18.f١٦٩;
        byte[] bArr5 = r18.f١٦٧;
        if (bArr5 == null) {
            Csuper csuper = r18.f١٧٣;
            C٠٠٣٩ r6 = new C٠٠٣٩();
            r6.f٩٨ = Request.DEFAULT_PARAMS_ENCODING;
            csuper.a(r6);
            bArr5 = r6.m١٥٤();
        }
        int i5 = this.f٤٧;
        this.f٤٧ = i5 + 1;
        if (i5 >= Integer.MAX_VALUE) {
            this.f٤٧ = 1;
        }
        Cthrow cthrow = new Cthrow();
        cthrow.b = this.f٤٧;
        cthrow.a = i4;
        cthrow.c = 0;
        cthrow.g = 0;
        cthrow.d = bArr5;
        com.tencent.bugly.proguard.ङऎअइ r7 = this.f٤٤;
        synchronized (r7) {
            try {
                if (((com.google.android.gms.cloudmessaging.छऎएध) r7.ळउॷठ) == null) {
                    r7.ऍरछय();
                }
                r8 = (com.google.android.gms.cloudmessaging.छऎएध) r7.ळउॷठ;
            } catch (Throwable th) {
                throw th;
            }
        }
        String str2 = AbstractC٠٠٢٤.m١٣٦(context);
        Hickory hickory = this.f٤٨;
        hickory.e = (String) r8.छकवध;
        hickory.c = str2;
        int i6 = this.f٤٥;
        this.f٤٥ = i6 + 1;
        if (i6 >= Integer.MAX_VALUE) {
            this.f٤٥ = 1;
        }
        Cwhile cwhile = new Cwhile();
        ArrayList<Cthrow> arrayList2 = new ArrayList<>();
        cwhile.d = arrayList2;
        arrayList2.add(cthrow);
        cwhile.a = this.f٤٥;
        cwhile.c = this.f٤٨;
        C٠٠٣٩ r9 = new C٠٠٣٩();
        r9.f٩٨ = Request.DEFAULT_PARAMS_ENCODING;
        cwhile.a(r9);
        byte[] bArr6 = r9.m١٥٤();
        String str3 = cwhile.c.c;
        int i7 = cwhile.a;
        int i8 = cwhile.b;
        Flat flat2 = null;
        try {
            if (bArr6.length <= 50 || (bArr4 = AbstractC٠٤٧١.m١٠١٨(bArr6)) == null || bArr4.length >= bArr6.length) {
                i = 1;
            } else {
                bArr6 = bArr4;
                i = 0;
            }
        } catch (Exception unused) {
            i = 0;
            bArr6 = null;
        }
        if (bArr6 == null) {
            r5 = C٠٠٩٨.m٣٣٧(-13);
        } else {
            byte[] bArr7 = (byte[]) r8.ळउॷठ;
            String str4 = (String) r8.छकवध;
            this.f٤٤.getClass();
            try {
                String str5 = (String) r8.ॺटॸऎ;
                int i9 = AbstractC٠٠٦٢.f١٦٣;
                bArr = आजॡॾ.ॺलऎऑ.नखऴॴ(bArr6, str5 == null ? null : str5.getBytes("utf-8"));
            } catch (UnsupportedEncodingException unused2) {
                bArr = null;
            }
            C٠٠٣٩ r14 = new C٠٠٣٩();
            r14.f٩٨ = Request.DEFAULT_PARAMS_ENCODING;
            r14.m١٥٨(2);
            r14.m١٥٦((byte) 10, 0);
            if (str4 != null) {
                r14.m١٦٥(str4, 1);
            }
            if (i != 0) {
                r14.m١٦٤(i, 2);
            }
            if (str3 != null) {
                r14.m١٦٥(str3, 3);
            }
            r14.m١٦٤(1, 4);
            if (i7 != 0) {
                r14.m١٦٤(i7, 5);
            }
            if (i8 != 0) {
                r14.m١٦٤(i8, 6);
            }
            r14.m١٥٨(2);
            r14.m١٥٦((byte) 11, 0);
            if (bArr7 != null) {
                r14.m١٥٩(bArr7, 1);
            }
            if (bArr != null) {
                r14.m١٥٩(bArr, 2);
            }
            byte[] bArr8 = r14.m١٥٤();
            C٠٠٤٤ r10 = this.f٤٢;
            if (r10 == null) {
                r5 = C٠٠٩٨.m٣٣٧(-5);
            } else {
                try {
                    C٠٠٥٥ r11 = r10.m٢١٢(bArr8);
                    com.bumptech.glide.integration.webp.ञड़ख़ॡ r12 = new com.bumptech.glide.integration.webp.ञड़ख़ॡ();
                    r12.रझॵऋ = r11.f١٤٢;
                    r12.ॺटॸऎ = r11.f١٤٣;
                    r5 = new C٠٠٩٨(r12);
                } catch (Throwable unused3) {
                    r5 = C٠٠٩٨.m٣٣٧(-6);
                }
            }
        }
        if (r5.f٢٧٥ != 0) {
            return r5;
        }
        Grape grape = (Grape) com.google.firebase.षग़य़ख.षग़य़ख(r5.f٢٧٨, new Grape());
        if (grape == null || (gooseberry = grape.a) == null) {
            return C٠٠٩٨.m٣٣٧(-7);
        }
        int i10 = gooseberry.b;
        if (i10 == 2) {
            com.tencent.bugly.proguard.ङऎअइ r2 = this.f٤٤;
            synchronized (r2) {
                r2.ऍरछय();
            }
            return C٠٠٩٨.m٣٣٧(-9);
        }
        if (i10 != 0) {
            return C٠٠٩٨.m٣٣٧(-12);
        }
        int i11 = r18.f١٧٢;
        byte[] bArr9 = grape.b;
        if (bArr9 == null || bArr9.length <= 0) {
            bArr2 = grape.c;
            if (bArr2 != null && bArr2.length != 0) {
                i2 = gooseberry.a;
                if (bArr2.length != 0) {
                    if ((2 & i2) == 0) {
                        this.f٤٤.getClass();
                        try {
                            str = (String) r8.ॺटॸऎ;
                            int i12 = AbstractC٠٠٦٢.f١٦٣;
                            if (str == null) {
                                bytes = null;
                            } else {
                                bytes = str.getBytes("utf-8");
                            }
                            bArr3 = आजॡॾ.ॺलऎऑ.यॿळप(bArr2, bytes);
                        } catch (UnsupportedEncodingException unused4) {
                            bArr3 = null;
                        }
                    } else {
                        bArr3 = bArr2;
                    }
                    if (bArr3 != null || bArr3.length == 0 || ((i2 & 1) == 0 && ((bArr3 = AbstractC٠٤٧١.m١٠٢١(bArr3)) == null || bArr3.length == 0))) {
                        bArr3 = null;
                    }
                } else {
                    bArr3 = null;
                }
                if (bArr3 != null && bArr3.length != 0 && (ginkgo = (Ginkgo) com.google.firebase.षग़य़ख.षग़य़ख(bArr3, new Ginkgo())) != null && (arrayList = ginkgo.c) != null) {
                    size = arrayList.size();
                    i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        flat = (Flat) obj;
                        if (flat.a == i11) {
                            flat2 = flat;
                            break;
                        }
                    }
                }
            }
        } else {
            com.tencent.bugly.proguard.ङऎअइ r13 = this.f٤٤;
            r13.getClass();
            Foxnut foxnut = (Foxnut) com.google.firebase.षग़य़ख.षग़य़ख(bArr9, new Foxnut());
            if (foxnut == null || TextUtils.isEmpty(foxnut.a)) {
                r8 = null;
            } else {
                com.google.android.gms.cloudmessaging.छऎएध r15 = new com.google.android.gms.cloudmessaging.छऎएध((Object) null, (String) r8.ॺटॸऎ, foxnut.a, foxnut.b, 4);
                synchronized (r13) {
                    r13.ळउॷठ = r15;
                }
                r8 = r15;
            }
            if (r8 != null) {
                bArr2 = grape.c;
                if (bArr2 != null) {
                    i2 = gooseberry.a;
                    if (bArr2.length != 0) {
                        if ((2 & i2) == 0) {
                            this.f٤٤.getClass();
                            str = (String) r8.ॺटॸऎ;
                            int i13 = AbstractC٠٠٦٢.f١٦٣;
                            if (str == null) {
                                bytes = null;
                            } else {
                                bytes = str.getBytes("utf-8");
                            }
                            bArr3 = आजॡॾ.ॺलऎऑ.यॿळप(bArr2, bytes);
                        } else {
                            bArr3 = bArr2;
                        }
                        if (bArr3 != null) {
                            bArr3 = null;
                        } else {
                            bArr3 = null;
                        }
                    } else {
                        bArr3 = null;
                    }
                    if (bArr3 != null) {
                        size = arrayList.size();
                        i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            flat = (Flat) obj2;
                            if (flat.a == i11) {
                                flat2 = flat;
                                break;
                            }
                        }
                    }
                }
            }
        }
        if (flat2 == null) {
            return C٠٠٩٨.m٣٣٧(-7);
        }
        int i14 = flat2.d;
        if (i14 == 0 && flat2.e == 0) {
            com.bumptech.glide.integration.webp.ञड़ख़ॡ r0 = new com.bumptech.glide.integration.webp.ञड़ख़ॡ();
            r0.रझॵऋ = 0;
            r0.ॺटॸऎ = flat2.f;
            return new C٠٠٩٨(r0);
        }
        com.bumptech.glide.integration.webp.ञड़ख़ॡ r3 = new com.bumptech.glide.integration.webp.ञड़ख़ॡ();
        r3.रझॵऋ = -14;
        r3.ॿशऔठ = i14;
        r3.ळउॷठ = flat2.e;
        return new C٠٠٩٨(r3);
    }
}