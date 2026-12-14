package kshark.internal;

import kshark.HprofRecordTag;

public abstract /* synthetic */ class AbstractC٠٨٩٣ {

    public static final /* synthetic */ int[] f١٥٦٤;

    static {
        int[] iArr = new int[HprofRecordTag.values().length];
        try {
            iArr[HprofRecordTag.CLASS_DUMP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[HprofRecordTag.INSTANCE_DUMP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[HprofRecordTag.OBJECT_ARRAY_DUMP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[HprofRecordTag.PRIMITIVE_ARRAY_DUMP.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f١٥٦٤ = iArr;
    }
}