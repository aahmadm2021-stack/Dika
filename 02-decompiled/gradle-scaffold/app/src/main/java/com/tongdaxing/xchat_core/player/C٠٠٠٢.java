package com.tongdaxing.xchat_core.player;

import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import java.util.List;
import p٠٣١.InterfaceC١٢٨٩;
import p٠٣١.InterfaceC١٢٩٣;

public final /* synthetic */ class C٠٠٠٢ implements InterfaceC١٢٨٩, InterfaceC١٢٩٣ {

    public final /* synthetic */ int f٢;

    public final /* synthetic */ PlayerCoreImpl f٣;

    public /* synthetic */ C٠٠٠٢(PlayerCoreImpl playerCoreImpl, int i) {
        this.f٢ = i;
        this.f٣ = playerCoreImpl;
    }

    @Override // p٠٣١.InterfaceC١٢٨٩
    public void accept(Object obj) throws Exception {
        switch (this.f٢) {
            case 0:
                this.f٣.lambda$new$0((List) obj);
                break;
            case 1:
                this.f٣.lambda$requestLocalMusicInfos$15((List) obj);
                break;
            case 2:
            case 4:
            case 8:
            case 10:
            default:
                this.f٣.lambda$requestPlayerListLocalMusicInfos$16((List) obj);
                break;
            case 3:
                this.f٣.lambda$addMusicToPlayerList$5((List) obj);
                break;
            case 5:
                this.f٣.lambda$addMusicToPlayerList$7((List) obj);
                break;
            case 6:
                this.f٣.lambda$requestRoomModeMusicInfos$17((List) obj);
                break;
            case 7:
                this.f٣.lambda$new$2((RoomEvent) obj);
                break;
            case 9:
                this.f٣.lambda$deleteMusicFromPlayerList$11((List) obj);
                break;
            case 11:
                this.f٣.lambda$deleteMusicFromPlayerList$13((List) obj);
                break;
        }
    }

    @Override // p٠٣١.InterfaceC١٢٩٣
    public Object apply(Object obj) {
        switch (this.f٢) {
            case 2:
                return this.f٣.lambda$addMusicToPlayerList$4((Boolean) obj);
            case 4:
                return this.f٣.lambda$addMusicToPlayerList$6((List) obj);
            case 8:
                return this.f٣.lambda$deleteMusicFromPlayerList$10((Boolean) obj);
            default:
                return this.f٣.lambda$deleteMusicFromPlayerList$12((List) obj);
        }
    }
}