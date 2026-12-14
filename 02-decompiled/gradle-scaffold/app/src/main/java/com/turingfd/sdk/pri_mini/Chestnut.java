package com.turingfd.sdk.pri_mini;

import java.io.PrintStream;
import java.util.HashMap;
import java.util.Map;
import p٠٣٣.AbstractC١٣٠٧;

public final class Chestnut extends Norma {
    public static byte[] k = null;
    public static Map<String, String> l = null;
    public static final /* synthetic */ boolean m = true;
    public byte[] g;
    public Map<String, String> i;
    public Map<String, String> j;
    public short a = 0;
    public byte b = 0;
    public int c = 0;
    public int d = 0;
    public String e = null;
    public String f = null;
    public int h = 0;

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٣٩ r3) {
        r3.m١٥٧(this.a, 1);
        r3.m١٥٥(this.b, 2);
        r3.m١٦٤(this.c, 3);
        r3.m١٦٤(this.d, 4);
        r3.m١٦٥(this.e, 5);
        r3.m١٦٥(this.f, 6);
        r3.m١٥٩(this.g, 7);
        r3.m١٦٤(this.h, 8);
        r3.m١٦٣(this.i, 9);
        r3.m١٦٣(this.j, 10);
    }

    public Object clone() throws AssertionError {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            if (m) {
                return null;
            }
            throw new AssertionError();
        }
    }

    public boolean equals(Object obj) {
        Chestnut chestnut = (Chestnut) obj;
        short s = chestnut.a;
        int i = AbstractC٠٠٦٤.f١٦٥;
        if (1 != s || 1 != chestnut.b || 1 != chestnut.c || 1 != chestnut.d) {
            return false;
        }
        Integer num = 1;
        if (!num.equals(chestnut.e)) {
            return false;
        }
        Integer num2 = 1;
        if (!num2.equals(chestnut.f)) {
            return false;
        }
        Integer num3 = 1;
        if (!num3.equals(chestnut.g) || 1 != chestnut.h) {
            return false;
        }
        Integer num4 = 1;
        if (!num4.equals(chestnut.i)) {
            return false;
        }
        Integer num5 = 1;
        return num5.equals(chestnut.j);
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٥٧ r14) throws RuntimeException {
        String str;
        try {
            this.a = r14.m٢٤٠(this.a, 1, true);
            this.b = r14.m٢٣١(this.b, 2, true);
            this.c = r14.m٢٤٣(this.c, 3, true);
            this.d = r14.m٢٤٣(this.d, 4, true);
            this.e = r14.m٢٢٧(5, true);
            this.f = r14.m٢٢٧(6, true);
            if (k == null) {
                k = new byte[]{0};
            }
            this.g = r14.m٢٣٢(7, true);
            this.h = r14.m٢٤٣(this.h, 8, true);
            if (l == null) {
                HashMap map = new HashMap();
                l = map;
                map.put("", "");
            }
            this.i = r14.m٢٣٩(9, l, true);
            if (l == null) {
                HashMap map2 = new HashMap();
                l = map2;
                map2.put("", "");
            }
            this.j = r14.m٢٣٩(10, l, true);
        } catch (Exception e) {
            e.printStackTrace();
            PrintStream printStream = System.out;
            StringBuilder sb = AbstractC١٣٠٧.m٣٣٩٩("RequestPacket decode error ");
            byte[] bArr = this.g;
            if (bArr == null || bArr.length == 0) {
                str = null;
            } else {
                char[] cArr = new char[bArr.length * 2];
                for (int i = 0; i < bArr.length; i++) {
                    byte b = bArr[i];
                    int i2 = i * 2;
                    char[] cArr2 = णॹऊक.ॽॴऄऌ.ओथऱछ;
                    cArr[i2 + 1] = cArr2[b & 15];
                    cArr[i2] = cArr2[((byte) (b >>> 4)) & 15];
                }
                str = new String(cArr);
            }
            sb.append(str);
            printStream.println(sb.toString());
            throw new RuntimeException(e);
        }
    }
}