package com.dika.mobile.room.avroom.fragment.video;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import androidx.work.impl.C١١٠٤;
import com.dika.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.dika.mobile.room.avroom.activity.RoomSettingsByAudienceActivity;
import com.dika.mobile.room.avroom.widget.bottom.GameRoomBottomView;
import com.dika.mobile.room.avroom.widget.dialog.C١٥٣٤;
import com.dika.mobile.room.avroom.widget.enter.ComingMsgView;
import com.dika.mobile.room.avroom.widget.enter.LoadTransitionView;
import com.dika.mobile.room.avroom.widget.game.WebGameView;
import com.dika.mobile.room.avroom.widget.gift.GiftLazyView;
import com.dika.mobile.room.avroom.widget.level.RoomLevelTaskFloatView;
import com.dika.mobile.room.avroom.widget.link.MicroUserInfoView;
import com.dika.mobile.room.avroom.widget.lucky.LuckyPoundView;
import com.dika.mobile.room.avroom.widget.micro.AbstractC١٥٦٩;
import com.dika.mobile.room.avroom.widget.micro.GameRoomMicroView;
import com.dika.mobile.room.avroom.widget.msg.InputMsgView;
import com.dika.mobile.room.avroom.widget.msg.MessageOperationView;
import com.dika.mobile.room.avroom.widget.msg.MessageView;
import com.dika.mobile.room.avroom.widget.online.VideoOnlineMembersView;
import com.dika.mobile.room.avroom.widget.redpackage.LuckyBagFloatView;
import com.dika.mobile.room.avroom.widget.room.RoomBannerViewPager;
import com.dika.mobile.room.avroom.widget.room.RoomMissionUpdateView;
import com.dika.mobile.room.avroom.widget.room.VideoLiveTaskFloatView;
import com.dika.mobile.room.avroom.widget.turntable.TurntableFloatView;
import com.dika.mobile.room.dialog.C١٦١٢;
import com.dika.mobile.room.gift.widget.GiftPagerSelector;
import com.dika.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.dika.mobile.ui.me.setting.activity.FeedbackActivity;
import com.dika.mobile.ui.me.shopping.activity.DressUpMallActivity;
import com.google.android.gms.auth.api.signin.internal.C١٨١٤;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.screen.ConstraintRootView;
import com.tongdaxing.erban.databinding.FragmentGameRoomDetailBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.manager.play.GameRoomMusicPlayer;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.room.attention.IRoomAttentionClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٠١٨.AbstractC٢٤٤٠;
import p٠٣٨.C٢٦٥٠;
import p٠٨٥.C٢٨٥٢;
import p٢١١.C٣٥٠٩;

@CreatePresenter(VideoRoomDetailPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: currentUid, settings
 */
public final class RoomGameDetailFragment extends AbstractC١٥٠٤ {

    public FragmentGameRoomDetailBinding f٤٦١٩;

    public int f٤٦٢٠;

    public String f٤٦٢١;

    public int f٤٦٢٢;

    public top.zibin.luban.io.ओथऱछ f٤٦٢٣;

    @Override // p٢٥٧.AbstractC٣٧٤٧, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBindingInflate = FragmentGameRoomDetailBinding.inflate(layoutInflater, viewGroup, false);
        this.f٤٦١٩ = fragmentGameRoomDetailBindingInflate;
        if (fragmentGameRoomDetailBindingInflate == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        ConstraintRootView root = fragmentGameRoomDetailBindingInflate.getRoot();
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
        this.f٤٦٢٠ = AbstractC٢٤٤٠.m٨٣٣٩(requireContext(), 8.0f);
        this.f٤٦٢٢ = getResources().getDisplayMetrics().widthPixels;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        top.zibin.luban.io.ओथऱछ r2 = new top.zibin.luban.io.ओथऱछ(contextRequireContext, fragmentGameRoomDetailBinding.rlScreenClear);
        this.f٤٦٢٣ = r2;
        com.juxiao.screen.षग़य़ख r3 = (com.juxiao.screen.षग़य़ख) r2.ॿशऔठ;
        if (r3 != null) {
            r3.setClearSide(1);
        }
        View view = mo١٠٦٧٣();
        View view2 = mo٤٨٤٨();
        View view3 = mo١٠٧٠٨();
        View view4 = mo١٠٧٥٨();
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding2 = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r2.ञड़ख़ॡ((View[]) Arrays.copyOf(new View[]{view, view2, view3, view4, fragmentGameRoomDetailBinding2.clearScreenView, mo١٠٧٥١()}, 6));
        r2.ॺटॸऎ = new C١٨١٤(this, 16);
    }

    @CoreEvent(coreClientClass = IRoomAttentionClient.class)
    public final void onAttentionRoom(boolean z) {
        mo٤٨٤٨().setAttention(z);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        GameRoomMusicPlayer.releaseAndStop();
        top.zibin.luban.io.ओथऱछ r0 = this.f٤٦٢٣;
        if (r0 != null) {
            r0.इॡॵग();
        }
        this.f٤٦٢٣ = null;
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void onFindViews() throws IllegalStateException {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentGameRoomDetailBinding.enterTransitionView.setupEnterTransitionView(true);
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding2 = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LoadTransitionView loadTransitionView = fragmentGameRoomDetailBinding2.ltView;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        loadTransitionView.m٤٩٧١(contextRequireContext, this.f٤٦٢١, true);
        mo١٠٦٨٤();
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        super.onInitArguments(bundle);
        if (bundle == null) {
            return;
        }
        this.f٤٦٢١ = bundle.getString("ROOM_COVER", "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤, p٢٥٧.AbstractC٣٧٤٧
    public final void onSetListener() {
        super.onSetListener();
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding != null) {
            fragmentGameRoomDetailBinding.icRoomSendGift.setOnClickListener(new C١٤٨٨(this, 0));
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final RoomMissionUpdateView mo١٠٦٦٣() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RoomMissionUpdateView roomMissionUpdateView = fragmentGameRoomDetailBinding.roomMissionView;
        Intrinsics.checkNotNullExpressionValue(roomMissionUpdateView, "roomMissionView");
        return roomMissionUpdateView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final GameRoomBottomView mo١٠٦٧٣() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        GameRoomBottomView gameRoomBottomView = fragmentGameRoomDetailBinding.bottomView;
        Intrinsics.checkNotNullExpressionValue(gameRoomBottomView, "bottomView");
        return gameRoomBottomView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final /* bridge */ /* synthetic */ RoomLevelTaskFloatView mo١٠٦٧٠() {
        return null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final /* bridge */ /* synthetic */ VideoLiveTaskFloatView mo١٠٦٧٢() {
        return null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final ComingMsgView mo١٠٦٧٤() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        ComingMsgView comingMsgView = fragmentGameRoomDetailBinding.cmvMsg;
        Intrinsics.checkNotNullExpressionValue(comingMsgView, "cmvMsg");
        return comingMsgView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٧٧() {
        GameRoomMusicPlayer.resumeMusic();
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final GiftLazyView mo١٠٦٧٨() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        GiftLazyView giftLazyView = fragmentGameRoomDetailBinding.giftView;
        Intrinsics.checkNotNullExpressionValue(giftLazyView, "giftView");
        return giftLazyView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٨١(RoomFunctionBean roomFunctionBean) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(roomFunctionBean, "bean");
        if (roomFunctionBean.getFunctionType() == RoomFunctionEnum.ROOM_REPORT) {
            m١٠٧٦٤(2, this.f١٣٤٠٩);
            return;
        }
        if (roomFunctionBean.getFunctionType() == RoomFunctionEnum.ROOM_FEEDBACK) {
            C٣٥٠٩ r4 = FeedbackActivity.f٦٥٠٣;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            r4.getClass();
            C٣٥٠٩.m١٠٢٩٣(contextRequireContext);
            return;
        }
        if (roomFunctionBean.getFunctionType() == RoomFunctionEnum.ROOM_SHARE) {
            m١٠٧٢٣("");
            return;
        }
        if (roomFunctionBean.getFunctionType() == RoomFunctionEnum.ROOM_QUIT) {
            IMNetEaseManager.get().exitRoom((ॺएतय.ओथऱछ) null);
            finish();
            return;
        }
        if (RoomFunctionEnum.ROOM_PRIVATE_CHAT == roomFunctionBean.getFunctionType()) {
            int i = RoomPersonalChatDialog.f٤٣١٦;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            Intrinsics.checkNotNullParameter(contextRequireContext2, "context");
            contextRequireContext2.startActivity(new Intent(contextRequireContext2, RoomPersonalChatDialog.class));
            return;
        }
        if (RoomFunctionEnum.ROOM_SETTING == roomFunctionBean.getFunctionType()) {
            FirebaseStatisticManager.onFirebaseEvent("click_room_setting");
            ऱॠटऄ.ॺलऎऑ r5 = RoomSettingsByAudienceActivity.f٤٣٣٧;
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            r5.getClass();
            ऱॠटऄ.ॺलऎऑ.ळउॷठ(contextRequireContext3);
            return;
        }
        if (RoomFunctionEnum.ROOM_MALL == roomFunctionBean.getFunctionType()) {
            int i2 = DressUpMallActivity.f٦٥٢٧;
            Context context = this.mContext;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            नखऴॴ.ञठऐॻ(context);
            if (DemoCache.readHasClickRoomMall()) {
                return;
            }
            DemoCache.clickRoomMall();
            mo١٠٦٧٣().mo١٠٦٠١();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٦٨٤() {
        C٢٨٥٢ r0 = new C٢٨٥٢();
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r0.m٩٢١٢(fragmentGameRoomDetailBinding.rlScreenClear);
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding2 = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding2 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        r0.m٩٢١٥(fragmentGameRoomDetailBinding2.rlScreenClear.getId(), AbstractC٢٤٤٠.m٨٣٤٥(requireContext()));
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding3 = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding3 != null) {
            r0.m٩٢١١(fragmentGameRoomDetailBinding3.rlScreenClear);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final DrawableTextView mo٤٨٣٨() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding != null) {
            return fragmentGameRoomDetailBinding.tvHour;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final DrawableTextView mo١٠٦٩٠() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        DrawableTextView drawableTextView = fragmentGameRoomDetailBinding.tvTopTime;
        Intrinsics.checkNotNullExpressionValue(drawableTextView, "tvTopTime");
        return drawableTextView;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final RecycledImageView mo٤٨٣٩() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding != null) {
            return fragmentGameRoomDetailBinding.ivClose;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤, p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٠٤(RoomInfo roomInfo) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        super.mo١٠٧٠٤(roomInfo);
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentGameRoomDetailBinding.clearScreenView.m٤٩٦٢();
        if (checkActivityValid()) {
            FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding2 = this.f٤٦١٩;
            if (fragmentGameRoomDetailBinding2 == null) {
                Intrinsics.थछबॼ("mBinding");
                throw null;
            }
            WebGameView webGameView = fragmentGameRoomDetailBinding2.webGame;
            AbstractMvpPresenter mvpPresenter = getMvpPresenter();
            Intrinsics.ञड़ख़ॡ(mvpPresenter);
            String currentUserIdByStr = ((VideoRoomDetailPresenter) mvpPresenter).getCurrentUserIdByStr();
            Intrinsics.checkNotNullExpressionValue(currentUserIdByStr, "getCurrentUserIdByStr(...)");
            webGameView.getClass();
            Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
            Intrinsics.checkNotNullParameter(currentUserIdByStr, "currentUid");
            int gameType = roomInfo.getGameType();
            String str = (gameType == 5 || gameType == 6) ? "androidJsObj" : "DikaLiveAndroid";
            WebSettings settings = webGameView.getSettings();
            if (settings != null) {
                settings.setJavaScriptEnabled(true);
                settings.setUseWideViewPort(true);
                settings.setCacheMode(-1);
                settings.setDomStorageEnabled(true);
                settings.setDatabaseEnabled(true);
                settings.setDatabasePath(webGameView.getContext().getApplicationContext().getFilesDir().getAbsolutePath());
                settings.setTextZoom(100);
                settings.setUserAgentString(settings.getUserAgentString() + "dikaAppAndroid");
            }
            webGameView.addJavascriptInterface(new C٢٦٥٠(webGameView), str);
            webGameView.setWebChromeClient(new WebChromeClient());
            webGameView.setWebViewClient(new C١٦١٢(webGameView, 5));
            String strBuildLudoGameUrl = "";
            if (roomInfo.getGameType() > 0 && roomInfo.getGameType() <= 6) {
                switch (roomInfo.getGameType()) {
                    case 1:
                        strBuildLudoGameUrl = BaseUrl.buildLudoGameUrl(BaseUrl.FISH_HALF, currentUserIdByStr, roomInfo.getRoomId());
                        break;
                    case 2:
                        strBuildLudoGameUrl = BaseUrl.buildLudoGameUrl(BaseUrl.SLOT_HALF, currentUserIdByStr, roomInfo.getRoomId());
                        break;
                    case 3:
                        strBuildLudoGameUrl = BaseUrl.buildLudoGameUrl(BaseUrl.AIRCRAFT_HALF, currentUserIdByStr, roomInfo.getRoomId());
                        break;
                    case 4:
                        strBuildLudoGameUrl = BaseUrl.buildLudoGameUrl(BaseUrl.BEJEWELED_HALF, currentUserIdByStr, roomInfo.getRoomId());
                        break;
                    case 5:
                        strBuildLudoGameUrl = BaseUrl.getGameLuckFruitUrl();
                        break;
                    case 6:
                        strBuildLudoGameUrl = BaseUrl.getGameSeatUrl();
                        break;
                }
            }
            if (!StringUtils.isEmpty(strBuildLudoGameUrl)) {
                webGameView.loadUrl(strBuildLudoGameUrl);
            }
        }
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding3 = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding3 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LoadTransitionView loadTransitionView = fragmentGameRoomDetailBinding3.ltView;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        LoadTransitionView.m٤٩٦٩(loadTransitionView, contextRequireContext, 4);
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding4 = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding4 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentGameRoomDetailBinding4.microContainer.setupGameRoomMicroView(roomInfo.getGameRoomBgPics());
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding5 = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding5 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        fragmentGameRoomDetailBinding5.enterTransitionView.setupEnterTransitionView(false);
        GameRoomMusicPlayer.startProcessMusic(roomInfo.getGameRoomMusicList());
        if (roomInfo.getGameType() == 5 || roomInfo.getGameType() == 6) {
            C٢٨٥٢ r0 = new C٢٨٥٢();
            FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding6 = this.f٤٦١٩;
            if (fragmentGameRoomDetailBinding6 == null) {
                Intrinsics.थछबॼ("mBinding");
                throw null;
            }
            r0.m٩٢١٢(fragmentGameRoomDetailBinding6.rlScreenClear);
            FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding7 = this.f٤٦١٩;
            if (fragmentGameRoomDetailBinding7 == null) {
                Intrinsics.थछबॼ("mBinding");
                throw null;
            }
            r0.m٩٢١٣(fragmentGameRoomDetailBinding7.webGame.getId()).f١١١٠٧.f١١٠٢١ = roomInfo.getGameType() == 5 ? "1:0.92" : "1:0.9";
            FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding8 = this.f٤٦١٩;
            if (fragmentGameRoomDetailBinding8 != null) {
                r0.m٩٢١١(fragmentGameRoomDetailBinding8.rlScreenClear);
            } else {
                Intrinsics.थछबॼ("mBinding");
                throw null;
            }
        }
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final RecycledImageView mo٤٨٤٥() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding != null) {
            return fragmentGameRoomDetailBinding.ivMission;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final RoomBannerViewPager mo١٠٧٠٨() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        RoomBannerViewPager roomBannerViewPager = fragmentGameRoomDetailBinding.icRoomBanner;
        Intrinsics.checkNotNullExpressionValue(roomBannerViewPager, "icRoomBanner");
        return roomBannerViewPager;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final DrawableTextView mo٤٨٤٦() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding != null) {
            return fragmentGameRoomDetailBinding.tvContributeNum;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final TurntableFloatView mo١٠٧١١() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        TurntableFloatView turntableFloatView = fragmentGameRoomDetailBinding.turntable;
        Intrinsics.checkNotNullExpressionValue(turntableFloatView, "turntable");
        return turntableFloatView;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final MicroUserInfoView mo٤٨٤٨() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MicroUserInfoView microUserInfoView = fragmentGameRoomDetailBinding.mivInfo;
        Intrinsics.checkNotNullExpressionValue(microUserInfoView, "mivInfo");
        return microUserInfoView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final AbstractC١٥٦٩ mo١٠٧٢٤() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        GameRoomMicroView gameRoomMicroView = fragmentGameRoomDetailBinding.microContainer;
        Intrinsics.checkNotNullExpressionValue(gameRoomMicroView, "microContainer");
        return gameRoomMicroView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LuckyBagFloatView mo١٠٧٢٧() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LuckyBagFloatView luckyBagFloatView = fragmentGameRoomDetailBinding.luckyBag;
        Intrinsics.checkNotNullExpressionValue(luckyBagFloatView, "luckyBag");
        return luckyBagFloatView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final InputMsgView mo١٠٧٢٩() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        InputMsgView inputMsgView = fragmentGameRoomDetailBinding.inputLayout;
        Intrinsics.checkNotNullExpressionValue(inputMsgView, "inputLayout");
        return inputMsgView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final GiftPagerSelector mo١٠٧٣٠() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        GiftPagerSelector giftPagerSelector = fragmentGameRoomDetailBinding.giftSelector;
        Intrinsics.checkNotNullExpressionValue(giftPagerSelector, "giftSelector");
        return giftPagerSelector;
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
        mo١٠٧٥٦();
        return true;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٣٩() {
        GameRoomMusicPlayer.pauseMusic();
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final MessageOperationView mo١٠٧٤٥() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MessageOperationView messageOperationView = fragmentGameRoomDetailBinding.messageOperationView;
        Intrinsics.checkNotNullExpressionValue(messageOperationView, "messageOperationView");
        return messageOperationView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final LuckyPoundView mo١٠٧٥١() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        LuckyPoundView luckyPoundView = fragmentGameRoomDetailBinding.luckyPound;
        Intrinsics.checkNotNullExpressionValue(luckyPoundView, "luckyPound");
        return luckyPoundView;
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٥٢() {
        C١٥٣٤ r0 = new C١٥٣٤();
        r0.f٤٩١٣ = 5;
        r0.m٤٩٥٤(this);
        showDialogFragment(r0);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final View mo١٠٧٥٣() {
        return null;
    }

    @Override // com.dika.mobile.room.avroom.fragment.video.AbstractC١٥٠٤
    public final VideoOnlineMembersView mo٤٨٥٣() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding != null) {
            return fragmentGameRoomDetailBinding.onlineView;
        }
        Intrinsics.थछबॼ("mBinding");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final void mo١٠٧٥٦() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ॼॴतअ.षग़य़ख(getString(R.string.exit_the_room), new C١١٠٤(this, 3)));
        getDialogManager().ॿशऔठ(getString(R.string.la), arrayList);
    }

    @Override // p٢٥٧.AbstractC٣٧٤٧
    public final MessageView mo١٠٧٥٨() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.f٤٦١٩;
        if (fragmentGameRoomDetailBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        MessageView messageView = fragmentGameRoomDetailBinding.messageView;
        Intrinsics.checkNotNullExpressionValue(messageView, "messageView");
        return messageView;
    }
}