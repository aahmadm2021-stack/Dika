package com.dika.mobile.room.dialog;

import com.dika.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC٠٦٠٧;
import androidx.fragment.app.C٠٦١١;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥;
import com.dika.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nim.uikit.presenter.IPersonalChatView;
import com.netease.nim.uikit.presenter.PersonalChatPresenter;
import com.netease.nim.uikit.router.Router;
import com.netease.nim.uikit.session.SessionCustomization;
import com.netease.nim.uikit.session.actions.ImageAction;
import com.netease.nim.uikit.session.actions.SendGiftAction;
import com.netease.nim.uikit.session.activity.PersonalChatDelegate;
import com.netease.nim.uikit.session.fragment.MessageFragment;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.ActivityRoomChatBinding;
import com.tongdaxing.erban.databinding.FragmentPrivateChatBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.widget.NickNameView;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.gift.IGiftCoreClient;
import com.tongdaxing.xchat_core.bean.im.AgencyInviteAttachment;
import com.tongdaxing.xchat_core.bean.user.LaborInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_core.nim.bean.NimAttentionInfo;
import com.tongdaxing.xchat_core.nim.uinfo.RobotChecker;
import com.tongdaxing.xchat_core.nim.uinfo.UserInfoHelper;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@CreatePresenter(PersonalChatPresenter.class)
@Metadata
public final class PersonalChatFragment extends AbstractKeyEventCallbackC١٤٤٥<IPersonalChatView, PersonalChatPresenter> implements IPersonalChatView, PersonalChatDelegate {

    public IMMessage f٥٦٣٦;

    public FragmentPrivateChatBinding f٥٦٣٧;

    public long f٥٦٣٨;

    public LaborInfo f٥٦٣٩;

    public MessageFragment f٥٦٤٠;

    public String f٥٦٤١ = "";

    public UserInfo f٥٦٤٢;

    public SessionCustomization f٥٦٤٣;

    public final void checkUserOperationResult(boolean z, String str) {
        MessageFragment messageFragment = this.f٥٦٤٠;
        if (messageFragment != null) {
            messageFragment.setDisableSend(z, str);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentPrivateChatBinding fragmentPrivateChatBindingInflate = FragmentPrivateChatBinding.inflate(layoutInflater, viewGroup, false);
        this.f٥٦٣٧ = fragmentPrivateChatBindingInflate;
        View root = fragmentPrivateChatBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.h1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final void initiate() throws IllegalStateException, IllegalArgumentException {
        this.f٥٦٣٨ = ((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid();
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new ImageAction());
        arrayList.add(new SendGiftAction());
        SessionCustomization sessionCustomization = new SessionCustomization();
        sessionCustomization.actions = arrayList;
        sessionCustomization.withSticker = true;
        this.f٥٦٤٣ = sessionCustomization;
        arguments.putSerializable("customization", sessionCustomization);
        SessionTypeEnum sessionTypeEnum = SessionTypeEnum.P2P;
        arguments.putSerializable("type", sessionTypeEnum);
        MessageFragment messageFragment = new MessageFragment();
        messageFragment.setArguments(arguments);
        messageFragment.setContainerId(R.id.vv);
        this.f٥٦٤٠ = messageFragment;
        AbstractC٠٦٠٧ childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        C٠٦١١ r4 = new C٠٦١١(childFragmentManager);
        Intrinsics.checkNotNullExpressionValue(r4, "beginTransaction(...)");
        MessageFragment messageFragment2 = this.f٥٦٤٠;
        Intrinsics.ञड़ख़ॡ(messageFragment2);
        r4.m٢٠٤٨(R.id.vv, messageFragment2, null);
        r4.m٢٠٤١(true);
        RoomPersonalChatDialog roomPersonalChatDialog = this.mContext;
        RoomPersonalChatDialog roomPersonalChatDialog2 = roomPersonalChatDialog instanceof RoomPersonalChatDialog ? roomPersonalChatDialog : null;
        if (roomPersonalChatDialog2 != null) {
            String str = this.f٥٦٤١;
            Intrinsics.checkNotNullParameter(str, "id");
            ActivityRoomChatBinding activityRoomChatBinding = roomPersonalChatDialog2.f٤٣١٧;
            if (activityRoomChatBinding == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            NickNameView nickNameView = activityRoomChatBinding.nickName;
            nickNameView.setText(UserInfoHelper.getUserTitleName(str, sessionTypeEnum));
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ऍरछय(nickNameView, RobotChecker.isRobotUid(str) ? (Drawable) roomPersonalChatDialog2.f٤٣١٨.getValue() : null);
            nickNameView.setVipGrade(0);
            nickNameView.setVisibility(0);
            ActivityRoomChatBinding activityRoomChatBinding2 = roomPersonalChatDialog2.f٤٣١٧;
            if (activityRoomChatBinding2 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(activityRoomChatBinding2.toolbar);
            ActivityRoomChatBinding activityRoomChatBinding3 = roomPersonalChatDialog2.f٤٣١٧;
            if (activityRoomChatBinding3 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(activityRoomChatBinding3.btnBack);
        }
        if (!RobotChecker.isRobotUid(this.f٥٦٤١)) {
            getMvpPresenter().checkAttentionByUid(this.f٥٦٤١);
        }
        NimUIKit.INSTANCE.set_delegate(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (i == 10002 && i2 == -1 && intent != null) {
            String stringExtra = intent.getStringExtra("phoneNumber");
            if (stringExtra == null) {
                stringExtra = "";
            }
            String str = stringExtra;
            int intExtra = intent.getIntExtra("tagId", 0);
            IMMessage iMMessage = this.f٥٦٣٦;
            if (iMMessage != null) {
                AgencyInviteAttachment attachment = iMMessage.getAttachment();
                Intrinsics.ॺलऎऑ(attachment, "null cannot be cast to non-null type com.tongdaxing.xchat_core.bean.im.AgencyInviteAttachment");
                AgencyInviteAttachment agencyInviteAttachment = attachment;
                PersonalChatPresenter mvpPresenter = getMvpPresenter();
                if (mvpPresenter != null) {
                    mvpPresenter.joinAgency(agencyInviteAttachment.getLaborUnionId(), str, intExtra, iMMessage);
                }
            }
        }
        super.onActivityResult(i, i2, intent);
        MessageFragment messageFragment = this.f٥٦٤٠;
        if (messageFragment != null) {
            messageFragment.onActivityResult(i, i2, intent);
        }
        SessionCustomization sessionCustomization = this.f٥٦٤٣;
        if (sessionCustomization != null) {
            sessionCustomization.onActivityResult(getActivity(), i, i2, intent);
        }
    }

    public final void onGetAttentionByUidState(NimAttentionInfo nimAttentionInfo) {
        Intrinsics.checkNotNullParameter(nimAttentionInfo, "attentionInfo");
        if (nimAttentionInfo.isLike()) {
            FragmentPrivateChatBinding fragmentPrivateChatBinding = this.f٥٦٣٧;
            if (fragmentPrivateChatBinding == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            fragmentPrivateChatBinding.groupAttention.setVisibility(8);
            FragmentPrivateChatBinding fragmentPrivateChatBinding2 = this.f٥٦٣٧;
            if (fragmentPrivateChatBinding2 != null) {
                SVGAExtKt.release$default(fragmentPrivateChatBinding2.svgaWave, false, 1, (Object) null);
                return;
            } else {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
        }
        FragmentPrivateChatBinding fragmentPrivateChatBinding3 = this.f٥٦٣٧;
        if (fragmentPrivateChatBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        fragmentPrivateChatBinding3.groupAttention.setVisibility(0);
        if (nimAttentionInfo.isOnline()) {
            FragmentPrivateChatBinding fragmentPrivateChatBinding4 = this.f٥٦٣٧;
            if (fragmentPrivateChatBinding4 != null) {
                SVGAImageView.ईॽॺड(fragmentPrivateChatBinding4.svgaWave, "onlineState/microredwave.svga", (com.opensource.svgaplayer.ॺलऎऑ) null, (Function1) null, (Function1) null, 14);
                return;
            } else {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
        }
        FragmentPrivateChatBinding fragmentPrivateChatBinding5 = this.f٥٦٣٧;
        if (fragmentPrivateChatBinding5 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        SVGAImageView sVGAImageView = fragmentPrivateChatBinding5.svgaWave;
        SVGAImageView sVGAImageView2 = sVGAImageView.ॿशऔठ ? sVGAImageView : null;
        if (sVGAImageView2 != null) {
            sVGAImageView2.ङछॿश();
            sVGAImageView2.ऍरछय();
        }
    }

    public final void onGetLaborInfoSuccess(LaborInfo laborInfo) {
        this.f٥٦٣٩ = laborInfo;
        IMMessage iMMessage = this.f٥٦٣٦;
        if (iMMessage != null) {
            AgencyInviteAttachment attachment = iMMessage.getAttachment();
            Intrinsics.ॺलऎऑ(attachment, "null cannot be cast to non-null type com.tongdaxing.xchat_core.bean.im.AgencyInviteAttachment");
            long laborUnionId = attachment.getLaborUnionId();
            LaborInfo laborInfo2 = this.f٥٦٣٩;
            long id = laborInfo2 != null ? laborInfo2.getId() : 0L;
            if (id > 0) {
                if (id == laborUnionId) {
                    getMvpPresenter().updateIMMessage(iMMessage, 1);
                    return;
                }
                LaborInfo laborInfo3 = this.f٥٦٣٩;
                if (laborInfo3 == null || laborInfo3.getStatus() != 4) {
                    getMvpPresenter().updateIMMessage(iMMessage, 3);
                } else {
                    getMvpPresenter().updateIMMessage(iMMessage, 2);
                }
            }
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        String string;
        String str = "";
        if (bundle != null && (string = bundle.getString("account", "")) != null) {
            str = string;
        }
        this.f٥٦٤١ = str;
    }

    public final void onPraiseByUidResult() {
        FragmentPrivateChatBinding fragmentPrivateChatBinding = this.f٥٦٣٧;
        if (fragmentPrivateChatBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        fragmentPrivateChatBinding.groupAttention.setVisibility(8);
        FragmentPrivateChatBinding fragmentPrivateChatBinding2 = this.f٥٦٣٧;
        if (fragmentPrivateChatBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        SVGAImageView sVGAImageView = fragmentPrivateChatBinding2.svgaWave;
        sVGAImageView.ङछॿश();
        sVGAImageView.ञड़ख़ॡ();
        getMvpPresenter().checkUserOperation(this.f٥٦٤١);
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (userInfo != null && userInfo.getUid() == this.f٥٦٣٨) {
            this.f٥٦٤٢ = userInfo;
            m٥٣٢٨();
        }
    }

    public final void onResume() {
        super.onResume();
        getMvpPresenter().checkUserOperation(this.f٥٦٤١);
        if (this.f٥٦٤٢ != null) {
            m٥٣٢٨();
            return;
        }
        UserInfo cacheUserInfoByUid = CoreManager.getCore(IUserCore.class).getCacheUserInfoByUid(this.f٥٦٣٨);
        this.f٥٦٤٢ = cacheUserInfoByUid;
        if (cacheUserInfoByUid == null) {
            CoreManager.getCore(IUserCore.class).requestUserInfo(this.f٥٦٣٨);
        } else {
            m٥٣٢٨();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onSetListener() {
        FragmentPrivateChatBinding fragmentPrivateChatBinding = this.f٥٦٣٧;
        if (fragmentPrivateChatBinding != null) {
            fragmentPrivateChatBinding.tvAttention.setOnClickListener(new ViewOnClickListenerC١٦٠٩(this, 0));
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @CoreEvent(coreClientClass = IGiftCoreClient.class)
    public final void onShowGiftSelector(Integer num) {
        Long l;
        String str = this.f٥٦٤١;
        long jLongValue = (str == null || (l = StringsKt.ॵडवऎ(str)) == null) ? 0L : l.longValue();
        if (jLongValue > 0) {
            Context context = this.mContext;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            Router.startSendGiftActivity(context, jLongValue, num != null ? num.intValue() : -1);
        }
    }

    public final void personalChatDelegateCLickTranslate(IMMessage iMMessage, String str) {
        Intrinsics.checkNotNullParameter(iMMessage, "message");
        Intrinsics.checkNotNullParameter(str, "content");
        getMvpPresenter().getGoogleTranslate(iMMessage, str);
    }

    public final void personalChatDelegateCheckSendImage(int i) {
        getMvpPresenter().checkMessageImagePermission(i, this.f٥٦٤١);
    }

    public final void personalChatDelegateEnterAgency(long j) {
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        Router.startCommonWebViewActivity(context, BaseUrl.getAnchorAuthenticationUrl());
    }

    public final void personalChatDelegateInputPanel(View view, String str) {
        getMvpPresenter().getCheckBlacklist(view, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void personalChatDelegateInviteAgencySelected(long j, String str, IMMessage iMMessage) {
        Intrinsics.checkNotNullParameter(str, "laborUnionName");
        Intrinsics.checkNotNullParameter(iMMessage, "anchor");
        LaborInfo laborInfo = this.f٥٦٣٩;
        if (laborInfo != null) {
            if (laborInfo.getId() == j) {
                getMvpPresenter().updateIMMessage(iMMessage, 1);
                return;
            } else if (laborInfo.getStatus() == 4) {
                getMvpPresenter().updateIMMessage(iMMessage, 2);
                return;
            } else {
                getMvpPresenter().updateIMMessage(iMMessage, 3);
                return;
            }
        }
        Context activity = getActivity();
        if (activity != null) {
            if (activity.isFinishing() || activity.isDestroyed()) {
                activity = null;
            }
            if (activity != null) {
                this.f٥٦٣٦ = iMMessage;
                Router.startCommonWebViewActivity(activity, BaseUrl.getAnchorAuthenticationJoinAgencyUrl(j, str));
            }
        }
    }

    public final void personalChatDelegateSendGift() {
        Long l;
        String str = this.f٥٦٤١;
        long jLongValue = (str == null || (l = StringsKt.ॵडवऎ(str)) == null) ? 0L : l.longValue();
        if (jLongValue > 0) {
            Context context = this.mContext;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            Router.startSendGiftActivity$default(context, jLongValue, 0, 4, (Object) null);
        }
    }

    public final void personalChatDelegateTextOperation(View view, String str, String str2) {
        getMvpPresenter().checkUserOperation(view, str, str2, "send_text");
    }

    public final void refreshLocalMessageList() {
        MessageFragment messageFragment = this.f٥٦٤٠;
        if (messageFragment != null) {
            messageFragment.refreshMessageList();
        }
    }

    public final void m٥٣٢٨() {
        UserInfo userInfo = this.f٥٦٤٢;
        if (userInfo != null) {
            if (!userInfo.isGuildManager()) {
                userInfo = null;
            }
            if (userInfo != null) {
                getMvpPresenter().getLaborCenterInfo(this.f٥٦٣٨);
                return;
            }
        }
        getMvpPresenter().getLaborCenterAnchorInfo(this.f٥٦٣٨);
    }
}