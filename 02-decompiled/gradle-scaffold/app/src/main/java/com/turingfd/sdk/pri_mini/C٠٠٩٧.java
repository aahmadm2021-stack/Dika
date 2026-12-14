package com.turingfd.sdk.pri_mini;

import android.os.Handler;
import android.os.Message;
import java.lang.reflect.Method;

public final class C٠٠٩٧ implements Handler.Callback {

    public final Handler.Callback f٢٧٢;

    public final String f٢٧٣;

    public final C٠٠٨٩ f٢٧٤;

    public C٠٠٩٧(Handler.Callback callback, C٠٠٨٩ r2, String str) {
        this.f٢٧٢ = callback;
        this.f٢٧٤ = r2;
        this.f٢٧٣ = str;
    }

    public static boolean m٣٣٦(Message message) {
        Object obj;
        Object obj2 = message.obj;
        if (obj2 == null) {
            return false;
        }
        Object obj3 = AbstractC٠٠٢٦.m١٣٩(obj2.getClass(), "argi3", message.obj);
        if (!(obj3 instanceof Integer) || (obj = AbstractC٠٠٢٦.m١٣٩(message.obj.getClass(), "arg1", message.obj)) == null) {
            return false;
        }
        Class cls = obj.getClass();
        Class[] clsArr = {Boolean.TYPE, Integer.TYPE};
        Object[] objArr = {Boolean.FALSE, obj3};
        try {
            Method method = AbstractC٠٠٢٦.m١٤٠(cls, "setPerformAccessibilityActionResult", clsArr);
            if (method == null) {
                return true;
            }
            method.invoke(obj, objArr);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    public final boolean handleMessage(Message message) {
        try {
            if (message.what == 1) {
                C٠٠٨٩ r0 = this.f٢٧٤;
                String str = this.f٢٧٣;
                if (!r0.f٢٥٣.get()) {
                    r0.f٢٥٤.obtainMessage(1, str).sendToTarget();
                }
                if (AbstractC٠٠٥١.f١٣٥.get() && m٣٣٦(message)) {
                    return true;
                }
            }
            Handler.Callback callback = this.f٢٧٢;
            if (callback != null) {
                return callback.handleMessage(message);
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }
}