package com.tongdaxing.xchat_core.base;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import androidx.activity.AbstractC٠٠٥٤;
import androidx.databinding.AbstractC٠٤٠٨;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.blankj.utilcode.util.C١٣٠٧;
import com.bumptech.glide.ComponentCallbacks2C١٤٢٥;
import com.juxiao.androidx.widget.AppToolBar;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.ext.ActivityExtKt;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٠١٢.InterfaceC٢٤١٤;
import p٠٢٠.AbstractActivityC٢٤٩٤;
import p٠٢٠.DialogC٢٤٦١;
import p٢٦٢.DialogInterfaceOnDismissListenerC٣٧٧٨;
import p٢٦٦.AbstractC٣٧٩٧;
import अईय़ल.ईॽॺड;
import ॻदऒऊ.ञड़ख़ॡ;
import ॻदऒऊ.षग़य़ख;

@Metadata
public abstract class BaseMvvmActivity<VB extends InterfaceC٢٤١٤> extends AbstractActivityC٢٤٩٤ implements षग़य़ख, ॺएतय.षग़य़ख {
    private VB _binding;
    private AbstractC٠٠٥٤ commonBackPressedCallback;
    private ईॽॺड loadingDialog;
    private io.reactivex.disposables.ओथऱछ mCompositeDisposable;
    private ञड़ख़ॡ mListener;
    private View mRootView;

    public static final void back$lambda$7(BaseMvvmActivity baseMvvmActivity) {
        baseMvvmActivity.getOnBackPressedDispatcher().m١٢٥();
    }

    private final void fixOrientation() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mActivityInfo");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Intrinsics.ॺलऎऑ(obj, "null cannot be cast to non-null type android.content.pm.ActivityInfo");
            ((ActivityInfo) obj).screenOrientation = -1;
            declaredField.setAccessible(false);
        } catch (Exception e) {
            AbstractC٠٩٨٦.m٢٩٢٥("exception_logging e.message=", e.getMessage(), "BaseMvvmActivity");
        }
    }

    private final boolean isTranslucentOrFloating() {
        boolean zBooleanValue;
        Exception e;
        try {
            Object obj = Class.forName("com.android.internal.R$styleable").getField("Window").get((Object) null);
            Intrinsics.ॺलऎऑ(obj, "null cannot be cast to non-null type kotlin.IntArray");
            TypedArray typedArrayObtainStyledAttributes = obtainStyledAttributes((int[]) obj);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            Method method = ActivityInfo.class.getMethod("isTranslucentOrFloating", new Class[]{TypedArray.class});
            method.setAccessible(true);
            Object objInvoke = method.invoke((Object) null, new Object[]{typedArrayObtainStyledAttributes});
            Intrinsics.ॺलऎऑ(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            zBooleanValue = ((Boolean) objInvoke).booleanValue();
            try {
                method.setAccessible(false);
                return zBooleanValue;
            } catch (Exception e2) {
                e = e2;
                AbstractC٠٩٨٦.m٢٩٢٥("exception_logging e.message=", e.getMessage(), "BaseMvvmActivity");
                return zBooleanValue;
            }
        } catch (Exception e3) {
            zBooleanValue = false;
            e = e3;
        }
    }

    public static final void onCreate$lambda$1(BaseMvvmActivity baseMvvmActivity, RoomEvent roomEvent) {
        if (roomEvent == null || roomEvent.getEvent() == 0) {
            return;
        }
        baseMvvmActivity.onReceiveChatRoomEvent(roomEvent);
    }

    private final void setupOnBackPressedDispatcher() {
        AbstractC٠٠٥٤ r0 = new AbstractC٠٠٥٤(this) { // from class: com.tongdaxing.xchat_core.base.BaseMvvmActivity.setupOnBackPressedDispatcher.1
            final /* synthetic */ BaseMvvmActivity<VB> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(true);
                this.this$0 = this;
            }

            @Override // androidx.activity.AbstractC٠٠٥٤
            public void handleOnBackPressed() {
                ActivityExtKt.hideIME$default(this.this$0, (View) null, 1, (Object) null);
                if (this.this$0.onBackPressedHandled()) {
                    return;
                }
                this.this$0.dispatchBackPressedToNextHandler();
            }
        };
        getOnBackPressedDispatcher().m١٢٣(this, r0);
        this.commonBackPressedCallback = r0;
    }

    public static /* synthetic */ void showLoading$default(BaseMvvmActivity baseMvvmActivity, String str, int i, Object obj) throws UnsupportedOperationException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showLoading");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        baseMvvmActivity.showLoading(str);
    }

    private final Configuration updateConfigurationIfSupported(Configuration configuration) {
        if (!configuration.getLocales().isEmpty()) {
            return configuration;
        }
        Locale locale = com.juxiao.androidx.international.utils.ओथऱछ.षग़य़ख(this);
        configuration.setLocale(locale);
        configuration.setLocale(locale);
        Resources resources = AbstractC١٢٩٥.m٣٥١٦().getResources();
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        return configuration;
    }

    public void addDisposable(io.reactivex.disposables.षग़य़ख r2) {
        if (r2 == null) {
            return;
        }
        if (this.mCompositeDisposable == null) {
            this.mCompositeDisposable = new io.reactivex.disposables.ओथऱछ();
        }
        io.reactivex.disposables.ओथऱछ r0 = this.mCompositeDisposable;
        if (r0 != null) {
            r0.षग़य़ख(r2);
        }
    }

    public void applyOverrideConfiguration(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "overrideConfiguration");
        super/*android.view.ContextThemeWrapper*/.applyOverrideConfiguration(updateConfigurationIfSupported(configuration));
    }

    @Override // p٠٢٠.AbstractActivityC٢٤٩٤
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        applyOverrideConfiguration(new Configuration());
    }

    public final void back(AppToolBar appToolBar) {
        Intrinsics.checkNotNullParameter(appToolBar, "appToolBar");
        appToolBar.setOnLeftImgBtnClickListener(new C٢٣٤٣(this));
    }

    public boolean blackStatusBar() {
        return true;
    }

    public void checkPermission(ञड़ख़ॡ r2, int i, String... strArr) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        Intrinsics.checkNotNullParameter(strArr, "mPerms");
        this.mListener = r2;
        if (!AbstractC٣٧٩٧.m١٠٩٠٥(this, (String[]) Arrays.copyOf(strArr, strArr.length))) {
            AbstractC٣٧٩٧.m١٠٨٩٥(this, getString(i), (String[]) Arrays.copyOf(strArr, strArr.length));
            return;
        }
        ञड़ख़ॡ r3 = this.mListener;
        if (r3 != null) {
            r3.इॡॵग();
        }
    }

    public VB createRootView() {
        return null;
    }

    public final void dismissDialog() {
        ईॽॺड r0 = this.loadingDialog;
        if (r0 != null) {
            DialogC٢٤٦١ r1 = r0.ओथऱछ;
            if (r1 != null ? r1.isShowing() : false) {
                r0.षग़य़ख();
            }
        }
    }

    public final void dispatchBackPressedToNextHandler() {
        AbstractC٠٠٥٤ r0 = this.commonBackPressedCallback;
        if (r0 == null) {
            return;
        }
        r0.setEnabled(false);
        try {
            getOnBackPressedDispatcher().m١٢٥();
        } catch (Exception e) {
            LogUtil.d("BaseMvvmActivity", e);
        } finally {
            r0.setEnabled(true);
        }
    }

    public abstract Class<VB> getBindingClass();

    public final ईॽॺड getDialogManager() {
        if (this.loadingDialog == null) {
            ईॽॺड r0 = new ईॽॺड(this);
            this.loadingDialog = r0;
            r0.ॺलऎऑ = false;
        }
        return this.loadingDialog;
    }

    public final VB getMBinding() {
        VB vb = this._binding;
        if (vb != null) {
            return vb;
        }
        Intrinsics.थछबॼ("_binding");
        throw null;
    }

    public abstract void initiate();

    public boolean isPortraitOrientation() {
        return true;
    }

    public boolean needSteepStateBar() {
        return true;
    }

    public boolean onBackPressedHandled() {
        return false;
    }

    @Override // androidx.fragment.app.AbstractActivityC٠٦٤٤, androidx.activity.AbstractActivityC٠٠٣٣, p٠٧٢.AbstractActivityC٢٧٩٣
    public void onCreate(Bundle bundle) {
        if (Build.VERSION.SDK_INT == 26 && isTranslucentOrFloating()) {
            fixOrientation();
        } else if (isPortraitOrientation()) {
            setRequestedOrientation(1);
        }
        super.onCreate(bundle);
        setupOnBackPressedDispatcher();
        setContentView(R.layout.layout_base);
        VB vb = (VB) createRootView();
        if (vb == null) {
            Class<VB> bindingClass = getBindingClass();
            Intrinsics.checkNotNullParameter(this, "<this>");
            Intrinsics.checkNotNullParameter(bindingClass, "clazz");
            Object objInvoke = bindingClass.getMethod("inflate", new Class[]{LayoutInflater.class}).invoke((Object) null, new Object[]{getLayoutInflater()});
            Intrinsics.ॺलऎऑ(objInvoke, "null cannot be cast to non-null type VB of com.tongdaxing.erban.libcommon.ext.ViewBindExtKt.reflectViewBinding");
            vb = (VB) objInvoke;
            if (vb instanceof AbstractC٠٤٠٨) {
                ((AbstractC٠٤٠٨) vb).setLifecycleOwner(this);
            }
        }
        this._binding = vb;
        this.mRootView = vb.getRoot();
        findViewById(R.id.baseContentView).addView(this.mRootView);
        if (needSteepStateBar()) {
            setStatusBar();
        }
        CoreManager.addClient(this);
        IMNetEaseManager.get().subscribeChatRoomEventObservable(new C٢٣٤٣(this), this);
        initiate();
    }

    @Override // p٠٢٠.AbstractActivityC٢٤٩٤, androidx.fragment.app.AbstractActivityC٠٦٤٤
    public void onDestroy() {
        io.reactivex.disposables.ओथऱछ r0 = this.mCompositeDisposable;
        if (r0 != null) {
            if (r0.ॿशऔठ) {
                r0 = null;
            }
            if (r0 != null) {
                r0.dispose();
                r0.ॺलऎऑ();
            }
        }
        ईॽॺड r1 = this.loadingDialog;
        if (r1 != null) {
            r1.इॡॵग();
        }
        this.loadingDialog = null;
        CoreManager.removeClient(this);
        LogUtil.i(getClass().getName(), "onDestroy");
        super.onDestroy();
    }

    @Override // androidx.fragment.app.AbstractActivityC٠٦٤٤
    public void onPause() {
        super.onPause();
        ComponentCallbacks2C١٤٢٥.m٣٩٢٥(this).m٣٨٩٥();
    }

    public void onPermissionsAllGranted() {
        ञड़ख़ॡ r0 = this.mListener;
        if (r0 != null) {
            r0.इॡॵग();
        }
    }

    public void onPermissionsDenied(int i, List<String> list) {
        AbstractC٣٧٩٧.m١٠٩١٠(this, getString(R.string.perm_tip), R.string.setting, R.string.cancel, null, null, list);
    }

    @Override // androidx.fragment.app.AbstractActivityC٠٦٤٤, androidx.activity.AbstractActivityC٠٠٣٣
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        Intrinsics.checkNotNullParameter(strArr, "permissions");
        Intrinsics.checkNotNullParameter(iArr, "grantResults");
        AbstractC٣٧٩٧.m١٠٨٨٤(i, strArr, iArr, this);
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // androidx.fragment.app.AbstractActivityC٠٦٤٤
    public void onResume() {
        super.onResume();
        ComponentCallbacks2C١٤٢٥.m٣٩٢٥(this).m٣٨٩١();
    }

    @Override // p٠٢٠.AbstractActivityC٢٤٩٤, androidx.fragment.app.AbstractActivityC٠٦٤٤
    public void onStart() {
        super.onStart();
        औठशन.ओथऱछ.मऔॵॸ(this, blackStatusBar());
    }

    public void setRequestedOrientation(int i) {
        if (Build.VERSION.SDK_INT == 26 && isTranslucentOrFloating()) {
            return;
        }
        super.setRequestedOrientation(i);
    }

    public void setStatusBar() {
        औठशन.ओथऱछ.छबऩआ(this);
    }

    public final void showLoading(String str) {
        if (isFinishing()) {
            return;
        }
        ईॽॺड r0 = this.loadingDialog;
        if (r0 == null) {
            r0 = new ईॽॺड(this);
            r0.ॺलऎऑ = false;
            this.loadingDialog = r0;
        }
        r0.छऎएध(str, true, (DialogInterfaceOnDismissListenerC٣٧٧٨) null);
    }

    public void toast(int i) {
        C١٣٠٧.m٣٥٤٢(getString(i), new Object[0]);
    }

    public void toast(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C١٣٠٧.m٣٥٤٢(str, new Object[0]);
    }

    public void onReceiveChatRoomEvent(RoomEvent roomEvent) {
    }

    public void onPermissionsGranted(int i, List<String> list) {
    }
}