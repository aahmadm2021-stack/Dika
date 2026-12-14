package com.dika.mobile.room.dialog.audioPk;

import android.os.Bundle;
import android.support.v4.media.session.AbstractC٠٠٠٠;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.AbstractC٠٦٠٧;
import androidx.fragment.app.C٠٦١١;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٥;
import com.dika.mobile.base.fragment.ViewOnClickListenerC١٤٤٨;
import com.dika.mobile.room.avroom.adapter.audioPk.AudioPkInviteFriendsAdapter;
import com.dika.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment;
import com.dika.mobile.room.model.C١٦٢٥;
import com.dika.mobile.room.presenter.audioPk.AudioPkPresenter;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.base.षग़य़ख;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPKStateEnum;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkHelper;
import com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkInviteFriendEntity;
import com.tongdaxing.xchat_core.bean.room.audioPk.IAudioPkCoreClient;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p٠٦٦.InterfaceC٢٧٤٦;
import p٢١١.C٣٥١٠;
import p٢٦٠.ViewOnClickListenerC٣٧٦٧;
import p٣٠٢.C٤٠١٢;
import p٣٠٢.C٤٠١٦;
import p٣٤١.C٤٢٤٦;
import ॴशणऔ.ओथऱछ;

@CreatePresenter(AudioPkPresenter.class)
@Metadata
public final class AudioPkInviteFriendsListDialog extends AbstractC١٤٥٥<AudioPkInviteFriendsAdapter, InterfaceC٢٧٤٦, AudioPkPresenter> implements InterfaceC٢٧٤٦ {

    public static final C٣٥١٠ f٥٦٨٠;

    public static final /* synthetic */ ऴइवम[] f٥٦٨١;

    public TextView f٥٦٨٢;

    public final थछबॼ f٥٦٨٣ = new थछबॼ();

    public AppCompatImageView f٥٦٨٤;

    public View f٥٦٨٥;

    static {
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(AudioPkInviteFriendsListDialog.class, "_delegate", "get_delegate()Lcom/dika/mobile/room/dialog/audioPk/AudioPkDelegate;", 0);
        छऎएध.ओथऱछ.getClass();
        f٥٦٨١ = new ऴइवम[]{mutablePropertyReference1Impl};
        f٥٦٨٠ = new C٣٥١٠();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CoreEvent(coreClientClass = IAudioPkCoreClient.class)
    public final void onAudioPkMatchSuccess() throws IllegalStateException, IllegalArgumentException {
        dismissAllowingStateLoss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CoreEvent(coreClientClass = IAudioPkCoreClient.class)
    public final void onDismissAudioPkDialog() throws IllegalStateException, IllegalArgumentException {
        dismissAllowingStateLoss();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        final AudioPkInviteFriendEntity audioPkInviteFriendEntity = (AudioPkInviteFriendEntity) (baseQuickAdapter != null ? baseQuickAdapter.getItem(i) : null);
        if (audioPkInviteFriendEntity == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.b08) {
            if (numValueOf != null && numValueOf.intValue() == R.id.a7c) {
                ऐसधर.यॿळप(this.f٤١٩٣, audioPkInviteFriendEntity.getUid());
                return;
            }
            return;
        }
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        String strValueOf = String.valueOf(currentRoomInfo != null ? Long.valueOf(currentRoomInfo.getRoomId()) : null);
        if (strValueOf.length() == 0) {
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent("voice_pk_invite_send");
        final AudioPkPresenter audioPkPresenter = (AudioPkPresenter) ((षग़य़ख) this).ॿशऔठ.ओथऱछ();
        audioPkPresenter.getClass();
        Intrinsics.checkNotNullParameter(audioPkInviteFriendEntity, "audioPkInviteFriendEntity");
        Intrinsics.checkNotNullParameter(strValueOf, "roomId");
        C١٦٢٥ r1 = audioPkPresenter.m٥٦١٧();
        String strValueOf2 = String.valueOf(audioPkInviteFriendEntity.getUid());
        HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.dika.mobile.room.presenter.audioPk.AudioPkPresenter$audioPkInviteMatch$1
            public final void onFailure(int i2, String str) {
                AbstractC٠٩٨٦.m٢٩١٧(i2, "onFailure code=", ", msg=", str, "AudioPkPresenter");
                InterfaceC٢٧٤٦ r4 = (InterfaceC٢٧٤٦) audioPkPresenter.getMvpView();
                if (r4 != null) {
                    r4.toast(str);
                }
            }

            public final void onSuccess(String str, Object obj) {
                InterfaceC٢٧٤٦ r2 = (InterfaceC٢٧٤٦) audioPkPresenter.getMvpView();
                if (r2 != null) {
                    r2.mo٩٠٠٨(audioPkInviteFriendEntity);
                }
            }
        };
        r1.getClass();
        Intrinsics.checkNotNullParameter(strValueOf2, "inviteUid");
        Intrinsics.checkNotNullParameter(strValueOf, "roomId");
        Map defaultParams = r1.getDefaultParams();
        defaultParams.put("inviteUid", strValueOf2);
        defaultParams.put("roomId", strValueOf);
        r1.postRequest(UriProvider.audioPkInviteMatch(), defaultParams, httpRequestCallBack);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.fragment.app.Fragment, ॴशणऔ.ओथऱछ, ॽय़घॷ.षग़य़ख] */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void showNoData(View view, int i, CharSequence charSequence) throws IllegalStateException, IllegalArgumentException {
        if (checkActivityValid()) {
            String str = ((षग़य़ख) this).रझॵऋ;
            if (view == null) {
                LogUtil.e(str, "xuwakao, showNoData view is NULL");
                return;
            }
            View viewFindViewById = view.findViewById(R.id.status_layout);
            if (viewFindViewById == null || viewFindViewById.getId() == -1) {
                LogUtil.e(str, "xuwakao, had not set layout id ");
                return;
            }
            ?? r3 = new C٤٢٤٦();
            r3.f١٤٦١٦ = this;
            ((ओथऱछ) r3).रझॵऋ = new ViewOnClickListenerC١٤٤٨(this, 3);
            AbstractC٠٦٠٧ childFragmentManager = getChildFragmentManager();
            C٠٦١١ r4 = AbstractC٠٠٠٠.m٢٧(childFragmentManager, childFragmentManager);
            r4.m٢٠٤٨(viewFindViewById.getId(), r3, "STATUS_TAG");
            r4.m٢٠٤١(true);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٢٩() {
        AppCompatImageView appCompatImageView = this.f٥٦٨٤;
        if (appCompatImageView != null) {
            ॺलऎऑ.दॾउऑ(appCompatImageView, new C٤٠١٢(this, 0));
        }
        View view = this.f٥٦٨٥;
        if (view != null) {
            view.setOnClickListener(new ViewOnClickListenerC٣٧٦٧(this, 5));
        }
        ((AudioPkInviteFriendsAdapter) this.f٤١٩٨).setOnItemClickListener(this);
        ((AudioPkInviteFriendsAdapter) this.f٤١٩٨).setOnItemChildClickListener(this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦١٤٥(Window window) {
        super.mo٦١٤٥(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes != null) {
            attributes.dimAmount = 0.0f;
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣١() {
        ((AudioPkPresenter) ((षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٦١٥(this.f٤٢٠٣);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final BaseQuickAdapter mo٥٥٣٢() {
        return new AudioPkInviteFriendsAdapter();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final boolean mo٥٥٣٣() {
        return false;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٤() {
        ((AudioPkPresenter) ((षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٦١٥(this.f٤٢٠٣);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.di;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٦() {
        ((AudioPkPresenter) ((षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٦١٥(this.f٤٢٠٣);
    }

    @Override // p٠٦٦.InterfaceC٢٧٤٦
    public final void mo٩٠٠٨(AudioPkInviteFriendEntity audioPkInviteFriendEntity) throws IllegalStateException {
        AudioRoomDetailFragment audioRoomDetailFragment = (AudioRoomDetailFragment) this.f٥٦٨٣.ओथऱछ(this, f٥٦٨١[0]);
        if (audioRoomDetailFragment != null) {
            Intrinsics.checkNotNullParameter(audioPkInviteFriendEntity, "entity");
            AudioPkHelper.INSTANCE.updateState(AudioPKStateEnum.WAIT_USER_ACCEPT_INVITING);
            C٤٠١٦.f١٤٠١١.getClass();
            Intrinsics.checkNotNullParameter(audioPkInviteFriendEntity, "pkPanelInfoBean");
            C٤٠١٦ r1 = new C٤٠١٦();
            Bundle bundle = new Bundle();
            bundle.putSerializable("invite_data", audioPkInviteFriendEntity);
            r1.setArguments(bundle);
            audioRoomDetailFragment.showDialogFragment(r1);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final boolean mo٦١٥٦() {
        return true;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٨(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f٥٦٨٥ = view.findViewById(R.id.i6);
        this.f٥٦٨٤ = view.findViewById(R.id.btn_back);
        this.f٥٦٨٢ = view.findViewById(R.id.tv_tip);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٠٦٦.InterfaceC٢٧٤٦
    public final void mo٩٠١٠(List list) throws IllegalStateException, IllegalArgumentException {
        List<AudioPkInviteFriendEntity> data;
        m٤٠٤٨(list);
        AudioPkInviteFriendsAdapter audioPkInviteFriendsAdapter = (AudioPkInviteFriendsAdapter) this.f٤١٩٨;
        List<AudioPkInviteFriendEntity> data2 = audioPkInviteFriendsAdapter != null ? audioPkInviteFriendsAdapter.getData() : null;
        if (data2 == null || data2.isEmpty()) {
            TextView textView = this.f٥٦٨٢;
            if (textView != null) {
                textView.setText(getString(R.string.audio_room_pk_if_room_num_no_data));
                return;
            }
            return;
        }
        TextView textView2 = this.f٥٦٨٢;
        if (textView2 != null) {
            AudioPkInviteFriendsAdapter audioPkInviteFriendsAdapter2 = (AudioPkInviteFriendsAdapter) this.f٤١٩٨;
            textView2.setText(getString(R.string.audio_room_pk_if_room_num, Integer.valueOf((audioPkInviteFriendsAdapter2 == null || (data = audioPkInviteFriendsAdapter2.getData()) == null) ? 0 : data.size())));
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦١٥٨() {
        return 80;
    }
}