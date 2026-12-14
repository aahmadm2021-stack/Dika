package com.turingfd.sdk.pri_mini;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.tongdaxing.xchat_framework.http_image.http.Request;
import java.util.HashMap;
import p٠٣٣.AbstractC١٣٠٧;

public final class C٠٠٩٥ {

    public static final String f٢٦٧;

    public final HandlerC٠١٠٨ f٢٦٨;

    static {
        StringBuilder sb = AbstractC١٣٠٧.m٣٣٩٩("turingfd_conf_");
        sb.append(com.bumptech.glide.ॺलऎऑ.रझॵऋ);
        sb.append("_");
        sb.append("pri_mini");
        f٢٦٧ = sb.toString();
    }

    public C٠٠٩٥(HandlerC٠١٠٨ r1) {
        this.f٢٦٨ = r1;
    }

    public static void m٣٢٧(Context context, HashMap map) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        try {
            sharedPreferences = context.getSharedPreferences(f٢٦٧, 0);
        } catch (Throwable unused) {
            sharedPreferences = null;
        }
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        for (String str : map.keySet()) {
            try {
                editorEdit.putString(str, AbstractC٠٠٦٢.m٢٥٠(आजॡॾ.ॺलऎऑ.नखऴॴ(((String) map.get(str)).getBytes(), आजॡॾ.ॺलऎऑ.छबऩआ())));
            } catch (Throwable unused2) {
            }
        }
        try {
            editorEdit.commit();
        } catch (Throwable unused3) {
        }
    }

    public static long m٣٢٨(Context context, String str) {
        try {
            return Long.valueOf(m٣٣٠(context, str)).longValue();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static C٠١٠٠ m٣٢٩(Context context) {
        long jLongValue;
        try {
            String str = m٣٣٠(context, "101");
            if (TextUtils.isEmpty(str)) {
                return C٠١٠٠.m٣٣٨(1);
            }
            try {
                jLongValue = Long.valueOf(m٣٣٠(context, "102")).longValue();
            } catch (Throwable unused) {
                jLongValue = 0;
            }
            String str2 = m٣٣٠(context, "104");
            String str3 = m٣٣٠(context, "105");
            String str4 = m٣٣٠(context, "106");
            String str5 = m٣٣٠(context, "110");
            C٠١١٣ r7 = new C٠١١٣();
            r7.f٣٣٣ = jLongValue;
            r7.f٣٣٥ = str;
            r7.f٣٣٤ = str2;
            r7.f٣٣٦ = str3;
            r7.f٣٣١ = str4;
            r7.f٣٣٢ = str5;
            return new C٠١٠٠(r7);
        } catch (Throwable unused2) {
            return C٠١٠٠.m٣٣٨(1);
        }
    }

    public static String m٣٣٠(Context context, String str) {
        SharedPreferences sharedPreferences;
        try {
            sharedPreferences = context.getSharedPreferences(f٢٦٧, 0);
        } catch (Throwable unused) {
            sharedPreferences = null;
        }
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(str, "");
            if (TextUtils.isEmpty(string)) {
                return string;
            }
            try {
                int i = AbstractC٠٠٦٢.f١٦٣;
                int length = string.length() / 2;
                byte[] bArr = new byte[length];
                char[] charArray = string.toUpperCase().toCharArray();
                for (int i2 = 0; i2 < length; i2++) {
                    int i3 = i2 * 2;
                    bArr[i2] = (byte) (((byte) "0123456789ABCDEF".indexOf(charArray[i3 + 1])) | (((byte) "0123456789ABCDEF".indexOf(charArray[i3])) << 4));
                }
                return AbstractC٠٠٦٢.m٢٥١(Request.DEFAULT_PARAMS_ENCODING, आजॡॾ.ॺलऎऑ.यॿळप(bArr, आजॡॾ.ॺलऎऑ.छबऩआ()));
            } catch (Throwable unused2) {
            }
        }
        return "";
    }

    public static androidx.room.जरॽऎ m٣٣١(Context context) {
        System.currentTimeMillis();
        androidx.room.जरॽऎ r0 = new androidx.room.जरॽऎ(30, 5);
        for (String str : m٣٣٠(context, "402").split("_")) {
            try {
                Long lValueOf = Long.valueOf(str);
                lValueOf.getClass();
                r0.ओथऱछ(lValueOf);
            } catch (NumberFormatException unused) {
            }
        }
        return r0;
    }

    public final void m٣٣٢(Context context, String str, String str2, boolean z) {
        HashMap map = new HashMap();
        map.put(str, str2);
        if (z) {
            m٣٢٧(context, map);
        } else {
            this.f٢٦٨.post(new com.tencent.qgame.animplayer.इॡॵग(3, context, map, false));
        }
    }

    public final void m٣٣٣(Context context, String str, String str2) {
        HashMap map = new HashMap();
        map.put(str, str2);
        this.f٢٦٨.post(new com.tencent.qgame.animplayer.इॡॵग(3, context, map, false));
    }

    public final void m٣٣٤(Context context, long j) {
        m٣٣٢(context, "503", android.support.v4.media.session.इॡॵग.रझॵऋ(j, ""), true);
    }
}