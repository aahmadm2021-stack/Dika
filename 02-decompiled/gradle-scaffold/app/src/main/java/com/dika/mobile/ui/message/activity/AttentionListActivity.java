package com.dika.mobile.ui.message.activity;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.activity.AbstractC١٤٤٢;
import com.dika.mobile.presenter.message.MainMessagePresenter;
import com.dika.mobile.presenter.message.MainMessageView;
import com.dika.mobile.ui.message.adapter.AttentionListAdapter;
import com.dika.mobile.ui.web.activity.CommonWebViewActivity;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.user.AttentionListInfo;
import com.tongdaxing.xchat_core.bean.user.AttentionNormalInfo;
import com.tongdaxing.xchat_core.bean.user.BaseVipListInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p٠١٥.AbstractC٢٤٢٧;
import p٠١٨.AbstractC٢٤٤٠;
import p٢٧٣.C٣٨١٧;
import यईमज.ओथऱछ;

@CreatePresenter(MainMessagePresenter.class)
public class AttentionListActivity extends AbstractC١٤٤٢ implements MainMessageView {

    public static final /* synthetic */ int f٦٨٦٧ = 0;

    @Override // com.dika.mobile.presenter.message.MainMessageView
    public final void onGetAttentionListResult(AttentionListInfo attentionListInfo) throws IllegalStateException, IllegalArgumentException {
        hideStatus();
        List userInfos = attentionListInfo.getUserInfos();
        List vipUserInfos = attentionListInfo.getVipUserInfos();
        int i = this.f٤١٦٩;
        ((AttentionListAdapter) this.f٤١٦٨).f٦٨٨١ = attentionListInfo.getTotalUserSize();
        boolean z = AbstractC٢٤٤٠.m٨٣٤٨(userInfos);
        int i2 = this.f٤١٧١;
        if (z && AbstractC٢٤٤٠.m٨٣٤٨(vipUserInfos)) {
            if (i != i2) {
                if (NetworkUtils.isNetworkStrictlyAvailable(this)) {
                    ((AttentionListAdapter) this.f٤١٦٨).loadMoreEnd();
                    return;
                } else {
                    this.f٤١٦٩ = i - 1;
                    ((AttentionListAdapter) this.f٤١٦٨).loadMoreFail();
                    return;
                }
            }
            AttentionListAdapter attentionListAdapter = (AttentionListAdapter) this.f٤١٦٨;
            attentionListAdapter.f٦٨٨٠ = 0;
            attentionListAdapter.setNewData(null);
            this.f٤١٦٦.setRefreshing(false);
            if (NetworkUtils.isNetworkStrictlyAvailable(this)) {
                showNoData(0, "");
                return;
            } else {
                showNetworkErr();
                return;
            }
        }
        if (i != i2) {
            ((AttentionListAdapter) this.f٤١٦٨).addData((Collection) userInfos);
            ((AttentionListAdapter) this.f٤١٦٨).loadMoreComplete();
            return;
        }
        this.f٤١٦٦.setRefreshing(false);
        UserInfo cacheUserInfoByUid = CoreManager.getCore(IUserCore.class).getCacheUserInfoByUid(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid(), false);
        if (cacheUserInfoByUid != null && cacheUserInfoByUid.getFollowNum() != attentionListInfo.getTotalUserSize()) {
            CoreManager.getCore(IUserCore.class).updateCurrentUserInfo();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C٣٨١٧(0));
        if (AbstractC٢٤٤٠.m٨٣٤٨(vipUserInfos)) {
            arrayList.add(new C٣٨١٧(1));
            ((AttentionListAdapter) this.f٤١٦٨).f٦٨٨٠ = 0;
        } else {
            arrayList.addAll(vipUserInfos);
            ((AttentionListAdapter) this.f٤١٦٨).f٦٨٨٠ = vipUserInfos.size();
        }
        arrayList.add(new C٣٨١٧(2));
        if (AbstractC٢٤٤٠.m٨٣٤٨(userInfos)) {
            arrayList.add(new C٣٨١٧(3));
        } else {
            arrayList.addAll(userInfos);
        }
        ((AttentionListAdapter) this.f٤١٦٨).setNewData(arrayList);
        ((AttentionListAdapter) this.f٤١٦٨).disableLoadMoreIfNotFullPage(this.f٤١٦٥);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (!m٣٩٧٤() && view.getId() == R.id.jq) {
            String vipPrivilegeUrl = BaseUrl.getVipPrivilegeUrl();
            int i2 = CommonWebViewActivity.f٦٩٧٤;
            AbstractC٢٤٢٧.m٨٢٤٢(this, vipPrivilegeUrl);
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (m٣٩٧٤()) {
            return;
        }
        AttentionNormalInfo attentionNormalInfo = (BaseVipListInfo) ((AttentionListAdapter) this.f٤١٦٨).getData().get(i);
        if (attentionNormalInfo instanceof AttentionNormalInfo) {
            AttentionNormalInfo attentionNormalInfo2 = attentionNormalInfo;
            if (90000000 == attentionNormalInfo2.getRoomUid() || attentionNormalInfo2.getRoomUid() == 0) {
                ऐसधर.यॿळप(this, attentionNormalInfo2.getUid());
            } else {
                ओथऱछ.पखऊय(this, attentionNormalInfo2.getRoomUid(), attentionNormalInfo2.getRoomType());
            }
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final String mo٦٤٤٠() {
        return getString(R.string.my_attention);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤١() {
        ((MainMessagePresenter) getMvpPresenter()).getAttentionListWithVip(this.f٤١٦٩);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final int mo٦٤٤٣() {
        return R.layout.ao;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٤() {
        ((MainMessagePresenter) getMvpPresenter()).getAttentionListWithVip(this.f٤١٦٩);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٦() {
        ((AttentionListAdapter) this.f٤١٦٨).setOnItemClickListener(this);
        ((AttentionListAdapter) this.f٤١٦٨).setOnItemChildClickListener(this);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final BaseQuickAdapter mo٦٤٤٧() {
        return new AttentionListAdapter();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}