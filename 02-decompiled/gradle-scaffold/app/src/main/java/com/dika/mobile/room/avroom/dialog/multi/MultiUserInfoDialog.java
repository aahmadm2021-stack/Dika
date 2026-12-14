package com.dika.mobile.room.avroom.dialog.multi;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.dika.mobile.base.fragment.AbstractC١٤٥١;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.hi.dhl.binding.databind.षग़य़ख;
import com.tongdaxing.erban.databinding.LayoutDialogMultiUserInfoBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.erban.libcommon.glide.रझॵऋ;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.jvm.internal.दॾउऑ;
import kotlin.reflect.ऴइवम;
import p١٨٩.InterfaceC٣٣٨٧;
import p٢١١.C٣٥٠٩;
import p٢٦٠.ViewOnClickListenerC٣٧٦٧;
import p٣٣٨.C٤٢٣٥;
import p٣٣٨.InterfaceC٤٢٣٤;

@CreatePresenter(MinePresenter.class)
@Metadata
public final class MultiUserInfoDialog extends AbstractC١٤٥١<InterfaceC٣٣٨٧, MinePresenter> implements InterfaceC٣٣٨٧ {

    public static final /* synthetic */ ऴइवम[] f٤٤٨٢;

    public static final C٣٥٠٩ f٤٤٨٣;

    public IMChatRoomMember f٤٤٨٦;

    public int f٤٤٨٥ = -2;

    public final थछबॼ f٤٤٨٤ = new थछबॼ();

    public final षग़य़ख f٤٤٨٧ = new षग़य़ख(LayoutDialogMultiUserInfoBinding.class, this);

    static {
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(MultiUserInfoDialog.class, "_delegate", "get_delegate()Lcom/dika/mobile/room/avroom/dialog/multi/MultiUserInfoDialogDelegate;", 0);
        दॾउऑ r2 = छऎएध.ओथऱछ;
        r2.getClass();
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(MultiUserInfoDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/LayoutDialogMultiUserInfoBinding;", 0);
        r2.getClass();
        f٤٤٨٢ = new ऴइवम[]{mutablePropertyReference1Impl, propertyReference1Impl};
        f٤٤٨٣ = new C٣٥٠٩();
    }

    public static final InterfaceC٤٢٣٤ m٤٣١٩(MultiUserInfoDialog multiUserInfoDialog) {
        multiUserInfoDialog.getClass();
        return (InterfaceC٤٢٣٤) multiUserInfoDialog.f٤٤٨٤.ओथऱछ(multiUserInfoDialog, f٤٤٨٢[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠١() {
        IMChatRoomMember iMChatRoomMember = this.f٤٤٨٦;
        if (iMChatRoomMember == null) {
            dismiss();
            return;
        }
        m٤٣٢٢().tvNick.setText(iMChatRoomMember.getNick());
        RecycledImageView recycledImageView = m٤٣٢٢().ivAvatar;
        String avatar = iMChatRoomMember.getAvatar();
        iMChatRoomMember.getGender();
        रझॵऋ.इॡॵग(recycledImageView, avatar, true, 100);
        RoomQueueInfo roomQueueMemberInfoByAccount = AvRoomDataManager.get().getRoomQueueMemberInfoByAccount(iMChatRoomMember.getAccount());
        if (roomQueueMemberInfoByAccount != null) {
            if (roomQueueMemberInfoByAccount.mRoomMicInfo == null || roomQueueMemberInfoByAccount.mChatRoomMember == null) {
                roomQueueMemberInfoByAccount = null;
            }
            if (roomQueueMemberInfoByAccount != null) {
                RoomMicInfo roomMicInfo = roomQueueMemberInfoByAccount.mRoomMicInfo;
                m٤٣٢٢().ivMicroState.setImageResource(roomMicInfo.isMicMute() ? R.mipmap.a16 : R.mipmap.a17);
                m٤٣٢٢().tvMicroState.setText(getString(roomMicInfo.isMicMute() ? R.string.no_forbid_mic : R.string.forbid_mic));
                return;
            }
        }
        dismiss();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦١٤٥(Window window) {
        super.mo٦١٤٥(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes != null) {
            attributes.dimAmount = 0.0f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LayoutDialogMultiUserInfoBinding m٤٣٢٢() {
        return this.f٤٤٨٧.ओथऱछ(this, f٤٤٨٢[1]);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.m7;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٣(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٥(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "arguments");
        this.f٤٤٨٦ = bundle.getParcelable("CHAT_MEMBER_INFO");
        this.f٤٤٨٥ = bundle.getInt("MEMBER_MICRO_POS", -2);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٧() {
        m٤٣٢٢().blankClose.setOnClickListener(new ViewOnClickListenerC٣٧٦٧(this, 14));
        m٤٣٢٢().ivAvatar.setOnClickListener(new C٤٢٣٥(this, 0));
        m٤٣٢٢().btnMicroState.setOnClickListener(new C٤٢٣٥(this, 1));
        m٤٣٢٢().btnHangup.setOnClickListener(new C٤٢٣٥(this, 2));
        m٤٣٢٢().btnGift.setOnClickListener(new C٤٢٣٥(this, 3));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final boolean mo٦١٥٦() {
        return true;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦١٥٨() {
        return 80;
    }
}