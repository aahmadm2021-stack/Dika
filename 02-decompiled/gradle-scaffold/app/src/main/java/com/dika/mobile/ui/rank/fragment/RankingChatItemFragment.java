package com.dika.mobile.ui.rank.fragment;

import android.os.Bundle;
import android.view.View;
import com.blankj.utilcode.util.C١٣٠٧;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.presenter.rankinglist.IRankingListView;
import com.dika.mobile.presenter.rankinglist.RankingListPresenter;
import com.dika.mobile.ui.rank.adapter.RankingAdapter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.RankingItemInfo;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@CreatePresenter(RankingListPresenter.class)
@Metadata
public final class RankingChatItemFragment extends AbstractC١٤٥٠<RankingAdapter, IRankingListView, RankingListPresenter> implements IRankingListView, BaseQuickAdapter.OnItemClickListener {

    public int f٦٩٤١;

    public int f٦٩٤٢;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.presenter.rankinglist.IRankingListView
    public final void onGetAudioRoomRankingListResult(List list) {
        m٤٠١٥(getString(R.string.have_no_people_send_gift), 0, list);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        this.f٦٩٤١ = bundle != null ? bundle.getInt("bundle_type", 0) : 0;
        this.f٦٩٤٢ = bundle != null ? bundle.getInt("bundle_data_type", 0) : 0;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RankingItemInfo rankingItemInfo;
        List<RankingItemInfo> data = ((RankingAdapter) this.f٤١٨٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (rankingItemInfo = (RankingItemInfo) data.get(i)) == null) {
            return;
        }
        if (rankingItemInfo.getSvipLv() <= 0 || !rankingItemInfo.isSvipAnonymousEnable()) {
            ऐसधर.यॿळप(this.mContext, rankingItemInfo.getCtrbUid());
        } else {
            C١٣٠٧.m٣٥٤٢(this.mContext.getString(R.string.svip_click_anonymous_user_tip, new Object[]{Integer.valueOf(rankingItemInfo.getSvipLv())}), new Object[0]);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        ((RankingListPresenter) getMvpPresenter()).getRoomRankingList(this.f٦٩٤١, this.f٦٩٤٢);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final boolean mo٦٤٨٤() {
        return false;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٦() {
        ((RankingListPresenter) getMvpPresenter()).getRoomRankingList(this.f٦٩٤١, this.f٦٩٤٢);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        ((RankingListPresenter) getMvpPresenter()).getRoomRankingList(this.f٦٩٤١, this.f٦٩٤٢);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
        ((RankingAdapter) this.f٤١٨٨).setOnItemClickListener(this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        return new RankingAdapter(this.f٦٩٤١);
    }
}