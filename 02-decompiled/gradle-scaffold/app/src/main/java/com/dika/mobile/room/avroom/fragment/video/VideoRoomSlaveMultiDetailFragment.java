package com.dika.mobile.room.avroom.fragment.video;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.media.session.AbstractC٠٠٠٠;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.C٠٣٧٠;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC٠٦٤٧;
import androidx.lifecycle.AbstractC٠٧٢٣;
import androidx.lifecycle.InterfaceC٠٧٢٠;
import androidx.work.impl.model.C١٠٥٨;
import com.blankj.utilcode.util.C١٣٠٧;
import com.dika.mobile.base.fragment.AbstractC١٤٤٦;
import com.dika.mobile.room.RoomFrameActivity;
import com.dika.mobile.room.avroom.activity.AudioRoomBlackListActivity;
import com.dika.mobile.room.avroom.activity.RoomSettingsActivity;
import com.dika.mobile.room.avroom.activity.RoomSettingsByAudienceActivity;
import com.dika.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog;
import com.dika.mobile.room.avroom.dialog.multi.MultiUserInfoDialog;
import com.dika.mobile.room.avroom.widget.bottom.VideoSlaveBottomView;
import com.dika.mobile.room.avroom.widget.dialog.C١٥٣٤;
import com.dika.mobile.room.avroom.widget.enter.ComingMsgView;
import com.dika.mobile.room.avroom.widget.game.LudoGameFloatView;
import com.dika.mobile.room.avroom.widget.game.LudoGameView;
import com.dika.mobile.room.avroom.widget.gift.GiftLazyView;
import com.dika.mobile.room.avroom.widget.level.RoomLevelTaskFloatView;
import com.dika.mobile.room.avroom.widget.link.MicroUserInfoView;
import com.dika.mobile.room.avroom.widget.lucky.LuckyPoundView;
import com.dika.mobile.room.avroom.widget.micro.AbstractC١٥٦٩;
import com.dika.mobile.room.avroom.widget.micro.VideoMultiMicroView;
import com.dika.mobile.room.avroom.widget.micro.VideoRoomPipView;
import com.dika.mobile.room.avroom.widget.msg.InputMsgView;
import com.dika.mobile.room.avroom.widget.msg.MessageOperationView;
import com.dika.mobile.room.avroom.widget.msg.MessageView;
import com.dika.mobile.room.avroom.widget.online.VideoOnlineMembersView;
import com.dika.mobile.room.avroom.widget.redpackage.LuckyBagFloatView;
import com.dika.mobile.room.avroom.widget.room.RoomBannerViewPager;
import com.dika.mobile.room.avroom.widget.room.RoomMissionUpdateView;
import com.dika.mobile.room.avroom.widget.room.VideoLiveTaskFloatView;
import com.dika.mobile.room.avroom.widget.turntable.TurntableFloatView;
import com.dika.mobile.room.gift.widget.GiftPagerSelector;
import com.dika.mobile.room.model.C١٦٢٧;
import com.dika.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.dika.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.dika.mobile.ui.me.setting.activity.FeedbackActivity;
import com.dika.mobile.ui.me.shopping.activity.DressUpMallActivity;
import com.google.android.gms.auth.api.signin.internal.C١٨١٤;
import com.google.firebase.AbstractC٢٣٣٩;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.library_utils.log.LogUtil;
import com.juxiao.screen.ConstraintRootView;
import com.tongdaxing.erban.databinding.FragmentVideoSlaveMultiRoomDetailBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.BlockInfo;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.biunique.IVideoCall;
import com.tongdaxing.xchat_core.bean.room.pk.ContributeInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_core.room.attention.IRoomAttentionClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.JavaUtil;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.पखऊय;
import kotlinx.coroutines.मळझॵ;
import p٠١٨.AbstractC٢٤٤٠;
import p٠٨٥.C٢٨٥٢;
import p٢١١.C٣٥٠٩;
import p٢١٧.C٣٥٢٦;
import p٢١٧.C٣٥٣١;
import p٢١٧.InterfaceC٣٥٢٨;
import p٢١٧.InterfaceC٣٥٣٣;
import p٢٤٦.AbstractC٣٧١٥;
import p٢٥٧.AbstractC٣٧٤٧;
import p٢٨٤.AbstractC٣٨٦٨;
import p٣١٩.C٤١٤٤;
import p٣٣٨.InterfaceC٤٢٣٤;
import णॹऊक.ॽॴऄऌ;

@CreatePresenter(VideoRoomDetailPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Co-Host / Slave
 * Detected Roles: Self / Owner View, Video Live Room (Camera / Stream), Room Slave / Co-Host / Audience Perspective
 * Self / Owner View Signals: isOwner
 * Domain Role Signals: MultiMicroApplySettingsDialog, micPosition, isRoomOwner, isAnchor
 * Key Role Branches:
 *   - L666 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner(iMChatRoomMember.getLongAccount())) {
 *   - L751 [Self vs Other]: if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) {
 *   - L760 [Self vs Other]: if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) {
 *   - L767 [Self vs Other]: if (!((Boolean) C١٠٥٨.m٣٠٥٤(Boolean.FALSE, "multi_room_guest_tip")).booleanValue() && AvRoomData
 *   - L771 [Host / Master / Slave]: if (!(currentUserInfo == null ? false : currentUserInfo.isAnchor())) {
 */
public class VideoRoomSlaveMultiDetailFragment extends AbstractC١٥٠٤ implements InterfaceC٣٥٣٣, InterfaceC٣٥٢٨, InterfaceC٤٢٣٤ {

    public FragmentVideoSlaveMultiRoomDetailBinding f٤٦٥٧;

    public AbstractC١٤٤٦ f٤٦٥٨;

    public मळझॵ f٤٦٥٩;

    public int f٤٦٦٠;

    public boolean f٤٦٦١;

    public int f٤٦٦٢;

    public C٤١٤٤ f٤٦٦٣;

    public top.zibin.luban.io.ओथऱछ f٤٦٦٤;

    @Override // p٢٥٧.AbstractC٣٧٤٧, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBindingInflate = FragmentVideoSlaveMultiRoomDetailBinding.inflate(layoutInflater, viewGroup, false);
        this.f٤٦٥٧ = fragmentVideoSlaveMultiRoomDetailBindingInflate;
        if (fragmentVideoSlaveMultiRoomDetailBindingInflate == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        ConstraintRootView root = fragmentVideoSlaveMultiRoomDetailBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void initiate() throws IllegalStateException {
        super.initiate();
        this.f٤٦٦٠ = AbstractC٢٤٤٠.m٨٣٣٩(requireContext(), 8.0f);
        this.f٤٦٦٢ = getResources().getDisplayMetrics().widthPixels;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        top.zibin.luban.io.ओथऱछ r3 = new top.zibin.luban.io.ओथऱछ(contextRequireContext, fragmentVideoSlaveMultiRoomDetailBinding.rlScreenClear);
        this.f٤٦٦٤ = r3;
        com.juxiao.screen.षग़य़ख r4 = (com.juxiao.screen.षग़य़ख) r3.ॿशऔठ;
        if (r4 != null) {
            r4.setClearSide(1);
        }
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding2 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r3.ञड़ख़ॡ((View[]) Arrays.copyOf(new View[]{fragmentVideoSlaveMultiRoomDetailBinding2.bottomView, fragmentVideoSlaveMultiRoomDetailBinding2.mivInfo, fragmentVideoSlaveMultiRoomDetailBinding2.onlineView, fragmentVideoSlaveMultiRoomDetailBinding2.tvContributeNum, fragmentVideoSlaveMultiRoomDetailBinding2.icRoomYouxi, fragmentVideoSlaveMultiRoomDetailBinding2.icRoomBanner, fragmentVideoSlaveMultiRoomDetailBinding2.messageView, fragmentVideoSlaveMultiRoomDetailBinding2.tvHour, fragmentVideoSlaveMultiRoomDetailBinding2.clearScreenView, fragmentVideoSlaveMultiRoomDetailBinding2.ivMission, mo١٠٧٥١(), mo١٠٧٠٠(), mo١٠٧٢٧()}, 13));
        r3.ॺटॸऎ = new C١٨١٤(this, 19);
    }

    @CoreEvent(coreClientClass = IRoomAttentionClient.class)
    public final void onAttentionRoom(boolean z) {
        mo٤٨٤٨().setAttention(z);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        मळझॵ r0 = this.f٤٦٥٩;
        if (r0 != null) {
            r0.cancel((CancellationException) null);
        }
        this.f٤٦٥٩ = null;
        top.zibin.luban.io.ओथऱछ r1 = this.f٤٦٦٤;
        if (r1 != null) {
            r1.इॡॵग();
            this.f٤٦٦٤ = null;
        }
        m٤٧٦٢();
        getDialogManager().षग़य़ख();
        super.onDestroyView();
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void onResume() {
        super.onResume();
        if (this.f٤٦٦١) {
            FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
            if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
                Intrinsics.थछबॼ("mBinding");
                throw null;
            }
            fragmentVideoSlaveMultiRoomDetailBinding.microContainer.m٥١٩٨();
        } else {
            this.f٤٦٦١ = true;
        }
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding2 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding2 != null) {
            fragmentVideoSlaveMultiRoomDetailBinding2.musicPlay.m٤١٣٦();
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤, p٢٥٧.AbstractC٣٧٤٧
    public final void onSetListener() {
        super.onSetListener();
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding != null) {
            fragmentVideoSlaveMultiRoomDetailBinding.icRoomSendGift.setOnClickListener(new C١٤٨٨(this, 3));
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public final void onShowGiftSelector() {
        m١٠٧٣٥();
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final RoomMissionUpdateView mo١٠٦٦٣() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RoomMissionUpdateView roomMissionUpdateView = fragmentVideoSlaveMultiRoomDetailBinding.roomMissionView;
        Intrinsics.checkNotNullExpressionValue(roomMissionUpdateView, "roomMissionView");
        return roomMissionUpdateView;
    }

    public final void m٤٧٦٢() {
        AbstractC١٤٤٦ r0 = this.f٤٦٥٨;
        if (r0 != null) {
            Intrinsics.ञड़ख़ॡ(r0);
            r0.dismiss();
            this.f٤٦٥٨ = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.avroom.other.InterfaceC١٥١٥
    public final void mo٤٨٦٤(int i) {
        if (AvRoomDataManager.get().isRoomAdmin()) {
            m٤٨٠٩(i, false);
        } else {
            toast(getString(AvRoomDataManager.get().isOwnerOnMic() ? R.string.can_not_up_lock_mic : R.string.mic_has_locked));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.avroom.other.InterfaceC١٥١٥
    public final void mo٤٨٦٥(int i) {
        if (AvRoomDataManager.get().isRoomAdmin()) {
            m٤٨٠٩(i, true);
            return;
        }
        AbstractMvpPresenter mvpPresenter = getMvpPresenter();
        Intrinsics.ञड़ख़ॡ(mvpPresenter);
        ((VideoRoomDetailPresenter) mvpPresenter).f٦٠٣٤.getClass();
        RoomInfo roomInfo = C١٦٢٧.m٥٥٩٥();
        if (!(roomInfo == null ? false : roomInfo.isFreeMicroState())) {
            if (AvRoomDataManager.get().isOwnerOnMic()) {
                toast(getString(R.string.non_free_can_not_move_mic));
                return;
            } else {
                ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٦٥٠(true);
                return;
            }
        }
        ((VideoRoomDetailPresenter) getMvpPresenter()).getClass();
        RoomQueueInfo roomQueueInfo = BaseRoomDetailPresenter.m٥٦٢٠(i);
        if (getMvpPresenter() == null || roomQueueInfo == null || roomQueueInfo.mRoomMicInfo == null || roomQueueInfo.mChatRoomMember != null) {
            return;
        }
        ((VideoRoomDetailPresenter) getMvpPresenter()).f٦٠٣٤.getClass();
        RoomInfo roomInfo2 = C١٦٢٧.m٥٥٩٥();
        if (AvRoomDataManager.get().isOwnerOnMic()) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.move_to_mic), new C١٤٩٥(i, this, roomInfo2)));
            getDialogManager().रझॵऋ(getString(R.string.la), arrayList);
        } else {
            int roomType = roomInfo2 != null ? roomInfo2.getRoomType() : 0;
            long roomId = roomInfo2 != null ? roomInfo2.getRoomId() : 0L;
            StringBuilder sb = AbstractC٠٠٠٠.m٦(i, "do checkHasUpCurrentMicro -- micPosition : ", roomType, " ; isInviteUpMic : false ; roomType : ", " ; roomId : ");
            sb.append(roomId);
            LogUtil.i("room_log ---> IM", sb.toString());
            ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٦٥٦(i, false);
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final RoomLevelTaskFloatView mo١٠٦٧٠() {
        return null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final /* bridge */ /* synthetic */ VideoLiveTaskFloatView mo١٠٦٧٢() {
        return null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final AbstractC٣٧١٥ mo١٠٦٧٣() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        VideoSlaveBottomView videoSlaveBottomView = fragmentVideoSlaveMultiRoomDetailBinding.bottomView;
        Intrinsics.checkNotNullExpressionValue(videoSlaveBottomView, "bottomView");
        return videoSlaveBottomView;
    }

    public final void m٤٧٦٨(int i, String str) {
        C٢٨٥٢ r0 = new C٢٨٥٢();
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r0.m٩٢١٢(fragmentVideoSlaveMultiRoomDetailBinding.rlScreenClear);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding2 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r0.m٩٢١٣(fragmentVideoSlaveMultiRoomDetailBinding2.microContainer.getId()).f١١١٠٧.f١١٠٢١ = str;
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding3 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding3 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r0.m٩٢١٣(fragmentVideoSlaveMultiRoomDetailBinding3.microContainer.getId()).f١١١٠٧.f١١٠٢٢ = i;
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding4 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding4 != null) {
            r0.m٩٢١١(fragmentVideoSlaveMultiRoomDetailBinding4.rlScreenClear);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final ComingMsgView mo١٠٦٧٤() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding != null) {
            return fragmentVideoSlaveMultiRoomDetailBinding.cmvMsg;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٧٧() {
        super.mo١٠٦٧٧();
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoSlaveMultiRoomDetailBinding.microContainer.m٥١٩٨();
        RoomQueueInfo roomQueueMemberInfoMyself = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
        if ((roomQueueMemberInfoMyself != null ? roomQueueMemberInfoMyself.mRoomMicInfo : null) == null || roomQueueMemberInfoMyself.mChatRoomMember == null) {
            return;
        }
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٨٣(roomQueueMemberInfoMyself.mRoomMicInfo.getPosition(), true);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final GiftLazyView mo١٠٦٧٨() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        GiftLazyView giftLazyView = fragmentVideoSlaveMultiRoomDetailBinding.giftView;
        Intrinsics.checkNotNullExpressionValue(giftLazyView, "giftView");
        return giftLazyView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٨١(RoomFunctionBean roomFunctionBean) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(roomFunctionBean, "bean");
        RoomFunctionEnum functionType = roomFunctionBean.getFunctionType();
        switch (functionType == null ? -1 : AbstractC١٤٩٧.f٤٦٩٣[functionType.ordinal()]) {
            case 1:
                MultiMicroApplySettingsDialog.f٤٤٢٥.getClass();
                showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) new MultiMicroApplySettingsDialog());
                return;
            case 2:
                if (AvRoomDataManager.get().isRoomAdmin()) {
                    if (!AvRoomDataManager.get().isOwnerOnMic()) {
                        C١٣٠٧.m٣٥٤١(getString(R.string.play_music_hint_need_on_mic), new Object[0]);
                        return;
                    }
                    FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
                    if (fragmentVideoSlaveMultiRoomDetailBinding != null) {
                        fragmentVideoSlaveMultiRoomDetailBinding.musicPlay.m٤١٣٣();
                        return;
                    } else {
                        Intrinsics.थछबॼ("mBinding");
                        throw null;
                    }
                }
                return;
            case 3:
                RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                if (currentRoomInfo != null) {
                    if ((currentRoomInfo.isClosedPublicChatSwitch() ? currentRoomInfo : null) != null) {
                        C١٣٠٧.m٣٥٤١(getString(R.string.public_screen_room_turned_off), new Object[0]);
                        return;
                    }
                }
                BlockInfo blockPublicChatInfo = AvRoomDataManager.get().getBlockPublicChatInfo();
                if (blockPublicChatInfo != null) {
                    mo١٠٧٦٦(blockPublicChatInfo);
                    return;
                } else {
                    m١٠٦٨٥();
                    return;
                }
            case 4:
                if (roomFunctionBean.getImgRes() == R.mipmap.a50) {
                    return;
                }
                FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding2 = this.f٤٦٥٧;
                if (fragmentVideoSlaveMultiRoomDetailBinding2 == null) {
                    Intrinsics.थछबॼ("mBinding");
                    throw null;
                }
                fragmentVideoSlaveMultiRoomDetailBinding2.microContainer.getClass();
                RtcEngineManager.get().switchCamera();
                return;
            case 5:
                mo١٠٦٩٣();
                return;
            case 6:
                m١٠٦٧٦();
                return;
            case 7:
                m٤٨٠٤();
                return;
            case 8:
                if (AvRoomDataManager.get().isRoomAdmin()) {
                    णॵझऒ.षग़य़ख r7 = RoomSettingsActivity.f٤٣٢٧;
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    r7.getClass();
                    णॵझऒ.षग़य़ख.थछबॼ(contextRequireContext);
                    return;
                }
                FirebaseStatisticManager.onFirebaseEvent("click_room_setting");
                ऱॠटऄ.ॺलऎऑ r8 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                r8.getClass();
                ऱॠटऄ.ॺलऎऑ.ळउॷठ(contextRequireContext2);
                return;
            case 9:
                int i = AudioRoomBlackListActivity.f٤٢٨٥;
                Context context = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context, "mContext");
                kotlin.reflect.फ़घझओ.थणतख़(context);
                return;
            case 10:
                m١٠٧٢٣("");
                return;
            case 11:
                C٣٥٠٩ r9 = FeedbackActivity.f٦٥٠٣;
                Context contextRequireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                r9.getClass();
                C٣٥٠٩.m١٠٢٩٣(contextRequireContext3);
                return;
            case 12:
                int i2 = DressUpMallActivity.f٦٥٢٧;
                Context context2 = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context2, "mContext");
                नखऴॴ.ञठऐॻ(context2);
                if (DemoCache.readHasClickRoomMall()) {
                    return;
                }
                DemoCache.clickRoomMall();
                mo١٠٦٧٣().mo١٠٦٠١();
                return;
            default:
                return;
        }
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤, p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٨٢(long j, String str) {
        Intrinsics.checkNotNullParameter(str, "avater");
        GiftPagerSelector giftPagerSelector = mo١٠٧٣٠();
        kotlin.reflect.ऴइवम[] r1 = GiftPagerSelector.f٥٩٢٠;
        giftPagerSelector.m٥٥٦٧(j, str, null);
        mo١٠٧٣٠().m٥٥٧٩(this);
        mo١٠٧٣٠().m٥٥٦٥();
    }

    @Override // p٣٣٨.InterfaceC٤٢٣٤
    public final void mo١١٤٠٠(IMChatRoomMember iMChatRoomMember, int i) {
        Intrinsics.checkNotNullParameter(iMChatRoomMember, "imChatRoomMember");
        ((VideoRoomDetailPresenter) getMvpPresenter()).getClass();
        RoomQueueInfo roomQueueInfo = BaseRoomDetailPresenter.m٥٦٢٠(i);
        if ((roomQueueInfo != null ? roomQueueInfo.mChatRoomMember : null) != null && roomQueueInfo.mRoomMicInfo != null && getMvpPresenter() != null) {
            ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٦٧٥(i, roomQueueInfo.mRoomMicInfo.isMicMute());
            return;
        }
        LogUtil.d(((com.tongdaxing.erban.libcommon.base.ञड़ख़ॡ) this).TAG, "operatorMicroMuteState : microPosition : " + i + " ; roomQueueInfo == null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٨٤() {
        C٢٨٥٢ r0 = new C٢٨٥٢();
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r0.m٩٢١٢(fragmentVideoSlaveMultiRoomDetailBinding.rlScreenClear);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding2 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r0.m٩٢١٥(fragmentVideoSlaveMultiRoomDetailBinding2.rlScreenClear.getId(), AbstractC٢٤٤٠.m٨٣٤٥(requireContext()));
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding3 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding3 != null) {
            r0.m٩٢١١(fragmentVideoSlaveMultiRoomDetailBinding3.rlScreenClear);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final DrawableTextView mo٤٨٣٨() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding != null) {
            return fragmentVideoSlaveMultiRoomDetailBinding.tvHour;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final DrawableTextView mo١٠٦٩٠() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        DrawableTextView drawableTextView = fragmentVideoSlaveMultiRoomDetailBinding.tvTopTime;
        Intrinsics.checkNotNullExpressionValue(drawableTextView, "tvTopTime");
        return drawableTextView;
    }

    @Override // p٢١٧.InterfaceC٣٥٣٣
    public final void mo١٠٣٥٢() {
        FirebaseStatisticManager.onFirebaseEvent("multi_video_room_apply_video_mic");
        BlockInfo blockUpMicInfo = AvRoomDataManager.get().getBlockUpMicInfo();
        if (blockUpMicInfo != null) {
            mo١٠٧٦٦(blockUpMicInfo);
        } else {
            ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٦٩٥(true);
        }
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final RecycledImageView mo٤٨٣٩() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RecycledImageView recycledImageView = fragmentVideoSlaveMultiRoomDetailBinding.ivClose;
        Intrinsics.checkNotNullExpressionValue(recycledImageView, "ivClose");
        return recycledImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٩٤() throws IllegalStateException {
        super.mo١٠٦٩٤();
        m١٠٦٩٥();
        m٤٧٩٣();
        मळझॵ r0 = this.f٤٦٥٩;
        if (r0 != null) {
            r0.cancel((CancellationException) null);
        }
        InterfaceC٠٧٢٠ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.f٤٦٥٩ = पखऊय.ॿऋओह(AbstractC٠٧٢٣.m٢٢١٤(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new VideoRoomSlaveMultiDetailFragment$delayRestoreMultiVideoRoomContentAfterPip$1(this, null), 3);
    }

    @Override // p٣٣٨.InterfaceC٤٢٣٤
    public final void mo١١٤٠٢(long j, String str) {
        Intrinsics.checkNotNullParameter(str, "avater");
        mo١٠٦٨٢(j, str);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LudoGameFloatView mo١٠٧٠٠() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LudoGameFloatView ludoGameFloatView = fragmentVideoSlaveMultiRoomDetailBinding.ludoGame;
        Intrinsics.checkNotNullExpressionValue(ludoGameFloatView, "ludoGame");
        return ludoGameFloatView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.room.avroom.dialog.multi.MultiUserInfoDialog, java.lang.Object] */
    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤, com.dika.mobile.room.avroom.other.InterfaceC١٥١٥
    public final void mo٤٨٦٩(IMChatRoomMember iMChatRoomMember, int i) {
        ((VideoRoomDetailPresenter) getMvpPresenter()).f٦٠٣٤.getClass();
        if (C١٦٢٧.m٥٥٩٥() == null || getMvpPresenter() == null) {
            return;
        }
        ((VideoRoomDetailPresenter) getMvpPresenter()).getClass();
        RoomQueueInfo roomQueueInfo = BaseRoomDetailPresenter.m٥٦٢٠(i);
        Intrinsics.ञड़ख़ॡ(roomQueueInfo);
        RoomMicInfo roomMicInfo = roomQueueInfo.mRoomMicInfo;
        if (iMChatRoomMember == null && i == -1) {
            ((VideoRoomDetailPresenter) getMvpPresenter()).getClass();
            iMChatRoomMember = AvRoomDataManager.get().getRoomOwnerDefaultMemberInfo();
            Intrinsics.ञड़ख़ॡ(iMChatRoomMember);
            iMChatRoomMember.setDefaultInfo(true);
        }
        if (iMChatRoomMember == null || roomMicInfo == null) {
            return;
        }
        AbstractMvpPresenter mvpPresenter = getMvpPresenter();
        Intrinsics.ञड़ख़ॡ(mvpPresenter);
        if (((VideoRoomDetailPresenter) mvpPresenter).isMyself(iMChatRoomMember.getAccount())) {
            mo١٠٧٥٢();
            return;
        }
        ((VideoRoomDetailPresenter) getMvpPresenter()).getClass();
        if (!BaseRoomDetailPresenter.m٥٦٤٦()) {
            m١٠٧٠٣(iMChatRoomMember.getLongAccount());
            return;
        }
        if (AvRoomDataManager.get().isRoomOwner(iMChatRoomMember.getLongAccount())) { // [ROLE: Host / Master / Slave]
            m١٠٧٠٣(iMChatRoomMember.getLongAccount());
            return;
        }
        MultiUserInfoDialog.f٤٤٨٣.getClass();
        ?? r4 = C٣٥٠٩.m١٠٢٩٥(iMChatRoomMember, i);
        r4.f٤٤٨٤.षग़य़ख((Object) r4, MultiUserInfoDialog.f٤٤٨٢[0], this);
        showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) r4);
    }

    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧١٣() {
        m٤٧٦٢();
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤, p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٠٤(RoomInfo roomInfo) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        super.mo١٠٧٠٤(roomInfo);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoSlaveMultiRoomDetailBinding.clearScreenView.m٤٩٦٢();
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding2 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoSlaveMultiRoomDetailBinding2.microContainer.m٥٢٠٦(roomInfo.getSeats());
        mo٥٧٣٣(new RoomMicroApplyInfo());
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final RecycledImageView mo٤٨٤٥() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RecycledImageView recycledImageView = fragmentVideoSlaveMultiRoomDetailBinding.ivMission;
        Intrinsics.checkNotNullExpressionValue(recycledImageView, "ivMission");
        return recycledImageView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final RoomBannerViewPager mo١٠٧٠٨() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RoomBannerViewPager roomBannerViewPager = fragmentVideoSlaveMultiRoomDetailBinding.icRoomBanner;
        Intrinsics.checkNotNullExpressionValue(roomBannerViewPager, "icRoomBanner");
        return roomBannerViewPager;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final DrawableTextView mo٤٨٤٦() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding != null) {
            return fragmentVideoSlaveMultiRoomDetailBinding.tvContributeNum;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // p٣٣٨.InterfaceC٤٢٣٤
    public final void mo١١٤٠٣(IMChatRoomMember iMChatRoomMember, int i) {
        RoomInfo roomInfo;
        Intrinsics.checkNotNullParameter(iMChatRoomMember, "imChatRoomMember");
        if (!AvRoomDataManager.get().isOnMic(JavaUtil.str2long(iMChatRoomMember.getAccount())) || (roomInfo = AvRoomDataManager.get().getRoomInfo()) == null) {
            return;
        }
        IMNetEaseManager.get().kickMicroPhoneBySdk(i, JavaUtil.str2long(iMChatRoomMember.getAccount()), roomInfo.getRoomId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤, p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧١٠(RoomEvent roomEvent) {
        Intrinsics.checkNotNullParameter(roomEvent, "roomEvent");
        if (getMvpPresenter() != null) {
            int event = roomEvent.getEvent();
            if (event == 4 || event == 6) {
                if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) { // [ROLE: Self vs Other]
                    AvRoomDataManager.get().setApplyMicroInMultiVideoRoom(false);
                    m٤٧٦٢();
                    IVideoCall core = CoreManager.getCore(IVideoCall.class);
                    if (core != null) {
                        core.stopAndHideMatch();
                    }
                }
            } else if (event == 9) {
                if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) { // [ROLE: Self vs Other]
                    m٤٧٦٢();
                    IVideoCall core2 = CoreManager.getCore(IVideoCall.class);
                    if (core2 != null) {
                        core2.stopAndHideMatch();
                    }
                }
                if (!((Boolean) C١٠٥٨.m٣٠٥٤(Boolean.FALSE, "multi_room_guest_tip")).booleanValue() && AvRoomDataManager.get().isOwner(roomEvent.getAccount()) && !roomEvent.getSwitchMicroPosState()) {
                    AbstractMvpPresenter mvpPresenter = getMvpPresenter();
                    Intrinsics.ञड़ख़ॡ(mvpPresenter);
                    UserInfo currentUserInfo = ((VideoRoomDetailPresenter) mvpPresenter).getCurrentUserInfo();
                    if (!(currentUserInfo == null ? false : currentUserInfo.isAnchor())) { // [ROLE: Host / Master / Slave]
                        getDialogManager().ॺटॸऎ(getString(R.string.tip_tips), getString(R.string.multi_guest_up_micro_tips), false, new C٠٣٧٠(6));
                    }
                }
            } else if (event == 41) {
                RoomQueueInfo roomQueueMemberInfoMyself = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
                if ((roomQueueMemberInfoMyself != null ? roomQueueMemberInfoMyself.mRoomMicInfo : null) == null || roomQueueMemberInfoMyself.mChatRoomMember == null) {
                    AvRoomDataManager.get().setApplyMicroInMultiVideoRoom(false);
                }
            } else if (event == 109) {
                C٣٥٣١.f١٢٨٤٨.getClass();
                C٣٥٣١ r0 = new C٣٥٣١();
                r0.f١٢٨٥١.षग़य़ख(r0, C٣٥٣١.f١٢٨٤٧[0], this);
                showDialogFragment(r0);
            } else if (event == 119) {
                LogUtil.i("room_log ---> IM", "下麦 --VIDEO_ROOM_SWITCH_BACKGROUND_TIMEOUT -- 用户切换到后台超过两分钟导致的下麦处理。");
                m٤٨٠٤();
            } else if (event != 11) {
                if (event != 12) {
                    if (event == 111) {
                        mo٥٧٣٣(new RoomMicroApplyInfo());
                        AvRoomDataManager.get().setApplyMicroInMultiVideoRoom(false);
                        m٤٧٦٢();
                    } else if (event != 112) {
                        switch (event) {
                            case 54:
                                boolean zIsLianMicroAgree = roomEvent.isLianMicroAgree();
                                String reason_msg = roomEvent.getReason_msg();
                                AvRoomDataManager.get().setApplyMicroInMultiVideoRoom(zIsLianMicroAgree);
                                if (!zIsLianMicroAgree) {
                                    m٤٧٦٢();
                                }
                                mo٥٧٣٣(roomEvent.getRoomMicroApplyInfo());
                                toast(reason_msg);
                                break;
                            case 55:
                            case 56:
                            case 57:
                                mo٥٧٣٣(roomEvent.getRoomMicroApplyInfo());
                                break;
                        }
                    } else {
                        toast(getString(R.string.room_owner_forbid_user_mic_tip));
                    }
                } else if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) {
                    mo٥٧٣٣(new RoomMicroApplyInfo());
                    CoreManager.notifyClients(IRoomCoreClient.class, "onHideMicroApplyDialog", new Object[0]);
                }
            } else if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) {
                mo٥٧٣٣(new RoomMicroApplyInfo());
                m٤٧٦٢();
            }
        }
        super.mo١٠٧١٠(roomEvent);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final TurntableFloatView mo١٠٧١١() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        TurntableFloatView turntableFloatView = fragmentVideoSlaveMultiRoomDetailBinding.turntable;
        Intrinsics.checkNotNullExpressionValue(turntableFloatView, "turntable");
        return turntableFloatView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧١٤() {
        if (AvRoomDataManager.get().isRoomAdmin()) {
            FirebaseStatisticManager.onFirebaseEvent("room_click_linkmic");
            ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٦٦٨();
            C٣٥٢٦.f١٢٨٣٧.getClass();
            C٣٥٢٦ r0 = C٣٥٠٩.m١٠٢٩٦(0, -2);
            r0.f١٢٨٤١.षग़य़ख(r0, C٣٥٢٦.f١٢٨٣٨[0], this);
            showDialogFragment(r0);
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent("multi_video_room_click_linkmic");
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        if (roomInfo == null) {
            return;
        }
        if (AvRoomDataManager.get().isOwnerOnMic()) {
            toast(R.string.connecting_live);
            return;
        }
        if (!roomInfo.isFreeMicroState()) {
            ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٦٥٠(true);
        } else if (AvRoomDataManager.get().findMultiMicroFreePosition() == Integer.MIN_VALUE) {
            toast(getString(R.string.no_empty_mic));
        } else {
            toast(getString(R.string.current_free_mic_mode));
        }
    }

    public final void m٤٧٩٣() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveMultiRoomDetailBinding.ivRoomBg);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding2 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveMultiRoomDetailBinding2.spaceTop);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding3 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding3 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveMultiRoomDetailBinding3.icRoomSendGift);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding4 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding4 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveMultiRoomDetailBinding4.mivInfo);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding5 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding5 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveMultiRoomDetailBinding5.onlineView);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding6 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding6 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveMultiRoomDetailBinding6.ivClose);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding7 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding7 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveMultiRoomDetailBinding7.tvContributeNum);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding8 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding8 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveMultiRoomDetailBinding8.tvHour);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding9 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding9 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveMultiRoomDetailBinding9.ivMission);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding10 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding10 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveMultiRoomDetailBinding10.cmvMsg);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding11 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding11 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveMultiRoomDetailBinding11.giftView);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding12 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding12 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveMultiRoomDetailBinding12.luckyBagBanner);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding13 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding13 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveMultiRoomDetailBinding13.svgaLuckyGiftFullTip);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding14 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding14 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveMultiRoomDetailBinding14.luckyPoundBanner);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding15 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding15 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveMultiRoomDetailBinding15.gameFullTip);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding16 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding16 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveMultiRoomDetailBinding16.lgLuckyView);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding17 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding17 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveMultiRoomDetailBinding17.musicPlay);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding18 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding18 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveMultiRoomDetailBinding18.clearScreenView);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding19 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding19 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveMultiRoomDetailBinding19.icRoomYouxi);
        m٤٧٦٨(0, "3:4");
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding20 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding20 != null) {
            fragmentVideoSlaveMultiRoomDetailBinding20.microContainer.setPipMode(true);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final MicroUserInfoView mo٤٨٤٨() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MicroUserInfoView microUserInfoView = fragmentVideoSlaveMultiRoomDetailBinding.mivInfo;
        Intrinsics.checkNotNullExpressionValue(microUserInfoView, "mivInfo");
        return microUserInfoView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean m٤٧٩٥() {
        FirebaseStatisticManager.onFirebaseEvent("room_minimize_trigger_click");
        Object activity = getActivity();
        RoomFrameActivity roomFrameActivity = activity instanceof RoomFrameActivity ? (RoomFrameActivity) activity : null;
        if (roomFrameActivity == null || !roomFrameActivity.m٤١١٠()) {
            return false;
        }
        if (!roomFrameActivity.m٤١٠٨()) {
            return roomFrameActivity.m٤٠٩٩(false);
        }
        मळझॵ r3 = this.f٤٦٥٩;
        if (r3 != null) {
            r3.cancel((CancellationException) null);
        }
        this.f٤٦٥٩ = null;
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        VideoRoomPipView videoRoomPipView = fragmentVideoSlaveMultiRoomDetailBinding.layoutVideoPip;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = videoRoomPipView.animate();
        if (viewPropertyAnimatorAnimate != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        videoRoomPipView.setAlpha(1.0f);
        videoRoomPipView.m٥٢٠٨();
        videoRoomPipView.setVisibility(0);
        m١٠٦٩٩();
        m١٠٦٩٥();
        m٤٧٩٣();
        boolean z = roomFrameActivity.m٤٠٩٩(false);
        if (z) {
            return z;
        }
        m١٠٧٥٧();
        m٤٨٠٣();
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding2 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding2 != null) {
            fragmentVideoSlaveMultiRoomDetailBinding2.layoutVideoPip.m٥٢٠٩();
            return z;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final void mo٤٨٥٠(String str) {
        if (str == null || str.length() == 0 || this.f١٣٤٠٦ == 7) {
            RecycledImageView recycledImageView = mo٤٨٤٥();
            if (recycledImageView != null) {
                recycledImageView.setImageDrawable(null);
                recycledImageView.setVisibility(8);
                if (this.f١٣٤٠٤) {
                    FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
                    if (fragmentVideoSlaveMultiRoomDetailBinding != null) {
                        m١٠٧١٨(fragmentVideoSlaveMultiRoomDetailBinding.ivMission);
                        return;
                    } else {
                        Intrinsics.थछबॼ("mBinding");
                        throw null;
                    }
                }
                return;
            }
            return;
        }
        RecycledImageView recycledImageView2 = mo٤٨٤٥();
        if (recycledImageView2 != null) {
            com.tongdaxing.erban.libcommon.glide.रझॵऋ.थछबॼ(recycledImageView2, str);
            if (!this.f١٣٤٠٤) {
                recycledImageView2.setVisibility(0);
                return;
            }
            FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding2 = this.f٤٦٥٧;
            if (fragmentVideoSlaveMultiRoomDetailBinding2 == null) {
                Intrinsics.थछबॼ("mBinding");
                throw null;
            }
            RecycledImageView recycledImageView3 = fragmentVideoSlaveMultiRoomDetailBinding2.ivMission;
            if (recycledImageView3 == null) {
                return;
            }
            this.f١٣٤٠٢.put(AbstractC٣٧٤٧.m١٠٦٥٩(recycledImageView3), 0);
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final AbstractC١٥٦٩ mo١٠٧٢٤() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        VideoMultiMicroView videoMultiMicroView = fragmentVideoSlaveMultiRoomDetailBinding.microContainer;
        Intrinsics.checkNotNullExpressionValue(videoMultiMicroView, "microContainer");
        return videoMultiMicroView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LuckyBagFloatView mo١٠٧٢٧() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LuckyBagFloatView luckyBagFloatView = fragmentVideoSlaveMultiRoomDetailBinding.luckyBag;
        Intrinsics.checkNotNullExpressionValue(luckyBagFloatView, "luckyBag");
        return luckyBagFloatView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final InputMsgView mo١٠٧٢٩() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        InputMsgView inputMsgView = fragmentVideoSlaveMultiRoomDetailBinding.inputLayout;
        Intrinsics.checkNotNullExpressionValue(inputMsgView, "inputLayout");
        return inputMsgView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final GiftPagerSelector mo١٠٧٣٠() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        GiftPagerSelector giftPagerSelector = fragmentVideoSlaveMultiRoomDetailBinding.giftSelector;
        Intrinsics.checkNotNullExpressionValue(giftPagerSelector, "giftSelector");
        return giftPagerSelector;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٤٨٠٣() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentVideoSlaveMultiRoomDetailBinding.ivRoomBg);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding2 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentVideoSlaveMultiRoomDetailBinding2.spaceTop);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding3 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding3 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentVideoSlaveMultiRoomDetailBinding3.icRoomSendGift);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding4 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding4 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentVideoSlaveMultiRoomDetailBinding4.mivInfo);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding5 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding5 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentVideoSlaveMultiRoomDetailBinding5.onlineView);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding6 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding6 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentVideoSlaveMultiRoomDetailBinding6.ivClose);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding7 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding7 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentVideoSlaveMultiRoomDetailBinding7.tvContributeNum);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding8 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding8 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentVideoSlaveMultiRoomDetailBinding8.tvHour);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding9 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding9 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentVideoSlaveMultiRoomDetailBinding9.ivMission);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding10 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding10 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentVideoSlaveMultiRoomDetailBinding10.cmvMsg);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding11 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding11 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentVideoSlaveMultiRoomDetailBinding11.giftView);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding12 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding12 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentVideoSlaveMultiRoomDetailBinding12.luckyBagBanner);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding13 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding13 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentVideoSlaveMultiRoomDetailBinding13.svgaLuckyGiftFullTip);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding14 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding14 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentVideoSlaveMultiRoomDetailBinding14.luckyPoundBanner);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding15 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding15 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentVideoSlaveMultiRoomDetailBinding15.gameFullTip);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding16 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding16 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentVideoSlaveMultiRoomDetailBinding16.lgLuckyView);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding17 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding17 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentVideoSlaveMultiRoomDetailBinding17.musicPlay);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding18 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding18 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentVideoSlaveMultiRoomDetailBinding18.clearScreenView);
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding19 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding19 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentVideoSlaveMultiRoomDetailBinding19.icRoomYouxi);
        m٤٧٦٨(getResources().getDimensionPixelSize(R.dimen.dp_10), "1:1");
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding20 = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding20 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoSlaveMultiRoomDetailBinding20.microContainer.setPipMode(false);
        m١٠٦٩٩();
    }

    public final void m٤٨٠٤() {
        RoomQueueInfo roomQueueMemberInfoMyself = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
        if ((roomQueueMemberInfoMyself != null ? roomQueueMemberInfoMyself.mRoomMicInfo : null) == null || roomQueueMemberInfoMyself.mChatRoomMember == null) {
            return;
        }
        VideoRoomDetailPresenter videoRoomDetailPresenter = (VideoRoomDetailPresenter) getMvpPresenter();
        int position = roomQueueMemberInfoMyself.mRoomMicInfo.getPosition();
        videoRoomDetailPresenter.getClass();
        IMNetEaseManager.get().downMicroPhoneBySdk(position, (ॺएतय.ओथऱछ) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final boolean mo١٠٧٣٧() {
        if (!isResumed()) {
            return false;
        }
        if (mo١٠٧٣٠().m٥٥٨٤()) {
            mo١٠٧٣٠().m٥٥٨٩();
            return true;
        }
        AvRoomDataManager avRoomDataManager = AvRoomDataManager.get();
        if (avRoomDataManager.hasJoinAgoraChannelSuccess) {
            if (avRoomDataManager.isOwnerOnMic()) {
                mo١٠٧٥٦();
                return true;
            }
            Object activity = getActivity();
            RoomFrameActivity roomFrameActivity = activity instanceof RoomFrameActivity ? (RoomFrameActivity) activity : null;
            if (roomFrameActivity != null && roomFrameActivity.m٤١١٠() && m٤٧٩٥()) {
                return true;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.exit_the_room), new C١٤٨٧(this, 4)));
        getDialogManager().ॿशऔठ(getString(R.string.la), arrayList);
        return true;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٣٨() {
        super.mo١٠٧٣٨();
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        VideoRoomPipView videoRoomPipView = fragmentVideoSlaveMultiRoomDetailBinding.layoutVideoPip;
        videoRoomPipView.m٥٢٠٨();
        videoRoomPipView.setVisibility(0);
        videoRoomPipView.setAlpha(1.0f);
        m١٠٦٩٥();
        m٤٧٩٣();
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٣٩() throws IllegalStateException {
        super.mo١٠٧٣٩();
        this.f٤٦٦١ = true;
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoSlaveMultiRoomDetailBinding.microContainer.m٥٢٠٢();
        C٤١٤٤ r0 = this.f٤٦٦٣;
        if (r0 != null) {
            r0.dismiss();
            this.f٤٦٦٣ = null;
        }
        RoomQueueInfo roomQueueMemberInfoMyself = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
        if ((roomQueueMemberInfoMyself != null ? roomQueueMemberInfoMyself.mRoomMicInfo : null) == null || roomQueueMemberInfoMyself.mChatRoomMember == null) {
            return;
        }
        C٤١٤٤ r1 = new C٤١٤٤();
        Bundle bundle = new Bundle();
        bundle.putInt("type", 0);
        r1.setArguments(bundle);
        this.f٤٦٦٣ = r1;
        showDialogFragment(r1);
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٨٣(roomQueueMemberInfoMyself.mRoomMicInfo.getPosition(), false);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final MessageOperationView mo١٠٧٤٥() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MessageOperationView messageOperationView = fragmentVideoSlaveMultiRoomDetailBinding.messageOperationView;
        Intrinsics.checkNotNullExpressionValue(messageOperationView, "messageOperationView");
        return messageOperationView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٤٨٠٩(int i, boolean z) {
        ((VideoRoomDetailPresenter) getMvpPresenter()).getClass();
        RoomQueueInfo roomQueueInfo = BaseRoomDetailPresenter.m٥٦٢٠(i);
        if (roomQueueInfo == null || getMvpPresenter() == null || i == -1) {
            return;
        }
        ArrayList arrayList = new ArrayList(z ? 2 : 1);
        if (z) {
            arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.invite_text), new C١٥٠٥(i, this, 0)));
        }
        ॼॴतअ.षग़य़ख r7 = ॽॴऄऌ.ळउॷठ(requireContext(), roomQueueInfo.mRoomMicInfo.isMicLock(), new C١٤٩٥(this, i, roomQueueInfo, 2));
        Intrinsics.checkNotNullExpressionValue(r7, "createMicroLockOrUnLockItem(...)");
        arrayList.add(r7);
        arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.move_to_mic), new C١٥٠٥(this, i)));
        getDialogManager().रझॵऋ(getString(R.string.la), arrayList);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LudoGameView mo١٠٧٤٩() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LudoGameView ludoGameView = fragmentVideoSlaveMultiRoomDetailBinding.ludoView;
        Intrinsics.checkNotNullExpressionValue(ludoGameView, "ludoView");
        return ludoGameView;
    }

    @Override // com.dika.mobile.room.avroom.other.InterfaceC١٥١٥
    public final void mo٤٨٧٤(ContributeInfo contributeInfo, IMChatRoomMember iMChatRoomMember) {
        Intrinsics.checkNotNullParameter(contributeInfo, "pkContributeInfo");
        m٤٨٥١(iMChatRoomMember);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LuckyPoundView mo١٠٧٥١() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LuckyPoundView luckyPoundView = fragmentVideoSlaveMultiRoomDetailBinding.luckyPound;
        Intrinsics.checkNotNullExpressionValue(luckyPoundView, "luckyPound");
        return luckyPoundView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٥٢() {
        C١٥٣٤ r0 = new C١٥٣٤();
        ((VideoRoomDetailPresenter) getMvpPresenter()).getClass();
        r0.f٤٩١٣ = BaseRoomDetailPresenter.m٥٦٤٦() ? 7 : 8;
        r0.m٤٩٥٤(this);
        showDialogFragment(r0);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final View mo١٠٧٥٣() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        AppCompatImageView appCompatImageView = fragmentVideoSlaveMultiRoomDetailBinding.icRoomYouxi;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "icRoomYouxi");
        return appCompatImageView;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final VideoOnlineMembersView mo٤٨٥٣() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding != null) {
            return fragmentVideoSlaveMultiRoomDetailBinding.onlineView;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // p٢١٧.InterfaceC٣٥٢٨
    public final void mo١٠٣٤٢() {
        MultiMicroApplySettingsDialog.f٤٤٢٥.getClass();
        showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) new MultiMicroApplySettingsDialog());
    }

    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧٣٣(RoomMicroApplyInfo roomMicroApplyInfo) {
        if (roomMicroApplyInfo != null) {
            FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
            if (fragmentVideoSlaveMultiRoomDetailBinding != null) {
                fragmentVideoSlaveMultiRoomDetailBinding.bottomView.setupAdminLianMicroView(roomMicroApplyInfo.getTotal() > 0);
            } else {
                Intrinsics.थछबॼ("mBinding");
                throw null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٥٦() {
        ArrayList arrayList = new ArrayList();
        UserInfo currentUserInfo = ((VideoRoomDetailPresenter) getMvpPresenter()).getCurrentUserInfo();
        if (currentUserInfo != null && currentUserInfo.isOuterTube()) {
            int color = AbstractC٣٨٦٨.getColor(requireContext(), R.color.d_);
            arrayList.add(new ॼॴतअ.षग़य़ख(color, getString(R.string.warn_anchor), new C١٤٨٧(this, 5)));
            arrayList.add(new ॼॴतअ.षग़य़ख(color, getString(R.string.official_kick_out_anchor), new C١٤٨٧(this, 6)));
            ॼॴतअ.षग़य़ख r2 = ॽॴऄऌ.ॺटॸऎ(getContext(), color, getString(R.string.official_reset_room_name), getString(R.string.official_reset_room_name_tip), new C١٤٨٧(this, 7));
            Intrinsics.checkNotNullExpressionValue(r2, "createResetItem(...)");
            arrayList.add(r2);
            ॼॴतअ.षग़य़ख r3 = ॽॴऄऌ.ॺटॸऎ(getContext(), color, getString(R.string.official_reset_room_avater), getString(R.string.official_reset_room_avater_tip), new C١٤٨٧(this, 8));
            Intrinsics.checkNotNullExpressionValue(r3, "createResetItem(...)");
            arrayList.add(r3);
            arrayList.add(new ॼॴतअ.षग़य़ख(color, getString(R.string.ban_type_anchor), new C١٤٨٧(this, 0)));
        }
        arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.exit_the_room), new C١٤٨٧(this, 1)));
        Object activity = getActivity();
        RoomFrameActivity roomFrameActivity = activity instanceof RoomFrameActivity ? (RoomFrameActivity) activity : null;
        if (roomFrameActivity != null && roomFrameActivity.m٤١١٠()) {
            arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.minimize_text), new C١٤٨٧(this, 2)));
        }
        arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.dialog_user_info_report_text), new C١٤٨٧(this, 3)));
        getDialogManager().ॿशऔठ(getString(R.string.la), arrayList);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final MessageView mo١٠٧٥٨() {
        FragmentVideoSlaveMultiRoomDetailBinding fragmentVideoSlaveMultiRoomDetailBinding = this.f٤٦٥٧;
        if (fragmentVideoSlaveMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MessageView messageView = fragmentVideoSlaveMultiRoomDetailBinding.messageView;
        Intrinsics.checkNotNullExpressionValue(messageView, "messageView");
        return messageView;
    }

    @Override // p٢١٧.InterfaceC٣٥٣٣
    public final void mo١٠٣٥٤() {
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٦٦٢();
    }

    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧٣٦(LianMicroStatusInfo lianMicroStatusInfo) {
        m٤٧٦٢();
        BlockInfo blockUpMicInfo = AvRoomDataManager.get().getBlockUpMicInfo();
        if (blockUpMicInfo != null) {
            mo١٠٧٦٦(blockUpMicInfo);
            return;
        }
        if (lianMicroStatusInfo == null) {
            lianMicroStatusInfo = new LianMicroStatusInfo();
        }
        AbstractC١٤٤٦ r2 = AbstractC٢٣٣٩.m٧٩٨٥(lianMicroStatusInfo, this);
        showDialogFragment(r2);
        this.f٤٦٥٨ = r2;
    }

    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧٢٥() {
    }

    @Override // p٢١٧.InterfaceC٣٥٣٣
    public final void mo١٠٣٥٣() {
    }
}