package com.dika.mobile.room.avroom.fragment.level;

import com.dika.mobile.R;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.room.avroom.adapter.level.RoomLevelContributerRankAdapter;
import com.dika.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelContributionInfo;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelContributionItemInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;

@CreatePresenter(BaseRoomDetailPresenter.class)
@Metadata
public final class RoomLevelContributerRankFragment extends AbstractC١٤٥٠<RoomLevelContributerRankAdapter, InterfaceC١٦٣٢, BaseRoomDetailPresenter<InterfaceC١٦٣٢>> implements InterfaceC١٦٣٢, BaseQuickAdapter.OnItemChildClickListener {

    public static final /* synthetic */ ऴइवम[] f٤٥٣٩;

    public long f٤٥٤٠;

    public final थछबॼ f٤٥٤١ = new थछबॼ();

    public List f٤٥٤٢;

    public boolean f٤٥٤٣;

    static {
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(RoomLevelContributerRankFragment.class, "_delegate", "get_delegate()Lcom/dika/mobile/room/avroom/fragment/level/RoomLevelManagerFragmentDelegate;", 0);
        छऎएध.ओथऱछ.getClass();
        f٤٥٣٩ = new ऴइवम[]{mutablePropertyReference1Impl};
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        this.f٤٥٤٠ = bundle != null ? bundle.getLong("ROOM_LEVEL_ID", 0L) : 0L;
        this.f٤٥٤٣ = bundle != null ? bundle.getBoolean("ROOM_LEVEL_IS_CURRENT", false) : false;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) throws ClassCastException {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.eb) {
            List list = this.f٤٥٤٢;
            if ((list != null ? (RoomLevelContributionItemInfo) list.get(i) : null) != null) {
                if (this.f٤٥٤١.ओथऱछ(this, f٤٥٣٩[0]) != null) {
                    throw new ClassCastException();
                }
            }
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        ((BaseRoomDetailPresenter) getMvpPresenter()).m٥٦٧٣(this.f٤٥٤٠, this.f٤٥٤٣);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void onSetListener() {
        super.onSetListener();
        ((RoomLevelContributerRankAdapter) this.f٤١٨٨).setOnItemChildClickListener(this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final AbstractC٠٧٦٨ mo٦٤٦٤() {
        return new LinearLayoutManager();
    }

    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧٣١(RoomLevelContributionInfo roomLevelContributionInfo) {
        List rankVoList = roomLevelContributionInfo != null ? roomLevelContributionInfo.getRankVoList() : null;
        this.f٤٥٤٢ = rankVoList;
        m٤٠١٣(rankVoList);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        return new RoomLevelContributerRankAdapter();
    }
}