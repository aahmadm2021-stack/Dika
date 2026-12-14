package com.dika.mobile.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.transition.Explode;
import android.transition.Transition;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.work.C١١٦٧;
import androidx.work.impl.constraints.C١٠٢٤;
import com.dika.mobile.presenter.shopping.DressUpPresenter;
import com.dika.mobile.ui.ThemePreViewActivity;
import com.dika.mobile.ui.home.fragment.live.LivePagerFragment;
import com.dika.mobile.ui.me.wallet.fragment.MineFragment;
import com.dika.mobile.ui.message.fragment.MessageListFragment;
import com.dika.mobile.ui.wallet.activity.WalletActivity;
import com.dika.mobile.ui.widget.tab.InterfaceC١٧١٧;
import com.dika.mobile.ui.widget.tab.TabView;
import com.tongdaxing.erban.databinding.ActivityPreviewThemeBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_core.nim.uinfo.UserInfoObservable;
import com.tongdaxing.xchat_core.theme.IThemeCore;
import com.tongdaxing.xchat_core.theme.IThemeCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ओठउख;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import kotlin.ॿशऔठ;
import p٠٣٦.InterfaceC٢٦٣٣;
import p٠٣٧.AbstractC٢٦٣٩;
import p٠٣٧.C٢٦٤٠;
import p١٥٦.C٣١٩٦;
import p٢١٤.InterfaceC٣٥١٨;
import आॵडड़.षग़य़ख;
import झढ़घॡ.ओथऱछ;
import ॹचनऌ.ॺलऎऑ;

@CreatePresenter(DressUpPresenter.class)
@Metadata
public final class ThemePreViewActivity extends AbstractC٢٦٣٩ implements InterfaceC٢٦٣٣, InterfaceC٣٥١٨, InterfaceC١٧١٧ {

    public static final /* synthetic */ int f٦٢٤٦ = 0;

    public DressUpInfo f٦٢٤٧;

    public int f٦٢٤٩;

    public final ॿशऔठ f٦٢٥٠ = ॺटॸऎ.षग़य़ख(new C١٠٢٤(this, 18));

    public final ArrayList f٦٢٤٨ = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٠٣٧.AbstractC٢٦٣٩, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) throws IllegalStateException {
        DressUpInfo dressUpInfo;
        super.onCreate(bundle);
        getWindow().setEnterTransition(new Explode());
        getWindow().setAllowEnterTransitionOverlap(true);
        ओथऱछ livePagerFragment = getSupportFragmentManager().m١٩٨٨(LivePagerFragment.class.getName());
        if (livePagerFragment == null) {
            livePagerFragment = new LivePagerFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("IS_PREVIEW", true);
            livePagerFragment.setArguments(bundle2);
        }
        UserInfoObservable.UserInfoObserver messageListFragment = getSupportFragmentManager().m١٩٨٨(MessageListFragment.class.getName());
        if (messageListFragment == null) {
            messageListFragment = new MessageListFragment();
            Bundle bundle3 = new Bundle();
            bundle3.putBoolean("IS_PREVIEW", true);
            messageListFragment.setArguments(bundle3);
        }
        ओथऱछ mineFragment = getSupportFragmentManager().m١٩٨٨(MineFragment.class.getName());
        if (mineFragment == null) {
            mineFragment = new MineFragment();
            Bundle bundle4 = new Bundle();
            bundle4.putBoolean("IS_PREVIEW", true);
            mineFragment.setArguments(bundle4);
        }
        ArrayList arrayList = this.f٦٢٤٨;
        arrayList.addAll(ओठउख.ईॽॺड(new Fragment[]{livePagerFragment, messageListFragment, mineFragment}));
        this.f٦٢٤٧ = (DressUpInfo) JsonParser.parseJsonObject(getIntent().getStringExtra("DRESS_UP_INFO"), DressUpInfo.class);
        TabView tabView = m٥٨٣٥().mainTabLayout;
        tabView.setPreview(true);
        tabView.set_delegate(this);
        tabView.m٦٥٦٤(this.f٦٢٤٩);
        TextView textView = m٥٨٣٥().btnBuy;
        DressUpInfo dressUpInfo2 = this.f٦٢٤٧;
        textView.setText(getString(((dressUpInfo2 == null || !dressUpInfo2.isPurchased()) && ((dressUpInfo = this.f٦٢٤٧) == null || !dressUpInfo.isPurchasedAndWear())) ? R.string.buy_for_myself : R.string.txt_renewal_fee));
        final int i = 0;
        m٥٨٣٥().btnBuy.setOnClickListener(new View.OnClickListener(this) { // from class: ऋषकफ़.छकवध

            public final /* synthetic */ ThemePreViewActivity f١٠٣٢١;

            {
                this.f١٠٣٢١ = this;
            }

            public final void onClick(View view) {
                Context context = this.f١٠٣٢١;
                switch (i) {
                    case 0:
                        DressUpInfo dressUpInfo3 = context.f٦٢٤٧;
                        if (dressUpInfo3 != null) {
                            String string = context.getString(R.string.buy_mail_item, new Object[]{String.valueOf(dressUpInfo3.getGoldPrice()), dressUpInfo3.getDressUpName(6), dressUpInfo3.getEffectiveTime()});
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            context.getDialogManager().ऍरछय(string, true, new C١١٦٧(20, context, dressUpInfo3));
                        }
                        break;
                    default:
                        int i2 = ThemePreViewActivity.f٦٢٤٦;
                        context.getOnBackPressedDispatcher().m١٢٥();
                        break;
                }
            }
        });
        final int i2 = 1;
        m٥٨٣٥().btnCancel.setOnClickListener(new View.OnClickListener(this) { // from class: ऋषकफ़.छकवध

            public final /* synthetic */ ThemePreViewActivity f١٠٣٢١;

            {
                this.f١٠٣٢١ = this;
            }

            public final void onClick(View view) {
                Context context = this.f١٠٣٢١;
                switch (i2) {
                    case 0:
                        DressUpInfo dressUpInfo3 = context.f٦٢٤٧;
                        if (dressUpInfo3 != null) {
                            String string = context.getString(R.string.buy_mail_item, new Object[]{String.valueOf(dressUpInfo3.getGoldPrice()), dressUpInfo3.getDressUpName(6), dressUpInfo3.getEffectiveTime()});
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            context.getDialogManager().ऍरछय(string, true, new C١١٦٧(20, context, dressUpInfo3));
                        }
                        break;
                    default:
                        int i3 = ThemePreViewActivity.f٦٢٤٦;
                        context.getOnBackPressedDispatcher().m١٢٥();
                        break;
                }
            }
        });
        DressUpInfo dressUpInfo3 = this.f٦٢٤٧;
        if (dressUpInfo3 != null) {
            CoreManager.getCore(IThemeCore.class).loadThemePreviewUrl(dressUpInfo3.getZipUrl(), dressUpInfo3.getThemeName());
        }
        ॺलऎऑ r6 = m٥٨٣٥().vpMain;
        r6.setAdapter(new C٣١٩٦(getSupportFragmentManager(), arrayList));
        r6.setOffscreenPageLimit(4);
        r6.setOnPageChangeListener(new C٢٦٤٠(this, 0));
        m٥٨٣٥().vpMain.setScrollble(false);
    }

    @Override // p٠٣٧.AbstractC٢٦٣٩, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        super.onDestroy();
        getWindow().setEnterTransition((Transition) null);
        getWindow().setExitTransition((Transition) null);
    }

    public final void onRestoreInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "savedInstanceState");
        super/*android.app.Activity*/.onRestoreInstanceState(bundle);
        this.f٦٢٤٩ = bundle.getInt("key_main_position");
    }

    public final void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putInt("key_main_position", this.f٦٢٤٩);
    }

    @CoreEvent(coreClientClass = IThemeCoreClient.class)
    public final void onUpdatePreviewTheme() {
        runOnUiThread(new षग़य़ख(this, 8));
    }

    @Override // p٠٣٦.InterfaceC٢٦٣٣
    public final void mo٨٨٣٧() {
        finish();
        boolean z = (2 & 4) == 0;
        int i = (2 & 8) != 0 ? 0 : 13;
        Intrinsics.checkNotNullParameter(this, "context");
        Intent intent = new Intent(this, WalletActivity.class);
        intent.putExtra("RECHARGE_TYPE", 0);
        intent.putExtra("RECHARGE_REFRESH", false);
        intent.putExtra("RECHARGE_INSUFFICIENT_BALANCE", z);
        intent.putExtra("RECHARGE_INITIATE_CODE", i);
        startActivity(intent);
    }

    @Override // com.dika.mobile.ui.widget.tab.InterfaceC١٧١٧
    public final void mo٦٥٦٥(int i) {
        m٥٨٣٥().vpMain.setCurrentItem(i);
    }

    @Override // p٠٣٦.InterfaceC٢٦٣٣
    public final void mo٨٨٣٩() {
        Intent intent = new Intent();
        intent.putExtra("DRESS_TYPE", 6);
        Unit unit = Unit.ओथऱछ;
        setResult(-1, intent);
        finish();
    }

    public final ActivityPreviewThemeBinding m٥٨٣٥() {
        return (ActivityPreviewThemeBinding) this.f٦٢٥٠.getValue();
    }

    @Override // p٠٣٧.AbstractC٢٦٣٩, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}