package com.turingfd.sdk.pri_mini;

import android.os.Parcel;
import android.os.Parcelable;

public class C٠١٠٤ implements Parcelable {
    public int a;
    public byte[] b;
    public int c;

    public C٠١٠٤(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.createByteArray();
        this.c = parcel.readInt();
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeByteArray(this.b);
        parcel.writeInt(this.c);
    }
}