package kshark.internal;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C٠٥٠٢;
import kshark.AbstractC٠٩٥٥;
import kshark.AbstractC٠٩٦٦;
import kshark.C٠٩٢١;
import kshark.C٠٩٣٢;
import kshark.C٠٩٣٨;
import kshark.C٠٩٤٣;
import kshark.C٠٩٧٥;
import kshark.C٠٩٧٨;
import kshark.C٠٩٨١;
import kshark.C٠٩٩٩;
import kshark.C١٠٠٨;
import kshark.InterfaceC٠٩١٨;
import kshark.ReferencePattern;
import p٠٣٦.C١٣١٥;

public final class C٠٨٩٥ {

    public final LinkedHashMap f١٥٨٠;

    public final int f١٥٨١;

    public final InterfaceC٠٩١٨ f١٥٨٢;

    public final LinkedHashMap f١٥٨٣;

    public final LinkedHashMap f١٥٨٤;

    public final LinkedHashMap f١٥٨٥;

    public final LinkedHashMap f١٥٨٦;

    public C٠٨٩٥(InterfaceC٠٩١٨ graph, com.google.firebase.crashlytics.internal.common.जरॽऎ listener, ArrayList referenceMatchers) throws NullPointerException {
        Intrinsics.checkNotNullParameter(graph, "graph");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(referenceMatchers, "referenceMatchers");
        this.f١٥٨٢ = graph;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        int size = referenceMatchers.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = referenceMatchers.get(i2);
            i2++;
            AbstractC٠٩٥٥ r7 = (AbstractC٠٩٥٥) obj;
            if ((r7 instanceof C٠٩٣٢) || ((r7 instanceof C٠٩٧٥) && ((Boolean) ((C٠٩٧٥) r7).f١٧٠٦.invoke(this.f١٥٨٢)).booleanValue())) {
                arrayList.add(obj);
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            AbstractC٠٩٥٥ r3 = (AbstractC٠٩٥٥) obj2;
            ReferencePattern referencePattern = r3.mo١٩٦٤();
            if (referencePattern instanceof ReferencePattern.JavaLocalPattern) {
                linkedHashMap3.put(((ReferencePattern.JavaLocalPattern) referencePattern).getThreadName(), r3);
            } else if (referencePattern instanceof ReferencePattern.StaticFieldPattern) {
                ReferencePattern.StaticFieldPattern staticFieldPattern = (ReferencePattern.StaticFieldPattern) referencePattern;
                LinkedHashMap linkedHashMap5 = (Map) linkedHashMap2.get(staticFieldPattern.getClassName());
                if (linkedHashMap5 == null) {
                    linkedHashMap5 = new LinkedHashMap();
                    linkedHashMap2.put(staticFieldPattern.getClassName(), linkedHashMap5);
                }
                linkedHashMap5.put(staticFieldPattern.getFieldName(), r3);
            } else if (referencePattern instanceof ReferencePattern.InstanceFieldPattern) {
                ReferencePattern.InstanceFieldPattern instanceFieldPattern = (ReferencePattern.InstanceFieldPattern) referencePattern;
                LinkedHashMap linkedHashMap6 = (Map) linkedHashMap.get(instanceFieldPattern.getClassName());
                if (linkedHashMap6 == null) {
                    linkedHashMap6 = new LinkedHashMap();
                    linkedHashMap.put(instanceFieldPattern.getClassName(), linkedHashMap6);
                }
                linkedHashMap6.put(instanceFieldPattern.getFieldName(), r3);
            } else {
                if (!(referencePattern instanceof ReferencePattern.NativeGlobalVariablePattern)) {
                    throw new NoWhenBranchMatchedException();
                }
                linkedHashMap4.put(((ReferencePattern.NativeGlobalVariablePattern) referencePattern).getClassName(), r3);
            }
        }
        this.f١٥٨٥ = linkedHashMap;
        this.f١٥٨٣ = linkedHashMap2;
        this.f١٥٨٦ = linkedHashMap3;
        this.f١٥٨٠ = linkedHashMap4;
        this.f١٥٨١ = 1024;
        this.f١٥٨٤ = new LinkedHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    public final void m١٨٨٥(C٠٨٩٠ r19, AbstractC٠٨٧٥ r20) throws RuntimeException, NoSuchElementException, IllegalArgumentException, NullPointerException {
        boolean z;
        boolean z2;
        if (r20.mo١٨٩٩() == 0) {
            return;
        }
        if (r19.f١٥٥١ || (r20 instanceof InterfaceC٠٨٩٢) || ((r20 instanceof AbstractC٠٨٨٦) && (((AbstractC٠٨٨٦) r20).mo١٨٩٤() instanceof C١٠٠٨))) {
            z = true;
        } else {
            if (r20 instanceof C٠٨٩٩) {
                AbstractC٠٨٧٥ r4 = ((C٠٨٩٩) r20).f١٦٠٦;
                if ((r4 instanceof AbstractC٠٨٨٦) && (((AbstractC٠٨٨٦) r4).mo١٨٩٤() instanceof C٠٩٣٨)) {
                    z = true;
                }
            }
            z = false;
        }
        boolean z3 = r19.f١٥٥٤.mo١٨٦٧(r20.mo١٨٩٩(), r20 instanceof AbstractC٠٨٨٦ ? 0L : ((AbstractC٠٩٠٣) r20).mo١٩٠٨().mo١٨٩٩());
        C١٣١٥ r7 = r19.f١٥٥٠;
        C١٣١٥ r8 = r19.f١٥٤٧;
        if (z3 && (z || r8.m٣٤٣٥(r20.mo١٨٩٩()) || !r7.m٣٤٣٥(r20.mo١٨٩٩()))) {
            return;
        }
        ArrayDeque arrayDeque = r19.f١٥٥٣;
        ArrayDeque<AbstractC٠٨٧٥> arrayDeque2 = r19.f١٥٤٦;
        if (z3) {
            arrayDeque.add(r20);
            r8.m٣٤٣٤(r20.mo١٨٩٩());
            for (AbstractC٠٨٧٥ r3 : arrayDeque2) {
                if (r3.mo١٨٩٩() == r20.mo١٨٩٩()) {
                    arrayDeque2.remove(r3);
                    r7.m٣٤٣٣(r20.mo١٨٩٩());
                    return;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        if (r19.f١٥٤٨.m٣٤٣٥(r20.mo١٨٩٩())) {
            z2 = z;
        } else {
            AbstractC٠٩٦٦ r6 = ((C٠٩٧٨) this.f١٥٨٢).m١٩٦٨(r20.mo١٨٩٩());
            if (r6 instanceof C٠٩٤٣) {
                z2 = z;
            } else {
                if (r6 instanceof C٠٩٢١) {
                    C٠٩٢١ r9 = (C٠٩٢١) r6;
                    if (AbstractC٠٩٦٦.f١٦٩٥.contains(r9.m١٩٣١()) || Intrinsics.m٩٤٦(r9.m١٩٣١(), "java.lang.String")) {
                        return;
                    }
                    if (r9.m١٩٢٦().f١٦٦٥.f١٦١٢ <= r19.f١٥٥٢) {
                        return;
                    }
                    for (C٠٩٤٣ r13 : r9.m١٩٢٦().m١٩٣٩()) {
                        z2 = z;
                        if (r13.f١٦٦٧ != r19.f١٥٤٩) {
                            C٠٩٧٨ r5 = r13.f١٦٦٦;
                            r5.getClass();
                            C٠٩٠٠ indexedClass = r13.f١٦٦٥;
                            Intrinsics.checkNotNullParameter(indexedClass, "indexedClass");
                            C٠٨٩٦ r10 = r5.f١٧١٥.f١٥٧٠;
                            Intrinsics.checkNotNullParameter(indexedClass, "indexedClass");
                            r10.f١٥٩٦ = indexedClass.f١٦١١;
                            r10.m١٨٨٦();
                            int i = r10.m١٨٩٠() & 65535;
                            int i2 = 0;
                            while (true) {
                                if (i2 < i) {
                                    int i3 = r10.f١٥٩٦ + r10.f١٥٩٥;
                                    r10.f١٥٩٦ = i3 + 1;
                                    if ((r10.f١٥٩٧[i3] & 255) != 2) {
                                        i2++;
                                    } else if (!C٠٥٠٢.m١٠٨٩(r9.m١٩٣١(), "java.util", false) && !C٠٥٠٢.m١٠٨٩(r9.m١٩٣١(), "android.util", false) && !C٠٥٠٢.m١٠٨٩(r9.m١٩٣١(), "java.lang.String", false)) {
                                        LinkedHashMap linkedHashMap = this.f١٥٨٤;
                                        long j = r9.f١٦٤٠.f١٥٣٠;
                                        Short sh = (Short) linkedHashMap.get(Long.valueOf(j));
                                        if (sh == null) {
                                            sh = (short) 0;
                                        }
                                        short sShortValue = sh.shortValue();
                                        int i4 = this.f١٥٨١;
                                        if (sShortValue < i4) {
                                            linkedHashMap.put(Long.valueOf(j), Short.valueOf((short) (sh.shortValue() + 1)));
                                        }
                                        if (sh.shortValue() >= i4) {
                                            return;
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        z = z2;
                    }
                    return;
                }
                z2 = z;
                if (!(r6 instanceof C٠٩٩٩)) {
                    if (!(r6 instanceof C٠٩٨١)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return;
                } else {
                    C٠٩٩٩ r11 = (C٠٩٩٩) r6;
                    ArrayList arrayList = AbstractC٠٨٧٤.f١٤٨٠;
                    Intrinsics.checkNotNullParameter(r11, "<this>");
                    if (AbstractC٠٨٧٤.f١٤٨٠.contains(r11.m٢٠٠١())) {
                        return;
                    }
                }
            }
        }
        if (z2) {
            arrayDeque2.add(r20);
            r7.m٣٤٣٤(r20.mo١٨٩٩());
        } else {
            arrayDeque.add(r20);
            r8.m٣٤٣٤(r20.mo١٨٩٩());
        }
    }
}