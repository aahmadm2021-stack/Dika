package com.turingfd.sdk.pri_mini;

import android.content.Context;
import android.content.res.Resources;
import android.media.MediaDrm;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.tongdaxing.xchat_framework.coremanager.IAppInfoCore;
import com.tongdaxing.xchat_framework.im.constants.IMError;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.reflect.AbstractC٠٤٧١;
import org.slf4j.helpers.AbstractC١١٥٣;
import p٠٣٣.AbstractC١٣٠٧;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: myUid, Settings
 */

public final class C٠٠٧٧ {

    public C٠٠٨٠ f٢١٠;

    public HandlerC٠١٠٨ f٢١٣;

    public C٠٠٩٥ f٢١٤;

    public static final String f٢٠٦ = इईजऐ.षग़य़ख.रझॵऋ(इईजऐ.षग़य़ख.ॠफ़इळ);

    public static final String f٢٠٧ = इईजऐ.षग़य़ख.रझॵऋ(इईजऐ.षग़य़ख.सणळॷ);

    public static final String f٢٠٤ = इईजऐ.षग़य़ख.रझॵऋ(इईजऐ.षग़य़ख.इजपॻ);

    public static final C٠٠٧٧ f٢٠٥ = new C٠٠٧٧();

    public static final long f٢٠٢ = TimeUnit.MINUTES.toMillis(30);

    public static final int[] f٢٠٣ = {0, 15, 30, 90, 240, 360, 600, 1200, 2400, 3200, 4800, 7200};

    public boolean f٢١١ = false;

    public final Object f٢٠٨ = new Object();

    public final AtomicReference f٢٠٩ = new AtomicReference((Object) null);

    public final AtomicReference f٢١٢ = new AtomicReference(Boolean.FALSE);

    public final AtomicReference f٢١٥ = new AtomicReference((Object) null);

    /* JADX WARN: Code duplicated, block: B:78:0x016f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0178  */
    /* JADX WARN: Code duplicated, block: B:84:0x0180  */
    public static void m٣٠١(C٠٠٧٧ r12) {
        Context context;
        Context context2;
        Context context3;
        long jLongValue;
        C٠٠٢٩ r4;
        String name;
        int i = 0;
        r12.getClass();
        synchronized (AbstractC٠٠٤٢.class) {
            context = AbstractC٠٠٤٢.f١٠٧;
        }
        AbstractC٠٠٣٥.m١٤٨(context, r12.f٢١٤);
        C٠٠٤٣ r2 = C٠٠٤٣.f١١١;
        r2.getClass();
        try {
            System.currentTimeMillis();
            r2.m٢١٠(context);
            System.currentTimeMillis();
            r2.m٢٠٧();
        } catch (Throwable unused) {
        }
        if (r2.m٢١١(39)) {
            r12.f٢١٤.getClass();
            if (TextUtils.isEmpty(C٠٠٩٥.m٣٣٠(context, "405"))) {
                StringBuilder sb = new StringBuilder();
                try {
                    String[] strArrSplit = new String(AbstractC٠١٠٧.m٣٥٣("/proc/self/maps")).split("\n");
                    HashSet hashSet = new HashSet();
                    for (String str : strArrSplit) {
                        String[] strArrSplit2 = str.split(" +");
                        if (strArrSplit2.length >= 2) {
                            String strTrim = strArrSplit2[strArrSplit2.length - 1].trim();
                            try {
                                File file = new File(strTrim);
                                if (file.exists()) {
                                    name = file.getName();
                                    if (name != null && name.contains("res") && name.endsWith(".apk") && !name.contains("mediatek") && !TextUtils.equals("/system/framework/framework-res.apk", strTrim) && !hashSet.contains(strTrim)) {
                                        hashSet.add(strTrim);
                                        String str2 = AbstractC٠٠٤٢.m١٧٤(context, strTrim);
                                        if (str2 != null && !TextUtils.equals(str2, "android.auto_generated_rro__") && !TextUtils.equals(str2, "android.overlay")) {
                                            if (sb.length() > 0) {
                                                sb.append(":");
                                            }
                                            sb.append(str2);
                                        }
                                    }
                                }
                            } catch (Throwable unused2) {
                                name = null;
                            }
                        }
                    }
                } catch (Throwable unused3) {
                }
                sb.append(",");
                String name2 = Resources.getSystem().getClass().getName();
                if (!TextUtils.equals("android.content.res.Resources", name2)) {
                    sb.append(name2);
                }
                r12.f٢١٤.m٣٣٢(context, "405", sb.toString().replace("(\\|)|\\s*|\t|\r|\n", ""), true);
            }
        }
        if (r12.f٢١٠.f٢٢٧ && r2.m٢١١(45)) {
            C٠٠٩٥ r5 = r12.f٢١٤;
            int i2 = AbstractC٠٠٩٠.f٢٥٦;
            r5.getClass();
            try {
                jLongValue = Long.valueOf(C٠٠٩٥.m٣٣٠(context, "902")).longValue();
            } catch (Throwable unused4) {
                jLongValue = 0;
            }
            if (Math.abs(jLongValue - System.currentTimeMillis()) >= AbstractC٠٠٩٠.f٢٥٥) {
                if (TextUtils.isEmpty(C٠٠٩٥.m٣٣٠(context, "901"))) {
                    r4 = AbstractC٠٠٦٣.m٢٥٣(context);
                    if (r4.f٧٠ != 0) {
                        r4 = AbstractC٠٠٦٣.m٢٥٤();
                    }
                    if (r4.f٧٠ == 0) {
                        String str3 = r4.f٧٣;
                        HashMap map = new HashMap();
                        map.put("901", str3);
                        C٠٠٩٥.m٣٢٧(context, map);
                        String string = r4.toString();
                        HashMap map2 = new HashMap();
                        map2.put("904", string);
                        C٠٠٩٥.m٣٢٧(context, map2);
                    }
                } else {
                    long jAbs = Math.abs(jLongValue - System.currentTimeMillis());
                    C٠١٠١ r6 = C٠١٠١.f٢٨٩;
                    long j = C٠١٠١.f٢٨٨;
                    String str4 = r6.m٣٤٥("sid_refresh_period");
                    if (str4 != null) {
                        try {
                            j = Long.parseLong(str4) * TimeUtils.HOUR;
                        } catch (NumberFormatException unused5) {
                        }
                    }
                    if (jAbs >= j) {
                        r4 = AbstractC٠٠٦٣.m٢٥٣(context);
                        if (r4.f٧٠ != 0) {
                            r4 = AbstractC٠٠٦٣.m٢٥٤();
                        }
                        if (r4.f٧٠ == 0) {
                            String str5 = r4.f٧٣;
                            HashMap map3 = new HashMap();
                            map3.put("901", str5);
                            C٠٠٩٥.m٣٢٧(context, map3);
                            String string2 = r4.toString();
                            HashMap map4 = new HashMap();
                            map4.put("904", string2);
                            C٠٠٩٥.m٣٢٧(context, map4);
                        }
                    }
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                HashMap map5 = new HashMap();
                map5.put("902", "" + jCurrentTimeMillis);
                C٠٠٩٥.m٣٢٧(context, map5);
            }
        }
        C٠٠٨٠ r7 = r12.f٢١٠;
        if (r7.f٢٣٨) {
            णडहऐ.ओथऱछ r8 = r7.f٢٣٧;
            if (r8 == null) {
                r8 = C٠٠٨٠.f٢٢٢;
            }
            if (r8.m٣١٠()) {
                if (r2.m٢١١(41)) {
                    ConcurrentHashMap concurrentHashMap = AbstractC٠١١١.f٣٢٣;
                    AbstractC٠٠٨٤.f٢٤٨.execute(new RunnableC٠٠٧٢(context, i));
                }
                r12.f٢١٠.getClass();
                synchronized (AbstractC٠٠٤٢.class) {
                    context2 = AbstractC٠٠٤٢.f١٠٧;
                }
                r12.m٣٠٦(context2, 0, false);
                String str6 = AbstractC٠٠٩٢.f٢٥٨;
                synchronized (AbstractC٠٠٤٢.class) {
                    context3 = AbstractC٠٠٤٢.f١٠٧;
                }
                if (AbstractC٠٠٩٢.m٣١٩(context3) == null && AbstractC٠٠٧٣.m٢٨٦(context)) {
                    new CallableC٠٠٩٦(true).m٣٣٥();
                }
            }
        }
    }

    public static String m٣٠٢(long j, long j2) {
        MediaDrm mediaDrm;
        try {
            UUID uuid = new UUID(j, j2);
            mediaDrm = new MediaDrm(uuid);
            try {
                byte[] propertyByteArray = mediaDrm.getPropertyByteArray("deviceUniqueId");
                if (propertyByteArray.length == 0) {
                    try {
                        if (Build.VERSION.SDK_INT >= 28) {
                            mediaDrm.release();
                            return null;
                        }
                        mediaDrm.release();
                        return null;
                    } catch (Throwable unused) {
                    }
                } else {
                    String str = uuid + ":" + AbstractC٠٠٦٢.m٢٥٠(propertyByteArray);
                    try {
                        if (Build.VERSION.SDK_INT >= 28) {
                            mediaDrm.release();
                            return str;
                        }
                        mediaDrm.release();
                        return str;
                    } catch (Throwable unused2) {
                    }
                }
            } catch (Throwable unused3) {
                try {
                    if (Build.VERSION.SDK_INT >= 28) {
                        if (mediaDrm != null) {
                            mediaDrm.release();
                        }
                    } else if (mediaDrm != null) {
                        mediaDrm.release();
                    }
                } catch (Throwable unused4) {
                }
                return null;
            }
        } catch (Throwable unused5) {
            mediaDrm = null;
        }
    }

    public final void m٣٠٣() {
        synchronized (this.f٢١٢) {
            try {
                if (((Boolean) this.f٢١٢.get()).booleanValue()) {
                    return;
                }
                this.f٢١٢.set(Boolean.TRUE);
                this.f٢١٣.sendMessageDelayed(Message.obtain(this.f٢١٣, 2, 3), 0L);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m٣٠٤(C٠١٠٠ r2, boolean z) {
        synchronized (this.f٢٠٩) {
            if (!z) {
                try {
                    if (r2.f٢٨٢ != 0) {
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f٢٠٩.set(r2);
        }
    }

    public final int m٣٠٥(C٠١٠٠ r8) {
        Context context;
        long jLongValue;
        Context context2;
        if (this.f٢١٠.f٢٣١ || r8.f٢٨٢ != 0 || TextUtils.isEmpty(r8.f٢٨١)) {
            return 2;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (jCurrentTimeMillis >= r8.f٢٨٥) {
            this.f٢١٠.getClass();
            return 3;
        }
        C٠٠٩٥ r9 = this.f٢١٤;
        synchronized (AbstractC٠٠٤٢.class) {
            context = AbstractC٠٠٤٢.f١٠٧;
        }
        r9.getClass();
        try {
            jLongValue = Long.valueOf(C٠٠٩٥.m٣٣٠(context, "107")).longValue();
        } catch (Throwable unused) {
            jLongValue = 0;
        }
        C٠٠٩٥ r10 = this.f٢١٤;
        synchronized (AbstractC٠٠٤٢.class) {
            context2 = AbstractC٠٠٤٢.f١٠٧;
        }
        r10.getClass();
        if (Math.abs(jCurrentTimeMillis - C٠٠٩٥.m٣٢٨(context2, "108")) < jLongValue) {
            return 1;
        }
        this.f٢١٠.getClass();
        return 3;
    }

    public final C٠١٠٠ m٣٠٦(Context context, int i, boolean z) {
        C٠١٠٠ r0 = m٣٠٨(context);
        if (this.f٢١٠ == null) {
            return C٠١٠٠.m٣٣٨(-10002);
        }
        int i2 = m٣٠٥(r0);
        if (i2 != 1) {
            if (i2 == 2) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    m٣٠٣();
                    return C٠١٠٠.m٣٣٨(-10008);
                }
                synchronized (this.f٢٠٨) {
                    try {
                        C٠١٠٠ r1 = m٣٠٨(context);
                        if (r1 != r0 && m٣٠٥(r1) == 1) {
                            return r1;
                        }
                        synchronized (this.f٢١٢) {
                            if (!((Boolean) this.f٢١٢.get()).booleanValue()) {
                                this.f٢١٢.set(Boolean.TRUE);
                                this.f٢١٣.post(new android.support.v4.os.ॺलऎऑ(this, context, i, 7));
                            }
                            try {
                                this.f٢١٢.wait(z ? this.f٢١٠.f٢٢٩ : 10000L);
                            } catch (InterruptedException unused) {
                            }
                        }
                        C٠١٠٠ r7 = m٣٠٨(context);
                        if (r7 == r0) {
                            r7 = C٠١٠٠.m٣٣٨(-10004);
                        }
                        return r7;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (i2 == 3) {
                m٣٠٣();
            }
        }
        return r0;
    }

    /* JADX WARN: Code duplicated, block: B:328:0x091d  */
    /* JADX WARN: Code duplicated, block: B:398:0x022c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0229  */
    /* JADX WARN: Code duplicated, block: B:57:0x0236 A[Catch: all -> 0x024c, TryCatch #6 {all -> 0x024c, blocks: (B:55:0x022c, B:57:0x0236, B:60:0x024e), top: B:398:0x022c }] */
    /* JADX WARN: Code duplicated, block: B:63:0x025b A[Catch: all -> 0x029e, TryCatch #13 {all -> 0x029e, blocks: (B:61:0x024f, B:63:0x025b, B:65:0x025f, B:68:0x0269, B:69:0x0271, B:73:0x0281, B:74:0x0296), top: B:413:0x024f }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0271 A[Catch: all -> 0x029e, TryCatch #13 {all -> 0x029e, blocks: (B:61:0x024f, B:63:0x025b, B:65:0x025f, B:68:0x0269, B:69:0x0271, B:73:0x0281, B:74:0x0296), top: B:413:0x024f }] */
    /* JADX WARN: Code duplicated, block: B:71:0x027c  */
    /* JADX WARN: Code duplicated, block: B:72:0x027f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0296 A[Catch: all -> 0x029e, TRY_LEAVE, TryCatch #13 {all -> 0x029e, blocks: (B:61:0x024f, B:63:0x025b, B:65:0x025f, B:68:0x0269, B:69:0x0271, B:73:0x0281, B:74:0x0296), top: B:413:0x024f }] */
    /* JADX WARN: Multi-variable type inference failed */
    public final C٠١٠٠ m٣٠٧(Context context, int i) {
        char c;
        long jLongValue;
        long j;
        long j2;
        int i2;
        String str;
        long j3;
        C٠٠٥٥ r0;
        int i3;
        boolean z;
        CharSequence string;
        long j4;
        FutureTask futureTask;
        C٠٠٥٣ r4;
        String str2;
        long j5 = C٠٠٤٣.f١١١.m٢٠٨(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str3 = AbstractC٠٠٤٠.f١٠١;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        AbstractC٠٠٩١.f٢٥٧.clear();
        HashMap map = new HashMap();
        StringBuilder sb = AbstractC١٣٠٧.m٣٣٩٩("");
        sb.append(com.bumptech.glide.ॺलऎऑ.रझॵऋ);
        map.put(IAppInfoCore.BANNED_ROOM, sb.toString());
        C٠٠٨٠ r11 = this.f٢١٠;
        map.put("101", TextUtils.isEmpty(r11.f٢٣٦) ? "" : r11.f٢٣٦);
        this.f٢١٤.getClass();
        map.put("207", C٠٠٩٥.m٣٢٩(context).f٢٨١);
        this.f٢١٠.getClass();
        TextUtils.isEmpty("");
        map.put("209", "");
        boolean z2 = this.f٢١٠.f٢٣٣;
        C٠٠٩٥ r13 = this.f٢١٤;
        StringBuilder sb2 = new StringBuilder();
        androidx.work.पखऊय.षग़य़ख(sb2);
        sb2.append(",");
        sb2.append("F:");
        sb2.append(IAppInfoCore.BANNED_ROOM);
        sb2.append(",");
        sb2.append("PT:");
        sb2.append(0);
        sb2.append(",");
        sb2.append("PKG:");
        sb2.append(IAppInfoCore.BANNED_ROOM);
        sb2.append(",");
        sb2.append("SC:");
        sb2.append(z2 ? IAppInfoCore.BANNED_ROOM : IAppInfoCore.BANNED_ALL);
        if (com.bumptech.glide.ॺलऎऑ.रझॵऋ == 105748) {
            sb2.append(",");
            sb2.append("SOTR:");
            sb2.append(AbstractC٠٠٦٣.m٢٥٤().toString() + ";" + AbstractC٠٠٦٣.m٢٥٣(context).toString());
        }
        sb2.append(",");
        sb2.append("SRT:");
        sb2.append(i);
        String string2 = C٠٠٩٥.m٣٣٠(context, "204");
        if (TextUtils.isEmpty(string2)) {
            StringBuilder sb3 = AbstractC١٣٠٧.m٣٣٩٩("0_");
            sb3.append(IAppInfoCore.BANNED_ROOM);
            string2 = sb3.toString();
        }
        if (TextUtils.isEmpty(string2)) {
            c = 1;
        } else {
            c = 1;
            android.support.v4.media.session.इॡॵग.ङऎअइ(sb2, ",", "R:", string2);
        }
        sb2.append(",");
        sb2.append("US:");
        try {
            jLongValue = Long.valueOf(C٠٠٩٥.m٣٣٠(context, "503")).longValue();
        } catch (Throwable unused) {
            jLongValue = 0;
        }
        sb2.append(jLongValue);
        sb2.append("_");
        r13.getClass();
        sb2.append(C٠٠٩٥.m٣٢٨(context, "502"));
        sb2.append("_");
        sb2.append(Process.myUid());
        sb2.append(",");
        sb2.append("STIF:");
        sb2.append(C٠٠٩٥.m٣٣٠(context, "904"));
        sb2.append(",");
        sb2.append("GCI:");
        sb2.append("cdaa716");
        map.put("210", sb2.toString());
        C٠٠٤٣ r1 = C٠٠٤٣.f١١١;
        map.put("2001", r1.m٢٠٩());
        C٠١٠١ r3 = C٠١٠١.f٢٨٩;
        int i4 = com.bumptech.glide.ॺलऎऑ.रझॵऋ;
        if ((i4 == 105668 || i4 == 105928) && !r1.m٢١١(17) && !r1.m٢١١(18)) {
            map.put("1001", IAppInfoCore.BANNED_P2P);
        }
        StringBuilder sb4 = AbstractC١٣٠٧.m٣٣٩٩("");
        String str4 = r3.m٣٤٥("m_p_s");
        if (str4 == null) {
            j = 300;
        } else {
            try {
                j = Long.parseLong(str4);
            } catch (NumberFormatException unused2) {
                j = 300;
            }
        }
        sb4.append((int) j);
        map.put("2012", sb4.toString());
        if (r1.m٢١١(136) && AbstractC٠٤٧١.m٩٨٦(context, f٢٠٤) == 0) {
            map.put("501", IAppInfoCore.BANNED_ROOM);
        }
        if (r1.m٢١١(143)) {
            if (AbstractC٠٤٧١.m٩٨٦(context, f٢٠٦) == 0) {
                synchronized (this.f٢١٥) {
                    try {
                        futureTask = (FutureTask) this.f٢١٥.get();
                        if (futureTask == null) {
                            futureTask = new FutureTask(new CallableC٠٠٣٢(0));
                            AbstractC٠٠٨٤.f٢٤٨.submit(futureTask);
                            this.f٢١٥.set(futureTask);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    r4 = (C٠٠٥٣) futureTask.get(1L, TimeUnit.SECONDS);
                    if (r4 != null) {
                        map.put("2020", "-1");
                    } else if (r4.f١٣٨ || r3.m٣٤٦("ig_g_a_l", false)) {
                        StringBuilder sb5 = new StringBuilder();
                        if (r4.f١٣٨) {
                            str2 = IAppInfoCore.BANNED_ROOM;
                        } else {
                            str2 = IAppInfoCore.BANNED_ALL;
                        }
                        sb5.append(str2);
                        sb5.append(",");
                        sb5.append(r4.f١٣٧);
                        map.put("2020", sb5.toString());
                    } else {
                        map.put("2020", IAppInfoCore.BANNED_ROOM);
                    }
                } catch (Throwable unused3) {
                    map.put("2020", "-3");
                }
            } else {
                try {
                    if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.containsKey(f٢٠٧)) {
                        synchronized (this.f٢١٥) {
                            futureTask = (FutureTask) this.f٢١٥.get();
                            if (futureTask == null) {
                                futureTask = new FutureTask(new CallableC٠٠٣٢(0));
                                AbstractC٠٠٨٤.f٢٤٨.submit(futureTask);
                                this.f٢١٥.set(futureTask);
                            }
                            r4 = (C٠٠٥٣) futureTask.get(1L, TimeUnit.SECONDS);
                            if (r4 != null) {
                                map.put("2020", "-1");
                            } else if (r4.f١٣٨) {
                                StringBuilder sb6 = new StringBuilder();
                                if (r4.f١٣٨) {
                                    str2 = IAppInfoCore.BANNED_ROOM;
                                } else {
                                    str2 = IAppInfoCore.BANNED_ALL;
                                }
                                sb6.append(str2);
                                sb6.append(",");
                                sb6.append(r4.f١٣٧);
                                map.put("2020", sb6.toString());
                            } else {
                                StringBuilder sb7 = new StringBuilder();
                                if (r4.f١٣٨) {
                                    str2 = IAppInfoCore.BANNED_ROOM;
                                } else {
                                    str2 = IAppInfoCore.BANNED_ALL;
                                }
                                sb7.append(str2);
                                sb7.append(",");
                                sb7.append(r4.f١٣٧);
                                map.put("2020", sb7.toString());
                            }
                        }
                    } else {
                        map.put("2020", "-2");
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        this.f٢١٠.getClass();
        int i5 = 2;
        if (r1.m٢١١(144)) {
            String str5 = C٠١٠١.f٢٨٩.m٣٤٥("d_i_l");
            if (str5 == null) {
                str5 = C٠١٠١.f٢٩٠;
            }
            if (TextUtils.isEmpty(str5)) {
                j2 = jCurrentTimeMillis;
                string = null;
            } else {
                StringBuilder sb8 = new StringBuilder();
                String[] strArrSplit = str5.split(",");
                int length = strArrSplit.length;
                int i6 = 0;
                while (i6 < length) {
                    String[] strArrSplit2 = strArrSplit[i6].split(":");
                    if (strArrSplit2.length != i5) {
                        j4 = jCurrentTimeMillis;
                    } else {
                        try {
                            j4 = jCurrentTimeMillis;
                            try {
                                String str6 = m٣٠٢(Long.parseLong(strArrSplit2[0], 16), Long.parseLong(strArrSplit2[c], 16));
                                if (!TextUtils.isEmpty(str6)) {
                                    if (sb8.length() > 0) {
                                        sb8.append(",");
                                    }
                                    sb8.append(str6);
                                }
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            j4 = jCurrentTimeMillis;
                        }
                    }
                    i6++;
                    jCurrentTimeMillis = j4;
                    i5 = 2;
                }
                j2 = jCurrentTimeMillis;
                string = sb8.toString();
            }
            if (TextUtils.isEmpty(string)) {
                map.put("2023", "");
            } else {
                map.put("2023", string);
            }
        } else {
            j2 = jCurrentTimeMillis;
        }
        C٠٠٤٣ r2 = C٠٠٤٣.f١١١;
        C٠١٠١ r5 = C٠١٠١.f٢٨٩;
        if (r2.m٢١١(41)) {
            i2 = 17;
            AbstractC٠٠٤٢.m١٩٩(map, "100", AbstractC٠١١١.m٣٥٩(context).f١٢١, System.currentTimeMillis(), 20);
        } else {
            map.put("2003", IAppInfoCore.BANNED_ALL);
            i2 = 17;
        }
        ऎख़ऄॸ.ओथऱछ r7 = this.f٢١٠.f٢٣٢;
        if (r7 != null) {
            Object obj = new Object();
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            new C٠٠٦٠(atomicBoolean, map, r7, obj).start();
            synchronized (obj) {
                try {
                    obj.wait(1000L);
                } catch (InterruptedException unused7) {
                }
            }
            if (System.currentTimeMillis() - jCurrentTimeMillis3 > 1000) {
                Log.w("Turing", "invoke info impl timeout");
            }
            atomicBoolean.set(c);
        }
        map.put("264", AbstractC٠٠٥٢.m٢٢١());
        if (r2.m٢١١(22)) {
            map.put("205", AbstractC٠٠٥٨.m٢٤٥(context));
            Long lValueOf = Long.valueOf("" + AbstractC٠٠٥٨.f١٤٨);
            lValueOf.getClass();
            AbstractC٠٠٩١.f٢٥٧.put(8, lValueOf);
        }
        if (!r2.m٢١١(IMError.ERROR_CODE_UID_NOT_FOUND)) {
            map.put("2005", IAppInfoCore.BANNED_ALL);
        }
        if (!r2.m٢١١(10003)) {
            map.put("2006", IAppInfoCore.BANNED_ALL);
        }
        map.put("266", C٠٠٩٥.m٣٣٠(context, "901"));
        if (r2.m٢١١(115)) {
            String str7 = औठशन.ओथऱछ.ईॽॺड();
            if (str7 == null) {
                str7 = "";
            }
            map.put("268", str7);
        }
        if (r2.m٢١١(116)) {
            String str8 = androidx.credentials.ईॽॺड.ओथऱछ();
            if (str8 == null) {
                str8 = "";
            }
            map.put("269", str8);
        }
        if (r2.m٢١١(117)) {
            StringBuilder sb9 = AbstractC١٣٠٧.m٣٣٩٩("");
            sb9.append(औठशन.ओथऱछ.ओथऱछ(context));
            map.put("270", sb9.toString());
        }
        if (r2.m٢١١(46)) {
            StringBuilder sb10 = AbstractC١٣٠٧.m٣٣٩٩("");
            sb10.append(AbstractC٠٠٦٥.m٢٥٥());
            map.put("271", sb10.toString());
        }
        if (r2.m٢١١(118)) {
            StringBuilder sb11 = AbstractC١٣٠٧.m٣٣٩٩("");
            sb11.append(AbstractC٠٠٣٨.m١٥٠());
            map.put("272", sb11.toString());
        }
        if (r2.m٢١١(i2) || r2.m٢١١(40)) {
            ArrayList arrayList = AbstractC٠٠٦٨.m٢٥٨(this.f٢١٠.f٢٣٩);
            HashSet hashSet = new HashSet();
            if (arrayList != null && !arrayList.isEmpty()) {
                hashSet.addAll(arrayList);
            }
            HashSet hashSet2 = r5.m٣٤٧();
            if (hashSet2 != null) {
                hashSet.addAll(hashSet2);
            }
            hashSet.add(context.getPackageName());
            map.put("277", AbstractC٠٠٦٨.m٢٥٧(hashSet));
        }
        if (r2.m٢١١(122)) {
            try {
                str = AbstractC٠٠٦٦.m٢٥٦();
            } catch (Throwable unused8) {
                str = "exception";
            }
            map.put("280", str);
        }
        if (r2.m٢١١(126)) {
            map.put("281", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
        }
        String str9 = r5.m٣٤٥("x_l2_p_i");
        if (str9 != null) {
            map.put("2014", str9);
        }
        String str10 = r5.m٣٤٥("x_u_p_i");
        if (str10 != null) {
            map.put("2015", str10);
        }
        String str11 = r5.m٣٤٢();
        if (str11 != null) {
            map.put("2013", str11);
        }
        C٠٠٤٣ r6 = C٠٠٤٣.f١١١;
        if (r6.m٢١١(39)) {
            this.f٢١٤.getClass();
            map.put("239", C٠٠٩٥.m٣٣٠(context, "405"));
        }
        if (r6.m٢١١(100)) {
            j3 = 1000;
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            String str12 = androidx.credentials.ईॽॺड.षग़य़ख(context);
            if (str12 == null) {
                str12 = "";
            }
            AbstractC٠٠٤٢.m١٩٩(map, "250", str12, jCurrentTimeMillis4, 30);
        } else {
            j3 = 1000;
        }
        if (r6.m٢١١(101)) {
            long jCurrentTimeMillis5 = System.currentTimeMillis();
            int i7 = android.support.v4.media.session.ईॽॺड.ञड़ख़ॡ(context);
            map.put("251", i7 > 0 ? IAppInfoCore.BANNED_ROOM : IAppInfoCore.BANNED_ALL);
            map.put("288", String.valueOf(i7));
            AbstractC٠٠٩١.m٣١٦(31, System.currentTimeMillis() - jCurrentTimeMillis5);
        }
        if (r6.m٢١١(102)) {
            map.put("252", Settings.Secure.getInt(context.getContentResolver(), "mock_location", 0) != 0 ? IAppInfoCore.BANNED_ROOM : IAppInfoCore.BANNED_ALL);
        }
        if (r6.m٢١١(103)) {
            StringBuilder sb12 = AbstractC١٣٠٧.m٣٣٩٩("");
            sb12.append(0);
            map.put("253", sb12.toString());
        }
        if (r6.m٢١١(104)) {
            StringBuilder sb13 = AbstractC١٣٠٧.m٣٣٩٩("");
            sb13.append(औठशन.ओथऱछ.इॡॵग(context));
            map.put("254", sb13.toString());
        }
        if (r6.m٢١١(105)) {
            StringBuilder sb14 = AbstractC١٣٠٧.m٣٣٩٩("");
            sb14.append(com.google.firebase.षग़य़ख.ओथऱछ(context));
            map.put("255", sb14.toString());
        }
        if (r6.m٢١١(106)) {
            long jCurrentTimeMillis6 = System.currentTimeMillis();
            String str13 = औठशन.ओथऱछ.ञड़ख़ॡ();
            if (str13 == null) {
                str13 = "";
            }
            AbstractC٠٠٤٢.m١٩٩(map, "256", str13, jCurrentTimeMillis6, 32);
        }
        if (r6.m٢١١(107)) {
            String str14 = औठशन.ओथऱछ.छऎएध(context);
            if (str14 == null) {
                str14 = "";
            }
            map.put("257", str14);
        }
        if (r6.m٢١١(113)) {
            AbstractC٠٠٤٢.m١٩٩(map, "258", इईजऐ.षग़य़ख.इॡॵग() ? IAppInfoCore.BANNED_ROOM : IAppInfoCore.BANNED_ALL, System.currentTimeMillis(), 40);
        }
        if (r6.m٢١١(114)) {
            long jCurrentTimeMillis7 = System.currentTimeMillis();
            try {
                z = इईजऐ.षग़य़ख.ईॽॺड(context);
            } catch (Throwable unused9) {
                z = false;
            }
            AbstractC٠٠٤٢.m١٩٩(map, "259", z ? IAppInfoCore.BANNED_ROOM : IAppInfoCore.BANNED_ALL, jCurrentTimeMillis7, 41);
        }
        if (r6.m٢١١(44)) {
            long jCurrentTimeMillis8 = System.currentTimeMillis();
            map.put("240", AbstractC٠٠٧٣.m٢٩٣());
            AbstractC٠٠٩١.m٣١٦(42, System.currentTimeMillis() - jCurrentTimeMillis8);
        }
        if (r6.m٢١١(138)) {
            map.put("282", औठशन.ओथऱछ.छकवध(context));
        }
        StringBuilder sb15 = AbstractC١٣٠٧.m٣٣٩٩("");
        this.f٢١٠.getClass();
        sb15.append(0);
        map.put("403", sb15.toString());
        map.put("402", this.f٢١٠.f٢٣٥);
        this.f٢١٠.getClass();
        map.put("404", "");
        this.f٢١٠.getClass();
        map.put("401", "");
        this.f٢١٠.getClass();
        map.put("405", (Object) null);
        HashMap map2 = this.f٢١٠.f٢٤٠;
        StringBuilder sb16 = new StringBuilder();
        Iterator it = map2.keySet().iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            sb16.append(num.intValue());
            sb16.append("_");
            String strReplace = (String) map2.get(num);
            if (!TextUtils.isEmpty(strReplace)) {
                strReplace = strReplace.replace("_", "%5F");
            }
            if (!TextUtils.isEmpty(strReplace)) {
                strReplace = strReplace.replace(",", "%54");
            }
            sb16.append(strReplace);
            if (it.hasNext()) {
                sb16.append(",");
            }
        }
        map.put("406", sb16.toString());
        this.f٢١٤.getClass();
        map.put("302", C٠٠٩٥.m٣٣٠(context, "201"));
        this.f٢١٤.getClass();
        map.put("303", C٠٠٩٥.m٣٣٠(context, "202"));
        this.f٢١٤.getClass();
        map.put("305", C٠٠٩٥.m٣٣٠(context, "203"));
        map.put("308", "" + AbstractC٠٠٧٣.m٢٦٩(context));
        this.f٢١٤.getClass();
        map.put("309", C٠٠٩٥.m٣٣٠(context, "404"));
        this.f٢١٤.getClass();
        map.put("310", C٠٠٩٥.m٣٣٠(context, "205"));
        this.f٢١٠.getClass();
        try {
            SparseArray<Object> sparseArrayA90_D97A2DB9093760EF = TNative$aa.a90_D97A2DB9093760EF(new SparseArray(), context, map, null, 0);
            this.f٢١٤.m٣٣٣(context, "201", (System.currentTimeMillis() - jCurrentTimeMillis2) + "_1");
            int i8 = com.google.firebase.षग़य़ख.ळउॷठ(sparseArrayA90_D97A2DB9093760EF);
            byte[] bArr = com.google.firebase.षग़य़ख.ॺलऎऑ(sparseArrayA90_D97A2DB9093760EF);
            StringBuilder sb17 = new StringBuilder();
            String str15 = (String) com.google.firebase.षग़य़ख.ञड़ख़ॡ(sparseArrayA90_D97A2DB9093760EF, 2, String.class);
            int i9 = AbstractC٠٠٦٢.f١٦٣;
            if (str15 == null) {
                str15 = "";
            }
            sb17.append(str15);
            StringBuilder sb18 = new StringBuilder();
            for (Integer num2 : AbstractC٠٠٩١.f٢٥٧.keySet()) {
                int iIntValue = num2.intValue();
                sb18.append(",");
                sb18.append(iIntValue);
                sb18.append("_");
                sb18.append(AbstractC٠٠٩١.f٢٥٧.get(num2));
            }
            sb17.append(sb18.toString());
            this.f٢١٤.m٣٣٣(context, "205", sb17.toString());
            C٠٠٩٥ r8 = this.f٢١٤;
            long length2 = bArr.length;
            r8.getClass();
            r8.m٣٣٣(context, "203", "" + length2 + "_1");
            r0 = i8 != 0 ? new C٠٠٥٥(i8, 1, C٠٠٥٥.f١٤١) : bArr.length == 0 ? new C٠٠٥٥(-10003, 1, C٠٠٥٥.f١٤١) : new C٠٠٥٥(0, 1, bArr);
        } catch (Throwable unused10) {
            r0 = new C٠٠٥٥(-10006, 1, C٠٠٥٥.f١٤١);
        }
        C٠٠٥٥ r9 = r0;
        long jCurrentTimeMillis9 = System.currentTimeMillis() - j2;
        int i10 = r9.f١٤٢;
        if (i10 != 0) {
            return C٠١٠٠.m٣٣٨(i10);
        }
        long jCurrentTimeMillis10 = System.currentTimeMillis();
        com.bumptech.glide.integration.webp.ञड़ख़ॡ r10 = AbstractC١١٥٣.m٣٠٩٣(1, r9.f١٤٣, 8117, 18117, null);
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !(activeNetworkInfo.getState() == NetworkInfo.State.CONNECTING || activeNetworkInfo.getState() == NetworkInfo.State.CONNECTED)) {
                i3 = -1;
            } else if (activeNetworkInfo.getType() == 1) {
                i3 = 0;
            } else if (activeNetworkInfo.getType() == 0) {
                i3 = (Proxy.getDefaultHost() == null && Proxy.getHost(context) == null) ? 1 : 2;
            } else {
                i3 = 3;
            }
        } catch (Throwable th2) {
            String message = th2.getMessage();
            if (!(message != null && message.contains("ACCESS_NETWORK_STATE"))) {
                i3 = -1;
            }
        }
        this.f٢١٤.m٣٣٣(context, "202", i3 + "_" + (System.currentTimeMillis() - jCurrentTimeMillis10) + "_" + j5 + "_1_" + r9.f١٤٣.length + "_" + jCurrentTimeMillis9 + "_" + (System.currentTimeMillis() - j2));
        int i11 = r10.रझॵऋ;
        if (i11 != 0) {
            return new C٠١٠٠(i11, r10.ॿशऔठ, r10.ळउॷठ);
        }
        byte[] bArr2 = r10.ॺटॸऎ;
        String str16 = AbstractC٠٠٤٠.f١٠١;
        try {
            HashMap map3 = new HashMap();
            C٠١٠١.f٢٨٩.getClass();
            SparseArray<Object> sparseArrayB90_D97A2DB9093760EF = TNative$aa.b90_D97A2DB9093760EF(new SparseArray(), bArr2, map3, 0);
            int i12 = com.google.firebase.षग़य़ख.ळउॷठ(sparseArrayB90_D97A2DB9093760EF);
            if (i12 != 0) {
                return C٠١٠٠.m٣٣٨(i12);
            }
            Integer num3 = (Integer) com.google.firebase.षग़य़ख.ञड़ख़ॡ(sparseArrayB90_D97A2DB9093760EF, 102, Integer.class);
            if (num3 == null) {
                return C٠١٠٠.m٣٣٨(-30000);
            }
            if (num3.intValue() < 0) {
                return C٠١٠٠.m٣٣٨(num3.intValue() - 30000);
            }
            String str17 = (String) com.google.firebase.षग़य़ख.ञड़ख़ॡ(sparseArrayB90_D97A2DB9093760EF, 101, String.class);
            int i13 = AbstractC٠٠٦٢.f١٦٣;
            if (str17 == null) {
                str17 = "";
            }
            if (TextUtils.isEmpty(str17)) {
                return C٠١٠٠.m٣٣٨(num3.intValue() - 10010);
            }
            String str18 = (String) com.google.firebase.षग़य़ख.ञड़ख़ॡ(sparseArrayB90_D97A2DB9093760EF, 104, String.class);
            if (str18 == null) {
                str18 = "";
            }
            String str19 = (String) com.google.firebase.षग़य़ख.ञड़ख़ॡ(sparseArrayB90_D97A2DB9093760EF, 105, String.class);
            if (str19 == null) {
                str19 = "";
            }
            String str20 = (String) com.google.firebase.षग़य़ख.ञड़ख़ॡ(sparseArrayB90_D97A2DB9093760EF, 106, String.class);
            if (str20 == null) {
                str20 = "";
            }
            Integer num4 = (Integer) com.google.firebase.षग़य़ख.ञड़ख़ॡ(sparseArrayB90_D97A2DB9093760EF, 107, Integer.class);
            String str21 = (String) com.google.firebase.षग़य़ख.ञड़ख़ॡ(sparseArrayB90_D97A2DB9093760EF, 108, String.class);
            if (str21 == null) {
                str21 = "";
            }
            if (num4 == null || num4.intValue() < 3600) {
                num4 = 3600;
            }
            long jCurrentTimeMillis11 = (System.currentTimeMillis() / j3) + ((long) num4.intValue());
            C٠١١٣ r12 = new C٠١١٣();
            r12.f٣٣٣ = jCurrentTimeMillis11;
            r12.f٣٣٥ = str17;
            r12.f٣٣٤ = str18;
            r12.f٣٣٦ = str19;
            r12.f٣٣١ = str20;
            r12.f٣٣٢ = str21;
            C٠١٠٠ r14 = new C٠١٠٠(r12);
            this.f٢١٤.getClass();
            HashMap map4 = new HashMap();
            map4.put("101", r14.f٢٨١);
            map4.put("102", "" + r14.f٢٨٥);
            if (!TextUtils.isEmpty(r14.f٢٨٦)) {
                map4.put("104", r14.f٢٨٦);
            }
            if (!TextUtils.isEmpty(r14.f٢٧٩)) {
                map4.put("105", r14.f٢٧٩);
            }
            if (!TextUtils.isEmpty(r14.f٢٨٠)) {
                map4.put("106", r14.f٢٨٠);
            }
            if (!TextUtils.isEmpty(r14.f٢٨٣)) {
                map4.put("110", r14.f٢٨٣);
            }
            C٠٠٩٥.m٣٢٧(context, map4);
            C٠٠٩٥ r15 = this.f٢١٤;
            long jIntValue = num4.intValue();
            r15.getClass();
            r15.m٣٣٢(context, "107", "" + jIntValue, true);
            r15.m٣٣٢(context, "108", "" + (System.currentTimeMillis() / j3), true);
            return r14;
        } catch (Throwable unused11) {
            return C٠١٠٠.m٣٣٨(-10007);
        }
    }

    public final C٠١٠٠ m٣٠٨(Context context) {
        C٠١٠٠ r1;
        synchronized (this.f٢٠٩) {
            try {
                r1 = (C٠١٠٠) this.f٢٠٩.get();
                if (r1 == null) {
                    r1 = this.f٢١٤ != null ? C٠٠٩٥.m٣٢٩(context) : C٠١٠٠.m٣٣٨(1);
                    this.f٢٠٩.set(r1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return r1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c5, code lost:
    
        if (r19 != false) goto L٦٥;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f0, code lost:
    
        if (java.lang.Math.abs(java.lang.System.currentTimeMillis() - r7.longValue()) >= com.turingfd.sdk.pri_mini.C٠٠٧٧.f٢٠٢) goto L٦٥;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f9, code lost:
    
        return com.turingfd.sdk.pri_mini.C٠١٠٠.m٣٣٨(-10011);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C٠١٠٠ m٣٠٩(Context context, int i, boolean z) throws IllegalArgumentException {
        Context context2;
        Context context3;
        String str;
        C٠١٠٠ r0;
        long jLongValue;
        Context context4;
        Context context5;
        Context context6;
        long jLongValue2;
        if (!AbstractC٠٠٧٣.m٢٨٦(context)) {
            return C٠١٠٠.m٣٣٨(-10012);
        }
        if (!this.f٢١٠.f٢٣١) {
            synchronized (AbstractC٠٠٤٢.class) {
                context4 = AbstractC٠٠٤٢.f١٠٧;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            this.f٢١٤.getClass();
            if (Math.abs(jCurrentTimeMillis - (C٠٠٩٥.m٣٢٨(context4, "109") / 1000)) <= 3600) {
                return C٠١٠٠.m٣٣٨(-30015);
            }
            C٠٠٩٥ r1 = this.f٢١٤;
            synchronized (AbstractC٠٠٤٢.class) {
                context5 = AbstractC٠٠٤٢.f١٠٧;
            }
            r1.getClass();
            androidx.room.जरॽऎ r2 = C٠٠٩٥.m٣٣١(context5);
            if (((LinkedList) r2.ळउॷठ).size() != 0) {
                C٠٠٩٥ r7 = this.f٢١٤;
                synchronized (AbstractC٠٠٤٢.class) {
                    context6 = AbstractC٠٠٤٢.f١٠٧;
                }
                r7.getClass();
                try {
                    jLongValue2 = Long.valueOf(C٠٠٩٥.m٣٣٠(context6, "401")).longValue();
                } catch (Throwable unused) {
                    jLongValue2 = 0;
                }
                if (jLongValue2 > 0) {
                    long jAbs = Math.abs(System.currentTimeMillis() - ((Long) ((LinkedList) r2.ळउॷठ).getLast()).longValue());
                    int[] iArr = f٢٠٣;
                    int length = jLongValue2 < ((long) iArr.length) ? (int) jLongValue2 : iArr.length - 1;
                    if (length >= 1) {
                        int i2 = iArr[length - 1];
                        int i3 = iArr[length];
                        if (i2 >= i3) {
                            throw new IllegalArgumentException("");
                        }
                        if (jAbs <= TimeUnit.SECONDS.toMillis(new Random().nextInt((i3 - i2) + 1) + i2)) {
                        }
                    }
                }
                Long l = (Long) ((LinkedList) r2.ळउॷठ).getFirst();
                if (((LinkedList) r2.ळउॷठ).size() >= r2.ॿशऔठ) {
                }
            }
        }
        C٠٠٩٥ r3 = this.f٢١٤;
        synchronized (AbstractC٠٠٤٢.class) {
            context2 = AbstractC٠٠٤٢.f١٠٧;
        }
        r3.getClass();
        androidx.room.जरॽऎ r4 = C٠٠٩٥.m٣٣١(context2);
        r4.ओथऱछ(Long.valueOf(System.currentTimeMillis()));
        C٠٠٩٥ r8 = this.f٢١٤;
        synchronized (AbstractC٠٠٤٢.class) {
            context3 = AbstractC٠٠٤٢.f١٠٧;
        }
        r8.getClass();
        StringBuilder sb = new StringBuilder();
        for (int i4 = 0; i4 < ((LinkedList) r4.ळउॷठ).size(); i4++) {
            sb.append(((LinkedList) r4.ळउॷठ).get(i4));
            if (i4 != ((LinkedList) r4.ळउॷठ).size() - 1) {
                sb.append("_");
            }
        }
        r8.m٣٣٢(context3, "402", sb.toString(), true);
        synchronized (AbstractC٠٠٥٤.class) {
            str = AbstractC٠٠٥٤.m٢٢٣(context, AbstractC٠٠٥٤.f١٣٩);
        }
        if (!TextUtils.isEmpty(str)) {
            this.f٢١٤.m٣٣٢(context, "404", str, true);
        }
        AbstractC٠٠٣٥.m١٤٨(context, this.f٢١٤);
        C٠٠٩٥ r5 = this.f٢١٤;
        r5.getClass();
        long j = C٠٠٩٥.m٣٢٨(context, "502");
        int iMyUid = Process.myUid();
        if (j == 0) {
            r5.m٣٣٤(context, 0L);
        } else if (j == 0 || iMyUid == j) {
            r5.m٣٣٤(context, 1L);
        } else {
            r5.m٣٣٤(context, -1L);
        }
        if (C٠١٠١.f٢٨٩.m٣٤٦("e_b_d", false)) {
            SparseArray sparseArray = new SparseArray();
            TNative$aa.c90_D97A2DB9093760EF(sparseArray, context);
            com.google.firebase.षग़य़ख.ळउॷठ(sparseArray);
        }
        try {
            r0 = m٣٠٧(context, i);
        } catch (Throwable th) {
            Log.w("TuringFdJava", th);
            r0 = C٠١٠٠.m٣٣٨(-10015);
        }
        if (r0.f٢٨٢ == -30015) {
            C٠٠٩٥ r6 = this.f٢١٤;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            r6.getClass();
            r6.m٣٣٢(context, "109", "" + jCurrentTimeMillis2, true);
        } else {
            this.f٢١٤.getClass();
            if (C٠٠٩٥.m٣٢٨(context, "109") != 0) {
                C٠٠٩٥ r9 = this.f٢١٤;
                r9.getClass();
                r9.m٣٣٢(context, "109", IAppInfoCore.BANNED_ALL, true);
            }
        }
        this.f٢١٤.getClass();
        try {
            jLongValue = Long.valueOf(C٠٠٩٥.m٣٣٠(context, "401")).longValue();
        } catch (Throwable unused2) {
            jLongValue = 0;
        }
        if (r0.f٢٨٢ < 0) {
            long j2 = jLongValue + 1;
            C٠٠٩٥ r10 = this.f٢١٤;
            r10.getClass();
            if (j2 >= Long.MAX_VALUE) {
                j2 = Long.MAX_VALUE;
            }
            r10.m٣٣٢(context, "401", android.support.v4.media.session.इॡॵग.रझॵऋ(j2, ""), true);
        } else if (jLongValue != 0) {
            C٠٠٩٥ r11 = this.f٢١٤;
            r11.getClass();
            r11.m٣٣٢(context, "401", "0", true);
        }
        this.f٢١٤.getClass();
        if (!TextUtils.isEmpty(C٠٠٩٥.m٣٣٠(context, "404"))) {
            this.f٢١٤.m٣٣٢(context, "404", "", true);
        }
        if (r0.f٢٨٢ == 0) {
            C٠٠٩٥ r12 = this.f٢١٤;
            String str2 = AbstractC٠٠٣٥.f٨٥;
            r12.getClass();
            long j3 = C٠٠٩٥.m٣٢٨(context, "502");
            long jMyUid = Process.myUid();
            if (j3 != jMyUid) {
                r12.m٣٣٢(context, "502", android.support.v4.media.session.इॡॵग.रझॵऋ(jMyUid, ""), false);
            }
        }
        this.f٢١٤.m٣٣٣(context, "204", String.format("%d_%d_%d_%d_%d_%d", new Object[]{Integer.valueOf(r0.f٢٨٢), 1, Integer.valueOf(i), 1, Integer.valueOf(r0.f٢٨٧), Integer.valueOf(r0.f٢٨٤)}));
        return r0;
    }
}