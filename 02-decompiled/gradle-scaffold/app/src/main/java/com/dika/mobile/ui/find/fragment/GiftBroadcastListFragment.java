package com.dika.mobile.ui.find.fragment;

import android.content.Context;
import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.ui.find.adapter.GiftBroadcastAdapter;
import com.dika.mobile.ui.find.presenter.FindInfomationPresenter;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.find.GiftBroadcastInfo;
import com.tongdaxing.xchat_core.bean.home.BannerMergeInfo;
import com.tongdaxing.xchat_core.bean.im.broadcast.bean.GiftBroadcastMessage;
import com.tongdaxing.xchat_core.bean.im.broadcast.core.IGiftBroadcastCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٣٠٣.InterfaceC٤٠٢٦;
import यईमज.ओथऱछ;

@CreatePresenter(FindInfomationPresenter.class)
@Metadata
public final class GiftBroadcastListFragment extends AbstractC١٤٥٠<GiftBroadcastAdapter, InterfaceC٤٠٢٦, FindInfomationPresenter> implements InterfaceC٤٠٢٦ {

    public int f٦٢٨٥;

    public long f٦٢٨٦;

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.gh;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f٦٢٨٥ = arguments != null ? arguments.getInt("GIFT_BROADCAST_TYPE", 0) : 0;
    }

    @CoreEvent(coreClientClass = IGiftBroadcastCoreClient.class)
    public final void onGetGiftBroadcastMessage(GiftBroadcastMessage giftBroadcastMessage) {
        ArrayList arrayList;
        List giftBroadcastInfos;
        if (giftBroadcastMessage == null || (giftBroadcastInfos = giftBroadcastMessage.getGiftBroadcastInfos()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : giftBroadcastInfos) {
                GiftBroadcastInfo giftBroadcastInfo = (GiftBroadcastInfo) obj;
                int i = this.f٦٢٨٥;
                if (i != 0) {
                    if (i == 1) {
                        if (giftBroadcastInfo.getOriginal() == 1 || giftBroadcastInfo.getOriginal() == 2) {
                        }
                    } else if (giftBroadcastInfo.getOriginal() == this.f٦٢٨٥) {
                    }
                }
                arrayList.add(obj);
            }
        }
        Collection collection = m٥٨٧٣(arrayList);
        Collection collection2 = collection.isEmpty() ? null : collection;
        if (collection2 != null) {
            if (((GiftBroadcastAdapter) this.f٤١٨٨).getData().size() == 0) {
                ((GiftBroadcastAdapter) this.f٤١٨٨).setNewData(collection2);
                ((GiftBroadcastAdapter) this.f٤١٨٨).disableLoadMoreIfNotFullPage(this.f٤١٩٠);
            } else {
                ((GiftBroadcastAdapter) this.f٤١٨٨).getData().addAll(0, collection2);
                ((GiftBroadcastAdapter) this.f٤١٨٨).notifyItemRangeInserted(0, collection2.size());
                ((GiftBroadcastAdapter) this.f٤١٨٨).notifyDataSetChanged();
            }
            this.f٦٢٨٦ = ((GiftBroadcastInfo) ((GiftBroadcastAdapter) this.f٤١٨٨).getData().get(0)).getId();
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        ((FindInfomationPresenter) getMvpPresenter()).m٥٨٩١(this.f٦٢٨٥, 0, this.f٦٢٨٦);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final boolean mo٦٤٨٤() {
        return false;
    }

    public final void m٥٨٦٧(int i, long j) {
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        ओथऱछ.छबऩआ(context, j, i, 0, 120);
    }

    public final void m٥٨٦٨(long j) {
        ऐसधर.यॿळप(this.mContext, j);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٦() {
        ((FindInfomationPresenter) getMvpPresenter()).m٥٨٩١(this.f٦٢٨٥, 0, this.f٦٢٨٦);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٣٠٣.InterfaceC٤٠٢٦
    public final void mo١١١٥٠(List list) throws IllegalStateException, IllegalArgumentException {
        hideStatus();
        int size = ((GiftBroadcastAdapter) this.f٤١٨٨).getData().size();
        Collection collection = m٥٨٧٣(list);
        if (collection.isEmpty()) {
            collection = null;
        }
        if (collection != null) {
            if (size == 0) {
                this.f٤١٨٧.setRefreshing(false);
                ((GiftBroadcastAdapter) this.f٤١٨٨).setNewData(collection);
                ((GiftBroadcastAdapter) this.f٤١٨٨).disableLoadMoreIfNotFullPage(this.f٤١٩٠);
            } else {
                this.f٤١٨٧.setRefreshing(false);
                ((GiftBroadcastAdapter) this.f٤١٨٨).getData().addAll(0, collection);
                ((GiftBroadcastAdapter) this.f٤١٨٨).notifyItemRangeInserted(0, collection.size());
                ((GiftBroadcastAdapter) this.f٤١٨٨).notifyDataSetChanged();
                ((GiftBroadcastAdapter) this.f٤١٨٨).loadMoreComplete();
            }
            this.f٦٢٨٦ = ((GiftBroadcastInfo) ((GiftBroadcastAdapter) this.f٤١٨٨).getData().get(0)).getId();
            return;
        }
        if (size != 0) {
            this.f٤١٨٧.setRefreshing(false);
            if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                ((GiftBroadcastAdapter) this.f٤١٨٨).loadMoreEnd(true);
                return;
            } else {
                this.f٤١٨٥--;
                ((GiftBroadcastAdapter) this.f٤١٨٨).loadMoreFail();
                return;
            }
        }
        ((GiftBroadcastAdapter) this.f٤١٨٨).setNewData(null);
        this.f٤١٨٧.setRefreshing(false);
        this.f٤١٩٠.smoothScrollToPosition(0);
        if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
            showNoData(0, getString(R.string.find_title_discoveries_none));
        } else {
            showNetworkErr();
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        ((FindInfomationPresenter) getMvpPresenter()).m٥٨٩١(this.f٦٢٨٥, 0, this.f٦٢٨٦);
    }

    public final ArrayList m٥٨٧٣(List list) {
        List<GiftBroadcastInfo> data = ((GiftBroadcastAdapter) this.f٤١٨٨).getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                if (data.isEmpty()) {
                    arrayList.addAll(list);
                    return arrayList;
                }
                for (GiftBroadcastInfo giftBroadcastInfo : list) {
                    Iterator it = data.iterator();
                    do {
                        if (!it.hasNext()) {
                            arrayList.add(giftBroadcastInfo);
                            break;
                        }
                    } while (!giftBroadcastInfo.equals((GiftBroadcastInfo) it.next()));
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٦٥() {
        this.f٤١٩٠.addItemDecoration(new SpacingDecoration(getResources().getDimensionPixelOffset(R.dimen.dp_16), getResources().getDimensionPixelOffset(R.dimen.dp_12), false));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        GiftBroadcastAdapter giftBroadcastAdapter = new GiftBroadcastAdapter(context);
        giftBroadcastAdapter.f٦٢٧٧ = this;
        return giftBroadcastAdapter;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٥() {
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
    }

    @Override // p٣٠٣.InterfaceC٤٠٢٦
    public final void mo١١١٥١(List list) {
    }

    @Override // p٣٠٣.InterfaceC٤٠٢٦
    public final void mo١١١٥٢(List list) {
    }

    @Override // p٣٠٣.InterfaceC٤٠٢٦
    public final void mo١١١٥٣(BannerMergeInfo bannerMergeInfo) {
    }
}