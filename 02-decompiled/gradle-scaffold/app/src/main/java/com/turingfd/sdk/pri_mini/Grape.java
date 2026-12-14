package com.turingfd.sdk.pri_mini;

public final class Grape extends Norma {
    public static Gooseberry d = new Gooseberry();
    public Gooseberry a = null;
    public byte[] b = null;
    public byte[] c = null;

    @Override // com.turingfd.sdk.pri_mini.Norma
    public Norma a() {
        return new Grape();
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٣٩ r3) {
        Gooseberry gooseberry = this.a;
        if (gooseberry != null) {
            r3.m١٥٣(gooseberry, 0);
        }
        byte[] bArr = this.b;
        if (bArr != null) {
            r3.m١٥٩(bArr, 1);
        }
        byte[] bArr2 = this.c;
        if (bArr2 != null) {
            r3.m١٥٩(bArr2, 2);
        }
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٥٧ r3) {
        this.a = (Gooseberry) r3.m٢٢٩(d, 0, false);
        this.b = r3.m٢٣٢(1, false);
        this.c = r3.m٢٣٢(2, false);
    }
}