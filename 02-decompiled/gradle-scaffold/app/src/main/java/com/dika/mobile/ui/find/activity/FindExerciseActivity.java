package com.dika.mobile.ui.find.activity;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.AbstractC٠٦٠٧;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.ui.find.presenter.FindInfomationPresenter;
import com.hi.dhl.binding.databind.ओथऱछ;
import com.tongdaxing.erban.databinding.ActivityFindActivityBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.home.BannerMergeInfo;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import kotlin.ॺटॸऎ;
import p١٢٧.C٣٠٨٩;
import p١٥٥.C٣١٩٣;
import p١٥٦.C٣١٩٦;
import p٢١١.C٣٥١٠;
import p٢٣٣.C٣٦٢٣;
import p٢٧٥.InterfaceC٣٨٢٦;
import p٣٠٣.InterfaceC٤٠٢٦;
import ॹचनऌ.ॺलऎऑ;

@CreatePresenter(FindInfomationPresenter.class)
@Metadata
public final class FindExerciseActivity extends AbstractViewOnClickListenerC١٤٤٣ implements InterfaceC٤٠٢٦, InterfaceC٣٨٢٦ {

    public static final C٣٥١٠ f٦٢٦٦;

    public static final /* synthetic */ ऴइवम[] f٦٢٦٧;

    public final ओथऱछ f٦٢٦٨ = new ओथऱछ(this, R.layout.ae);

    public final Object f٦٢٦٩ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٣١٩٣(28));

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(FindExerciseActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityFindActivityBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٦٢٦٧ = new ऴइवम[]{propertyReference1Impl};
        f٦٢٦٦ = new C٣٥١٠();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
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
        FirebaseStatisticManager.onFirebaseEvent("show_activity_center_page");
        ॺलऎऑ r5 = m٥٨٤٣().vpExercise;
        AbstractC٠٦٠٧ supportFragmentManager = getSupportFragmentManager();
        ?? r2 = this.f٦٢٦٩;
        r5.setAdapter(new C٣١٩٦(supportFragmentManager, (List) r2.getValue()));
        r5.setOffscreenPageLimit(((List) r2.getValue()).size());
        m٥٨٤٣().vpExercise.addOnPageChangeListener(new C٣٠٨٩(this, 1));
        back(m٥٨٤٣().toolbar);
        m٥٨٤٦(0);
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٥٨٤٣().tvTab1, new C٣٦٢٣(this, 0));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٥٨٤٣().tvTab2, new C٣٦٢٣(this, 1));
    }

    public final ActivityFindActivityBinding m٥٨٤٣() {
        return this.f٦٢٦٨.ओथऱछ(this, f٦٢٦٧[0]);
    }

    public final void m٥٨٤٦(int i) {
        if (i == 0) {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٨٤٣().bgTab1);
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٨٤٣().icTab1);
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.अधबह(m٥٨٤٣().bgTab2);
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٨٤٣().icTab2);
            m٥٨٤٣().tvTab1.setTextColor(getColor(R.color.tv_theme_black));
            m٥٨٤٣().tvTab2.setTextColor(getColor(R.color.tv_theme_gray_dark));
        } else {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.अधबह(m٥٨٤٣().bgTab1);
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٨٤٣().icTab1);
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٨٤٣().bgTab2);
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٨٤٣().icTab2);
            m٥٨٤٣().tvTab1.setTextColor(getColor(R.color.tv_theme_gray_dark));
            m٥٨٤٣().tvTab2.setTextColor(getColor(R.color.tv_theme_black));
        }
        m٥٨٤٣().vpExercise.setCurrentItem(i, true);
    }

    @Override // p٢٧٥.InterfaceC٣٨٢٦
    public final void mo١٠٩٤١(int i) {
        m٥٨٤٣().vpExercise.setCurrentItem(i, true);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }

    @Override // p٣٠٣.InterfaceC٤٠٢٦
    public final void mo١١١٥٠(List list) {
    }

    @Override // p٣٠٣.InterfaceC٤٠٢٦
    public final void mo١١١٥١(List list) {
    }

    @Override // p٣٠٣.InterfaceC٤٠٢٦
    public final void mo١١١٥٢(List list) {
    }

    @Override // p٣٠٣.InterfaceC٤٠٢٦
    public final void mo١١١٥٣(BannerMergeInfo bannerMergeInfo) {
    }
}