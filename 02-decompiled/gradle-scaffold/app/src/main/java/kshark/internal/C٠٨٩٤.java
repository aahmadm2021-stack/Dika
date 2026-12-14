package kshark.internal;

import java.util.ArrayList;
import p٠٣٦.C١٣١٧;

public final class C٠٨٩٤ {

    public final int f١٥٦٥;

    public final C٠٨٨٢ f١٥٦٦;

    public final C٠٨٨٢ f١٥٦٧;

    public final boolean f١٥٦٨;

    public final int f١٥٦٩;

    public final C٠٨٩٦ f١٥٧٠;

    public final int f١٥٧١;

    public final C١٣١٧ f١٥٧٢;

    public final int f١٥٧٣;

    public final C٠٨٨٢ f١٥٧٤;

    public final int f١٥٧٥;

    public final C١٣١٧ f١٥٧٦;

    public final int f١٥٧٧;

    public final C٠٨٨٢ f١٥٧٨;

    public final ArrayList f١٥٧٩;

    public C٠٨٩٤(int i, C١٣١٧ r2, C١٣١٧ r3, C٠٨٨٢ r4, C٠٨٨٢ r5, C٠٨٨٢ r6, C٠٨٨٢ r7, ArrayList arrayList, int i2, int i3, int i4, int i5, boolean z, C٠٨٩٦ r14, int i6) {
        this.f١٥٦٩ = i;
        this.f١٥٧٦ = r2;
        this.f١٥٧٢ = r3;
        this.f١٥٧٨ = r4;
        this.f١٥٦٦ = r5;
        this.f١٥٦٧ = r6;
        this.f١٥٧٤ = r7;
        this.f١٥٧٩ = arrayList;
        this.f١٥٧٥ = i2;
        this.f١٥٧٧ = i3;
        this.f١٥٧١ = i4;
        this.f١٥٧٣ = i5;
        this.f١٥٦٨ = z;
        this.f١٥٧٠ = r14;
        this.f١٥٦٥ = i6;
    }

    public final String m١٨٨٤(long j) throws IllegalArgumentException {
        C١٣١٧ r3 = this.f١٥٧٦;
        Object obj = null;
        if (j != 0) {
            long[] jArr = r3.f٣١٦٧;
            int i = r3.f٣١٦٨;
            long j2 = (-7046029254386353131L) * j;
            int i2 = ((int) (j2 ^ (j2 >>> 32))) & i;
            long j3 = jArr[i2];
            while (j3 != 0) {
                if (j3 == j) {
                    obj = ((Object[]) r3.f٣١٦٦)[i2];
                    break;
                }
                i2 = (i2 + 1) & i;
                j3 = jArr[i2];
            }
        } else if (r3.f٣١٦٣) {
            obj = ((Object[]) r3.f٣١٦٦)[r3.f٣١٦٨ + 1];
        }
        String str = (String) obj;
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException(androidx.viewpager.widget.षग़य़ख.रझॵऋ(j, "Hprof string ", " not in cache"));
    }
}