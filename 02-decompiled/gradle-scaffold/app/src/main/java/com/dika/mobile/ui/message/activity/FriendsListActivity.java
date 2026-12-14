package com.dika.mobile.ui.message.activity;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.activity.AbstractC١٤٤٢;
import com.dika.mobile.presenter.message.MainMessagePresenter;
import com.dika.mobile.presenter.message.MainMessageView;
import com.dika.mobile.ui.message.adapter.FriendsListAdapter;
import com.dika.mobile.ui.web.activity.CommonWebViewActivity;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.user.BaseVipListInfo;
import com.tongdaxing.xchat_core.bean.user.FriendListInfo;
import com.tongdaxing.xchat_core.bean.user.FriendNormalInfo;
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
public class FriendsListActivity extends AbstractC١٤٤٢ implements MainMessageView {

    public static final /* synthetic */ int f٦٨٧١ = 0;

    @Override // com.dika.mobile.presenter.message.MainMessageView
    public final void onGetFriendsListResult(FriendListInfo friendListInfo) throws IllegalStateException, IllegalArgumentException {
        hideStatus();
        List userInfos = friendListInfo.getUserInfos();
        List vipUserInfos = friendListInfo.getVipUserInfos();
        int i = this.f٤١٦٩;
        ((FriendsListAdapter) this.f٤١٦٨).f٦٨٨٥ = friendListInfo.getTotalUserSize();
        boolean z = AbstractC٢٤٤٠.m٨٣٤٨(userInfos);
        int i2 = this.f٤١٧١;
        if (z && AbstractC٢٤٤٠.m٨٣٤٨(vipUserInfos)) {
            if (i != i2) {
                if (NetworkUtils.isNetworkStrictlyAvailable(this)) {
                    ((FriendsListAdapter) this.f٤١٦٨).loadMoreEnd();
                    return;
                } else {
                    this.f٤١٦٩ = i - 1;
                    ((FriendsListAdapter) this.f٤١٦٨).loadMoreFail();
                    return;
                }
            }
            FriendsListAdapter friendsListAdapter = (FriendsListAdapter) this.f٤١٦٨;
            friendsListAdapter.f٦٨٨٤ = 0;
            friendsListAdapter.setNewData(null);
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
            ((FriendsListAdapter) this.f٤١٦٨).addData((Collection) userInfos);
            ((FriendsListAdapter) this.f٤١٦٨).loadMoreComplete();
            return;
        }
        this.f٤١٦٦.setRefreshing(false);
        UserInfo cacheUserInfoByUid = CoreManager.getCore(IUserCore.class).getCacheUserInfoByUid(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid(), false);
        if (cacheUserInfoByUid != null && cacheUserInfoByUid.getFriendNum() != friendListInfo.getTotalUserSize()) {
            CoreManager.getCore(IUserCore.class).updateCurrentUserInfo();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C٣٨١٧(8));
        if (AbstractC٢٤٤٠.m٨٣٤٨(vipUserInfos)) {
            arrayList.add(new C٣٨١٧(9));
            ((FriendsListAdapter) this.f٤١٦٨).f٦٨٨٤ = 0;
        } else {
            arrayList.addAll(vipUserInfos);
            ((FriendsListAdapter) this.f٤١٦٨).f٦٨٨٤ = vipUserInfos.size();
        }
        arrayList.add(new C٣٨١٧(10));
        if (AbstractC٢٤٤٠.m٨٣٤٨(userInfos)) {
            arrayList.add(new C٣٨١٧(11));
        } else {
            arrayList.addAll(userInfos);
        }
        ((FriendsListAdapter) this.f٤١٦٨).setNewData(arrayList);
        ((FriendsListAdapter) this.f٤١٦٨).disableLoadMoreIfNotFullPage(this.f٤١٦٥);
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
        FriendNormalInfo friendNormalInfo = (BaseVipListInfo) ((FriendsListAdapter) this.f٤١٦٨).getData().get(i);
        if (friendNormalInfo instanceof FriendNormalInfo) {
            FriendNormalInfo friendNormalInfo2 = friendNormalInfo;
            if (90000000 == friendNormalInfo2.getRoomUid() || friendNormalInfo2.getRoomUid() == 0) {
                ऐसधर.यॿळप(this, friendNormalInfo2.getUid());
            } else {
                ओथऱछ.पखऊय(this, friendNormalInfo2.getRoomUid(), friendNormalInfo2.getRoomType());
            }
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final String mo٦٤٤٠() {
        return getString(R.string.my_friend);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤١() {
        ((MainMessagePresenter) getMvpPresenter()).getFriendsList(this.f٤١٦٩);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final int mo٦٤٤٣() {
        return R.layout.ar;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٤() {
        ((MainMessagePresenter) getMvpPresenter()).getFriendsList(this.f٤١٦٩);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٥(AppToolBar appToolBar) {
        appToolBar.getTvTitle().getPaint().setFakeBoldText(true);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٦() {
        ((FriendsListAdapter) this.f٤١٦٨).setOnItemClickListener(this);
        ((FriendsListAdapter) this.f٤١٦٨).setOnItemChildClickListener(this);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final BaseQuickAdapter mo٦٤٤٧() {
        return new FriendsListAdapter();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٢() {
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}