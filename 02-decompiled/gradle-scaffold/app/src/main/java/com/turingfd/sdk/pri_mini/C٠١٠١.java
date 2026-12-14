package com.turingfd.sdk.pri_mini;

import android.content.Context;
import android.text.TextUtils;
import com.tongdaxing.xchat_framework.coremanager.IAppInfoCore;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.reflect.AbstractC٠٤٧١;

public final class C٠١٠١ {

    public static final String f٢٩٠ = इईजऐ.षग़य़ख.रझॵऋ(इईजऐ.षग़य़ख.ठऐहॼ);

    public static final long f٢٨٨ = TimeUnit.HOURS.toMillis(32);

    public static final C٠١٠١ f٢٨٩ = new C٠١٠١();

    public volatile Csynchronized f٢٩١ = null;

    public final AtomicBoolean f٢٩٣ = new AtomicBoolean(false);

    public final ReentrantReadWriteLock f٢٩٢ = new ReentrantReadWriteLock();

    public static Csynchronized m٣٣٩(String str, boolean z) {
        try {
            byte[] bArr = AbstractC٠١٠٧.m٣٥٧(str);
            if (bArr == null) {
                return null;
            }
            if (!z || ((bArr = AbstractC٠٤٧١.m١٠٢١(आजॡॾ.ॺलऎऑ.यॿळप(bArr, आजॡॾ.ॺलऎऑ.छबऩआ()))) != null && bArr.length != 0)) {
                Csynchronized csynchronized = new Csynchronized();
                csynchronized.a(new C٠٠٥٧(bArr));
                return csynchronized;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String m٣٤٠(String str) {
        Context context;
        synchronized (AbstractC٠٠٤٢.class) {
            context = AbstractC٠٠٤٢.f١٠٧;
        }
        File dir = context.getDir("turingfd_pri", 0);
        if (dir == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(dir.getAbsolutePath());
        String str2 = File.separator;
        File file = new File(तचएग.षग़य़ख.ॿशऔठ(str2, sb, "12"));
        if (!file.exists() && !file.mkdirs()) {
            return "";
        }
        return file.getAbsolutePath() + str2 + com.bumptech.glide.ॺलऎऑ.रझॵऋ + "_pri_mini_" + str;
    }

    public final Csynchronized m٣٤١() {
        this.f٢٩٢.readLock().lock();
        try {
            if (this.f٢٩٣.get()) {
                Csynchronized csynchronized = this.f٢٩١;
                this.f٢٩٢.readLock().unlock();
                return csynchronized;
            }
            synchronized (this.f٢٩٣) {
                if (this.f٢٩٣.get()) {
                    Csynchronized csynchronized2 = this.f٢٩١;
                    this.f٢٩٢.readLock().unlock();
                    return csynchronized2;
                }
                Csynchronized csynchronized3 = m٣٣٩(m٣٤٠(IAppInfoCore.BANNED_P2P), true);
                if (csynchronized3 == null) {
                    csynchronized3 = m٣٣٩(m٣٤٠(IAppInfoCore.BANNED_ROOM), false);
                }
                this.f٢٩١ = csynchronized3;
                this.f٢٩٣.set(true);
                Csynchronized csynchronized4 = this.f٢٩١;
                this.f٢٩٢.readLock().unlock();
                return csynchronized4;
            }
        } catch (Throwable th) {
            this.f٢٩٢.readLock().unlock();
            throw th;
        }
    }

    public final String m٣٤٢() {
        String str = !m٣٤٤() ? इईजऐ.षग़य़ख.ॺलऎऑ(इईजऐ.षग़य़ख.ऒॻऱष) : m٣٤٥("a_f_ok_c");
        String str2 = m٣٤٥("a_f_ok_s");
        HashSet<String> hashSet = new HashSet();
        if (!TextUtils.isEmpty(str)) {
            for (CharSequence charSequence : str.split(",")) {
                if (!TextUtils.isEmpty(charSequence)) {
                    hashSet.add(charSequence);
                }
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            synchronized (C٠٠٨٠.class) {
            }
            if (AbstractC٠٤٧١.m٩٩٦()) {
                for (CharSequence charSequence2 : str2.split(",")) {
                    if (!TextUtils.isEmpty(charSequence2)) {
                        hashSet.add(charSequence2);
                    }
                }
            }
        }
        if (hashSet.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str3 : hashSet) {
            if (sb.length() > 0) {
                sb.append(",");
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    public final void m٣٤٣(Csynchronized csynchronized, boolean z) {
        this.f٢٩٢.writeLock().lock();
        if (z) {
            try {
                C٠٠٣٩ r4 = new C٠٠٣٩();
                csynchronized.a(r4);
                if (AbstractC٠١٠٧.m٣٥٦(m٣٤٠(IAppInfoCore.BANNED_P2P), आजॡॾ.ॺलऎऑ.नखऴॴ(AbstractC٠٤٧١.m١٠١٨(r4.m١٥٤()), आजॡॾ.ॺलऎऑ.छबऩआ()))) {
                    File file = new File(m٣٤٠(IAppInfoCore.BANNED_ROOM));
                    if (file.exists()) {
                        file.delete();
                    }
                }
            } finally {
                this.f٢٩١ = csynchronized;
                this.f٢٩٢.writeLock().unlock();
            }
        }
    }

    public final boolean m٣٤٤() {
        return m٣٤١() != null;
    }

    public final String m٣٤٥(String str) {
        Map<String, String> map;
        Csynchronized csynchronized = m٣٤١();
        if (csynchronized == null || (map = csynchronized.g) == null) {
            return null;
        }
        return (String) map.get(str);
    }

    public final boolean m٣٤٦(String str, boolean z) {
        String str2 = m٣٤٥(str);
        if (str2 != null) {
            try {
                return Integer.parseInt(str2) > 0;
            } catch (NumberFormatException unused) {
            }
        }
        return z;
    }

    public final HashSet m٣٤٧() {
        String str = !m٣٤٤() ? इईजऐ.षग़य़ख.ॺलऎऑ(इईजऐ.षग़य़ख.कळढ़ध) : m٣٤٥("p_l_h_l");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashSet hashSet = new HashSet();
        Collections.addAll(hashSet, str.split(","));
        return hashSet;
    }
}