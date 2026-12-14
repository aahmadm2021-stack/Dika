package kshark.internal;

import kotlin.jvm.internal.Intrinsics;
import kshark.C٠٩٧٥;
import kshark.LeakTraceReference;

public final class C٠٨٧٩ extends AbstractC٠٩٠٣ implements InterfaceC٠٨٩٢ {

    public final C٠٩٧٥ f١٥٠١;

    public final long f١٥٠٢;

    public final long f١٥٠٣;

    public final LeakTraceReference.ReferenceType f١٥٠٤;

    public final AbstractC٠٨٧٥ f١٥٠٥;

    public final String f١٥٠٦;

    public C٠٨٧٩(long j, AbstractC٠٨٧٥ parent, LeakTraceReference.ReferenceType refFromParentType, String refFromParentName, C٠٩٧٥ matcher, long j2) throws NullPointerException {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(refFromParentType, "refFromParentType");
        Intrinsics.checkNotNullParameter(refFromParentName, "refFromParentName");
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        this.f١٥٠٣ = j;
        this.f١٥٠٥ = parent;
        this.f١٥٠٤ = refFromParentType;
        this.f١٥٠٦ = refFromParentName;
        this.f١٥٠١ = matcher;
        this.f١٥٠٢ = j2;
    }

    @Override // kshark.internal.AbstractC٠٩٠٣
    public final String mo١٩٠٥() {
        return this.f١٥٠٦;
    }

    @Override // kshark.internal.AbstractC٠٩٠٣
    public final LeakTraceReference.ReferenceType mo١٩٠٦() {
        return this.f١٥٠٤;
    }

    @Override // kshark.internal.InterfaceC٠٨٩٢
    public final C٠٩٧٥ mo١٨٩٣() {
        return this.f١٥٠١;
    }

    @Override // kshark.internal.AbstractC٠٩٠٣
    public final long mo١٩٠٧() {
        return this.f١٥٠٢;
    }

    @Override // kshark.internal.AbstractC٠٨٧٥
    public final long mo١٨٩٩() {
        return this.f١٥٠٣;
    }

    @Override // kshark.internal.AbstractC٠٩٠٣
    public final AbstractC٠٨٧٥ mo١٩٠٨() {
        return this.f١٥٠٥;
    }
}