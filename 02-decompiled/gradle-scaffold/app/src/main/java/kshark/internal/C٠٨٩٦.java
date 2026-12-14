package kshark.internal;

import kotlin.collections.C٠٣٦٩;
import kotlin.jvm.internal.Intrinsics;
import kshark.PrimitiveType;

public final class C٠٨٩٦ {

    public final int f١٥٩٥;

    public int f١٥٩٦;

    public final byte[] f١٥٩٧;

    public static final int f١٥٩٣ = PrimitiveType.BOOLEAN.getHprofType();

    public static final int f١٥٨٧ = PrimitiveType.CHAR.getHprofType();

    public static final int f١٥٨٨ = PrimitiveType.FLOAT.getHprofType();

    public static final int f١٥٩٠ = PrimitiveType.DOUBLE.getHprofType();

    public static final int f١٥٩٤ = PrimitiveType.BYTE.getHprofType();

    public static final int f١٥٩١ = PrimitiveType.SHORT.getHprofType();

    public static final int f١٥٩٢ = PrimitiveType.INT.getHprofType();

    public static final int f١٥٨٩ = PrimitiveType.LONG.getHprofType();

    public C٠٨٩٦(int i, byte[] classFieldBytes) throws NullPointerException {
        Intrinsics.checkNotNullParameter(classFieldBytes, "classFieldBytes");
        this.f١٥٩٥ = i;
        this.f١٥٩٧ = classFieldBytes;
    }

    public final void m١٨٨٦() {
        int i = m١٨٩٠() & 65535;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.f١٥٩٦;
            int iIntValue = this.f١٥٩٥;
            int i4 = i3 + iIntValue;
            int i5 = i4 + 1;
            this.f١٥٩٦ = i5;
            int i6 = this.f١٥٩٧[i4] & 255;
            if (i6 != 2) {
                PrimitiveType.Companion.getClass();
                iIntValue = ((Number) C٠٣٦٩.m٨٧١(PrimitiveType.byteSizeByHprofType, Integer.valueOf(i6))).intValue();
            }
            this.f١٥٩٦ = i5 + iIntValue;
        }
    }

    public final long m١٨٨٧() {
        int i;
        int i2 = this.f١٥٩٥;
        if (i2 == 1) {
            int i3 = this.f١٥٩٦;
            this.f١٥٩٦ = i3 + 1;
            return this.f١٥٩٧[i3];
        }
        if (i2 == 2) {
            i = m١٨٩٠();
        } else {
            if (i2 != 4) {
                if (i2 == 8) {
                    return m١٨٨٨();
                }
                throw new IllegalArgumentException("ID Length must be 1, 2, 4, or 8");
            }
            i = m١٨٨٩();
        }
        return i;
    }

    public final long m١٨٨٨() {
        int i = this.f١٥٩٦;
        int i2 = i + 1;
        this.f١٥٩٦ = i2;
        byte[] bArr = this.f١٥٩٧;
        long j = (((long) bArr[i]) & 255) << 56;
        int i3 = i + 2;
        this.f١٥٩٦ = i3;
        long j2 = j | ((((long) bArr[i2]) & 255) << 48);
        int i4 = i + 3;
        this.f١٥٩٦ = i4;
        long j3 = j2 | ((((long) bArr[i3]) & 255) << 40);
        int i5 = i + 4;
        this.f١٥٩٦ = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 32);
        int i6 = i + 5;
        this.f١٥٩٦ = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 24);
        int i7 = i + 6;
        this.f١٥٩٦ = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 16);
        int i8 = i + 7;
        this.f١٥٩٦ = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 8);
        this.f١٥٩٦ = i + 8;
        return (((long) bArr[i8]) & 255) | j7;
    }

    public final int m١٨٨٩() {
        int i = this.f١٥٩٦;
        int i2 = i + 1;
        this.f١٥٩٦ = i2;
        byte[] bArr = this.f١٥٩٧;
        int i3 = (bArr[i] & 255) << 24;
        int i4 = i + 2;
        this.f١٥٩٦ = i4;
        int i5 = ((bArr[i2] & 255) << 16) | i3;
        int i6 = i + 3;
        this.f١٥٩٦ = i6;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        this.f١٥٩٦ = i + 4;
        return (bArr[i6] & 255) | i7;
    }

    public final short m١٨٩٠() {
        int i = this.f١٥٩٦;
        int i2 = i + 1;
        this.f١٥٩٦ = i2;
        byte[] bArr = this.f١٥٩٧;
        int i3 = (bArr[i] & 255) << 8;
        this.f١٥٩٦ = i + 2;
        return (short) ((bArr[i2] & 255) | i3);
    }
}