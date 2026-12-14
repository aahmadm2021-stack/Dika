package com.turingfd.sdk.pri_mini;

import java.util.ArrayList;

public final class Cwhile extends Norma {
    public static Hickory e = new Hickory();
    public static ArrayList<Cthrow> f;
    public int a = 0;
    public int b = 0;
    public Hickory c = null;
    public ArrayList<Cthrow> d = null;

    static {
        ArrayList<Cthrow> arrayList = new ArrayList<>();
        f = arrayList;
        arrayList.add(new Cthrow());
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public Norma a() {
        return new Cwhile();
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
        Hickory hickory = this.c;
        if (hickory != null) {
            r3.m١٥٣(hickory, 2);
        }
        ArrayList<Cthrow> arrayList = this.d;
        if (arrayList != null) {
            r3.m١٦١(arrayList, 3);
        }
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٥٧ r4) {
        this.a = r4.m٢٤٣(this.a, 0, false);
        this.b = r4.m٢٤٣(this.b, 1, false);
        this.c = (Hickory) r4.m٢٢٩(e, 2, false);
        this.d = r4.m٢٣٩(3, f, false);
    }
}