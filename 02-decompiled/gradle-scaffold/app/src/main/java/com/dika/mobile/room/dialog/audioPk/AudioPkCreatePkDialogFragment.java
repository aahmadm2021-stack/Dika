package com.dika.mobile.room.dialog.audioPk;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.AbstractActivityC٠٦٤٤;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC٠٦٤٧;
import com.blankj.utilcode.util.C١٣٠٧;
import com.dika.mobile.base.fragment.AbstractC١٤٥١;
import com.dika.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment;
import com.dika.mobile.room.dialog.audioPk.AudioPkCreatePkDialogFragment;
import com.dika.mobile.room.dialog.audioPk.AudioPkRankDialog;
import com.dika.mobile.room.model.C١٦٢٥;
import com.dika.mobile.room.presenter.audioPk.AudioPkPresenter;
import com.dika.mobile.ui.web.activity.CommonWebViewActivity;
import com.tencent.bugly.proguard.ङऎअइ;
import com.tongdaxing.erban.databinding.FragmentAudioPkCreatePkDialogBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPKStateEnum;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkHelper;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkHomeInfo;
import com.tongdaxing.xchat_core.bean.room.audioPk.IAudioPkCoreClient;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import io.reactivex.internal.functions.षग़य़ख;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.jvm.internal.दॾउऑ;
import kotlin.reflect.ऴइवम;
import p٠١٥.AbstractC٢٤٢٧;
import p٠٦٦.InterfaceC٢٧٤٦;
import p١٩٦.C٣٤١٨;
import p٢١١.C٣٥٠٨;
import p٣٠٢.C٤٠١٨;
import p٣٠٢.C٤٠٢٢;

@CreatePresenter(AudioPkPresenter.class)
@Metadata
public final class AudioPkCreatePkDialogFragment extends AbstractC١٤٥١<InterfaceC٢٧٤٦, AudioPkPresenter> implements InterfaceC٢٧٤٦ {

    public static final /* synthetic */ ऴइवम[] f٥٦٧٣;

    public static final C٣٥٠٨ f٥٦٧٤;

    public boolean f٥٦٧٥;

    public final ङऎअइ f٥٦٧٦ = new ङऎअइ(new C٤٠١٨(this, 0));

    public final String f٥٦٧٧;

    public final थछबॼ f٥٦٧٨;

    public boolean f٥٦٧٩;

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(AudioPkCreatePkDialogFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentAudioPkCreatePkDialogBinding;", 0);
        दॾउऑ r2 = छऎएध.ओथऱछ;
        r2.getClass();
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(AudioPkCreatePkDialogFragment.class, "_delegate", "get_delegate()Lcom/dika/mobile/room/dialog/audioPk/AudioPkDelegate;", 0);
        r2.getClass();
        f٥٦٧٣ = new ऴइवम[]{propertyReference1Impl, mutablePropertyReference1Impl};
        f٥٦٧٤ = new C٣٥٠٨();
    }

    public AudioPkCreatePkDialogFragment() {
        RoomInfo currentRoomInfo;
        AvRoomDataManager avRoomDataManager = AvRoomDataManager.get();
        this.f٥٦٧٧ = String.valueOf((avRoomDataManager == null || (currentRoomInfo = avRoomDataManager.getCurrentRoomInfo()) == null) ? null : Long.valueOf(currentRoomInfo.getRoomId()));
        this.f٥٦٧٨ = new थछबॼ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CoreEvent(coreClientClass = IAudioPkCoreClient.class)
    public final void onAudioPkMatchSuccess() throws IllegalStateException, IllegalArgumentException {
        dismissAllowingStateLoss();
    }

    @CoreEvent(coreClientClass = IAudioPkCoreClient.class)
    public final void onAudioPkStatusUpdate() {
        m٥٣٧٥();
    }

    @CoreEvent(coreClientClass = IAudioPkCoreClient.class)
    public final void onAudioPkUpdateAutoMatch() {
        m٥٣٧٥();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        addDisposable(IMNetEaseManager.get().getChatRoomEventObservable().ॺलऎऑ(new C٣٤١٨(new C٤٠٢٢(this, 2), 27), षग़य़ख.ॺलऎऑ, षग़य़ख.षग़य़ख));
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CoreEvent(coreClientClass = IAudioPkCoreClient.class)
    public final void onDismissAudioPkDialog() throws IllegalStateException, IllegalArgumentException {
        dismissAllowingStateLoss();
    }

    @Override // p٠٦٦.InterfaceC٢٧٤٦
    public final void mo٩٠٠٠(int i) {
        if (i == 10123) {
            AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.MATCHING);
            m٥٣٧٣();
        } else {
            AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.NONE);
            m٥٣٧٢();
        }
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
    public final void mo٩٠٠٢() {
        FirebaseStatisticManager.onFirebaseEvent("voice_pk_match_start");
        AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.MATCHING);
        m٥٣٧٣();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final FragmentAudioPkCreatePkDialogBinding m٥٣٧١() {
        return this.f٥٦٧٦.ॿऋओह(this, f٥٦٧٣[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٥٣٧٢() {
        m٥٣٧١().tvAutoMatchTip.setText(getString(R.string.audio_room_pk_match_start));
        ॺलऎऑ.ढऒॶख़(m٥٣٧١().imagePkTouzi);
        ॺलऎऑ.ङछॿश(m٥٣٧١().svgaPkTouzi);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٥٣٧٣() {
        m٥٣٧١().tvAutoMatchTip.setText(getString(R.string.audio_room_pk_matching));
        ॺलऎऑ.ङछॿश(m٥٣٧١().imagePkTouzi);
        ॺलऎऑ.ढऒॶख़(m٥٣٧١().svgaPkTouzi);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٠٦٦.InterfaceC٢٧٤٦
    public final void mo٩٠٠٤(AudioPkHomeInfo audioPkHomeInfo) {
        AbstractActivityC٠٦٤٤ activity = getActivity();
        if (activity == null || !activity.isFinishing()) {
            if (audioPkHomeInfo == null) {
                dismiss();
                return;
            }
            Boolean inMatching = audioPkHomeInfo.getInMatching();
            Boolean inPk = audioPkHomeInfo.getInPk();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.ओथऱछ(inMatching, bool) && Intrinsics.ओथऱछ(inPk, bool)) {
                AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.STARTING);
            } else if (Intrinsics.ओथऱछ(inMatching, bool)) {
                AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.MATCHING);
            } else {
                AudioPkHelper audioPkHelper = AudioPkHelper.INSTANCE;
                if (audioPkHelper.isStarting() || audioPkHelper.isMatching()) {
                    audioPkHelper.onEnterRoomSuccessInitState();
                }
            }
            m٥٣٧٥();
            this.f٥٦٧٥ = true;
            if (this.f٥٦٧٩) {
                this.f٥٦٧٩ = false;
                AudioPkHelper audioPkHelper2 = AudioPkHelper.INSTANCE;
                if (audioPkHelper2.isStarting()) {
                    C١٣٠٧.m٣٥٤٢(getString(R.string.audio_room_pk_starting), new Object[0]);
                } else {
                    AudioPKStateEnum state = audioPkHelper2.getState();
                    AudioPKStateEnum audioPKStateEnum = AudioPKStateEnum.START_MATCH;
                    if (state != audioPKStateEnum && !audioPkHelper2.isMatching()) {
                        audioPkHelper2.updateState(audioPKStateEnum);
                        ((AudioPkPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٦١٤(this.f٥٦٧٧);
                    }
                }
            }
            m٥٣٧١().tvNum1.setText(String.valueOf(audioPkHomeInfo.getIntegral()));
            m٥٣٧١().tvNum2.setText(String.valueOf(audioPkHomeInfo.getJoinCount()));
            m٥٣٧١().tvNum3.setText(audioPkHomeInfo.getWinRate() + "%");
            m٥٣٧١().tvMyRank.setText((audioPkHomeInfo.getRank() <= 0 || audioPkHomeInfo.getRank() > 99) ? "99+" : String.valueOf(audioPkHomeInfo.getRank()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٥٣٧٥() {
        AudioPkHelper audioPkHelper = AudioPkHelper.INSTANCE;
        if (audioPkHelper.isStarting()) {
            m٥٣٧١().tvAutoMatchTip.setText(getString(R.string.audio_room_pk_starting));
            ॺलऎऑ.ढऒॶख़(m٥٣٧١().imagePkTouzi);
            ॺलऎऑ.ङछॿश(m٥٣٧١().svgaPkTouzi);
        } else if (audioPkHelper.isMatching()) {
            m٥٣٧٣();
        } else {
            m٥٣٧٢();
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.g5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٣(View view, Bundle bundle) {
        RoomInfo currentRoomInfo;
        Intrinsics.checkNotNullParameter(view, "view");
        if (getActivity() == null) {
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent("voice_pk_home_show");
        m٥٣٧٥();
        AvRoomDataManager avRoomDataManager = AvRoomDataManager.get();
        String strValueOf = String.valueOf((avRoomDataManager == null || (currentRoomInfo = avRoomDataManager.getCurrentRoomInfo()) == null) ? null : Long.valueOf(currentRoomInfo.getRoomId()));
        final AudioPkPresenter audioPkPresenter = (AudioPkPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ();
        audioPkPresenter.getClass();
        Intrinsics.checkNotNullParameter(strValueOf, "roomId");
        C١٦٢٥ r1 = audioPkPresenter.m٥٦١٧();
        HttpRequestCallBack<AudioPkHomeInfo> httpRequestCallBack = new HttpRequestCallBack<AudioPkHomeInfo>() { // from class: com.dika.mobile.room.presenter.audioPk.AudioPkPresenter$getAudioPKHomeData$1
            public final void onFailure(int i, String str) {
                InterfaceC٢٧٤٦ r2 = (InterfaceC٢٧٤٦) audioPkPresenter.getMvpView();
                if (r2 != null) {
                    r2.toast(str);
                }
            }

            public final void onSuccess(String str, Object obj) {
                AudioPkHomeInfo audioPkHomeInfo = (AudioPkHomeInfo) obj;
                InterfaceC٢٧٤٦ r2 = (InterfaceC٢٧٤٦) audioPkPresenter.getMvpView();
                if (r2 != null) {
                    r2.mo٩٠٠٤(audioPkHomeInfo);
                }
            }
        };
        r1.getClass();
        Intrinsics.checkNotNullParameter(strValueOf, "roomId");
        Intrinsics.checkNotNullParameter(httpRequestCallBack, "callBack");
        Map defaultParams = r1.getDefaultParams();
        defaultParams.put("roomId", strValueOf);
        r1.postRequest(UriProvider.getAudioPKHomeData(), defaultParams, httpRequestCallBack);
        final int i = 0;
        m٥٣٧١().spaceView.setOnClickListener(new View.OnClickListener(this) { // from class: ॵओञए.ओथऱछ

            public final /* synthetic */ AudioPkCreatePkDialogFragment f١٤٠٠٨;

            {
                this.f١٤٠٠٨ = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v10, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.room.dialog.audioPk.AudioPkRankDialog, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r4v1, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.base.fragment.ळउॷठ, com.dika.mobile.room.dialog.audioPk.AudioPkCreatePkDialogFragment, java.lang.Object] */
            public final void onClick(View view2) throws IllegalStateException, IllegalArgumentException {
                ?? r4 = this.f١٤٠٠٨;
                switch (i) {
                    case 0:
                        C٣٥٠٨ r0 = AudioPkCreatePkDialogFragment.f٥٦٧٤;
                        r4.dismissAllowingStateLoss();
                        break;
                    case 1:
                        C٣٥٠٨ r2 = AudioPkCreatePkDialogFragment.f٥٦٧٤;
                        int i2 = CommonWebViewActivity.f٦٩٧٤;
                        Context context = r4.f٤١٩٣;
                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                        AbstractC٢٤٢٧.m٨٢٤٢(context, BaseUrl.getAudioPkRuleUrl());
                        FirebaseStatisticManager.onFirebaseEvent("voice_pk_click_rule1");
                        break;
                    case 2:
                        C٣٥٠٨ r3 = AudioPkCreatePkDialogFragment.f٥٦٧٤;
                        r4.dismiss();
                        AudioRoomDetailFragment audioRoomDetailFragment = (AudioRoomDetailFragment) r4.f٥٦٧٨.ओथऱछ((Object) r4, AudioPkCreatePkDialogFragment.f٥٦٧٣[1]);
                        if (audioRoomDetailFragment != 0) {
                            AudioPkRankDialog.f٥٦٩٩.getClass();
                            ?? audioPkRankDialog = new AudioPkRankDialog();
                            audioPkRankDialog.f٥٧٠٣.षग़य़ख((Object) audioPkRankDialog, AudioPkRankDialog.f٥٦٩٨[1], audioRoomDetailFragment);
                            audioRoomDetailFragment.showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) audioPkRankDialog);
                        }
                        break;
                    default:
                        C٣٥٠٨ r5 = AudioPkCreatePkDialogFragment.f٥٦٧٤;
                        r4.dismiss();
                        break;
                }
            }
        });
        final int i2 = 1;
        m٥٣٧١().imagePKRule.setOnClickListener(new View.OnClickListener(this) { // from class: ॵओञए.ओथऱछ

            public final /* synthetic */ AudioPkCreatePkDialogFragment f١٤٠٠٨;

            {
                this.f١٤٠٠٨ = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v10, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.room.dialog.audioPk.AudioPkRankDialog, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r4v1, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.base.fragment.ळउॷठ, com.dika.mobile.room.dialog.audioPk.AudioPkCreatePkDialogFragment, java.lang.Object] */
            public final void onClick(View view2) throws IllegalStateException, IllegalArgumentException {
                ?? r4 = this.f١٤٠٠٨;
                switch (i2) {
                    case 0:
                        C٣٥٠٨ r0 = AudioPkCreatePkDialogFragment.f٥٦٧٤;
                        r4.dismissAllowingStateLoss();
                        break;
                    case 1:
                        C٣٥٠٨ r2 = AudioPkCreatePkDialogFragment.f٥٦٧٤;
                        int i3 = CommonWebViewActivity.f٦٩٧٤;
                        Context context = r4.f٤١٩٣;
                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                        AbstractC٢٤٢٧.m٨٢٤٢(context, BaseUrl.getAudioPkRuleUrl());
                        FirebaseStatisticManager.onFirebaseEvent("voice_pk_click_rule1");
                        break;
                    case 2:
                        C٣٥٠٨ r3 = AudioPkCreatePkDialogFragment.f٥٦٧٤;
                        r4.dismiss();
                        AudioRoomDetailFragment audioRoomDetailFragment = (AudioRoomDetailFragment) r4.f٥٦٧٨.ओथऱछ((Object) r4, AudioPkCreatePkDialogFragment.f٥٦٧٣[1]);
                        if (audioRoomDetailFragment != 0) {
                            AudioPkRankDialog.f٥٦٩٩.getClass();
                            ?? audioPkRankDialog = new AudioPkRankDialog();
                            audioPkRankDialog.f٥٧٠٣.षग़य़ख((Object) audioPkRankDialog, AudioPkRankDialog.f٥٦٩٨[1], audioRoomDetailFragment);
                            audioRoomDetailFragment.showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) audioPkRankDialog);
                        }
                        break;
                    default:
                        C٣٥٠٨ r5 = AudioPkCreatePkDialogFragment.f٥٦٧٤;
                        r4.dismiss();
                        break;
                }
            }
        });
        ॺलऎऑ.दॾउऑ(m٥٣٧١().bgAutoMatch, new C٤٠٢٢(this, 0));
        ॺलऎऑ.दॾउऑ(m٥٣٧١().bgFindFriend, new C٤٠٢٢(this, 1));
        final int i3 = 2;
        m٥٣٧١().blankMyRank.setOnClickListener(new View.OnClickListener(this) { // from class: ॵओञए.ओथऱछ

            public final /* synthetic */ AudioPkCreatePkDialogFragment f١٤٠٠٨;

            {
                this.f١٤٠٠٨ = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v10, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.room.dialog.audioPk.AudioPkRankDialog, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r4v1, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.base.fragment.ळउॷठ, com.dika.mobile.room.dialog.audioPk.AudioPkCreatePkDialogFragment, java.lang.Object] */
            public final void onClick(View view2) throws IllegalStateException, IllegalArgumentException {
                ?? r4 = this.f١٤٠٠٨;
                switch (i3) {
                    case 0:
                        C٣٥٠٨ r0 = AudioPkCreatePkDialogFragment.f٥٦٧٤;
                        r4.dismissAllowingStateLoss();
                        break;
                    case 1:
                        C٣٥٠٨ r2 = AudioPkCreatePkDialogFragment.f٥٦٧٤;
                        int i4 = CommonWebViewActivity.f٦٩٧٤;
                        Context context = r4.f٤١٩٣;
                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                        AbstractC٢٤٢٧.m٨٢٤٢(context, BaseUrl.getAudioPkRuleUrl());
                        FirebaseStatisticManager.onFirebaseEvent("voice_pk_click_rule1");
                        break;
                    case 2:
                        C٣٥٠٨ r3 = AudioPkCreatePkDialogFragment.f٥٦٧٤;
                        r4.dismiss();
                        AudioRoomDetailFragment audioRoomDetailFragment = (AudioRoomDetailFragment) r4.f٥٦٧٨.ओथऱछ((Object) r4, AudioPkCreatePkDialogFragment.f٥٦٧٣[1]);
                        if (audioRoomDetailFragment != 0) {
                            AudioPkRankDialog.f٥٦٩٩.getClass();
                            ?? audioPkRankDialog = new AudioPkRankDialog();
                            audioPkRankDialog.f٥٧٠٣.षग़य़ख((Object) audioPkRankDialog, AudioPkRankDialog.f٥٦٩٨[1], audioRoomDetailFragment);
                            audioRoomDetailFragment.showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) audioPkRankDialog);
                        }
                        break;
                    default:
                        C٣٥٠٨ r5 = AudioPkCreatePkDialogFragment.f٥٦٧٤;
                        r4.dismiss();
                        break;
                }
            }
        });
        final int i4 = 3;
        m٥٣٧١().btnClose.setOnClickListener(new View.OnClickListener(this) { // from class: ॵओञए.ओथऱछ

            public final /* synthetic */ AudioPkCreatePkDialogFragment f١٤٠٠٨;

            {
                this.f١٤٠٠٨ = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v10, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.room.dialog.audioPk.AudioPkRankDialog, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r4v1, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.base.fragment.ळउॷठ, com.dika.mobile.room.dialog.audioPk.AudioPkCreatePkDialogFragment, java.lang.Object] */
            public final void onClick(View view2) throws IllegalStateException, IllegalArgumentException {
                ?? r4 = this.f١٤٠٠٨;
                switch (i4) {
                    case 0:
                        C٣٥٠٨ r0 = AudioPkCreatePkDialogFragment.f٥٦٧٤;
                        r4.dismissAllowingStateLoss();
                        break;
                    case 1:
                        C٣٥٠٨ r2 = AudioPkCreatePkDialogFragment.f٥٦٧٤;
                        int i5 = CommonWebViewActivity.f٦٩٧٤;
                        Context context = r4.f٤١٩٣;
                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                        AbstractC٢٤٢٧.m٨٢٤٢(context, BaseUrl.getAudioPkRuleUrl());
                        FirebaseStatisticManager.onFirebaseEvent("voice_pk_click_rule1");
                        break;
                    case 2:
                        C٣٥٠٨ r3 = AudioPkCreatePkDialogFragment.f٥٦٧٤;
                        r4.dismiss();
                        AudioRoomDetailFragment audioRoomDetailFragment = (AudioRoomDetailFragment) r4.f٥٦٧٨.ओथऱछ((Object) r4, AudioPkCreatePkDialogFragment.f٥٦٧٣[1]);
                        if (audioRoomDetailFragment != 0) {
                            AudioPkRankDialog.f٥٦٩٩.getClass();
                            ?? audioPkRankDialog = new AudioPkRankDialog();
                            audioPkRankDialog.f٥٧٠٣.षग़य़ख((Object) audioPkRankDialog, AudioPkRankDialog.f٥٦٩٨[1], audioRoomDetailFragment);
                            audioRoomDetailFragment.showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) audioPkRankDialog);
                        }
                        break;
                    default:
                        C٣٥٠٨ r5 = AudioPkCreatePkDialogFragment.f٥٦٧٤;
                        r4.dismiss();
                        break;
                }
            }
        });
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٥(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "arguments");
        this.f٥٦٧٩ = bundle.getBoolean("needAutomaticMatch", false);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final boolean mo٦١٥٦() {
        return true;
    }

    @Override // p٠٦٦.InterfaceC٢٧٤٦
    public final void mo٩٠٠٩() {
        AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.CANCEL_MATCH);
        m٥٣٧٢();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦١٥٨() {
        return 80;
    }
}