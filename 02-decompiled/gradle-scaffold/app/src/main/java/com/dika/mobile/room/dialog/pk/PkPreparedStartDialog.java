package com.dika.mobile.room.dialog.pk;

import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٥;
import com.dika.mobile.room.avroom.adapter.pk.PkItemInfoAdapter;
import com.dika.mobile.room.presenter.video.InterfaceC١٦٤٤;
import com.dika.mobile.room.presenter.video.PkViewPresenter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.base.षग़य़ख;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p١٣٦.ViewOnClickListenerC٣١٣٥;
import p٢١٧.C٣٥٣٠;
import p٢٣٧.C٣٦٣٧;
import p٢٦٠.C٣٧٦٥;
import p٢٦٩.InterfaceC٣٨٠٤;

@CreatePresenter(PkViewPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 * Domain Role Signals: PkPreparedStartDialog
 */
public final class PkPreparedStartDialog extends AbstractC١٤٥٥<PkItemInfoAdapter, InterfaceC١٦٤٤, PkViewPresenter> implements InterfaceC١٦٤٤ {

    public static final /* synthetic */ ऴइवम[] f٥٧١٨;

    public static final C٣٥٣٠ f٥٧١٩;

    public DrawableTextView f٥٧٢٠;

    public DrawableTextView f٥٧٢١;

    public View f٥٧٢٢;

    public AppCompatTextView f٥٧٢٣;

    public final थछबॼ f٥٧٢٤ = new थछबॼ();

    static {
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(PkPreparedStartDialog.class, "_delegate", "get_delegate()Lcom/dika/mobile/room/avroom/widget/pk/OnPreparedPkStartDelegate;", 0);
        छऎएध.ओथऱछ.getClass();
        f٥٧١٨ = new ऴइवम[]{mutablePropertyReference1Impl};
        f٥٧١٩ = new C٣٥٣٠();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
        InterfaceC٣٨٠٤ r0 = m٥٤٢٨();
        if (r0 != null) {
            r0.mo١٠٩١٣();
        }
        this.f٥٧٢٤.षग़य़ख(this, f٥٧١٨[0], (Object) null);
        super/*androidx.fragment.app.ऴइवम*/.onDismiss(dialogInterface);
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
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.b_n) {
            InterfaceC٣٨٠٤ r3 = m٥٤٢٨();
            if (r3 != null) {
                r3.mo١٠٩١٧();
            }
            dismiss();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.b7_) {
            getDialogManager().ऍरछय(getString(R.string.pk_prepared_start_invite_tips, homeRoom.getNick()), true, new C٣٦٣٧(4, this, homeRoom));
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RoomInfo roomInfo;
        if (m٤٠٥٥()) {
            return;
        }
        List data = ((PkItemInfoAdapter) this.f٤١٩٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (roomInfo = (HomeRoom) data.get(i)) == null) {
            return;
        }
        RoomInfo roomInfo2 = ((HomeRoom) roomInfo).itemType != 1 ? roomInfo : null;
        if (roomInfo2 != null) {
            ऐसधर.यॿळप(this.f٤١٩٣, roomInfo2.getUid());
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٢٩() {
        View view = this.f٥٧٢٢;
        if (view != null) {
            view.setOnClickListener(new ViewOnClickListenerC٣١٣٥(this, 29));
        }
        AppCompatTextView appCompatTextView = this.f٥٧٢٣;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new C٣٧٦٥(this, 0));
        }
        DrawableTextView drawableTextView = this.f٥٧٢٠;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new C٣٧٦٥(this, 1));
        }
        DrawableTextView drawableTextView2 = this.f٥٧٢١;
        if (drawableTextView2 != null) {
            drawableTextView2.setOnClickListener(new C٣٧٦٥(this, 2));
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
    public final void mo٥٥٣١() {
        ((PkViewPresenter) ((षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٧٦٨(this.f٤٢٠٣);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final BaseQuickAdapter mo٥٥٣٢() {
        return new PkItemInfoAdapter(0);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٤() {
        ((PkViewPresenter) ((षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٧٦٨(this.f٤٢٠٣);
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٤
    public final void mo٥٨٢٦(ArrayList arrayList) throws IllegalStateException, IllegalArgumentException {
        m٤٠٤٨(arrayList);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.dz;
    }

    public final InterfaceC٣٨٠٤ m٥٤٢٨() {
        return (InterfaceC٣٨٠٤) this.f٥٧٢٤.ओथऱछ(this, f٥٧١٨[0]);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٦() {
        ((PkViewPresenter) ((षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٧٦٨(this.f٤٢٠٣);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final boolean mo٦١٥٦() {
        return true;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٨(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f٥٧٢٢ = view.findViewById(R.id.i6);
        this.f٥٧٢٣ = view.findViewById(R.id.tv_rule);
        this.f٥٧٢٠ = view.findViewById(R.id.b9a);
        this.f٥٧٢١ = view.findViewById(R.id.b9_);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦١٥٨() {
        return 80;
    }
}