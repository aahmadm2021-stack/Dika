package com.dika.mobile.room.model;

import android.util.ArrayMap;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.gift.GiftReceiveInfo;
import com.tongdaxing.xchat_core.bean.gift.IGiftCore;
import com.tongdaxing.xchat_core.bean.gift.IGiftCoreClient;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.manager.config.AudienceConfigManager;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.model.BaseMvpModel;
import com.tongdaxing.xchat_core.pay.IPayCore;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p٠١٨.AbstractC٢٤٤٠;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Other-User / Visitor Perspective
 * Detected Roles: Other User / Visitor View
 * Other-User / Visitor Signals: targetUid, sendGiftV4
 */

public final class C١٦٢٧ extends BaseMvpModel {
    public static RoomInfo m٥٥٩٥() {
        return AvRoomDataManager.get().getRoomInfo();
    }

    public final void m٥٥٩٦(int i, int i2, HttpRequestCallBack httpRequestCallBack) {
        RoomInfo roomInfo = m٥٥٩٥();
        if (roomInfo == null) {
            return;
        }
        Map defaultParams = getDefaultParams();
        defaultParams.put("pageNum", String.valueOf(i));
        defaultParams.put("pageSize", String.valueOf(i2));
        defaultParams.put("roomId", String.valueOf(roomInfo.getRoomId()));
        defaultParams.put("roomType", String.valueOf(roomInfo.getType()));
        getRequest(UriProvider.getMultiConnectMicroApplyList(), defaultParams, httpRequestCallBack);
    }

    public final void m٥٥٩٧(RoomInfo roomInfo, int i, int i2, HttpRequestCallBack httpRequestCallBack) {
        Map defaultParams = getDefaultParams();
        defaultParams.put("pageNum", String.valueOf(i));
        defaultParams.put("pageSize", String.valueOf(i2));
        defaultParams.put("roomUid", String.valueOf(roomInfo.getUid()));
        defaultParams.put("roomType", String.valueOf(roomInfo.getType()));
        defaultParams.put("roomId", String.valueOf(roomInfo.getRoomId()));
        getRequest(UriProvider.feeRoomEnterRecord(), defaultParams, httpRequestCallBack);
    }

    public final void m٥٥٩٨(int i, long j, int i2, HttpRequestCallBack httpRequestCallBack) {
        ArrayMap defaultParam = CommonParamUtil.getDefaultParam();
        defaultParam.put("reportType", i2 + "");
        defaultParam.put("type", i + "");
        UserInfo cacheLoginUserInfo = CoreManager.getCore(IUserCore.class).getCacheLoginUserInfo();
        defaultParam.put("phoneNo", cacheLoginUserInfo != null ? cacheLoginUserInfo.getPhone() : "");
        defaultParam.put("reportUid", ((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid() + "");
        defaultParam.put("ticket", String.valueOf(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid()));
        defaultParam.put("uid", String.valueOf(j));
        postRequest(UriProvider.reportUserUrl(), defaultParam, httpRequestCallBack);
    }

    public final void m٥٥٩٩(long j, HttpRequestCallBack httpRequestCallBack) {
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        if (roomInfo == null) {
            return;
        }
        Map defaultParams = getDefaultParams();
        defaultParams.put("roomId", String.valueOf(roomInfo.getRoomId()));
        defaultParams.put("targetUid", String.valueOf(j));
        postRequest(UriProvider.postHangOutConnectMic(), defaultParams, httpRequestCallBack);
    }

    public final void m٥٦٠٠(int i, long j, List list, final int i2, long j2, long j3, long j4, boolean z, final ॺएतय.ओथऱछ r20) {
        String str;
        String strSendWholeGiftV4;
        RoomInfo roomInfo = m٥٥٩٥();
        if (roomInfo == null || (j <= 0 && AbstractC٢٤٤٠.m٨٣٤٨(list) && !z)) {
            r20.onFail(-1, BasicConfig.appContext.getString(R.string.send_gift_error));
            return;
        }
        Map defaultParams = getDefaultParams();
        defaultParams.put("giftId", String.valueOf(i));
        defaultParams.put("roomUid", String.valueOf(roomInfo.getUid()));
        defaultParams.put("roomId", String.valueOf(roomInfo.getRoomId()));
        defaultParams.put("giftNum", String.valueOf(i2));
        defaultParams.put("roomType", String.valueOf(roomInfo.getType()));
        if (j == roomInfo.getUid()) {
            str = "1";
        } else {
            str = AvRoomDataManager.get().isOnMic(j) ? "3" : "2";
        }
        if (z) {
            strSendWholeGiftV4 = UriProvider.sendWholeGiftV4();
            defaultParams.put("targetUids", "");
            defaultParams.put("toAll", String.valueOf(z));
        } else if (!AbstractC٢٤٤٠.m٨٣٤٧(list)) {
            String strSendGiftV4 = UriProvider.sendGiftV4();
            defaultParams.put("targetUid", String.valueOf(j));
            defaultParams.put("type", str);
            strSendWholeGiftV4 = strSendGiftV4;
        } else if (list.size() == 1) {
            String strSendGiftV5 = UriProvider.sendGiftV4();
            defaultParams.put("targetUid", String.valueOf(((Long) list.get(0)).longValue()));
            defaultParams.put("type", str);
            strSendWholeGiftV4 = strSendGiftV5;
        } else {
            strSendWholeGiftV4 = UriProvider.sendWholeGiftV4();
            StringBuilder sb = new StringBuilder();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                sb.append((Long) it.next());
                sb.append(",");
            }
            sb.deleteCharAt(sb.length() - 1);
            defaultParams.put("targetUids", sb.toString());
            defaultParams.put("toAll", String.valueOf(z));
        }
        defaultParams.put("comboId", String.valueOf(j2));
        defaultParams.put("comboCount", String.valueOf(j3));
        defaultParams.put("comboFrequencyCount", String.valueOf(j4));
        postRequest(strSendWholeGiftV4, defaultParams, new HttpRequestCallBack<GiftReceiveInfo>() { // from class: com.dika.mobile.room.model.RoomModel$2
            public final void onFailure(int i3, String str2) {
                AbstractC٠٩٨٦.m٢٩١٧(i3, "onFailure code=", ", msg=", str2, "RoomModel");
                ॺएतय.ओथऱछ r0 = r20;
                if (r0 != null) {
                    r0.onFail(i3, str2);
                }
            }

            public final void onSuccess(String str2, Object obj) {
                GiftReceiveInfo giftReceiveInfo = (GiftReceiveInfo) obj;
                giftReceiveInfo.setApiRequest(true);
                giftReceiveInfo.setRelatedToMe();
                if (AvRoomDataManager.get().isNotClearScreen() && AudienceConfigManager.interceptGiftAnnouncementBySuperGift(giftReceiveInfo)) {
                    if (giftReceiveInfo.getTargetUids() == null || giftReceiveInfo.getTargetUids().size() < 2) {
                        CoreManager.notifyClients(IGiftCoreClient.class, "onReceiveGiftMsg", new Object[]{giftReceiveInfo});
                    } else {
                        CoreManager.notifyClients(IGiftCoreClient.class, "onReceiveMultiGiftMsg", new Object[]{giftReceiveInfo});
                    }
                }
                BranchTrackManager.createSpendCreditsEvent();
                int i3 = i2;
                if (i3 == 1) {
                    FirebaseStatisticManager.onFirebaseEvent("room_send_gift");
                } else {
                    FirebaseStatisticManager.onFirebaseEvent("room_send_gift_" + i3);
                }
                if (giftReceiveInfo.getGiftInfo() != null && giftReceiveInfo.getGiftInfo().getGiftType() != 3) {
                    CoreManager.getCore(IPayCore.class).updateGold(giftReceiveInfo.getUseGiftPurseGoldV2());
                }
                ॺएतय.ओथऱछ r4 = r20;
                GiftInfo giftInfoFindPackageGiftInfoById = CoreManager.getCore(IGiftCore.class).findPackageGiftInfoById(giftReceiveInfo.getGiftId());
                if (giftInfoFindPackageGiftInfoById == null) {
                    r4.onSuccess(Boolean.FALSE);
                    return;
                }
                if (giftInfoFindPackageGiftInfoById.getGiftId() != giftReceiveInfo.getGiftId() || !giftInfoFindPackageGiftInfoById.isPackageGift()) {
                    r4.onSuccess(Boolean.FALSE);
                    return;
                }
                giftInfoFindPackageGiftInfoById.setUserGiftPurseNum(giftReceiveInfo.getUserGiftPurseNum());
                giftInfoFindPackageGiftInfoById.setDisplayable(giftReceiveInfo.isDisplayable());
                r4.onSuccess(Boolean.TRUE);
            }
        });
    }

    public final void m٥٦٠١(long j, int i, EnterFailCode enterFailCode, String str) {
        Map defaultParams = getDefaultParams();
        defaultParams.put("roomUid", String.valueOf(j));
        defaultParams.put("roomType", String.valueOf(i));
        defaultParams.put("failType", String.valueOf(enterFailCode.getCode()));
        defaultParams.put("failDesc", str);
        postRequest(UriProvider.getEnterRoomFailReport(), defaultParams, (HttpRequestCallBack) null);
    }

    public final void m٥٦٠٢(HttpRequestCallBack httpRequestCallBack) {
        RoomInfo roomInfo = m٥٥٩٥();
        if (roomInfo == null) {
            httpRequestCallBack.onFailure(-1, BasicConfig.appContext.getString(R.string.return_data_error));
            return;
        }
        Map defaultParams = getDefaultParams();
        defaultParams.put("roomType", String.valueOf(roomInfo.getType()));
        defaultParams.put("roomId", String.valueOf(roomInfo.getRoomId()));
        defaultParams.put("roomUid", String.valueOf(roomInfo.getUid()));
        getRequest(UriProvider.getMicApplyList(), defaultParams, httpRequestCallBack);
    }
}