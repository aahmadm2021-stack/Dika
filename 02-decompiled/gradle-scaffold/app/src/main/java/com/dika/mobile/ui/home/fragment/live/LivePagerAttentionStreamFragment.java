package com.dika.mobile.ui.home.fragment.live;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import androidx.recyclerview.widget.C٠٧٧١;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.C١٤٢٨;
import com.bumptech.glide.InterfaceC١٤٣٣;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.presenter.home.HomePresenter;
import com.dika.mobile.presenter.home.IHomeView;
import com.dika.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.dika.mobile.ui.home.adpater.LivePagerAttentionAdapter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.glide.रझॵऋ;
import com.tongdaxing.erban.libcommon.glide.ॺलऎऑ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.constant.Constants;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import com.turingfd.sdk.pri_mini.ऐसधर;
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
public final class LivePagerAttentionStreamFragment extends AbstractC١٤٥٠<LivePagerAttentionAdapter, IHomeView, HomePresenter> implements IHomeView, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener {

    public C٠٧٧١ f٦٣١٨;

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.gi;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        RecyclerView recyclerView;
        C٠٧٧١ r0 = this.f٦٣١٨;
        if (r0 != null && (recyclerView = this.f٤١٩٠) != null) {
            recyclerView.removeOnScrollListener(r0);
        }
        this.f٦٣١٨ = null;
        ॺलऎऑ r1 = रझॵऋ.ॻड़इर(this);
        View view = this.mView;
        r1.getClass();
        r1.m٣٨٩٤(new C١٤٢٨(view));
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.presenter.home.IHomeView
    public final void onHomeAttentionListSuccess(List list) throws IllegalStateException, IllegalArgumentException {
        hideStatus();
        boolean z = AbstractC٢٤٤٠.m٨٣٤٧(list);
        int i = this.f٤١٨٩;
        if (!z) {
            if (this.f٤١٨٥ != i) {
                if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                    ((LivePagerAttentionAdapter) this.f٤١٨٨).loadMoreEnd(true);
                    return;
                } else {
                    this.f٤١٨٥--;
                    ((LivePagerAttentionAdapter) this.f٤١٨٨).loadMoreFail();
                    return;
                }
            }
            ((LivePagerAttentionAdapter) this.f٤١٨٨).setNewData(null);
            this.f٤١٨٧.setRefreshing(false);
            this.f٤١٩٠.smoothScrollToPosition(0);
            if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                showNoData(0, getString(R.string.has_no_room));
                return;
            } else {
                showNetworkErr();
                return;
            }
        }
        if (this.f٤١٨٥ == i) {
            this.f٤١٨٧.setRefreshing(false);
            ((LivePagerAttentionAdapter) this.f٤١٨٨).setNewData(list);
            ((LivePagerAttentionAdapter) this.f٤١٨٨).disableLoadMoreIfNotFullPage(this.f٤١٩٠);
            return;
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                HomeRoom homeRoom = (HomeRoom) it.next();
                List<T> data = ((LivePagerAttentionAdapter) this.f٤١٨٨).getData();
                Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                if (data == 0 || !data.isEmpty()) {
                    Iterator it2 = data.iterator();
                    do {
                        if (it2.hasNext()) {
                        }
                    } while (((HomeRoom) it2.next()).getRoomId() != homeRoom.getRoomId());
                }
                arrayList.add(homeRoom);
            }
            ((LivePagerAttentionAdapter) this.f٤١٨٨).addData((Collection) arrayList);
        }
        ((LivePagerAttentionAdapter) this.f٤١٨٨).loadMoreComplete();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HomeRoom homeRoom;
        if (m٤٠٠٥() || (homeRoom = (HomeRoom) ((LivePagerAttentionAdapter) this.f٤١٨٨).getData().get(i)) == null) {
            return;
        }
        if (view == null || view.getId() != R.id.a94) {
            homeRoom = null;
        }
        if (homeRoom != null) {
            Constants.SHOW_RECOMMEND_ROOM = Boolean.FALSE;
            ((LivePagerAttentionAdapter) this.f٤١٨٨).m٥٨٩٨(i);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HomeRoom homeRoom;
        if (m٤٠٠٥() || (homeRoom = (HomeRoom) ((LivePagerAttentionAdapter) this.f٤١٨٨).getData().get(i)) == null) {
            return;
        }
        if (homeRoom.itemType != 0) {
            homeRoom = null;
        }
        if (homeRoom != null) {
            if (homeRoom.itemType != 0) {
                ऐसधर.यॿळप(this.mContext, homeRoom.getUid());
                return;
            }
            Context context = this.mContext;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            ओथऱछ.छबऩआ(context, homeRoom.getUid(), homeRoom.getType(), 0, 120);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        ((HomePresenter) getMvpPresenter()).getRoomAttention(this.f٤١٨٥);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final boolean mo٦٤٨٤() {
        return false;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٥() {
        int i = AbstractC٢٤٤٠.m٨٣٣٩(this.mContext, 16.0f);
        this.f٤١٩٠.setPadding(i, 0, i, 0);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٦() {
        onLazyLoadData();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        onLazyLoadData();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final AbstractC٠٧٦٨ mo٦٤٦٤() {
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new NoBugGridLayoutManager(context, 2);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
        C٠٧٧١ r0 = new C٠٧٧١(रझॵऋ.ॻड़इर(this), (InterfaceC١٤٣٣) this.f٤١٨٨, new C٤٢٥٤());
        this.f٦٣١٨ = r0;
        this.f٤١٩٠.addOnScrollListener(r0);
        ((LivePagerAttentionAdapter) this.f٤١٨٨).setOnItemChildClickListener(this);
        ((LivePagerAttentionAdapter) this.f٤١٨٨).setOnItemClickListener(this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        return new LivePagerAttentionAdapter();
    }
}