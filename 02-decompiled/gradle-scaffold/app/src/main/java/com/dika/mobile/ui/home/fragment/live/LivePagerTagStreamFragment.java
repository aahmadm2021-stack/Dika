package com.dika.mobile.ui.home.fragment.live;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import androidx.recyclerview.widget.C٠٧٧١;
import com.bumptech.glide.InterfaceC١٤٣٣;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.presenter.home.HomePresenter;
import com.dika.mobile.presenter.home.IHomeView;
import com.dika.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.dika.mobile.ui.home.adpater.LiveStreamByTagAdapter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.glide.रझॵऋ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٠١٨.AbstractC٢٤٤٠;
import p٣٤٣.C٤٢٥٤;
import यईमज.ओथऱछ;

@CreatePresenter(HomePresenter.class)
@Metadata
public final class LivePagerTagStreamFragment extends AbstractC١٤٥٠<LiveStreamByTagAdapter, IHomeView, HomePresenter> implements IHomeView, BaseQuickAdapter.OnItemClickListener {

    public int f٦٣٣٦;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.presenter.home.IHomeView
    public final void onGetTagVideoRoomListResult(List list) {
        m٤٠١٥(getString(R.string.has_no_room), 0, list);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        this.f٦٣٣٦ = bundle != null ? bundle.getInt("TAG_ID", 0) : 0;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HomeRoom homeRoom;
        String str;
        if (m٤٠٠٥() || (homeRoom = (HomeRoom) ((LiveStreamByTagAdapter) this.f٤١٨٨).getData().get(i)) == null) {
            return;
        }
        int i2 = this.f٦٣٣٦;
        if (i2 == 10) {
            str = "click_stream_access_room";
        } else if (i2 == 13) {
            str = "click_new_access_room";
        } else if (i2 != 20) {
            str = i2 != 22 ? "" : "click_party_access_room";
        } else {
            str = "click_game_access_room";
        }
        if (str.length() > 0) {
            FirebaseStatisticManager.onFirebaseEvent(str);
        }
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        ओथऱछ.छबऩआ(context, homeRoom.getUid(), homeRoom.getType(), homeRoom.getGameType(), 96);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        ((HomePresenter) getMvpPresenter()).getTagVideoRoomList(this.f٦٣٣٦, this.f٤١٨٥);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٥() {
        int i = AbstractC٢٤٤٠.m٨٣٣٩(this.mContext, 16.0f);
        this.f٤١٩٠.setPadding(i, 0, i, 0);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٦() {
        ((HomePresenter) getMvpPresenter()).getTagVideoRoomList(this.f٦٣٣٦, this.f٤١٨٥);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        ((HomePresenter) getMvpPresenter()).getTagVideoRoomList(this.f٦٣٣٦, this.f٤١٨٥);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final AbstractC٠٧٦٨ mo٦٤٦٤() {
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new NoBugGridLayoutManager(context, 2);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
        this.f٤١٩٠.addOnScrollListener(new C٠٧٧١(रझॵऋ.ॻड़इर(this), (InterfaceC١٤٣٣) this.f٤١٨٨, new C٤٢٥٤()));
        ((LiveStreamByTagAdapter) this.f٤١٨٨).setOnItemClickListener(this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        return new LiveStreamByTagAdapter();
    }
}