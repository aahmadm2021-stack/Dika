package com.dika.mobile.utils;

import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class C١٧٢٤ {

    public static final com.google.gson.ईॽॺड f٧١٩١ = new com.google.gson.ईॽॺड();

    /* JADX WARN: Multi-variable type inference failed */
    public final List m٦٥٨٥(Class cls, String str) {
        Intrinsics.checkNotNullParameter(str, "json");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        try {
            return (List) f٧١٩١.ञड़ख़ॡ(str, TypeToken.getParameterized(List.class, new Type[]{cls}).getType());
        } catch (Exception e) {
            AbstractC٠٩٨٦.m٢٩٢٥("fromJsonList error: ", e.getMessage(), "MMKVSerializer");
            return null;
        }
    }
}