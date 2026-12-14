package kshark.internal;

import kotlin.jvm.internal.Intrinsics;
import kshark.C٠٩٥٠;

public final class C٠٨٨٣ {

    public final Long f١٥١٩;

    public final boolean f١٥٢٠;

    public final C٠٩٥٠ f١٥٢١;

    public final String f١٥٢٢;

    public final boolean f١٥٢٣;

    public final String f١٥٢٤;

    public final Long f١٥٢٥;

    public C٠٨٨٣(C٠٩٥٠ referent, String key, String description, Long l, Long l2) throws NullPointerException {
        Intrinsics.checkNotNullParameter(referent, "referent");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(description, "description");
        this.f١٥٢١ = referent;
        this.f١٥٢٤ = key;
        this.f١٥٢٢ = description;
        this.f١٥٢٥ = l;
        this.f١٥١٩ = l2;
        this.f١٥٢٠ = referent.f١٦٧٣ != 0;
        this.f١٥٢٣ = l2 == null || l2.longValue() != -1;
    }
}