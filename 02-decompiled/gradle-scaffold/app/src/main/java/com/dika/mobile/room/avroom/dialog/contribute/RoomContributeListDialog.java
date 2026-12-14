package com.dika.mobile.room.avroom.dialog.contribute;

import com.dika.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٥;
import com.dika.mobile.room.avroom.adapter.multi.RoomContributeRankListAdapter;
import com.dika.mobile.room.presenter.video.InterfaceC١٦٤٤;
import com.dika.mobile.room.presenter.video.PkViewPresenter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.base.षग़य़ख;
import com.tongdaxing.xchat_core.bean.rank.RankItemInfo;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٢٦٠.ViewOnClickListenerC٣٧٦٧;
import यईमज.ओथऱछ;

@CreatePresenter(PkViewPresenter.class)
@Metadata
public final class RoomContributeListDialog extends AbstractC١٤٥٥<RoomContributeRankListAdapter, InterfaceC١٦٤٤, PkViewPresenter> implements InterfaceC١٦٤٤ {

    public boolean f٤٤٤١;

    public View f٤٤٤٢;

    public String f٤٤٤٣ = "";

    public String f٤٤٤٤ = "";

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RankItemInfo rankItemInfo;
        List<RankItemInfo> data = ((RoomContributeRankListAdapter) this.f٤١٩٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (rankItemInfo = (RankItemInfo) data.get(i)) == null) {
            return;
        }
        if (!rankItemInfo.isRoomOpenFlag()) {
            ऐसधर.यॿळप(this.f٤١٩٣, rankItemInfo.getUid());
            return;
        }
        Context context = this.f٤١٩٣;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        ओथऱछ.छबऩआ(context, rankItemInfo.getUid(), rankItemInfo.getLivingRoomType(), 0, 120);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٢٩() {
        View view = this.f٤٤٤٢;
        if (view == null) {
            Intrinsics.थछबॼ("blankClose");
            throw null;
        }
        view.setOnClickListener(new ViewOnClickListenerC٣٧٦٧(this, 6));
        ((RoomContributeRankListAdapter) this.f٤١٩٨).setOnItemClickListener(this);
        ((RoomContributeRankListAdapter) this.f٤١٩٨).setOnItemChildClickListener(this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦١٤٥(Window window) {
        super.mo٦١٤٥(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes != null) {
            attributes.dimAmount = 0.0f;
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣١() {
        ((PkViewPresenter) ((षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٧٦٧(this.f٤٢٠٣, this.f٤٤٤٣, this.f٤٤٤٤, this.f٤٤٤١);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final BaseQuickAdapter mo٥٥٣٢() {
        return new RoomContributeRankListAdapter();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٤() {
        ((PkViewPresenter) ((षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٧٦٧(this.f٤٢٠٣, this.f٤٤٤٣, this.f٤٤٤٤, this.f٤٤٤١);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.e9;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٦() {
        ((PkViewPresenter) ((षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٧٦٧(this.f٤٢٠٣, this.f٤٤٤٣, this.f٤٤٤٤, this.f٤٤٤١);
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٤
    public final void mo٥٨٢٧(List list) throws IllegalStateException, IllegalArgumentException {
        m٤٠٤٨(list);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٥(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "arguments");
        this.f٤٤٤١ = bundle.getBoolean("IS_MULTI", false);
        this.f٤٤٤٤ = bundle.getString("QUERY_UID", "");
        this.f٤٤٤٣ = bundle.getString("ROOM_ID", "");
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final boolean mo٦١٥٦() {
        return true;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٨(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f٤٤٤٢ = view.findViewById(R.id.i6);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦١٥٨() {
        return 80;
    }
}