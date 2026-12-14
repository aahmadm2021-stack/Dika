package com.turingfd.sdk.pri_mini;

public final class Durian extends Norma implements Cloneable {
    public static Csynchronized d = new Csynchronized();
    public static final /* synthetic */ boolean e = true;
    public int a = 0;
    public Csynchronized b = null;
    public long c = 0;

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٣٩ r4) {
        r4.m١٦٤(this.a, 0);
        Csynchronized csynchronized = this.b;
        if (csynchronized != null) {
            r4.m١٥٣(csynchronized, 1);
        }
        r4.m١٥٢(this.c, 2);
    }

    public Object clone() throws AssertionError {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            if (e) {
                return null;
            }
            throw new AssertionError();
        }
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            Durian durian = (Durian) obj;
            int i = this.a;
            int i2 = durian.a;
            int i3 = AbstractC٠٠٦٤.f١٦٥;
            if (i == i2 && this.b.equals(durian.b) && this.c == durian.c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        try {
            throw new Exception("");
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٥٧ r5) {
        this.a = r5.m٢٤٣(this.a, 0, true);
        this.b = (Csynchronized) r5.m٢٢٩(d, 1, false);
        this.c = r5.m٢٢٨(this.c, 2, true);
    }
}