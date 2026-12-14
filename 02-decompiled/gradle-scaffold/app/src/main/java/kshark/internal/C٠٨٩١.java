package kshark.internal;

import com.google.android.gms.measurement.internal.ऑओञऴ;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import p٠١٧.C١٢٥٤;
import p٠٤٧.C١٣٥٨;

public final class C٠٨٩١ {

    public byte[] f١٥٥٥;

    public final ऑओञऴ f١٥٥٦;

    public final int f١٥٥٧;

    public final int f١٥٥٨;

    public int f١٥٥٩;

    public int f١٥٦٠;

    public final boolean f١٥٦١;

    public final int f١٥٦٢;

    public int f١٥٦٣;

    public C٠٨٩١(int i, int i2, boolean z) {
        this.f١٥٥٧ = i;
        this.f١٥٦١ = z;
        this.f١٥٥٨ = i2;
        this.f١٥٦٢ = i + (z ? 8 : 4);
        this.f١٥٥٦ = new ऑओञऴ(this, 19);
    }

    public static final int m١٨٧٩(C٠٨٩١ r2, byte[] bArr, int i) {
        r2.getClass();
        int i2 = i + 2;
        return ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static final long m١٨٨٠(C٠٨٩١ r7, byte[] bArr, int i) {
        r7.getClass();
        long j = ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16);
        return (((long) bArr[i + 7]) & 255) | j | ((((long) bArr[i + 6]) & 255) << 8);
    }

    public final ऑओञऴ m١٨٨١(long j) {
        byte[] bArr = this.f١٥٥٥;
        int i = this.f١٥٦٢;
        if (bArr == null) {
            int i2 = this.f١٥٥٨;
            this.f١٥٦٠ = i2;
            this.f١٥٥٥ = new byte[i2 * i];
        } else {
            int i3 = this.f١٥٦٠;
            int i4 = this.f١٥٦٣;
            if (i3 == i4) {
                int i5 = (int) (((double) i3) * 2.0d);
                byte[] bArr2 = new byte[i5 * i];
                System.arraycopy(bArr, 0, bArr2, 0, i4 * i);
                this.f١٥٥٥ = bArr2;
                this.f١٥٦٠ = i5;
            }
        }
        this.f١٥٦٣++;
        this.f١٥٥٩ = 0;
        ऑओञऴ r0 = this.f١٥٥٦;
        r0.ॿशऔठ(j);
        return r0;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a9 A[PHI: r19
      0x00a9: PHI (r19v3 int) = (r19v5 int), (r19v6 int) binds: [B:38:0x00a7, B:33:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be A[SYNTHETIC] */
    public final C٠٨٨٢ m١٨٨٢() throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NullPointerException {
        int i;
        int[] iArr;
        int i2;
        int i3;
        int i4 = this.f١٥٦٣;
        int i5 = this.f١٥٥٧;
        boolean z = this.f١٥٦١;
        if (i4 == 0) {
            return new C٠٨٨٢(z, i5, new byte[0]);
        }
        byte[] a = this.f١٥٥٥;
        Intrinsics.m٩٤٨(a);
        int i6 = this.f١٥٦٣;
        com.google.android.material.internal.ओथऱछ c = new com.google.android.material.internal.ओथऱछ(this, 15);
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(c, "c");
        int length = a.length;
        int i7 = this.f١٥٦٢;
        int i8 = length / i7;
        if (i6 > i8) {
            throw new ArrayIndexOutOfBoundsException(android.support.v4.media.session.इॡॵग.छकवध("start < 0 || end > len. start=0, end=", i6, i8, ", len="));
        }
        if (i6 < 0) {
            throw new IllegalArgumentException(तचएग.षग़य़ख.इॡॵग("start > end: 0 > ", i6));
        }
        if (i6 >= 2) {
            int i9 = 0;
            if (i6 >= 32) {
                C١٢٥٤ r12 = new C١٢٥٤(a, c, i7);
                int i10 = 0;
                while (i >= 32) {
                    i = i6;
                    i10 |= i & 1;
                    i >>= 1;
                }
                i = i6;
                int i11 = i10 + i;
                int i12 = i6;
                do {
                    int i13 = C١٣٥٨.m٣٤٩١(a, i9, i6, i7, c);
                    if (i13 < i11) {
                        int i14 = i12 <= i11 ? i12 : i11;
                        C١٣٥٨.m٣٤٩٢(a, i9, i9 + i14, i13 + i9, i7, c);
                        i13 = i14;
                    }
                    int i15 = r12.f٣٠٦١;
                    r12.f٣٠٦٤[i15] = i9;
                    iArr = r12.f٣٠٦٧;
                    iArr[i15] = i13;
                    int i16 = 1;
                    r12.f٣٠٦١ = i15 + 1;
                    while (true) {
                        int i17 = r12.f٣٠٦١;
                        if (i17 <= i16) {
                            i2 = i9;
                            break;
                        }
                        int i18 = i17 - 2;
                        if (i18 >= i16) {
                            i2 = i9;
                            if (iArr[i17 - 3] <= iArr[i18] + iArr[i17 - 1]) {
                                i3 = i17 - 3;
                                if (iArr[i3] < iArr[i17 - 1]) {
                                    i18 = i3;
                                }
                            }
                            r12.m٣٣٢٤(i18);
                            i9 = i2;
                            i16 = 1;
                        } else {
                            i2 = i9;
                        }
                        if (i18 >= 2 && iArr[i17 - 4] <= iArr[i18] + iArr[i17 - 3]) {
                            i3 = i17 - 3;
                            if (iArr[i3] < iArr[i17 - 1]) {
                                i18 = i3;
                            }
                        } else if (iArr[i18] > iArr[i17 - 1]) {
                            break;
                        }
                        r12.m٣٣٢٤(i18);
                        i9 = i2;
                        i16 = 1;
                    }
                    i9 = i2 + i13;
                    i12 -= i13;
                } while (i12 != 0);
                while (true) {
                    int i19 = r12.f٣٠٦١;
                    if (i19 <= 1) {
                        break;
                    }
                    int i20 = i19 - 2;
                    if (i20 > 0) {
                        int i21 = i19 - 3;
                        if (iArr[i21] < iArr[i19 - 1]) {
                            i20 = i21;
                        }
                    }
                    r12.m٣٣٢٤(i20);
                }
            } else {
                C١٣٥٨.m٣٤٩٢(a, 0, i6, C١٣٥٨.m٣٤٩١(a, 0, i6, i7, c), i7, c);
            }
        }
        int length2 = a.length;
        int i22 = this.f١٥٦٣ * this.f١٥٦٢;
        if (length2 > i22) {
            a = Arrays.copyOf(a, i22);
            Intrinsics.checkNotNullExpressionValue(a, "copyOf(...)");
        }
        this.f١٥٥٥ = null;
        this.f١٥٦٣ = 0;
        return new C٠٨٨٢(z, i5, a);
    }
}