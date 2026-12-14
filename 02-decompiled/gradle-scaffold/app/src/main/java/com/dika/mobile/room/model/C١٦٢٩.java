package com.dika.mobile.room.model;

import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.model.BaseMvpModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

public final class C١٦٢٩ extends BaseMvpModel {
    public final void m٥٦٠٣(HttpRequestCallBack httpRequestCallBack) {
        Intrinsics.checkNotNullParameter(httpRequestCallBack, "callBack");
        Map defaultParams = getDefaultParams();
        Intrinsics.ञड़ख़ॡ(defaultParams);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        defaultParams.put("roomId", String.valueOf(roomInfo != null ? Long.valueOf(roomInfo.getRoomId()) : null));
        getRequest(UriProvider.getRoomMovieList(), defaultParams, httpRequestCallBack);
    }

    public final void m٥٦٠٤(int i, long j, int i2, HttpRequestCallBack httpRequestCallBack) {
        Intrinsics.checkNotNullParameter(httpRequestCallBack, "callBack");
        Map defaultParams = getDefaultParams();
        Intrinsics.ञड़ख़ॡ(defaultParams);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        defaultParams.put("roomId", String.valueOf(roomInfo != null ? Long.valueOf(roomInfo.getRoomId()) : null));
        defaultParams.put("type", String.valueOf(i));
        defaultParams.put("id", String.valueOf(j));
        if (i == 3) {
            defaultParams.put("totalPlayTime", String.valueOf(i2));
        }
        postRequest(UriProvider.processRoomMovie(), defaultParams, httpRequestCallBack);
    }
}