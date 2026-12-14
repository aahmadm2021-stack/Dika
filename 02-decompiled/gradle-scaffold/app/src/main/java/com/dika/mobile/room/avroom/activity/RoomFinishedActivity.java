package com.dika.mobile.room.avroom.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.AbstractC٠٨٥٩;
import androidx.recyclerview.widget.C٠٨١٥;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.room.avroom.activity.RoomFinishedActivity;
import com.dika.mobile.room.avroom.adapter.video.VideoRoomClosedAdapter;
import com.dika.mobile.room.model.C١٦٢٧;
import com.dika.mobile.room.presenter.frame.RoomFramePresenter;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.erban.databinding.ActivityRoomFinishedBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.glide.रझॵऋ;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomClosedInfo;
import com.tongdaxing.xchat_core.room.attention.IRoomAttentionClient;
import com.tongdaxing.xchat_core.room.attention.IRoomAttentionCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import p١٥٥.C٣١٩٣;
import p٢١٤.InterfaceC٣٥١٨;
import यईमज.ओथऱछ;

@CreatePresenter(RoomFramePresenter.class)
@Metadata
public final class RoomFinishedActivity extends AbstractViewOnClickListenerC١٤٤٣ implements InterfaceC٣٥١٨, BaseQuickAdapter.OnItemClickListener {

    public static final /* synthetic */ int f٤٢٩٦ = 0;

    public final Object f٤٢٩٧ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٣١٩٣(17));

    public long f٤٢٩٨;

    public boolean f٤٢٩٩;

    public ActivityRoomFinishedBinding f٤٣٠٠;

    public long f٤٣٠١;

    @CoreEvent(coreClientClass = IRoomAttentionClient.class)
    public final void onAttentionRoom(boolean z) {
        this.f٤٢٩٩ = z;
        ActivityRoomFinishedBinding activityRoomFinishedBinding = this.f٤٣٠٠;
        if (activityRoomFinishedBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityRoomFinishedBinding.homePageBtn.setText(getString(z ? R.string.has_attention : R.string.live_finish_add_attention));
        ActivityRoomFinishedBinding activityRoomFinishedBinding2 = this.f٤٣٠٠;
        if (activityRoomFinishedBinding2 != null) {
            activityRoomFinishedBinding2.homePageBtn.setAlpha(z ? 0.5f : 1.0f);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityRoomFinishedBinding activityRoomFinishedBindingInflate = ActivityRoomFinishedBinding.inflate(getLayoutInflater());
        this.f٤٣٠٠ = activityRoomFinishedBindingInflate;
        setContentView(activityRoomFinishedBindingInflate.getRoot());
        Intent intent = getIntent();
        long longExtra = intent != null ? intent.getLongExtra("ROOM_UID", 0L) : 0L;
        Intent intent2 = getIntent();
        int intExtra = intent2 != null ? intent2.getIntExtra("ROOM_TYPE", 0) : 0;
        ActivityRoomFinishedBinding activityRoomFinishedBinding = this.f٤٣٠٠;
        if (activityRoomFinishedBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        NestedScrollView nestedScrollView = activityRoomFinishedBinding.liveFinishLayout;
        nestedScrollView.m١١١٩(0 - nestedScrollView.getScrollX(), 20 - nestedScrollView.getScrollY(), false);
        ActivityRoomFinishedBinding activityRoomFinishedBinding2 = this.f٤٣٠٠;
        if (activityRoomFinishedBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        RecyclerView recyclerView = activityRoomFinishedBinding2.recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(2));
        AbstractC٠٨٥٩ itemAnimator = recyclerView.getItemAnimator();
        C٠٨١٥ r6 = itemAnimator instanceof C٠٨١٥ ? (C٠٨١٥) itemAnimator : null;
        if (r6 != null) {
            r6.f٢٠٧٣ = false;
        }
        ?? r7 = this.f٤٢٩٧;
        recyclerView.setAdapter((VideoRoomClosedAdapter) r7.getValue());
        recyclerView.setFocusableInTouchMode(false);
        recyclerView.setHasFixedSize(true);
        final RoomFramePresenter roomFramePresenter = (RoomFramePresenter) getMvpPresenter();
        C١٦٢٧ r3 = roomFramePresenter.m٥٧٥١();
        HttpRequestCallBack<RoomClosedInfo> httpRequestCallBack = new HttpRequestCallBack<RoomClosedInfo>() { // from class: com.dika.mobile.room.presenter.frame.RoomFramePresenter$requestRoomGuestFinishInfo$1
            public final void onFailure(int i, String str) {
                AbstractC٠٩٨٦.m٢٩١٧(i, "onFailure code=", ", msg=", str, "RoomFramePresenter");
                InterfaceC٣٥١٨ r4 = (InterfaceC٣٥١٨) roomFramePresenter.getMvpView();
                if (r4 != null) {
                    r4.mo١٠٣١٤(null);
                }
            }

            public final void onSuccess(String str, Object obj) {
                RoomClosedInfo roomClosedInfo = (RoomClosedInfo) obj;
                InterfaceC٣٥١٨ r1 = (InterfaceC٣٥١٨) roomFramePresenter.getMvpView();
                if (r1 != null) {
                    r1.mo١٠٣١٤(roomClosedInfo);
                }
            }
        };
        Map defaultParams = r3.getDefaultParams();
        defaultParams.put("roomUid", String.valueOf(longExtra));
        defaultParams.put("roomType", String.valueOf(intExtra));
        r3.getRequest(UriProvider.getClosedInfo(), defaultParams, httpRequestCallBack);
        ((VideoRoomClosedAdapter) r7.getValue()).setOnItemClickListener(this);
        ActivityRoomFinishedBinding activityRoomFinishedBinding3 = this.f٤٣٠٠;
        if (activityRoomFinishedBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i = 0;
        activityRoomFinishedBinding3.homePageBtn.setOnClickListener(new View.OnClickListener(this) { // from class: भॻओम.इॡॵग

            public final /* synthetic */ RoomFinishedActivity f١٢٦١٢;

            {
                this.f١٢٦١٢ = this;
            }

            public final void onClick(View view) {
                RoomFinishedActivity roomFinishedActivity = this.f١٢٦١٢;
                switch (i) {
                    case 0:
                        long j = roomFinishedActivity.f٤٣٠١;
                        if (j <= 0) {
                            LogUtil.i("RoomFinishedActivity", "doAttentionRoom : " + j);
                        } else if (!roomFinishedActivity.f٤٢٩٩) {
                            IRoomAttentionCore core = CoreManager.getCore(IRoomAttentionCore.class);
                            if (core != null) {
                                core.roomAttention(roomFinishedActivity.f٤٣٠١);
                            }
                        } else {
                            IRoomAttentionCore core2 = CoreManager.getCore(IRoomAttentionCore.class);
                            if (core2 != null) {
                                core2.deleteRoomAttention(roomFinishedActivity.f٤٣٠١);
                            }
                        }
                        break;
                    case 1:
                        long j2 = roomFinishedActivity.f٤٢٩٨;
                        if (j2 > 0) {
                            ऐसधर.यॿळप(roomFinishedActivity, j2);
                        }
                        break;
                    default:
                        int i2 = RoomFinishedActivity.f٤٢٩٦;
                        roomFinishedActivity.finish();
                        break;
                }
            }
        });
        ActivityRoomFinishedBinding activityRoomFinishedBinding4 = this.f٤٣٠٠;
        if (activityRoomFinishedBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i2 = 1;
        activityRoomFinishedBinding4.openUserInfoTv.setOnClickListener(new View.OnClickListener(this) { // from class: भॻओम.इॡॵग

            public final /* synthetic */ RoomFinishedActivity f١٢٦١٢;

            {
                this.f١٢٦١٢ = this;
            }

            public final void onClick(View view) {
                RoomFinishedActivity roomFinishedActivity = this.f١٢٦١٢;
                switch (i2) {
                    case 0:
                        long j = roomFinishedActivity.f٤٣٠١;
                        if (j <= 0) {
                            LogUtil.i("RoomFinishedActivity", "doAttentionRoom : " + j);
                        } else if (!roomFinishedActivity.f٤٢٩٩) {
                            IRoomAttentionCore core = CoreManager.getCore(IRoomAttentionCore.class);
                            if (core != null) {
                                core.roomAttention(roomFinishedActivity.f٤٣٠١);
                            }
                        } else {
                            IRoomAttentionCore core2 = CoreManager.getCore(IRoomAttentionCore.class);
                            if (core2 != null) {
                                core2.deleteRoomAttention(roomFinishedActivity.f٤٣٠١);
                            }
                        }
                        break;
                    case 1:
                        long j2 = roomFinishedActivity.f٤٢٩٨;
                        if (j2 > 0) {
                            ऐसधर.यॿळप(roomFinishedActivity, j2);
                        }
                        break;
                    default:
                        int i3 = RoomFinishedActivity.f٤٢٩٦;
                        roomFinishedActivity.finish();
                        break;
                }
            }
        });
        ActivityRoomFinishedBinding activityRoomFinishedBinding5 = this.f٤٣٠٠;
        if (activityRoomFinishedBinding5 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i3 = 2;
        activityRoomFinishedBinding5.closeTv.setOnClickListener(new View.OnClickListener(this) { // from class: भॻओम.इॡॵग

            public final /* synthetic */ RoomFinishedActivity f١٢٦١٢;

            {
                this.f١٢٦١٢ = this;
            }

            public final void onClick(View view) {
                RoomFinishedActivity roomFinishedActivity = this.f١٢٦١٢;
                switch (i3) {
                    case 0:
                        long j = roomFinishedActivity.f٤٣٠١;
                        if (j <= 0) {
                            LogUtil.i("RoomFinishedActivity", "doAttentionRoom : " + j);
                        } else if (!roomFinishedActivity.f٤٢٩٩) {
                            IRoomAttentionCore core = CoreManager.getCore(IRoomAttentionCore.class);
                            if (core != null) {
                                core.roomAttention(roomFinishedActivity.f٤٣٠١);
                            }
                        } else {
                            IRoomAttentionCore core2 = CoreManager.getCore(IRoomAttentionCore.class);
                            if (core2 != null) {
                                core2.deleteRoomAttention(roomFinishedActivity.f٤٣٠١);
                            }
                        }
                        break;
                    case 1:
                        long j2 = roomFinishedActivity.f٤٢٩٨;
                        if (j2 > 0) {
                            ऐसधर.यॿळप(roomFinishedActivity, j2);
                        }
                        break;
                    default:
                        int i4 = RoomFinishedActivity.f٤٢٩٦;
                        roomFinishedActivity.finish();
                        break;
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HomeRoom homeRoom;
        List<HomeRoom> data = ((VideoRoomClosedAdapter) this.f٤٢٩٧.getValue()).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (homeRoom = (HomeRoom) data.get(i)) == null) {
            return;
        }
        ओथऱछ.छबऩआ(this, homeRoom.getUid(), homeRoom.getType(), 0, 120);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // p٢١٤.InterfaceC٣٥١٨
    public final void mo١٠٣١٤(RoomClosedInfo roomClosedInfo) {
        if (roomClosedInfo == null) {
            finish();
            return;
        }
        ActivityRoomFinishedBinding activityRoomFinishedBinding = this.f٤٣٠٠;
        if (activityRoomFinishedBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityRoomFinishedBinding.nick.setText(roomClosedInfo.getTitle());
        this.f٤٢٩٨ = roomClosedInfo.getUid();
        this.f٤٣٠١ = roomClosedInfo.getRoomId();
        ActivityRoomFinishedBinding activityRoomFinishedBinding2 = this.f٤٣٠٠;
        if (activityRoomFinishedBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        रझॵऋ.ईॽॺड(activityRoomFinishedBinding2.avatar, roomClosedInfo.getAvater(), 0, 0, 12);
        onAttentionRoom(roomClosedInfo.isAttentions());
        List recommends = roomClosedInfo.getRecommends();
        ?? r0 = this.f٤٢٩٧;
        if (recommends != null) {
            if (recommends.isEmpty()) {
                recommends = null;
            }
            if (recommends != null) {
                ActivityRoomFinishedBinding activityRoomFinishedBinding3 = this.f٤٣٠٠;
                if (activityRoomFinishedBinding3 == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                activityRoomFinishedBinding3.gMore.setVisibility(0);
                ((VideoRoomClosedAdapter) r0.getValue()).setNewData(recommends);
                return;
            }
        }
        ActivityRoomFinishedBinding activityRoomFinishedBinding4 = this.f٤٣٠٠;
        if (activityRoomFinishedBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityRoomFinishedBinding4.gMore.setVisibility(8);
        ((VideoRoomClosedAdapter) r0.getValue()).setNewData(null);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}