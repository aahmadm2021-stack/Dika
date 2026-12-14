package com.dika.mobile.ui.home.fragment.live;

import com.dika.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.AbstractC٠٦٠٧;
import androidx.lifecycle.AbstractC٠٧٣٦;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥;
import com.dika.mobile.presenter.home.HomePresenter;
import com.dika.mobile.presenter.home.IHomeView;
import com.dika.mobile.ui.home.activity.RankListActivity;
import com.dika.mobile.ui.home.fragment.live.LiveSubPagerFragment;
import com.dika.mobile.ui.widget.AdBannerViewPager;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.InterfaceC٢٢٠٣;
import com.hi.dhl.binding.databind.षग़य़ख;
import com.tongdaxing.erban.databinding.FragmentHomePopularPagerBinding;
import com.tongdaxing.erban.databinding.LayoutHomeLiveHeadBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.VideoRoomTagInfo;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.bean.initial.InitCoreClient;
import com.tongdaxing.xchat_core.bean.user.HomeTopInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import com.zhpan.bannerview.BannerViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import kotlin.ॺटॸऎ;
import p٠٣٧.C٢٦٣٤;
import p١١٤.C٣٠٣٥;
import p١٥٥.C٣١٩٣;
import p١٦٩.C٣٢٦٦;
import p١٦٩.C٣٢٦٨;
import p١٧٨.C٣٣١٢;
import p٢٧٥.C٣٨٢١;
import p٢٧٥.InterfaceC٣٨٢٢;
import p٣٣١.C٤٢١١;
import आॻख़ऱ.ईॽॺड;
import झढ़घॡ.ओथऱछ;

@CreatePresenter(HomePresenter.class)
@Metadata
public final class LiveSubPagerFragment extends AbstractKeyEventCallbackC١٤٤٥<IHomeView, HomePresenter> implements IHomeView, InterfaceC٣٨٢٢ {

    public static final /* synthetic */ ऴइवम[] f٦٣٣٧;

    public static final ईॽॺड f٦٣٣٨;

    public int f٦٣٣٩;

    public C٣٣١٢ f٦٣٤٠;

    public C٣٨٢١ f٦٣٤١;

    public final षग़य़ख f٦٣٤٢ = new षग़य़ख(FragmentHomePopularPagerBinding.class, this);

    public final Object f٦٣٤٣;

    public C٤٢١١ f٦٣٤٤;

    public final Object f٦٣٤٥;

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(LiveSubPagerFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentHomePopularPagerBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٦٣٣٧ = new ऴइवम[]{propertyReference1Impl};
        f٦٣٣٨ = new ईॽॺड();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LiveSubPagerFragment() {
        C٣١٩٣ r0 = new C٣١٩٣(7);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f٦٣٤٥ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, r0);
        this.f٦٣٤٣ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٣١٩٣(8));
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.gk;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object, kotlin.ॿशऔठ] */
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
    public final void initiate() throws IllegalStateException {
        super.initiate();
        Bundle arguments = getArguments();
        this.f٦٣٣٩ = arguments != null ? arguments.getInt("TAG_ID") : 0;
        m٥٩٦٥().appbarView.m٧٦١٣(new InterfaceC٢٢٠٣() { // from class: नभउघ.ॺलऎऑ
            @Override // com.google.android.material.appbar.InterfaceC٢٢٠٣
            public final void mo٩٩٦٢(AppBarLayout appBarLayout, int i) {
                ईॽॺड r1 = LiveSubPagerFragment.f٦٣٣٨;
                LiveSubPagerFragment liveSubPagerFragment = this.f١٢٢٥٨;
                if (i == 0) {
                    liveSubPagerFragment.m٥٩٦٥().refreshView.setEnabled(true);
                } else if (liveSubPagerFragment.m٥٩٦٥().refreshView.isEnabled()) {
                    liveSubPagerFragment.m٥٩٦٥().refreshView.setEnabled(false);
                }
            }
        });
        m٥٩٦٥().refreshView.setOnRefreshListener(new C٢٦٣٤(this, 29));
        final int i = 0;
        m٥٩٦٥().rttcWealth.setOnClickListener(new View.OnClickListener(this) { // from class: नभउघ.इॡॵग

            public final /* synthetic */ LiveSubPagerFragment f١٢٢٥١;

            {
                this.f١٢٢٥١ = this;
            }

            public final void onClick(View view) throws IllegalStateException {
                ओथऱछ r3 = this.f١٢٢٥١;
                switch (i) {
                    case 0:
                        ईॽॺड r4 = LiveSubPagerFragment.f٦٣٣٨;
                        int i2 = RankListActivity.f٦٢٩٤;
                        Context contextRequireContext = r3.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        Intrinsics.checkNotNullParameter(contextRequireContext, "context");
                        Intent intent = new Intent(contextRequireContext, RankListActivity.class);
                        intent.putExtra("type", 2);
                        contextRequireContext.startActivity(intent);
                        break;
                    default:
                        ईॽॺड r5 = LiveSubPagerFragment.f٦٣٣٨;
                        int i3 = RankListActivity.f٦٢٩٤;
                        Context contextRequireContext2 = r3.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                        Intrinsics.checkNotNullParameter(contextRequireContext2, "context");
                        Intent intent2 = new Intent(contextRequireContext2, RankListActivity.class);
                        intent2.putExtra("type", 1);
                        contextRequireContext2.startActivity(intent2);
                        break;
                }
            }
        });
        final int i2 = 1;
        m٥٩٦٥().rttcCharm.setOnClickListener(new View.OnClickListener(this) { // from class: नभउघ.इॡॵग

            public final /* synthetic */ LiveSubPagerFragment f١٢٢٥١;

            {
                this.f١٢٢٥١ = this;
            }

            public final void onClick(View view) throws IllegalStateException {
                ओथऱछ r3 = this.f١٢٢٥١;
                switch (i2) {
                    case 0:
                        ईॽॺड r4 = LiveSubPagerFragment.f٦٣٣٨;
                        int i3 = RankListActivity.f٦٢٩٤;
                        Context contextRequireContext = r3.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        Intrinsics.checkNotNullParameter(contextRequireContext, "context");
                        Intent intent = new Intent(contextRequireContext, RankListActivity.class);
                        intent.putExtra("type", 2);
                        contextRequireContext.startActivity(intent);
                        break;
                    default:
                        ईॽॺड r5 = LiveSubPagerFragment.f٦٣٣٨;
                        int i4 = RankListActivity.f٦٢٩٤;
                        Context contextRequireContext2 = r3.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                        Intrinsics.checkNotNullParameter(contextRequireContext2, "context");
                        Intent intent2 = new Intent(contextRequireContext2, RankListActivity.class);
                        intent2.putExtra("type", 1);
                        contextRequireContext2.startActivity(intent2);
                        break;
                }
            }
        });
        ॺलऎऑ.दॾउऑ(m٥٩٦٥().btnActivityCenter, new C٣٢٦٦(this, 0));
        ॺलऎऑ.ढऒॶख़(m٥٩٦٥().gLoadBanner);
        ((HomePresenter) getMvpPresenter()).getHomeTopInfo();
        List<VideoRoomTagInfo> homeSubRoomTagList = DemoCache.getHomeSubRoomTagList(this.f٦٣٣٩);
        Intrinsics.checkNotNullExpressionValue(homeSubRoomTagList, "getHomeSubRoomTagList(...)");
        ?? r3 = this.f٦٣٤٥;
        ((ArrayList) r3.getValue()).clear();
        m٥٩٦٦().clear();
        for (VideoRoomTagInfo videoRoomTagInfo : homeSubRoomTagList) {
            ((ArrayList) r3.getValue()).add(new TabInfo(videoRoomTagInfo.getId(), videoRoomTagInfo.getName()));
        }
        Iterator it = ((ArrayList) r3.getValue()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            ArrayList arrayList = m٥٩٦٦();
            int id = ((TabInfo) next).getId();
            ओथऱछ livePagerSubRoomListFragment = new LivePagerSubRoomListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("TAG_ID", id);
            livePagerSubRoomListFragment.setArguments(bundle);
            arrayList.add(livePagerSubRoomListFragment);
        }
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        C٣٨٢١ r0 = new C٣٨٢١(context, (ArrayList) r3.getValue());
        r0.f١٣٦٦١.षग़य़ख(r0, C٣٨٢١.f١٣٦٥٥[0], this);
        this.f٦٣٤١ = r0;
        C٤٢١١ r1 = new C٤٢١١(this.mContext);
        C٣٨٢١ r2 = this.f٦٣٤١;
        if (r2 == null) {
            Intrinsics.थछबॼ("homeMagicIndicatorAdapter");
            throw null;
        }
        r1.setAdapter(r2);
        this.f٦٣٤٤ = r1;
        m٥٩٦٥().miHomeIndicator.setNavigator(this.f٦٣٤٤);
        C٣٣١٢ r4 = this.f٦٣٤٠;
        if (r4 != null) {
            ArrayList arrayList2 = m٥٩٦٦();
            Intrinsics.ॺलऎऑ(arrayList2, "null cannot be cast to non-null type kotlin.collections.List<androidx.fragment.app.Fragment>");
            ArrayList arrayList3 = r4.f١٢٣٨٣;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            r4.notifyDataSetChanged();
        } else {
            AbstractC٠٦٠٧ childFragmentManager = getChildFragmentManager();
            ArrayList arrayList4 = m٥٩٦٦();
            Intrinsics.ॺलऎऑ(arrayList4, "null cannot be cast to non-null type kotlin.collections.List<androidx.fragment.app.Fragment>");
            this.f٦٣٤٠ = new C٣٣١٢(childFragmentManager, arrayList4, 0);
            m٥٩٦٥().vpContent.setAdapter(this.f٦٣٤٠);
        }
        m٥٩٦٥().vpContent.setOffscreenPageLimit(((ArrayList) r3.getValue()).size());
        नखऴॴ.ईॽॺड(m٥٩٦٥().miHomeIndicator, m٥٩٦٥().vpContent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        super.onDestroyView();
        this.f٦٣٤٠ = null;
        AppBarLayout appBarLayout = m٥٩٦٥().appbarView;
        C٣٢٦٨ r1 = new C٣٢٦٨();
        ArrayList arrayList = appBarLayout.f٨٣٩٩;
        if (arrayList != null) {
            arrayList.remove(r1);
        }
        AbstractC٠٧٣٦ lifecycle = getLifecycle();
        BannerViewPager bannerViewPager = m٥٩٦٥().bannerView;
        Intrinsics.checkNotNullExpressionValue(bannerViewPager, "bannerView");
        lifecycle.mo٢٢٧٥(bannerViewPager);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [androidx.fragment.app.Fragment, com.dika.mobile.ui.home.fragment.live.LivePagerSubRoomListFragment] */
    @Override // com.dika.mobile.presenter.home.IHomeView
    public final void onGetHomeTopInfoResult(HomeTopInfo homeTopInfo) {
        if (homeTopInfo != null) {
            m٥٩٦٥().rttcWealth.m٥٩٦٧(homeTopInfo.getWealthRankVoList());
            m٥٩٦٥().rttcCharm.m٥٩٦٧(homeTopInfo.getCharmRankVoList());
        }
        List bannerList = homeTopInfo != null ? homeTopInfo.getBannerList() : null;
        ॺलऎऑ.ङछॿश(m٥٩٦٥().gLoadBanner);
        if (bannerList == null || bannerList.isEmpty()) {
            ॺलऎऑ.ङछॿश(m٥٩٦٥().bannerView);
        } else {
            ॺलऎऑ.ढऒॶख़(m٥٩٦٥().bannerView);
            AdBannerViewPager adBannerViewPager = m٥٩٦٥().bannerView;
            AbstractC٠٧٣٦ lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            int i = AdBannerViewPager.f٧٠١٦;
            adBannerViewPager.m٦٥١٩(lifecycle, bannerList, false);
        }
        if (m٥٩٦٦().isEmpty()) {
            return;
        }
        int size = m٥٩٦٦().size();
        for (int i2 = 0; i2 < size; i2++) {
            ?? r5 = (LivePagerSubRoomListFragment) m٥٩٦٦().get(i2);
            List middleBannerList = homeTopInfo != null ? homeTopInfo.getMiddleBannerList() : null;
            C٣٠٣٥ r7 = r5.m٥٩٥٤();
            AbstractC٠٧٣٦ lifecycle2 = r5.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle2, "<get-lifecycle>(...)");
            r7.getClass();
            Intrinsics.checkNotNullParameter(lifecycle2, "lifeCycle");
            LayoutHomeLiveHeadBinding layoutHomeLiveHeadBinding = r7.f١١٥٥٥;
            if (middleBannerList == null) {
                ॺलऎऑ.ङछॿश(layoutHomeLiveHeadBinding.bannerView);
                Unit unit = Unit.ओथऱछ;
            } else {
                if (middleBannerList.isEmpty()) {
                    middleBannerList = null;
                }
                if (middleBannerList != null) {
                    AdBannerViewPager adBannerViewPager2 = layoutHomeLiveHeadBinding.bannerView;
                    ॺलऎऑ.ढऒॶख़(adBannerViewPager2);
                    int i3 = AdBannerViewPager.f٧٠١٦;
                    adBannerViewPager2.m٦٥١٩(lifecycle2, middleBannerList, false);
                } else {
                    ॺलऎऑ.ङछॿश(layoutHomeLiveHeadBinding.bannerView);
                    Unit unit2 = Unit.ओथऱछ;
                }
            }
        }
    }

    @CoreEvent(coreClientClass = InitCoreClient.class)
    public final void onRefreshedPopularRoom() {
        m٥٩٦٥().refreshView.setRefreshing(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final FragmentHomePopularPagerBinding m٥٩٦٥() {
        return this.f٦٣٤٢.ओथऱछ(this, f٦٣٣٧[0]);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final ArrayList m٥٩٦٦() {
        return (ArrayList) this.f٦٣٤٣.getValue();
    }
}