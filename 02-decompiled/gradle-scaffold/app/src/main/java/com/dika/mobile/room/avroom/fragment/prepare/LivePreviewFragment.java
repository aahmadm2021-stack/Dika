package com.dika.mobile.room.avroom.fragment.prepare;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.util.Log;
import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.AbstractActivityC٠٦٤٤;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC٠٦٤٧;
import androidx.room.coroutines.C٠٨٧٠;
import com.blankj.utilcode.util.C١٣٠٧;
import com.dika.mobile.base.fragment.AbstractC١٤٥٣;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥;
import com.dika.mobile.room.RoomFrameActivity;
import com.dika.mobile.room.avroom.dialog.background.RoomSelectBackgroundDialog;
import com.dika.mobile.room.avroom.fragment.prepare.LivePreviewFragment;
import com.dika.mobile.room.avroom.widget.dialog.C١٥٣١;
import com.dika.mobile.room.avroom.widget.room.ViewOnClickListenerC١٥٧٢;
import com.dika.mobile.room.avroom.widget.seat.SeatsView;
import com.dika.mobile.room.dialog.roomModel.RoomModelDialog;
import com.dika.mobile.room.presenter.frame.RoomFramePresenter;
import com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣;
import com.dika.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.dika.mobile.ui.web.activity.CommonWebViewActivity;
import com.dika.mobile.ui.widget.AnimationPlayerView;
import com.google.android.gms.measurement.internal.C٢٠٨٨;
import com.google.android.material.internal.C٢٢٥٨;
import com.hi.dhl.binding.databind.षग़य़ख;
import com.juxiao.library_utils.log.LogUtil;
import com.luck.picture.lib.entity.LocalMedia;
import com.netease.nimlib.team.ओथऱछ;
import com.tongdaxing.erban.databinding.FragmentLivePreviewBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.base.ञड़ख़ॡ;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.erban.libcommon.glide.रझॵऋ;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.BanAnchorReasonEnum;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.prepare.BanAnchorInfo;
import com.tongdaxing.xchat_core.bean.room.prepare.LivePrepareInfo;
import com.tongdaxing.xchat_core.bean.room.prepare.RoomPreviewInfo;
import com.tongdaxing.xchat_core.bean.room.prepare.VideoRoomAuthStatusInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelItemInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelLightInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelUserInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_core.faceu.FaceUnityDownloader;
import com.tongdaxing.xchat_core.faceu.repo.FaceBeautySource;
import com.tongdaxing.xchat_core.faceu.surface.SurfaceSource;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_core.photo.IPhotoCore;
import com.tongdaxing.xchat_core.photo.IPhotoCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.jvm.internal.दॾउऑ;
import kotlin.reflect.ऴइवम;
import kotlin.ॺटॸऎ;
import p٠٠٩.C٢٤٠٥;
import p٠٠٩.C٢٤٠٦;
import p٠٠٩.C٢٤٠٧;
import p٠٠٩.InterfaceC٢٤٠٣;
import p٠١٥.AbstractC٢٤٢٧;
import p٠١٨.AbstractC٢٤٤٠;
import p٠٢٦.C٢٥٢٣;
import p٠٢٦.InterfaceC٢٥٢٦;
import p٢٢٤.C٣٥٧٩;
import p٢٦٢.DialogInterfaceOnDismissListenerC٣٧٧٨;
import p٣٣٨.C٤٢٣٣;
import आॻख़ऱ.ईॽॺड;

@CreatePresenter(VideoRoomDetailPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Self / Owner View, Host / Room Owner vs Audience
 * Self / Owner View Signals: getCurrentUserId
 * Domain Role Signals: isRoomOwner
 * Key Role Branches:
 *   - L1704 [Host / Master / Slave]: if (!AvRoomDataManager.get().isRoomOwner() || currentRoomInfo.getType() != i) {
 */
public final class LivePreviewFragment extends AbstractKeyEventCallbackC١٤٤٥<InterfaceC١٦٤٣, VideoRoomDetailPresenter> implements InterfaceC١٦٤٣, InterfaceC٢٥٢٦ {

    public static final /* synthetic */ ऴइवम[] f٤٥٧٣;

    public static final ईॽॺड f٤٥٧٤;

    public C٢٤٠٥ f٤٥٧٥;

    public int f٤٥٧٨;

    public int f٤٥٧٩;

    public List f٤٥٨٠;

    public boolean f٤٥٨١;

    public List f٤٥٨٣;

    public long f٤٥٨٧;

    public int f٤٥٨٩;

    public int f٤٥٩١;

    public int f٤٥٩٥;

    public int f٤٥٩٦;

    public boolean f٤٦٠٠;

    public final थछबॼ f٤٥٩٣ = new थछबॼ();

    public final षग़य़ख f٤٦٠٢ = new षग़य़ख(FragmentLivePreviewBinding.class, this);

    public final Integer[] f٤٥٩٤ = {0, 1, 2};

    public String f٤٥٩٩ = "";

    public String f٤٥٨٤ = "";

    public boolean f٤٥٨٨ = true;

    public int f٤٥٨٢ = 6;

    public int f٤٥٧٦ = 1;

    public String f٤٥٩٨ = "0";

    public String f٤٦٠١ = "";

    public int f٤٥٩٧ = 1;

    public String f٤٥٨٦ = "0";

    public String f٤٥٧٧ = "";

    public String f٤٥٩٠ = "";

    public final Object f٤٥٨٥ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٠٨٧٠(this, 26));

    public C٢٤٠٧ f٤٥٩٢ = new C٢٤٠٧(this);

    static {
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(LivePreviewFragment.class, "_delegate", "get_delegate()Lcom/dika/mobile/room/avroom/fragment/prepare/LivePreviewFragmentDelegate;", 0);
        दॾउऑ r2 = छऎएध.ओथऱछ;
        r2.getClass();
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(LivePreviewFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentLivePreviewBinding;", 0);
        r2.getClass();
        f٤٥٧٣ = new ऴइवम[]{mutablePropertyReference1Impl, propertyReference1Impl};
        f٤٥٧٤ = new ईॽॺड();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m٤٤٧٠(LivePreviewFragment livePreviewFragment) {
        int i = CommonWebViewActivity.f٦٩٧٤;
        Context context = livePreviewFragment.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        AbstractC٢٤٢٧.m٨٢٤٢(context, BaseUrl.getAnchorAuthenticationUrl());
        AbstractActivityC٠٦٤٤ activity = livePreviewFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static void m٤٤٧١(LivePreviewFragment livePreviewFragment) {
        int i = CommonWebViewActivity.f٦٩٧٤;
        Context context = livePreviewFragment.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        AbstractC٢٤٢٧.m٨٢٤٢(context, BaseUrl.getUserAgreementUrl());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m٤٤٧٢(LivePreviewFragment livePreviewFragment) {
        IPhotoCore core = CoreManager.getCore(IPhotoCore.class);
        if (core != null) {
            core.pickFromGalleryWithCrop(livePreviewFragment.getContext(), 1, 1, ((ञड़ख़ॡ) livePreviewFragment).TAG);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m٤٤٧٣(LivePreviewFragment livePreviewFragment) {
        IPhotoCore core = CoreManager.getCore(IPhotoCore.class);
        if (core != null) {
            core.pickFromCameraWithCrop(livePreviewFragment.getContext(), 1, 1, ((ञड़ख़ॡ) livePreviewFragment).TAG);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.gt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initiate() {
        SurfaceSource.INSTANCE.setAgoraBeauty(m٤٤٩٥().localVideoView);
        m٤٤٩٧(0);
        getDialogManager().छऎएध(getString(R.string.waiting_text), false, (DialogInterfaceOnDismissListenerC٣٧٧٨) null);
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٨٠١();
        ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٩٠();
        m٤٤٩٥().tvAgreement.setText(Html.fromHtml(getString(R.string.live_agreement)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        FaceBeautySource.INSTANCE.detachLocalVideo(m٤٤٩٥().localVideoView);
        Object activity = getActivity();
        RoomFrameActivity roomFrameActivity = activity instanceof RoomFrameActivity ? (RoomFrameActivity) activity : null;
        if (roomFrameActivity != null) {
            ((List) roomFrameActivity.f٤٢٤٣.getValue()).remove(this.f٤٥٧٥);
        }
        m٤٤٩٥().etLiveTitle.removeTextChangedListener(this.f٤٥٩٢);
        this.f٤٥٩٢ = null;
        this.f٤٥٧٥ = null;
        super.onDestroyView();
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void onGetRoomModelInfoResult(RoomModelInfo roomModelInfo) {
        if (roomModelInfo != null) {
            int i = roomModelInfo.selectedRoomMode;
            this.f٤٥٩٥ = i;
            int i2 = roomModelInfo.lightMode;
            this.f٤٥٧٦ = i2;
            int i3 = roomModelInfo.seats;
            this.f٤٥٧٩ = i3;
            this.f٤٥٨٠ = roomModelInfo.modeInfoList;
            this.f٤٥٩١ = i;
            this.f٤٥٩٧ = i2;
            this.f٤٥٩٦ = i3;
        }
        m٤٤٨٨();
    }

    public final void onPause() {
        super.onPause();
        RtcEngineManager.get().startPreview(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public final void onPhotoResult(String str, ArrayList<LocalMedia> arrayList) {
        Intrinsics.checkNotNullParameter(str, "requestTag");
        if (Intrinsics.ओथऱछ(str, ((ञड़ख़ॡ) this).TAG)) {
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
            String str2 = ((ञड़ख़ॡ) this).TAG;
            Intrinsics.checkNotNullExpressionValue(str2, "TAG");
            core.upload(file, (String) null, str2, 1);
        }
    }

    public final void onResume() {
        super.onResume();
        RtcEngineManager.get().startPreview(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final void onSetListener() {
        final int i = 6;
        m٤٤٩٥().toolbar.setOnBackBtnListener(new View.OnClickListener(this) { // from class: अऍबऐ.ओथऱछ

            public final /* synthetic */ LivePreviewFragment f٩٤٠٧;

            {
                this.f٩٤٠٧ = this;
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.fragment.app.Fragment, androidx.fragment.app.ऴइवम, com.dika.mobile.room.avroom.dialog.background.RoomSelectBackgroundDialog] */
            /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, kotlin.ॿशऔठ] */
            /* JADX WARN: Type inference failed for: r1v0, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.ईॽॺड, com.dika.mobile.room.avroom.fragment.prepare.LivePreviewFragment, java.lang.Object] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void onClick(View view) throws IllegalStateException {
                ?? r1 = this.f٩٤٠٧;
                switch (i) {
                    case 0:
                        r1.m٤٤٩٢(r1.f٤٥٨٢);
                        break;
                    case 1:
                        ईॽॺड r7 = LivePreviewFragment.f٤٥٧٤;
                        C١٥٣١.f٤٨٩٥.getClass();
                        r1.showDialogFragment(new C١٥٣١());
                        break;
                    case 2:
                        ईॽॺड r8 = LivePreviewFragment.f٤٥٧٤;
                        r1.f٤٥٨٨ = !r1.m٤٤٩٥().tvLianMicro.isSelected();
                        r1.m٤٤٩٥().tvLianMicro.setSelected(r1.f٤٥٨٨);
                        break;
                    case 3:
                        int i2 = r1.f٤٥٩٥;
                        if (i2 > 0 && i2 != 1) {
                            C١٣٠٧.m٣٥٤١(r1.getString(R.string.room_model_cant_set_background), new Object[0]);
                        } else {
                            long j = r1.f٤٥٨٧;
                            String str = r1.f٤٥٩٨;
                            Intrinsics.checkNotNullParameter(str, "backPic");
                            ?? roomSelectBackgroundDialog = new RoomSelectBackgroundDialog();
                            Bundle bundle = new Bundle();
                            bundle.putLong("roomId", j);
                            bundle.putString("BACK_PIC_INDEX", str);
                            roomSelectBackgroundDialog.setArguments(bundle);
                            roomSelectBackgroundDialog.f٤٤٣٧ = new C٢٢٥٨(r1, 19);
                            r1.showDialogFragment(roomSelectBackgroundDialog);
                        }
                        break;
                    case 4:
                        ईॽॺड r9 = LivePreviewFragment.f٤٥٧٤;
                        FirebaseStatisticManager.onFirebaseEvent("click_room_mode_count");
                        r1.m٤٤٨٥();
                        break;
                    case 5:
                        ईॽॺड r10 = LivePreviewFragment.f٤٥٧٤;
                        r1.showDialogFragment(new C٤٢٣٣());
                        break;
                    case 6:
                        ईॽॺड r11 = LivePreviewFragment.f٤٥٧٤;
                        r1.finish();
                        break;
                    case 7:
                        ईॽॺड r0 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(0);
                        break;
                    case 8:
                        ईॽॺड r12 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(1);
                        break;
                    case 9:
                        ईॽॺड r13 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(2);
                        break;
                    case 10:
                        ईॽॺड r14 = LivePreviewFragment.f٤٥٧٤;
                        r1.getDialogManager().ॿशऔठ(r1.getString(R.string.la), (List) r1.f٤٥٨٥.getValue());
                        break;
                    default:
                        LivePreviewFragment.m٤٤٧١(r1);
                        break;
                }
            }
        });
        m٤٤٩٥().tvCameraFlip.setOnClickListener(new ViewOnClickListenerC١٥٧٢(1));
        final int i2 = 10;
        m٤٤٩٥().ivCover.setOnClickListener(new View.OnClickListener(this) { // from class: अऍबऐ.ओथऱछ

            public final /* synthetic */ LivePreviewFragment f٩٤٠٧;

            {
                this.f٩٤٠٧ = this;
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.fragment.app.Fragment, androidx.fragment.app.ऴइवम, com.dika.mobile.room.avroom.dialog.background.RoomSelectBackgroundDialog] */
            /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, kotlin.ॿशऔठ] */
            /* JADX WARN: Type inference failed for: r1v0, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.ईॽॺड, com.dika.mobile.room.avroom.fragment.prepare.LivePreviewFragment, java.lang.Object] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void onClick(View view) throws IllegalStateException {
                ?? r1 = this.f٩٤٠٧;
                switch (i2) {
                    case 0:
                        r1.m٤٤٩٢(r1.f٤٥٨٢);
                        break;
                    case 1:
                        ईॽॺड r7 = LivePreviewFragment.f٤٥٧٤;
                        C١٥٣١.f٤٨٩٥.getClass();
                        r1.showDialogFragment(new C١٥٣١());
                        break;
                    case 2:
                        ईॽॺड r8 = LivePreviewFragment.f٤٥٧٤;
                        r1.f٤٥٨٨ = !r1.m٤٤٩٥().tvLianMicro.isSelected();
                        r1.m٤٤٩٥().tvLianMicro.setSelected(r1.f٤٥٨٨);
                        break;
                    case 3:
                        int i3 = r1.f٤٥٩٥;
                        if (i3 > 0 && i3 != 1) {
                            C١٣٠٧.m٣٥٤١(r1.getString(R.string.room_model_cant_set_background), new Object[0]);
                        } else {
                            long j = r1.f٤٥٨٧;
                            String str = r1.f٤٥٩٨;
                            Intrinsics.checkNotNullParameter(str, "backPic");
                            ?? roomSelectBackgroundDialog = new RoomSelectBackgroundDialog();
                            Bundle bundle = new Bundle();
                            bundle.putLong("roomId", j);
                            bundle.putString("BACK_PIC_INDEX", str);
                            roomSelectBackgroundDialog.setArguments(bundle);
                            roomSelectBackgroundDialog.f٤٤٣٧ = new C٢٢٥٨(r1, 19);
                            r1.showDialogFragment(roomSelectBackgroundDialog);
                        }
                        break;
                    case 4:
                        ईॽॺड r9 = LivePreviewFragment.f٤٥٧٤;
                        FirebaseStatisticManager.onFirebaseEvent("click_room_mode_count");
                        r1.m٤٤٨٥();
                        break;
                    case 5:
                        ईॽॺड r10 = LivePreviewFragment.f٤٥٧٤;
                        r1.showDialogFragment(new C٤٢٣٣());
                        break;
                    case 6:
                        ईॽॺड r11 = LivePreviewFragment.f٤٥٧٤;
                        r1.finish();
                        break;
                    case 7:
                        ईॽॺड r0 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(0);
                        break;
                    case 8:
                        ईॽॺड r12 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(1);
                        break;
                    case 9:
                        ईॽॺड r13 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(2);
                        break;
                    case 10:
                        ईॽॺड r14 = LivePreviewFragment.f٤٥٧٤;
                        r1.getDialogManager().ॿशऔठ(r1.getString(R.string.la), (List) r1.f٤٥٨٥.getValue());
                        break;
                    default:
                        LivePreviewFragment.m٤٤٧١(r1);
                        break;
                }
            }
        });
        final int i3 = 11;
        m٤٤٩٥().tvAgreement.setOnClickListener(new View.OnClickListener(this) { // from class: अऍबऐ.ओथऱछ

            public final /* synthetic */ LivePreviewFragment f٩٤٠٧;

            {
                this.f٩٤٠٧ = this;
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.fragment.app.Fragment, androidx.fragment.app.ऴइवम, com.dika.mobile.room.avroom.dialog.background.RoomSelectBackgroundDialog] */
            /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, kotlin.ॿशऔठ] */
            /* JADX WARN: Type inference failed for: r1v0, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.ईॽॺड, com.dika.mobile.room.avroom.fragment.prepare.LivePreviewFragment, java.lang.Object] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void onClick(View view) throws IllegalStateException {
                ?? r1 = this.f٩٤٠٧;
                switch (i3) {
                    case 0:
                        r1.m٤٤٩٢(r1.f٤٥٨٢);
                        break;
                    case 1:
                        ईॽॺड r7 = LivePreviewFragment.f٤٥٧٤;
                        C١٥٣١.f٤٨٩٥.getClass();
                        r1.showDialogFragment(new C١٥٣١());
                        break;
                    case 2:
                        ईॽॺड r8 = LivePreviewFragment.f٤٥٧٤;
                        r1.f٤٥٨٨ = !r1.m٤٤٩٥().tvLianMicro.isSelected();
                        r1.m٤٤٩٥().tvLianMicro.setSelected(r1.f٤٥٨٨);
                        break;
                    case 3:
                        int i4 = r1.f٤٥٩٥;
                        if (i4 > 0 && i4 != 1) {
                            C١٣٠٧.m٣٥٤١(r1.getString(R.string.room_model_cant_set_background), new Object[0]);
                        } else {
                            long j = r1.f٤٥٨٧;
                            String str = r1.f٤٥٩٨;
                            Intrinsics.checkNotNullParameter(str, "backPic");
                            ?? roomSelectBackgroundDialog = new RoomSelectBackgroundDialog();
                            Bundle bundle = new Bundle();
                            bundle.putLong("roomId", j);
                            bundle.putString("BACK_PIC_INDEX", str);
                            roomSelectBackgroundDialog.setArguments(bundle);
                            roomSelectBackgroundDialog.f٤٤٣٧ = new C٢٢٥٨(r1, 19);
                            r1.showDialogFragment(roomSelectBackgroundDialog);
                        }
                        break;
                    case 4:
                        ईॽॺड r9 = LivePreviewFragment.f٤٥٧٤;
                        FirebaseStatisticManager.onFirebaseEvent("click_room_mode_count");
                        r1.m٤٤٨٥();
                        break;
                    case 5:
                        ईॽॺड r10 = LivePreviewFragment.f٤٥٧٤;
                        r1.showDialogFragment(new C٤٢٣٣());
                        break;
                    case 6:
                        ईॽॺड r11 = LivePreviewFragment.f٤٥٧٤;
                        r1.finish();
                        break;
                    case 7:
                        ईॽॺड r0 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(0);
                        break;
                    case 8:
                        ईॽॺड r12 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(1);
                        break;
                    case 9:
                        ईॽॺड r13 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(2);
                        break;
                    case 10:
                        ईॽॺड r14 = LivePreviewFragment.f٤٥٧٤;
                        r1.getDialogManager().ॿशऔठ(r1.getString(R.string.la), (List) r1.f٤٥٨٥.getValue());
                        break;
                    default:
                        LivePreviewFragment.m٤٤٧١(r1);
                        break;
                }
            }
        });
        m٤٤٩٥().etLiveTitle.addTextChangedListener(this.f٤٥٩٢);
        final int i4 = 0;
        m٤٤٩٥().tvStartLive.setOnClickListener(new View.OnClickListener(this) { // from class: अऍबऐ.ओथऱछ

            public final /* synthetic */ LivePreviewFragment f٩٤٠٧;

            {
                this.f٩٤٠٧ = this;
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.fragment.app.Fragment, androidx.fragment.app.ऴइवम, com.dika.mobile.room.avroom.dialog.background.RoomSelectBackgroundDialog] */
            /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, kotlin.ॿशऔठ] */
            /* JADX WARN: Type inference failed for: r1v0, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.ईॽॺड, com.dika.mobile.room.avroom.fragment.prepare.LivePreviewFragment, java.lang.Object] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void onClick(View view) throws IllegalStateException {
                ?? r1 = this.f٩٤٠٧;
                switch (i4) {
                    case 0:
                        r1.m٤٤٩٢(r1.f٤٥٨٢);
                        break;
                    case 1:
                        ईॽॺड r7 = LivePreviewFragment.f٤٥٧٤;
                        C١٥٣١.f٤٨٩٥.getClass();
                        r1.showDialogFragment(new C١٥٣١());
                        break;
                    case 2:
                        ईॽॺड r8 = LivePreviewFragment.f٤٥٧٤;
                        r1.f٤٥٨٨ = !r1.m٤٤٩٥().tvLianMicro.isSelected();
                        r1.m٤٤٩٥().tvLianMicro.setSelected(r1.f٤٥٨٨);
                        break;
                    case 3:
                        int i5 = r1.f٤٥٩٥;
                        if (i5 > 0 && i5 != 1) {
                            C١٣٠٧.m٣٥٤١(r1.getString(R.string.room_model_cant_set_background), new Object[0]);
                        } else {
                            long j = r1.f٤٥٨٧;
                            String str = r1.f٤٥٩٨;
                            Intrinsics.checkNotNullParameter(str, "backPic");
                            ?? roomSelectBackgroundDialog = new RoomSelectBackgroundDialog();
                            Bundle bundle = new Bundle();
                            bundle.putLong("roomId", j);
                            bundle.putString("BACK_PIC_INDEX", str);
                            roomSelectBackgroundDialog.setArguments(bundle);
                            roomSelectBackgroundDialog.f٤٤٣٧ = new C٢٢٥٨(r1, 19);
                            r1.showDialogFragment(roomSelectBackgroundDialog);
                        }
                        break;
                    case 4:
                        ईॽॺड r9 = LivePreviewFragment.f٤٥٧٤;
                        FirebaseStatisticManager.onFirebaseEvent("click_room_mode_count");
                        r1.m٤٤٨٥();
                        break;
                    case 5:
                        ईॽॺड r10 = LivePreviewFragment.f٤٥٧٤;
                        r1.showDialogFragment(new C٤٢٣٣());
                        break;
                    case 6:
                        ईॽॺड r11 = LivePreviewFragment.f٤٥٧٤;
                        r1.finish();
                        break;
                    case 7:
                        ईॽॺड r0 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(0);
                        break;
                    case 8:
                        ईॽॺड r12 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(1);
                        break;
                    case 9:
                        ईॽॺड r13 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(2);
                        break;
                    case 10:
                        ईॽॺड r14 = LivePreviewFragment.f٤٥٧٤;
                        r1.getDialogManager().ॿशऔठ(r1.getString(R.string.la), (List) r1.f٤٥٨٥.getValue());
                        break;
                    default:
                        LivePreviewFragment.m٤٤٧١(r1);
                        break;
                }
            }
        });
        final int i5 = 1;
        m٤٤٩٥().tvBeauty.setOnClickListener(new View.OnClickListener(this) { // from class: अऍबऐ.ओथऱछ

            public final /* synthetic */ LivePreviewFragment f٩٤٠٧;

            {
                this.f٩٤٠٧ = this;
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.fragment.app.Fragment, androidx.fragment.app.ऴइवम, com.dika.mobile.room.avroom.dialog.background.RoomSelectBackgroundDialog] */
            /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, kotlin.ॿशऔठ] */
            /* JADX WARN: Type inference failed for: r1v0, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.ईॽॺड, com.dika.mobile.room.avroom.fragment.prepare.LivePreviewFragment, java.lang.Object] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void onClick(View view) throws IllegalStateException {
                ?? r1 = this.f٩٤٠٧;
                switch (i5) {
                    case 0:
                        r1.m٤٤٩٢(r1.f٤٥٨٢);
                        break;
                    case 1:
                        ईॽॺड r7 = LivePreviewFragment.f٤٥٧٤;
                        C١٥٣١.f٤٨٩٥.getClass();
                        r1.showDialogFragment(new C١٥٣١());
                        break;
                    case 2:
                        ईॽॺड r8 = LivePreviewFragment.f٤٥٧٤;
                        r1.f٤٥٨٨ = !r1.m٤٤٩٥().tvLianMicro.isSelected();
                        r1.m٤٤٩٥().tvLianMicro.setSelected(r1.f٤٥٨٨);
                        break;
                    case 3:
                        int i6 = r1.f٤٥٩٥;
                        if (i6 > 0 && i6 != 1) {
                            C١٣٠٧.m٣٥٤١(r1.getString(R.string.room_model_cant_set_background), new Object[0]);
                        } else {
                            long j = r1.f٤٥٨٧;
                            String str = r1.f٤٥٩٨;
                            Intrinsics.checkNotNullParameter(str, "backPic");
                            ?? roomSelectBackgroundDialog = new RoomSelectBackgroundDialog();
                            Bundle bundle = new Bundle();
                            bundle.putLong("roomId", j);
                            bundle.putString("BACK_PIC_INDEX", str);
                            roomSelectBackgroundDialog.setArguments(bundle);
                            roomSelectBackgroundDialog.f٤٤٣٧ = new C٢٢٥٨(r1, 19);
                            r1.showDialogFragment(roomSelectBackgroundDialog);
                        }
                        break;
                    case 4:
                        ईॽॺड r9 = LivePreviewFragment.f٤٥٧٤;
                        FirebaseStatisticManager.onFirebaseEvent("click_room_mode_count");
                        r1.m٤٤٨٥();
                        break;
                    case 5:
                        ईॽॺड r10 = LivePreviewFragment.f٤٥٧٤;
                        r1.showDialogFragment(new C٤٢٣٣());
                        break;
                    case 6:
                        ईॽॺड r11 = LivePreviewFragment.f٤٥٧٤;
                        r1.finish();
                        break;
                    case 7:
                        ईॽॺड r0 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(0);
                        break;
                    case 8:
                        ईॽॺड r12 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(1);
                        break;
                    case 9:
                        ईॽॺड r13 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(2);
                        break;
                    case 10:
                        ईॽॺड r14 = LivePreviewFragment.f٤٥٧٤;
                        r1.getDialogManager().ॿशऔठ(r1.getString(R.string.la), (List) r1.f٤٥٨٥.getValue());
                        break;
                    default:
                        LivePreviewFragment.m٤٤٧١(r1);
                        break;
                }
            }
        });
        final int i6 = 2;
        m٤٤٩٥().tvLianMicro.setOnClickListener(new View.OnClickListener(this) { // from class: अऍबऐ.ओथऱछ

            public final /* synthetic */ LivePreviewFragment f٩٤٠٧;

            {
                this.f٩٤٠٧ = this;
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.fragment.app.Fragment, androidx.fragment.app.ऴइवम, com.dika.mobile.room.avroom.dialog.background.RoomSelectBackgroundDialog] */
            /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, kotlin.ॿशऔठ] */
            /* JADX WARN: Type inference failed for: r1v0, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.ईॽॺड, com.dika.mobile.room.avroom.fragment.prepare.LivePreviewFragment, java.lang.Object] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void onClick(View view) throws IllegalStateException {
                ?? r1 = this.f٩٤٠٧;
                switch (i6) {
                    case 0:
                        r1.m٤٤٩٢(r1.f٤٥٨٢);
                        break;
                    case 1:
                        ईॽॺड r7 = LivePreviewFragment.f٤٥٧٤;
                        C١٥٣١.f٤٨٩٥.getClass();
                        r1.showDialogFragment(new C١٥٣١());
                        break;
                    case 2:
                        ईॽॺड r8 = LivePreviewFragment.f٤٥٧٤;
                        r1.f٤٥٨٨ = !r1.m٤٤٩٥().tvLianMicro.isSelected();
                        r1.m٤٤٩٥().tvLianMicro.setSelected(r1.f٤٥٨٨);
                        break;
                    case 3:
                        int i7 = r1.f٤٥٩٥;
                        if (i7 > 0 && i7 != 1) {
                            C١٣٠٧.m٣٥٤١(r1.getString(R.string.room_model_cant_set_background), new Object[0]);
                        } else {
                            long j = r1.f٤٥٨٧;
                            String str = r1.f٤٥٩٨;
                            Intrinsics.checkNotNullParameter(str, "backPic");
                            ?? roomSelectBackgroundDialog = new RoomSelectBackgroundDialog();
                            Bundle bundle = new Bundle();
                            bundle.putLong("roomId", j);
                            bundle.putString("BACK_PIC_INDEX", str);
                            roomSelectBackgroundDialog.setArguments(bundle);
                            roomSelectBackgroundDialog.f٤٤٣٧ = new C٢٢٥٨(r1, 19);
                            r1.showDialogFragment(roomSelectBackgroundDialog);
                        }
                        break;
                    case 4:
                        ईॽॺड r9 = LivePreviewFragment.f٤٥٧٤;
                        FirebaseStatisticManager.onFirebaseEvent("click_room_mode_count");
                        r1.m٤٤٨٥();
                        break;
                    case 5:
                        ईॽॺड r10 = LivePreviewFragment.f٤٥٧٤;
                        r1.showDialogFragment(new C٤٢٣٣());
                        break;
                    case 6:
                        ईॽॺड r11 = LivePreviewFragment.f٤٥٧٤;
                        r1.finish();
                        break;
                    case 7:
                        ईॽॺड r0 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(0);
                        break;
                    case 8:
                        ईॽॺड r12 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(1);
                        break;
                    case 9:
                        ईॽॺड r13 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(2);
                        break;
                    case 10:
                        ईॽॺड r14 = LivePreviewFragment.f٤٥٧٤;
                        r1.getDialogManager().ॿशऔठ(r1.getString(R.string.la), (List) r1.f٤٥٨٥.getValue());
                        break;
                    default:
                        LivePreviewFragment.m٤٤٧١(r1);
                        break;
                }
            }
        });
        final int i7 = 3;
        m٤٤٩٥().tvRoomBackground.setOnClickListener(new View.OnClickListener(this) { // from class: अऍबऐ.ओथऱछ

            public final /* synthetic */ LivePreviewFragment f٩٤٠٧;

            {
                this.f٩٤٠٧ = this;
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.fragment.app.Fragment, androidx.fragment.app.ऴइवम, com.dika.mobile.room.avroom.dialog.background.RoomSelectBackgroundDialog] */
            /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, kotlin.ॿशऔठ] */
            /* JADX WARN: Type inference failed for: r1v0, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.ईॽॺड, com.dika.mobile.room.avroom.fragment.prepare.LivePreviewFragment, java.lang.Object] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void onClick(View view) throws IllegalStateException {
                ?? r1 = this.f٩٤٠٧;
                switch (i7) {
                    case 0:
                        r1.m٤٤٩٢(r1.f٤٥٨٢);
                        break;
                    case 1:
                        ईॽॺड r7 = LivePreviewFragment.f٤٥٧٤;
                        C١٥٣١.f٤٨٩٥.getClass();
                        r1.showDialogFragment(new C١٥٣١());
                        break;
                    case 2:
                        ईॽॺड r8 = LivePreviewFragment.f٤٥٧٤;
                        r1.f٤٥٨٨ = !r1.m٤٤٩٥().tvLianMicro.isSelected();
                        r1.m٤٤٩٥().tvLianMicro.setSelected(r1.f٤٥٨٨);
                        break;
                    case 3:
                        int i8 = r1.f٤٥٩٥;
                        if (i8 > 0 && i8 != 1) {
                            C١٣٠٧.m٣٥٤١(r1.getString(R.string.room_model_cant_set_background), new Object[0]);
                        } else {
                            long j = r1.f٤٥٨٧;
                            String str = r1.f٤٥٩٨;
                            Intrinsics.checkNotNullParameter(str, "backPic");
                            ?? roomSelectBackgroundDialog = new RoomSelectBackgroundDialog();
                            Bundle bundle = new Bundle();
                            bundle.putLong("roomId", j);
                            bundle.putString("BACK_PIC_INDEX", str);
                            roomSelectBackgroundDialog.setArguments(bundle);
                            roomSelectBackgroundDialog.f٤٤٣٧ = new C٢٢٥٨(r1, 19);
                            r1.showDialogFragment(roomSelectBackgroundDialog);
                        }
                        break;
                    case 4:
                        ईॽॺड r9 = LivePreviewFragment.f٤٥٧٤;
                        FirebaseStatisticManager.onFirebaseEvent("click_room_mode_count");
                        r1.m٤٤٨٥();
                        break;
                    case 5:
                        ईॽॺड r10 = LivePreviewFragment.f٤٥٧٤;
                        r1.showDialogFragment(new C٤٢٣٣());
                        break;
                    case 6:
                        ईॽॺड r11 = LivePreviewFragment.f٤٥٧٤;
                        r1.finish();
                        break;
                    case 7:
                        ईॽॺड r0 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(0);
                        break;
                    case 8:
                        ईॽॺड r12 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(1);
                        break;
                    case 9:
                        ईॽॺड r13 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(2);
                        break;
                    case 10:
                        ईॽॺड r14 = LivePreviewFragment.f٤٥٧٤;
                        r1.getDialogManager().ॿशऔठ(r1.getString(R.string.la), (List) r1.f٤٥٨٥.getValue());
                        break;
                    default:
                        LivePreviewFragment.m٤٤٧١(r1);
                        break;
                }
            }
        });
        final int i8 = 4;
        m٤٤٩٥().tvRoomMode.setOnClickListener(new View.OnClickListener(this) { // from class: अऍबऐ.ओथऱछ

            public final /* synthetic */ LivePreviewFragment f٩٤٠٧;

            {
                this.f٩٤٠٧ = this;
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.fragment.app.Fragment, androidx.fragment.app.ऴइवम, com.dika.mobile.room.avroom.dialog.background.RoomSelectBackgroundDialog] */
            /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, kotlin.ॿशऔठ] */
            /* JADX WARN: Type inference failed for: r1v0, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.ईॽॺड, com.dika.mobile.room.avroom.fragment.prepare.LivePreviewFragment, java.lang.Object] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void onClick(View view) throws IllegalStateException {
                ?? r1 = this.f٩٤٠٧;
                switch (i8) {
                    case 0:
                        r1.m٤٤٩٢(r1.f٤٥٨٢);
                        break;
                    case 1:
                        ईॽॺड r7 = LivePreviewFragment.f٤٥٧٤;
                        C١٥٣١.f٤٨٩٥.getClass();
                        r1.showDialogFragment(new C١٥٣١());
                        break;
                    case 2:
                        ईॽॺड r8 = LivePreviewFragment.f٤٥٧٤;
                        r1.f٤٥٨٨ = !r1.m٤٤٩٥().tvLianMicro.isSelected();
                        r1.m٤٤٩٥().tvLianMicro.setSelected(r1.f٤٥٨٨);
                        break;
                    case 3:
                        int i9 = r1.f٤٥٩٥;
                        if (i9 > 0 && i9 != 1) {
                            C١٣٠٧.m٣٥٤١(r1.getString(R.string.room_model_cant_set_background), new Object[0]);
                        } else {
                            long j = r1.f٤٥٨٧;
                            String str = r1.f٤٥٩٨;
                            Intrinsics.checkNotNullParameter(str, "backPic");
                            ?? roomSelectBackgroundDialog = new RoomSelectBackgroundDialog();
                            Bundle bundle = new Bundle();
                            bundle.putLong("roomId", j);
                            bundle.putString("BACK_PIC_INDEX", str);
                            roomSelectBackgroundDialog.setArguments(bundle);
                            roomSelectBackgroundDialog.f٤٤٣٧ = new C٢٢٥٨(r1, 19);
                            r1.showDialogFragment(roomSelectBackgroundDialog);
                        }
                        break;
                    case 4:
                        ईॽॺड r9 = LivePreviewFragment.f٤٥٧٤;
                        FirebaseStatisticManager.onFirebaseEvent("click_room_mode_count");
                        r1.m٤٤٨٥();
                        break;
                    case 5:
                        ईॽॺड r10 = LivePreviewFragment.f٤٥٧٤;
                        r1.showDialogFragment(new C٤٢٣٣());
                        break;
                    case 6:
                        ईॽॺड r11 = LivePreviewFragment.f٤٥٧٤;
                        r1.finish();
                        break;
                    case 7:
                        ईॽॺड r0 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(0);
                        break;
                    case 8:
                        ईॽॺड r12 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(1);
                        break;
                    case 9:
                        ईॽॺड r13 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(2);
                        break;
                    case 10:
                        ईॽॺड r14 = LivePreviewFragment.f٤٥٧٤;
                        r1.getDialogManager().ॿशऔठ(r1.getString(R.string.la), (List) r1.f٤٥٨٥.getValue());
                        break;
                    default:
                        LivePreviewFragment.m٤٤٧١(r1);
                        break;
                }
            }
        });
        this.f٤٥٧٥ = new C٢٤٠٥(this);
        Object activity = getActivity();
        RoomFrameActivity roomFrameActivity = activity instanceof RoomFrameActivity ? (RoomFrameActivity) activity : null;
        if (roomFrameActivity != null) {
            ((List) roomFrameActivity.f٤٢٤٣.getValue()).add(this.f٤٥٧٥);
        }
        final int i9 = 5;
        m٤٤٩٥().tvMultiRule.setOnClickListener(new View.OnClickListener(this) { // from class: अऍबऐ.ओथऱछ

            public final /* synthetic */ LivePreviewFragment f٩٤٠٧;

            {
                this.f٩٤٠٧ = this;
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.fragment.app.Fragment, androidx.fragment.app.ऴइवम, com.dika.mobile.room.avroom.dialog.background.RoomSelectBackgroundDialog] */
            /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, kotlin.ॿशऔठ] */
            /* JADX WARN: Type inference failed for: r1v0, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.ईॽॺड, com.dika.mobile.room.avroom.fragment.prepare.LivePreviewFragment, java.lang.Object] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void onClick(View view) throws IllegalStateException {
                ?? r1 = this.f٩٤٠٧;
                switch (i9) {
                    case 0:
                        r1.m٤٤٩٢(r1.f٤٥٨٢);
                        break;
                    case 1:
                        ईॽॺड r7 = LivePreviewFragment.f٤٥٧٤;
                        C١٥٣١.f٤٨٩٥.getClass();
                        r1.showDialogFragment(new C١٥٣١());
                        break;
                    case 2:
                        ईॽॺड r8 = LivePreviewFragment.f٤٥٧٤;
                        r1.f٤٥٨٨ = !r1.m٤٤٩٥().tvLianMicro.isSelected();
                        r1.m٤٤٩٥().tvLianMicro.setSelected(r1.f٤٥٨٨);
                        break;
                    case 3:
                        int i10 = r1.f٤٥٩٥;
                        if (i10 > 0 && i10 != 1) {
                            C١٣٠٧.m٣٥٤١(r1.getString(R.string.room_model_cant_set_background), new Object[0]);
                        } else {
                            long j = r1.f٤٥٨٧;
                            String str = r1.f٤٥٩٨;
                            Intrinsics.checkNotNullParameter(str, "backPic");
                            ?? roomSelectBackgroundDialog = new RoomSelectBackgroundDialog();
                            Bundle bundle = new Bundle();
                            bundle.putLong("roomId", j);
                            bundle.putString("BACK_PIC_INDEX", str);
                            roomSelectBackgroundDialog.setArguments(bundle);
                            roomSelectBackgroundDialog.f٤٤٣٧ = new C٢٢٥٨(r1, 19);
                            r1.showDialogFragment(roomSelectBackgroundDialog);
                        }
                        break;
                    case 4:
                        ईॽॺड r9 = LivePreviewFragment.f٤٥٧٤;
                        FirebaseStatisticManager.onFirebaseEvent("click_room_mode_count");
                        r1.m٤٤٨٥();
                        break;
                    case 5:
                        ईॽॺड r10 = LivePreviewFragment.f٤٥٧٤;
                        r1.showDialogFragment(new C٤٢٣٣());
                        break;
                    case 6:
                        ईॽॺड r11 = LivePreviewFragment.f٤٥٧٤;
                        r1.finish();
                        break;
                    case 7:
                        ईॽॺड r0 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(0);
                        break;
                    case 8:
                        ईॽॺड r12 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(1);
                        break;
                    case 9:
                        ईॽॺड r13 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(2);
                        break;
                    case 10:
                        ईॽॺड r14 = LivePreviewFragment.f٤٥٧٤;
                        r1.getDialogManager().ॿशऔठ(r1.getString(R.string.la), (List) r1.f٤٥٨٥.getValue());
                        break;
                    default:
                        LivePreviewFragment.m٤٤٧١(r1);
                        break;
                }
            }
        });
        final int i10 = 7;
        m٤٤٩٥().tvStream.setOnClickListener(new View.OnClickListener(this) { // from class: अऍबऐ.ओथऱछ

            public final /* synthetic */ LivePreviewFragment f٩٤٠٧;

            {
                this.f٩٤٠٧ = this;
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.fragment.app.Fragment, androidx.fragment.app.ऴइवम, com.dika.mobile.room.avroom.dialog.background.RoomSelectBackgroundDialog] */
            /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, kotlin.ॿशऔठ] */
            /* JADX WARN: Type inference failed for: r1v0, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.ईॽॺड, com.dika.mobile.room.avroom.fragment.prepare.LivePreviewFragment, java.lang.Object] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void onClick(View view) throws IllegalStateException {
                ?? r1 = this.f٩٤٠٧;
                switch (i10) {
                    case 0:
                        r1.m٤٤٩٢(r1.f٤٥٨٢);
                        break;
                    case 1:
                        ईॽॺड r7 = LivePreviewFragment.f٤٥٧٤;
                        C١٥٣١.f٤٨٩٥.getClass();
                        r1.showDialogFragment(new C١٥٣١());
                        break;
                    case 2:
                        ईॽॺड r8 = LivePreviewFragment.f٤٥٧٤;
                        r1.f٤٥٨٨ = !r1.m٤٤٩٥().tvLianMicro.isSelected();
                        r1.m٤٤٩٥().tvLianMicro.setSelected(r1.f٤٥٨٨);
                        break;
                    case 3:
                        int i11 = r1.f٤٥٩٥;
                        if (i11 > 0 && i11 != 1) {
                            C١٣٠٧.m٣٥٤١(r1.getString(R.string.room_model_cant_set_background), new Object[0]);
                        } else {
                            long j = r1.f٤٥٨٧;
                            String str = r1.f٤٥٩٨;
                            Intrinsics.checkNotNullParameter(str, "backPic");
                            ?? roomSelectBackgroundDialog = new RoomSelectBackgroundDialog();
                            Bundle bundle = new Bundle();
                            bundle.putLong("roomId", j);
                            bundle.putString("BACK_PIC_INDEX", str);
                            roomSelectBackgroundDialog.setArguments(bundle);
                            roomSelectBackgroundDialog.f٤٤٣٧ = new C٢٢٥٨(r1, 19);
                            r1.showDialogFragment(roomSelectBackgroundDialog);
                        }
                        break;
                    case 4:
                        ईॽॺड r9 = LivePreviewFragment.f٤٥٧٤;
                        FirebaseStatisticManager.onFirebaseEvent("click_room_mode_count");
                        r1.m٤٤٨٥();
                        break;
                    case 5:
                        ईॽॺड r10 = LivePreviewFragment.f٤٥٧٤;
                        r1.showDialogFragment(new C٤٢٣٣());
                        break;
                    case 6:
                        ईॽॺड r11 = LivePreviewFragment.f٤٥٧٤;
                        r1.finish();
                        break;
                    case 7:
                        ईॽॺड r0 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(0);
                        break;
                    case 8:
                        ईॽॺड r12 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(1);
                        break;
                    case 9:
                        ईॽॺड r13 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(2);
                        break;
                    case 10:
                        ईॽॺड r14 = LivePreviewFragment.f٤٥٧٤;
                        r1.getDialogManager().ॿशऔठ(r1.getString(R.string.la), (List) r1.f٤٥٨٥.getValue());
                        break;
                    default:
                        LivePreviewFragment.m٤٤٧١(r1);
                        break;
                }
            }
        });
        final int i11 = 8;
        m٤٤٩٥().tvMultiStream.setOnClickListener(new View.OnClickListener(this) { // from class: अऍबऐ.ओथऱछ

            public final /* synthetic */ LivePreviewFragment f٩٤٠٧;

            {
                this.f٩٤٠٧ = this;
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.fragment.app.Fragment, androidx.fragment.app.ऴइवम, com.dika.mobile.room.avroom.dialog.background.RoomSelectBackgroundDialog] */
            /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, kotlin.ॿशऔठ] */
            /* JADX WARN: Type inference failed for: r1v0, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.ईॽॺड, com.dika.mobile.room.avroom.fragment.prepare.LivePreviewFragment, java.lang.Object] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void onClick(View view) throws IllegalStateException {
                ?? r1 = this.f٩٤٠٧;
                switch (i11) {
                    case 0:
                        r1.m٤٤٩٢(r1.f٤٥٨٢);
                        break;
                    case 1:
                        ईॽॺड r7 = LivePreviewFragment.f٤٥٧٤;
                        C١٥٣١.f٤٨٩٥.getClass();
                        r1.showDialogFragment(new C١٥٣١());
                        break;
                    case 2:
                        ईॽॺड r8 = LivePreviewFragment.f٤٥٧٤;
                        r1.f٤٥٨٨ = !r1.m٤٤٩٥().tvLianMicro.isSelected();
                        r1.m٤٤٩٥().tvLianMicro.setSelected(r1.f٤٥٨٨);
                        break;
                    case 3:
                        int i12 = r1.f٤٥٩٥;
                        if (i12 > 0 && i12 != 1) {
                            C١٣٠٧.m٣٥٤١(r1.getString(R.string.room_model_cant_set_background), new Object[0]);
                        } else {
                            long j = r1.f٤٥٨٧;
                            String str = r1.f٤٥٩٨;
                            Intrinsics.checkNotNullParameter(str, "backPic");
                            ?? roomSelectBackgroundDialog = new RoomSelectBackgroundDialog();
                            Bundle bundle = new Bundle();
                            bundle.putLong("roomId", j);
                            bundle.putString("BACK_PIC_INDEX", str);
                            roomSelectBackgroundDialog.setArguments(bundle);
                            roomSelectBackgroundDialog.f٤٤٣٧ = new C٢٢٥٨(r1, 19);
                            r1.showDialogFragment(roomSelectBackgroundDialog);
                        }
                        break;
                    case 4:
                        ईॽॺड r9 = LivePreviewFragment.f٤٥٧٤;
                        FirebaseStatisticManager.onFirebaseEvent("click_room_mode_count");
                        r1.m٤٤٨٥();
                        break;
                    case 5:
                        ईॽॺड r10 = LivePreviewFragment.f٤٥٧٤;
                        r1.showDialogFragment(new C٤٢٣٣());
                        break;
                    case 6:
                        ईॽॺड r11 = LivePreviewFragment.f٤٥٧٤;
                        r1.finish();
                        break;
                    case 7:
                        ईॽॺड r0 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(0);
                        break;
                    case 8:
                        ईॽॺड r12 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(1);
                        break;
                    case 9:
                        ईॽॺड r13 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(2);
                        break;
                    case 10:
                        ईॽॺड r14 = LivePreviewFragment.f٤٥٧٤;
                        r1.getDialogManager().ॿशऔठ(r1.getString(R.string.la), (List) r1.f٤٥٨٥.getValue());
                        break;
                    default:
                        LivePreviewFragment.m٤٤٧١(r1);
                        break;
                }
            }
        });
        final int i12 = 9;
        m٤٤٩٥().tvAudio.setOnClickListener(new View.OnClickListener(this) { // from class: अऍबऐ.ओथऱछ

            public final /* synthetic */ LivePreviewFragment f٩٤٠٧;

            {
                this.f٩٤٠٧ = this;
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.fragment.app.Fragment, androidx.fragment.app.ऴइवम, com.dika.mobile.room.avroom.dialog.background.RoomSelectBackgroundDialog] */
            /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, kotlin.ॿशऔठ] */
            /* JADX WARN: Type inference failed for: r1v0, types: [androidx.fragment.app.Fragment, com.dika.mobile.base.fragment.ईॽॺड, com.dika.mobile.room.avroom.fragment.prepare.LivePreviewFragment, java.lang.Object] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final void onClick(View view) throws IllegalStateException {
                ?? r1 = this.f٩٤٠٧;
                switch (i12) {
                    case 0:
                        r1.m٤٤٩٢(r1.f٤٥٨٢);
                        break;
                    case 1:
                        ईॽॺड r7 = LivePreviewFragment.f٤٥٧٤;
                        C١٥٣١.f٤٨٩٥.getClass();
                        r1.showDialogFragment(new C١٥٣١());
                        break;
                    case 2:
                        ईॽॺड r8 = LivePreviewFragment.f٤٥٧٤;
                        r1.f٤٥٨٨ = !r1.m٤٤٩٥().tvLianMicro.isSelected();
                        r1.m٤٤٩٥().tvLianMicro.setSelected(r1.f٤٥٨٨);
                        break;
                    case 3:
                        int i13 = r1.f٤٥٩٥;
                        if (i13 > 0 && i13 != 1) {
                            C١٣٠٧.m٣٥٤١(r1.getString(R.string.room_model_cant_set_background), new Object[0]);
                        } else {
                            long j = r1.f٤٥٨٧;
                            String str = r1.f٤٥٩٨;
                            Intrinsics.checkNotNullParameter(str, "backPic");
                            ?? roomSelectBackgroundDialog = new RoomSelectBackgroundDialog();
                            Bundle bundle = new Bundle();
                            bundle.putLong("roomId", j);
                            bundle.putString("BACK_PIC_INDEX", str);
                            roomSelectBackgroundDialog.setArguments(bundle);
                            roomSelectBackgroundDialog.f٤٤٣٧ = new C٢٢٥٨(r1, 19);
                            r1.showDialogFragment(roomSelectBackgroundDialog);
                        }
                        break;
                    case 4:
                        ईॽॺड r9 = LivePreviewFragment.f٤٥٧٤;
                        FirebaseStatisticManager.onFirebaseEvent("click_room_mode_count");
                        r1.m٤٤٨٥();
                        break;
                    case 5:
                        ईॽॺड r10 = LivePreviewFragment.f٤٥٧٤;
                        r1.showDialogFragment(new C٤٢٣٣());
                        break;
                    case 6:
                        ईॽॺड r11 = LivePreviewFragment.f٤٥٧٤;
                        r1.finish();
                        break;
                    case 7:
                        ईॽॺड r0 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(0);
                        break;
                    case 8:
                        ईॽॺड r12 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(1);
                        break;
                    case 9:
                        ईॽॺड r13 = LivePreviewFragment.f٤٥٧٤;
                        r1.m٤٤٩٧(2);
                        break;
                    case 10:
                        ईॽॺड r14 = LivePreviewFragment.f٤٥٧٤;
                        r1.getDialogManager().ॿशऔठ(r1.getString(R.string.la), (List) r1.f٤٥٨٥.getValue());
                        break;
                    default:
                        LivePreviewFragment.m٤٤٧١(r1);
                        break;
                }
            }
        });
    }

    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public final void onUpload(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "requestTag");
        if (Intrinsics.ओथऱछ(str, ((ञड़ख़ॡ) this).TAG)) {
            getDialogManager().षग़य़ख();
            if (str2 == null) {
                str2 = "";
            }
            this.f٤٥٨٤ = str2;
            m٤٤٩٥().ivCoverWarn.setVisibility(8);
            रझॵऋ.ईॽॺड(m٤٤٩٥().ivCover, this.f٤٥٨٤, 0, this.f٤٥٨٩, 4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public final void onUploadFail(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "requestTag");
        if (Intrinsics.ओथऱछ(str, ((ञड़ख़ॡ) this).TAG)) {
            getDialogManager().षग़य़ख();
            toast(getString(R.string.upload_failed));
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        UserInfo currentUserInfo = ((VideoRoomDetailPresenter) getMvpPresenter()).getCurrentUserInfo();
        this.f٤٥٨٩ = currentUserInfo != null ? currentUserInfo.getGender() : 0;
    }

    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧٠٣() {
        m٤٤٩٢(this.f٤٥٨٢);
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨٠٢() {
        ॺलऎऑ.ढऒॶख़(m٤٤٩٥().ivCoverWarn);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨٠٤(BanAnchorInfo banAnchorInfo) {
        if (banAnchorInfo == null) {
            ॺलऎऑ.ङछॿश(m٤٤٩٥().tvBanTip);
            return;
        }
        BanAnchorReasonEnum.Companion companion = BanAnchorReasonEnum.Companion;
        String reason = banAnchorInfo.getReason();
        Intrinsics.checkNotNullExpressionValue(reason, "getReason(...)");
        BanAnchorReasonEnum banAnchorReasonEnum = companion.getBanAnchorReasonEnum(reason);
        int titleRes = banAnchorReasonEnum != null ? banAnchorReasonEnum.getTitleRes() : 0;
        String string = titleRes > 0 ? getString(titleRes) : "";
        Intrinsics.ञड़ख़ॡ(string);
        this.f٤٥٩٠ = getString(R.string.room_open_banned_tip, string, String.valueOf((banAnchorInfo.getEndDate() - banAnchorInfo.getDate()) / ((long) 60000)));
        m٤٤٩٥().tvBanTip.setText(this.f٤٥٩٠);
        m٤٤٨٤();
    }

    @Override // p٠٢٦.InterfaceC٢٥٢٦
    public final void mo٨٥٦٦(int i, int i2) {
        Log.d("测试点击", "房间模式 --> roomMode:" + i + ", seats:" + i2);
        boolean z = this.f٤٥٩٥ != i;
        this.f٤٥٩٥ = i;
        this.f٤٥٧٩ = i2;
        if (z) {
            m٤٤٨٨();
        }
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨٠٥(boolean z) {
        this.f٤٥٨١ = z;
        if (this.f٤٥٩٥ != 1 || Intrinsics.ओथऱछ(this.f٤٥٩٨, this.f٤٥٨٦)) {
            m٤٤٩٣();
        } else {
            ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٨٩(this.f٤٥٩٨);
        }
    }

    @Override // p٠٢٦.InterfaceC٢٥٢٦
    public final void mo٨٥٦٧(int i) {
        if (i != BaseUrl.ROOM_MODEL_RULE_TYPE_NORMAL) {
            showDialogFragment(C٢٥٢٣.m٨٥٦٠(i));
            return;
        }
        C٢٥٢٣ r3 = C٢٥٢٣.m٨٥٦٠(i);
        r3.f٩٩٩٤ = new C٢٠٨٨(this, 23);
        showDialogFragment((AbstractC١٤٥٣) r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨٠٦(Long l) {
        getDialogManager().ऍरछय(getString(R.string.already_live_should_close_check_result), true, new ओथऱछ(this, l.longValue()));
    }

    public final void m٤٤٨١(LivePrepareInfo livePrepareInfo) {
        String str = this.f٤٥٨٤;
        if (str == null || str.length() == 0) {
            this.f٤٥٩٩ = livePrepareInfo.getAvatar();
            रझॵऋ.ईॽॺड(m٤٤٩٥().ivCover, livePrepareInfo.getAvatar(), 0, this.f٤٥٨٩, 4);
        }
        m٤٤٨٨();
        m٤٤٨٤();
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨٠٧(List list) {
        if (list == null || list.isEmpty()) {
            toast(BasicConfig.INSTANCE.getAppContext().getString(R.string.return_data_error));
            finish();
            return;
        }
        this.f٤٥٨٣ = list;
        LogUtil.i("LivePrepareFragment", "setupPrepare -- soloVideoLiveChannel : " + list);
        LivePrepareInfo livePrepareInfo = m٤٤٩٤(3);
        if (livePrepareInfo != null) {
            long roomId = livePrepareInfo.getRoomId();
            this.f٤٥٨٧ = roomId;
            if (roomId > 0) {
                ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٩١(String.valueOf(this.f٤٥٨٧));
            }
            this.f٤٥٩٨ = livePrepareInfo.getBackPic();
            this.f٤٦٠١ = livePrepareInfo.getBackPicUrl();
            this.f٤٥٨٦ = livePrepareInfo.getBackPic();
            this.f٤٥٧٧ = livePrepareInfo.getBackPicUrl();
        }
        FaceUnityDownloader.INSTANCE.downLoadFaceBundle();
        LivePrepareInfo livePrepareInfo2 = m٤٤٩٤(this.f٤٥٨٢);
        if (livePrepareInfo2 != null) {
            RtcEngineManager.get().setAudioOrganization(livePrepareInfo2.getVideoChannel());
            RtcEngineManager.get().configLivePreviewEngine(livePrepareInfo2.getRoomType());
            m٤٤٨١(livePrepareInfo2);
        }
        m٤٤٩٥().tvLianMicro.setSelected(this.f٤٥٨٨);
    }

    public final void m٤٤٨٣() {
        RoomModelItemInfo roomModelItemInfo;
        int i = this.f٤٥٩٥;
        if (i <= 0 || i == 1) {
            m٤٤٩٥().animateAudioBg.setVisibility(8);
            m٤٤٩٥().ivAudioBg.setVisibility(0);
            if (!StringUtils.isNotEmpty(this.f٤٦٠١)) {
                रझॵऋ.छऎएध(m٤٤٩٥().ivAudioBg, R.mipmap.la);
                return;
            }
            RecycledImageView recycledImageView = m٤٤٩٥().ivAudioBg;
            String str = this.f٤٦٠١;
            Dimens dimens = Dimens.INSTANCE;
            रझॵऋ.ञड़ख़ॡ(recycledImageView, str);
            return;
        }
        List list = this.f٤٥٨٠;
        if (list != null) {
            List arrayList = new ArrayList();
            for (Object obj : list) {
                if (((RoomModelItemInfo) obj).roomMode == this.f٤٥٩٥) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() <= 0) {
                arrayList = null;
            }
            if (arrayList == null || (roomModelItemInfo = (RoomModelItemInfo) arrayList.get(0)) == null) {
                return;
            }
            String str2 = roomModelItemInfo.roomModeVapUrl;
            String str3 = roomModelItemInfo.roomModeVggUrl;
            String str4 = roomModelItemInfo.roomModePicUrl;
            RecycledImageView recycledImageView2 = m٤٤٩٥().ivAudioBg;
            recycledImageView2.setVisibility(0);
            if (StringUtils.isNotEmpty(str4)) {
                Dimens dimens2 = Dimens.INSTANCE;
                रझॵऋ.ञड़ख़ॡ(recycledImageView2, str4);
            } else if (StringUtils.isNotEmpty(this.f٤٦٠١)) {
                String str5 = this.f٤٦٠١;
                Dimens dimens3 = Dimens.INSTANCE;
                रझॵऋ.ञड़ख़ॡ(recycledImageView2, str5);
            } else {
                रझॵऋ.छऎएध(recycledImageView2, R.mipmap.la);
            }
            if (StringUtils.isNotEmpty(str2) || StringUtils.isNotEmpty(str3)) {
                AnimationPlayerView animationPlayerView = m٤٤٩٥().animateAudioBg;
                animationPlayerView.setVisibility(0);
                animationPlayerView.m٦٥٢٤(str2, str3, null, null, null);
            } else {
                AnimationPlayerView animationPlayerView2 = m٤٤٩٥().animateAudioBg;
                animationPlayerView2.setVisibility(8);
                animationPlayerView2.m٦٥٣١();
            }
        }
    }

    public final void m٤٤٨٤() {
        if (this.f٤٥٧٨ == 2) {
            ॺलऎऑ.ङछॿश(m٤٤٩٥().tvBanTip);
        } else if (this.f٤٥٩٠.length() > 0) {
            ॺलऎऑ.ढऒॶख़(m٤٤٩٥().tvBanTip);
        } else {
            ॺलऎऑ.ङछॿश(m٤٤٩٥().tvBanTip);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.room.dialog.roomModel.RoomModelDialog] */
    public final void m٤٤٨٥() {
        ईॽॺड r0 = RoomModelDialog.f٥٧٤٠;
        RoomModelUserInfo roomModelUserInfo = new RoomModelUserInfo();
        roomModelUserInfo.setRoomId(this.f٤٥٨٧);
        roomModelUserInfo.setRoomMode(this.f٤٥٩٥);
        roomModelUserInfo.setSeatCount(this.f٤٥٧٩);
        roomModelUserInfo.setRoomOwner(true);
        roomModelUserInfo.setRoomOpen(false);
        roomModelUserInfo.setUpdate(false);
        r0.getClass();
        ?? r1 = ईॽॺड.अरचॶ(roomModelUserInfo);
        Intrinsics.checkNotNullParameter(this, "delegate");
        r1.f٥٧٥١ = this;
        showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) r1);
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨١١() {
        this.f٤٥٨٤ = "";
        LivePrepareInfo livePrepareInfo = m٤٤٩٤(this.f٤٥٨٢);
        if (livePrepareInfo != null) {
            this.f٤٥٩٩ = livePrepareInfo.getAvatar();
            रझॵऋ.ईॽॺड(m٤٤٩٥().ivCover, livePrepareInfo.getAvatar(), 0, this.f٤٥٨٩, 4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨١٢(String str) {
        getDialogManager().थछबॼ(str, getString(R.string.confirm_to_verify), getString(R.string.la), false, new C٢٤٠٦(this, 2));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    public final void m٤٤٨٨() {
        boolean z;
        Group group = m٤٤٩٥().gAudio;
        if (this.f٤٥٧٨ != 2) {
            z = false;
        } else {
            LivePrepareInfo livePrepareInfo = m٤٤٩٤(this.f٤٥٨٢);
            if ((livePrepareInfo != null ? livePrepareInfo.getRoomId() : 0L) > 0) {
                z = true;
            } else {
                z = false;
            }
        }
        ॺलऎऑ.ओठउख(group, z);
        if (this.f٤٥٧٨ == 2) {
            m٤٤٨٣();
        } else {
            m٤٤٩٥().animateAudioBg.setVisibility(8);
            m٤٤٩٥().ivAudioBg.setVisibility(8);
        }
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨١٣() {
        m٤٤٩٥().etLiveTitle.setText("");
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨١٤(int i) {
        if (i != 3) {
            m٤٤٩٣();
            return;
        }
        int i2 = this.f٤٥٩٥;
        if (i2 != this.f٤٥٩١ || this.f٤٥٧٩ != this.f٤٥٩٦) {
            ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٧٥(this.f٤٥٩٥, this.f٤٥٧٩, String.valueOf(this.f٤٥٨٧));
        } else if (i2 != 1 || Intrinsics.ओथऱछ(this.f٤٥٩٨, this.f٤٥٨٦)) {
            m٤٤٩٣();
        } else {
            ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٨٩(this.f٤٥٩٨);
        }
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨١٦(boolean z) {
        this.f٤٦٠٠ = z;
        m٤٤٩٣();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٤٤٩٢(int i) {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            if (!AvRoomDataManager.get().isRoomOwner() || currentRoomInfo.getType() != i) { // [ROLE: Host / Master / Slave]
                currentRoomInfo = null;
            }
            if (currentRoomInfo != null) {
                toast(getString(R.string.already_live_current_room));
                return;
            }
        }
        String str = StringUtils.isNotEmpty(this.f٤٥٨٤) ? this.f٤٥٨٤ : this.f٤٥٩٩;
        Editable text = m٤٤٩٥().etLiveTitle.m١٦٨getText();
        String string = text != null ? text.toString() : null;
        if (i != 3) {
            ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٨١(i, str, string);
        } else {
            getDialogManager().अधबह();
            ((VideoRoomDetailPresenter) getMvpPresenter()).m٥٧٧١(i, str, string);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c2  */
    public final void m٤٤٩٣() {
        RoomModelItemInfo roomModelItemInfo;
        String str;
        String str2;
        String str3;
        List list;
        String string;
        Editable text = m٤٤٩٥().etLiveTitle.m١٦٨getText();
        String str4 = "";
        String str5 = (text == null || (string = text.toString()) == null) ? "" : string;
        int multiSeatsCount = m٤٤٩٥().seatsView.getMultiSeatsCount();
        RtcEngineManager rtcEngineManager = RtcEngineManager.get();
        LivePrepareInfo livePrepareInfo = m٤٤٩٤(this.f٤٥٨٢);
        rtcEngineManager.setAudioOrganization(livePrepareInfo != null ? livePrepareInfo.getVideoChannel() : 6);
        AvRoomDataManager avRoomDataManager = AvRoomDataManager.get();
        RoomPreviewInfo roomPreviewInfo = new RoomPreviewInfo();
        if (this.f٤٥٨١) {
            roomPreviewInfo.setRoomMode(this.f٤٥٩٥);
            roomPreviewInfo.setLightMode(this.f٤٥٧٦);
            roomPreviewInfo.setSeats(this.f٤٥٧٩);
        } else {
            roomPreviewInfo.setRoomMode(this.f٤٥٩١);
            roomPreviewInfo.setLightMode(this.f٤٥٩٧);
            roomPreviewInfo.setSeats(this.f٤٥٩٦);
        }
        if (this.f٤٦٠٠) {
            roomPreviewInfo.setBackPic(this.f٤٥٩٨);
            roomPreviewInfo.setBackPicUrl(this.f٤٦٠١);
        } else {
            roomPreviewInfo.setBackPic(this.f٤٥٨٦);
            roomPreviewInfo.setBackPicUrl(this.f٤٥٧٧);
        }
        if (roomPreviewInfo.getRoomMode() > 0 && roomPreviewInfo.getRoomMode() != 1) {
            List list2 = this.f٤٥٨٠;
            RoomModelLightInfo roomModelLightInfo = null;
            if (list2 != null) {
                List arrayList = new ArrayList();
                for (Object obj : list2) {
                    if (((RoomModelItemInfo) obj).roomMode == roomPreviewInfo.getRoomMode()) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() <= 0) {
                    arrayList = null;
                }
                if (arrayList != null) {
                    roomModelItemInfo = (RoomModelItemInfo) arrayList.get(0);
                } else {
                    roomModelItemInfo = null;
                }
            } else {
                roomModelItemInfo = null;
            }
            if (roomModelItemInfo != null && (list = roomModelItemInfo.lightInfos) != null) {
                List arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if (((RoomModelLightInfo) obj2).lightMode == this.f٤٥٧٦) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.size() <= 0) {
                    arrayList2 = null;
                }
                if (arrayList2 != null) {
                    roomModelLightInfo = (RoomModelLightInfo) arrayList2.get(0);
                }
            }
            if (roomModelLightInfo != null) {
                String str6 = roomModelLightInfo.roomModeVggUrl;
                if (str6 == null) {
                    str6 = "";
                }
                roomPreviewInfo.setRoomModeVggUrl(str6);
                String str7 = roomModelLightInfo.roomModeVapUrl;
                if (str7 == null) {
                    str7 = "";
                }
                roomPreviewInfo.setRoomModeVapUrl(str7);
                String str8 = roomModelLightInfo.roomModePicUrl;
                roomPreviewInfo.setRoomModePicUrl(str8 != null ? str8 : "");
            } else {
                if (roomModelItemInfo == null || (str = roomModelItemInfo.roomModeVggUrl) == null) {
                    str = "";
                }
                roomPreviewInfo.setRoomModeVggUrl(str);
                if (roomModelItemInfo == null || (str2 = roomModelItemInfo.roomModeVapUrl) == null) {
                    str2 = "";
                }
                roomPreviewInfo.setRoomModeVapUrl(str2);
                if (roomModelItemInfo != null && (str3 = roomModelItemInfo.roomModePicUrl) != null) {
                    str4 = str3;
                }
                roomPreviewInfo.setRoomModePicUrl(str4);
            }
        }
        avRoomDataManager.setPreViewRoomInfo(roomPreviewInfo);
        InterfaceC٢٤٠٣ r0 = (InterfaceC٢٤٠٣) this.f٤٥٩٣.ओथऱछ(this, f٤٥٧٣[0]);
        if (r0 != null) {
            String str9 = StringUtils.isNotEmpty(this.f٤٥٨٤) ? this.f٤٥٨٤ : this.f٤٥٩٩;
            int i = this.f٤٥٨٢;
            boolean z = this.f٤٥٧٨ == 0 ? this.f٤٥٨٨ : false;
            RoomFrameActivity roomFrameActivity = (RoomFrameActivity) r0;
            long currentUserId = ((RoomFramePresenter) roomFrameActivity.getMvpPresenter()).getCurrentUserId();
            Intrinsics.checkNotNullParameter(roomFrameActivity, "activityContext");
            यईमज.ओथऱछ.अरचॶ(roomFrameActivity, currentUserId, i, "", true, str9, str5, z, multiSeatsCount, 0, 1536);
        }
    }

    public final LivePrepareInfo m٤٤٩٤(int i) {
        if (!AbstractC٢٤٤٠.m٨٣٤٧(this.f٤٥٨٣)) {
            return null;
        }
        List<LivePrepareInfo> list = this.f٤٥٨٣;
        Intrinsics.ञड़ख़ॡ(list);
        for (LivePrepareInfo livePrepareInfo : list) {
            if (livePrepareInfo.getRoomType() == i) {
                return livePrepareInfo;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final FragmentLivePreviewBinding m٤٤٩٥() {
        return this.f٤٦٠٢.ओथऱछ(this, f٤٥٧٣[1]);
    }

    @Override // com.dika.mobile.room.presenter.video.InterfaceC١٦٤٣
    public final void mo٥٨٢١(int i, VideoRoomAuthStatusInfo videoRoomAuthStatusInfo) throws IllegalStateException {
        if (videoRoomAuthStatusInfo != null) {
            if (((videoRoomAuthStatusInfo.realNameStatus == 1 && videoRoomAuthStatusInfo.laborUnionStatus == 1) ? videoRoomAuthStatusInfo : null) != null) {
                getDialogManager().अधबह();
                VideoRoomDetailPresenter videoRoomDetailPresenter = (VideoRoomDetailPresenter) getMvpPresenter();
                String str = StringUtils.isNotEmpty(this.f٤٥٨٤) ? this.f٤٥٨٤ : this.f٤٥٩٩;
                Editable text = m٤٤٩٥().etLiveTitle.m١٦٨getText();
                videoRoomDetailPresenter.m٥٧٧١(i, str, text != null ? text.toString() : null);
                return;
            }
        }
        FirebaseStatisticManager.onFirebaseEvent("live_apply_show_dialog");
        ऱधसर.ओथऱछ r4 = C٣٥٧٩.f١٢٩٣٩;
        int i2 = videoRoomAuthStatusInfo != null ? videoRoomAuthStatusInfo.realNameStatus : -1;
        int i3 = videoRoomAuthStatusInfo != null ? videoRoomAuthStatusInfo.laborUnionStatus : -1;
        r4.getClass();
        C٣٥٧٩ r5 = new C٣٥٧٩();
        Bundle bundle = new Bundle();
        bundle.putInt("STATUS_REAL_NAME", i2);
        bundle.putInt("STATUS_LABOR_UNION", i3);
        r5.setArguments(bundle);
        showDialogFragment(r5);
    }

    public final void m٤٤٩٧(int i) {
        LivePrepareInfo livePrepareInfo;
        RadioButton radioButton;
        SeatsView seatsView = m٤٤٩٥().seatsView;
        Integer[] numArr = this.f٤٥٩٤;
        int iIntValue = numArr[i].intValue();
        seatsView.getClass();
        seatsView.setVisibility(iIntValue == 1 ? 0 : 4);
        if (iIntValue == 1 && (radioButton = seatsView.f٥٦٠٤) != null) {
            radioButton.setChecked(true);
        }
        int iIntValue2 = numArr[i].intValue();
        if (iIntValue2 == 0) {
            this.f٤٥٧٨ = 0;
            this.f٤٥٨٢ = 6;
        } else if (iIntValue2 == 1) {
            this.f٤٥٧٨ = 1;
            this.f٤٥٨٢ = 8;
        } else if (iIntValue2 == 2) {
            this.f٤٥٧٨ = 2;
            this.f٤٥٨٢ = 3;
        }
        int i2 = this.f٤٥٧٨;
        ॺलऎऑ.ओठउख(m٤٤٩٥().tvLianMicro, i2 == 0);
        ॺलऎऑ.ओठउख(m٤٤٩٥().tvMultiRule, i2 == 1);
        ॺलऎऑ.ओठउख(m٤٤٩٥().tvBeauty, i2 != 2);
        ॺलऎऑ.ओठउख(m٤٤٩٥().endStartLive, i2 != 2);
        ॺलऎऑ.ओठउख(m٤٤٩٥().tvCameraFlip, i2 != 2);
        ॺलऎऑ.ओठउख(m٤٤٩٥().bgMask, i2 != 2);
        List list = this.f٤٥٨٣;
        if (list != null) {
            if (list.isEmpty() || i < 0 || i >= list.size()) {
                list = null;
            }
            if (list != null && ((LivePrepareInfo) list.get(numArr[i].intValue())) != null && (livePrepareInfo = m٤٤٩٤(this.f٤٥٨٢)) != null) {
                m٤٤٨١(livePrepareInfo);
            }
        }
        TextView textView = m٤٤٩٥().tvStream;
        textView.setTypeface(i == 0 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        textView.setTextSize(i == 0 ? 16.0f : 12.0f);
        ॺलऎऑ.अरचॶ(m٤٤٩٥().indStream, i == 0);
        TextView textView2 = m٤٤٩٥().tvMultiStream;
        textView2.setTypeface(i == 1 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        textView2.setTextSize(i == 1 ? 16.0f : 12.0f);
        ॺलऎऑ.अरचॶ(m٤٤٩٥().indMultiStream, i == 1);
        TextView textView3 = m٤٤٩٥().tvAudio;
        textView3.setTypeface(i == 2 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        textView3.setTextSize(i == 2 ? 16.0f : 12.0f);
        ॺलऎऑ.अरचॶ(m٤٤٩٥().indAudio, i == 2);
    }

    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public final void onPhotoCancel() {
    }
}