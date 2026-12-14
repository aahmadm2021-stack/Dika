package com.dika.mobile.room.model;

import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.dika.mobile.room.presenter.base.C١٦٣١;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.im.entity.IMReportBean;
import com.tongdaxing.xchat_framework.im.entity.ReportData;
import com.tongdaxing.xchat_framework.im.listener.IMProCallBack;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;

public final class C١٦٢٤ extends IMProCallBack {

    public final /* synthetic */ int f٥٩٩٩;

    public final /* synthetic */ Object f٦٠٠٠;

    public /* synthetic */ C١٦٢٤(Object obj, int i) {
        this.f٥٩٩٩ = i;
        this.f٦٠٠٠ = obj;
    }

    public final void onError(int i, String str) {
        switch (this.f٥٩٩٩) {
            case 0:
                AbstractC٠٩٨٦.m٢٩٢٥("onError errorMsg=", str, "RoomModel");
                ((C١٦٣١) this.f٦٠٠٠).onFail(i, BasicConfig.appContext.getString(R.string.up_micro_fail, new Object[]{str}));
                break;
            default:
                AbstractC٠٩٨٦.m٢٩٢٥("onError errorMsg=", str, "RoomModel");
                HttpRequestCallBack httpRequestCallBack = (HttpRequestCallBack) this.f٦٠٠٠;
                if (httpRequestCallBack != null) {
                    httpRequestCallBack.onFailure(i, str);
                }
                break;
        }
    }

    public final void onSuccessPro(IMReportBean iMReportBean) {
        switch (this.f٥٩٩٩) {
            case 0:
                if (iMReportBean == null) {
                    ((C١٦٣١) this.f٦٠٠٠).onFail(-1, BasicConfig.appContext.getString(R.string.data_exception));
                } else if (iMReportBean.getReportData().errno != 0) {
                    ((C١٦٣١) this.f٦٠٠٠).onFail(iMReportBean.getReportData().errno, BasicConfig.appContext.getString(R.string.up_micro_fail, new Object[]{iMReportBean.getReportData().errmsg}));
                } else {
                    BasicConfig.appContext.getString(R.string.up_micro_success);
                }
                break;
            default:
                ReportData reportData = iMReportBean.getReportData();
                int i = reportData.errno;
                HttpRequestCallBack httpRequestCallBack = (HttpRequestCallBack) this.f٦٠٠٠;
                if (i == 0) {
                    if (httpRequestCallBack != null) {
                        httpRequestCallBack.onSuccess(reportData.errmsg, reportData.data);
                    }
                    com.netease.nimlib.abtest.ईॽॺड.ऍरछय(32, IMNetEaseManager.get().getChatRoomEventObservable());
                } else if (httpRequestCallBack != null) {
                    httpRequestCallBack.onFailure(0, "");
                }
                break;
        }
    }
}