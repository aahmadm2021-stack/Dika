package com.tongdaxing.xchat_core.player;

import com.tongdaxing.xchat_core.player.bean.LocalMusicInfo;
import java.util.List;
import p٠٣١.InterfaceC١٢٨٧;

public final /* synthetic */ class C٠٠٠٥ implements InterfaceC١٢٨٧ {

    public final /* synthetic */ int f٨;

    public final /* synthetic */ Object f٩;

    public /* synthetic */ C٠٠٠٥(Object obj, int i) {
        this.f٨ = i;
        this.f٩ = obj;
    }

    @Override // p٠٣١.InterfaceC١٢٨٧
    public final void run() throws Exception {
        switch (this.f٨) {
            case 0:
                PlayerDbCoreImpl.lambda$replaceAllLocalMusics$7((List) this.f٩);
                break;
            default:
                PlayerDbCoreImpl.lambda$replaceRoomModeMusic$14((LocalMusicInfo) this.f٩);
                break;
        }
    }
}