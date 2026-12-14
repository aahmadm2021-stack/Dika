package com.dika.mobile.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.chad.library.adapter.base.ViewOnTouchListenerC١٤٣٨;
import com.dika.mobile.ui.launch.activity.SplashActivity;
import com.juxiao.library_utils.SystemUtil;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.erban.databinding.LayoutTransparentBinding;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.base.BaseMvvmActivity;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import यईमज.ओथऱछ;

@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: isLogin
 * Key Role Branches:
 *   - L94 [Auth / Verified / Guest]: if (!((IAuthCore) CoreManager.getCore(IAuthCore.class)).isLogin() || !z) {
 */
public final class RoomNotificationActivity extends BaseMvvmActivity<LayoutTransparentBinding> {

    public static final /* synthetic */ int f٦٢٤٢ = 0;

    public int f٦٢٤٣;

    public long f٦٢٤٤;

    public int f٦٢٤٥ = 3;

    @Override // com.tongdaxing.xchat_core.base.BaseMvvmActivity
    public final Class getBindingClass() {
        return LayoutTransparentBinding.class;
    }

    @Override // com.tongdaxing.xchat_core.base.BaseMvvmActivity
    public final void initiate() {
        Bundle extras;
        getMBinding().contentLayout.setOnTouchListener(new ViewOnTouchListenerC١٤٣٨(this, 7));
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            this.f٦٢٤٣ = 1;
            this.f٦٢٤٥ = currentRoomInfo.getType();
            this.f٦٢٤٤ = currentRoomInfo.getUid();
            currentRoomInfo.getAvatar();
        }
        boolean z = false;
        if (this.f٦٢٤٤ == 0 && (extras = getIntent().getExtras()) != null) {
            String string = extras.getString("JMessageExtra");
            LogUtil.i("EmptyActivity", "JMessageExtra: " + string);
            try {
                Json jsonJson_ok = Json.Companion.parse(string).json_ok("n_extras");
                this.f٦٢٤٥ = Json.num$default(jsonJson_ok, "roomType", 0, 2, (Object) null);
                this.f٦٢٤٤ = Json.num$default(jsonJson_ok, "roomUid", 0, 2, (Object) null);
                this.f٦٢٤٣ = 1;
            } catch (Exception e) {
                AbstractC٠٩٨٦.m٢٩٢٥("exception_logging e.message=", e.getMessage(), "RoomNotificationActivity");
            }
        }
        if (this.f٦٢٤٤ == 0) {
            try {
                LogUtil.i("EmptyActivity", "huaweiDispose: " + getIntent().getData());
                Json jsonJson_ok2 = Json.Companion.parse(String.valueOf(getIntent().getData())).json_ok("n_extras");
                this.f٦٢٤٥ = Json.num$default(jsonJson_ok2, "roomType", 0, 2, (Object) null);
                this.f٦٢٤٤ = Json.num$default(jsonJson_ok2, "roomUid", 0, 2, (Object) null);
                this.f٦٢٤٣ = 1;
            } catch (Exception e2) {
                AbstractC٠٩٨٦.m٢٩٢٥("exception_logging e.message=", e2.getMessage(), "RoomNotificationActivity");
            }
        }
        String packageName = getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        int appAliveStatus = SystemUtil.getAppAliveStatus(this, packageName);
        LogUtil.i("EmptyActivity", "appStatus: " + appAliveStatus + "\t" + ((IAuthCore) CoreManager.getCore(IAuthCore.class)).isLogin());
        if (appAliveStatus == 0) {
            Intrinsics.checkNotNullParameter(this, "context");
            Intent intent = new Intent(this, SplashActivity.class);
            intent.setFlags(268468224);
            startActivity(intent);
            return;
        }
        if (appAliveStatus == 1 || appAliveStatus == 2) {
            Iterator it = AbstractC١٢٩٥.m٣٥٠٣().iterator();
            while (it.hasNext()) {
                if (((Activity) it.next()).getClass().equals(MainActivity.class)) {
                    z = true;
                    break;
                }
            }
            if (!((IAuthCore) CoreManager.getCore(IAuthCore.class)).isLogin() || !z) { // [ROLE: Auth / Verified / Guest]
                Intrinsics.checkNotNullParameter(this, "context");
                Intent intent2 = new Intent(this, SplashActivity.class);
                intent2.setFlags(268468224);
                startActivity(intent2);
                return;
            }
            if (this.f٦٢٤٣ == 1) {
                ओथऱछ.छबऩआ(this, this.f٦٢٤٤, this.f٦٢٤٥, 0, 120);
                return;
            }
            Intrinsics.checkNotNullParameter(this, "context");
            Intent intent3 = new Intent(this, MainActivity.class);
            intent3.addFlags(603979776);
            startActivity(intent3);
        }
    }

    @Override // androidx.fragment.app.AbstractActivityC٠٦٤٤, androidx.activity.AbstractActivityC٠٠٣٣
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        finish();
    }
}