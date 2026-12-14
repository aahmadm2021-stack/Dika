package com.dika.mobile.room.dialog.roomModel;

import com.dika.mobile.R;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.constraints.C١٠٢٤;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤;
import com.dika.mobile.room.avroom.adapter.roomModel.RoomModeMusicAdapter;
import com.dika.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment;
import com.dika.mobile.room.dialog.roomModel.RoomModeMusicListDialog;
import com.tencent.bugly.proguard.ङऎअइ;
import com.tongdaxing.erban.databinding.DialogLayoutRoomModelMusicListBinding;
import com.tongdaxing.erban.databinding.FragmentAudioRoomDetailBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.music.षग़य़ख;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.ninepatch.ओथऱछ;
import com.tongdaxing.xchat_core.player.IPlayerCore;
import com.tongdaxing.xchat_core.player.IPlayerCoreClient;
import com.tongdaxing.xchat_core.player.IPlayerDbCoreClient;
import com.tongdaxing.xchat_core.player.bean.LocalMusicInfo;
import com.tongdaxing.xchat_core.room.presenter.RoomModelPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomModelView;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.observers.LambdaObserver;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import kotlin.ॺटॸऎ;
import p٠٢٦.C٢٥١٨;
import ॠडउऎ.ॺलऎऑ;

@CreatePresenter(RoomModelPresenter.class)
@Metadata
public final class RoomModeMusicListDialog extends AbstractKeyEventCallbackC١٤٤٤<IRoomModelView, RoomModelPresenter> implements IRoomModelView {

    public static final /* synthetic */ ऴइवम[] f٥٧٣٢;

    public static final ॺलऎऑ f٥٧٣٣;

    public AudioRoomDetailFragment f٥٧٣٥;

    public LambdaObserver f٥٧٣٩;

    public final ङऎअइ f٥٧٣٧ = new ङऎअइ(new C١٠٢٤(this, 10));

    public final RoomModeMusicAdapter f٥٧٣٦ = new RoomModeMusicAdapter(0);

    public final MediaPlayer f٥٧٣٨ = new MediaPlayer();

    public final Object f٥٧٣٤ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new ओथऱछ(15));

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(RoomModeMusicListDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogLayoutRoomModelMusicListBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٥٧٣٢ = new ऴइवम[]{propertyReference1Impl};
        f٥٧٣٣ = new ॺलऎऑ(18);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final int getRootLayoutId() {
        return R.layout.ei;
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        this.f٥٧٣٩ = IMNetEaseManager.get().getChatRoomEventObservable().ॺलऎऑ(new षग़य़ख(new C٢٥١٨(this, 0), 16), io.reactivex.internal.functions.षग़य़ख.ॺलऎऑ, io.reactivex.internal.functions.षग़य़ख.षग़य़ख);
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final void onDestroyView() {
        this.f٥٧٣٥ = null;
        io.reactivex.disposables.षग़य़ख r1 = this.f٥٧٣٩;
        if (r1 != null) {
            if (r1.isDisposed()) {
                r1 = null;
            }
            if (r1 != null) {
                r1.dispose();
            }
        }
        this.f٥٧٣٩ = null;
        try {
            this.f٥٧٣٨.release();
        } catch (Exception unused) {
        }
        super.onDestroyView();
    }

    @CoreEvent(coreClientClass = IPlayerDbCoreClient.class)
    public final void onDownLoadPlayerList() {
        m٥٤٤٤();
    }

    @CoreEvent(coreClientClass = IPlayerCoreClient.class)
    public final void onMusicPause(LocalMusicInfo localMusicInfo) {
        long localId = localMusicInfo != null ? localMusicInfo.getLocalId() : -1L;
        RoomModeMusicAdapter roomModeMusicAdapter = this.f٥٧٣٦;
        roomModeMusicAdapter.f٤٣٨٩ = localId;
        roomModeMusicAdapter.notifyDataSetChanged();
    }

    @CoreEvent(coreClientClass = IPlayerCoreClient.class)
    public final void onMusicPlaying(LocalMusicInfo localMusicInfo) {
        long localId = localMusicInfo != null ? localMusicInfo.getLocalId() : -1L;
        RoomModeMusicAdapter roomModeMusicAdapter = this.f٥٧٣٦;
        roomModeMusicAdapter.f٤٣٨٩ = localId;
        roomModeMusicAdapter.notifyDataSetChanged();
    }

    @CoreEvent(coreClientClass = IPlayerCoreClient.class)
    public final void onMusicStop() {
        RoomModeMusicAdapter roomModeMusicAdapter = this.f٥٧٣٦;
        roomModeMusicAdapter.f٤٣٨٩ = -1L;
        roomModeMusicAdapter.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        final int i = 0;
        m٥٤٤٥().btnLocal.setOnClickListener(new View.OnClickListener(this) { // from class: उऑॻऴ.रझॵऋ

            public final /* synthetic */ RoomModeMusicListDialog f١٠٠٢٠;

            {
                this.f١٠٠٢٠ = this;
            }

            public final void onClick(View view2) {
                RoomModeMusicListDialog roomModeMusicListDialog = this.f١٠٠٢٠;
                switch (i) {
                    case 0:
                        AudioRoomDetailFragment audioRoomDetailFragment = roomModeMusicListDialog.f٥٧٣٥;
                        if (audioRoomDetailFragment != null) {
                            FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = audioRoomDetailFragment.f٤٥٠٨;
                            if (fragmentAudioRoomDetailBinding == null) {
                                Intrinsics.थछबॼ("mBinding");
                                throw null;
                            }
                            fragmentAudioRoomDetailBinding.musicView.m٤١٣٣();
                        }
                        roomModeMusicListDialog.dismiss();
                        return;
                    default:
                        ॺलऎऑ r0 = RoomModeMusicListDialog.f٥٧٣٣;
                        roomModeMusicListDialog.dismiss();
                        return;
                }
            }
        });
        final int i2 = 1;
        m٥٤٤٥().blankClose.setOnClickListener(new View.OnClickListener(this) { // from class: उऑॻऴ.रझॵऋ

            public final /* synthetic */ RoomModeMusicListDialog f١٠٠٢٠;

            {
                this.f١٠٠٢٠ = this;
            }

            public final void onClick(View view2) {
                RoomModeMusicListDialog roomModeMusicListDialog = this.f١٠٠٢٠;
                switch (i2) {
                    case 0:
                        AudioRoomDetailFragment audioRoomDetailFragment = roomModeMusicListDialog.f٥٧٣٥;
                        if (audioRoomDetailFragment != null) {
                            FragmentAudioRoomDetailBinding fragmentAudioRoomDetailBinding = audioRoomDetailFragment.f٤٥٠٨;
                            if (fragmentAudioRoomDetailBinding == null) {
                                Intrinsics.थछबॼ("mBinding");
                                throw null;
                            }
                            fragmentAudioRoomDetailBinding.musicView.m٤١٣٣();
                        }
                        roomModeMusicListDialog.dismiss();
                        return;
                    default:
                        ॺलऎऑ r0 = RoomModeMusicListDialog.f٥٧٣٣;
                        roomModeMusicListDialog.dismiss();
                        return;
                }
            }
        });
        RecyclerView recyclerView = m٥٤٤٥().rv;
        getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        RecyclerView recyclerView2 = m٥٤٤٥().rv;
        RoomModeMusicAdapter roomModeMusicAdapter = this.f٥٧٣٦;
        recyclerView2.setAdapter(roomModeMusicAdapter);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        if (roomInfo != null) {
            roomInfo.getRoomMode();
        }
        m٥٤٤٤();
        roomModeMusicAdapter.setOnItemChildClickListener(new षग़य़ख(this, 17));
    }

    public final void m٥٤٤٤() {
        CoreManager.getCore(IPlayerCore.class).requestRoomModeMusicInfos().षग़य़ख(ॷॴऄच.षग़य़ख.ओथऱछ()).ञड़ख़ॡ(new ConsumerSingleObserver(new षग़य़ख(new C٢٥١٨(this, 1), 18), new षग़य़ख(new com.tongdaxing.xchat_framework.im.ping.ओथऱछ(18), 19)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DialogLayoutRoomModelMusicListBinding m٥٤٤٥() {
        return this.f٥٧٣٧.ॿऋओह(this, f٥٧٣٢[0]);
    }
}