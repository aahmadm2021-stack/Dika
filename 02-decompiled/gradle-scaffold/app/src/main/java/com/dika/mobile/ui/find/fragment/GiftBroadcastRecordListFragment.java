package com.dika.mobile.ui.find.fragment;

import android.content.Context;
import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.ui.find.adapter.GiftBroadcastRecordAdapter;
import com.dika.mobile.ui.find.presenter.FindInfomationPresenter;
import com.dika.mobile.ui.find.presenter.FindInfomationPresenter$getGiftBroadCastPersonalRecord$1;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.home.BannerMergeInfo;
import com.tongdaxing.xchat_core.find.FindInfomationModel;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٣٠٣.InterfaceC٤٠٢٦;

@CreatePresenter(FindInfomationPresenter.class)
@Metadata
public final class GiftBroadcastRecordListFragment extends AbstractC١٤٥٠<GiftBroadcastRecordAdapter, InterfaceC٤٠٢٦, FindInfomationPresenter> implements InterfaceC٤٠٢٦ {

    public int f٦٢٨٧;

    public List f٦٢٨٨;

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.gh;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f٦٢٨٧ = arguments != null ? arguments.getInt("GIFT_BROADCAST_TYPE", 0) : 0;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        FindInfomationPresenter findInfomationPresenter = (FindInfomationPresenter) getMvpPresenter();
        ((FindInfomationModel) findInfomationPresenter.f٦٢٨٩.getValue()).getGiftBroadCastPersonalRecord(this.f٦٢٨٧, this.f٤١٨٥, this.f٤١٨٦, new FindInfomationPresenter$getGiftBroadCastPersonalRecord$1(findInfomationPresenter));
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٦() {
        FindInfomationPresenter findInfomationPresenter = (FindInfomationPresenter) getMvpPresenter();
        ((FindInfomationModel) findInfomationPresenter.f٦٢٨٩.getValue()).getGiftBroadCastPersonalRecord(this.f٦٢٨٧, this.f٤١٨٥, this.f٤١٨٦, new FindInfomationPresenter$getGiftBroadCastPersonalRecord$1(findInfomationPresenter));
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        FindInfomationPresenter findInfomationPresenter = (FindInfomationPresenter) getMvpPresenter();
        ((FindInfomationModel) findInfomationPresenter.f٦٢٨٩.getValue()).getGiftBroadCastPersonalRecord(this.f٦٢٨٧, this.f٤١٨٥, this.f٤١٨٦, new FindInfomationPresenter$getGiftBroadCastPersonalRecord$1(findInfomationPresenter));
    }

    public final void m٥٨٨٤(long j) {
        ऐसधर.यॿळप(this.mContext, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٣٠٣.InterfaceC٤٠٢٦
    public final void mo١١١٥٢(List list) {
        this.f٦٢٨٨ = list;
        m٤٠١٥(getString(R.string.find_title_discoveries_none), 0, list);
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
        GiftBroadcastRecordAdapter giftBroadcastRecordAdapter = new GiftBroadcastRecordAdapter(context);
        giftBroadcastRecordAdapter.f٦٢٧٩ = this;
        return giftBroadcastRecordAdapter;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٥() {
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
    }

    @Override // p٣٠٣.InterfaceC٤٠٢٦
    public final void mo١١١٥٠(List list) {
    }

    @Override // p٣٠٣.InterfaceC٤٠٢٦
    public final void mo١١١٥١(List list) {
    }

    @Override // p٣٠٣.InterfaceC٤٠٢٦
    public final void mo١١١٥٣(BannerMergeInfo bannerMergeInfo) {
    }
}