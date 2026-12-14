package com.dika.mobile.room.dialog.audioPk;

import com.dika.mobile.R;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.CountDownTimer;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤;
import com.dika.mobile.room.avroom.dialog.game.CountDownTimerC١٤٦٩;
import com.dika.mobile.room.presenter.audioPk.AudioPkPresenter;
import com.dika.mobile.ui.widget.PrettyIDView;
import com.tencent.bugly.proguard.ङऎअइ;
import com.tongdaxing.erban.databinding.DialogAudioPkInviteToPkBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.erban.libcommon.glide.रझॵऋ;
import com.tongdaxing.xchat_core.bean.im.AudioPKInviteAttachment;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPKStateEnum;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkHelper;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import kotlin.text.StringsKt;
import p٠٦٦.InterfaceC٢٧٤٦;
import p٣٠٢.C٤٠١٨;
import p٣٠٢.C٤٠٢٠;
import ऱधसर.ओथऱछ;

@CreatePresenter(AudioPkPresenter.class)
@Metadata
public final class AudioPkInvitedUserDialog extends AbstractKeyEventCallbackC١٤٤٤<InterfaceC٢٧٤٦, AudioPkPresenter> implements InterfaceC٢٧٤٦ {

    public static final ओथऱछ f٥٦٨٦;

    public static final /* synthetic */ ऴइवम[] f٥٦٨٧;

    public AudioPKInviteAttachment f٥٦٨٨;

    public final ङऎअइ f٥٦٨٩ = new ङऎअइ(new C٤٠١٨(this, 2));

    public CountDownTimer f٥٦٩٠;

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(AudioPkInvitedUserDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogAudioPkInviteToPkBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٥٦٨٧ = new ऴइवम[]{propertyReference1Impl};
        f٥٦٨٦ = new ओथऱछ();
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final int getRootLayoutId() {
        return R.layout.d0;
    }

    public final void initiate() {
        AudioPKInviteAttachment audioPKInviteAttachment = this.f٥٦٨٨;
        if (audioPKInviteAttachment == null) {
            return;
        }
        DialogAudioPkInviteToPkBinding dialogAudioPkInviteToPkBinding = m٥٣٩٦();
        रझॵऋ.ईॽॺड(dialogAudioPkInviteToPkBinding.imageAvatar, audioPKInviteAttachment.getAvatar(), 0, 0, 12);
        dialogAudioPkInviteToPkBinding.content.setText(audioPKInviteAttachment.getUserNick());
        PrettyIDView prettyIDView = dialogAudioPkInviteToPkBinding.tvId;
        String userNo = audioPKInviteAttachment.getUserNo();
        Intrinsics.checkNotNullExpressionValue(userNo, "getUserNo(...)");
        PrettyIDView.m٦٥٣٩(prettyIDView, StringsKt.ॵडवऎ(userNo), false, null, 14);
        this.f٥٦٩٠ = new CountDownTimerC١٤٦٩(this, audioPKInviteAttachment.countdown, 7).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
        super/*androidx.fragment.app.ऴइवम*/.onDismiss(dialogInterface);
        CountDownTimer countDownTimer = this.f٥٦٩٠;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f٥٦٩٠ = null;
        AudioPkHelper audioPkHelper = AudioPkHelper.INSTANCE;
        if (audioPkHelper.getState() == AudioPKStateEnum.SHOW_ACCEPT_INVITING) {
            audioPkHelper.updateState(AudioPKStateEnum.REFUSE_INVITE);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final void onInitArguments(Bundle bundle) {
        Serializable serializable = bundle != null ? bundle.getSerializable("invite_data") : null;
        this.f٥٦٨٨ = serializable instanceof AudioPKInviteAttachment ? (AudioPKInviteAttachment) serializable : null;
    }

    public final void onSetListener() {
        ॺलऎऑ.दॾउऑ(m٥٣٩٦().textReject, new C٤٠٢٠(this, 0));
        ॺलऎऑ.दॾउऑ(m٥٣٩٦().textAgree, new C٤٠٢٠(this, 1));
    }

    @Override // p٠٦٦.InterfaceC٢٧٤٦
    public final void mo٩٠٠٣(String str) {
        if (str.equals("1")) {
            AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.AGREE_INVITE);
        } else if (str.equals("2")) {
            AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.REFUSE_INVITE);
        }
        dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DialogAudioPkInviteToPkBinding m٥٣٩٦() {
        return this.f٥٦٨٩.ॿऋओह(this, f٥٦٨٧[0]);
    }

    @Override // p٠٦٦.InterfaceC٢٧٤٦
    public final void mo٩٠٠٧(String str) {
        AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.REFUSE_INVITE);
        toast(str);
        dismiss();
    }
}