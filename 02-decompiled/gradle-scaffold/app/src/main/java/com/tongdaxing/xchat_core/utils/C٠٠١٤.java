package com.tongdaxing.xchat_core.utils;

import p٠٣١.InterfaceC١٢٨٩;

public final /* synthetic */ class C٠٠١٤ implements InterfaceC١٢٨٩ {

    public final /* synthetic */ int f٢٤;

    public final /* synthetic */ Object f٢٥;

    public /* synthetic */ C٠٠١٤(Object obj, int i) {
        this.f٢٤ = i;
        this.f٢٥ = obj;
    }

    @Override // p٠٣١.InterfaceC١٢٨٩
    public final void accept(Object obj) throws Exception {
        switch (this.f٢٤) {
            case 0:
                ((AsyncTaskScanMusicFile) this.f٢٥).lambda$saveLocalSongsToDb$2((Throwable) obj);
                break;
            case 1:
                ((C٠٠١١) this.f٢٥).invoke(obj);
                break;
            default:
                ((C٠٠١١) this.f٢٥).invoke(obj);
                break;
        }
    }
}