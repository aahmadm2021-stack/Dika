package com.tongdaxing.xchat_core.player;

import p٠٣١.InterfaceC١٢٨٩;

public final /* synthetic */ class C٠٠٠٩ implements InterfaceC١٢٨٩ {

    public final /* synthetic */ int f١٤;

    public /* synthetic */ C٠٠٠٩(int i) {
        this.f١٤ = i;
    }

    @Override // p٠٣١.InterfaceC١٢٨٩
    public final void accept(Object obj) throws Exception {
        Throwable th = (Throwable) obj;
        switch (this.f١٤) {
            case 0:
                PlayerCoreImpl.AnonymousClass1.lambda$onComplete$1(th);
                break;
            case 1:
                PlayerCoreImpl.AnonymousClass1.lambda$onComplete$4(th);
                break;
            case 2:
                PlayerCoreImpl.lambda$addMusicToPlayerList$8(th);
                break;
            case 3:
                PlayerCoreImpl.lambda$new$1(th);
                break;
            default:
                PlayerCoreImpl.lambda$deleteMusicFromPlayerList$14(th);
                break;
        }
    }
}