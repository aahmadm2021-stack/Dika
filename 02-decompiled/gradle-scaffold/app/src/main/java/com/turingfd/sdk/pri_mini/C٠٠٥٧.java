package com.turingfd.sdk.pri_mini;

import com.yalantis.ucrop.view.CropImageView;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class C٠٠٥٧ {

    public ByteBuffer f١٤٥;

    public String f١٤٦ = "GBK";

    public C٠٠٥٧(byte[] bArr) {
        this.f١٤٥ = ByteBuffer.wrap(bArr);
    }

    public final String m٢٢٧(int i, boolean z) {
        if (!m٢٣٨(i)) {
            if (z) {
                throw new Lacerta("require field not exist.");
            }
            return null;
        }
        ByteBuffer byteBuffer = this.f١٤٥;
        byte b = byteBuffer.get();
        byte b2 = (byte) (b & 15);
        if (((b & 240) >> 4) == 15) {
            byteBuffer.get();
        }
        if (b2 == 6) {
            int i2 = this.f١٤٥.get();
            if (i2 < 0) {
                i2 += 256;
            }
            byte[] bArr = new byte[i2];
            this.f١٤٥.get(bArr);
            try {
                return new String(bArr, this.f١٤٦);
            } catch (UnsupportedEncodingException unused) {
                return new String(bArr);
            }
        }
        if (b2 != 7) {
            if (b2 == 11) {
                return null;
            }
            throw new Lacerta("type mismatch.");
        }
        int i3 = this.f١٤٥.getInt();
        if (i3 > 104857600 || i3 < 0) {
            throw new Lacerta(com.bumptech.glide.इॡॵग.ओथऱछ("String too long: ", i3));
        }
        byte[] bArr2 = new byte[i3];
        this.f١٤٥.get(bArr2);
        try {
            return new String(bArr2, this.f١٤٦);
        } catch (UnsupportedEncodingException unused2) {
            return new String(bArr2);
        }
    }

    public final long m٢٢٨(long j, int i, boolean z) {
        if (m٢٣٨(i)) {
            ByteBuffer byteBuffer = this.f١٤٥;
            byte b = byteBuffer.get();
            byte b2 = (byte) (b & 15);
            if (((b & 240) >> 4) == 15) {
                byteBuffer.get();
            }
            if (b2 != 11) {
                if (b2 == 12) {
                    return 0L;
                }
                if (b2 == 0) {
                    return this.f١٤٥.get();
                }
                if (b2 == 1) {
                    return this.f١٤٥.getShort();
                }
                if (b2 == 2) {
                    return this.f١٤٥.getInt();
                }
                if (b2 == 3) {
                    return this.f١٤٥.getLong();
                }
                throw new Lacerta("type mismatch.");
            }
        } else if (z) {
            throw new Lacerta("require field not exist.");
        }
        return j;
    }

    public final Norma m٢٢٩(Norma norma, int i, boolean z) {
        if (!m٢٣٨(i)) {
            if (z) {
                throw new Lacerta("require field not exist.");
            }
            return null;
        }
        try {
            Norma norma2 = (Norma) norma.getClass().newInstance();
            ByteBuffer byteBuffer = this.f١٤٥;
            byte b = byteBuffer.get();
            byte b2 = (byte) (b & 15);
            if (((b & 240) >> 4) == 15) {
                byteBuffer.get();
            }
            if (b2 != 10) {
                throw new Lacerta("type mismatch.");
            }
            norma2.a(this);
            m٢٣٣();
            return norma2;
        } catch (Exception e) {
            throw new Lacerta(e.getMessage());
        }
    }

    public final boolean m٢٣٠(boolean z, int i, boolean z2) {
        return m٢٣١(z ? (byte) 1 : (byte) 0, i, z2) != 0;
    }

    public final byte m٢٣١(byte b, int i, boolean z) {
        if (m٢٣٨(i)) {
            ByteBuffer byteBuffer = this.f١٤٥;
            byte b2 = byteBuffer.get();
            byte b3 = (byte) (b2 & 15);
            if (((b2 & 240) >> 4) == 15) {
                byteBuffer.get();
            }
            if (b3 == 0) {
                return this.f١٤٥.get();
            }
            if (b3 != 11) {
                if (b3 == 12) {
                    return (byte) 0;
                }
                throw new Lacerta("type mismatch.");
            }
        } else if (z) {
            throw new Lacerta("require field not exist.");
        }
        return b;
    }

    public final byte[] m٢٣٢(int i, boolean z) {
        if (!m٢٣٨(i)) {
            if (z) {
                throw new Lacerta("require field not exist.");
            }
            return null;
        }
        ByteBuffer byteBuffer = this.f١٤٥;
        byte b = byteBuffer.get();
        byte b2 = (byte) (b & 15);
        if (((b & 240) >> 4) == 15) {
            byteBuffer.get();
        }
        if (b2 == 9) {
            int i2 = m٢٤٣(0, 0, true);
            if (i2 < 0) {
                throw new Lacerta(com.bumptech.glide.इॡॵग.ओथऱछ("size invalid: ", i2));
            }
            byte[] bArr = new byte[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                bArr[i3] = m٢٣١(bArr[0], 0, true);
            }
            return bArr;
        }
        if (b2 == 11) {
            return null;
        }
        if (b2 != 13) {
            throw new Lacerta("type mismatch.");
        }
        ByteBuffer byteBuffer2 = this.f١٤٥;
        byte b3 = byteBuffer2.get();
        byte b4 = (byte) (b3 & 15);
        if (((b3 & 240) >> 4) == 15) {
            byteBuffer2.get();
        }
        if (b4 != 0) {
            StringBuilder sb = android.support.v4.media.session.इॡॵग.ओठउख(i, "type mismatch, tag: ", b2, ", type: ", ", ");
            sb.append(b4);
            throw new Lacerta(sb.toString());
        }
        int i4 = m٢٤٣(0, 0, true);
        if (i4 >= 0) {
            byte[] bArr2 = new byte[i4];
            this.f١٤٥.get(bArr2);
            return bArr2;
        }
        StringBuilder sb2 = android.support.v4.media.session.इॡॵग.ओठउख(i, "invalid size, tag: ", b2, ", type: ", ", ");
        sb2.append(b4);
        sb2.append(", size: ");
        sb2.append(i4);
        throw new Lacerta(sb2.toString());
    }

    public final void m٢٣٣() {
        while (this.f١٤٥.remaining() != 0) {
            ByteBuffer byteBuffer = this.f١٤٥;
            byte b = byteBuffer.get();
            byte b2 = (byte) (b & 15);
            if (((b & 240) >> 4) == 15) {
                byteBuffer.get();
            }
            m٢٣٤(b2);
            if (b2 == 11) {
                return;
            }
        }
    }

    public final void m٢٣٤(byte b) {
        int i = 0;
        switch (b) {
            case 0:
                m٢٣٧(1);
                return;
            case 1:
                m٢٣٧(2);
                return;
            case 2:
                m٢٣٧(4);
                return;
            case 3:
                m٢٣٧(8);
                return;
            case 4:
                m٢٣٧(4);
                return;
            case 5:
                m٢٣٧(8);
                return;
            case 6:
                int i2 = this.f١٤٥.get();
                if (i2 < 0) {
                    i2 += 256;
                }
                m٢٣٧(i2);
                return;
            case 7:
                m٢٣٧(this.f١٤٥.getInt());
                return;
            case 8:
                int i3 = m٢٤٣(0, 0, true);
                while (i < i3 * 2) {
                    m٢٤٢();
                    i++;
                }
                return;
            case 9:
                int i4 = m٢٤٣(0, 0, true);
                while (i < i4) {
                    m٢٤٢();
                    i++;
                }
                return;
            case 10:
                m٢٣٣();
                return;
            case 11:
            case 12:
                return;
            case 13:
                ByteBuffer byteBuffer = this.f١٤٥;
                byte b2 = byteBuffer.get();
                byte b3 = (byte) (b2 & 15);
                if (((b2 & 240) >> 4) == 15) {
                    byteBuffer.get();
                }
                if (b3 != 0) {
                    throw new Lacerta(android.support.v4.media.session.इॡॵग.छकवध("skipField with invalid type, type value: ", b, b3, ", "));
                }
                m٢٣٧(m٢٤٣(0, 0, true));
                return;
            default:
                throw new Lacerta("invalid type.");
        }
    }

    public final float m٢٣٥(float f, int i, boolean z) {
        if (m٢٣٨(i)) {
            ByteBuffer byteBuffer = this.f١٤٥;
            byte b = byteBuffer.get();
            byte b2 = (byte) (b & 15);
            if (((b & 240) >> 4) == 15) {
                byteBuffer.get();
            }
            if (b2 == 4) {
                return this.f١٤٥.getFloat();
            }
            if (b2 != 11) {
                if (b2 == 12) {
                    return CropImageView.DEFAULT_ASPECT_RATIO;
                }
                throw new Lacerta("type mismatch.");
            }
        } else if (z) {
            throw new Lacerta("require field not exist.");
        }
        return f;
    }

    public final Object[] m٢٣٦(Object obj, int i, boolean z) {
        if (!m٢٣٨(i)) {
            if (z) {
                throw new Lacerta("require field not exist.");
            }
            return null;
        }
        ByteBuffer byteBuffer = this.f١٤٥;
        byte b = byteBuffer.get();
        byte b2 = (byte) (b & 15);
        if (((b & 240) >> 4) == 15) {
            byteBuffer.get();
        }
        if (b2 != 9) {
            if (b2 == 11) {
                return null;
            }
            throw new Lacerta("type mismatch.");
        }
        int i2 = m٢٤٣(0, 0, true);
        if (i2 < 0) {
            throw new Lacerta(com.bumptech.glide.इॡॵग.ओथऱछ("size invalid: ", i2));
        }
        Object[] objArr = (Object[]) Array.newInstance(obj.getClass(), i2);
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = m٢٣٩(0, obj, true);
        }
        return objArr;
    }

    public final void m٢٣٧(int i) {
        ByteBuffer byteBuffer = this.f١٤٥;
        byteBuffer.position(byteBuffer.position() + i);
    }

    public final boolean m٢٣٨(int i) {
        int i2;
        int i3;
        while (true) {
            try {
                ByteBuffer byteBufferDuplicate = this.f١٤٥.duplicate();
                byte b = byteBufferDuplicate.get();
                byte b2 = (byte) (b & 15);
                i2 = (b & 240) >> 4;
                if (i2 == 15) {
                    i2 = byteBufferDuplicate.get() & 255;
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                if (i <= i2 || b2 == 11) {
                    break;
                    break;
                }
                m٢٣٧(i3);
                m٢٣٤(b2);
            } catch (Lacerta | BufferUnderflowException unused) {
            }
        }
        return i == i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.io.Serializable, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v14, types: [float[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r11v19, types: [java.io.Serializable, long[]] */
    /* JADX WARN: Type inference failed for: r11v24, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r11v9, types: [double[], java.io.Serializable] */
    public final Serializable m٢٣٩(int i, Object obj, boolean z) {
        if (obj instanceof Byte) {
            return Byte.valueOf(m٢٣١((byte) 0, i, z));
        }
        if (obj instanceof Boolean) {
            return Boolean.valueOf(m٢٣٠(false, i, z));
        }
        if (obj instanceof Short) {
            return Short.valueOf(m٢٤٠((short) 0, i, z));
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(m٢٤٣(0, i, z));
        }
        if (obj instanceof Long) {
            return Long.valueOf(m٢٢٨(0L, i, z));
        }
        if (obj instanceof Float) {
            return Float.valueOf(m٢٣٥(CropImageView.DEFAULT_ASPECT_RATIO, i, z));
        }
        if (obj instanceof Double) {
            return Double.valueOf(m٢٤١(0.0d, i, z));
        }
        if (obj instanceof String) {
            return m٢٢٧(i, z);
        }
        if (obj instanceof Map) {
            return m٢٤٤((Map) obj, i, z);
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (list == null || list.isEmpty()) {
                return new ArrayList();
            }
            Object[] objArr = m٢٣٦(list.get(0), i, z);
            if (objArr == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : objArr) {
                arrayList.add(obj2);
            }
            return arrayList;
        }
        if (obj instanceof Norma) {
            return m٢٢٩((Norma) obj, i, z);
        }
        if (!obj.getClass().isArray()) {
            throw new Lacerta("read object error: unsupport type.");
        }
        if ((obj instanceof byte[]) || (obj instanceof Byte[])) {
            return m٢٣٢(i, z);
        }
        if (obj instanceof boolean[]) {
            if (!m٢٣٨(i)) {
                if (z) {
                    throw new Lacerta("require field not exist.");
                }
                return null;
            }
            ByteBuffer byteBuffer = this.f١٤٥;
            byte b = byteBuffer.get();
            byte b2 = (byte) (b & 15);
            if (((b & 240) >> 4) == 15) {
                byteBuffer.get();
            }
            if (b2 != 9) {
                if (b2 == 11) {
                    return null;
                }
                throw new Lacerta("type mismatch.");
            }
            int i2 = m٢٤٣(0, 0, true);
            if (i2 < 0) {
                throw new Lacerta(com.bumptech.glide.इॡॵग.ओथऱछ("size invalid: ", i2));
            }
            boolean[] zArr = new boolean[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                zArr[i3] = m٢٣٠(zArr[0], 0, true);
            }
            return zArr;
        }
        if (obj instanceof short[]) {
            if (!m٢٣٨(i)) {
                if (z) {
                    throw new Lacerta("require field not exist.");
                }
                return null;
            }
            ByteBuffer byteBuffer2 = this.f١٤٥;
            byte b3 = byteBuffer2.get();
            byte b4 = (byte) (b3 & 15);
            if (((b3 & 240) >> 4) == 15) {
                byteBuffer2.get();
            }
            if (b4 != 9) {
                if (b4 == 11) {
                    return null;
                }
                throw new Lacerta("type mismatch.");
            }
            int i4 = m٢٤٣(0, 0, true);
            if (i4 < 0) {
                throw new Lacerta(com.bumptech.glide.इॡॵग.ओथऱछ("size invalid: ", i4));
            }
            short[] sArr = new short[i4];
            for (int i5 = 0; i5 < i4; i5++) {
                sArr[i5] = m٢٤٠(sArr[0], 0, true);
            }
            return sArr;
        }
        if (obj instanceof int[]) {
            if (!m٢٣٨(i)) {
                if (z) {
                    throw new Lacerta("require field not exist.");
                }
                return null;
            }
            ByteBuffer byteBuffer3 = this.f١٤٥;
            byte b5 = byteBuffer3.get();
            byte b6 = (byte) (b5 & 15);
            if (((b5 & 240) >> 4) == 15) {
                byteBuffer3.get();
            }
            if (b6 != 9) {
                if (b6 == 11) {
                    return null;
                }
                throw new Lacerta("type mismatch.");
            }
            int i6 = m٢٤٣(0, 0, true);
            if (i6 < 0) {
                throw new Lacerta(com.bumptech.glide.इॡॵग.ओथऱछ("size invalid: ", i6));
            }
            ?? r11 = new int[i6];
            for (int i7 = 0; i7 < i6; i7++) {
                r11[i7] = m٢٤٣(r11[0], 0, true);
            }
            return r11;
        }
        if (obj instanceof long[]) {
            if (!m٢٣٨(i)) {
                if (z) {
                    throw new Lacerta("require field not exist.");
                }
                return null;
            }
            ByteBuffer byteBuffer4 = this.f١٤٥;
            byte b7 = byteBuffer4.get();
            byte b8 = (byte) (b7 & 15);
            if (((b7 & 240) >> 4) == 15) {
                byteBuffer4.get();
            }
            if (b8 != 9) {
                if (b8 == 11) {
                    return null;
                }
                throw new Lacerta("type mismatch.");
            }
            int i8 = m٢٤٣(0, 0, true);
            if (i8 < 0) {
                throw new Lacerta(com.bumptech.glide.इॡॵग.ओथऱछ("size invalid: ", i8));
            }
            ?? r12 = new long[i8];
            for (int i9 = 0; i9 < i8; i9++) {
                r12[i9] = m٢٢٨(r12[0], 0, true);
            }
            return r12;
        }
        if (obj instanceof float[]) {
            if (!m٢٣٨(i)) {
                if (z) {
                    throw new Lacerta("require field not exist.");
                }
                return null;
            }
            ByteBuffer byteBuffer5 = this.f١٤٥;
            byte b9 = byteBuffer5.get();
            byte b10 = (byte) (b9 & 15);
            if (((b9 & 240) >> 4) == 15) {
                byteBuffer5.get();
            }
            if (b10 != 9) {
                if (b10 == 11) {
                    return null;
                }
                throw new Lacerta("type mismatch.");
            }
            int i10 = m٢٤٣(0, 0, true);
            if (i10 < 0) {
                throw new Lacerta(com.bumptech.glide.इॡॵग.ओथऱछ("size invalid: ", i10));
            }
            ?? r13 = new float[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                r13[i11] = m٢٣٥(r13[0], 0, true);
            }
            return r13;
        }
        if (!(obj instanceof double[])) {
            Object[] objArr2 = (Object[]) obj;
            if (objArr2.length != 0) {
                return m٢٣٦(objArr2[0], i, z);
            }
            throw new Lacerta("unable to get type of key and value.");
        }
        if (!m٢٣٨(i)) {
            if (z) {
                throw new Lacerta("require field not exist.");
            }
            return null;
        }
        ByteBuffer byteBuffer6 = this.f١٤٥;
        byte b11 = byteBuffer6.get();
        byte b12 = (byte) (b11 & 15);
        if (((b11 & 240) >> 4) == 15) {
            byteBuffer6.get();
        }
        if (b12 != 9) {
            if (b12 == 11) {
                return null;
            }
            throw new Lacerta("type mismatch.");
        }
        int i12 = m٢٤٣(0, 0, true);
        if (i12 < 0) {
            throw new Lacerta(com.bumptech.glide.इॡॵग.ओथऱछ("size invalid: ", i12));
        }
        ?? r14 = new double[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            r14[i13] = m٢٤١(r14[0], 0, true);
        }
        return r14;
    }

    public final short m٢٤٠(short s, int i, boolean z) {
        if (m٢٣٨(i)) {
            ByteBuffer byteBuffer = this.f١٤٥;
            byte b = byteBuffer.get();
            byte b2 = (byte) (b & 15);
            if (((b & 240) >> 4) == 15) {
                byteBuffer.get();
            }
            if (b2 == 0) {
                return this.f١٤٥.get();
            }
            if (b2 == 1) {
                return this.f١٤٥.getShort();
            }
            if (b2 != 11) {
                if (b2 == 12) {
                    return (short) 0;
                }
                throw new Lacerta("type mismatch.");
            }
        } else if (z) {
            throw new Lacerta("require field not exist.");
        }
        return s;
    }

    public final double m٢٤١(double d, int i, boolean z) {
        if (m٢٣٨(i)) {
            ByteBuffer byteBuffer = this.f١٤٥;
            byte b = byteBuffer.get();
            byte b2 = (byte) (b & 15);
            if (((b & 240) >> 4) == 15) {
                byteBuffer.get();
            }
            if (b2 == 4) {
                return this.f١٤٥.getFloat();
            }
            if (b2 == 5) {
                return this.f١٤٥.getDouble();
            }
            if (b2 != 11) {
                if (b2 == 12) {
                    return 0.0d;
                }
                throw new Lacerta("type mismatch.");
            }
        } else if (z) {
            throw new Lacerta("require field not exist.");
        }
        return d;
    }

    public final void m٢٤٢() {
        ByteBuffer byteBuffer = this.f١٤٥;
        byte b = byteBuffer.get();
        byte b2 = (byte) (b & 15);
        if (((b & 240) >> 4) == 15) {
            byteBuffer.get();
        }
        m٢٣٤(b2);
    }

    public final int m٢٤٣(int i, int i2, boolean z) {
        if (m٢٣٨(i2)) {
            ByteBuffer byteBuffer = this.f١٤٥;
            byte b = byteBuffer.get();
            byte b2 = (byte) (b & 15);
            if (((b & 240) >> 4) == 15) {
                byteBuffer.get();
            }
            if (b2 == 0) {
                return this.f١٤٥.get();
            }
            if (b2 == 1) {
                return this.f١٤٥.getShort();
            }
            if (b2 == 2) {
                return this.f١٤٥.getInt();
            }
            if (b2 != 11) {
                if (b2 == 12) {
                    return 0;
                }
                throw new Lacerta("type mismatch.");
            }
        } else if (z) {
            throw new Lacerta("require field not exist.");
        }
        return i;
    }

    public final HashMap m٢٤٤(Map map, int i, boolean z) {
        HashMap map2 = new HashMap();
        if (map == null || map.isEmpty()) {
            return new HashMap();
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Object key = entry.getKey();
        Object value = entry.getValue();
        if (m٢٣٨(i)) {
            ByteBuffer byteBuffer = this.f١٤٥;
            byte b = byteBuffer.get();
            byte b2 = (byte) (b & 15);
            if (((b & 240) >> 4) == 15) {
                byteBuffer.get();
            }
            if (b2 == 8) {
                int i2 = m٢٤٣(0, 0, true);
                if (i2 < 0) {
                    throw new Lacerta(com.bumptech.glide.इॡॵग.ओथऱछ("size invalid: ", i2));
                }
                for (int i3 = 0; i3 < i2; i3++) {
                    map2.put(m٢٣٩(0, key, true), m٢٣٩(1, value, true));
                }
            } else if (b2 != 11) {
                throw new Lacerta("type mismatch.");
            }
        } else if (z) {
            throw new Lacerta("require field not exist.");
        }
        return map2;
    }
}