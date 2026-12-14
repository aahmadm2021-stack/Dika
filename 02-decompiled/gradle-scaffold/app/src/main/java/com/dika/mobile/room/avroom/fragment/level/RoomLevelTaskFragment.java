package com.dika.mobile.room.avroom.fragment.level;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥;
import com.dika.mobile.room.avroom.adapter.level.RoomLevelTaskAdapter;
import com.dika.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢;
import com.hi.dhl.binding.databind.षग़य़ख;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.databinding.FragmentLayoutRoomLevelTaskBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelTaskInfo;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelTaskItemInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.jvm.internal.दॾउऑ;
import kotlin.reflect.ऴइवम;
import kotlin.ॺटॸऎ;
import p١٥٢.AbstractC٣١٩٠;
import p١٥٥.C٣١٩٣;
import अईय़ल.इॡॵग;

@CreatePresenter(BaseRoomDetailPresenter.class)
@Metadata
public final class RoomLevelTaskFragment extends AbstractKeyEventCallbackC١٤٤٥<InterfaceC١٦٣٢, BaseRoomDetailPresenter<InterfaceC١٦٣٢>> implements InterfaceC١٦٣٢, BaseQuickAdapter.OnItemChildClickListener {

    public static final /* synthetic */ ऴइवम[] f٤٥٦٢;

    public long f٤٥٦٣;

    public int f٤٥٦٤;

    public final षग़य़ख f٤٥٦٥ = new षग़य़ख(FragmentLayoutRoomLevelTaskBinding.class, this);

    public final Object f٤٥٦٨ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٣١٩٣(4));

    public List f٤٥٦٦ = new ArrayList();

    public final थछबॼ f٤٥٦٧ = new थछबॼ();

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(RoomLevelTaskFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentLayoutRoomLevelTaskBinding;", 0);
        दॾउऑ r2 = छऎएध.ओथऱछ;
        r2.getClass();
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(RoomLevelTaskFragment.class, "_taskDelegate", "get_taskDelegate()Lcom/dika/mobile/room/avroom/fragment/level/RoomLevelTaskFragmentDelegate;", 0);
        r2.getClass();
        f٤٥٦٢ = new ऴइवम[]{propertyReference1Impl, mutablePropertyReference1Impl};
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.gq;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final void initiate() {
        RecyclerView recyclerView = this.f٤٥٦٥.ओथऱछ(this, f٤٥٦٢[0]).taskList;
        recyclerView.getContext();
        recyclerView.setLayoutManager(new RoomLevelTaskFragment$initiate$1$1(1, false));
        recyclerView.setAdapter((RoomLevelTaskAdapter) this.f٤٥٦٨.getValue());
        recyclerView.setHasFixedSize(true);
        recyclerView.addItemDecoration(new SpacingDecoration(0, recyclerView.getResources().getDimensionPixelOffset(R.dimen.dp_12), false));
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        this.f٤٥٦٣ = bundle != null ? bundle.getLong("ROOM_LEVEL_ID", 0L) : 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) throws ClassCastException {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.asz) {
            String rule = ((RoomLevelTaskItemInfo) this.f٤٥٦٦.get(i)).getRule();
            Intrinsics.checkNotNullExpressionValue(rule, "getRule(...)");
            Intrinsics.checkNotNullParameter(rule, "rule");
            getDialogManager().ॺटॸऎ(getString(R.string.tip_tips), rule, true, (इॡॵग) null);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.je) {
            if (this.f٤٥٦٧.ओथऱछ(this, f٤٥٦٢[1]) != null) {
                throw new ClassCastException();
            }
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        ((BaseRoomDetailPresenter) getMvpPresenter()).m٥٦٧٦(this.f٤٥٦٣);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final void onSetListener() {
        ((RoomLevelTaskAdapter) this.f٤٥٦٨.getValue()).setOnItemChildClickListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧١٠(RoomLevelTaskInfo roomLevelTaskInfo) {
        if (roomLevelTaskInfo != null) {
            roomLevelTaskInfo.getRoomLv();
            this.f٤٥٦٤ = roomLevelTaskInfo.getNextLv();
            this.f٤٥٦٦ = roomLevelTaskInfo.getMissions();
            this.f٤٥٦٥.ओथऱछ(this, f٤٥٦٢[0]).title.setText(getString(R.string.room_level_task_upgrade_tip, AbstractC٣١٩٠.m٩٧٨٤("LV", this.f٤٥٦٤)));
            ((RoomLevelTaskAdapter) this.f٤٥٦٨.getValue()).setNewData(this.f٤٥٦٦);
        }
    }
}