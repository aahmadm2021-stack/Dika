package com.juxiao.jni;

import android.content.ContextWrapper;
import android.util.Base64;
import com.qiniu.android.common.Constants;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public abstract class JniUtils {
    static {
        System.loadLibrary("dikaandroid");
    }

    public static native String getAk(Object obj);

    public static native String getAkIv(Object obj);

    public static native String getDk(Object obj);

    public static String m٩٢٩(ContextWrapper contextWrapper, String str) {
        String ak = getAk(contextWrapper);
        String akIv = getAkIv(contextWrapper);
        SecretKeySpec secretKeySpec = new SecretKeySpec(ak.getBytes(), "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(akIv.getBytes()));
        return new String(cipher.doFinal(Base64.decode(str, 2)), Constants.UTF_8);
    }

    public static String m٩٣٠(ContextWrapper contextWrapper, String str) {
        String ak = getAk(contextWrapper);
        String akIv = getAkIv(contextWrapper);
        SecretKeySpec secretKeySpec = new SecretKeySpec(ak.getBytes(), "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, secretKeySpec, new IvParameterSpec(akIv.getBytes()));
        return Base64.encodeToString(cipher.doFinal(str.getBytes(Constants.UTF_8)), 2);
    }
}