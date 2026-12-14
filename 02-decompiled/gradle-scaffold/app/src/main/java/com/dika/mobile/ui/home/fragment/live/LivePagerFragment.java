package com.dika.mobile.ui.home.fragment.live;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥;
import com.dika.mobile.model.C١٤٦١;
import com.dika.mobile.presenter.home.HomePresenter;
import com.dika.mobile.presenter.home.IHomeView;
import com.dika.mobile.room.avroom.widget.room.ViewOnClickListenerC١٥٧٢;
import com.dika.mobile.ui.search.SearchActivity;
import com.tongdaxing.erban.databinding.FragmentHomeLivePagerBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.VideoRoomTagInfo;
import com.tongdaxing.xchat_core.bean.home.BannerInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.bean.initial.InitCoreClient;
import com.tongdaxing.xchat_core.bean.room.biunique.IVideoCall;
import com.tongdaxing.xchat_core.bean.room.biunique.IVideoCallClient;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import com.yuhuankj.tmxq.ui.onetoone.bean.VideoCallState;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import p٠١٨.AbstractC٢٤٤٠;
import p٠٣٧.C٢٦٤٠;
import p٠٦٤.C٢٧٤١;
import p٠٦٤.InterfaceC٢٧٣٥;
import p٠٩٥.C٢٩١٦;
import p١٥٥.C٣١٩٣;
import p١٦٩.C٣٢٦٧;
import p١٧٨.C٣٣١٢;
import p٢١٧.C٣٥٢٧;
import p٢٧٥.C٣٨٢٧;
import p٣٣١.C٤٢١١;
import आॻख़ऱ.ईॽॺड;
import झढ़घॡ.ओथऱछ;

@CreatePresenter(HomePresenter.class)
@Metadata
public final class LivePagerFragment extends AbstractKeyEventCallbackC١٤٤٥<IHomeView, HomePresenter> implements IHomeView, InterfaceC٢٧٣٥ {

    public List f٦٣١٩;

    public C٣٨٢٧ f٦٣٢٠;

    public CountryInfo f٦٣٢١;

    public boolean f٦٣٢٢;

    public C٣٣١٢ f٦٣٢٤;

    public FragmentHomeLivePagerBinding f٦٣٢٥;

    public int f٦٣٢٦;

    public C٤٢١١ f٦٣٢٨;

    public final ArrayList f٦٣٢٧ = new ArrayList(0);

    public final Object f٦٣٢٣ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٣١٩٣(5));

    public static Unit m٥٩٢٨(LivePagerFragment livePagerFragment) {
        C٣٥٢٧ r0 = SearchActivity.f٦٩٥٧;
        Context context = livePagerFragment.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        r0.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        context.startActivity(new Intent(context, SearchActivity.class));
        return Unit.ओथऱछ;
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBindingInflate = FragmentHomeLivePagerBinding.inflate(layoutInflater, viewGroup, false);
        this.f٦٣٢٥ = fragmentHomeLivePagerBindingInflate;
        View root = fragmentHomeLivePagerBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.gj;
    }

    public final void initiate() {
        if (this.f٦٣٢٢) {
            FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding = this.f٦٣٢٥;
            if (fragmentHomeLivePagerBinding == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            ॺलऎऑ.ढऒॶख़(fragmentHomeLivePagerBinding.blank);
            FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding2 = this.f٦٣٢٥;
            if (fragmentHomeLivePagerBinding2 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            fragmentHomeLivePagerBinding2.blank.setOnClickListener(new ViewOnClickListenerC١٥٧٢(2));
        } else {
            FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding3 = this.f٦٣٢٥;
            if (fragmentHomeLivePagerBinding3 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            ॺलऎऑ.ङछॿश(fragmentHomeLivePagerBinding3.blank);
        }
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding4 = this.f٦٣٢٥;
        if (fragmentHomeLivePagerBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        fragmentHomeLivePagerBinding4.glBar.setGuidelineBegin(AbstractC٢٤٤٠.m٨٣٤٥(AbstractC١٢٩٥.m٣٥١٦()));
        BranchTrackManager.createViewItemsEvent();
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onCurrentUserInfoUpdate(UserInfo userInfo) throws IllegalStateException {
        if (userInfo == null) {
            return;
        }
        C٤٢١١ r0 = this.f٦٣٢٨;
        if (r0 != null) {
            r0.m١١٣٨٥(this.f٦٣٢٦);
        }
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding = this.f٦٣٢٥;
        if (fragmentHomeLivePagerBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        fragmentHomeLivePagerBinding.vpHomeContent.setCurrentItem(this.f٦٣٢٦);
        CountryInfo countryInfoComparisonCountryInfo = ((HomePresenter) getMvpPresenter()).comparisonCountryInfo(userInfo.getCountryInfo());
        if (countryInfoComparisonCountryInfo == null) {
            return;
        }
        mo٨٩٧٤(countryInfoComparisonCountryInfo);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        this.f٦٣٢٤ = null;
        super.onDestroyView();
    }

    public final void onFindViews() {
        super.onFindViews();
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding = this.f٦٣٢٥;
        if (fragmentHomeLivePagerBinding != null) {
            fragmentHomeLivePagerBinding.themeHead.setPreview(this.f٦٣٢٢);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // com.dika.mobile.presenter.home.IHomeView
    public final void onGetHomeRoomTagListResult(List list) throws IllegalStateException {
        if (m٥٩٣١().isEmpty()) {
            m٥٩٣٠(list);
            return;
        }
        if (list == null || list.isEmpty()) {
            m٥٩٣٠(null);
        } else {
            if (m٥٩٣١().size() - 3 == list.size()) {
                return;
            }
            m٥٩٣٠(list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CoreEvent(coreClientClass = InitCoreClient.class)
    public final void onGetPopUpBanner(List<BannerInfo> list) throws IllegalStateException {
        if (this.f٦٣٢٢) {
            return;
        }
        if (!getUserVisibleHint()) {
            this.f٦٣١٩ = list;
            return;
        }
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                Unit unit = Unit.ओथऱछ;
                Intrinsics.checkNotNullParameter(arrayList, "list");
                C٢٧٤١ r4 = new C٢٧٤١();
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("KEY_LIST", arrayList);
                r4.setArguments(bundle);
                showDialogFragment(r4);
            }
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        super.onInitArguments(bundle);
        this.f٦٣٢١ = bundle != null ? (CountryInfo) bundle.getParcelable("NATION_COUNTRY") : null;
        this.f٦٣٢٢ = bundle != null ? bundle.getBoolean("IS_PREVIEW", false) : false;
    }

    @CoreEvent(coreClientClass = InitCoreClient.class)
    public final void onInitHomeTabsResult() throws IllegalStateException {
        onGetHomeRoomTagListResult(DemoCache.getHomeRoomTagList());
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() throws IllegalStateException {
        if (C١٤٦١.m٤٠٧٠().f٤٢٢٥ == 0) {
            onGetHomeRoomTagListResult(DemoCache.getHomeRoomTagList());
        } else {
            onGetHomeRoomTagListResult(DemoCache.getHomeRoomTagList());
        }
    }

    public final void onResume() {
        super.onResume();
        onSlaveMatchChange();
    }

    public final void onSetListener() {
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding = this.f٦٣٢٥;
        if (fragmentHomeLivePagerBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        ॺलऎऑ.दॾउऑ(fragmentHomeLivePagerBinding.userScanIv, new C٣٢٦٧(this, 0));
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding2 = this.f٦٣٢٥;
        if (fragmentHomeLivePagerBinding2 != null) {
            ॺलऎऑ.दॾउऑ(fragmentHomeLivePagerBinding2.ivStartLive, new C٣٢٦٧(this, 1));
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @CoreEvent(coreClientClass = IVideoCallClient.class)
    public final void onSlaveMatchChange() {
        IUserCore core = CoreManager.getCore(IUserCore.class);
        UserInfo cacheLoginUserInfo = core != null ? core.getCacheLoginUserInfo() : null;
        boolean z = cacheLoginUserInfo != null && cacheLoginUserInfo.getGender() == 1;
        IVideoCall core2 = CoreManager.getCore(IVideoCall.class);
        boolean z2 = (core2 != null ? core2.getVideoCallStateValue() : null) == VideoCallState.Matching;
        if (!z || z2) {
            FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding = this.f٦٣٢٥;
            if (fragmentHomeLivePagerBinding != null) {
                ॺलऎऑ.ङछॿश(fragmentHomeLivePagerBinding.biuniqueSlaveMatchView);
                return;
            } else {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
        }
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding2 = this.f٦٣٢٥;
        if (fragmentHomeLivePagerBinding2 != null) {
            ॺलऎऑ.ढऒॶख़(fragmentHomeLivePagerBinding2.biuniqueSlaveMatchView);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.रझॵऋ, com.dika.mobile.ui.home.fragment.live.LivePagerNationStreamFragment] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // p٠٦٤.InterfaceC٢٧٣٥
    public final void mo٨٩٧٤(CountryInfo countryInfo) throws IllegalStateException {
        ComponentCallbacks componentCallbacks;
        Intrinsics.checkNotNullParameter(countryInfo, "countryInfo");
        if (this.f٦٣٢٠ == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("NATION_COUNTRY", countryInfo);
        setArguments(bundle);
        C٣٨٢٧ r1 = this.f٦٣٢٠;
        if (r1 == null) {
            Intrinsics.थछबॼ("homeMagicIndicatorAdapter");
            throw null;
        }
        Context context = getContext();
        Intrinsics.checkNotNullParameter(countryInfo, "countryInfo");
        ArrayList arrayList = r1.f١٣٦٨١;
        if (arrayList != null && !arrayList.isEmpty() && arrayList.size() >= 3 && context != null) {
            TabInfo tabInfo = (TabInfo) arrayList.get(2);
            if (tabInfo.getId() == -1) {
                tabInfo.setName(countryInfo.getCountryNameStr(context));
                C٢٩١٦ r2 = (C٢٩١٦) ((SparseArray) r1.f١٣٦٨٢.getValue()).get(tabInfo.getId());
                if (r2 != null) {
                    r2.findViewById(R.id.b8c).setText(tabInfo.getDisplayName(context));
                }
            }
        }
        ArrayList arrayList2 = this.f٦٣٢٧;
        if (arrayList2 == null || arrayList2.isEmpty() || arrayList2.size() < 3 || (componentCallbacks = (Fragment) arrayList2.get(2)) == null || !(componentCallbacks instanceof LivePagerNationStreamFragment)) {
            return;
        }
        ?? r3 = (LivePagerNationStreamFragment) componentCallbacks;
        Intrinsics.checkNotNullParameter(countryInfo, "countryInfo");
        if (r3.isDetached() || r3.isRemoving() || !r3.isAdded()) {
            return;
        }
        r3.f٦٣٣١ = countryInfo;
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("NATION_COUNTRY", countryInfo);
        r3.setArguments(bundle2);
        r3.f٤١٨٥ = 1;
        SwipeRefreshLayout swipeRefreshLayout = r3.f٤١٨٧;
        if (swipeRefreshLayout == null) {
            return;
        }
        swipeRefreshLayout.setRefreshing(true);
        r3.mo٦٤٨٦();
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public final void m٥٩٣٠(List list) throws IllegalStateException {
        m٥٩٣١().clear();
        ArrayList arrayList = this.f٦٣٢٧;
        arrayList.clear();
        CountryInfo userCountryInfo = this.f٦٣٢١;
        if (userCountryInfo == null) {
            userCountryInfo = ((HomePresenter) getMvpPresenter()).getUserCountryInfo();
        }
        ArrayList arrayList2 = m٥٩٣١();
        arrayList2.add(new TabInfo(0, R.string.attention));
        arrayList2.add(new TabInfo(24, R.string.hot_room));
        arrayList2.add(new TabInfo(-1, userCountryInfo.getCountryNameStr(requireContext())));
        if (list == null || list.isEmpty()) {
            arrayList2.add(new TabInfo(15, R.string.chat_room));
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                VideoRoomTagInfo videoRoomTagInfo = (VideoRoomTagInfo) it.next();
                if (videoRoomTagInfo.getId() == 24) {
                    break;
                }
                m٥٩٣١().add(new TabInfo(videoRoomTagInfo.getId(), videoRoomTagInfo.getName()));
            }
        }
        Iterator it2 = m٥٩٣١().iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            TabInfo tabInfo = (TabInfo) next;
            int id = tabInfo.getId();
            if (id == -1) {
                Intrinsics.checkNotNullParameter(userCountryInfo, "countryInfo");
                ओथऱछ livePagerNationStreamFragment = new LivePagerNationStreamFragment();
                Bundle bundle = new Bundle();
                bundle.putParcelable("NATION_COUNTRY", userCountryInfo);
                livePagerNationStreamFragment.setArguments(bundle);
                arrayList.add(livePagerNationStreamFragment);
            } else if (id == 0) {
                arrayList.add(new LivePagerAttentionStreamFragment());
            } else if (id != 24) {
                int id2 = tabInfo.getId();
                ओथऱछ livePagerTagStreamFragment = new LivePagerTagStreamFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putInt("TAG_ID", id2);
                livePagerTagStreamFragment.setArguments(bundle2);
                arrayList.add(livePagerTagStreamFragment);
            } else {
                ईॽॺड r3 = LiveSubPagerFragment.f٦٣٣٨;
                int id3 = tabInfo.getId();
                r3.getClass();
                ओथऱछ liveSubPagerFragment = new LiveSubPagerFragment();
                Bundle bundle3 = new Bundle();
                bundle3.putInt("TAG_ID", id3);
                liveSubPagerFragment.setArguments(bundle3);
                arrayList.add(liveSubPagerFragment);
            }
        }
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        C٣٨٢٧ r9 = new C٣٨٢٧(context, m٥٩٣١());
        Intrinsics.checkNotNullParameter(this, "delegate");
        r9.f١٣٦٧٩ = new WeakReference(this);
        this.f٦٣٢٠ = r9;
        C٤٢١١ r10 = new C٤٢١١(this.mContext);
        C٣٨٢٧ r1 = this.f٦٣٢٠;
        if (r1 == null) {
            Intrinsics.थछबॼ("homeMagicIndicatorAdapter");
            throw null;
        }
        r10.setAdapter(r1);
        this.f٦٣٢٨ = r10;
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding = this.f٦٣٢٥;
        if (fragmentHomeLivePagerBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        fragmentHomeLivePagerBinding.miHomeIndicator.setNavigator(r10);
        C٣٣١٢ r11 = this.f٦٣٢٤;
        if (r11 != null) {
            ArrayList arrayList3 = r11.f١٢٣٨٣;
            arrayList3.clear();
            arrayList3.addAll(arrayList);
            r11.notifyDataSetChanged();
        } else {
            C٣٣١٢ r12 = new C٣٣١٢(getChildFragmentManager(), arrayList, 0);
            this.f٦٣٢٤ = r12;
            FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding2 = this.f٦٣٢٥;
            if (fragmentHomeLivePagerBinding2 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            fragmentHomeLivePagerBinding2.vpHomeContent.setAdapter(r12);
        }
        if (this.f٦٣٢٢) {
            FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding3 = this.f٦٣٢٥;
            if (fragmentHomeLivePagerBinding3 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            fragmentHomeLivePagerBinding3.vpHomeContent.setOffscreenPageLimit(1);
        } else {
            FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding4 = this.f٦٣٢٥;
            if (fragmentHomeLivePagerBinding4 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            fragmentHomeLivePagerBinding4.vpHomeContent.setOffscreenPageLimit(m٥٩٣١().size());
        }
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding5 = this.f٦٣٢٥;
        if (fragmentHomeLivePagerBinding5 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        नखऴॴ.ईॽॺड(fragmentHomeLivePagerBinding5.miHomeIndicator, fragmentHomeLivePagerBinding5.vpHomeContent);
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding6 = this.f٦٣٢٥;
        if (fragmentHomeLivePagerBinding6 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        fragmentHomeLivePagerBinding6.vpHomeContent.addOnPageChangeListener(new C٢٦٤٠(this, 2));
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding7 = this.f٦٣٢٥;
        if (fragmentHomeLivePagerBinding7 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        fragmentHomeLivePagerBinding7.vpHomeContent.setCurrentItem(1, true);
        this.f٦٣٢٦ = 1;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final ArrayList m٥٩٣١() {
        return (ArrayList) this.f٦٣٢٣.getValue();
    }
}