package com.dika.mobile.ui.me.bills.fragment;

import android.content.Context;
import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.ui.find.adapter.StatusBannerAdapter;
import com.dika.mobile.ui.find.presenter.FindInfomationPresenter;
import com.dika.mobile.ui.find.presenter.FindInfomationPresenter$getActivityBanner$1;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.home.BannerMergeInfo;
import com.tongdaxing.xchat_core.find.FindInfomationModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٣٠٣.InterfaceC٤٠٢٦;

@CreatePresenter(FindInfomationPresenter.class)
@Metadata
public final class FindExerciseItemFragment extends AbstractC١٤٥٠<StatusBannerAdapter, InterfaceC٤٠٢٦, FindInfomationPresenter> implements InterfaceC٤٠٢٦ {

    public boolean f٦٤٠٤ = true;

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.ge;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f٦٤٠٤ = (arguments != null ? arguments.getInt("EXERCISE_TYPE", 0) : 0) == 0;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        FindInfomationPresenter findInfomationPresenter = (FindInfomationPresenter) getMvpPresenter();
        ((FindInfomationModel) findInfomationPresenter.f٦٢٨٩.getValue()).getActivityBanner(this.f٦٤٠٤, new FindInfomationPresenter$getActivityBanner$1(findInfomationPresenter));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final boolean mo٦٤٨٤() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٦() {
        FindInfomationPresenter findInfomationPresenter = (FindInfomationPresenter) getMvpPresenter();
        ((FindInfomationModel) findInfomationPresenter.f٦٢٨٩.getValue()).getActivityBanner(this.f٦٤٠٤, new FindInfomationPresenter$getActivityBanner$1(findInfomationPresenter));
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        FindInfomationPresenter findInfomationPresenter = (FindInfomationPresenter) getMvpPresenter();
        ((FindInfomationModel) findInfomationPresenter.f٦٢٨٩.getValue()).getActivityBanner(this.f٦٤٠٤, new FindInfomationPresenter$getActivityBanner$1(findInfomationPresenter));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٣٠٣.InterfaceC٤٠٢٦
    public final void mo١١١٥١(List list) {
        m٤٠١٥(getString(R.string.find_title_exercise_none), 0, list);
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
        return new StatusBannerAdapter(context, this.f٦٤٠٤);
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
    public final void mo١١١٥٢(List list) {
    }

    @Override // p٣٠٣.InterfaceC٤٠٢٦
    public final void mo١١١٥٣(BannerMergeInfo bannerMergeInfo) {
    }
}