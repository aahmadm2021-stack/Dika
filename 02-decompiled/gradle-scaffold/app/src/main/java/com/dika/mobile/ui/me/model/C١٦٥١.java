package com.dika.mobile.ui.me.model;

import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.model.BaseMvpModel;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import java.util.List;
import java.util.Map;
import p٠١٨.AbstractC٢٤٤٠;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Other-User / Visitor Perspective
 * Detected Roles: Other User / Visitor View
 * Other-User / Visitor Signals: targetUid
 */

public final class C١٦٥١ extends BaseMvpModel {
    public static void m٦٠٣٤(List list, String str, HttpRequestCallBack httpRequestCallBack) {
        CountryInfo countryInfo = null;
        for (int i = 0; i < list.size(); i++) {
            countryInfo = (CountryInfo) list.get(i);
            if (countryInfo.getCountryCode().equals(str)) {
                break;
            }
        }
        if (countryInfo == null) {
            httpRequestCallBack.onFailure(-1, new NullPointerException().getMessage());
        } else {
            httpRequestCallBack.onSuccess("", countryInfo);
        }
    }

    public final void m٦٠٣٥(int i, long j, int i2, HttpRequestCallBack httpRequestCallBack) {
        Map defaultParams = getDefaultParams();
        defaultParams.put("targetUid", String.valueOf(j));
        defaultParams.put("type", String.valueOf(i));
        if (i2 > 0) {
            defaultParams.put("roomType", String.valueOf(i2));
        }
        postRequest(UriProvider.officialResetInfo(), defaultParams, httpRequestCallBack);
    }

    public final void m٦٠٣٦(int i, long j, String str, int i2, HttpRequestCallBack httpRequestCallBack) {
        if (i == 2) {
            Map defaultParams = getDefaultParams();
            defaultParams.put("operatorUid", String.valueOf(j));
            defaultParams.put("blockType", str);
            defaultParams.put("timeType", String.valueOf(i2));
            postRequest(UriProvider.officialBlockUser(), defaultParams, httpRequestCallBack);
            return;
        }
        if (i == 3) {
            Map defaultParams2 = getDefaultParams();
            defaultParams2.put("targetUid", String.valueOf(j));
            defaultParams2.put("blockType", str);
            defaultParams2.put("timeType", String.valueOf(i2));
            postRequest(UriProvider.officialBlockUpMic(), defaultParams2, httpRequestCallBack);
            return;
        }
        if (i != 4) {
            return;
        }
        Map defaultParams3 = getDefaultParams();
        defaultParams3.put("targetUid", String.valueOf(j));
        defaultParams3.put("blockType", str);
        defaultParams3.put("timeType", String.valueOf(i2));
        postRequest(UriProvider.officialBlockPublicChat(), defaultParams3, httpRequestCallBack);
    }

    public final void m٦٠٣٧(final String str, final HttpRequestCallBack httpRequestCallBack) {
        List<CountryInfo> countryInfo = DemoCache.readCountryInfo();
        if (countryInfo == null || countryInfo.isEmpty()) {
            getRequest(UriProvider.getCountryList(), CommonParamUtil.getDefaultParam(), new HttpRequestCallBack<List<CountryInfo>>() { // from class: com.dika.mobile.ui.me.model.UserMvpModel$1
                public final void onFailure(int i, String str2) {
                    AbstractC٠٩٨٦.m٢٩١٧(i, "onFailure code=", ", msg=", str2, "UserMvpModel");
                    this.f٦٤٠٦.saveUserDefaultCountry();
                    httpRequestCallBack.onFailure(i, str2);
                }

                public final void onSuccess(String str2, Object obj) {
                    List list = (List) obj;
                    boolean z = AbstractC٢٤٤٠.m٨٣٤٧(list);
                    C١٦٥١ r0 = this.f٦٤٠٦;
                    if (z) {
                        DemoCache.saveCountryInfo(list);
                        r0.saveUserDefaultCountry();
                    }
                    HttpRequestCallBack httpRequestCallBack2 = httpRequestCallBack;
                    r0.getClass();
                    C١٦٥١.m٦٠٣٤(list, str, httpRequestCallBack2);
                }
            });
        } else {
            m٦٠٣٤(countryInfo, str, httpRequestCallBack);
        }
    }

    public final void m٦٠٣٨(long j, int i, HttpRequestCallBack httpRequestCallBack) {
        Map defaultParams = getDefaultParams();
        defaultParams.put("operationUid", String.valueOf(j));
        defaultParams.put("type", String.valueOf(i));
        defaultParams.put("version", "1");
        getRequest(UriProvider.getMedalList(), defaultParams, httpRequestCallBack);
    }
}