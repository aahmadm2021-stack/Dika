package com.dika.mobile.ui.me.shopping.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.presenter.shopping.DressUpPresenter;
import com.dika.mobile.ui.me.shopping.adapter.AttentionGiveGoodsAdapter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.user.AttentionInfo;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٠٣٦.InterfaceC٢٦٣٣;
import p١٩٦.C٣٤١٨;

@CreatePresenter(DressUpPresenter.class)
@Metadata
public final class GiveGoodsAttentionFragment extends AbstractC١٤٥٠<AttentionGiveGoodsAdapter, InterfaceC٢٦٣٣, DressUpPresenter> implements InterfaceC٢٦٣٣, BaseQuickAdapter.OnItemChildClickListener, BaseQuickAdapter.OnItemClickListener {

    public C٣٤١٨ f٦٥٧٠;

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        this.f٦٥٧٠ = null;
        super.onDestroyView();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AttentionInfo attentionInfo;
        C٣٤١٨ r4;
        List<AttentionInfo> data = ((AttentionGiveGoodsAdapter) this.f٤١٨٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (attentionInfo = (AttentionInfo) data.get(i)) == null || (r4 = this.f٦٥٧٠) == null) {
            return;
        }
        String strValueOf = String.valueOf(attentionInfo.uid);
        String str = attentionInfo.nick;
        Intrinsics.checkNotNullExpressionValue(str, "nick");
        r4.m١٠١٦٨(strValueOf, str);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AttentionInfo attentionInfo;
        List<AttentionInfo> data = ((AttentionGiveGoodsAdapter) this.f٤١٨٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (attentionInfo = (AttentionInfo) data.get(i)) == null) {
            return;
        }
        ऐसधर.यॿळप(this.mContext, attentionInfo.uid);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        ((DressUpPresenter) getMvpPresenter()).getAttentionList(this.f٤١٨٥);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٦() {
        ((DressUpPresenter) getMvpPresenter()).getAttentionList(this.f٤١٨٥);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        ((DressUpPresenter) getMvpPresenter()).getAttentionList(this.f٤١٨٥);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٠٣٦.InterfaceC٢٦٣٣
    public final void mo٨٨٤٠(List list) {
        m٤٠١٥(getString(R.string.no_attention_user_text), 0, list);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
        ((AttentionGiveGoodsAdapter) this.f٤١٨٨).setOnItemClickListener(this);
        ((AttentionGiveGoodsAdapter) this.f٤١٨٨).setOnItemChildClickListener(this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        return new AttentionGiveGoodsAdapter();
    }
}