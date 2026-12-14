package com.dika.mobile.room.avroom.activity;

import android.support.v4.media.session.AbstractC٠٠٠٠;
import android.view.View;
import androidx.work.C١١٦٧;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.activity.AbstractC١٤٤٢;
import com.dika.mobile.room.avroom.adapter.audio.AudioRoomBlackAdapter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.room.presenter.RoomBlackPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomBlackView;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٠١٨.AbstractC٢٤٤٠;

@CreatePresenter(RoomBlackPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats), Room Moderator / Banned / Blacklisted
 * Domain Role Signals: RoomBlackPresenter
 */
public final class AudioRoomBlackListActivity extends AbstractC١٤٤٢ implements IRoomBlackView {

    public static final /* synthetic */ int f٤٢٨٥ = 0;

    public int f٤٢٨٦;

    public final void makeBlackListSuccess(String str, boolean z) throws IllegalStateException, IllegalArgumentException {
        if (str == null || str.length() == 0) {
            return;
        }
        List<IMChatRoomMember> data = ((AudioRoomBlackAdapter) this.f٤١٦٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty()) {
            data = null;
        }
        if (data != null) {
            hideStatus();
            ListIterator listIterator = data.listIterator();
            while (listIterator.hasNext()) {
                if (Intrinsics.ओथऱछ(((IMChatRoomMember) listIterator.next()).getAccount(), str)) {
                    listIterator.remove();
                }
            }
            ((AudioRoomBlackAdapter) this.f٤١٦٨).notifyDataSetChanged();
            if (data.isEmpty()) {
                showNoData(getString(R.string.black_list_not_set));
            }
        } else {
            showNoData(getString(R.string.black_list_not_set));
        }
        toast(getString(R.string.black_operate_success));
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        IMChatRoomMember iMChatRoomMember;
        List<IMChatRoomMember> data = ((AudioRoomBlackAdapter) this.f٤١٦٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (iMChatRoomMember = (IMChatRoomMember) data.get(i)) == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.arc) {
            getDialogManager().ऍरछय(AbstractC٠٠٠٠.m١٠(getString(R.string.black_will), iMChatRoomMember.getNick(), getString(R.string.black_list_remove_tip)), true, new C١١٦٧(25, this, iMChatRoomMember));
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        IMChatRoomMember iMChatRoomMember;
        List<IMChatRoomMember> data = ((AudioRoomBlackAdapter) this.f٤١٦٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (iMChatRoomMember = (IMChatRoomMember) data.get(i)) == null) {
            return;
        }
        ऐसधर.यॿळप(this, iMChatRoomMember.getLongAccount());
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onReloadData() {
        getMvpPresenter().queryNormalListFromIm(this.f٤٢٨٦);
    }

    public final void queryNormalListResult(List list) throws IllegalStateException, IllegalArgumentException {
        m٣٩٦٧(getString(R.string.black_list_not_set), 0, list);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٤١٥١(boolean z) {
        BaseQuickAdapter baseQuickAdapter;
        int size = 0;
        if (!z && (baseQuickAdapter = this.f٤١٦٨) != null && !AbstractC٢٤٤٠.m٨٣٤٨(((AudioRoomBlackAdapter) baseQuickAdapter).getData())) {
            size = ((AudioRoomBlackAdapter) this.f٤١٦٨).getData().size() + 1;
        }
        this.f٤٢٨٦ = size;
        getMvpPresenter().queryNormalListFromIm(this.f٤٢٨٦);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final String mo٦٤٤٠() {
        String string = getString(R.string.room_black_list);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤١() {
        getMvpPresenter().queryNormalListFromIm(this.f٤٢٨٦);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٦() {
        ((AudioRoomBlackAdapter) this.f٤١٦٨).setOnItemChildClickListener(this);
        ((AudioRoomBlackAdapter) this.f٤١٦٨).setOnItemClickListener(this);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final BaseQuickAdapter mo٦٤٤٧() {
        return new AudioRoomBlackAdapter();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}