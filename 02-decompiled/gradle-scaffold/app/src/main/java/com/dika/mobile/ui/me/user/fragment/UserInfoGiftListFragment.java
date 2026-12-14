package com.dika.mobile.ui.me.user.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import androidx.room.coroutines.C٠٨٧٠;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.base.fragment.ViewOnClickListenerC١٤٤٨;
import com.dika.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.dika.mobile.ui.me.user.adapter.GiftWallAdapter;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import p٠١٨.AbstractC٢٤٤٠;
import p١١٤.C٣٠٣٣;
import p١٨٩.InterfaceC٣٣٨٧;

@CreatePresenter(MinePresenter.class)
@Metadata
public final class UserInfoGiftListFragment extends AbstractC١٤٥٠<GiftWallAdapter, InterfaceC٣٣٨٧, MinePresenter> implements InterfaceC٣٣٨٧ {

    public final Object f٦٧٥٣ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٠٨٧٠(this, 10));

    public long f٦٧٥٤;

    public boolean f٦٧٥٥;

    public static C٣٠٣٣ m٦٣٣١(UserInfoGiftListFragment userInfoGiftListFragment) {
        Context context = userInfoGiftListFragment.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new C٣٠٣٣(context);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        super.onDestroyView();
        GiftWallAdapter giftWallAdapter = (GiftWallAdapter) this.f٤١٨٨;
        if (giftWallAdapter != null) {
            giftWallAdapter.removeFooterView(m٦٣٣٣());
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        this.f٦٧٥٥ = bundle != null ? bundle.getBoolean("IS_MYSELF", false) : false;
        if (bundle != null) {
            bundle.getBoolean("IS_PREVIEW", false);
        }
        this.f٦٧٥٤ = bundle != null ? bundle.getLong("UID", 0L) : 0L;
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        ((MinePresenter) getMvpPresenter()).m٦٠٥٦(this.f٦٧٥٤, this.f٦٧٥٥);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f٤١٩٠.setPadding(AbstractC٢٤٤٠.m٨٣٣٩(requireContext(), 20.0f), 0, AbstractC٢٤٤٠.m٨٣٣٩(requireContext(), 20.0f), 0);
        this.f٤١٩٠.addItemDecoration(new SpacingDecoration(getResources().getDimensionPixelOffset(R.dimen.dp_16), getResources().getDimensionPixelOffset(R.dimen.dp_12), false));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final boolean mo٦٤٨٤() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final C٣٠٣٣ m٦٣٣٣() {
        return (C٣٠٣٣) this.f٦٧٥٣.getValue();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        ((MinePresenter) getMvpPresenter()).m٦٠٥٦(this.f٦٧٥٤, this.f٦٧٥٥);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٠٨(List list) throws IllegalStateException {
        hideStatus();
        this.f٤١٨٧.setRefreshing(false);
        ((GiftWallAdapter) this.f٤١٨٨).loadMoreComplete();
        if (list == null || list.isEmpty()) {
            ॺलऎऑ.ढऒॶख़(m٦٣٣٣());
            if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                C٣٠٣٣ r0 = m٦٣٣٣();
                String string = getString(R.string.receive_gifts_empty);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                r0.m٩٥٠٣(string);
            } else {
                m٦٣٣٣().m٩٥٠٢();
            }
        } else {
            ॺलऎऑ.ङछॿश(m٦٣٣٣());
        }
        ((GiftWallAdapter) this.f٤١٨٨).setNewData(list);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final AbstractC٠٧٦٨ mo٦٤٦٤() {
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new NoBugGridLayoutManager(context, 4);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
        m٦٣٣٣().setOnClickListener(new ViewOnClickListenerC١٤٤٨(this, 23));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        GiftWallAdapter giftWallAdapter = new GiftWallAdapter();
        ॺलऎऑ.ङछॿश(m٦٣٣٣());
        giftWallAdapter.addFooterView(m٦٣٣٣());
        return giftWallAdapter;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٥() {
    }
}