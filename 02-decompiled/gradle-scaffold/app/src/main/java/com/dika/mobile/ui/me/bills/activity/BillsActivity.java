package com.dika.mobile.ui.me.bills.activity;

import android.os.Bundle;
import android.view.View;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.ui.me.bills.fragment.BillBaseMvpFragment;
import com.dika.mobile.ui.me.wallet.presenter.ChargePresenter;
import com.tongdaxing.erban.databinding.ActivityBillBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.bean.bills.BillMenu;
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
import p٢٤٥.InterfaceC٣٧٠٨;
import p٢٦١.C٣٧٧٤;
import p٢٧٥.C٣٨٢٤;
import p٢٧٥.InterfaceC٣٨٢٦;
import p٣٣١.C٤٢١١;
import ॺॵॶॴ.ओथऱछ;

@CreatePresenter(ChargePresenter.class)
@Metadata
public final class BillsActivity extends AbstractViewOnClickListenerC١٤٤٣ implements InterfaceC٣٧٠٨, InterfaceC٣٨٢٦ {

    public static final /* synthetic */ int f٦٣٨٧ = 0;

    public ActivityBillBinding f٦٣٨٨;

    public final Object f٦٣٨٩ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٢٧٣٧(this, 2));

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityBillBinding activityBillBindingInflate = ActivityBillBinding.inflate(getLayoutInflater());
        this.f٦٣٨٨ = activityBillBindingInflate;
        setContentView(activityBillBindingInflate.getRoot());
        final ChargePresenter chargePresenter = (ChargePresenter) getMvpPresenter();
        C٣٧٧٤ r0 = chargePresenter.m٦٤١٧();
        HttpRequestCallBack<List<? extends BillMenu>> httpRequestCallBack = new HttpRequestCallBack<List<? extends BillMenu>>() { // from class: com.dika.mobile.ui.me.wallet.presenter.ChargePresenter$getBillRecordMenu$1
            public final void onFailure(int i, String str) {
                AbstractC٠٩٨٦.m٢٩١٧(i, "onFailure code=", ", msg=", str, "ChargePresenter");
                InterfaceC٣٧٠٨ r4 = (InterfaceC٣٧٠٨) chargePresenter.getMvpView();
                if (r4 != null) {
                    r4.mo١٠٥٨٣(null);
                }
            }

            public final void onSuccess(String str, Object obj) {
                List list = (List) obj;
                InterfaceC٣٧٠٨ r1 = (InterfaceC٣٧٠٨) chargePresenter.getMvpView();
                if (r1 != null) {
                    r1.mo١٠٥٨٣(list);
                }
            }
        };
        r0.getClass();
        Intrinsics.checkNotNullParameter(httpRequestCallBack, "callBack");
        r0.getRequest(UriProvider.getBillRecordMenu(), r0.getDefaultParams(), httpRequestCallBack);
        ActivityBillBinding activityBillBinding = this.f٦٣٨٨;
        if (activityBillBinding != null) {
            back(activityBillBinding.toolbar);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Object, kotlin.ॿशऔठ] */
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
    @Override // p٢٤٥.InterfaceC٣٧٠٨
    public final void mo١٠٥٨٣(List list) throws IllegalStateException {
        if (list != null) {
            List list2 = !list.isEmpty() ? list : null;
            if (list2 != null) {
                ArrayList arrayList = new ArrayList(list2.size());
                ArrayList arrayList2 = new ArrayList(list2.size());
                int size = list2.size();
                int i = 0;
                while (i < size) {
                    int i2 = i + 1;
                    arrayList2.add(new TabInfo(i2, ((BillMenu) list.get(i)).getName()));
                    int type = ((BillMenu) list.get(i)).getType();
                    List subMenu = ((BillMenu) list.get(i)).getSubMenu();
                    Intrinsics.checkNotNullExpressionValue(subMenu, "getSubMenu(...)");
                    Intrinsics.checkNotNullParameter(subMenu, "billSubMenu");
                    ओथऱछ billBaseMvpFragment = new BillBaseMvpFragment();
                    Bundle bundle = new Bundle();
                    bundle.putInt("BILL_MENU_TYPE", type);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.addAll(subMenu);
                    bundle.putParcelableArrayList("BILL_MENU_SUB_MENU", arrayList3);
                    billBaseMvpFragment.setArguments(bundle);
                    arrayList.add(billBaseMvpFragment);
                    i = i2;
                }
                C٣٨٢٤ r11 = new C٣٨٢٤(arrayList2);
                r11.f١٣٦٦٦ = this;
                r11.f١٣٦٦٥ = R.color.mm_theme;
                r11.f١٣٦٦٧ = 16;
                C٤٢١١ r0 = new C٤٢١١(this);
                r0.setAdapter(r11);
                ActivityBillBinding activityBillBinding = this.f٦٣٨٨;
                if (activityBillBinding == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                activityBillBinding.miBillIndicator.setNavigator(r0);
                r0.getTitleContainer().setShowDividers(2);
                ActivityBillBinding activityBillBinding2 = this.f٦٣٨٨;
                if (activityBillBinding2 == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                activityBillBinding2.vpBill.setAdapter(new C٣١٩٦(getSupportFragmentManager(), arrayList));
                ActivityBillBinding activityBillBinding3 = this.f٦٣٨٨;
                if (activityBillBinding3 == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                activityBillBinding3.vpBill.setOffscreenPageLimit(arrayList2.size());
                ActivityBillBinding activityBillBinding4 = this.f٦٣٨٨;
                if (activityBillBinding4 == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                नखऴॴ.ईॽॺड(activityBillBinding4.miBillIndicator, activityBillBinding4.vpBill);
                ActivityBillBinding activityBillBinding5 = this.f٦٣٨٨;
                if (activityBillBinding5 != null) {
                    activityBillBinding5.vpBill.setCurrentItem(((Number) this.f٦٣٨٩.getValue()).intValue());
                    return;
                } else {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
            }
        }
        finish();
    }

    @Override // p٢٧٥.InterfaceC٣٨٢٦
    public final void mo١٠٩٤١(int i) {
        ActivityBillBinding activityBillBinding = this.f٦٣٨٨;
        if (activityBillBinding != null) {
            activityBillBinding.vpBill.setCurrentItem(i);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}