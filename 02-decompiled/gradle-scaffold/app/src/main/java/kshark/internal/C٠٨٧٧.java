package kshark.internal;

import com.google.android.gms.measurement.internal.ऑओञऴ;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.collections.C٠٣٦٩;
import kotlin.jvm.internal.Intrinsics;
import kshark.C٠٩٠٨;
import kshark.C٠٩٠٩;
import kshark.C٠٩٢٧;
import kshark.C٠٩٣١;
import kshark.C٠٩٣٨;
import kshark.C٠٩٥٤;
import kshark.C٠٩٦٠;
import kshark.C٠٩٧٧;
import kshark.C٠٩٨٤;
import kshark.C٠٩٩٢;
import kshark.C١٠٠٨;
import kshark.HprofRecordTag;
import kshark.InterfaceC٠٩٨٠;
import kshark.PrimitiveType;
import p٠٣٦.C١٣١٧;

public final class C٠٨٧٧ implements InterfaceC٠٩٨٠ {

    public final C٠٨٩١ f١٤٨٢;

    public final int f١٤٨٣;

    public final int f١٤٨٤;

    public final C٠٨٩١ f١٤٨٥;

    public final int f١٤٨٦;

    public final C٠٨٩١ f١٤٨٧;

    public final ArrayList f١٤٨٨;

    public int f١٤٨٩;

    public final int f١٤٩٠;

    public final C٠٨٩١ f١٤٩١;

    public final int f١٤٩٢;

    public final C١٣١٧ f١٤٩٣;

    public final int f١٤٩٤;

    public final byte[] f١٤٩٥;

    public final int f١٤٩٦;

    public final C١٣١٧ f١٤٩٧;

    public C٠٨٧٧(boolean z, long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) throws RuntimeException {
        this.f١٤٨٦ = i5;
        this.f١٤٩٤ = i6;
        this.f١٤٩٠ = i7;
        this.f١٤٩٦ = i8;
        int i10 = z ? 8 : 4;
        this.f١٤٨٣ = i10;
        long j2 = j;
        int i11 = 0;
        while (j2 != 0) {
            j2 >>= 8;
            i11++;
        }
        this.f١٤٨٤ = i11;
        long j3 = i9;
        int i12 = 0;
        while (j3 != 0) {
            j3 >>= 8;
            i12++;
        }
        this.f١٤٩٢ = i12;
        C١٣١٧ r12 = new C١٣١٧();
        long[] jArr = new long[0];
        r12.f٣١٦٧ = jArr;
        Object[] objArr = new Object[0];
        r12.f٣١٦٦ = objArr;
        if (4 > r12.f٣١٦٢) {
            r12.m٣٤٣٧(androidx.credentials.ईॽॺड.घसथॼ(4, 0.75d));
            if (r12.f٣١٦٥ + (r12.f٣١٦٣ ? 1 : 0) != 0) {
                r12.m٣٤٣٨(jArr, objArr);
            }
        }
        this.f١٤٩٧ = r12;
        this.f١٤٩٣ = new C١٣١٧(i);
        this.f١٤٩٥ = new byte[i9];
        int i13 = i10 + i11;
        this.f١٤٩١ = new C٠٨٩١(i13 + 4 + i5 + i12, i, z);
        this.f١٤٨٥ = new C٠٨٩١(i13 + i6, i2, z);
        this.f١٤٨٧ = new C٠٨٩١(i13 + i7, i3, z);
        this.f١٤٨٢ = new C٠٨٩١(i11 + 1 + i8, i4, z);
        this.f١٤٨٨ = new ArrayList();
    }

    @Override // kshark.InterfaceC٠٩٨٠
    public final void mo١٩٧٣(HprofRecordTag tag, long j, C٠٩٨٤ reader) throws RuntimeException, IllegalArgumentException, NullPointerException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(reader, "reader");
        int i = AbstractC٠٨٧٦.f١٤٨١[tag.ordinal()];
        ArrayList arrayList = this.f١٤٨٨;
        int i2 = this.f١٤٨٤;
        int i3 = this.f١٤٨٣;
        switch (i) {
            case 1:
                long j2 = reader.m١٩٨٢();
                long j3 = j - ((long) i3);
                reader.f١٧٣٩ += j3;
                String str = reader.f١٧٣٧.mo٢٦٧٩(j3);
                Intrinsics.checkNotNullExpressionValue(str, "readUtf8(...)");
                C١٣١٧ r4 = this.f١٤٩٧;
                int i4 = r4.f٣١٦٨;
                if (j2 == 0) {
                    r4.f٣١٦٣ = true;
                    Object[] objArr = (Object[]) r4.f٣١٦٦;
                    int i5 = i4 + 1;
                    Object obj = objArr[i5];
                    objArr[i5] = str;
                    return;
                }
                long[] jArr = r4.f٣١٦٧;
                long j4 = (-7046029254386353131L) * j2;
                int i6 = ((int) (j4 ^ (j4 >>> 32))) & i4;
                long j5 = jArr[i6];
                while (j5 != 0) {
                    if (j5 == j2) {
                        Object[] objArr2 = (Object[]) r4.f٣١٦٦;
                        Object obj2 = objArr2[i6];
                        objArr2[i6] = str;
                        return;
                    }
                    i6 = (i6 + 1) & i4;
                    j5 = jArr[i6];
                }
                int i7 = r4.f٣١٦٥;
                if (i7 == r4.f٣١٦٢) {
                    long[] jArr2 = r4.f٣١٦٧;
                    Object[] objArr3 = (Object[]) r4.f٣١٦٦;
                    int i8 = r4.f٣١٦٨ + 1;
                    int i9 = i7 + (r4.f٣١٦٣ ? 1 : 0);
                    if (i8 == 1073741824) {
                        throw new RuntimeException(तचएग.षग़य़ख.ळउॷठ(new Object[]{Integer.valueOf(i9), Double.valueOf(0.75d)}, 2, Locale.ROOT, "Maximum array size exceeded for this load factor (elements: %d, load factor: %f)", "format(...)"));
                    }
                    r4.m٣٤٣٧(i8 << 1);
                    jArr2[i6] = j2;
                    objArr3[i6] = str;
                    r4.m٣٤٣٨(jArr2, objArr3);
                } else {
                    jArr[i6] = j2;
                    ((Object[]) r4.f٣١٦٦)[i6] = str;
                }
                r4.f٣١٦٥++;
                return;
            case 2:
                PrimitiveType primitiveType = PrimitiveType.INT;
                reader.m١٩٨٥(primitiveType.getByteSize());
                long j6 = reader.m١٩٨٢();
                reader.m١٩٨٥(primitiveType.getByteSize());
                long j7 = reader.m١٩٨٢();
                C١٣١٧ r5 = this.f١٤٩٣;
                int i10 = r5.f٣١٦٨;
                if (j6 == 0) {
                    r5.f٣١٦٣ = true;
                    long[] jArr3 = (long[]) r5.f٣١٦٦;
                    int i11 = i10 + 1;
                    long j8 = jArr3[i11];
                    jArr3[i11] = j7;
                    return;
                }
                long[] jArr4 = r5.f٣١٦٧;
                long j9 = (-7046029254386353131L) * j6;
                int i12 = ((int) (j9 ^ (j9 >>> 32))) & i10;
                long j10 = jArr4[i12];
                while (j10 != 0) {
                    if (j10 == j6) {
                        long[] jArr5 = (long[]) r5.f٣١٦٦;
                        long j11 = jArr5[i12];
                        jArr5[i12] = j7;
                        return;
                    }
                    i12 = (i12 + 1) & i10;
                    j10 = jArr4[i12];
                }
                int i13 = r5.f٣١٦٥;
                if (i13 == r5.f٣١٦٢) {
                    long[] jArr6 = r5.f٣١٦٧;
                    long[] jArr7 = (long[]) r5.f٣١٦٦;
                    int i14 = r5.f٣١٦٨ + 1;
                    int i15 = i13 + (r5.f٣١٦٣ ? 1 : 0);
                    if (i14 == 1073741824) {
                        throw new RuntimeException(तचएग.षग़य़ख.ळउॷठ(new Object[]{Integer.valueOf(i15), Double.valueOf(0.75d)}, 2, Locale.ROOT, "Maximum array size exceeded for this load factor (elements: %d, load factor: %f)", "format(...)"));
                    }
                    r5.m٣٤٣٧(i14 << 1);
                    jArr6[i12] = j6;
                    jArr7[i12] = j7;
                    r5.m٣٤٣٩(jArr6, jArr7);
                } else {
                    jArr4[i12] = j6;
                    ((long[]) r5.f٣١٦٦)[i12] = j7;
                }
                r5.f٣١٦٥++;
                return;
            case 3:
                long j12 = reader.m١٩٨٢();
                C٠٩٠٨ r2 = new C٠٩٠٨(j12, 4);
                if (j12 != 0) {
                    arrayList.add(r2);
                    return;
                }
                return;
            case 4:
                long j13 = reader.m١٩٨٢();
                reader.m١٩٨٢();
                C٠٩٦٠ r3 = new C٠٩٦٠(j13);
                if (j13 != 0) {
                    arrayList.add(r3);
                    return;
                }
                return;
            case 5:
                long j14 = reader.m١٩٨٢();
                reader.m١٩٨٨();
                reader.m١٩٨٨();
                C٠٩٥٤ r6 = new C٠٩٥٤(j14);
                if (j14 != 0) {
                    arrayList.add(r6);
                    return;
                }
                return;
            case 6:
                long j15 = reader.m١٩٨٢();
                int i16 = reader.m١٩٨٨();
                reader.m١٩٨٨();
                C٠٩٣٨ r7 = new C٠٩٣٨(j15, i16);
                if (j15 != 0) {
                    arrayList.add(r7);
                    return;
                }
                return;
            case 7:
                long j16 = reader.m١٩٨٢();
                reader.m١٩٨٨();
                C٠٩٠٩ r8 = new C٠٩٠٩(j16);
                if (j16 != 0) {
                    arrayList.add(r8);
                    return;
                }
                return;
            case 8:
                long j17 = reader.m١٩٨٢();
                C٠٩٢٧ r9 = new C٠٩٢٧(j17);
                if (j17 != 0) {
                    arrayList.add(r9);
                    return;
                }
                return;
            case 9:
                long j18 = reader.m١٩٨٢();
                reader.m١٩٨٨();
                C٠٩٩٢ r10 = new C٠٩٩٢(j18);
                if (j18 != 0) {
                    arrayList.add(r10);
                    return;
                }
                return;
            case 10:
                long j19 = reader.m١٩٨٢();
                C٠٩٧٧ r11 = new C٠٩٧٧(j19);
                if (j19 != 0) {
                    arrayList.add(r11);
                    return;
                }
                return;
            case 11:
                long j20 = reader.m١٩٨٢();
                int i17 = reader.m١٩٨٨();
                reader.m١٩٨٨();
                C١٠٠٨ r12 = new C١٠٠٨(j20, i17);
                if (j20 != 0) {
                    arrayList.add(r12);
                    return;
                }
                return;
            case 12:
                long j21 = reader.m١٩٨٢();
                C٠٩٠٨ r13 = new C٠٩٠٨(j21, 2);
                if (j21 != 0) {
                    arrayList.add(r13);
                    return;
                }
                return;
            case 13:
                long j22 = reader.m١٩٨٢();
                C٠٩٠٨ r14 = new C٠٩٠٨(j22, 1);
                if (j22 != 0) {
                    arrayList.add(r14);
                    return;
                }
                return;
            case 14:
                long j23 = reader.m١٩٨٢();
                C٠٩٠٨ r15 = new C٠٩٠٨(j23, 0);
                if (j23 != 0) {
                    arrayList.add(r15);
                    return;
                }
                return;
            case 15:
                long j24 = reader.m١٩٨٢();
                C٠٩٠٨ r16 = new C٠٩٠٨(j24, 3);
                if (j24 != 0) {
                    arrayList.add(r16);
                    return;
                }
                return;
            case 16:
                long j25 = reader.m١٩٨٢();
                C٠٩٠٨ r17 = new C٠٩٠٨(j25, 6);
                if (j25 != 0) {
                    arrayList.add(r17);
                    return;
                }
                return;
            case 17:
                long j26 = reader.m١٩٨٢();
                reader.m١٩٨٨();
                reader.m١٩٨٨();
                C٠٩٣١ r18 = new C٠٩٣١(j26);
                if (j26 != 0) {
                    arrayList.add(r18);
                    return;
                }
                return;
            case 18:
                long j27 = reader.m١٩٨٢();
                C٠٩٠٨ r19 = new C٠٩٠٨(j27, 5);
                if (j27 != 0) {
                    arrayList.add(r19);
                    return;
                }
                return;
            case 19:
                long j28 = reader.f١٧٣٩;
                long j29 = reader.m١٩٨٢();
                reader.m١٩٨٥(PrimitiveType.INT.getByteSize());
                long j30 = reader.m١٩٨٢();
                reader.m١٩٨٥(i3 * 5);
                int i18 = reader.m١٩٨٨();
                reader.m١٩٨١();
                int i19 = this.f١٤٨٩;
                long j31 = reader.f١٧٣٩;
                m١٨٥٤(reader, 2);
                int i20 = this.f١٤٨٩;
                int i21 = 1;
                byte[] bArr = this.f١٤٩٥;
                int i22 = ((short) (((bArr[i20 - 2] & 255) << 8) | (bArr[i20 - 1] & 255))) & 65535;
                int i23 = 0;
                while (i23 < i22) {
                    m١٨٥٤(reader, i3);
                    int i24 = i22;
                    m١٨٥٤(reader, i21);
                    int i25 = bArr[this.f١٤٨٩ - 1] & 255;
                    int i26 = i23;
                    if (i25 == 2) {
                        m١٨٥٤(reader, i3);
                    } else {
                        PrimitiveType.Companion.getClass();
                        m١٨٥٤(reader, ((Number) C٠٣٦٩.m٨٧١(PrimitiveType.byteSizeByHprofType, Integer.valueOf(i25))).intValue());
                    }
                    i23 = i26 + 1;
                    i22 = i24;
                    i21 = 1;
                }
                m١٨٥٤(reader, 2);
                int i27 = this.f١٤٨٩;
                int i28 = 0;
                for (int i29 = ((short) ((bArr[i27 - 1] & 255) | ((bArr[i27 - 2] & 255) << 8))) & 65535; i28 < i29; i29 = i29) {
                    m١٨٥٤(reader, i3);
                    m١٨٥٤(reader, 1);
                    i28++;
                }
                long j32 = reader.f١٧٣٩;
                int i30 = (int) (j32 - j31);
                ऑओञऴ r20 = this.f١٤٩١.m١٨٨١(j29);
                r20.थछबॼ(i2, j28);
                r20.ॿशऔठ(j30);
                r20.छकवध(i18);
                r20.थछबॼ(this.f١٤٨٦, j32 - j28);
                r20.थछबॼ(this.f١٤٩٢, i19);
                int i31 = i19 + i30;
                if (i31 == this.f١٤٨٩) {
                    return;
                }
                StringBuilder sb = new StringBuilder("Expected ");
                androidx.viewpager.widget.षग़य़ख.ओठउख(sb, this.f١٤٨٩, " to have moved by ", i30, " and be equal to ");
                sb.append(i31);
                throw new IllegalArgumentException(sb.toString().toString());
            case 20:
                long j33 = reader.f١٧٣٩;
                long j34 = reader.m١٩٨٢();
                reader.m١٩٨٥(PrimitiveType.INT.getByteSize());
                long j35 = reader.m١٩٨٢();
                reader.m١٩٨٥(reader.m١٩٨٨());
                long j36 = reader.f١٧٣٩ - j33;
                ऑओञऴ r1 = this.f١٤٨٥.m١٨٨١(j34);
                r1.थछबॼ(i2, j33);
                r1.ॿशऔठ(j35);
                r1.थछबॼ(this.f١٤٩٤, j36);
                return;
            case 21:
                long j37 = reader.f١٧٣٩;
                long j38 = reader.m١٩٨٢();
                reader.m١٩٨٥(PrimitiveType.INT.getByteSize());
                int i32 = reader.m١٩٨٨();
                long j39 = reader.m١٩٨٢();
                reader.m١٩٨٥(i3 * i32);
                long j40 = reader.f١٧٣٩ - j37;
                ऑओञऴ r21 = this.f١٤٨٧.m١٨٨١(j38);
                r21.थछबॼ(i2, j37);
                r21.ॿशऔठ(j39);
                r21.थछबॼ(this.f١٤٩٠, j40);
                return;
            case 22:
                long j41 = reader.f١٧٣٩;
                long j42 = reader.m١٩٨٢();
                reader.m١٩٨٥(PrimitiveType.INT.getByteSize());
                int i33 = reader.m١٩٨٨();
                PrimitiveType.Companion.getClass();
                PrimitiveType primitiveType2 = (PrimitiveType) C٠٣٦٩.m٨٧١(PrimitiveType.primitiveTypeByHprofType, Integer.valueOf(reader.m١٩٨٤()));
                reader.m١٩٨٥(primitiveType2.getByteSize() * i33);
                long j43 = reader.f١٧٣٩ - j41;
                ऑओञऴ r22 = this.f١٤٨٢.m١٨٨١(j42);
                r22.थछबॼ(i2, j41);
                byte bOrdinal = (byte) primitiveType2.ordinal();
                C٠٨٩١ r23 = (C٠٨٩١) r22.ॿशऔठ;
                int i34 = r23.f١٥٥٩;
                r23.f١٥٥٩ = i34 + 1;
                int i35 = r23.f١٥٦٢;
                if (i34 < 0 || i34 > i35) {
                    throw new IllegalArgumentException(android.support.v4.media.session.इॡॵग.छकवध("Index ", i34, i35, " should be between 0 and ").toString());
                }
                int i36 = ((r23.f١٥٦٣ - 1) * i35) + i34;
                byte[] bArr2 = r23.f١٥٥٥;
                Intrinsics.m٩٤٨(bArr2);
                bArr2[i36] = bOrdinal;
                r22.थछबॼ(this.f١٤٩٦, j43);
                return;
            default:
                return;
        }
    }

    public final void m١٨٥٤(C٠٩٨٤ r5, int i) {
        int i2 = 1;
        if (1 > i) {
            return;
        }
        while (true) {
            int i3 = this.f١٤٨٩;
            this.f١٤٨٩ = i3 + 1;
            this.f١٤٩٥[i3] = r5.m١٩٨٠();
            if (i2 == i) {
                return;
            } else {
                i2++;
            }
        }
    }
}