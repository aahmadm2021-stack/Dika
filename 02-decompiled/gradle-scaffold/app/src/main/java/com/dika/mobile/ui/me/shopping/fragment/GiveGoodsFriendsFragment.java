package com.dika.mobile.ui.me.shopping.fragment;

import android.content.Context;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.presenter.shopping.DressUpPresenter;
import com.dika.mobile.ui.me.shopping.adapter.FriendsGiveGoodsAdapter;
import com.netease.nimlib.sdk.uinfo.model.NimUserInfo;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٠٣٦.InterfaceC٢٦٣٣;
import p١٩٦.C٣٤١٨;

@CreatePresenter(DressUpPresenter.class)
@Metadata
public final class GiveGoodsFriendsFragment extends AbstractC١٤٥٠<FriendsGiveGoodsAdapter, InterfaceC٢٦٣٣, DressUpPresenter> implements InterfaceC٢٦٣٣, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener {

    public C٣٤١٨ f٦٥٧١;

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        this.f٦٥٧١ = null;
        super.onDestroyView();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        NimUserInfo nimUserInfo;
        C٣٤١٨ r3;
        List<NimUserInfo> data = ((FriendsGiveGoodsAdapter) this.f٤١٨٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (nimUserInfo = (NimUserInfo) data.get(i)) == null || (r3 = this.f٦٥٧١) == null) {
            return;
        }
        String account = nimUserInfo.getAccount();
        Intrinsics.checkNotNullExpressionValue(account, "getAccount(...)");
        String name = nimUserInfo.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        r3.m١٠١٦٨(account, name);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        NimUserInfo nimUserInfo;
        List<NimUserInfo> data = ((FriendsGiveGoodsAdapter) this.f٤١٨٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (nimUserInfo = (NimUserInfo) data.get(i)) == null) {
            return;
        }
        Context context = this.mContext;
        String account = nimUserInfo.getAccount();
        Intrinsics.checkNotNullExpressionValue(account, "getAccount(...)");
        ऐसधर.यॿळप(context, Long.parseLong(account));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        m٤٠١٥(getString(R.string.no_frenids_text), 0, ((DressUpPresenter) getMvpPresenter()).getFriendsList());
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final boolean mo٦٤٨٤() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٦() {
        m٤٠١٥(getString(R.string.no_frenids_text), 0, ((DressUpPresenter) getMvpPresenter()).getFriendsList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        m٤٠١٥(getString(R.string.no_frenids_text), 0, ((DressUpPresenter) getMvpPresenter()).getFriendsList());
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
        ((FriendsGiveGoodsAdapter) this.f٤١٨٨).setOnItemClickListener(this);
        ((FriendsGiveGoodsAdapter) this.f٤١٨٨).setOnItemChildClickListener(this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        return new FriendsGiveGoodsAdapter();
    }
}