package com.dika.mobile.room.avroom.fragment.video;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.ViewOnLayoutChangeListenerC٠١٧٥;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC٠٦٤٧;
import androidx.work.C١١٦٧;
import com.blankj.utilcode.util.C١٣٠٧;
import com.dika.mobile.room.avroom.activity.AudioRoomBlackListActivity;
import com.dika.mobile.room.avroom.activity.RoomManagerListActivity;
import com.dika.mobile.room.avroom.activity.RoomSettingsActivity;
import com.dika.mobile.room.avroom.activity.RoomSettingsByAudienceActivity;
import com.dika.mobile.room.avroom.dialog.apply.MicroApplyListDialog;
import com.dika.mobile.room.avroom.dialog.paid.PaidLiveDetailDialog;
import com.dika.mobile.room.avroom.dialog.paid.PaidLiveListDetailDialog;
import com.dika.mobile.room.avroom.dialog.paid.PaidLivePrepareDialog;
import com.dika.mobile.room.avroom.widget.bottom.VideoMasterBottomView;
import com.dika.mobile.room.avroom.widget.dialog.C١٥٣٤;
import com.dika.mobile.room.avroom.widget.enter.ComingMsgView;
import com.dika.mobile.room.avroom.widget.game.LudoGameFloatView;
import com.dika.mobile.room.avroom.widget.game.LudoGameView;
import com.dika.mobile.room.avroom.widget.gift.GiftLazyView;
import com.dika.mobile.room.avroom.widget.level.RoomLevelTaskFloatView;
import com.dika.mobile.room.avroom.widget.link.MicroUserInfoView;
import com.dika.mobile.room.avroom.widget.lucky.LuckyPoundView;
import com.dika.mobile.room.avroom.widget.micro.AbstractC١٥٦٩;
import com.dika.mobile.room.avroom.widget.micro.VideoMicroView;
import com.dika.mobile.room.avroom.widget.msg.InputMsgView;
import com.dika.mobile.room.avroom.widget.msg.MessageOperationView;
import com.dika.mobile.room.avroom.widget.msg.MessageView;
import com.dika.mobile.room.avroom.widget.online.VideoOnlineMembersView;
import com.dika.mobile.room.avroom.widget.pk.PkConnectWaitView;
import com.dika.mobile.room.avroom.widget.pk.PkPageDetailView;
import com.dika.mobile.room.avroom.widget.redpackage.LuckyBagFloatView;
import com.dika.mobile.room.avroom.widget.room.InterfaceC١٥٨٧;
import com.dika.mobile.room.avroom.widget.room.RoomBannerViewPager;
import com.dika.mobile.room.avroom.widget.room.RoomMissionUpdateView;
import com.dika.mobile.room.avroom.widget.room.RunnableC١٥٨٠;
import com.dika.mobile.room.avroom.widget.room.StarTaskFloatView;
import com.dika.mobile.room.avroom.widget.room.VideoLiveTaskFloatView;
import com.dika.mobile.room.avroom.widget.room.VideoWaterMarkView;
import com.dika.mobile.room.avroom.widget.turntable.TurntableFloatView;
import com.dika.mobile.room.dialog.pk.PkPreparedStartDialog;
import com.dika.mobile.room.dialog.pk.PkPreparedStartSearchDialog;
import com.dika.mobile.room.gift.widget.GiftPagerSelector;
import com.dika.mobile.room.model.C١٦٢٧;
import com.dika.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.dika.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.dika.mobile.ui.me.setting.activity.FeedbackActivity;
import com.dika.mobile.ui.me.shopping.activity.DressUpMallActivity;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.erban.databinding.FragmentVideoMasterRoomDetailBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.BlockInfo;
import com.tongdaxing.xchat_core.bean.CheckImageInfo;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.gift.IGiftCore;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.MicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.RoomTicketInfo;
import com.tongdaxing.xchat_core.bean.room.VideoWaterMarkInfo;
import com.tongdaxing.xchat_core.faceu.surface.SurfaceSource;
import com.tongdaxing.xchat_core.listener.SkipRoomInterceptorDelegate;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.CheckFaceAble;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_core.manager.sticker.StickerGiftManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٠١٨.AbstractC٢٤٤٠;
import p٠٧٦.C٢٨٢٨;
import p٠٨٥.C٢٨٥٢;
import p٢١١.C٣٥٠٩;
import p٢٤٦.AbstractC٣٧١٥;
import p٢٦٠.C٣٧٦٢;
import p٢٦٠.C٣٧٦٣;
import p٢٦٠.C٣٧٦٦;
import p٢٦٠.C٣٧٦٨;
import p٢٦٠.C٣٧٧٠;
import p٢٦٠.C٣٧٧١;
import p٢٦٠.C٣٧٧٣;
import p٢٦٠.InterfaceC٣٧٦٤;
import p٢٦٠.InterfaceC٣٧٧٢;
import p٢٦٩.InterfaceC٣٨٠٤;
import p٢٦٩.InterfaceC٣٨٠٨;
import p٣١٩.C٤١٤٤;
import p٣١٩.C٤١٤٦;
import p٣١٩.InterfaceC٤١٤٣;
import p٣٢٠.InterfaceC٤١٥١;
import p٣٢٠.InterfaceC٤١٥٢;
import p٣٤٧.C٤٢٩٥;
import p٣٤٧.InterfaceC٤٢٨٥;

@CreatePresenter(VideoRoomDetailPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Host / Master
 * Detected Roles: Video Live Room (Camera / Stream), Room Master / Host Perspective, Room Moderator / Banned / Blacklisted, PK Team Leader vs Challenger, VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: PaidLiveDetailDialog, PaidLiveListDetailDialog, PaidLivePrepareDialog, paidLiveDetailDialog, paidLivePrepareDialog, isRoomOwner, RoomManagerListActivity, PkPreparedStartDialog
 * Key Role Branches:
 *   - L221 [PK Role]: if (pkPreparedStartDialog != null) {
 *   - L646 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) {
 *   - L1010 [Host / Master / Slave]: if (micPosition == 1) {
 *   - L1087 [PK Role]: if (pkPreparedStartDialog != null) {
 */
public final class VideoRoomMasterDetailFragment extends AbstractC١٥٠٤ implements InterfaceC٣٧٦٤, InterfaceC٣٨٠٨, InterfaceC٣٨٠٤, InterfaceC٣٧٧٢, InterfaceC٤٢٨٥, InterfaceC٤١٤٣, InterfaceC٤١٥١, InterfaceC٤١٥٢, InterfaceC١٥٨٧ {

    public RunnableC١٤٩٨ f٤٦٢٩;

    public C٣٧٧٣ f٤٦٣٠;

    public RunnableC١٤٩٨ f٤٦٣١;

    public FragmentVideoMasterRoomDetailBinding f٤٦٣٢;

    public PkPreparedStartDialog f٤٦٣٣;

    public C٣٧٦٦ f٤٦٣٤;

    public C٤١٤٤ f٤٦٣٥;

    public boolean f٤٦٣٦;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.dika.mobile.room.avroom.fragment.video.रझॵऋ] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.dika.mobile.room.avroom.fragment.video.रझॵऋ] */
    public VideoRoomMasterDetailFragment() {
        final int i = 0;
        this.f٤٦٣١ = new Runnable(this) { // from class: com.dika.mobile.room.avroom.fragment.video.रझॵऋ

            public final /* synthetic */ VideoRoomMasterDetailFragment f٤٦٩٥;

            {
                this.f٤٦٩٥ = this;
            }

            public final void run() throws IllegalStateException {
                switch (i) {
                    case 0:
                        HomeRoom staredPkInviteInfo = AvRoomDataManager.get().getStaredPkInviteInfo();
                        AvRoomDataManager.get().setStaredPkInviteInfo((HomeRoom) null);
                        this.f٤٦٩٥.m٤٦١١(staredPkInviteInfo);
                        break;
                    default:
                        SkipRoomInterceptorDelegate skipRoomInterceptorDelegate = this.f٤٦٩٥;
                        skipRoomInterceptorDelegate.toast(skipRoomInterceptorDelegate.getString(R.string.pk_render_video_error));
                        ((VideoRoomDetailPresenter) skipRoomInterceptorDelegate.getMvpPresenter()).m٥٧٧٠(false);
                        break;
                }
            }
        };
        final int i2 = 1;
        this.f٤٦٢٩ = new Runnable(this) { // from class: com.dika.mobile.room.avroom.fragment.video.रझॵऋ

            public final /* synthetic */ VideoRoomMasterDetailFragment f٤٦٩٥;

            {
                this.f٤٦٩٥ = this;
            }

            public final void run() throws IllegalStateException {
                switch (i2) {
                    case 0:
                        HomeRoom staredPkInviteInfo = AvRoomDataManager.get().getStaredPkInviteInfo();
                        AvRoomDataManager.get().setStaredPkInviteInfo((HomeRoom) null);
                        this.f٤٦٩٥.m٤٦١١(staredPkInviteInfo);
                        break;
                    default:
                        SkipRoomInterceptorDelegate skipRoomInterceptorDelegate = this.f٤٦٩٥;
                        skipRoomInterceptorDelegate.toast(skipRoomInterceptorDelegate.getString(R.string.pk_render_video_error));
                        ((VideoRoomDetailPresenter) skipRoomInterceptorDelegate.getMvpPresenter()).m٥٧٧٠(false);
                        break;
                }
            }
        };
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBindingInflate = FragmentVideoMasterRoomDetailBinding.inflate(layoutInflater, viewGroup, false);
        this.f٤٦٣٢ = fragmentVideoMasterRoomDetailBindingInflate;
        if (fragmentVideoMasterRoomDetailBindingInflate == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        ConstraintLayout root = fragmentVideoMasterRoomDetailBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return -1;
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        C٢٨٢٨ r0 = C٢٨٢٨.m٩١٨٧();
        if (this.f٤٦٣٢ == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r0.m٩١٩٠();
        r0.f١٠٨١٥ = null;
        PkPreparedStartDialog pkPreparedStartDialog = this.f٤٦٣٣;
        if (pkPreparedStartDialog != null) { // [ROLE: PK Role]
            pkPreparedStartDialog.dismiss();
            this.f٤٦٣٣ = null;
        }
        m٤٥٦٤();
        StickerGiftManager.clearStickerGiftQueue();
        if (this.f٤٦٣١ != null) {
            Handler delayHandler = AvRoomDataManager.get().getDelayHandler();
            RunnableC١٤٩٨ r1 = this.f٤٦٣١;
            Intrinsics.ञड़ख़ॡ(r1);
            delayHandler.removeCallbacks(r1);
            this.f٤٦٣١ = null;
        }
        if (this.f٤٦٢٩ != null) {
            Handler delayHandler2 = AvRoomDataManager.get().getDelayHandler();
            RunnableC١٤٩٨ r2 = this.f٤٦٢٩;
            Intrinsics.ञड़ख़ॡ(r2);
            delayHandler2.removeCallbacks(r2);
            this.f٤٦٢٩ = null;
        }
        super.onDestroyView();
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void onResume() {
        super.onResume();
        if (this.f٤٦٣٦) {
            FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
            if (fragmentVideoMasterRoomDetailBinding == null) {
                Intrinsics.थछबॼ("mBinding");
                throw null;
            }
            fragmentVideoMasterRoomDetailBinding.microContainer.m٥١٩٥();
        } else {
            this.f٤٦٣٦ = true;
        }
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding2 = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding2 != null) {
            fragmentVideoMasterRoomDetailBinding2.musicPlay.m٤١٣٦();
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤, p٢٥٧.AbstractC٣٧٤٧
    public final void onSetListener() {
        super.onSetListener();
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoMasterRoomDetailBinding.rtdView.setOnClickListener(new ViewOnClickListenerC١٤٩٩(this, 0));
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding2 = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoMasterRoomDetailBinding2.pkConnectWait.m٥٢٥٩(this);
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding3 = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding3 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoMasterRoomDetailBinding3.microContainer.m٥١٨٤(this);
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding4 = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding4 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoMasterRoomDetailBinding4.pkPageInfo.f٥٤٤٤.pkDetailInvitee.m٥٢٧١(this);
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding5 = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding5 != null) {
            fragmentVideoMasterRoomDetailBinding5.waterMark.m٥٣١٥(this);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C٢٨٢٨ r5 = C٢٨٢٨.m٩١٨٧();
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r5.m٩١٨٨(fragmentVideoMasterRoomDetailBinding.lianMicFrame);
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding2 = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        ConstraintLayout constraintLayout = fragmentVideoMasterRoomDetailBinding2.clMasterRoot;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "clMasterRoot");
        if (!constraintLayout.isLaidOut() || constraintLayout.isLayoutRequested()) {
            constraintLayout.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC٠١٧٥(this, 1));
            return;
        }
        constraintLayout.getHeight();
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding3 = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding3 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        int bottom = fragmentVideoMasterRoomDetailBinding3.tvHour.getBottom();
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding4 = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding4 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        int top = fragmentVideoMasterRoomDetailBinding4.messageView.getTop();
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding5 = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding5 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoMasterRoomDetailBinding5.bottomView.getTop();
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding6 = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding6 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        VideoWaterMarkView videoWaterMarkView = fragmentVideoMasterRoomDetailBinding6.waterMark;
        videoWaterMarkView.f٥٥٥٩ = bottom;
        videoWaterMarkView.f٥٥٥٤ = top;
        videoWaterMarkView.post(new RunnableC١٥٨٠(videoWaterMarkView, 5));
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding7 = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding7 != null) {
            fragmentVideoMasterRoomDetailBinding7.waterMark.setDialogTopMargin(top);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // p٢٦٩.InterfaceC٣٨٠٤
    public final void mo١٠٩١٣() {
        this.f٤٦٣٣ = null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final RoomMissionUpdateView mo١٠٦٦٣() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RoomMissionUpdateView roomMissionUpdateView = fragmentVideoMasterRoomDetailBinding.roomMissionView;
        Intrinsics.checkNotNullExpressionValue(roomMissionUpdateView, "roomMissionView");
        return roomMissionUpdateView;
    }

    @Override // p٢٦٩.InterfaceC٣٨٠٤
    public final void mo١٠٩١٤(HomeRoom homeRoom) {
        Intrinsics.checkNotNullParameter(homeRoom, "homeRoom");
        getDialogManager().अधबह();
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٨٥(homeRoom);
    }

    public final void m٤٥٦٤() {
        AvRoomDataManager.get().setStaredPkInviteInfo((HomeRoom) null);
        if (this.f٤٦٣١ != null) {
            Handler delayHandler = AvRoomDataManager.get().getDelayHandler();
            RunnableC١٤٩٨ r2 = this.f٤٦٣١;
            Intrinsics.ञड़ख़ॡ(r2);
            delayHandler.removeCallbacks(r2);
        }
        C٣٧٦٦ r0 = this.f٤٦٣٤;
        if (r0 != null) {
            r0.f١٣٥٢٦.षग़य़ख(r0, C٣٧٦٦.f١٣٥٢٢[0], (Object) null);
            C٣٧٦٦ r1 = this.f٤٦٣٤;
            Intrinsics.ञड़ख़ॡ(r1);
            r1.dismiss();
            this.f٤٦٣٤ = null;
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final /* bridge */ /* synthetic */ RoomLevelTaskFloatView mo١٠٦٧٠() {
        return null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final VideoLiveTaskFloatView mo١٠٦٧٢() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding != null) {
            return fragmentVideoMasterRoomDetailBinding.videoLiveTask;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final AbstractC٣٧١٥ mo١٠٦٧٣() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        VideoMasterBottomView videoMasterBottomView = fragmentVideoMasterRoomDetailBinding.bottomView;
        Intrinsics.checkNotNullExpressionValue(videoMasterBottomView, "bottomView");
        return videoMasterBottomView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final ComingMsgView mo١٠٦٧٤() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        ComingMsgView comingMsgView = fragmentVideoMasterRoomDetailBinding.cmvMsg;
        Intrinsics.checkNotNullExpressionValue(comingMsgView, "cmvMsg");
        return comingMsgView;
    }

    @Override // p٢٦٩.InterfaceC٣٨٠٤
    public final void mo١٠٩١٥() {
        C٣٧٧١.f١٣٥٤٣.getClass();
        C٣٧٧١ r0 = new C٣٧٧١();
        r0.f١٣٥٤٥.षग़य़ख(r0, C٣٧٧١.f١٣٥٤٤[0], this);
        showDialogFragment(r0);
    }

    @Override // p٢٦٩.InterfaceC٣٨٠٤
    public final void mo١٠٩١٦() {
        C٣٧٦٣.f١٣٥١٥.getClass();
        C٣٧٦٣ r0 = new C٣٧٦٣();
        r0.f١٣٥١٦.षग़य़ख(r0, C٣٧٦٣.f١٣٥١٤[0], this);
        showDialogFragment(r0);
    }

    @Override // p٣٢٠.InterfaceC٤١٥١
    public final void mo١١٢٩٩() {
        showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) new PaidLiveListDetailDialog());
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٧٧() {
        super.mo١٠٦٧٧();
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoMasterRoomDetailBinding.microContainer.m٥١٩٥();
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٨٣(-1, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٣٢٠.InterfaceC٤١٥١
    public final void mo١١٣٠٠() {
        ((VideoRoomDetailPresenter) getMvpPresenter()).f٦٠٣٤.getClass();
        RoomInfo roomInfo = C١٦٢٧.m٥٥٩٥();
        if (roomInfo == null || !roomInfo.isOpenFeeRoom() || roomInfo.getEnterRoomGift() == null) {
            return;
        }
        getDialogManager().ऍरछय(getString(R.string.please_confirm_stop_fee_room), true, new C١١٦٧(2, this, roomInfo));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.room.dialog.pk.PkPreparedStartSearchDialog, java.lang.Object] */
    @Override // p٢٦٩.InterfaceC٣٨٠٤
    public final void mo١٠٩١٧() {
        PkPreparedStartSearchDialog.f٥٧٢٦.getClass();
        ?? pkPreparedStartSearchDialog = new PkPreparedStartSearchDialog();
        pkPreparedStartSearchDialog.f٥٧٢٨.षग़य़ख((Object) pkPreparedStartSearchDialog, PkPreparedStartSearchDialog.f٥٧٢٥[0], this);
        showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) pkPreparedStartSearchDialog);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final GiftLazyView mo١٠٦٧٨() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        GiftLazyView giftLazyView = fragmentVideoMasterRoomDetailBinding.giftView;
        Intrinsics.checkNotNullExpressionValue(giftLazyView, "giftView");
        return giftLazyView;
    }

    @Override // p٢٦٩.InterfaceC٣٨٠٤
    public final void mo١٠٩١٨() {
        PkPreparedStartDialog.f٥٧١٩.getClass();
        PkPreparedStartDialog pkPreparedStartDialog = new PkPreparedStartDialog();
        this.f٤٦٣٣ = pkPreparedStartDialog;
        pkPreparedStartDialog.f٥٧٢٤.षग़य़ख(pkPreparedStartDialog, PkPreparedStartDialog.f٥٧١٨[0], this);
        showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) this.f٤٦٣٣);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٨٠() throws IllegalStateException {
        boolean zIsInLianMicro = AvRoomDataManager.get().isInLianMicro();
        if (zIsInLianMicro) {
            toast(getString(R.string.current_in_link_during_can_not_open_pk));
        }
        if (zIsInLianMicro) {
            return;
        }
        boolean zIsRoomTicketMode = AvRoomDataManager.get().isRoomTicketMode();
        if (zIsRoomTicketMode) {
            toast(getString(R.string.current_in_ticket_during_can_not_open_pk));
        }
        if (zIsRoomTicketMode) {
            return;
        }
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        boolean z = fragmentVideoMasterRoomDetailBinding.pkConnectWait.f٥٤١٤;
        if (z) {
            toast(getString(R.string.pk_wait));
        }
        if (z) {
            return;
        }
        if (AvRoomDataManager.get().isStaredPkState()) {
            C٣٧٦٨.f١٣٥٣١.getClass();
            C٣٧٦٨ r0 = new C٣٧٦٨();
            r0.f١٣٥٣٤.षग़य़ख(r0, C٣٧٦٨.f١٣٥٣٠[0], this);
            showDialogFragment(r0);
            return;
        }
        HomeRoom staredPkInviteInfo = AvRoomDataManager.get().getStaredPkInviteInfo();
        if (staredPkInviteInfo != null) {
            m٤٦٠٠(staredPkInviteInfo);
            return;
        }
        PkPreparedStartDialog.f٥٧١٩.getClass();
        PkPreparedStartDialog pkPreparedStartDialog = new PkPreparedStartDialog();
        this.f٤٦٣٣ = pkPreparedStartDialog;
        pkPreparedStartDialog.f٥٧٢٤.षग़य़ख(pkPreparedStartDialog, PkPreparedStartDialog.f٥٧١٨[0], this);
        showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) this.f٤٦٣٣);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v24, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.room.avroom.dialog.paid.PaidLivePrepareDialog, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v26, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.room.avroom.dialog.paid.PaidLiveDetailDialog, java.lang.Object] */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٨١(RoomFunctionBean roomFunctionBean) throws IllegalStateException {
        boolean z;
        boolean z2;
        int i = 0;
        Intrinsics.checkNotNullParameter(roomFunctionBean, "bean");
        RoomFunctionEnum functionType = roomFunctionBean.getFunctionType();
        switch (functionType == null ? -1 : AbstractC١٤٩٢.f٤٦٨٣[functionType.ordinal()]) {
            case 1:
                this.f٤٦٣٦ = false;
                FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
                if (fragmentVideoMasterRoomDetailBinding != null) {
                    fragmentVideoMasterRoomDetailBinding.musicPlay.m٤١٣٣();
                    return;
                } else {
                    Intrinsics.थछबॼ("mBinding");
                    throw null;
                }
            case 2:
                VideoWaterMarkInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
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
            case 3:
                FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding2 = this.f٤٦٣٢;
                if (fragmentVideoMasterRoomDetailBinding2 == null) {
                    Intrinsics.थछबॼ("mBinding");
                    throw null;
                }
                fragmentVideoMasterRoomDetailBinding2.microContainer.getClass();
                RtcEngineManager.get().switchCamera();
                return;
            case 4:
                mo١٠٦٩٣();
                return;
            case 5:
                m١٠٦٧٦();
                return;
            case 6:
                ((VideoRoomDetailPresenter) getMvpPresenter()).f٦٠٣٤.getClass();
                RoomInfo roomInfo = C١٦٢٧.m٥٥٩٥();
                if (roomInfo == null) {
                    return;
                }
                FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding3 = this.f٤٦٣٢;
                if (fragmentVideoMasterRoomDetailBinding3 == null) {
                    Intrinsics.थछबॼ("mBinding");
                    throw null;
                }
                if (fragmentVideoMasterRoomDetailBinding3.pkConnectWait.f٥٤١٤ || AvRoomDataManager.get().isStaredPkState()) {
                    toast(getString(R.string.current_in_pk_during_can_not_open_ticket));
                    return;
                }
                if (roomInfo.isOpenFeeRoom()) {
                    PaidLiveDetailDialog.f٤٤٨٩.getClass();
                    ?? paidLiveDetailDialog = new PaidLiveDetailDialog();
                    paidLiveDetailDialog.f٤٤٩١.षग़य़ख((Object) paidLiveDetailDialog, PaidLiveDetailDialog.f٤٤٨٨[0], this);
                    showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) paidLiveDetailDialog);
                    return;
                }
                PaidLivePrepareDialog.f٤٤٩٨.getClass();
                ?? paidLivePrepareDialog = new PaidLivePrepareDialog();
                paidLivePrepareDialog.f٤٥٠٠.षग़य़ख((Object) paidLivePrepareDialog, PaidLivePrepareDialog.f٤٤٩٩[0], this);
                showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) paidLivePrepareDialog);
                return;
            case 7:
                if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) { // [ROLE: Host / Master / Slave]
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
            case 8:
                int i2 = RoomManagerListActivity.f٤٣١٥;
                Context context = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context, "mContext");
                Intrinsics.checkNotNullParameter(context, "context");
                context.startActivity(new Intent(context, RoomManagerListActivity.class));
                return;
            case 9:
                int i3 = AudioRoomBlackListActivity.f٤٢٨٥;
                Context context2 = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context2, "mContext");
                kotlin.reflect.फ़घझओ.थणतख़(context2);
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
                int i4 = DressUpMallActivity.f٦٥٢٧;
                Context context3 = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context3, "mContext");
                नखऴॴ.ञठऐॻ(context3);
                if (DemoCache.readHasClickRoomMall()) {
                    return;
                }
                DemoCache.clickRoomMall();
                FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding4 = this.f٤٦٣٢;
                if (fragmentVideoMasterRoomDetailBinding4 == null) {
                    Intrinsics.थछबॼ("mBinding");
                    throw null;
                }
                VideoMasterBottomView videoMasterBottomView = fragmentVideoMasterRoomDetailBinding4.bottomView;
                Intrinsics.checkNotNullExpressionValue(videoMasterBottomView, "bottomView");
                videoMasterBottomView.mo١٠٦٠١();
                return;
            case 13:
                FirebaseStatisticManager.onFirebaseEvent("room_tools_sticker_click");
                if (AvRoomDataManager.get().hasMemberInPk()) {
                    C١٣٠٧.m٣٥٤١(getString(R.string.room_water_mark_in_pk), new Object[0]);
                    return;
                }
                FirebaseStatisticManager.onFirebaseEvent("sticker_type_menu_show");
                VideoWaterMarkInfo videoWaterMarkInfo = DemoCache.readVideoWaterMarkInfo();
                if (videoWaterMarkInfo == null) {
                    z = false;
                    z2 = false;
                } else {
                    VideoWaterMarkInfo videoWaterMarkInfo2 = videoWaterMarkInfo.portraitMode != null ? videoWaterMarkInfo : null;
                    if (videoWaterMarkInfo2 != null) {
                        int i5 = videoWaterMarkInfo2.markType;
                        z = true;
                        z2 = i5 == 0;
                        if (i5 != 1) {
                            z = false;
                        }
                    } else {
                        z = false;
                        z2 = false;
                    }
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(new ॼॴतअ.षग़य़ख(getString(z2 ? R.string.room_water_mark_txt2 : R.string.room_water_mark_txt1), new C١٥٠٦(this, 4)));
                arrayList.add(new ॼॴतअ.षग़य़ख(getString(z ? R.string.room_water_mark_img2 : R.string.room_water_mark_img1), new C١٥٠٦(this, i)));
                getDialogManager().ॿशऔठ(getString(R.string.la), arrayList);
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٨٤() {
        C٢٨٥٢ r0 = new C٢٨٥٢();
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r0.m٩٢١٢(fragmentVideoMasterRoomDetailBinding.clMasterRoot);
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding2 = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r0.m٩٢١٥(fragmentVideoMasterRoomDetailBinding2.clMasterRoot.getId(), AbstractC٢٤٤٠.m٨٣٤٥(requireContext()));
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding3 = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding3 != null) {
            r0.m٩٢١١(fragmentVideoMasterRoomDetailBinding3.clMasterRoot);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٣١٩.InterfaceC٤١٤٣
    public final void mo١١٢٧٨() {
        if (AvRoomDataManager.get().isStaredPkState()) {
            getDialogManager().ऍरछय(getString(R.string.pk_during_quit_room_tip), true, new C١٥٠٦(this, 3));
        } else {
            LogUtil.i("room_log ---> IM", "exit room -- 用户主动退出房间。");
            m٤٨٥٤();
        }
        CheckFaceAble.Companion.getInstance().removeVideoRunnable();
    }

    @Override // p٢٦٩.InterfaceC٣٨٠٤
    public final void mo١٠٩١٩(HomeRoom homeRoom) {
        Intrinsics.checkNotNullParameter(homeRoom, "homeRoom");
        getDialogManager().अधबह();
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٨٢(homeRoom);
    }

    @Override // p٢٦٩.InterfaceC٣٨٠٤
    public final void mo١٠٩٢٠() {
        getDialogManager().अधबह();
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٧٧();
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final DrawableTextView mo٤٨٣٨() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding != null) {
            return fragmentVideoMasterRoomDetailBinding.tvHour;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final DrawableTextView mo١٠٦٩٠() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        DrawableTextView drawableTextView = fragmentVideoMasterRoomDetailBinding.tvTopTime;
        Intrinsics.checkNotNullExpressionValue(drawableTextView, "tvTopTime");
        return drawableTextView;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final StarTaskFloatView mo٤٨٤٠() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding != null) {
            return fragmentVideoMasterRoomDetailBinding.starTask;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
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
        getDialogManager().ऍरछय(getString(R.string.please_confirm_start_fee_room), true, new C١٥٠٣(this, giftInfo, roomInfo, 0));
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨٠٩(RoomTicketInfo roomTicketInfo) {
        if (roomTicketInfo == null) {
            return;
        }
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding != null) {
            fragmentVideoMasterRoomDetailBinding.rtdView.m٥٣٠٦(roomTicketInfo.getTotalCount(), ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٩٣());
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // p٢٦٩.InterfaceC٣٨٠٤
    public final void mo١٠٩٢١(HomeRoom homeRoom) {
        Intrinsics.checkNotNullParameter(homeRoom, "homeRoom");
        getDialogManager().अधबह();
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٩٦(homeRoom);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LudoGameFloatView mo١٠٧٠٠() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LudoGameFloatView ludoGameFloatView = fragmentVideoMasterRoomDetailBinding.ludoGame;
        Intrinsics.checkNotNullExpressionValue(ludoGameFloatView, "ludoGame");
        return ludoGameFloatView;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤, p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٠٤(RoomInfo roomInfo) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        super.mo١٠٧٠٤(roomInfo);
        if (roomInfo.isOpenFeeRoom()) {
            ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٨٦(roomInfo);
        }
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoMasterRoomDetailBinding.bottomView.f٤٨٤٢.ivPk.setVisibility(0);
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding2 = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        VideoWaterMarkView videoWaterMarkView = fragmentVideoMasterRoomDetailBinding2.waterMark;
        videoWaterMarkView.getClass();
        if (AvRoomDataManager.get().is720P()) {
            videoWaterMarkView.f٥٥٤٥ = 720;
            videoWaterMarkView.f٥٥٤٤ = 1280;
        } else {
            videoWaterMarkView.f٥٥٤٥ = 352;
            videoWaterMarkView.f٥٥٤٤ = 640;
        }
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٩٩();
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٩٤();
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final PkPageDetailView mo٤٨٤٤() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding != null) {
            return fragmentVideoMasterRoomDetailBinding.pkPageInfo;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final RecycledImageView mo٤٨٤٥() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding != null) {
            return fragmentVideoMasterRoomDetailBinding.ivMission;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧, com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo١٠٧٠٧(String str, String str2, CheckImageInfo checkImageInfo) {
        Intrinsics.checkNotNullParameter(str, "requestTag");
        Intrinsics.checkNotNullParameter(checkImageInfo, "checkImageInfo");
        if (checkImageInfo.getSuggestion() == 0) {
            if (str.equals("ROOM_PHOTO")) {
                IMNetEaseManager.get().sendImageMsg(str2);
            } else if (str.equals("VideoWaterMark")) {
                getDialogManager().षग़य़ख();
                FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
                if (fragmentVideoMasterRoomDetailBinding == null) {
                    Intrinsics.थछबॼ("mBinding");
                    throw null;
                }
                fragmentVideoMasterRoomDetailBinding.waterMark.m٥٣٢٠(str2);
            }
        } else if (StringUtils.isNotEmpty(checkImageInfo.getErrmsg())) {
            toast(checkImageInfo.getErrmsg());
        } else {
            toast(R.string.check_image_error);
        }
        getDialogManager().षग़य़ख();
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final RoomBannerViewPager mo١٠٧٠٨() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RoomBannerViewPager roomBannerViewPager = fragmentVideoMasterRoomDetailBinding.icRoomBanner;
        Intrinsics.checkNotNullExpressionValue(roomBannerViewPager, "icRoomBanner");
        return roomBannerViewPager;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final DrawableTextView mo٤٨٤٦() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding != null) {
            return fragmentVideoMasterRoomDetailBinding.tvContributeNum;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤, p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧١٠(RoomEvent roomEvent) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(roomEvent, "roomEvent");
        if (getMvpPresenter() != null) {
            int event = roomEvent.getEvent();
            IMChatRoomMember iMChatRoomMember = null;
            if (event != 1) {
                if (event == 6) {
                    ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٩٩();
                    m٤٥٦٤();
                    if (roomEvent.getMicPosition() == 1) {
                        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
                        if (fragmentVideoMasterRoomDetailBinding == null) {
                            Intrinsics.थछबॼ("mBinding");
                            throw null;
                        }
                        fragmentVideoMasterRoomDetailBinding.waterMark.m٥٣٢٣();
                    }
                } else if (event == 9) {
                    m٤٥٦٤();
                    m٤٦٠٥();
                    if (roomEvent.getMicPosition() == 1) {
                        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding2 = this.f٤٦٣٢;
                        if (fragmentVideoMasterRoomDetailBinding2 == null) {
                            Intrinsics.थछबॼ("mBinding");
                            throw null;
                        }
                        fragmentVideoMasterRoomDetailBinding2.waterMark.m٥٣١٨();
                    }
                } else if (event == 41) {
                    ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٩٩();
                    m٤٥٦٤();
                    if (AvRoomDataManager.get().hasMemberInPk()) {
                        m٤٦٠٥();
                        IMChatRoomMember pkInfo = AvRoomDataManager.get().getPkInfo();
                        if (pkInfo != null) {
                            int durationSecond = pkInfo.getDurationSecond();
                            if (1 <= durationSecond && durationSecond < 481) {
                                iMChatRoomMember = pkInfo;
                            }
                            if (iMChatRoomMember != null) {
                                m٤٦١٢();
                            }
                        }
                    } else {
                        m٤٦١٢();
                    }
                } else if (event == 101) {
                    int micPosition = AvRoomDataManager.get().getMicPosition(roomEvent.getUid());
                    if (micPosition == 1) { // [ROLE: Host / Master / Slave]
                        mo١١٤٥٢(micPosition);
                    }
                } else if (event == 119) {
                    LogUtil.i("room_log ---> IM", "exit room --VIDEO_ROOM_SWITCH_BACKGROUND_TIMEOUT -- 用户切换到后台超过两分钟导致的退房处理。");
                    m٤٨٥٤();
                } else if (event == 66) {
                    Bundle renderBundle = roomEvent.getRenderBundle();
                    Intrinsics.checkNotNullExpressionValue(renderBundle, "getRenderBundle(...)");
                    LogUtil.i("room_log ---> IM", "parseFirstFrameEvent --> START");
                    int i = renderBundle.getInt("KEY_FRAME_TYPE", 1);
                    int i2 = renderBundle.getInt("KEY_RENDER_RESOURCE", 1);
                    LogUtil.i("room_log ---> IM", "parseFirstFrameEvent --> frameType : " + i + " ; renderResource : " + i2);
                    if (i == 2 && i2 == 2) {
                        long j = renderBundle.getLong("KEY_UID", 0L);
                        LogUtil.i("room_log ---> IM", "parseFirstFrameEvent --> uid : " + j);
                        RoomQueueInfo roomQueueMemberInfoByMicPosition = AvRoomDataManager.get().getRoomQueueMemberInfoByMicPosition(1);
                        if ((roomQueueMemberInfoByMicPosition != null ? roomQueueMemberInfoByMicPosition.mChatRoomMember : null) != null) {
                            IMChatRoomMember iMChatRoomMember2 = roomQueueMemberInfoByMicPosition.mChatRoomMember;
                            Intrinsics.ञड़ख़ॡ(iMChatRoomMember2);
                            if (Intrinsics.ओथऱछ(iMChatRoomMember2.getAccount(), String.valueOf(j))) {
                                LogUtil.i("room_log ---> IM", "parseFirstFrameEvent --> roomPkMatchReady : roomPkMatchReady");
                                ((VideoRoomDetailPresenter) getMvpPresenter()).f٦١٩٧ = 0;
                                ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٩٥();
                            }
                        }
                    }
                } else if (event == 67) {
                    String roomId = roomEvent.getRoomId();
                    String clientType = roomEvent.getClientType();
                    ((VideoRoomDetailPresenter) getMvpPresenter()).f٦٠٣٤.getClass();
                    RoomInfo roomInfo = C١٦٢٧.m٥٥٩٥();
                    if (roomInfo != null) {
                        Intrinsics.ञड़ख़ॡ(roomId);
                        if (Long.parseLong(roomId) == roomInfo.getRoomId()) {
                            Intrinsics.ञड़ख़ॡ(clientType);
                            if (Integer.parseInt(clientType) == 1) {
                                LogUtil.i("room_log ---> IM", "exit room -- CODE_FORCE_ON_LIVE clientType : ".concat(clientType));
                                IMNetEaseManager.get().exitRoom((ॺएतय.ओथऱछ) null);
                                finish();
                            }
                        }
                    }
                } else if (event == 86) {
                    ((VideoRoomDetailPresenter) getMvpPresenter()).f٦٠٣٤.getClass();
                    RoomInfo roomInfo2 = C١٦٢٧.m٥٥٩٥();
                    GiftInfo giftInfoFindGiftInfoById = CoreManager.getCore(IGiftCore.class).findGiftInfoById(roomEvent.getGiftId());
                    if (giftInfoFindGiftInfoById != null && roomInfo2 != null) {
                        roomInfo2.setEnterRoomGift(giftInfoFindGiftInfoById);
                        roomInfo2.setFeeRoomStatus(roomEvent.getStatus());
                        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding3 = this.f٤٦٣٢;
                        if (fragmentVideoMasterRoomDetailBinding3 == null) {
                            Intrinsics.थछबॼ("mBinding");
                            throw null;
                        }
                        fragmentVideoMasterRoomDetailBinding3.rtdView.m٥٣٠٦(0, roomInfo2.isOpenFeeRoom());
                    }
                } else if (event == 87) {
                    FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding4 = this.f٤٦٣٢;
                    if (fragmentVideoMasterRoomDetailBinding4 == null) {
                        Intrinsics.थछबॼ("mBinding");
                        throw null;
                    }
                    fragmentVideoMasterRoomDetailBinding4.rtdView.m٥٣٠٦(roomEvent.getFeeRoomReceiveSum(), ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٩٣());
                } else if (event == 113) {
                    C٣٥٠٩ r0 = C٣٧٦٢.f١٣٥٠٤;
                    HomeRoom homeRoom = roomEvent.getHomeRoom();
                    Intrinsics.checkNotNullExpressionValue(homeRoom, "getHomeRoom(...)");
                    r0.getClass();
                    Intrinsics.checkNotNullParameter(homeRoom, "homeRoom");
                    C٣٧٦٢ r1 = new C٣٧٦٢();
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("INVITE_USER", homeRoom);
                    r1.setArguments(bundle);
                    r1.f١٣٥٠٥.षग़य़ख(r1, C٣٧٦٢.f١٣٥٠٣[0], this);
                    showDialogFragment(r1);
                    PkPreparedStartDialog pkPreparedStartDialog = this.f٤٦٣٣;
                    if (pkPreparedStartDialog != null) { // [ROLE: PK Role]
                        pkPreparedStartDialog.dismiss();
                        this.f٤٦٣٣ = null;
                    }
                } else if (event != 114) {
                    switch (event) {
                        case 54:
                            boolean zIsLianMicroAgree = roomEvent.isLianMicroAgree();
                            ((VideoRoomDetailPresenter) getMvpPresenter()).getClass();
                            BaseRoomDetailPresenter.m٥٦٢٦(false);
                            ((VideoRoomDetailPresenter) getMvpPresenter()).getClass();
                            BaseRoomDetailPresenter.m٥٦٣٨(zIsLianMicroAgree);
                            break;
                        case 55:
                            RoomMicroApplyInfo roomMicroApplyInfo = roomEvent.getRoomMicroApplyInfo();
                            if (roomMicroApplyInfo != null && roomMicroApplyInfo.getUserInfo() != null) {
                                FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding5 = this.f٤٦٣٢;
                                if (fragmentVideoMasterRoomDetailBinding5 == null) {
                                    Intrinsics.थछबॼ("mBinding");
                                    throw null;
                                }
                                fragmentVideoMasterRoomDetailBinding5.micContainerView.setOnClickListener(new ViewOnClickListenerC١٤٩٩(this, 1));
                                FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding6 = this.f٤٦٣٢;
                                if (fragmentVideoMasterRoomDetailBinding6 == null) {
                                    Intrinsics.थछबॼ("mBinding");
                                    throw null;
                                }
                                fragmentVideoMasterRoomDetailBinding6.micContainerView.setupMicContainerView(roomMicroApplyInfo.getUserInfo().getAvatar());
                            }
                            RoomMicroApplyInfo roomMicroApplyInfo2 = roomEvent.getRoomMicroApplyInfo();
                            Intrinsics.checkNotNullExpressionValue(roomMicroApplyInfo2, "getRoomMicroApplyInfo(...)");
                            mo٥٧٢٢(roomMicroApplyInfo2);
                            break;
                        case 56:
                        case 57:
                            RoomMicroApplyInfo roomMicroApplyInfo3 = roomEvent.getRoomMicroApplyInfo();
                            Intrinsics.checkNotNullExpressionValue(roomMicroApplyInfo3, "getRoomMicroApplyInfo(...)");
                            mo٥٧٢٢(roomMicroApplyInfo3);
                            break;
                        default:
                            switch (event) {
                                case 104:
                                    m٤٥٦٤();
                                    m٤٦٠٥();
                                    FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding7 = this.f٤٦٣٢;
                                    if (fragmentVideoMasterRoomDetailBinding7 == null) {
                                        Intrinsics.थछबॼ("mBinding");
                                        throw null;
                                    }
                                    fragmentVideoMasterRoomDetailBinding7.waterMark.m٥٣١٨();
                                    Handler delayHandler = AvRoomDataManager.get().getDelayHandler();
                                    RunnableC١٤٩٨ r2 = this.f٤٦٢٩;
                                    Intrinsics.ञड़ख़ॡ(r2);
                                    delayHandler.postDelayed(r2, 45000L);
                                    break;
                                    break;
                                case 105:
                                    m٤٥٦٤();
                                    m٤٦٠٥();
                                    FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding8 = this.f٤٦٣٢;
                                    if (fragmentVideoMasterRoomDetailBinding8 == null) {
                                        Intrinsics.थछबॼ("mBinding");
                                        throw null;
                                    }
                                    fragmentVideoMasterRoomDetailBinding8.waterMark.m٥٣١٨();
                                    m٤٦١٢();
                                    break;
                                    break;
                                case 106:
                                case 107:
                                    m٤٦١٢();
                                    break;
                            }
                            break;
                    }
                } else {
                    m٤٦١١(roomEvent.getHomeRoom());
                }
            } else if (AvRoomDataManager.get().hasMemberInPk()) {
                m٤٦٠٥();
                IMChatRoomMember pkInfo2 = AvRoomDataManager.get().getPkInfo();
                if (pkInfo2 != null) {
                    int durationSecond2 = pkInfo2.getDurationSecond();
                    if (1 <= durationSecond2 && durationSecond2 < 481) {
                        iMChatRoomMember = pkInfo2;
                    }
                    if (iMChatRoomMember != null) {
                        m٤٦١٢();
                    }
                }
            } else {
                m٤٦١٢();
            }
        }
        super.mo١٠٧١٠(roomEvent);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final TurntableFloatView mo١٠٧١١() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        TurntableFloatView turntableFloatView = fragmentVideoMasterRoomDetailBinding.turntable;
        Intrinsics.checkNotNullExpressionValue(turntableFloatView, "turntable");
        return turntableFloatView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧١٤() {
        FirebaseStatisticManager.onFirebaseEvent("room_click_linkmic");
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        if (fragmentVideoMasterRoomDetailBinding.pkConnectWait.f٥٤١٤) {
            toast(R.string.current_in_pk_during_can_not_open_link);
        } else {
            MicroApplyListDialog.f٤٤٠٨.getClass();
            showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) new MicroApplyListDialog());
        }
    }

    @Override // p٣٢٠.InterfaceC٤١٥١
    public final void mo١١٣٠١(int i) {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding != null) {
            fragmentVideoMasterRoomDetailBinding.rtdView.m٥٣٠٦(i, ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٩٣());
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    public final void m٤٦٠٠(HomeRoom homeRoom) throws IllegalStateException {
        C٣٧٦٦.f١٣٥٢٣.getClass();
        Intrinsics.checkNotNullParameter(homeRoom, "homeRoom");
        C٣٧٦٦ r0 = new C٣٧٦٦();
        Bundle bundle = new Bundle();
        bundle.putSerializable("INVITE_USER", homeRoom);
        r0.setArguments(bundle);
        this.f٤٦٣٤ = r0;
        r0.f١٣٥٢٦.षग़य़ख(r0, C٣٧٦٦.f١٣٥٢٢[0], this);
        showDialogFragment(this.f٤٦٣٤);
    }

    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧٢٢(RoomMicroApplyInfo roomMicroApplyInfo) {
        SparseArray sparseArray;
        Intrinsics.checkNotNullParameter(roomMicroApplyInfo, "roomMicroApplyInfo");
        int total = roomMicroApplyInfo.getTotal();
        if (total > 0 && (sparseArray = AvRoomDataManager.get().mMicQueueMemberMap) != null) {
            if (sparseArray.size() <= 0) {
                sparseArray = null;
            }
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    IMChatRoomMember iMChatRoomMember = ((RoomQueueInfo) sparseArray.valueAt(i)).mChatRoomMember;
                    if (iMChatRoomMember != null) {
                        Number numberValueOf = Long.valueOf(iMChatRoomMember.getLongAccount());
                        if (numberValueOf.longValue() <= 0) {
                            numberValueOf = null;
                        }
                        if (numberValueOf != null) {
                            long jLongValue = numberValueOf.longValue();
                            int size2 = roomMicroApplyInfo.getApplyList().size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                if (jLongValue == ((MicroApplyInfo) roomMicroApplyInfo.getApplyList().get(i2)).getUid()) {
                                    total--;
                                }
                            }
                        }
                    }
                }
            }
        }
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoMasterRoomDetailBinding.bottomView.setupLianMicroView(total > 0);
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final MicroUserInfoView mo٤٨٤٨() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MicroUserInfoView microUserInfoView = fragmentVideoMasterRoomDetailBinding.mivInfo;
        Intrinsics.checkNotNullExpressionValue(microUserInfoView, "mivInfo");
        return microUserInfoView;
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨١٧() {
        C٣٧٧٣.f١٣٥٤٦.getClass();
        C٣٧٧٣ r0 = new C٣٧٧٣();
        this.f٤٦٣٠ = r0;
        r0.f١٣٥٥٢.षग़य़ख(r0, C٣٧٧٣.f١٣٥٤٧[0], this);
        showDialogFragment(this.f٤٦٣٠);
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨١٨(HomeRoom homeRoom) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(homeRoom, "homeRoom");
        AvRoomDataManager.get().setStaredPkInviteInfo(homeRoom);
        Handler delayHandler = AvRoomDataManager.get().getDelayHandler();
        RunnableC١٤٩٨ r1 = this.f٤٦٣١;
        Intrinsics.ञड़ख़ॡ(r1);
        delayHandler.postDelayed(r1, 20000L);
        m٤٦٠٠(homeRoom);
    }

    public final void m٤٦٠٥() {
        if (AvRoomDataManager.get().isStaredPkState() || AvRoomDataManager.get().hasMemberInPk()) {
            C٣٧٧٣ r0 = this.f٤٦٣٠;
            if (r0 != null) {
                r0.dismiss();
                this.f٤٦٣٠ = null;
            }
            FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
            if (fragmentVideoMasterRoomDetailBinding == null) {
                Intrinsics.थछबॼ("mBinding");
                throw null;
            }
            PkConnectWaitView pkConnectWaitView = fragmentVideoMasterRoomDetailBinding.pkConnectWait;
            kotlin.reflect.ऴइवम[] r1 = PkConnectWaitView.f٥٤٠٥;
            pkConnectWaitView.setupPkConnectWaitView(0);
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final AbstractC١٥٦٩ mo١٠٧٢٤() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        VideoMicroView videoMicroView = fragmentVideoMasterRoomDetailBinding.microContainer;
        Intrinsics.checkNotNullExpressionValue(videoMicroView, "microContainer");
        return videoMicroView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LuckyBagFloatView mo١٠٧٢٧() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LuckyBagFloatView luckyBagFloatView = fragmentVideoMasterRoomDetailBinding.luckyBag;
        Intrinsics.checkNotNullExpressionValue(luckyBagFloatView, "luckyBag");
        return luckyBagFloatView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final InputMsgView mo١٠٧٢٩() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        InputMsgView inputMsgView = fragmentVideoMasterRoomDetailBinding.inputLayout;
        Intrinsics.checkNotNullExpressionValue(inputMsgView, "inputLayout");
        return inputMsgView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final GiftPagerSelector mo١٠٧٣٠() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        GiftPagerSelector giftPagerSelector = fragmentVideoMasterRoomDetailBinding.giftSelector;
        Intrinsics.checkNotNullExpressionValue(giftPagerSelector, "giftSelector");
        return giftPagerSelector;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٣٤٧.InterfaceC٤٢٨٥
    public final void mo١١٤٥٢(int i) {
        LogUtil.i("room_log ---> IM", "videoOwnerMicroViewDelegateRtcRenderError --> microPosition : " + i + " ; stopCurrentPk : false.");
        m٤٦١٢();
        toast(getString(R.string.pk_render_video_error));
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٧٠(false);
    }

    public final void m٤٦١١(HomeRoom homeRoom) throws IllegalStateException {
        m٤٥٦٤();
        if (homeRoom == null) {
            return;
        }
        String nick = homeRoom.getNick();
        C٣٧٧٠ r0 = new C٣٧٧٠();
        Bundle bundle = new Bundle();
        bundle.putSerializable("INVITE_USER", nick);
        r0.setArguments(bundle);
        showDialogFragment(r0);
    }

    public final void m٤٦١٢() {
        if (this.f٤٦٢٩ != null) {
            Handler delayHandler = AvRoomDataManager.get().getDelayHandler();
            RunnableC١٤٩٨ r1 = this.f٤٦٢٩;
            Intrinsics.ञड़ख़ॡ(r1);
            delayHandler.removeCallbacks(r1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final boolean mo١٠٧٣٧() {
        if (!isResumed()) {
            return false;
        }
        GiftPagerSelector giftPagerSelector = mo١٠٧٣٠();
        if (giftPagerSelector == null) {
            mo١٠٧٥٦();
            return true;
        }
        if (giftPagerSelector.m٥٥٨٤()) {
            giftPagerSelector.m٥٥٨٩();
            return true;
        }
        mo١٠٧٥٦();
        return true;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٣٩() throws IllegalStateException {
        super.mo١٠٧٣٩();
        this.f٤٦٣٦ = true;
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        SparseArray sparseArray = fragmentVideoMasterRoomDetailBinding.microContainer.f٥٣٣٢;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            if (((C٤٢٩٥) sparseArray.valueAt(i)) != null) {
                kotlin.reflect.ऴइवम[] r6 = C٤٢٩٥.f١٤٧٦٣;
                SurfaceSource.INSTANCE.stopCapture();
                LogUtil.d("VideoOwnerMicroView", "stopCapture");
            }
        }
        C٤١٤٤ r0 = this.f٤٦٣٥;
        if (r0 != null) {
            r0.dismiss();
            this.f٤٦٣٥ = null;
        }
        C٤١٤٤ r1 = new C٤١٤٤();
        Bundle bundle = new Bundle();
        bundle.putInt("type", 0);
        r1.setArguments(bundle);
        this.f٤٦٣٥ = r1;
        showDialogFragment(r1);
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٨٣(-1, false);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final MessageOperationView mo١٠٧٤٥() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MessageOperationView messageOperationView = fragmentVideoMasterRoomDetailBinding.messageOperationView;
        Intrinsics.checkNotNullExpressionValue(messageOperationView, "messageOperationView");
        return messageOperationView;
    }

    public final void m٤٦١٦(int i) {
        ((VideoRoomDetailPresenter) getMvpPresenter()).getClass();
        RoomQueueInfo roomQueueInfo = BaseRoomDetailPresenter.m٥٦٢٠(i);
        if ((roomQueueInfo != null ? roomQueueInfo.mChatRoomMember : null) != null && roomQueueInfo.mRoomMicInfo != null && getMvpPresenter() != null) {
            ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٦٧٥(i, roomQueueInfo.mRoomMicInfo.isMicMute());
            return;
        }
        LogUtil.d(((com.tongdaxing.erban.libcommon.base.ञड़ख़ॡ) this).TAG, "OnMicroStateChangedListener : microPosition : " + i + " ; roomQueueInfo == null");
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨١٩(String str, boolean z) {
        if (!z) {
            FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
            if (fragmentVideoMasterRoomDetailBinding != null) {
                fragmentVideoMasterRoomDetailBinding.waterMark.m٥٣٢٣();
                return;
            } else {
                Intrinsics.थछबॼ("mBinding");
                throw null;
            }
        }
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding2 = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        VideoWaterMarkView videoWaterMarkView = fragmentVideoMasterRoomDetailBinding2.waterMark;
        if (str == null) {
            str = "";
        }
        videoWaterMarkView.m٥٣١٣(str);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LudoGameView mo١٠٧٤٩() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LudoGameView ludoGameView = fragmentVideoMasterRoomDetailBinding.ludoView;
        Intrinsics.checkNotNullExpressionValue(ludoGameView, "ludoView");
        return ludoGameView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LuckyPoundView mo١٠٧٥١() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LuckyPoundView luckyPoundView = fragmentVideoMasterRoomDetailBinding.luckyPound;
        Intrinsics.checkNotNullExpressionValue(luckyPoundView, "luckyPound");
        return luckyPoundView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٥٢() {
        C١٥٣٤ r0 = new C١٥٣٤();
        r0.f٤٩١٣ = 3;
        r0.m٤٩٥٤(this);
        showDialogFragment(r0);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final View mo١٠٧٥٣() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        AppCompatImageView appCompatImageView = fragmentVideoMasterRoomDetailBinding.icRoomYouxi;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "icRoomYouxi");
        return appCompatImageView;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final VideoOnlineMembersView mo٤٨٥٣() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding != null) {
            return fragmentVideoMasterRoomDetailBinding.onlineView;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨٢٠(String str) {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        VideoWaterMarkView videoWaterMarkView = fragmentVideoMasterRoomDetailBinding.waterMark;
        if (str == null) {
            str = "";
        }
        videoWaterMarkView.getClass();
        Intrinsics.checkNotNullParameter(str, "json");
        videoWaterMarkView.f٥٥٤٣ = false;
        videoWaterMarkView.m٥٣١٣(str);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٥٦() {
        C٤١٤٦.f١٤٣٠٢.getClass();
        C٤١٤٦ r0 = new C٤١٤٦();
        r0.f١٤٣٠٤.षग़य़ख(r0, C٤١٤٦.f١٤٣٠١[0], this);
        showDialogFragment(r0);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final MessageView mo١٠٧٥٨() {
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MessageView messageView = fragmentVideoMasterRoomDetailBinding.messageView;
        Intrinsics.checkNotNullExpressionValue(messageView, "messageView");
        return messageView;
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨٢٢() {
        C٣٧٧٣ r0 = this.f٤٦٣٠;
        if (r0 != null) {
            r0.dismiss();
            this.f٤٦٣٠ = null;
        }
        FragmentVideoMasterRoomDetailBinding fragmentVideoMasterRoomDetailBinding = this.f٤٦٣٢;
        if (fragmentVideoMasterRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        PkConnectWaitView pkConnectWaitView = fragmentVideoMasterRoomDetailBinding.pkConnectWait;
        kotlin.reflect.ऴइवम[] r1 = PkConnectWaitView.f٥٤٠٥;
        pkConnectWaitView.setupPkConnectWaitView(0);
    }
}