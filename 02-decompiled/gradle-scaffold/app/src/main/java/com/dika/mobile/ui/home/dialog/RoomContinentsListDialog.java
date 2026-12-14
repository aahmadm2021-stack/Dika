package com.dika.mobile.ui.home.dialog;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.AbstractActivityC٠٦٤٤;
import androidx.fragment.app.AbstractC٠٦٠٧;
import androidx.fragment.app.C٠٦١١;
import com.blankj.utilcode.util.C١٣٠٧;
import com.dika.mobile.base.fragment.AbstractC١٤٥١;
import com.dika.mobile.presenter.home.HomePresenter;
import com.dika.mobile.presenter.home.IHomeView;
import com.dika.mobile.ui.home.fragment.country.ContinentsDetailInfoFragment;
import com.hi.dhl.binding.databind.षग़य़ख;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.erban.databinding.LayoutDialogRoomContinentsBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.home.ContinentsInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.फ़घझओ;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.jvm.internal.दॾउऑ;
import kotlin.reflect.ऴइवम;
import kotlin.ॺटॸऎ;
import p٠١٦.C٢٤٣١;
import p٠١٨.AbstractC٢٤٤٠;
import p٠٦٤.C٢٧٤٢;
import p٠٦٤.InterfaceC٢٧٣٥;
import p١٧٨.C٣٣١٢;
import p٢٤٢.C٣٦٨٥;
import p٢٧٥.InterfaceC٣٨٢٦;
import p٣٣١.C٤٢١١;
import झढ़घॡ.ओथऱछ;
import ॹचनऌ.ॺलऎऑ;

@CreatePresenter(HomePresenter.class)
@Metadata
public final class RoomContinentsListDialog extends AbstractC١٤٥١<IHomeView, HomePresenter> implements IHomeView, InterfaceC٣٨٢٦, InterfaceC٢٧٣٥ {

    public static final /* synthetic */ ऴइवम[] f٦٣٠٦;

    public static final C٣٦٨٥ f٦٣٠٧;

    public final थछबॼ f٦٣٠٨;

    public final Object f٦٣٠٩;

    public final Object f٦٣١٠;

    public final षग़य़ख f٦٣١١;

    static {
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(RoomContinentsListDialog.class, "_delegate", "get_delegate()Lcom/dika/mobile/ui/home/dialog/RoomContinentsListDialogDelegate;", 0);
        दॾउऑ r2 = छऎएध.ओथऱछ;
        r2.getClass();
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(RoomContinentsListDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/LayoutDialogRoomContinentsBinding;", 0);
        r2.getClass();
        f٦٣٠٦ = new ऴइवम[]{mutablePropertyReference1Impl, propertyReference1Impl};
        f٦٣٠٧ = new C٣٦٨٥();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RoomContinentsListDialog() {
        C٢٧٤٢ r0 = new C٢٧٤٢(0);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f٦٣٠٩ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, r0);
        this.f٦٣١٠ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٢٧٤٢(1));
        this.f٦٣٠٨ = new थछबॼ();
        this.f٦٣١١ = new षग़य़ख(LayoutDialogRoomContinentsBinding.class, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void onDestroyView() {
        m٥٩٠٧().viewpager.clearOnPageChangeListeners();
        m٥٩٠٧().swipeRefresh.setRefreshing(false);
        try {
            try {
                if (AbstractC٢٤٤٠.m٨٣٤٧(m٥٩٠٥()) && (this.f٤١٩٣ instanceof AbstractActivityC٠٦٤٤)) {
                    AbstractActivityC٠٦٤٤ context = getContext();
                    Intrinsics.ॺलऎऑ(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    AbstractC٠٦٠٧ supportFragmentManager = context.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    for (ओथऱछ r2 : m٥٩٠٥()) {
                        supportFragmentManager.getClass();
                        C٠٦١١ r3 = new C٠٦١١(supportFragmentManager);
                        r3.m٢٠٤٣(r2);
                        r3.m٢٠٤١(true);
                    }
                }
            } catch (Exception e) {
                LogUtil.w("RoomContinentsListDialogDelegate", "exception_logging e.message=" + e.getMessage());
            }
            m٥٩٠٥().clear();
            ((List) this.f٦٣٠٩.getValue()).clear();
            super.onDestroyView();
        } catch (Throwable th) {
            m٥٩٠٥().clear();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    /* JADX WARN: Type inference failed for: r5v5, types: [androidx.fragment.app.Fragment, com.dika.mobile.ui.home.fragment.country.ContinentsDetailInfoFragment, java.lang.Object] */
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
    @Override // com.dika.mobile.presenter.home.IHomeView
    public final void onGetVideoRoomContinentsResult(List list) throws IllegalStateException {
        ?? r0 = this.f٦٣٠٩;
        ((List) r0.getValue()).clear();
        m٥٩٠٥().clear();
        m٥٩٠٧().swipeRefresh.setRefreshing(false);
        if (list != null) {
            if ((!list.isEmpty() ? list : null) != null) {
                m٥٩٠٧().swipeRefresh.setEnabled(false);
                Iterator it = list.iterator();
                int i = 0;
                while (it.hasNext()) {
                    int i2 = i + 1;
                    ContinentsInfo continentsInfo = (ContinentsInfo) it.next();
                    String continentName = continentsInfo.getContinentName();
                    ArrayList countryList = continentsInfo.getCountryList();
                    Intrinsics.checkNotNullExpressionValue(countryList, "getCountryList(...)");
                    ArrayList arrayList = new ArrayList(फ़घझओ.ॺटॸऎ(countryList, 10));
                    int size = countryList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = countryList.get(i3);
                        i3++;
                        CountryInfo countryInfo = (CountryInfo) obj;
                        if (Intrinsics.ओथऱछ(countryInfo.getCountryName(), continentsInfo.getContinentName())) {
                            continentName = countryInfo.getCountryNameStr(getContext());
                        }
                        arrayList.add(Unit.ओथऱछ);
                    }
                    ((List) r0.getValue()).add(new TabInfo(i, continentName));
                    List list2 = m٥٩٠٥();
                    णॵझऒ.षग़य़ख r5 = ContinentsDetailInfoFragment.f٦٣١٣;
                    String continentName2 = continentsInfo.getContinentName();
                    Intrinsics.checkNotNullExpressionValue(continentName2, "getContinentName(...)");
                    ArrayList countryList2 = continentsInfo.getCountryList();
                    Intrinsics.checkNotNullExpressionValue(countryList2, "getCountryList(...)");
                    r5.getClass();
                    Intrinsics.checkNotNullParameter(continentName2, "continentName");
                    Intrinsics.checkNotNullParameter(countryList2, "countryList");
                    ?? continentsDetailInfoFragment = new ContinentsDetailInfoFragment();
                    Bundle bundle = new Bundle();
                    bundle.putParcelableArrayList("COUNTRY_LIST", countryList2);
                    bundle.putString("CONTINENT_NAME", continentName2);
                    continentsDetailInfoFragment.setArguments(bundle);
                    continentsDetailInfoFragment.f٦٣١٥.षग़य़ख((Object) continentsDetailInfoFragment, ContinentsDetailInfoFragment.f٦٣١٢[0], this);
                    list2.add((Object) continentsDetailInfoFragment);
                    i = i2;
                }
                C٢٤٣١ r15 = new C٢٤٣١((List) r0.getValue(), 2);
                r15.f٩٤٨٧ = this;
                C٤٢١١ r1 = new C٤٢١١(getContext());
                r1.setAdapter(r15);
                m٥٩٠٧().magicIndicator.setNavigator(r1);
                ॺलऎऑ r16 = m٥٩٠٧().viewpager;
                AbstractC٠٦٠٧ childFragmentManager = getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                r16.setAdapter(new C٣٣١٢(childFragmentManager, m٥٩٠٥(), 2));
                r16.setOffscreenPageLimit(((List) r0.getValue()).size());
                नखऴॴ.ईॽॺड(m٥٩٠٧().magicIndicator, m٥٩٠٧().viewpager);
                return;
            }
        }
        C١٣٠٧.m٣٥٤٠(1, getString(R.string.return_data_error));
        dismiss();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠١() {
        m٥٩٠٧().swipeRefresh.setRefreshing(true);
        ((HomePresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).getVideoRoomContinents();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦١٤٥(Window window) {
        super.mo٦١٤٥(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes != null) {
            attributes.dimAmount = 0.3f;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final List m٥٩٠٥() {
        return (List) this.f٦٣١٠.getValue();
    }

    @Override // p٠٦٤.InterfaceC٢٧٣٥
    public final void mo٨٩٧٤(CountryInfo countryInfo) {
        Intrinsics.checkNotNullParameter(countryInfo, "countryInfo");
        InterfaceC٢٧٣٥ r0 = (InterfaceC٢٧٣٥) this.f٦٣٠٨.ओथऱछ(this, f٦٣٠٦[0]);
        if (r0 != null) {
            r0.mo٨٩٧٤(countryInfo);
        }
        dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LayoutDialogRoomContinentsBinding m٥٩٠٧() {
        return this.f٦٣١١.ओथऱछ(this, f٦٣٠٦[1]);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.ma;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٣(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٧() {
        m٥٩٠٧().blankClose.setOnClickListener(new com.juxiao.androidx.widget.षग़य़ख(this, 20));
        m٥٩٠٧().swipeRefresh.setOnRefreshListener(new com.netease.nimlib.v2.l.ओथऱछ(23));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final boolean mo٦١٥٦() {
        return true;
    }

    @Override // p٢٧٥.InterfaceC٣٨٢٦
    public final void mo١٠٩٤١(int i) {
        m٥٩٠٧().viewpager.setCurrentItem(i, true);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦١٥٨() {
        return 80;
    }
}