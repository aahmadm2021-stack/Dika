package com.turingfd.sdk.pri_mini;

import android.content.Context;
import android.content.SharedPreferences;

public final class RunnableC٠٠٧٢ implements Runnable {

    public final /* synthetic */ int f١٨٢;

    public final /* synthetic */ Context f١٨٣;

    public /* synthetic */ RunnableC٠٠٧٢(Context context, int i) {
        this.f١٨٢ = i;
        this.f١٨٣ = context;
    }

    public final void run() {
        switch (this.f١٨٢) {
            case 0:
                try {
                    AbstractC٠١١١.m٣٥٩(this.f١٨٣);
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                try {
                    boolean z = आॻख़ऱ.ञड़ख़ॡ.रझॵऋ.छकवध;
                    Context context = this.f١٨٣;
                    if (z) {
                        SharedPreferences.Editor editorEdit = context.getSharedPreferences("BuglySdkInfos", 0).edit();
                        editorEdit.putString("b218ad913b", "4.11.0a");
                        editorEdit.commit();
                        थॺञऋ.षग़य़ख.ओथऱछ("shared bugly inited success", new Object[0]);
                    } else {
                        SharedPreferences sharedPreferences = context.getSharedPreferences("BuglySdkInfos", 0);
                        if (sharedPreferences.contains("b218ad913b")) {
                            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                            editorEdit2.remove("b218ad913b");
                            editorEdit2.apply();
                        }
                    }
                } catch (Exception e) {
                    थॺञऋ.षग़य़ख.ओथऱछ("shared bugly inited error " + e, new Object[0]);
                    return;
                }
                break;
        }
    }
}