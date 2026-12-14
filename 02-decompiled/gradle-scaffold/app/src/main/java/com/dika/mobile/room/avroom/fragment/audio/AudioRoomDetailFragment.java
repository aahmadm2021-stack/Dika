package com.dika.mobile.room.avroom.fragment.audio;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.support.v4.media.session.AbstractC٠٠٠٠;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.RunnableC٠١٧٤;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.C٠٣٧٠;
import androidx.fragment.app.AbstractActivityC٠٦٤٤;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC٠٦٤٧;
import androidx.lifecycle.AbstractC٠٧٢٣;
import androidx.lifecycle.InterfaceC٠٧٢٠;
import androidx.recyclerview.widget.C٠٨٥٨;
import androidx.swiperefreshlayout.widget.RunnableC٠٩٦٤;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.blankj.utilcode.util.AbstractC١٢٩٨;
import com.blankj.utilcode.util.C١٣٠٧;
import com.dika.mobile.base.fragment.AbstractC١٤٤٦;
import com.dika.mobile.base.fragment.AbstractC١٤٥٣;
import com.dika.mobile.room.RoomFrameActivity;
import com.dika.mobile.room.avroom.activity.AudioRoomBlackListActivity;
import com.dika.mobile.room.avroom.activity.RoomFinishedActivity;
import com.dika.mobile.room.avroom.activity.RoomInviteActivity;
import com.dika.mobile.room.avroom.activity.RoomManagerListActivity;
import com.dika.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.dika.mobile.room.avroom.activity.RoomSettingsActivity;
import com.dika.mobile.room.avroom.activity.RoomSettingsByAudienceActivity;
import com.dika.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog;
import com.dika.mobile.room.avroom.dialog.game.CountDownTimerC١٤٦٩;
import com.dika.mobile.room.avroom.dialog.movie.MovieListDialog;
import com.dika.mobile.room.avroom.other.C١٥٠٨;
import com.dika.mobile.room.avroom.other.C١٥١٠;
import com.dika.mobile.room.avroom.other.C١٥١٤;
import com.dika.mobile.room.avroom.other.C١٥١٨;
import com.dika.mobile.room.avroom.widget.audioPk.AudioPkFloatView;
import com.dika.mobile.room.avroom.widget.audioPk.AudioPkPanelView;
import com.dika.mobile.room.avroom.widget.bottom.AudioBottomView;
import com.dika.mobile.room.avroom.widget.dialog.C١٥٣٤;
import com.dika.mobile.room.avroom.widget.enter.ComingMsgView;
import com.dika.mobile.room.avroom.widget.game.LudoGameFloatView;
import com.dika.mobile.room.avroom.widget.game.LudoGameView;
import com.dika.mobile.room.avroom.widget.gift.GiftLazyView;
import com.dika.mobile.room.avroom.widget.level.RoomLevelTaskFloatView;
import com.dika.mobile.room.avroom.widget.lucky.LuckyPoundView;
import com.dika.mobile.room.avroom.widget.micro.AbstractC١٥٦٩;
import com.dika.mobile.room.avroom.widget.micro.AudioMicroView;
import com.dika.mobile.room.avroom.widget.micro.AudioRoomPipView;
import com.dika.mobile.room.avroom.widget.movie.YoutubeView;
import com.dika.mobile.room.avroom.widget.msg.InputMsgView;
import com.dika.mobile.room.avroom.widget.msg.MessageOperationView;
import com.dika.mobile.room.avroom.widget.msg.MessageView;
import com.dika.mobile.room.avroom.widget.redpackage.LuckyBagFloatView;
import com.dika.mobile.room.avroom.widget.room.AudioRoomSlideLayout;
import com.dika.mobile.room.avroom.widget.room.C١٥٩٠;
import com.dika.mobile.room.avroom.widget.room.RoomBannerViewPager;
import com.dika.mobile.room.avroom.widget.room.RoomConstraintLayout;
import com.dika.mobile.room.avroom.widget.room.RoomMissionUpdateView;
import com.dika.mobile.room.avroom.widget.room.VideoLiveTaskFloatView;
import com.dika.mobile.room.avroom.widget.turntable.TurntableFloatView;
import com.dika.mobile.room.dialog.audioPk.AudioPkCreatePkDialogFragment;
import com.dika.mobile.room.dialog.audioPk.AudioPkInviteFriendsListDialog;
import com.dika.mobile.room.dialog.audioPk.AudioPkInvitedUserDialog;
import com.dika.mobile.room.dialog.audioPk.AudioPkMatchWaitingDialog;
import com.dika.mobile.room.dialog.roomModel.RoomModeMusicListDialog;
import com.dika.mobile.room.dialog.roomModel.RoomModelDialog;
import com.dika.mobile.room.dialog.roomModel.RoomModelMusicModeDialog;
import com.dika.mobile.room.gift.widget.GiftPagerSelector;
import com.dika.mobile.room.model.C١٦٢٧;
import com.dika.mobile.room.presenter.audio.AudioRoomDetailPresenter;
import com.dika.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.dika.mobile.ui.me.setting.activity.FeedbackActivity;
import com.dika.mobile.ui.me.shopping.activity.DressUpMallActivity;
import com.dika.mobile.ui.web.activity.CommonWebViewActivity;
import com.dika.mobile.ui.widget.AnimationPlayerView;
import com.google.firebase.AbstractC٢٣٣٩;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.erban.databinding.FragmentAudioRoomDetailBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.BlockInfo;
import com.tongdaxing.xchat_core.bean.ChatRoomMessage;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.im.AudioPKInviteAttachment;
import com.tongdaxing.xchat_core.bean.im.AudioPKPanelInfoAttachment;
import com.tongdaxing.xchat_core.bean.im.AudioPkRejectedAttachment;
import com.tongdaxing.xchat_core.bean.im.RoomCoupleUpMicroAttachment;
import com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo;
import com.tongdaxing.xchat_core.bean.room.RoomCpInfo;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.RoomPairInfo;
import com.tongdaxing.xchat_core.bean.room.RoomPairResultInfo;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPKStateEnum;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkHelper;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkInfoDTO;
import com.tongdaxing.xchat_core.bean.room.audioPk.IAudioPkCoreClient;
import com.tongdaxing.xchat_core.bean.room.movie.RoomMovieInfo;
import com.tongdaxing.xchat_core.bean.room.prepare.RoomPreviewInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.IAudioRoomModeCoreClient;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelBirthdayAwardInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelBirthdayProgressInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelUserInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_core.im.room.IIMRoomCore;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.ChatUtil;
import com.tongdaxing.xchat_framework.util.util.JavaUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.ऴइवम;
import kotlin.reflect.फ़घझओ;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.पखऊय;
import kotlinx.coroutines.मळझॵ;
import p٠١٥.AbstractC٢٤٢٧;
import p٠١٨.AbstractC٢٤٤٠;
import p٠٢٦.C٢٥٢٠;
import p٠٢٦.C٢٥٢١;
import p٠٢٦.C٢٥٢٣;
import p٠٢٦.C٢٥٣٠;
import p٠٢٦.C٢٥٣٤;
import p٠٢٦.C٢٥٣٧;
import p٠٢٦.InterfaceC٢٥٢٦;
import p٠٣٢.RunnableC٢٥٩٠;
import p٠٣٣.InterfaceC٢٥٩٨;
import p٠٣٣.InterfaceC٢٦٠١;
import p٠٨٥.C٢٨٥٢;
import p٠٨٥.C٢٨٥٤;
import p١٢٨.C٣٠٩٢;
import p١٥٢.AbstractC٣١٩٠;
import p١٩٣.InterfaceC٣٤٠٧;
import p٢١١.C٣٥٠٩;
import p٢١٧.InterfaceC٣٥٢٨;
import p٢١٧.InterfaceC٣٥٣٣;
import p٢٤٦.AbstractC٣٧١٥;
import p٢٥٧.AbstractC٣٧٤٧;
import p٣٠٢.C٤٠١٠;
import p٣٠٢.C٤٠١١;
import p٣٠٢.C٤٠٢١;
import p٣١٩.C٤١٤٥;
import p٣٤٦.C٤٢٦٩;
import p٣٤٧.InterfaceC٤٢٨٢;
import णॹऊक.ॽॴऄऌ;

@CreatePresenter(AudioRoomDetailPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Dual-Mode (Self/Owner vs Other-User/Visitor)
 * Detected Roles: Self vs Other User (Owner vs Visitor), Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience, Room Moderator / Banned / Blacklisted, PK Team Leader vs Challenger
 * Self / Owner View Signals: isOwner
 * Other-User / Visitor Signals: targetUid
 * Domain Role Signals: MultiMicroApplySettingsDialog, micPosition, isRoomOwner, RoomManagerListActivity, isManager, pkInviteTime
 * Key Role Branches:
 *   - L766 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) {
 *   - L1039 [PK Role]: if (!TextUtils.equals(inviteData.getInviteUid(), String.valueOf(((IAuthCore) CoreManager.getCore
 *   - L1539 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) {
 *   - L1815 [Host / Master / Slave]: if (!AvRoomDataManager.get().isRoomOwner()) {
 *   - L1948 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) {
 */
public final class AudioRoomDetailFragment extends AbstractC٣٧٤٧<InterfaceC٣٤٠٧, AudioRoomDetailPresenter> implements InterfaceC٣٤٠٧, InterfaceC٤٢٨٢, InterfaceC٢٦٠١, InterfaceC٢٥٩٨, InterfaceC٢٥٢٦, InterfaceC٣٥٢٨, InterfaceC٣٥٣٣ {

    public मळझॵ f٤٥٠٧;

    public FragmentAudioRoomDetailBinding f٤٥٠٨;

    public AbstractC١٤٤٦ f٤٥٠٩;

    @Override // p٢٥٧.AbstractC٣٧٤٧, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBindingInflate = FragmentAudioRoomDetailBinding.inflate(layoutInflater, viewGroup, false);
        this.f٤٥٠٨ = fragmentAudioRoomDetailBindingInflate;
        if (fragmentAudioRoomDetailBindingInflate == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RoomConstraintLayout root = fragmentAudioRoomDetailBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CoreEvent(coreClientClass = IAudioRoomModeCoreClient.class)
    public final void onAudioBirthdayShowGiftHint(Integer num) {
        Locale locale = Locale.US;
        String string = this.mContext.getString(R.string.room_model_birthday_gift_lock);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C٢٥٢١ r5 = ॠडउऎ.ॺलऎऑ.अरचॶ(C٢٥٢١.f٩٩٨٥, AbstractC٣١٩٠.m٩٧٩٩(new Object[]{Integer.valueOf(num != null ? num.intValue() : 0)}, 1, locale, string, "format(...)"), getString(R.string.view_more), 1);
        C١٤٧٩ r0 = new C١٤٧٩(this);
        Intrinsics.checkNotNullParameter(r0, "delegate");
        r5.f٩٩٨٩ = r0;
        showDialogFragment(r5);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void onDestroy() {
        मळझॵ r0 = this.f٤٥٠٧;
        if (r0 != null) {
            r0.cancel((CancellationException) null);
        }
        this.f٤٥٠٧ = null;
        super.onDestroy();
        m٤٤١٨();
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public final void onInviteUserUpMic(boolean z, int i, String str) {
        Intrinsics.checkNotNullParameter(str, "micUid");
        if (!z) {
            long jStr2long = JavaUtil.str2long(str);
            if (jStr2long > 0) {
                IMNetEaseManager.get().inviteMicroPhoneBySdk(jStr2long, i);
                return;
            }
            return;
        }
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        int roomType = currentRoomInfo != null ? currentRoomInfo.getRoomType() : 0;
        long roomId = currentRoomInfo != null ? currentRoomInfo.getRoomId() : 0L;
        StringBuilder sb = AbstractC٠٠٠٠.m٦(i, "RoomInviteActivity do operateUpMicro -- micPosition : ", roomType, " ; roomType : ", " ; roomId : ");
        sb.append(roomId);
        LogUtil.i("room_log ---> IM", sb.toString());
        ((AudioRoomDetailPresenter) getMvpPresenter()).m٥٦٥٦(i, false);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void onResume() {
        super.onResume();
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentAudioRoomDetailBinding.musicView.m٤١٣٦();
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        if (roomInfo == null || roomInfo.getRoomMode() != 6 || this.f١٣٤٠٠) {
            return;
        }
        ((AudioRoomDetailPresenter) getMvpPresenter()).m٥٦٥١();
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void onSetListener() {
        super.onSetListener();
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentAudioRoomDetailBinding.microContainer.m٥١٥٥(this);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentAudioRoomDetailBinding2.audioPkPanelView.m٤٨٨٦(this);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding3 != null) {
            fragmentAudioRoomDetailBinding3.audioPkFloatView.m٤٨٧٩(this);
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
    public final void onViewCreated(View view, Bundle bundle) throws IllegalStateException {
        RoomPreviewInfo preViewRoomInfo;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.f١٣٣٩٤) {
            RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
            if (currentRoomInfo != null) {
                if (mo١٠٧١١() != null) {
                    ((AudioRoomDetailPresenter) getMvpPresenter()).f٦٠٣٤.getClass();
                    if (C١٦٢٧.m٥٥٩٥() != null && AvRoomDataManager.get().hasTurnTableGame()) {
                        ((AudioRoomDetailPresenter) getMvpPresenter()).m٥٦٦٠(currentRoomInfo.getRoomId());
                    }
                }
                mo١٠٧٠٤(currentRoomInfo);
                ((AudioRoomDetailPresenter) getMvpPresenter()).m٥٦٨٥(currentRoomInfo.getRoomType(), currentRoomInfo.getUid());
                m٤٤٠٥();
            }
            this.f١٣٣٩٤ = false;
        }
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RoomConstraintLayout roomConstraintLayout = fragmentAudioRoomDetailBinding.clMasterRoot;
        AudioRoomSlideLayout audioRoomSlideLayout = fragmentAudioRoomDetailBinding.slideLayout;
        Intrinsics.checkNotNullExpressionValue(audioRoomSlideLayout, "slideLayout");
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MessageView messageView = fragmentAudioRoomDetailBinding2.messageView;
        Intrinsics.checkNotNullExpressionValue(messageView, "messageView");
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding3 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        AudioMicroView audioMicroView = fragmentAudioRoomDetailBinding3.microContainer;
        Intrinsics.checkNotNullExpressionValue(audioMicroView, "microContainer");
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding4 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding4 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        ConstraintLayout constraintLayout = fragmentAudioRoomDetailBinding4.clRightView;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "clRightView");
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding5 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding5 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        YoutubeView youtubeView = fragmentAudioRoomDetailBinding5.youtube;
        Intrinsics.checkNotNullExpressionValue(youtubeView, "youtube");
        roomConstraintLayout.getClass();
        Intrinsics.checkNotNullParameter(audioRoomSlideLayout, "slideLayout");
        Intrinsics.checkNotNullParameter(messageView, "roomMsgView");
        Intrinsics.checkNotNullParameter(audioMicroView, "roomMicView");
        Intrinsics.checkNotNullParameter(constraintLayout, "rightView");
        Intrinsics.checkNotNullParameter(youtubeView, "youtubeView");
        roomConstraintLayout.f٥٥٠٠ = audioRoomSlideLayout;
        roomConstraintLayout.f٥٥٠١ = messageView;
        roomConstraintLayout.f٥٤٩٧ = audioMicroView;
        roomConstraintLayout.f٥٤٩٩ = constraintLayout;
        roomConstraintLayout.f٥٤٩٨ = youtubeView;
        audioRoomSlideLayout.setOnPageChangeCallback(new C١٥٩٠(audioMicroView, roomConstraintLayout, audioRoomSlideLayout, messageView, constraintLayout, youtubeView));
        if (AvRoomDataManager.get().getRoomInfo() != null) {
            RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
            if (roomInfo != null) {
                String roomModeVggUrl = roomInfo.getRoomModeVggUrl();
                String roomModeVapUrl = roomInfo.getRoomModeVapUrl();
                String roomModePicUrl = roomInfo.getRoomModePicUrl();
                String backPicUrl = roomInfo.getBackPicUrl();
                FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding6 = this.f٤٥٠٨;
                if (fragmentAudioRoomDetailBinding6 == null) {
                    Intrinsics.थछबॼ("mBinding");
                    throw null;
                }
                RecycledImageView recycledImageView = fragmentAudioRoomDetailBinding6.ivRoomBg;
                Intrinsics.checkNotNullExpressionValue(recycledImageView, "ivRoomBg");
                FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding7 = this.f٤٥٠٨;
                if (fragmentAudioRoomDetailBinding7 == null) {
                    Intrinsics.थछबॼ("mBinding");
                    throw null;
                }
                AnimationPlayerView animationPlayerView = fragmentAudioRoomDetailBinding7.animateRoomBg;
                Intrinsics.checkNotNullExpressionValue(animationPlayerView, "animateRoomBg");
                m٤٤١١(roomModeVggUrl, roomModeVapUrl, roomModePicUrl, backPicUrl, recycledImageView, animationPlayerView);
                return;
            }
            return;
        }
        if (AvRoomDataManager.get().getPreViewRoomInfo() == null || (preViewRoomInfo = AvRoomDataManager.get().getPreViewRoomInfo()) == null) {
            return;
        }
        String roomModeVggUrl2 = preViewRoomInfo.getRoomModeVggUrl();
        String roomModeVapUrl2 = preViewRoomInfo.getRoomModeVapUrl();
        String roomModePicUrl2 = preViewRoomInfo.getRoomModePicUrl();
        String backPicUrl2 = preViewRoomInfo.getBackPicUrl();
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding8 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding8 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RecycledImageView recycledImageView2 = fragmentAudioRoomDetailBinding8.ivRoomBg;
        Intrinsics.checkNotNullExpressionValue(recycledImageView2, "ivRoomBg");
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding9 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding9 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        AnimationPlayerView animationPlayerView2 = fragmentAudioRoomDetailBinding9.animateRoomBg;
        Intrinsics.checkNotNullExpressionValue(animationPlayerView2, "animateRoomBg");
        m٤٤١١(roomModeVggUrl2, roomModeVapUrl2, roomModePicUrl2, backPicUrl2, recycledImageView2, animationPlayerView2);
    }

    @Override // com.dika.mobile.room.avroom.other.InterfaceC١٥١٥
    public final void mo٤٨٦٢(int i) {
        mo٨٥٦٧(i);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final RoomMissionUpdateView mo١٠٦٦٣() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RoomMissionUpdateView roomMissionUpdateView = fragmentAudioRoomDetailBinding.roomMissionView;
        Intrinsics.checkNotNullExpressionValue(roomMissionUpdateView, "roomMissionView");
        return roomMissionUpdateView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٦٤(RoomInfo roomInfo) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        m١٠٧١٦();
        String roomModeVggUrl = roomInfo.getRoomModeVggUrl();
        String roomModeVapUrl = roomInfo.getRoomModeVapUrl();
        String roomModePicUrl = roomInfo.getRoomModePicUrl();
        String backPicUrl = roomInfo.getBackPicUrl();
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RecycledImageView recycledImageView = fragmentAudioRoomDetailBinding.ivRoomBg;
        Intrinsics.checkNotNullExpressionValue(recycledImageView, "ivRoomBg");
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        AnimationPlayerView animationPlayerView = fragmentAudioRoomDetailBinding2.animateRoomBg;
        Intrinsics.checkNotNullExpressionValue(animationPlayerView, "animateRoomBg");
        m٤٤١١(roomModeVggUrl, roomModeVapUrl, roomModePicUrl, backPicUrl, recycledImageView, animationPlayerView);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٦٦(RoomInfo roomInfo) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        this.f١٣٣٩٤ = true;
    }

    @Override // com.dika.mobile.room.avroom.other.InterfaceC١٥١٥
    public final void mo٤٨٦٤(int i) {
        ((AudioRoomDetailPresenter) getMvpPresenter()).m٥٦٥٥(i, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.avroom.other.InterfaceC١٥١٥
    public final void mo٤٨٦٥(final int i) {
        ((AudioRoomDetailPresenter) getMvpPresenter()).getClass();
        final RoomQueueInfo roomQueueInfo = BaseRoomDetailPresenter.m٥٦٢٠(i);
        if ((roomQueueInfo != null ? roomQueueInfo.mRoomMicInfo : null) == null || getMvpPresenter() == null) {
            return;
        }
        ((AudioRoomDetailPresenter) getMvpPresenter()).getClass();
        if (!BaseRoomDetailPresenter.m٥٦٣٥()) {
            ((AudioRoomDetailPresenter) getMvpPresenter()).getClass();
            if (!BaseRoomDetailPresenter.m٥٦٤٦()) {
                ((AudioRoomDetailPresenter) getMvpPresenter()).m٥٦٥٦(i, false);
                return;
            }
        }
        ArrayList arrayList = new ArrayList(4);
        final int i2 = 0;
        arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.invite_text), new ॼॴतअ.ओथऱछ(this) { // from class: com.dika.mobile.room.avroom.fragment.audio.इॡॵग

            public final /* synthetic */ AudioRoomDetailFragment f٤٥١٢;

            {
                this.f٤٥١٢ = this;
            }

            public final void onClick() {
                int i3 = i;
                झढ़घॡ.ओथऱछ r2 = this.f٤٥١٢;
                switch (i2) {
                    case 0:
                        AbstractActivityC٠٦٤٤ activity = r2.getActivity();
                        int i4 = RoomInviteActivity.f٤٣٠٢;
                        Intent intent = new Intent(activity, RoomInviteActivity.class);
                        intent.putExtra("position", i3);
                        activity.startActivity(intent);
                        break;
                    case 1:
                        ((AudioRoomDetailPresenter) r2.getMvpPresenter()).m٥٦٥٦(i3, false);
                        break;
                    default:
                        ((AudioRoomDetailPresenter) r2.getMvpPresenter()).m٥٦٥٦(i3, false);
                        break;
                }
            }
        }));
        ॼॴतअ.षग़य़ख r2 = ॽॴऄऌ.ईॽॺड(getContext(), roomQueueInfo.mRoomMicInfo.isMicMute(), new ॼॴतअ.ओथऱछ(this) { // from class: com.dika.mobile.room.avroom.fragment.audio.ॿशऔठ

            public final /* synthetic */ AudioRoomDetailFragment f٤٥٣٨;

            {
                this.f٤٥٣٨ = this;
            }

            public final void onClick() {
                switch (i2) {
                    case 0:
                        ((AudioRoomDetailPresenter) this.f٤٥٣٨.getMvpPresenter()).m٥٦٧٥(i, roomQueueInfo.mRoomMicInfo.isMicMute());
                        break;
                    default:
                        ((AudioRoomDetailPresenter) this.f٤٥٣٨.getMvpPresenter()).m٥٦٥٥(i, !roomQueueInfo.mRoomMicInfo.isMicLock());
                        break;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(r2, "createForbidMicroOrNotItem(...)");
        arrayList.add(r2);
        final int i3 = 1;
        ॼॴतअ.षग़य़ख r0 = ॽॴऄऌ.ळउॷठ(getContext(), roomQueueInfo.mRoomMicInfo.isMicLock(), new ॼॴतअ.ओथऱछ(this) { // from class: com.dika.mobile.room.avroom.fragment.audio.ॿशऔठ

            public final /* synthetic */ AudioRoomDetailFragment f٤٥٣٨;

            {
                this.f٤٥٣٨ = this;
            }

            public final void onClick() {
                switch (i3) {
                    case 0:
                        ((AudioRoomDetailPresenter) this.f٤٥٣٨.getMvpPresenter()).m٥٦٧٥(i, roomQueueInfo.mRoomMicInfo.isMicMute());
                        break;
                    default:
                        ((AudioRoomDetailPresenter) this.f٤٥٣٨.getMvpPresenter()).m٥٦٥٥(i, !roomQueueInfo.mRoomMicInfo.isMicLock());
                        break;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(r0, "createMicroLockOrUnLockItem(...)");
        arrayList.add(r0);
        ((AudioRoomDetailPresenter) getMvpPresenter()).getClass();
        if (BaseRoomDetailPresenter.m٥٦٣٥() && AvRoomDataManager.get().isRoomOwnerFreeToMove()) {
            final int i4 = 1;
            arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.move_to_mic), new ॼॴतअ.ओथऱछ(this) { // from class: com.dika.mobile.room.avroom.fragment.audio.इॡॵग

                public final /* synthetic */ AudioRoomDetailFragment f٤٥١٢;

                {
                    this.f٤٥١٢ = this;
                }

                public final void onClick() {
                    int i5 = i;
                    झढ़घॡ.ओथऱछ r3 = this.f٤٥١٢;
                    switch (i4) {
                        case 0:
                            AbstractActivityC٠٦٤٤ activity = r3.getActivity();
                            int i6 = RoomInviteActivity.f٤٣٠٢;
                            Intent intent = new Intent(activity, RoomInviteActivity.class);
                            intent.putExtra("position", i5);
                            activity.startActivity(intent);
                            break;
                        case 1:
                            ((AudioRoomDetailPresenter) r3.getMvpPresenter()).m٥٦٥٦(i5, false);
                            break;
                        default:
                            ((AudioRoomDetailPresenter) r3.getMvpPresenter()).m٥٦٥٦(i5, false);
                            break;
                    }
                }
            }));
        } else {
            ((AudioRoomDetailPresenter) getMvpPresenter()).getClass();
            if (BaseRoomDetailPresenter.m٥٦٤٦()) {
                final int i5 = 2;
                arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.move_to_mic), new ॼॴतअ.ओथऱछ(this) { // from class: com.dika.mobile.room.avroom.fragment.audio.इॡॵग

                    public final /* synthetic */ AudioRoomDetailFragment f٤٥١٢;

                    {
                        this.f٤٥١٢ = this;
                    }

                    public final void onClick() {
                        int i6 = i;
                        झढ़घॡ.ओथऱछ r3 = this.f٤٥١٢;
                        switch (i5) {
                            case 0:
                                AbstractActivityC٠٦٤٤ activity = r3.getActivity();
                                int i7 = RoomInviteActivity.f٤٣٠٢;
                                Intent intent = new Intent(activity, RoomInviteActivity.class);
                                intent.putExtra("position", i6);
                                activity.startActivity(intent);
                                break;
                            case 1:
                                ((AudioRoomDetailPresenter) r3.getMvpPresenter()).m٥٦٥٦(i6, false);
                                break;
                            default:
                                ((AudioRoomDetailPresenter) r3.getMvpPresenter()).m٥٦٥٦(i6, false);
                                break;
                        }
                    }
                }));
            }
        }
        getDialogManager().रझॵऋ(getString(R.string.la), arrayList);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final RoomLevelTaskFloatView mo١٠٦٧٠() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RoomLevelTaskFloatView roomLevelTaskFloatView = fragmentAudioRoomDetailBinding.roomLevelTask;
        Intrinsics.checkNotNullExpressionValue(roomLevelTaskFloatView, "roomLevelTask");
        return roomLevelTaskFloatView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final /* bridge */ /* synthetic */ VideoLiveTaskFloatView mo١٠٦٧٢() {
        return null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final AbstractC٣٧١٥ mo١٠٦٧٣() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        AudioBottomView audioBottomView = fragmentAudioRoomDetailBinding.bottomView;
        Intrinsics.checkNotNullExpressionValue(audioBottomView, "bottomView");
        return audioBottomView;
    }

    @Override // p٠٢٦.InterfaceC٢٥٢٦
    public final void mo٨٥٦٧(int i) {
        if (i != BaseUrl.ROOM_MODEL_RULE_TYPE_NORMAL) {
            showDialogFragment(C٢٥٢٣.m٨٥٦٠(i));
            return;
        }
        C٢٥٢٣ r2 = C٢٥٢٣.m٨٥٦٠(i);
        r2.f٩٩٩٤ = new C١٤٧٤(this);
        showDialogFragment((AbstractC١٤٥٣) r2);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final ComingMsgView mo١٠٦٧٤() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding != null) {
            return fragmentAudioRoomDetailBinding.cmvMsg;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // com.dika.mobile.room.avroom.other.InterfaceC١٥١٥
    public final void mo٤٨٦٦() {
        FirebaseStatisticManager.onFirebaseEvent("click_birthday_mode_giftbox_count");
        ((AudioRoomDetailPresenter) getMvpPresenter()).m٥٦١٢(true);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final GiftLazyView mo١٠٦٧٨() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        GiftLazyView giftLazyView = fragmentAudioRoomDetailBinding.giftView;
        Intrinsics.checkNotNullExpressionValue(giftLazyView, "giftView");
        return giftLazyView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٨٠() throws IllegalStateException {
        FirebaseStatisticManager.onFirebaseEvent("voice_pk_entry_click");
        m٤٤٠٣(false);
    }

    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧٠٨() {
        RoomModelBirthdayProgressInfo birthdayProgressInfo = AvRoomDataManager.get().getBirthdayProgressInfo();
        if (birthdayProgressInfo != null) {
            if (birthdayProgressInfo.isReceive() || !AvRoomDataManager.get().isOwnerOnBirthdayMic()) {
                birthdayProgressInfo = null;
            }
            if (birthdayProgressInfo != null) {
                C٢٥٣٧.f١٠٠٣٣.getClass();
                C٢٥٣٧ r0 = new C٢٥٣٧();
                Intrinsics.checkNotNullParameter(this, "delegate");
                r0.f١٠٠٣٤ = this;
                showDialogFragment(r0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٨١(RoomFunctionBean roomFunctionBean) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(roomFunctionBean, "bean");
        RoomFunctionEnum functionType = roomFunctionBean.getFunctionType();
        switch (functionType == null ? -1 : AbstractC١٤٧٧.f٤٥٢٧[functionType.ordinal()]) {
            case 1:
                FirebaseStatisticManager.onFirebaseEvent("click_room_mode_count");
                m٤٤٢١();
                return;
            case 2:
                FirebaseStatisticManager.onFirebaseEvent("voice_pk_entry_click");
                m٤٤٠٣(false);
                return;
            case 3:
                if (!AvRoomDataManager.get().isOwnerOnMic()) {
                    C١٣٠٧.m٣٥٤١(getString(R.string.play_music_hint_need_on_mic), new Object[0]);
                    return;
                }
                FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
                if (fragmentAudioRoomDetailBinding != null) {
                    fragmentAudioRoomDetailBinding.musicView.m٤١٣٣();
                    return;
                } else {
                    Intrinsics.थछबॼ("mBinding");
                    throw null;
                }
            case 4:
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
            case 5:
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
            case 6:
                FirebaseStatisticManager.onFirebaseEvent("click_forbid_all_mic");
                ((AudioRoomDetailPresenter) getMvpPresenter()).m٥٦١١(1);
                return;
            case 7:
                FirebaseStatisticManager.onFirebaseEvent("click_no_forbid_all_mic");
                ((AudioRoomDetailPresenter) getMvpPresenter()).m٥٦١١(0);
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
                फ़घझओ.थणतख़(context2);
                return;
            case 10:
                C٣٥٠٩ r9 = FeedbackActivity.f٦٥٠٣;
                Context contextRequireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                r9.getClass();
                C٣٥٠٩.m١٠٢٩٣(contextRequireContext3);
                return;
            case 11:
                DemoCache.saveRoomPublicGiftInfo(!DemoCache.readRoomPublicGiftInfo());
                return;
            case 12:
                m١٠٧٢٣("");
                return;
            case 13:
                RoomInfo currentRoomInfo2 = AvRoomDataManager.get().getCurrentRoomInfo();
                long roomId = currentRoomInfo2 != null ? currentRoomInfo2.getRoomId() : -1L;
                if (roomId > 0) {
                    getDialogManager().अधबह();
                    ((AudioRoomDetailPresenter) getMvpPresenter()).m٥٦٧٨(String.valueOf(roomId));
                    return;
                }
                return;
            case 14:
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
            case 15:
                m١٠٧٦٤(2, this.f١٣٤٠٩);
                return;
            case 16:
                IMNetEaseManager.get().exitRoom((ॺएतय.ओथऱछ) null);
                finish();
                return;
            case 17:
                int i4 = RoomPersonalChatDialog.f٤٣١٦;
                Context contextRequireContext4 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                Intrinsics.checkNotNullParameter(contextRequireContext4, "context");
                contextRequireContext4.startActivity(new Intent(contextRequireContext4, RoomPersonalChatDialog.class));
                return;
            default:
                return;
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٨٢(long j, String str) {
        Intrinsics.checkNotNullParameter(str, "avater");
        GiftPagerSelector giftPagerSelector = mo١٠٧٣٠();
        ऴइवम[] r1 = GiftPagerSelector.f٥٩٢٠;
        giftPagerSelector.m٥٥٦٧(j, str, null);
        mo١٠٧٣٠().m٥٥٧٩(this);
        mo١٠٧٣٠().m٥٥٦٥();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٨٤() {
        C٢٨٥٢ r0 = new C٢٨٥٢();
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r0.m٩٢١٢(fragmentAudioRoomDetailBinding.clMasterRoot);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r0.m٩٢١٥(fragmentAudioRoomDetailBinding2.clMasterRoot.getId(), AbstractC٢٤٤٠.m٨٣٤٥(requireContext()));
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding3 != null) {
            r0.m٩٢١١(fragmentAudioRoomDetailBinding3.clMasterRoot);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // com.dika.mobile.room.avroom.other.InterfaceC١٥١٥
    public final void mo٤٨٦٧() {
        ((AudioRoomDetailPresenter) getMvpPresenter()).f٦٠٣٤.getClass();
        RoomInfo roomInfo = C١٦٢٧.m٥٥٩٥();
        if (roomInfo != null) {
            long roomId = roomInfo.getRoomId();
            Number numberValueOf = Long.valueOf(roomId);
            if (roomId <= 0) {
                numberValueOf = null;
            }
            if (numberValueOf != null) {
                long jLongValue = numberValueOf.longValue();
                FirebaseStatisticManager.onFirebaseEvent("click_match_mode_start_match_confirm");
                final AudioRoomDetailPresenter audioRoomDetailPresenter = (AudioRoomDetailPresenter) getMvpPresenter();
                String strValueOf = String.valueOf(jLongValue);
                audioRoomDetailPresenter.getClass();
                Intrinsics.checkNotNullParameter(strValueOf, "roomId");
                HttpRequestCallBack<RoomPairInfo> httpRequestCallBack = new HttpRequestCallBack<RoomPairInfo>() { // from class: com.dika.mobile.room.presenter.audio.AudioRoomDetailPresenter$startPairing$1
                    public final void onFailure(int i, String str) {
                        AbstractC٠٩٨٦.m٢٩١٧(i, "onFailure code=", ", msg=", str, "AudioRoomDetailPresenter");
                        InterfaceC٣٤٠٧ r4 = (InterfaceC٣٤٠٧) audioRoomDetailPresenter.getMvpView();
                        if (r4 != null) {
                            r4.toast(str);
                        }
                    }

                    public final /* bridge */ /* synthetic */ void onSuccess(String str, Object obj) {
                    }
                };
                C١٦٢٧ r2 = audioRoomDetailPresenter.f٦٠٣٤;
                Map defaultParams = r2.getDefaultParams();
                defaultParams.put("roomId", strValueOf);
                r2.postRequest(UriProvider.startPairing(), defaultParams, httpRequestCallBack);
            }
        }
    }

    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧١٢(List list) throws IllegalStateException {
        if (list == null || list.isEmpty()) {
            toast(R.string.room_anomaly_no_exception);
            return;
        }
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            long roomId = currentRoomInfo.getRoomId();
            Intrinsics.checkNotNullParameter(arrayList, "users");
            C٣٠٩٢ r6 = new C٣٠٩٢();
            Bundle bundle = new Bundle();
            bundle.putLong("bundle_room_id", roomId);
            bundle.putParcelableArrayList("bundle_users", arrayList);
            r6.setArguments(bundle);
            showDialogFragment(r6);
        }
    }

    public final void m٤٣٩٩() {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        long roomId = currentRoomInfo != null ? currentRoomInfo.getRoomId() : -1L;
        if (roomId > 0) {
            AudioRoomDetailPresenter audioRoomDetailPresenter = (AudioRoomDetailPresenter) getMvpPresenter();
            String strValueOf = String.valueOf(roomId);
            audioRoomDetailPresenter.getClass();
            Intrinsics.checkNotNullParameter(strValueOf, "roomId");
            C١٦٢٧ r2 = audioRoomDetailPresenter.f٦٠٣٤;
            Map defaultParams = r2.getDefaultParams();
            defaultParams.put("roomId", strValueOf);
            r2.postRequest(UriProvider.audioPkInitRoomPkData(), defaultParams, (HttpRequestCallBack) null);
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final DrawableTextView mo١٠٦٩٠() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        DrawableTextView drawableTextView = fragmentAudioRoomDetailBinding.tvTopTime;
        Intrinsics.checkNotNullExpressionValue(drawableTextView, "tvTopTime");
        return drawableTextView;
    }

    public final void m٤٤٠٢(String str) {
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
                if (fragmentAudioRoomDetailBinding != null) {
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(fragmentAudioRoomDetailBinding.roomLevelTask);
                    return;
                } else {
                    Intrinsics.थछबॼ("mBinding");
                    throw null;
                }
            }
        }
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding2 != null) {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(fragmentAudioRoomDetailBinding2.roomLevelTask);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.fragment.app.Fragment, androidx.fragment.app.ऴइवम, com.dika.mobile.room.dialog.audioPk.AudioPkCreatePkDialogFragment, java.lang.Object] */
    public final void m٤٤٠٣(boolean z) throws IllegalStateException {
        AudioPkCreatePkDialogFragment.f٥٦٧٤.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("needAutomaticMatch", z);
        ?? audioPkCreatePkDialogFragment = new AudioPkCreatePkDialogFragment();
        audioPkCreatePkDialogFragment.setArguments(bundle);
        audioPkCreatePkDialogFragment.f٥٦٧٨.षग़य़ख((Object) audioPkCreatePkDialogFragment, AudioPkCreatePkDialogFragment.f٥٦٧٣[1], this);
        showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) audioPkCreatePkDialogFragment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٩٤() throws IllegalStateException {
        super.mo١٠٦٩٤();
        m١٠٦٩٥();
        m٤٤١٣();
        मळझॵ r0 = this.f٤٥٠٧;
        if (r0 != null) {
            r0.cancel((CancellationException) null);
        }
        InterfaceC٠٧٢٠ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.f٤٥٠٧ = पखऊय.ॿऋओह(AbstractC٠٧٢٣.m٢٢١٤(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AudioRoomDetailFragment$delayRestoreAudioRoomContentAfterPip$1(this, null), 3);
    }

    public final void m٤٤٠٥() throws IllegalStateException {
        AudioPKInviteAttachment inviteData = AudioPkHelper.getInviteData();
        ((AudioRoomDetailPresenter) getMvpPresenter()).getClass();
        if (!BaseRoomDetailPresenter.m٥٦٣٥()) {
            ((AudioRoomDetailPresenter) getMvpPresenter()).getClass();
            if (!BaseRoomDetailPresenter.m٥٦٤٦()) {
                return;
            }
        }
        if (inviteData == null) {
            return;
        }
        long pkInviteTime = AudioPkHelper.INSTANCE.getPkInviteTime() - System.currentTimeMillis();
        if (!TextUtils.equals(inviteData.getInviteUid(), String.valueOf(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid())) || pkInviteTime <= 0) { // [ROLE: PK Role]
            return;
        }
        inviteData.countdown = pkInviteTime;
        AudioPkInvitedUserDialog.f٥٦٨٦.getClass();
        Intrinsics.checkNotNullParameter(inviteData, "audioPKInviteAttachment");
        झढ़घॡ.ओथऱछ audioPkInvitedUserDialog = new AudioPkInvitedUserDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("invite_data", inviteData);
        audioPkInvitedUserDialog.setArguments(bundle);
        showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) audioPkInvitedUserDialog);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LudoGameFloatView mo١٠٧٠٠() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LudoGameFloatView ludoGameFloatView = fragmentAudioRoomDetailBinding.ludoGame;
        Intrinsics.checkNotNullExpressionValue(ludoGameFloatView, "ludoGame");
        return ludoGameFloatView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.avroom.other.InterfaceC١٥١٥
    public final void mo٤٨٦٩(IMChatRoomMember iMChatRoomMember, final int i) throws IllegalStateException {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = iMChatRoomMember;
        ((AudioRoomDetailPresenter) getMvpPresenter()).f٦٠٣٤.getClass();
        RoomInfo roomInfo = C١٦٢٧.m٥٥٩٥();
        if (roomInfo == null || getMvpPresenter() == null) {
            return;
        }
        ((AudioRoomDetailPresenter) getMvpPresenter()).getClass();
        RoomQueueInfo roomQueueInfo = BaseRoomDetailPresenter.m٥٦٢٠(i);
        final RoomMicInfo roomMicInfo = roomQueueInfo != null ? roomQueueInfo.mRoomMicInfo : null;
        if (objectRef.element == null && i == -1) {
            ((AudioRoomDetailPresenter) getMvpPresenter()).getClass();
            objectRef.element = AvRoomDataManager.get().getRoomOwnerDefaultMemberInfo();
        }
        Object obj = objectRef.element;
        if (obj == null || roomMicInfo == null) {
            return;
        }
        ((IMChatRoomMember) obj).setDefaultInfo(true);
        boolean z = Intrinsics.ओथऱछ(String.valueOf(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid()), ((IMChatRoomMember) objectRef.element).getAccount());
        boolean zIsManager = ((IMChatRoomMember) objectRef.element).isManager();
        AudioRoomDetailPresenter audioRoomDetailPresenter = (AudioRoomDetailPresenter) getMvpPresenter();
        long longAccount = ((IMChatRoomMember) objectRef.element).getLongAccount();
        audioRoomDetailPresenter.getClass();
        boolean zIsRoomOwner = AvRoomDataManager.get().isRoomOwner(String.valueOf(longAccount));
        final IMChatRoomMember iMChatRoomMember2 = (IMChatRoomMember) objectRef.element;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ((AudioRoomDetailPresenter) getMvpPresenter()).getClass();
        if (BaseRoomDetailPresenter.m٥٦٣٥()) {
            if (z) {
                if (AvRoomDataManager.get().getRoomOwnerMicPosition() == -1) {
                    m١٠٧٠٣(((IMChatRoomMember) objectRef.element).getLongAccount());
                    return;
                }
                ArrayList arrayList = new ArrayList();
                final int i2 = 0;
                arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.see_data), new ॼॴतअ.ओथऱछ(this) { // from class: com.dika.mobile.room.avroom.fragment.audio.ॺलऎऑ

                    public final /* synthetic */ AudioRoomDetailFragment f٤٥٣٤;

                    {
                        this.f٤٥٣٤ = this;
                    }

                    public final void onClick() {
                        switch (i2) {
                            case 0:
                                this.f٤٥٣٤.m١٠٧٠٣(iMChatRoomMember2.getLongAccount());
                                break;
                            case 1:
                                this.f٤٥٣٤.m١٠٧٠٣(iMChatRoomMember2.getLongAccount());
                                break;
                            case 2:
                                this.f٤٥٣٤.m١٠٧٠٣(iMChatRoomMember2.getLongAccount());
                                break;
                            default:
                                this.f٤٥٣٤.m١٠٧٠٣(iMChatRoomMember2.getLongAccount());
                                break;
                        }
                    }
                }));
                arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.audio_room_owner_back_mic), new C١٤٧٥(this, 6)));
                getDialogManager().रझॵऋ(getString(R.string.la), arrayList);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            final int i3 = 0;
            arrayList2.add(new ॼॴतअ.षग़य़ख(getString(R.string.gift_action), new ॼॴतअ.ओथऱछ(this) { // from class: com.dika.mobile.room.avroom.fragment.audio.ईॽॺड

                public final /* synthetic */ AudioRoomDetailFragment f٤٥١٦;

                {
                    this.f٤٥١٦ = this;
                }

                public final void onClick() {
                    switch (i3) {
                        case 0:
                            long longAccount2 = iMChatRoomMember2.getLongAccount();
                            String avatar = ((IMChatRoomMember) objectRef.element).getAvatar();
                            Intrinsics.checkNotNullExpressionValue(avatar, "getAvatar(...)");
                            this.f٤٥١٦.mo١٠٦٨٢(longAccount2, avatar);
                            break;
                        default:
                            long longAccount3 = iMChatRoomMember2.getLongAccount();
                            String avatar2 = ((IMChatRoomMember) objectRef.element).getAvatar();
                            Intrinsics.checkNotNullExpressionValue(avatar2, "getAvatar(...)");
                            this.f٤٥١٦.mo١٠٦٨٢(longAccount3, avatar2);
                            break;
                    }
                }
            }));
            final int i4 = 2;
            arrayList2.add(new ॼॴतअ.षग़य़ख(getString(R.string.see_data), new ॼॴतअ.ओथऱछ(this) { // from class: com.dika.mobile.room.avroom.fragment.audio.ॺलऎऑ

                public final /* synthetic */ AudioRoomDetailFragment f٤٥٣٤;

                {
                    this.f٤٥٣٤ = this;
                }

                public final void onClick() {
                    switch (i4) {
                        case 0:
                            this.f٤٥٣٤.m١٠٧٠٣(iMChatRoomMember2.getLongAccount());
                            break;
                        case 1:
                            this.f٤٥٣٤.m١٠٧٠٣(iMChatRoomMember2.getLongAccount());
                            break;
                        case 2:
                            this.f٤٥٣٤.m١٠٧٠٣(iMChatRoomMember2.getLongAccount());
                            break;
                        default:
                            this.f٤٥٣٤.m١٠٧٠٣(iMChatRoomMember2.getLongAccount());
                            break;
                    }
                }
            }));
            ॼॴतअ.षग़य़ख r3 = new ॼॴतअ.षग़य़ख(contextRequireContext.getString(R.string.embrace_down_mic), new C١٥١٠(((IMChatRoomMember) objectRef.element).getLongAccount(), 0));
            Intrinsics.checkNotNullExpressionValue(r3, "createKickDownMicItem(...)");
            arrayList2.add(r3);
            final int i5 = 0;
            ॼॴतअ.षग़य़ख r1 = ॽॴऄऌ.ईॽॺड(contextRequireContext, roomMicInfo.isMicMute(), new ॼॴतअ.ओथऱछ(this) { // from class: com.dika.mobile.room.avroom.fragment.audio.रझॵऋ

                public final /* synthetic */ AudioRoomDetailFragment f٤٥٢٦;

                {
                    this.f٤٥٢٦ = this;
                }

                public final void onClick() {
                    switch (i5) {
                        case 0:
                            ((AudioRoomDetailPresenter) this.f٤٥٢٦.getMvpPresenter()).m٥٦٧٥(i, roomMicInfo.isMicMute());
                            break;
                        case 1:
                            ((AudioRoomDetailPresenter) this.f٤٥٢٦.getMvpPresenter()).m٥٦٧٥(i, roomMicInfo.isMicMute());
                            break;
                        case 2:
                            ((AudioRoomDetailPresenter) this.f٤٥٢٦.getMvpPresenter()).m٥٦٧٥(i, roomMicInfo.isMicMute());
                            break;
                        default:
                            ((AudioRoomDetailPresenter) this.f٤٥٢٦.getMvpPresenter()).m٥٦٧٥(i, roomMicInfo.isMicMute());
                            break;
                    }
                }
            });
            Intrinsics.checkNotNullExpressionValue(r1, "createForbidMicroOrNotItem(...)");
            arrayList2.add(r1);
            ॼॴतअ.षग़य़ख r2 = ॽॴऄऌ.ॿशऔठ(requireContext(), ((IMChatRoomMember) objectRef.element).getAccount(), ((IMChatRoomMember) objectRef.element).getNick());
            Intrinsics.checkNotNullExpressionValue(r2, "createKickOutRoomItem(...)");
            arrayList2.add(r2);
            String.valueOf(roomInfo.getRoomId());
            ॼॴतअ.षग़य़ख r6 = new ॼॴतअ.षग़य़ख(contextRequireContext.getString(!zIsManager ? R.string.set_manager : R.string.remove_manager), new C١٥٠٨(((IMChatRoomMember) objectRef.element).getAccount(), !zIsManager));
            Intrinsics.checkNotNullExpressionValue(r6, "createMarkManagerListItem(...)");
            arrayList2.add(r6);
            Context contextRequireContext2 = requireContext();
            IMChatRoomMember iMChatRoomMember3 = (IMChatRoomMember) objectRef.element;
            ॼॴतअ.षग़य़ख r4 = new ॼॴतअ.षग़य़ख(contextRequireContext2.getString(R.string.add_to_room_black_list), new C١٥١٤(iMChatRoomMember3, contextRequireContext2, AvRoomDataManager.get().getRoomInfo().getRoomId(), iMChatRoomMember3.getAccount(), 0));
            Intrinsics.checkNotNullExpressionValue(r4, "createAddRoomBlackListItem(...)");
            arrayList2.add(r4);
            Context contextRequireContext3 = requireContext();
            IMChatRoomMember iMChatRoomMember4 = (IMChatRoomMember) objectRef.element;
            String.valueOf(roomInfo.getRoomId());
            ॼॴतअ.षग़य़ख r5 = new ॼॴतअ.षग़य़ख(contextRequireContext3.getString(R.string.add_to_personal_black_list), new C١٥١٨(iMChatRoomMember4, contextRequireContext3));
            Intrinsics.checkNotNullExpressionValue(r5, "createAddUserBlackListItem(...)");
            arrayList2.add(r5);
            getDialogManager().रझॵऋ(getString(R.string.la), arrayList2);
            return;
        }
        ((AudioRoomDetailPresenter) getMvpPresenter()).getClass();
        if (!BaseRoomDetailPresenter.m٥٦٤٦()) {
            if (!z) {
                m١٠٧٠٣(((IMChatRoomMember) objectRef.element).getLongAccount());
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            final int i6 = 1;
            arrayList3.add(new ॼॴतअ.षग़य़ख(getString(R.string.see_data), new ॼॴतअ.ओथऱछ(this) { // from class: com.dika.mobile.room.avroom.fragment.audio.ॺलऎऑ

                public final /* synthetic */ AudioRoomDetailFragment f٤٥٣٤;

                {
                    this.f٤٥٣٤ = this;
                }

                public final void onClick() {
                    switch (i6) {
                        case 0:
                            this.f٤٥٣٤.m١٠٧٠٣(iMChatRoomMember2.getLongAccount());
                            break;
                        case 1:
                            this.f٤٥٣٤.m١٠٧٠٣(iMChatRoomMember2.getLongAccount());
                            break;
                        case 2:
                            this.f٤٥٣٤.m١٠٧٠٣(iMChatRoomMember2.getLongAccount());
                            break;
                        default:
                            this.f٤٥٣٤.m١٠٧٠٣(iMChatRoomMember2.getLongAccount());
                            break;
                    }
                }
            }));
            ॼॴतअ.षग़य़ख r7 = new ॼॴतअ.षग़य़ख(contextRequireContext.getString(R.string.down_mic_text), new C٠٣٧٠(7));
            Intrinsics.checkNotNullExpressionValue(r7, "createDownMicItem(...)");
            arrayList3.add(r7);
            getDialogManager().रझॵऋ(getString(R.string.la), arrayList3);
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        if (z) {
            ॼॴतअ.षग़य़ख r8 = new ॼॴतअ.षग़य़ख(contextRequireContext.getString(R.string.down_mic_text), new C٠٣٧٠(7));
            Intrinsics.checkNotNullExpressionValue(r8, "createDownMicItem(...)");
            arrayList4.add(r8);
            final int i7 = 1;
            ॼॴतअ.षग़य़ख r9 = ॽॴऄऌ.ईॽॺड(contextRequireContext, roomMicInfo.isMicMute(), new ॼॴतअ.ओथऱछ(this) { // from class: com.dika.mobile.room.avroom.fragment.audio.रझॵऋ

                public final /* synthetic */ AudioRoomDetailFragment f٤٥٢٦;

                {
                    this.f٤٥٢٦ = this;
                }

                public final void onClick() {
                    switch (i7) {
                        case 0:
                            ((AudioRoomDetailPresenter) this.f٤٥٢٦.getMvpPresenter()).m٥٦٧٥(i, roomMicInfo.isMicMute());
                            break;
                        case 1:
                            ((AudioRoomDetailPresenter) this.f٤٥٢٦.getMvpPresenter()).m٥٦٧٥(i, roomMicInfo.isMicMute());
                            break;
                        case 2:
                            ((AudioRoomDetailPresenter) this.f٤٥٢٦.getMvpPresenter()).m٥٦٧٥(i, roomMicInfo.isMicMute());
                            break;
                        default:
                            ((AudioRoomDetailPresenter) this.f٤٥٢٦.getMvpPresenter()).m٥٦٧٥(i, roomMicInfo.isMicMute());
                            break;
                    }
                }
            });
            Intrinsics.checkNotNullExpressionValue(r9, "createForbidMicroOrNotItem(...)");
            arrayList4.add(r9);
        } else {
            final int i8 = 1;
            arrayList4.add(new ॼॴतअ.षग़य़ख(getString(R.string.gift_action), new ॼॴतअ.ओथऱछ(this) { // from class: com.dika.mobile.room.avroom.fragment.audio.ईॽॺड

                public final /* synthetic */ AudioRoomDetailFragment f٤٥١٦;

                {
                    this.f٤٥١٦ = this;
                }

                public final void onClick() {
                    switch (i8) {
                        case 0:
                            long longAccount2 = iMChatRoomMember2.getLongAccount();
                            String avatar = ((IMChatRoomMember) objectRef.element).getAvatar();
                            Intrinsics.checkNotNullExpressionValue(avatar, "getAvatar(...)");
                            this.f٤٥١٦.mo١٠٦٨٢(longAccount2, avatar);
                            break;
                        default:
                            long longAccount3 = iMChatRoomMember2.getLongAccount();
                            String avatar2 = ((IMChatRoomMember) objectRef.element).getAvatar();
                            Intrinsics.checkNotNullExpressionValue(avatar2, "getAvatar(...)");
                            this.f٤٥١٦.mo١٠٦٨٢(longAccount3, avatar2);
                            break;
                    }
                }
            }));
            final int i9 = 3;
            arrayList4.add(new ॼॴतअ.षग़य़ख(getString(R.string.see_data), new ॼॴतअ.ओथऱछ(this) { // from class: com.dika.mobile.room.avroom.fragment.audio.ॺलऎऑ

                public final /* synthetic */ AudioRoomDetailFragment f٤٥٣٤;

                {
                    this.f٤٥٣٤ = this;
                }

                public final void onClick() {
                    switch (i9) {
                        case 0:
                            this.f٤٥٣٤.m١٠٧٠٣(iMChatRoomMember2.getLongAccount());
                            break;
                        case 1:
                            this.f٤٥٣٤.m١٠٧٠٣(iMChatRoomMember2.getLongAccount());
                            break;
                        case 2:
                            this.f٤٥٣٤.m١٠٧٠٣(iMChatRoomMember2.getLongAccount());
                            break;
                        default:
                            this.f٤٥٣٤.m١٠٧٠٣(iMChatRoomMember2.getLongAccount());
                            break;
                    }
                }
            }));
            if (!zIsManager && !zIsRoomOwner) {
                ॼॴतअ.षग़य़ख r10 = new ॼॴतअ.षग़य़ख(contextRequireContext.getString(R.string.embrace_down_mic), new C١٥١٠(((IMChatRoomMember) objectRef.element).getLongAccount(), 0));
                Intrinsics.checkNotNullExpressionValue(r10, "createKickDownMicItem(...)");
                arrayList4.add(r10);
                final int i10 = 2;
                ॼॴतअ.षग़य़ख r11 = ॽॴऄऌ.ईॽॺड(contextRequireContext, roomMicInfo.isMicMute(), new ॼॴतअ.ओथऱछ(this) { // from class: com.dika.mobile.room.avroom.fragment.audio.रझॵऋ

                    public final /* synthetic */ AudioRoomDetailFragment f٤٥٢٦;

                    {
                        this.f٤٥٢٦ = this;
                    }

                    public final void onClick() {
                        switch (i10) {
                            case 0:
                                ((AudioRoomDetailPresenter) this.f٤٥٢٦.getMvpPresenter()).m٥٦٧٥(i, roomMicInfo.isMicMute());
                                break;
                            case 1:
                                ((AudioRoomDetailPresenter) this.f٤٥٢٦.getMvpPresenter()).m٥٦٧٥(i, roomMicInfo.isMicMute());
                                break;
                            case 2:
                                ((AudioRoomDetailPresenter) this.f٤٥٢٦.getMvpPresenter()).m٥٦٧٥(i, roomMicInfo.isMicMute());
                                break;
                            default:
                                ((AudioRoomDetailPresenter) this.f٤٥٢٦.getMvpPresenter()).m٥٦٧٥(i, roomMicInfo.isMicMute());
                                break;
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(r11, "createForbidMicroOrNotItem(...)");
                arrayList4.add(r11);
                ॼॴतअ.षग़य़ख r12 = ॽॴऄऌ.ॿशऔठ(requireContext(), ((IMChatRoomMember) objectRef.element).getAccount(), ((IMChatRoomMember) objectRef.element).getNick());
                Intrinsics.checkNotNullExpressionValue(r12, "createKickOutRoomItem(...)");
                arrayList4.add(r12);
                Context contextRequireContext4 = requireContext();
                IMChatRoomMember iMChatRoomMember5 = (IMChatRoomMember) objectRef.element;
                ॼॴतअ.षग़य़ख r13 = new ॼॴतअ.षग़य़ख(contextRequireContext4.getString(R.string.add_to_room_black_list), new C١٥١٤(iMChatRoomMember5, contextRequireContext4, AvRoomDataManager.get().getRoomInfo().getRoomId(), iMChatRoomMember5.getAccount(), 0));
                Intrinsics.checkNotNullExpressionValue(r13, "createAddRoomBlackListItem(...)");
                arrayList4.add(r13);
                Context contextRequireContext5 = requireContext();
                IMChatRoomMember iMChatRoomMember6 = (IMChatRoomMember) objectRef.element;
                String.valueOf(roomInfo.getRoomId());
                ॼॴतअ.षग़य़ख r14 = new ॼॴतअ.षग़य़ख(contextRequireContext5.getString(R.string.add_to_personal_black_list), new C١٥١٨(iMChatRoomMember6, contextRequireContext5));
                Intrinsics.checkNotNullExpressionValue(r14, "createAddUserBlackListItem(...)");
                arrayList4.add(r14);
            } else if (!zIsRoomOwner) {
                ॼॴतअ.षग़य़ख r15 = new ॼॴतअ.षग़य़ख(contextRequireContext.getString(R.string.embrace_down_mic), new C١٥١٠(((IMChatRoomMember) objectRef.element).getLongAccount(), 0));
                Intrinsics.checkNotNullExpressionValue(r15, "createKickDownMicItem(...)");
                arrayList4.add(r15);
                final int i11 = 3;
                ॼॴतअ.षग़य़ख r16 = ॽॴऄऌ.ईॽॺड(contextRequireContext, roomMicInfo.isMicMute(), new ॼॴतअ.ओथऱछ(this) { // from class: com.dika.mobile.room.avroom.fragment.audio.रझॵऋ

                    public final /* synthetic */ AudioRoomDetailFragment f٤٥٢٦;

                    {
                        this.f٤٥٢٦ = this;
                    }

                    public final void onClick() {
                        switch (i11) {
                            case 0:
                                ((AudioRoomDetailPresenter) this.f٤٥٢٦.getMvpPresenter()).m٥٦٧٥(i, roomMicInfo.isMicMute());
                                break;
                            case 1:
                                ((AudioRoomDetailPresenter) this.f٤٥٢٦.getMvpPresenter()).m٥٦٧٥(i, roomMicInfo.isMicMute());
                                break;
                            case 2:
                                ((AudioRoomDetailPresenter) this.f٤٥٢٦.getMvpPresenter()).m٥٦٧٥(i, roomMicInfo.isMicMute());
                                break;
                            default:
                                ((AudioRoomDetailPresenter) this.f٤٥٢٦.getMvpPresenter()).m٥٦٧٥(i, roomMicInfo.isMicMute());
                                break;
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(r16, "createForbidMicroOrNotItem(...)");
                arrayList4.add(r16);
            }
        }
        getDialogManager().रझॵऋ(getString(R.string.la), arrayList4);
    }

    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧١٣() {
        mo١٠٦٧٣().setApplyUpMicBtnStatus(false);
        m٤٤١٨();
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٠٤(RoomInfo roomInfo) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        super.mo١٠٧٠٤(roomInfo);
        AudioRoomDetailPresenter audioRoomDetailPresenter = (AudioRoomDetailPresenter) getMvpPresenter();
        final String strValueOf = String.valueOf(roomInfo.getRoomId());
        audioRoomDetailPresenter.getClass();
        Intrinsics.checkNotNullParameter(strValueOf, "roomId");
        HttpRequestCallBack<RoomCpInfo> httpRequestCallBack = new HttpRequestCallBack<RoomCpInfo>() { // from class: com.dika.mobile.room.presenter.audio.AudioRoomDetailPresenter$getRoomModeCpInfo$1
            public final void onFailure(int i, String str) {
                AbstractC٠٩٨٦.m٢٩١٧(i, "onFailure code=", ", msg=", str, "AudioRoomDetailPresenter");
            }

            public final void onSuccess(String str, Object obj) {
                AvRoomDataManager.get().setAllCPListAfterApi((RoomCpInfo) obj);
                IMNetEaseManager.get().getChatRoomEventObservable().onNext(new RoomEvent().setRoomId(strValueOf).setEvent(134));
            }
        };
        C١٦٢٧ r1 = audioRoomDetailPresenter.f٦٠٣٤;
        Map defaultParams = r1.getDefaultParams();
        defaultParams.put("roomId", strValueOf);
        r1.getRequest(UriProvider.getRoomModeCpInfo(), defaultParams, httpRequestCallBack);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentAudioRoomDetailBinding.microContainer.m٥١٦٠(roomInfo);
        m٤٤٠٢(roomInfo.getAnchorMissionLvInRoomIcon());
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        YoutubeView youtubeView = fragmentAudioRoomDetailBinding2.youtube;
        boolean z = false;
        if (roomInfo.getRoomMode() == 6) {
            youtubeView.setYoutubePlayView(false);
            youtubeView.setVisibility(0);
            youtubeView.post(new RunnableC٢٥٩٠(youtubeView, 5));
        } else {
            youtubeView.m٥٢٤٠();
            youtubeView.setVisibility(8);
        }
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding3 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧١٨(fragmentAudioRoomDetailBinding3.youtube);
        mo١٠٧٥٨().getClass();
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        mo١٠٧٢٤().mo٥٢١١(this);
        AudioRoomDetailPresenter audioRoomDetailPresenter2 = (AudioRoomDetailPresenter) getMvpPresenter();
        String strValueOf2 = String.valueOf(roomInfo.getRoomId());
        audioRoomDetailPresenter2.getClass();
        Intrinsics.checkNotNullParameter(strValueOf2, "roomId");
        C١٦٢٧ r0 = audioRoomDetailPresenter2.f٦٠٣٤;
        Map defaultParams2 = r0.getDefaultParams();
        defaultParams2.put("roomId", strValueOf2);
        r0.postRequest(UriProvider.audioPkInitRoomPkData(), defaultParams2, (HttpRequestCallBack) null);
        if (roomInfo.getRoomMode() == 3) {
            AudioRoomDetailPresenter audioRoomDetailPresenter3 = (AudioRoomDetailPresenter) getMvpPresenter();
            String strValueOf3 = String.valueOf(roomInfo.getRoomId());
            audioRoomDetailPresenter3.getClass();
            Intrinsics.checkNotNullParameter(strValueOf3, "roomId");
            HttpRequestCallBack<RoomPairInfo> httpRequestCallBack2 = new HttpRequestCallBack<RoomPairInfo>() { // from class: com.dika.mobile.room.presenter.audio.AudioRoomDetailPresenter$getPairingTime$1
                public final void onFailure(int i, String str) {
                    LogUtil.w("AudioRoomDetailPresenter", "onFailure code=" + i + ", msg=" + str);
                    AvRoomDataManager.get().setRoomPairInfo((RoomPairInfo) null);
                    CoreManager.notifyClients(IAudioRoomModeCoreClient.class, "onAudioPairStatusUpdate", new Object[]{null});
                }

                public final void onSuccess(String str, Object obj) {
                    AvRoomDataManager.get().setRoomPairInfo((RoomPairInfo) obj);
                    CoreManager.notifyClients(IAudioRoomModeCoreClient.class, "onAudioPairStatusUpdate", new Object[0]);
                }
            };
            C١٦٢٧ r2 = audioRoomDetailPresenter3.f٦٠٣٤;
            Map defaultParams3 = r2.getDefaultParams();
            defaultParams3.put("roomId", strValueOf3);
            r2.getRequest(UriProvider.getPairingTime(), defaultParams3, httpRequestCallBack2);
        }
        if (roomInfo.getRoomMode() == 6) {
            ((AudioRoomDetailPresenter) getMvpPresenter()).m٥٦٥١();
        }
        ((AudioRoomDetailPresenter) getMvpPresenter()).m٥٦١٢(false);
        if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) { // [ROLE: Host / Master / Slave]
            ((AudioRoomDetailPresenter) getMvpPresenter()).m٥٦٦٨();
            return;
        }
        AudioRoomDetailPresenter audioRoomDetailPresenter4 = (AudioRoomDetailPresenter) getMvpPresenter();
        AbstractC١٤٤٦ r3 = this.f٤٥٠٩;
        if (r3 != null && r3.m٣٩٨٧()) {
            z = true;
        }
        audioRoomDetailPresenter4.m٥٦٥٠(z);
    }

    public final void m٤٤١٠() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentAudioRoomDetailBinding.ivRoomBg);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentAudioRoomDetailBinding2.animateRoomBg);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding3 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentAudioRoomDetailBinding3.spaceTop);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding4 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding4 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentAudioRoomDetailBinding4.microContainer);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding5 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding5 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentAudioRoomDetailBinding5.youtube);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding6 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding6 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentAudioRoomDetailBinding6.slideLayout);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding7 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding7 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentAudioRoomDetailBinding7.clRightView);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding8 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding8 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentAudioRoomDetailBinding8.cmvMsg);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding9 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding9 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentAudioRoomDetailBinding9.giftView);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding10 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding10 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentAudioRoomDetailBinding10.luckyBagBanner);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding11 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding11 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentAudioRoomDetailBinding11.coupleBannerView);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding12 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding12 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(0, fragmentAudioRoomDetailBinding12.svgaLuckyGiftFullTip);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding13 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding13 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentAudioRoomDetailBinding13.luckyPoundBanner);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding14 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding14 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentAudioRoomDetailBinding14.gameFullTip);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding15 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding15 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentAudioRoomDetailBinding15.lgLuckyView);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding16 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding16 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٩(8, fragmentAudioRoomDetailBinding16.musicView);
        m١٠٦٩٩();
    }

    public final void m٤٤١١(String str, String str2, String str3, String str4, AppCompatImageView appCompatImageView, AnimationPlayerView animationPlayerView) {
        AnimationPlayerView animationPlayerView2;
        if (StringUtils.isNotEmpty(str2) || StringUtils.isNotEmpty(str)) {
            animationPlayerView.setVisibility(0);
            appCompatImageView.setVisibility(8);
            animationPlayerView2 = animationPlayerView;
            animationPlayerView2.m٦٥٢٤(str2, str, str3, null, null);
            Unit unit = Unit.ओथऱछ;
        } else {
            animationPlayerView.setVisibility(8);
            appCompatImageView.setVisibility(0);
            if (StringUtils.isNotEmpty(str3)) {
                Dimens dimens = Dimens.INSTANCE;
                com.tongdaxing.erban.libcommon.glide.रझॵऋ.ञड़ख़ॡ(appCompatImageView, str3);
            } else if (StringUtils.isNotEmpty(str4)) {
                Dimens dimens2 = Dimens.INSTANCE;
                com.tongdaxing.erban.libcommon.glide.रझॵऋ.ञड़ख़ॡ(appCompatImageView, str4);
            } else {
                com.tongdaxing.erban.libcommon.glide.रझॵऋ.छऎएध(appCompatImageView, R.mipmap.la);
            }
            animationPlayerView2 = animationPlayerView;
        }
        m١٠٧١٨(appCompatImageView);
        m١٠٧١٨(animationPlayerView2);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final RoomBannerViewPager mo١٠٧٠٨() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RoomBannerViewPager roomBannerViewPager = fragmentAudioRoomDetailBinding.icRoomBanner;
        Intrinsics.checkNotNullExpressionValue(roomBannerViewPager, "icRoomBanner");
        return roomBannerViewPager;
    }

    public final void m٤٤١٣() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentAudioRoomDetailBinding.ivRoomBg);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentAudioRoomDetailBinding2.animateRoomBg);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding3 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentAudioRoomDetailBinding3.spaceTop);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding4 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding4 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentAudioRoomDetailBinding4.microContainer);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding5 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding5 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentAudioRoomDetailBinding5.youtube);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding6 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding6 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentAudioRoomDetailBinding6.slideLayout);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding7 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding7 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentAudioRoomDetailBinding7.clRightView);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding8 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding8 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentAudioRoomDetailBinding8.cmvMsg);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding9 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding9 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentAudioRoomDetailBinding9.giftView);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding10 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding10 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentAudioRoomDetailBinding10.luckyBagBanner);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding11 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding11 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentAudioRoomDetailBinding11.coupleBannerView);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding12 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding12 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentAudioRoomDetailBinding12.svgaLuckyGiftFullTip);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding13 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding13 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentAudioRoomDetailBinding13.luckyPoundBanner);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding14 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding14 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentAudioRoomDetailBinding14.gameFullTip);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding15 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding15 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        m١٠٧٥٤(fragmentAudioRoomDetailBinding15.lgLuckyView);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding16 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding16 != null) {
            m١٠٧٥٤(fragmentAudioRoomDetailBinding16.musicView);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // com.dika.mobile.room.avroom.other.InterfaceC١٥١٥
    public final void mo٤٨٧٠() {
        RoomModelMusicModeDialog.f٥٧٥٨.getClass();
        showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) new RoomModelMusicModeDialog());
    }

    /* JADX WARN: Code duplicated, block: B:174:0x0366  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧١٠(RoomEvent roomEvent) throws IllegalStateException {
        RoomInfo roomInfo;
        String invitedUserNick;
        String strValueOf;
        long duration;
        RoomMovieInfo currentRoomMovieInfo;
        int i;
        Collection arrayList;
        Collection arrayList2;
        int i2;
        int i3 = 1;
        int i4 = 5;
        Intrinsics.checkNotNullParameter(roomEvent, "roomEvent");
        super.mo١٠٧١٠(roomEvent);
        if (getMvpPresenter() != null) {
            int event = roomEvent.getEvent();
            if (event == 2) {
                if (!AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
                    if (roomEvent.getReason_no() == 5) {
                        int i5 = RoomFinishedActivity.f٤٢٩٦;
                        Context contextRequireContext = requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        org.slf4j.helpers.ञड़ख़ॡ.ङऎअइ(contextRequireContext, this.f١٣٤٠٩, this.f١٣٤٠٦);
                    }
                    toast(roomEvent.getReason_no() + ":" + roomEvent.getReason_msg());
                    finish();
                    return;
                }
                BlockInfo blockInfo = roomEvent.getBlockInfo();
                if (blockInfo != null) {
                    BlockInfo blockInfo2 = blockInfo.getBlockEndTimeStamp() > System.currentTimeMillis() ? blockInfo : null;
                    if (blockInfo2 != null) {
                        m١٠٧٦٠(blockInfo2, new C١٤٧٩(this));
                        return;
                    }
                }
                String reason_msg = roomEvent.getReason_msg();
                C١٤٧٤ r2 = new C١٤٧٤(this);
                Intrinsics.checkNotNullParameter(reason_msg, "errorMsg");
                C٤١٤٥ r4 = new C٤١٤٥();
                Bundle bundle = new Bundle();
                bundle.putString("errorMsg", reason_msg);
                r4.setArguments(bundle);
                r4.f١٤٢٩٩ = r2;
                showDialogFragment(r4);
                return;
            }
            if (event == 6) {
                if (AvRoomDataManager.get().isMyPlayRoomMusic() && !AvRoomDataManager.get().isOwnerOnMic()) {
                    AvRoomDataManager.get().removeRoomMusicPlayer(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid());
                    AudioRoomDetailPresenter audioRoomDetailPresenter = (AudioRoomDetailPresenter) getMvpPresenter();
                    String roomId = roomEvent.getRoomId();
                    Intrinsics.checkNotNullExpressionValue(roomId, "getRoomId(...)");
                    audioRoomDetailPresenter.getClass();
                    Intrinsics.checkNotNullParameter(roomId, "roomId");
                    HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.dika.mobile.room.presenter.audio.AudioRoomDetailPresenter$roomModePlayMusic$1
                        public final void onFailure(int i6, String str) {
                            AbstractC٠٩٨٦.m٢٩١٧(i6, "onFailure code=", ", msg=", str, "AudioRoomDetailPresenter");
                        }

                        public final void onSuccess(String str, Object obj) {
                        }
                    };
                    C١٦٢٧ r3 = audioRoomDetailPresenter.f٦٠٣٤;
                    Map defaultParams = r3.getDefaultParams();
                    defaultParams.put("roomId", roomId);
                    defaultParams.put("type", String.valueOf(2));
                    r3.postRequest(UriProvider.setRoomModePlayMusic(), defaultParams, httpRequestCallBack);
                }
                if (roomEvent.getMicPosition() == 0 && (roomInfo = AvRoomDataManager.get().getRoomInfo()) != null && roomInfo.getRoomMode() == 5 && Intrinsics.ओथऱछ(String.valueOf(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid()), roomEvent.getAccount())) {
                    AvRoomDataManager.get().setBirthdayProgressInfo((RoomModelBirthdayProgressInfo) null);
                    CoreManager.notifyClients(IAudioRoomModeCoreClient.class, "onAudioBirthdayProgressUpdate", new Object[0]);
                    return;
                }
                return;
            }
            if (event == 41) {
                AudioRoomDetailPresenter audioRoomDetailPresenter2 = (AudioRoomDetailPresenter) getMvpPresenter();
                AbstractC١٤٤٦ r5 = this.f٤٥٠٩;
                audioRoomDetailPresenter2.m٥٦٥٠(r5 != null && r5.m٣٩٨٧());
                m٤٣٩٩();
                return;
            }
            if (event == 54) {
                boolean zIsLianMicroAgree = roomEvent.isLianMicroAgree();
                String reason_msg2 = roomEvent.getReason_msg();
                mo١٠٦٧٣().setApplyUpMicBtnStatus(zIsLianMicroAgree);
                ((AudioRoomDetailPresenter) getMvpPresenter()).getClass();
                BaseRoomDetailPresenter.m٥٦٢٦(false);
                ((AudioRoomDetailPresenter) getMvpPresenter()).getClass();
                BaseRoomDetailPresenter.m٥٦٣٨(zIsLianMicroAgree);
                m٤٤١٨();
                mo٥٧٢٥();
                toast(reason_msg2);
                return;
            }
            if (event == 64) {
                if (!this.f١٣٤٠٤) {
                    getDialogManager().ङछॿश(roomEvent.getReason_msg(), new C١٤٧٥(this, 7));
                    return;
                } else {
                    IMNetEaseManager.get().exitRoom((ॺएतय.ओथऱछ) null);
                    finish();
                    return;
                }
            }
            if (event == 123) {
                FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
                if (fragmentAudioRoomDetailBinding == null) {
                    Intrinsics.थछबॼ("mBinding");
                    throw null;
                }
                YoutubeView youtubeView = fragmentAudioRoomDetailBinding.youtube;
                if (roomEvent.getRoomInfo().getRoomMode() == 6) {
                    youtubeView.setYoutubePlayView(false);
                    youtubeView.setVisibility(0);
                    youtubeView.post(new RunnableC٢٥٩٠(youtubeView, i4));
                } else {
                    youtubeView.m٥٢٤٠();
                    youtubeView.setVisibility(8);
                }
                FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = this.f٤٥٠٨;
                if (fragmentAudioRoomDetailBinding2 == null) {
                    Intrinsics.थछबॼ("mBinding");
                    throw null;
                }
                m١٠٧١٨(fragmentAudioRoomDetailBinding2.youtube);
                if (roomEvent.getRoomInfo().getRoomMode() == 6) {
                    ((AudioRoomDetailPresenter) getMvpPresenter()).m٥٦٥١();
                    return;
                }
                return;
            }
            if (event == 131) {
                Intrinsics.checkNotNullParameter(roomEvent, "event");
                ChatRoomMessage chatRoomMessage = roomEvent.getChatRoomMessage();
                if (chatRoomMessage != null && roomEvent.getEvent() == 131) {
                    RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                    long roomId2 = currentRoomInfo != null ? currentRoomInfo.getRoomId() : -1L;
                    if (roomId2 < 0 || !TextUtils.equals(chatRoomMessage.getRoomId(), String.valueOf(roomId2))) {
                        return;
                    }
                    switch (chatRoomMessage.getAttachment().getSecond()) {
                        case 1:
                            AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.SHOW_ACCEPT_INVITING);
                            m٤٤٠٥();
                            return;
                        case 2:
                            AudioPKPanelInfoAttachment attachment = chatRoomMessage.getAttachment();
                            AudioPKPanelInfoAttachment audioPKPanelInfoAttachment = attachment instanceof AudioPKPanelInfoAttachment ? attachment : null;
                            if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) { // [ROLE: Host / Master / Slave]
                                AudioPkHelper audioPkHelper = AudioPkHelper.INSTANCE;
                                audioPkHelper.updateState(AudioPKStateEnum.START_PK);
                                CoreManager.notifyClients(IAudioPkCoreClient.class, "onAudioPkMatchSuccess", new Object[0]);
                                if (audioPKPanelInfoAttachment == null) {
                                    return;
                                }
                                AudioPkInfoDTO userInfo = audioPKPanelInfoAttachment.getUserInfo();
                                audioPkHelper.setInitiatorUid(userInfo != null ? userInfo.getInitiatorUid() : 0L);
                                C٤٠٢١.f١٤٠٢٣.getClass();
                                Intrinsics.checkNotNullParameter(audioPKPanelInfoAttachment, "audioPkPanelInfoAttachment");
                                C٤٠٢١ r0 = new C٤٠٢١();
                                Bundle bundle2 = new Bundle();
                                bundle2.putSerializable("match_data", audioPKPanelInfoAttachment);
                                r0.setArguments(bundle2);
                                Intrinsics.checkNotNullParameter(this, "delegate");
                                r0.f١٤٠٢٤ = this;
                                showDialogFragment(r0);
                                return;
                            }
                            return;
                        case 3:
                            AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.INVITE_USER_REJECTED);
                            CoreManager.notifyClients(IAudioPkCoreClient.class, "onAudioPkInviteRejected", new Object[0]);
                            AudioPkRejectedAttachment attachment2 = chatRoomMessage.getAttachment();
                            AudioPkRejectedAttachment audioPkRejectedAttachment = attachment2 instanceof AudioPkRejectedAttachment ? attachment2 : null;
                            if (audioPkRejectedAttachment != null) {
                                if (((audioPkRejectedAttachment.getInviteUid() != ((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid() || (invitedUserNick = audioPkRejectedAttachment.getInvitedUserNick()) == null || invitedUserNick.length() == 0) ? null : audioPkRejectedAttachment) != null) {
                                    C٣٥٠٩ r6 = C٤٠١١.f١٣٩٩٨;
                                    int reason = audioPkRejectedAttachment.getReason();
                                    r6.getClass();
                                    C٤٠١١ r7 = new C٤٠١١();
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putInt("fail_type", reason);
                                    r7.setArguments(bundle3);
                                    r7.f١٤٠٠١.षग़य़ख(r7, C٤٠١١.f١٣٩٩٩[1], this);
                                    showDialogFragment(r7);
                                    return;
                                }
                                return;
                            }
                            return;
                        case 4:
                            AudioPKPanelInfoAttachment attachment3 = chatRoomMessage.getAttachment();
                            AudioPKPanelInfoAttachment audioPKPanelInfoAttachment2 = attachment3 instanceof AudioPKPanelInfoAttachment ? attachment3 : null;
                            if (audioPKPanelInfoAttachment2 != null) {
                                AudioPkHelper audioPkHelper2 = AudioPkHelper.INSTANCE;
                                AudioPkInfoDTO userInfo2 = audioPKPanelInfoAttachment2.getUserInfo();
                                audioPkHelper2.setInitiatorUid(userInfo2 != null ? userInfo2.getInitiatorUid() : 0L);
                                if (audioPkHelper2.updateState(AudioPKStateEnum.STARTING)) {
                                    FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.f٤٥٠٨;
                                    if (fragmentAudioRoomDetailBinding3 == null) {
                                        Intrinsics.थछबॼ("mBinding");
                                        throw null;
                                    }
                                    fragmentAudioRoomDetailBinding3.audioPkPanelView.m٤٨٨٨(audioPKPanelInfoAttachment2);
                                    FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding4 = this.f٤٥٠٨;
                                    if (fragmentAudioRoomDetailBinding4 == null) {
                                        Intrinsics.थछबॼ("mBinding");
                                        throw null;
                                    }
                                    fragmentAudioRoomDetailBinding4.audioPkFloatView.setupAudioPkFloatView(audioPKPanelInfoAttachment2);
                                    FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding5 = this.f٤٥٠٨;
                                    if (fragmentAudioRoomDetailBinding5 == null) {
                                        Intrinsics.थछबॼ("mBinding");
                                        throw null;
                                    }
                                    AudioPkPanelView audioPkPanelView = fragmentAudioRoomDetailBinding5.audioPkPanelView;
                                    Intrinsics.checkNotNullExpressionValue(audioPkPanelView, "audioPkPanelView");
                                    if (audioPkPanelView.getVisibility() == 0) {
                                        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding6 = this.f٤٥٠٨;
                                        if (fragmentAudioRoomDetailBinding6 == null) {
                                            Intrinsics.थछबॼ("mBinding");
                                            throw null;
                                        }
                                        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(fragmentAudioRoomDetailBinding6.audioPkFloatView);
                                    }
                                }
                                CoreManager.notifyClients(IAudioPkCoreClient.class, "onAudioPkStatusUpdate", new Object[0]);
                                return;
                            }
                            return;
                        case 5:
                            AudioPkHelper audioPkHelper3 = AudioPkHelper.INSTANCE;
                            audioPkHelper3.updateState(AudioPKStateEnum.END);
                            CoreManager.notifyClients(IAudioPkCoreClient.class, "onAudioPkStatusUpdate", new Object[0]);
                            audioPkHelper3.setInitiatorUid(0L);
                            FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding7 = this.f٤٥٠٨;
                            if (fragmentAudioRoomDetailBinding7 == null) {
                                Intrinsics.थछबॼ("mBinding");
                                throw null;
                            }
                            AudioPkPanelView audioPkPanelView2 = fragmentAudioRoomDetailBinding7.audioPkPanelView;
                            audioPkPanelView2.f٤٧٨٧ = null;
                            CountDownTimerC١٤٦٩ r8 = audioPkPanelView2.f٤٧٨٢;
                            if (r8 != null) {
                                r8.cancel();
                            }
                            audioPkPanelView2.f٤٧٨٢ = null;
                            audioPkPanelView2.setVisibility(8);
                            FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding8 = this.f٤٥٠٨;
                            if (fragmentAudioRoomDetailBinding8 == null) {
                                Intrinsics.थछबॼ("mBinding");
                                throw null;
                            }
                            AudioPkFloatView audioPkFloatView = fragmentAudioRoomDetailBinding8.audioPkFloatView;
                            audioPkFloatView.f٤٧٦٨ = null;
                            audioPkFloatView.f٤٧٦٢.removeCallbacksAndMessages((Object) null);
                            audioPkFloatView.setVisibility(8);
                            AudioPKPanelInfoAttachment attachment4 = chatRoomMessage.getAttachment();
                            AudioPKPanelInfoAttachment audioPKPanelInfoAttachment3 = attachment4 instanceof AudioPKPanelInfoAttachment ? attachment4 : null;
                            ((AudioRoomDetailPresenter) getMvpPresenter()).getClass();
                            if (!BaseRoomDetailPresenter.m٥٦٣٥()) {
                                ((AudioRoomDetailPresenter) getMvpPresenter()).getClass();
                                if (!BaseRoomDetailPresenter.m٥٦٤٦()) {
                                    return;
                                }
                            }
                            if (audioPKPanelInfoAttachment3 == null) {
                                return;
                            }
                            C٤٠١٠.f١٣٩٩٣.getClass();
                            Intrinsics.checkNotNullParameter(audioPKPanelInfoAttachment3, "audioPKPanelInfoAttachment");
                            C٤٠١٠ r1 = new C٤٠١٠();
                            Bundle bundle4 = new Bundle();
                            bundle4.putSerializable("result_data", audioPKPanelInfoAttachment3);
                            r1.setArguments(bundle4);
                            Intrinsics.checkNotNullParameter(this, "delegate");
                            r1.f١٣٩٩٦ = this;
                            showDialogFragment(r1);
                            return;
                        case 6:
                            AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.MATCHING);
                            CoreManager.notifyClients(IAudioPkCoreClient.class, "onAudioPkUpdateAutoMatch", new Object[0]);
                            return;
                        case 7:
                            AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.CANCEL_MATCH);
                            CoreManager.notifyClients(IAudioPkCoreClient.class, "onAudioPkUpdateAutoMatch", new Object[0]);
                            return;
                        case 8:
                            String audioPkRoomId = DemoCache.getAudioPkRoomId();
                            if (audioPkRoomId != null && audioPkRoomId.length() > 0) {
                                FirebaseStatisticManager.onFirebaseEvent("voice_pk_match_fail");
                                C١٣٠٧ r9 = C١٣٠٧.f٣٦٣٩;
                                try {
                                    strValueOf = AbstractC١٢٩٥.m٣٥٠٢(AbstractC١٢٩٥.m٣٥١٦().getString(R.string.audio_room_pk_auto_match_fail), null);
                                } catch (Resources.NotFoundException e) {
                                    e.printStackTrace();
                                    strValueOf = String.valueOf(R.string.audio_room_pk_auto_match_fail);
                                }
                                C١٣٠٧.m٣٥٤٠(0, strValueOf);
                                break;
                            }
                            AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.CANCEL_MATCH);
                            CoreManager.notifyClients(IAudioPkCoreClient.class, "onAudioPkUpdateAutoMatch", new Object[0]);
                            return;
                        default:
                            return;
                    }
                }
                return;
            }
            if (event == 136) {
                RoomPairResultInfo roomPairResultInfo = roomEvent.getRoomPairResultInfo();
                if (roomPairResultInfo == null) {
                    C٢٥٢٠.f٩٩٨١.getClass();
                    showDialogFragment(new C٢٥٢٠());
                    return;
                }
                C٢٥٣٠.f١٠٠١٤.getClass();
                Intrinsics.checkNotNullParameter(roomPairResultInfo, "roomPairResultInfo");
                C٢٥٣٠ r10 = new C٢٥٣٠();
                Bundle bundle5 = new Bundle();
                bundle5.putSerializable("data", roomPairResultInfo);
                r10.setArguments(bundle5);
                showDialogFragment(r10);
                return;
            }
            if (event == 149) {
                duration = AbstractC١٢٩٥.m٣٥١٦().getResources().getConfiguration().orientation == 2 ? 1000L : 0L;
                View view = getView();
                if (view != null) {
                    view.postDelayed(new RunnableC٠٩٦٤(this, i4), duration);
                    return;
                }
                return;
            }
            if (event == 155) {
                if (roomEvent.isLocalMoviePlaybackEnded()) {
                    if ((AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) && (currentRoomMovieInfo = AvRoomDataManager.get().getCurrentRoomMovieInfo()) != null) { // [ROLE: Host / Master / Slave]
                        long id = currentRoomMovieInfo.getId();
                        AudioRoomDetailPresenter audioRoomDetailPresenter3 = (AudioRoomDetailPresenter) getMvpPresenter();
                        if (audioRoomDetailPresenter3 != null) {
                            audioRoomDetailPresenter3.m٥٦٨٤(id);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (event == 156) {
                AudioRoomDetailPresenter audioRoomDetailPresenter4 = (AudioRoomDetailPresenter) getMvpPresenter();
                if (audioRoomDetailPresenter4 != null) {
                    audioRoomDetailPresenter4.m٥٦٥١();
                    return;
                }
                return;
            }
            switch (event) {
                case 9:
                    AudioRoomDetailPresenter audioRoomDetailPresenter5 = (AudioRoomDetailPresenter) getMvpPresenter();
                    String account = roomEvent.getAccount();
                    Intrinsics.checkNotNullExpressionValue(account, "getAccount(...)");
                    boolean switchMicroPosState = roomEvent.getSwitchMicroPosState();
                    audioRoomDetailPresenter5.getClass();
                    Intrinsics.checkNotNullParameter(account, "account");
                    audioRoomDetailPresenter5.f٦٠٣٤.getClass();
                    RoomInfo roomInfo2 = C١٦٢٧.m٥٥٩٥();
                    if (roomInfo2 != null) {
                        if (!audioRoomDetailPresenter5.isMyself(account) || switchMicroPosState) {
                            LogUtil.d("checkCoupleUpMicro", "do checkCoupleUpMicro -- isMyself : " + audioRoomDetailPresenter5.isMyself(account) + " ; switchMicroPosState : " + switchMicroPosState);
                        } else {
                            UserInfo currentUserInfo = audioRoomDetailPresenter5.getCurrentUserInfo();
                            if (currentUserInfo == null) {
                                LogUtil.d("checkCoupleUpMicro", "currentUserInfo is null.");
                            } else {
                                if (!AbstractC٢٤٤٠.m٨٣٤٧(currentUserInfo.getCpList())) {
                                    currentUserInfo = null;
                                }
                                if (currentUserInfo != null) {
                                    SparseArray sparseArray = AvRoomDataManager.get().mMicQueueMemberMap;
                                    if (currentUserInfo.getCpList().size() > sparseArray.size()) {
                                        int size = sparseArray.size();
                                        arrayList = null;
                                        arrayList2 = null;
                                        int i6 = 0;
                                        while (i6 < size) {
                                            RoomQueueInfo roomQueueMemberInfoByMicPosition = AvRoomDataManager.get().getRoomQueueMemberInfoByMicPosition(AvRoomDataManager.get().getMicPositionByMicroViewPosition(i6));
                                            IMChatRoomMember iMChatRoomMember = roomQueueMemberInfoByMicPosition != null ? roomQueueMemberInfoByMicPosition.mChatRoomMember : null;
                                            if (iMChatRoomMember == null) {
                                                LogUtil.d("checkCoupleUpMicro", "do checkCoupleUpMicro -- roomQueueInfo mChatRoomMember  is null or empty.");
                                                i2 = i3;
                                            } else {
                                                i2 = i3;
                                                if (currentUserInfo.getCpList().contains(iMChatRoomMember.getAccount())) {
                                                    if (arrayList == null) {
                                                        arrayList = new ArrayList(0);
                                                    }
                                                    if (arrayList2 == null) {
                                                        arrayList2 = new ArrayList(0);
                                                    }
                                                    String account2 = iMChatRoomMember.getAccount();
                                                    Intrinsics.checkNotNullExpressionValue(account2, "getAccount(...)");
                                                    arrayList.add(account2);
                                                    String nick = iMChatRoomMember.getNick();
                                                    Intrinsics.checkNotNullExpressionValue(nick, "getNick(...)");
                                                    arrayList2.add(nick);
                                                } else {
                                                    LogUtil.d("checkCoupleUpMicro", "do checkCoupleUpMicro -- is not my couple : " + iMChatRoomMember.getAccount());
                                                }
                                            }
                                            i6++;
                                            i3 = i2;
                                        }
                                        i = i3;
                                    } else {
                                        i = 1;
                                        arrayList = null;
                                        arrayList2 = null;
                                        for (String str : currentUserInfo.getCpList()) {
                                            if (StringUtils.isEmpty(str)) {
                                                LogUtil.d("checkCoupleUpMicro", "do checkCoupleUpMicro -- cpUid is null or empty.");
                                            } else {
                                                RoomQueueInfo roomQueueMemberInfoByAccount = AvRoomDataManager.get().getRoomQueueMemberInfoByAccount(str);
                                                IMChatRoomMember iMChatRoomMember2 = roomQueueMemberInfoByAccount != null ? roomQueueMemberInfoByAccount.mChatRoomMember : null;
                                                if (iMChatRoomMember2 == null) {
                                                    LogUtil.d("checkCoupleUpMicro", "do checkCoupleUpMicro -- roomQueueInfo mChatRoomMember  is null or empty.");
                                                } else {
                                                    if (arrayList == null) {
                                                        arrayList = new ArrayList(0);
                                                    }
                                                    if (arrayList2 == null) {
                                                        arrayList2 = new ArrayList(0);
                                                    }
                                                    String account3 = iMChatRoomMember2.getAccount();
                                                    Intrinsics.checkNotNullExpressionValue(account3, "getAccount(...)");
                                                    arrayList.add(account3);
                                                    String nick2 = iMChatRoomMember2.getNick();
                                                    Intrinsics.checkNotNullExpressionValue(nick2, "getNick(...)");
                                                    arrayList2.add(nick2);
                                                }
                                            }
                                        }
                                    }
                                    if (arrayList == null || arrayList.isEmpty() || arrayList2 == null || arrayList2.isEmpty()) {
                                        LogUtil.d("checkCoupleUpMicro", "targetUid is null or empty " + (arrayList == null || arrayList.isEmpty()) + ", targetUid is null or empty " + (arrayList2 == null || arrayList2.isEmpty()) + ".");
                                    } else {
                                        ChatRoomMessage chatRoomMessage2 = new ChatRoomMessage();
                                        chatRoomMessage2.setRoomId(String.valueOf(roomInfo2.getRoomId()));
                                        chatRoomMessage2.setImChatRoomMember(AvRoomDataManager.get().getOwnerMember());
                                        RoomCoupleUpMicroAttachment roomCoupleUpMicroAttachment = new RoomCoupleUpMicroAttachment(37, i);
                                        roomCoupleUpMicroAttachment.setOwnerNick(currentUserInfo.getNick());
                                        roomCoupleUpMicroAttachment.setOwnerUid(String.valueOf(currentUserInfo.getUid()));
                                        roomCoupleUpMicroAttachment.setTargetUids(arrayList);
                                        roomCoupleUpMicroAttachment.setTargetNicks(arrayList2);
                                        chatRoomMessage2.setAttachment(roomCoupleUpMicroAttachment);
                                        CoreManager.getCore(IIMRoomCore.class).sendMessage(chatRoomMessage2);
                                    }
                                } else {
                                    LogUtil.d("checkCoupleUpMicro", "currentUserInfo is null.");
                                }
                            }
                        }
                    }
                    if (roomEvent.getMicPosition() == 0) {
                        ((AudioRoomDetailPresenter) getMvpPresenter()).m٥٦١٢(false);
                    }
                    if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) { // [ROLE: Self vs Other]
                        m٤٤١٨();
                        return;
                    }
                    return;
                case 10:
                    if (!roomEvent.getRoomInfo().isCanApllyAudioMic()) {
                        m٤٤١٨();
                    }
                    FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding9 = this.f٤٥٠٨;
                    if (fragmentAudioRoomDetailBinding9 == null) {
                        Intrinsics.थछबॼ("mBinding");
                        throw null;
                    }
                    fragmentAudioRoomDetailBinding9.layoutAudioPip.m٥١٧٠();
                    m٤٤٠٢(roomEvent.getRoomInfo().getAnchorMissionLvInRoomIcon());
                    return;
                case 11:
                    if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) { // [ROLE: Self vs Other]
                        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding10 = this.f٤٥٠٨;
                        if (fragmentAudioRoomDetailBinding10 == null) {
                            Intrinsics.थछबॼ("mBinding");
                            throw null;
                        }
                        fragmentAudioRoomDetailBinding10.bottomView.m٤٩٠٠();
                        m٤٤١٨();
                        return;
                    }
                    return;
                case 12:
                    if (AvRoomDataManager.get().isOwner(roomEvent.getAccount())) { // [ROLE: Self vs Other]
                        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding11 = this.f٤٥٠٨;
                        if (fragmentAudioRoomDetailBinding11 != null) {
                            fragmentAudioRoomDetailBinding11.bottomView.m٤٩٠٠();
                            return;
                        } else {
                            Intrinsics.थछबॼ("mBinding");
                            throw null;
                        }
                    }
                    return;
                default:
                    switch (event) {
                        case 138:
                            ऱॠटऄ.ॺलऎऑ r11 = C٢٥٣٤.f١٠٠٢٥;
                            RoomModelBirthdayAwardInfo roomModelBirthdayAwardInfo = roomEvent.getRoomModelBirthdayAwardInfo();
                            r11.getClass();
                            C٢٥٣٤ r12 = new C٢٥٣٤();
                            Bundle bundle6 = new Bundle();
                            bundle6.putSerializable("data", roomModelBirthdayAwardInfo);
                            r12.setArguments(bundle6);
                            showDialogFragment(r12);
                            return;
                        case 139:
                            requireActivity().getWindow().addFlags(1024);
                            requireActivity().setRequestedOrientation(0);
                            return;
                        case 140:
                            requireActivity().getWindow().clearFlags(1024);
                            requireActivity().setRequestedOrientation(1);
                            return;
                        case 141:
                            mo١٠٦٩٣();
                            return;
                        case 142:
                            m١٠٦٩٦(false, roomEvent.getFullScreenText(), null);
                            return;
                        case 143:
                            MovieListDialog.f٤٤٧٥.getClass();
                            showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) new MovieListDialog());
                            return;
                        case 144:
                            RoomMovieInfo currentRoomMovieInfo2 = AvRoomDataManager.get().getCurrentRoomMovieInfo();
                            if (currentRoomMovieInfo2 != null) {
                                long id2 = currentRoomMovieInfo2.getId();
                                AudioRoomDetailPresenter audioRoomDetailPresenter6 = (AudioRoomDetailPresenter) getMvpPresenter();
                                if (audioRoomDetailPresenter6 != null) {
                                    audioRoomDetailPresenter6.m٥٧٠٢(!roomEvent.isMovieRestartPlay() ? 2 : 1, -1, id2);
                                    return;
                                }
                                return;
                            }
                            return;
                        case 145:
                            RoomMovieInfo currentRoomMovieInfo3 = AvRoomDataManager.get().getCurrentRoomMovieInfo();
                            if (currentRoomMovieInfo3 != null) {
                                long id3 = currentRoomMovieInfo3.getId();
                                int movieTotalProcess = roomEvent.getMovieTotalProcess();
                                RoomMovieInfo currentRoomMovieInfo4 = AvRoomDataManager.get().getCurrentRoomMovieInfo();
                                duration = currentRoomMovieInfo4 != null ? currentRoomMovieInfo4.getDuration() : 0L;
                                if (movieTotalProcess > duration) {
                                    movieTotalProcess = (int) duration;
                                }
                                AudioRoomDetailPresenter audioRoomDetailPresenter7 = (AudioRoomDetailPresenter) getMvpPresenter();
                                if (audioRoomDetailPresenter7 != null) {
                                    audioRoomDetailPresenter7.m٥٧٠٢(3, movieTotalProcess, id3);
                                    return;
                                }
                                return;
                            }
                            return;
                        case 146:
                            RoomMovieInfo currentRoomMovieInfo5 = AvRoomDataManager.get().getCurrentRoomMovieInfo();
                            if (currentRoomMovieInfo5 != null) {
                                long id4 = currentRoomMovieInfo5.getId();
                                long movieSeekProcess = (long) roomEvent.getMovieSeekProcess();
                                RoomMovieInfo currentRoomMovieInfo6 = AvRoomDataManager.get().getCurrentRoomMovieInfo();
                                duration = currentRoomMovieInfo6 != null ? currentRoomMovieInfo6.getDuration() : 0L;
                                if (movieSeekProcess > duration) {
                                    movieSeekProcess = duration;
                                }
                                AudioRoomDetailPresenter audioRoomDetailPresenter8 = (AudioRoomDetailPresenter) getMvpPresenter();
                                if (audioRoomDetailPresenter8 != null) {
                                    audioRoomDetailPresenter8.m٥٦٦١(id4, movieSeekProcess);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            return;
                    }
            }
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final TurntableFloatView mo١٠٧١١() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding != null) {
            return fragmentAudioRoomDetailBinding.turntable;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧١٤() {
        if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) { // [ROLE: Host / Master / Slave]
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent("audio_room_click_linkmic");
        ((AudioRoomDetailPresenter) getMvpPresenter()).m٥٦٥٠(true);
    }

    public final void m٤٤١٨() {
        AbstractC١٤٤٦ r0 = this.f٤٥٠٩;
        if (r0 != null) {
            Intrinsics.ञड़ख़ॡ(r0);
            r0.dismiss();
            this.f٤٥٠٩ = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.fragment.app.Fragment, androidx.fragment.app.ऴइवम, com.dika.mobile.room.dialog.audioPk.AudioPkMatchWaitingDialog, java.lang.Object] */
    @Override // p٢٥٧.AbstractC٣٧٤٧, p٠٣١.InterfaceC٢٥٨٤
    public final void mo١٠٧٢١(int i) throws IllegalStateException {
        String strValueOf;
        String strValueOf2;
        AudioPkHelper audioPkHelper = AudioPkHelper.INSTANCE;
        if (audioPkHelper.isStarting()) {
            C١٣٠٧ r5 = C١٣٠٧.f٣٦٣٩;
            try {
                strValueOf2 = AbstractC١٢٩٥.m٣٥٠٢(AbstractC١٢٩٥.m٣٥١٦().getString(R.string.audio_room_pk_starting), null);
            } catch (Resources.NotFoundException e) {
                e.printStackTrace();
                strValueOf2 = String.valueOf(R.string.audio_room_pk_starting);
            }
            C١٣٠٧.m٣٥٤٠(1, strValueOf2);
            return;
        }
        if (audioPkHelper.isMatching() || audioPkHelper.getState() == AudioPKStateEnum.WAIT_USER_ACCEPT_INVITING) {
            C١٣٠٧ r6 = C١٣٠٧.f٣٦٣٩;
            try {
                strValueOf = AbstractC١٢٩٥.m٣٥٠٢(AbstractC١٢٩٥.m٣٥١٦().getString(R.string.audio_pk_pick_wait), null);
            } catch (Resources.NotFoundException e2) {
                e2.printStackTrace();
                strValueOf = String.valueOf(R.string.audio_pk_pick_wait);
            }
            C١٣٠٧.m٣٥٤٠(1, strValueOf);
            return;
        }
        AudioPkMatchWaitingDialog.f٥٦٩٢.getClass();
        ?? audioPkMatchWaitingDialog = new AudioPkMatchWaitingDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("match_other_room_id", i);
        audioPkMatchWaitingDialog.setArguments(bundle);
        audioPkMatchWaitingDialog.f٥٦٩٧.षग़य़ख((Object) audioPkMatchWaitingDialog, AudioPkMatchWaitingDialog.f٥٦٩١[1], this);
        showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) audioPkMatchWaitingDialog);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.room.dialog.roomModel.RoomModeMusicListDialog] */
    @Override // com.dika.mobile.room.avroom.other.InterfaceC١٥١٥
    public final void mo٤٨٧١() {
        if (!AvRoomDataManager.get().isOwnerOnMic()) {
            C١٣٠٧.m٣٥٤١(getString(R.string.play_music_hint_need_on_mic), new Object[0]);
            return;
        }
        RoomModeMusicListDialog.f٥٧٣٣.getClass();
        ?? roomModeMusicListDialog = new RoomModeMusicListDialog();
        Intrinsics.checkNotNullParameter(this, "delegate");
        roomModeMusicListDialog.f٥٧٣٥ = this;
        showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) roomModeMusicListDialog);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.room.dialog.roomModel.RoomModelDialog] */
    public final void m٤٤٢١() {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            long roomId = currentRoomInfo.getRoomId();
            Number numberValueOf = Long.valueOf(roomId);
            if (roomId <= 0) {
                numberValueOf = null;
            }
            if (numberValueOf != null) {
                long jLongValue = numberValueOf.longValue();
                आॻख़ऱ.ईॽॺड r2 = RoomModelDialog.f٥٧٤٠;
                RoomModelUserInfo roomModelUserInfo = new RoomModelUserInfo();
                roomModelUserInfo.setRoomId(jLongValue);
                roomModelUserInfo.setRoomMode(-1);
                roomModelUserInfo.setSeatCount(-1);
                roomModelUserInfo.setRoomOwner(AvRoomDataManager.get().isRoomOwner());
                roomModelUserInfo.setRoomOpen(true);
                roomModelUserInfo.setUpdate(true);
                r2.getClass();
                ?? r0 = आॻख़ऱ.ईॽॺड.अरचॶ(roomModelUserInfo);
                Intrinsics.checkNotNullParameter(this, "delegate");
                r0.f٥٧٥١ = this;
                showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) r0);
            }
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final AbstractC١٥٦٩ mo١٠٧٢٤() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        AudioMicroView audioMicroView = fragmentAudioRoomDetailBinding.microContainer;
        Intrinsics.checkNotNullExpressionValue(audioMicroView, "microContainer");
        return audioMicroView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LuckyBagFloatView mo١٠٧٢٧() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LuckyBagFloatView luckyBagFloatView = fragmentAudioRoomDetailBinding.luckyBag;
        Intrinsics.checkNotNullExpressionValue(luckyBagFloatView, "luckyBag");
        return luckyBagFloatView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.avroom.other.InterfaceC١٥١٥
    public final void mo٤٨٧٢() {
        ((AudioRoomDetailPresenter) getMvpPresenter()).f٦٠٣٤.getClass();
        RoomInfo roomInfo = C١٦٢٧.m٥٥٩٥();
        if (roomInfo != null) {
            long roomId = roomInfo.getRoomId();
            Number numberValueOf = Long.valueOf(roomId);
            if (roomId <= 0) {
                numberValueOf = null;
            }
            if (numberValueOf != null) {
                long jLongValue = numberValueOf.longValue();
                C٢٥٢١ r0 = ॠडउऎ.ॺलऎऑ.अरचॶ(C٢٥٢١.f٩٩٨٥, getString(R.string.room_model_pair_stop_tip), (String) null, 5);
                C٠٨٥٨ r1 = new C٠٨٥٨(this, jLongValue);
                Intrinsics.checkNotNullParameter(r1, "delegate");
                r0.f٩٩٨٩ = r1;
                showDialogFragment(r0);
            }
        }
    }

    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧٢٥() {
        ((AudioRoomDetailPresenter) getMvpPresenter()).f٦٠٣٤.getClass();
        if (C١٦٢٧.m٥٥٩٥() == null || AvRoomDataManager.get().isRoomAdmin()) {
            return;
        }
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding != null) {
            fragmentAudioRoomDetailBinding.bottomView.setApplyUpMicBtnStatus(AvRoomDataManager.get().isApplyLianMicro());
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final InputMsgView mo١٠٧٢٩() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        InputMsgView inputMsgView = fragmentAudioRoomDetailBinding.inputLayout;
        Intrinsics.checkNotNullExpressionValue(inputMsgView, "inputLayout");
        return inputMsgView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final GiftPagerSelector mo١٠٧٣٠() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        GiftPagerSelector giftPagerSelector = fragmentAudioRoomDetailBinding.giftSelector;
        Intrinsics.checkNotNullExpressionValue(giftPagerSelector, "giftSelector");
        return giftPagerSelector;
    }

    @Override // p٢١٧.InterfaceC٣٥٣٣
    public final void mo١٠٣٥٣() {
        FirebaseStatisticManager.onFirebaseEvent("audio_room_apply_mic");
        BlockInfo blockUpMicInfo = AvRoomDataManager.get().getBlockUpMicInfo();
        if (blockUpMicInfo != null) {
            mo١٠٧٦٦(blockUpMicInfo);
        } else {
            getDialogManager().अधबह();
            ((AudioRoomDetailPresenter) getMvpPresenter()).m٥٦٩٥(false);
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧, com.dika.mobile.room.avroom.other.InterfaceC١٥٠٩
    public final void mo١٠٧٣٤(int i) {
        super.mo١٠٧٣٤(i);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        C٢٨٥٤ layoutParams = fragmentAudioRoomDetailBinding.spMsgTop.getLayoutParams();
        Intrinsics.ॺलऎऑ(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        C٢٨٥٤ r6 = layoutParams;
        ((ViewGroup.MarginLayoutParams) r6).bottomMargin = 0;
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentAudioRoomDetailBinding2.spMsgTop.setLayoutParams(r6);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding3 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        C٢٨٥٤ layoutParams2 = fragmentAudioRoomDetailBinding3.spMsgBottom.getLayoutParams();
        Intrinsics.ॺलऎऑ(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        C٢٨٥٤ r7 = layoutParams2;
        ((ViewGroup.MarginLayoutParams) r7).bottomMargin = 0;
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding4 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding4 != null) {
            fragmentAudioRoomDetailBinding4.spMsgBottom.setLayoutParams(r7);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final boolean mo١٠٧٣٧() {
        if (isResumed() && mo١٠٧٣٠().m٥٥٨٤()) {
            mo١٠٧٣٠().m٥٥٨٩();
            return true;
        }
        if (AvRoomDataManager.get().hasJoinAgoraChannelSuccess) {
            m٤٤٤٠();
        } else {
            IMNetEaseManager.get().exitRoom((ॺएतय.ओथऱछ) null);
            finish();
        }
        return true;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٣٨() {
        super.mo١٠٧٣٨();
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentAudioRoomDetailBinding.layoutAudioPip.m٥١٧٣();
        m١٠٦٩٥();
        m٤٤١٣();
    }

    @Override // com.dika.mobile.room.avroom.other.InterfaceC١٥١٥
    public final void mo٤٨٧٣(int i) {
        IMChatRoomMember iMChatRoomMember;
        if (ChatUtil.checkBanned() || getMvpPresenter() == null) {
            return;
        }
        ((AudioRoomDetailPresenter) getMvpPresenter()).getClass();
        RoomQueueInfo roomQueueInfo = BaseRoomDetailPresenter.m٥٦٢٠(i);
        if (roomQueueInfo == null || (iMChatRoomMember = roomQueueInfo.mChatRoomMember) == null) {
            return;
        }
        mo١٠٧٢٩().m٥٢٤٤(iMChatRoomMember.getAccount(), iMChatRoomMember.getNick());
        mo١٠٧٢٩().setVisibility(0);
        AppCompatEditText appCompatEditText = mo١٠٧٢٩().f٥٣٧٤.inputEdit;
        appCompatEditText.setFocusable(true);
        appCompatEditText.setFocusableInTouchMode(true);
        appCompatEditText.requestFocus();
        InputMsgView inputMsgView = mo١٠٧٢٩();
        inputMsgView.getClass();
        inputMsgView.postDelayed(new RunnableC٠١٧٤(inputMsgView, 29), 80L);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧, com.dika.mobile.room.avroom.other.InterfaceC١٥٠٩
    public final void mo١٠٧٤١(int i) {
        super.mo١٠٧٤١(i);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        C٢٨٥٤ layoutParams = fragmentAudioRoomDetailBinding.spMsgTop.getLayoutParams();
        Intrinsics.ॺलऎऑ(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        C٢٨٥٤ r0 = layoutParams;
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        int bottom = fragmentAudioRoomDetailBinding2.spMsgTop.getBottom();
        Dimens dimens = Dimens.INSTANCE;
        int statusBarHeight = bottom - (dimens.getStatusBarHeight() + dimens.getMarginTopHeight());
        if (statusBarHeight > i) {
            statusBarHeight = i;
        }
        ((ViewGroup.MarginLayoutParams) r0).bottomMargin = statusBarHeight;
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding3 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding3 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentAudioRoomDetailBinding3.spMsgTop.setLayoutParams(r0);
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding4 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding4 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        C٢٨٥٤ layoutParams2 = fragmentAudioRoomDetailBinding4.spMsgBottom.getLayoutParams();
        Intrinsics.ॺलऎऑ(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        C٢٨٥٤ r1 = layoutParams2;
        ((ViewGroup.MarginLayoutParams) r1).bottomMargin = i;
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding5 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding5 != null) {
            fragmentAudioRoomDetailBinding5.spMsgBottom.setLayoutParams(r1);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final MessageOperationView mo١٠٧٤٥() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MessageOperationView messageOperationView = fragmentAudioRoomDetailBinding.messageOperationView;
        Intrinsics.checkNotNullExpressionValue(messageOperationView, "messageOperationView");
        return messageOperationView;
    }

    public final void m٤٤٣٥() {
        FirebaseStatisticManager.onFirebaseEvent("voice_pk_click_rule2");
        int i = CommonWebViewActivity.f٦٩٧٤;
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        AbstractC٢٤٢٧.m٨٢٤٢(context, BaseUrl.getAudioPkRuleUrl());
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LudoGameView mo١٠٧٤٩() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LudoGameView ludoGameView = fragmentAudioRoomDetailBinding.ludoView;
        Intrinsics.checkNotNullExpressionValue(ludoGameView, "ludoView");
        return ludoGameView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LuckyPoundView mo١٠٧٥١() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LuckyPoundView luckyPoundView = fragmentAudioRoomDetailBinding.luckyPound;
        Intrinsics.checkNotNullExpressionValue(luckyPoundView, "luckyPound");
        return luckyPoundView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٥٢() {
        C١٥٣٤ r0 = new C١٥٣٤();
        if (AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
            r0.f٤٩١٣ = 0;
        } else if (AvRoomDataManager.get().isRoomAdmin()) {
            r0.f٤٩١٣ = 1;
        } else {
            r0.f٤٩١٣ = 2;
        }
        r0.m٤٩٥٤(this);
        showDialogFragment(r0);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final View mo١٠٧٥٣() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        AppCompatImageView appCompatImageView = fragmentAudioRoomDetailBinding.icRoomYouxi;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "icRoomYouxi");
        return appCompatImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean m٤٤٤٠() {
        FirebaseStatisticManager.onFirebaseEvent("room_minimize_trigger_click");
        Object activity = getActivity();
        RoomFrameActivity roomFrameActivity = activity instanceof RoomFrameActivity ? (RoomFrameActivity) activity : null;
        if (roomFrameActivity == null) {
            return false;
        }
        if (!roomFrameActivity.m٤١١٠()) {
            roomFrameActivity.finish();
            C٤٢٦٩.f١٤٦٨٨ = true;
            AvRoomDataManager.get().setMinimize(true);
            return true;
        }
        if (!roomFrameActivity.m٤١٠٨()) {
            return roomFrameActivity.m٤٠٩٩(false);
        }
        मळझॵ r3 = this.f٤٥٠٧;
        if (r3 != null) {
            r3.cancel((CancellationException) null);
        }
        this.f٤٥٠٧ = null;
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        AudioRoomPipView audioRoomPipView = fragmentAudioRoomDetailBinding.layoutAudioPip;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = audioRoomPipView.animate();
        if (viewPropertyAnimatorAnimate != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        audioRoomPipView.m٥١٧٣();
        m١٠٦٩٩();
        m١٠٦٩٥();
        m٤٤١٣();
        boolean z = roomFrameActivity.m٤٠٩٩(false);
        if (z) {
            return z;
        }
        m١٠٧٥٧();
        m٤٤١٠();
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding2 = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding2 != null) {
            fragmentAudioRoomDetailBinding2.layoutAudioPip.m٥١٧١();
            return z;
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
        AbstractC١٢٩٨.m٣٥٣٨(new RunnableC١٤٧٣(this, (roomMicroApplyInfo != null ? roomMicroApplyInfo.getTotal() : 0) > 0, 0));
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final MessageView mo١٠٧٥٨() {
        FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = this.f٤٥٠٨;
        if (fragmentAudioRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MessageView messageView = fragmentAudioRoomDetailBinding.messageView;
        Intrinsics.checkNotNullExpressionValue(messageView, "messageView");
        return messageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.room.dialog.audioPk.AudioPkInviteFriendsListDialog, java.lang.Object] */
    public final void m٤٤٤٤() {
        CoreManager.notifyClients(IAudioPkCoreClient.class, "onDismissAudioPkDialog", new Object[0]);
        AudioPkInviteFriendsListDialog.f٥٦٨٠.getClass();
        ?? audioPkInviteFriendsListDialog = new AudioPkInviteFriendsListDialog();
        audioPkInviteFriendsListDialog.f٥٦٨٣.षग़य़ख((Object) audioPkInviteFriendsListDialog, AudioPkInviteFriendsListDialog.f٥٦٨١[0], this);
        showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) audioPkInviteFriendsListDialog);
    }

    @Override // p٢١٧.InterfaceC٣٥٣٣
    public final void mo١٠٣٥٤() {
        ((AudioRoomDetailPresenter) getMvpPresenter()).m٥٦٦٢();
    }

    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧٣٦(LianMicroStatusInfo lianMicroStatusInfo) {
        AbstractC٣٧١٥ r0 = mo١٠٦٧٣();
        boolean z = false;
        if (lianMicroStatusInfo != null && lianMicroStatusInfo.getStatus() == 2) {
            z = true;
        }
        r0.setApplyUpMicBtnStatus(z);
        m٤٤١٨();
        BlockInfo blockUpMicInfo = AvRoomDataManager.get().getBlockUpMicInfo();
        if (blockUpMicInfo != null) {
            mo١٠٧٦٦(blockUpMicInfo);
            return;
        }
        if (lianMicroStatusInfo == null) {
            lianMicroStatusInfo = new LianMicroStatusInfo();
        }
        AbstractC١٤٤٦ r5 = AbstractC٢٣٣٩.m٧٩٨٥(lianMicroStatusInfo, this);
        showDialogFragment(r5);
        this.f٤٥٠٩ = r5;
    }

    @Override // p٢١٧.InterfaceC٣٥٣٣
    public final void mo١٠٣٥٢() {
    }

    @Override // p٠٢٦.InterfaceC٢٥٢٦
    public final void mo٨٥٦٦(int i, int i2) {
    }
}