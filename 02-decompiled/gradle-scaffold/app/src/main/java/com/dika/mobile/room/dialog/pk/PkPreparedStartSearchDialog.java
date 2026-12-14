package com.dika.mobile.room.dialog.pk;

import android.os.Handler;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٥;
import com.dika.mobile.room.avroom.adapter.pk.PkItemInfoAdapter;
import com.dika.mobile.room.avroom.fragment.video.C١٤٨٨;
import com.dika.mobile.room.avroom.widget.room.C١٥٧٩;
import com.dika.mobile.room.presenter.video.InterfaceC١٦٤٤;
import com.dika.mobile.room.presenter.video.PkViewPresenter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import kotlin.ॺटॸऎ;
import p٢١١.C٣٥٠٩;
import p٢٣٦.C٣٦٣٦;
import p٢٣٧.C٣٦٣٧;
import p٢٦٠.ViewOnClickListenerC٣٧٦٧;

@CreatePresenter(PkViewPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 * Domain Role Signals: PkPreparedStartSearchDialog
 */
public final class PkPreparedStartSearchDialog extends AbstractC١٤٥٥<PkItemInfoAdapter, InterfaceC١٦٤٤, PkViewPresenter> implements InterfaceC١٦٤٤ {

    public static final /* synthetic */ ऴइवम[] f٥٧٢٥;

    public static final C٣٥٠٩ f٥٧٢٦;

    public AppCompatTextView f٥٧٢٧;

    public View f٥٧٢٩;

    public AppCompatEditText f٥٧٣٠;

    public final थछबॼ f٥٧٢٨ = new थछबॼ();

    public final Object f٥٧٣١ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٣٦٣٦(5));

    static {
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(PkPreparedStartSearchDialog.class, "_delegate", "get_delegate()Lcom/dika/mobile/room/avroom/widget/pk/OnPreparedPkStartDelegate;", 0);
        छऎएध.ओथऱछ.getClass();
        f٥٧٢٥ = new ऴइवम[]{mutablePropertyReference1Impl};
        f٥٧٢٦ = new C٣٥٠٩();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void onDestroyView() {
        ((Handler) this.f٥٧٣١.getValue()).removeCallbacksAndMessages((Object) null);
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HomeRoom homeRoom;
        if (m٤٠٥٥()) {
            return;
        }
        List data = ((PkItemInfoAdapter) this.f٤١٩٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (homeRoom = (HomeRoom) data.get(i)) == null) {
            return;
        }
        getDialogManager().ऍरछय(getString(R.string.pk_prepared_start_invite_tips, homeRoom.getNick()), true, new C٣٦٣٧(5, this, homeRoom));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HomeRoom homeRoom;
        if (m٤٠٥٥()) {
            return;
        }
        List data = ((PkItemInfoAdapter) this.f٤١٩٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (homeRoom = (HomeRoom) data.get(i)) == null) {
            return;
        }
        ऐसधर.यॿळप(this.f٤١٩٣, homeRoom.getUid());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٢٩() {
        AppCompatEditText appCompatEditText = this.f٥٧٣٠;
        if (appCompatEditText != null) {
            appCompatEditText.setOnEditorActionListener(new C١٥٧٩(this, 2));
        }
        AppCompatTextView appCompatTextView = this.f٥٧٢٧;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new C١٤٨٨(this, 10));
        }
        View view = this.f٥٧٢٩;
        if (view != null) {
            view.setOnClickListener(new ViewOnClickListenerC٣٧٦٧(this, 1));
        }
        ((PkItemInfoAdapter) this.f٤١٩٨).setOnItemClickListener(this);
        ((PkItemInfoAdapter) this.f٤١٩٨).setOnItemChildClickListener(this);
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
    public final BaseQuickAdapter mo٥٥٣٢() {
        return new PkItemInfoAdapter(1);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final boolean mo٥٥٣٣() {
        return false;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final boolean mo٥٤٣٨() {
        return false;
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٤
    public final void mo٥٨٢٥(List list) throws IllegalStateException, IllegalArgumentException {
        m٤٠٤٨(list);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.e1;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final boolean mo٦١٥٦() {
        return true;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٨(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f٥٧٢٩ = view.findViewById(R.id.i6);
        this.f٥٧٣٠ = view.findViewById(R.id.a6q);
        this.f٥٧٢٧ = view.findViewById(R.id.tv_cancel);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦١٥٨() {
        return 80;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠١() {
    }
}