package com.dika.mobile.room.dialog;

import android.content.Context;
import com.dika.mobile.base.fragment.AbstractC١٤٥١;
import com.dika.mobile.room.avroom.adapter.video.VideoRoomOnlineUserAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p٢١٢.C٣٥١٥;

public final /* synthetic */ class C١٥٩٨ implements Function0 {

    public final /* synthetic */ int f٥٨١٦;

    public final /* synthetic */ AbstractC١٤٥١ f٥٨١٧;

    public /* synthetic */ C١٥٩٨(AbstractC١٤٥١ r1, int i) {
        this.f٥٨١٦ = i;
        this.f٥٨١٧ = r1;
    }

    public final Object invoke() {
        AbstractC١٤٥١ r0 = this.f٥٨١٧;
        switch (this.f٥٨١٦) {
            case 0:
                आॻख़ऱ.ईॽॺड r1 = VideoRoomOnlineDialog.f٥٦٦٥;
                return new HandlerC١٥٩٣((VideoRoomOnlineDialog) r0);
            case 1:
                आॻख़ऱ.ईॽॺड r2 = VideoRoomOnlineDialog.f٥٦٦٥;
                VideoRoomOnlineUserAdapter videoRoomOnlineUserAdapter = new VideoRoomOnlineUserAdapter();
                VideoRoomOnlineDialog videoRoomOnlineDialog = (VideoRoomOnlineDialog) r0;
                videoRoomOnlineUserAdapter.setOnLoadMoreListener(videoRoomOnlineDialog, videoRoomOnlineDialog.f٥٦٦٧);
                videoRoomOnlineUserAdapter.setOnItemChildClickListener(videoRoomOnlineDialog);
                videoRoomOnlineUserAdapter.setOnItemClickListener(videoRoomOnlineDialog);
                videoRoomOnlineUserAdapter.setEnableLoadMore(true);
                return videoRoomOnlineUserAdapter;
            default:
                Context context = ((RoomHourRankListDialog) r0).f٤١٩٣;
                Intrinsics.checkNotNullExpressionValue(context, "mContext");
                return new C٣٥١٥(context);
        }
    }
}