package com.turingfd.sdk.pri_mini;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.tongdaxing.xchat_framework.coremanager.IAppInfoCore;
import com.tongdaxing.xchat_framework.im.constants.IMError;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.slf4j.helpers.AbstractC١١٥٣;
import p٠٣٣.AbstractC١٣٠٧;

public final class C٠٠٤٣ {

    public static final C٠٠٤٣ f١١١ = new C٠٠٤٣();

    public static final Set f١١٢;

    public C٠٠٩٥ f١١٣;

    public C٠٠٨٠ f١١٨;

    public final HashSet f١١٥ = new HashSet();

    public final HashSet f١١٧ = new HashSet();

    public final Object f١١٦ = new Object();

    public final णॵझऒ.षग़य़ख f١١٤ = new णॵझऒ.षग़य़ख(15);

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(2);
        hashSet.add(6);
        hashSet.add(3);
        hashSet.add(32);
        hashSet.add(5);
        hashSet.add(4);
        hashSet.add(40);
        hashSet.add(43);
        hashSet.add(19);
        hashSet.add(36);
        hashSet.add(45);
        hashSet.add(136);
        hashSet.add(143);
        hashSet.add(144);
        hashSet.add(Integer.valueOf(IMError.ERROR_CODE_UID_NOT_FOUND));
        hashSet.add(10003);
        int i = com.bumptech.glide.ॺलऎऑ.रझॵऋ;
        if (i == 105668 || i == 105928 || i == 108168) {
            hashSet.add(18);
        }
        f١١٢ = Collections.unmodifiableSet(hashSet);
    }

    public static Csynchronized m٢٠٥(byte[] bArr) {
        String str = AbstractC٠٠٤٠.f١٠١;
        try {
            Durian durian = new Durian();
            durian.a(new C٠٠٥٧(bArr));
            int i = durian.a;
            if (i < 0) {
                return null;
            }
            if (i == 1) {
                return new Csynchronized();
            }
            Csynchronized csynchronized = durian.b;
            if (csynchronized == null) {
                return new Csynchronized();
            }
            Log.e("D" + com.bumptech.glide.ॺलऎऑ.रझॵऋ, "s:" + csynchronized.a + ",v:" + csynchronized.c);
            for (Map.Entry entry : csynchronized.e.entrySet()) {
            }
            Map<String, String> map = csynchronized.g;
            if (map != null) {
                for (String str2 : map.keySet()) {
                }
            }
            return csynchronized;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final byte[] m٢٠٦(Context context, boolean z) {
        byte[] bArr = new byte[0];
        HashMap map = new HashMap();
        StringBuilder sb = AbstractC١٣٠٧.m٣٣٩٩("");
        sb.append(com.bumptech.glide.ॺलऎऑ.रझॵऋ);
        map.put(IAppInfoCore.BANNED_ROOM, sb.toString());
        C٠٠٨٠ r4 = this.f١١٨;
        map.put("101", TextUtils.isEmpty(r4.f٢٣٦) ? "" : r4.f٢٣٦);
        Csynchronized csynchronized = C٠١٠١.f٢٨٩.m٣٤١();
        if (csynchronized != null) {
            map.put("2026", String.valueOf(csynchronized.a));
            map.put("2027", String.valueOf(csynchronized.c));
        }
        map.put("207", C٠٠٧٧.f٢٠٥.m٣٠٨(context).f٢٨١);
        if (z) {
            map.put("264", AbstractC٠٠٥٢.m٢٢١());
        } else {
            map.put("264", "PPNA");
        }
        try {
            SparseArray sparseArray = new SparseArray();
            String str = AbstractC٠٠٤٠.f١٠١;
            SparseArray<Object> sparseArrayE90_D97A2DB9093760EF = TNative$aa.e90_D97A2DB9093760EF(sparseArray, context, map, 0);
            if (com.google.firebase.षग़य़ख.ळउॷठ(sparseArrayE90_D97A2DB9093760EF) == 0) {
                return com.google.firebase.षग़य़ख.ॺलऎऑ(sparseArrayE90_D97A2DB9093760EF);
            }
        } catch (Throwable unused) {
        }
        return bArr;
    }

    public final void m٢٠٧() {
        Map<Integer, Integer> map;
        try {
            Csynchronized csynchronized = C٠١٠١.f٢٨٩.m٣٤١();
            if (csynchronized == null || (map = csynchronized.e) == null) {
                map = Collections.EMPTY_MAP;
            }
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            for (Map.Entry entry : map.entrySet()) {
                if (((Integer) entry.getValue()).intValue() == 0) {
                    hashSet.add(entry.getKey());
                } else {
                    hashSet2.add(entry.getKey());
                }
            }
            synchronized (this.f١١٧) {
                this.f١١٧.clear();
                this.f١١٧.addAll(f١١٢);
                this.f١١٧.addAll(hashSet);
                this.f١١٧.removeAll(hashSet2);
                synchronized (this.f١١٥) {
                    this.f١١٧.addAll(this.f١١٥);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final long m٢٠٨(Context context) {
        long jCurrentTimeMillis = 0;
        if (C٠١٠١.f٢٨٩.m٣٤٤()) {
            return 0L;
        }
        try {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            m٢١٠(context);
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            m٢٠٧();
            return jCurrentTimeMillis;
        } catch (Throwable unused) {
            return jCurrentTimeMillis;
        }
    }

    public final String m٢٠٩() {
        StringBuilder sb = new StringBuilder();
        synchronized (this.f١١٧) {
            try {
                for (Integer num : this.f١١٧) {
                    if (sb.length() > 0) {
                        sb.append(",");
                    }
                    sb.append(num);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sb.toString();
    }

    public final void m٢١٠(Context context) {
        long j;
        try {
            synchronized (this.f١١٦) {
                try {
                    C٠١٠١ r2 = C٠١٠١.f٢٨٩;
                    if (r2.m٣٤٤()) {
                        this.f١١٣.getClass();
                        long j2 = C٠٠٩٥.m٣٢٨(context, "501");
                        Csynchronized csynchronized = r2.m٣٤١();
                        if (csynchronized != null) {
                            j = csynchronized.f;
                            if (j <= 0) {
                                j = 57600;
                            }
                        } else {
                            j = 57600;
                        }
                        if (Math.abs(System.currentTimeMillis() - j2) <= j * 1000) {
                            return;
                        }
                    }
                    णडहऐ.ओथऱछ r3 = this.f١١٨.f٢٣٧;
                    if (r3 == null) {
                        r3 = C٠٠٨٠.f٢٢٢;
                    }
                    boolean z = r3.m٣١٠();
                    byte[] bArr = m٢٠٦(context, z);
                    if (bArr.length == 0) {
                        return;
                    }
                    Csynchronized csynchronized2 = m٢٠٥(AbstractC١١٥٣.m٣٠٩٣(4, bArr, 8120, 18120, this.f١١٤).ॺटॸऎ);
                    if (csynchronized2 == null) {
                        return;
                    }
                    r2.m٣٤٣(csynchronized2, z);
                    if (z) {
                        C٠٠٩٥ r4 = this.f١١٣;
                        r4.getClass();
                        r4.m٣٣٢(context, "501", "" + System.currentTimeMillis(), true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean m٢١١(int i) {
        boolean z;
        synchronized (this.f١١٧) {
            z = !this.f١١٧.contains(Integer.valueOf(i));
        }
        return z;
    }
}