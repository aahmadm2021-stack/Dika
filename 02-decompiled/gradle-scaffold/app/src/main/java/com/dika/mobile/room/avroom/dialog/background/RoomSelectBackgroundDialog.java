package com.dika.mobile.room.avroom.dialog.background;

import com.dika.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٥;
import com.dika.mobile.room.avroom.activity.CustomRoomBackgroundActivity;
import com.dika.mobile.room.avroom.adapter.set.RoomSelectBackgroundAdapter;
import com.dika.mobile.room.avroom.dialog.background.RoomSelectBackgroundDialog;
import com.dika.mobile.room.avroom.fragment.prepare.LivePreviewFragment;
import com.dika.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.dika.mobile.room.presenter.audio.CustomRoomBackgroundPresenter;
import com.google.android.material.internal.C٢٢٥٨;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.base.षग़य़ख;
import com.tongdaxing.xchat_core.bean.room.ChatSelectBackgroundInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p١٩٣.InterfaceC٣٤٠٨;

@CreatePresenter(CustomRoomBackgroundPresenter.class)
@Metadata
public final class RoomSelectBackgroundDialog extends AbstractC١٤٥٥<RoomSelectBackgroundAdapter, InterfaceC٣٤٠٨, CustomRoomBackgroundPresenter> implements InterfaceC٣٤٠٨ {

    public ChatSelectBackgroundInfo f٤٤٣٢;

    public TextView f٤٤٣٣;

    public long f٤٤٣٤;

    public View f٤٤٣٥;

    public String f٤٤٣٦ = "0";

    public C٢٢٥٨ f٤٤٣٧;

    public DrawableTextView f٤٤٣٨;

    public ImageView f٤٤٣٩;

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ChatSelectBackgroundInfo chatSelectBackgroundInfo;
        if (m٤٠٥٥()) {
            return;
        }
        List data = ((RoomSelectBackgroundAdapter) this.f٤١٩٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (chatSelectBackgroundInfo = (ChatSelectBackgroundInfo) data.get(i)) == null) {
            return;
        }
        if (chatSelectBackgroundInfo.getItemType() == 0) {
            this.f٤٤٣٢ = chatSelectBackgroundInfo;
            RoomSelectBackgroundAdapter roomSelectBackgroundAdapter = (RoomSelectBackgroundAdapter) this.f٤١٩٨;
            roomSelectBackgroundAdapter.getClass();
            Intrinsics.checkNotNullParameter(chatSelectBackgroundInfo, "item");
            roomSelectBackgroundAdapter.f٤٤٠٠ = chatSelectBackgroundInfo.id;
            roomSelectBackgroundAdapter.notifyItemRangeChanged(0, roomSelectBackgroundAdapter.getData().size());
            return;
        }
        int i2 = CustomRoomBackgroundActivity.f٤٢٨٧;
        Context context = this.f٤١٩٣;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        long j = this.f٤٤٣٤;
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, CustomRoomBackgroundActivity.class);
        intent.putExtra("ROOM_ID", j);
        context.startActivity(intent);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final AbstractC٠٧٦٨ mo٤٣٥٣() {
        Context context = this.f٤١٩٣;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new NoBugGridLayoutManager(context, 3);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٢٩() {
        ((RoomSelectBackgroundAdapter) this.f٤١٩٨).setOnItemClickListener(this);
        ((RoomSelectBackgroundAdapter) this.f٤١٩٨).setOnItemChildClickListener(this);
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
        ((CustomRoomBackgroundPresenter) ((षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٦١٣(this.f٤٤٣٤, true);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final BaseQuickAdapter mo٥٥٣٢() {
        return new RoomSelectBackgroundAdapter(this.f٤٤٣٦);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٤() {
        ((CustomRoomBackgroundPresenter) ((षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٦١٣(this.f٤٤٣٤, true);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.fj;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٣(View view, Bundle bundle) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo٦٣٠٣(view, bundle);
        this.f٤٤٣٣ = view.findViewById(R.id.b4w);
        this.f٤٤٣٨ = view.findViewById(R.id.b_m);
        this.f٤٤٣٩ = view.findViewById(R.id.a94);
        this.f٤٤٣٥ = view.findViewById(R.id.i6);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٦() {
        ((CustomRoomBackgroundPresenter) ((षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٦١٣(this.f٤٤٣٤, true);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٥(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "arguments");
        this.f٤٤٣٤ = bundle.getLong("roomId", 0L);
        this.f٤٤٣٦ = bundle.getString("BACK_PIC_INDEX", "0");
        if (this.f٤٤٣٤ <= 0) {
            dismiss();
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٧() {
        super.mo٦٣٠٧();
        TextView textView = this.f٤٤٣٣;
        if (textView == null) {
            Intrinsics.थछबॼ("tvCustom");
            throw null;
        }
        final int i = 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: छदचऑ.ॺलऎऑ

            public final /* synthetic */ RoomSelectBackgroundDialog f١١٤١٦;

            {
                this.f١١٤١٦ = this;
            }

            public final void onClick(View view) {
                C٢٢٥٨ r1;
                RoomSelectBackgroundDialog roomSelectBackgroundDialog = this.f١١٤١٦;
                switch (i) {
                    case 0:
                        int i2 = CustomRoomBackgroundActivity.f٤٢٨٧;
                        Context context = roomSelectBackgroundDialog.f٤١٩٣;
                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                        long j = roomSelectBackgroundDialog.f٤٤٣٤;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intent intent = new Intent(context, CustomRoomBackgroundActivity.class);
                        intent.putExtra("ROOM_ID", j);
                        context.startActivity(intent);
                        break;
                    case 1:
                        ChatSelectBackgroundInfo chatSelectBackgroundInfo = roomSelectBackgroundDialog.f٤٤٣٢;
                        if (chatSelectBackgroundInfo != null && (r1 = roomSelectBackgroundDialog.f٤٤٣٧) != null) {
                            String str = chatSelectBackgroundInfo.id;
                            Intrinsics.checkNotNullExpressionValue(str, "id");
                            String str2 = chatSelectBackgroundInfo.picUrl;
                            Intrinsics.checkNotNullExpressionValue(str2, "picUrl");
                            Intrinsics.checkNotNullParameter(str, "id");
                            Intrinsics.checkNotNullParameter(str2, "picUrl");
                            LivePreviewFragment livePreviewFragment = (LivePreviewFragment) r1.f٨٧٦١;
                            livePreviewFragment.f٤٥٩٨ = str;
                            livePreviewFragment.f٤٦٠١ = str2;
                            livePreviewFragment.m٤٤٨٣();
                        }
                        roomSelectBackgroundDialog.dismiss();
                        break;
                    case 2:
                        roomSelectBackgroundDialog.dismiss();
                        break;
                    default:
                        roomSelectBackgroundDialog.dismiss();
                        break;
                }
            }
        });
        DrawableTextView drawableTextView = this.f٤٤٣٨;
        if (drawableTextView == null) {
            Intrinsics.थछबॼ("tvSave");
            throw null;
        }
        final int i2 = 1;
        drawableTextView.setOnClickListener(new View.OnClickListener(this) { // from class: छदचऑ.ॺलऎऑ

            public final /* synthetic */ RoomSelectBackgroundDialog f١١٤١٦;

            {
                this.f١١٤١٦ = this;
            }

            public final void onClick(View view) {
                C٢٢٥٨ r1;
                RoomSelectBackgroundDialog roomSelectBackgroundDialog = this.f١١٤١٦;
                switch (i2) {
                    case 0:
                        int i3 = CustomRoomBackgroundActivity.f٤٢٨٧;
                        Context context = roomSelectBackgroundDialog.f٤١٩٣;
                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                        long j = roomSelectBackgroundDialog.f٤٤٣٤;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intent intent = new Intent(context, CustomRoomBackgroundActivity.class);
                        intent.putExtra("ROOM_ID", j);
                        context.startActivity(intent);
                        break;
                    case 1:
                        ChatSelectBackgroundInfo chatSelectBackgroundInfo = roomSelectBackgroundDialog.f٤٤٣٢;
                        if (chatSelectBackgroundInfo != null && (r1 = roomSelectBackgroundDialog.f٤٤٣٧) != null) {
                            String str = chatSelectBackgroundInfo.id;
                            Intrinsics.checkNotNullExpressionValue(str, "id");
                            String str2 = chatSelectBackgroundInfo.picUrl;
                            Intrinsics.checkNotNullExpressionValue(str2, "picUrl");
                            Intrinsics.checkNotNullParameter(str, "id");
                            Intrinsics.checkNotNullParameter(str2, "picUrl");
                            LivePreviewFragment livePreviewFragment = (LivePreviewFragment) r1.f٨٧٦١;
                            livePreviewFragment.f٤٥٩٨ = str;
                            livePreviewFragment.f٤٦٠١ = str2;
                            livePreviewFragment.m٤٤٨٣();
                        }
                        roomSelectBackgroundDialog.dismiss();
                        break;
                    case 2:
                        roomSelectBackgroundDialog.dismiss();
                        break;
                    default:
                        roomSelectBackgroundDialog.dismiss();
                        break;
                }
            }
        });
        ImageView imageView = this.f٤٤٣٩;
        if (imageView == null) {
            Intrinsics.थछबॼ("ivClose");
            throw null;
        }
        final int i3 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: छदचऑ.ॺलऎऑ

            public final /* synthetic */ RoomSelectBackgroundDialog f١١٤١٦;

            {
                this.f١١٤١٦ = this;
            }

            public final void onClick(View view) {
                C٢٢٥٨ r1;
                RoomSelectBackgroundDialog roomSelectBackgroundDialog = this.f١١٤١٦;
                switch (i3) {
                    case 0:
                        int i4 = CustomRoomBackgroundActivity.f٤٢٨٧;
                        Context context = roomSelectBackgroundDialog.f٤١٩٣;
                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                        long j = roomSelectBackgroundDialog.f٤٤٣٤;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intent intent = new Intent(context, CustomRoomBackgroundActivity.class);
                        intent.putExtra("ROOM_ID", j);
                        context.startActivity(intent);
                        break;
                    case 1:
                        ChatSelectBackgroundInfo chatSelectBackgroundInfo = roomSelectBackgroundDialog.f٤٤٣٢;
                        if (chatSelectBackgroundInfo != null && (r1 = roomSelectBackgroundDialog.f٤٤٣٧) != null) {
                            String str = chatSelectBackgroundInfo.id;
                            Intrinsics.checkNotNullExpressionValue(str, "id");
                            String str2 = chatSelectBackgroundInfo.picUrl;
                            Intrinsics.checkNotNullExpressionValue(str2, "picUrl");
                            Intrinsics.checkNotNullParameter(str, "id");
                            Intrinsics.checkNotNullParameter(str2, "picUrl");
                            LivePreviewFragment livePreviewFragment = (LivePreviewFragment) r1.f٨٧٦١;
                            livePreviewFragment.f٤٥٩٨ = str;
                            livePreviewFragment.f٤٦٠١ = str2;
                            livePreviewFragment.m٤٤٨٣();
                        }
                        roomSelectBackgroundDialog.dismiss();
                        break;
                    case 2:
                        roomSelectBackgroundDialog.dismiss();
                        break;
                    default:
                        roomSelectBackgroundDialog.dismiss();
                        break;
                }
            }
        });
        View view = this.f٤٤٣٥;
        if (view == null) {
            Intrinsics.थछबॼ("blankClose");
            throw null;
        }
        final int i4 = 3;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: छदचऑ.ॺलऎऑ

            public final /* synthetic */ RoomSelectBackgroundDialog f١١٤١٦;

            {
                this.f١١٤١٦ = this;
            }

            public final void onClick(View view2) {
                C٢٢٥٨ r1;
                RoomSelectBackgroundDialog roomSelectBackgroundDialog = this.f١١٤١٦;
                switch (i4) {
                    case 0:
                        int i5 = CustomRoomBackgroundActivity.f٤٢٨٧;
                        Context context = roomSelectBackgroundDialog.f٤١٩٣;
                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                        long j = roomSelectBackgroundDialog.f٤٤٣٤;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intent intent = new Intent(context, CustomRoomBackgroundActivity.class);
                        intent.putExtra("ROOM_ID", j);
                        context.startActivity(intent);
                        break;
                    case 1:
                        ChatSelectBackgroundInfo chatSelectBackgroundInfo = roomSelectBackgroundDialog.f٤٤٣٢;
                        if (chatSelectBackgroundInfo != null && (r1 = roomSelectBackgroundDialog.f٤٤٣٧) != null) {
                            String str = chatSelectBackgroundInfo.id;
                            Intrinsics.checkNotNullExpressionValue(str, "id");
                            String str2 = chatSelectBackgroundInfo.picUrl;
                            Intrinsics.checkNotNullExpressionValue(str2, "picUrl");
                            Intrinsics.checkNotNullParameter(str, "id");
                            Intrinsics.checkNotNullParameter(str2, "picUrl");
                            LivePreviewFragment livePreviewFragment = (LivePreviewFragment) r1.f٨٧٦١;
                            livePreviewFragment.f٤٥٩٨ = str;
                            livePreviewFragment.f٤٦٠١ = str2;
                            livePreviewFragment.m٤٤٨٣();
                        }
                        roomSelectBackgroundDialog.dismiss();
                        break;
                    case 2:
                        roomSelectBackgroundDialog.dismiss();
                        break;
                    default:
                        roomSelectBackgroundDialog.dismiss();
                        break;
                }
            }
        });
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final boolean mo٦١٥٦() {
        return true;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦١٥٨() {
        return 80;
    }
}