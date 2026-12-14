package com.dika.mobile.room.avroom.activity;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.activity.AbstractC١٤٤٢;
import com.dika.mobile.room.avroom.adapter.set.RoomSelectBackgroundAdapter;
import com.dika.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.dika.mobile.room.presenter.audio.CustomRoomBackgroundPresenter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.room.ChatSelectBackgroundInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import p٠٦٤.C٢٧٣٧;
import p١٣٦.ViewOnClickListenerC٣١٣٥;
import p١٩٣.InterfaceC٣٤٠٨;

@CreatePresenter(CustomRoomBackgroundPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: isRoomOwner
 */
public final class RoomSelectBackgroundActivity extends AbstractC١٤٤٢ implements InterfaceC٣٤٠٨ {

    public static final /* synthetic */ int f٤٣٢٢ = 0;

    public ChatSelectBackgroundInfo f٤٣٢٣;

    public final Object f٤٣٢٤ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٢٧٣٧(this, 16));

    public long f٤٣٢٥;

    public boolean f٤٣٢٦;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void back(View view) {
        getOnBackPressedDispatcher().m١٢٥();
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final boolean onBackPressedHandled() {
        ChatSelectBackgroundInfo chatSelectBackgroundInfo = this.f٤٣٢٣;
        if (chatSelectBackgroundInfo == null) {
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("SELECT_INDEX", chatSelectBackgroundInfo.id);
        intent.putExtra("SELECT_URL", chatSelectBackgroundInfo.picUrl);
        Unit unit = Unit.ओथऱछ;
        setResult(2, intent);
        return false;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ChatSelectBackgroundInfo chatSelectBackgroundInfo;
        if (m٣٩٧٤()) {
            return;
        }
        List data = ((RoomSelectBackgroundAdapter) this.f٤١٦٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (chatSelectBackgroundInfo = (ChatSelectBackgroundInfo) data.get(i)) == null) {
            return;
        }
        if (chatSelectBackgroundInfo.getItemType() != 0) {
            long j = this.f٤٣٢٥;
            Intrinsics.checkNotNullParameter(this, "context");
            Intent intent = new Intent(this, CustomRoomBackgroundActivity.class);
            intent.putExtra("ROOM_ID", j);
            startActivity(intent);
            return;
        }
        this.f٤٣٢٣ = chatSelectBackgroundInfo;
        RoomSelectBackgroundAdapter roomSelectBackgroundAdapter = (RoomSelectBackgroundAdapter) this.f٤١٦٨;
        roomSelectBackgroundAdapter.getClass();
        Intrinsics.checkNotNullParameter(chatSelectBackgroundInfo, "item");
        roomSelectBackgroundAdapter.f٤٤٠٠ = chatSelectBackgroundInfo.id;
        roomSelectBackgroundAdapter.notifyItemRangeChanged(0, roomSelectBackgroundAdapter.getData().size());
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final String mo٦٤٤٠() {
        String string = getString(R.string.room_bg);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤١() {
        ((CustomRoomBackgroundPresenter) getMvpPresenter()).m٥٦١٣(this.f٤٣٢٥, this.f٤٣٢٦);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٢() {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        this.f٤٣٢٥ = currentRoomInfo != null ? currentRoomInfo.getRoomId() : 0L;
        this.f٤٣٢٦ = AvRoomDataManager.get().isRoomOwner();
        if (this.f٤٣٢٥ <= 0) {
            finish();
            return;
        }
        TextView textViewFindViewById = findViewById(R.id.b4w);
        textViewFindViewById.setVisibility(this.f٤٣٢٦ ? 0 : 8);
        textViewFindViewById.setOnClickListener(new ViewOnClickListenerC٣١٣٥(this, 13));
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final int mo٦٤٤٣() {
        return R.layout.bg;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٤() {
        ((CustomRoomBackgroundPresenter) getMvpPresenter()).m٥٦١٣(this.f٤٣٢٥, this.f٤٣٢٦);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final AbstractC٠٧٦٨ mo٤١٨٣() {
        return new NoBugGridLayoutManager(this, 2);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٦() {
        ((RoomSelectBackgroundAdapter) this.f٤١٦٨).setOnItemClickListener(this);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final BaseQuickAdapter mo٦٤٤٧() {
        return new RoomSelectBackgroundAdapter((String) this.f٤٣٢٤.getValue());
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final boolean mo٦١٠٧() {
        return false;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}