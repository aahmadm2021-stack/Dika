package com.dika.mobile.ui.wallet.activity;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.AbstractC٠٧٣٦;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.ui.me.wallet.activity.AbstractC١٦٩٨;
import com.dika.mobile.ui.me.wallet.adapter.ChargeListAdapter;
import com.dika.mobile.ui.me.wallet.presenter.ChargePresenter;
import com.dika.mobile.ui.me.wallet.presenter.PayPresenter;
import com.dika.mobile.ui.me.wallet.presenter.PayPresenter$getSvipUpgradePopup$1;
import com.dika.mobile.ui.widget.AdBannerViewPager;
import com.juxiao.androidx.widget.षग़य़ख;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.databinding.ActivityWalletNormalBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.appsflyer.AppsFlyerEvent;
import com.tongdaxing.xchat_core.pay.IPayCoreClient;
import com.tongdaxing.xchat_core.pay.bean.ChargeItemInfo;
import com.tongdaxing.xchat_core.pay.bean.WalletInfo;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import p٠٣٧.C٢٦٣٤;
import p٠٦٤.C٢٧٤٢;
import p١٥٢.AbstractC٣١٩٠;
import p٢٦١.C٣٧٧٤;
import p٣١٢.C٤٠٦٧;

@CreatePresenter(ChargePresenter.class)
@Metadata
public final class WalletActivity extends AbstractC١٦٩٨ implements BaseQuickAdapter.OnItemClickListener {

    public static final /* synthetic */ int f٦٩٦٤ = 0;

    public int f٦٩٦٥;

    public final Object f٦٩٦٦ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٢٧٤٢(6));

    public ActivityWalletNormalBinding f٦٩٦٧;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.ui.me.wallet.activity.AbstractC١٦٩٨, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityWalletNormalBinding activityWalletNormalBindingInflate = ActivityWalletNormalBinding.inflate(getLayoutInflater());
        this.f٦٩٦٧ = activityWalletNormalBindingInflate;
        setContentView(activityWalletNormalBindingInflate.getRoot());
        CoreManager.addClient(this);
        ActivityWalletNormalBinding activityWalletNormalBinding = this.f٦٩٦٧;
        if (activityWalletNormalBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        RecyclerView recyclerView = activityWalletNormalBinding.rvList;
        recyclerView.setLayoutManager(new GridLayoutManager(2));
        recyclerView.addItemDecoration(new SpacingDecoration(recyclerView.getResources().getDimensionPixelOffset(R.dimen.dp_16), recyclerView.getResources().getDimensionPixelOffset(R.dimen.m2), false));
        ?? r2 = this.f٦٩٦٦;
        recyclerView.setAdapter((ChargeListAdapter) r2.getValue());
        recyclerView.setHasFixedSize(true);
        ((ChargeListAdapter) r2.getValue()).setOnItemClickListener(this);
        ((PayPresenter) getMvpPresenter()).m٦٤١٩(false);
        ((ChargePresenter) getMvpPresenter()).m٦٤١٤();
        ((ChargePresenter) getMvpPresenter()).m٦٤١٢();
        ((ChargePresenter) getMvpPresenter()).m٦٤١٥(false);
        ActivityWalletNormalBinding activityWalletNormalBinding2 = this.f٦٩٦٧;
        if (activityWalletNormalBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        back(activityWalletNormalBinding2.toolbar);
        ActivityWalletNormalBinding activityWalletNormalBinding3 = this.f٦٩٦٧;
        if (activityWalletNormalBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        ॺलऎऑ.ङछॿश(activityWalletNormalBinding3.tvH5Pay);
        ActivityWalletNormalBinding activityWalletNormalBinding4 = this.f٦٩٦٧;
        if (activityWalletNormalBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        ॺलऎऑ.ङछॿश(activityWalletNormalBinding4.tvRechargeTip);
        ActivityWalletNormalBinding activityWalletNormalBinding5 = this.f٦٩٦٧;
        if (activityWalletNormalBinding5 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        ॺलऎऑ.ङछॿश(activityWalletNormalBinding5.tvFeedback);
        ActivityWalletNormalBinding activityWalletNormalBinding6 = this.f٦٩٦٧;
        if (activityWalletNormalBinding6 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityWalletNormalBinding6.tvFeedback.setOnClickListener(new षग़य़ख(this, 23));
        ActivityWalletNormalBinding activityWalletNormalBinding7 = this.f٦٩٦٧;
        if (activityWalletNormalBinding7 != null) {
            activityWalletNormalBinding7.toolbar.setOnRightTitleClickListener(new C٢٦٣٤(this, 12));
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        CoreManager.removeClient(this);
        super.onDestroy();
    }

    @CoreEvent(coreClientClass = IPayCoreClient.class)
    public final void onHideWalletPage() {
        finish();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ?? r2 = this.f٦٩٦٦;
        List<ChargeItemInfo> data = ((ChargeListAdapter) r2.getValue()).getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        ChargeItemInfo chargeItemInfo = (ChargeItemInfo) CollectionsKt.सग़मब(i, data);
        if (chargeItemInfo != null) {
            this.f٦٩٦٥ = 0;
            this.f٦٨٣٣ = chargeItemInfo;
            ChargeListAdapter chargeListAdapter = (ChargeListAdapter) r2.getValue();
            chargeListAdapter.f٦٨٣٨ = i;
            chargeListAdapter.notifyItemRangeChanged(0, chargeListAdapter.getItemCount());
            m٦٣٩١();
        }
    }

    @CoreEvent(coreClientClass = IPayCoreClient.class)
    public final void onStartGooglePay(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "productId");
        this.f٦٩٦٥ = i;
        ChargeItemInfo chargeItemInfo = new ChargeItemInfo();
        chargeItemInfo.setChargeProdId(str);
        this.f٦٨٣٣ = chargeItemInfo;
        m٦٣٩١();
    }

    @Override // p٢٤٥.InterfaceC٣٧٠٨
    public final void mo١٠٥٧٣(List list) throws IllegalStateException, IllegalArgumentException {
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                ArrayList arrayList = (ArrayList) list;
                boolean z = this.f٦٨٢٩;
                Intrinsics.checkNotNullParameter(arrayList, "chargeInfos");
                C٤٠٦٧ r1 = new C٤٠٦٧();
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("CHARGE_DATA", arrayList);
                bundle.putBoolean("RECHARGE_INSUFFICIENT_BALANCE", z);
                r1.setArguments(bundle);
                showDialogFragment(r1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٤٥.InterfaceC٣٧٠٨
    public final void mo١٠٥٧٤(List list) {
        if (list == null || list.isEmpty()) {
            ActivityWalletNormalBinding activityWalletNormalBinding = this.f٦٩٦٧;
            if (activityWalletNormalBinding != null) {
                ॺलऎऑ.ङछॿश(activityWalletNormalBinding.bannerView);
                return;
            } else {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
        }
        ActivityWalletNormalBinding activityWalletNormalBinding2 = this.f٦٩٦٧;
        if (activityWalletNormalBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        ॺलऎऑ.ढऒॶख़(activityWalletNormalBinding2.bannerView);
        ActivityWalletNormalBinding activityWalletNormalBinding3 = this.f٦٩٦٧;
        if (activityWalletNormalBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AdBannerViewPager adBannerViewPager = activityWalletNormalBinding3.bannerView;
        AbstractC٠٧٣٦ lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        int i = AdBannerViewPager.f٧٠١٦;
        adBannerViewPager.m٦٥١٩(lifecycle, list, false);
    }

    @Override // p٢٤٥.InterfaceC٣٧٠٨
    public final void mo١٠٥٧٥(WalletInfo walletInfo, boolean z) {
        Locale locale = Locale.US;
        String string = getString(R.string.gold_number_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = AbstractC٣١٩٠.m٩٧٩٩(new Object[]{Double.valueOf(walletInfo != null ? walletInfo.getGoldNum() : 0.0d)}, 1, locale, string, "format(...)");
        Intrinsics.checkNotNullParameter(str, "count");
        ActivityWalletNormalBinding activityWalletNormalBinding = this.f٦٩٦٧;
        if (activityWalletNormalBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityWalletNormalBinding.tvDiamondCount.setText(str);
        if (this.f٦٩٦٥ == 3) {
            नखऴॴ.ऌझअच(this, AppsFlyerEvent.week_first_charge_dialog_recharge_success);
        }
        CoreManager.notifyClients(IPayCoreClient.class, "onFinishGooglePay", new Object[0]);
        if (this.f٦٨٣٢ && z) {
            CoreManager.notifyClients(IRoomCoreClient.class, "updateRoomRecharged", new Object[]{walletInfo, Boolean.valueOf(z)});
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // p٢٤٥.InterfaceC٣٧٠٨
    public final void mo١٠٥٧٦(List list) {
        ((ChargeListAdapter) this.f٦٩٦٦.getValue()).setNewData(list);
    }

    @Override // com.dika.mobile.ui.me.wallet.activity.AbstractC١٦٩٨
    public final void mo٦٥٠٧() {
        ((ChargePresenter) getMvpPresenter()).m٦٤١٩(true);
        C٣٧٧٤ r0 = ((ChargePresenter) getMvpPresenter()).m٦٤١٧();
        PayPresenter$getSvipUpgradePopup$1 payPresenter$getSvipUpgradePopup$1 = new PayPresenter$getSvipUpgradePopup$1();
        r0.getClass();
        Intrinsics.checkNotNullParameter(payPresenter$getSvipUpgradePopup$1, "callBack");
        r0.getRequest(UriProvider.getSvipUpgradePopup(), r0.getDefaultParams(), payPresenter$getSvipUpgradePopup$1);
    }

    @Override // com.dika.mobile.ui.me.wallet.activity.AbstractC١٦٩٨, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}