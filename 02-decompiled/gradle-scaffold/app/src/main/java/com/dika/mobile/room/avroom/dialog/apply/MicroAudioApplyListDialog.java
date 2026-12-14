package com.dika.mobile.room.avroom.dialog.apply;

import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.blankj.utilcode.util.C١٣٠٧;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٥;
import com.dika.mobile.room.avroom.adapter.multi.MultiMicroApplyAdapter;
import com.dika.mobile.room.avroom.dialog.apply.MicroAudioApplyListDialog;
import com.dika.mobile.room.presenter.applyMicro.InterfaceC١٦٣٠;
import com.dika.mobile.room.presenter.applyMicro.RoomApplyMicroPresenter;
import com.hi.dhl.binding.databind.षग़य़ख;
import com.tongdaxing.erban.databinding.DialogAudioMicroApplyListBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.room.MicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import io.reactivex.subjects.ॺलऎऑ;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p٠١٨.AbstractC٢٤٤٠;
import p١٩٦.C٣٤١٨;
import p٢١١.C٣٥٠٨;
import अईय़ल.इॡॵग;

@CreatePresenter(RoomApplyMicroPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: MultiMicroApplyAdapter
 * Key Role Branches:
 *   - L68 [Host / Master / Slave]: if (baseQuickAdapter2 == null || AbstractC٢٤٤٠.m٨٣٤٨(((MultiMicroApplyAdapter) baseQuickAdapter2
 */
public final class MicroAudioApplyListDialog extends AbstractC١٤٥٥<MultiMicroApplyAdapter, InterfaceC١٦٣٠, RoomApplyMicroPresenter> implements InterfaceC١٦٣٠, BaseQuickAdapter.OnItemChildClickListener {

    public static final C٣٥٠٨ f٤٤١٧;

    public static final /* synthetic */ ऴइवम[] f٤٤١٨;

    public boolean f٤٤١٩;

    public long f٤٤٢٤;

    public final षग़य़ख f٤٤٢١ = new षग़य़ख(DialogAudioMicroApplyListBinding.class, this);

    public String f٤٤٢٢ = "";

    public long f٤٤٢٠ = -1;

    public int f٤٤٢٣ = -1;

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(MicroAudioApplyListDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogAudioMicroApplyListBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٤٤١٨ = new ऴइवम[]{propertyReference1Impl};
        f٤٤١٧ = new C٣٥٠٨();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MicroApplyInfo microApplyInfo;
        int i2;
        BaseQuickAdapter baseQuickAdapter2 = this.f٤١٩٨;
        if (baseQuickAdapter2 == null || AbstractC٢٤٤٠.m٨٣٤٨(((MultiMicroApplyAdapter) baseQuickAdapter2).getData())) { // [ROLE: Host / Master / Slave]
            return;
        }
        List<MicroApplyInfo> data = ((MultiMicroApplyAdapter) this.f٤١٩٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (microApplyInfo = (MicroApplyInfo) data.get(i)) == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.b4f) {
            i2 = 1;
        } else {
            i2 = (numValueOf != null && numValueOf.intValue() == R.id.tv_reject) ? 2 : -1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (microApplyInfo.getUid() != this.f٤٤٢٠ || i2 != this.f٤٤٢٣ || jCurrentTimeMillis - this.f٤٤٢٤ >= 500) {
            Integer numValueOf2 = view != null ? Integer.valueOf(view.getId()) : null;
            if (numValueOf2 != null && numValueOf2.intValue() == R.id.b4f) {
                m٤٢٣٩(microApplyInfo, i, true);
            } else if (numValueOf2 != null && numValueOf2.intValue() == R.id.tv_reject) {
                m٤٢٣٩(microApplyInfo, i, false);
            }
        }
        this.f٤٤٢٠ = microApplyInfo.getUid();
        this.f٤٤٢٣ = i2;
        this.f٤٤٢٤ = jCurrentTimeMillis;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٢٩() {
        ((MultiMicroApplyAdapter) this.f٤١٩٨).setOnItemChildClickListener(this);
        final int i = 0;
        m٤٢٤٦().switchMicro.setOnClickListener(new View.OnClickListener(this) { // from class: ऱॴषड.थछबॼ

            public final /* synthetic */ MicroAudioApplyListDialog f١٢٨٥٦;

            {
                this.f١٢٨٥٦ = this;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.ळउॷठ, com.dika.mobile.room.avroom.dialog.apply.MicroAudioApplyListDialog, com.tongdaxing.erban.libcommon.base.षग़य़ख] */
            public final void onClick(View view) {
                ?? r0 = this.f١٢٨٥٦;
                switch (i) {
                    case 0:
                        boolean z = r0.f٤٤١٩;
                        boolean z2 = true ^ z;
                        FirebaseStatisticManager.onFirebaseEvent(!z ? "audio_room_open_apply_mic" : "audio_room_close_apply_mic");
                        ((RoomApplyMicroPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) r0).ॿशऔठ.ओथऱछ()).m٥٦٠٦(z2);
                        break;
                    case 1:
                        C٣٥٠٨ r1 = MicroAudioApplyListDialog.f٤٤١٧;
                        r0.getDialogManager().ॺटॸऎ(r0.getString(R.string.medal_rule_title), r0.getString(R.string.audio_micro_apply_rule_tip), true, (इॡॵग) null);
                        break;
                    default:
                        C٣٥٠٨ r5 = MicroAudioApplyListDialog.f٤٤١٧;
                        r0.dismiss();
                        break;
                }
            }
        });
        final int i2 = 1;
        m٤٢٤٦().icRule.setOnClickListener(new View.OnClickListener(this) { // from class: ऱॴषड.थछबॼ

            public final /* synthetic */ MicroAudioApplyListDialog f١٢٨٥٦;

            {
                this.f١٢٨٥٦ = this;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.ळउॷठ, com.dika.mobile.room.avroom.dialog.apply.MicroAudioApplyListDialog, com.tongdaxing.erban.libcommon.base.षग़य़ख] */
            public final void onClick(View view) {
                ?? r0 = this.f١٢٨٥٦;
                switch (i2) {
                    case 0:
                        boolean z = r0.f٤٤١٩;
                        boolean z2 = true ^ z;
                        FirebaseStatisticManager.onFirebaseEvent(!z ? "audio_room_open_apply_mic" : "audio_room_close_apply_mic");
                        ((RoomApplyMicroPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) r0).ॿशऔठ.ओथऱछ()).m٥٦٠٦(z2);
                        break;
                    case 1:
                        C٣٥٠٨ r1 = MicroAudioApplyListDialog.f٤٤١٧;
                        r0.getDialogManager().ॺटॸऎ(r0.getString(R.string.medal_rule_title), r0.getString(R.string.audio_micro_apply_rule_tip), true, (इॡॵग) null);
                        break;
                    default:
                        C٣٥٠٨ r5 = MicroAudioApplyListDialog.f٤٤١٧;
                        r0.dismiss();
                        break;
                }
            }
        });
        final int i3 = 2;
        m٤٢٤٦().blankClose.setOnClickListener(new View.OnClickListener(this) { // from class: ऱॴषड.थछबॼ

            public final /* synthetic */ MicroAudioApplyListDialog f١٢٨٥٦;

            {
                this.f١٢٨٥٦ = this;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.ळउॷठ, com.dika.mobile.room.avroom.dialog.apply.MicroAudioApplyListDialog, com.tongdaxing.erban.libcommon.base.षग़य़ख] */
            public final void onClick(View view) {
                ?? r0 = this.f١٢٨٥٦;
                switch (i3) {
                    case 0:
                        boolean z = r0.f٤٤١٩;
                        boolean z2 = true ^ z;
                        FirebaseStatisticManager.onFirebaseEvent(!z ? "audio_room_open_apply_mic" : "audio_room_close_apply_mic");
                        ((RoomApplyMicroPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) r0).ॿशऔठ.ओथऱछ()).m٥٦٠٦(z2);
                        break;
                    case 1:
                        C٣٥٠٨ r1 = MicroAudioApplyListDialog.f٤٤١٧;
                        r0.getDialogManager().ॺटॸऎ(r0.getString(R.string.medal_rule_title), r0.getString(R.string.audio_micro_apply_rule_tip), true, (इॡॵग) null);
                        break;
                    default:
                        C٣٥٠٨ r5 = MicroAudioApplyListDialog.f٤٤١٧;
                        r0.dismiss();
                        break;
                }
            }
        });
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
        ((RoomApplyMicroPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٦٠٥(this.f٤٢٠٣);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final BaseQuickAdapter mo٥٥٣٢() {
        return new MultiMicroApplyAdapter(2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٤٢٣٩(MicroApplyInfo microApplyInfo, int i, boolean z) {
        FirebaseStatisticManager.onFirebaseEvent(z ? "audio_room_agree_apply_mic" : "audio_room_reject_apply_mic");
        if (!z || AvRoomDataManager.get().isHaveEmptyMicroOnAudioRoom()) {
            ((RoomApplyMicroPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٦٠٧(microApplyInfo, i, z);
        } else {
            C١٣٠٧.m٣٥٤٠(1, getString(R.string.audio_micro_no_empty_mic));
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٤() {
        ((RoomApplyMicroPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٦٠٥(this.f٤٢٠٣);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.cw;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٤٢٤٢(boolean z) {
        this.f٤٤١٩ = z;
        m٤٢٤٦().switchMicro.setImageResource(this.f٤٤١٩ ? R.mipmap.o6 : R.mipmap.o5);
        String string = getString(this.f٤٤١٩ ? R.string.audio_micro_apply_list_empty : R.string.audio_micro_apply_list_can_not);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.f٤٤٢٢ = string;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٦() {
        ((RoomApplyMicroPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٦٠٥(this.f٤٢٠٣);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.presenter.applyMicro.InterfaceC١٦٣٠
    public final void mo٥٦٠٨(List list) {
        m٤٠٤٢(this.f٤٤٢٢, R.mipmap.a11, list);
        String string = getString(R.string.link_to_micro_member_count, Integer.valueOf(((MultiMicroApplyAdapter) this.f٤١٩٨).getData().size()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        m٤٢٤٦().tvNum.setText(string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.presenter.applyMicro.InterfaceC١٦٣٠
    public final void mo٥٦٠٩(int i) throws IllegalStateException, IllegalArgumentException {
        ((MultiMicroApplyAdapter) this.f٤١٩٨).remove(i);
        List<MicroApplyInfo> data = ((MultiMicroApplyAdapter) this.f٤١٩٨).getData();
        if (data.size() > 0) {
            data = null;
        }
        if (data != null) {
            ॺलऎऑ chatRoomEventObservable = IMNetEaseManager.get().getChatRoomEventObservable();
            RoomEvent event = new RoomEvent().setEvent(57);
            RoomMicroApplyInfo roomMicroApplyInfo = new RoomMicroApplyInfo();
            roomMicroApplyInfo.setTotal(0);
            Unit unit = Unit.ओथऱछ;
            chatRoomEventObservable.onNext(event.setRoomMicroApplyInfo(roomMicroApplyInfo));
            showNoData(R.mipmap.a11, getString(R.string.no_people_apply_connect));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DialogAudioMicroApplyListBinding m٤٢٤٦() {
        return this.f٤٤٢١.ओथऱछ(this, f٤٤١٨[0]);
    }

    @Override // com.dika.mobile.room.presenter.applyMicro.InterfaceC١٦٣٠
    public final void mo٥٦١٠(boolean z) {
        m٤٢٤٢(z);
        this.f٤٢٠٣ = 1;
        ((RoomApplyMicroPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٦٠٥(this.f٤٢٠٣);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٨(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        m٤٢٤٦().tvNum.setText(getString(R.string.link_to_micro_member_count, 0));
        m٤٢٤٢(AvRoomDataManager.get().getIsCanConnectMic());
        ((RoomApplyMicroPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٦٠٥(1);
        IMNetEaseManager.get().subscribeChatRoomEventObservable(new C٣٤١٨(this, 9), this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦١٥٨() {
        return 80;
    }
}