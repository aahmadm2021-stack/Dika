package kshark.internal;

import android.content.Context;
import androidx.appcompat.widget.षघनत;
import com.jzxiang.pickerview.wheel.WheelView;
import java.util.Calendar;
import kotlin.collections.C٠٣٦٩;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$LongRef;
import kshark.C٠٩٨٤;
import kshark.HprofRecordTag;
import kshark.InterfaceC٠٩٨٠;
import kshark.PrimitiveType;

public final class C٠٩٠٤ implements InterfaceC٠٩٨٠ {

    public Object f١٦١٦;

    public Object f١٦١٧;

    public Object f١٦١٨;

    public Object f١٦١٩;

    public Object f١٦٢٠;

    public Object f١٦٢١;

    public Object f١٦٢٢;

    public Object f١٦٢٣;

    public Object f١٦٢٤;

    public int m١٩٠٩() {
        int currentItem = ((WheelView) this.f١٦٢٢).getCurrentItem();
        षघनत r1 = (षघनत) this.f١٦٢١;
        return (r1.ओथऱछ ? 2015 : ((ॡज़ऩग.ओथऱछ) r1.ञड़ख़ॡ).ओथऱछ) + currentItem;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0048  */
    public void m١٩١٠() {
        int actualMaximum;
        if (((WheelView) this.f١٦٢٣).getVisibility() == 8) {
            return;
        }
        int i = m١٩٠٩();
        int i2 = m١٩١٦();
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, ((WheelView) this.f١٦٢٢).getCurrentItem() + calendar.get(1));
        calendar.set(2, i2);
        षघनत r2 = (षघनत) this.f١٦٢١;
        if (r2.षग़य़ख) {
            Calendar calendar2 = Calendar.getInstance();
            calendar2.set(1, i);
            calendar2.set(5, 1);
            calendar2.set(2, i2 - 1);
            actualMaximum = calendar2.getActualMaximum(5);
        } else {
            ॡज़ऩग.ओथऱछ r6 = (ॡज़ऩग.ओथऱछ) r2.ॺलऎऑ;
            if (androidx.credentials.ईॽॺड.छऎएध(r6, new int[]{i, i2})) {
                actualMaximum = r6.ञड़ख़ॡ;
            } else {
                Calendar calendar3 = Calendar.getInstance();
                calendar3.set(1, i);
                calendar3.set(5, 1);
                calendar3.set(2, i2 - 1);
                actualMaximum = calendar3.getActualMaximum(5);
            }
        }
        int i3 = r2.ओथऱछ(i, i2);
        ऍपडक़.षग़य़ख r7 = (ऍपडक़.षग़य़ख) this.f١٦٢٤;
        य़ऴऋध.ओथऱछ r8 = new य़ऴऋध.ओथऱछ((Context) this.f١٦١٨, i3, actualMaximum, r7.थछबॼ);
        this.f١٦٢٠ = r8;
        r8.ॺलऎऑ = r7;
        ((WheelView) this.f١٦٢٣).setViewAdapter(r8);
        if (androidx.credentials.ईॽॺड.छऎएध((ॡज़ऩग.ओथऱछ) r2.ञड़ख़ॡ, new int[]{i, i2})) {
            ((WheelView) this.f١٦٢٣).ॿशऔठ(0, true);
        }
        int i4 = ((य़ऴऋध.ओथऱछ) this.f١٦٢٠).ओथऱछ();
        if (((WheelView) this.f١٦٢٣).getCurrentItem() >= i4) {
            ((WheelView) this.f١٦٢٣).ॿशऔठ(i4 - 1, true);
        }
    }

    @Override // kshark.InterfaceC٠٩٨٠
    public void mo١٩٧٣(HprofRecordTag tag, long j, C٠٩٨٤ reader) throws NullPointerException {
        int iIntValue;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(reader, "reader");
        long j2 = reader.f١٧٣٩;
        int i = AbstractC٠٨٩٣.f١٥٦٤[tag.ordinal()];
        int i2 = reader.f١٧٣٨;
        if (i == 1) {
            ((Ref$IntRef) this.f١٦١٨).element++;
            reader.m١٩٨٥((i2 * 7) + (C٠٩٨٤.f١٧٣٤ * 2));
            reader.m١٩٨١();
            long j3 = reader.f١٧٣٩;
            int i3 = reader.m١٩٨٩();
            for (int i4 = 0; i4 < i3; i4++) {
                reader.m١٩٨٥(i2);
                int i5 = reader.m١٩٨٤();
                if (i5 == 2) {
                    iIntValue = i2;
                } else {
                    PrimitiveType.Companion.getClass();
                    iIntValue = ((Number) C٠٣٦٩.m٨٧١(PrimitiveType.byteSizeByHprofType, Integer.valueOf(i5))).intValue();
                }
                reader.m١٩٨٥(iIntValue);
            }
            reader.m١٩٨٥((i2 + 1) * reader.m١٩٨٩());
            Ref$LongRef ref$LongRef = (Ref$LongRef) this.f١٦١٧;
            ref$LongRef.element = Math.max(ref$LongRef.element, reader.f١٧٣٩ - j2);
            ((Ref$IntRef) this.f١٦٢٢).element += (int) (reader.f١٧٣٩ - j3);
            return;
        }
        if (i == 2) {
            ((Ref$IntRef) this.f١٦١٩).element++;
            reader.m١٩٨٥(C٠٩٨٤.f١٧٣٤ + i2 + i2);
            reader.m١٩٨٥(reader.m١٩٨٨());
            Ref$LongRef ref$LongRef2 = (Ref$LongRef) this.f١٦٢٠;
            ref$LongRef2.element = Math.max(ref$LongRef2.element, reader.f١٧٣٩ - j2);
            return;
        }
        if (i == 3) {
            ((Ref$IntRef) this.f١٦٢٣).element++;
            reader.m١٩٨٥(C٠٩٨٤.f١٧٣٤ + i2);
            reader.m١٩٨٥((reader.m١٩٨٨() * i2) + i2);
            Ref$LongRef ref$LongRef3 = (Ref$LongRef) this.f١٦٢٤;
            ref$LongRef3.element = Math.max(ref$LongRef3.element, reader.f١٧٣٩ - j2);
            return;
        }
        if (i != 4) {
            return;
        }
        ((Ref$IntRef) this.f١٦١٦).element++;
        reader.m١٩٨٥(i2 + C٠٩٨٤.f١٧٣٤);
        reader.m١٩٨٥(reader.m١٩٨٨() * reader.f١٧٤٠[reader.m١٩٨٤()]);
        Ref$LongRef ref$LongRef4 = (Ref$LongRef) this.f١٦٢١;
        ref$LongRef4.element = Math.max(ref$LongRef4.element, reader.f١٧٣٩ - j2);
    }

    public int m١٩١٢() {
        int i = m١٩٠٩();
        int i2 = m١٩١٦();
        int i3 = m١٩١٥();
        return ((षघनत) this.f١٦٢١).षग़य़ख(i, i2, i3) + ((WheelView) this.f١٦١٦).getCurrentItem();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0036  */
    public void m١٩١٣() {
        int i;
        if (((WheelView) this.f١٦١٦).getVisibility() == 8) {
            return;
        }
        int i2 = m١٩٠٩();
        int i3 = m١٩١٦();
        int i4 = m١٩١٥();
        षघनत r3 = (षघनत) this.f١٦٢١;
        int i5 = r3.षग़य़ख(i2, i3, i4);
        if (r3.षग़य़ख) {
            i = 23;
        } else {
            ॡज़ऩग.ओथऱछ r6 = (ॡज़ऩग.ओथऱछ) r3.ॺलऎऑ;
            if (androidx.credentials.ईॽॺड.छऎएध(r6, new int[]{i2, i3, i4})) {
                i = r6.ॺलऎऑ;
            } else {
                i = 23;
            }
        }
        ऍपडक़.षग़य़ख r7 = (ऍपडक़.षग़य़ख) this.f١٦٢٤;
        य़ऴऋध.ओथऱछ r8 = new य़ऴऋध.ओथऱछ((Context) this.f١٦١٨, i5, i, r7.ऍरछय);
        r8.ॺलऎऑ = r7;
        ((WheelView) this.f١٦١٦).setViewAdapter(r8);
        if (androidx.credentials.ईॽॺड.छऎएध((ॡज़ऩग.ओथऱछ) r3.ञड़ख़ॡ, new int[]{i2, i3, i4})) {
            ((WheelView) this.f١٦١٦).ॿशऔठ(0, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    public void m١٩١٤() {
        int i;
        if (((WheelView) this.f١٦١٩).getVisibility() == 8) {
            return;
        }
        int i2 = m١٩٠٩();
        षघनत r1 = (षघनत) this.f١٦٢١;
        int i3 = r1.ॺलऎऑ(i2);
        if (r1.षग़य़ख) {
            i = 12;
        } else {
            ॡज़ऩग.ओथऱछ r4 = (ॡज़ऩग.ओथऱछ) r1.ॺलऎऑ;
            if (androidx.credentials.ईॽॺड.छऎएध(r4, new int[]{i2})) {
                i = r4.षग़य़ख;
            } else {
                i = 12;
            }
        }
        ऍपडक़.षग़य़ख r5 = (ऍपडक़.षग़य़ख) this.f١٦٢٤;
        य़ऴऋध.ओथऱछ r6 = new य़ऴऋध.ओथऱछ((Context) this.f١٦١٨, i3, i, r5.छकवध);
        r6.ॺलऎऑ = r5;
        ((WheelView) this.f١٦١٩).setViewAdapter(r6);
        if (androidx.credentials.ईॽॺड.छऎएध((ॡज़ऩग.ओथऱछ) r1.ञड़ख़ॡ, new int[]{i2})) {
            ((WheelView) this.f١٦١٩).ॿशऔठ(0, false);
        }
    }

    public int m١٩١٥() {
        int i = m١٩٠٩();
        int i2 = m١٩١٦();
        return ((षघनत) this.f١٦٢١).ओथऱछ(i, i2) + ((WheelView) this.f١٦٢٣).getCurrentItem();
    }

    public int m١٩١٦() {
        int i = m١٩٠٩();
        return ((षघनत) this.f١٦٢١).ॺलऎऑ(i) + ((WheelView) this.f١٦١٩).getCurrentItem();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003a  */
    public void m١٩١٧() {
        int i;
        if (((WheelView) this.f١٦١٧).getVisibility() == 8) {
            return;
        }
        int i2 = m١٩٠٩();
        int i3 = m١٩١٦();
        int i4 = m١٩١٥();
        int i5 = m١٩١٢();
        षघनत r4 = (षघनत) this.f١٦٢١;
        int i6 = r4.ञड़ख़ॡ(i2, i3, i4, i5);
        if (r4.षग़य़ख) {
            i = 59;
        } else {
            ॡज़ऩग.ओथऱछ r7 = (ॡज़ऩग.ओथऱछ) r4.ॺलऎऑ;
            if (androidx.credentials.ईॽॺड.छऎएध(r7, new int[]{i2, i3, i4, i5})) {
                i = r7.इॡॵग;
            } else {
                i = 59;
            }
        }
        ऍपडक़.षग़य़ख r8 = (ऍपडक़.षग़य़ख) this.f١٦٢٤;
        य़ऴऋध.ओथऱछ r9 = new य़ऴऋध.ओथऱछ((Context) this.f١٦١٨, i6, i, r8.ङछॿश);
        r9.ॺलऎऑ = r8;
        ((WheelView) this.f١٦١٧).setViewAdapter(r9);
        if (androidx.credentials.ईॽॺड.छऎएध((ॡज़ऩग.ओथऱछ) r4.ञड़ख़ॡ, new int[]{i2, i3, i4, i5})) {
            ((WheelView) this.f١٦١٧).ॿशऔठ(0, false);
        }
    }
}