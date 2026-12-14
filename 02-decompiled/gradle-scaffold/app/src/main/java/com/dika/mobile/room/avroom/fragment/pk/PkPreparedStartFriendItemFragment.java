package com.dika.mobile.room.avroom.fragment.pk;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.room.avroom.adapter.pk.PkItemInfoAdapter;
import com.dika.mobile.room.presenter.video.InterfaceC١٦٤٤;
import com.dika.mobile.room.presenter.video.PkViewPresenter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p٢١١.C٣٥١٠;
import p٢٣٧.C٣٦٣٧;

@CreatePresenter(PkViewPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 * Domain Role Signals: PkPreparedStartFriendItemFragment
 */
public final class PkPreparedStartFriendItemFragment extends AbstractC١٤٥٠<PkItemInfoAdapter, InterfaceC١٦٤٤, PkViewPresenter> implements InterfaceC١٦٤٤, BaseQuickAdapter.OnItemChildClickListener {

    public static final C٣٥١٠ f٤٥٦٩;

    public static final /* synthetic */ ऴइवम[] f٤٥٧٠;

    public boolean f٤٥٧١;

    public final थछबॼ f٤٥٧٢ = new थछबॼ();

    static {
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(PkPreparedStartFriendItemFragment.class, "_innerDelegate", "get_innerDelegate()Lcom/dika/mobile/room/avroom/widget/pk/OnPreparedPkStartDelegate;", 0);
        छऎएध.ओथऱछ.getClass();
        f٤٥٧٠ = new ऴइवम[]{mutablePropertyReference1Impl};
        f٤٥٦٩ = new C٣٥١٠();
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        this.f٤٥٧١ = bundle != null ? bundle.getBoolean("FRIEND_TYPE", false) : false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HomeRoom homeRoom;
        if (m٤٠٠٥()) {
            return;
        }
        List data = ((PkItemInfoAdapter) this.f٤١٨٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size() || view == null || view.getId() != R.id.b7_) {
            data = null;
        }
        if (data == null || (homeRoom = (HomeRoom) data.get(i)) == null) {
            return;
        }
        getDialogManager().ऍरछय(getString(R.string.pk_prepared_start_invite_tips, homeRoom.getNick()), false, new C٣٦٣٧(12, this, homeRoom));
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        ((PkViewPresenter) getMvpPresenter()).m٥٧٦٩(this.f٤١٨٥, this.f٤٥٧١);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٦() {
        ((PkViewPresenter) getMvpPresenter()).m٥٧٦٩(this.f٤١٨٥, this.f٤٥٧١);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        ((PkViewPresenter) getMvpPresenter()).m٥٧٦٩(this.f٤١٨٥, this.f٤٥٧١);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
        ((PkItemInfoAdapter) this.f٤١٨٨).setOnItemChildClickListener(this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        return new PkItemInfoAdapter(0);
    }
}