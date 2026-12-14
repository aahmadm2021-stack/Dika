package com.turingfd.sdk.pri_mini;

import java.net.URL;
import java.util.HashMap;

public final class C٠٠٢٧ {

    public final boolean f٥٢;

    public final URL f٥٣;

    public int f٥٤;

    public final HashMap f٥٥;

    public int f٥٦;

    public C٠٠٢٧(C٠٠٢٧ r2) {
        this.f٥٣ = r2.f٥٣;
        this.f٥٥ = r2.f٥٥;
        this.f٥٤ = r2.f٥٤;
        this.f٥٦ = r2.f٥٦;
        this.f٥٢ = r2.f٥٢;
    }

    public C٠٠٢٧(String str) {
        HashMap map = new HashMap();
        this.f٥٥ = map;
        this.f٥٤ = 10000;
        this.f٥٦ = 10000;
        this.f٥٢ = true;
        this.f٥٣ = new URL(str);
        map.put("Content-Type", "application/json; charset=utf-8");
    }
}