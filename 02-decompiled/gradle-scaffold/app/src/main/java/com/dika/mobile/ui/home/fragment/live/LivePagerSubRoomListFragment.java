package com.dika.mobile.ui.home.fragment.live;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.AbstractActivityC٠٦٤٤;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import androidx.recyclerview.widget.AbstractC٠٨٥٩;
import com.bumptech.glide.request.InterfaceC١٤١١;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.presenter.home.HomePresenter;
import com.dika.mobile.presenter.home.IHomeView;
import com.dika.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.dika.mobile.ui.home.adpater.LiveStreamRecyclerAdapter;
import com.dika.mobile.ui.home.fragment.live.LivePagerSubRoomListFragment;
import com.tongdaxing.erban.databinding.LayoutHomeLiveHeadBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.glide.रझॵऋ;
import com.tongdaxing.erban.libcommon.glide.ॺलऎऑ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.initial.InitCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import p٠١٨.AbstractC٢٤٤٠;
import p٠٢٩.C٢٥٥٨;
import p١١٤.C٣٠٣٣;
import p١١٤.C٣٠٣٥;
import p١٣٦.ViewOnClickListenerC٣١٣٥;
import p١٤٥.RunnableC٣١٦٤;
import p١٥٥.C٣١٩٣;
import p٣٤٣.AbstractC٤٢٥٢;
import दऄरळ.ओथऱछ;

@CreatePresenter(HomePresenter.class)
@Metadata
public final class LivePagerSubRoomListFragment extends AbstractC١٤٥٠<LiveStreamRecyclerAdapter, IHomeView, HomePresenter> implements IHomeView, BaseQuickAdapter.OnItemClickListener {

    public final Object f٦٣٣٢;

    public final Object f٦٣٣٣;

    public int f٦٣٣٤;

    public final Object f٦٣٣٥;

    public LivePagerSubRoomListFragment() {
        C٣١٩٣ r0 = new C٣١٩٣(6);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f٦٣٣٣ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, r0);
        final int i = 0;
        this.f٦٣٣٢ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new Function0(this) { // from class: नभउघ.षग़य़ख

            public final /* synthetic */ LivePagerSubRoomListFragment f١٢٢٥٧;

            {
                this.f١٢٢٥٧ = this;
            }

            public final Object invoke() {
                switch (i) {
                    case 0:
                        return LivePagerSubRoomListFragment.m٥٩٤٥(this.f١٢٢٥٧);
                    default:
                        return LivePagerSubRoomListFragment.m٥٩٤٦(this.f١٢٢٥٧);
                }
            }
        });
        final int i2 = 1;
        this.f٦٣٣٥ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new Function0(this) { // from class: नभउघ.षग़य़ख

            public final /* synthetic */ LivePagerSubRoomListFragment f١٢٢٥٧;

            {
                this.f١٢٢٥٧ = this;
            }

            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return LivePagerSubRoomListFragment.m٥٩٤٥(this.f١٢٢٥٧);
                    default:
                        return LivePagerSubRoomListFragment.m٥٩٤٦(this.f١٢٢٥٧);
                }
            }
        });
    }

    public static C٣٠٣٥ m٥٩٤٥(LivePagerSubRoomListFragment livePagerSubRoomListFragment) {
        Context context = livePagerSubRoomListFragment.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new C٣٠٣٥(context);
    }

    public static C٣٠٣٣ m٥٩٤٦(LivePagerSubRoomListFragment livePagerSubRoomListFragment) {
        Context context = livePagerSubRoomListFragment.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new C٣٠٣٣(context);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        ((LiveStreamRecyclerAdapter) this.f٤١٨٨).removeHeaderView(m٥٩٥٤());
        ((LiveStreamRecyclerAdapter) this.f٤١٨٨).removeFooterView(m٥٩٥٧());
        ((LiveStreamRecyclerAdapter) this.f٤١٨٨).setOnItemClickListener(new ओथऱछ(3));
        ॺलऎऑ r0 = रझॵऋ.ॻड़इर(this);
        synchronized (r0) {
            C٢٥٥٨ r1 = r0.f٤٠٩٦;
            r1.f١٠١٢٧ = true;
            ArrayList arrayList = AbstractC٤٢٥٢.m١١٤٢٠((Set) r1.f١٠١٢٥);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                InterfaceC١٤١١ r5 = (InterfaceC١٤١١) obj;
                if (r5.isRunning() || r5.mo٣٨٤٦()) {
                    r5.clear();
                    r1.f١٠١٢٦.add(r5);
                }
            }
        }
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.presenter.home.IHomeView
    public final void onGetTagVideoRoomListResult(List list) {
        AbstractC٠٨٥٩ itemAnimator;
        int i = 3;
        if (this.f٤١٩٠ == null || !isAdded() || isDetached()) {
            return;
        }
        AbstractActivityC٠٦٤٤ activity = getActivity();
        if (activity == null || !activity.isDestroyed()) {
            if (this.f٤١٩٠.isComputingLayout() || ((itemAnimator = this.f٤١٩٠.getItemAnimator()) != null && itemAnimator.mo٢٦٢٢())) {
                this.f٤١٩٠.post(new RunnableC٣١٦٤(i, this, list));
                return;
            }
            if ((list != null ? list.size() : 0) != 0 || this.f٤١٨٥ == 1) {
                hideStatus();
                if (this.f٤١٨٥ == 1) {
                    m٥٩٤٩().clear();
                    if (list != null) {
                        m٥٩٤٩().addAll(list);
                    }
                    if (m٥٩٤٩().size() > 4) {
                        m٥٩٥٤().m٩٥٠٤((HomeRoom) CollectionsKt.सग़मब(0, m٥٩٤٩()), (HomeRoom) CollectionsKt.सग़मब(1, m٥٩٤٩()), (HomeRoom) CollectionsKt.सग़मब(2, m٥٩٤٩()), (HomeRoom) CollectionsKt.सग़मब(3, m٥٩٤٩()));
                        ArrayList arrayList = new ArrayList(m٥٩٤٩().subList(4, m٥٩٤٩().size()));
                        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٩٥٧());
                        ((LiveStreamRecyclerAdapter) this.f٤١٨٨).setNewData(arrayList);
                    } else if (m٥٩٤٩().isEmpty()) {
                        C٣٠٣٥ r10 = m٥٩٥٤();
                        int i2 = C٣٠٣٥.f١١٥٥٠;
                        r10.m٩٥٠٤(null, null, null, null);
                        if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                            C٣٠٣٣ r11 = m٥٩٥٧();
                            String string = getString(R.string.has_no_room);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            r11.m٩٥٠٣(string);
                        } else {
                            m٥٩٥٧().m٩٥٠٢();
                        }
                        ((LiveStreamRecyclerAdapter) this.f٤١٨٨).setNewData(null);
                    } else {
                        m٥٩٥٤().m٩٥٠٤((HomeRoom) CollectionsKt.सग़मब(0, m٥٩٤٩()), (HomeRoom) CollectionsKt.सग़मब(1, m٥٩٤٩()), (HomeRoom) CollectionsKt.सग़मब(2, m٥٩٤٩()), (HomeRoom) CollectionsKt.सग़मब(3, m٥٩٤٩()));
                        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٩٥٧());
                        ((LiveStreamRecyclerAdapter) this.f٤١٨٨).setNewData(null);
                    }
                } else if (list != null) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        HomeRoom homeRoom = (HomeRoom) it.next();
                        List list2 = m٥٩٤٩();
                        if (list2 == null || !list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            do {
                                if (it2.hasNext()) {
                                }
                            } while (((HomeRoom) it2.next()).getRoomId() != homeRoom.getRoomId());
                        }
                        arrayList2.add(homeRoom);
                    }
                    m٥٩٤٩().addAll(arrayList2);
                    ((LiveStreamRecyclerAdapter) this.f٤١٨٨).addData((Collection) arrayList2);
                }
                if (this.f٤١٨٥ == 1) {
                    this.f٤١٨٧.setRefreshing(false);
                    ((LiveStreamRecyclerAdapter) this.f٤١٨٨).disableLoadMoreIfNotFullPage(this.f٤١٩٠);
                } else {
                    ((LiveStreamRecyclerAdapter) this.f٤١٨٨).loadMoreComplete();
                }
            } else {
                m٤٠١٥(getString(R.string.has_no_room), 0, list);
            }
            CoreManager.notifyClients(InitCoreClient.class, "onRefreshedPopularRoom", new Object[0]);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        this.f٦٣٣٤ = bundle != null ? bundle.getInt("TAG_ID", 0) : 0;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HomeRoom homeRoom;
        if (m٤٠٠٥()) {
            return;
        }
        List<HomeRoom> data = ((LiveStreamRecyclerAdapter) this.f٤١٨٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (homeRoom = (HomeRoom) data.get(i)) == null) {
            return;
        }
        String str = m٥٩٤٧();
        if (str.length() > 0) {
            FirebaseStatisticManager.onFirebaseEvent(str);
        }
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        यईमज.ओथऱछ.छबऩआ(context, homeRoom.getUid(), homeRoom.getType(), homeRoom.getGameType(), 96);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٩٥٤().f١١٥٥٥.loading);
        ((HomePresenter) getMvpPresenter()).getTagVideoRoomList(this.f٦٣٣٤, this.f٤١٨٥);
    }

    public final String m٥٩٤٧() {
        int i = this.f٦٣٣٤;
        if (i == 10) {
            return "click_stream_access_room";
        }
        if (i == 13) {
            return "click_new_access_room";
        }
        if (i != 20) {
            return i != 22 ? "" : "click_party_access_room";
        }
        return "click_game_access_room";
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٥() {
        int i = AbstractC٢٤٤٠.m٨٣٣٩(this.mContext, 16.0f);
        this.f٤١٩٠.setPadding(i, 0, i, 0);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final List m٥٩٤٩() {
        return (List) this.f٦٣٣٣.getValue();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٦() {
        ((HomePresenter) getMvpPresenter()).getTagVideoRoomList(this.f٦٣٣٤, this.f٤١٨٥);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        ((HomePresenter) getMvpPresenter()).getTagVideoRoomList(this.f٦٣٣٤, this.f٤١٨٥);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final boolean mo٦٤٠٦() {
        return false;
    }

    public final void m٥٩٥٣(int i, long j) {
        String str = m٥٩٤٧();
        if (str.length() > 0) {
            FirebaseStatisticManager.onFirebaseEvent(str);
        }
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        यईमज.ओथऱछ.छबऩआ(context, j, i, 0, 120);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final C٣٠٣٥ m٥٩٥٤() {
        return (C٣٠٣٥) this.f٦٣٣٢.getValue();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final AbstractC٠٧٦٨ mo٦٤٦٤() {
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new NoBugGridLayoutManager(context, 2);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
        ((LiveStreamRecyclerAdapter) this.f٤١٨٨).setOnItemClickListener(this);
        m٥٩٥٧().setOnClickListener(new ViewOnClickListenerC٣١٣٥(this, 8));
        final C٣٠٣٥ r0 = m٥٩٥٤();
        r0.f١١٥٥٦ = this;
        LayoutHomeLiveHeadBinding layoutHomeLiveHeadBinding = r0.f١١٥٥٥;
        final int i = 0;
        layoutHomeLiveHeadBinding.item1.setOnClickListener(new View.OnClickListener() { // from class: झएॵञ.षग़य़ख
            public final void onClick(View view) {
                LivePagerSubRoomListFragment livePagerSubRoomListFragment;
                LivePagerSubRoomListFragment livePagerSubRoomListFragment2;
                LivePagerSubRoomListFragment livePagerSubRoomListFragment3;
                LivePagerSubRoomListFragment livePagerSubRoomListFragment4;
                switch (i) {
                    case 0:
                        C٣٠٣٥ r4 = r0;
                        HomeRoom homeRoom = r4.f١١٥٥٢;
                        if (homeRoom != null && (livePagerSubRoomListFragment = r4.f١١٥٥٦) != null) {
                            livePagerSubRoomListFragment.m٥٩٥٣(homeRoom.getType(), homeRoom.getUid());
                            break;
                        }
                        break;
                    case 1:
                        C٣٠٣٥ r5 = r0;
                        HomeRoom homeRoom2 = r5.f١١٥٥٤;
                        if (homeRoom2 != null && (livePagerSubRoomListFragment2 = r5.f١١٥٥٦) != null) {
                            livePagerSubRoomListFragment2.m٥٩٥٣(homeRoom2.getType(), homeRoom2.getUid());
                            break;
                        }
                        break;
                    case 2:
                        C٣٠٣٥ r6 = r0;
                        HomeRoom homeRoom3 = r6.f١١٥٥٣;
                        if (homeRoom3 != null && (livePagerSubRoomListFragment3 = r6.f١١٥٥٦) != null) {
                            livePagerSubRoomListFragment3.m٥٩٥٣(homeRoom3.getType(), homeRoom3.getUid());
                            break;
                        }
                        break;
                    default:
                        C٣٠٣٥ r7 = r0;
                        HomeRoom homeRoom4 = r7.f١١٥٥١;
                        if (homeRoom4 != null && (livePagerSubRoomListFragment4 = r7.f١١٥٥٦) != null) {
                            livePagerSubRoomListFragment4.m٥٩٥٣(homeRoom4.getType(), homeRoom4.getUid());
                            break;
                        }
                        break;
                }
            }
        });
        final int i2 = 1;
        layoutHomeLiveHeadBinding.item2.setOnClickListener(new View.OnClickListener() { // from class: झएॵञ.षग़य़ख
            public final void onClick(View view) {
                LivePagerSubRoomListFragment livePagerSubRoomListFragment;
                LivePagerSubRoomListFragment livePagerSubRoomListFragment2;
                LivePagerSubRoomListFragment livePagerSubRoomListFragment3;
                LivePagerSubRoomListFragment livePagerSubRoomListFragment4;
                switch (i2) {
                    case 0:
                        C٣٠٣٥ r4 = r0;
                        HomeRoom homeRoom = r4.f١١٥٥٢;
                        if (homeRoom != null && (livePagerSubRoomListFragment = r4.f١١٥٥٦) != null) {
                            livePagerSubRoomListFragment.m٥٩٥٣(homeRoom.getType(), homeRoom.getUid());
                            break;
                        }
                        break;
                    case 1:
                        C٣٠٣٥ r5 = r0;
                        HomeRoom homeRoom2 = r5.f١١٥٥٤;
                        if (homeRoom2 != null && (livePagerSubRoomListFragment2 = r5.f١١٥٥٦) != null) {
                            livePagerSubRoomListFragment2.m٥٩٥٣(homeRoom2.getType(), homeRoom2.getUid());
                            break;
                        }
                        break;
                    case 2:
                        C٣٠٣٥ r6 = r0;
                        HomeRoom homeRoom3 = r6.f١١٥٥٣;
                        if (homeRoom3 != null && (livePagerSubRoomListFragment3 = r6.f١١٥٥٦) != null) {
                            livePagerSubRoomListFragment3.m٥٩٥٣(homeRoom3.getType(), homeRoom3.getUid());
                            break;
                        }
                        break;
                    default:
                        C٣٠٣٥ r7 = r0;
                        HomeRoom homeRoom4 = r7.f١١٥٥١;
                        if (homeRoom4 != null && (livePagerSubRoomListFragment4 = r7.f١١٥٥٦) != null) {
                            livePagerSubRoomListFragment4.m٥٩٥٣(homeRoom4.getType(), homeRoom4.getUid());
                            break;
                        }
                        break;
                }
            }
        });
        final int i3 = 2;
        layoutHomeLiveHeadBinding.item3.setOnClickListener(new View.OnClickListener() { // from class: झएॵञ.षग़य़ख
            public final void onClick(View view) {
                LivePagerSubRoomListFragment livePagerSubRoomListFragment;
                LivePagerSubRoomListFragment livePagerSubRoomListFragment2;
                LivePagerSubRoomListFragment livePagerSubRoomListFragment3;
                LivePagerSubRoomListFragment livePagerSubRoomListFragment4;
                switch (i3) {
                    case 0:
                        C٣٠٣٥ r4 = r0;
                        HomeRoom homeRoom = r4.f١١٥٥٢;
                        if (homeRoom != null && (livePagerSubRoomListFragment = r4.f١١٥٥٦) != null) {
                            livePagerSubRoomListFragment.m٥٩٥٣(homeRoom.getType(), homeRoom.getUid());
                            break;
                        }
                        break;
                    case 1:
                        C٣٠٣٥ r5 = r0;
                        HomeRoom homeRoom2 = r5.f١١٥٥٤;
                        if (homeRoom2 != null && (livePagerSubRoomListFragment2 = r5.f١١٥٥٦) != null) {
                            livePagerSubRoomListFragment2.m٥٩٥٣(homeRoom2.getType(), homeRoom2.getUid());
                            break;
                        }
                        break;
                    case 2:
                        C٣٠٣٥ r6 = r0;
                        HomeRoom homeRoom3 = r6.f١١٥٥٣;
                        if (homeRoom3 != null && (livePagerSubRoomListFragment3 = r6.f١١٥٥٦) != null) {
                            livePagerSubRoomListFragment3.m٥٩٥٣(homeRoom3.getType(), homeRoom3.getUid());
                            break;
                        }
                        break;
                    default:
                        C٣٠٣٥ r7 = r0;
                        HomeRoom homeRoom4 = r7.f١١٥٥١;
                        if (homeRoom4 != null && (livePagerSubRoomListFragment4 = r7.f١١٥٥٦) != null) {
                            livePagerSubRoomListFragment4.m٥٩٥٣(homeRoom4.getType(), homeRoom4.getUid());
                            break;
                        }
                        break;
                }
            }
        });
        final int i4 = 3;
        layoutHomeLiveHeadBinding.item4.setOnClickListener(new View.OnClickListener() { // from class: झएॵञ.षग़य़ख
            public final void onClick(View view) {
                LivePagerSubRoomListFragment livePagerSubRoomListFragment;
                LivePagerSubRoomListFragment livePagerSubRoomListFragment2;
                LivePagerSubRoomListFragment livePagerSubRoomListFragment3;
                LivePagerSubRoomListFragment livePagerSubRoomListFragment4;
                switch (i4) {
                    case 0:
                        C٣٠٣٥ r4 = r0;
                        HomeRoom homeRoom = r4.f١١٥٥٢;
                        if (homeRoom != null && (livePagerSubRoomListFragment = r4.f١١٥٥٦) != null) {
                            livePagerSubRoomListFragment.m٥٩٥٣(homeRoom.getType(), homeRoom.getUid());
                            break;
                        }
                        break;
                    case 1:
                        C٣٠٣٥ r5 = r0;
                        HomeRoom homeRoom2 = r5.f١١٥٥٤;
                        if (homeRoom2 != null && (livePagerSubRoomListFragment2 = r5.f١١٥٥٦) != null) {
                            livePagerSubRoomListFragment2.m٥٩٥٣(homeRoom2.getType(), homeRoom2.getUid());
                            break;
                        }
                        break;
                    case 2:
                        C٣٠٣٥ r6 = r0;
                        HomeRoom homeRoom3 = r6.f١١٥٥٣;
                        if (homeRoom3 != null && (livePagerSubRoomListFragment3 = r6.f١١٥٥٦) != null) {
                            livePagerSubRoomListFragment3.m٥٩٥٣(homeRoom3.getType(), homeRoom3.getUid());
                            break;
                        }
                        break;
                    default:
                        C٣٠٣٥ r7 = r0;
                        HomeRoom homeRoom4 = r7.f١١٥٥١;
                        if (homeRoom4 != null && (livePagerSubRoomListFragment4 = r7.f١١٥٥٦) != null) {
                            livePagerSubRoomListFragment4.m٥٩٥٣(homeRoom4.getType(), homeRoom4.getUid());
                            break;
                        }
                        break;
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final C٣٠٣٣ m٥٩٥٧() {
        return (C٣٠٣٣) this.f٦٣٣٥.getValue();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        LiveStreamRecyclerAdapter liveStreamRecyclerAdapter = new LiveStreamRecyclerAdapter();
        liveStreamRecyclerAdapter.addHeaderView(m٥٩٥٤());
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٩٥٧());
        liveStreamRecyclerAdapter.addFooterView(m٥٩٥٧());
        return liveStreamRecyclerAdapter;
    }
}