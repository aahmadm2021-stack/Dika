package com.dika.mobile.room.avroom.fragment.video;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AbstractC٠٣٠٣;
import com.blankj.utilcode.util.C١٣٠٧;
import com.dika.mobile.room.avroom.activity.RoomSettingsActivity;
import com.dika.mobile.room.avroom.activity.RoomSettingsByAudienceActivity;
import com.dika.mobile.room.avroom.widget.bottom.VideoBiuniqueMasterBottomView;
import com.dika.mobile.room.avroom.widget.dialog.C١٥٣٤;
import com.dika.mobile.room.avroom.widget.enter.ComingMsgView;
import com.dika.mobile.room.avroom.widget.game.LudoGameFloatView;
import com.dika.mobile.room.avroom.widget.game.LudoGameView;
import com.dika.mobile.room.avroom.widget.gift.GiftLazyView;
import com.dika.mobile.room.avroom.widget.link.MicroUserInfoView;
import com.dika.mobile.room.avroom.widget.lucky.LuckyPoundView;
import com.dika.mobile.room.avroom.widget.micro.AbstractC١٥٦٩;
import com.dika.mobile.room.avroom.widget.micro.VideoBiuniqueMicroView;
import com.dika.mobile.room.avroom.widget.msg.InputMsgView;
import com.dika.mobile.room.avroom.widget.msg.MessageOperationView;
import com.dika.mobile.room.avroom.widget.msg.MessageView;
import com.dika.mobile.room.avroom.widget.redpackage.LuckyBagFloatView;
import com.dika.mobile.room.avroom.widget.room.RoomBannerViewPager;
import com.dika.mobile.room.avroom.widget.room.RoomMissionUpdateView;
import com.dika.mobile.room.avroom.widget.turntable.TurntableFloatView;
import com.dika.mobile.room.gift.widget.GiftPagerSelector;
import com.dika.mobile.room.model.C١٦٢٧;
import com.dika.mobile.room.presenter.biunique.AbstractC١٦٣٨;
import com.dika.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.dika.mobile.ui.me.setting.activity.FeedbackActivity;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.erban.databinding.FragmentVideoMasterBiuniqueRoomDetailBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.BlockInfo;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.biunique.IVideoCall;
import com.tongdaxing.xchat_core.bean.room.biunique.IVideoCallClient;
import com.tongdaxing.xchat_core.faceu.surface.SurfaceSource;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.CheckFaceAble;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_core.manager.sticker.StickerGiftManager;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.मळझॵ;
import p٠١٨.AbstractC٢٤٤٠;
import p٠٧٦.C٢٨٢٧;
import p٠٨٥.C٢٨٥٢;
import p٢١١.C٣٥٠٩;
import p٢٤٦.AbstractC٣٧١٥;
import p٣١٩.C٤١٤٤;
import p٣١٩.C٤١٤٦;
import p٣١٩.InterfaceC٤١٤٣;
import p٣٤٧.C٤٢٩٥;
import p٣٤٧.C٤٣٠٠;
import p٣٤٧.InterfaceC٤٢٨٥;

@CreatePresenter(VideoRoomDetailPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Host / Master
 * Detected Roles: Self / Owner View, Video Live Room (Camera / Stream), Room Master / Host Perspective
 * Self / Owner View Signals: isOwner
 * Domain Role Signals: isRoomOwner, micPosition
 * Key Role Branches:
 *   - L328 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) {
 *   - L468 [Host / Master / Slave]: if (micPosition == -1) {
 */
public final class VideoRoomMasterBiuniqueDetailFragment extends AbstractC١٥٠٤ implements InterfaceC٤٢٨٥, InterfaceC٤١٤٣ {

    public C٤١٤٤ f٤٦٢٤;

    public boolean f٤٦٢٥;

    public FragmentVideoMasterBiuniqueRoomDetailBinding f٤٦٢٦;

    public boolean f٤٦٢٧;

    public boolean f٤٦٢٨;

    @Override // p٢٥٧.AbstractC٣٧٤٧, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBindingInflate = FragmentVideoMasterBiuniqueRoomDetailBinding.inflate(layoutInflater, viewGroup, false);
        this.f٤٦٢٦ = fragmentVideoMasterBiuniqueRoomDetailBindingInflate;
        if (fragmentVideoMasterBiuniqueRoomDetailBindingInflate == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        ConstraintLayout root = fragmentVideoMasterBiuniqueRoomDetailBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return -1;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void onDestroy() {
        C٢٨٢٧ r0 = C٢٨٢٧.m٩١٥٨();
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        FrameLayout frameLayout = fragmentVideoMasterBiuniqueRoomDetailBinding.lianMicFrame;
        C٤٣٠٠ r3 = (C٤٣٠٠) r0.f١٠٨٠٢;
        if (r3 != null && frameLayout != null) {
            WeakHashMap weakHashMap = AbstractC٠٣٠٣.f٩٩٦;
            if (r3.isAttachedToWindow()) {
                frameLayout.removeView((C٤٣٠٠) r0.f١٠٨٠٢);
            }
        }
        r0.f١٠٨٠١ = null;
        CoreManager.getCore(IVideoCall.class).finish();
        super.onDestroy();
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        StickerGiftManager.clearStickerGiftQueue();
        मळझॵ r0 = AbstractC١٦٣٨.f٦١٥٧;
        if (r0 != null) {
            r0.cancel((CancellationException) null);
        }
        AbstractC١٦٣٨.f٦١٥٧ = null;
        super.onDestroyView();
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void onResume() {
        super.onResume();
        if (this.f٤٦٢٨) {
            FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
            if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
                Intrinsics.थछबॼ("mBinding");
                throw null;
            }
            if (fragmentVideoMasterBiuniqueRoomDetailBinding.microContainer.f٥٣٢٣ != null) {
                kotlin.reflect.ऴइवम[] r0 = C٤٢٩٥.f١٤٧٦٣;
                SurfaceSource.INSTANCE.startCapture();
                LogUtil.d("VideoOwnerMicroView", "startCapture");
            }
        } else {
            this.f٤٦٢٨ = true;
        }
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding2 = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding2 != null) {
            fragmentVideoMasterBiuniqueRoomDetailBinding2.musicPlay.m٤١٣٦();
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤, p٢٥٧.AbstractC٣٧٤٧
    public final void onSetListener() {
        super.onSetListener();
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding != null) {
            fragmentVideoMasterBiuniqueRoomDetailBinding.microContainer.m٥١٨٢(this);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @CoreEvent(coreClientClass = IVideoCallClient.class)
    public final void onVideoCallStateEnd() {
        m٤٨٥٤();
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C٢٨٢٧ r2 = C٢٨٢٧.m٩١٥٨();
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding != null) {
            r2.m٩١٦٣(fragmentVideoMasterBiuniqueRoomDetailBinding.lianMicFrame);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final RoomMissionUpdateView mo١٠٦٦٣() {
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RoomMissionUpdateView roomMissionUpdateView = fragmentVideoMasterBiuniqueRoomDetailBinding.roomMissionView;
        Intrinsics.checkNotNullExpressionValue(roomMissionUpdateView, "roomMissionView");
        return roomMissionUpdateView;
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨٠٣() {
        if (AvRoomDataManager.get().getVideoCallQueryMicTime() < 3) {
            AbstractC١٦٣٨.m٥٧٤٩(3000L, new C١٤٨٤(this, 0));
        } else {
            AvRoomDataManager.get().setVideoCallQueryMicTime(0);
            m٤٥٣٣(AvRoomDataManager.get().isRoomOwnerOnMic() ? 1 : 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٤٥٣٣(int i) {
        WeakReference topActivity = BasicConfig.INSTANCE.getTopActivity();
        if (topActivity == null || ((Activity) topActivity.get()) == null) {
            return;
        }
        C١٣٠٧.m٣٥٤٢(getString(i == 1 ? R.string.biunique_cannot_connect_within_time1 : R.string.biunique_cannot_connect_within_time2), new Object[0]);
        CoreManager.getCore(IVideoCall.class).callDetailSubmit(i == 1 ? 3001 : 3002);
        IVideoCall core = CoreManager.getCore(IVideoCall.class);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        core.cancelCall(roomInfo != null ? roomInfo.getRoomId() : 0L);
        m٤٨٥٤();
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final AbstractC٣٧١٥ mo١٠٦٧٣() {
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        VideoBiuniqueMasterBottomView videoBiuniqueMasterBottomView = fragmentVideoMasterBiuniqueRoomDetailBinding.bottomView;
        Intrinsics.checkNotNullExpressionValue(videoBiuniqueMasterBottomView, "bottomView");
        return videoBiuniqueMasterBottomView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final /* bridge */ /* synthetic */ ComingMsgView mo١٠٦٧٤() {
        return null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٧٧() {
        super.mo١٠٦٧٧();
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        if (fragmentVideoMasterBiuniqueRoomDetailBinding.microContainer.f٥٣٢٣ != null) {
            kotlin.reflect.ऴइवम[] r0 = C٤٢٩٥.f١٤٧٦٣;
            SurfaceSource.INSTANCE.startCapture();
            LogUtil.d("VideoOwnerMicroView", "startCapture");
        }
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٨٣(-1, true);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final GiftLazyView mo١٠٦٧٨() {
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        GiftLazyView giftLazyView = fragmentVideoMasterBiuniqueRoomDetailBinding.giftView;
        Intrinsics.checkNotNullExpressionValue(giftLazyView, "giftView");
        return giftLazyView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٨١(RoomFunctionBean roomFunctionBean) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(roomFunctionBean, "bean");
        RoomFunctionEnum functionType = roomFunctionBean.getFunctionType();
        switch (functionType == null ? -1 : AbstractC١٤٨٥.f٤٦٧٠[functionType.ordinal()]) {
            case 1:
                this.f٤٦٢٨ = false;
                FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
                if (fragmentVideoMasterBiuniqueRoomDetailBinding != null) {
                    fragmentVideoMasterBiuniqueRoomDetailBinding.musicPlay.m٤١٣٣();
                    return;
                } else {
                    Intrinsics.थछबॼ("mBinding");
                    throw null;
                }
            case 2:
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
            case 3:
                FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding2 = this.f٤٦٢٦;
                if (fragmentVideoMasterBiuniqueRoomDetailBinding2 == null) {
                    Intrinsics.थछबॼ("mBinding");
                    throw null;
                }
                fragmentVideoMasterBiuniqueRoomDetailBinding2.microContainer.getClass();
                RtcEngineManager.get().switchCamera();
                return;
            case 4:
                mo١٠٦٩٣();
                return;
            case 5:
                m١٠٦٧٦();
                return;
            case 6:
                if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) { // [ROLE: Host / Master / Slave]
                    णॵझऒ.षग़य़ख r5 = RoomSettingsActivity.f٤٣٢٧;
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    r5.getClass();
                    णॵझऒ.षग़य़ख.थछबॼ(contextRequireContext);
                    return;
                }
                FirebaseStatisticManager.onFirebaseEvent("click_room_setting");
                ऱॠटऄ.ॺलऎऑ r6 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                r6.getClass();
                ऱॠटऄ.ॺलऎऑ.ळउॷठ(contextRequireContext2);
                return;
            case 7:
                C٣٥٠٩ r7 = FeedbackActivity.f٦٥٠٣;
                Context contextRequireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                r7.getClass();
                C٣٥٠٩.m١٠٢٩٣(contextRequireContext3);
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٨٤() {
        C٢٨٥٢ r0 = new C٢٨٥٢();
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r0.m٩٢١٢(fragmentVideoMasterBiuniqueRoomDetailBinding.clMasterRoot);
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding2 = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r0.m٩٢١٥(fragmentVideoMasterBiuniqueRoomDetailBinding2.clMasterRoot.getId(), AbstractC٢٤٤٠.m٨٣٤٥(requireContext()));
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding3 = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding3 != null) {
            r0.m٩٢١١(fragmentVideoMasterBiuniqueRoomDetailBinding3.clMasterRoot);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // p٣١٩.InterfaceC٤١٤٣
    public final void mo١١٢٧٨() {
        CoreManager.getCore(IVideoCall.class).callDetailSubmit(4004);
        IVideoCall core = CoreManager.getCore(IVideoCall.class);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        core.cancelCall(roomInfo != null ? roomInfo.getRoomId() : 0L);
        m٤٨٥٤();
        CheckFaceAble.Companion.getInstance().removeVideoRunnable();
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final DrawableTextView mo١٠٦٩٠() {
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        DrawableTextView drawableTextView = fragmentVideoMasterBiuniqueRoomDetailBinding.tvTopTime;
        Intrinsics.checkNotNullExpressionValue(drawableTextView, "tvTopTime");
        return drawableTextView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LudoGameFloatView mo١٠٧٠٠() {
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LudoGameFloatView ludoGameFloatView = fragmentVideoMasterBiuniqueRoomDetailBinding.ludoGame;
        Intrinsics.checkNotNullExpressionValue(ludoGameFloatView, "ludoGame");
        return ludoGameFloatView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final RoomBannerViewPager mo١٠٧٠٨() {
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RoomBannerViewPager roomBannerViewPager = fragmentVideoMasterBiuniqueRoomDetailBinding.icRoomBanner;
        Intrinsics.checkNotNullExpressionValue(roomBannerViewPager, "icRoomBanner");
        return roomBannerViewPager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤, p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧١٠(RoomEvent roomEvent) {
        Intrinsics.checkNotNullParameter(roomEvent, "roomEvent");
        if (getMvpPresenter() != null) {
            int event = roomEvent.getEvent();
            if (event == 35) {
                CoreManager.getCore(IVideoCall.class).callDetailSubmit(4003);
                IVideoCall core = CoreManager.getCore(IVideoCall.class);
                RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
                core.cancelCall(roomInfo != null ? roomInfo.getRoomId() : 0L);
                m٤٨٥٤();
            } else if (event == 101) {
                LogUtil.i("room_log ---> IM", "exit room -- AGORA_VIDEO_RENDER_ERROR");
                toast(getString(R.string.loading_failed));
                CoreManager.getCore(IVideoCall.class).callDetailSubmit(AvRoomDataManager.get().isOwner(roomEvent.getUid()) ? 3002 : 3001);
                IVideoCall core2 = CoreManager.getCore(IVideoCall.class);
                RoomInfo roomInfo2 = AvRoomDataManager.get().getRoomInfo();
                core2.cancelCall(roomInfo2 != null ? roomInfo2.getRoomId() : 0L);
                m٤٨٥٤();
            } else if (event == 119) {
                LogUtil.i("room_log ---> IM", "exit room --VIDEO_ROOM_SWITCH_BACKGROUND_TIMEOUT -- 用户切换到后台超过一分钟导致的退房处理。");
                CoreManager.getCore(IVideoCall.class).callDetailSubmit(4004);
                IVideoCall core3 = CoreManager.getCore(IVideoCall.class);
                RoomInfo roomInfo3 = AvRoomDataManager.get().getRoomInfo();
                core3.cancelCall(roomInfo3 != null ? roomInfo3.getRoomId() : 0L);
                m٤٨٥٤();
            } else if (event == 161) {
                FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
                if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
                    Intrinsics.थछबॼ("mBinding");
                    throw null;
                }
                fragmentVideoMasterBiuniqueRoomDetailBinding.tvIncome.setText(roomEvent.getReceivePointStr());
            } else if (event == 66) {
                Bundle renderBundle = roomEvent.getRenderBundle();
                Intrinsics.checkNotNullExpressionValue(renderBundle, "getRenderBundle(...)");
                long j = renderBundle.getLong("KEY_UID", 0L);
                int micPosition = AvRoomDataManager.get().getMicPosition(j);
                int i = renderBundle.getInt("KEY_FRAME_TYPE", 1);
                LogUtil.i("room_log ---> IM", "master parseFirstFrameEvent -> uid:" + j + ",frameType:" + i + ",renderResource:" + renderBundle.getInt("KEY_RENDER_RESOURCE", 1));
                if (i == 2) {
                    if (micPosition == -1) { // [ROLE: Host / Master / Slave]
                        this.f٤٦٢٥ = true;
                    } else if (micPosition == 0) {
                        this.f٤٦٢٧ = true;
                        AvRoomDataManager.get().setHasLoadedVideoCall(true);
                        मळझॵ r0 = AbstractC١٦٣٨.f٦١٥٧;
                        if (r0 != null) {
                            r0.cancel((CancellationException) null);
                        }
                        AbstractC١٦٣٨.f٦١٥٧ = null;
                    }
                    if (this.f٤٦٢٥ && this.f٤٦٢٧) {
                        CoreManager.getCore(IVideoCall.class).startConfuse();
                    }
                }
            } else if (event == 67) {
                String roomId = roomEvent.getRoomId();
                String clientType = roomEvent.getClientType();
                ((VideoRoomDetailPresenter) getMvpPresenter()).f٦٠٣٤.getClass();
                RoomInfo roomInfo4 = C١٦٢٧.m٥٥٩٥();
                if (roomInfo4 != null) {
                    Intrinsics.ञड़ख़ॡ(roomId);
                    if (Long.parseLong(roomId) == roomInfo4.getRoomId()) {
                        Intrinsics.ञड़ख़ॡ(clientType);
                        if (Integer.parseInt(clientType) == 1) {
                            LogUtil.i("room_log ---> IM", "exit room -- CODE_FORCE_ON_LIVE clientType : ".concat(clientType));
                            CoreManager.getCore(IVideoCall.class).callDetailSubmit(4004);
                            IVideoCall core4 = CoreManager.getCore(IVideoCall.class);
                            RoomInfo roomInfo5 = AvRoomDataManager.get().getRoomInfo();
                            core4.cancelCall(roomInfo5 != null ? roomInfo5.getRoomId() : 0L);
                            m٤٨٥٤();
                        }
                    }
                }
            }
        }
        super.mo١٠٧١٠(roomEvent);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final TurntableFloatView mo١٠٧١١() {
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        TurntableFloatView turntableFloatView = fragmentVideoMasterBiuniqueRoomDetailBinding.turntable;
        Intrinsics.checkNotNullExpressionValue(turntableFloatView, "turntable");
        return turntableFloatView;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final MicroUserInfoView mo٤٨٤٨() {
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MicroUserInfoView microUserInfoView = fragmentVideoMasterBiuniqueRoomDetailBinding.mivInfo;
        Intrinsics.checkNotNullExpressionValue(microUserInfoView, "mivInfo");
        return microUserInfoView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final AbstractC١٥٦٩ mo١٠٧٢٤() {
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        VideoBiuniqueMicroView videoBiuniqueMicroView = fragmentVideoMasterBiuniqueRoomDetailBinding.microContainer;
        Intrinsics.checkNotNullExpressionValue(videoBiuniqueMicroView, "microContainer");
        return videoBiuniqueMicroView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LuckyBagFloatView mo١٠٧٢٧() {
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LuckyBagFloatView luckyBagFloatView = fragmentVideoMasterBiuniqueRoomDetailBinding.luckyBag;
        Intrinsics.checkNotNullExpressionValue(luckyBagFloatView, "luckyBag");
        return luckyBagFloatView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final InputMsgView mo١٠٧٢٩() {
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        InputMsgView inputMsgView = fragmentVideoMasterBiuniqueRoomDetailBinding.inputLayout;
        Intrinsics.checkNotNullExpressionValue(inputMsgView, "inputLayout");
        return inputMsgView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final GiftPagerSelector mo١٠٧٣٠() {
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        GiftPagerSelector giftPagerSelector = fragmentVideoMasterBiuniqueRoomDetailBinding.giftSelector;
        Intrinsics.checkNotNullExpressionValue(giftPagerSelector, "giftSelector");
        return giftPagerSelector;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٣٢(int i) {
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        VideoBiuniqueMicroView videoBiuniqueMicroView = fragmentVideoMasterBiuniqueRoomDetailBinding.microContainer;
        Intrinsics.checkNotNullExpressionValue(videoBiuniqueMicroView, "microContainer");
        videoBiuniqueMicroView.mo٥٢١٣(i);
        if (i == -2) {
            if (!AvRoomDataManager.get().isBiuniqueAllOnMic()) {
                mo٥٨٠٣();
                return;
            }
            if (!AvRoomDataManager.get().isHasLoadedVideoCall()) {
                AbstractC١٦٣٨.m٥٧٤٩(12000L, new C١٤٨٤(this, 1));
                return;
            }
            मळझॵ r4 = AbstractC١٦٣٨.f٦١٥٧;
            if (r4 != null) {
                r4.cancel((CancellationException) null);
            }
            AbstractC١٦٣٨.f٦١٥٧ = null;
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
        this.f٤٦٢٨ = true;
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        if (fragmentVideoMasterBiuniqueRoomDetailBinding.microContainer.f٥٣٢٣ != null) {
            kotlin.reflect.ऴइवम[] r0 = C٤٢٩٥.f١٤٧٦٣;
            SurfaceSource.INSTANCE.stopCapture();
            LogUtil.d("VideoOwnerMicroView", "stopCapture");
        }
        C٤١٤٤ r1 = this.f٤٦٢٤;
        if (r1 != null) {
            r1.dismiss();
            this.f٤٦٢٤ = null;
        }
        C٤١٤٤ r2 = new C٤١٤٤();
        Bundle bundle = new Bundle();
        bundle.putInt("type", 0);
        r2.setArguments(bundle);
        this.f٤٦٢٤ = r2;
        showDialogFragment(r2);
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٨٣(-1, false);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final MessageOperationView mo١٠٧٤٥() {
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MessageOperationView messageOperationView = fragmentVideoMasterBiuniqueRoomDetailBinding.messageOperationView;
        Intrinsics.checkNotNullExpressionValue(messageOperationView, "messageOperationView");
        return messageOperationView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LudoGameView mo١٠٧٤٩() {
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LudoGameView ludoGameView = fragmentVideoMasterBiuniqueRoomDetailBinding.ludoView;
        Intrinsics.checkNotNullExpressionValue(ludoGameView, "ludoView");
        return ludoGameView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LuckyPoundView mo١٠٧٥١() {
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LuckyPoundView luckyPoundView = fragmentVideoMasterBiuniqueRoomDetailBinding.luckyPound;
        Intrinsics.checkNotNullExpressionValue(luckyPoundView, "luckyPound");
        return luckyPoundView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٥٢() {
        C١٥٣٤ r0 = new C١٥٣٤();
        r0.f٤٩١٣ = 9;
        r0.m٤٩٥٤(this);
        showDialogFragment(r0);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final View mo١٠٧٥٣() {
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        AppCompatImageView appCompatImageView = fragmentVideoMasterBiuniqueRoomDetailBinding.icRoomYouxi;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "icRoomYouxi");
        return appCompatImageView;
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
        FragmentVideoMasterBiuniqueRoomDetailBinding fragmentVideoMasterBiuniqueRoomDetailBinding = this.f٤٦٢٦;
        if (fragmentVideoMasterBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MessageView messageView = fragmentVideoMasterBiuniqueRoomDetailBinding.messageView;
        Intrinsics.checkNotNullExpressionValue(messageView, "messageView");
        return messageView;
    }
}