package com.tongdaxing.xchat_core.utils;

import com.tongdaxing.erban.libcommon.net.ApiResponse;
import java.util.zip.ZipEntry;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class C٠٠١١ implements Function1 {

    public final /* synthetic */ int f١٩;

    public /* synthetic */ C٠٠١١(int i) {
        this.f١٩ = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f١٩) {
            case 0:
                return Boolean.valueOf(((ZipEntry) obj).isDirectory());
            case 1:
                return ConfigUitls.refreshTuringShield$lambda$0((ApiResponse) obj);
            default:
                return ConfigUitls.refreshTuringShield$lambda$2((Throwable) obj);
        }
    }
}