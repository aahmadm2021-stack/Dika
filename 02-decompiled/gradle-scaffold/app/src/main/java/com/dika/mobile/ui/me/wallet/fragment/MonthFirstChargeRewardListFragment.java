package com.dika.mobile.ui.me.wallet.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.dika.mobile.ui.me.wallet.adapter.FirstChargeRewardAdapter;
import com.dika.mobile.ui.me.wallet.presenter.ChargePresenter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.pay.bean.FirstChargeInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٢٤٥.InterfaceC٣٧٠٨;

@CreatePresenter(ChargePresenter.class)
@Metadata
public final class MonthFirstChargeRewardListFragment extends AbstractC١٤٥٠<FirstChargeRewardAdapter, InterfaceC٣٧٠٨, ChargePresenter> implements InterfaceC٣٧٠٨, BaseQuickAdapter.OnItemClickListener {

    public FirstChargeInfo f٦٨٤٧;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f٦٨٤٧ = arguments.getParcelable("CHARGE_DATA");
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        FirstChargeInfo firstChargeInfo = this.f٦٨٤٧;
        if (firstChargeInfo != null) {
            List awards = firstChargeInfo.getAwards();
            Intrinsics.checkNotNullExpressionValue(awards, "getAwards(...)");
            if (awards.isEmpty()) {
                return;
            }
            firstChargeInfo.getAwards().size();
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final boolean mo٦٤٨٤() {
        return false;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final boolean mo٦٤٠٦() {
        return false;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final AbstractC٠٧٦٨ mo٦٤٦٤() {
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new NoBugGridLayoutManager(context, 3);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
        ((FirstChargeRewardAdapter) this.f٤١٨٨).setOnItemClickListener(this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٠٩() {
        FirstChargeInfo firstChargeInfo = this.f٦٨٤٧;
        if (firstChargeInfo != null) {
            List awards = firstChargeInfo.getAwards();
            Intrinsics.checkNotNullExpressionValue(awards, "getAwards(...)");
            if (awards.isEmpty()) {
                firstChargeInfo = null;
            }
            if (firstChargeInfo != null) {
                ((FirstChargeRewardAdapter) this.f٤١٨٨).setNewData(firstChargeInfo.getAwards());
            }
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        return new FirstChargeRewardAdapter();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٥() {
    }
}