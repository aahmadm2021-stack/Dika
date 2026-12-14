package com.dika.mobile.ui;

import android.app.NotificationManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.MessageQueue;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.AbstractC٠٦٠٧;
import androidx.fragment.app.Fragment;
import androidx.work.impl.constraints.C١٠٢٤;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.blankj.utilcode.util.C١٣٠٧;
import com.dika.mobile.holder.MsgViewHolderBiunique;
import com.dika.mobile.holder.MsgViewHolderContent;
import com.dika.mobile.holder.MsgViewHolderGift;
import com.dika.mobile.holder.MsgViewHolderInvitationAgency;
import com.dika.mobile.holder.MsgViewHolderInvitationFans;
import com.dika.mobile.holder.MsgViewHolderLottery;
import com.dika.mobile.holder.MsgViewHolderNewFans;
import com.dika.mobile.holder.MsgViewHolderNewUserWelfare;
import com.dika.mobile.holder.MsgViewHolderOnline;
import com.dika.mobile.model.C١٤٦١;
import com.dika.mobile.presenter.home.MainPresenter;
import com.dika.mobile.room.avroom.widget.dialog.biunique.C١٥٢٢;
import com.dika.mobile.room.avroom.widget.dialog.biunique.C١٥٢٣;
import com.dika.mobile.room.gift.activity.SendGiftActivity;
import com.dika.mobile.ui.MainActivity;
import com.dika.mobile.ui.find.fragment.FindInfomationFragment;
import com.dika.mobile.ui.home.fragment.live.LivePagerFragment;
import com.dika.mobile.ui.me.user.activity.UserInfoActivity;
import com.dika.mobile.ui.me.user.activity.UserJoinAgencyActivity;
import com.dika.mobile.ui.me.wallet.fragment.MineFragment;
import com.dika.mobile.ui.message.fragment.MessageListFragment;
import com.dika.mobile.ui.web.activity.CommonWebViewActivity;
import com.dika.mobile.ui.widget.tab.InterfaceC١٧١٧;
import com.juxiao.library_utils.log.LogUtil;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nim.uikit.router.Router;
import com.netease.nim.uikit.session.module.IShareFansCoreClient;
import com.netease.nimlib.abtest.ईॽॺड;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.tencent.bugly.crashreport.CrashReport;
import com.tongdaxing.erban.databinding.ActivityMainBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.exception.StartServiceOnBackgroundException;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.auth.AccountInfo;
import com.tongdaxing.xchat_core.auth.IAuthClient;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.home.NewUserRewardInfo;
import com.tongdaxing.xchat_core.bean.home.mission.CheckInMissionInfo;
import com.tongdaxing.xchat_core.bean.home.view.IMainView;
import com.tongdaxing.xchat_core.bean.im.AgencyInviteAttachment;
import com.tongdaxing.xchat_core.bean.im.NewUserWelfareAttachment;
import com.tongdaxing.xchat_core.bean.im.NoticeAttachment;
import com.tongdaxing.xchat_core.bean.im.OpenRoomNotiAttachment;
import com.tongdaxing.xchat_core.bean.im.ShareFansAttachment;
import com.tongdaxing.xchat_core.bean.im.nim.CallStateAttachment;
import com.tongdaxing.xchat_core.bean.im.nim.LotteryAttachment;
import com.tongdaxing.xchat_core.bean.im.nim.NimGiftAttachment;
import com.tongdaxing.xchat_core.bean.im.nim.SysMsgNewFansAttachment;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkHelper;
import com.tongdaxing.xchat_core.bean.room.biunique.CallMatchRecommendInfo;
import com.tongdaxing.xchat_core.bean.room.biunique.IVideoCall;
import com.tongdaxing.xchat_core.bean.room.biunique.IVideoCallClient;
import com.tongdaxing.xchat_core.bean.user.CheckUpdataBean;
import com.tongdaxing.xchat_core.im.login.INetEaseLoginClient;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.socket.ReUsedSocketFactory;
import com.tongdaxing.xchat_core.nim.uinfo.UserInfoHelper;
import com.tongdaxing.xchat_core.nim.uinfo.UserInfoObservable;
import com.tongdaxing.xchat_core.room.face.IFaceCoreClient;
import com.tongdaxing.xchat_core.setting.ILanguageClient;
import com.tongdaxing.xchat_core.user.VersionsCore;
import com.tongdaxing.xchat_core.user.VersionsCoreClient;
import com.tongdaxing.xchat_core.utils.ConfigUitls;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IAppInfoCore;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.JavaUtil;
import com.turingfd.sdk.pri_mini.ऐसधर;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.operators.single.ॺलऎऑ;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ओठउख;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import kotlin.ॿशऔठ;
import p٠٣٧.AbstractC٢٦٤٢;
import p٠٣٧.AbstractC٢٦٤٣;
import p٠٣٧.C٢٦٣٤;
import p٠٣٧.C٢٦٣٥;
import p٠٣٧.C٢٦٤٦;
import p٠٣٧.RunnableC٢٦٤١;
import p٠٦٤.C٢٧٣٣;
import p٠٦٤.C٢٧٣٤;
import p٠٦٤.C٢٧٤٣;
import p٠٦٤.C٢٧٤٤;
import p٠٦٤.InterfaceC٢٧٢٨;
import p٠٦٤.InterfaceC٢٧٢٩;
import p٠٦٤.InterfaceC٢٧٣٨;
import p٢٥٤.AbstractServiceC٣٧٣٨;
import णॵझऒ.षग़य़ख;
import ॺएतय.ओथऱछ;
import ॽएऐल.फ़घझओ;

@CreatePresenter(MainPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Dual-Mode (Self/Owner vs Other-User/Visitor)
 * Detected Roles: Self vs Other User (Owner vs Visitor)
 * Self / Owner View Signals: getCurrentUserId, wallet, logout
 * Other-User / Visitor Signals: SendGiftActivity, SendGiftClass
 */
public final class MainActivity extends AbstractC٢٦٤٣ implements IMainView, InterfaceC٢٧٢٨, InterfaceC٢٧٣٨, InterfaceC١٧١٧, InterfaceC٢٧٢٩ {

    public static final /* synthetic */ int f٦٢٣٦ = 0;

    public boolean f٦٢٣٨;

    public int f٦٢٤٠;

    public boolean f٦٢٤١;

    public final ArrayList f٦٢٣٩ = new ArrayList();

    public final ॿशऔठ f٦٢٣٧ = ॺटॸऎ.षग़य़ख(new C١٠٢٤(this, 17));

    @CoreEvent(coreClientClass = ILanguageClient.class)
    public final void languageModify() {
        IMNetEaseManager.get().exitRoom((ओथऱछ) null);
        getWindow().getDecorView().post(new RunnableC٢٦٤١(this, 1));
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final boolean onBackPressedHandled() {
        moveTaskToBack(true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٠٣٧.AbstractC٢٦٤٣, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) throws IllegalStateException {
        super.onCreate(bundle);
        BranchTrackManager.createLoginEvent();
        झढ़घॡ.ओथऱछ livePagerFragment = getSupportFragmentManager().m١٩٨٨(LivePagerFragment.class.getName());
        if (livePagerFragment == null) {
            livePagerFragment = new LivePagerFragment();
        }
        UserInfoObservable.UserInfoObserver messageListFragment = getSupportFragmentManager().m١٩٨٨(MessageListFragment.class.getName());
        if (messageListFragment == null) {
            messageListFragment = new MessageListFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("IS_PREVIEW", false);
            messageListFragment.setArguments(bundle2);
        }
        झढ़घॡ.ओथऱछ mineFragment = getSupportFragmentManager().m١٩٨٨(MineFragment.class.getName());
        if (mineFragment == null) {
            mineFragment = new MineFragment();
            Bundle bundle3 = new Bundle();
            bundle3.putBoolean("IS_PREVIEW", false);
            mineFragment.setArguments(bundle3);
        }
        ArrayList arrayList = this.f٦٢٣٩;
        arrayList.addAll(ओठउख.ईॽॺड(new Fragment[]{livePagerFragment, messageListFragment, mineFragment}));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Fragment fragment = (Fragment) obj;
            AbstractC٠٦٠٧ supportFragmentManager = getSupportFragmentManager();
            Bundle arguments = fragment.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
                fragment.setArguments(arguments);
            }
            arguments.putInt("args_id", R.id.agr);
            arguments.putBoolean("args_is_hide", false);
            arguments.putBoolean("args_is_add_stack", false);
            arguments.putString("args_tag", (String) null);
            AbstractC١٢٩٥.m٣٥٢٠(1, supportFragmentManager, fragment);
        }
        ArrayList arrayList2 = new ArrayList();
        if (Build.VERSION.SDK_INT >= 33) {
            arrayList2.add("android.permission.POST_NOTIFICATIONS");
        } else {
            arrayList2.add("android.permission.READ_EXTERNAL_STORAGE");
            arrayList2.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        com.netease.nimlib.v2.l.ओथऱछ r0 = new com.netease.nimlib.v2.l.ओथऱछ(20);
        String[] strArr = (String[]) arrayList2.toArray(new String[0]);
        checkPermission(r0, R.string.ask_again, (String[]) Arrays.copyOf(strArr, strArr.length));
        m٥٨٣١();
        ((ActivityMainBinding) this.f٦٢٣٧.getValue()).mainTabLayout.set_delegate(this);
        Router.register("UserInfoClass", UserInfoActivity.class);
        Router.register("CommonWebViewClass", CommonWebViewActivity.class);
        Router.register("SendGiftClass", SendGiftActivity.class);
        Router.register("JoinAgencyClass", UserJoinAgencyActivity.class);
        NimUIKit.initP2PSessionCustomization();
        NimUIKit.registerMsgItemViewHolder(OpenRoomNotiAttachment.class, MsgViewHolderOnline.class);
        NimUIKit.registerMsgItemViewHolder(NimGiftAttachment.class, MsgViewHolderGift.class);
        NimUIKit.registerMsgItemViewHolder(NoticeAttachment.class, MsgViewHolderContent.class);
        NimUIKit.registerMsgItemViewHolder(LotteryAttachment.class, MsgViewHolderLottery.class);
        NimUIKit.registerMsgItemViewHolder(ShareFansAttachment.class, MsgViewHolderInvitationFans.class);
        NimUIKit.registerMsgItemViewHolder(AgencyInviteAttachment.class, MsgViewHolderInvitationAgency.class);
        NimUIKit.registerMsgItemViewHolder(SysMsgNewFansAttachment.class, MsgViewHolderNewFans.class);
        NimUIKit.registerMsgItemViewHolder(NewUserWelfareAttachment.class, MsgViewHolderNewUserWelfare.class);
        NimUIKit.registerMsgItemViewHolder(CallStateAttachment.class, MsgViewHolderBiunique.class);
        IMNetEaseManager.get().subscribeLogEventObservable(new C٢٦٣٥(this), this);
        VersionsCore core = CoreManager.getCore(VersionsCore.class);
        core.checkVersion();
        core.requestSensitiveWord();
        CoreManager.getCore(IAppInfoCore.class).checkBanned();
        ((MainPresenter) getMvpPresenter()).getClientLogQuery();
        ConfigUitls.refreshTuringShield();
        ((MainPresenter) getMvpPresenter()).getResourceAllConfig();
        ((MainPresenter) getMvpPresenter()).getSvipUpgradePopup();
        CoreManager.getCore(IVideoCall.class).updateMatchPoolDetail(true);
        ॺलऎऑ r10 = new ॺलऎऑ(new ॺलऎऑ(फ़घझओ.ओथऱछ(Boolean.TRUE), new C٢٦٣٤(new C٢٦٤٦(this, 0), 2), 0), new C٢٦٣٤(new C٢٦٤٦(this, 1), 3), 0);
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new C٢٦٣٤(new com.tongdaxing.xchat_framework.im.ping.ओथऱछ(29), 0), new C٢٦٣٤(new com.tongdaxing.xchat_framework.im.ping.ओथऱछ(28), 1));
        r10.ञड़ख़ॡ(consumerSingleObserver);
        addDisposable(consumerSingleObserver);
    }

    @Override // p٠٣٧.AbstractC٢٦٤٣, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        UserInfoHelper.clearAllObserver();
        super.onDestroy();
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        moveTaskToBack(true);
        return true;
    }

    @CoreEvent(coreClientClass = INetEaseLoginClient.class)
    public final void onKickedOut(StatusCode statusCode) {
        ((IAuthCore) CoreManager.getCore(IAuthCore.class)).logout();
        toast(R.string.kick_off_the_line);
    }

    @CoreEvent(coreClientClass = IAuthClient.class)
    public final void onLogin(AccountInfo accountInfo) {
        ((ActivityMainBinding) this.f٦٢٣٧.getValue()).mainTabLayout.m٦٥٦٤(this.f٦٢٤٠);
    }

    @CoreEvent(coreClientClass = IAuthClient.class)
    public final void onLogout() {
        ReUsedSocketFactory.destroy();
        this.f٦٢٤١ = false;
        this.f٦٢٤٠ = 0;
        DemoCache.releaseCurrentAccountInfo();
        getWindow().getDecorView().post(new RunnableC٢٦٤١(this, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super/*androidx.activity.अधबह*/.onNewIntent(intent);
        setIntent(intent);
        m٥٨٣١();
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onReceiveChatRoomEvent(RoomEvent roomEvent) {
        if (roomEvent == null || roomEvent.getEvent() == 0) {
            return;
        }
        int event = roomEvent.getEvent();
        if (event == 1) {
            getMainLooper().getQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: ऋषकफ़.ॺलऎऑ
                public final boolean queueIdle() {
                    int i = MainActivity.f٦٢٣٦;
                    if (AvRoomDataManager.get().getCurrentRoomInfo() == null) {
                        return false;
                    }
                    int i2 = AbstractServiceC٣٧٣٨.f١٣٣٧٦;
                    MainActivity mainActivity = this.f١٠٣٣٥;
                    Intrinsics.checkNotNullParameter(mainActivity, "context");
                    Object systemService = mainActivity.getSystemService("notification");
                    NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                    int i3 = Build.VERSION.SDK_INT;
                    if (!(notificationManager != null ? notificationManager.areNotificationsEnabled() : true)) {
                        return false;
                    }
                    Intent intent = new Intent(mainActivity, AbstractServiceC٣٧٣٨.class);
                    if (i3 >= 31) {
                        if (!IMNetEaseManager.get().isAppFrontState()) {
                            CrashReport.postCatchedException(new StartServiceOnBackgroundException("DaemonService --> 在后台中，异常启动前台通知，导致该异常 code = 2, message:isAppFrontState is false", (Throwable) null, 2, (DefaultConstructorMarker) null));
                            return false;
                        }
                        try {
                            mainActivity.startForegroundService(intent);
                            return false;
                        } catch (Exception e) {
                            CrashReport.postCatchedException(new StartServiceOnBackgroundException(ईॽॺड.रझॵऋ("DaemonService --> 在后台中，异常启动前台通知，导致该异常 code = 1, message:", e.getMessage()), (Throwable) null, 2, (DefaultConstructorMarker) null));
                            Unit unit = Unit.ओथऱछ;
                            return false;
                        }
                    }
                    if (i3 >= 26) {
                        try {
                            mainActivity.startForegroundService(intent);
                            return false;
                        } catch (Exception e2) {
                            CrashReport.postCatchedException(new StartServiceOnBackgroundException(ईॽॺड.रझॵऋ("DaemonService --> 在后台中，异常启动前台通知，导致该异常 code = 3, message:", e2.getMessage()), (Throwable) null, 2, (DefaultConstructorMarker) null));
                            Unit unit2 = Unit.ओथऱछ;
                            return false;
                        }
                    }
                    try {
                        mainActivity.startService(intent);
                        return false;
                    } catch (Exception e3) {
                        CrashReport.postCatchedException(new StartServiceOnBackgroundException(ईॽॺड.रझॵऋ("DaemonService --> 在后台中，异常启动前台通知，导致该异常 code = 4, message:", e3.getMessage()), (Throwable) null, 2, (DefaultConstructorMarker) null));
                        Unit unit3 = Unit.ओथऱछ;
                        return false;
                    }
                }
            });
            return;
        }
        if (event != 2) {
            if (event != 32) {
                if (event != 33) {
                    if (event != 119) {
                        if (event != 124) {
                            return;
                        }
                    }
                }
                int i = AbstractServiceC٣٧٣٨.f١٣٣٧٦;
                Intrinsics.checkNotNullParameter(this, "context");
                return;
            }
            int i2 = AbstractServiceC٣٧٣٨.f١٣٣٧٦;
            Intrinsics.checkNotNullParameter(this, "context");
            return;
        }
        if (event == 2 && roomEvent.getReason_no() == 5 && roomEvent.getBlockInfo() == null) {
            toast(roomEvent.getReason_no() + ":" + roomEvent.getReason_msg());
        }
        int i3 = AbstractServiceC٣٧٣٨.f١٣٣٧٦;
        Intrinsics.checkNotNullParameter(this, "context");
    }

    public final void onRestoreInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "savedInstanceState");
        super/*android.app.Activity*/.onRestoreInstanceState(bundle);
        this.f٦٢٤٠ = bundle.getInt("key_main_position");
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onResume() {
        super.onResume();
        LogUtil.d("launch", "mainActivity onResume");
        if (this.f٦٢٤١) {
            return;
        }
        this.f٦٢٤١ = true;
        ((ActivityMainBinding) this.f٦٢٣٧.getValue()).mainTabLayout.m٦٥٦٤(this.f٦٢٤٠);
        LogUtil.d("launch", "mainActivity initiate end");
    }

    public final void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putInt("key_main_position", this.f٦٢٤٠);
    }

    @CoreEvent(coreClientClass = IShareFansCoreClient.class)
    public final void onShareFansJoin(long j, int i, String str) {
        if (((MainPresenter) getMvpPresenter()).checkRoomParamsValid(j, i)) {
            return;
        }
        यईमज.ओथऱछ.छबऩआ(this, j, i, 0, 120);
    }

    @CoreEvent(coreClientClass = IVideoCallClient.class)
    public final void onShowRandomMatchDialog() throws IllegalStateException, IllegalArgumentException {
        showDialogFragment(new C١٥٢٣());
    }

    @CoreEvent(coreClientClass = IVideoCallClient.class)
    public final void onShowRecommendCallDialog(CallMatchRecommendInfo callMatchRecommendInfo) throws IllegalStateException, IllegalArgumentException {
        if (callMatchRecommendInfo != null) {
            Intrinsics.checkNotNullParameter(callMatchRecommendInfo, "info");
            C١٥٢٢ r0 = new C١٥٢٢();
            Bundle bundle = new Bundle();
            bundle.putParcelable("RECOMMEND_DATA", callMatchRecommendInfo);
            r0.setArguments(bundle);
            showDialogFragment(r0);
        }
    }

    @CoreEvent(coreClientClass = VersionsCoreClient.class)
    public final void onVersionUpdateDialog(CheckUpdataBean checkUpdataBean) throws IllegalStateException, IllegalArgumentException {
        C٢٧٤٣.f١٠٥٧٦.getClass();
        C٢٧٤٣ r3 = षग़य़ख.रझॵऋ(checkUpdataBean);
        if (r3 != null) {
            r3.f١٠٥٧٨.षग़य़ख(r3, C٢٧٤٣.f١٠٥٧٧[0], this);
            showDialogFragment(r3);
        }
    }

    @CoreEvent(coreClientClass = IFaceCoreClient.class)
    public final void shouldFaceReload() {
        C١٤٦١.m٤٠٧٠().m٤٠٧٢();
    }

    public final void showMissionRewardDialog(CheckInMissionInfo checkInMissionInfo) throws IllegalStateException, IllegalArgumentException {
        FirebaseStatisticManager.onFirebaseEvent("signin_success_popup");
        C٢٧٣٤.f١٠٥٥٨.getClass();
        C٢٧٣٤ r0 = new C٢٧٣٤();
        Bundle bundle = new Bundle();
        bundle.putParcelable("KEY_INFO", checkInMissionInfo);
        r0.setArguments(bundle);
        r0.f١٠٥٥٩.षग़य़ख(r0, C٢٧٣٤.f١٠٥٥٧[0], this);
        showDialogFragment(r0);
    }

    public final void showNewUserRegisterRewardsDialog(NewUserRewardInfo newUserRewardInfo) throws IllegalStateException, IllegalArgumentException {
        if (newUserRewardInfo != null) {
            Intrinsics.checkNotNullParameter(newUserRewardInfo, "info");
            C٢٧٤٤ r0 = new C٢٧٤٤();
            Bundle bundle = new Bundle();
            bundle.putParcelable("DATA", newUserRewardInfo);
            r0.setArguments(bundle);
            showDialogFragment(r0);
        }
    }

    public final void showSignInMissionDialog(List list) throws IllegalStateException, IllegalArgumentException {
        FirebaseStatisticManager.onFirebaseEvent("signin_popup");
        C٢٧٣٣.f١٠٥٥٣.getClass();
        C٢٧٣٣ r0 = new C٢٧٣٣();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("KEY_LIST", (ArrayList) list);
        r0.setArguments(bundle);
        r0.f١٠٥٥٤.षग़य़ख(r0, C٢٧٣٣.f١٠٥٥٢[0], this);
        showDialogFragment(r0);
    }

    public final void m٥٨٢٨() {
        IVideoCall core = CoreManager.getCore(IVideoCall.class);
        if (core != null) {
            core.leaveMatchPool();
        }
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo == null || !currentRoomInfo.isAudioLiveRoom()) {
            यईमज.ओथऱछ.छबऩआ(this, ((MainPresenter) getMvpPresenter()).getCurrentUserId(), 6, 0, 120);
        } else if (AudioPkHelper.hasInitiatePk()) {
            C١٣٠٧.m٣٥٤٢(getString(R.string.audio_room_pk_in_pk_leave_hint), new Object[0]);
        } else {
            getDialogManager().ऍरछय(getString(R.string.audio_minimize_open_live_preview_tips), true, new C٢٦٣٥(this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.ui.widget.tab.InterfaceC١٧١٧
    public final void mo٦٥٦٥(int i) throws IllegalStateException {
        AbstractC٠٦٠٧ supportFragmentManager = getSupportFragmentManager();
        List<Fragment> list = supportFragmentManager.f١٥٤٧.m٢١١٢();
        if (list == null || list.isEmpty()) {
            list = Collections.EMPTY_LIST;
        }
        for (Fragment fragment : list) {
            Bundle arguments = fragment.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
                fragment.setArguments(arguments);
            }
            arguments.putBoolean("args_is_hide", true);
        }
        AbstractC١٢٩٥.m٣٥٢٠(4, supportFragmentManager, (Fragment[]) list.toArray(new Fragment[0]));
        ArrayList arrayList = this.f٦٢٣٩;
        Fragment fragment2 = (Fragment) arrayList.get(i);
        Bundle arguments2 = fragment2.getArguments();
        if (arguments2 == null) {
            arguments2 = new Bundle();
            fragment2.setArguments(arguments2);
        }
        arguments2.putBoolean("args_is_hide", false);
        AbstractC١٢٩٥.m٣٥٢٠(2, fragment2.getFragmentManager(), fragment2);
        this.f٦٢٤٠ = i;
        if (arrayList.get(i) instanceof FindInfomationFragment) {
            FirebaseStatisticManager.onFirebaseEvent("view_discovery_page");
        }
    }

    @Override // p٠٦٤.InterfaceC٢٧٢٩
    public final void mo٨٩٦٤(String str) {
        Intrinsics.checkNotNullParameter(str, "downloadUrl");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        startActivity(intent);
        finish();
    }

    public final void m٥٨٣١() {
        String stringExtra;
        Intrinsics.checkNotNullParameter(this, "context");
        if (ऐसधर.ञड़ख़ॡ > 0 && AvRoomDataManager.get().isValidRoomType(ऐसधर.ॺलऎऑ)) {
            LogUtil.i("SchemeDelegate", "skipScheme --> roomUid");
            यईमज.ओथऱछ.छबऩआ(this, ऐसधर.ञड़ख़ॡ, ऐसधर.ॺलऎऑ, 0, 120);
            ऐसधर.ञड़ख़ॡ = 0L;
            ऐसधर.ॺलऎऑ = 0;
        }
        Intent intent = getIntent();
        if (intent.hasExtra("com.netease.nim.EXTRA.NOTIFY_CONTENT")) {
            IMMessage serializableExtra = intent.getSerializableExtra("com.netease.nim.EXTRA.NOTIFY_CONTENT");
            if (serializableExtra == null) {
                return;
            }
            SessionTypeEnum sessionType = serializableExtra.getSessionType();
            int i = sessionType == null ? -1 : AbstractC٢٦٤٢.f١٠٣٣٠[sessionType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                NimUIKit.startTeamSession(this, serializableExtra.getSessionId(), (IMMessage) null);
                return;
            } else {
                String sessionId = serializableExtra.getSessionId();
                if (String.valueOf(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid()).equals(sessionId)) {
                    return;
                }
                NimUIKit.startP2PSession(this, sessionId, (IMMessage) null);
                return;
            }
        }
        if (intent.hasExtra("APP_QUIT")) {
            IMNetEaseManager.get().exitRoom((ओथऱछ) null);
            onLogout();
            return;
        }
        if (intent.hasExtra("EXTRA_JUMP_P2P")) {
            Intent parcelableExtra = intent.getParcelableExtra("data");
            if (parcelableExtra == null || (stringExtra = parcelableExtra.getStringExtra("account")) == null || String.valueOf(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid()).equals(stringExtra)) {
                return;
            }
            NimUIKit.startP2PSession(this, stringExtra, (IMMessage) null);
            return;
        }
        if (!intent.hasExtra("url") || !intent.hasExtra("type")) {
            if (intent.hasExtra("index")) {
                ((ActivityMainBinding) this.f٦٢٣٧.getValue()).mainTabLayout.m٦٥٦٤(intent.getIntExtra("index", 0));
                return;
            }
            return;
        }
        LogUtil.d(((com.tongdaxing.erban.libcommon.base.ओथऱछ) this).TAG, "hasExtra url " + intent.hasExtra("url"));
        if (!this.f٦٢٣٨ && intent.hasExtra("url") && intent.hasExtra("type")) {
            this.f٦٢٣٨ = true;
            int intExtra = intent.getIntExtra("type", 0);
            String stringExtra2 = intent.getStringExtra("url");
            if (intExtra == 2) {
                यईमज.ओथऱछ.छबऩआ(this, JavaUtil.str2long(stringExtra2), 3, 0, 120);
            } else {
                if (intExtra != 3) {
                    return;
                }
                Intent intent2 = new Intent(this, CommonWebViewActivity.class);
                intent2.putExtra("url", stringExtra2);
                startActivity(intent2);
            }
        }
    }

    public final void onRoomExit() {
    }

    @Override // p٠٣٧.AbstractC٢٦٤٣, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}