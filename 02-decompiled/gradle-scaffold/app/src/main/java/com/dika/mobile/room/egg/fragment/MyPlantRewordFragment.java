package com.dika.mobile.room.egg.fragment;

import android.content.Context;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.presenter.egg.IPlantRewardListView;
import com.dika.mobile.presenter.egg.PlantRewardListPresenter;
import com.dika.mobile.room.egg.adapter.PlantRewordListAdapter;
import com.dika.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@CreatePresenter(PlantRewardListPresenter.class)
@Metadata
public final class MyPlantRewordFragment extends AbstractC١٤٥٠<PlantRewordListAdapter, IPlantRewardListView, PlantRewardListPresenter> implements IPlantRewardListView {
    @Override // com.dika.mobile.presenter.egg.IPlantRewardListView
    public final void onGetPoundEggRewordRecordSuccess(List list) {
        m٤٠١٣(list);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final boolean mo٦٤٨٤() {
        return false;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        ((PlantRewardListPresenter) getMvpPresenter()).getPoundEggRewordRecord(this.f٤١٨٥);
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
        ((PlantRewardListPresenter) getMvpPresenter()).getPoundEggRewordRecord(this.f٤١٨٥);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        return new PlantRewordListAdapter();
    }
}