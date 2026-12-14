package kshark.internal;

import com.tongdaxing.xchat_framework.http_image.http.Request;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public abstract class AbstractC٠٩٠٢ {

    public static final Charset f١٦١٥;

    static {
        Charset charsetForName = Charset.forName(Request.DEFAULT_PARAMS_ENCODING);
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        f١٦١٥ = charsetForName;
    }

    public static final String m١٩٠٣(String str) throws AssertionError, NullPointerException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            Intrinsics.checkNotNullParameter(str, "<this>");
            byte[] bytes = str.getBytes(f١٦١٥);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(Integer.toHexString(b & 255));
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError("Unable to construct MessageDigest for SHA-1");
        }
    }

    public static final String m١٩٠٤(String str) throws NullPointerException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int i = StringsKt.m١٠٦٨(str, '.', 0, 6);
        if (i == -1) {
            return str;
        }
        String strSubstring = str.substring(i + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }
}