package com.dika.mobile.room.gift.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.presenter.gift.ISendGiftView;
import com.dika.mobile.presenter.gift.SendGiftPresenter;
import com.dika.mobile.room.avroom.other.C١٥١٣;
import com.dika.mobile.room.avroom.other.InterfaceC١٥٠٩;
import com.dika.mobile.room.gift.dialog.C١٦١٥;
import com.dika.mobile.room.gift.dialog.LuckyDrawDialog;
import com.dika.mobile.room.gift.widget.GiftPagerSelector;
import com.dika.mobile.ui.wallet.activity.WalletHalfScreenActivity;
import com.juxiao.androidx.widget.षग़य़ख;
import com.tongdaxing.erban.databinding.ActivitySendGiftBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.ऴइवम;
import p٣٠٩.InterfaceC٤٠٣٥;
import आॻख़ऱ.ईॽॺड;

@CreatePresenter(SendGiftPresenter.class)
@Metadata
public final class SendGiftActivity extends AbstractViewOnClickListenerC١٤٤٣ implements ISendGiftView, InterfaceC٤٠٣٥, InterfaceC١٥٠٩ {

    public static final /* synthetic */ int f٥٨٧٣ = 0;

    public ActivitySendGiftBinding f٥٨٧٤;

    public int f٥٨٧٥;

    public int f٥٨٧٦ = -1;

    public long f٥٨٧٧;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivitySendGiftBinding activitySendGiftBindingInflate = ActivitySendGiftBinding.inflate(getLayoutInflater());
        this.f٥٨٧٤ = activitySendGiftBindingInflate;
        setContentView(activitySendGiftBindingInflate.getRoot());
        this.f٥٨٧٧ = getIntent().getLongExtra("TARGET_UID", 0L);
        this.f٥٨٧٥ = getIntent().getIntExtra("SessionTypeEnum", 0);
        this.f٥٨٧٦ = getIntent().getIntExtra("SELECTED_GIFT_TYPE", -1);
        ActivitySendGiftBinding activitySendGiftBinding = this.f٥٨٧٤;
        if (activitySendGiftBinding == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        activitySendGiftBinding.getRoot().setOnClickListener(new षग़य़ख(this, 9));
        int i = this.f٥٨٧٦;
        if (i == -1) {
            ActivitySendGiftBinding activitySendGiftBinding2 = this.f٥٨٧٤;
            if (activitySendGiftBinding2 == null) {
                Intrinsics.थछबॼ("mBinding");
                throw null;
            }
            GiftPagerSelector giftPagerSelector = activitySendGiftBinding2.giftSelector;
            long j = this.f٥٨٧٧;
            ऴइवम[] r1 = GiftPagerSelector.f٥٩٢٠;
            giftPagerSelector.m٥٥٦٧(j, "", null);
        } else {
            ActivitySendGiftBinding activitySendGiftBinding3 = this.f٥٨٧٤;
            if (activitySendGiftBinding3 == null) {
                Intrinsics.थछबॼ("mBinding");
                throw null;
            }
            activitySendGiftBinding3.giftSelector.m٥٥٦٧(this.f٥٨٧٧, "", Integer.valueOf(i));
        }
        ActivitySendGiftBinding activitySendGiftBinding4 = this.f٥٨٧٤;
        if (activitySendGiftBinding4 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        activitySendGiftBinding4.giftSelector.m٥٥٧٩(this);
        ActivitySendGiftBinding activitySendGiftBinding5 = this.f٥٨٧٤;
        if (activitySendGiftBinding5 == null) {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
        activitySendGiftBinding5.giftSelector.m٥٥٦٥();
        C١٥١٣.f٤٧٢٩.getClass();
        ईॽॺड.अधबह(this, this);
    }

    @Override // com.dika.mobile.presenter.gift.ISendGiftView
    public final void showLackOfCandyDialog() throws IllegalStateException, IllegalArgumentException {
        C١٦١٥.f٥٩٠٦.getClass();
        showDialogFragment(new C١٦١٥());
    }

    @Override // com.dika.mobile.presenter.gift.ISendGiftView
    public final void showRechargeTipDialog() {
        boolean z = (2 & 4) == 0;
        int i = (2 & 8) != 0 ? 0 : 5;
        Intrinsics.checkNotNullParameter(this, "context");
        Intent intent = new Intent(this, WalletHalfScreenActivity.class);
        intent.putExtra("RECHARGE_TYPE", 0);
        intent.putExtra("RECHARGE_REFRESH", false);
        intent.putExtra("RECHARGE_INSUFFICIENT_BALANCE", z);
        intent.putExtra("RECHARGE_INITIATE_CODE", i);
        startActivity(intent);
    }

    @Override // p٣٠٩.InterfaceC٤٠٣٥
    public final void mo١١١٥٤(GiftInfo giftInfo, List list, long j, int i, long j2, long j3, long j4, boolean z) {
        Intrinsics.checkNotNullParameter(giftInfo, "giftInfo");
        SendGiftPresenter.sendGiftV3$default((SendGiftPresenter) getMvpPresenter(), j, giftInfo.getGiftId(), i, null, this.f٥٨٧٥, 8, null);
    }

    @Override // com.dika.mobile.room.avroom.other.InterfaceC١٥٠٩
    public final void mo١٠٧٣٤(int i) {
        ActivitySendGiftBinding activitySendGiftBinding = this.f٥٨٧٤;
        if (activitySendGiftBinding != null) {
            activitySendGiftBinding.giftSelector.m٥٥٧٥(0);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // com.dika.mobile.room.avroom.other.InterfaceC١٥٠٩
    public final void mo١٠٧٤١(int i) {
        ActivitySendGiftBinding activitySendGiftBinding = this.f٥٨٧٤;
        if (activitySendGiftBinding != null) {
            activitySendGiftBinding.giftSelector.m٥٥٧٥(i);
        } else {
            Intrinsics.थछबॼ("mBinding");
            throw null;
        }
    }

    @Override // p٣٠٩.InterfaceC٤٠٣٥
    public final void mo١١١٥٥() {
        getDialogManager().थछबॼ(getString(R.string.honor_gift_hint), getString(R.string.honor_gift_next), getString(R.string.la), true, new com.tongdaxing.xchat_core.manager.music.षग़य़ख(this, 13));
    }

    @Override // p٣٠٩.InterfaceC٤٠٣٥
    public final void mo١١١٥٦() throws IllegalStateException, IllegalArgumentException {
        LuckyDrawDialog.f٥٨٨٦.getClass();
        showDialogFragment(new LuckyDrawDialog());
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}