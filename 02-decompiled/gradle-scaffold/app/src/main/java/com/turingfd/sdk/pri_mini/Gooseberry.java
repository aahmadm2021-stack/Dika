package com.turingfd.sdk.pri_mini;

public final class Gooseberry extends Norma {
    public int a = 0;
    public int b = 0;
    public int c = 0;
    public int d = 0;

    @Override // com.turingfd.sdk.pri_mini.Norma
    public Norma a() {
        return new Gooseberry();
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٣٩ r3) {
        int i = this.a;
        if (i != 0) {
            r3.m١٦٤(i, 0);
        }
        r3.m١٦٤(this.b, 1);
        int i2 = this.c;
        if (i2 != 0) {
            r3.m١٦٤(i2, 2);
        }
        int i3 = this.d;
        if (i3 != 0) {
            r3.m١٦٤(i3, 3);
        }
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٥٧ r4) {
        this.a = r4.m٢٤٣(this.a, 0, false);
        this.b = r4.m٢٤٣(this.b, 1, false);
        this.c = r4.m٢٤٣(this.c, 2, false);
        this.d = r4.m٢٤٣(this.d, 3, false);
    }
}