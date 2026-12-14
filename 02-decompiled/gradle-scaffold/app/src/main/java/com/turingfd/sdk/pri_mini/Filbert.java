package com.turingfd.sdk.pri_mini;

public final class Filbert extends Norma implements Cloneable {
    public int a = 0;
    public String b = "";
    public int c = 0;
    public int d = 0;
    public String e = "";
    public long f = 0;

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٣٩ r3) {
        r3.m١٦٤(this.a, 0);
        r3.m١٦٥(this.b, 1);
        int i = this.c;
        if (i != 0) {
            r3.m١٦٤(i, 3);
        }
        int i2 = this.d;
        if (i2 != 0) {
            r3.m١٦٤(i2, 4);
        }
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٥٧ r5) {
        this.a = r5.m٢٤٣(this.a, 0, true);
        this.b = r5.m٢٢٧(1, true);
        this.c = r5.m٢٤٣(this.c, 3, false);
        this.d = r5.m٢٤٣(this.d, 4, false);
        this.e = r5.m٢٢٧(5, false);
        this.f = r5.m٢٢٨(this.f, 6, false);
    }
}