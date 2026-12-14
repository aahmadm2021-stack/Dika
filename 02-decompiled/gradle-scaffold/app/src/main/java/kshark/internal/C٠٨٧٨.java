package kshark.internal;

import com.turingfd.sdk.pri_mini.AbstractC٠٠٧٣;
import kotlin.jvm.internal.Intrinsics;
import kshark.PrimitiveType;

public final class C٠٨٧٨ extends AbstractC٠٠٧٣ {

    public final long f١٤٩٨;

    public final long f١٤٩٩;

    public final byte f١٥٠٠;

    public C٠٨٧٨(long j, PrimitiveType primitiveType, long j2) throws NullPointerException {
        Intrinsics.checkNotNullParameter(primitiveType, "primitiveType");
        this.f١٤٩٨ = j;
        this.f١٤٩٩ = j2;
        this.f١٥٠٠ = (byte) primitiveType.ordinal();
    }

    @Override // com.turingfd.sdk.pri_mini.AbstractC٠٠٧٣
    public final long mo١٩٠١() {
        return this.f١٤٩٨;
    }

    @Override // com.turingfd.sdk.pri_mini.AbstractC٠٠٧٣
    public final long mo١٩٠٢() {
        return this.f١٤٩٩;
    }
}