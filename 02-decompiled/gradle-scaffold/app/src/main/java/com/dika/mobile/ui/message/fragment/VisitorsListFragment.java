package com.dika.mobile.ui.message.fragment;

import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.C١١٠٤;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.base.fragment.ViewOnClickListenerC١٤٤٨;
import com.dika.mobile.presenter.message.MainMessagePresenter;
import com.dika.mobile.presenter.message.MainMessageView;
import com.dika.mobile.ui.message.adapter.VisitorsListAdapter;
import com.dika.mobile.ui.web.activity.CommonWebViewActivity;
import com.google.android.gms.auth.api.signin.internal.C١٨١٤;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.bean.user.VipDetailInfo;
import com.tongdaxing.xchat_core.bean.user.VisitorsInfo;
import com.tongdaxing.xchat_core.bean.user.VisitorsListInfo;
import com.tongdaxing.xchat_core.bean.vip.VipGradeInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_core.vip.IVipClient;
import com.tongdaxing.xchat_core.vip.IVipCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.VipResUtil;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٠١٥.AbstractC٢٤٢٧;
import p٠١٨.AbstractC٢٤٤٠;
import p١٩٥.C٣٤١٦;
import p٢٠٤.InterfaceC٣٤٨٠;
import p٢٨٤.AbstractC٣٨٦٨;

@CreatePresenter(MainMessagePresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: VIP / CP / Paid Tier
 * Detected Roles: VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: vipGrade
 * Key Role Branches:
 *   - L244 [VIP / CP / Paid]: if (vipGrade <= ((userInfo == null || (vip = userInfo.getVip()) == null) ? 0 : vip.getVipGrade()
 */
public final class VisitorsListFragment extends AbstractC١٤٥٠<VisitorsListAdapter, MainMessageView, MainMessagePresenter> implements MainMessageView, InterfaceC٣٤٨٠ {

    public TextView f٦٨٩٨;

    public VipGradeInfo f٦٨٩٩;

    public int f٦٩٠٠ = 1;

    public long f٦٩٠١;

    public TextView f٦٩٠٢;

    public TextView f٦٩٠٣;

    public TextView f٦٩٠٤;

    public RecycledImageView f٦٩٠٥;

    public Group f٦٩٠٦;

    public Group f٦٩٠٧;

    public UserInfo f٦٩٠٨;

    public static void m٦٤٥٨(VisitorsListFragment visitorsListFragment) {
        int i = CommonWebViewActivity.f٦٩٧٤;
        Context context = visitorsListFragment.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        AbstractC٢٤٢٧.m٨٢٤٢(context, BaseUrl.getVipPrivilegeUrl());
    }

    public static void m٦٤٥٩(VisitorsListFragment visitorsListFragment, int i) {
        VisitorsInfo visitorsInfo = (VisitorsInfo) ((VisitorsListAdapter) visitorsListFragment.f٤١٨٨).getData().get(i);
        ऐसधर.यॿळप(visitorsListFragment.mContext, visitorsListFragment.f٦٩٠٠ == 1 ? visitorsInfo.getUid() : visitorsInfo.getVisitUid());
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.ho;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        RecyclerView recyclerView = this.f٤١٩٠;
        if (recyclerView != null) {
            recyclerView.clearOnScrollListeners();
        }
        super.onDestroyView();
    }

    @CoreEvent(coreClientClass = IVipClient.class)
    public final void onGetVipGrade(String str, int i, VipGradeInfo vipGradeInfo) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(vipGradeInfo, "vipGradeInfo");
        if (Intrinsics.ओथऱछ(str, ((com.tongdaxing.erban.libcommon.base.ञड़ख़ॡ) this).TAG) && i == 2) {
            this.f٦٨٩٩ = vipGradeInfo;
            m٦٤٦١();
        }
    }

    @Override // com.dika.mobile.presenter.message.MainMessageView
    public final void onGetVisitorsListRecult(VisitorsListInfo visitorsListInfo) throws IllegalStateException, IllegalArgumentException {
        if (visitorsListInfo != null) {
            boolean z = AbstractC٢٤٤٠.m٨٣٤٧(visitorsListInfo.getPage());
            int i = this.f٤١٨٩;
            if (z && this.f٤١٨٥ == i && this.f٦٩٠٠ == 1) {
                TextView textView = this.f٦٩٠٣;
                if (textView == null) {
                    Intrinsics.थछबॼ("tvTotalVisitors");
                    throw null;
                }
                textView.setText(StringUtils.transformToK(visitorsListInfo.getTotalVisitorNum()));
                UserInfo userInfo = this.f٦٩٠٨;
                if ((userInfo != null ? userInfo.getVisitorNum() : 0L) != visitorsListInfo.getTotalVisitorNum()) {
                    CoreManager.getCore(IUserCore.class).updateCurrentUserInfo();
                }
                TextView textView2 = this.f٦٨٩٨;
                if (textView2 == null) {
                    Intrinsics.थछबॼ("tvTotalViews");
                    throw null;
                }
                textView2.setText(StringUtils.transformToK(visitorsListInfo.getTotalVisitNum()));
                TextView textView3 = this.f٦٩٠٤;
                if (textView3 == null) {
                    Intrinsics.थछबॼ("tvTodayVisitor");
                    throw null;
                }
                textView3.setText(StringUtils.transformToK(visitorsListInfo.getTodayVisitorNum()));
            }
            hideStatus();
            if (AbstractC٢٤٤٠.m٨٣٤٧(visitorsListInfo.getPage())) {
                if (this.f٤١٨٥ == i) {
                    this.f٤١٨٧.setRefreshing(false);
                    ((VisitorsListAdapter) this.f٤١٨٨).setNewData(visitorsListInfo.getPage());
                    ((VisitorsListAdapter) this.f٤١٨٨).disableLoadMoreIfNotFullPage(this.f٤١٩٠);
                } else {
                    ((VisitorsListAdapter) this.f٤١٨٨).addData((Collection) visitorsListInfo.getPage());
                    ((VisitorsListAdapter) this.f٤١٨٨).loadMoreComplete();
                }
                if (visitorsListInfo.getPage().size() < 20) {
                    VisitorsListAdapter visitorsListAdapter = (VisitorsListAdapter) this.f٤١٨٨;
                    VisitorsInfo visitorsInfo = new VisitorsInfo();
                    visitorsInfo.setItemType(1);
                    visitorsListAdapter.addData(visitorsInfo);
                    return;
                }
                return;
            }
            if (this.f٤١٨٥ != i) {
                if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                    ((VisitorsListAdapter) this.f٤١٨٨).loadMoreEnd(true);
                    return;
                } else {
                    this.f٤١٨٥--;
                    ((VisitorsListAdapter) this.f٤١٨٨).loadMoreFail();
                    return;
                }
            }
            ((VisitorsListAdapter) this.f٤١٨٨).setNewData(null);
            this.f٤١٨٧.setRefreshing(false);
            this.f٤١٩٠.smoothScrollToPosition(0);
            if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                showNoData(0, "");
            } else {
                showNetworkErr();
            }
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        this.f٦٩٠٠ = bundle != null ? bundle.getInt("bundle_type", 1) : 1;
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        ((MainMessagePresenter) getMvpPresenter()).getVisitorsList(this.f٦٩٠٠, this.f٤١٨٥);
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.getUid() != this.f٦٩٠١) {
                userInfo = null;
            }
            if (userInfo != null) {
                this.f٦٩٠٨ = userInfo;
            }
        }
        m٦٤٦١();
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfoWithVisit(UserInfo userInfo) {
        if (this.f٦٩٠٠ == 1 || userInfo == null) {
            return;
        }
        if (((VisitorsListAdapter) this.f٤١٨٨).getData().size() <= 0) {
            userInfo = null;
        }
        if (userInfo != null) {
            int size = ((VisitorsListAdapter) this.f٤١٨٨).getData().size();
            boolean z = false;
            for (int i = 0; i < size; i++) {
                if (((VisitorsInfo) ((VisitorsListAdapter) this.f٤١٨٨).getData().get(i)).getVisitUid() == userInfo.getUid()) {
                    VisitorsInfo visitorsInfo = (VisitorsInfo) ((VisitorsListAdapter) this.f٤١٨٨).getData().get(i);
                    visitorsInfo.setCount(visitorsInfo.getCount() + 1);
                    ((VisitorsListAdapter) this.f٤١٨٨).notifyItemChanged(i);
                    z = true;
                }
            }
            if (z) {
                return;
            }
            mo٨٨٤٣();
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final boolean mo٦٤٨٤() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٦٤٦١() {
        VipGradeInfo vipGradeInfo;
        VipDetailInfo vip;
        if (this.f٦٩٠٠ == 1 || this.f٦٩٠٨ == null || (vipGradeInfo = this.f٦٨٩٩) == null) {
            return;
        }
        int vipGrade = vipGradeInfo.getVipGrade();
        UserInfo userInfo = this.f٦٩٠٨;
        if (vipGrade <= ((userInfo == null || (vip = userInfo.getVip()) == null) ? 0 : vip.getVipGrade())) { // [ROLE: VIP / CP / Paid]
            Group group = this.f٦٩٠٧;
            if (group != null) {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(group);
                return;
            } else {
                Intrinsics.थछबॼ("gMyVisit");
                throw null;
            }
        }
        RecycledImageView recycledImageView = this.f٦٩٠٥;
        if (recycledImageView == null) {
            Intrinsics.थछबॼ("vipIcon");
            throw null;
        }
        recycledImageView.setImageResource(VipResUtil.getVipCornerMarkWithStrike(vipGradeInfo.getVipGrade()));
        TextView textView = this.f٦٩٠٢;
        if (textView == null) {
            Intrinsics.थछबॼ("vipHint");
            throw null;
        }
        textView.setText(getString(R.string.vip_dialog_hint_senes_delete_visit_record, String.valueOf(vipGradeInfo.getVipGrade())));
        Group group2 = this.f٦٩٠٧;
        if (group2 != null) {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(group2);
        } else {
            Intrinsics.थछबॼ("gMyVisit");
            throw null;
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٥() {
        ((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid();
        this.f٦٩٠١ = ((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid();
        IUserCore core = CoreManager.getCore(IUserCore.class);
        this.f٦٩٠٨ = core != null ? core.getCacheUserInfoByUid(this.f٦٩٠١) : null;
        this.f٦٩٠٦ = (Group) this.mView.findViewById(R.id.z1);
        this.f٦٩٠٧ = (Group) this.mView.findViewById(R.id.y4);
        int i = this.f٦٩٠٠;
        if (i == 1) {
            this.f٦٩٠٣ = this.mView.findViewById(R.id.tv_total_visitors);
            this.f٦٨٩٨ = this.mView.findViewById(R.id.tv_total_views);
            this.f٦٩٠٤ = this.mView.findViewById(R.id.tv_today_visitor);
            Group group = this.f٦٩٠٦;
            if (group != null) {
                group.setVisibility(0);
                return;
            } else {
                Intrinsics.थछबॼ("gWhoVisit");
                throw null;
            }
        }
        if (i == 2) {
            this.f٦٩٠٥ = this.mView.findViewById(R.id.vip_icon);
            this.f٦٩٠٢ = this.mView.findViewById(R.id.vip_hint);
            Group group2 = this.f٦٩٠٦;
            if (group2 == null) {
                Intrinsics.थछबॼ("gWhoVisit");
                throw null;
            }
            group2.setVisibility(8);
            View viewFindViewById = this.mView.findViewById(R.id.bg_my_visits);
            if (viewFindViewById == null) {
                Intrinsics.थछबॼ("bgMyVisit");
                throw null;
            }
            viewFindViewById.setOnClickListener(new ViewOnClickListenerC١٤٤٨(this, 25));
            CoreManager.getCore(IVipCore.class).getVipGrade(((com.tongdaxing.erban.libcommon.base.ञड़ख़ॡ) this).TAG, 2);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٦() {
        ((MainMessagePresenter) getMvpPresenter()).getVisitorsList(this.f٦٩٠٠, this.f٤١٨٥);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final AbstractC٠٧٦٨ mo٦٤٦٤() {
        return new LinearLayoutManager();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٦٥() {
        RecyclerView recyclerView = this.f٤١٩٠;
        C٣٤١٦ r2 = new C٣٤١٦(new C١٨١٤(this, 22));
        r2.f١٢٦٠٣ = AbstractC٢٤٤٠.m٨٣٣٩(this.mContext, 40.0f);
        int color = AbstractC٣٨٦٨.getColor(this.mContext, R.color.white);
        r2.f١٢٥٩٩ = color;
        r2.f١٢٦٠٢.setColor(color);
        r2.f١٢٥٩٧ = 1;
        r2.f١٢٦٠٤ = this.mContext.getColor(R.color.color_ffd8d8d8);
        Paint paint = new Paint();
        r2.f١٢٦٠١ = paint;
        paint.setColor(r2.f١٢٦٠٤);
        r2.f١٢٥٩٨ = AbstractC٢٤٤٠.m٨٣٣٩(this.mContext, 12.0f);
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        r2.f١٢٦٠٠ = true ^ org.slf4j.helpers.ञड़ख़ॡ.अरचॶ(context);
        recyclerView.addItemDecoration(r2);
    }

    @Override // p٢٠٤.InterfaceC٣٤٨٠
    public final void mo١٠٢٢٦() {
        CoreManager.getCore(IUserCore.class).requestUserInfo(this.f٦٩٠١);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        VisitorsListAdapter visitorsListAdapter = new VisitorsListAdapter(this.f٦٩٠٠);
        visitorsListAdapter.f٦٨٨٨ = this;
        visitorsListAdapter.setOnItemClickListener(new C١١٠٤(this, 29));
        return visitorsListAdapter;
    }
}