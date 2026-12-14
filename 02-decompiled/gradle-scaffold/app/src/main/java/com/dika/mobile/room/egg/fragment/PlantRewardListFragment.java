package com.dika.mobile.room.egg.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.presenter.egg.IPlantRewardListView;
import com.dika.mobile.presenter.egg.PlantRewardListPresenter;
import com.dika.mobile.room.egg.adapter.PlantRewardListAdapter;
import com.dika.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٠١٨.AbstractC٢٤٤٠;
import p١٩٥.C٣٤١٣;

@CreatePresenter(PlantRewardListPresenter.class)
@Metadata
public final class PlantRewardListFragment extends AbstractC١٤٥٠<PlantRewardListAdapter, IPlantRewardListView, PlantRewardListPresenter> implements IPlantRewardListView {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f٤١٩٠.setPadding(AbstractC٢٤٤٠.m٨٣٣٩(requireContext(), 22.0f), AbstractC٢٤٤٠.m٨٣٣٩(requireContext(), 20.0f), AbstractC٢٤٤٠.m٨٣٣٩(requireContext(), 22.0f), 0);
        this.f٤١٩٠.addItemDecoration(new C٣٤١٣(AbstractC٢٤٤٠.m٨٣٣٩(requireContext(), 96.0f), AbstractC٢٤٤٠.m٨٣٣٩(requireContext(), 20.0f), 0, true));
    }

    @Override // com.dika.mobile.presenter.egg.IPlantRewardListView
    public final void showPoundEggGifts(List list) {
        m٤٠١٣(list);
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
    public final void mo٦٤٠٩() {
        ((PlantRewardListPresenter) getMvpPresenter()).getPoundEggGifts();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        return new PlantRewardListAdapter();
    }
}