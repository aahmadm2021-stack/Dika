package com.turingfd.sdk.pri_mini;

import android.util.Base64;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

public final class C٠٠٧٦ {

    public ArrayList f٢٠١;

    public static final String f١٩٣ = इईजऐ.षग़य़ख.ॺलऎऑ(इईजऐ.षग़य़ख.ढ़खओङ);

    public static final String f١٩٤ = इईजऐ.षग़य़ख.ॺलऎऑ(इईजऐ.षग़य़ख.चग़ढ़ए);

    public static final String f١٩٥ = इईजऐ.षग़य़ख.ॺलऎऑ(इईजऐ.षग़य़ख.ॴॶझॿ);

    public static final String f١٩٧ = इईजऐ.षग़य़ख.ॺलऎऑ(इईजऐ.षग़य़ख.जमइॶ);

    public static final String f١٩٦ = इईजऐ.षग़य़ख.ॺलऎऑ(इईजऐ.षग़य़ख.फबॽऩ);

    public long f١٩٨ = -1;

    public int f٢٠٠ = -1;

    public String f١٩٩ = "";

    public C٠٠٧٦(Certificate[] certificateArr) {
        this.f٢٠١ = null;
        if (certificateArr != null) {
            try {
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < certificateArr.length; i++) {
                    Certificate certificate = certificateArr[i];
                    Base64.encodeToString(certificate.getEncoded(), 2);
                    String str = AbstractC٠٠٤٦.m٢١٤(certificate);
                    if (i == 0) {
                        try {
                            AbstractC٠٠٤٦.m٢١٥((X509Certificate) certificate, this);
                        } catch (Exception unused) {
                        }
                    }
                    jSONArray.put(str);
                    arrayList.add(str);
                }
                this.f٢٠١ = arrayList;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(f١٩٦, jSONArray);
                jSONObject.put(f١٩٥, this.f١٩٩);
                jSONObject.put(f١٩٧, this.f٢٠٠);
                jSONObject.put(f١٩٤, this.f١٩٨);
                jSONObject.toString();
            } catch (Exception unused2) {
            }
        }
    }
}