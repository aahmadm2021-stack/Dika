package kshark.internal;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.C٠٤٨١;
import kotlin.sequences.C٠٤٨٤;
import p٠٥٣.C١٣٨٤;

public final class C٠٨٨٢ {

    public final int f١٥١٣;

    public final int f١٥١٤;

    public final boolean f١٥١٥;

    public final byte[] f١٥١٦;

    public final int f١٥١٧;

    public final int f١٥١٨;

    public C٠٨٨٢(boolean z, int i, byte[] sortedEntries) throws NullPointerException {
        Intrinsics.checkNotNullParameter(sortedEntries, "sortedEntries");
        this.f١٥١٥ = z;
        this.f١٥١٧ = i;
        this.f١٥١٦ = sortedEntries;
        int i2 = z ? 8 : 4;
        this.f١٥١٨ = i2;
        int i3 = i2 + i;
        this.f١٥١٣ = i3;
        this.f١٥١٤ = sortedEntries.length / i3;
    }

    public final int m١٨٦٨(long j) {
        int i = this.f١٥١٤ - 1;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = (i2 + i) >>> 1;
            int i4 = this.f١٥١٣ * i3;
            boolean z = this.f١٥١٥;
            byte[] bArr = this.f١٥١٦;
            long j2 = z ? com.bumptech.glide.ॺलऎऑ.दॾउऑ(i4, bArr) : com.bumptech.glide.ॺलऎऑ.छऎएध(i4, bArr);
            if (j2 < j) {
                i2 = i3 + 1;
            } else {
                if (j2 <= j) {
                    return i3;
                }
                i = i3 - 1;
            }
        }
        return ~i2;
    }

    public final C٠٨٨٠ m١٨٦٩(int i) {
        return new C٠٨٨٠(this.f١٥١٦, (i * this.f١٥١٣) + this.f١٥١٨, this.f١٥١٧, this.f١٥١٥);
    }

    public final C٠٤٨٤ m١٨٧٠() {
        return C٠٤٨١.m١٠٣٧(CollectionsKt.m٧٨٧(C١٣٨٤.m٣٥٥٤(0, this.f١٥١٤)), new androidx.room.ड़ॴतॿ(this, 19));
    }
}