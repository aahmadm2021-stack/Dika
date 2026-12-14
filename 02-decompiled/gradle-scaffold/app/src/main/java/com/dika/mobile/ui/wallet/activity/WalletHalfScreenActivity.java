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
import com.tongdaxing.erban.databinding.ActivityWalletHalfscreenBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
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
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import p٠٦٤.C٢٧٤٢;
import p٢٦١.C٣٧٧٤;
import p٣١٢.C٤٠٦٧;

@CreatePresenter(ChargePresenter.class)
@Metadata
public final class WalletHalfScreenActivity extends AbstractC١٦٩٨ implements BaseQuickAdapter.OnItemClickListener {

    public static final /* synthetic */ int f٦٩٦٨ = 0;

    public int f٦٩٦٩;

    public boolean f٦٩٧٠;

    public final Object f٦٩٧١ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٢٧٤٢(7));

    public ActivityWalletHalfscreenBinding f٦٩٧٢;

    public boolean f٦٩٧٣;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.ui.me.wallet.activity.AbstractC١٦٩٨, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityWalletHalfscreenBinding activityWalletHalfscreenBindingInflate = ActivityWalletHalfscreenBinding.inflate(getLayoutInflater());
        this.f٦٩٧٢ = activityWalletHalfscreenBindingInflate;
        setContentView(activityWalletHalfscreenBindingInflate.getRoot());
        ActivityWalletHalfscreenBinding activityWalletHalfscreenBinding = this.f٦٩٧٢;
        if (activityWalletHalfscreenBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        RecyclerView recyclerView = activityWalletHalfscreenBinding.rvList;
        recyclerView.setLayoutManager(new GridLayoutManager(2));
        ?? r2 = this.f٦٩٧١;
        recyclerView.setAdapter((ChargeListAdapter) r2.getValue());
        recyclerView.setHasFixedSize(true);
        ((ChargeListAdapter) r2.getValue()).setOnItemClickListener(this);
        ((PayPresenter) getMvpPresenter()).m٦٤١٩(false);
        ((ChargePresenter) getMvpPresenter()).m٦٤١٤();
        ((ChargePresenter) getMvpPresenter()).m٦٤١٢();
        ((ChargePresenter) getMvpPresenter()).m٦٤١٥(true);
        ActivityWalletHalfscreenBinding activityWalletHalfscreenBinding2 = this.f٦٩٧٢;
        if (activityWalletHalfscreenBinding2 != null) {
            activityWalletHalfscreenBinding2.main.setOnClickListener(new षग़य़ख(this, 24));
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        CoreManager.notifyClients(IRoomCoreClient.class, "onHideHalfWallet", new Object[0]);
        super.onDestroy();
    }

    @CoreEvent(coreClientClass = IPayCoreClient.class)
    public final void onHideWalletPage() {
        finish();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ?? r2 = this.f٦٩٧١;
        List<ChargeItemInfo> data = ((ChargeListAdapter) r2.getValue()).getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        ChargeItemInfo chargeItemInfo = (ChargeItemInfo) CollectionsKt.सग़मब(i, data);
        if (chargeItemInfo != null) {
            this.f٦٩٦٩ = 0;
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
        this.f٦٩٦٩ = i;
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

    /* JADX WARN: Code duplicated, block: B:18:0x0037  */
    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٤٥.InterfaceC٣٧٠٨
    public final void mo١٠٥٧٤(List list) {
        ActivityWalletHalfscreenBinding activityWalletHalfscreenBinding;
        if (list == null) {
            activityWalletHalfscreenBinding = this.f٦٩٧٢;
            if (activityWalletHalfscreenBinding != null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            ॺलऎऑ.ङछॿश(activityWalletHalfscreenBinding.bannerView);
        } else {
            if ((!list.isEmpty() ? list : null) != null) {
                ActivityWalletHalfscreenBinding activityWalletHalfscreenBinding2 = this.f٦٩٧٢;
                if (activityWalletHalfscreenBinding2 == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                ॺलऎऑ.ढऒॶख़(activityWalletHalfscreenBinding2.bannerView);
                ActivityWalletHalfscreenBinding activityWalletHalfscreenBinding3 = this.f٦٩٧٢;
                if (activityWalletHalfscreenBinding3 == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                AdBannerViewPager adBannerViewPager = activityWalletHalfscreenBinding3.bannerView;
                AbstractC٠٧٣٦ lifecycle = getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                int i = AdBannerViewPager.f٧٠١٦;
                adBannerViewPager.m٦٥١٩(lifecycle, list, false);
            } else {
                activityWalletHalfscreenBinding = this.f٦٩٧٢;
                if (activityWalletHalfscreenBinding != null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                ॺलऎऑ.ङछॿश(activityWalletHalfscreenBinding.bannerView);
            }
        }
        this.f٦٩٧٣ = true;
        m٦٥٠٨();
    }

    @Override // p٢٤٥.InterfaceC٣٧٠٨
    public final void mo١٠٥٧٥(WalletInfo walletInfo, boolean z) {
        if (this.f٦٩٦٩ == 3) {
            नखऴॴ.ऌझअच(this, AppsFlyerEvent.week_first_charge_dialog_recharge_success);
            if (this.f٦٨٢٩) {
                नखऴॴ.ऌझअच(this, AppsFlyerEvent.ib_week_first_charge_dialog_recharge_success);
            }
        }
        CoreManager.notifyClients(IPayCoreClient.class, "onFinishGooglePay", new Object[0]);
        if (this.f٦٨٣٢ && z) {
            CoreManager.notifyClients(IRoomCoreClient.class, "updateRoomRecharged", new Object[]{walletInfo, Boolean.valueOf(z)});
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // p٢٤٥.InterfaceC٣٧٠٨
    public final void mo١٠٥٧٦(List list) {
        ((ChargeListAdapter) this.f٦٩٧١.getValue()).setNewData(list);
        this.f٦٩٧٠ = true;
        m٦٥٠٨();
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

    public final void m٦٥٠٨() {
        if (this.f٦٩٧٠ && this.f٦٩٧٣) {
            ActivityWalletHalfscreenBinding activityWalletHalfscreenBinding = this.f٦٩٧٢;
            if (activityWalletHalfscreenBinding != null) {
                activityWalletHalfscreenBinding.bg.post(new आॵडड़.षग़य़ख(this, 16));
            } else {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
        }
    }

    @Override // com.dika.mobile.ui.me.wallet.activity.AbstractC١٦٩٨, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}