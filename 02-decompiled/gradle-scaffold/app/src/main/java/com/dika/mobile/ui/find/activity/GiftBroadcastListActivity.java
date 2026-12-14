package com.dika.mobile.ui.find.activity;

import android.os.Bundle;
import android.view.View;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.ui.find.presenter.FindInfomationPresenter;
import com.dika.mobile.ui.widget.RtlViewPagerFixed;
import com.dika.mobile.ui.widget.magicindicator.MagicIndicator;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.erban.databinding.ActivityGiftBroadcastListBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.home.BannerMergeInfo;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ॺटॸऎ;
import p٠٦٤.C٢٧٣٧;
import p١٥٦.C٣١٩٦;
import p١٩٦.C٣٤١٨;
import p٢٧٥.C٣٨٢٤;
import p٢٧٥.InterfaceC٣٨٢٦;
import p٣٠٣.InterfaceC٤٠٢٦;
import p٣٣١.C٤٢١١;
import औठशन.ओथऱछ;
import ॹचनऌ.ॺलऎऑ;

@CreatePresenter(FindInfomationPresenter.class)
@Metadata
public final class GiftBroadcastListActivity extends AbstractViewOnClickListenerC١٤٤٣ implements InterfaceC٤٠٢٦, InterfaceC٣٨٢٦ {

    public static final /* synthetic */ int f٦٢٧٠ = 0;

    public ActivityGiftBroadcastListBinding f٦٢٧١;

    public final Object f٦٢٧٢ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٢٧٣٧(this, 18));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object, kotlin.ॿशऔठ] */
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
        RtlViewPagerFixed rtlViewPagerFixed;
        ॺलऎऑ r0;
        RtlViewPagerFixed rtlViewPagerFixed2;
        MagicIndicator magicIndicator;
        AppToolBar appToolBar;
        super.onCreate(bundle);
        ActivityGiftBroadcastListBinding activityGiftBroadcastListBindingInflate = ActivityGiftBroadcastListBinding.inflate(getLayoutInflater());
        this.f٦٢٧١ = activityGiftBroadcastListBindingInflate;
        setContentView(activityGiftBroadcastListBindingInflate.getRoot());
        ActivityGiftBroadcastListBinding activityGiftBroadcastListBinding = this.f٦٢٧١;
        if (activityGiftBroadcastListBinding != null && (appToolBar = activityGiftBroadcastListBinding.toolbar) != null) {
            back(appToolBar);
            appToolBar.setOnRightImgBtnClickListener(new C٣٤١٨(this, 11));
        }
        ArrayList arrayList = new ArrayList(8);
        arrayList.add(new TabInfo(0, R.string.find_title_discoveries_type_all));
        arrayList.add(new TabInfo(1, R.string.find_title_discoveries_type_send_gift));
        arrayList.add(new TabInfo(3, R.string.find_title_discoveries_type_lucky_gift));
        arrayList.add(new TabInfo(4, R.string.find_title_discoveries_type_gorgeous_gift));
        arrayList.add(new TabInfo(5, R.string.find_title_discoveries_type_plant_bean));
        arrayList.add(new TabInfo(6, R.string.find_title_discoveries_type_lucky_pound));
        arrayList.add(new TabInfo(7, R.string.find_title_discoveries_type_game));
        arrayList.add(new TabInfo(8, R.string.find_title_discoveries_type_lucky_bag));
        ArrayList arrayList2 = new ArrayList(8);
        arrayList2.add(ओथऱछ.इरउच(0));
        arrayList2.add(ओथऱछ.इरउच(1));
        arrayList2.add(ओथऱछ.इरउच(3));
        arrayList2.add(ओथऱछ.इरउच(4));
        arrayList2.add(ओथऱछ.इरउच(5));
        arrayList2.add(ओथऱछ.इरउच(6));
        arrayList2.add(ओथऱछ.इरउच(7));
        arrayList2.add(ओथऱछ.इरउच(8));
        C٣٨٢٤ r1 = new C٣٨٢٤(arrayList);
        r1.f١٣٦٦٦ = this;
        r1.f١٣٦٦٥ = R.color.color_1A1A1A;
        r1.f١٣٦٦٤ = R.color.cg;
        r1.f١٣٦٦٧ = 16;
        C٤٢١١ r2 = new C٤٢١١(this);
        r2.setAdapter(r1);
        ActivityGiftBroadcastListBinding activityGiftBroadcastListBinding2 = this.f٦٢٧١;
        if (activityGiftBroadcastListBinding2 != null && (magicIndicator = activityGiftBroadcastListBinding2.indicator) != null) {
            magicIndicator.setNavigator(r2);
        }
        r2.getTitleContainer().setShowDividers(2);
        ActivityGiftBroadcastListBinding activityGiftBroadcastListBinding3 = this.f٦٢٧١;
        if (activityGiftBroadcastListBinding3 != null && (rtlViewPagerFixed2 = activityGiftBroadcastListBinding3.vpGiftBroadcast) != null) {
            rtlViewPagerFixed2.setAdapter(new C٣١٩٦(getSupportFragmentManager(), arrayList2));
        }
        ActivityGiftBroadcastListBinding activityGiftBroadcastListBinding4 = this.f٦٢٧١;
        if (activityGiftBroadcastListBinding4 != null && (r0 = activityGiftBroadcastListBinding4.vpGiftBroadcast) != null) {
            r0.setOffscreenPageLimit(arrayList.size());
        }
        ActivityGiftBroadcastListBinding activityGiftBroadcastListBinding5 = this.f٦٢٧١;
        नखऴॴ.ईॽॺड(activityGiftBroadcastListBinding5 != null ? activityGiftBroadcastListBinding5.indicator : null, activityGiftBroadcastListBinding5 != null ? activityGiftBroadcastListBinding5.vpGiftBroadcast : null);
        ActivityGiftBroadcastListBinding activityGiftBroadcastListBinding6 = this.f٦٢٧١;
        if (activityGiftBroadcastListBinding6 == null || (rtlViewPagerFixed = activityGiftBroadcastListBinding6.vpGiftBroadcast) == null) {
            return;
        }
        rtlViewPagerFixed.setCurrentItem(((Number) this.f٦٢٧٢.getValue()).intValue());
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        super.onDestroy();
        this.f٦٢٧١ = null;
    }

    @Override // p٢٧٥.InterfaceC٣٨٢٦
    public final void mo١٠٩٤١(int i) {
        RtlViewPagerFixed rtlViewPagerFixed;
        ActivityGiftBroadcastListBinding activityGiftBroadcastListBinding = this.f٦٢٧١;
        if (activityGiftBroadcastListBinding == null || (rtlViewPagerFixed = activityGiftBroadcastListBinding.vpGiftBroadcast) == null) {
            return;
        }
        rtlViewPagerFixed.setCurrentItem(i);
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