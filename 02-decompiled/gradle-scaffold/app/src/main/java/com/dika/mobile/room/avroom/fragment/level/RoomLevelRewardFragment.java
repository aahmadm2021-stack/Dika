package com.dika.mobile.room.avroom.fragment.level;

import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥;
import com.dika.mobile.room.avroom.adapter.level.RoomLevelRewardAdapter;
import com.dika.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢;
import com.hi.dhl.binding.databind.षग़य़ख;
import com.tongdaxing.erban.databinding.FragmentLayoutRoomLevelRewardBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelRewardInfo;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelRewardItemInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.jvm.internal.दॾउऑ;
import kotlin.reflect.ऴइवम;
import kotlin.ॺटॸऎ;
import p١٣٦.ViewOnClickListenerC٣١٣٥;
import p١٥٢.AbstractC٣١٩٠;
import p١٥٥.C٣١٩٣;

@CreatePresenter(BaseRoomDetailPresenter.class)
@Metadata
public final class RoomLevelRewardFragment extends AbstractKeyEventCallbackC١٤٤٥<InterfaceC١٦٣٢, BaseRoomDetailPresenter<InterfaceC١٦٣٢>> implements InterfaceC١٦٣٢ {

    public static final /* synthetic */ ऴइवम[] f٤٥٥٦;

    public RoomLevelRewardInfo f٤٥٥٩;

    public long f٤٥٦٠;

    public final षग़य़ख f٤٥٥٨ = new षग़य़ख(FragmentLayoutRoomLevelRewardBinding.class, this);

    public final Object f٤٥٦١ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٣١٩٣(3));

    public final थछबॼ f٤٥٥٧ = new थछबॼ();

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(RoomLevelRewardFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentLayoutRoomLevelRewardBinding;", 0);
        दॾउऑ r2 = छऎएध.ओथऱछ;
        r2.getClass();
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(RoomLevelRewardFragment.class, "_rewardDelegate", "get_rewardDelegate()Lcom/dika/mobile/room/avroom/fragment/level/RoomLevelRewardFragmentDelegate;", 0);
        r2.getClass();
        f٤٥٥٦ = new ऴइवम[]{propertyReference1Impl, mutablePropertyReference1Impl};
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.gp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final void initiate() {
        RecyclerView recyclerView = this.f٤٥٥٨.ओथऱछ(this, f٤٥٥٦[0]).listReward;
        Context context = recyclerView.getContext();
        Intrinsics.ञड़ख़ॡ(context);
        recyclerView.setLayoutManager(new RoomLevelRewardFragment$initiate$1$1(context, 4));
        recyclerView.setAdapter((RoomLevelRewardAdapter) this.f٤٥٦١.getValue());
        recyclerView.setHasFixedSize(true);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        this.f٤٥٦٠ = bundle != null ? bundle.getLong("ROOM_LEVEL_ID", 0L) : 0L;
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        ((BaseRoomDetailPresenter) getMvpPresenter()).m٥٦٧٢(this.f٤٥٦٠);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onSetListener() {
        this.f٤٥٥٨.ओथऱछ(this, f٤٥٥٦[0]).btnDetail.setOnClickListener(new ViewOnClickListenerC٣١٣٥(this, 5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧٢٣(RoomLevelRewardInfo roomLevelRewardInfo) {
        Collection roomRewards;
        Collection supportRewards;
        Collection roomOwnerRewards;
        this.f٤٥٥٩ = roomLevelRewardInfo;
        ArrayList arrayList = new ArrayList(0);
        if (roomLevelRewardInfo != null && (roomOwnerRewards = roomLevelRewardInfo.getRoomOwnerRewards()) != null) {
            if (roomOwnerRewards.size() <= 0) {
                roomOwnerRewards = null;
            }
            if (roomOwnerRewards != null) {
                RoomLevelRewardItemInfo roomLevelRewardItemInfo = new RoomLevelRewardItemInfo();
                roomLevelRewardItemInfo.setItemType(1);
                roomLevelRewardItemInfo.setName(getString(R.string.room_level_task_reward_for_room_owner));
                arrayList.add(roomLevelRewardItemInfo);
                arrayList.addAll(roomOwnerRewards);
            }
        }
        if (roomLevelRewardInfo != null && (supportRewards = roomLevelRewardInfo.getSupportRewards()) != null) {
            if (supportRewards.size() <= 0) {
                supportRewards = null;
            }
            if (supportRewards != null) {
                RoomLevelRewardItemInfo roomLevelRewardItemInfo2 = new RoomLevelRewardItemInfo();
                roomLevelRewardItemInfo2.setItemType(1);
                Locale locale = Locale.US;
                String string = this.mContext.getString(R.string.room_level_task_reward_for_room_contributor);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                roomLevelRewardItemInfo2.setName(AbstractC٣١٩٠.m٩٧٩٩(new Object[]{Integer.valueOf(roomLevelRewardInfo.getNum())}, 1, locale, string, "format(...)"));
                arrayList.add(roomLevelRewardItemInfo2);
                arrayList.addAll(supportRewards);
            }
        }
        if (roomLevelRewardInfo != null && (roomRewards = roomLevelRewardInfo.getRoomRewards()) != null) {
            if (roomRewards.size() <= 0) {
                roomRewards = null;
            }
            if (roomRewards != null) {
                RoomLevelRewardItemInfo roomLevelRewardItemInfo3 = new RoomLevelRewardItemInfo();
                roomLevelRewardItemInfo3.setItemType(1);
                roomLevelRewardItemInfo3.setName(getString(R.string.room_level_task_reward_for_room));
                arrayList.add(roomLevelRewardItemInfo3);
                arrayList.addAll(roomRewards);
            }
        }
        ((RoomLevelRewardAdapter) this.f٤٥٦١.getValue()).setNewData(arrayList);
        TextView textView = this.f٤٥٥٨.ओथऱछ(this, f٤٥٥٦[0]).title;
        RoomLevelRewardInfo roomLevelRewardInfo2 = this.f٤٥٥٩;
        textView.setText(getString(R.string.room_level_task_reward_tip, "LV" + (roomLevelRewardInfo2 != null ? Integer.valueOf(roomLevelRewardInfo2.getNextLv()) : null)));
    }
}