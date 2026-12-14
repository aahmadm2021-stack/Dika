package kshark.internal;

import kotlin.jvm.internal.Intrinsics;
import kshark.LeakTraceReference;

public final class C٠٨٩٩ extends AbstractC٠٩٠٣ {

    public final long f١٦٠٣;

    public final long f١٦٠٤;

    public final LeakTraceReference.ReferenceType f١٦٠٥;

    public final AbstractC٠٨٧٥ f١٦٠٦;

    public final String f١٦٠٧;

    public C٠٨٩٩(long j, AbstractC٠٨٧٥ parent, LeakTraceReference.ReferenceType refFromParentType, String refFromParentName, long j2) throws NullPointerException {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(refFromParentType, "refFromParentType");
        Intrinsics.checkNotNullParameter(refFromParentName, "refFromParentName");
        this.f١٦٠٤ = j;
        this.f١٦٠٦ = parent;
        this.f١٦٠٥ = refFromParentType;
        this.f١٦٠٧ = refFromParentName;
        this.f١٦٠٣ = j2;
    }

    @Override // kshark.internal.AbstractC٠٩٠٣
    public final String mo١٩٠٥() {
        return this.f١٦٠٧;
    }

    @Override // kshark.internal.AbstractC٠٩٠٣
    public final LeakTraceReference.ReferenceType mo١٩٠٦() {
        return this.f١٦٠٥;
    }

    @Override // kshark.internal.AbstractC٠٩٠٣
    public final long mo١٩٠٧() {
        return this.f١٦٠٣;
    }

    @Override // kshark.internal.AbstractC٠٨٧٥
    public final long mo١٨٩٩() {
        return this.f١٦٠٤;
    }

    @Override // kshark.internal.AbstractC٠٩٠٣
    public final AbstractC٠٨٧٥ mo١٩٠٨() {
        return this.f١٦٠٦;
    }
}