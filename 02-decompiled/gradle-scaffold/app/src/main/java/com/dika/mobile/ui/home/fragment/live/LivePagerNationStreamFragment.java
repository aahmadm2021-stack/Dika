package com.dika.mobile.ui.home.fragment.live;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import androidx.recyclerview.widget.C٠٧٧١;
import com.bumptech.glide.InterfaceC١٤٣٣;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.presenter.home.HomePresenter;
import com.dika.mobile.presenter.home.IHomeView;
import com.dika.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.dika.mobile.ui.home.adpater.LiveStreamByTagAdapter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.glide.रझॵऋ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٠١٨.AbstractC٢٤٤٠;
import p٣٤٣.C٤٢٥٤;
import यईमज.ओथऱछ;

@CreatePresenter(HomePresenter.class)
@Metadata
public final class LivePagerNationStreamFragment extends AbstractC١٤٥٠<LiveStreamByTagAdapter, IHomeView, HomePresenter> implements IHomeView, BaseQuickAdapter.OnItemClickListener {

    public CountryInfo f٦٣٣١;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.presenter.home.IHomeView
    public final void onGetCountryVideoRoomListResult(List list) throws IllegalStateException, IllegalArgumentException {
        hideStatus();
        boolean z = AbstractC٢٤٤٠.m٨٣٤٧(list);
        int i = this.f٤١٨٩;
        if (!z) {
            if (this.f٤١٨٥ != i) {
                if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                    ((LiveStreamByTagAdapter) this.f٤١٨٨).loadMoreEnd(true);
                    return;
                } else {
                    this.f٤١٨٥--;
                    ((LiveStreamByTagAdapter) this.f٤١٨٨).loadMoreFail();
                    return;
                }
            }
            ((LiveStreamByTagAdapter) this.f٤١٨٨).setNewData(null);
            this.f٤١٨٧.setRefreshing(false);
            this.f٤١٩٠.smoothScrollToPosition(0);
            if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                showNoData(0, getString(R.string.no_user_living));
                return;
            } else {
                showNetworkErr();
                return;
            }
        }
        if (this.f٤١٨٥ == i) {
            this.f٤١٨٧.setRefreshing(false);
            ((LiveStreamByTagAdapter) this.f٤١٨٨).setNewData(list);
            ((LiveStreamByTagAdapter) this.f٤١٨٨).disableLoadMoreIfNotFullPage(this.f٤١٩٠);
            return;
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                HomeRoom homeRoom = (HomeRoom) it.next();
                List<HomeRoom> data = ((LiveStreamByTagAdapter) this.f٤١٨٨).getData();
                Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                if (data == null || !data.isEmpty()) {
                    Iterator it2 = data.iterator();
                    do {
                        if (it2.hasNext()) {
                        }
                    } while (((HomeRoom) it2.next()).getRoomId() != homeRoom.getRoomId());
                }
                arrayList.add(homeRoom);
            }
            ((LiveStreamByTagAdapter) this.f٤١٨٨).addData((Collection) arrayList);
        }
        ((LiveStreamByTagAdapter) this.f٤١٨٨).loadMoreComplete();
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        this.f٦٣٣١ = bundle != null ? (CountryInfo) bundle.getParcelable("NATION_COUNTRY") : null;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HomeRoom homeRoom;
        if (m٤٠٠٥() || (homeRoom = (HomeRoom) ((LiveStreamByTagAdapter) this.f٤١٨٨).getData().get(i)) == null) {
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent("click_nation_access_room");
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        ओथऱछ.छबऩआ(context, homeRoom.getUid(), homeRoom.getType(), homeRoom.getGameType(), 96);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        mo٦٤٨٦();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٥() {
        int i = AbstractC٢٤٤٠.m٨٣٣٩(this.mContext, 16.0f);
        this.f٤١٩٠.setPadding(i, 0, i, 0);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٦() {
        String countryShort;
        HomePresenter homePresenter = (HomePresenter) getMvpPresenter();
        int i = this.f٤١٨٥;
        CountryInfo countryInfo = this.f٦٣٣١;
        if (countryInfo == null || (countryShort = countryInfo.getCountryShort()) == null) {
            countryShort = "";
        }
        homePresenter.getCountryVideoRoom(i, countryShort);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        mo٦٤٨٦();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final AbstractC٠٧٦٨ mo٦٤٦٤() {
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new NoBugGridLayoutManager(context, 2);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
        this.f٤١٩٠.addOnScrollListener(new C٠٧٧١(रझॵऋ.ॻड़इर(this), (InterfaceC١٤٣٣) this.f٤١٨٨, new C٤٢٥٤()));
        ((LiveStreamByTagAdapter) this.f٤١٨٨).setOnItemClickListener(this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        return new LiveStreamByTagAdapter();
    }
}