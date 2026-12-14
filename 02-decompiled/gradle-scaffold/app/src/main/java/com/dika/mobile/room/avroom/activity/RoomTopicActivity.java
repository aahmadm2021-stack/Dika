package com.dika.mobile.room.avroom.activity;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.tongdaxing.erban.databinding.RoomTopicEditBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.presenter.RoomSettingsPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomSettingView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p١٩٧.C٣٤٢٥;

@CreatePresenter(RoomSettingsPresenter.class)
@Metadata
public final class RoomTopicActivity extends AbstractViewOnClickListenerC١٤٤٣ implements IRoomSettingView {

    public static final /* synthetic */ int f٤٣٤١ = 0;

    public String f٤٣٤٢;

    public RoomTopicEditBinding f٤٣٤٣;

    public String f٤٣٤٤;

    public String f٤٣٤٥;

    public RoomInfo f٤٣٤٦;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RoomTopicEditBinding roomTopicEditBindingInflate = RoomTopicEditBinding.inflate(getLayoutInflater());
        this.f٤٣٤٣ = roomTopicEditBindingInflate;
        setContentView(roomTopicEditBindingInflate.getRoot());
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        this.f٤٣٤٦ = currentRoomInfo;
        this.f٤٣٤٤ = currentRoomInfo != null ? currentRoomInfo.getTitle() : null;
        RoomInfo roomInfo = this.f٤٣٤٦;
        this.f٤٣٤٥ = roomInfo != null ? roomInfo.getRoomDesc() : null;
        RoomInfo roomInfo2 = this.f٤٣٤٦;
        String roomNotice = roomInfo2 != null ? roomInfo2.getRoomNotice() : null;
        this.f٤٣٤٢ = roomNotice;
        RoomTopicEditBinding roomTopicEditBinding = this.f٤٣٤٣;
        if (roomTopicEditBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText = roomTopicEditBinding.edtTopicContent;
        if (roomNotice == null) {
            roomNotice = "";
        }
        appCompatEditText.setText(roomNotice);
        RoomTopicEditBinding roomTopicEditBinding2 = this.f٤٣٤٣;
        if (roomTopicEditBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText2 = roomTopicEditBinding2.etTopicTitle;
        CharSequence charSequence = this.f٤٣٤٥;
        if (charSequence == null) {
            charSequence = "";
        }
        appCompatEditText2.setText(charSequence);
        RoomTopicEditBinding roomTopicEditBinding3 = this.f٤٣٤٣;
        if (roomTopicEditBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatEditText appCompatEditText3 = roomTopicEditBinding3.etRoomName;
        CharSequence charSequence2 = this.f٤٣٤٤;
        appCompatEditText3.setText(charSequence2 != null ? charSequence2 : "");
        RoomTopicEditBinding roomTopicEditBinding4 = this.f٤٣٤٣;
        if (roomTopicEditBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        roomTopicEditBinding4.toolbar.setOnLeftImgBtnClickListener(new C٣٤٢٥(this));
        RoomTopicEditBinding roomTopicEditBinding5 = this.f٤٣٤٣;
        if (roomTopicEditBinding5 != null) {
            roomTopicEditBinding5.toolbar.setOnRightTitleClickListener(new C٣٤٢٥(this));
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}