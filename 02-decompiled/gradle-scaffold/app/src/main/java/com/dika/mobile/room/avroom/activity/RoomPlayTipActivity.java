package com.dika.mobile.room.avroom.activity;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.tongdaxing.erban.databinding.ActivityRoomPlayTipBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.presenter.RoomSettingsPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomSettingView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p١٩٦.C٣٤١٨;

@CreatePresenter(RoomSettingsPresenter.class)
@Metadata
public final class RoomPlayTipActivity extends AbstractViewOnClickListenerC١٤٤٣ implements IRoomSettingView {

    public ActivityRoomPlayTipBinding f٤٣٢٠;

    public RoomInfo f٤٣٢١;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityRoomPlayTipBinding activityRoomPlayTipBindingInflate = ActivityRoomPlayTipBinding.inflate(getLayoutInflater());
        this.f٤٣٢٠ = activityRoomPlayTipBindingInflate;
        setContentView(activityRoomPlayTipBindingInflate.getRoot());
        this.f٤٣٢١ = AvRoomDataManager.get().getCurrentRoomInfo();
        ActivityRoomPlayTipBinding activityRoomPlayTipBinding = this.f٤٣٢٠;
        if (activityRoomPlayTipBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityRoomPlayTipBinding.toolbar.setOnRightTitleClickListener(new C٣٤١٨(this, 4));
        ActivityRoomPlayTipBinding activityRoomPlayTipBinding2 = this.f٤٣٢٠;
        if (activityRoomPlayTipBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = activityRoomPlayTipBinding2.etRoomPlay;
        String roomRule = AvRoomDataManager.get().getRoomRule();
        if (roomRule == null) {
            roomRule = "";
        }
        appCompatEditText.setText(roomRule);
        ActivityRoomPlayTipBinding activityRoomPlayTipBinding3 = this.f٤٣٢٠;
        if (activityRoomPlayTipBinding3 != null) {
            back(activityRoomPlayTipBinding3.toolbar);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}