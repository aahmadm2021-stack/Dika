package com.dika.mobile.ui.rank.fragment;

import com.dika.mobile.R;

import android.os.Bundle;
import androidx.fragment.app.AbstractC٠٦٠٧;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥;
import com.dika.mobile.presenter.rankinglist.IRankingListView;
import com.dika.mobile.presenter.rankinglist.RankingListPresenter;
import com.hi.dhl.binding.databind.षग़य़ख;
import com.tongdaxing.erban.databinding.FragmentRankingChatListBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import kotlin.ॺटॸऎ;
import p٠١٦.C٢٤٣١;
import p٠٦٤.C٢٧٣٧;
import p١٥٥.C٣١٩٣;
import p١٧٨.C٣٣١٢;
import p٢٧٥.InterfaceC٣٨٢٦;
import p٣٣١.C٤٢١١;
import णडहऐ.ओथऱछ;
import ॹचनऌ.ॺलऎऑ;

@CreatePresenter(RankingListPresenter.class)
@Metadata
public final class RankingChatListFragment extends AbstractKeyEventCallbackC١٤٤٥<IRankingListView, RankingListPresenter> implements IRankingListView, InterfaceC٣٨٢٦ {

    public static final ओथऱछ f٦٩٤٣;

    public static final /* synthetic */ ऴइवम[] f٦٩٤٤;

    public final षग़य़ख f٦٩٤٥ = new षग़य़ख(FragmentRankingChatListBinding.class, this);

    public final Object f٦٩٤٦;

    public final Object f٦٩٤٧;

    public int f٦٩٤٨;

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(RankingChatListFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentRankingChatListBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٦٩٤٤ = new ऴइवम[]{propertyReference1Impl};
        f٦٩٤٣ = new ओथऱछ(29);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RankingChatListFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f٦٩٤٦ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٢٧٣٧(this, 12));
        this.f٦٩٤٧ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٣١٩٣(14));
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.ha;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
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
    public final void initiate() throws IllegalStateException {
        C٤٢١١ r0 = new C٤٢١١(getContext());
        C٢٤٣١ r1 = new C٢٤٣١((List) this.f٦٩٤٧.getValue(), 3);
        r1.f٩٤٨٧ = this;
        r0.setAdapter(r1);
        r0.setAdjustMode(true);
        m٦٤٨٢().magicIndicator.setNavigator(r0);
        ॺलऎऑ r2 = m٦٤٨٢().viewpager;
        AbstractC٠٦٠٧ childFragmentManager = getChildFragmentManager();
        ?? r3 = this.f٦٩٤٦;
        r2.setAdapter(new C٣٣١٢(childFragmentManager, (List) r3.getValue(), 0));
        r2.setOffscreenPageLimit(((List) r3.getValue()).size());
        नखऴॴ.ईॽॺड(m٦٤٨٢().magicIndicator, m٦٤٨٢().viewpager);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        this.f٦٩٤٨ = bundle != null ? bundle.getInt("bundle_type", 0) : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final FragmentRankingChatListBinding m٦٤٨٢() {
        return this.f٦٩٤٥.ओथऱछ(this, f٦٩٤٤[0]);
    }

    @Override // p٢٧٥.InterfaceC٣٨٢٦
    public final void mo١٠٩٤١(int i) {
        m٦٤٨٢().viewpager.setCurrentItem(i, true);
    }
}