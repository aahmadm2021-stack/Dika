package com.dika.mobile.ui.message.activity;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.activity.AbstractC١٤٤٢;
import com.dika.mobile.presenter.message.MainMessagePresenter;
import com.dika.mobile.presenter.message.MainMessageView;
import com.dika.mobile.ui.message.adapter.FansListAdapter;
import com.dika.mobile.ui.web.activity.CommonWebViewActivity;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.user.BaseVipListInfo;
import com.tongdaxing.xchat_core.bean.user.FanListInfo;
import com.tongdaxing.xchat_core.bean.user.FanNormalInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.praise.IPraiseClient;
import com.tongdaxing.xchat_core.praise.IPraiseCore;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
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
public class FansListActivity extends AbstractC١٤٤٢ implements MainMessageView {

    public static final /* synthetic */ int f٦٨٦٩ = 0;

    public int f٦٨٧٠ = 0;

    @CoreEvent(coreClientClass = IPraiseClient.class)
    public void onCanceledPraise(String str, boolean z) {
        getDialogManager().षग़य़ख();
        if (this.f٦٨٧٠ == 0) {
            return;
        }
        FanNormalInfo fanNormalInfo = (BaseVipListInfo) ((FansListAdapter) this.f٤١٦٨).getData().get(this.f٦٨٧٠);
        if (fanNormalInfo instanceof FanNormalInfo) {
            FanNormalInfo fanNormalInfo2 = fanNormalInfo;
            if (!String.valueOf(fanNormalInfo2.uid).equals(str)) {
                return;
            }
            fanNormalInfo2.setFollow(false);
            ((FansListAdapter) this.f٤١٦٨).notifyItemChanged(this.f٦٨٧٠);
        }
        this.f٦٨٧٠ = 0;
    }

    @CoreEvent(coreClientClass = IPraiseClient.class)
    public void onCanceledPraiseFaith(String str, String str2) {
        getDialogManager().षग़य़ख();
        this.f٦٨٧٠ = 0;
    }

    @Override // com.dika.mobile.presenter.message.MainMessageView
    public final void onGetFansListResult(FanListInfo fanListInfo) throws IllegalStateException, IllegalArgumentException {
        hideStatus();
        List userInfos = fanListInfo.getUserInfos();
        List vipUserInfos = fanListInfo.getVipUserInfos();
        int i = this.f٤١٦٩;
        ((FansListAdapter) this.f٤١٦٨).f٦٨٨٣ = fanListInfo.getTotalUserSize();
        boolean z = AbstractC٢٤٤٠.m٨٣٤٨(userInfos);
        int i2 = this.f٤١٧١;
        if (z && AbstractC٢٤٤٠.m٨٣٤٨(vipUserInfos)) {
            if (i != i2) {
                if (NetworkUtils.isNetworkStrictlyAvailable(this)) {
                    ((FansListAdapter) this.f٤١٦٨).loadMoreEnd();
                    return;
                } else {
                    this.f٤١٦٩ = i - 1;
                    ((FansListAdapter) this.f٤١٦٨).loadMoreFail();
                    return;
                }
            }
            FansListAdapter fansListAdapter = (FansListAdapter) this.f٤١٦٨;
            fansListAdapter.f٦٨٨٢ = 0;
            fansListAdapter.setNewData(null);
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
            ((FansListAdapter) this.f٤١٦٨).addData((Collection) userInfos);
            ((FansListAdapter) this.f٤١٦٨).loadMoreComplete();
            return;
        }
        this.f٤١٦٦.setRefreshing(false);
        UserInfo cacheUserInfoByUid = CoreManager.getCore(IUserCore.class).getCacheUserInfoByUid(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid(), false);
        if (cacheUserInfoByUid != null && cacheUserInfoByUid.getFansNum() != fanListInfo.getTotalUserSize()) {
            CoreManager.getCore(IUserCore.class).updateCurrentUserInfo();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C٣٨١٧(4));
        if (AbstractC٢٤٤٠.m٨٣٤٨(vipUserInfos)) {
            arrayList.add(new C٣٨١٧(5));
            ((FansListAdapter) this.f٤١٦٨).f٦٨٨٢ = 0;
        } else {
            arrayList.addAll(vipUserInfos);
            ((FansListAdapter) this.f٤١٦٨).f٦٨٨٢ = vipUserInfos.size();
        }
        arrayList.add(new C٣٨١٧(6));
        if (AbstractC٢٤٤٠.m٨٣٤٨(userInfos)) {
            arrayList.add(new C٣٨١٧(7));
        } else {
            arrayList.addAll(userInfos);
        }
        ((FansListAdapter) this.f٤١٦٨).setNewData(arrayList);
        ((FansListAdapter) this.f٤١٦٨).disableLoadMoreIfNotFullPage(this.f٤١٦٥);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (m٣٩٧٤()) {
            return;
        }
        int id = view.getId();
        if (id != R.id.jn) {
            if (id != R.id.jq) {
                return;
            }
            String vipPrivilegeUrl = BaseUrl.getVipPrivilegeUrl();
            int i2 = CommonWebViewActivity.f٦٩٧٤;
            AbstractC٢٤٢٧.m٨٢٤٢(this, vipPrivilegeUrl);
            return;
        }
        FanNormalInfo fanNormalInfo = (BaseVipListInfo) ((FansListAdapter) this.f٤١٦٨).getData().get(i);
        if (fanNormalInfo instanceof FanNormalInfo) {
            FanNormalInfo fanNormalInfo2 = fanNormalInfo;
            this.f٦٨٧٠ = i;
            getDialogManager().अधबह();
            if (fanNormalInfo2.isFollow) {
                CoreManager.getCore(IPraiseCore.class).cancelPraise(String.valueOf(fanNormalInfo2.uid), false);
            } else {
                CoreManager.getCore(IPraiseCore.class).praise(String.valueOf(fanNormalInfo2.uid));
            }
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (m٣٩٧٤()) {
            return;
        }
        FanNormalInfo fanNormalInfo = (BaseVipListInfo) ((FansListAdapter) this.f٤١٦٨).getData().get(i);
        if (fanNormalInfo instanceof FanNormalInfo) {
            FanNormalInfo fanNormalInfo2 = fanNormalInfo;
            if (90000000 == fanNormalInfo2.getRoomUid() || fanNormalInfo2.getRoomUid() == 0) {
                ऐसधर.यॿळप(this, fanNormalInfo2.getUid());
            } else {
                ओथऱछ.पखऊय(this, fanNormalInfo2.getRoomUid(), fanNormalInfo2.getRoomType());
            }
        }
    }

    @CoreEvent(coreClientClass = IPraiseClient.class)
    public void onPraise(String str) {
        getDialogManager().षग़य़ख();
        if (this.f٦٨٧٠ == 0) {
            return;
        }
        FanNormalInfo fanNormalInfo = (BaseVipListInfo) ((FansListAdapter) this.f٤١٦٨).getData().get(this.f٦٨٧٠);
        if (fanNormalInfo instanceof FanNormalInfo) {
            FanNormalInfo fanNormalInfo2 = fanNormalInfo;
            if (!String.valueOf(fanNormalInfo2.uid).equals(str)) {
                return;
            }
            fanNormalInfo2.setFollow(true);
            ((FansListAdapter) this.f٤١٦٨).notifyItemChanged(this.f٦٨٧٠);
        }
        this.f٦٨٧٠ = 0;
    }

    @CoreEvent(coreClientClass = IPraiseClient.class)
    public void onPraiseFaith(String str, String str2) {
        getDialogManager().षग़य़ख();
        this.f٦٨٧٠ = 0;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final String mo٦٤٤٠() {
        return getString(R.string.my_fan);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤١() {
        ((MainMessagePresenter) getMvpPresenter()).getFansList(this.f٤١٦٩);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final int mo٦٤٤٣() {
        return R.layout.aq;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٤() {
        ((MainMessagePresenter) getMvpPresenter()).getFansList(this.f٤١٦٩);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٥(AppToolBar appToolBar) {
        appToolBar.getTvTitle().getPaint().setFakeBoldText(true);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٦() {
        ((FansListAdapter) this.f٤١٦٨).setOnItemClickListener(this);
        ((FansListAdapter) this.f٤١٦٨).setOnItemChildClickListener(this);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final BaseQuickAdapter mo٦٤٤٧() {
        return new FansListAdapter();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٢() {
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}