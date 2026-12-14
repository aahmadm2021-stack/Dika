package com.dika.mobile.room.egg.fragment;

import android.content.Context;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.presenter.egg.IPlantBeanRuleListView;
import com.dika.mobile.presenter.egg.PlantBeanRuleListPresenter;
import com.dika.mobile.room.egg.adapter.PlantRuleListAdapter;
import com.dika.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@CreatePresenter(PlantBeanRuleListPresenter.class)
@Metadata
public final class PlantRuleListFragment extends AbstractC١٤٥٠<PlantRuleListAdapter, IPlantBeanRuleListView, PlantBeanRuleListPresenter> implements IPlantBeanRuleListView {
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final boolean mo٦٤٨٤() {
        return false;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        ((PlantBeanRuleListPresenter) getMvpPresenter()).getRuleList();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final boolean mo٦٤٠٦() {
        return false;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final AbstractC٠٧٦٨ mo٦٤٦٤() {
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new NoBugLinearLayoutManager(context, 1);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٠٩() {
        ((PlantBeanRuleListPresenter) getMvpPresenter()).getRuleList();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        return new PlantRuleListAdapter();
    }
}