package kshark.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.C٠٣٥٥;
import kotlin.collections.C٠٣٨٠;
import kotlin.jvm.internal.C٠٤٣٢;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC٠٤٦٣;
import p٠٣٣.AbstractC١٣٠٧;

public abstract class AbstractC٠٨٧٤ {

    public static final ArrayList f١٤٨٠;

    static {
        InterfaceC٠٤٦٣[] elements = {C٠٤٣٢.m٩٦٢(Boolean.TYPE), C٠٤٣٢.m٩٦٢(Character.TYPE), C٠٤٣٢.m٩٦٢(Float.TYPE), C٠٤٣٢.m٩٦٢(Double.TYPE), C٠٤٣٢.m٩٦٢(Byte.TYPE), C٠٤٣٢.m٩٦٢(Short.TYPE), C٠٤٣٢.m٩٦٢(Integer.TYPE), C٠٤٣٢.m٩٦٢(Long.TYPE)};
        Intrinsics.checkNotNullParameter(elements, "elements");
        Set set = C٠٣٥٥.m٨٣٦(elements);
        ArrayList arrayList = new ArrayList(C٠٣٨٠.m٨٨٤(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC١٣٠٧.m٣٤٠٦((InterfaceC٠٤٦٣) it.next()).getName().concat("[]"));
        }
        f١٤٨٠ = arrayList;
    }
}