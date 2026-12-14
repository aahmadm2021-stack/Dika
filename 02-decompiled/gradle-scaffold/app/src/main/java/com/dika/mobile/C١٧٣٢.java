package com.dika.mobile;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.AbstractC٠٧٢٣;
import androidx.lifecycle.InterfaceC٠٧٢٠;
import androidx.room.C٠٩٤٢;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.dika.mobile.room.RoomFrameActivity;
import com.dika.mobile.room.presenter.frame.RoomFramePresenter;
import com.dika.mobile.ui.BiuniqueGuideActivity;
import com.dika.mobile.ui.MainActivity;
import com.luck.picture.lib.basic.PictureSelectorSupporterActivity;
import com.tongdaxing.erban.libcommon.pictureselector.SystemPhotoPickerActivity;
import com.tongdaxing.xchat_core.auth.IAuthClient;
import com.tongdaxing.xchat_core.bean.room.biunique.IVideoCall;
import com.tongdaxing.xchat_core.bean.room.biunique.IVideoCallClient;
import com.tongdaxing.xchat_core.bean.room.biunique.IdleCallTipTimer;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.ext.ActivityExtKt;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.photo.SystemPhotoSelectionActivity;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.yalantis.ucrop.UCropActivity;
import com.yuhuankj.tmxq.ui.onetoone.bean.VideoCallState;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import p٢٥٨.C٣٧٥٣;
import p٢٥٨.C٣٧٥٤;
import p٢٥٨.C٣٧٥٦;
import p٢٥٨.C٣٧٥٧;
import p٢٦٢.AbstractC٣٧٧٩;
import p٣١٤.AbstractC٤٠٧٦;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Self / Owner View, Host / Room Owner vs Audience
 * Self / Owner View Signals: getCurrentUserId
 * Domain Role Signals: isRoomOwner
 * Key Role Branches:
 *   - L309 [Self vs Other]: if (roomFrameActivity.f٤٢٤١ != 1 || (roomFrameActivity.f٤٢٣٧ != 3 && roomFrameActivity.f٤٢٤٦ == 
 *   - L321 [Host / Master / Slave]: if ((AvRoomDataManager.get().isVideoLiveRoom() && AvRoomDataManager.get().isRoomOwner()) || (AvR
 */

public final class C١٧٣٢ implements Application.ActivityLifecycleCallbacks {

    public C٣٧٥٣ f٧٢١٦;

    public WeakReference f٧٢١٧;

    public C٣٧٥٧ f٧٢١٨;

    public C٣٧٥٦ f٧٢١٩;

    public C٣٧٥٤ f٧٢٢٠;

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FrameLayout decorView = ActivityExtKt.getDecorView(activity);
        if (decorView != null) {
            C٣٧٥٤ r0 = this.f٧٢٢٠;
            if (Intrinsics.ओथऱछ(r0 != null ? r0.getParent() : null, decorView)) {
                decorView.removeView(this.f٧٢٢٠);
            }
            C٣٧٥٧ r1 = this.f٧٢١٨;
            if (Intrinsics.ओथऱछ(r1 != null ? r1.getParent() : null, decorView)) {
                decorView.removeView(this.f٧٢١٨);
            }
            C٣٧٥٦ r2 = this.f٧٢١٩;
            if (Intrinsics.ओथऱछ(r2 != null ? r2.getParent() : null, decorView)) {
                decorView.removeView(this.f٧٢١٩);
            }
            m٦٥٩٠(decorView);
        }
    }

    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof MainActivity) {
            IdleCallTipTimer.INSTANCE.pause();
        }
    }

    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Log.d("展示activity", "onActivityResumed -> " + activity.getLocalClassName());
        if (activity instanceof MainActivity) {
            IdleCallTipTimer.INSTANCE.start(AbstractC٠٧٢٣.m٢٢١٤((InterfaceC٠٧٢٠) activity), new C٠٩٤٢(3));
        }
        m٦٥٩١(activity);
        m٦٥٩٣(activity);
        m٦٥٩٤(activity);
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "outState");
    }

    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @CoreEvent(coreClientClass = IAuthClient.class)
    public final void onLogout() {
        IdleCallTipTimer.INSTANCE.reset();
    }

    @CoreEvent(coreClientClass = IVideoCallClient.class)
    public final void onMasterPrepareMatch() {
        Activity activity;
        Log.d("测试展示随机匹配", "onMasterPrepareMatch");
        WeakReference topActivity = BasicConfig.INSTANCE.getTopActivity();
        if (topActivity == null || (activity = (Activity) topActivity.get()) == null) {
            return;
        }
        IVideoCall core = CoreManager.getCore(IVideoCall.class);
        VideoCallState videoCallStateValue = core != null ? core.getVideoCallStateValue() : null;
        if (videoCallStateValue != VideoCallState.None && videoCallStateValue != VideoCallState.Matching) {
            m٦٥٩٠(ActivityExtKt.getDecorView(activity));
            return;
        }
        m٦٥٩٢(activity);
        C٣٧٥٣ r0 = this.f٧٢١٦;
        if (r0 != null) {
            r0.m١٠٧٧٨();
        }
    }

    @CoreEvent(coreClientClass = IVideoCallClient.class)
    public final void onShowVideoCallView(boolean z) {
        Activity activity;
        WeakReference topActivity = BasicConfig.INSTANCE.getTopActivity();
        if (topActivity == null || (activity = (Activity) topActivity.get()) == null) {
            return;
        }
        if (!z) {
            FrameLayout decorView = ActivityExtKt.getDecorView(activity);
            if (decorView != null) {
                C٣٧٥٤ r2 = this.f٧٢٢٠;
                if (Intrinsics.ओथऱछ(r2 != null ? r2.getParent() : null, decorView)) {
                    decorView.removeView(this.f٧٢٢٠);
                }
            }
            m٦٥٩٤(activity);
            return;
        }
        m٦٥٩١(activity);
        FrameLayout decorView2 = ActivityExtKt.getDecorView(activity);
        if (decorView2 != null) {
            C٣٧٥٦ r0 = this.f٧٢١٩;
            if (Intrinsics.ओथऱछ(r0 != null ? r0.getParent() : null, decorView2)) {
                decorView2.removeView(this.f٧٢١٩);
            }
        }
        m٦٥٩٠(decorView2);
    }

    @CoreEvent(coreClientClass = IVideoCallClient.class)
    public final void onShowVideoGetCallView(boolean z) {
        Activity activity;
        WeakReference topActivity = BasicConfig.INSTANCE.getTopActivity();
        if (topActivity == null || (activity = (Activity) topActivity.get()) == null) {
            return;
        }
        if (!z) {
            FrameLayout decorView = ActivityExtKt.getDecorView(activity);
            if (decorView != null) {
                C٣٧٥٧ r2 = this.f٧٢١٨;
                if (Intrinsics.ओथऱछ(r2 != null ? r2.getParent() : null, decorView)) {
                    decorView.removeView(this.f٧٢١٨);
                }
            }
            m٦٥٩٤(activity);
            return;
        }
        m٦٥٩٣(activity);
        FrameLayout decorView2 = ActivityExtKt.getDecorView(activity);
        if (decorView2 != null) {
            C٣٧٥٦ r0 = this.f٧٢١٩;
            if (Intrinsics.ओथऱछ(r0 != null ? r0.getParent() : null, decorView2)) {
                decorView2.removeView(this.f٧٢١٩);
            }
        }
        m٦٥٩٠(decorView2);
    }

    @CoreEvent(coreClientClass = IVideoCallClient.class)
    public final void onSlaveMatchChange() {
        Activity activity;
        WeakReference topActivity = BasicConfig.INSTANCE.getTopActivity();
        if (topActivity == null || (activity = (Activity) topActivity.get()) == null) {
            return;
        }
        IVideoCall core = CoreManager.getCore(IVideoCall.class);
        if ((core != null ? core.getVideoCallStateValue() : null) == VideoCallState.Matching) {
            m٦٥٨٩(activity);
            return;
        }
        FrameLayout decorView = ActivityExtKt.getDecorView(activity);
        if (decorView == null) {
            return;
        }
        C٣٧٥٦ r1 = this.f٧٢١٩;
        if (Intrinsics.ओथऱछ(r1 != null ? r1.getParent() : null, decorView)) {
            decorView.removeView(this.f٧٢١٩);
        }
    }

    public final void m٦٥٨٩(Activity activity) {
        ViewGroup decorView;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((activity instanceof AbstractC٤٠٧٦) || (activity instanceof BiuniqueGuideActivity) || (decorView = ActivityExtKt.getDecorView(activity)) == null) {
            return;
        }
        IVideoCall core = CoreManager.getCore(IVideoCall.class);
        if ((core != null ? core.getVideoCallStateValue() : null) == VideoCallState.Matching) {
            IUserCore core2 = CoreManager.getCore(IUserCore.class);
            UserInfo cacheLoginUserInfo = core2 != null ? core2.getCacheLoginUserInfo() : null;
            if (cacheLoginUserInfo == null || cacheLoginUserInfo.getGender() != 1) {
                return;
            }
            WeakReference weakReference = this.f٧٢١٧;
            if ((weakReference != null ? (ViewGroup) weakReference.get() : null) == decorView) {
                C٣٧٥٦ r0 = this.f٧٢١٩;
                if ((r0 != null ? r0.getParent() : null) == decorView) {
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(this.f٧٢١٩);
                    return;
                }
            }
            C٣٧٥٦ r1 = this.f٧٢١٩;
            if (r1 == null) {
                Application application = AbstractC١٢٩٥.m٣٥١٦();
                Intrinsics.checkNotNullExpressionValue(application, "getApp(...)");
                this.f٧٢١٩ = new C٣٧٥٦(application);
            } else {
                ViewParent parent = r1.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(this.f٧٢١٩);
                }
            }
            this.f٧٢١٧ = new WeakReference(decorView);
            decorView.addView(this.f٧٢١٩);
        }
    }

    public final void m٦٥٩٠(FrameLayout frameLayout) {
        if (frameLayout == null) {
            return;
        }
        C٣٧٥٣ r0 = this.f٧٢١٦;
        if (Intrinsics.ओथऱछ(r0 != null ? r0.getParent() : null, frameLayout)) {
            frameLayout.removeView(this.f٧٢١٦);
        }
    }

    public final void m٦٥٩١(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewGroup decorView = ActivityExtKt.getDecorView(activity);
        if (decorView != null) {
            IVideoCall core = CoreManager.getCore(IVideoCall.class);
            if (core != null ? core.isShowVideoCallView() : false) {
                WeakReference weakReference = this.f٧٢١٧;
                if ((weakReference != null ? (ViewGroup) weakReference.get() : null) == decorView) {
                    C٣٧٥٤ r0 = this.f٧٢٢٠;
                    if ((r0 != null ? r0.getParent() : null) == decorView) {
                        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(this.f٧٢٢٠);
                        return;
                    }
                }
                C٣٧٥٤ r1 = this.f٧٢٢٠;
                if (r1 == null) {
                    Application application = AbstractC١٢٩٥.m٣٥١٦();
                    Intrinsics.checkNotNullExpressionValue(application, "getApp(...)");
                    this.f٧٢٢٠ = new C٣٧٥٤(application);
                } else {
                    ViewParent parent = r1.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(this.f٧٢٢٠);
                    }
                }
                this.f٧٢١٧ = new WeakReference(decorView);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(this.f٧٢٢٠);
                decorView.addView(this.f٧٢٢٠);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0050  */
    public final void m٦٥٩٢(Activity activity) {
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewGroup decorView = ActivityExtKt.getDecorView(activity);
        if (decorView == null) {
            return;
        }
        boolean z2 = false;
        boolean z3 = (activity instanceof AbstractC٤٠٧٦) || (activity instanceof BiuniqueGuideActivity) || (activity instanceof AbstractC٣٧٧٩) || (activity instanceof PictureSelectorSupporterActivity) || (activity instanceof SystemPhotoPickerActivity) || (activity instanceof SystemPhotoSelectionActivity) || (activity instanceof UCropActivity);
        if (activity instanceof RoomFrameActivity) {
            RoomFrameActivity roomFrameActivity = (RoomFrameActivity) activity;
            if (roomFrameActivity.f٤٢٤١ != 1 || (roomFrameActivity.f٤٢٣٧ != 3 && roomFrameActivity.f٤٢٤٦ == ((RoomFramePresenter) roomFrameActivity.getMvpPresenter()).getCurrentUserId())) { // [ROLE: Self vs Other]
                z = false;
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        IVideoCall core = CoreManager.getCore(IVideoCall.class);
        VideoCallState videoCallStateValue = core != null ? core.getVideoCallStateValue() : null;
        IUserCore core2 = CoreManager.getCore(IUserCore.class);
        UserInfo cacheLoginUserInfo = core2 != null ? core2.getCacheLoginUserInfo() : null;
        if ((AvRoomDataManager.get().isVideoLiveRoom() && AvRoomDataManager.get().isRoomOwner()) || (AvRoomDataManager.get().isMultiVideoRoom() && (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isOwnerOnMic()))) {
            z2 = true;
        }
        Log.d("测试展示随机匹配", "dealMasterMatchView -> isExcludedActivity:" + z3 + ",videoCallState:" + videoCallStateValue + ",isRoomPageCanShow:" + z + ",isOnVideoMic:" + z2 + ",roomType:" + AvRoomDataManager.get().getCurrentRoomType() + ",isRoomOwner:" + AvRoomDataManager.get().isRoomOwner());
        if (z3 || !((videoCallStateValue == VideoCallState.None || videoCallStateValue == VideoCallState.Matching) && cacheLoginUserInfo != null && cacheLoginUserInfo.getGender() == 2 && cacheLoginUserInfo.isShowCallButton() && z && !z2)) {
            m٦٥٩٠(decorView);
            return;
        }
        WeakReference weakReference = this.f٧٢١٧;
        if ((weakReference != null ? (ViewGroup) weakReference.get() : null) == decorView) {
            C٣٧٥٣ r11 = this.f٧٢١٦;
            if ((r11 != null ? r11.getParent() : null) == decorView) {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(this.f٧٢١٦);
                return;
            }
        }
        C٣٧٥٣ r12 = this.f٧٢١٦;
        if (r12 == null) {
            Application application = AbstractC١٢٩٥.m٣٥١٦();
            Intrinsics.checkNotNullExpressionValue(application, "getApp(...)");
            this.f٧٢١٦ = new C٣٧٥٣(application);
        } else {
            ViewParent parent = r12.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this.f٧٢١٦);
            }
        }
        this.f٧٢١٧ = new WeakReference(decorView);
        decorView.addView(this.f٧٢١٦);
    }

    public final void m٦٥٩٣(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewGroup decorView = ActivityExtKt.getDecorView(activity);
        if (decorView != null) {
            IVideoCall core = CoreManager.getCore(IVideoCall.class);
            if (core != null ? core.isShowVideoGetCallView() : false) {
                WeakReference weakReference = this.f٧٢١٧;
                if ((weakReference != null ? (ViewGroup) weakReference.get() : null) == decorView) {
                    C٣٧٥٧ r0 = this.f٧٢١٨;
                    if ((r0 != null ? r0.getParent() : null) == decorView) {
                        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(this.f٧٢١٨);
                        return;
                    }
                }
                C٣٧٥٧ r1 = this.f٧٢١٨;
                if (r1 == null) {
                    Application application = AbstractC١٢٩٥.m٣٥١٦();
                    Intrinsics.checkNotNullExpressionValue(application, "getApp(...)");
                    this.f٧٢١٨ = new C٣٧٥٧(application);
                } else {
                    ViewParent parent = r1.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(this.f٧٢١٨);
                    }
                }
                this.f٧٢١٧ = new WeakReference(decorView);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(this.f٧٢١٨);
                decorView.addView(this.f٧٢١٨);
            }
        }
    }

    public final void m٦٥٩٤(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        m٦٥٨٩(activity);
        Log.d("测试展示随机匹配", "dealMatch");
        m٦٥٩٢(activity);
    }
}