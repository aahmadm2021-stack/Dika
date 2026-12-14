package com.turingfd.sdk.pri_mini;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.Locale;

public final class C٠٠٩٤ {

    public final String f٢٦٤;

    public final Papaya f٢٦٥;

    public final int f٢٦٦;

    public C٠٠٩٤(String str, int i, Papaya papaya) {
        this.f٢٦٤ = str;
        this.f٢٦٦ = i;
        this.f٢٦٥ = papaya;
    }

    public final String m٣٢٦() {
        StringBuilder sb = new StringBuilder();
        CharSequence charSequenceReplace = this.f٢٦٤;
        if (charSequenceReplace == null) {
            charSequenceReplace = "";
        }
        if (!TextUtils.isEmpty(charSequenceReplace)) {
            charSequenceReplace = charSequenceReplace.replace(":", "%3A");
        }
        if (!TextUtils.isEmpty(charSequenceReplace)) {
            charSequenceReplace = charSequenceReplace.replace(";", "%3B");
        }
        if (!TextUtils.isEmpty(charSequenceReplace)) {
            charSequenceReplace = charSequenceReplace.replace("_", "%5F");
        }
        if (!TextUtils.isEmpty(charSequenceReplace)) {
            charSequenceReplace = charSequenceReplace.replace(",", "%54");
        }
        if (!TextUtils.isEmpty(charSequenceReplace)) {
            charSequenceReplace = charSequenceReplace.replace("&", "%0A");
        }
        sb.append(charSequenceReplace);
        sb.append("_");
        sb.append(this.f٢٦٦);
        sb.append("_");
        Papaya papaya = this.f٢٦٥;
        if (papaya == null) {
            return sb.toString();
        }
        sb.append(papaya.a);
        sb.append(":");
        sb.append(papaya.b);
        sb.append(":");
        Iterator it = papaya.c.iterator();
        while (it.hasNext()) {
            Peach peach = (Peach) it.next();
            sb.append(peach.a);
            sb.append(",,,");
            Locale locale = Locale.SIMPLIFIED_CHINESE;
            String strReplaceAll = String.format(locale, "%.5f", new Object[]{Float.valueOf(peach.d)});
            if (strReplaceAll.indexOf(".") > 0) {
                strReplaceAll = strReplaceAll.replaceAll("0+?$", "").replaceAll("[.]$", "");
            }
            sb.append(strReplaceAll);
            sb.append(",");
            String strReplaceAll2 = String.format(locale, "%.5f", new Object[]{Float.valueOf(peach.e)});
            if (strReplaceAll2.indexOf(".") > 0) {
                strReplaceAll2 = strReplaceAll2.replaceAll("0+?$", "").replaceAll("[.]$", "");
            }
            sb.append(strReplaceAll2);
            if (it.hasNext()) {
                sb.append(";");
            }
        }
        sb.append(":");
        sb.append(papaya.d);
        return sb.toString();
    }
}