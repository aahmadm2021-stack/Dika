package com.turingfd.sdk.pri_mini;

import java.util.ArrayList;

public final class Papaya extends Norma {
    public static ArrayList<Peach> e;
    public long a = 0;
    public int b = 0;
    public ArrayList<Peach> c = null;
    public int d = 0;

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٣٩ r4) {
        r4.m١٥٢(this.a, 0);
        r4.m١٦٤(this.b, 1);
        r4.m١٦١(this.c, 2);
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٥٧ r5) {
        this.a = r5.m٢٢٨(this.a, 0, true);
        this.b = r5.m٢٤٣(this.b, 1, true);
        if (e == null) {
            ArrayList<Peach> arrayList = new ArrayList<>();
            e = arrayList;
            arrayList.add(new Peach());
        }
        this.c = r5.m٢٣٩(2, e, true);
    }
}