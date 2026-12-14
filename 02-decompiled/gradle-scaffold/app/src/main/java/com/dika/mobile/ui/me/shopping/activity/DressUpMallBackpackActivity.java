package com.dika.mobile.ui.me.shopping.activity;

import android.content.ComponentCallbacks;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.AbstractC٠٦٠٧;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.presenter.shopping.DressUpPresenter;
import com.dika.mobile.ui.me.shopping.fragment.DressUpMallItemFragment;
import com.dika.mobile.ui.widget.AnimationPlayerView;
import com.dika.mobile.ui.widget.magicindicator.MagicIndicator;
import com.hi.dhl.binding.databind.ओथऱछ;
import com.tongdaxing.erban.databinding.ActivityDressUpMallBackpackBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_core.manager.play.VoiceManager;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import kotlin.ॺटॸऎ;
import p٠٣١.C٢٥٧٩;
import p٠٣٦.InterfaceC٢٦٣٣;
import p٠٦٤.C٢٧٣٧;
import p١٥٦.C٣١٩٦;
import p٢١٧.C٣٥٢٧;
import p٢٣٦.C٣٦٣٦;
import p٢٤٤.InterfaceC٣٧٠٦;
import p٢٩٠.InterfaceC٣٩٠٥;
import p٣٢٥.InterfaceC٤١٧٢;
import p٣٣١.C٤٢١١;
import ढमणऎ.रझॵऋ;
import ॹचनऌ.ॺलऎऑ;

@CreatePresenter(DressUpPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 */
public final class DressUpMallBackpackActivity extends AbstractViewOnClickListenerC١٤٤٣ implements InterfaceC٢٦٣٣, InterfaceC٣٧٠٦, InterfaceC٣٩٠٥, InterfaceC٤١٧٢ {

    public static final C٣٥٢٧ f٦٥٣٥;

    public static final /* synthetic */ ऴइवम[] f٦٥٣٦;

    public final ओथऱछ f٦٥٣٧ = new ओथऱछ(this, R.layout.ac);

    public final Object f٦٥٣٨;

    public final Object f٦٥٣٩;

    public boolean f٦٥٤٠;

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(DressUpMallBackpackActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityDressUpMallBackpackBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٦٥٣٦ = new ऴइवम[]{propertyReference1Impl};
        f٦٥٣٥ = new C٣٥٢٧();
    }

    public DressUpMallBackpackActivity() {
        C٣٦٣٦ r0 = new C٣٦٣٦(19);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f٦٥٣٨ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, r0);
        this.f٦٥٣٩ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٢٧٣٧(this, 25));
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final boolean blackStatusBar() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 200 && i2 == -1 && intent != null) {
            int intExtra = intent.getIntExtra("DRESS_TYPE", 0);
            for (ComponentCallbacks componentCallbacks : (List) this.f٦٥٣٩.getValue()) {
                Intrinsics.ॺलऎऑ(componentCallbacks, "null cannot be cast to non-null type com.dika.mobile.ui.me.shopping.fragment.DressUpMallItemFragment");
                DressUpMallItemFragment dressUpMallItemFragment = (DressUpMallItemFragment) componentCallbacks;
                if (dressUpMallItemFragment.m٦١٦٠().f١٣٣٤٠ == intExtra) {
                    ((DressUpPresenter) dressUpMallItemFragment.getMvpPresenter()).getDressUpData(dressUpMallItemFragment.m٦١٦٠().f١٣٣٤٠, true);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, kotlin.ॿशऔठ] */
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
        CoreManager.getCore(IUserCore.class).getCacheLoginUserInfo();
        MagicIndicator magicIndicator = m٦١٣٧().miDressType;
        C٤٢١١ r0 = new C٤٢١١(this);
        C٢٥٧٩ r1 = new C٢٥٧٩((List) this.f٦٥٣٨.getValue(), 2);
        r1.f١٠١٥٨ = this;
        r0.setAdapter(r1);
        magicIndicator.setNavigator(r0);
        ॺलऎऑ r5 = m٦١٣٧().vpShop;
        AbstractC٠٦٠٧ supportFragmentManager = getSupportFragmentManager();
        ?? r2 = this.f٦٥٣٩;
        r5.setAdapter(new C٣١٩٦(supportFragmentManager, (List) r2.getValue()));
        r5.setOffscreenPageLimit(((List) r2.getValue()).size());
        नखऴॴ.ईॽॺड(m٦١٣٧().miDressType, m٦١٣٧().vpShop);
        m٦١٣٧().animateImageview.m٦٥٢٨(this);
        back(m٦١٣٧().toolbar);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        super.onDestroy();
        VoiceManager.releaseAndStop();
    }

    @Override // p٣٢٥.InterfaceC٤١٧٢
    public final void mo١١٣٢٩() {
        runOnUiThread(new रझॵऋ(this, 14));
    }

    public final ActivityDressUpMallBackpackBinding m٦١٣٧() {
        return this.f٦٥٣٧.ओथऱछ(this, f٦٥٣٦[0]);
    }

    @Override // p٢٤٤.InterfaceC٣٧٠٦
    public final void mo١٠٥٧٢(DressUpInfo dressUpInfo, int i) {
        Intrinsics.checkNotNullParameter(dressUpInfo, "dressUpInfo");
        if (i != 1) {
            return;
        }
        Intrinsics.checkNotNullParameter(dressUpInfo, "dressUpInfo");
        if (this.f٦٥٤٠) {
            toast(R.string.txt_dress_up_car_try);
            return;
        }
        this.f٦٥٤٠ = true;
        if (dressUpInfo.isHasVapPic()) {
            String vapUrl = dressUpInfo.getVapUrl();
            Intrinsics.checkNotNullExpressionValue(vapUrl, "getVapUrl(...)");
            if (vapUrl.length() > 0) {
                AnimationPlayerView.m٦٥٢١(m٦١٣٧().animateImageview, dressUpInfo.getVapUrl(), null, null, dressUpInfo.getVoiceUrl(), null, 22);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٦١٣٧().animateImageview);
                return;
            }
        }
        if (dressUpInfo.isHasVggPic()) {
            String vggUrl = dressUpInfo.getVggUrl();
            Intrinsics.checkNotNullExpressionValue(vggUrl, "getVggUrl(...)");
            if (vggUrl.length() > 0) {
                String strDESAndBase64DecryptByCar = DESUtils.DESAndBase64DecryptByCar(dressUpInfo.getVggUrl());
                if (strDESAndBase64DecryptByCar != null) {
                    AnimationPlayerView.m٦٥٢١(m٦١٣٧().animateImageview, null, strDESAndBase64DecryptByCar, null, dressUpInfo.getVoiceUrl(), null, 21);
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٦١٣٧().animateImageview);
                    return;
                } else {
                    toast("decode car url is error.");
                    this.f٦٥٤٠ = false;
                    m٦١٣٧().animateImageview.m٦٥٢٩();
                    return;
                }
            }
        }
        toast("decode car url is error.");
        this.f٦٥٤٠ = false;
        m٦١٣٧().animateImageview.m٦٥٢٩();
    }

    @Override // p٢٩٠.InterfaceC٣٩٠٥
    public final void mo١١٠٨٣(int i) {
        m٦١٣٧().vpShop.setCurrentItem(i, true);
    }

    @Override // p٣٢٥.InterfaceC٤١٧٢
    public final void mo١١٣٣٠() {
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}