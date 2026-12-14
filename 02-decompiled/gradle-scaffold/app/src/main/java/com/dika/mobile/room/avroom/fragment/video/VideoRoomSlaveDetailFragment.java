package com.dika.mobile.room.avroom.fragment.video;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.media.session.AbstractC٠٠٠٠;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC٠٦٤٧;
import androidx.lifecycle.AbstractC٠٧٢٣;
import androidx.lifecycle.InterfaceC٠٧٢٠;
import com.blankj.utilcode.util.C١٣٠٧;
import com.dika.mobile.base.fragment.AbstractC١٤٤٦;
import com.dika.mobile.base.fragment.ViewOnClickListenerC١٤٤٨;
import com.dika.mobile.room.RoomFrameActivity;
import com.dika.mobile.room.avroom.activity.AudioRoomBlackListActivity;
import com.dika.mobile.room.avroom.activity.RoomSettingsActivity;
import com.dika.mobile.room.avroom.activity.RoomSettingsByAudienceActivity;
import com.dika.mobile.room.avroom.dialog.paid.PaidLiveDetailDialog;
import com.dika.mobile.room.avroom.dialog.paid.PaidLiveListDetailDialog;
import com.dika.mobile.room.avroom.dialog.paid.PaidLivePrepareDialog;
import com.dika.mobile.room.avroom.widget.bottom.VideoSlaveBottomView;
import com.dika.mobile.room.avroom.widget.dialog.C١٥٣٤;
import com.dika.mobile.room.avroom.widget.enter.ComingMsgView;
import com.dika.mobile.room.avroom.widget.enter.LoadTransitionView;
import com.dika.mobile.room.avroom.widget.game.LudoGameFloatView;
import com.dika.mobile.room.avroom.widget.game.LudoGameView;
import com.dika.mobile.room.avroom.widget.gift.GiftLazyView;
import com.dika.mobile.room.avroom.widget.level.RoomLevelTaskFloatView;
import com.dika.mobile.room.avroom.widget.link.MicroUserInfoView;
import com.dika.mobile.room.avroom.widget.lucky.LuckyPoundView;
import com.dika.mobile.room.avroom.widget.micro.AbstractC١٥٦٩;
import com.dika.mobile.room.avroom.widget.micro.VideoMicroView;
import com.dika.mobile.room.avroom.widget.micro.VideoRoomPipView;
import com.dika.mobile.room.avroom.widget.msg.InputMsgView;
import com.dika.mobile.room.avroom.widget.msg.MessageOperationView;
import com.dika.mobile.room.avroom.widget.msg.MessageView;
import com.dika.mobile.room.avroom.widget.online.VideoOnlineMembersView;
import com.dika.mobile.room.avroom.widget.pk.PkPageDetailView;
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
import com.tongdaxing.erban.databinding.FragmentVideoSlaveRoomDetailBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.BlockInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.gift.IGiftCore;
import com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RoomTicketInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.faceu.surface.SurfaceSource;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_core.pay.bean.WalletInfo;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_core.room.attention.IRoomAttentionClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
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
import p٠٧٦.C٢٨٢٨;
import p٠٨٥.C٢٨٥٢;
import p٢١١.C٣٥٠٩;
import p٢٤٦.AbstractC٣٧١٥;
import p٢٥٧.AbstractC٣٧٤٧;
import p٢٨٤.AbstractC٣٨٦٨;
import p٣٢٠.C٤١٤٨;
import p٣٢٠.InterfaceC٤١٥١;
import p٣٢٠.InterfaceC٤١٥٢;
import p٣٤٧.C٤٢٩٥;
import p٣٤٧.InterfaceC٤٢٨٥;
import णॹऊक.ॽॴऄऌ;

@CreatePresenter(VideoRoomDetailPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Co-Host / Slave
 * Detected Roles: Self / Owner View, Video Live Room (Camera / Stream), Room Slave / Co-Host / Audience Perspective, VIP / Noble / CP Couple / Paid Access
 * Self / Owner View Signals: currentUid, isOwner, WalletInfo, walletInfo
 * Domain Role Signals: PaidLiveDetailDialog, PaidLiveListDetailDialog, PaidLivePrepareDialog, paidLivePrepareDialog, paidLiveDetailDialog, isRoomOwner
 * Key Role Branches:
 *   - L814 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner(j) && i == 2 && i2 == 2) {
 *   - L834 [Host / Master / Slave]: if (micPosition == -1 || micPosition == 1) {
 */
public class VideoRoomSlaveDetailFragment extends AbstractC١٥٠٤ implements InterfaceC٤٢٨٥, InterfaceC٤١٥٢, InterfaceC٤١٥١ {

    public boolean f٤٦٤٨;

    public मळझॵ f٤٦٤٩;

    public String f٤٦٥٠;

    public final C١٨١٤ f٤٦٥١ = new C١٨١٤(this, 18);

    public top.zibin.luban.io.ओथऱछ f٤٦٥٢;

    public int f٤٦٥٣;

    public int f٤٦٥٤;

    public FragmentVideoSlaveRoomDetailBinding f٤٦٥٥;

    public AbstractC١٤٤٦ f٤٦٥٦;

    @Override // p٢٥٧.AbstractC٣٧٤٧, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBindingInflate = FragmentVideoSlaveRoomDetailBinding.inflate(layoutInflater, viewGroup, false);
        this.f٤٦٥٥ = fragmentVideoSlaveRoomDetailBindingInflate;
        if (fragmentVideoSlaveRoomDetailBindingInflate == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        ConstraintRootView root = fragmentVideoSlaveRoomDetailBindingInflate.getRoot();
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
        this.f٤٦٥٤ = AbstractC٢٤٤٠.m٨٣٣٩(requireContext(), 8.0f);
        this.f٤٦٥٣ = getResources().getDisplayMetrics().widthPixels;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        top.zibin.luban.io.ओथऱछ r2 = new top.zibin.luban.io.ओथऱछ(contextRequireContext, fragmentVideoSlaveRoomDetailBinding.rlScreenClear);
        this.f٤٦٥٢ = r2;
        com.juxiao.screen.षग़य़ख r3 = (com.juxiao.screen.षग़य़ख) r2.ॿशऔठ;
        if (r3 != null) {
            r3.setClearSide(1);
        }
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding2 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r2.ञड़ख़ॡ((View[]) Arrays.copyOf(new View[]{fragmentVideoSlaveRoomDetailBinding2.bottomView, fragmentVideoSlaveRoomDetailBinding2.mivInfo, fragmentVideoSlaveRoomDetailBinding2.onlineView, fragmentVideoSlaveRoomDetailBinding2.tvContributeNum, fragmentVideoSlaveRoomDetailBinding2.icRoomBanner, fragmentVideoSlaveRoomDetailBinding2.messageView, fragmentVideoSlaveRoomDetailBinding2.tvHour, fragmentVideoSlaveRoomDetailBinding2.clearScreenView, fragmentVideoSlaveRoomDetailBinding2.ivMission, mo١٠٧٥١()}, 10));
        r2.ॺटॸऎ = new C١٤٨٣(this);
    }

    @CoreEvent(coreClientClass = IRoomAttentionClient.class)
    public final void onAttentionRoom(boolean z) {
        mo٤٨٤٨().setAttention(z);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void onDestroy() {
        मळझॵ r0 = this.f٤٦٤٩;
        if (r0 != null) {
            r0.cancel((CancellationException) null);
        }
        this.f٤٦٤٩ = null;
        super.onDestroy();
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        C٢٨٢٨ r0 = C٢٨٢٨.m٩١٨٧();
        if (this.f٤٦٥٥ == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r0.m٩١٩٠();
        r0.f١٠٨١٥ = null;
        top.zibin.luban.io.ओथऱछ r1 = this.f٤٦٥٢;
        if (r1 != null) {
            r1.इॡॵग();
            this.f٤٦٥٢ = null;
        }
        getDialogManager().षग़य़ख();
        mo٥٧٣٧();
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void onFindViews() throws IllegalStateException {
        mo١٠٦٨٤();
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoSlaveRoomDetailBinding.enterTransitionView.setupEnterTransitionView(true);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding2 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LoadTransitionView loadTransitionView = fragmentVideoSlaveRoomDetailBinding2.ltView;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        loadTransitionView.m٤٩٧١(contextRequireContext, this.f٤٦٥٠, true);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        super.onInitArguments(bundle);
        if (bundle == null) {
            return;
        }
        this.f٤٦٥٠ = bundle.getString("ROOM_COVER");
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void onResume() {
        super.onResume();
        if (this.f٤٦٤٨) {
            FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
            if (fragmentVideoSlaveRoomDetailBinding == null) {
                Intrinsics.थछबॼ("mBinding");
                throw null;
            }
            fragmentVideoSlaveRoomDetailBinding.microContainer.m٥١٩٥();
        } else {
            this.f٤٦٤٨ = true;
        }
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding2 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding2 != null) {
            fragmentVideoSlaveRoomDetailBinding2.musicPlay.m٤١٣٦();
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤, p٢٥٧.AbstractC٣٧٤٧
    public final void onSetListener() {
        super.onSetListener();
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoSlaveRoomDetailBinding.rtdView.setOnClickListener(new ViewOnClickListenerC١٤٤٨(this, 9));
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding2 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoSlaveRoomDetailBinding2.microContainer.m٥١٨٤(this);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding3 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding3 != null) {
            fragmentVideoSlaveRoomDetailBinding3.icRoomSendGift.setOnClickListener(new C١٤٨٨(this, 2));
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public final void onShowGiftSelector() {
        m١٠٧٣٥();
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C٢٨٢٨ r2 = C٢٨٢٨.m٩١٨٧();
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding != null) {
            r2.m٩١٨٨(fragmentVideoSlaveRoomDetailBinding.lianMicFrame);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void showRechargeDialog() {
        getDialogManager().थछबॼ(AbstractC٠٠٠٠.m٥(getString(R.string.no_money_tip), DemoCache.readFirstChargeActiveMessage()), getString(R.string.to_recharge), getString(R.string.next_time), false, new C١٤٨٣(this));
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public final void updateRoomRecharged(WalletInfo walletInfo, boolean z) throws IllegalStateException {
        ((VideoRoomDetailPresenter) getMvpPresenter()).f٦٠٣٤.getClass();
        RoomInfo roomInfo = C١٦٢٧.m٥٥٩٥();
        if (roomInfo == null || !roomInfo.isOpenFeeRoom() || roomInfo.getEnterRoomGift() == null) {
            LogUtil.i("room_log ---> IM", "exit room -- updateRoomRecharged isRecharged");
            ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٦٧٠();
            return;
        }
        GiftInfo enterRoomGift = roomInfo.getEnterRoomGift();
        if (!z) {
            showRechargeDialog();
            return;
        }
        int giftId = enterRoomGift.getGiftId();
        String giftUrl = enterRoomGift.getGiftUrl();
        Intrinsics.checkNotNullExpressionValue(giftUrl, "getGiftUrl(...)");
        m٤٧٥٢(giftId, enterRoomGift.getGoldPrice(), giftUrl);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final RoomMissionUpdateView mo١٠٦٦٣() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RoomMissionUpdateView roomMissionUpdateView = fragmentVideoSlaveRoomDetailBinding.roomMissionView;
        Intrinsics.checkNotNullExpressionValue(roomMissionUpdateView, "roomMissionView");
        return roomMissionUpdateView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean m٤٧٠٨() {
        FirebaseStatisticManager.onFirebaseEvent("room_minimize_trigger_click");
        Object activity = getActivity();
        RoomFrameActivity roomFrameActivity = activity instanceof RoomFrameActivity ? (RoomFrameActivity) activity : null;
        if (roomFrameActivity == null || !roomFrameActivity.m٤١١٠()) {
            return false;
        }
        if (!roomFrameActivity.m٤١٠٨()) {
            return roomFrameActivity.m٤٠٩٩(false);
        }
        मळझॵ r3 = this.f٤٦٤٩;
        if (r3 != null) {
            r3.cancel((CancellationException) null);
        }
        this.f٤٦٤٩ = null;
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        VideoRoomPipView videoRoomPipView = fragmentVideoSlaveRoomDetailBinding.layoutVideoPip;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = videoRoomPipView.animate();
        if (viewPropertyAnimatorAnimate != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        videoRoomPipView.setAlpha(1.0f);
        videoRoomPipView.m٥٢٠٨();
        videoRoomPipView.setVisibility(0);
        m١٠٦٩٩();
        m١٠٦٩٥();
        m٤٧٣٩();
        boolean z = roomFrameActivity.m٤٠٩٩(false);
        if (z) {
            return z;
        }
        m١٠٧٥٧();
        m٤٧٤٧();
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding2 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding2 != null) {
            fragmentVideoSlaveRoomDetailBinding2.layoutVideoPip.m٥٢٠٩();
            return z;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final RoomLevelTaskFloatView mo١٠٦٧٠() {
        return null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final VideoLiveTaskFloatView mo١٠٦٧٢() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding != null) {
            return fragmentVideoSlaveRoomDetailBinding.videoLiveTask;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final AbstractC٣٧١٥ mo١٠٦٧٣() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        VideoSlaveBottomView videoSlaveBottomView = fragmentVideoSlaveRoomDetailBinding.bottomView;
        Intrinsics.checkNotNullExpressionValue(videoSlaveBottomView, "bottomView");
        return videoSlaveBottomView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final ComingMsgView mo١٠٦٧٤() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding != null) {
            return fragmentVideoSlaveRoomDetailBinding.cmvMsg;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // p٣٢٠.InterfaceC٤١٥١
    public final void mo١١٢٩٩() {
        showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) new PaidLiveListDetailDialog());
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٧٧() {
        super.mo١٠٦٧٧();
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoSlaveRoomDetailBinding.microContainer.m٥١٩٥();
        RoomQueueInfo roomQueueMemberInfoMyself = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
        if ((roomQueueMemberInfoMyself != null ? roomQueueMemberInfoMyself.mRoomMicInfo : null) == null || roomQueueMemberInfoMyself.mChatRoomMember == null || AvRoomDataManager.get().getMicroType() == 0) {
            return;
        }
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٨٣(roomQueueMemberInfoMyself.mRoomMicInfo.getPosition(), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٣٢٠.InterfaceC٤١٥١
    public final void mo١١٣٠٠() {
        ((VideoRoomDetailPresenter) getMvpPresenter()).f٦٠٣٤.getClass();
        RoomInfo roomInfo = C١٦٢٧.m٥٥٩٥();
        if (roomInfo == null || !roomInfo.isOpenFeeRoom() || roomInfo.getEnterRoomGift() == null) {
            return;
        }
        getDialogManager().ऍरछय(getString(R.string.please_confirm_stop_fee_room), true, new C١٤٨٩(this, roomInfo, 0));
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final GiftLazyView mo١٠٦٧٨() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        GiftLazyView giftLazyView = fragmentVideoSlaveRoomDetailBinding.giftView;
        Intrinsics.checkNotNullExpressionValue(giftLazyView, "giftView");
        return giftLazyView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v21, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.room.avroom.dialog.paid.PaidLivePrepareDialog, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v23, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.room.avroom.dialog.paid.PaidLiveDetailDialog, java.lang.Object] */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٨١(RoomFunctionBean roomFunctionBean) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(roomFunctionBean, "bean");
        RoomFunctionEnum functionType = roomFunctionBean.getFunctionType();
        switch (functionType == null ? -1 : AbstractC١٥٠٠.f٤٦٩٨[functionType.ordinal()]) {
            case 1:
                RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                if (currentRoomInfo != null) {
                    if (!currentRoomInfo.isClosedPublicChatSwitch()) {
                        currentRoomInfo = null;
                    }
                    if (currentRoomInfo != null) {
                        C١٣٠٧.m٣٥٤١(getString(R.string.public_screen_room_turned_off), new Object[0]);
                    }
                }
                BlockInfo blockPublicChatInfo = AvRoomDataManager.get().getBlockPublicChatInfo();
                if (blockPublicChatInfo == null) {
                    m١٠٦٨٥();
                } else {
                    mo١٠٧٦٦(blockPublicChatInfo);
                }
                break;
            case 2:
                m١٠٦٧٦();
                break;
            case 3:
                if (AvRoomDataManager.get().isRoomAdmin()) {
                    ((VideoRoomDetailPresenter) getMvpPresenter()).f٦٠٣٤.getClass();
                    RoomInfo roomInfo = C١٦٢٧.m٥٥٩٥();
                    if (roomInfo != null) {
                        if (AvRoomDataManager.get().isStaredPkState()) {
                            toast(getString(R.string.current_in_pk_during_can_not_open_ticket));
                        } else if (!roomInfo.isOpenFeeRoom()) {
                            PaidLivePrepareDialog.f٤٤٩٨.getClass();
                            ?? paidLivePrepareDialog = new PaidLivePrepareDialog();
                            paidLivePrepareDialog.f٤٥٠٠.षग़य़ख((Object) paidLivePrepareDialog, PaidLivePrepareDialog.f٤٤٩٩[0], this);
                            showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) paidLivePrepareDialog);
                        } else {
                            PaidLiveDetailDialog.f٤٤٨٩.getClass();
                            ?? paidLiveDetailDialog = new PaidLiveDetailDialog();
                            paidLiveDetailDialog.f٤٤٩١.षग़य़ख((Object) paidLiveDetailDialog, PaidLiveDetailDialog.f٤٤٨٨[0], this);
                            showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) paidLiveDetailDialog);
                        }
                        break;
                    }
                }
                break;
            case 4:
                if (!AvRoomDataManager.get().isRoomAdmin()) {
                    FirebaseStatisticManager.onFirebaseEvent("click_room_setting");
                    ऱॠटऄ.ॺलऎऑ r4 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    r4.getClass();
                    ऱॠटऄ.ॺलऎऑ.ळउॷठ(contextRequireContext);
                } else {
                    णॵझऒ.षग़य़ख r5 = RoomSettingsActivity.f٤٣٢٧;
                    Context contextRequireContext2 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    r5.getClass();
                    णॵझऒ.षग़य़ख.थछबॼ(contextRequireContext2);
                }
                break;
            case 5:
                int i = AudioRoomBlackListActivity.f٤٢٨٥;
                Context context = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context, "mContext");
                kotlin.reflect.फ़घझओ.थणतख़(context);
                break;
            case 6:
                m١٠٧٢٣("");
                break;
            case 7:
                C٣٥٠٩ r6 = FeedbackActivity.f٦٥٠٣;
                Context contextRequireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                r6.getClass();
                C٣٥٠٩.m١٠٢٩٣(contextRequireContext3);
                break;
            case 8:
                int i2 = DressUpMallActivity.f٦٥٢٧;
                Context context2 = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context2, "mContext");
                नखऴॴ.ञठऐॻ(context2);
                if (!DemoCache.readHasClickRoomMall()) {
                    DemoCache.clickRoomMall();
                    mo١٠٦٧٣().mo١٠٦٠١();
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٨٤() {
        C٢٨٥٢ r0 = new C٢٨٥٢();
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r0.m٩٢١٢(fragmentVideoSlaveRoomDetailBinding.rlScreenClear);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding2 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r0.m٩٢١٥(fragmentVideoSlaveRoomDetailBinding2.rlScreenClear.getId(), AbstractC٢٤٤٠.m٨٣٤٥(requireContext()));
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding3 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding3 != null) {
            r0.m٩٢١١(fragmentVideoSlaveRoomDetailBinding3.rlScreenClear);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final DrawableTextView mo٤٨٣٨() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding != null) {
            return fragmentVideoSlaveRoomDetailBinding.tvHour;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final DrawableTextView mo١٠٦٩٠() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        DrawableTextView drawableTextView = fragmentVideoSlaveRoomDetailBinding.tvTopTime;
        Intrinsics.checkNotNullExpressionValue(drawableTextView, "tvTopTime");
        return drawableTextView;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final RecycledImageView mo٤٨٣٩() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RecycledImageView recycledImageView = fragmentVideoSlaveRoomDetailBinding.ivClose;
        Intrinsics.checkNotNullExpressionValue(recycledImageView, "ivClose");
        return recycledImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٩٤() throws IllegalStateException {
        super.mo١٠٦٩٤();
        m١٠٦٩٥();
        m٤٧٣٩();
        मळझॵ r0 = this.f٤٦٤٩;
        if (r0 != null) {
            r0.cancel((CancellationException) null);
        }
        InterfaceC٠٧٢٠ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.f٤٦٤٩ = पखऊय.ॿऋओह(AbstractC٠٧٢٣.m٢٢١٤(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new VideoRoomSlaveDetailFragment$delayRestoreVideoRoomContentAfterPip$1(this, null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٣٢٠.InterfaceC٤١٥٢
    public final void mo١١٣٠٢(GiftInfo giftInfo) {
        Intrinsics.checkNotNullParameter(giftInfo, "giftInfo");
        ((VideoRoomDetailPresenter) getMvpPresenter()).f٦٠٣٤.getClass();
        RoomInfo roomInfo = C١٦٢٧.m٥٥٩٥();
        if (roomInfo == null) {
            return;
        }
        getDialogManager().ऍरछय(getString(R.string.please_confirm_start_fee_room), true, new C١٥٠٣(this, giftInfo, roomInfo, 1));
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨٠٩(RoomTicketInfo roomTicketInfo) {
        if (roomTicketInfo == null) {
            return;
        }
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding != null) {
            fragmentVideoSlaveRoomDetailBinding.rtdView.m٥٣٠٦(roomTicketInfo.getTotalCount(), ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٩٣());
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨١٠(LianMicroStatusInfo lianMicroStatusInfo) {
        Intrinsics.checkNotNullParameter(lianMicroStatusInfo, "statusInfo");
        mo٥٧٣٧();
        AbstractC١٤٤٦ r2 = AbstractC٢٣٣٩.m٧٩٨٥(lianMicroStatusInfo, this.f٤٦٥١);
        showDialogFragment(r2);
        this.f٤٦٥٦ = r2;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LudoGameFloatView mo١٠٧٠٠() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LudoGameFloatView ludoGameFloatView = fragmentVideoSlaveRoomDetailBinding.ludoGame;
        Intrinsics.checkNotNullExpressionValue(ludoGameFloatView, "ludoGame");
        return ludoGameFloatView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤, p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٠٤(RoomInfo roomInfo) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        super.mo١٠٧٠٤(roomInfo);
        if (!AvRoomDataManager.get().isRoomAdmin()) {
            boolean zIsOuterTube = ((VideoRoomDetailPresenter) getMvpPresenter()).isOuterTube();
            LogUtil.i("room_log ---> IM", "checkFeeRoomStatus --> outerTube : " + zIsOuterTube);
            LogUtil.i("room_log ---> IM", "checkFeeRoomStatus --> isOpenFeeRoom : " + roomInfo.isOpenFeeRoom());
            LogUtil.i("room_log ---> IM", "checkFeeRoomStatus --> enterRoomGiftInfo != null : " + (roomInfo.getEnterRoomGift() != null));
            LogUtil.i("room_log ---> IM", "checkFeeRoomStatus --> getPaidRoomTicketsState : " + AvRoomDataManager.get().getPaidRoomTicketsState());
            if (!zIsOuterTube && roomInfo.isPaidRoomTicketState()) {
                FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
                if (fragmentVideoSlaveRoomDetailBinding == null) {
                    Intrinsics.थछबॼ("mBinding");
                    throw null;
                }
                LoadTransitionView loadTransitionView = fragmentVideoSlaveRoomDetailBinding.ltView;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                loadTransitionView.m٤٩٧٢(contextRequireContext, true);
                RtcEngineManager.get().setRemoteMute(true);
                GiftInfo enterRoomGift = roomInfo.getEnterRoomGift();
                int giftId = enterRoomGift.getGiftId();
                String giftUrl = enterRoomGift.getGiftUrl();
                Intrinsics.checkNotNullExpressionValue(giftUrl, "getGiftUrl(...)");
                m٤٧٥٢(giftId, enterRoomGift.getGoldPrice(), giftUrl);
            }
        } else if (roomInfo.isOpenFeeRoom()) {
            ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٨٦(roomInfo);
        }
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding2 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoSlaveRoomDetailBinding2.clearScreenView.m٤٩٦٢();
        if (AvRoomDataManager.get().isRoomOwnerBackground()) {
            FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding3 = this.f٤٦٥٥;
            if (fragmentVideoSlaveRoomDetailBinding3 != null) {
                fragmentVideoSlaveRoomDetailBinding3.enterTransitionView.setupEnterTransitionView(false);
            } else {
                Intrinsics.थछबॼ("mBinding");
                throw null;
            }
        }
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final PkPageDetailView mo٤٨٤٤() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding != null) {
            return fragmentVideoSlaveRoomDetailBinding.pkPageInfo;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final RecycledImageView mo٤٨٤٥() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding != null) {
            return fragmentVideoSlaveRoomDetailBinding.ivMission;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final RoomBannerViewPager mo١٠٧٠٨() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RoomBannerViewPager roomBannerViewPager = fragmentVideoSlaveRoomDetailBinding.icRoomBanner;
        Intrinsics.checkNotNullExpressionValue(roomBannerViewPager, "icRoomBanner");
        return roomBannerViewPager;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final DrawableTextView mo٤٨٤٦() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding != null) {
            return fragmentVideoSlaveRoomDetailBinding.tvContributeNum;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤, p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧١٠(RoomEvent roomEvent) throws IllegalStateException {
        RoomInfo currentRoomInfo;
        Intrinsics.checkNotNullParameter(roomEvent, "roomEvent");
        if (getMvpPresenter() != null) {
            int event = roomEvent.getEvent();
            boolean z = false;
            if (event == 4 || event == 6) {
                ((VideoRoomDetailPresenter) getMvpPresenter()).getClass();
                BaseRoomDetailPresenter.m٥٦٢٦(false);
            } else if (event == 41) {
                VideoRoomDetailPresenter videoRoomDetailPresenter = (VideoRoomDetailPresenter) getMvpPresenter();
                AbstractC١٤٤٦ r1 = this.f٤٦٥٦;
                if (r1 != null && r1.m٣٩٨٧()) {
                    z = true;
                }
                videoRoomDetailPresenter.m٥٧٧٩(z);
            } else if (event == 54) {
                boolean zIsLianMicroAgree = roomEvent.isLianMicroAgree();
                String reason_msg = roomEvent.getReason_msg();
                ((VideoRoomDetailPresenter) getMvpPresenter()).getClass();
                BaseRoomDetailPresenter.m٥٦٢٦(false);
                ((VideoRoomDetailPresenter) getMvpPresenter()).getClass();
                BaseRoomDetailPresenter.m٥٦٣٨(zIsLianMicroAgree);
                mo٥٧٣٧();
                toast(reason_msg);
            } else if (event == 66) {
                Bundle renderBundle = roomEvent.getRenderBundle();
                Intrinsics.checkNotNullExpressionValue(renderBundle, "getRenderBundle(...)");
                long j = renderBundle.getLong("KEY_UID", 0L);
                int i = renderBundle.getInt("KEY_FRAME_TYPE", 1);
                int i2 = renderBundle.getInt("KEY_RENDER_RESOURCE", 1);
                if (AvRoomDataManager.get().isRoomOwner(j) && i == 2 && i2 == 2) { // [ROLE: Host / Master / Slave]
                    FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
                    if (fragmentVideoSlaveRoomDetailBinding == null) {
                        Intrinsics.थछबॼ("mBinding");
                        throw null;
                    }
                    fragmentVideoSlaveRoomDetailBinding.enterTransitionView.setupEnterTransitionView(false);
                    FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding2 = this.f٤٦٥٥;
                    if (fragmentVideoSlaveRoomDetailBinding2 == null) {
                        Intrinsics.थछबॼ("mBinding");
                        throw null;
                    }
                    LoadTransitionView loadTransitionView = fragmentVideoSlaveRoomDetailBinding2.ltView;
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    LoadTransitionView.m٤٩٦٩(loadTransitionView, contextRequireContext, 4);
                }
            } else if (event == 101) {
                LogUtil.i("room_log ---> IM", "exit room -- AGORA_VIDEO_RENDER_ERROR");
                int micPosition = AvRoomDataManager.get().getMicPosition(roomEvent.getUid());
                if (micPosition == -1 || micPosition == 1) { // [ROLE: Host / Master / Slave]
                    mo١١٤٥٢(micPosition);
                }
            } else if (event == 119) {
                LogUtil.i("room_log ---> IM", "下麦 --VIDEO_ROOM_SWITCH_BACKGROUND_TIMEOUT -- 用户切换到后台超过两分钟导致的下麦处理。");
                long currentUid = ((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid();
                int micPosition2 = AvRoomDataManager.get().getMicPosition(currentUid);
                if (micPosition2 != 999) {
                    ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٦٥٢(micPosition2, currentUid);
                }
            } else if (event != 11) {
                if (event != 12) {
                    if (event != 86) {
                        if (event == 87) {
                            FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding3 = this.f٤٦٥٥;
                            if (fragmentVideoSlaveRoomDetailBinding3 == null) {
                                Intrinsics.थछबॼ("mBinding");
                                throw null;
                            }
                            fragmentVideoSlaveRoomDetailBinding3.rtdView.m٥٣٠٦(roomEvent.getFeeRoomReceiveSum(), ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٩٣());
                        }
                    } else if (AvRoomDataManager.get().isRoomAdmin()) {
                        ((VideoRoomDetailPresenter) getMvpPresenter()).f٦٠٣٤.getClass();
                        RoomInfo roomInfo = C١٦٢٧.m٥٥٩٥();
                        GiftInfo giftInfoFindGiftInfoById = CoreManager.getCore(IGiftCore.class).findGiftInfoById(roomEvent.getGiftId());
                        if (giftInfoFindGiftInfoById != null && roomInfo != null) {
                            roomInfo.setEnterRoomGift(giftInfoFindGiftInfoById);
                            roomInfo.setFeeRoomStatus(roomEvent.getStatus());
                            FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding4 = this.f٤٦٥٥;
                            if (fragmentVideoSlaveRoomDetailBinding4 == null) {
                                Intrinsics.थछबॼ("mBinding");
                                throw null;
                            }
                            fragmentVideoSlaveRoomDetailBinding4.rtdView.m٥٣٠٦(0, roomInfo.isOpenFeeRoom());
                        }
                    } else {
                        UserInfo currentUserInfo = ((VideoRoomDetailPresenter) getMvpPresenter()).getCurrentUserInfo();
                        if (currentUserInfo == null || !currentUserInfo.isOuterTube()) {
                            ((VideoRoomDetailPresenter) getMvpPresenter()).f٦٠٣٤.getClass();
                            RoomInfo roomInfo2 = C١٦٢٧.m٥٥٩٥();
                            GiftInfo giftInfoFindGiftInfoById2 = CoreManager.getCore(IGiftCore.class).findGiftInfoById(roomEvent.getGiftId());
                            if (giftInfoFindGiftInfoById2 != null && roomInfo2 != null) {
                                roomInfo2.setEnterRoomGift(giftInfoFindGiftInfoById2);
                                roomInfo2.setFeeRoomStatus(roomEvent.getStatus());
                                if (roomInfo2.isOpenFeeRoom()) {
                                    ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٧٢(roomInfo2, giftInfoFindGiftInfoById2);
                                }
                            }
                        }
                    }
                } else if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) {
                    FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding5 = this.f٤٦٥٥;
                    if (fragmentVideoSlaveRoomDetailBinding5 == null) {
                        Intrinsics.थछबॼ("mBinding");
                        throw null;
                    }
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(fragmentVideoSlaveRoomDetailBinding5.rtdView);
                }
            } else if (AvRoomDataManager.get().isOwner(roomEvent.getAccount()) && (currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo()) != null && currentRoomInfo.isOpenFeeRoom()) {
                ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٨٦(currentRoomInfo);
            }
        }
        super.mo١٠٧١٠(roomEvent);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final TurntableFloatView mo١٠٧١١() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        TurntableFloatView turntableFloatView = fragmentVideoSlaveRoomDetailBinding.turntable;
        Intrinsics.checkNotNullExpressionValue(turntableFloatView, "turntable");
        return turntableFloatView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧١٤() {
        FirebaseStatisticManager.onFirebaseEvent("video_room_click_linkmic");
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٧٩(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧٢٠() throws IllegalStateException {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LoadTransitionView loadTransitionView = fragmentVideoSlaveRoomDetailBinding.ltView;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        loadTransitionView.m٤٩٧٢(contextRequireContext, false);
        RtcEngineManager.get().setRemoteMute(false);
    }

    @Override // p٣٢٠.InterfaceC٤١٥١
    public final void mo١١٣٠١(int i) {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding != null) {
            fragmentVideoSlaveRoomDetailBinding.rtdView.m٥٣٠٦(i, ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٩٣());
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨١٥(GiftInfo giftInfo) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(giftInfo, "enterRoomGift");
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LoadTransitionView loadTransitionView = fragmentVideoSlaveRoomDetailBinding.ltView;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        loadTransitionView.m٤٩٧٢(contextRequireContext, true);
        RtcEngineManager.get().setRemoteMute(true);
        int giftId = giftInfo.getGiftId();
        String giftUrl = giftInfo.getGiftUrl();
        Intrinsics.checkNotNullExpressionValue(giftUrl, "getGiftUrl(...)");
        m٤٧٥٢(giftId, giftInfo.getGoldPrice(), giftUrl);
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final MicroUserInfoView mo٤٨٤٨() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MicroUserInfoView microUserInfoView = fragmentVideoSlaveRoomDetailBinding.mivInfo;
        Intrinsics.checkNotNullExpressionValue(microUserInfoView, "mivInfo");
        return microUserInfoView;
    }

    public final void m٤٧٣٩() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveRoomDetailBinding.lianMicFrame);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding2 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveRoomDetailBinding2.ivRoomBg);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding3 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding3 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveRoomDetailBinding3.icRoomSendGift);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding4 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding4 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveRoomDetailBinding4.spaceTop);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding5 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding5 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveRoomDetailBinding5.mivInfo);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding6 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding6 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveRoomDetailBinding6.onlineView);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding7 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding7 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveRoomDetailBinding7.ivClose);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding8 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding8 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveRoomDetailBinding8.tvContributeNum);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding9 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding9 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveRoomDetailBinding9.tvHour);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding10 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding10 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveRoomDetailBinding10.ivMission);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding11 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding11 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveRoomDetailBinding11.cmvMsg);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding12 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding12 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveRoomDetailBinding12.giftView);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding13 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding13 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveRoomDetailBinding13.luckyBagBanner);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding14 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding14 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveRoomDetailBinding14.svgaLuckyGiftFullTip);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding15 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding15 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveRoomDetailBinding15.rtdView);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding16 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding16 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveRoomDetailBinding16.luckyPoundBanner);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding17 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding17 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveRoomDetailBinding17.gameFullTip);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding18 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding18 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveRoomDetailBinding18.lgLuckyView);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding19 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding19 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveRoomDetailBinding19.musicPlay);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding20 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding20 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveRoomDetailBinding20.clearScreenView);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding21 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding21 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentVideoSlaveRoomDetailBinding21.videoLiveTask);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding22 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding22 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoSlaveRoomDetailBinding22.pkPageInfo.m٥٢٨٤(true);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding23 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding23 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoSlaveRoomDetailBinding23.ltView.setPipMode(true);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding24 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding24 != null) {
            fragmentVideoSlaveRoomDetailBinding24.microContainer.setPipMode(true);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final void mo٤٨٥٠(String str) {
        if (str == null || str.length() == 0 || this.f١٣٤٠٦ == 7) {
            RecycledImageView recycledImageView = mo٤٨٤٥();
            if (recycledImageView != null) {
                recycledImageView.setImageDrawable(null);
                recycledImageView.setVisibility(8);
                if (this.f١٣٤٠٤) {
                    FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
                    if (fragmentVideoSlaveRoomDetailBinding != null) {
                        m١٠٧١٨(fragmentVideoSlaveRoomDetailBinding.ivMission);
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
            FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding2 = this.f٤٦٥٥;
            if (fragmentVideoSlaveRoomDetailBinding2 == null) {
                Intrinsics.थछबॼ("mBinding");
                throw null;
            }
            RecycledImageView recycledImageView3 = fragmentVideoSlaveRoomDetailBinding2.ivMission;
            if (recycledImageView3 == null) {
                return;
            }
            this.f١٣٤٠٢.put(AbstractC٣٧٤٧.m١٠٦٥٩(recycledImageView3), 0);
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final AbstractC١٥٦٩ mo١٠٧٢٤() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        VideoMicroView videoMicroView = fragmentVideoSlaveRoomDetailBinding.microContainer;
        Intrinsics.checkNotNullExpressionValue(videoMicroView, "microContainer");
        return videoMicroView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LuckyBagFloatView mo١٠٧٢٧() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LuckyBagFloatView luckyBagFloatView = fragmentVideoSlaveRoomDetailBinding.luckyBag;
        Intrinsics.checkNotNullExpressionValue(luckyBagFloatView, "luckyBag");
        return luckyBagFloatView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final InputMsgView mo١٠٧٢٩() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        InputMsgView inputMsgView = fragmentVideoSlaveRoomDetailBinding.inputLayout;
        Intrinsics.checkNotNullExpressionValue(inputMsgView, "inputLayout");
        return inputMsgView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final GiftPagerSelector mo١٠٧٣٠() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        GiftPagerSelector giftPagerSelector = fragmentVideoSlaveRoomDetailBinding.giftSelector;
        Intrinsics.checkNotNullExpressionValue(giftPagerSelector, "giftSelector");
        return giftPagerSelector;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٣٤٧.InterfaceC٤٢٨٥
    public final void mo١١٤٥٢(int i) {
        if (AvRoomDataManager.get().isRoomOwnerBackground()) {
            return;
        }
        LogUtil.i("room_log ---> IM", "exit room -- onRtcRenderError。");
        boolean zHasMemberInPk = AvRoomDataManager.get().hasMemberInPk();
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٧٨(zHasMemberInPk);
        toast(getString(R.string.loading_failed));
        if (!zHasMemberInPk) {
            ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٦٧٠();
        } else if (i == -1) {
            ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٦٧٠();
        }
    }

    public final void m٤٧٤٧() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentVideoSlaveRoomDetailBinding.lianMicFrame);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding2 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentVideoSlaveRoomDetailBinding2.ivRoomBg);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding3 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding3 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentVideoSlaveRoomDetailBinding3.icRoomSendGift);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding4 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding4 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentVideoSlaveRoomDetailBinding4.spaceTop);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding5 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding5 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentVideoSlaveRoomDetailBinding5.mivInfo);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding6 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding6 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentVideoSlaveRoomDetailBinding6.onlineView);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding7 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding7 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentVideoSlaveRoomDetailBinding7.ivClose);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding8 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding8 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentVideoSlaveRoomDetailBinding8.tvContributeNum);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding9 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding9 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentVideoSlaveRoomDetailBinding9.tvHour);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding10 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding10 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentVideoSlaveRoomDetailBinding10.ivMission);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding11 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding11 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentVideoSlaveRoomDetailBinding11.cmvMsg);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding12 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding12 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentVideoSlaveRoomDetailBinding12.giftView);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding13 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding13 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentVideoSlaveRoomDetailBinding13.luckyBagBanner);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding14 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding14 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentVideoSlaveRoomDetailBinding14.svgaLuckyGiftFullTip);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding15 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding15 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentVideoSlaveRoomDetailBinding15.rtdView);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding16 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding16 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentVideoSlaveRoomDetailBinding16.luckyPoundBanner);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding17 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding17 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentVideoSlaveRoomDetailBinding17.gameFullTip);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding18 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding18 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentVideoSlaveRoomDetailBinding18.lgLuckyView);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding19 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding19 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentVideoSlaveRoomDetailBinding19.musicPlay);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding20 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding20 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentVideoSlaveRoomDetailBinding20.clearScreenView);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding21 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding21 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentVideoSlaveRoomDetailBinding21.videoLiveTask);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding22 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding22 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoSlaveRoomDetailBinding22.pkPageInfo.m٥٢٨٤(false);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding23 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding23 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoSlaveRoomDetailBinding23.ltView.setPipMode(false);
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding24 = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding24 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoSlaveRoomDetailBinding24.microContainer.setPipMode(false);
        m١٠٦٩٩();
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
            if (roomFrameActivity != null && roomFrameActivity.m٤١١٠() && m٤٧٠٨()) {
                return true;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.exit_the_room), new C١٤٩٤(this, 0)));
        getDialogManager().ॿशऔठ(getString(R.string.la), arrayList);
        return true;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٣٨() {
        super.mo١٠٧٣٨();
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        VideoRoomPipView videoRoomPipView = fragmentVideoSlaveRoomDetailBinding.layoutVideoPip;
        videoRoomPipView.m٥٢٠٨();
        videoRoomPipView.setVisibility(0);
        videoRoomPipView.setAlpha(1.0f);
        m١٠٦٩٥();
        m٤٧٣٩();
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٣٩() {
        super.mo١٠٧٣٩();
        this.f٤٦٤٨ = true;
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        SparseArray sparseArray = fragmentVideoSlaveRoomDetailBinding.microContainer.f٥٣٣٢;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            if (((C٤٢٩٥) sparseArray.valueAt(i)) != null) {
                kotlin.reflect.ऴइवम[] r6 = C٤٢٩٥.f١٤٧٦٣;
                SurfaceSource.INSTANCE.stopCapture();
                LogUtil.d("VideoOwnerMicroView", "stopCapture");
            }
        }
        RoomQueueInfo roomQueueMemberInfoMyself = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
        if ((roomQueueMemberInfoMyself != null ? roomQueueMemberInfoMyself.mRoomMicInfo : null) == null || roomQueueMemberInfoMyself.mChatRoomMember == null || AvRoomDataManager.get().getMicroType() == 0) {
            return;
        }
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٨٣(roomQueueMemberInfoMyself.mRoomMicInfo.getPosition(), false);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final MessageOperationView mo١٠٧٤٥() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MessageOperationView messageOperationView = fragmentVideoSlaveRoomDetailBinding.messageOperationView;
        Intrinsics.checkNotNullExpressionValue(messageOperationView, "messageOperationView");
        return messageOperationView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.fragment.app.Fragment, androidx.fragment.app.ऴइवम, java.lang.Object, ॹधथऊ.ईॽॺड] */
    public final void m٤٧٥٢(int i, int i2, String str) throws IllegalStateException {
        if (this.f١٣٤٠٤) {
            C١٣٠٧.m٣٥٤١(getString(R.string.room_ticket_close_hint), new Object[0]);
            LogUtil.i("room_log ---> IM", "exit room -- updateRoomRecharged onExitRoom");
            ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٦٧٠();
            return;
        }
        C٤١٤٨.f١٤٣٠٨.getClass();
        Intrinsics.checkNotNullParameter(str, "giftUrl");
        ?? r0 = new C٤١٤٨();
        Bundle bundle = new Bundle();
        bundle.putInt("GIFT_ID", i);
        bundle.putString("GIFT_URL", str);
        bundle.putInt("GIFT_PRICE", i2);
        r0.setArguments(bundle);
        r0.f١٤٣١٣.षग़य़ख((Object) r0, C٤١٤٨.f١٤٣٠٧[0], this);
        showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) r0);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LudoGameView mo١٠٧٤٩() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LudoGameView ludoGameView = fragmentVideoSlaveRoomDetailBinding.ludoView;
        Intrinsics.checkNotNullExpressionValue(ludoGameView, "ludoView");
        return ludoGameView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LuckyPoundView mo١٠٧٥١() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LuckyPoundView luckyPoundView = fragmentVideoSlaveRoomDetailBinding.luckyPound;
        Intrinsics.checkNotNullExpressionValue(luckyPoundView, "luckyPound");
        return luckyPoundView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٥٢() {
        C١٥٣٤ r0 = new C١٥٣٤();
        ((VideoRoomDetailPresenter) getMvpPresenter()).getClass();
        r0.f٤٩١٣ = BaseRoomDetailPresenter.m٥٦٤٦() ? 4 : 5;
        r0.m٤٩٥٤(this);
        showDialogFragment(r0);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final View mo١٠٧٥٣() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        AppCompatImageView appCompatImageView = fragmentVideoSlaveRoomDetailBinding.icRoomYouxi;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "icRoomYouxi");
        return appCompatImageView;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final VideoOnlineMembersView mo٤٨٥٣() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding != null) {
            return fragmentVideoSlaveRoomDetailBinding.onlineView;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٥٦() {
        ArrayList arrayList = new ArrayList();
        AbstractMvpPresenter mvpPresenter = getMvpPresenter();
        Intrinsics.ञड़ख़ॡ(mvpPresenter);
        if (((VideoRoomDetailPresenter) mvpPresenter).isOuterTube()) {
            int color = AbstractC٣٨٦٨.getColor(requireContext(), R.color.d_);
            arrayList.add(new ॼॴतअ.षग़य़ख(color, getString(R.string.warn_anchor), new C١٤٩٤(this, 1)));
            arrayList.add(new ॼॴतअ.षग़य़ख(color, getString(R.string.official_kick_out_anchor), new C١٤٩٤(this, 2)));
            ॼॴतअ.षग़य़ख r2 = ॽॴऄऌ.ॺटॸऎ(getContext(), color, getString(R.string.official_reset_room_name), getString(R.string.official_reset_room_name_tip), new C١٤٩٤(this, 3));
            Intrinsics.checkNotNullExpressionValue(r2, "createResetItem(...)");
            arrayList.add(r2);
            ॼॴतअ.षग़य़ख r3 = ॽॴऄऌ.ॺटॸऎ(getContext(), color, getString(R.string.official_reset_room_avater), getString(R.string.official_reset_room_avater_tip), new C١٤٩٤(this, 4));
            Intrinsics.checkNotNullExpressionValue(r3, "createResetItem(...)");
            arrayList.add(r3);
            arrayList.add(new ॼॴतअ.षग़य़ख(color, getString(R.string.ban_type_anchor), new C١٤٩٤(this, 5)));
        }
        arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.exit_the_room), new C١٤٩٤(this, 6)));
        Object activity = getActivity();
        RoomFrameActivity roomFrameActivity = activity instanceof RoomFrameActivity ? (RoomFrameActivity) activity : null;
        if (roomFrameActivity != null && roomFrameActivity.m٤١١٠()) {
            arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.minimize_text), new C١٤٩٤(this, 7)));
        }
        arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.dialog_user_info_report_text), new C١٤٩٤(this, 8)));
        getDialogManager().ॿशऔठ(getString(R.string.la), arrayList);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final MessageView mo١٠٧٥٨() {
        FragmentVideoSlaveRoomDetailBinding fragmentVideoSlaveRoomDetailBinding = this.f٤٦٥٥;
        if (fragmentVideoSlaveRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MessageView messageView = fragmentVideoSlaveRoomDetailBinding.messageView;
        Intrinsics.checkNotNullExpressionValue(messageView, "messageView");
        return messageView;
    }

    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧٣٧() {
        AbstractC١٤٤٦ r0 = this.f٤٦٥٦;
        if (r0 != null) {
            Intrinsics.ञड़ख़ॡ(r0);
            r0.dismiss();
            this.f٤٦٥٦ = null;
        }
    }

    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧٢٥() {
    }
}