package kshark.internal;

import kotlin.jvm.internal.Intrinsics;
import kshark.AbstractC٠٩٦٩;

public final class C٠٨٩٧ extends AbstractC٠٨٨٦ {

    public final long f١٥٩٨;

    public final AbstractC٠٩٦٩ f١٥٩٩;

    public C٠٨٩٧(long j, AbstractC٠٩٦٩ gcRoot) throws NullPointerException {
        Intrinsics.checkNotNullParameter(gcRoot, "gcRoot");
        this.f١٥٩٨ = j;
        this.f١٥٩٩ = gcRoot;
    }

    @Override // kshark.internal.AbstractC٠٨٨٦
    public final AbstractC٠٩٦٩ mo١٨٩٤() {
        return this.f١٥٩٩;
    }

    @Override // kshark.internal.AbstractC٠٨٧٥
    public final long mo١٨٩٩() {
        return this.f١٥٩٨;
    }
}