package com.turingfd.sdk.pri_mini;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import java.util.ArrayList;
import p٠٤٧.C١٣٥٨;

public final class HandlerC٠١٠٨ extends Handler {

    public final /* synthetic */ int f٣١١ = 1;

    public final Object f٣١٢;

    public final Object f٣١٣;

    public HandlerC٠١٠٨(Looper looper, C١٣٥٨ r3) {
        super(looper);
        this.f٣١٢ = new ArrayList();
        this.f٣١٣ = r3;
    }

    public final void handleMessage(Message message) throws IllegalArgumentException {
        switch (this.f٣١١) {
            case 0:
                System.currentTimeMillis();
                int i = message.what;
                if (i == 1) {
                    ((C٠٠٧٧) this.f٣١٢).m٣٠٦((Context) this.f٣١٣, 3, true);
                    return;
                }
                if (i != 2) {
                    return;
                }
                ((C٠٠٧٧) this.f٣١٢).m٣٠٤(((C٠٠٧٧) this.f٣١٢).m٣٠٩((Context) this.f٣١٣, ((Integer) message.obj).intValue(), false), false);
                synchronized (((C٠٠٧٧) this.f٣١٢).f٢١٢) {
                    ((C٠٠٧٧) this.f٣١٢).f٢١٢.set(Boolean.FALSE);
                    ((C٠٠٧٧) this.f٣١٢).f٢١٢.notifyAll();
                    break;
                }
                return;
            default:
                int i2 = message.what;
                Papaya papaya = null;
                C١٣٥٨ r2 = (C١٣٥٨) this.f٣١٣;
                if (i2 == 1) {
                    Object obj = message.obj;
                    if (obj instanceof String) {
                        C٠٠٩٤ r0 = new C٠٠٩٤((String) obj, 3, null);
                        r2.getClass();
                        C١٣٥٨.m٣٤٨٨(r0);
                        return;
                    }
                    return;
                }
                if (i2 != 2) {
                    return;
                }
                Object obj2 = message.obj;
                if (obj2 instanceof C٠٠٢٨) {
                    C٠٠٢٨ r15 = (C٠٠٢٨) obj2;
                    String str = r15.f٦٥;
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    ArrayList arrayList = (ArrayList) this.f٣١٢;
                    if (!arrayList.isEmpty() && !((C٠٠٢٨) arrayList.get(0)).f٦٥.equals(r15.f٦٥)) {
                        m٣٥٨();
                    }
                    int i3 = r15.f٦٣;
                    if (i3 == 0) {
                        m٣٥٨();
                        arrayList.add(r15);
                        return;
                    }
                    if (i3 != 1) {
                        if (i3 == 2) {
                            arrayList.isEmpty();
                            arrayList.add(r15);
                            return;
                        } else {
                            if (i3 != 3) {
                                return;
                            }
                            m٣٥٨();
                            return;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    arrayList.add(r15);
                    ArrayList arrayList2 = new ArrayList();
                    if (arrayList.size() <= 8) {
                        arrayList2.addAll(arrayList);
                    } else {
                        C٠٠٢٨ r9 = (C٠٠٢٨) arrayList.get(0);
                        C٠٠٢٨ r10 = (C٠٠٢٨) तचएग.षग़य़ख.षग़य़ख(arrayList, 1);
                        arrayList.remove(r9);
                        arrayList.remove(r10);
                        int iCeil = (int) Math.ceil(arrayList.size() / 6);
                        arrayList2.add(r9);
                        for (int i4 = 1; i4 < arrayList.size(); i4 += iCeil) {
                            arrayList2.add(arrayList.get(i4));
                        }
                        arrayList2.add(r10);
                    }
                    if (!arrayList2.isEmpty()) {
                        C٠٠٢٨ r1 = (C٠٠٢٨) arrayList2.get(0);
                        Papaya papaya2 = new Papaya();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j = r1.f٦٧;
                        papaya2.b = (int) (jCurrentTimeMillis - j);
                        papaya2.a = j;
                        ArrayList<Peach> arrayList3 = new ArrayList<>();
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj3 = arrayList2.get(i5);
                            i5++;
                            C٠٠٢٨ r11 = (C٠٠٢٨) obj3;
                            Peach peach = new Peach();
                            int i6 = r11.f٦٣;
                            if (i6 == 0) {
                                peach.a = 1;
                            } else if (i6 == 1) {
                                peach.a = 3;
                            } else if (i6 == 2) {
                                peach.a = 2;
                            } else if (i6 != 3) {
                                peach.a = 0;
                            } else {
                                peach.a = 4;
                            }
                            peach.d = r11.f٦١;
                            peach.e = r11.f٦٤;
                            arrayList3.add(peach);
                        }
                        papaya2.c = arrayList3;
                        papaya = papaya2;
                    }
                    if (papaya == null) {
                        return;
                    }
                    if (r15.f٦٦ <= 0) {
                        papaya.d |= 1;
                    }
                    if (r15.f٦٠ == 0) {
                        papaya.d |= 2;
                    }
                    if (papaya.d != 0) {
                        C٠٠٩٤ r16 = new C٠٠٩٤(str, 2, papaya);
                        r2.getClass();
                        C١٣٥٨.m٣٤٨٨(r16);
                    } else {
                        C٠٠٩٤ r17 = new C٠٠٩٤(str, 1, papaya);
                        r2.getClass();
                        C١٣٥٨.m٣٤٨٨(r17);
                    }
                    m٣٥٨();
                    return;
                }
                return;
        }
    }

    public void m٣٥٨() {
        ArrayList arrayList = (ArrayList) this.f٣١٢;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            C٠٠٢٨ r3 = (C٠٠٢٨) obj;
            r3.getClass();
            synchronized (C٠٠٢٨.f٥٨) {
                try {
                    int i2 = C٠٠٢٨.f٥٩;
                    if (i2 < 200) {
                        C٠٠٢٨.f٥٩ = i2 + 1;
                        r3.f٦٢ = C٠٠٢٨.f٥٧;
                        C٠٠٢٨.f٥٧ = r3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        ((ArrayList) this.f٣١٢).clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC٠١٠٨(C٠٠٧٧ r2, Looper looper, Context context) {
        super(looper);
        this.f٣١٢ = r2;
        this.f٣١٣ = context;
    }
}