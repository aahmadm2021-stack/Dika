package com.dika.mobile.ui.launch.activity;

import android.content.Intent;
import com.juxiao.library_utils.log.LogUtil;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nimlib.abtest.ईॽॺड;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.tongdaxing.erban.databinding.LayoutTransparentBinding;
import com.tongdaxing.xchat_core.base.BaseMvvmActivity;
import com.tongdaxing.xchat_core.bean.im.CustomAttachment;
import com.tongdaxing.xchat_core.bean.im.OpenRoomNotiAttachment;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.ऴइवम;
import p٠١٨.AbstractC٢٤٤٠;

@Metadata
public final class NimMiddleProcessActivity extends BaseMvvmActivity<LayoutTransparentBinding> {
    @Override // com.tongdaxing.xchat_core.base.BaseMvvmActivity
    public final Class getBindingClass() {
        return LayoutTransparentBinding.class;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021  */
    @Override // com.tongdaxing.xchat_core.base.BaseMvvmActivity
    public final void initiate() {
        Intent intent = getIntent();
        OpenRoomNotiAttachment openRoomNotiAttachment = null;
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("com.netease.nim.EXTRA.NOTIFY_CONTENT") : null;
        List list = ऴइवम.इॡॵग(serializableExtra) ? (List) serializableExtra : null;
        if (list != null && !AbstractC٢٤٤٠.m٨٣٤٨(list)) {
            IMMessage iMMessage = (IMMessage) ईॽॺड.ईॽॺड(1, list);
            if (iMMessage.getMsgType() != MsgTypeEnum.custom) {
                SessionTypeEnum sessionType = iMMessage.getSessionType();
                int i = sessionType == null ? -1 : AbstractC١٦٤٥.f٦٣٦١[sessionType.ordinal()];
                if (i == 1) {
                    NimUIKit.startP2PSession(this, iMMessage.getSessionId());
                } else if (i != 2) {
                    LogUtil.d("NimMiddleProcessActivity", "parseNormalSession >> sessionType : " + iMMessage.getSessionType());
                } else {
                    NimUIKit.startTeamSession(this, iMMessage.getSessionId());
                }
            } else if (iMMessage.getAttachment() != null && (iMMessage.getAttachment() instanceof CustomAttachment)) {
                CustomAttachment attachment = iMMessage.getAttachment();
                Intrinsics.ॺलऎऑ(attachment, "null cannot be cast to non-null type com.tongdaxing.xchat_core.bean.im.CustomAttachment");
                CustomAttachment customAttachment = attachment;
                if (customAttachment.getFirst() == 6) {
                    OpenRoomNotiAttachment openRoomNotiAttachment2 = customAttachment instanceof OpenRoomNotiAttachment ? (OpenRoomNotiAttachment) customAttachment : null;
                    if (openRoomNotiAttachment2 != null) {
                        if (openRoomNotiAttachment2.getUid() > 0 && openRoomNotiAttachment2.getRoomType() > 0) {
                            openRoomNotiAttachment = openRoomNotiAttachment2;
                        }
                        if (openRoomNotiAttachment != null) {
                            यईमज.ओथऱछ.छबऩआ(this, openRoomNotiAttachment.getUid(), openRoomNotiAttachment.getRoomType(), 0, 120);
                        }
                    }
                } else {
                    ईॽॺड.ङऎअइ(customAttachment.getFirst(), "parseCustomAttachment >> first : ", "NimMiddleProcessActivity");
                }
            }
        }
        finish();
    }
}