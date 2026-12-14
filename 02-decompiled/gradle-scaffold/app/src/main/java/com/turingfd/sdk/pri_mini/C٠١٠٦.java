package com.turingfd.sdk.pri_mini;

import android.content.Context;
import android.content.pm.Signature;
import android.os.IBinder;
import android.os.Parcel;
import java.security.MessageDigest;

public final class C٠١٠٦ extends AbstractC٠٠٨٥ {

    public static final String f٣٠٩ = इईजऐ.षग़य़ख.ॺलऎऑ(इईजऐ.षग़य़ख.छकवध);

    @Override // com.turingfd.sdk.pri_mini.AbstractC٠٠٨٥
    public final String mo٣٥٢(IBinder iBinder) {
        Context context;
        Signature[] signatureArr;
        synchronized (AbstractC٠٠٤٢.class) {
            context = AbstractC٠٠٤٢.f١٠٧;
        }
        String packageName = context.getPackageName();
        String string = null;
        try {
            signatureArr = context.getPackageManager().getPackageInfo(packageName, 64).signatures;
        } catch (Throwable unused) {
            signatureArr = null;
        }
        if (signatureArr != null && signatureArr.length > 0) {
            byte[] byteArray = signatureArr[0].toByteArray();
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                if (messageDigest != null) {
                    byte[] bArrDigest = messageDigest.digest(byteArray);
                    StringBuilder sb = new StringBuilder();
                    for (byte b : bArrDigest) {
                        sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
                    }
                    string = sb.toString();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        String str = इईजऐ.षग़य़ख.ॺलऎऑ(इईजऐ.षग़य़ख.थछबॼ);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(f٣٠٩);
            parcelObtain.writeString(packageName);
            parcelObtain.writeString(string);
            parcelObtain.writeString(str);
            iBinder.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}