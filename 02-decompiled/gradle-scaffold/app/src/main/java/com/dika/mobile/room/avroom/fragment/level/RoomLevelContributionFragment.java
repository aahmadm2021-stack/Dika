package com.dika.mobile.room.avroom.fragment.level;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.AbstractActivityC٠٦٤٤;
import androidx.recyclerview.widget.AbstractC٠٨٥٩;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.room.avroom.adapter.level.RoomLevelContributionAdapter;
import com.dika.mobile.room.avroom.adapter.level.RoomLevelTimeAdapter;
import com.dika.mobile.room.avroom.widget.level.RoomLevelContributionHeadView;
import com.dika.mobile.room.avroom.widget.level.RoomLevelContributionMyView;
import com.dika.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢;
import com.juxiao.androidx.widget.DrawableTextView;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelContributionRankInfo;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelContributionRankItemInfo;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelTimeInfo;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import p٠٣٧.C٢٦٣٤;
import p١٤٥.RunnableC٣١٦٤;
import p١٥٥.C٣١٩٣;
import p١٥٥.C٣١٩٤;

@CreatePresenter(BaseRoomDetailPresenter.class)
@Metadata
public final class RoomLevelContributionFragment extends AbstractC١٤٥٠<RoomLevelContributionAdapter, InterfaceC١٦٣٢, BaseRoomDetailPresenter<InterfaceC١٦٣٢>> implements InterfaceC١٦٣٢, BaseQuickAdapter.OnItemChildClickListener {

    public TextView f٤٥٤٤;

    public RoomLevelContributionRankItemInfo f٤٥٤٥;

    public RoomLevelContributionHeadView f٤٥٤٦;

    public RoomLevelTimeInfo f٤٥٤٧;

    public RoomLevelContributionMyView f٤٥٤٨;

    public DrawableTextView f٤٥٤٩;

    public RecyclerView f٤٥٥٠;

    public Group f٤٥٥١;

    public View f٤٥٥٢;

    public final Object f٤٥٥٣;

    public final Object f٤٥٥٤;

    public final Object f٤٥٥٥;

    public RoomLevelContributionFragment() {
        C٣١٩٣ r0 = new C٣١٩٣(0);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f٤٥٥٣ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, r0);
        this.f٤٥٤٧ = new RoomLevelTimeInfo();
        this.f٤٥٥٤ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٣١٩٣(1));
        this.f٤٥٥٥ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٣١٩٣(2));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.hf;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RoomLevelContributionRankItemInfo roomLevelContributionRankItemInfo;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_avatar) {
            int i2 = i + 3;
            List list = m٤٤٥٩();
            List list2 = list.size() > i2 ? list : null;
            if (list2 == null || (roomLevelContributionRankItemInfo = (RoomLevelContributionRankItemInfo) list2.get(i2)) == null) {
                return;
            }
            CoreManager.notifyClients(IRoomCoreClient.class, "onShowUserDialog", new Object[]{Long.valueOf(roomLevelContributionRankItemInfo.getUid())});
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        ((BaseRoomDetailPresenter) getMvpPresenter()).m٥٦٥٩(this.f٤١٨٥, this.f٤٥٤٧.getApiDate());
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void onSetListener() {
        super.onSetListener();
        ((RoomLevelContributionAdapter) this.f٤١٨٨).setOnItemChildClickListener(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final RoomLevelTimeAdapter m٤٤٥٥() {
        return (RoomLevelTimeAdapter) this.f٤٥٥٥.getValue();
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٥() {
        this.f٤٥٤٦ = this.mView.findViewById(R.id.a1g);
        this.f٤٥٤٩ = this.mView.findViewById(R.id.ge);
        this.f٤٥٤٤ = this.mView.findViewById(R.id.tv_current_time);
        this.f٤٥٥٠ = this.mView.findViewById(R.id.time_list);
        this.f٤٥٥٢ = this.mView.findViewById(R.id.blank_time);
        this.f٤٥٥١ = (Group) this.mView.findViewById(R.id.ys);
        this.f٤٥٤٨ = this.mView.findViewById(R.id.a7s);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f٤٥٤٧.setApiDate(TimeUtils.getDateTimeStringWithZone(jCurrentTimeMillis, "yyyy-MM-dd", "GMT+3"));
        this.f٤٥٤٧.setShowDate(TimeUtils.getDateTimeStringWithZone(jCurrentTimeMillis, "MM.dd", "GMT+3"));
        TextView textView = this.f٤٥٤٤;
        if (textView == null) {
            Intrinsics.थछबॼ("mTvCurrentTime");
            throw null;
        }
        textView.setText(this.f٤٥٤٧.getShowDate());
        ?? r2 = this.f٤٥٥٤;
        ((List) r2.getValue()).add(this.f٤٥٤٧);
        for (int i = 1; i < 7; i++) {
            RoomLevelTimeInfo roomLevelTimeInfo = new RoomLevelTimeInfo();
            long j = jCurrentTimeMillis - (((long) i) * 86400000);
            roomLevelTimeInfo.setApiDate(TimeUtils.getDateTimeStringWithZone(j, "yyyy-MM-dd", "GMT+3"));
            roomLevelTimeInfo.setShowDate(TimeUtils.getDateTimeStringWithZone(j, "MM.dd", "GMT+3"));
            ((List) r2.getValue()).add(roomLevelTimeInfo);
        }
        RecyclerView recyclerView = this.f٤٥٥٠;
        if (recyclerView == null) {
            Intrinsics.थछबॼ("mTimeList");
            throw null;
        }
        recyclerView.setAdapter(m٤٤٥٥());
        RoomLevelTimeAdapter roomLevelTimeAdapter = m٤٤٥٥();
        RoomLevelTimeInfo roomLevelTimeInfo2 = this.f٤٥٤٧;
        roomLevelTimeAdapter.getClass();
        Intrinsics.checkNotNullParameter(roomLevelTimeInfo2, "date");
        roomLevelTimeAdapter.f٤٣٦٣ = roomLevelTimeInfo2;
        m٤٤٥٥().setOnItemClickListener(new C٢٦٣٤(this, 26));
        m٤٤٥٥().setNewData((List) r2.getValue());
        RoomLevelContributionMyView roomLevelContributionMyView = this.f٤٥٤٨;
        if (roomLevelContributionMyView == null) {
            Intrinsics.थछबॼ("mMyView");
            throw null;
        }
        ॺलऎऑ.दॾउऑ(roomLevelContributionMyView.getBinding().ivAvatar, new C٣١٩٤(this, 3));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٦() {
        ((BaseRoomDetailPresenter) getMvpPresenter()).m٥٦٥٩(this.f٤١٨٥, this.f٤٥٤٧.getApiDate());
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        ((BaseRoomDetailPresenter) getMvpPresenter()).m٥٦٥٩(this.f٤١٨٥, this.f٤٥٤٧.getApiDate());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final List m٤٤٥٩() {
        return (List) this.f٤٥٥٣.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧٢٨(RoomLevelContributionRankInfo roomLevelContributionRankInfo) {
        AbstractC٠٨٥٩ itemAnimator;
        if (this.f٤١٩٠ == null || !isAdded() || isDetached()) {
            return;
        }
        AbstractActivityC٠٦٤٤ activity = getActivity();
        if (activity == null || !activity.isDestroyed()) {
            if (this.f٤١٩٠.isComputingLayout() || ((itemAnimator = this.f٤١٩٠.getItemAnimator()) != null && itemAnimator.mo٢٦٢٢())) {
                this.f٤١٩٠.post(new RunnableC٣١٦٤(2, this, roomLevelContributionRankInfo));
                return;
            }
            List rankList = roomLevelContributionRankInfo != null ? roomLevelContributionRankInfo.getRankList() : null;
            if ((rankList != null ? rankList.size() : 0) != 0 || this.f٤١٨٥ == 1) {
                hideStatus();
                if (this.f٤١٨٥ == 1) {
                    m٤٤٥٩().clear();
                    if (rankList != null) {
                        m٤٤٥٩().addAll(rankList);
                    }
                    List list = m٤٤٥٩().size() > 3 ? CollectionsKt.ॵॺपॷ(m٤٤٥٩().subList(3, m٤٤٥٩().size())) : EmptyList.INSTANCE;
                    RoomLevelContributionHeadView roomLevelContributionHeadView = this.f٤٥٤٦;
                    if (roomLevelContributionHeadView == null) {
                        Intrinsics.थछबॼ("mHeadView");
                        throw null;
                    }
                    roomLevelContributionHeadView.setTop3Data(CollectionsKt.फऄईॺ(CollectionsKt.ऌझअच(3, m٤٤٥٩())));
                    if (m٤٤٥٩().isEmpty()) {
                        if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                            showNoData();
                        } else {
                            showNetworkErr();
                        }
                    }
                    ((RoomLevelContributionAdapter) this.f٤١٨٨).setNewData(new ArrayList(list));
                } else if (rankList != null) {
                    m٤٤٥٩().addAll(rankList);
                    ((RoomLevelContributionAdapter) this.f٤١٨٨).addData((Collection) rankList);
                }
                if (this.f٤١٨٥ == 1) {
                    this.f٤١٨٧.setRefreshing(false);
                    ((RoomLevelContributionAdapter) this.f٤١٨٨).disableLoadMoreIfNotFullPage(this.f٤١٩٠);
                } else {
                    ((RoomLevelContributionAdapter) this.f٤١٨٨).loadMoreComplete();
                }
            } else {
                m٤٠١٣(rankList);
            }
            if (m٤٤٥٩().isEmpty()) {
                this.f٤٥٤٥ = null;
                RoomLevelContributionMyView roomLevelContributionMyView = this.f٤٥٤٨;
                if (roomLevelContributionMyView != null) {
                    roomLevelContributionMyView.setMyData(null);
                    return;
                } else {
                    Intrinsics.थछबॼ("mMyView");
                    throw null;
                }
            }
            RoomLevelContributionRankItemInfo me = roomLevelContributionRankInfo != null ? roomLevelContributionRankInfo.getMe() : null;
            this.f٤٥٤٥ = me;
            RoomLevelContributionMyView roomLevelContributionMyView2 = this.f٤٥٤٨;
            if (roomLevelContributionMyView2 != null) {
                roomLevelContributionMyView2.setMyData(me);
            } else {
                Intrinsics.थछबॼ("mMyView");
                throw null;
            }
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
        DrawableTextView drawableTextView = this.f٤٥٤٩;
        if (drawableTextView == null) {
            Intrinsics.थछबॼ("mBgCurrentTime");
            throw null;
        }
        ॺलऎऑ.दॾउऑ(drawableTextView, new C٣١٩٤(this, 1));
        View view = this.f٤٥٥٢;
        if (view != null) {
            ॺलऎऑ.दॾउऑ(view, new C٣١٩٤(this, 2));
        } else {
            Intrinsics.थछबॼ("mBlankTime");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٦٥() {
        this.f٤١٩٠.addItemDecoration(new SpacingDecoration(getResources().getDimensionPixelOffset(R.dimen.dp_16), getResources().getDimensionPixelOffset(R.dimen.dp_12), false));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        return new RoomLevelContributionAdapter();
    }
}