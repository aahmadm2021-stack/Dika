package com.dika.mobile.room.dialog.audioPk;

import com.dika.mobile.R;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.blankj.utilcode.util.C١٣٠٧;
import com.dika.mobile.base.fragment.AbstractC١٤٥١;
import com.dika.mobile.room.avroom.dialog.game.CountDownTimerC١٤٦٩;
import com.dika.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment;
import com.dika.mobile.room.model.C١٦٢٥;
import com.dika.mobile.room.presenter.audioPk.AudioPkPresenter;
import com.tencent.bugly.proguard.ङऎअइ;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.base.षग़य़ख;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.erban.libcommon.glide.रझॵऋ;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.jvm.internal.दॾउऑ;
import kotlin.reflect.ऴइवम;
import p٠٦٦.InterfaceC٢٧٤٦;
import p٢١٧.C٣٥٣٠;
import p٣٠٢.C٤٠١١;
import p٣٠٢.C٤٠١٨;

@CreatePresenter(AudioPkPresenter.class)
@Metadata
public final class AudioPkMatchWaitingDialog extends AbstractC١٤٥١<InterfaceC٢٧٤٦, AudioPkPresenter> implements InterfaceC٢٧٤٦ {

    public static final /* synthetic */ ऴइवम[] f٥٦٩١;

    public static final C٣٥٣٠ f٥٦٩٢;

    public int f٥٦٩٤;

    public long f٥٦٩٥;

    public CountDownTimer f٥٦٩٦;

    public final ङऎअइ f٥٦٩٣ = new ङऎअइ(new C٤٠١٨(this, 4));

    public final थछबॼ f٥٦٩٧ = new थछबॼ();

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(AudioPkMatchWaitingDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogAudioPkWaitingMatchBinding;", 0);
        दॾउऑ r2 = छऎएध.ओथऱछ;
        r2.getClass();
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(AudioPkMatchWaitingDialog.class, "_delegate", "get_delegate()Lcom/dika/mobile/room/dialog/audioPk/AudioPkDelegate;", 0);
        r2.getClass();
        f٥٦٩١ = new ऴइवम[]{propertyReference1Impl, mutablePropertyReference1Impl};
        f٥٦٩٢ = new C٣٥٣٠();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
        super/*androidx.fragment.app.ऴइवम*/.onDismiss(dialogInterface);
        CountDownTimer countDownTimer = this.f٥٦٩٦;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f٥٦٩٦ = null;
    }

    @Override // p٠٦٦.InterfaceC٢٧٤٦
    public final void mo٩٠٠١() {
        FirebaseStatisticManager.onFirebaseEvent("voice_pk_click_pick_success");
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

    @Override // p٠٦٦.InterfaceC٢٧٤٦
    public final void mo٩٠٠٥(int i, String str) throws IllegalStateException {
        if (i == 20470) {
            AudioRoomDetailFragment audioRoomDetailFragment = (AudioRoomDetailFragment) this.f٥٦٩٧.ओथऱछ(this, f٥٦٩١[1]);
            if (audioRoomDetailFragment != null) {
                C٤٠١١.f١٣٩٩٨.getClass();
                C٤٠١١ r0 = new C٤٠١١();
                Bundle bundle = new Bundle();
                bundle.putInt("fail_type", -1);
                r0.setArguments(bundle);
                r0.f١٤٠٠١.षग़य़ख(r0, C٤٠١١.f١٣٩٩٩[1], audioRoomDetailFragment);
                audioRoomDetailFragment.showDialogFragment(r0);
            }
        } else {
            C١٣٠٧.m٣٥٤١(str, new Object[0]);
        }
        dismiss();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.d4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٣(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        final AudioPkPresenter audioPkPresenter = (AudioPkPresenter) ((षग़य़ख) this).ॿशऔठ.ओथऱछ();
        String strValueOf = String.valueOf(this.f٥٦٩٥);
        String strValueOf2 = String.valueOf(this.f٥٦٩٤);
        audioPkPresenter.getClass();
        Intrinsics.checkNotNullParameter(strValueOf, "roomId");
        Intrinsics.checkNotNullParameter(strValueOf2, "otherRoomId");
        C١٦٢٥ r3 = audioPkPresenter.m٥٦١٧();
        HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.dika.mobile.room.presenter.audioPk.AudioPkPresenter$audioPkPickMatching$1
            public final void onFailure(int i, String str) {
                AbstractC٠٩٨٦.m٢٩١٧(i, "onFailure code=", ", msg=", str, "AudioPkPresenter");
                InterfaceC٢٧٤٦ r0 = (InterfaceC٢٧٤٦) audioPkPresenter.getMvpView();
                if (r0 != null) {
                    r0.mo٩٠٠٥(i, str);
                }
            }

            public final void onSuccess(String str, Object obj) {
                InterfaceC٢٧٤٦ r1 = (InterfaceC٢٧٤٦) audioPkPresenter.getMvpView();
                if (r1 != null) {
                    r1.mo٩٠٠١();
                }
            }
        };
        r3.getClass();
        Intrinsics.checkNotNullParameter(strValueOf, "roomId");
        Intrinsics.checkNotNullParameter(strValueOf2, "otherRoomId");
        Map defaultParams = r3.getDefaultParams();
        defaultParams.put("roomId", strValueOf);
        defaultParams.put("otherRoomId", strValueOf2);
        r3.postRequest(UriProvider.audioPkPickMatching(), defaultParams, httpRequestCallBack);
        ऴइवम[] r6 = f٥٦٩١;
        ऴइवम r0 = r6[0];
        ङऎअइ r1 = this.f٥٦٩٣;
        r1.ॿऋओह(this, r0).nick1.setText(AvRoomDataManager.get().getOwnerMember().getNick());
        रझॵऋ.ईॽॺड(r1.ॿऋओह(this, r6[0]).avatar1, AvRoomDataManager.get().getOwnerMember().getAvatar(), 0, 0, 12);
        this.f٥٦٩٦ = new CountDownTimerC١٤٦٩(this, 8).start();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٥(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "arguments");
        FirebaseStatisticManager.onFirebaseEvent("voice_pk_click_pick");
        this.f٥٦٩٤ = bundle.getInt("match_other_room_id", 0);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        long roomId = roomInfo != null ? roomInfo.getRoomId() : 0L;
        this.f٥٦٩٥ = roomId;
        if (this.f٥٦٩٤ <= 0 || roomId <= 0) {
            dismiss();
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final boolean mo٦١٥٦() {
        return true;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦١٥٨() {
        return 80;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٧() {
    }
}