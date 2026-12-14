package com.dika.mobile.ui;

import android.os.Bundle;
import android.view.View;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.room.presenter.biunique.VideoCallPresenter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.erban.libcommon.glide.रझॵऋ;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.room.biunique.CallMatchPoolDetailInfo;
import com.tongdaxing.xchat_core.bean.room.biunique.IVideoCallView;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.music.षग़य़ख;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import kotlin.Metadata;
import p٠٣٧.C٢٦٣٧;

@CreatePresenter(VideoCallPresenter.class)
@Metadata
public final class BiuniqueGuideActivity extends AbstractViewOnClickListenerC١٤٤٣ implements IVideoCallView {

    public static final /* synthetic */ int f٦٢٣٥ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        String avatar;
        int gender;
        UserInfo cacheLoginUserInfo;
        super.onCreate(bundle);
        IUserCore core = CoreManager.getCore(IUserCore.class);
        if (core == null || (cacheLoginUserInfo = core.getCacheLoginUserInfo()) == null) {
            avatar = "";
            gender = 0;
        } else {
            gender = cacheLoginUserInfo.getGender();
            avatar = cacheLoginUserInfo.getAvatar();
        }
        if (gender == 1) {
            setContentView(R.layout.ls);
        } else {
            setContentView(R.layout.lr);
        }
        findViewById(R.id.toolbar).setOnLeftImgBtnClickListener(new षग़य़ख(this, 29));
        ॺलऎऑ.दॾउऑ(findViewById(R.id.je), new C٢٦٣٧(this, 0));
        रझॵऋ.ईॽॺड(findViewById(R.id.eb), avatar, 0, gender, 4);
        CallMatchPoolDetailInfo callMatchPoolDetailInfo = DemoCache.readCallMatchPoolDetailInfo();
        if (gender == 1) {
            findViewById(R.id.arn).setText(getString(R.string.biunique_guide_tv11, new Object[]{String.valueOf(callMatchPoolDetailInfo != null ? callMatchPoolDetailInfo.getCallPrice() : 5000)}));
            return;
        }
        findViewById(R.id.b9d).setText("+" + (callMatchPoolDetailInfo != null ? callMatchPoolDetailInfo.getMatchPoint() : 2100));
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}