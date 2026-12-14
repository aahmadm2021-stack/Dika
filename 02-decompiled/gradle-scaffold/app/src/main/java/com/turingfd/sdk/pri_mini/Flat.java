package com.turingfd.sdk.pri_mini;

public final class Flat extends Norma {
    public static Haw k = new Haw();
    public int a = 0;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public byte[] f = null;
    public Haw g = null;
    public byte[] h = null;
    public int i = 0;
    public String j = "";

    @Override // com.turingfd.sdk.pri_mini.Norma
    public Norma a() {
        return new Flat();
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٣٩ r3) {
        r3.m١٦٤(this.a, 0);
        int i = this.b;
        if (i != 0) {
            r3.m١٦٤(i, 1);
        }
        int i2 = this.c;
        if (i2 != 0) {
            r3.m١٦٤(i2, 2);
        }
        r3.m١٦٤(this.d, 3);
        int i3 = this.e;
        if (i3 != 0) {
            r3.m١٦٤(i3, 4);
        }
        byte[] bArr = this.f;
        if (bArr != null) {
            r3.m١٥٩(bArr, 5);
        }
        Haw haw = this.g;
        if (haw != null) {
            r3.m١٥٣(haw, 6);
        }
        byte[] bArr2 = this.h;
        if (bArr2 != null) {
            r3.m١٥٩(bArr2, 7);
        }
        int i4 = this.i;
        if (i4 != 0) {
            r3.m١٦٤(i4, 8);
        }
        String str = this.j;
        if (str != null) {
            r3.m١٦٥(str, 9);
        }
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٥٧ r4) {
        this.a = r4.m٢٤٣(this.a, 0, true);
        this.b = r4.m٢٤٣(this.b, 1, false);
        this.c = r4.m٢٤٣(this.c, 2, false);
        this.d = r4.m٢٤٣(this.d, 3, false);
        this.e = r4.m٢٤٣(this.e, 4, false);
        this.f = r4.m٢٣٢(5, false);
        this.g = (Haw) r4.m٢٢٩(k, 6, false);
        this.h = r4.m٢٣٢(7, false);
        this.i = r4.m٢٤٣(this.i, 8, false);
        this.j = r4.m٢٢٧(9, false);
    }
}