package com.dika.mobile.room.avroom.activity;

import android.support.v4.media.session.AbstractC٠٠٠٠;
import android.view.View;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.activity.AbstractC١٤٤٢;
import com.dika.mobile.room.avroom.adapter.set.RoomManagerListAdapter;
import com.dika.mobile.room.avroom.fragment.video.C١٤٩٥;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.room.presenter.RoomManagerPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomManagerView;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@CreatePresenter(RoomManagerPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Room Moderator / Banned / Blacklisted
 * Domain Role Signals: RoomManagerListAdapter, RoomManagerPresenter, RoomManagerListActivity
 * Key Role Branches:
 *   - L50 [Moderator / Ban]: if (((RoomManagerListAdapter) this.f٤١٦٨).getData().isEmpty()) {
 */
public final class RoomManagerListActivity extends AbstractC١٤٤٢ implements IRoomManagerView {

    public static final /* synthetic */ int f٤٣١٥ = 0;

    public final void markManagerListSuccess(int i, String str) throws IllegalStateException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(str, "uid");
        List<IMChatRoomMember> data = ((RoomManagerListAdapter) this.f٤١٦٨).getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        Iterator it = data.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (Intrinsics.ओथऱछ(((IMChatRoomMember) it.next()).getAccount(), str)) {
                break;
            } else {
                i2++;
            }
        }
        Number numberValueOf = Integer.valueOf(i2);
        if (i2 < 0) {
            numberValueOf = null;
        }
        if (numberValueOf != null) {
            ((RoomManagerListAdapter) this.f٤١٦٨).m٤٢٢٥(numberValueOf.intValue());
            if (((RoomManagerListAdapter) this.f٤١٦٨).getData().isEmpty()) { // [ROLE: Moderator / Ban]
                showNoData(getString(R.string.room_manager_not_set));
            }
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        IMChatRoomMember iMChatRoomMember;
        List<IMChatRoomMember> data = ((RoomManagerListAdapter) this.f٤١٦٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (iMChatRoomMember = (IMChatRoomMember) data.get(i)) == null) {
            return;
        }
        getDialogManager().ऍरछय(AbstractC٠٠٠٠.m١٠(getString(R.string.black_will), iMChatRoomMember.getNick(), getString(R.string.remove_manager_list)), true, new C١٤٩٥(this, i, iMChatRoomMember, 3));
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        IMChatRoomMember iMChatRoomMember;
        List<IMChatRoomMember> data = ((RoomManagerListAdapter) this.f٤١٦٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (iMChatRoomMember = (IMChatRoomMember) data.get(i)) == null) {
            return;
        }
        String account = iMChatRoomMember.getAccount();
        Intrinsics.checkNotNullExpressionValue(account, "getAccount(...)");
        ऐसधर.यॿळप(this, Long.parseLong(account));
    }

    public final void queryManagerListSuccess(List list) throws IllegalStateException, IllegalArgumentException {
        m٣٩٦٧(getString(R.string.room_manager_not_set), 0, list);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final String mo٦٤٤٠() {
        String string = getString(R.string.team_admin);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤١() {
        getMvpPresenter().queryManagerList();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٤() {
        getMvpPresenter().queryManagerList();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final AbstractC٠٧٦٨ mo٤١٨٣() {
        return new LinearLayoutManager();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٦() {
        ((RoomManagerListAdapter) this.f٤١٦٨).setOnItemClickListener(this);
        ((RoomManagerListAdapter) this.f٤١٦٨).setOnItemChildClickListener(this);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final BaseQuickAdapter mo٦٤٤٧() {
        return new RoomManagerListAdapter();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final boolean mo٦١٠٧() {
        return false;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}