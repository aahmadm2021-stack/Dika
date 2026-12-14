package com.dika.mobile.ui.me.user.activity;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.recyclerview.widget.AbstractC٠٨٥٩;
import androidx.recyclerview.widget.C٠٨١٥;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.coroutines.C٠٨٧٠;
import androidx.work.impl.C١١٠٤;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.base.fragment.ViewOnClickListenerC١٤٤٨;
import com.dika.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.dika.mobile.ui.me.user.adapter.GiftWallStateAdapter;
import com.tongdaxing.erban.databinding.ActivityGiftWallStateEidtBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.bean.user.GiftWallInfo;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p١٨٩.InterfaceC٣٣٨٧;

@CreatePresenter(MinePresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: getCurrentUserId
 */
public final class GiftWallStateEditActivity extends AbstractViewOnClickListenerC١٤٤٣ implements InterfaceC٣٣٨٧, BaseQuickAdapter.OnItemClickListener {

    public static final /* synthetic */ int f٦٥٧٢ = 0;

    public ActivityGiftWallStateEidtBinding f٦٥٧٣;

    public final Object f٦٥٧٤ = kotlin.ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٠٨٧٠(this, 5));

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBindingInflate = ActivityGiftWallStateEidtBinding.inflate(getLayoutInflater());
        this.f٦٥٧٣ = activityGiftWallStateEidtBindingInflate;
        setContentView(activityGiftWallStateEidtBindingInflate.getRoot());
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBinding = this.f٦٥٧٣;
        if (activityGiftWallStateEidtBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        back(activityGiftWallStateEidtBinding.toolbar);
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBinding2 = this.f٦٥٧٣;
        if (activityGiftWallStateEidtBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityGiftWallStateEidtBinding2.srlBaseRefresh.setEnabled(false);
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBinding3 = this.f٦٥٧٣;
        if (activityGiftWallStateEidtBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityGiftWallStateEidtBinding3.srlBaseRefresh.setRefreshing(true);
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBinding4 = this.f٦٥٧٣;
        if (activityGiftWallStateEidtBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        RecyclerView recyclerView = activityGiftWallStateEidtBinding4.rvBaseList;
        recyclerView.setLayoutManager(new NoBugGridLayoutManager(this, 4));
        AbstractC٠٨٥٩ itemAnimator = recyclerView.getItemAnimator();
        C٠٨١٥ r4 = itemAnimator instanceof C٠٨١٥ ? (C٠٨١٥) itemAnimator : null;
        if (r4 != null) {
            r4.f٢٠٧٣ = false;
        }
        recyclerView.setAdapter(m٦١٨٢());
        recyclerView.setHasFixedSize(true);
        ((MinePresenter) getMvpPresenter()).m٦٠٥٦(((MinePresenter) getMvpPresenter()).getCurrentUserId(), true);
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBinding5 = this.f٦٥٧٣;
        if (activityGiftWallStateEidtBinding5 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityGiftWallStateEidtBinding5.toolbar.setOnRightTitleClickListener(new C١١٠٤(this, 11));
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBinding6 = this.f٦٥٧٣;
        if (activityGiftWallStateEidtBinding6 != null) {
            activityGiftWallStateEidtBinding6.ckAllState.setOnClickListener(new ViewOnClickListenerC١٤٤٨(this, 12));
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        GiftWallInfo giftWallInfo;
        GiftWallStateAdapter giftWallStateAdapter = m٦١٨٢();
        List<GiftWallInfo> data = giftWallStateAdapter.getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data != null && (giftWallInfo = (GiftWallInfo) data.get(i)) != null) {
            giftWallInfo.hiddenGiftStateChanged();
            giftWallStateAdapter.notifyItemChanged(i, "ITEM_CHANGED");
            if (giftWallInfo.isHiddenGift()) {
                giftWallStateAdapter.f٦٧٢٦++;
            } else {
                giftWallStateAdapter.f٦٧٢٦--;
            }
        }
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBinding = this.f٦٥٧٣;
        if (activityGiftWallStateEidtBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatCheckBox appCompatCheckBox = activityGiftWallStateEidtBinding.ckAllState;
        GiftWallStateAdapter giftWallStateAdapter2 = m٦١٨٢();
        appCompatCheckBox.setChecked(giftWallStateAdapter2.f٦٧٢٦ == giftWallStateAdapter2.getItemCount());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final GiftWallStateAdapter m٦١٨٢() {
        return (GiftWallStateAdapter) this.f٦٥٧٤.getValue();
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٠٨(List list) {
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBinding = this.f٦٥٧٣;
        if (activityGiftWallStateEidtBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityGiftWallStateEidtBinding.srlBaseRefresh.setRefreshing(false);
        m٦١٨٢().setNewData(list);
        ActivityGiftWallStateEidtBinding activityGiftWallStateEidtBinding2 = this.f٦٥٧٣;
        if (activityGiftWallStateEidtBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatCheckBox appCompatCheckBox = activityGiftWallStateEidtBinding2.ckAllState;
        GiftWallStateAdapter giftWallStateAdapter = m٦١٨٢();
        appCompatCheckBox.setChecked(giftWallStateAdapter.f٦٧٢٦ == giftWallStateAdapter.getItemCount());
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١١٥() {
        setResult(-1);
        finish();
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}