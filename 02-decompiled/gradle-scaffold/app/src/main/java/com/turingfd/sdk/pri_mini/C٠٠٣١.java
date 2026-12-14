package com.turingfd.sdk.pri_mini;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;

public final class C٠٠٣١ implements InterfaceC٠٠٩٩ {
    /* JADX WARN: Code duplicated, block: B:11:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    /* JADX WARN: Code duplicated, block: B:15:0x0040  */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    @Override // com.turingfd.sdk.pri_mini.InterfaceC٠٠٩٩
    public final C٠٠٤٥ a(Context context) {
        Uri uri = Uri.parse(इईजऐ.षग़य़ख.ॺलऎऑ(इईजऐ.षग़य़ख.ॿञऱआ));
        String str = इईजऐ.षग़य़ख.ॺलऎऑ(इईजऐ.षग़य़ख.ञड़ख़ॡ);
        ContentProviderClient contentProviderClientAcquireContentProviderClient = context.getContentResolver().acquireContentProviderClient(uri);
        Bundle bundleCall = null;
        try {
            bundleCall = contentProviderClientAcquireContentProviderClient.call(str, (String) null, (Bundle) null);
        } catch (Throwable unused) {
            if (contentProviderClientAcquireContentProviderClient != null) {
            }
            if (bundleCall == null) {
                return new C٠٠٤٥("");
            }
            return bundleCall.getInt(इईजऐ.षग़य़ख.ॺलऎऑ(इईजऐ.षग़य़ख.धढ़ऐब), -1) != 0 ? new C٠٠٤٥("") : new C٠٠٤٥(bundleCall.getString(इईजऐ.षग़य़ख.ॺलऎऑ(इईजऐ.षग़य़ख.ॽॴऄऌ)));
        }
        contentProviderClientAcquireContentProviderClient.close();
        if (bundleCall == null) {
            return new C٠٠٤٥("");
        }
        if (bundleCall.getInt(इईजऐ.षग़य़ख.ॺलऎऑ(इईजऐ.षग़य़ख.धढ़ऐब), -1) != 0) {
        }
    }
}