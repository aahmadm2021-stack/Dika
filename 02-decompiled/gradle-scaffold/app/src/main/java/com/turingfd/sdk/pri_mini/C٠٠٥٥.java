package com.turingfd.sdk.pri_mini;

public final class C٠٠٥٥ {

    public static final byte[] f١٤١ = new byte[0];

    public final int f١٤٢;

    public final byte[] f١٤٣;

    public C٠٠٥٥(int i, int i2, byte[] bArr) {
        switch (i2) {
            case 1:
                this.f١٤٢ = i;
                this.f١٤٣ = bArr;
                break;
            default:
                if (i != 0 && (i > -1000 || i < -9999)) {
                    i = -9999;
                }
                this.f١٤٢ = i;
                this.f١٤٣ = bArr;
                break;
        }
    }

    public C٠٠٥٥(byte[] bArr, int i) {
        this.f١٤٣ = bArr;
        this.f١٤٢ = i;
    }
}