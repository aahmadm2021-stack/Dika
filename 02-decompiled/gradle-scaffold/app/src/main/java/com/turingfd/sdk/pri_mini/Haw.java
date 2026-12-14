package com.turingfd.sdk.pri_mini;

public final class Haw extends Norma {
    public long a = 0;
    public String b = "";

    @Override // com.turingfd.sdk.pri_mini.Norma
    public Norma a() {
        return new Haw();
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٣٩ r5) {
        long j = this.a;
        if (j != 0) {
            r5.m١٥٢(j, 0);
        }
        String str = this.b;
        if (str != null) {
            r5.m١٦٥(str, 1);
        }
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٥٧ r4) {
        this.a = r4.m٢٢٨(this.a, 0, false);
        this.b = r4.m٢٢٧(1, false);
    }
}