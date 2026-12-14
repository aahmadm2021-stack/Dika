package com.dika.mobile.ui.web.js;

import android.content.Context;
import android.webkit.JavascriptInterface;
import com.dika.mobile.room.avroom.widget.game.LudoGameView;
import com.dika.mobile.ui.wallet.activity.WalletActivity;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Self / Owner View Signals: wallet, WalletActivity
 * Domain Role Signals: isRoomOwner
 */

public final class C١٧١٥ {

    public final LudoGameView f٧٠١٣;

    public String f٧٠١٤;

    public long f٧٠١٥ = -1;

    public C١٧١٥(LudoGameView ludoGameView) {
        this.f٧٠١٣ = ludoGameView;
    }

    @JavascriptInterface
    public final String canClose() {
        return "0";
    }

    @JavascriptInterface
    public final Unit closeLudoGamePage() {
        LudoGameView ludoGameView = this.f٧٠١٣;
        if (ludoGameView == null) {
            return null;
        }
        ludoGameView.m٤٩٨٦(false);
        return Unit.ओथऱछ;
    }

    @JavascriptInterface
    public final Unit closeWin() {
        LudoGameView ludoGameView = this.f٧٠١٣;
        if (ludoGameView == null) {
            return null;
        }
        ludoGameView.m٤٩٨٦(false);
        return Unit.ओथऱछ;
    }

    @JavascriptInterface
    public final String getAppName() {
        return "Dika";
    }

    @JavascriptInterface
    public final String getGameConfig() {
        return this.f٧٠١٤;
    }

    @JavascriptInterface
    public final long getPlayRoomId() {
        long j = this.f٧٠١٥;
        if (j > 0) {
            return j;
        }
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        if (roomInfo == null) {
            return -1L;
        }
        return roomInfo.getRoomId();
    }

    @JavascriptInterface
    public final long getRoomId() {
        long j = this.f٧٠١٥;
        if (j > 0) {
            return j;
        }
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        if (roomInfo == null) {
            return -1L;
        }
        return roomInfo.getRoomId();
    }

    @JavascriptInterface
    public final long getRoomType() {
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        return ((Long) (roomInfo != null ? Integer.valueOf(roomInfo.getRoomType()) : -1L)).longValue();
    }

    @JavascriptInterface
    public final String getTicket() {
        return ((IAuthCore) CoreManager.getCore(IAuthCore.class)).getTicket();
    }

    @JavascriptInterface
    public final String getUid() {
        return String.valueOf(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid());
    }

    @JavascriptInterface
    public final boolean isRoomOwner() {
        return AvRoomDataManager.get().isRoomOwner();
    }

    @JavascriptInterface
    public final Unit openPaymentPage() {
        LudoGameView ludoGameView = this.f٧٠١٣;
        if (ludoGameView == null) {
            return null;
        }
        int i = WalletActivity.f٦٩٦٤;
        Context context = ludoGameView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        आॻख़ऱ.ईॽॺड.फ़घझओ(context, 0, 14);
        return Unit.ओथऱछ;
    }
}