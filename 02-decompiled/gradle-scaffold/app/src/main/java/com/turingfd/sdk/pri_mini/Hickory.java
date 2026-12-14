package com.turingfd.sdk.pri_mini;

public final class Hickory extends Norma {
    public int a = 2;
    public int b = 0;
    public String c = "";
    public String d = "";
    public String e = "";
    public int f = 0;
    public int g = 0;
    public long h = 0;
    public int i = 0;
    public String j = "";

    @Override // com.turingfd.sdk.pri_mini.Norma
    public Norma a() {
        return new Hickory();
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٣٩ r5) {
        r5.m١٦٤(this.a, 0);
        r5.m١٦٤(this.b, 1);
        String str = this.c;
        if (str != null) {
            r5.m١٦٥(str, 2);
        }
        String str2 = this.d;
        if (str2 != null) {
            r5.m١٦٥(str2, 3);
        }
        String str3 = this.e;
        if (str3 != null) {
            r5.m١٦٥(str3, 4);
        }
        int i = this.f;
        if (i != 0) {
            r5.m١٦٤(i, 5);
        }
        int i2 = this.g;
        if (i2 != 0) {
            r5.m١٦٤(i2, 6);
        }
        long j = this.h;
        if (j != 0) {
            r5.m١٥٢(j, 7);
        }
        int i3 = this.i;
        if (i3 != 0) {
            r5.m١٦٤(i3, 8);
        }
        String str4 = this.j;
        if (str4 != null) {
            r5.m١٦٥(str4, 9);
        }
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٥٧ r5) {
        this.a = r5.m٢٤٣(this.a, 0, true);
        this.b = r5.m٢٤٣(this.b, 1, true);
        this.c = r5.m٢٢٧(2, false);
        this.d = r5.m٢٢٧(3, false);
        this.e = r5.m٢٢٧(4, false);
        this.f = r5.m٢٤٣(this.f, 5, false);
        this.g = r5.m٢٤٣(this.g, 6, false);
        this.h = r5.m٢٢٨(this.h, 7, false);
        this.i = r5.m٢٤٣(this.i, 8, false);
        this.j = r5.m٢٢٧(9, false);
    }
}