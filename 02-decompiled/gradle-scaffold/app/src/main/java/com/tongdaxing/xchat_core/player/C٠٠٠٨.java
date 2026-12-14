package com.tongdaxing.xchat_core.player;

import p٠٣١.InterfaceC١٢٨٧;

public final /* synthetic */ class C٠٠٠٨ implements InterfaceC١٢٨٧ {

    public final /* synthetic */ int f١٢;

    public final /* synthetic */ long f١٣;

    public /* synthetic */ C٠٠٠٨(long j, int i) {
        this.f١٢ = i;
        this.f١٣ = j;
    }

    @Override // p٠٣١.InterfaceC١٢٨٧
    public final void run() throws Exception {
        switch (this.f١٢) {
            case 0:
                PlayerDbCoreImpl.lambda$addToPlayerList$1(this.f١٣);
                break;
            default:
                PlayerDbCoreImpl.lambda$deleteFromPlayerList$4(this.f١٣);
                break;
        }
    }
}