package com.dika.mobile.room.egg.fragment;

import com.dika.mobile.R;

import android.view.View;
import android.widget.RadioGroup;
import androidx.recyclerview.widget.AbstractC٠٨٥٩;
import androidx.recyclerview.widget.C٠٨١٥;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥;
import com.dika.mobile.presenter.egg.IPlantRankListView;
import com.dika.mobile.presenter.egg.PlantRankListPresenter;
import com.dika.mobile.room.egg.adapter.PlantRankListAdapter;
import com.hi.dhl.binding.databind.षग़य़ख;
import com.tongdaxing.erban.databinding.LayoutEggRankListBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import kotlin.ॺटॸऎ;
import p٢١٧.C٣٥٣٠;
import p٢٣٦.C٣٦٣٦;

@CreatePresenter(PlantRankListPresenter.class)
@Metadata
public final class PlantRankListFragment extends AbstractKeyEventCallbackC١٤٤٥<IPlantRankListView, PlantRankListPresenter> implements IPlantRankListView, RadioGroup.OnCheckedChangeListener, BaseQuickAdapter.OnItemClickListener {

    public static final C٣٥٣٠ f٥٨٦٧;

    public static final /* synthetic */ ऴइवम[] f٥٨٦٨;

    public long f٥٨٦٩;

    public int f٥٨٧٢ = 1;

    public final षग़य़ख f٥٨٧٠ = new षग़य़ख(LayoutEggRankListBinding.class, this);

    public final Object f٥٨٧١ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٣٦٣٦(17));

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(PlantRankListFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/LayoutEggRankListBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٥٨٦٨ = new ऴइवम[]{propertyReference1Impl};
        f٥٨٦٧ = new C٣٥٣٠();
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.mg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final void initiate() {
        ऴइवम[] r0 = f٥٨٦٨;
        ऴइवम r2 = r0[0];
        षग़य़ख r3 = this.f٥٨٧٠;
        RecyclerView recyclerView = r3.ओथऱछ(this, r2).rvEggRank;
        AbstractC٠٨٥٩ itemAnimator = recyclerView.getItemAnimator();
        C٠٨١٥ r4 = itemAnimator instanceof C٠٨١٥ ? (C٠٨١٥) itemAnimator : null;
        if (r4 != null) {
            r4.f٢٠٧٣ = false;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager());
        ?? r5 = this.f٥٨٧١;
        recyclerView.setAdapter((PlantRankListAdapter) r5.getValue());
        recyclerView.setHasFixedSize(true);
        ((PlantRankListAdapter) r5.getValue()).setEmptyView(R.layout.mi, r3.ओथऱछ(this, r0[0]).rvEggRank);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        this.f٥٨٦٩ = roomInfo != null ? roomInfo.getRoomId() : 0L;
        ((PlantRankListPresenter) getMvpPresenter()).getRankList(this.f٥٨٦٩, this.f٥٨٧٢);
    }

    public final void onCheckedChanged(RadioGroup radioGroup, int i) {
        Intrinsics.checkNotNullParameter(radioGroup, "group");
        switch (i) {
            case R.id.aqq:
                if (3 != this.f٥٨٧٢) {
                    this.f٥٨٧٢ = 3;
                }
                break;
            case R.id.aqr:
                if (1 != this.f٥٨٧٢) {
                    this.f٥٨٧٢ = 1;
                }
                break;
            case R.id.aqs:
                if (2 != this.f٥٨٧٢) {
                    this.f٥٨٧٢ = 2;
                }
                break;
        }
        ((PlantRankListPresenter) getMvpPresenter()).getRankList(this.f٥٨٦٩, this.f٥٨٧٢);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        UserInfo userInfo;
        List<UserInfo> data = ((PlantRankListAdapter) this.f٥٨٧١.getValue()).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (userInfo = (UserInfo) data.get(i)) == null) {
            return;
        }
        ऐसधर.यॿळप(this.mContext, userInfo.getUid());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final void onSetListener() {
        this.f٥٨٧٠.ओथऱछ(this, f٥٨٦٨[0]).rgRank.setOnCheckedChangeListener(this);
        ((PlantRankListAdapter) this.f٥٨٧١.getValue()).setOnItemClickListener(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.presenter.egg.IPlantRankListView
    public final void showRankList(List list) {
        ((PlantRankListAdapter) this.f٥٨٧١.getValue()).setNewData(list);
    }
}