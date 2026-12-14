package com.dika.mobile.ui.find.activity;

import android.os.Bundle;
import android.view.View;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.ui.find.presenter.FindInfomationPresenter;
import com.tongdaxing.erban.databinding.ActivityGiftBroadcastRecordListBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.home.BannerMergeInfo;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import p٠٦٤.C٢٧٣٧;
import p١٥٦.C٣١٩٦;
import p٢٧٥.C٣٨٢٤;
import p٢٧٥.InterfaceC٣٨٢٦;
import p٣٠٣.InterfaceC٤٠٢٦;
import p٣٣١.C٤٢١١;
import णॹऊक.ॽॴऄऌ;

@CreatePresenter(FindInfomationPresenter.class)
@Metadata
public final class GiftBroadcastRecordListActivity extends AbstractViewOnClickListenerC١٤٤٣ implements InterfaceC٤٠٢٦, InterfaceC٣٨٢٦ {

    public static final /* synthetic */ int f٦٢٧٣ = 0;

    public ActivityGiftBroadcastRecordListBinding f٦٢٧٤;

    public final Object f٦٢٧٥ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٢٧٣٧(this, 19));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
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
        ActivityGiftBroadcastRecordListBinding activityGiftBroadcastRecordListBindingInflate = ActivityGiftBroadcastRecordListBinding.inflate(getLayoutInflater());
        this.f٦٢٧٤ = activityGiftBroadcastRecordListBindingInflate;
        setContentView(activityGiftBroadcastRecordListBindingInflate.getRoot());
        ActivityGiftBroadcastRecordListBinding activityGiftBroadcastRecordListBinding = this.f٦٢٧٤;
        if (activityGiftBroadcastRecordListBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        back(activityGiftBroadcastRecordListBinding.toolbar);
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
        arrayList2.add(ॽॴऄऌ.घसथॼ(0));
        arrayList2.add(ॽॴऄऌ.घसथॼ(1));
        arrayList2.add(ॽॴऄऌ.घसथॼ(3));
        arrayList2.add(ॽॴऄऌ.घसथॼ(4));
        arrayList2.add(ॽॴऄऌ.घसथॼ(5));
        arrayList2.add(ॽॴऄऌ.घसथॼ(6));
        arrayList2.add(ॽॴऄऌ.घसथॼ(7));
        arrayList2.add(ॽॴऄऌ.घसथॼ(8));
        C٣٨٢٤ r2 = new C٣٨٢٤(arrayList);
        r2.f١٣٦٦٦ = this;
        r2.f١٣٦٦٥ = R.color.color_1A1A1A;
        r2.f١٣٦٦٤ = R.color.cg;
        r2.f١٣٦٦٧ = 16;
        C٤٢١١ r4 = new C٤٢١١(this);
        r4.setAdapter(r2);
        ActivityGiftBroadcastRecordListBinding activityGiftBroadcastRecordListBinding2 = this.f٦٢٧٤;
        if (activityGiftBroadcastRecordListBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityGiftBroadcastRecordListBinding2.indicator.setNavigator(r4);
        r4.getTitleContainer().setShowDividers(2);
        ActivityGiftBroadcastRecordListBinding activityGiftBroadcastRecordListBinding3 = this.f٦٢٧٤;
        if (activityGiftBroadcastRecordListBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityGiftBroadcastRecordListBinding3.vpGiftBroadcast.setAdapter(new C٣١٩٦(getSupportFragmentManager(), arrayList2));
        ActivityGiftBroadcastRecordListBinding activityGiftBroadcastRecordListBinding4 = this.f٦٢٧٤;
        if (activityGiftBroadcastRecordListBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityGiftBroadcastRecordListBinding4.vpGiftBroadcast.setOffscreenPageLimit(arrayList.size());
        ActivityGiftBroadcastRecordListBinding activityGiftBroadcastRecordListBinding5 = this.f٦٢٧٤;
        if (activityGiftBroadcastRecordListBinding5 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        नखऴॴ.ईॽॺड(activityGiftBroadcastRecordListBinding5.indicator, activityGiftBroadcastRecordListBinding5.vpGiftBroadcast);
        ActivityGiftBroadcastRecordListBinding activityGiftBroadcastRecordListBinding6 = this.f٦٢٧٤;
        if (activityGiftBroadcastRecordListBinding6 != null) {
            activityGiftBroadcastRecordListBinding6.vpGiftBroadcast.setCurrentItem(((Number) this.f٦٢٧٥.getValue()).intValue());
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // p٢٧٥.InterfaceC٣٨٢٦
    public final void mo١٠٩٤١(int i) {
        ActivityGiftBroadcastRecordListBinding activityGiftBroadcastRecordListBinding = this.f٦٢٧٤;
        if (activityGiftBroadcastRecordListBinding != null) {
            activityGiftBroadcastRecordListBinding.vpGiftBroadcast.setCurrentItem(i);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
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