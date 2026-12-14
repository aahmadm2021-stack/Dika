package com.turingfd.sdk.pri_mini;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p٠٣٣.AbstractC١٣٠٧;

public final class C٠٠٣٩ {

    public String f٩٨ = "GBK";

    public ByteBuffer f٩٧ = ByteBuffer.allocate(128);

    public final void m١٥٢(long j, int i) {
        m١٥٨(10);
        if (j >= -2147483648L && j <= 2147483647L) {
            m١٦٤((int) j, i);
        } else {
            m١٥٦((byte) 3, i);
            this.f٩٧.putLong(j);
        }
    }

    public final void m١٥٣(Norma norma, int i) {
        m١٥٨(2);
        m١٥٦((byte) 10, i);
        norma.a(this);
        m١٥٨(2);
        m١٥٦((byte) 11, 0);
    }

    public final byte[] m١٥٤() {
        byte[] bArr = new byte[this.f٩٧.position()];
        System.arraycopy(this.f٩٧.array(), 0, bArr, 0, this.f٩٧.position());
        return bArr;
    }

    public final void m١٥٥(byte b, int i) {
        m١٥٨(3);
        if (b == 0) {
            m١٥٦((byte) 12, i);
        } else {
            m١٥٦((byte) 0, i);
            this.f٩٧.put(b);
        }
    }

    public final void m١٥٦(byte b, int i) {
        if (i < 15) {
            this.f٩٧.put((byte) (b | (i << 4)));
        } else {
            if (i >= 256) {
                throw new LeoMinor(com.bumptech.glide.इॡॵग.ओथऱछ("tag is too large: ", i));
            }
            this.f٩٧.put((byte) (b | 240));
            this.f٩٧.put((byte) i);
        }
    }

    public final void m١٥٧(short s, int i) {
        m١٥٨(4);
        if (s >= -128 && s <= 127) {
            m١٥٥((byte) s, i);
        } else {
            m١٥٦((byte) 1, i);
            this.f٩٧.putShort(s);
        }
    }

    public final void m١٥٨(int i) {
        if (this.f٩٧.remaining() < i) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate((this.f٩٧.capacity() + i) * 2);
            byteBufferAllocate.put(this.f٩٧.array(), 0, this.f٩٧.position());
            this.f٩٧ = byteBufferAllocate;
        }
    }

    public final void m١٥٩(byte[] bArr, int i) {
        m١٥٨(bArr.length + 8);
        m١٥٦((byte) 13, i);
        m١٥٦((byte) 0, 0);
        m١٦٤(bArr.length, 0);
        this.f٩٧.put(bArr);
    }

    public final void m١٦٠(Object obj, int i) {
        if (obj instanceof Byte) {
            m١٥٥(((Byte) obj).byteValue(), i);
            return;
        }
        if (obj instanceof Boolean) {
            m١٥٥(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0, i);
            return;
        }
        if (obj instanceof Short) {
            m١٥٧(((Short) obj).shortValue(), i);
            return;
        }
        if (obj instanceof Integer) {
            m١٦٤(((Integer) obj).intValue(), i);
            return;
        }
        if (obj instanceof Long) {
            m١٥٢(((Long) obj).longValue(), i);
            return;
        }
        if (obj instanceof Float) {
            m١٦٢(((Float) obj).floatValue(), i);
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            m١٥٨(10);
            m١٥٦((byte) 5, i);
            this.f٩٧.putDouble(dDoubleValue);
            return;
        }
        if (obj instanceof String) {
            m١٦٥((String) obj, i);
            return;
        }
        if (obj instanceof Map) {
            m١٦٣((Map) obj, i);
            return;
        }
        if (obj instanceof List) {
            m١٦١((List) obj, i);
            return;
        }
        if (obj instanceof Norma) {
            m١٥٣((Norma) obj, i);
            return;
        }
        if (obj instanceof byte[]) {
            m١٥٩((byte[]) obj, i);
            return;
        }
        if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            m١٥٨(8);
            m١٥٦((byte) 9, i);
            m١٦٤(zArr.length, 0);
            for (boolean z : zArr) {
                m١٥٥(z ? (byte) 1 : (byte) 0, 0);
            }
            return;
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            m١٥٨(8);
            m١٥٦((byte) 9, i);
            m١٦٤(sArr.length, 0);
            for (short s : sArr) {
                m١٥٧(s, 0);
            }
            return;
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            m١٥٨(8);
            m١٥٦((byte) 9, i);
            m١٦٤(iArr.length, 0);
            for (int i2 : iArr) {
                m١٦٤(i2, 0);
            }
            return;
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            m١٥٨(8);
            m١٥٦((byte) 9, i);
            m١٦٤(jArr.length, 0);
            for (long j : jArr) {
                m١٥٢(j, 0);
            }
            return;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            m١٥٨(8);
            m١٥٦((byte) 9, i);
            m١٦٤(fArr.length, 0);
            for (float f : fArr) {
                m١٦٢(f, 0);
            }
            return;
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            m١٥٨(8);
            m١٥٦((byte) 9, i);
            m١٦٤(dArr.length, 0);
            for (double d : dArr) {
                m١٥٨(10);
                m١٥٦((byte) 5, 0);
                this.f٩٧.putDouble(d);
            }
            return;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                m١٦١((Collection) obj, i);
                return;
            } else {
                StringBuilder sb = AbstractC١٣٠٧.m٣٣٩٩("write object error: unsupport type. ");
                sb.append(obj.getClass());
                throw new LeoMinor(sb.toString());
            }
        }
        Object[] objArr = (Object[]) obj;
        m١٥٨(8);
        m١٥٦((byte) 9, i);
        m١٦٤(objArr.length, 0);
        for (Object obj2 : objArr) {
            m١٦٠(obj2, 0);
        }
    }

    public final void m١٦١(Collection collection, int i) {
        m١٥٨(8);
        m١٥٦((byte) 9, i);
        m١٦٤(collection == null ? 0 : collection.size(), 0);
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                m١٦٠(it.next(), 0);
            }
        }
    }

    public final void m١٦٢(float f, int i) {
        m١٥٨(6);
        m١٥٦((byte) 4, i);
        this.f٩٧.putFloat(f);
    }

    public final void m١٦٣(Map map, int i) {
        m١٥٨(8);
        m١٥٦((byte) 8, i);
        m١٦٤(map == null ? 0 : map.size(), 0);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                m١٦٠(entry.getKey(), 0);
                m١٦٠(entry.getValue(), 1);
            }
        }
    }

    public final void m١٦٤(int i, int i2) {
        m١٥٨(6);
        if (i >= -32768 && i <= 32767) {
            m١٥٧((short) i, i2);
        } else {
            m١٥٦((byte) 2, i2);
            this.f٩٧.putInt(i);
        }
    }

    public final void m١٦٥(String str, int i) {
        byte[] bytes;
        try {
            bytes = str.getBytes(this.f٩٨);
        } catch (UnsupportedEncodingException unused) {
            bytes = str.getBytes();
        }
        m١٥٨(bytes.length + 10);
        if (bytes.length > 255) {
            m١٥٦((byte) 7, i);
            this.f٩٧.putInt(bytes.length);
            this.f٩٧.put(bytes);
        } else {
            m١٥٦((byte) 6, i);
            this.f٩٧.put((byte) bytes.length);
            this.f٩٧.put(bytes);
        }
    }
}