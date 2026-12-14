package com.dika.mobile.room;

import android.app.AppOpsManager;
import android.app.Dialog;
import android.app.PictureInPictureParams;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Process;
import android.support.v4.media.session.AbstractC٠٠٠٠;
import android.util.Rational;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.fragment.app.AbstractActivityC٠٦٤٤;
import androidx.fragment.app.AbstractC٠٦٠٧;
import androidx.fragment.app.C٠٦١١;
import androidx.swiperefreshlayout.widget.RunnableC٠٩٦٤;
import com.dika.mobile.room.avroom.activity.RoomFinishedActivity;
import com.dika.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity;
import com.dika.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment;
import com.dika.mobile.room.avroom.fragment.prepare.LivePreviewFragment;
import com.dika.mobile.room.avroom.fragment.video.VideoRoomMasterBiuniqueDetailFragment;
import com.dika.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment;
import com.dika.mobile.room.avroom.fragment.video.VideoRoomMasterMultiDetailFragment;
import com.dika.mobile.room.avroom.fragment.video.VideoRoomSlaveBiuniqueDetailFragment;
import com.dika.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment;
import com.dika.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment;
import com.dika.mobile.room.avroom.widget.room.RoomLoadingMaskView;
import com.dika.mobile.room.avroom.widget.room.RunnableC١٥٨٥;
import com.dika.mobile.room.dialog.ViewOnClickListenerC١٥٩٧;
import com.dika.mobile.room.model.C١٦٢٧;
import com.dika.mobile.room.presenter.frame.RoomFramePresenter;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.erban.databinding.ActivityRoomBinding;
import com.tongdaxing.erban.databinding.ViewRoomLoadingMaskBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.auth.IAuthClient;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.play.VoiceManager;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.socket.ReUsedWebSocketManager;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.thread.ThreadUtil;
import java.util.Arrays;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.छऎएध;
import kotlin.ॺटॸऎ;
import p٠٠٩.C٢٤٠٥;
import p٠٠٩.InterfaceC٢٤٠٣;
import p٠٤٩.C٢٦٧٧;
import p٠٩٠.RunnableC٢٩٠٢;
import p١٠٦.AbstractC٢٩٨٦;
import p٢١٤.InterfaceC٣٥١٨;
import p٢٣٦.C٣٦٣٦;
import p٢٥٣.AbstractC٣٧٣٤;
import p٢٥٣.C٣٧٣٥;
import p٢٥٣.C٣٧٣٦;
import p٢٥٧.AbstractC٣٧٤٧;
import झढ़घॡ.ओथऱछ;

@CreatePresenter(RoomFramePresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Self / Owner View, Host / Room Owner vs Audience
 * Self / Owner View Signals: isOwner, myUid, settings
 * Domain Role Signals: isRoomOwner
 * Key Role Branches:
 *   - L412 [Self vs Other]: if (AvRoomDataManager.get().isOwner(j)) {
 *   - L455 [Self vs Other]: if (!AvRoomDataManager.get().isOwner(j2)) {
 *   - L457 [Host / Master / Slave]: if (!avRoomDataManager.isAudioRoom() && !avRoomDataManager.isRoomOwner()) {
 *   - L859 [Self vs Other]: if (!AvRoomDataManager.get().isOwner(this.f٤٢٤٦)) {
 *   - L884 [Self vs Other]: if (AvRoomDataManager.get().isOwner(j3)) {
 */
public final class RoomFrameActivity extends AbstractC٣٧٣٤ implements InterfaceC٣٥١٨, InterfaceC٢٤٠٣ {

    public static final /* synthetic */ int f٤٢٣٣ = 0;

    public ActivityRoomBinding f٤٢٣٥;

    public int f٤٢٣٦;

    public int f٤٢٣٧;

    public LivePreviewFragment f٤٢٣٨;

    public int f٤٢٣٩;

    public int f٤٢٤١;

    public boolean f٤٢٤٥;

    public long f٤٢٤٦;

    public boolean f٤٢٤٨;

    public int f٤٢٤٩;

    public boolean f٤٢٥٠;

    public boolean f٤٢٥١;

    public AbstractC٣٧٤٧ f٤٢٥٢;

    public ViewOnClickListenerC١٥٩٧ f٤٢٥٣;

    public final Object f٤٢٤٣ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٣٦٣٦(4));

    public String f٤٢٣٤ = "";

    public String f٤٢٤٢ = "";

    public String f٤٢٤٧ = "";

    public final C٣٧٣٦ f٤٢٤٤ = new C٣٧٣٦();

    public final RunnableC٢٩٠٢ f٤٢٤٠ = new RunnableC٢٩٠٢(this, 7);

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final boolean blackStatusBar() {
        return false;
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void dismissDialog() {
        super.dismissDialog();
        ViewOnClickListenerC١٥٩٧ r0 = this.f٤٢٥٣;
        if (r0 != null) {
            r0.dismiss();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ओथऱछ r1;
        AbstractActivityC٠٦٤٤ activity;
        for (C٢٤٠٥ r2 : (List) this.f٤٢٤٣.getValue()) {
            if (r2 != null && (activity = (r1 = r2.f٩٤٠٨).getActivity()) != null) {
                if (motionEvent == null || motionEvent.getAction() != 0) {
                    activity = null;
                }
                if (activity != null) {
                    EditText currentFocus = activity.getCurrentFocus();
                    Intrinsics.ञड़ख़ॡ(motionEvent);
                    if (currentFocus instanceof EditText) {
                        int[] iArr = {0, 0};
                        EditText editText = currentFocus;
                        editText.getLocationInWindow(iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        int height = editText.getHeight() + i2;
                        int width = editText.getWidth() + i;
                        if (motionEvent.getX() <= i || motionEvent.getX() >= width || motionEvent.getY() <= i2 || motionEvent.getY() >= height) {
                            View currentFocus2 = activity.getCurrentFocus();
                            IBinder windowToken = currentFocus2 != null ? currentFocus2.getWindowToken() : null;
                            AbstractActivityC٠٦٤٤ activity2 = r1.getActivity();
                            Object systemService = activity2 != null ? activity2.getSystemService("input_method") : null;
                            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                            if (inputMethodManager != null) {
                                InputMethodManager inputMethodManager2 = windowToken != null ? inputMethodManager : null;
                                if (inputMethodManager2 != null) {
                                    inputMethodManager2.hideSoftInputFromWindow(windowToken, 2);
                                }
                            }
                        }
                    }
                }
            }
        }
        return super/*android.app.Activity*/.dispatchTouchEvent(motionEvent);
    }

    public final void finish() {
        if (Build.VERSION.SDK_INT < 26 || this.f٤٢٥١ || !(isInPictureInPictureMode() || this.f٤٢٤٨ || AvRoomDataManager.get().isMinimize())) {
            super/*android.app.Activity*/.finish();
            return;
        }
        this.f٤٢٥١ = true;
        AvRoomDataManager.get().setMinimize(false);
        AbstractC٣٧٤٧ r0 = this.f٤٢٥٢;
        if (r0 != null) {
            r0.f١٣٤٠٤ = false;
        }
        this.f٤٢٤٨ = false;
        try {
            finishAndRemoveTask();
        } catch (Exception e) {
            e.printStackTrace();
            super/*android.app.Activity*/.finish();
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final boolean onBackPressedHandled() {
        AbstractC٣٧٤٧ r0 = this.f٤٢٥٢;
        if (r0 != null ? r0.mo١٠٧٣٧() : false) {
            return true;
        }
        if (!AvRoomDataManager.get().isVideoRoom(this.f٤٢٣٧)) {
            return false;
        }
        IMNetEaseManager.get().exitRoom((ॺएतय.ओथऱछ) null);
        finish();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onConfigurationChanged(Configuration configuration) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*इॡॵग.ॺटॸऎ*/.onConfigurationChanged(configuration);
        if (isInPictureInPictureMode()) {
            AvRoomDataManager.get().setMinimize(true);
            AbstractC٣٧٤٧ r2 = this.f٤٢٥٢;
            if (r2 != null) {
                r2.f١٣٤٠٤ = true;
            }
            if (r2 != null) {
                r2.onPictureInPictureModeChanged(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٥٣.AbstractC٣٧٣٤, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) throws IllegalStateException, IllegalArgumentException {
        super.onCreate(bundle);
        ActivityRoomBinding activityRoomBindingInflate = ActivityRoomBinding.inflate(getLayoutInflater());
        this.f٤٢٣٥ = activityRoomBindingInflate;
        setContentView(activityRoomBindingInflate.getRoot());
        Window window = getWindow();
        if (window != null) {
            window.addFlags(128);
        }
        IMNetEaseManager.get().subscribeChatRoomEventObservable(new C٣٧٣٥(this), this);
        m٤١٠٢(getIntent());
        m٤١٠٩();
    }

    @Override // p٢٥٣.AbstractC٣٧٣٤, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        m٤١٠٣();
        VoiceManager.releaseAndStop();
        if (this.f٤٢٣٥ != null) {
            m٤١١٣();
            ActivityRoomBinding activityRoomBinding = this.f٤٢٣٥;
            if (activityRoomBinding == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityRoomBinding.mainContainer.removeAllViews();
            ActivityRoomBinding activityRoomBinding2 = this.f٤٢٣٥;
            if (activityRoomBinding2 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityRoomBinding2.unbind();
        }
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            currentRoomInfo.clearRoomRocket();
        }
        super.onDestroy();
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public final void onHideRoomLoading() {
        ActivityRoomBinding activityRoomBinding = this.f٤٢٣٥;
        if (activityRoomBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        RoomLoadingMaskView roomLoadingMaskView = activityRoomBinding.placeHolder;
        roomLoadingMaskView.getClass();
        ThreadUtil.runOnUiThread(new RunnableC٠٩٦٤(roomLoadingMaskView, 7));
    }

    @CoreEvent(coreClientClass = IAuthClient.class)
    public final void onLogout() {
        this.f٤٢٥١ = true;
        this.f٤٢٤٨ = false;
        AvRoomDataManager.get().setMinimize(false);
        AbstractC٣٧٤٧ r1 = this.f٤٢٥٢;
        if (r1 != null) {
            r1.f١٣٤٠٤ = false;
        }
        super/*android.app.Activity*/.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onNewIntent(Intent intent) throws IllegalStateException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super/*androidx.activity.अधबह*/.onNewIntent(intent);
        setIntent(intent);
        long longExtra = intent.getLongExtra("ROOM_UID", 0L);
        int intExtra = intent.getIntExtra("ROOM_TYPE", 0);
        boolean booleanExtra = intent.getBooleanExtra("extra_restore_minimized_room", false);
        long j = this.f٤٢٤٦;
        int i = this.f٤٢٣٧;
        if (booleanExtra && j == longExtra && i == intExtra) {
            return;
        }
        m٤١٠٣();
        ViewOnClickListenerC١٥٩٧ r0 = this.f٤٢٥٣;
        if (r0 != null) {
            if (r0 != null) {
                r0.dismiss();
            }
            this.f٤٢٥٣ = null;
        }
        m٤١٠٢(intent);
        m٤١٠٩();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.activity.अधबह*/.onPictureInPictureModeChanged(z, configuration);
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        Long lValueOf = currentRoomInfo != null ? Long.valueOf(currentRoomInfo.getRoomId()) : null;
        LogUtil.i("room_log ---> IM", "roomExitTrace onPictureInPictureModeChanged enabled=" + z + ",roomId=" + lValueOf + ",roomUid=" + this.f٤٢٤٦ + ",activity=" + System.identityHashCode(this));
        AvRoomDataManager.get().setMinimize(z);
        AbstractC٣٧٤٧ r7 = this.f٤٢٥٢;
        if (r7 != null) {
            r7.f١٣٤٠٤ = z;
        }
        if (r7 != null) {
            r7.onPictureInPictureModeChanged(z);
        }
        if (z) {
            this.f٤٢٤٨ = true;
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onResume() {
        super.onResume();
        this.f٤٢٤٨ = false;
        this.f٤٢٥٠ = false;
    }

    public final void onStop() {
        if (this.f٤٢٤٨) {
            IMNetEaseManager.get().exitRoom((ॺएतय.ओथऱछ) null);
            this.f٤٢٤٨ = false;
            if (!isFinishing() && !this.f٤٢٥١) {
                finish();
            }
        }
        super.onStop();
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public final void onUpdateRoomLoading() {
        ActivityRoomBinding activityRoomBinding = this.f٤٢٣٥;
        if (activityRoomBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        RoomLoadingMaskView roomLoadingMaskView = activityRoomBinding.placeHolder;
        roomLoadingMaskView.getClass();
        int i = AvRoomDataManager.get().joinAgoraChannelCount;
        ViewRoomLoadingMaskBinding viewRoomLoadingMaskBinding = roomLoadingMaskView.f٥٥٠٣;
        if (i == 1) {
            viewRoomLoadingMaskBinding.tvTip.setText(roomLoadingMaskView.getContext().getString(R.string.loading_join_channel));
        } else if (i == 2) {
            viewRoomLoadingMaskBinding.tvTip.setText(roomLoadingMaskView.getContext().getString(R.string.loading_join_channel_retry1));
        } else {
            if (i != 3) {
                return;
            }
            viewRoomLoadingMaskBinding.tvTip.setText(roomLoadingMaskView.getContext().getString(R.string.loading_join_channel_retry2));
        }
    }

    public final void onUserLeaveHint() {
        super/*android.app.Activity*/.onUserLeaveHint();
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        Long lValueOf = currentRoomInfo != null ? Long.valueOf(currentRoomInfo.getRoomId()) : null;
        LogUtil.i("room_log ---> IM", "roomExitTrace onUserLeaveHint roomId=" + lValueOf + ",roomUid=" + this.f٤٢٤٦ + ",isPip=" + isInPictureInPictureMode() + ",wasInPip=" + this.f٤٢٤٨);
        if (this.f٤٢٥٠) {
            return;
        }
        m٤٠٩٩(true);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003d  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:52:0x010e  */
    public final boolean m٤٠٩٩(boolean z) {
        boolean z2;
        AvRoomDataManager avRoomDataManager;
        if (!m٤١١٢()) {
            if (!z) {
                boolean zIsAudioRoom = AvRoomDataManager.get().isAudioRoom();
                if (AvRoomDataManager.get().isVideoRoom(this.f٤٢٣٧)) {
                    RoomFramePresenter roomFramePresenter = (RoomFramePresenter) getMvpPresenter();
                    long j = this.f٤٢٤٦;
                    roomFramePresenter.getClass();
                    if (AvRoomDataManager.get().isOwner(j)) { // [ROLE: Self vs Other]
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                } else {
                    z2 = false;
                }
                if (zIsAudioRoom || z2) {
                    int pipPermissionRequestCount = DemoCache.readPipPermissionRequestCount();
                    if (pipPermissionRequestCount >= 3) {
                        toast(getString(R.string.pip_permission_denied_close_room_tip));
                        IMNetEaseManager.get().exitRoom((ॺएतय.ओथऱछ) null);
                        finish();
                        return false;
                    }
                    DemoCache.savePipPermissionRequestCount(pipPermissionRequestCount + 1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        try {
                            try {
                                this.f٤٢٥٠ = true;
                                startActivity(new Intent("android.settings.PICTURE_IN_PICTURE_SETTINGS", Uri.parse("package:" + getPackageName())));
                                return false;
                            } catch (Exception e) {
                                this.f٤٢٥٠ = false;
                                e.printStackTrace();
                            }
                        } catch (Exception unused) {
                            this.f٤٢٥٠ = true;
                            startActivity(new Intent("android.settings.PICTURE_IN_PICTURE_SETTINGS"));
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        DemoCache.savePipPermissionRequestCount(0);
        if (this.f٤٢٣٨ == null) {
            if (AvRoomDataManager.get().isVideoRoom(this.f٤٢٣٧)) {
                RoomFramePresenter roomFramePresenter2 = (RoomFramePresenter) getMvpPresenter();
                long j2 = this.f٤٢٤٦;
                roomFramePresenter2.getClass();
                if (!AvRoomDataManager.get().isOwner(j2)) { // [ROLE: Self vs Other]
                    avRoomDataManager = AvRoomDataManager.get();
                    if (!avRoomDataManager.isAudioRoom() && !avRoomDataManager.isRoomOwner()) { // [ROLE: Host / Master / Slave]
                        if (avRoomDataManager.isOwnerOnMic()) {
                            toast(getString(R.string.pip_error_on_mic_tip));
                            return false;
                        }
                        if (avRoomDataManager.isApplyLianMicro()) {
                            toast(getString(R.string.pip_error_apply_mic_tip));
                            return false;
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 26) {
                        PictureInPictureParams.Builder builder = AbstractC٢٩٨٦.m٩٤٢٤();
                        m٤١٠٥(builder);
                        try {
                            return enterPictureInPictureMode(builder.build());
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    } else {
                        IMNetEaseManager.get().exitRoom((ॺएतय.ओथऱछ) null);
                        finish();
                    }
                }
            } else {
                avRoomDataManager = AvRoomDataManager.get();
                if (!avRoomDataManager.isAudioRoom()) {
                    if (avRoomDataManager.isOwnerOnMic()) {
                        toast(getString(R.string.pip_error_on_mic_tip));
                        return false;
                    }
                    if (avRoomDataManager.isApplyLianMicro()) {
                        toast(getString(R.string.pip_error_apply_mic_tip));
                        return false;
                    }
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    PictureInPictureParams.Builder builder2 = AbstractC٢٩٨٦.m٩٤٢٤();
                    m٤١٠٥(builder2);
                    return enterPictureInPictureMode(builder2.build());
                }
                IMNetEaseManager.get().exitRoom((ॺएतय.ओथऱछ) null);
                finish();
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢١٤.InterfaceC٣٥١٨
    public final void mo١٠٣١٠() throws IllegalStateException, IllegalArgumentException {
        ViewOnClickListenerC١٥٩٧ r0 = this.f٤٢٥٣;
        if (r0 != null && r0.getDialog() != null) {
            ViewOnClickListenerC١٥٩٧ r1 = this.f٤٢٥٣;
            Intrinsics.ञड़ख़ॡ(r1);
            Dialog dialog = r1.getDialog();
            Intrinsics.ञड़ख़ॡ(dialog);
            if (dialog.isShowing()) {
                ViewOnClickListenerC١٥٩٧ r2 = this.f٤٢٥٣;
                if (r2 != null) {
                    r2.f٥٨١٣.setVisibility(8);
                    return;
                }
                return;
            }
        }
        String string = getString(R.string.input_pwd);
        String string2 = getString(R.string.ok);
        String string3 = getString(R.string.la);
        ViewOnClickListenerC١٥٩٧ r3 = new ViewOnClickListenerC١٥٩٧();
        Bundle bundle = new Bundle();
        bundle.putString("title", string);
        bundle.putString("okLabel", string2);
        bundle.putString("cancelLabel", string3);
        r3.setArguments(bundle);
        this.f٤٢٥٣ = r3;
        try {
            r3.show(getSupportFragmentManager(), छऎएध.ओथऱछ(ViewOnClickListenerC١٥٩٧.class).ञड़ख़ॡ());
            ViewOnClickListenerC١٥٩٧ r4 = this.f٤٢٥٣;
            if (r4 != null) {
                r4.f٥٨٠٧ = new C٢٦٧٧(this);
            }
        } catch (Exception e) {
            String str = String.format("密码输入框弹出异常：%s", Arrays.copyOf(new Object[]{e.getMessage()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            LogUtil.w("room_log ---> IM", str);
            finish();
        }
    }

    @Override // p٢١٤.InterfaceC٣٥١٨
    public final void mo١٠٣١١() {
        IMNetEaseManager.get().exitRoom((ॺएतय.ओथऱछ) null);
        if (isInPictureInPictureMode()) {
            finish();
            return;
        }
        ((RoomFramePresenter) getMvpPresenter()).m٥٧٥١().getClass();
        RoomInfo roomInfo = C١٦٢٧.m٥٥٩٥();
        if (roomInfo == null) {
            LogUtil.e("room_log ---> IM", "100205 : room is finish -- ");
            toast("100205 : room is finish -- ");
            finish();
            return;
        }
        long roomId = roomInfo.getRoomId();
        long uid = roomInfo.getUid();
        String avatar = roomInfo.getAvatar();
        Intrinsics.checkNotNullParameter(this, "context");
        Intent intent = new Intent(this, VideoRoomMasterFinishedActivity.class);
        intent.putExtra("ROOM_ID", roomId);
        intent.putExtra("ROOM_UID", uid);
        intent.putExtra("ROOM_COVER", avatar);
        startActivity(intent);
    }

    public final void m٤١٠٢(Intent intent) {
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("ROOM_PWD");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f٤٢٣٤ = stringExtra;
        String stringExtra2 = intent.getStringExtra("ROOM_COVER");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f٤٢٤٢ = stringExtra2;
        String stringExtra3 = intent.getStringExtra("ROOM_TITLE");
        this.f٤٢٤٧ = stringExtra3 != null ? stringExtra3 : "";
        this.f٤٢٤٦ = intent.getLongExtra("ROOM_UID", 0L);
        this.f٤٢٣٧ = intent.getIntExtra("ROOM_TYPE", 0);
        this.f٤٢٤١ = intent.getIntExtra("ROOM_VIEW_TYPE", 0);
        this.f٤٢٣٩ = intent.getIntExtra("ROOM_SEAT_COUNT", 0);
        this.f٤٢٤٥ = intent.getBooleanExtra("ROOM_CONNECT_MIC", false);
        this.f٤٢٤٩ = intent.getIntExtra("ROOM_ENTER_TYPE", 0);
        AvRoomDataManager.get().bindRoomUid(this.f٤٢٤٦);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٤١٠٣() {
        AbstractC٠٦٠٧ supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        C٠٦١١ r1 = new C٠٦١١(supportFragmentManager);
        Intrinsics.checkNotNullExpressionValue(r1, "beginTransaction(...)");
        ओथऱछ r0 = this.f٤٢٥٢;
        if (r0 != null) {
            r1.m٢٠٤٣(r0);
        }
        ओथऱछ r2 = this.f٤٢٣٨;
        if (r2 != null) {
            r1.m٢٠٤٣(r2);
            this.f٤٢٣٨ = null;
        }
        r1.m٢٠٤١(true);
        this.f٤٢٣٨ = null;
        this.f٤٢٥٢ = null;
    }

    public final void m٤١٠٤() {
        if (Build.VERSION.SDK_INT < 26 || !isInPictureInPictureMode()) {
            return;
        }
        PictureInPictureParams.Builder builder = AbstractC٢٩٨٦.m٩٤٢٤();
        m٤١٠٥(builder);
        try {
            setPictureInPictureParams(builder.build());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void m٤١٠٥(PictureInPictureParams.Builder builder) {
        builder.setAspectRatio(new Rational(3, 4));
        ActivityRoomBinding activityRoomBinding = this.f٤٢٣٥;
        Rect rect = null;
        if (activityRoomBinding != null) {
            FrameLayout frameLayout = activityRoomBinding.mainContainer;
            if (frameLayout.getWidth() <= 0 || frameLayout.getHeight() <= 0) {
                frameLayout = null;
            }
            if (frameLayout == null) {
                ActivityRoomBinding activityRoomBinding2 = this.f٤٢٣٥;
                if (activityRoomBinding2 == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                frameLayout = activityRoomBinding2.roomRoot;
            }
            Intrinsics.ञड़ख़ॡ(frameLayout);
            Rect rect2 = new Rect();
            if (frameLayout.getGlobalVisibleRect(rect2) && !rect2.isEmpty()) {
                Rational rational = new Rational(3, 4);
                float numerator = rational.getNumerator() / rational.getDenominator();
                if (rect2.width() / rect2.height() > numerator) {
                    int iHeight = (int) (rect2.height() * numerator);
                    int iWidth = ((rect2.width() - iHeight) / 2) + rect2.left;
                    rect = new Rect(iWidth, rect2.top, iHeight + iWidth, rect2.bottom);
                } else {
                    int iWidth2 = (int) (rect2.width() / numerator);
                    int iHeight2 = ((rect2.height() - iWidth2) / 2) + rect2.top;
                    rect = new Rect(rect2.left, iHeight2, rect2.right, iWidth2 + iHeight2);
                }
            }
        }
        if (rect != null) {
            builder.setSourceRectHint(rect);
        }
    }

    @Override // p٢١٤.InterfaceC٣٥١٨
    public final void mo١٠٣١٢() {
        long j = this.f٤٢٤٦;
        int i = this.f٤٢٣٧;
        Intrinsics.checkNotNullParameter(this, "context");
        Intent intent = new Intent(this, RoomFinishedActivity.class);
        intent.putExtra("ROOM_UID", j);
        intent.putExtra("ROOM_TYPE", i);
        startActivity(intent);
        finish();
    }

    @Override // p٢١٤.InterfaceC٣٥١٨
    public final void mo١٠٣١٥(String str) {
        String str2 = str.length() > 0 ? str : null;
        LogUtil.w("room_log ---> IM", "进房失败 --> 弹窗提示错误 errorMsg：".concat(str));
        if (!AvRoomDataManager.get().isMinimize()) {
            getDialogManager().ॺटॸऎ(getString(R.string.tip_tips), str2, false, new C٣٧٣٥(this));
        } else {
            toast(str2);
            finish();
        }
    }

    public final boolean m٤١٠٨() {
        boolean z = Build.VERSION.SDK_INT >= 26;
        boolean z2 = z && m٤١١٢();
        AvRoomDataManager avRoomDataManager = AvRoomDataManager.get();
        return z && z2 && (avRoomDataManager.isAudioRoom() || ((!avRoomDataManager.isInVideoRoom() || !avRoomDataManager.isRoomOwner()) && !avRoomDataManager.isOwnerOnMic() && !avRoomDataManager.isApplyLianMicro()));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0037  */
    /* JADX WARN: Code duplicated, block: B:20:0x0068  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.fragment.app.Fragment, com.dika.mobile.room.avroom.fragment.prepare.LivePreviewFragment, java.lang.Object] */
    public final void m٤١٠٩() throws IllegalStateException, IllegalArgumentException {
        RoomFramePresenter roomFramePresenter;
        long j;
        int i;
        String str;
        String str2;
        String str3;
        boolean z;
        int i2;
        int i3;
        int i4;
        Unit unit;
        if (this.f٤٢٤١ != 1) {
            ActivityRoomBinding activityRoomBinding = this.f٤٢٣٥;
            if (activityRoomBinding == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            RoomLoadingMaskView roomLoadingMaskView = activityRoomBinding.placeHolder;
            roomLoadingMaskView.getClass();
            ThreadUtil.runOnUiThread(new RunnableC٠٩٦٤(roomLoadingMaskView, 7));
            LivePreviewFragment.f٤٥٧٤.getClass();
            ?? livePreviewFragment = new LivePreviewFragment();
            livePreviewFragment.f٤٥٩٣.षग़य़ख((Object) livePreviewFragment, LivePreviewFragment.f٤٥٧٣[0], this);
            AbstractC٠٦٠٧ supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            C٠٦١١ r5 = new C٠٦١١(supportFragmentManager);
            ActivityRoomBinding activityRoomBinding2 = this.f٤٢٣٥;
            if (activityRoomBinding2 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            r5.m٢٠٤٨(activityRoomBinding2.mainContainer.getId(), livePreviewFragment, null);
            r5.m٢٠٤١(true);
            this.f٤٢٣٨ = livePreviewFragment;
            return;
        }
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo == null) {
            roomFramePresenter = (RoomFramePresenter) getMvpPresenter();
            j = this.f٤٢٤٦;
            i = this.f٤٢٣٧;
            str = this.f٤٢٣٤;
            str2 = this.f٤٢٤٢;
            str3 = this.f٤٢٤٧;
            z = this.f٤٢٤٥;
            i2 = this.f٤٢٣٩;
            i3 = this.f٤٢٤٩;
            roomFramePresenter.getClass();
            Intrinsics.checkNotNullParameter(str, "roomPwd");
            Intrinsics.checkNotNullParameter(str2, "cover");
            Intrinsics.checkNotNullParameter(str3, "title");
            if (ReUsedWebSocketManager.INSTANCE.isImLogin()) {
                roomFramePresenter.m٥٧٥٠(j, i, str, str2, str3, z, i2, false, i3);
            }
            m٤١١١();
        } else {
            if (currentRoomInfo.getUid() != this.f٤٢٤٦ || currentRoomInfo.getRoomType() != 3) {
                currentRoomInfo = null;
            }
            if (currentRoomInfo != null) {
                m٤١١١();
                AbstractC٣٧٤٧ r2 = this.f٤٢٥٢;
                if (r2 != null) {
                    r2.mo١٠٦٦٦(currentRoomInfo);
                    unit = Unit.ओथऱछ;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    roomFramePresenter = (RoomFramePresenter) getMvpPresenter();
                    j = this.f٤٢٤٦;
                    i = this.f٤٢٣٧;
                    str = this.f٤٢٣٤;
                    str2 = this.f٤٢٤٢;
                    str3 = this.f٤٢٤٧;
                    z = this.f٤٢٤٥;
                    i2 = this.f٤٢٣٩;
                    i3 = this.f٤٢٤٩;
                    roomFramePresenter.getClass();
                    Intrinsics.checkNotNullParameter(str, "roomPwd");
                    Intrinsics.checkNotNullParameter(str2, "cover");
                    Intrinsics.checkNotNullParameter(str3, "title");
                    if (ReUsedWebSocketManager.INSTANCE.isImLogin()) {
                        roomFramePresenter.m٥٧٥٠(j, i, str, str2, str3, z, i2, false, i3);
                    }
                    m٤١١١();
                }
            } else {
                roomFramePresenter = (RoomFramePresenter) getMvpPresenter();
                j = this.f٤٢٤٦;
                i = this.f٤٢٣٧;
                str = this.f٤٢٣٤;
                str2 = this.f٤٢٤٢;
                str3 = this.f٤٢٤٧;
                z = this.f٤٢٤٥;
                i2 = this.f٤٢٣٩;
                i3 = this.f٤٢٤٩;
                roomFramePresenter.getClass();
                Intrinsics.checkNotNullParameter(str, "roomPwd");
                Intrinsics.checkNotNullParameter(str2, "cover");
                Intrinsics.checkNotNullParameter(str3, "title");
                if (ReUsedWebSocketManager.INSTANCE.isImLogin()) {
                    roomFramePresenter.m٥٧٥٠(j, i, str, str2, str3, z, i2, false, i3);
                }
                m٤١١١();
            }
        }
        if (AvRoomDataManager.get().hasJoinAgoraChannelSuccess || (i4 = this.f٤٢٣٧) == 7) {
            ActivityRoomBinding activityRoomBinding3 = this.f٤٢٣٥;
            if (activityRoomBinding3 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            RoomLoadingMaskView roomLoadingMaskView2 = activityRoomBinding3.placeHolder;
            roomLoadingMaskView2.getClass();
            ThreadUtil.runOnUiThread(new RunnableC٠٩٦٤(roomLoadingMaskView2, 7));
            return;
        }
        ActivityRoomBinding activityRoomBinding4 = this.f٤٢٣٥;
        if (activityRoomBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        RoomLoadingMaskView roomLoadingMaskView3 = activityRoomBinding4.placeHolder;
        long j2 = this.f٤٢٤٦;
        roomLoadingMaskView3.getClass();
        ThreadUtil.runOnUiThread(new RunnableC١٥٨٥(roomLoadingMaskView3, i4, j2));
        ActivityRoomBinding activityRoomBinding5 = this.f٤٢٣٥;
        if (activityRoomBinding5 != null) {
            activityRoomBinding5.placeHolder.f٥٥٠٤ = this;
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    public final boolean m٤١١٠() {
        PackageManager packageManager = getPackageManager();
        return packageManager != null && packageManager.hasSystemFeature("android.software.picture_in_picture");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [androidx.fragment.app.ओथऱछ] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v5, types: [क़दझन.ईॽॺड] */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.app.Activity, androidx.fragment.app.यॿळप, com.dika.mobile.base.activity.षग़य़ख, com.dika.mobile.room.RoomFrameActivity, com.tongdaxing.erban.libcommon.base.ओथऱछ] */
    public final void m٤١١١() {
        ?? r0;
        ओथऱछ videoRoomSlaveDetailFragment;
        Window window;
        if (!AvRoomDataManager.get().isOwner(this.f٤٢٤٦)) { // [ROLE: Self vs Other]
            RoomFramePresenter roomFramePresenter = (RoomFramePresenter) getMvpPresenter();
            long j = this.f٤٢٤٦;
            roomFramePresenter.getClass();
            IUserCore core = CoreManager.getCore(IUserCore.class);
            if (core != null) {
                core.requestUserInfo(j, (HttpRequestCallBack) null);
            }
        }
        if (!DemoCache.readIsCanScreenShoot() && this.f٤٢٣٧ != 3 && (window = getWindow()) != null) {
            window.addFlags(8192);
        }
        int i = this.f٤٢٣٧;
        if (i == 3) {
            long j2 = this.f٤٢٤٦;
            ओथऱछ audioRoomDetailFragment = new AudioRoomDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putLong("ROOM_UID", j2);
            bundle.putInt("ROOM_TYPE", 3);
            audioRoomDetailFragment.setArguments(bundle);
            r0 = audioRoomDetailFragment;
        } else if (i == 6) {
            RoomFramePresenter roomFramePresenter2 = (RoomFramePresenter) getMvpPresenter();
            long j3 = this.f٤٢٤٦;
            roomFramePresenter2.getClass();
            if (AvRoomDataManager.get().isOwner(j3)) { // [ROLE: Self vs Other]
                long j4 = this.f٤٢٤٦;
                ओथऱछ videoRoomMasterDetailFragment = new VideoRoomMasterDetailFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("ROOM_UID", j4);
                bundle2.putInt("ROOM_TYPE", 6);
                videoRoomMasterDetailFragment.setArguments(bundle2);
                r0 = videoRoomMasterDetailFragment;
            } else {
                long j5 = this.f٤٢٤٦;
                String str = this.f٤٢٤٢;
                Bundle bundle3 = new Bundle();
                videoRoomSlaveDetailFragment = new VideoRoomSlaveDetailFragment();
                bundle3.putLong("ROOM_UID", j5);
                bundle3.putInt("ROOM_TYPE", 6);
                bundle3.putString("ROOM_COVER", str);
                videoRoomSlaveDetailFragment.setArguments(bundle3);
                r0 = videoRoomSlaveDetailFragment;
            }
        } else if (i == 8) {
            RoomFramePresenter roomFramePresenter3 = (RoomFramePresenter) getMvpPresenter();
            long j6 = this.f٤٢٤٦;
            roomFramePresenter3.getClass();
            if (AvRoomDataManager.get().isOwner(j6)) { // [ROLE: Self vs Other]
                long j7 = this.f٤٢٤٦;
                int i2 = this.f٤٢٣٩;
                ओथऱछ videoRoomMasterMultiDetailFragment = new VideoRoomMasterMultiDetailFragment();
                Bundle bundle4 = new Bundle();
                bundle4.putInt("ROOM_SEAT_COUNT", i2);
                bundle4.putLong("ROOM_UID", j7);
                bundle4.putInt("ROOM_TYPE", 8);
                videoRoomMasterMultiDetailFragment.setArguments(bundle4);
                r0 = videoRoomMasterMultiDetailFragment;
            } else {
                long j8 = this.f٤٢٤٦;
                String str2 = this.f٤٢٤٢;
                Bundle bundle5 = new Bundle();
                videoRoomSlaveDetailFragment = new VideoRoomSlaveMultiDetailFragment();
                bundle5.putLong("ROOM_UID", j8);
                bundle5.putInt("ROOM_TYPE", 8);
                bundle5.putString("ROOM_COVER", str2);
                videoRoomSlaveDetailFragment.setArguments(bundle5);
                r0 = videoRoomSlaveDetailFragment;
            }
        } else if (i != 10) {
            r0 = 0;
        } else {
            RoomFramePresenter roomFramePresenter4 = (RoomFramePresenter) getMvpPresenter();
            long j9 = this.f٤٢٤٦;
            roomFramePresenter4.getClass();
            if (AvRoomDataManager.get().isOwner(j9)) { // [ROLE: Self vs Other]
                long j10 = this.f٤٢٤٦;
                ओथऱछ videoRoomMasterBiuniqueDetailFragment = new VideoRoomMasterBiuniqueDetailFragment();
                Bundle bundle6 = new Bundle();
                bundle6.putLong("ROOM_UID", j10);
                bundle6.putInt("ROOM_TYPE", 10);
                videoRoomMasterBiuniqueDetailFragment.setArguments(bundle6);
                r0 = videoRoomMasterBiuniqueDetailFragment;
            } else {
                long j11 = this.f٤٢٤٦;
                String str3 = this.f٤٢٤٢;
                Bundle bundle7 = new Bundle();
                videoRoomSlaveDetailFragment = new VideoRoomSlaveBiuniqueDetailFragment();
                bundle7.putLong("ROOM_UID", j11);
                bundle7.putInt("ROOM_TYPE", 10);
                bundle7.putString("ROOM_COVER", str3);
                videoRoomSlaveDetailFragment.setArguments(bundle7);
                r0 = videoRoomSlaveDetailFragment;
            }
        }
        this.f٤٢٥٢ = r0;
        if (this.f٤٢٣٨ != null) {
            AbstractC٠٦٠٧ supportFragmentManager = getSupportFragmentManager();
            ?? r1 = AbstractC٠٠٠٠.m٢٧(supportFragmentManager, supportFragmentManager);
            ओथऱछ r3 = this.f٤٢٣٨;
            Intrinsics.ञड़ख़ॡ(r3);
            r1.m٢٠٤٣(r3);
            r1.m٢٠٤١(true);
            this.f٤٢٣٨ = null;
        }
        ओथऱछ r2 = this.f٤٢٥٢;
        if (r2 == null) {
            LogUtil.e("room_log ---> IM", "please update your app version!");
            toast("please update your app version!");
            finish();
            return;
        }
        AbstractC٠٦٠٧ supportFragmentManager2 = getSupportFragmentManager();
        C٠٦١١ r4 = AbstractC٠٠٠٠.m٢٧(supportFragmentManager2, supportFragmentManager2);
        ActivityRoomBinding activityRoomBinding = this.f٤٢٣٥;
        if (activityRoomBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        r4.m٢٠٤٨(activityRoomBinding.mainContainer.getId(), r2, null);
        r4.m٢٠٤١(true);
    }

    public final boolean m٤١١٢() {
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            return false;
        }
        Object systemService = getSystemService("appops");
        AppOpsManager appOpsManager = systemService instanceof AppOpsManager ? (AppOpsManager) systemService : null;
        if (appOpsManager == null) {
            return false;
        }
        return (i >= 29 ? appOpsManager.unsafeCheckOpNoThrow("android:picture_in_picture", Process.myUid(), getPackageName()) : appOpsManager.checkOpNoThrow("android:picture_in_picture", Process.myUid(), getPackageName())) == 0;
    }

    public final void m٤١١٣() {
        ActivityRoomBinding activityRoomBinding = this.f٤٢٣٥;
        if (activityRoomBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityRoomBinding.imError.removeCallbacks(this.f٤٢٤٠);
        ActivityRoomBinding activityRoomBinding2 = this.f٤٢٣٥;
        if (activityRoomBinding2 != null) {
            ॺलऎऑ.ङछॿश(activityRoomBinding2.imError);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // p٢٥٣.AbstractC٣٧٣٤, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}