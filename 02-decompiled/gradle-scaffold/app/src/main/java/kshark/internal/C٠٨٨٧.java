package kshark.internal;

import kotlin.jvm.internal.Intrinsics;
import kshark.C٠٩٢٢;
import kshark.PrimitiveType;

public final class C٠٨٨٧ {

    public final C٠٩٢٢ f١٥٤٠;

    public int f١٥٤١;

    public final int f١٥٤٢;

    public static final int f١٥٣٨ = PrimitiveType.BOOLEAN.getHprofType();

    public static final int f١٥٣٢ = PrimitiveType.CHAR.getHprofType();

    public static final int f١٥٣٣ = PrimitiveType.FLOAT.getHprofType();

    public static final int f١٥٣٥ = PrimitiveType.DOUBLE.getHprofType();

    public static final int f١٥٣٩ = PrimitiveType.BYTE.getHprofType();

    public static final int f١٥٣٦ = PrimitiveType.SHORT.getHprofType();

    public static final int f١٥٣٧ = PrimitiveType.INT.getHprofType();

    public static final int f١٥٣٤ = PrimitiveType.LONG.getHprofType();

    public C٠٨٨٧(C٠٩٢٢ record, int i) throws NullPointerException {
        Intrinsics.checkNotNullParameter(record, "record");
        this.f١٥٤٠ = record;
        this.f١٥٤٢ = i;
    }

    public final int m١٨٧٤() {
        int i = com.bumptech.glide.ॺलऎऑ.छऎएध(this.f١٥٤١, this.f١٥٤٠.f١٦٤٣);
        this.f١٥٤١ += 4;
        return i;
    }

    public final short m١٨٧٥() throws NullPointerException {
        byte[] bArr = this.f١٥٤٠.f١٦٤٣;
        int i = this.f١٥٤١;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        short s = (short) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
        this.f١٥٤١ += 2;
        return s;
    }

    public final long m١٨٧٦() {
        long j = com.bumptech.glide.ॺलऎऑ.दॾउऑ(this.f١٥٤١, this.f١٥٤٠.f١٦٤٣);
        this.f١٥٤١ += 8;
        return j;
    }
}