package com.dika.mobile.ui.me.shopping.activity;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.AbstractC٠٦٠٧;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.presenter.shopping.DressUpPresenter;
import com.dika.mobile.ui.wallet.activity.WalletActivity;
import com.dika.mobile.ui.widget.magicindicator.MagicIndicator;
import com.hi.dhl.binding.databind.ओथऱछ;
import com.tongdaxing.erban.databinding.ActivityGiveGoodsBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import kotlin.ॺटॸऎ;
import p٠٣٦.InterfaceC٢٦٣٣;
import p٠٦٤.C٢٧٣٧;
import p١٥٦.C٣١٩٦;
import p١٩٦.C٣٤١٨;
import p٢١٧.C٣٥٣٠;
import p٢٣٦.C٣٦٣٦;
import p٢٧٥.C٣٨٢٤;
import p٢٧٥.InterfaceC٣٨٢٦;
import p٣٣١.C٤٢١١;
import ॹचनऌ.ॺलऎऑ;

@CreatePresenter(DressUpPresenter.class)
@Metadata
public final class GiveAwayGoodsActivity extends AbstractViewOnClickListenerC١٤٤٣ implements InterfaceC٢٦٣٣, InterfaceC٣٨٢٦ {

    public static final /* synthetic */ ऴइवम[] f٦٥٤١;

    public static final C٣٥٣٠ f٦٥٤٢;

    public C٣٤١٨ f٦٥٤٣;

    public final Object f٦٥٤٤;

    public final Object f٦٥٤٥;

    public final ओथऱछ f٦٥٤٦ = new ओथऱछ(this, R.layout.al);

    public String f٦٥٤٧ = "";

    public String f٦٥٤٨ = "";

    public int f٦٥٤٩;

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(GiveAwayGoodsActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityGiveGoodsBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٦٥٤١ = new ऴइवम[]{propertyReference1Impl};
        f٦٥٤٢ = new C٣٥٣٠();
    }

    public GiveAwayGoodsActivity() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f٦٥٤٤ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٢٧٣٧(this, 26));
        this.f٦٥٤٥ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٣٦٣٦(20));
        this.f٦٥٤٣ = new C٣٤١٨(this, 29);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, kotlin.ॿशऔठ] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f٦٥٤٩ = getIntent().getIntExtra("DRESS_TYPE", 0);
        String stringExtra = getIntent().getStringExtra("DRESS_NAME");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f٦٥٤٧ = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("DRESS_ID");
        this.f٦٥٤٨ = stringExtra2 != null ? stringExtra2 : "";
        MagicIndicator magicIndicator = m٦١٤١().giveGoodsIndicator;
        C٤٢١١ r0 = new C٤٢١١(this);
        C٣٨٢٤ r1 = new C٣٨٢٤((List) this.f٦٥٤٥.getValue());
        r1.f١٣٦٦٩ = Typeface.defaultFromStyle(1);
        r1.f١٣٦٦٦ = this;
        r1.f١٣٦٦٥ = R.color.mm_theme;
        r1.f١٣٦٦٧ = 18;
        r0.setAdapter(r1);
        r0.setAdjustMode(true);
        magicIndicator.setNavigator(r0);
        ॺलऎऑ r5 = m٦١٤١().vpGiveGoods;
        AbstractC٠٦٠٧ supportFragmentManager = getSupportFragmentManager();
        ?? r2 = this.f٦٥٤٤;
        r5.setAdapter(new C٣١٩٦(supportFragmentManager, (List) r2.getValue()));
        r5.setOffscreenPageLimit(((List) r2.getValue()).size());
        नखऴॴ.ईॽॺड(m٦١٤١().giveGoodsIndicator, m٦١٤١().vpGiveGoods);
        back(m٦١٤١().toolbar);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        this.f٦٥٤٣ = null;
        super.onDestroy();
    }

    public final ActivityGiveGoodsBinding m٦١٤١() {
        return this.f٦٥٤٦.ओथऱछ(this, f٦٥٤١[0]);
    }

    @Override // p٠٣٦.InterfaceC٢٦٣٣
    public final void mo٨٨٣٧() {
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

    @Override // p٢٧٥.InterfaceC٣٨٢٦
    public final void mo١٠٩٤١(int i) {
        m٦١٤١().vpGiveGoods.setCurrentItem(i, true);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}