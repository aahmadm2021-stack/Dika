package com.dika.mobile.room.dialog;

import android.content.Context;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.dika.mobile.ui.web.activity.CommonWebViewActivity;
import com.tongdaxing.xchat_core.bean.relationship.RelationshipShowInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.biunique.IVideoCall;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.im.friend.IIMFriendCore;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.praise.IPraiseCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import com.turingfd.sdk.pri_mini.ऐसधर;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p٠١٥.AbstractC٢٤٢٧;
import p٢٤٢.C٣٦٨٥;
import ॽएऐल.फ़घझओ;

public final /* synthetic */ class C١٦٠١ implements Function1 {

    public final /* synthetic */ int f٥٨١٩;

    public final /* synthetic */ UserInfoDialog f٥٨٢٠;

    public /* synthetic */ C١٦٠١(UserInfoDialog userInfoDialog, int i) {
        this.f٥٨١٩ = i;
        this.f٥٨٢٠ = userInfoDialog;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.ळउॷठ, com.dika.mobile.room.dialog.UserInfoDialog, com.tongdaxing.erban.libcommon.base.षग़य़ख] */
    public final Object invoke(Object obj) {
        String avatar;
        InterfaceC١٦٠٠ r0;
        InterfaceC١٦٠٠ r1;
        IPraiseCore core;
        ?? r5 = this.f٥٨٢٠;
        switch (this.f٥٨١٩) {
            case 0:
                com.tongdaxing.erban.libcommon.ext.ळउॷठ r13 = (com.tongdaxing.erban.libcommon.ext.ळउॷठ) obj;
                C٣٦٨٥ r2 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter(r13, "$this$setThrottleClickListener");
                C١٦٠١ r3 = new C١٦٠١(r5, 22);
                r13.getClass();
                Intrinsics.checkNotNullParameter(r3, "onThrottleClick");
                r13.ॿशऔठ = r3;
                return Unit.ओथऱछ;
            case 1:
                com.tongdaxing.erban.libcommon.ext.ळउॷठ r14 = (com.tongdaxing.erban.libcommon.ext.ळउॷठ) obj;
                C٣٦٨٥ r4 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter(r14, "$this$setThrottleClickListener");
                C١٦٠١ r6 = new C١٦٠١(r5, 16);
                r14.getClass();
                Intrinsics.checkNotNullParameter(r6, "onThrottleClick");
                r14.ॿशऔठ = r6;
                return Unit.ओथऱछ;
            case 2:
                com.opensource.svgaplayer.रझॵऋ r15 = (com.opensource.svgaplayer.रझॵऋ) obj;
                C٣٦٨٥ r7 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter(r15, "$this$load");
                if (UIUtils.isValidContext(r15.ओथऱछ)) {
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(r5.m٥٣٤٧().ivNobleFrame);
                }
                return Unit.ओथऱछ;
            case 3:
                Boolean bool = (Boolean) obj;
                C٣٦٨٥ r8 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter(bool, "it");
                if (!AvRoomDataManager.get().isAudioRoom()) {
                    return फ़घझओ.ओथऱछ(bool);
                }
                RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
                if (roomInfo != null) {
                    return ((MinePresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) r5).ॿशऔठ.ओथऱछ()).m٦٠٧٤(r5.f٥٦٥٩, roomInfo.getRoomId());
                }
                io.reactivex.internal.operators.single.षग़य़ख r16 = फ़घझओ.ओथऱछ(bool);
                Intrinsics.checkNotNullExpressionValue(r16, "just(...)");
                return r16;
            case 4:
                C٣٦٨٥ r9 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter((Boolean) obj, "it");
                UserInfo userInfo = r5.f٥٦٥٣;
                ऴञॡई.ओथऱछ r10 = ((com.tongdaxing.erban.libcommon.base.षग़य़ख) r5).ॿशऔठ;
                if (userInfo != null) {
                    if (!userInfo.isGuildManager()) {
                        userInfo = null;
                    }
                    if (userInfo != null) {
                        return ((MinePresenter) r10.ओथऱछ()).m٦٠٧٢(r5.f٥٦٥٩);
                    }
                }
                return ((MinePresenter) r10.ओथऱछ()).m٦٠٨٣(r5.f٥٦٥٩);
            case 5:
                com.tongdaxing.erban.libcommon.ext.ळउॷठ r17 = (com.tongdaxing.erban.libcommon.ext.ळउॷठ) obj;
                C٣٦٨٥ r11 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter(r17, "$this$setThrottleClickListener");
                C١٦٠١ r12 = new C١٦٠١(r5, 14);
                r17.getClass();
                Intrinsics.checkNotNullParameter(r12, "onThrottleClick");
                r17.ॿशऔठ = r12;
                return Unit.ओथऱछ;
            case 6:
                C٣٦٨٥ r18 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter((Boolean) obj, "it");
                return ((MinePresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) r5).ॿशऔठ.ओथऱछ()).m٦٠٦٨(r5.f٥٦٥٩);
            case 7:
                C٣٦٨٥ r19 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter((Boolean) obj, "it");
                return ((MinePresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) r5).ॿशऔठ.ओथऱछ()).m٦٠٩٧(r5.f٥٦٥٩, true);
            case 8:
                C٣٦٨٥ r20 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter((Boolean) obj, "it");
                return ((MinePresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) r5).ॿशऔठ.ओथऱछ()).m٦٠٩١(r5.f٥٦٥٩);
            case 9:
                com.tongdaxing.erban.libcommon.ext.ळउॷठ r110 = (com.tongdaxing.erban.libcommon.ext.ळउॷठ) obj;
                C٣٦٨٥ r21 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter(r110, "$this$setThrottleClickListener");
                C١٦٠١ r22 = new C١٦٠١(r5, 11);
                r110.getClass();
                Intrinsics.checkNotNullParameter(r22, "onThrottleClick");
                r110.ॿशऔठ = r22;
                return Unit.ओथऱछ;
            case 10:
                com.opensource.svgaplayer.रझॵऋ r111 = (com.opensource.svgaplayer.रझॵऋ) obj;
                C٣٦٨٥ r23 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter(r111, "$this$load");
                if (UIUtils.isValidContext(r111.ओथऱछ)) {
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(r5.m٥٣٤٧().ivNobleFrame);
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(r5.m٥٣٤٧().ivFrame, 0);
                }
                return Unit.ओथऱछ;
            case 11:
                UserInfo userInfo2 = r5.f٥٦٥٣;
                if (userInfo2 != null && userInfo2.isBlock()) {
                    return Unit.ओथऱछ;
                }
                IVideoCall core2 = CoreManager.getCore(IVideoCall.class);
                if (core2 != null) {
                    core2.startCall(r5.f٥٦٥٩);
                }
                FirebaseStatisticManager.onFirebaseEvent("click_apply_video_call_2");
                r5.dismiss();
                return Unit.ओथऱछ;
            case 12:
                UserInfo userInfo3 = r5.f٥٦٥٣;
                if (userInfo3 != null && userInfo3.isBlock()) {
                    return Unit.ओथऱछ;
                }
                InterfaceC١٦٠٠ r112 = r5.m٥٣٤٥();
                if (r112 != null) {
                    long j = r5.f٥٦٥٩;
                    UserInfo userInfo4 = r5.f٥٦٥٣;
                    if (userInfo4 == null || (avatar = userInfo4.getAvatar()) == null) {
                        avatar = "";
                    }
                    r112.mo١٠٧٤٠(j, avatar);
                }
                r5.dismiss();
                return Unit.ओथऱछ;
            case 13:
                C٣٦٨٥ r113 = UserInfoDialog.f٥٦٥٢;
                r5.dismiss();
                return Unit.ओथऱछ;
            case 14:
                UserInfo userInfo5 = r5.f٥٦٥٣;
                if (userInfo5 != null && userInfo5.isBlock()) {
                    return Unit.ओथऱछ;
                }
                UserInfo userInfo6 = r5.f٥٦٥٣;
                if (userInfo6 != null && (r0 = r5.m٥٣٤٥()) != null) {
                    long j2 = r5.f٥٦٥٩;
                    String nick = userInfo6.getNick();
                    Intrinsics.checkNotNullExpressionValue(nick, "getNick(...)");
                    r0.mo١٠٧٣٦(j2, nick);
                }
                r5.dismiss();
                return Unit.ओथऱछ;
            case 15:
                UserInfo userInfo7 = r5.f٥٦٥٣;
                if (userInfo7 != null && userInfo7.isBlock()) {
                    return Unit.ओथऱछ;
                }
                UserInfo userInfo8 = r5.f٥٦٥٣;
                if (userInfo8 != null && (r1 = r5.m٥٣٤٥()) != null) {
                    r1.mo١٠٦٨٣(userInfo8);
                }
                r5.dismiss();
                return Unit.ओथऱछ;
            case 16:
                UserInfo userInfo9 = r5.f٥٦٥٣;
                if (userInfo9 != null && userInfo9.isBlock()) {
                    return Unit.ओथऱछ;
                }
                int i = CommonWebViewActivity.f٦٩٧٤;
                Context context = r5.f٤١٩٣;
                Intrinsics.checkNotNullExpressionValue(context, "mContext");
                AbstractC٢٤٢٧.m٨٢٤٢(context, BaseUrl.getGuildRankUrl());
                return Unit.ओथऱछ;
            case 17:
                C٣٦٨٥ r114 = UserInfoDialog.f٥٦٥٢;
                r5.dismiss();
                return Unit.ओथऱछ;
            case 18:
                com.tongdaxing.erban.libcommon.ext.ळउॷठ r115 = (com.tongdaxing.erban.libcommon.ext.ळउॷठ) obj;
                C٣٦٨٥ r24 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter(r115, "$this$setThrottleClickListener");
                C١٦٠١ r25 = new C١٦٠١(r5, 21);
                r115.getClass();
                Intrinsics.checkNotNullParameter(r25, "onThrottleClick");
                r115.ॿशऔठ = r25;
                return Unit.ओथऱछ;
            case 19:
                C٣٦٨٥ r116 = UserInfoDialog.f٥٦٥٢;
                ऐसधर.यॿळप(r5.f٤١٩٣, r5.f٥٦٥٩);
                r5.dismiss();
                return Unit.ओथऱछ;
            case 20:
                UserInfo userInfo10 = r5.f٥٦٥٣;
                if (userInfo10 != null && (core = CoreManager.getCore(IPraiseCore.class)) != null) {
                    if (r5.f٥٦٥٧) {
                        core.cancelPraise(String.valueOf(userInfo10.getUid()), true);
                    } else {
                        core.praise(String.valueOf(userInfo10.getUid()));
                    }
                }
                return Unit.ओथऱछ;
            case 21:
                UserInfo userInfo11 = r5.f٥٦٥٣;
                if (userInfo11 != null && userInfo11.isBlock()) {
                    return Unit.ओथऱछ;
                }
                if (r5.f٥٦٦٠) {
                    ऐसधर.यॿळप(r5.f٤١٩٣, r5.f٥٦٥٩);
                    r5.dismiss();
                } else {
                    ऴञॡई.ओथऱछ r117 = ((com.tongdaxing.erban.libcommon.base.षग़य़ख) r5).ॿशऔठ;
                    MinePresenter minePresenter = (MinePresenter) r117.ओथऱछ();
                    Context context2 = r5.getContext();
                    MinePresenter minePresenter2 = (MinePresenter) r117.ओथऱछ();
                    long j3 = r5.f٥٦٥٩;
                    minePresenter2.getClass();
                    minePresenter.m٦٠٨٤(context2, CoreManager.getCore(IIMFriendCore.class).isMyFriend(String.valueOf(j3)), r5.f٥٦٥٩, true);
                }
                return Unit.ओथऱछ;
            case 22:
                RelationshipShowInfo relationshipShowInfo = r5.f٥٦٦٣;
                if (relationshipShowInfo != null) {
                    ऐसधर.यॿळप(r5.f٤١٩٣, relationshipShowInfo.getRecUid());
                }
                r5.dismiss();
                return Unit.ओथऱछ;
            case 23:
                com.tongdaxing.erban.libcommon.ext.ळउॷठ r118 = (com.tongdaxing.erban.libcommon.ext.ळउॷठ) obj;
                C٣٦٨٥ r26 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter(r118, "$this$setThrottleClickListener");
                C١٦٠١ r27 = new C١٦٠١(r5, 15);
                r118.getClass();
                Intrinsics.checkNotNullParameter(r27, "onThrottleClick");
                r118.ॿशऔठ = r27;
                return Unit.ओथऱछ;
            case 24:
                com.tongdaxing.erban.libcommon.ext.ळउॷठ r119 = (com.tongdaxing.erban.libcommon.ext.ळउॷठ) obj;
                C٣٦٨٥ r28 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter(r119, "$this$setThrottleClickListener");
                C١٦٠١ r29 = new C١٦٠١(r5, 20);
                r119.getClass();
                Intrinsics.checkNotNullParameter(r29, "onThrottleClick");
                r119.ॿशऔठ = r29;
                return Unit.ओथऱछ;
            case 25:
                com.tongdaxing.erban.libcommon.ext.ळउॷठ r120 = (com.tongdaxing.erban.libcommon.ext.ळउॷठ) obj;
                C٣٦٨٥ r30 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter(r120, "$this$setThrottleClickListener");
                C١٦٠١ r31 = new C١٦٠١(r5, 12);
                r120.getClass();
                Intrinsics.checkNotNullParameter(r31, "onThrottleClick");
                r120.ॿशऔठ = r31;
                return Unit.ओथऱछ;
            case 26:
                com.tongdaxing.erban.libcommon.ext.ळउॷठ r121 = (com.tongdaxing.erban.libcommon.ext.ळउॷठ) obj;
                C٣٦٨٥ r32 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter(r121, "$this$setThrottleClickListener");
                C١٦٠١ r33 = new C١٦٠١(r5, 13);
                r121.getClass();
                Intrinsics.checkNotNullParameter(r33, "onThrottleClick");
                r121.ॿशऔठ = r33;
                return Unit.ओथऱछ;
            case 27:
                com.tongdaxing.erban.libcommon.ext.ळउॷठ r122 = (com.tongdaxing.erban.libcommon.ext.ळउॷठ) obj;
                C٣٦٨٥ r34 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter(r122, "$this$setThrottleClickListener");
                C١٦٠١ r35 = new C١٦٠١(r5, 17);
                r122.getClass();
                Intrinsics.checkNotNullParameter(r35, "onThrottleClick");
                r122.ॿशऔठ = r35;
                return Unit.ओथऱछ;
            default:
                com.tongdaxing.erban.libcommon.ext.ळउॷठ r123 = (com.tongdaxing.erban.libcommon.ext.ळउॷठ) obj;
                C٣٦٨٥ r36 = UserInfoDialog.f٥٦٥٢;
                Intrinsics.checkNotNullParameter(r123, "$this$setThrottleClickListener");
                C١٦٠١ r37 = new C١٦٠١(r5, 19);
                r123.getClass();
                Intrinsics.checkNotNullParameter(r37, "onThrottleClick");
                r123.ॿशऔठ = r37;
                return Unit.ओथऱछ;
        }
    }
}