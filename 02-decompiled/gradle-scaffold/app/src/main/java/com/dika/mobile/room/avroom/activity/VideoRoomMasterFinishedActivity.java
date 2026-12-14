package com.dika.mobile.room.avroom.activity;

import android.os.Bundle;
import android.view.View;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.room.model.C١٦٢٧;
import com.dika.mobile.room.presenter.frame.RoomFramePresenter;
import com.tongdaxing.erban.databinding.ActivityVideoRoomMasterFinishedBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.erban.libcommon.net.ApiResponse;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.BanAnchorReasonEnum;
import com.tongdaxing.xchat_core.bean.room.LiveRoomFinishInfo;
import com.tongdaxing.xchat_core.bean.room.biunique.IVideoCall;
import com.tongdaxing.xchat_core.bean.room.prepare.BanAnchorInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p١٣٦.ViewOnClickListenerC٣١٣٥;
import p١٥٢.AbstractC٣١٩٠;
import p٢١٤.InterfaceC٣٥١٨;

@CreatePresenter(RoomFramePresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Host / Master
 * Detected Roles: Video Live Room (Camera / Stream), Room Master / Host Perspective
 */
public final class VideoRoomMasterFinishedActivity extends AbstractViewOnClickListenerC١٤٤٣ implements InterfaceC٣٥١٨ {

    public static final /* synthetic */ int f٤٣٤٧ = 0;

    public ActivityVideoRoomMasterFinishedBinding f٤٣٤٨;

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final boolean blackStatusBar() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityVideoRoomMasterFinishedBinding activityVideoRoomMasterFinishedBindingInflate = ActivityVideoRoomMasterFinishedBinding.inflate(getLayoutInflater());
        this.f٤٣٤٨ = activityVideoRoomMasterFinishedBindingInflate;
        setContentView(activityVideoRoomMasterFinishedBindingInflate.getRoot());
        long longExtra = getIntent().getLongExtra("ROOM_ID", 0L);
        long longExtra2 = getIntent().getLongExtra("ROOM_UID", 0L);
        getIntent().getStringExtra("ROOM_COVER");
        final RoomFramePresenter roomFramePresenter = (RoomFramePresenter) getMvpPresenter();
        C١٦٢٧ r2 = roomFramePresenter.m٥٧٥١();
        HttpRequestCallBack<LiveRoomFinishInfo> httpRequestCallBack = new HttpRequestCallBack<LiveRoomFinishInfo>() { // from class: com.dika.mobile.room.presenter.frame.RoomFramePresenter$getLiveRoomFinishInfo$1
            public final void onFailure(int i, String str) {
                AbstractC٠٩٨٦.m٢٩١٧(i, "onFailure code=", ", msg=", str, "RoomFramePresenter");
                InterfaceC٣٥١٨ r4 = (InterfaceC٣٥١٨) roomFramePresenter.getMvpView();
                if (r4 != null) {
                    r4.toast(str);
                }
            }

            public final void onSuccess(String str, Object obj) {
                LiveRoomFinishInfo liveRoomFinishInfo = (LiveRoomFinishInfo) obj;
                InterfaceC٣٥١٨ r1 = (InterfaceC٣٥١٨) roomFramePresenter.getMvpView();
                if (r1 != null) {
                    r1.mo١٠٣١٣(liveRoomFinishInfo);
                }
            }
        };
        Map defaultParams = r2.getDefaultParams();
        defaultParams.put("ticket", ((IAuthCore) CoreManager.getCore(IAuthCore.class)).getTicket());
        defaultParams.put("roomId", String.valueOf(longExtra));
        defaultParams.put("uid", String.valueOf(longExtra2));
        r2.postRequest(UriProvider.getLiveRoomFinish(), defaultParams, httpRequestCallBack);
        final RoomFramePresenter roomFramePresenter2 = (RoomFramePresenter) getMvpPresenter();
        C١٦٢٧ r0 = roomFramePresenter2.m٥٧٥١();
        MyCallBack<ApiResponse<BanAnchorInfo>> myCallBack = new MyCallBack<ApiResponse<BanAnchorInfo>>() { // from class: com.dika.mobile.room.presenter.frame.RoomFramePresenter$queryBlockedLive$1
            public final void onError(Exception exc) {
                AbstractC٣١٩٠.m٩٨٠٠(exc, "onError e=", "RoomFramePresenter");
            }

            public final void onResponse(Object obj) {
                ApiResponse apiResponse = (ApiResponse) obj;
                Intrinsics.checkNotNullParameter(apiResponse, "response");
                InterfaceC٣٥١٨ r1 = (InterfaceC٣٥١٨) roomFramePresenter2.getMvpView();
                if (r1 == null || apiResponse.getResponseCode().intValue() != 10539) {
                    return;
                }
                r1.mo١٠٣٠٩((BanAnchorInfo) apiResponse.getResponseData());
            }
        };
        r0.getClass();
        r0.postRequest(UriProvider.queryBlockedLive(), r0.getDefaultParams(), myCallBack);
        ActivityVideoRoomMasterFinishedBinding activityVideoRoomMasterFinishedBinding = this.f٤٣٤٨;
        if (activityVideoRoomMasterFinishedBinding != null) {
            activityVideoRoomMasterFinishedBinding.exitBtn.setOnClickListener(new ViewOnClickListenerC٣١٣٥(this, 14));
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // p٢١٤.InterfaceC٣٥١٨
    public final void mo١٠٣٠٩(BanAnchorInfo banAnchorInfo) {
        if (banAnchorInfo == null) {
            ActivityVideoRoomMasterFinishedBinding activityVideoRoomMasterFinishedBinding = this.f٤٣٤٨;
            if (activityVideoRoomMasterFinishedBinding != null) {
                ॺलऎऑ.ङछॿश(activityVideoRoomMasterFinishedBinding.tvBanTip);
                return;
            } else {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
        }
        ActivityVideoRoomMasterFinishedBinding activityVideoRoomMasterFinishedBinding2 = this.f٤٣٤٨;
        if (activityVideoRoomMasterFinishedBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        ॺलऎऑ.ढऒॶख़(activityVideoRoomMasterFinishedBinding2.tvBanTip);
        BanAnchorReasonEnum.Companion companion = BanAnchorReasonEnum.Companion;
        String reason = banAnchorInfo.getReason();
        Intrinsics.checkNotNullExpressionValue(reason, "getReason(...)");
        BanAnchorReasonEnum banAnchorReasonEnum = companion.getBanAnchorReasonEnum(reason);
        int titleRes = banAnchorReasonEnum != null ? banAnchorReasonEnum.getTitleRes() : 0;
        String string = titleRes > 0 ? getString(titleRes) : "";
        Intrinsics.ञड़ख़ॡ(string);
        ActivityVideoRoomMasterFinishedBinding activityVideoRoomMasterFinishedBinding3 = this.f٤٣٤٨;
        if (activityVideoRoomMasterFinishedBinding3 != null) {
            activityVideoRoomMasterFinishedBinding3.tvBanTip.setText(getString(R.string.room_open_banned_tip, new Object[]{string, String.valueOf((banAnchorInfo.getEndDate() - banAnchorInfo.getDate()) / ((long) 60000))}));
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // p٢١٤.InterfaceC٣٥١٨
    public final void mo١٠٣١٣(LiveRoomFinishInfo liveRoomFinishInfo) {
        IVideoCall core;
        if (liveRoomFinishInfo == null) {
            return;
        }
        ActivityVideoRoomMasterFinishedBinding activityVideoRoomMasterFinishedBinding = this.f٤٣٤٨;
        if (activityVideoRoomMasterFinishedBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityVideoRoomMasterFinishedBinding.liveTimeTv.setText(StringUtils.isNotEmpty(liveRoomFinishInfo.getLiveTime()) ? liveRoomFinishInfo.getLiveTime() : "00:00:00");
        ActivityVideoRoomMasterFinishedBinding activityVideoRoomMasterFinishedBinding2 = this.f٤٣٤٨;
        if (activityVideoRoomMasterFinishedBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityVideoRoomMasterFinishedBinding2.beholderTv.setText(String.valueOf(liveRoomFinishInfo.getWatchNum()));
        ActivityVideoRoomMasterFinishedBinding activityVideoRoomMasterFinishedBinding3 = this.f٤٣٤٨;
        if (activityVideoRoomMasterFinishedBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityVideoRoomMasterFinishedBinding3.earningsTv.setText(String.valueOf(liveRoomFinishInfo.getRedBeanNum()));
        ActivityVideoRoomMasterFinishedBinding activityVideoRoomMasterFinishedBinding4 = this.f٤٣٤٨;
        if (activityVideoRoomMasterFinishedBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityVideoRoomMasterFinishedBinding4.addFansTv.setText(String.valueOf(liveRoomFinishInfo.getFansNum()));
        if (!liveRoomFinishInfo.isMatchCall() || (core = CoreManager.getCore(IVideoCall.class)) == null) {
            return;
        }
        core.joinMatchPool(false);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}