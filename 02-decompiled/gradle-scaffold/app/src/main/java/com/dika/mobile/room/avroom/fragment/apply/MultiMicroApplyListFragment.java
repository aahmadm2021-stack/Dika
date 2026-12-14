package com.dika.mobile.room.avroom.fragment.apply;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.room.avroom.adapter.multi.MultiMicroApplyAdapter;
import com.dika.mobile.room.presenter.applyMicro.InterfaceC١٦٣٠;
import com.dika.mobile.room.presenter.applyMicro.RoomApplyMicroPresenter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.room.MicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import io.reactivex.subjects.ॺलऎऑ;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p٠٣٧.C٢٦٣٤;

@CreatePresenter(RoomApplyMicroPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience
 * Domain Role Signals: MultiMicroApplyAdapter, MultiMicroApplyListFragment
 */
public final class MultiMicroApplyListFragment extends AbstractC١٤٥٠<MultiMicroApplyAdapter, InterfaceC١٦٣٠, RoomApplyMicroPresenter> implements InterfaceC١٦٣٠, BaseQuickAdapter.OnItemChildClickListener {

    public long f٤٥٠٣;

    public long f٤٥٠٤ = -1;

    public int f٤٥٠٥ = -1;

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MicroApplyInfo microApplyInfo;
        int i2;
        if (m٤٠٠٥()) {
            return;
        }
        List<MicroApplyInfo> data = ((MultiMicroApplyAdapter) this.f٤١٨٨).getData();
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
        if (microApplyInfo.getUid() != this.f٤٥٠٤ || i2 != this.f٤٥٠٥ || jCurrentTimeMillis - this.f٤٥٠٣ >= 500) {
            Integer numValueOf2 = view != null ? Integer.valueOf(view.getId()) : null;
            if (numValueOf2 != null && numValueOf2.intValue() == R.id.b4f) {
                m٤٣٦٨(microApplyInfo, i, true);
            } else if (numValueOf2 != null && numValueOf2.intValue() == R.id.tv_reject) {
                m٤٣٦٨(microApplyInfo, i, false);
            }
        }
        this.f٤٥٠٤ = microApplyInfo.getUid();
        this.f٤٥٠٥ = i2;
        this.f٤٥٠٣ = jCurrentTimeMillis;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٥() {
        IMNetEaseManager.get().subscribeChatRoomEventObservable(new C٢٦٣٤(this, 6), this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٦() {
        ((RoomApplyMicroPresenter) getMvpPresenter()).m٥٦٠٥(this.f٤١٨٥);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        ((RoomApplyMicroPresenter) getMvpPresenter()).m٥٦٠٥(this.f٤١٨٥);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٤٣٦٨(MicroApplyInfo microApplyInfo, int i, boolean z) {
        if (!z || AvRoomDataManager.get().isHaveEmptyMicroOnMultiVideoRoom()) {
            ((RoomApplyMicroPresenter) getMvpPresenter()).m٥٦٠٧(microApplyInfo, i, z);
        } else {
            toast(getString(R.string.no_empty_mic));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.presenter.applyMicro.InterfaceC١٦٣٠
    public final void mo٥٦٠٨(List list) {
        m٤٠١٥(getString(R.string.no_people_apply_connect), R.mipmap.a11, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.presenter.applyMicro.InterfaceC١٦٣٠
    public final void mo٥٦٠٩(int i) throws IllegalStateException, IllegalArgumentException {
        ((MultiMicroApplyAdapter) this.f٤١٨٨).remove(i);
        List<MicroApplyInfo> data = ((MultiMicroApplyAdapter) this.f٤١٨٨).getData();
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

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
        ((MultiMicroApplyAdapter) this.f٤١٨٨).setOnItemChildClickListener(this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٠٩() {
        ((RoomApplyMicroPresenter) getMvpPresenter()).m٥٦٠٥(this.f٤١٨٥);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        return new MultiMicroApplyAdapter(2);
    }
}