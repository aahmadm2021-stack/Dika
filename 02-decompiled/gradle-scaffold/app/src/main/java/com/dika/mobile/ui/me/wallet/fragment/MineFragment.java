package com.dika.mobile.ui.me.wallet.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥;
import com.dika.mobile.ui.me.adapter.MineAdapter;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.dika.mobile.ui.me.setting.activity.FeedbackActivity;
import com.dika.mobile.ui.me.setting.activity.SettingActivity;
import com.dika.mobile.ui.me.shopping.activity.DressUpMallActivity;
import com.dika.mobile.ui.me.user.activity.MedalListActivity;
import com.dika.mobile.ui.me.user.activity.UserInvitationActivity;
import com.dika.mobile.ui.me.user.activity.WatchLiveListActivity;
import com.dika.mobile.ui.me.wallet.fragment.MineFragment;
import com.dika.mobile.ui.message.activity.AttentionListActivity;
import com.dika.mobile.ui.message.activity.BlackListActivity;
import com.dika.mobile.ui.message.activity.FansListActivity;
import com.dika.mobile.ui.message.activity.FriendsListActivity;
import com.dika.mobile.ui.wallet.activity.WalletActivity;
import com.dika.mobile.ui.web.activity.CommonWebViewActivity;
import com.dika.mobile.ui.widget.LogoTextView;
import com.dika.mobile.ui.widget.PrettyIDView;
import com.dika.mobile.ui.widget.theme.ThemeView;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.FragmentMeMainBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.erban.libcommon.glide.रझॵऋ;
import com.tongdaxing.erban.libcommon.widget.NickNameView;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.initial.ClientConfigure;
import com.tongdaxing.xchat_core.bean.user.LaborUnionInfo;
import com.tongdaxing.xchat_core.bean.user.MeInfo;
import com.tongdaxing.xchat_core.bean.user.SVipDetailInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.bean.user.VipDetailInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_core.pay.bean.PointInfo;
import com.tongdaxing.xchat_core.pay.bean.WalletInfo;
import com.tongdaxing.xchat_core.praise.IPraiseClient;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.SVipResUtil;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.turingfd.sdk.pri_mini.ऐसधर;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import p٠١٥.AbstractC٢٤٢٧;
import p٠٦٤.C٢٧٤٢;
import p١١٤.C٣٠٣٤;
import p١٨٩.InterfaceC٣٣٨٧;
import p٢١١.C٣٥٠٩;
import यईमज.ओथऱछ;

@CreatePresenter(MinePresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Self / Owner View, Host / Room Owner vs Audience, Agency / Agent / Celebrity / Official
 * Self / Owner View Signals: getCurrentUserId, wallet, WalletActivity, WalletInfo, walletCheck, wallet_check, walletInfo
 * Domain Role Signals: isAnchor, isAgent
 * Key Role Branches:
 *   - L825 [Host / Master / Slave]: if (userInfo.isAnchor()) {
 */
public final class MineFragment extends AbstractKeyEventCallbackC١٤٤٥<InterfaceC٣٣٨٧, MinePresenter> implements InterfaceC٣٣٨٧, View.OnClickListener {

    public boolean f٦٨٤٠;

    public UserInfo f٦٨٤١;

    public boolean f٦٨٤٢;

    public FragmentMeMainBinding f٦٨٤٣;

    public final Object f٦٨٤٤;

    public final Object f٦٨٤٥;

    public final Object f٦٨٤٦;

    public MineFragment() {
        C٢٧٤٢ r0 = new C٢٧٤٢(17);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f٦٨٤٦ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, r0);
        this.f٦٨٤٤ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٢٧٤٢(18));
        this.f٦٨٤٥ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٢٧٤٢(19));
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentMeMainBinding fragmentMeMainBindingInflate = FragmentMeMainBinding.inflate(layoutInflater, viewGroup, false);
        this.f٦٨٤٣ = fragmentMeMainBindingInflate;
        View root = fragmentMeMainBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.gv;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, kotlin.ॿशऔठ] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final void initiate() {
        boolean z;
        FragmentMeMainBinding fragmentMeMainBinding;
        LogoTextView logoTextView;
        LogoTextView logoTextView2;
        LogoTextView logoTextView3;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        FragmentMeMainBinding fragmentMeMainBinding2 = this.f٦٨٤٣;
        if (fragmentMeMainBinding2 != null && (recyclerView3 = fragmentMeMainBinding2.rvList1) != null) {
            Context context = recyclerView3.getContext();
            Intrinsics.ञड़ख़ॡ(context);
            recyclerView3.setLayoutManager(new MineFragment$initiate$1$1(context, 4));
            recyclerView3.setNestedScrollingEnabled(false);
            MineAdapter mineAdapter = m٦٤٠٢();
            if (!this.f٦٨٤٠) {
                final int i = 0;
                mineAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener(this) { // from class: ठॸऒच.ओथऱछ

                    public final /* synthetic */ MineFragment f١١٧٩٢;

                    {
                        this.f١١٧٩٢ = this;
                    }

                    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.Object, kotlin.ॿशऔठ] */
                    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object, kotlin.ॿशऔठ] */
                    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) throws IllegalStateException {
                        MeInfo meInfo;
                        MeInfo meInfo2;
                        MeInfo meInfo3;
                        switch (i) {
                            case 0:
                                MineFragment mineFragment = this.f١١٧٩٢;
                                List<MeInfo> data = mineFragment.m٦٤٠٢().getData();
                                Intrinsics.ञड़ख़ॡ(data);
                                if (data.isEmpty() || i2 < 0 || i2 >= data.size()) {
                                    data = null;
                                }
                                if (data != null && (meInfo = (MeInfo) data.get(i2)) != null) {
                                    mineFragment.m٦٤٠١(meInfo);
                                    break;
                                }
                                break;
                            case 1:
                                MineFragment mineFragment2 = this.f١١٧٩٢;
                                List<MeInfo> data2 = ((MineAdapter) mineFragment2.f٦٨٤٤.getValue()).getData();
                                Intrinsics.ञड़ख़ॡ(data2);
                                if (data2.isEmpty() || i2 < 0 || i2 >= data2.size()) {
                                    data2 = null;
                                }
                                if (data2 != null && (meInfo2 = (MeInfo) data2.get(i2)) != null) {
                                    mineFragment2.m٦٤٠١(meInfo2);
                                    break;
                                }
                                break;
                            default:
                                MineFragment mineFragment3 = this.f١١٧٩٢;
                                List<MeInfo> data3 = ((MineAdapter) mineFragment3.f٦٨٤٥.getValue()).getData();
                                Intrinsics.ञड़ख़ॡ(data3);
                                if (data3.isEmpty() || i2 < 0 || i2 >= data3.size()) {
                                    data3 = null;
                                }
                                if (data3 != null && (meInfo3 = (MeInfo) data3.get(i2)) != null) {
                                    mineFragment3.m٦٤٠١(meInfo3);
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
            recyclerView3.setAdapter(mineAdapter);
            recyclerView3.setHasFixedSize(true);
        }
        ClientConfigure clientConfigure = DemoCache.readClientConfigure();
        if (clientConfigure != null ? clientConfigure.isSuperAdminEntry() : false) {
            UserInfo userInfo = this.f٦٨٤١;
            if (userInfo != null ? userInfo.isOuterTube() : false) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        ((MinePresenter) getMvpPresenter()).getClass();
        ArrayList arrayList = MinePresenter.m٦٠٥٢(z);
        for (MeInfo meInfo : m٦٤٠٢().getData()) {
            if (meInfo.getItemType() == 13) {
                UserInfo userInfo2 = this.f٦٨٤١;
                meInfo.setHasVip((userInfo2 != null ? userInfo2.getVip() : null) != null);
            }
        }
        m٦٤٠٢().setNewData(arrayList);
        FragmentMeMainBinding fragmentMeMainBinding3 = this.f٦٨٤٣;
        ?? r4 = this.f٦٨٤٤;
        if (fragmentMeMainBinding3 != null && (recyclerView2 = fragmentMeMainBinding3.rvList2) != null) {
            Context context2 = recyclerView2.getContext();
            Intrinsics.ञड़ख़ॡ(context2);
            recyclerView2.setLayoutManager(new MineFragment$initiate$2$1(context2, 4));
            recyclerView2.setNestedScrollingEnabled(false);
            MineAdapter mineAdapter2 = (MineAdapter) r4.getValue();
            if (!this.f٦٨٤٠) {
                final int i2 = 1;
                mineAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener(this) { // from class: ठॸऒच.ओथऱछ

                    public final /* synthetic */ MineFragment f١١٧٩٢;

                    {
                        this.f١١٧٩٢ = this;
                    }

                    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.Object, kotlin.ॿशऔठ] */
                    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object, kotlin.ॿशऔठ] */
                    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) throws IllegalStateException {
                        MeInfo meInfo2;
                        MeInfo meInfo3;
                        MeInfo meInfo4;
                        switch (i2) {
                            case 0:
                                MineFragment mineFragment = this.f١١٧٩٢;
                                List<MeInfo> data = mineFragment.m٦٤٠٢().getData();
                                Intrinsics.ञड़ख़ॡ(data);
                                if (data.isEmpty() || i3 < 0 || i3 >= data.size()) {
                                    data = null;
                                }
                                if (data != null && (meInfo2 = (MeInfo) data.get(i3)) != null) {
                                    mineFragment.m٦٤٠١(meInfo2);
                                    break;
                                }
                                break;
                            case 1:
                                MineFragment mineFragment2 = this.f١١٧٩٢;
                                List<MeInfo> data2 = ((MineAdapter) mineFragment2.f٦٨٤٤.getValue()).getData();
                                Intrinsics.ञड़ख़ॡ(data2);
                                if (data2.isEmpty() || i3 < 0 || i3 >= data2.size()) {
                                    data2 = null;
                                }
                                if (data2 != null && (meInfo3 = (MeInfo) data2.get(i3)) != null) {
                                    mineFragment2.m٦٤٠١(meInfo3);
                                    break;
                                }
                                break;
                            default:
                                MineFragment mineFragment3 = this.f١١٧٩٢;
                                List<MeInfo> data3 = ((MineAdapter) mineFragment3.f٦٨٤٥.getValue()).getData();
                                Intrinsics.ञड़ख़ॡ(data3);
                                if (data3.isEmpty() || i3 < 0 || i3 >= data3.size()) {
                                    data3 = null;
                                }
                                if (data3 != null && (meInfo4 = (MeInfo) data3.get(i3)) != null) {
                                    mineFragment3.m٦٤٠١(meInfo4);
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
            recyclerView2.setAdapter(mineAdapter2);
            recyclerView2.setHasFixedSize(true);
        }
        ((MinePresenter) getMvpPresenter()).getClass();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new MeInfo(14, R.mipmap.n0, R.string.menu_history));
        arrayList2.add(new MeInfo(17, R.mipmap.mo, R.string.black_list));
        arrayList2.add(new MeInfo(4, R.mipmap.mq, R.string.setting_feedback));
        arrayList2.add(new MeInfo(16, R.mipmap.mx, R.string.b6d));
        ((MineAdapter) r4.getValue()).setNewData(arrayList2);
        FragmentMeMainBinding fragmentMeMainBinding4 = this.f٦٨٤٣;
        ?? r5 = this.f٦٨٤٥;
        if (fragmentMeMainBinding4 != null && (recyclerView = fragmentMeMainBinding4.rvList3) != null) {
            Context context3 = recyclerView.getContext();
            Intrinsics.ञड़ख़ॡ(context3);
            recyclerView.setLayoutManager(new MineFragment$initiate$3$1(context3, 4));
            recyclerView.setNestedScrollingEnabled(false);
            MineAdapter mineAdapter3 = (MineAdapter) r5.getValue();
            if (!this.f٦٨٤٠) {
                final int i3 = 2;
                mineAdapter3.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener(this) { // from class: ठॸऒच.ओथऱछ

                    public final /* synthetic */ MineFragment f١١٧٩٢;

                    {
                        this.f١١٧٩٢ = this;
                    }

                    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.Object, kotlin.ॿशऔठ] */
                    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object, kotlin.ॿशऔठ] */
                    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i4) throws IllegalStateException {
                        MeInfo meInfo2;
                        MeInfo meInfo3;
                        MeInfo meInfo4;
                        switch (i3) {
                            case 0:
                                MineFragment mineFragment = this.f١١٧٩٢;
                                List<MeInfo> data = mineFragment.m٦٤٠٢().getData();
                                Intrinsics.ञड़ख़ॡ(data);
                                if (data.isEmpty() || i4 < 0 || i4 >= data.size()) {
                                    data = null;
                                }
                                if (data != null && (meInfo2 = (MeInfo) data.get(i4)) != null) {
                                    mineFragment.m٦٤٠١(meInfo2);
                                    break;
                                }
                                break;
                            case 1:
                                MineFragment mineFragment2 = this.f١١٧٩٢;
                                List<MeInfo> data2 = ((MineAdapter) mineFragment2.f٦٨٤٤.getValue()).getData();
                                Intrinsics.ञड़ख़ॡ(data2);
                                if (data2.isEmpty() || i4 < 0 || i4 >= data2.size()) {
                                    data2 = null;
                                }
                                if (data2 != null && (meInfo3 = (MeInfo) data2.get(i4)) != null) {
                                    mineFragment2.m٦٤٠١(meInfo3);
                                    break;
                                }
                                break;
                            default:
                                MineFragment mineFragment3 = this.f١١٧٩٢;
                                List<MeInfo> data3 = ((MineAdapter) mineFragment3.f٦٨٤٥.getValue()).getData();
                                Intrinsics.ञड़ख़ॡ(data3);
                                if (data3.isEmpty() || i4 < 0 || i4 >= data3.size()) {
                                    data3 = null;
                                }
                                if (data3 != null && (meInfo4 = (MeInfo) data3.get(i4)) != null) {
                                    mineFragment3.m٦٤٠١(meInfo4);
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
            recyclerView.setAdapter(mineAdapter3);
            recyclerView.setHasFixedSize(true);
        }
        ((MinePresenter) getMvpPresenter()).getClass();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(new MeInfo(21, R.mipmap.mm, R.string.menu_agent_wallet));
        arrayList3.add(new MeInfo(22, R.mipmap.n1, R.string.menu_withdrawal_order));
        arrayList3.add(new MeInfo(23, R.mipmap.mw, R.string.menu_recharge));
        ((MineAdapter) r5.getValue()).setNewData(arrayList3);
        FragmentMeMainBinding fragmentMeMainBinding5 = this.f٦٨٤٣;
        if (fragmentMeMainBinding5 != null && (logoTextView3 = fragmentMeMainBinding5.tvWallet1Count) != null) {
            logoTextView3.setSelected(true);
        }
        FragmentMeMainBinding fragmentMeMainBinding6 = this.f٦٨٤٣;
        if (fragmentMeMainBinding6 != null && (logoTextView2 = fragmentMeMainBinding6.tvWallet2Count) != null) {
            logoTextView2.setSelected(true);
        }
        FragmentMeMainBinding fragmentMeMainBinding7 = this.f٦٨٤٣;
        if (fragmentMeMainBinding7 != null && (logoTextView = fragmentMeMainBinding7.tvPointCount) != null) {
            logoTextView.setSelected(true);
        }
        if (!this.f٦٨٤٠ && (fragmentMeMainBinding = this.f٦٨٤٣) != null) {
            fragmentMeMainBinding.ivAvatar.setOnClickListener(this);
            fragmentMeMainBinding.copyId.setOnClickListener(this);
            fragmentMeMainBinding.gpFriends.setOnClickListener(this);
            fragmentMeMainBinding.gpAttentions.setOnClickListener(this);
            fragmentMeMainBinding.gpFans.setOnClickListener(this);
            fragmentMeMainBinding.walletCheck.setOnClickListener(this);
            fragmentMeMainBinding.bgWallet2.setOnClickListener(this);
            fragmentMeMainBinding.bgPoint.setOnClickListener(this);
            fragmentMeMainBinding.bgSvip.setOnClickListener(this);
            fragmentMeMainBinding.sbSvipMp.setOnClickListener(this);
        }
        if (this.f٦٨٤٠) {
            ((MinePresenter) getMvpPresenter()).m٦٠٩٥();
        }
    }

    @CoreEvent(coreClientClass = IPraiseClient.class)
    public final void onCanceledPraise(String str, boolean z) {
        CoreManager.getCore(IUserCore.class).requestUserInfo(((MinePresenter) getMvpPresenter()).getCurrentUserId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onClick(View view) throws IllegalStateException {
        SVipDetailInfo svip;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_avatar) {
            UserInfo userInfo = this.f٦٨٤١;
            if (userInfo != null) {
                ऐसधर.यॿळप(this.mContext, userInfo.getUid());
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.a0e) {
            Context context = this.mContext;
            int i = FriendsListActivity.f٦٨٧١;
            context.startActivity(new Intent(context, FriendsListActivity.class));
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.a0a) {
            Context context2 = this.mContext;
            int i2 = AttentionListActivity.f٦٨٦٧;
            context2.startActivity(new Intent(context2, AttentionListActivity.class));
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.a0c) {
            Context context3 = this.mContext;
            int i3 = FansListActivity.f٦٨٦٩;
            context3.startActivity(new Intent(context3, FansListActivity.class));
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.p2) {
            UserInfo userInfo2 = this.f٦٨٤١;
            if (userInfo2 != null) {
                AbstractC١٢٩٥.m٣٥١٩(String.valueOf(userInfo2.getErbanNo()));
                toast(R.string.message_view_copy_success);
                return;
            }
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.wallet_check) || (numValueOf != null && numValueOf.intValue() == R.id.bg_wallet2)) {
            startActivity(new Intent(requireContext(), WalletActivity.class));
            return;
        }
        int i4 = 0;
        if (numValueOf != null && numValueOf.intValue() == R.id.bg_point) {
            FirebaseStatisticManager.onFirebaseEvent("click_me_point_center");
            int i5 = CommonWebViewActivity.f٦٩٧٤;
            Context context4 = this.mContext;
            Intrinsics.checkNotNullExpressionValue(context4, "mContext");
            UserInfo userInfo3 = this.f٦٨٤١;
            if (userInfo3 != null && userInfo3.isGuildManager()) {
                i4 = 1;
            }
            AbstractC٢٤٢٧.m٨٢٤٢(context4, BaseUrl.getPointsCenterUrl(i4));
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.hj) {
            FirebaseStatisticManager.onFirebaseEvent("svip_click_card");
            int i6 = CommonWebViewActivity.f٦٩٧٤;
            Context context5 = this.mContext;
            Intrinsics.checkNotNullExpressionValue(context5, "mContext");
            AbstractC٢٤٢٧.m٨٢٤٢(context5, BaseUrl.getSVipPrivilegeUrl());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.au7) {
            FirebaseStatisticManager.onFirebaseEvent("svip_click_anonymous");
            UserInfo userInfo4 = this.f٦٨٤١;
            if (userInfo4 != null && (svip = userInfo4.getSvip()) != null && svip.isSvipAnonymousEnable()) {
                i4 = 1;
            }
            CoreManager.getCore(IUserCore.class).requestUpdateSVipAnonymous(i4 ^ 1);
        }
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onCurrentUserInfoUpdate(UserInfo userInfo) {
        mo١٠٠٩٣(userInfo, true);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        FragmentMeMainBinding fragmentMeMainBinding = this.f٦٨٤٣;
        रझॵऋ.ओथऱछ(fragmentMeMainBinding != null ? fragmentMeMainBinding.ivUserLevel : null);
        FragmentMeMainBinding fragmentMeMainBinding2 = this.f٦٨٤٣;
        रझॵऋ.ओथऱछ(fragmentMeMainBinding2 != null ? fragmentMeMainBinding2.ivExperLevel : null);
        FragmentMeMainBinding fragmentMeMainBinding3 = this.f٦٨٤٣;
        रझॵऋ.ओथऱछ(fragmentMeMainBinding3 != null ? fragmentMeMainBinding3.ivCharmLevel : null);
        this.f٦٨٤٣ = null;
        super.onDestroyView();
    }

    public final void onFindViews() {
        ThemeView themeView;
        super.onFindViews();
        FragmentMeMainBinding fragmentMeMainBinding = this.f٦٨٤٣;
        if (fragmentMeMainBinding == null || (themeView = fragmentMeMainBinding.ivBg) == null) {
            return;
        }
        themeView.setPreview(this.f٦٨٤٠);
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void onGetWalletInfo(WalletInfo walletInfo) {
        LogoTextView logoTextView;
        LogoTextView logoTextView2;
        if (walletInfo != null) {
            long jFloor = (long) Math.floor(walletInfo.goldNum);
            FragmentMeMainBinding fragmentMeMainBinding = this.f٦٨٤٣;
            if (fragmentMeMainBinding != null && (logoTextView2 = fragmentMeMainBinding.tvWallet1Count) != null) {
                logoTextView2.setText(String.valueOf(jFloor));
            }
            FragmentMeMainBinding fragmentMeMainBinding2 = this.f٦٨٤٣;
            if (fragmentMeMainBinding2 == null || (logoTextView = fragmentMeMainBinding2.tvWallet2Count) == null) {
                return;
            }
            logoTextView.setText(String.valueOf(jFloor));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onHiddenChanged(boolean z) {
        super/*androidx.fragment.app.Fragment*/.onHiddenChanged(z);
        if (z) {
            return;
        }
        ((MinePresenter) getMvpPresenter()).m٦٠٩٥();
        CoreManager.getCore(IUserCore.class).requestUserInfo(((MinePresenter) getMvpPresenter()).getCurrentUserId());
        ((MinePresenter) getMvpPresenter()).m٦٠٦٤();
        ((MinePresenter) getMvpPresenter()).m٦٠٨٢();
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        this.f٦٨٤٠ = bundle != null ? bundle.getBoolean("IS_PREVIEW", false) : false;
    }

    @CoreEvent(coreClientClass = IPraiseClient.class)
    public final void onPraise(String str) {
        CoreManager.getCore(IUserCore.class).requestUserInfo(((MinePresenter) getMvpPresenter()).getCurrentUserId());
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (((MinePresenter) getMvpPresenter()).isMyself(userInfo != null ? userInfo.getUid() : 0L)) {
            mo١٠٠٩٣(userInfo, true);
            ((MinePresenter) getMvpPresenter()).m٦٠٦٠();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onResume() {
        UserInfo userInfo;
        super.onResume();
        if (isVisible()) {
            CoreManager.getCore(IUserCore.class).requestUserInfo(((MinePresenter) getMvpPresenter()).getCurrentUserId());
        }
        if (this.f٦٨٤٢ && (userInfo = this.f٦٨٤١) != null && userInfo.isGuildManager()) {
            this.f٦٨٤٢ = false;
            ((MinePresenter) getMvpPresenter()).m٦٠٨٦();
        }
        ((MinePresenter) getMvpPresenter()).m٦٠٦٤();
        ((MinePresenter) getMvpPresenter()).m٦٠٨٢();
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠٠٨٩(PointInfo pointInfo) {
        LogoTextView logoTextView;
        if (pointInfo != null) {
            long jFloor = (long) Math.floor(pointInfo.pointAmount);
            FragmentMeMainBinding fragmentMeMainBinding = this.f٦٨٤٣;
            if (fragmentMeMainBinding == null || (logoTextView = fragmentMeMainBinding.tvPointCount) == null) {
                return;
            }
            logoTextView.setText(String.valueOf(jFloor));
        }
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠٠٩٠(LaborUnionInfo laborUnionInfo) {
        Iterator it = m٦٤٠٢().getData().iterator();
        while (true) {
            if (!it.hasNext()) {
                m٦٤٠٢().notifyItemRangeChanged(0, m٦٤٠٢().getItemCount());
                return;
            } else {
                MeInfo meInfo = (MeInfo) it.next();
                if (meInfo.getItemType() == 8) {
                    meInfo.setAuditCount(laborUnionInfo != null ? laborUnionInfo.getAuditCount() : 0);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠٠٩٣(UserInfo userInfo, boolean z) {
        Group group;
        FragmentMeMainBinding fragmentMeMainBinding;
        Long svipExpireTime;
        String experLevelPic;
        String charmLevelPic;
        this.f٦٨٤١ = userInfo;
        if (userInfo != null) {
            FragmentMeMainBinding fragmentMeMainBinding2 = this.f٦٨٤٣;
            if (fragmentMeMainBinding2 != null) {
                fragmentMeMainBinding2.ivAvatar.setupWearPreviewView(userInfo);
                NickNameView nickNameView = fragmentMeMainBinding2.tvNickName;
                nickNameView.setText(userInfo.getNick());
                VipDetailInfo vip = userInfo.getVip();
                nickNameView.setVipGrade(Integer.valueOf(vip != null ? vip.getVipGrade() : 0));
                String videoRoomExperLevelPic = userInfo.getVideoRoomExperLevelPic();
                if ((videoRoomExperLevelPic == null || videoRoomExperLevelPic.length() == 0) && (((experLevelPic = userInfo.getExperLevelPic()) == null || experLevelPic.length() == 0) && ((charmLevelPic = userInfo.getCharmLevelPic()) == null || charmLevelPic.length() == 0))) {
                    ॺलऎऑ.ळउॷठ(fragmentMeMainBinding2.ivExperLevel);
                    ॺलऎऑ.ळउॷठ(fragmentMeMainBinding2.ivCharmLevel);
                    ॺलऎऑ.ळउॷठ(fragmentMeMainBinding2.ivUserLevel);
                } else {
                    ॺलऎऑ.ॿशऔठ(fragmentMeMainBinding2.ivUserLevel, userInfo.getVideoRoomExperLevelPic());
                    ॺलऎऑ.ॿशऔठ(fragmentMeMainBinding2.ivExperLevel, userInfo.getExperLevelPic());
                    ॺलऎऑ.ॿशऔठ(fragmentMeMainBinding2.ivCharmLevel, userInfo.getCharmLevelPic());
                }
                PrettyIDView.m٦٥٣٩(fragmentMeMainBinding2.tvId, Long.valueOf(userInfo.getErbanNo()), userInfo.isHasPrettyErbanNo(), Integer.valueOf(userInfo.getNoLevel()), 8);
                fragmentMeMainBinding2.tvFriendsNum.setText(String.valueOf(userInfo.getFriendNum()));
                fragmentMeMainBinding2.tvAttentionsNum.setText(String.valueOf(userInfo.getFollowNum()));
                fragmentMeMainBinding2.tvFansNum.setText(String.valueOf(userInfo.getFansNum()));
            }
            UserInfo userInfo2 = this.f٦٨٤١;
            if (userInfo2 != null && (fragmentMeMainBinding = this.f٦٨٤٣) != null) {
                SVipDetailInfo svip = userInfo2.getSvip();
                int svipLv = svip != null ? svip.getSvipLv() : 0;
                fragmentMeMainBinding.icSvipTag.setImageResource(svipLv == 0 ? R.mipmap.ic_svip_non : SVipResUtil.getSVipIcon(svipLv));
                if (svipLv == 0) {
                    ॺलऎऑ.ढऒॶख़(fragmentMeMainBinding.icSvip);
                    SVGAExtKt.release$default(fragmentMeMainBinding.svgaSvip, false, 1, (Object) null);
                } else {
                    ॺलऎऑ.ङछॿश(fragmentMeMainBinding.icSvip);
                    int sVipMedalResource = SVipResUtil.getSVipMedalResource(svipLv);
                    String resourceOnlinePathById = sVipMedalResource > 0 ? AppGlobalVariable.INSTANCE.getResourceOnlinePathById(sVipMedalResource) : "";
                    if (resourceOnlinePathById == null || resourceOnlinePathById.length() == 0) {
                        SVGAExtKt.release$default(fragmentMeMainBinding.svgaSvip, false, 1, (Object) null);
                    } else {
                        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.l8);
                        SVGAImageView sVGAImageView = fragmentMeMainBinding.svgaSvip;
                        sVGAImageView.इॡॵग(resourceOnlinePathById, new com.opensource.svgaplayer.ॺलऎऑ(dimensionPixelOffset, dimensionPixelOffset, 0, 56, false), new C٣٠٣٤(sVGAImageView, 1), new C٣٠٣٤(sVGAImageView, 2));
                    }
                }
                SVipDetailInfo svip2 = userInfo2.getSvip();
                long jLongValue = (svip2 == null || (svipExpireTime = svip2.getSvipExpireTime()) == null) ? 0L : svipExpireTime.longValue();
                if (jLongValue > 0) {
                    fragmentMeMainBinding.tvSvipTime.setText(getString(R.string.svip_end_time, TimeUtils.getDateTimeString(jLongValue, "yyyy-MM-dd")));
                    ॺलऎऑ.ढऒॶख़(fragmentMeMainBinding.tvSvipTime);
                } else {
                    fragmentMeMainBinding.tvSvipTime.setText("");
                    ॺलऎऑ.ङछॿश(fragmentMeMainBinding.tvSvipTime);
                }
                SVipDetailInfo svip3 = userInfo2.getSvip();
                if (svip3 == null || !svip3.isHaveSvipAnonymousPrivilege()) {
                    fragmentMeMainBinding.tvSvipMp.setText(getString(R.string.svip_no_mp));
                    ॺलऎऑ.ङछॿश(fragmentMeMainBinding.sbSvipMp);
                } else {
                    fragmentMeMainBinding.tvSvipMp.setText(getString(R.string.svip_mp_title));
                    ॺलऎऑ.ढऒॶख़(fragmentMeMainBinding.sbSvipMp);
                    ImageView imageView = fragmentMeMainBinding.sbSvipMp;
                    SVipDetailInfo svip4 = userInfo2.getSvip();
                    imageView.setImageResource((svip4 == null || !svip4.isSvipAnonymousEnable()) ? R.mipmap.uq : R.mipmap.ur);
                }
            }
            ClientConfigure clientConfigure = DemoCache.readClientConfigure();
            boolean z2 = (clientConfigure != null ? clientConfigure.isSuperAdminEntry() : false) && userInfo.isBD();
            ((MinePresenter) getMvpPresenter()).getClass();
            ArrayList arrayList = MinePresenter.m٦٠٥٢(z2);
            for (MeInfo meInfo : m٦٤٠٢().getData()) {
                if (meInfo.getItemType() == 13) {
                    UserInfo userInfo3 = this.f٦٨٤١;
                    meInfo.setHasVip((userInfo3 != null ? userInfo3.getVip() : null) != null);
                }
            }
            m٦٤٠٢().setNewData(arrayList);
            if (userInfo.isGuildManager() && z) {
                ((MinePresenter) getMvpPresenter()).m٦٠٨٦();
            }
            FragmentMeMainBinding fragmentMeMainBinding3 = this.f٦٨٤٣;
            if (fragmentMeMainBinding3 != null && (group = fragmentMeMainBinding3.gAgentCenter) != null) {
                ॺलऎऑ.ओठउख(group, userInfo.isAgent());
            }
            UserInfo currentUserInfo = ((MinePresenter) getMvpPresenter()).getCurrentUserInfo();
            boolean zCheckBroadcast = currentUserInfo != null ? currentUserInfo.checkBroadcast() : false;
            FragmentMeMainBinding fragmentMeMainBinding4 = this.f٦٨٤٣;
            ॺलऎऑ.ओठउख(fragmentMeMainBinding4 != null ? fragmentMeMainBinding4.gWallet1 : null, !zCheckBroadcast);
            FragmentMeMainBinding fragmentMeMainBinding5 = this.f٦٨٤٣;
            ॺलऎऑ.ओठउख(fragmentMeMainBinding5 != null ? fragmentMeMainBinding5.gWallet2 : null, zCheckBroadcast);
            ((MinePresenter) getMvpPresenter()).m٦٠٦٤();
            if (zCheckBroadcast) {
                ((MinePresenter) getMvpPresenter()).m٦٠٨٢();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٦٤٠١(MeInfo meInfo) throws IllegalStateException {
        switch (meInfo.getItemType()) {
            case 4:
                C٣٥٠٩ r9 = FeedbackActivity.f٦٥٠٣;
                Context context = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context, "mContext");
                r9.getClass();
                C٣٥٠٩.m١٠٢٩٣(context);
                break;
            case 6:
                int i = CommonWebViewActivity.f٦٩٧٤;
                Context context2 = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context2, "mContext");
                AbstractC٢٤٢٧.m٨٢٤٢(context2, BaseUrl.getAnchorRecordUrl());
                break;
            case 8:
                if (this.f٦٨٤١ != null) {
                    MinePresenter minePresenter = (MinePresenter) getMvpPresenter();
                    UserInfo userInfo = this.f٦٨٤١;
                    minePresenter.m٦٠٥٩(userInfo != null ? userInfo.getUid() : 0L);
                    break;
                }
                break;
            case 9:
                int i2 = MedalListActivity.f٦٥٨٥;
                Context context3 = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context3, "mContext");
                long currentUserId = ((MinePresenter) getMvpPresenter()).getCurrentUserId();
                Intrinsics.checkNotNullParameter(context3, "context");
                Intent intent = new Intent(context3, MedalListActivity.class);
                intent.putExtra("UID", currentUserId);
                context3.startActivity(intent);
                break;
            case 12:
                int i3 = CommonWebViewActivity.f٦٩٧٤;
                Context context4 = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context4, "mContext");
                String myLevelUrl = BaseUrl.getMyLevelUrl();
                Intrinsics.checkNotNullParameter(context4, "context");
                Intent intent2 = new Intent(context4, CommonWebViewActivity.class);
                intent2.putExtra("url", myLevelUrl);
                intent2.putExtra("titleType", 2);
                context4.startActivity(intent2);
                break;
            case 13:
                int i4 = CommonWebViewActivity.f٦٩٧٤;
                Context context5 = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context5, "mContext");
                AbstractC٢٤٢٧.m٨٢٤٢(context5, BaseUrl.getVipPrivilegeUrl());
                break;
            case 14:
                int i5 = WatchLiveListActivity.f٦٦٤٧;
                Context context6 = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context6, "mContext");
                Intrinsics.checkNotNullParameter(context6, "context");
                context6.startActivity(new Intent(context6, WatchLiveListActivity.class));
                break;
            case 16:
                Context context7 = this.mContext;
                context7.startActivity(new Intent(context7, SettingActivity.class));
                break;
            case 17:
                Context context8 = this.mContext;
                int i6 = BlackListActivity.f٦٨٦٨;
                context8.startActivity(new Intent(context8, BlackListActivity.class));
                break;
            case 18:
                startActivity(new Intent(requireContext(), UserInvitationActivity.class));
                break;
            case 19:
                FirebaseStatisticManager.onFirebaseEvent("click_me_room");
                Context context9 = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context9, "mContext");
                ओथऱछ.छबऩआ(context9, ((MinePresenter) getMvpPresenter()).getCurrentUserId(), 3, 0, 120);
                break;
            case 20:
                int i7 = DressUpMallActivity.f٦٥٢٧;
                Context context10 = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context10, "mContext");
                नखऴॴ.ञठऐॻ(context10);
                break;
            case 21:
                int i8 = CommonWebViewActivity.f٦٩٧٤;
                Context context11 = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context11, "mContext");
                AbstractC٢٤٢٧.m٨٢٤٢(context11, BaseUrl.getAgentWalletUrl());
                break;
            case 22:
                int i9 = CommonWebViewActivity.f٦٩٧٤;
                Context context12 = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context12, "mContext");
                AbstractC٢٤٢٧.m٨٢٤٢(context12, BaseUrl.getWithdrawalOrderUrl());
                break;
            case 23:
                int i10 = CommonWebViewActivity.f٦٩٧٤;
                Context context13 = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context13, "mContext");
                AbstractC٢٤٢٧.m٨٢٤٢(context13, BaseUrl.getAgentRechargeUrl());
                break;
            case 24:
                int i11 = CommonWebViewActivity.f٦٩٧٤;
                Context context14 = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context14, "mContext");
                AbstractC٢٤٢٧.m٨٢٤٢(context14, BaseUrl.getSuperSystemUrl());
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final MineAdapter m٦٤٠٢() {
        return (MineAdapter) this.f٦٨٤٦.getValue();
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٢٤(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.isGuildManager()) {
                FirebaseStatisticManager.onFirebaseEvent("click_me_guild_manager");
                this.f٦٨٤٢ = true;
                int i = CommonWebViewActivity.f٦٩٧٤;
                Context context = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context, "mContext");
                AbstractC٢٤٢٧.m٨٢٤٢(context, BaseUrl.getAgencyCenterUrl());
                return;
            }
            if (userInfo.isAnchor()) { // [ROLE: Host / Master / Slave]
                FirebaseStatisticManager.onFirebaseEvent("click_me_guild_anchor");
                int i2 = CommonWebViewActivity.f٦٩٧٤;
                Context context2 = this.mContext;
                Intrinsics.checkNotNullExpressionValue(context2, "mContext");
                AbstractC٢٤٢٧.m٨٢٤٢(context2, BaseUrl.getAnchorAuthenticationUrl());
                return;
            }
            FirebaseStatisticManager.onFirebaseEvent("click_me_guild_normal");
            int i3 = CommonWebViewActivity.f٦٩٧٤;
            Context context3 = this.mContext;
            Intrinsics.checkNotNullExpressionValue(context3, "mContext");
            AbstractC٢٤٢٧.m٨٢٤٢(context3, BaseUrl.getAgencyListUrl());
        }
    }
}