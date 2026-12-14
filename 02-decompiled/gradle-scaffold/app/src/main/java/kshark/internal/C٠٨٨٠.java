package kshark.internal;

import kotlin.jvm.internal.Intrinsics;

public final class C٠٨٨٠ {

    public int f١٥٠٧;

    public final byte[] f١٥٠٨;

    public final boolean f١٥٠٩;

    public final int f١٥١٠;

    public final int f١٥١١;

    public C٠٨٨٠(byte[] array, int i, int i2, boolean z) throws NullPointerException {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f١٥٠٨ = array;
        this.f١٥١٠ = i;
        this.f١٥٠٩ = z;
        this.f١٥١١ = i2 - 1;
    }

    public final byte m١٨٦٣() throws IllegalArgumentException {
        int i = this.f١٥٠٧;
        this.f١٥٠٧ = i + 1;
        int i2 = this.f١٥١١;
        if (i < 0 || i > i2) {
            throw new IllegalArgumentException(android.support.v4.media.session.इॡॵग.छकवध("Index ", i, i2, " should be between 0 and ").toString());
        }
        return this.f١٥٠٨[this.f١٥١٠ + i];
    }

    public final int m١٨٦٤() throws IllegalArgumentException {
        int i = this.f١٥٠٧;
        this.f١٥٠٧ = i + 4;
        int i2 = this.f١٥١١;
        if (i >= 0 && i <= i2 - 3) {
            return com.bumptech.glide.ॺलऎऑ.छऎएध(this.f١٥١٠ + i, this.f١٥٠٨);
        }
        StringBuilder sb = android.support.v4.media.session.इॡॵग.फ़घझओ(i, "Index ", " should be between 0 and ");
        sb.append(i2 - 3);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public final long m١٨٦٥() throws IllegalArgumentException {
        if (!this.f١٥٠٩) {
            return m١٨٦٤();
        }
        int i = this.f١٥٠٧;
        this.f١٥٠٧ = i + 8;
        int i2 = this.f١٥١١;
        if (i >= 0 && i <= i2 - 7) {
            return com.bumptech.glide.ॺलऎऑ.दॾउऑ(this.f١٥١٠ + i, this.f١٥٠٨);
        }
        StringBuilder sb = android.support.v4.media.session.इॡॵग.फ़घझओ(i, "Index ", " should be between 0 and ");
        sb.append(i2 - 7);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public final long m١٨٦٦(int i) throws IllegalArgumentException {
        int i2 = this.f١٥٠٧;
        this.f١٥٠٧ = i2 + i;
        int i3 = this.f١٥١١;
        if (i2 < 0 || i2 > i3 - (i - 1)) {
            StringBuilder sb = android.support.v4.media.session.इॡॵग.फ़घझओ(i2, "Index ", " should be between 0 and ");
            sb.append(i3 - (i - 1));
            throw new IllegalArgumentException(sb.toString().toString());
        }
        int i4 = this.f١٥١٠ + i2;
        int i5 = (i - 1) * 8;
        long j = 0;
        while (true) {
            byte[] bArr = this.f١٥٠٨;
            if (i5 < 8) {
                return (((long) bArr[i4]) & 255) | j;
            }
            j |= (255 & ((long) bArr[i4])) << i5;
            i5 -= 8;
            i4++;
        }
    }
}