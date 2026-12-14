package com.dika.mobile.room.avroom.dialog.paid;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٥;
import com.dika.mobile.room.avroom.adapter.paid.PaidLiveDetailAdapter;
import com.dika.mobile.room.avroom.dialog.paid.PaidLiveDetailDialog;
import com.dika.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.dika.mobile.room.model.C١٦٢٧;
import com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣;
import com.dika.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.base.षग़य़ख;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.erban.libcommon.glide.रझॵऋ;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RoomTicketInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p٢١١.C٣٥٠٩;
import p٣٢٠.InterfaceC٤١٥١;
import ऴञॡई.ओथऱछ;

@CreatePresenter(VideoRoomDetailPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Co-Host / Slave
 * Detected Roles: Video Live Room (Camera / Stream), Room Slave / Co-Host / Audience Perspective, VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: PaidLiveDetailAdapter, PaidLiveDetailDialog, PaidLiveDetailDialogDelegate, paidLiveDetailDialog
 */
public final class PaidLiveDetailDialog extends AbstractC١٤٥٥<PaidLiveDetailAdapter, InterfaceC١٦٤٣, VideoRoomDetailPresenter> implements InterfaceC١٦٤٣ {

    public static final /* synthetic */ ऴइवम[] f٤٤٨٨;

    public static final C٣٥٠٩ f٤٤٨٩;

    public DrawableTextView f٤٤٩٠;

    public final थछबॼ f٤٤٩١ = new थछबॼ();

    public AppCompatImageView f٤٤٩٢;

    public AppCompatTextView f٤٤٩٣;

    public AppCompatTextView f٤٤٩٤;

    public RecycledImageView f٤٤٩٥;

    public AppCompatTextView f٤٤٩٦;

    static {
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(PaidLiveDetailDialog.class, "_delegate", "get_delegate()Lcom/dika/mobile/room/avroom/dialog/paid/PaidLiveDetailDialogDelegate;", 0);
        छऎएध.ओथऱछ.getClass();
        f٤٤٨٨ = new ऴइवम[]{mutablePropertyReference1Impl};
        f٤٤٨٩ = new C٣٥٠٩();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final AbstractC٠٧٦٨ mo٤٣٥٣() {
        Context context = this.f٤١٩٣;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new NoBugGridLayoutManager(context, 3);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٢٩() {
        AppCompatImageView appCompatImageView = this.f٤٤٩٢;
        if (appCompatImageView != null) {
            final int i = 0;
            appCompatImageView.setOnClickListener(new View.OnClickListener(this) { // from class: ॹधथऊ.ओथऱछ

                public final /* synthetic */ PaidLiveDetailDialog f١٤٣١٨;

                {
                    this.f١٤٣١٨ = this;
                }

                public final void onClick(View view) {
                    PaidLiveDetailDialog paidLiveDetailDialog = this.f١٤٣١٨;
                    switch (i) {
                        case 0:
                            C٣٥٠٩ r3 = PaidLiveDetailDialog.f٤٤٨٩;
                            paidLiveDetailDialog.dismiss();
                            break;
                        case 1:
                            C٣٥٠٩ r1 = PaidLiveDetailDialog.f٤٤٨٩;
                            paidLiveDetailDialog.getClass();
                            InterfaceC٤١٥١ r4 = (InterfaceC٤١٥١) paidLiveDetailDialog.f٤٤٩١.ओथऱछ(paidLiveDetailDialog, PaidLiveDetailDialog.f٤٤٨٨[0]);
                            if (r4 != null) {
                                r4.mo١١٢٩٩();
                            }
                            break;
                        default:
                            C٣٥٠٩ r2 = PaidLiveDetailDialog.f٤٤٨٩;
                            paidLiveDetailDialog.getClass();
                            InterfaceC٤١٥١ r5 = (InterfaceC٤١٥١) paidLiveDetailDialog.f٤٤٩١.ओथऱछ(paidLiveDetailDialog, PaidLiveDetailDialog.f٤٤٨٨[0]);
                            if (r5 != null) {
                                r5.mo١١٣٠٠();
                            }
                            paidLiveDetailDialog.dismiss();
                            break;
                    }
                }
            });
        }
        AppCompatTextView appCompatTextView = this.f٤٤٩٤;
        if (appCompatTextView != null) {
            final int i2 = 1;
            appCompatTextView.setOnClickListener(new View.OnClickListener(this) { // from class: ॹधथऊ.ओथऱछ

                public final /* synthetic */ PaidLiveDetailDialog f١٤٣١٨;

                {
                    this.f١٤٣١٨ = this;
                }

                public final void onClick(View view) {
                    PaidLiveDetailDialog paidLiveDetailDialog = this.f١٤٣١٨;
                    switch (i2) {
                        case 0:
                            C٣٥٠٩ r3 = PaidLiveDetailDialog.f٤٤٨٩;
                            paidLiveDetailDialog.dismiss();
                            break;
                        case 1:
                            C٣٥٠٩ r1 = PaidLiveDetailDialog.f٤٤٨٩;
                            paidLiveDetailDialog.getClass();
                            InterfaceC٤١٥١ r4 = (InterfaceC٤١٥١) paidLiveDetailDialog.f٤٤٩١.ओथऱछ(paidLiveDetailDialog, PaidLiveDetailDialog.f٤٤٨٨[0]);
                            if (r4 != null) {
                                r4.mo١١٢٩٩();
                            }
                            break;
                        default:
                            C٣٥٠٩ r2 = PaidLiveDetailDialog.f٤٤٨٩;
                            paidLiveDetailDialog.getClass();
                            InterfaceC٤١٥١ r5 = (InterfaceC٤١٥١) paidLiveDetailDialog.f٤٤٩١.ओथऱछ(paidLiveDetailDialog, PaidLiveDetailDialog.f٤٤٨٨[0]);
                            if (r5 != null) {
                                r5.mo١١٣٠٠();
                            }
                            paidLiveDetailDialog.dismiss();
                            break;
                    }
                }
            });
        }
        DrawableTextView drawableTextView = this.f٤٤٩٠;
        if (drawableTextView != null) {
            final int i3 = 2;
            drawableTextView.setOnClickListener(new View.OnClickListener(this) { // from class: ॹधथऊ.ओथऱछ

                public final /* synthetic */ PaidLiveDetailDialog f١٤٣١٨;

                {
                    this.f١٤٣١٨ = this;
                }

                public final void onClick(View view) {
                    PaidLiveDetailDialog paidLiveDetailDialog = this.f١٤٣١٨;
                    switch (i3) {
                        case 0:
                            C٣٥٠٩ r3 = PaidLiveDetailDialog.f٤٤٨٩;
                            paidLiveDetailDialog.dismiss();
                            break;
                        case 1:
                            C٣٥٠٩ r1 = PaidLiveDetailDialog.f٤٤٨٩;
                            paidLiveDetailDialog.getClass();
                            InterfaceC٤١٥١ r4 = (InterfaceC٤١٥١) paidLiveDetailDialog.f٤٤٩١.ओथऱछ(paidLiveDetailDialog, PaidLiveDetailDialog.f٤٤٨٨[0]);
                            if (r4 != null) {
                                r4.mo١١٢٩٩();
                            }
                            break;
                        default:
                            C٣٥٠٩ r2 = PaidLiveDetailDialog.f٤٤٨٩;
                            paidLiveDetailDialog.getClass();
                            InterfaceC٤١٥١ r5 = (InterfaceC٤١٥١) paidLiveDetailDialog.f٤٤٩١.ओथऱछ(paidLiveDetailDialog, PaidLiveDetailDialog.f٤٤٨٨[0]);
                            if (r5 != null) {
                                r5.mo١١٣٠٠();
                            }
                            paidLiveDetailDialog.dismiss();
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
    public final void mo٥٥٣١() throws IllegalStateException, IllegalArgumentException {
        ओथऱछ r0 = ((षग़य़ख) this).ॿशऔठ;
        ((VideoRoomDetailPresenter) r0.ओथऱछ()).f٦٠٣٤.getClass();
        RoomInfo roomInfo = C١٦٢٧.m٥٥٩٥();
        if (roomInfo == null) {
            m٤٠٤٨(null);
        } else {
            ((VideoRoomDetailPresenter) r0.ओथऱछ()).m٥٧٨٦(roomInfo);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final BaseQuickAdapter mo٥٥٣٢() {
        return new PaidLiveDetailAdapter();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final boolean mo٥٥٣٣() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨٠٩(RoomTicketInfo roomTicketInfo) throws IllegalStateException, IllegalArgumentException {
        if (roomTicketInfo != null) {
            GiftInfo gift = roomTicketInfo.getGift();
            if (gift != null) {
                रझॵऋ.ॺटॸऎ(this.f٤٤٩٥, gift.getGiftUrl());
                AppCompatTextView appCompatTextView = this.f٤٤٩٦;
                if (appCompatTextView != null) {
                    appCompatTextView.setText(this.f٤١٩٣.getResources().getString(R.string.fee_room_coins, new Object[]{String.valueOf(gift.getGoldPrice())}));
                }
            }
            InterfaceC٤١٥١ r0 = (InterfaceC٤١٥١) this.f٤٤٩١.ओथऱछ(this, f٤٤٨٨[0]);
            if (r0 != null) {
                r0.mo١١٣٠١(roomTicketInfo.getTotalCount());
            }
            AppCompatTextView appCompatTextView2 = this.f٤٤٩٣;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setText(getString(R.string.room_tickets_total, Integer.valueOf(roomTicketInfo.getTotalCount())));
            }
        }
        m٤٠٤٢("", R.mipmap.icon_list_empty, roomTicketInfo != null ? roomTicketInfo.getRecords() : null);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٤() throws IllegalStateException, IllegalArgumentException {
        ओथऱछ r0 = ((षग़य़ख) this).ॿशऔठ;
        ((VideoRoomDetailPresenter) r0.ओथऱछ()).f٦٠٣٤.getClass();
        RoomInfo roomInfo = C١٦٢٧.m٥٥٩٥();
        if (roomInfo == null) {
            m٤٠٤٨(null);
        } else {
            ((VideoRoomDetailPresenter) r0.ओथऱछ()).m٥٧٨٦(roomInfo);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.dr;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٦() throws IllegalStateException, IllegalArgumentException {
        ओथऱछ r0 = ((षग़य़ख) this).ॿशऔठ;
        ((VideoRoomDetailPresenter) r0.ओथऱछ()).f٦٠٣٤.getClass();
        RoomInfo roomInfo = C١٦٢٧.m٥٥٩٥();
        if (roomInfo == null) {
            m٤٠٤٨(null);
        } else {
            ((VideoRoomDetailPresenter) r0.ओथऱछ()).m٥٧٨٦(roomInfo);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final boolean mo٦١٥٦() {
        return false;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٨(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f٤٤٩٢ = view.findViewById(R.id.a94);
        this.f٤٤٩٤ = view.findViewById(R.id.bcb);
        this.f٤٤٩٠ = view.findViewById(R.id.sn);
        this.f٤٤٩٥ = view.findViewById(R.id.a_1);
        view.findViewById(R.id.b6f);
        this.f٤٤٩٦ = view.findViewById(R.id.b6k);
        this.f٤٤٩٣ = view.findViewById(R.id.b96);
    }
}