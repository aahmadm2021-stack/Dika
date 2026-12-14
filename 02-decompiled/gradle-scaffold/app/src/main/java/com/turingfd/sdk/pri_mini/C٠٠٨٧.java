package com.turingfd.sdk.pri_mini;

public final class C٠٠٨٧ {

    public volatile Object f٢٥٠;

    public final /* synthetic */ int f٢٥١;

    public /* synthetic */ C٠٠٨٧(int i) {
        this.f٢٥١ = i;
    }

    public final Object m٣١٥() {
        Object obj;
        Object obj2 = this.f٢٥٠;
        if (obj2 != null) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f٢٥٠;
                if (obj == null) {
                    switch (this.f٢٥١) {
                        case 0:
                            obj = new C٠٠٨١();
                            break;
                        case 1:
                            obj = new C٠٠٩٣();
                            break;
                        default:
                            obj = new C٠٠٨٨();
                            break;
                    }
                    this.f٢٥٠ = obj;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}