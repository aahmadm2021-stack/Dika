package com.dika.mobile.model;

import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.bumptech.glide.ComponentCallbacks2C١٤٢٥;
import com.bumptech.glide.C١٤٢٣;
import com.bumptech.glide.request.C١٤٠٩;
import com.bumptech.glide.request.FutureC١٤٠٨;
import com.netease.nimlib.o.f;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.session.b.d;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.manager.play.GameRoomMusicPlayer;
import com.tongdaxing.xchat_core.manager.play.VoiceManager;
import com.tongdaxing.xchat_framework.http_image.http.RequestError;
import com.tongdaxing.xchat_framework.http_image.http.ResponseErrorListener;
import com.tongdaxing.xchat_framework.im.ping.PingNativeManger;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p٣٤٣.AbstractC٤٢٥١;
import ॽएऐल.अधबह;
import ॽएऐल.छऎएध;
import ॽएऐल.ड़ॴतॿ;
import ॽएऐल.ॿऋओह;

public final /* synthetic */ class C١٤٥٨ implements ड़ॴतॿ, f.b, ResponseErrorListener, छऎएध {

    public final /* synthetic */ int f٤٢١٧;

    public final /* synthetic */ String f٤٢١٨;

    public /* synthetic */ C١٤٥٨(String str, int i) {
        this.f٤٢١٧ = i;
        this.f٤٢١٨ = str;
    }

    public void onErrorResponse(RequestError requestError) {
        switch (this.f٤٢١٧) {
            case 2:
                GameRoomMusicPlayer.ओथऱछ(this.f٤٢١٨, requestError);
                break;
            default:
                VoiceManager.ओथऱछ(this.f٤٢١٨, requestError);
                break;
        }
    }

    public void subscribe(अधबह r2) {
        PingNativeManger.रझॵऋ(this.f٤٢١٨, r2);
    }

    public Object transform(Object obj) {
        return d.ळउॷठ(this.f٤٢١٨, (c) obj);
    }

    public void m٤٠٦٧(ॿऋओह r6) throws IllegalStateException, IllegalArgumentException {
        String str = this.f٤٢١٨;
        Intrinsics.checkNotNullParameter(str, "path");
        StringBuilder sb = new StringBuilder(str);
        if (StringsKt.इरउच(str, "https://res.dikalive.com/", true) || StringsKt.इरउच(str, "https://res.dikalive.com/", true)) {
            if (!StringsKt.इरउच(str, "?", false)) {
                sb.append("?imageslim");
            }
            sb.append("|imageView2/1/format/webp");
        }
        C١٤٢٣ r0 = ComponentCallbacks2C١٤٢٥.m٣٩٢٤(AbstractC١٢٩٥.m٣٥١٦()).ओथऱछ(File.class);
        if (C١٤٠٩.f٣٩٩٣ == null) {
            C١٤٠٩.f٣٩٩٣ = (C١٤٠٩) ((C١٤٠٩) new C١٤٠٩().m٣٧٧٩(true)).m٣٨٠٥();
        }
        com.tongdaxing.erban.libcommon.glide.ञड़ख़ॡ r1 = r0.mo٣٩١٤(C١٤٠٩.f٣٩٩٣).m٣٩١٥(sb.toString());
        r1.getClass();
        FutureC١٤٠٨ r2 = new FutureC١٤٠٨();
        r1.m٣٩٢١(r2, r2, r1, AbstractC٤٢٥١.f١٤٦٤٣);
        Intrinsics.checkNotNullExpressionValue(r2, "submit(...)");
        try {
            File file = (File) r2.get();
            if (file != null) {
                DemoCache.saveSplashPicture(file.getAbsolutePath());
            }
            r6.onSuccess(Boolean.TRUE);
        } catch (Exception e) {
            DemoCache.saveSplashPicture("");
            r6.onError(e);
        }
    }
}