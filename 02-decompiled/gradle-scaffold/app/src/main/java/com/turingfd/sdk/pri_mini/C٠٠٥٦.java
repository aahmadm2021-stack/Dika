package com.turingfd.sdk.pri_mini;

import android.os.IBinder;
import android.os.Parcel;
import com.tongdaxing.xchat_framework.coremanager.CoreError;

public final class C٠٠٥٦ implements InterfaceC٠٠٥٠ {

    public IBinder f١٤٤;

    public final IBinder asBinder() {
        return this.f١٤٤;
    }

    public final int m٢٢٤() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(AbstractBinderC٠٠٣٠.f٧٤);
            parcelObtain.writeInt(CoreError.AUTH_USER_NOT_EXIST);
            this.f١٤٤.transact(7, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public final C٠١٠٤ m٢٢٥() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(AbstractBinderC٠٠٣٠.f٧٤);
            parcelObtain.writeInt(CoreError.AUTH_USER_NOT_EXIST);
            this.f١٤٤.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0 ? new C٠١٠٤(parcelObtain2) : null;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public final boolean m٢٢٦() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(AbstractBinderC٠٠٣٠.f٧٤);
            parcelObtain.writeInt(CoreError.AUTH_USER_NOT_EXIST);
            this.f١٤٤.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}