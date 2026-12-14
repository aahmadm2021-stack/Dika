package com.turingfd.sdk.pri_mini;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.tongdaxing.xchat_framework.coremanager.CoreError;

public final class C٠١٠٣ extends Thread {

    public final /* synthetic */ IBinder f٢٩٧;

    public final /* synthetic */ ServiceConnectionC٠٠٦٩ f٢٩٨;

    public C٠١٠٣(ServiceConnectionC٠٠٦٩ r1, IBinder iBinder) {
        this.f٢٩٨ = r1;
        this.f٢٩٧ = iBinder;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a A[Catch: all -> 0x00bb, TRY_LEAVE, TryCatch #3 {all -> 0x00bb, blocks: (B:13:0x0021, B:15:0x002a, B:17:0x0048, B:19:0x0051, B:20:0x0057, B:16:0x0032), top: B:54:0x0021, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x0067 A[Catch: all -> 0x00bc, TryCatch #4 {all -> 0x00bc, blocks: (B:22:0x0059, B:24:0x0067, B:25:0x0073, B:27:0x0092, B:29:0x00b4, B:30:0x00ba, B:26:0x007f), top: B:55:0x0059, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0073 A[Catch: all -> 0x00bc, TRY_LEAVE, TryCatch #4 {all -> 0x00bc, blocks: (B:22:0x0059, B:24:0x0067, B:25:0x0073, B:27:0x0092, B:29:0x00b4, B:30:0x00ba, B:26:0x007f), top: B:55:0x0059, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    public final void run() {
        InterfaceC٠٠٥٠ r0;
        InterfaceC٠٠٥٠ r1;
        int i;
        C٠٠٥٦ r2;
        androidx.room.जरॽऎ r3;
        int i2;
        Parcel parcelObtain;
        Parcel parcelObtain2;
        Parcel parcelObtain3;
        Parcel parcelObtain4;
        IBinder iBinder = this.f٢٩٧;
        String str = AbstractBinderC٠٠٣٠.f٧٤;
        try {
            try {
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(AbstractBinderC٠٠٣٠.f٧٤);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC٠٠٥٠)) {
                        C٠٠٥٦ r4 = new C٠٠٥٦();
                        r4.f١٤٤ = iBinder;
                        r1 = r4;
                    } else {
                        r0 = (InterfaceC٠٠٥٠) iInterfaceQueryLocalInterface;
                    }
                    r2 = (C٠٠٥٦) r1;
                    if (r2.m٢٢٦()) {
                        i = 0;
                    } else {
                        parcelObtain3 = Parcel.obtain();
                        parcelObtain4 = Parcel.obtain();
                        try {
                            parcelObtain3.writeInterfaceToken(AbstractBinderC٠٠٣٠.f٧٤);
                            parcelObtain3.writeInt(CoreError.AUTH_USER_NOT_EXIST);
                            r2.f١٤٤.transact(1, parcelObtain3, parcelObtain4, 0);
                            parcelObtain4.readException();
                            parcelObtain4.readInt();
                            parcelObtain4.recycle();
                            parcelObtain3.recycle();
                            i = 1;
                        } catch (Throwable th) {
                            parcelObtain4.recycle();
                            parcelObtain3.recycle();
                            throw th;
                        }
                    }
                    r3 = AbstractC٠٠٦٣.m٢٥٢(r2.m٢٢٥().b);
                    i2 = r3.ॿशऔठ;
                    if (i2 != 0) {
                        this.f٢٩٨.f١٧٥.set(C٠٠٢٩.m١٤٣(i2, i));
                    } else {
                        C٠٠٧٦ r5 = (C٠٠٧٦) r3.ळउॷठ;
                        parcelObtain = Parcel.obtain();
                        parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken(AbstractBinderC٠٠٣٠.f٧٤);
                            r2.f١٤٤.transact(12, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            int i3 = parcelObtain2.readInt();
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                            this.f٢٩٨.f١٧٥.set(new C٠٠٢٩(System.currentTimeMillis() - this.f٢٩٨.f١٧٧, 0, 200, i3, r5.f١٩٩, i));
                        } catch (Throwable th2) {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                            throw th2;
                        }
                    }
                    synchronized (this.f٢٩٨.f١٧٦) {
                        this.f٢٩٨.f١٧٦.notify();
                    }
                    if (C٠١٠١.f٢٨٩.m٣٤٦("s_t_d_ask", false)) {
                        try {
                            ((C٠٠٥٦) r1).m٢٢٤();
                        } catch (RemoteException e) {
                            e.printStackTrace();
                            return;
                        }
                    }
                }
                r0 = null;
                r3 = AbstractC٠٠٦٣.m٢٥٢(r2.m٢٢٥().b);
                i2 = r3.ॿशऔठ;
                if (i2 != 0) {
                    this.f٢٩٨.f١٧٥.set(C٠٠٢٩.m١٤٣(i2, i));
                } else {
                    C٠٠٧٦ r6 = (C٠٠٧٦) r3.ळउॷठ;
                    parcelObtain = Parcel.obtain();
                    parcelObtain2 = Parcel.obtain();
                    parcelObtain.writeInterfaceToken(AbstractBinderC٠٠٣٠.f٧٤);
                    r2.f١٤٤.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    int i4 = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    this.f٢٩٨.f١٧٥.set(new C٠٠٢٩(System.currentTimeMillis() - this.f٢٩٨.f١٧٧, 0, 200, i4, r6.f١٩٩, i));
                }
            } catch (Throwable unused) {
                this.f٢٩٨.f١٧٥.set(C٠٠٢٩.m١٤٣(-2003, i));
            }
            r2 = (C٠٠٥٦) r1;
            if (r2.m٢٢٦()) {
                parcelObtain3 = Parcel.obtain();
                parcelObtain4 = Parcel.obtain();
                parcelObtain3.writeInterfaceToken(AbstractBinderC٠٠٣٠.f٧٤);
                parcelObtain3.writeInt(CoreError.AUTH_USER_NOT_EXIST);
                r2.f١٤٤.transact(1, parcelObtain3, parcelObtain4, 0);
                parcelObtain4.readException();
                parcelObtain4.readInt();
                parcelObtain4.recycle();
                parcelObtain3.recycle();
                i = 1;
            } else {
                i = 0;
            }
        } catch (Throwable unused2) {
            i = -1;
            this.f٢٩٨.f١٧٥.set(C٠٠٢٩.m١٤٣(-2003, i));
            synchronized (this.f٢٩٨.f١٧٦) {
                this.f٢٩٨.f١٧٦.notify();
                if (C٠١٠١.f٢٨٩.m٣٤٦("s_t_d_ask", false)) {
                    ((C٠٠٥٦) r1).m٢٢٤();
                }
            }
        }
        r1 = r0;
        synchronized (this.f٢٩٨.f١٧٦) {
            this.f٢٩٨.f١٧٦.notify();
            if (C٠١٠١.f٢٨٩.m٣٤٦("s_t_d_ask", false)) {
                ((C٠٠٥٦) r1).m٢٢٤();
            }
        }
    }
}