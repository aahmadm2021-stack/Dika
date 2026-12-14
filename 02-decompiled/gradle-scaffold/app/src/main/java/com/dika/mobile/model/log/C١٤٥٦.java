package com.dika.mobile.model.log;

import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.dika.mobile.monitor.C١٤٦٣;
import com.dika.mobile.room.presenter.base.C١٦٣٣;
import com.dika.mobile.ui.me.model.C١٦٥٠;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.log.LogEvent;
import com.tongdaxing.xchat_core.model.BaseMvpModel;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.पखऊय;

public final class C١٤٥٦ extends ॺएतय.ओथऱछ {

    public final /* synthetic */ int f٤٢٠٩;

    public final /* synthetic */ Object f٤٢١٠;

    public final /* synthetic */ Object f٤٢١١;

    public /* synthetic */ C١٤٥٦(BaseMvpModel baseMvpModel, Object obj, int i) {
        this.f٤٢٠٩ = i;
        this.f٤٢١١ = baseMvpModel;
        this.f٤٢١٠ = obj;
    }

    public final void onFail(int i, String str) {
        switch (this.f٤٢٠٩) {
            case 0:
                ((C١٤٥٧) this.f٤٢١١).m٤٠٦٥(false);
                break;
            case 1:
                LogUtil.e("MonitorHelper_Java", ((String) this.f٤٢١٠) + " 上传失败，code=" + i + "，error=" + str);
                break;
            default:
                C١٦٥٠ r4 = (C١٦٥٠) this.f٤٢١١;
                r4.f٦٤١٠ = false;
                पखऊय.ॿशऔठ(r4, (CancellationException) null);
                C١٦٣٣ r3 = r4.f٦٤٠٩;
                if (r3 != null) {
                    r3.onSuccess(Boolean.FALSE);
                }
                File file = (File) this.f٤٢١٠;
                if (file.exists()) {
                    file.delete();
                }
                break;
        }
    }

    public final void onSuccess(Object obj) {
        Object obj2 = this.f٤٢١٠;
        Object obj3 = this.f٤٢١١;
        switch (this.f٤٢٠٩) {
            case 0:
                String str = (String) obj;
                final C١٤٥٧ r2 = (C١٤٥٧) obj3;
                if (str == null || str.length() == 0) {
                    r2.m٤٠٦٥(false);
                } else {
                    long logId = ((LogEvent) obj2).getLogId();
                    Map defaultParams = r2.getDefaultParams();
                    if (logId > 0) {
                        Intrinsics.ञड़ख़ॡ(defaultParams);
                        defaultParams.put("logId", String.valueOf(logId));
                    }
                    Intrinsics.ञड़ख़ॡ(defaultParams);
                    defaultParams.put("url", str);
                    defaultParams.put("sn", "");
                    r2.postRequest(UriProvider.uploadLogFile(), defaultParams, new HttpRequestCallBack<Object>() { // from class: com.dika.mobile.model.log.LogModels$uploadLogFilePath$1
                        public final void onFailure(int i, String str2) {
                            AbstractC٠٩٨٦.m٢٩١٧(i, "onFailure code=", ", msg=", str2, "LogModels");
                            r2.m٤٠٦٥(false);
                        }

                        public final void onSuccess(String str2, Object obj4) {
                            r2.m٤٠٦٥(true);
                        }
                    });
                }
                break;
            case 1:
                String str2 = (String) obj;
                Intrinsics.checkNotNullParameter(str2, "data");
                for (File file : (List) obj3) {
                    C١٤٦٣ r3 = C١٤٦٣.f٤٢٢٩;
                    C١٤٦٣.m٤٠٧٩(file);
                }
                LogUtil.i("MonitorHelper_Java", ((String) obj2) + " 上传成功 path:" + str2);
                break;
            default:
                String str3 = (String) obj;
                C١٦٥٠ r4 = (C١٦٥٠) obj3;
                if (str3 == null || str3.length() == 0) {
                    r4.f٦٤١٠ = false;
                    पखऊय.ॿशऔठ(r4, (CancellationException) null);
                    C١٦٣٣ r7 = r4.f٦٤٠٩;
                    if (r7 != null) {
                        r7.onSuccess(Boolean.FALSE);
                    }
                } else {
                    r4.getClass();
                    LogUtil.i(r4.f٦٤١١, "uploadVoiceFilePath -> url:".concat(str3));
                    r4.f٦٤١٠ = false;
                    पखऊय.ॿशऔठ(r4, (CancellationException) null);
                    C١٦٣٣ r0 = r4.f٦٤٠٩;
                    if (r0 != null) {
                        r0.onSuccess(Boolean.TRUE);
                    }
                    UserInfo userInfo = new UserInfo();
                    userInfo.setUid(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid());
                    userInfo.setVoiceUrl(str3);
                    CoreManager.getCore(IUserCore.class).requestUpdateUserInfo(userInfo);
                }
                File file2 = (File) obj2;
                if (file2.exists()) {
                    file2.delete();
                }
                break;
        }
    }

    public C١٤٥٦(List list, String str) {
        this.f٤٢٠٩ = 1;
        C١٤٦٣ r0 = C١٤٦٣.f٤٢٢٩;
        this.f٤٢١١ = list;
        this.f٤٢١٠ = str;
    }
}