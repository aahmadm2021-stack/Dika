package com.dika.mobile.ui.message.activity;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.activity.AbstractC١٤٤٢;
import com.dika.mobile.presenter.message.MainMessagePresenter;
import com.dika.mobile.presenter.message.MainMessageView;
import com.dika.mobile.ui.message.adapter.FriendBlackAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.msg.BlackListInfo;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.List;
import p٢٣٧.C٣٦٣٧;

@CreatePresenter(MainMessagePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Room Moderator / Banned / Blacklisted
 */
public class BlackListActivity extends AbstractC١٤٤٢ implements MainMessageView {

    public static final /* synthetic */ int f٦٨٦٨ = 0;

    @Override // com.dika.mobile.presenter.message.MainMessageView
    public final void onGetBlacklistResult(List list) throws IllegalStateException, IllegalArgumentException {
        m٣٩٦٧(getString(R.string.black_list_not_set), 0, list);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (m٣٩٧٤()) {
            return;
        }
        BlackListInfo.ListBean listBean = (BlackListInfo.ListBean) ((FriendBlackAdapter) this.f٤١٦٨).getData().get(i);
        if (view.getId() != R.id.arc) {
            return;
        }
        getDialogManager().ऍरछय(getString(R.string.black_will) + listBean.getNick() + getString(R.string.black_list_remove_tip), true, new C٣٦٣٧(6, this, listBean));
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (m٣٩٧٤()) {
            return;
        }
        ऐसधर.यॿळप(this, ((BlackListInfo.ListBean) ((FriendBlackAdapter) this.f٤١٦٨).getData().get(i)).getBlacklistUid());
    }

    @Override // com.dika.mobile.presenter.message.MainMessageView
    public final void onRemoveBlacklist() {
        this.f٤١٦٦.setRefreshing(true);
        mo٨٨٤٣();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final String mo٦٤٤٠() {
        return getString(R.string.black_list);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤١() {
        ((MainMessagePresenter) getMvpPresenter()).getBlacklist(this.f٤١٦٩);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٤() {
        ((MainMessagePresenter) getMvpPresenter()).getBlacklist(this.f٤١٦٩);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٥(AppToolBar appToolBar) {
        appToolBar.getTvTitle().getPaint().setFakeBoldText(true);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٦() {
        ((FriendBlackAdapter) this.f٤١٦٨).setOnItemChildClickListener(this);
        ((FriendBlackAdapter) this.f٤١٦٨).setOnItemClickListener(this);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final BaseQuickAdapter mo٦٤٤٧() {
        return new FriendBlackAdapter();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}