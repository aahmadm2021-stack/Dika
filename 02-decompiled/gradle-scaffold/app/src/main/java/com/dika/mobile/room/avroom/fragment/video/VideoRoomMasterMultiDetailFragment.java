package com.dika.mobile.room.avroom.fragment.video;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC٠٦٤٧;
import com.blankj.utilcode.util.C١٣٠٧;
import com.dika.mobile.room.avroom.activity.AudioRoomBlackListActivity;
import com.dika.mobile.room.avroom.activity.RoomManagerListActivity;
import com.dika.mobile.room.avroom.activity.RoomSettingsActivity;
import com.dika.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog;
import com.dika.mobile.room.avroom.dialog.multi.MultiUserInfoDialog;
import com.dika.mobile.room.avroom.widget.bottom.VideoMultiMasterBottomView;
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
import com.dika.mobile.room.avroom.widget.msg.InputMsgView;
import com.dika.mobile.room.avroom.widget.msg.MessageOperationView;
import com.dika.mobile.room.avroom.widget.msg.MessageView;
import com.dika.mobile.room.avroom.widget.online.VideoOnlineMembersView;
import com.dika.mobile.room.avroom.widget.redpackage.LuckyBagFloatView;
import com.dika.mobile.room.avroom.widget.room.RoomBannerViewPager;
import com.dika.mobile.room.avroom.widget.room.RoomMissionUpdateView;
import com.dika.mobile.room.avroom.widget.room.StarTaskFloatView;
import com.dika.mobile.room.avroom.widget.room.VideoLiveTaskFloatView;
import com.dika.mobile.room.avroom.widget.turntable.TurntableFloatView;
import com.dika.mobile.room.gift.widget.GiftPagerSelector;
import com.dika.mobile.room.model.C١٦٢٧;
import com.dika.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.dika.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.dika.mobile.ui.me.setting.activity.FeedbackActivity;
import com.dika.mobile.ui.me.shopping.activity.DressUpMallActivity;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.erban.databinding.FragmentVideoMasterMultiRoomDetailBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.BlockInfo;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.pk.ContributeInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.JavaUtil;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٠١٨.AbstractC٢٤٤٠;
import p٠٨٥.C٢٨٥٢;
import p٢١١.C٣٥٠٩;
import p٢١٧.C٣٥٢٦;
import p٢١٧.InterfaceC٣٥٢٨;
import p٢٤٦.AbstractC٣٧١٥;
import p٣١٩.C٤١٤٤;
import p٣١٩.C٤١٤٦;
import p٣١٩.InterfaceC٤١٤٣;
import p٣٣٨.InterfaceC٤٢٣٤;
import णॹऊक.ॽॴऄऌ;

@CreatePresenter(VideoRoomDetailPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Host / Master
 * Detected Roles: Video Live Room (Camera / Stream), Room Master / Host Perspective, Room Moderator / Banned / Blacklisted
 * Domain Role Signals: MultiMicroApplySettingsDialog, RoomManagerListActivity
 */
public final class VideoRoomMasterMultiDetailFragment extends AbstractC١٥٠٤ implements InterfaceC٣٥٢٨, InterfaceC٤٢٣٤, InterfaceC٤١٤٣ {

    public int f٤٦٣٧ = 4;

    public C٤١٤٤ f٤٦٣٨;

    public FragmentVideoMasterMultiRoomDetailBinding f٤٦٣٩;

    public boolean f٤٦٤٠;

    @Override // p٢٥٧.AbstractC٣٧٤٧, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBindingInflate = FragmentVideoMasterMultiRoomDetailBinding.inflate(layoutInflater, viewGroup, false);
        this.f٤٦٣٩ = fragmentVideoMasterMultiRoomDetailBindingInflate;
        if (fragmentVideoMasterMultiRoomDetailBindingInflate == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        ConstraintLayout root = fragmentVideoMasterMultiRoomDetailBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return -1;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void onFindViews() {
        mo١٠٦٨٤();
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding != null) {
            fragmentVideoMasterMultiRoomDetailBinding.microContainer.m٥٢٠٦(this.f٤٦٣٧);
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
        this.f٤٦٣٧ = bundle.getInt("ROOM_SEAT_COUNT", 4);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void onResume() {
        super.onResume();
        if (this.f٤٦٤٠) {
            FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
            if (fragmentVideoMasterMultiRoomDetailBinding == null) {
                Intrinsics.थछबॼ("mBinding");
                throw null;
            }
            fragmentVideoMasterMultiRoomDetailBinding.microContainer.m٥١٩٨();
        } else {
            this.f٤٦٤٠ = true;
        }
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding2 = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding2 != null) {
            fragmentVideoMasterMultiRoomDetailBinding2.musicPlay.m٤١٣٦();
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final RoomMissionUpdateView mo١٠٦٦٣() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RoomMissionUpdateView roomMissionUpdateView = fragmentVideoMasterMultiRoomDetailBinding.roomMissionView;
        Intrinsics.checkNotNullExpressionValue(roomMissionUpdateView, "roomMissionView");
        return roomMissionUpdateView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٤٦٢٨(int i, boolean z) {
        ((VideoRoomDetailPresenter) getMvpPresenter()).getClass();
        RoomQueueInfo roomQueueInfo = BaseRoomDetailPresenter.m٥٦٢٠(i);
        if (roomQueueInfo == null || getMvpPresenter() == null || i == -1) {
            return;
        }
        ArrayList arrayList = new ArrayList(z ? 2 : 1);
        if (z) {
            arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.invite_text), new C١٥٠٥(i, this, 2)));
        }
        ॼॴतअ.षग़य़ख r6 = ॽॴऄऌ.ळउॷठ(requireContext(), roomQueueInfo.mRoomMicInfo.isMicLock(), new C١٤٩٥(this, i, roomQueueInfo, 0));
        Intrinsics.checkNotNullExpressionValue(r6, "createMicroLockOrUnLockItem(...)");
        arrayList.add(r6);
        getDialogManager().रझॵऋ(getString(R.string.la), arrayList);
    }

    @Override // com.dika.mobile.room.avroom.other.InterfaceC١٥١٥
    public final void mo٤٨٦٤(int i) {
        m٤٦٢٨(i, false);
    }

    @Override // com.dika.mobile.room.avroom.other.InterfaceC١٥١٥
    public final void mo٤٨٦٥(int i) {
        m٤٦٢٨(i, true);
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
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        VideoMultiMasterBottomView videoMultiMasterBottomView = fragmentVideoMasterMultiRoomDetailBinding.bottomView;
        Intrinsics.checkNotNullExpressionValue(videoMultiMasterBottomView, "bottomView");
        return videoMultiMasterBottomView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final ComingMsgView mo١٠٦٧٤() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding != null) {
            return fragmentVideoMasterMultiRoomDetailBinding.cmvMsg;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٧٧() {
        super.mo١٠٦٧٧();
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoMasterMultiRoomDetailBinding.microContainer.m٥١٩٨();
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٨٣(-1, true);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final GiftLazyView mo١٠٦٧٨() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        GiftLazyView giftLazyView = fragmentVideoMasterMultiRoomDetailBinding.giftView;
        Intrinsics.checkNotNullExpressionValue(giftLazyView, "giftView");
        return giftLazyView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٨١(RoomFunctionBean roomFunctionBean) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(roomFunctionBean, "bean");
        RoomFunctionEnum functionType = roomFunctionBean.getFunctionType();
        switch (functionType == null ? -1 : AbstractC١٤٨٦.f٤٦٧١[functionType.ordinal()]) {
            case 1:
                MultiMicroApplySettingsDialog.f٤٤٢٥.getClass();
                showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) new MultiMicroApplySettingsDialog());
                return;
            case 2:
                this.f٤٦٤٠ = false;
                FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
                if (fragmentVideoMasterMultiRoomDetailBinding != null) {
                    fragmentVideoMasterMultiRoomDetailBinding.musicPlay.m٤١٣٣();
                    return;
                } else {
                    Intrinsics.थछबॼ("mBinding");
                    throw null;
                }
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
                FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding2 = this.f٤٦٣٩;
                if (fragmentVideoMasterMultiRoomDetailBinding2 == null) {
                    Intrinsics.थछबॼ("mBinding");
                    throw null;
                }
                fragmentVideoMasterMultiRoomDetailBinding2.microContainer.getClass();
                RtcEngineManager.get().switchCamera();
                return;
            case 5:
                mo١٠٦٩٣();
                return;
            case 6:
                m١٠٦٧٦();
                return;
            case 7:
                णॵझऒ.षग़य़ख r7 = RoomSettingsActivity.f٤٣٢٧;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                r7.getClass();
                णॵझऒ.षग़य़ख.थछबॼ(contextRequireContext);
                return;
            case 8:
                int i = RoomManagerListActivity.f٤٣١٥;
                Context context = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context, "mContext");
                Intrinsics.checkNotNullParameter(context, "context");
                context.startActivity(new Intent(context, RoomManagerListActivity.class));
                return;
            case 9:
                int i2 = AudioRoomBlackListActivity.f٤٢٨٥;
                Context context2 = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context2, "mContext");
                kotlin.reflect.फ़घझओ.थणतख़(context2);
                return;
            case 10:
                m١٠٧٢٣("");
                return;
            case 11:
                C٣٥٠٩ r8 = FeedbackActivity.f٦٥٠٣;
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                r8.getClass();
                C٣٥٠٩.m١٠٢٩٣(contextRequireContext2);
                return;
            case 12:
                int i3 = DressUpMallActivity.f٦٥٢٧;
                Context context3 = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context3, "mContext");
                नखऴॴ.ञठऐॻ(context3);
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
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r0.m٩٢١٢(fragmentVideoMasterMultiRoomDetailBinding.clMasterRoot);
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding2 = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r0.m٩٢١٥(fragmentVideoMasterMultiRoomDetailBinding2.clMasterRoot.getId(), AbstractC٢٤٤٠.m٨٣٤٥(requireContext()));
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding3 = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding3 != null) {
            r0.m٩٢١١(fragmentVideoMasterMultiRoomDetailBinding3.clMasterRoot);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // p٣١٩.InterfaceC٤١٤٣
    public final void mo١١٢٧٨() {
        LogUtil.i("room_log ---> IM", "exit room -- 用户主动退出房间。");
        m٤٨٥٤();
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final DrawableTextView mo٤٨٣٨() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding != null) {
            return fragmentVideoMasterMultiRoomDetailBinding.tvHour;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final DrawableTextView mo١٠٦٩٠() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        DrawableTextView drawableTextView = fragmentVideoMasterMultiRoomDetailBinding.tvTopTime;
        Intrinsics.checkNotNullExpressionValue(drawableTextView, "tvTopTime");
        return drawableTextView;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final StarTaskFloatView mo٤٨٤٠() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding != null) {
            return fragmentVideoMasterMultiRoomDetailBinding.starTask;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // p٣٣٨.InterfaceC٤٢٣٤
    public final void mo١١٤٠٢(long j, String str) {
        Intrinsics.checkNotNullParameter(str, "avater");
        mo١٠٦٨٢(j, str);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LudoGameFloatView mo١٠٧٠٠() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LudoGameFloatView ludoGameFloatView = fragmentVideoMasterMultiRoomDetailBinding.ludoGame;
        Intrinsics.checkNotNullExpressionValue(ludoGameFloatView, "ludoGame");
        return ludoGameFloatView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.room.avroom.dialog.multi.MultiUserInfoDialog, java.lang.Object] */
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
        if (((VideoRoomDetailPresenter) getMvpPresenter()).isMyself(iMChatRoomMember.getAccount())) {
            mo١٠٧٥٢();
            return;
        }
        MultiUserInfoDialog.f٤٤٨٣.getClass();
        ?? r3 = C٣٥٠٩.m١٠٢٩٥(iMChatRoomMember, i);
        r3.f٤٤٨٤.षग़य़ख((Object) r3, MultiUserInfoDialog.f٤٤٨٢[0], this);
        showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) r3);
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤, p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٠٤(RoomInfo roomInfo) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        super.mo١٠٧٠٤(roomInfo);
        if (roomInfo.isOpenFeeRoom()) {
            ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٨٦(roomInfo);
        }
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٦٦٨();
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final RecycledImageView mo٤٨٤٥() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding != null) {
            return fragmentVideoMasterMultiRoomDetailBinding.ivMission;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final RoomBannerViewPager mo١٠٧٠٨() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RoomBannerViewPager roomBannerViewPager = fragmentVideoMasterMultiRoomDetailBinding.icRoomBanner;
        Intrinsics.checkNotNullExpressionValue(roomBannerViewPager, "icRoomBanner");
        return roomBannerViewPager;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final DrawableTextView mo٤٨٤٦() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding != null) {
            return fragmentVideoMasterMultiRoomDetailBinding.tvContributeNum;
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

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤, p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧١٠(RoomEvent roomEvent) {
        Intrinsics.checkNotNullParameter(roomEvent, "roomEvent");
        if (getMvpPresenter() != null) {
            int event = roomEvent.getEvent();
            if (event == 6 || event == 41) {
                ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٦٦٨();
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
                            LogUtil.i(((com.tongdaxing.erban.libcommon.base.ञड़ख़ॡ) this).TAG, "exit room -- CODE_FORCE_ON_LIVE clientType : ".concat(clientType));
                            IMNetEaseManager.get().exitRoom((ॺएतय.ओथऱछ) null);
                            finish();
                        }
                    }
                }
            } else if (event == 111) {
                mo٥٧٣٣(new RoomMicroApplyInfo());
            } else if (event != 119) {
                switch (event) {
                    case 55:
                    case 56:
                    case 57:
                        mo٥٧٣٣(roomEvent.getRoomMicroApplyInfo());
                        break;
                }
            } else {
                LogUtil.i("room_log ---> IM", "exit room --VIDEO_ROOM_SWITCH_BACKGROUND_TIMEOUT -- 用户切换到后台超过两分钟导致的退房处理。");
                m٤٨٥٤();
            }
        }
        super.mo١٠٧١٠(roomEvent);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final TurntableFloatView mo١٠٧١١() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        TurntableFloatView turntableFloatView = fragmentVideoMasterMultiRoomDetailBinding.turntable;
        Intrinsics.checkNotNullExpressionValue(turntableFloatView, "turntable");
        return turntableFloatView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧١٤() {
        FirebaseStatisticManager.onFirebaseEvent("room_click_linkmic");
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٦٦٨();
        C٣٥٢٦.f١٢٨٣٧.getClass();
        C٣٥٢٦ r0 = C٣٥٠٩.m١٠٢٩٦(0, -2);
        r0.f١٢٨٤١.षग़य़ख(r0, C٣٥٢٦.f١٢٨٣٨[0], this);
        showDialogFragment(r0);
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final MicroUserInfoView mo٤٨٤٨() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MicroUserInfoView microUserInfoView = fragmentVideoMasterMultiRoomDetailBinding.mivInfo;
        Intrinsics.checkNotNullExpressionValue(microUserInfoView, "mivInfo");
        return microUserInfoView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final AbstractC١٥٦٩ mo١٠٧٢٤() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        VideoMultiMicroView videoMultiMicroView = fragmentVideoMasterMultiRoomDetailBinding.microContainer;
        Intrinsics.checkNotNullExpressionValue(videoMultiMicroView, "microContainer");
        return videoMultiMicroView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LuckyBagFloatView mo١٠٧٢٧() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LuckyBagFloatView luckyBagFloatView = fragmentVideoMasterMultiRoomDetailBinding.luckyBag;
        Intrinsics.checkNotNullExpressionValue(luckyBagFloatView, "luckyBag");
        return luckyBagFloatView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final InputMsgView mo١٠٧٢٩() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        InputMsgView inputMsgView = fragmentVideoMasterMultiRoomDetailBinding.inputLayout;
        Intrinsics.checkNotNullExpressionValue(inputMsgView, "inputLayout");
        return inputMsgView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final GiftPagerSelector mo١٠٧٣٠() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        GiftPagerSelector giftPagerSelector = fragmentVideoMasterMultiRoomDetailBinding.giftSelector;
        Intrinsics.checkNotNullExpressionValue(giftPagerSelector, "giftSelector");
        return giftPagerSelector;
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
        this.f٤٦٤٠ = true;
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentVideoMasterMultiRoomDetailBinding.microContainer.m٥٢٠٢();
        C٤١٤٤ r0 = this.f٤٦٣٨;
        if (r0 != null) {
            r0.dismiss();
            this.f٤٦٣٨ = null;
        }
        C٤١٤٤ r1 = new C٤١٤٤();
        Bundle bundle = new Bundle();
        bundle.putInt("type", 0);
        r1.setArguments(bundle);
        this.f٤٦٣٨ = r1;
        showDialogFragment(r1);
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٨٣(-1, false);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final MessageOperationView mo١٠٧٤٥() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MessageOperationView messageOperationView = fragmentVideoMasterMultiRoomDetailBinding.messageOperationView;
        Intrinsics.checkNotNullExpressionValue(messageOperationView, "messageOperationView");
        return messageOperationView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LudoGameView mo١٠٧٤٩() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LudoGameView ludoGameView = fragmentVideoMasterMultiRoomDetailBinding.ludoView;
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
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LuckyPoundView luckyPoundView = fragmentVideoMasterMultiRoomDetailBinding.luckyPound;
        Intrinsics.checkNotNullExpressionValue(luckyPoundView, "luckyPound");
        return luckyPoundView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٥٢() {
        C١٥٣٤ r0 = new C١٥٣٤();
        r0.f٤٩١٣ = 6;
        r0.m٤٩٥٤(this);
        showDialogFragment(r0);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final View mo١٠٧٥٣() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        AppCompatImageView appCompatImageView = fragmentVideoMasterMultiRoomDetailBinding.icRoomYouxi;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "icRoomYouxi");
        return appCompatImageView;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final VideoOnlineMembersView mo٤٨٥٣() {
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding != null) {
            return fragmentVideoMasterMultiRoomDetailBinding.onlineView;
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
        if (roomMicroApplyInfo == null) {
            return;
        }
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding != null) {
            fragmentVideoMasterMultiRoomDetailBinding.bottomView.setupLianMicroView(roomMicroApplyInfo.getTotal() > 0);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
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
        FragmentVideoMasterMultiRoomDetailBinding fragmentVideoMasterMultiRoomDetailBinding = this.f٤٦٣٩;
        if (fragmentVideoMasterMultiRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MessageView messageView = fragmentVideoMasterMultiRoomDetailBinding.messageView;
        Intrinsics.checkNotNullExpressionValue(messageView, "messageView");
        return messageView;
    }
}