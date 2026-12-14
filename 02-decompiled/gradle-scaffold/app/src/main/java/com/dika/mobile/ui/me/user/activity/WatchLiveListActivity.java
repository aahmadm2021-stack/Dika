package com.dika.mobile.ui.me.user.activity;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.activity.AbstractC١٤٤٢;
import com.dika.mobile.base.fragment.ViewOnClickListenerC١٤٤٨;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.dika.mobile.ui.me.user.adapter.WatchLiveAdapter;
import com.google.android.gms.auth.api.signin.internal.C١٨١٤;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.user.WatchHistoryInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import p٠١٨.AbstractC٢٤٤٠;
import p١٨٩.InterfaceC٣٣٨٧;
import p١٩٥.C٣٤١٦;
import p٢٨٤.AbstractC٣٨٦٨;

@CreatePresenter(MinePresenter.class)
@Metadata
public final class WatchLiveListActivity extends AbstractC١٤٤٢ implements InterfaceC٣٣٨٧ {

    public static final /* synthetic */ int f٦٦٤٧ = 0;

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        WatchHistoryInfo watchHistoryInfo;
        if (m٣٩٧٤()) {
            return;
        }
        List data = ((WatchLiveAdapter) this.f٤١٦٨).getData();
        if (i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (watchHistoryInfo = (WatchHistoryInfo) data.get(i)) == null) {
            return;
        }
        getDialogManager().अधबह();
        ((MinePresenter) getMvpPresenter()).m٦٠٧٦(watchHistoryInfo, i);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        WatchHistoryInfo watchHistoryInfo;
        if (!m٣٩٧٤()) {
            List data = ((WatchLiveAdapter) this.f٤١٦٨).getData();
            RoomInfo roomInfo = null;
            if (i < 0 || i >= data.size()) {
                data = null;
            }
            if (data != null && (watchHistoryInfo = (WatchHistoryInfo) data.get(i)) != null) {
                RoomInfo livingRoom = watchHistoryInfo.getLivingRoom();
                if (livingRoom != null) {
                    if (livingRoom.getUid() > 0 && AvRoomDataManager.get().isValidRoomType(livingRoom.getType())) {
                        roomInfo = livingRoom;
                    }
                    if (roomInfo != null) {
                        यईमज.ओथऱछ.छबऩआ(this, roomInfo.getUid(), roomInfo.getType(), 0, 120);
                        return;
                    }
                }
                ऐसधर.यॿळप(this, watchHistoryInfo.getUid());
            }
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onReloadData() {
        ((MinePresenter) getMvpPresenter()).m٦٠٩٦(this.f٤١٦٩);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٢٧٦() {
        RecyclerView recyclerView = this.f٤١٦٥;
        C٣٤١٦ r2 = new C٣٤١٦(new C١٨١٤(this, 21));
        r2.f١٢٦٠٣ = AbstractC٢٤٤٠.m٨٣٣٩(this, 50.0f);
        r2.f١٢٦٠٠ = !org.slf4j.helpers.ञड़ख़ॡ.अरचॶ(this);
        int color = AbstractC٣٨٦٨.getColor(this, R.color.white);
        r2.f١٢٥٩٩ = color;
        r2.f١٢٦٠٢.setColor(color);
        recyclerView.addItemDecoration(r2);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final String mo٦٤٤٠() {
        String string = getString(R.string.menu_history);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤١() {
        ((MinePresenter) getMvpPresenter()).m٦٠٩٦(this.f٤١٦٩);
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠٠٩٤(List list) throws IllegalStateException, IllegalArgumentException {
        int i = 0;
        m٣٩٦٧(getString(R.string.empty_watch_history_list_tip), 0, list);
        AppToolBar appToolBar = this.f٤١٦٧;
        if (!AbstractC٢٤٤٠.m٨٣٤٧(list) && ((WatchLiveAdapter) this.f٤١٦٨).getData().size() <= 0) {
            i = 8;
        }
        appToolBar.setRightTitleBtnVisibility(i);
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٠٤() throws IllegalStateException, IllegalArgumentException {
        this.f٤١٦٩ = 1;
        this.f٤١٦٧.setRightTitleBtnVisibility(8);
        m٣٩٦٧(getString(R.string.empty_watch_history_list_tip), 0, EmptyList.INSTANCE);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٤() {
        ((MinePresenter) getMvpPresenter()).m٦٠٩٦(this.f٤١٦٩);
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١١٣(WatchHistoryInfo watchHistoryInfo, int i) {
        WatchHistoryInfo watchHistoryInfo2;
        Intrinsics.checkNotNullParameter(watchHistoryInfo, "historyInfo");
        WatchLiveAdapter watchLiveAdapter = (WatchLiveAdapter) this.f٤١٦٨;
        watchLiveAdapter.getClass();
        Intrinsics.checkNotNullParameter(watchHistoryInfo, "historyInfo");
        List data = watchLiveAdapter.getData();
        if (i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (watchHistoryInfo2 = (WatchHistoryInfo) data.get(i)) == null) {
            return;
        }
        WatchHistoryInfo watchHistoryInfo3 = watchHistoryInfo.getUid() == watchHistoryInfo2.getUid() ? watchHistoryInfo2 : null;
        if (watchHistoryInfo3 != null) {
            watchHistoryInfo3.setFollow(true);
            Unit unit = Unit.ओथऱछ;
            watchLiveAdapter.setData(i, watchHistoryInfo3);
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٥(AppToolBar appToolBar) {
        Intrinsics.checkNotNullParameter(appToolBar, "toolbar");
        appToolBar.setRightBtnImage(R.mipmap.uc);
        appToolBar.setRightImageBtnVisibility(0);
        appToolBar.setOnRightBtnClickListener(new ViewOnClickListenerC١٤٤٨(this, 21));
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٦() {
        ((WatchLiveAdapter) this.f٤١٦٨).setOnItemClickListener(this);
        ((WatchLiveAdapter) this.f٤١٦٨).setOnItemChildClickListener(this);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final BaseQuickAdapter mo٦٤٤٧() {
        return new WatchLiveAdapter();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}