package com.dika.mobile.room.avroom.dialog.paid;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٥;
import com.dika.mobile.room.avroom.adapter.paid.PaidLiveListDetailAdapter;
import com.dika.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.dika.mobile.room.model.C١٦٢٧;
import com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣;
import com.dika.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.base.षग़य़ख;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٢٦٠.ViewOnClickListenerC٣٧٦٧;
import ऴञॡई.ओथऱछ;

@CreatePresenter(VideoRoomDetailPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Video Live Room (Camera / Stream), Host / Room Owner vs Audience, VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: PaidLiveListDetailAdapter, PaidLiveListDetailDialog
 */
public final class PaidLiveListDetailDialog extends AbstractC١٤٥٥<PaidLiveListDetailAdapter, InterfaceC١٦٤٣, VideoRoomDetailPresenter> implements InterfaceC١٦٤٣ {

    public ImageView f٤٤٩٧;

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void onDestroyView() {
        ((PaidLiveListDetailAdapter) this.f٤١٩٨).setOnItemClickListener(null);
        super.onDestroyView();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        m٤٠٥٥();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final AbstractC٠٧٦٨ mo٤٣٥٣() {
        Context context = this.f٤١٩٣;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new NoBugGridLayoutManager(context, 3);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٢٩() {
        ((PaidLiveListDetailAdapter) this.f٤١٩٨).setOnItemClickListener(this);
        ImageView imageView = this.f٤٤٩٧;
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC٣٧٦٧(this, 12));
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦١٤٥(Window window) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes != null) {
            attributes.dimAmount = 0.0f;
        }
        window.setLayout(-2, -2);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣١() throws IllegalStateException, IllegalArgumentException {
        ओथऱछ r0 = ((षग़य़ख) this).ॿशऔठ;
        ((VideoRoomDetailPresenter) r0.ओथऱछ()).f٦٠٣٤.getClass();
        RoomInfo roomInfo = C١٦٢٧.m٥٥٩٥();
        if (roomInfo == null) {
            m٤٠٤٨(null);
        } else {
            ((VideoRoomDetailPresenter) r0.ओथऱछ()).m٥٧٧٦(roomInfo, this.f٤٢٠٣);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final BaseQuickAdapter mo٥٥٣٢() {
        return new PaidLiveListDetailAdapter();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٤() throws IllegalStateException, IllegalArgumentException {
        ओथऱछ r0 = ((षग़य़ख) this).ॿशऔठ;
        ((VideoRoomDetailPresenter) r0.ओथऱछ()).f٦٠٣٤.getClass();
        RoomInfo roomInfo = C١٦٢٧.m٥٥٩٥();
        if (roomInfo == null) {
            m٤٠٤٨(null);
        } else {
            ((VideoRoomDetailPresenter) r0.ओथऱछ()).m٥٧٧٦(roomInfo, this.f٤٢٠٣);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.ds;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٦() throws IllegalStateException, IllegalArgumentException {
        ओथऱछ r0 = ((षग़य़ख) this).ॿशऔठ;
        ((VideoRoomDetailPresenter) r0.ओथऱछ()).f٦٠٣٤.getClass();
        RoomInfo roomInfo = C١٦٢٧.m٥٥٩٥();
        if (roomInfo == null) {
            m٤٠٤٨(null);
        } else {
            ((VideoRoomDetailPresenter) r0.ओथऱछ()).m٥٧٧٦(roomInfo, this.f٤٢٠٣);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٤() {
        return 0;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final boolean mo٦١٥٦() {
        return true;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٨(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f٤٤٩٧ = view.findViewById(R.id.a94);
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨٢٣(List list) throws IllegalStateException, IllegalArgumentException {
        m٤٠٤٢("", R.mipmap.icon_list_empty, list);
    }
}