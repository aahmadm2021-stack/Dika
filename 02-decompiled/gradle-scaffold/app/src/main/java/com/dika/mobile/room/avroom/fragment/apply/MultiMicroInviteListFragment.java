package com.dika.mobile.room.avroom.fragment.apply;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.room.avroom.adapter.multi.MultiRoomInviteAdapter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.BlockInfo;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.room.presenter.RoomInvitePresenter;
import com.tongdaxing.xchat_core.room.view.IRoomInviteView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٠١٨.AbstractC٢٤٤٠;
import p٠٣٧.C٢٦٣٤;
import p٠٩٩.C٢٩٥٢;
import ऱॠटऄ.ॺलऎऑ;

@CreatePresenter(RoomInvitePresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 */
public final class MultiMicroInviteListFragment extends AbstractC١٤٥٠<MultiRoomInviteAdapter, IRoomInviteView, RoomInvitePresenter> implements IRoomInviteView, BaseQuickAdapter.OnItemChildClickListener {

    public int f٤٥٠٦ = -2;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        Bundle arguments = getArguments();
        this.f٤٥٠٦ = arguments != null ? arguments.getInt("INVITE_MICRO_POSITION", -2) : -2;
    }

    public final void onInviteUserUpMicroStateChanged(IMChatRoomMember iMChatRoomMember, int i) {
        Intrinsics.checkNotNullParameter(iMChatRoomMember, "imChatRoomMember");
        MultiRoomInviteAdapter multiRoomInviteAdapter = (MultiRoomInviteAdapter) this.f٤١٨٨;
        if (multiRoomInviteAdapter != null) {
            Intrinsics.checkNotNullParameter(iMChatRoomMember, "imChatRoomMember");
            iMChatRoomMember.setTerminalTime(System.currentTimeMillis() + ((long) 20000));
            multiRoomInviteAdapter.setData(i, iMChatRoomMember);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        IMChatRoomMember iMChatRoomMember;
        if (m٤٠٠٥()) {
            return;
        }
        List<IMChatRoomMember> data = ((MultiRoomInviteAdapter) this.f٤١٨٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (iMChatRoomMember = (IMChatRoomMember) data.get(i)) == null) {
            return;
        }
        BlockInfo blockUpMicInfo = iMChatRoomMember.getBlockUpMicInfo();
        if (blockUpMicInfo != null) {
            C٢٩٥٢.f١١٣٦٤.getClass();
            showDialogFragment(ॺलऎऑ.रझॵऋ(false, blockUpMicInfo));
            return;
        }
        if (AvRoomDataManager.get().isOnMic(iMChatRoomMember.getAccount())) {
            toast(getString(R.string.user_already_on_micro));
            return;
        }
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            if (this.f٤٥٠٦ != -2 && AvRoomDataManager.get().isHaveMemberOnMultiVideoRoomMicroPosition(this.f٤٥٠٦)) {
                getMvpPresenter().notifyUserOperator(iMChatRoomMember, this.f٤٥٠٦, currentRoomInfo, i);
                return;
            }
            int iFindMultiMicroFreePosition = AvRoomDataManager.get().findMultiMicroFreePosition();
            Number numberValueOf = iFindMultiMicroFreePosition != Integer.MIN_VALUE ? Integer.valueOf(iFindMultiMicroFreePosition) : null;
            if (numberValueOf != null) {
                getMvpPresenter().notifyUserOperator(iMChatRoomMember, numberValueOf.intValue(), currentRoomInfo, i);
            } else {
                toast(getString(R.string.no_empty_mic));
            }
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        getMvpPresenter().requestChatMemberByPage(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onRequestMemberListResult(List list) {
        m٤٠١٥(getString(R.string.invite_mic_no_people), R.mipmap.a11, list);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٥() {
        IMNetEaseManager.get().subscribeChatRoomEventObservable(new C٢٦٣٤(this, 7), this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٤٣٧٥(boolean z) {
        int size = 0;
        if (z) {
            getMvpPresenter().requestChatMemberByPage(0);
            return;
        }
        RoomInvitePresenter mvpPresenter = getMvpPresenter();
        BaseQuickAdapter baseQuickAdapter = this.f٤١٨٨;
        if (baseQuickAdapter != null && !AbstractC٢٤٤٠.m٨٣٤٨(((MultiRoomInviteAdapter) baseQuickAdapter).getData())) {
            size = ((MultiRoomInviteAdapter) this.f٤١٨٨).getData().size() + 1;
        }
        mvpPresenter.requestChatMemberByPage(size);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
        ((MultiRoomInviteAdapter) this.f٤١٨٨).setOnItemChildClickListener(this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        return new MultiRoomInviteAdapter();
    }
}