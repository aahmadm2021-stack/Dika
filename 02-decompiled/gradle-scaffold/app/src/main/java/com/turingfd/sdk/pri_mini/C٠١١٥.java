package com.turingfd.sdk.pri_mini;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.atomic.AtomicReference;

public final class C٠١١٥ extends Thread {

    public final /* synthetic */ AbstractC٠٠٨٥ f٣٤٠;

    public final /* synthetic */ AtomicReference f٣٤١;

    public final /* synthetic */ Object f٣٤٢;

    public final /* synthetic */ AtomicReference f٣٤٣;

    public final /* synthetic */ AtomicReference f٣٤٤;

    public final /* synthetic */ Context f٣٤٥;

    public final /* synthetic */ AtomicReference f٣٤٦;

    public C٠١١٥(AbstractC٠٠٨٥ r1, AtomicReference atomicReference, AtomicReference atomicReference2, AtomicReference atomicReference3, Context context, AtomicReference atomicReference4, Object obj) {
        this.f٣٤٠ = r1;
        this.f٣٤٣ = atomicReference;
        this.f٣٤٦ = atomicReference2;
        this.f٣٤٤ = atomicReference3;
        this.f٣٤٥ = context;
        this.f٣٤١ = atomicReference4;
        this.f٣٤٢ = obj;
    }

    public final void run() {
        String str = "";
        try {
            str = this.f٣٤٠.mo٣٥٢((IBinder) this.f٣٤٣.get());
        } catch (Throwable unused) {
            this.f٣٤٦.set(-102);
        }
        this.f٣٤٤.set(str);
        try {
            this.f٣٤٥.unbindService((ServiceConnection) this.f٣٤١.get());
        } catch (Throwable unused2) {
            this.f٣٤٦.set(-103);
        }
        synchronized (this.f٣٤٢) {
            try {
                this.f٣٤٢.notifyAll();
            } catch (Throwable unused3) {
            }
        }
    }
}