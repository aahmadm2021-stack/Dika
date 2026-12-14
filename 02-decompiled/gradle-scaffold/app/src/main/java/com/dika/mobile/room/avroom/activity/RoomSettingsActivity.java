package com.dika.mobile.room.avroom.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.room.avroom.activity.RoomPlayTipActivity;
import com.dika.mobile.room.avroom.activity.RoomSelectBackgroundActivity;
import com.dika.mobile.room.avroom.activity.RoomSettingsActivity;
import com.dika.mobile.room.avroom.activity.RoomTopicActivity;
import com.dika.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog;
import com.dika.mobile.room.dialog.roomModel.RoomModelDialog;
import com.dika.mobile.ui.me.user.activity.C١٦٥٨;
import com.hi.dhl.binding.databind.ओथऱछ;
import com.kyleduo.switchbutton.SwitchButton;
import com.luck.picture.lib.entity.LocalMedia;
import com.tongdaxing.erban.databinding.ActivityRoomSettingBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelItemInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelUserInfo;
import com.tongdaxing.xchat_core.bean.room.settings.AudienceRoomConfig;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.manager.config.AudienceConfigManager;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.photo.IPhotoCore;
import com.tongdaxing.xchat_core.photo.IPhotoCoreClient;
import com.tongdaxing.xchat_core.room.presenter.RoomSettingsPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomSettingView;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import io.reactivex.internal.observers.LambdaObserver;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import kotlin.ॺटॸऎ;
import p٠٢٦.C٢٥٢٣;
import p٠٢٦.InterfaceC٢٥٢٦;
import p٠٦٤.C٢٧٣٧;
import p١٢١.C٣٠٧٠;
import p١٣٦.C٣١٣٣;
import p١٥٥.C٣١٩٣;
import p١٩٦.C٣٤١٨;
import p١٩٧.C٣٤٢٨;
import आॻख़ऱ.ईॽॺड;
import णॵझऒ.षग़य़ख;

@CreatePresenter(RoomSettingsPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Self / Owner View Signals: settings
 * Domain Role Signals: MultiMicroApplySettingsDialog, isRoomOwner
 */
public final class RoomSettingsActivity extends AbstractViewOnClickListenerC١٤٤٣ implements IRoomSettingView, InterfaceC٢٥٢٦ {

    public static final षग़य़ख f٤٣٢٧;

    public static final /* synthetic */ ऴइवम[] f٤٣٢٨;

    public LambdaObserver f٤٣٢٩;

    public final Object f٤٣٣٠;

    public int f٤٣٣١;

    public String f٤٣٣٢;

    public final Object f٤٣٣٣;

    public RoomInfo f٤٣٣٤;

    public String f٤٣٣٥;

    public final ओथऱछ f٤٣٣٦;

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(RoomSettingsActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityRoomSettingBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٤٣٢٨ = new ऴइवम[]{propertyReference1Impl};
        f٤٣٢٧ = new षग़य़ख(29);
    }

    public RoomSettingsActivity() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f٤٣٣٣ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٣١٩٣(20));
        this.f٤٣٣٦ = new ओथऱछ(this, R.layout.bh);
        this.f٤٣٣٥ = "";
        this.f٤٣٣١ = -1;
        this.f٤٣٣٢ = "";
        this.f٤٣٣٠ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٢٧٣٧(this, 17));
    }

    public static void m٤١٨٧(RoomSettingsActivity roomSettingsActivity) {
        IPhotoCore core = CoreManager.getCore(IPhotoCore.class);
        if (core != null) {
            core.pickFromCameraWithCrop(roomSettingsActivity, 1, 1, ((com.tongdaxing.erban.libcommon.base.ओथऱछ) roomSettingsActivity).TAG);
        }
    }

    public static void m٤١٨٨(RoomSettingsActivity roomSettingsActivity) {
        IPhotoCore core = CoreManager.getCore(IPhotoCore.class);
        if (core != null) {
            core.pickFromGalleryWithCrop(roomSettingsActivity, 1, 1, ((com.tongdaxing.erban.libcommon.base.ओथऱछ) roomSettingsActivity).TAG);
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onActivityResult(int i, int i2, Intent intent) {
        String stringExtra;
        if (i == 2 && i2 == 2) {
            if (intent == null || (stringExtra = intent.getStringExtra("SELECT_INDEX")) == null) {
                stringExtra = "";
            }
            if (!StringUtils.isNotEmpty(stringExtra)) {
                stringExtra = "0";
            }
            this.f٤٣٣٥ = stringExtra;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f٤٣٢٩ = IMNetEaseManager.get().getChatRoomEventObservable().ॺलऎऑ(new C٣٤١٨(new C٣١٣٣(this, 4), 5), io.reactivex.internal.functions.षग़य़ख.ॺलऎऑ, io.reactivex.internal.functions.षग़य़ख.षग़य़ख);
        m٤١٩٤();
        m٤١٩٥().sbSmallGiftEffect.setOnCheckedChangeListener(new C١٦٥٨(this, 1));
        final int i = 4;
        m٤١٩٥().rlRoomTip.setOnClickListener(new View.OnClickListener(this) { // from class: भॻओम.ॿशऔठ

            public final /* synthetic */ RoomSettingsActivity f١٢٦٣٠;

            {
                this.f١٢٦٣٠ = this;
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                String backPic;
                Context context = this.f١٢٦٣٠;
                switch (i) {
                    case 0:
                        षग़य़ख r4 = RoomSettingsActivity.f٤٣٢٧;
                        context.getDialogManager().ॿशऔठ(context.getString(R.string.la), (List) context.f٤٣٣٠.getValue());
                        break;
                    case 1:
                        षग़य़ख r5 = RoomSettingsActivity.f٤٣٢٧;
                        context.m٤١٩٣();
                        break;
                    case 2:
                        षग़य़ख r6 = RoomSettingsActivity.f٤٣٢٧;
                        context.m٤١٩٣();
                        break;
                    case 3:
                        षग़य़ख r7 = RoomSettingsActivity.f٤٣٢٧;
                        context.m٤١٩٣();
                        break;
                    case 4:
                        षग़य़ख r1 = RoomSettingsActivity.f٤٣٢٧;
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivity(new Intent(context, RoomPlayTipActivity.class));
                        break;
                    case 5:
                        षग़य़ख r2 = RoomSettingsActivity.f٤٣٢٧;
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivity(new Intent(context, RoomTopicActivity.class));
                        break;
                    default:
                        RoomInfo roomInfo = context.f٤٣٣٤;
                        if (roomInfo == null || (backPic = roomInfo.getBackPic()) == null) {
                            backPic = "";
                        }
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(backPic, "backPic");
                        Intent intent = new Intent(context, RoomSelectBackgroundActivity.class);
                        intent.putExtra("BACK_PIC_INDEX", backPic);
                        context.startActivityForResult(intent, 2);
                        break;
                }
            }
        });
        final int i2 = 5;
        m٤١٩٥().rlRoomTopic.setOnClickListener(new View.OnClickListener(this) { // from class: भॻओम.ॿशऔठ

            public final /* synthetic */ RoomSettingsActivity f١٢٦٣٠;

            {
                this.f١٢٦٣٠ = this;
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                String backPic;
                Context context = this.f١٢٦٣٠;
                switch (i2) {
                    case 0:
                        षग़य़ख r4 = RoomSettingsActivity.f٤٣٢٧;
                        context.getDialogManager().ॿशऔठ(context.getString(R.string.la), (List) context.f٤٣٣٠.getValue());
                        break;
                    case 1:
                        षग़य़ख r5 = RoomSettingsActivity.f٤٣٢٧;
                        context.m٤١٩٣();
                        break;
                    case 2:
                        षग़य़ख r6 = RoomSettingsActivity.f٤٣٢٧;
                        context.m٤١٩٣();
                        break;
                    case 3:
                        षग़य़ख r7 = RoomSettingsActivity.f٤٣٢٧;
                        context.m٤١٩٣();
                        break;
                    case 4:
                        षग़य़ख r1 = RoomSettingsActivity.f٤٣٢٧;
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivity(new Intent(context, RoomPlayTipActivity.class));
                        break;
                    case 5:
                        षग़य़ख r2 = RoomSettingsActivity.f٤٣٢٧;
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivity(new Intent(context, RoomTopicActivity.class));
                        break;
                    default:
                        RoomInfo roomInfo = context.f٤٣٣٤;
                        if (roomInfo == null || (backPic = roomInfo.getBackPic()) == null) {
                            backPic = "";
                        }
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(backPic, "backPic");
                        Intent intent = new Intent(context, RoomSelectBackgroundActivity.class);
                        intent.putExtra("BACK_PIC_INDEX", backPic);
                        context.startActivityForResult(intent, 2);
                        break;
                }
            }
        });
        final int i3 = 6;
        m٤١٩٥().bgLayout.setOnClickListener(new View.OnClickListener(this) { // from class: भॻओम.ॿशऔठ

            public final /* synthetic */ RoomSettingsActivity f١٢٦٣٠;

            {
                this.f١٢٦٣٠ = this;
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                String backPic;
                Context context = this.f١٢٦٣٠;
                switch (i3) {
                    case 0:
                        षग़य़ख r4 = RoomSettingsActivity.f٤٣٢٧;
                        context.getDialogManager().ॿशऔठ(context.getString(R.string.la), (List) context.f٤٣٣٠.getValue());
                        break;
                    case 1:
                        षग़य़ख r5 = RoomSettingsActivity.f٤٣٢٧;
                        context.m٤١٩٣();
                        break;
                    case 2:
                        षग़य़ख r6 = RoomSettingsActivity.f٤٣٢٧;
                        context.m٤١٩٣();
                        break;
                    case 3:
                        षग़य़ख r7 = RoomSettingsActivity.f٤٣٢٧;
                        context.m٤١٩٣();
                        break;
                    case 4:
                        षग़य़ख r1 = RoomSettingsActivity.f٤٣٢٧;
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivity(new Intent(context, RoomPlayTipActivity.class));
                        break;
                    case 5:
                        षग़य़ख r2 = RoomSettingsActivity.f٤٣٢٧;
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivity(new Intent(context, RoomTopicActivity.class));
                        break;
                    default:
                        RoomInfo roomInfo = context.f٤٣٣٤;
                        if (roomInfo == null || (backPic = roomInfo.getBackPic()) == null) {
                            backPic = "";
                        }
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(backPic, "backPic");
                        Intent intent = new Intent(context, RoomSelectBackgroundActivity.class);
                        intent.putExtra("BACK_PIC_INDEX", backPic);
                        context.startActivityForResult(intent, 2);
                        break;
                }
            }
        });
        final int i4 = 0;
        m٤١٩٥().flAvatarMode.setOnClickListener(new View.OnClickListener(this) { // from class: भॻओम.ॿशऔठ

            public final /* synthetic */ RoomSettingsActivity f١٢٦٣٠;

            {
                this.f١٢٦٣٠ = this;
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                String backPic;
                Context context = this.f١٢٦٣٠;
                switch (i4) {
                    case 0:
                        षग़य़ख r4 = RoomSettingsActivity.f٤٣٢٧;
                        context.getDialogManager().ॿशऔठ(context.getString(R.string.la), (List) context.f٤٣٣٠.getValue());
                        break;
                    case 1:
                        षग़य़ख r5 = RoomSettingsActivity.f٤٣٢٧;
                        context.m٤١٩٣();
                        break;
                    case 2:
                        षग़य़ख r6 = RoomSettingsActivity.f٤٣٢٧;
                        context.m٤١٩٣();
                        break;
                    case 3:
                        षग़य़ख r7 = RoomSettingsActivity.f٤٣٢٧;
                        context.m٤١٩٣();
                        break;
                    case 4:
                        षग़य़ख r1 = RoomSettingsActivity.f٤٣٢٧;
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivity(new Intent(context, RoomPlayTipActivity.class));
                        break;
                    case 5:
                        षग़य़ख r2 = RoomSettingsActivity.f٤٣٢٧;
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivity(new Intent(context, RoomTopicActivity.class));
                        break;
                    default:
                        RoomInfo roomInfo = context.f٤٣٣٤;
                        if (roomInfo == null || (backPic = roomInfo.getBackPic()) == null) {
                            backPic = "";
                        }
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(backPic, "backPic");
                        Intent intent = new Intent(context, RoomSelectBackgroundActivity.class);
                        intent.putExtra("BACK_PIC_INDEX", backPic);
                        context.startActivityForResult(intent, 2);
                        break;
                }
            }
        });
        m٤١٩٥().toolbar.setOnRightTitleClickListener(new C٣٤٢٨(this, i4));
        final int i5 = 1;
        m٤١٩٥().tvTitleRoomModel.setOnClickListener(new View.OnClickListener(this) { // from class: भॻओम.ॿशऔठ

            public final /* synthetic */ RoomSettingsActivity f١٢٦٣٠;

            {
                this.f١٢٦٣٠ = this;
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                String backPic;
                Context context = this.f١٢٦٣٠;
                switch (i5) {
                    case 0:
                        षग़य़ख r4 = RoomSettingsActivity.f٤٣٢٧;
                        context.getDialogManager().ॿशऔठ(context.getString(R.string.la), (List) context.f٤٣٣٠.getValue());
                        break;
                    case 1:
                        षग़य़ख r5 = RoomSettingsActivity.f٤٣٢٧;
                        context.m٤١٩٣();
                        break;
                    case 2:
                        षग़य़ख r6 = RoomSettingsActivity.f٤٣٢٧;
                        context.m٤١٩٣();
                        break;
                    case 3:
                        षग़य़ख r7 = RoomSettingsActivity.f٤٣٢٧;
                        context.m٤١٩٣();
                        break;
                    case 4:
                        षग़य़ख r1 = RoomSettingsActivity.f٤٣٢٧;
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivity(new Intent(context, RoomPlayTipActivity.class));
                        break;
                    case 5:
                        षग़य़ख r2 = RoomSettingsActivity.f٤٣٢٧;
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivity(new Intent(context, RoomTopicActivity.class));
                        break;
                    default:
                        RoomInfo roomInfo = context.f٤٣٣٤;
                        if (roomInfo == null || (backPic = roomInfo.getBackPic()) == null) {
                            backPic = "";
                        }
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(backPic, "backPic");
                        Intent intent = new Intent(context, RoomSelectBackgroundActivity.class);
                        intent.putExtra("BACK_PIC_INDEX", backPic);
                        context.startActivityForResult(intent, 2);
                        break;
                }
            }
        });
        final int i6 = 2;
        m٤١٩٥().tvRoomModel.setOnClickListener(new View.OnClickListener(this) { // from class: भॻओम.ॿशऔठ

            public final /* synthetic */ RoomSettingsActivity f١٢٦٣٠;

            {
                this.f١٢٦٣٠ = this;
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                String backPic;
                Context context = this.f١٢٦٣٠;
                switch (i6) {
                    case 0:
                        षग़य़ख r4 = RoomSettingsActivity.f٤٣٢٧;
                        context.getDialogManager().ॿशऔठ(context.getString(R.string.la), (List) context.f٤٣٣٠.getValue());
                        break;
                    case 1:
                        षग़य़ख r5 = RoomSettingsActivity.f٤٣٢٧;
                        context.m٤١٩٣();
                        break;
                    case 2:
                        षग़य़ख r6 = RoomSettingsActivity.f٤٣٢٧;
                        context.m٤١٩٣();
                        break;
                    case 3:
                        षग़य़ख r7 = RoomSettingsActivity.f٤٣٢٧;
                        context.m٤١٩٣();
                        break;
                    case 4:
                        षग़य़ख r1 = RoomSettingsActivity.f٤٣٢٧;
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivity(new Intent(context, RoomPlayTipActivity.class));
                        break;
                    case 5:
                        षग़य़ख r2 = RoomSettingsActivity.f٤٣٢٧;
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivity(new Intent(context, RoomTopicActivity.class));
                        break;
                    default:
                        RoomInfo roomInfo = context.f٤٣٣٤;
                        if (roomInfo == null || (backPic = roomInfo.getBackPic()) == null) {
                            backPic = "";
                        }
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(backPic, "backPic");
                        Intent intent = new Intent(context, RoomSelectBackgroundActivity.class);
                        intent.putExtra("BACK_PIC_INDEX", backPic);
                        context.startActivityForResult(intent, 2);
                        break;
                }
            }
        });
        final int i7 = 3;
        m٤١٩٥().icRoomModel.setOnClickListener(new View.OnClickListener(this) { // from class: भॻओम.ॿशऔठ

            public final /* synthetic */ RoomSettingsActivity f١٢٦٣٠;

            {
                this.f١٢٦٣٠ = this;
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                String backPic;
                Context context = this.f١٢٦٣٠;
                switch (i7) {
                    case 0:
                        षग़य़ख r4 = RoomSettingsActivity.f٤٣٢٧;
                        context.getDialogManager().ॿशऔठ(context.getString(R.string.la), (List) context.f٤٣٣٠.getValue());
                        break;
                    case 1:
                        षग़य़ख r5 = RoomSettingsActivity.f٤٣٢٧;
                        context.m٤١٩٣();
                        break;
                    case 2:
                        षग़य़ख r6 = RoomSettingsActivity.f٤٣٢٧;
                        context.m٤١٩٣();
                        break;
                    case 3:
                        षग़य़ख r7 = RoomSettingsActivity.f٤٣٢٧;
                        context.m٤١٩٣();
                        break;
                    case 4:
                        षग़य़ख r1 = RoomSettingsActivity.f٤٣٢٧;
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivity(new Intent(context, RoomPlayTipActivity.class));
                        break;
                    case 5:
                        षग़य़ख r2 = RoomSettingsActivity.f٤٣٢٧;
                        Intrinsics.checkNotNullParameter(context, "context");
                        context.startActivity(new Intent(context, RoomTopicActivity.class));
                        break;
                    default:
                        RoomInfo roomInfo = context.f٤٣٣٤;
                        if (roomInfo == null || (backPic = roomInfo.getBackPic()) == null) {
                            backPic = "";
                        }
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(backPic, "backPic");
                        Intent intent = new Intent(context, RoomSelectBackgroundActivity.class);
                        intent.putExtra("BACK_PIC_INDEX", backPic);
                        context.startActivityForResult(intent, 2);
                        break;
                }
            }
        });
        back(m٤١٩٥().toolbar);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        super.onDestroy();
        io.reactivex.disposables.षग़य़ख r0 = this.f٤٣٢٩;
        if (r0 != null) {
            if (r0.isDisposed()) {
                r0 = null;
            }
            if (r0 != null) {
                r0.dispose();
            }
        }
        this.f٤٣٢٩ = null;
        AudienceConfigManager.bindRoomConfig(m٤١٨٩());
        DemoCache.saveAudienceRoomConfig(m٤١٨٩());
    }

    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public final void onPhotoCancel(String str) {
        Intrinsics.checkNotNullParameter(str, "requestTag");
    }

    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public final void onPhotoResult(String str, ArrayList<LocalMedia> arrayList) {
        Intrinsics.checkNotNullParameter(str, "requestTag");
        if (Intrinsics.ओथऱछ(str, ((com.tongdaxing.erban.libcommon.base.ओथऱछ) this).TAG)) {
            if (arrayList == null || arrayList.isEmpty() || arrayList.get(0) == null) {
                toast(getString(R.string.picker_image_error));
                return;
            }
            LocalMedia localMedia = (LocalMedia) arrayList.get(0);
            if (localMedia == null) {
                toast(getString(R.string.picker_image_error));
                return;
            }
            String availablePath = localMedia.getAvailablePath();
            if (availablePath.equals(localMedia.getPath())) {
                String realPath = localMedia.getRealPath();
                availablePath = (realPath == null || realPath.length() == 0) ? localMedia.getPath() : localMedia.getRealPath();
            }
            getDialogManager().अधबह();
            IFileCore core = CoreManager.getCore(IFileCore.class);
            File file = new File(availablePath);
            String str2 = ((com.tongdaxing.erban.libcommon.base.ओथऱछ) this).TAG;
            Intrinsics.checkNotNullExpressionValue(str2, "TAG");
            core.upload(file, (String) null, str2, 1);
        }
    }

    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public final void onUpload(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "requestTag");
        if (Intrinsics.ओथऱछ(str, ((com.tongdaxing.erban.libcommon.base.ओथऱछ) this).TAG)) {
            getDialogManager().षग़य़ख();
            if (str2 == null) {
                RoomInfo roomInfo = this.f٤٣٣٤;
                str2 = roomInfo != null ? roomInfo.getAvatar() : null;
            }
            this.f٤٣٣٢ = str2;
        }
    }

    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public final void onUploadFail(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "requestTag");
        if (Intrinsics.ओथऱछ(str, ((com.tongdaxing.erban.libcommon.base.ओथऱछ) this).TAG)) {
            getDialogManager().षग़य़ख();
            toast(getString(R.string.upload_failed));
        }
    }

    public final void updateRoomInfoSuccess(RoomInfo roomInfo) {
        if (roomInfo != null) {
            AvRoomDataManager.get().setRoomInfo(roomInfo);
            this.f٤٣٣٤ = roomInfo;
            m٤١٩٤();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final AudienceRoomConfig m٤١٨٩() {
        return (AudienceRoomConfig) this.f٤٣٣٣.getValue();
    }

    @Override // p٠٢٦.InterfaceC٢٥٢٦
    public final void mo٨٥٦٧(int i) throws IllegalStateException, IllegalArgumentException {
        if (i != BaseUrl.ROOM_MODEL_RULE_TYPE_NORMAL) {
            showDialogFragment(C٢٥٢٣.m٨٥٦٠(i));
            return;
        }
        C٢٥٢٣ r3 = C٢٥٢٣.m٨٥٦٠(i);
        r3.f٩٩٩٤ = new C٣٠٧٠(this, 7);
        showDialogFragment(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.room.dialog.roomModel.RoomModelDialog] */
    public final void m٤١٩٢() {
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        if (roomInfo != null) {
            long roomId = roomInfo.getRoomId();
            Number numberValueOf = Long.valueOf(roomId);
            if (roomId <= 0) {
                numberValueOf = null;
            }
            if (numberValueOf != null) {
                long jLongValue = numberValueOf.longValue();
                ईॽॺड r2 = RoomModelDialog.f٥٧٤٠;
                RoomModelUserInfo roomModelUserInfo = new RoomModelUserInfo();
                roomModelUserInfo.setRoomId(jLongValue);
                roomModelUserInfo.setRoomMode(-1);
                roomModelUserInfo.setSeatCount(-1);
                roomModelUserInfo.setRoomOwner(AvRoomDataManager.get().isRoomOwner());
                roomModelUserInfo.setRoomOpen(true);
                roomModelUserInfo.setUpdate(true);
                r2.getClass();
                ?? r0 = ईॽॺड.अरचॶ(roomModelUserInfo);
                Intrinsics.checkNotNullParameter(this, "delegate");
                r0.f٥٧٥١ = this;
                showDialogFragment(r0);
            }
        }
    }

    public final void m٤١٩٣() throws IllegalStateException, IllegalArgumentException {
        RoomInfo roomInfo = this.f٤٣٣٤;
        Integer numValueOf = roomInfo != null ? Integer.valueOf(roomInfo.getRoomType()) : null;
        if (numValueOf != null && numValueOf.intValue() == 3) {
            FirebaseStatisticManager.onFirebaseEvent("click_room_mode_count");
            m٤١٩٢();
        } else {
            if (numValueOf != null && numValueOf.intValue() == 6) {
                return;
            }
            if ((numValueOf != null && numValueOf.intValue() == 10) || numValueOf == null || numValueOf.intValue() != 8) {
                return;
            }
            MultiMicroApplySettingsDialog.f٤٤٢٥.getClass();
            showDialogFragment(new MultiMicroApplySettingsDialog());
        }
    }

    public final void m٤١٩٤() {
        String backPic;
        String title;
        CharSequence charSequence;
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        this.f٤٣٣٤ = currentRoomInfo;
        int roomType = currentRoomInfo != null ? currentRoomInfo.getRoomType() : -1;
        if (roomType == 3) {
            ॺलऎऑ.ढऒॶख़(m٤١٩٥().rlRoomTopic);
            ॺलऎऑ.ढऒॶख़(m٤١٩٥().lineRoomTip);
            AppCompatTextView appCompatTextView = m٤١٩٥().tvRoomModel;
            RoomInfo roomInfo = this.f٤٣٣٤;
            appCompatTextView.setText(RoomModelItemInfo.getNameRes(roomInfo != null ? roomInfo.getRoomMode() : 0));
        } else if (roomType == 6) {
            ॺलऎऑ.ङछॿश(m٤١٩٥().gVideo);
            ॺलऎऑ.ङछॿश(m٤١٩٥().gBg);
            ॺलऎऑ.ङछॿश(m٤١٩٥().rlRoomTopic);
            ॺलऎऑ.ङछॿश(m٤١٩٥().lineRoomTip);
        } else if (roomType == 8) {
            ॺलऎऑ.ङछॿश(m٤١٩٥().gBg);
            ॺलऎऑ.ङछॿश(m٤١٩٥().rlRoomTopic);
            ॺलऎऑ.ङछॿश(m٤١٩٥().lineRoomTip);
            RoomInfo roomInfo2 = this.f٤٣٣٤;
            Integer numValueOf = roomInfo2 != null ? Integer.valueOf(roomInfo2.getSeats()) : null;
            if (numValueOf != null && numValueOf.intValue() == 4) {
                m٤١٩٥().tvRoomModel.setText(getString(R.string.live_prepare_four_seats));
            } else if (numValueOf != null && numValueOf.intValue() == 6) {
                m٤١٩٥().tvRoomModel.setText(getString(R.string.live_prepare_six_seats));
            } else if (numValueOf != null && numValueOf.intValue() == 9) {
                m٤١٩٥().tvRoomModel.setText(getString(R.string.live_prepare_nine_seats));
            }
        }
        RoomInfo roomInfo3 = this.f٤٣٣٤;
        this.f٤٣٣٢ = roomInfo3 != null ? roomInfo3.getAvatar() : null;
        RoomInfo roomInfo4 = this.f٤٣٣٤;
        CharSequence charSequence2 = "";
        if (roomInfo4 == null || (backPic = roomInfo4.getBackPic()) == null) {
            backPic = "";
        }
        this.f٤٣٣٥ = backPic;
        AppCompatEditText appCompatEditText = m٤١٩٥().nameEdit;
        RoomInfo roomInfo5 = this.f٤٣٣٤;
        if (roomInfo5 == null || (title = roomInfo5.getTitle()) == null) {
            title = "";
        }
        appCompatEditText.setText(title);
        AppCompatEditText appCompatEditText2 = m٤١٩٥().pwdEdit;
        RoomInfo roomInfo6 = this.f٤٣٣٤;
        if (roomInfo6 != null && (charSequence = roomInfo6.roomPwd) != null) {
            charSequence2 = charSequence;
        }
        appCompatEditText2.setText(charSequence2);
        RoomInfo roomInfo7 = this.f٤٣٣٤;
        this.f٤٣٣١ = roomInfo7 != null ? roomInfo7.getGiftEffectSwitch() : 1;
        m٤١٩٥().sbSmallGiftEffect.setChecked(this.f٤٣٣١ == 0);
        SwitchButton switchButton = m٤١٩٥().sbBlockChatZone;
        RoomInfo roomInfo8 = this.f٤٣٣٤;
        switchButton.setChecked(roomInfo8 != null ? roomInfo8.isOpenedPublicChatSwitch() : false);
        m٤١٩٥().sbRoomEntryInformation.setChecked(m٤١٨٩().getRoomEntryInformationNotice());
    }

    public final ActivityRoomSettingBinding m٤١٩٥() {
        return this.f٤٣٣٦.ओथऱछ(this, f٤٣٢٨[0]);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }

    @Override // p٠٢٦.InterfaceC٢٥٢٦
    public final void mo٨٥٦٦(int i, int i2) {
    }
}