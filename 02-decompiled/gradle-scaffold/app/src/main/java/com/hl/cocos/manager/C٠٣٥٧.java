package com.hl.cocos.manager;

import android.util.Log;
import com.hl.cocos.bean.ModularInfo;

public final class C٠٣٥٧ implements InterfaceC٠٣٥٨ {

    public final /* synthetic */ ModularInfo f٩٩٣;

    public final /* synthetic */ String f٩٩٤;

    public final /* synthetic */ String f٩٩٥;

    public C٠٣٥٧(ModularInfo modularInfo, String str, String str2) {
        this.f٩٩٣ = modularInfo;
        this.f٩٩٥ = str;
        this.f٩٩٤ = str2;
    }

    public final void m٨٤٧(String str) {
        C٠٣٥٩.f٩٩٧.remove(this.f٩٩٥);
        C٠٣٥٩ r0 = C٠٣٥٩.f٩٩٩;
        String str2 = "downloadModularGameList --> onError: " + str + " " + this.f٩٩٣.getGameName();
        r0.getClass();
        Log.d("CocosResourceManager", str2);
    }
}