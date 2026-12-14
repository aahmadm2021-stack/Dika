package kshark.internal;

import com.turingfd.sdk.pri_mini.AbstractC٠٠٤٢;
import java.util.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import p٠٣٦.C١٣١٥;

public final class C٠٨٩٠ {

    public final ArrayDeque f١٥٤٦;

    public final C١٣١٥ f١٥٤٧;

    public final C١٣١٥ f١٥٤٨;

    public final long f١٥٤٩;

    public final C١٣١٥ f١٥٥٠;

    public boolean f١٥٥١;

    public final int f١٥٥٢;

    public final ArrayDeque f١٥٥٣;

    public final AbstractC٠٠٤٢ f١٥٥٤;

    public C٠٨٩٠(C١٣١٥ leakingObjectIds, int i, long j, int i2) throws NullPointerException {
        Intrinsics.checkNotNullParameter(leakingObjectIds, "leakingObjectIds");
        this.f١٥٤٨ = leakingObjectIds;
        this.f١٥٥٢ = i;
        this.f١٥٤٩ = j;
        this.f١٥٥٣ = new ArrayDeque();
        this.f١٥٤٦ = new ArrayDeque();
        this.f١٥٤٧ = new C١٣١٥(4);
        this.f١٥٥٠ = new C١٣١٥(4);
        this.f١٥٥٤ = new C٠٨٨١(i2);
    }
}