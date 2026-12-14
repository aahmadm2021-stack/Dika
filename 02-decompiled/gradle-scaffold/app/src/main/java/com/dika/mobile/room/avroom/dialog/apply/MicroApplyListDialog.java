package com.dika.mobile.room.avroom.dialog.apply;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.AbstractC٠٨٥٩;
import androidx.recyclerview.widget.C٠٨١٥;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤;
import com.dika.mobile.room.avroom.adapter.video.MicroApplyListAdapter;
import com.dika.mobile.room.avroom.dialog.apply.MicroApplyListDialog;
import com.dika.mobile.room.presenter.video.InterfaceC١٦٤٢;
import com.dika.mobile.room.presenter.video.MicroApplyListPresenter;
import com.hi.dhl.binding.databind.षग़य़ख;
import com.tongdaxing.erban.databinding.DialogMicroApplyListBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.room.MicroApplyInfo;
import com.tongdaxing.xchat_core.bean.room.RoomMicroApplyInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import kotlin.ॺटॸऎ;
import p١٥٥.C٣١٩٣;
import p١٩٦.C٣٤١٨;
import p٢١٧.C٣٥٣٠;
import ऴञॡई.ओथऱछ;

@CreatePresenter(MicroApplyListPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: micPosition
 */
public final class MicroApplyListDialog extends AbstractKeyEventCallbackC١٤٤٤<InterfaceC١٦٤٢, MicroApplyListPresenter> implements InterfaceC١٦٤٢, BaseQuickAdapter.OnItemChildClickListener {

    public static final C٣٥٣٠ f٤٤٠٨;

    public static final /* synthetic */ ऴइवम[] f٤٤٠٩;

    public AppCompatTextView f٤٤١٤;

    public long f٤٤١٥;

    public boolean f٤٤١٦;

    public final षग़य़ख f٤٤١٣ = new षग़य़ख(DialogMicroApplyListBinding.class, this);

    public final Object f٤٤١٢ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٣١٩٣(24));

    public long f٤٤١٠ = -1;

    public int f٤٤١١ = -1;

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(MicroApplyListDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogMicroApplyListBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٤٤٠٩ = new ऴइवम[]{propertyReference1Impl};
        f٤٤٠٨ = new C٣٥٣٠();
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final int getRootLayoutId() {
        return R.layout.f5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initiate() {
        m٤٢٣١().tvNum.setText(getString(R.string.link_to_micro_member_count, 0));
        RecyclerView recyclerView = m٤٢٣١().rvApplyList;
        AbstractC٠٨٥٩ itemAnimator = recyclerView.getItemAnimator();
        C٠٨١٥ r2 = itemAnimator instanceof C٠٨١٥ ? (C٠٨١٥) itemAnimator : null;
        if (r2 != null) {
            r2.f٢٠٧٣ = false;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(m٤٢٣٣());
        m٤٢٣٣().setEmptyView(R.layout.mh, m٤٢٣١().rvApplyList);
        this.f٤٤١٤ = m٤٢٣٣().getEmptyView().findViewById(R.id.b7y);
        m٤٢٣٤(AvRoomDataManager.get().getIsCanConnectMic());
        ((MicroApplyListPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٧٦٥();
        IMNetEaseManager.get().subscribeChatRoomEventObservable(new C٣٤١٨(this, 8), this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final void onDestroyView() {
        m٤٢٣٣().setOnItemChildClickListener(null);
        super.onDestroyView();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MicroApplyInfo microApplyInfo;
        int i2;
        int micPosition;
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        List data = m٤٢٣٣().getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (microApplyInfo = (MicroApplyInfo) data.get(i)) == null) {
            return;
        }
        int id = view.getId();
        if (id == R.id.ac3) {
            i2 = 3;
        } else if (id != R.id.b3a) {
            i2 = id != R.id.tv_reject ? -1 : 2;
        } else {
            i2 = 1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (microApplyInfo.getUid() != this.f٤٤١٠ || i2 != this.f٤٤١١ || jCurrentTimeMillis - this.f٤٤١٥ >= 500) {
            int itemType = microApplyInfo.getItemType();
            ओथऱछ r7 = ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ;
            if (itemType == 0) {
                int id2 = view.getId();
                if (id2 == R.id.b3a) {
                    FirebaseStatisticManager.onFirebaseEvent("video_room_agree_apply_mic");
                    ((MicroApplyListPresenter) r7.ओथऱछ()).m٥٧٦٣(microApplyInfo);
                } else if (id2 == R.id.tv_reject) {
                    FirebaseStatisticManager.onFirebaseEvent("video_room_reject_apply_mic");
                    ((MicroApplyListPresenter) r7.ओथऱछ()).m٥٧٦٦(microApplyInfo);
                }
            } else if (itemType == 1 && R.id.ac3 == view.getId() && (micPosition = AvRoomDataManager.get().getMicPosition(microApplyInfo.getUid())) != 999) {
                ((MicroApplyListPresenter) r7.ओथऱछ()).m٥٧٦٤(micPosition, microApplyInfo.getUid());
            }
        }
        this.f٤٤١٠ = microApplyInfo.getUid();
        this.f٤٤١١ = i2;
        this.f٤٤١٥ = jCurrentTimeMillis;
    }

    public final void onSetListener() {
        final int i = 0;
        m٤٢٣١().blankClose.setOnClickListener(new View.OnClickListener(this) { // from class: ऱॴषड.ॺटॸऎ

            public final /* synthetic */ MicroApplyListDialog f١٢٨٦٢;

            {
                this.f١٢٨٦٢ = this;
            }

            public final void onClick(View view) {
                MicroApplyListDialog microApplyListDialog = this.f١٢٨٦٢;
                switch (i) {
                    case 0:
                        C٣٥٣٠ r0 = MicroApplyListDialog.f٤٤٠٨;
                        microApplyListDialog.dismiss();
                        break;
                    default:
                        microApplyListDialog.m٤٢٣٤(!microApplyListDialog.f٤٤١٦);
                        ((MicroApplyListPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) microApplyListDialog).ॿशऔठ.ओथऱछ()).m٥٧٦٢(microApplyListDialog.f٤٤١٦);
                        break;
                }
            }
        });
        m٤٢٣٣().setOnItemChildClickListener(this);
        final int i2 = 1;
        m٤٢٣١().switchMicro.setOnClickListener(new View.OnClickListener(this) { // from class: ऱॴषड.ॺटॸऎ

            public final /* synthetic */ MicroApplyListDialog f١٢٨٦٢;

            {
                this.f١٢٨٦٢ = this;
            }

            public final void onClick(View view) {
                MicroApplyListDialog microApplyListDialog = this.f١٢٨٦٢;
                switch (i2) {
                    case 0:
                        C٣٥٣٠ r0 = MicroApplyListDialog.f٤٤٠٨;
                        microApplyListDialog.dismiss();
                        break;
                    default:
                        microApplyListDialog.m٤٢٣٤(!microApplyListDialog.f٤٤١٦);
                        ((MicroApplyListPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) microApplyListDialog).ॿशऔठ.ओथऱछ()).m٥٧٦٢(microApplyListDialog.f٤٤١٦);
                        break;
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DialogMicroApplyListBinding m٤٢٣١() {
        return this.f٤٤١٣.ओथऱछ(this, f٤٤٠٩[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٤٢٣٢(RoomMicroApplyInfo roomMicroApplyInfo) {
        IMNetEaseManager.get().getChatRoomEventObservable().onNext(new RoomEvent().setEvent(57).setRoomMicroApplyInfo(roomMicroApplyInfo));
        if (roomMicroApplyInfo == null) {
            return;
        }
        String string = getString(R.string.link_to_micro_member_count, Integer.valueOf(roomMicroApplyInfo.getTotal()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        m٤٢٣١().tvNum.setText(string);
        m٤٢٣٣().setNewData(roomMicroApplyInfo.getApplyList());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final MicroApplyListAdapter m٤٢٣٣() {
        return (MicroApplyListAdapter) this.f٤٤١٢.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٤٢٣٤(boolean z) {
        this.f٤٤١٦ = z;
        m٤٢٣١().switchMicro.setImageResource(this.f٤٤١٦ ? R.mipmap.o6 : R.mipmap.o5);
        AppCompatTextView appCompatTextView = this.f٤٤١٤;
        if (appCompatTextView != null) {
            appCompatTextView.setText(getString(this.f٤٤١٦ ? R.string.has_no_people_start_link_to_micro : R.string.can_not_link_to_micro));
        }
    }
}