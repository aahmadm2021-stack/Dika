package com.tongdaxing.xchat_core.player;

import com.tongdaxing.xchat_core.player.bean.LocalMusicInfo;
import java.util.List;
import p٠٣١.InterfaceC١٢٨٩;
import p٠٣١.InterfaceC١٢٩٣;

public final /* synthetic */ class C٠٠٠٤ implements InterfaceC١٢٨٩, InterfaceC١٢٩٣ {

    public final /* synthetic */ int f٦;

    public final /* synthetic */ PlayerCoreImpl.AnonymousClass1 f٧;

    public /* synthetic */ C٠٠٠٤(PlayerCoreImpl.AnonymousClass1 anonymousClass1, int i) {
        this.f٦ = i;
        this.f٧ = anonymousClass1;
    }

    @Override // p٠٣١.InterfaceC١٢٨٩
    public void accept(Object obj) throws Exception {
        switch (this.f٦) {
            case 0:
                this.f٧.lambda$onComplete$0((LocalMusicInfo) obj);
                break;
            default:
                this.f٧.lambda$onComplete$3((List) obj);
                break;
        }
    }

    @Override // p٠٣١.InterfaceC١٢٩٣
    public Object apply(Object obj) {
        return this.f٧.lambda$onComplete$2((List) obj);
    }
}