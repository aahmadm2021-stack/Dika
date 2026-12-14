package com.turingfd.sdk.pri_mini;

import android.util.Log;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public final class C٠٠٦٠ extends Thread {

    public final /* synthetic */ AtomicBoolean f١٥٧;

    public final /* synthetic */ ऎख़ऄॸ.ओथऱछ f١٥٨;

    public final /* synthetic */ Object f١٥٩;

    public final /* synthetic */ HashMap f١٦٠;

    public C٠٠٦٠(AtomicBoolean atomicBoolean, HashMap map, ऎख़ऄॸ.ओथऱछ r3, Object obj) {
        this.f١٥٧ = atomicBoolean;
        this.f١٦٠ = map;
        this.f١٥٨ = r3;
        this.f١٥٩ = obj;
    }

    public final void run() {
        super.run();
        if (this.f١٥٧.get()) {
            return;
        }
        try {
            HashMap map = this.f١٦٠;
            this.f١٥٨.getClass();
            map.put("274", "");
            HashMap map2 = this.f١٦٠;
            this.f١٥٨.getClass();
            map2.put("276", "");
            HashMap map3 = this.f١٦٠;
            String str = this.f١٥٨.ऴइवम();
            if (str == null) {
                str = "";
            }
            map3.put("275", str);
        } catch (Throwable unused) {
            Log.w("Turing", "invoke info impl exception");
        }
        synchronized (this.f١٥٩) {
            this.f١٥٩.notify();
        }
    }
}