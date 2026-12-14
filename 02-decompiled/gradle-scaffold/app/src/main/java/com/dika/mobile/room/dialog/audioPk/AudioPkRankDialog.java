package com.dika.mobile.room.dialog.audioPk;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.AbstractActivityC٠٦٤٤;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.dika.mobile.base.fragment.AbstractC١٤٥١;
import com.dika.mobile.room.avroom.adapter.audioPk.AudioPkRankListInDialogAdapter;
import com.dika.mobile.room.dialog.audioPk.AudioPkRankDialog;
import com.dika.mobile.room.model.C١٦٢٥;
import com.dika.mobile.room.presenter.audioPk.AudioPkPresenter;
import com.dika.mobile.ui.widget.PrettyIDView;
import com.tencent.bugly.proguard.ङऎअइ;
import com.tongdaxing.erban.databinding.FragmentAudioPkRankDialogBinding;
import com.tongdaxing.erban.databinding.ItemAudioPkMineRankBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.erban.libcommon.glide.रझॵऋ;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkRankInfo;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkRankItemBean;
import com.tongdaxing.xchat_core.bean.room.audioPk.IAudioPkCoreClient;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.turingfd.sdk.pri_mini.ऐसधर;
import io.reactivex.internal.functions.षग़य़ख;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.jvm.internal.दॾउऑ;
import kotlin.reflect.ऴइवम;
import p٠٦٦.InterfaceC٢٧٤٦;
import p١٥٢.C٣١٨٩;
import p١٩٦.C٣٤١٨;
import p٢١١.C٣٥٠٨;
import p٣٠٢.C٤٠١٨;
import p٣٠٢.C٤٠١٩;
import p٣٠٢.C٤٠٢٣;

@CreatePresenter(AudioPkPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: isRoomOwner
 * Key Role Branches:
 *   - L226 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) {
 */
public final class AudioPkRankDialog extends AbstractC١٤٥١<InterfaceC٢٧٤٦, AudioPkPresenter> implements InterfaceC٢٧٤٦ {

    public static final /* synthetic */ ऴइवम[] f٥٦٩٨;

    public static final C٣٥٠٨ f٥٦٩٩;

    public AudioPkRankListInDialogAdapter f٥٧٠٠;

    public LinearLayoutManager f٥٧٠١;

    public final ङऎअइ f٥٧٠٢ = new ङऎअइ(new C٤٠١٨(this, 5));

    public final थछबॼ f٥٧٠٣ = new थछबॼ();

    public AudioPkRankItemBean f٥٧٠٤;

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(AudioPkRankDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentAudioPkRankDialogBinding;", 0);
        दॾउऑ r2 = छऎएध.ओथऱछ;
        r2.getClass();
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(AudioPkRankDialog.class, "_delegate", "get_delegate()Lcom/dika/mobile/room/dialog/audioPk/AudioPkDelegate;", 0);
        r2.getClass();
        f٥٦٩٨ = new ऴइवम[]{propertyReference1Impl, mutablePropertyReference1Impl};
        f٥٦٩٩ = new C٣٥٠٨();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        addDisposable(IMNetEaseManager.get().getChatRoomEventObservable().ॺलऎऑ(new C٣٤١٨(new C٣١٨٩(21), 28), षग़य़ख.ॺलऎऑ, षग़य़ख.षग़य़ख));
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CoreEvent(coreClientClass = IAudioPkCoreClient.class)
    public final void onDismissAudioPkDialog() throws IllegalStateException, IllegalArgumentException {
        dismissAllowingStateLoss();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦١٤٥(Window window) {
        super.mo٦١٤٥(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes != null) {
            attributes.dimAmount = 0.0f;
        }
    }

    public final void m٥٤٠٨(final String str) {
        RoomInfo currentRoomInfo;
        AvRoomDataManager avRoomDataManager = AvRoomDataManager.get();
        String strValueOf = String.valueOf((avRoomDataManager == null || (currentRoomInfo = avRoomDataManager.getCurrentRoomInfo()) == null) ? null : Long.valueOf(currentRoomInfo.getRoomId()));
        final AudioPkPresenter audioPkPresenter = (AudioPkPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ();
        audioPkPresenter.getClass();
        Intrinsics.checkNotNullParameter(strValueOf, "roomId");
        Intrinsics.checkNotNullParameter(str, "type");
        C١٦٢٥ r4 = audioPkPresenter.m٥٦١٧();
        HttpRequestCallBack<AudioPkRankInfo> httpRequestCallBack = new HttpRequestCallBack<AudioPkRankInfo>() { // from class: com.dika.mobile.room.presenter.audioPk.AudioPkPresenter$getAudioPKRankData$1
            public final void onFailure(int i, String str2) {
                AbstractC٠٩٨٦.m٢٩١٧(i, "onFailure code=", ", msg=", str2, "AudioPkPresenter");
                InterfaceC٢٧٤٦ r5 = (InterfaceC٢٧٤٦) audioPkPresenter.getMvpView();
                if (r5 != null) {
                    r5.toast(str2);
                }
            }

            public final void onSuccess(String str2, Object obj) {
                AudioPkRankInfo audioPkRankInfo = (AudioPkRankInfo) obj;
                InterfaceC٢٧٤٦ r2 = (InterfaceC٢٧٤٦) audioPkPresenter.getMvpView();
                if (r2 != null) {
                    r2.mo٩٠٠٦(str, audioPkRankInfo);
                }
            }
        };
        r4.getClass();
        Intrinsics.checkNotNullParameter(strValueOf, "roomId");
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(httpRequestCallBack, "callBack");
        Map defaultParams = r4.getDefaultParams();
        defaultParams.put("roomId", strValueOf);
        defaultParams.put("type", str);
        r4.postRequest(UriProvider.getAudioPKRankData(), defaultParams, httpRequestCallBack);
    }

    public final void m٥٤٠٩() {
        FragmentAudioPkRankDialogBinding fragmentAudioPkRankDialogBinding = m٥٤١٠();
        Group group = fragmentAudioPkRankDialogBinding.gExpandDate;
        Intrinsics.checkNotNullExpressionValue(group, "gExpandDate");
        if (group.getVisibility() == 0) {
            fragmentAudioPkRankDialogBinding.gExpandDate.setVisibility(8);
            fragmentAudioPkRankDialogBinding.imageArrow.animate().rotation(0.0f).start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final FragmentAudioPkRankDialogBinding m٥٤١٠() {
        return this.f٥٧٠٢.ॿऋओह(this, f٥٦٩٨[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٠٦٦.InterfaceC٢٧٤٦
    public final void mo٩٠٠٦(String str, AudioPkRankInfo audioPkRankInfo) {
        int i;
        if (audioPkRankInfo != null) {
            AbstractActivityC٠٦٤٤ activity = getActivity();
            if (activity == null || !activity.isFinishing()) {
                AudioPkRankItemBean self = audioPkRankInfo.getSelf();
                this.f٥٧٠٤ = self;
                ConstraintLayout root = m٥٤١٠().layoutMinePkInfo.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                root.setVisibility(self != null ? 0 : 8);
                if (self != null) {
                    int index = self.getIndex();
                    ItemAudioPkMineRankBinding itemAudioPkMineRankBinding = m٥٤١٠().layoutMinePkInfo;
                    रझॵऋ.ईॽॺड(itemAudioPkMineRankBinding.imageAvatar, self.getAvatar(), 0, 0, 12);
                    if (index == 1) {
                        i = R.mipmap.xn;
                    } else if (index != 2) {
                        i = index != 3 ? 0 : R.mipmap.xp;
                    } else {
                        i = R.mipmap.xo;
                    }
                    if (i > 0) {
                        itemAudioPkMineRankBinding.imageAvatarHeadWear.setImageResource(i);
                        ॺलऎऑ.ढऒॶख़(itemAudioPkMineRankBinding.imageAvatarHeadWear);
                        ॺलऎऑ.ङछॿश(itemAudioPkMineRankBinding.imageAvatarHeadWearN);
                    } else {
                        itemAudioPkMineRankBinding.imageAvatarHeadWear.setImageResource(0);
                        ॺलऎऑ.ङछॿश(itemAudioPkMineRankBinding.imageAvatarHeadWear);
                        ॺलऎऑ.ढऒॶख़(itemAudioPkMineRankBinding.imageAvatarHeadWearN);
                    }
                    itemAudioPkMineRankBinding.textRankNumber.setText(String.valueOf(self.getIntegral()));
                    TextView textView = itemAudioPkMineRankBinding.textNickName;
                    String nick = self.getNick();
                    if (nick == null) {
                        nick = "";
                    }
                    textView.setText(nick);
                    itemAudioPkMineRankBinding.textRoomRank.setText((index <= 0 || index > 99) ? "99+" : String.valueOf(index));
                    PrettyIDView.m٦٥٣٩(itemAudioPkMineRankBinding.textId, Long.valueOf(self.getErbanNo()), false, null, 14);
                }
                m٥٤١٠().textTitleSeason.setText(getString(R.string.audio_room_pk_season, "2".equals(str) ? audioPkRankInfo.getTitle() : audioPkRankInfo.getLastTitle()));
                m٥٤١٠().textCurrentWeek.setText(getString(R.string.audio_room_pk_season, audioPkRankInfo.getTitle()));
                m٥٤١٠().textLastWeek.setText(getString(R.string.audio_room_pk_season, audioPkRankInfo.getLastTitle()));
                m٥٤٠٩();
                AudioPkRankListInDialogAdapter audioPkRankListInDialogAdapter = this.f٥٧٠٠;
                if (audioPkRankListInDialogAdapter != null) {
                    audioPkRankListInDialogAdapter.setNewData(audioPkRankInfo.getRankList());
                }
            }
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.g7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٣(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (getActivity() == null) {
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent("voice_pk_rank_show");
        if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) { // [ROLE: Host / Master / Slave]
            ॺलऎऑ.ङछॿश(m٥٤١٠().btnClose);
            ॺलऎऑ.ढऒॶख़(m٥٤١٠().btnBack);
        } else {
            ॺलऎऑ.ढऒॶख़(m٥٤١٠().btnClose);
            ॺलऎऑ.ङछॿश(m٥٤١٠().btnBack);
        }
        getContext();
        this.f٥٧٠١ = new LinearLayoutManager();
        RecyclerView recyclerView = m٥٤١٠().roomPkRankRecyclerView;
        LinearLayoutManager linearLayoutManager = this.f٥٧٠١;
        if (linearLayoutManager == null) {
            Intrinsics.थछबॼ("linearLayoutManager");
            throw null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        this.f٥٧٠٠ = new AudioPkRankListInDialogAdapter();
        m٥٤١٠().roomPkRankRecyclerView.addItemDecoration(new C٤٠١٩());
        m٥٤١٠().roomPkRankRecyclerView.setAdapter(this.f٥٧٠٠);
        AudioPkRankListInDialogAdapter audioPkRankListInDialogAdapter = this.f٥٧٠٠;
        if (audioPkRankListInDialogAdapter != null) {
            audioPkRankListInDialogAdapter.setEmptyView(R.layout.fragment_no_data, m٥٤١٠().roomPkRankRecyclerView);
        }
        m٥٤٠٨("2");
        ॺलऎऑ.दॾउऑ(m٥٤١٠().btnBack, new C٤٠٢٣(this, 4));
        ॺलऎऑ.दॾउऑ(m٥٤١٠().btnClose, new C٤٠٢٣(this, 5));
        final int i = 0;
        m٥٤١٠().spaceView.setOnClickListener(new View.OnClickListener(this) { // from class: ॵओञए.छकवध

            public final /* synthetic */ AudioPkRankDialog f١٤٠١٧;

            {
                this.f١٤٠١٧ = this;
            }

            /* JADX WARN: Type inference failed for: r6v1, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.base.fragment.ळउॷठ, com.dika.mobile.room.dialog.audioPk.AudioPkRankDialog] */
            public final void onClick(View view2) throws IllegalStateException, IllegalArgumentException {
                ?? r6 = this.f١٤٠١٧;
                switch (i) {
                    case 0:
                        C٣٥٠٨ r0 = AudioPkRankDialog.f٥٦٩٩;
                        r6.dismissAllowingStateLoss();
                        break;
                    case 1:
                        C٣٥٠٨ r1 = AudioPkRankDialog.f٥٦٩٩;
                        r6.m٥٤٠٨("7");
                        break;
                    case 2:
                        C٣٥٠٨ r2 = AudioPkRankDialog.f٥٦٩٩;
                        r6.m٥٤٠٨("2");
                        break;
                    default:
                        AudioPkRankItemBean audioPkRankItemBean = r6.f٥٧٠٤;
                        if (audioPkRankItemBean != null) {
                            long uid = audioPkRankItemBean.getUid();
                            Number numberValueOf = Long.valueOf(uid);
                            if (uid <= 0) {
                                numberValueOf = null;
                            }
                            if (numberValueOf != null) {
                                ऐसधर.यॿळप(r6.f٤١٩٣, numberValueOf.longValue());
                            }
                        }
                        break;
                }
            }
        });
        final int i2 = 1;
        m٥٤١٠().textLastWeek.setOnClickListener(new View.OnClickListener(this) { // from class: ॵओञए.छकवध

            public final /* synthetic */ AudioPkRankDialog f١٤٠١٧;

            {
                this.f١٤٠١٧ = this;
            }

            /* JADX WARN: Type inference failed for: r6v1, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.base.fragment.ळउॷठ, com.dika.mobile.room.dialog.audioPk.AudioPkRankDialog] */
            public final void onClick(View view2) throws IllegalStateException, IllegalArgumentException {
                ?? r6 = this.f١٤٠١٧;
                switch (i2) {
                    case 0:
                        C٣٥٠٨ r0 = AudioPkRankDialog.f٥٦٩٩;
                        r6.dismissAllowingStateLoss();
                        break;
                    case 1:
                        C٣٥٠٨ r1 = AudioPkRankDialog.f٥٦٩٩;
                        r6.m٥٤٠٨("7");
                        break;
                    case 2:
                        C٣٥٠٨ r2 = AudioPkRankDialog.f٥٦٩٩;
                        r6.m٥٤٠٨("2");
                        break;
                    default:
                        AudioPkRankItemBean audioPkRankItemBean = r6.f٥٧٠٤;
                        if (audioPkRankItemBean != null) {
                            long uid = audioPkRankItemBean.getUid();
                            Number numberValueOf = Long.valueOf(uid);
                            if (uid <= 0) {
                                numberValueOf = null;
                            }
                            if (numberValueOf != null) {
                                ऐसधर.यॿळप(r6.f٤١٩٣, numberValueOf.longValue());
                            }
                        }
                        break;
                }
            }
        });
        final int i3 = 2;
        m٥٤١٠().textCurrentWeek.setOnClickListener(new View.OnClickListener(this) { // from class: ॵओञए.छकवध

            public final /* synthetic */ AudioPkRankDialog f١٤٠١٧;

            {
                this.f١٤٠١٧ = this;
            }

            /* JADX WARN: Type inference failed for: r6v1, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.base.fragment.ळउॷठ, com.dika.mobile.room.dialog.audioPk.AudioPkRankDialog] */
            public final void onClick(View view2) throws IllegalStateException, IllegalArgumentException {
                ?? r6 = this.f١٤٠١٧;
                switch (i3) {
                    case 0:
                        C٣٥٠٨ r0 = AudioPkRankDialog.f٥٦٩٩;
                        r6.dismissAllowingStateLoss();
                        break;
                    case 1:
                        C٣٥٠٨ r1 = AudioPkRankDialog.f٥٦٩٩;
                        r6.m٥٤٠٨("7");
                        break;
                    case 2:
                        C٣٥٠٨ r2 = AudioPkRankDialog.f٥٦٩٩;
                        r6.m٥٤٠٨("2");
                        break;
                    default:
                        AudioPkRankItemBean audioPkRankItemBean = r6.f٥٧٠٤;
                        if (audioPkRankItemBean != null) {
                            long uid = audioPkRankItemBean.getUid();
                            Number numberValueOf = Long.valueOf(uid);
                            if (uid <= 0) {
                                numberValueOf = null;
                            }
                            if (numberValueOf != null) {
                                ऐसधर.यॿळप(r6.f٤١٩٣, numberValueOf.longValue());
                            }
                        }
                        break;
                }
            }
        });
        ॺलऎऑ.दॾउऑ(m٥٤١٠().textTitleSeason, new C٤٠٢٣(this, 6));
        final int i4 = 3;
        m٥٤١٠().layoutMinePkInfo.bg.setOnClickListener(new View.OnClickListener(this) { // from class: ॵओञए.छकवध

            public final /* synthetic */ AudioPkRankDialog f١٤٠١٧;

            {
                this.f١٤٠١٧ = this;
            }

            /* JADX WARN: Type inference failed for: r6v1, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.base.fragment.ळउॷठ, com.dika.mobile.room.dialog.audioPk.AudioPkRankDialog] */
            public final void onClick(View view2) throws IllegalStateException, IllegalArgumentException {
                ?? r6 = this.f١٤٠١٧;
                switch (i4) {
                    case 0:
                        C٣٥٠٨ r0 = AudioPkRankDialog.f٥٦٩٩;
                        r6.dismissAllowingStateLoss();
                        break;
                    case 1:
                        C٣٥٠٨ r1 = AudioPkRankDialog.f٥٦٩٩;
                        r6.m٥٤٠٨("7");
                        break;
                    case 2:
                        C٣٥٠٨ r2 = AudioPkRankDialog.f٥٦٩٩;
                        r6.m٥٤٠٨("2");
                        break;
                    default:
                        AudioPkRankItemBean audioPkRankItemBean = r6.f٥٧٠٤;
                        if (audioPkRankItemBean != null) {
                            long uid = audioPkRankItemBean.getUid();
                            Number numberValueOf = Long.valueOf(uid);
                            if (uid <= 0) {
                                numberValueOf = null;
                            }
                            if (numberValueOf != null) {
                                ऐसधर.यॿळप(r6.f٤١٩٣, numberValueOf.longValue());
                            }
                        }
                        break;
                }
            }
        });
        ॺलऎऑ.दॾउऑ(m٥٤١٠().imagePKGift, new C٤٠٢٣(this, 7));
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