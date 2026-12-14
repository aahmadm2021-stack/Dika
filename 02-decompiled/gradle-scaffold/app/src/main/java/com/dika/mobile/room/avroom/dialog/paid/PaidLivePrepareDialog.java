package com.dika.mobile.room.avroom.dialog.paid;

import com.dika.mobile.R;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٥;
import com.dika.mobile.room.avroom.adapter.paid.PaidLivePrepareAdapter;
import com.dika.mobile.room.avroom.dialog.paid.PaidLivePrepareDialog;
import com.dika.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣;
import com.dika.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.base.षग़य़ख;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p٠١٨.AbstractC٢٤٤٠;
import p٢١١.C٣٥١٠;

@CreatePresenter(VideoRoomDetailPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Host / Master
 * Detected Roles: Video Live Room (Camera / Stream), Room Master / Host Perspective, VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: PaidLivePrepareAdapter, PaidLivePrepareDialog, PaidLivePrepareDialogDelegate, paidLivePrepareAdapter, paidLivePrepareDialog
 */
public final class PaidLivePrepareDialog extends AbstractC١٤٥٥<PaidLivePrepareAdapter, InterfaceC١٦٤٣, VideoRoomDetailPresenter> implements InterfaceC١٦٤٣ {

    public static final C٣٥١٠ f٤٤٩٨;

    public static final /* synthetic */ ऴइवम[] f٤٤٩٩;

    public final थछबॼ f٤٥٠٠ = new थछबॼ();

    public ImageView f٤٥٠١;

    public DrawableTextView f٤٥٠٢;

    static {
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(PaidLivePrepareDialog.class, "_delegate", "get_delegate()Lcom/dika/mobile/room/avroom/dialog/paid/PaidLivePrepareDialogDelegate;", 0);
        छऎएध.ओथऱछ.getClass();
        f٤٤٩٩ = new ऴइवम[]{mutablePropertyReference1Impl};
        f٤٤٩٨ = new C٣٥١٠();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (m٤٠٥٥()) {
            return;
        }
        PaidLivePrepareAdapter paidLivePrepareAdapter = (PaidLivePrepareAdapter) this.f٤١٩٨;
        paidLivePrepareAdapter.f٤٣٨٦ = i;
        paidLivePrepareAdapter.notifyItemRangeChanged(0, paidLivePrepareAdapter.getItemCount());
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final AbstractC٠٧٦٨ mo٤٣٥٣() {
        Context context = this.f٤١٩٣;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new NoBugGridLayoutManager(context, 3);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٢٩() {
        ((PaidLivePrepareAdapter) this.f٤١٩٨).setOnItemClickListener(this);
        ImageView imageView = this.f٤٥٠١;
        if (imageView != null) {
            final int i = 0;
            imageView.setOnClickListener(new View.OnClickListener(this) { // from class: ॹधथऊ.ञड़ख़ॡ

                public final /* synthetic */ PaidLivePrepareDialog f١٤٣٢٠;

                {
                    this.f١٤٣٢٠ = this;
                }

                public final void onClick(View view) {
                    int i2;
                    PaidLivePrepareDialog paidLivePrepareDialog = this.f١٤٣٢٠;
                    switch (i) {
                        case 0:
                            C٣٥١٠ r0 = PaidLivePrepareDialog.f٤٤٩٨;
                            paidLivePrepareDialog.dismiss();
                            break;
                        default:
                            C٣٥١٠ r1 = PaidLivePrepareDialog.f٤٤٩٨;
                            PaidLivePrepareAdapter paidLivePrepareAdapter = (PaidLivePrepareAdapter) paidLivePrepareDialog.f٤١٩٨;
                            GiftInfo giftInfo = (AbstractC٢٤٤٠.m٨٣٤٨(paidLivePrepareAdapter.getData()) || (i2 = paidLivePrepareAdapter.f٤٣٨٦) < 0 || i2 >= paidLivePrepareAdapter.getData().size()) ? null : (GiftInfo) paidLivePrepareAdapter.getData().get(paidLivePrepareAdapter.f٤٣٨٦);
                            if (giftInfo != null) {
                                InterfaceC٤١٥٢ r2 = (InterfaceC٤١٥٢) paidLivePrepareDialog.f٤٥٠٠.ओथऱछ(paidLivePrepareDialog, PaidLivePrepareDialog.f٤٤٩٩[0]);
                                if (r2 != null) {
                                    r2.mo١١٣٠٢(giftInfo);
                                }
                            }
                            paidLivePrepareDialog.dismiss();
                            break;
                    }
                }
            });
        }
        DrawableTextView drawableTextView = this.f٤٥٠٢;
        if (drawableTextView != null) {
            final int i2 = 1;
            drawableTextView.setOnClickListener(new View.OnClickListener(this) { // from class: ॹधथऊ.ञड़ख़ॡ

                public final /* synthetic */ PaidLivePrepareDialog f١٤٣٢٠;

                {
                    this.f١٤٣٢٠ = this;
                }

                public final void onClick(View view) {
                    int i3;
                    PaidLivePrepareDialog paidLivePrepareDialog = this.f١٤٣٢٠;
                    switch (i2) {
                        case 0:
                            C٣٥١٠ r0 = PaidLivePrepareDialog.f٤٤٩٨;
                            paidLivePrepareDialog.dismiss();
                            break;
                        default:
                            C٣٥١٠ r1 = PaidLivePrepareDialog.f٤٤٩٨;
                            PaidLivePrepareAdapter paidLivePrepareAdapter = (PaidLivePrepareAdapter) paidLivePrepareDialog.f٤١٩٨;
                            GiftInfo giftInfo = (AbstractC٢٤٤٠.m٨٣٤٨(paidLivePrepareAdapter.getData()) || (i3 = paidLivePrepareAdapter.f٤٣٨٦) < 0 || i3 >= paidLivePrepareAdapter.getData().size()) ? null : (GiftInfo) paidLivePrepareAdapter.getData().get(paidLivePrepareAdapter.f٤٣٨٦);
                            if (giftInfo != null) {
                                InterfaceC٤١٥٢ r2 = (InterfaceC٤١٥٢) paidLivePrepareDialog.f٤٥٠٠.ओथऱछ(paidLivePrepareDialog, PaidLivePrepareDialog.f٤٤٩٩[0]);
                                if (r2 != null) {
                                    r2.mo١١٣٠٢(giftInfo);
                                }
                            }
                            paidLivePrepareDialog.dismiss();
                            break;
                    }
                }
            });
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
    public final void mo٥٥٣١() {
        ((VideoRoomDetailPresenter) ((षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٧٨٠();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final BaseQuickAdapter mo٥٥٣٢() {
        return new PaidLivePrepareAdapter();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final boolean mo٥٥٣٣() {
        return false;
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨٠٨(List list) throws IllegalStateException, IllegalArgumentException {
        m٤٠٤٨(list);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٤() {
        ((VideoRoomDetailPresenter) ((षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٧٨٠();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.dt;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٦() {
        ((VideoRoomDetailPresenter) ((षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٧٨٠();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final boolean mo٦١٥٦() {
        return true;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٨(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f٤٥٠١ = view.findViewById(R.id.a94);
        this.f٤٥٠٢ = view.findViewById(R.id.sn);
    }
}