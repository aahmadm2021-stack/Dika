package com.turingfd.sdk.pri_mini;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.ViewTreeObserver;
import android.view.Window;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public final class C٠٠٨٩ implements Application.ActivityLifecycleCallbacks {

    public final AtomicBoolean f٢٥٣ = new AtomicBoolean(false);

    public final HandlerC٠١٠٨ f٢٥٤;

    public C٠٠٨٩(HandlerC٠١٠٨ r3) {
        this.f٢٥٤ = r3;
    }

    public final void onActivityPaused(Activity activity) {
        this.f٢٥٣.set(true);
    }

    public final void onActivityResumed(Activity activity) {
        Window window;
        if (activity != null && (window = activity.getWindow()) != null) {
            String name = activity.getClass().getName();
            try {
                WeakHashMap weakHashMap = AbstractC٠٠٤١.f١٠٥;
                if (!weakHashMap.containsKey(activity)) {
                    weakHashMap.put(activity, (Object) null);
                    Window.Callback callback = window.getCallback();
                    if (callback != null && !(callback instanceof WindowCallbackC٠١١٤)) {
                        window.setCallback(new WindowCallbackC٠١١٤(callback, name, this));
                    }
                    ViewTreeObserver viewTreeObserver = window.getDecorView().getViewTreeObserver();
                    if (viewTreeObserver != null) {
                        viewTreeObserver.addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC٠١٠٢(window, this, name));
                    }
                }
            } catch (Throwable unused) {
            }
        }
        this.f٢٥٣.set(false);
    }

    public final void onActivityDestroyed(Activity activity) {
    }

    public final void onActivityStarted(Activity activity) {
    }

    public final void onActivityStopped(Activity activity) {
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}