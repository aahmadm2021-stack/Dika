package com.turingfd.sdk.pri_mini;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

public final class BinderC٠٠٣٣ extends Binder implements IInterface {

    public final AtomicReference f٧٦;

    public final boolean f٧٧;

    public BinderC٠٠٣٣(boolean z) {
        attachInterface(this, "com.hihonor.cloudservice.oaid.IOAIDCallBack");
        this.f٧٦ = new AtomicReference((Object) null);
        this.f٧٧ = z;
    }

    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        try {
            if (i == 1) {
                parcel.enforceInterface("com.hihonor.cloudservice.oaid.IOAIDCallBack");
                parcel2.writeNoException();
                return true;
            }
            if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.hihonor.cloudservice.oaid.IOAIDCallBack");
                return true;
            }
            parcel.enforceInterface("com.hihonor.cloudservice.oaid.IOAIDCallBack");
            int i3 = parcel.readInt();
            Bundle bundle = parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null;
            if (!this.f٧٧) {
                String string = "";
                if (i3 == 0 && bundle != null) {
                    string = bundle.getString("oa_id_flag");
                }
                synchronized (this.f٧٦) {
                    this.f٧٦.set(string);
                    this.f٧٦.notifyAll();
                }
            }
            parcel2.writeNoException();
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    public final String toString() {
        synchronized (this.f٧٦) {
            String str = (String) this.f٧٦.get();
            if (str != null) {
                return str;
            }
            try {
                this.f٧٦.wait(2000L);
            } catch (InterruptedException unused) {
            }
            return (String) this.f٧٦.get();
        }
    }

    public final IBinder asBinder() {
        return this;
    }
}