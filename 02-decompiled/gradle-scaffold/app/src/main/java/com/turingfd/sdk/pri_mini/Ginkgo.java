package com.turingfd.sdk.pri_mini;

import java.util.ArrayList;

public final class Ginkgo extends Norma {
    public static ArrayList<Flat> d;
    public int a = 0;
    public int b = 0;
    public ArrayList<Flat> c = null;

    static {
        ArrayList<Flat> arrayList = new ArrayList<>();
        d = arrayList;
        arrayList.add(new Flat());
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public Norma a() {
        return new Ginkgo();
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٣٩ r3) {
        int i = this.a;
        if (i != 0) {
            r3.m١٦٤(i, 0);
        }
        int i2 = this.b;
        if (i2 != 0) {
            r3.m١٦٤(i2, 1);
        }
        ArrayList<Flat> arrayList = this.c;
        if (arrayList != null) {
            r3.m١٦١(arrayList, 2);
        }
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٥٧ r4) {
        this.a = r4.m٢٤٣(this.a, 0, false);
        this.b = r4.m٢٤٣(this.b, 1, false);
        this.c = r4.m٢٣٩(2, d, false);
    }
}