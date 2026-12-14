package com.dika.mobile.room.avroom.fragment.video;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.media.session.AbstractC٠٠٠٠;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.AbstractC٠٣٠٣;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.blankj.utilcode.util.C١٣٠٧;
import com.dika.mobile.room.avroom.activity.RoomFinishedActivity;
import com.dika.mobile.room.avroom.activity.RoomSettingsActivity;
import com.dika.mobile.room.avroom.activity.RoomSettingsByAudienceActivity;
import com.dika.mobile.room.avroom.dialog.game.CountDownTimerC١٤٦٩;
import com.dika.mobile.room.avroom.widget.bottom.VideoBiuniqueSlaveBottomView;
import com.dika.mobile.room.avroom.widget.dialog.C١٥٣٤;
import com.dika.mobile.room.avroom.widget.enter.ComingMsgView;
import com.dika.mobile.room.avroom.widget.enter.LoadTransitionView;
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
import com.dika.mobile.room.presenter.biunique.AbstractC١٦٣٨;
import com.dika.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.dika.mobile.ui.me.setting.activity.FeedbackActivity;
import com.dika.mobile.ui.wallet.activity.WalletHalfScreenActivity;
import com.google.android.gms.auth.api.signin.internal.C١٨١٤;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.library_utils.log.LogUtil;
import com.juxiao.screen.ConstraintRootView;
import com.tongdaxing.erban.databinding.FragmentVideoSlaveBiuniqueRoomDetailBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.BlockInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.biunique.IVideoCall;
import com.tongdaxing.xchat_core.bean.room.biunique.IVideoCallClient;
import com.tongdaxing.xchat_core.bean.room.biunique.VideoCallInfo;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_core.faceu.surface.SurfaceSource;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_core.pay.IPayCoreClient;
import com.tongdaxing.xchat_core.pay.bean.WalletInfo;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_core.room.attention.IRoomAttentionClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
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
import p٢٨٤.AbstractC٣٨٦٨;
import p٣٤٧.C٤٢٩٥;
import p٣٤٧.C٤٣٠٠;
import p٣٤٧.InterfaceC٤٢٨٥;

@CreatePresenter(VideoRoomDetailPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Co-Host / Slave
 * Detected Roles: Self / Owner View, Video Live Room (Camera / Stream), Room Slave / Co-Host / Audience Perspective
 * Self / Owner View Signals: isOwner, wallet, WalletHalfScreenActivity, WalletInfo, walletInfo
 * Domain Role Signals: isRoomOwner
 * Key Role Branches:
 *   - L669 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner(j) && i == 2 && i2 == 2) {
 */
public class VideoRoomSlaveBiuniqueDetailFragment extends AbstractC١٥٠٤ implements InterfaceC٤٢٨٥ {

    public boolean f٤٦٤١;

    public FragmentVideoSlaveBiuniqueRoomDetailBinding f٤٦٤٢;

    public CountDownTimerC١٤٦٩ f٤٦٤٣;

    public int f٤٦٤٤;

    public String f٤٦٤٥;

    public int f٤٦٤٦;

    public top.zibin.luban.io.ओथऱछ f٤٦٤٧;

    @Override // p٢٥٧.AbstractC٣٧٤٧, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBindingInflate = FragmentVideoSlaveBiuniqueRoomDetailBinding.inflate(layoutInflater, viewGroup, false);
        this.f٤٦٤٢ = fragmentVideoSlaveBiuniqueRoomDetailBindingInflate;
        if (fragmentVideoSlaveBiuniqueRoomDetailBindingInflate == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        ConstraintRootView root = fragmentVideoSlaveBiuniqueRoomDetailBindingInflate.getRoot();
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
        this.f٤٦٤٤ = AbstractC٢٤٤٠.m٨٣٣٩(requireContext(), 8.0f);
        this.f٤٦٤٦ = getResources().getDisplayMetrics().widthPixels;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        top.zibin.luban.io.ओथऱछ r2 = new top.zibin.luban.io.ओथऱछ(contextRequireContext, fragmentVideoSlaveBiuniqueRoomDetailBinding.rlScreenClear);
        this.f٤٦٤٧ = r2;
        com.juxiao.screen.षग़य़ख r3 = (com.juxiao.screen.षग़य़ख) r2.ॿशऔठ;
        if (r3 != null) {
            r3.setClearSide(1);
        }
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding2 = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r2.ञड़ख़ॡ((View[]) Arrays.copyOf(new View[]{fragmentVideoSlaveBiuniqueRoomDetailBinding2.bottomView, fragmentVideoSlaveBiuniqueRoomDetailBinding2.mivInfo, fragmentVideoSlaveBiuniqueRoomDetailBinding2.icRoomBanner, fragmentVideoSlaveBiuniqueRoomDetailBinding2.messageView, fragmentVideoSlaveBiuniqueRoomDetailBinding2.clearScreenView, mo١٠٧٥١()}, 6));
        r2.ॺटॸऎ = new ळअक़घ.ञड़ख़ॡ(this, 19);
    }

    @CoreEvent(coreClientClass = IRoomAttentionClient.class)
    public final void onAttentionRoom(boolean z) {
        mo٤٨٤٨().setAttention(z);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void onDestroy() {
        C٢٨٢٧ r0 = C٢٨٢٧.m٩١٥٨();
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        FrameLayout frameLayout = fragmentVideoSlaveBiuniqueRoomDetailBinding.lianMicFrame;
        C٤٣٠٠ r3 = (C٤٣٠٠) r0.f١٠٨٠٢;
        if (r3 != null && frameLayout != null) {
            WeakHashMap weakHashMap = AbstractC٠٣٠٣.f٩٩٦;
            if (r3.isAttachedToWindow()) {
                frameLayout.removeView((C٤٣٠٠) r0.f١٠٨٠٢);
            }
        }
        r0.f١٠٨٠١ = null;
        CoreManager.notifyClients(IPayCoreClient.class, "onHideWalletPage", new Object[0]);
        CoreManager.getCore(IVideoCall.class).finish();
        super.onDestroy();
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        top.zibin.luban.io.ओथऱछ r0 = this.f٤٦٤٧;
        if (r0 != null) {
            r0.इॡॵग();
        }
        this.f٤٦٤٧ = null;
        this.f٤٦٤١ = false;
        CountDownTimerC١٤٦٩ r1 = this.f٤٦٤٣;
        if (r1 != null) {
            r1.cancel();
        }
        this.f٤٦٤٣ = null;
        getDialogManager().षग़य़ख();
        मळझॵ r2 = AbstractC١٦٣٨.f٦١٥٧;
        if (r2 != null) {
            r2.cancel((CancellationException) null);
        }
        AbstractC١٦٣٨.f٦١٥٧ = null;
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void onFindViews() throws IllegalStateException {
        mo١٠٦٨٤();
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoSlaveBiuniqueRoomDetailBinding.enterTransitionView.setupEnterTransitionView(true);
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding2 = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LoadTransitionView loadTransitionView = fragmentVideoSlaveBiuniqueRoomDetailBinding2.ltView;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        loadTransitionView.m٤٩٧١(contextRequireContext, this.f٤٦٤٥, true);
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public final void onHideHalfWallet() {
        this.f٤٦٤١ = false;
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        ViewGroup.MarginLayoutParams layoutParams = fragmentVideoSlaveBiuniqueRoomDetailBinding.tvHangUpTip.getLayoutParams();
        Intrinsics.ॺलऎऑ(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams;
        int screenHeight = Dimens.INSTANCE.getScreenHeight();
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding2 = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        marginLayoutParams.bottomMargin = screenHeight - fragmentVideoSlaveBiuniqueRoomDetailBinding2.messageView.getTop();
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding3 = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding3 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoSlaveBiuniqueRoomDetailBinding3.tvHangUpTip.setLayoutParams(marginLayoutParams);
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding4 = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding4 != null) {
            fragmentVideoSlaveBiuniqueRoomDetailBinding4.tvHangUpTip.requestLayout();
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        super.onInitArguments(bundle);
        if (bundle == null) {
            return;
        }
        this.f٤٦٤٥ = bundle.getString("ROOM_COVER");
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void onResume() {
        super.onResume();
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding != null) {
            fragmentVideoSlaveBiuniqueRoomDetailBinding.musicPlay.m٤١٣٦();
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤, p٢٥٧.AbstractC٣٧٤٧
    public final void onSetListener() {
        super.onSetListener();
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoSlaveBiuniqueRoomDetailBinding.microContainer.m٥١٨٢(this);
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding2 = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoSlaveBiuniqueRoomDetailBinding2.icRoomSendGift.setOnClickListener(new C١٤٨٨(this, 1));
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding3 = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding3 != null) {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(fragmentVideoSlaveBiuniqueRoomDetailBinding3.tvHangUpRecharge, new C١٤٩١(this, 0));
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public final void onShowGiftSelector() {
        m١٠٧٣٥();
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public final void onShowHalfWallet(int i) {
        this.f٤٦٤١ = true;
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        ViewGroup.MarginLayoutParams layoutParams = fragmentVideoSlaveBiuniqueRoomDetailBinding.tvHangUpTip.getLayoutParams();
        Intrinsics.ॺलऎऑ(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams;
        marginLayoutParams.bottomMargin = AbstractC١٢٩٥.m٣٥١١(10.0f) + i;
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding2 = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding2 != null) {
            fragmentVideoSlaveBiuniqueRoomDetailBinding2.tvHangUpTip.setLayoutParams(marginLayoutParams);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CoreEvent(coreClientClass = IVideoCallClient.class)
    public final void onVideoCallResult(VideoCallInfo videoCallInfo) throws IllegalStateException {
        if (videoCallInfo == null || videoCallInfo.getType() != 3) {
            return;
        }
        if (!this.f٤٦٤١) {
            this.f٤٦٤١ = true;
            int i = WalletHalfScreenActivity.f٦٩٦٨;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            णडहऐ.ओथऱछ.ॿऋओह(6, contextRequireContext, true, true);
        }
        if (this.f٤٦٤٣ == null) {
            CountDownTimerC١٤٦٩ r3 = new CountDownTimerC١٤٦٩(this);
            this.f٤٦٤٣ = r3;
            r3.start();
        }
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding != null) {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(fragmentVideoSlaveBiuniqueRoomDetailBinding.gHangUpTip);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @CoreEvent(coreClientClass = IVideoCallClient.class)
    public final void onVideoCallStateEnd() {
        m٤٦٧٦();
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C٢٨٢٧ r2 = C٢٨٢٧.m٩١٥٨();
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding != null) {
            r2.m٩١٦٣(fragmentVideoSlaveBiuniqueRoomDetailBinding.lianMicFrame);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void showRechargeDialog() {
        getDialogManager().थछबॼ(AbstractC٠٠٠٠.m٥(getString(R.string.no_money_tip), DemoCache.readFirstChargeActiveMessage()), getString(R.string.to_recharge), getString(R.string.next_time), false, new C١٨١٤(this, 17));
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public final void updateRoomRecharged(WalletInfo walletInfo, boolean z) {
        IVideoCall core;
        VideoCallInfo videoCallInfo;
        if (!z || (core = CoreManager.getCore(IVideoCall.class)) == null || (videoCallInfo = core.getVideoCallInfo()) == null) {
            return;
        }
        if ((walletInfo != null ? Double.valueOf(walletInfo.goldNum) : 0).longValue() > videoCallInfo.getCallPrice()) {
            this.f٤٦٤١ = false;
            CountDownTimerC١٤٦٩ r5 = this.f٤٦٤٣;
            if (r5 != null) {
                r5.cancel();
            }
            this.f٤٦٤٣ = null;
            FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
            if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
                Intrinsics.थछबॼ("mBinding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(fragmentVideoSlaveBiuniqueRoomDetailBinding.gHangUpTip);
            CoreManager.notifyClients(IPayCoreClient.class, "onHideWalletPage", new Object[0]);
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final RoomMissionUpdateView mo١٠٦٦٣() {
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RoomMissionUpdateView roomMissionUpdateView = fragmentVideoSlaveBiuniqueRoomDetailBinding.roomMissionView;
        Intrinsics.checkNotNullExpressionValue(roomMissionUpdateView, "roomMissionView");
        return roomMissionUpdateView;
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨٠٣() {
        if (AvRoomDataManager.get().getVideoCallQueryMicTime() < 3) {
            AbstractC١٦٣٨.m٥٧٤٩(3000L, new C١٤٨٢(this, 0));
        } else {
            AvRoomDataManager.get().setVideoCallQueryMicTime(0);
            m٤٦٩٧(AvRoomDataManager.get().isOwnerOnMic() ? 2 : 1);
        }
    }

    public final void m٤٦٧٦() {
        if (AvRoomDataManager.get().getCurrentRoomInfo() != null) {
            IMNetEaseManager.get().exitRoom((ॺएतय.ओथऱछ) null);
            int i = RoomFinishedActivity.f٤٢٩٦;
            Context context = this.mContext;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            org.slf4j.helpers.ञड़ख़ॡ.ङऎअइ(context, this.f١٣٤٠٩, this.f١٣٤٠٦);
            CoreManager.getCore(IVideoCall.class).updateMatchPoolDetail(false);
            finish();
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final AbstractC٣٧١٥ mo١٠٦٧٣() {
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        VideoBiuniqueSlaveBottomView videoBiuniqueSlaveBottomView = fragmentVideoSlaveBiuniqueRoomDetailBinding.bottomView;
        Intrinsics.checkNotNullExpressionValue(videoBiuniqueSlaveBottomView, "bottomView");
        return videoBiuniqueSlaveBottomView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final /* bridge */ /* synthetic */ ComingMsgView mo١٠٦٧٤() {
        return null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٧٧() {
        super.mo١٠٦٧٧();
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding.microContainer.f٥٣٢٣ != null) {
            kotlin.reflect.ऴइवम[] r0 = C٤٢٩٥.f١٤٧٦٣;
            SurfaceSource.INSTANCE.startCapture();
            LogUtil.d("VideoOwnerMicroView", "startCapture");
        }
        RoomQueueInfo roomQueueMemberInfoMyself = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
        if ((roomQueueMemberInfoMyself != null ? roomQueueMemberInfoMyself.mRoomMicInfo : null) == null || roomQueueMemberInfoMyself.mChatRoomMember == null || AvRoomDataManager.get().getMicroType() == 0) {
            return;
        }
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٨٣(roomQueueMemberInfoMyself.mRoomMicInfo.getPosition(), true);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final GiftLazyView mo١٠٦٧٨() {
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        GiftLazyView giftLazyView = fragmentVideoSlaveBiuniqueRoomDetailBinding.giftView;
        Intrinsics.checkNotNullExpressionValue(giftLazyView, "giftView");
        return giftLazyView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٨١(RoomFunctionBean roomFunctionBean) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(roomFunctionBean, "bean");
        RoomFunctionEnum functionType = roomFunctionBean.getFunctionType();
        switch (functionType == null ? -1 : AbstractC١٤٩٦.f٤٦٩٢[functionType.ordinal()]) {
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
                RtcEngineManager.get().switchCamera();
                break;
            case 3:
                mo١٠٦٩٣();
                break;
            case 4:
                m١٠٦٧٦();
                break;
            case 5:
                if (!AvRoomDataManager.get().isRoomAdmin()) {
                    FirebaseStatisticManager.onFirebaseEvent("click_room_setting");
                    ऱॠटऄ.ॺलऎऑ r3 = RoomSettingsByAudienceActivity.f٤٣٣٧;
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    r3.getClass();
                    ऱॠटऄ.ॺलऎऑ.ळउॷठ(contextRequireContext);
                } else {
                    णॵझऒ.षग़य़ख r4 = RoomSettingsActivity.f٤٣٢٧;
                    Context contextRequireContext2 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    r4.getClass();
                    णॵझऒ.षग़य़ख.थछबॼ(contextRequireContext2);
                }
                break;
            case 6:
                C٣٥٠٩ r5 = FeedbackActivity.f٦٥٠٣;
                Context contextRequireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                r5.getClass();
                C٣٥٠٩.m١٠٢٩٣(contextRequireContext3);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٨٤() {
        C٢٨٥٢ r0 = new C٢٨٥٢();
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r0.m٩٢١٢(fragmentVideoSlaveBiuniqueRoomDetailBinding.rlScreenClear);
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding2 = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r0.m٩٢١٥(fragmentVideoSlaveBiuniqueRoomDetailBinding2.rlScreenClear.getId(), AbstractC٢٤٤٠.m٨٣٤٥(requireContext()));
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding3 = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding3 != null) {
            r0.m٩٢١١(fragmentVideoSlaveBiuniqueRoomDetailBinding3.rlScreenClear);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final DrawableTextView mo١٠٦٩٠() {
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        DrawableTextView drawableTextView = fragmentVideoSlaveBiuniqueRoomDetailBinding.tvTopTime;
        Intrinsics.checkNotNullExpressionValue(drawableTextView, "tvTopTime");
        return drawableTextView;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final RecycledImageView mo٤٨٣٩() {
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RecycledImageView recycledImageView = fragmentVideoSlaveBiuniqueRoomDetailBinding.ivClose;
        Intrinsics.checkNotNullExpressionValue(recycledImageView, "ivClose");
        return recycledImageView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LudoGameFloatView mo١٠٧٠٠() {
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LudoGameFloatView ludoGameFloatView = fragmentVideoSlaveBiuniqueRoomDetailBinding.ludoGame;
        Intrinsics.checkNotNullExpressionValue(ludoGameFloatView, "ludoGame");
        return ludoGameFloatView;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤, p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٠٤(RoomInfo roomInfo) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        super.mo١٠٧٠٤(roomInfo);
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoSlaveBiuniqueRoomDetailBinding.clearScreenView.m٤٩٦٢();
        RoomQueueInfo roomQueueMemberInfoByMicPosition = AvRoomDataManager.get().getRoomQueueMemberInfoByMicPosition(-1);
        if (roomQueueMemberInfoByMicPosition != null) {
            if (!roomQueueMemberInfoByMicPosition.mRoomMicInfo.isBackgroundState()) {
                roomQueueMemberInfoByMicPosition = null;
            }
            if (roomQueueMemberInfoByMicPosition != null) {
                FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding2 = this.f٤٦٤٢;
                if (fragmentVideoSlaveBiuniqueRoomDetailBinding2 != null) {
                    fragmentVideoSlaveBiuniqueRoomDetailBinding2.enterTransitionView.setupEnterTransitionView(false);
                } else {
                    Intrinsics.थछबॼ("mBinding");
                    throw null;
                }
            }
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final RoomBannerViewPager mo١٠٧٠٨() {
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RoomBannerViewPager roomBannerViewPager = fragmentVideoSlaveBiuniqueRoomDetailBinding.icRoomBanner;
        Intrinsics.checkNotNullExpressionValue(roomBannerViewPager, "icRoomBanner");
        return roomBannerViewPager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤, p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧١٠(RoomEvent roomEvent) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(roomEvent, "roomEvent");
        if (getMvpPresenter() != null) {
            int event = roomEvent.getEvent();
            if (event == 35) {
                CoreManager.getCore(IVideoCall.class).callDetailSubmit(4004);
                IVideoCall core = CoreManager.getCore(IVideoCall.class);
                RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
                core.cancelCall(roomInfo != null ? roomInfo.getRoomId() : 0L);
                m٤٦٧٦();
            } else if (event == 66) {
                Bundle renderBundle = roomEvent.getRenderBundle();
                Intrinsics.checkNotNullExpressionValue(renderBundle, "getRenderBundle(...)");
                long j = renderBundle.getLong("KEY_UID", 0L);
                AvRoomDataManager.get().getMicPosition(j);
                int i = renderBundle.getInt("KEY_FRAME_TYPE", 1);
                int i2 = renderBundle.getInt("KEY_RENDER_RESOURCE", 1);
                LogUtil.i("room_log ---> IM", "salve parseFirstFrameEvent -> uid:" + j + ",frameType:" + i + ",renderResource:" + i2);
                if (AvRoomDataManager.get().isRoomOwner(j) && i == 2 && i2 == 2) { // [ROLE: Host / Master / Slave]
                    FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
                    if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
                        Intrinsics.थछबॼ("mBinding");
                        throw null;
                    }
                    fragmentVideoSlaveBiuniqueRoomDetailBinding.enterTransitionView.setupEnterTransitionView(false);
                    FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding2 = this.f٤٦٤٢;
                    if (fragmentVideoSlaveBiuniqueRoomDetailBinding2 == null) {
                        Intrinsics.थछबॼ("mBinding");
                        throw null;
                    }
                    LoadTransitionView loadTransitionView = fragmentVideoSlaveBiuniqueRoomDetailBinding2.ltView;
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    LoadTransitionView.m٤٩٦٩(loadTransitionView, contextRequireContext, 4);
                    AvRoomDataManager.get().setHasLoadedVideoCall(true);
                    मळझॵ r0 = AbstractC١٦٣٨.f٦١٥٧;
                    if (r0 != null) {
                        r0.cancel((CancellationException) null);
                    }
                    AbstractC١٦٣٨.f٦١٥٧ = null;
                }
            } else if (event == 101) {
                LogUtil.i("room_log ---> IM", "exit room -- AGORA_VIDEO_RENDER_ERROR");
                toast(getString(R.string.loading_failed));
                CoreManager.getCore(IVideoCall.class).callDetailSubmit(AvRoomDataManager.get().isOwner(roomEvent.getUid()) ? 3001 : 3002);
                IVideoCall core2 = CoreManager.getCore(IVideoCall.class);
                RoomInfo roomInfo2 = AvRoomDataManager.get().getRoomInfo();
                core2.cancelCall(roomInfo2 != null ? roomInfo2.getRoomId() : 0L);
                m٤٦٧٦();
            }
        }
        super.mo١٠٧١٠(roomEvent);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final TurntableFloatView mo١٠٧١١() {
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        TurntableFloatView turntableFloatView = fragmentVideoSlaveBiuniqueRoomDetailBinding.turntable;
        Intrinsics.checkNotNullExpressionValue(turntableFloatView, "turntable");
        return turntableFloatView;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final MicroUserInfoView mo٤٨٤٨() {
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MicroUserInfoView microUserInfoView = fragmentVideoSlaveBiuniqueRoomDetailBinding.mivInfo;
        Intrinsics.checkNotNullExpressionValue(microUserInfoView, "mivInfo");
        return microUserInfoView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final AbstractC١٥٦٩ mo١٠٧٢٤() {
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        VideoBiuniqueMicroView videoBiuniqueMicroView = fragmentVideoSlaveBiuniqueRoomDetailBinding.microContainer;
        Intrinsics.checkNotNullExpressionValue(videoBiuniqueMicroView, "microContainer");
        return videoBiuniqueMicroView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LuckyBagFloatView mo١٠٧٢٧() {
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LuckyBagFloatView luckyBagFloatView = fragmentVideoSlaveBiuniqueRoomDetailBinding.luckyBag;
        Intrinsics.checkNotNullExpressionValue(luckyBagFloatView, "luckyBag");
        return luckyBagFloatView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final InputMsgView mo١٠٧٢٩() {
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        InputMsgView inputMsgView = fragmentVideoSlaveBiuniqueRoomDetailBinding.inputLayout;
        Intrinsics.checkNotNullExpressionValue(inputMsgView, "inputLayout");
        return inputMsgView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final GiftPagerSelector mo١٠٧٣٠() {
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        GiftPagerSelector giftPagerSelector = fragmentVideoSlaveBiuniqueRoomDetailBinding.giftSelector;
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
        CoreManager.getCore(IVideoCall.class).callDetailSubmit(3002);
        IVideoCall core = CoreManager.getCore(IVideoCall.class);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        core.cancelCall(roomInfo != null ? roomInfo.getRoomId() : 0L);
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٧٨(false);
        toast(getString(R.string.loading_failed));
        m٤٦٧٦();
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٣٢(int i) {
        mo١٠٧٢٤().mo٥٢١٣(i);
        if (i == -2) {
            if (!AvRoomDataManager.get().isBiuniqueAllOnMic()) {
                mo٥٨٠٣();
                return;
            }
            if (!AvRoomDataManager.get().isHasLoadedVideoCall()) {
                mo٤٨٤٨().m٥٠٧٩();
                AbstractC١٦٣٨.m٥٧٤٩(12000L, new C١٤٨٢(this, 1));
            } else {
                मळझॵ r3 = AbstractC١٦٣٨.f٦١٥٧;
                if (r3 != null) {
                    r3.cancel((CancellationException) null);
                }
                AbstractC١٦٣٨.f٦١٥٧ = null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٤٦٩٧(int i) {
        WeakReference topActivity = BasicConfig.INSTANCE.getTopActivity();
        if (topActivity == null || ((Activity) topActivity.get()) == null) {
            return;
        }
        C١٣٠٧.m٣٥٤٢(getString(i == 1 ? R.string.biunique_cannot_connect_within_time1 : R.string.biunique_cannot_connect_within_time2), new Object[0]);
        CoreManager.getCore(IVideoCall.class).callDetailSubmit(i == 1 ? 3001 : 3002);
        IVideoCall core = CoreManager.getCore(IVideoCall.class);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        core.cancelCall(roomInfo != null ? roomInfo.getRoomId() : 0L);
        m٤٦٧٦();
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
        if (AvRoomDataManager.get().hasJoinAgoraChannelSuccess) {
            mo١٠٧٥٦();
            return true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.exit_the_room), new C١٤٩٠(this, 0)));
        arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.dialog_user_info_report_text), new C١٤٩٠(this, 1)));
        getDialogManager().ॿशऔठ(getString(R.string.la), arrayList);
        return true;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٣٩() {
        super.mo١٠٧٣٩();
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding.microContainer.f٥٣٢٣ != null) {
            kotlin.reflect.ऴइवम[] r0 = C٤٢٩٥.f١٤٧٦٣;
            SurfaceSource.INSTANCE.stopCapture();
            LogUtil.d("VideoOwnerMicroView", "stopCapture");
        }
        RoomQueueInfo roomQueueMemberInfoMyself = AvRoomDataManager.get().getRoomQueueMemberInfoMyself();
        if ((roomQueueMemberInfoMyself != null ? roomQueueMemberInfoMyself.mRoomMicInfo : null) == null || roomQueueMemberInfoMyself.mChatRoomMember == null || AvRoomDataManager.get().getMicroType() == 0) {
            return;
        }
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٨٣(roomQueueMemberInfoMyself.mRoomMicInfo.getPosition(), false);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final MessageOperationView mo١٠٧٤٥() {
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MessageOperationView messageOperationView = fragmentVideoSlaveBiuniqueRoomDetailBinding.messageOperationView;
        Intrinsics.checkNotNullExpressionValue(messageOperationView, "messageOperationView");
        return messageOperationView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LudoGameView mo١٠٧٤٩() {
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LudoGameView ludoGameView = fragmentVideoSlaveBiuniqueRoomDetailBinding.ludoView;
        Intrinsics.checkNotNullExpressionValue(ludoGameView, "ludoView");
        return ludoGameView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LuckyPoundView mo١٠٧٥١() {
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LuckyPoundView luckyPoundView = fragmentVideoSlaveBiuniqueRoomDetailBinding.luckyPound;
        Intrinsics.checkNotNullExpressionValue(luckyPoundView, "luckyPound");
        return luckyPoundView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٥٢() {
        C١٥٣٤ r0 = new C١٥٣٤();
        r0.f٤٩١٣ = 10;
        r0.m٤٩٥٤(this);
        showDialogFragment(r0);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final View mo١٠٧٥٣() {
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        AppCompatImageView appCompatImageView = fragmentVideoSlaveBiuniqueRoomDetailBinding.icRoomYouxi;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "icRoomYouxi");
        return appCompatImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٥٦() {
        ArrayList arrayList = new ArrayList();
        AbstractMvpPresenter mvpPresenter = getMvpPresenter();
        Intrinsics.ञड़ख़ॡ(mvpPresenter);
        if (((VideoRoomDetailPresenter) mvpPresenter).isOuterTube()) {
            int color = AbstractC٣٨٦٨.getColor(requireContext(), R.color.d_);
            arrayList.add(new ॼॴतअ.षग़य़ख(color, getString(R.string.warn_anchor), new C١٤٩٠(this, 2)));
            arrayList.add(new ॼॴतअ.षग़य़ख(color, getString(R.string.ban_type_anchor), new C١٤٩٠(this, 3)));
        }
        arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.exit_the_room), new C١٤٩٠(this, 4)));
        arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.dialog_user_info_report_text), new C١٤٩٠(this, 5)));
        getDialogManager().ॿशऔठ(getString(R.string.la), arrayList);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final MessageView mo١٠٧٥٨() {
        FragmentVideoSlaveBiuniqueRoomDetailBinding fragmentVideoSlaveBiuniqueRoomDetailBinding = this.f٤٦٤٢;
        if (fragmentVideoSlaveBiuniqueRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MessageView messageView = fragmentVideoSlaveBiuniqueRoomDetailBinding.messageView;
        Intrinsics.checkNotNullExpressionValue(messageView, "messageView");
        return messageView;
    }
}