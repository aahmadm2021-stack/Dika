package kshark.internal;

import kshark.HprofRecordTag;

public abstract /* synthetic */ class AbstractC٠٨٧٦ {

    public static final /* synthetic */ int[] f١٤٨١;

    static {
        int[] iArr = new int[HprofRecordTag.values().length];
        try {
            iArr[HprofRecordTag.STRING_IN_UTF8.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[HprofRecordTag.LOAD_CLASS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[HprofRecordTag.ROOT_UNKNOWN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[HprofRecordTag.ROOT_JNI_GLOBAL.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[HprofRecordTag.ROOT_JNI_LOCAL.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[HprofRecordTag.ROOT_JAVA_FRAME.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[HprofRecordTag.ROOT_NATIVE_STACK.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[HprofRecordTag.ROOT_STICKY_CLASS.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[HprofRecordTag.ROOT_THREAD_BLOCK.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[HprofRecordTag.ROOT_MONITOR_USED.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[HprofRecordTag.ROOT_THREAD_OBJECT.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr[HprofRecordTag.ROOT_INTERNED_STRING.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr[HprofRecordTag.ROOT_FINALIZING.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr[HprofRecordTag.ROOT_DEBUGGER.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr[HprofRecordTag.ROOT_REFERENCE_CLEANUP.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr[HprofRecordTag.ROOT_VM_INTERNAL.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr[HprofRecordTag.ROOT_JNI_MONITOR.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr[HprofRecordTag.ROOT_UNREACHABLE.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr[HprofRecordTag.CLASS_DUMP.ordinal()] = 19;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr[HprofRecordTag.INSTANCE_DUMP.ordinal()] = 20;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr[HprofRecordTag.OBJECT_ARRAY_DUMP.ordinal()] = 21;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr[HprofRecordTag.PRIMITIVE_ARRAY_DUMP.ordinal()] = 22;
        } catch (NoSuchFieldError unused22) {
        }
        f١٤٨١ = iArr;
    }
}