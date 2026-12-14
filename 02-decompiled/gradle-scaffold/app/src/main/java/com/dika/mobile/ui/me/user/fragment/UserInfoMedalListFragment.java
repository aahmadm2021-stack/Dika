package com.dika.mobile.ui.me.user.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC٠٦٤٧;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import androidx.room.coroutines.C٠٨٧٠;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.base.fragment.ViewOnClickListenerC١٤٤٨;
import com.dika.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.dika.mobile.ui.me.user.adapter.MedalWallAdapter;
import com.dika.mobile.ui.me.user.dialog.MedalInfoDetailDialog;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.user.MedalWallInfo;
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
public final class UserInfoMedalListFragment extends AbstractC١٤٥٠<MedalWallAdapter, InterfaceC٣٣٨٧, MinePresenter> implements InterfaceC٣٣٨٧, BaseQuickAdapter.OnItemClickListener {

    public final Object f٦٧٥٦ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٠٨٧٠(this, 11));

    public long f٦٧٥٧;

    public boolean f٦٧٥٨;

    public static C٣٠٣٣ m٦٣٤٠(UserInfoMedalListFragment userInfoMedalListFragment) {
        Context context = userInfoMedalListFragment.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new C٣٠٣٣(context);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        super.onDestroyView();
        MedalWallAdapter medalWallAdapter = (MedalWallAdapter) this.f٤١٨٨;
        if (medalWallAdapter != null) {
            medalWallAdapter.removeFooterView(m٦٣٤٢());
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        this.f٦٧٥٨ = bundle != null ? bundle.getBoolean("IS_PREVIEW", false) : false;
        this.f٦٧٥٧ = bundle != null ? bundle.getLong("UID", 0L) : 0L;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) throws IllegalStateException {
        MedalWallInfo medalWallInfo;
        if (m٤٠٠٥() || this.f٦٧٥٨ || (medalWallInfo = (MedalWallInfo) ((MedalWallAdapter) this.f٤١٨٨).getData().get(i)) == null) {
            return;
        }
        long j = this.f٦٧٥٧;
        String strValueOf = String.valueOf(medalWallInfo.getId());
        int grade = medalWallInfo.getGrade();
        int type = medalWallInfo.getType();
        Bundle bundle = new Bundle();
        bundle.putLong("UID", j);
        if (strValueOf == null) {
            strValueOf = "";
        }
        bundle.putString("MEDAL_ID", strValueOf);
        bundle.putInt("MEDAL_GRADE", grade);
        bundle.putInt("MEDAL_TYPE", type);
        झढ़घॡ.ओथऱछ medalInfoDetailDialog = new MedalInfoDetailDialog();
        medalInfoDetailDialog.setArguments(bundle);
        showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) medalInfoDetailDialog);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        ((MinePresenter) getMvpPresenter()).m٦٠٦٩(this.f٦٧٥٧);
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
    public final C٣٠٣٣ m٦٣٤٢() {
        return (C٣٠٣٣) this.f٦٧٥٦.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠٠٩٦(List list) throws IllegalStateException {
        hideStatus();
        this.f٤١٨٧.setRefreshing(false);
        ((MedalWallAdapter) this.f٤١٨٨).loadMoreComplete();
        if (list == null || list.isEmpty()) {
            ॺलऎऑ.ढऒॶख़(m٦٣٤٢());
            if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                C٣٠٣٣ r0 = m٦٣٤٢();
                String string = getString(R.string.medal_no_data);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                r0.m٩٥٠٣(string);
            } else {
                m٦٣٤٢().m٩٥٠٢();
            }
        } else {
            ॺलऎऑ.ङछॿश(m٦٣٤٢());
        }
        ((MedalWallAdapter) this.f٤١٨٨).setNewData(list);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        ((MinePresenter) getMvpPresenter()).m٦٠٦٩(this.f٦٧٥٧);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final AbstractC٠٧٦٨ mo٦٤٦٤() {
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new NoBugGridLayoutManager(context, 4);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
        ((MedalWallAdapter) this.f٤١٨٨).setOnItemClickListener(this);
        m٦٣٤٢().setOnClickListener(new ViewOnClickListenerC١٤٤٨(this, 24));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        MedalWallAdapter medalWallAdapter = new MedalWallAdapter();
        ॺलऎऑ.ङछॿश(m٦٣٤٢());
        medalWallAdapter.addFooterView(m٦٣٤٢());
        return medalWallAdapter;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٥() {
    }
}