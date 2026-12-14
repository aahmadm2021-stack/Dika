package com.turingfd.sdk.pri_mini;

public final class Cthrow extends Norma {
    public static Cswitch h = new Cswitch();
    public int a = 0;
    public int b = 0;
    public int c = 0;
    public byte[] d = null;
    public Cswitch e = null;
    public byte[] f = null;
    public int g = 0;

    @Override // com.turingfd.sdk.pri_mini.Norma
    public Norma a() {
        return new Cthrow();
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
        byte[] bArr = this.d;
        if (bArr != null) {
            r3.m١٥٩(bArr, 3);
        }
        Cswitch cswitch = this.e;
        if (cswitch != null) {
            r3.m١٥٣(cswitch, 4);
        }
        byte[] bArr2 = this.f;
        if (bArr2 != null) {
            r3.m١٥٩(bArr2, 5);
        }
        int i3 = this.g;
        if (i3 != 0) {
            r3.m١٦٤(i3, 6);
        }
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٥٧ r4) {
        this.a = r4.m٢٤٣(this.a, 0, true);
        this.b = r4.m٢٤٣(this.b, 1, false);
        this.c = r4.m٢٤٣(this.c, 2, false);
        this.d = r4.m٢٣٢(3, false);
        this.e = (Cswitch) r4.m٢٢٩(h, 4, false);
        this.f = r4.m٢٣٢(5, false);
        this.g = r4.m٢٤٣(this.g, 6, false);
    }
}