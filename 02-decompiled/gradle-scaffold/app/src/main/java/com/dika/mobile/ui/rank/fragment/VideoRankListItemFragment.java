package com.dika.mobile.ui.rank.fragment;

import com.dika.mobile.R;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.presenter.rankinglist.IRankingListView;
import com.dika.mobile.presenter.rankinglist.RankingListPresenter;
import com.dika.mobile.ui.rank.adapter.VideoRankListAdapter;
import com.dika.mobile.ui.widget.RoomRankHeadView;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.bean.rank.RoomRankInfo;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import p٠١٨.AbstractC٢٤٤٠;
import ॶॹय़ढ़.अधबह;

@CreatePresenter(RankingListPresenter.class)
@Metadata
public final class VideoRankListItemFragment extends AbstractC١٤٥٠<VideoRankListAdapter, IRankingListView, RankingListPresenter> implements IRankingListView, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener {

    public RoomRankHeadView f٦٩٤٩;

    public View f٦٩٥٠;

    public List f٦٩٥١;

    public ImageView f٦٩٥٢;

    public long f٦٩٥٣;

    public Integer f٦٩٥٤;

    public int f٦٩٥٥;

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.gr;
    }

    @Override // com.dika.mobile.presenter.rankinglist.IRankingListView
    public final void onGetVideoRankListResult(List list) throws IllegalStateException, IllegalArgumentException {
        if (list == null || list.isEmpty()) {
            m٦٤٨٨(EmptyList.INSTANCE, true);
            this.f٦٩٥١ = null;
        } else if (list.size() > 3) {
            List list2 = CollectionsKt.नखऴॴ(list, अधबह.रझॵऋ(3, list.size()));
            this.f٦٩٥١ = CollectionsKt.नखऴॴ(list, अधबह.रझॵऋ(0, 3));
            m٦٤٨٨(list2, true);
        } else {
            this.f٦٩٥١ = list;
            m٦٤٨٨(EmptyList.INSTANCE, false);
        }
        List<? extends RoomRankInfo> list3 = this.f٦٩٥١;
        if (list3 != null) {
            if (list3.isEmpty()) {
                list3 = null;
            }
            if (list3 != null) {
                View view = this.f٦٩٥٠;
                if (view == null) {
                    Intrinsics.थछबॼ("mBlankTop");
                    throw null;
                }
                ॺलऎऑ.ङछॿश(view);
                RoomRankHeadView roomRankHeadView = this.f٦٩٤٩;
                if (roomRankHeadView == null) {
                    Intrinsics.थछबॼ("mHeadView");
                    throw null;
                }
                ॺलऎऑ.ढऒॶख़(roomRankHeadView);
                ImageView imageView = this.f٦٩٥٢;
                if (imageView == null) {
                    Intrinsics.थछबॼ("mBg");
                    throw null;
                }
                ॺलऎऑ.ढऒॶख़(imageView);
                RoomRankHeadView roomRankHeadView2 = this.f٦٩٤٩;
                if (roomRankHeadView2 != null) {
                    roomRankHeadView2.setTop3Data(list3);
                    return;
                } else {
                    Intrinsics.थछबॼ("mHeadView");
                    throw null;
                }
            }
        }
        View view2 = this.f٦٩٥٠;
        if (view2 == null) {
            Intrinsics.थछबॼ("mBlankTop");
            throw null;
        }
        ॺलऎऑ.ढऒॶख़(view2);
        RoomRankHeadView roomRankHeadView3 = this.f٦٩٤٩;
        if (roomRankHeadView3 == null) {
            Intrinsics.थछबॼ("mHeadView");
            throw null;
        }
        ॺलऎऑ.ङछॿश(roomRankHeadView3);
        ImageView imageView2 = this.f٦٩٥٢;
        if (imageView2 != null) {
            ॺलऎऑ.ङछॿश(imageView2);
        } else {
            Intrinsics.थछबॼ("mBg");
            throw null;
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        this.f٦٩٥٣ = bundle != null ? bundle.getLong("queryUid", 0L) : 0L;
        if (bundle != null) {
            bundle.getInt("type", 0);
        }
        this.f٦٩٥٥ = bundle != null ? bundle.getInt("dateType", 0) : 0;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        BaseQuickAdapter baseQuickAdapter2 = this.f٤١٨٨;
        VideoRankListAdapter videoRankListAdapter = (VideoRankListAdapter) baseQuickAdapter2;
        if (baseQuickAdapter2 == null || !AbstractC٢٤٤٠.m٨٣٤٧(baseQuickAdapter2.getData()) || i < 0 || i >= videoRankListAdapter.getData().size()) {
            baseQuickAdapter2 = null;
        }
        VideoRankListAdapter videoRankListAdapter2 = (VideoRankListAdapter) baseQuickAdapter2;
        if (videoRankListAdapter2 == null || ((RoomRankInfo) videoRankListAdapter2.getData().get(i)) == null || view == null) {
            return;
        }
        view.getId();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RoomRankInfo roomRankInfo;
        BaseQuickAdapter baseQuickAdapter2 = this.f٤١٨٨;
        VideoRankListAdapter videoRankListAdapter = (VideoRankListAdapter) baseQuickAdapter2;
        if (baseQuickAdapter2 == null || !AbstractC٢٤٤٠.m٨٣٤٧(baseQuickAdapter2.getData()) || i < 0 || i >= videoRankListAdapter.getData().size()) {
            baseQuickAdapter2 = null;
        }
        VideoRankListAdapter videoRankListAdapter2 = (VideoRankListAdapter) baseQuickAdapter2;
        if (videoRankListAdapter2 == null || (roomRankInfo = (RoomRankInfo) videoRankListAdapter2.getData().get(i)) == null) {
            return;
        }
        ऐसधर.यॿळप(this.mContext, roomRankInfo.getCtrbUid());
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        ((RankingListPresenter) getMvpPresenter()).getVideoRankList(this.f٦٩٥٥, this.f٦٩٥٣);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final boolean mo٦٤٨٤() {
        return false;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٥() {
        this.f٦٩٥٠ = this.mView.findViewById(R.id.blank_top);
        this.f٦٩٥٢ = this.mView.findViewById(R.id.g0);
        this.f٦٩٤٩ = this.mView.findViewById(R.id.a1g);
        Integer num = this.f٦٩٥٤;
        if (num != null) {
            int iIntValue = num.intValue();
            View view = this.f٦٩٥٠;
            if (view == null) {
                Intrinsics.थछबॼ("mBlankTop");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = iIntValue;
            View view2 = this.f٦٩٥٠;
            if (view2 == null) {
                Intrinsics.थछबॼ("mBlankTop");
                throw null;
            }
            view2.setLayoutParams(layoutParams);
            this.f٦٩٥٤ = null;
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٦() {
        ((RankingListPresenter) getMvpPresenter()).getVideoRankList(this.f٦٩٥٥, this.f٦٩٥٣);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        ((RankingListPresenter) getMvpPresenter()).getVideoRankList(this.f٦٩٥٥, this.f٦٩٥٣);
    }

    public final void m٦٤٨٨(List list, boolean z) throws IllegalStateException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(list, "response");
        hideStatus();
        boolean z2 = AbstractC٢٤٤٠.m٨٣٤٧(list);
        int i = this.f٤١٨٩;
        if (z2) {
            if (this.f٤١٨٥ != i) {
                ((VideoRankListAdapter) this.f٤١٨٨).addData((Collection) list);
                ((VideoRankListAdapter) this.f٤١٨٨).loadMoreComplete();
                return;
            } else {
                this.f٤١٨٧.setRefreshing(false);
                ((VideoRankListAdapter) this.f٤١٨٨).setNewData(list);
                ((VideoRankListAdapter) this.f٤١٨٨).disableLoadMoreIfNotFullPage(this.f٤١٩٠);
                return;
            }
        }
        if (this.f٤١٨٥ != i) {
            if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                ((VideoRankListAdapter) this.f٤١٨٨).loadMoreEnd(true);
                return;
            } else {
                this.f٤١٨٥ = this.f٤١٨٥;
                ((VideoRankListAdapter) this.f٤١٨٨).loadMoreFail();
                return;
            }
        }
        ((VideoRankListAdapter) this.f٤١٨٨).setNewData(null);
        this.f٤١٨٧.setRefreshing(false);
        this.f٤١٩٠.smoothScrollToPosition(0);
        if (z) {
            if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                showNoData(0, "");
            } else {
                showNetworkErr();
            }
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
        ((VideoRankListAdapter) this.f٤١٨٨).setOnItemClickListener(this);
        ((VideoRankListAdapter) this.f٤١٨٨).setOnItemChildClickListener(this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        return new VideoRankListAdapter();
    }
}