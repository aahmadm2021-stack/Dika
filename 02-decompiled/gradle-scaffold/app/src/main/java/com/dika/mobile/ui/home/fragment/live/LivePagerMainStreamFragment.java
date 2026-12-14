package com.dika.mobile.ui.home.fragment.live;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.model.C١٤٦١;
import com.dika.mobile.presenter.home.HomePresenter;
import com.dika.mobile.presenter.home.IHomeView;
import com.dika.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.dika.mobile.ui.home.adpater.LiveStreamRecyclerAdapter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p٠١٨.AbstractC٢٤٤٠;
import यईमज.ओथऱछ;

@CreatePresenter(HomePresenter.class)
@Metadata
public final class LivePagerMainStreamFragment extends AbstractC١٤٥٠<LiveStreamRecyclerAdapter, IHomeView, HomePresenter> implements IHomeView, BaseQuickAdapter.OnItemClickListener {

    public static final /* synthetic */ ऴइवम[] f٦٣٢٩;

    public final थछबॼ f٦٣٣٠ = new थछबॼ();

    static {
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(LivePagerMainStreamFragment.class, "_delegate", "get_delegate()Lcom/dika/mobile/ui/home/fragment/live/HomePageLiveStreamFragmentDelegate;", 0);
        छऎएध.ओथऱछ.getClass();
        f٦٣٢٩ = new ऴइवम[]{mutablePropertyReference1Impl};
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RoomInfo roomInfo;
        List<HomeRoom> data = ((LiveStreamRecyclerAdapter) this.f٤١٨٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (roomInfo = (HomeRoom) data.get(i)) == null) {
            return;
        }
        RoomInfo roomInfo2 = ((HomeRoom) roomInfo).itemType == 0 ? roomInfo : null;
        if (roomInfo2 != null) {
            FirebaseStatisticManager.onFirebaseEvent("click_popular_access_room");
            Context context = this.mContext;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            ओथऱछ.छबऩआ(context, roomInfo2.getUid(), roomInfo2.getType(), roomInfo2.getGameType(), 96);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        if (((LivePagerFragment) this.f٦٣٣٠.ओथऱछ(this, f٦٣٢٩[0])) != null) {
            C١٤٦١.m٤٠٧٠().m٤٠٧٣();
        }
        FirebaseStatisticManager.onFirebaseEvent("access_homepage");
        ((HomePresenter) getMvpPresenter()).getHomeVideoRoomList(this.f٤١٨٥);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.presenter.home.IHomeView
    public final void onLiveVideoRoomSucceed(List list) {
        m٤٠١٥(getString(R.string.has_no_room), 0, list);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٥() {
        int i = AbstractC٢٤٤٠.m٨٣٣٩(this.mContext, 7.0f);
        this.f٤١٩٠.setPadding(i, 0, i, 0);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٦() {
        ((HomePresenter) getMvpPresenter()).getHomeVideoRoomList(this.f٤١٨٥);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠, androidx.swiperefreshlayout.widget.InterfaceC٠٩٦٦
    public final void mo٨٨٤٣() {
        if (((LivePagerFragment) this.f٦٣٣٠.ओथऱछ(this, f٦٣٢٩[0])) != null) {
            C١٤٦١.m٤٠٧٠().m٤٠٧٣();
        }
        super.mo٨٨٤٣();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        if (((LivePagerFragment) this.f٦٣٣٠.ओथऱछ(this, f٦٣٢٩[0])) != null) {
            C١٤٦١.m٤٠٧٠().m٤٠٧٣();
        }
        ((HomePresenter) getMvpPresenter()).getHomeVideoRoomList(this.f٤١٨٥);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final AbstractC٠٧٦٨ mo٦٤٦٤() {
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new NoBugGridLayoutManager(context, 2);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
        ((LiveStreamRecyclerAdapter) this.f٤١٨٨).setOnItemClickListener(this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        return new LiveStreamRecyclerAdapter();
    }
}