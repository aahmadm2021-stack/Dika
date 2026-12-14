package kshark.internal;

import kotlin.jvm.internal.Intrinsics;
import kshark.AbstractC٠٩٦٩;
import kshark.C٠٩٦٠;
import kshark.C٠٩٧٥;

public final class C٠٨٩٨ extends AbstractC٠٨٨٦ implements InterfaceC٠٨٩٢ {

    public final long f١٦٠٠;

    public final C٠٩٧٥ f١٦٠١;

    public final C٠٩٦٠ f١٦٠٢;

    public C٠٨٩٨(long j, C٠٩٦٠ gcRoot, C٠٩٧٥ matcher) throws NullPointerException {
        Intrinsics.checkNotNullParameter(gcRoot, "gcRoot");
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        this.f١٦٠٠ = j;
        this.f١٦٠٢ = gcRoot;
        this.f١٦٠١ = matcher;
    }

    @Override // kshark.internal.InterfaceC٠٨٩٢
    public final C٠٩٧٥ mo١٨٩٣() {
        return this.f١٦٠١;
    }

    @Override // kshark.internal.AbstractC٠٨٨٦
    public final AbstractC٠٩٦٩ mo١٨٩٤() {
        return this.f١٦٠٢;
    }

    @Override // kshark.internal.AbstractC٠٨٧٥
    public final long mo١٨٩٩() {
        return this.f١٦٠٠;
    }
}