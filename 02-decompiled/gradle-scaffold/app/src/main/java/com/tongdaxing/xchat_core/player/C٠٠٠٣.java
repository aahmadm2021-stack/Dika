package com.tongdaxing.xchat_core.player;

import com.tongdaxing.xchat_core.player.bean.LocalMusicInfo;
import io.realm.Realm;
import java.util.List;

public final /* synthetic */ class C٠٠٠٣ implements Realm.Transaction {

    public final /* synthetic */ int f٤;

    public final /* synthetic */ Object f٥;

    public /* synthetic */ C٠٠٠٣(Object obj, int i) {
        this.f٤ = i;
        this.f٥ = obj;
    }

    @Override // io.realm.Realm.Transaction
    public final void execute(Realm realm) {
        switch (this.f٤) {
            case 0:
                PlayerDbCoreImpl.lambda$replaceAllLocalMusics$6((List) this.f٥, realm);
                break;
            default:
                realm.insertOrUpdate((LocalMusicInfo) this.f٥);
                break;
        }
    }
}