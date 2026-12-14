package com.dika.mobile.room.avroom.activity;

import android.content.Intent;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.activity.AbstractC١٤٤٢;
import com.dika.mobile.room.avroom.adapter.func.RoomInviteAdapter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.BlockInfo;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_core.room.presenter.RoomInvitePresenter;
import com.tongdaxing.xchat_core.room.view.IRoomInviteView;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import io.reactivex.internal.observers.LambdaObserver;
import java.util.List;
import p٠١٨.AbstractC٢٤٤٠;
import p٠٩٩.C٢٩٥٢;
import ऱॠटऄ.ॺलऎऑ;

@CreatePresenter(RoomInvitePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: isOwner
 */
public class RoomInviteActivity extends AbstractC١٤٤٢ implements IRoomInviteView {

    public static final /* synthetic */ int f٤٣٠٢ = 0;

    public int f٤٣٠٣;

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        RoomInviteAdapter roomInviteAdapter;
        LambdaObserver lambdaObserver;
        BaseQuickAdapter baseQuickAdapter = this.f٤١٦٨;
        if (baseQuickAdapter != null && (lambdaObserver = (roomInviteAdapter = (RoomInviteAdapter) baseQuickAdapter).f٤٣٥٥) != null) {
            lambdaObserver.dispose();
            roomInviteAdapter.f٤٣٥٥ = null;
        }
        super.onDestroy();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) throws IllegalStateException, IllegalArgumentException {
        IMChatRoomMember iMChatRoomMember;
        if (m٣٩٧٤() || (iMChatRoomMember = (IMChatRoomMember) ((RoomInviteAdapter) this.f٤١٦٨).getData().get(i)) == null) {
            return;
        }
        BlockInfo blockUpMicInfo = iMChatRoomMember.getBlockUpMicInfo();
        boolean zIsOwner = AvRoomDataManager.get().isOwner(iMChatRoomMember.getAccount());
        if (blockUpMicInfo != null) {
            C٢٩٥٢.f١١٣٦٤.getClass();
            showDialogFragment(ॺलऎऑ.रझॵऋ(zIsOwner, blockUpMicInfo));
        } else {
            CoreManager.notifyClients(IRoomCoreClient.class, "onInviteUserUpMic", new Object[]{Boolean.valueOf(zIsOwner), Integer.valueOf(this.f٤٣٠٣), iMChatRoomMember.getAccount()});
            finish();
        }
    }

    public final void onRequestMemberListResult(List list) throws IllegalStateException, IllegalArgumentException {
        m٣٩٦٧(getString(R.string.invite_mic_no_people), 0, list);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٤١٥١(boolean z) {
        int size = 0;
        if (z) {
            getMvpPresenter().requestChatMemberByPage(0);
            return;
        }
        RoomInvitePresenter mvpPresenter = getMvpPresenter();
        BaseQuickAdapter baseQuickAdapter = this.f٤١٦٨;
        if (baseQuickAdapter != null && !AbstractC٢٤٤٠.m٨٣٤٨(((RoomInviteAdapter) baseQuickAdapter).getData())) {
            size = ((RoomInviteAdapter) this.f٤١٦٨).getData().size() + 1;
        }
        mvpPresenter.requestChatMemberByPage(size);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final String mo٦٤٤٠() {
        return getString(R.string.title_online);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤١() {
        getMvpPresenter().requestChatMemberByPage(0);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٢٠٧(Intent intent) {
        if (intent == null) {
            return;
        }
        this.f٤٣٠٣ = intent.getIntExtra("position", Integer.MIN_VALUE);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٦() {
        ((RoomInviteAdapter) this.f٤١٦٨).setOnItemClickListener(this);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final BaseQuickAdapter mo٦٤٤٧() {
        RoomInviteAdapter roomInviteAdapter = new RoomInviteAdapter();
        roomInviteAdapter.f٤٣٥٦ = this;
        return roomInviteAdapter;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}