package com.tongdaxing.xchat_core.file;

import com.qiniu.android.http.ResponseInfo;
import com.qiniu.android.storage.UpCompletionHandler;
import org.json.JSONObject;

public final /* synthetic */ class C٠٧٦٥ implements UpCompletionHandler {

    public final /* synthetic */ int f٢١٢٧;

    public final /* synthetic */ String f٢١٢٨;

    public final /* synthetic */ int f٢١٢٩;

    public final /* synthetic */ FileStorageCoreImpl f٢١٣٠;

    public /* synthetic */ C٠٧٦٥(FileStorageCoreImpl fileStorageCoreImpl, String str, int i, int i2) {
        this.f٢١٢٧ = i2;
        this.f٢١٣٠ = fileStorageCoreImpl;
        this.f٢١٢٨ = str;
        this.f٢١٢٩ = i;
    }

    @Override // com.qiniu.android.storage.UpCompletionHandler
    public final void complete(String str, ResponseInfo responseInfo, JSONObject jSONObject) {
        switch (this.f٢١٢٧) {
            case 0:
                FileStorageCoreImpl.upload$lambda$4(this.f٢١٣٠, this.f٢١٢٨, this.f٢١٢٩, str, responseInfo, jSONObject);
                break;
            default:
                FileStorageCoreImpl.upload$lambda$11(this.f٢١٣٠, this.f٢١٢٨, this.f٢١٢٩, str, responseInfo, jSONObject);
                break;
        }
    }
}