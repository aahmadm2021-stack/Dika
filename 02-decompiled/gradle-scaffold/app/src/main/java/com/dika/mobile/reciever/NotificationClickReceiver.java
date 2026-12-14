package com.dika.mobile.reciever;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.dika.mobile.room.RoomFrameActivity;
import com.dika.mobile.ui.RoomNotificationActivity;
import com.faceunity.wrapper.faceunity;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
public final class NotificationClickReceiver extends BroadcastReceiver {
    public final void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            if (currentRoomInfo.getRoomType() != 3) {
                currentRoomInfo = null;
            }
            if (currentRoomInfo != null) {
                if (UIUtils.isTopActivity(RoomFrameActivity.class)) {
                    LogUtil.i("NotificationClickReceiver", "isTopActivity true");
                    return;
                }
                LogUtil.i("NotificationClickReceiver", "isTopActivity false");
                int i = RoomNotificationActivity.f٦٢٤٢;
                long uid = currentRoomInfo.getUid();
                int type = currentRoomInfo.getType();
                String avatar = currentRoomInfo.getAvatar();
                Intrinsics.checkNotNullParameter(context, "context");
                Intent intent2 = new Intent(context, RoomNotificationActivity.class);
                intent2.addFlags(faceunity.FUAITYPE_HUMAN_PROCESSOR_DETECT);
                intent2.putExtra("TYPE", 1);
                intent2.putExtra("ROOM_UID", uid);
                intent2.putExtra("ROOM_TYPE", type);
                intent2.putExtra("ROOM_COVER", avatar);
                context.startActivity(intent2);
            }
        }
    }
}