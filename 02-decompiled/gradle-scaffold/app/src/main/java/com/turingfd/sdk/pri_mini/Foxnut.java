package com.turingfd.sdk.pri_mini;

public final class Foxnut extends Norma {
    public String a = "";
    public int b = 0;

    @Override // com.turingfd.sdk.pri_mini.Norma
    public Norma a() {
        return new Foxnut();
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٣٩ r3) {
        String str = this.a;
        if (str != null) {
            r3.m١٦٥(str, 0);
        }
        int i = this.b;
        if (i != 0) {
            r3.m١٦٤(i, 1);
        }
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٥٧ r4) {
        this.a = r4.m٢٢٧(0, false);
        this.b = r4.m٢٤٣(this.b, 1, false);
    }
}