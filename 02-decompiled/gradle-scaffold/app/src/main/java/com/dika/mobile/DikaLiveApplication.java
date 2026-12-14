package com.dika.mobile;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.http.HttpResponseCache;
import android.os.Build;
import android.support.v4.media.session.इॡॵग;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import androidx.appcompat.widget.ढ़ऩक़ख़;
import androidx.core.view.छकवध;
import androidx.room.शळफ़ऒ;
import androidx.room.ॵॺपॷ;
import androidx.viewpager.widget.षग़य़ख;
import androidx.work.impl.ङछॿश;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerLib;
import com.bumptech.glide.ॺलऎऑ;
import com.dika.mobile.room.presenter.biunique.VideoCallImpl;
import com.dika.mobile.ui.launch.activity.NimMiddleProcessActivity;
import com.google.firebase.appcheck.internal.ईॽॺड;
import com.google.firebase.ॿशऔठ;
import com.juxiao.library_utils.SystemUtil;
import com.juxiao.library_utils.log.LogLevel;
import com.juxiao.library_utils.log.LogUtil;
import com.juxiao.library_utils.storage.StorageType;
import com.juxiao.library_utils.storage.StorageUtil;
import com.kwai.koom.base.CommonConfig;
import com.kwai.koom.base.MonitorManager;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nim.uikit.contact.ContactProvider;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.SDKOptions;
import com.netease.nimlib.sdk.StatusBarNotificationConfig;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.sdk.mixpush.MixPushConfig;
import com.netease.nimlib.sdk.uinfo.UserInfoProvider;
import com.opensource.svgaplayer.ढऒॶख़;
import com.tencent.mmkv.MMKV;
import com.tencent.mmkv.MMKVLogLevel;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.AuthCoreImpl;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.gift.GiftCoreImpl;
import com.tongdaxing.xchat_core.bean.gift.IGiftCore;
import com.tongdaxing.xchat_core.bean.room.biunique.IVideoCall;
import com.tongdaxing.xchat_core.constant.Env;
import com.tongdaxing.xchat_core.file.FileStorageCoreImpl;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.im.friend.IIMFriendCore;
import com.tongdaxing.xchat_core.im.friend.IMFriendCoreImpl;
import com.tongdaxing.xchat_core.im.login.INetEaseLoginCore;
import com.tongdaxing.xchat_core.im.login.NetEaseLoginCoreImpl;
import com.tongdaxing.xchat_core.im.message.IIMMessageCore;
import com.tongdaxing.xchat_core.im.message.IMMessageCoreImpl;
import com.tongdaxing.xchat_core.im.notification.INotificationCore;
import com.tongdaxing.xchat_core.im.notification.NotificationCoreImpl;
import com.tongdaxing.xchat_core.im.room.IIMRoomCore;
import com.tongdaxing.xchat_core.im.room.IMRoomCoreImpl;
import com.tongdaxing.xchat_core.im.state.IPhoneCallStateCore;
import com.tongdaxing.xchat_core.im.state.PhoneCallStateCoreImpl;
import com.tongdaxing.xchat_core.im.sysmsg.ISysMsgCore;
import com.tongdaxing.xchat_core.im.sysmsg.SysMsgCoreImpl;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.manager.svg.SvgaUrlDecoder;
import com.tongdaxing.xchat_core.pay.IPayCore;
import com.tongdaxing.xchat_core.pay.PayCoreImpl;
import com.tongdaxing.xchat_core.photo.IPhotoCore;
import com.tongdaxing.xchat_core.photo.PhotoCoreImpl;
import com.tongdaxing.xchat_core.player.IPlayerCore;
import com.tongdaxing.xchat_core.player.IPlayerDbCore;
import com.tongdaxing.xchat_core.player.PlayerCoreImpl;
import com.tongdaxing.xchat_core.player.PlayerDbCoreImpl;
import com.tongdaxing.xchat_core.praise.IPraiseCore;
import com.tongdaxing.xchat_core.praise.PraiseCoreImpl;
import com.tongdaxing.xchat_core.realm.IRealmCore;
import com.tongdaxing.xchat_core.realm.RealmCoreImpl;
import com.tongdaxing.xchat_core.room.attention.IRoomAttentionCore;
import com.tongdaxing.xchat_core.room.attention.RoomAttentionCoreImpl;
import com.tongdaxing.xchat_core.room.face.FaceCoreImpl;
import com.tongdaxing.xchat_core.room.face.IFaceCore;
import com.tongdaxing.xchat_core.share.IShareCore;
import com.tongdaxing.xchat_core.share.ShareCoreImpl;
import com.tongdaxing.xchat_core.theme.IThemeCore;
import com.tongdaxing.xchat_core.theme.ThemeCoreImpl;
import com.tongdaxing.xchat_core.user.AppInfoImpl;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_core.user.IUserDbCore;
import com.tongdaxing.xchat_core.user.UserCoreImpl;
import com.tongdaxing.xchat_core.user.UserDbCoreImpl;
import com.tongdaxing.xchat_core.user.VersionsCore;
import com.tongdaxing.xchat_core.user.VersionsCoreImpl;
import com.tongdaxing.xchat_core.vip.IVipCore;
import com.tongdaxing.xchat_core.vip.VipCoreImpl;
import com.tongdaxing.xchat_framework.BaseApplication;
import com.tongdaxing.xchat_framework.coremanager.CoreFactory;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IAppInfoCore;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.turingfd.sdk.pri_mini.ऐसधर;
import com.turingfd.sdk.pri_mini.ओठउख;
import com.turingfd.sdk.pri_mini.घढ़ऄऐ;
import com.turingfd.sdk.pri_mini.चऐऎर;
import com.turingfd.sdk.pri_mini.मळझॵ;
import com.turingfd.sdk.pri_mini.ळउझऱ;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.थछबॼ;
import ॾजछभ.ञड़ख़ॡ;
import ॾॺॻञ.ओथऱछ;

@Metadata
public class DikaLiveApplication extends ऍरछय {

    public static final /* synthetic */ int f٠ = 0;

    public final messageNotifierCustomization.1 f١;

    public final ओथऱछ f٢;

    public final छऎएध f٣;

    public final ॿशऔठ f٤;

    public final अधबह f٥;

    public DikaLiveApplication() {
        ॿशऔठ r0 = new ॿशऔठ();
        CoreManager.addClient(r0);
        this.f٤ = r0;
        this.f٥ = new अधबह(0);
        this.f٢ = new ओथऱछ();
        छऎएध r1 = new छऎएध();
        CoreManager.addClient(r1);
        this.f٣ = r1;
        this.f١ = new messageNotifierCustomization.1(this);
    }

    public void attachBaseContext(Context context) throws RuntimeException {
        ApplicationInfo applicationInfo;
        Intrinsics.checkNotNullParameter(context, "base");
        super/*android.content.ContextWrapper*/.attachBaseContext(context);
        String processName = SystemUtil.getProcessName(context);
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                छकवध.घसथॼ(processName);
            } catch (Exception e) {
                षग़य़ख.घसथॼ("exception_logging e.message=", e.getMessage(), "DikaLiveApplication");
            }
        }
        HashSet hashSet = androidx.multidex.ओथऱछ.ओथऱछ;
        Log.i("MultiDex", "Installing application");
        try {
            if (androidx.multidex.ओथऱछ.षग़य़ख) {
                Log.i("MultiDex", "VM has multidex support, MultiDex support library is disabled.");
                return;
            }
            try {
                applicationInfo = context.getApplicationInfo();
            } catch (RuntimeException e2) {
                Log.w("MultiDex", "Failure while trying to obtain ApplicationInfo from Context. Must be running in test mode. Skip patching.", e2);
                applicationInfo = null;
            }
            if (applicationInfo == null) {
                Log.i("MultiDex", "No ApplicationInfo available, i.e. running on a test Context: MultiDex support library is disabled.");
            } else {
                androidx.multidex.ओथऱछ.षग़य़ख(context, new File(applicationInfo.sourceDir), new File(applicationInfo.dataDir));
                Log.i("MultiDex", "install done");
            }
        } catch (Exception e3) {
            Log.e("MultiDex", "MultiDex installation failure", e3);
            throw new RuntimeException("MultiDex installation failed (" + e3.getMessage() + ").");
        }
    }

    public final void onCreate() throws IllegalArgumentException {
        String str;
        Object obj;
        boolean z;
        int i;
        super.onCreate();
        ArrayList arrayList = new ArrayList();
        try {
            PackageManager packageManager = getPackageManager();
            Signature[] signatureArr = Build.VERSION.SDK_INT >= 28 ? छकवध.ॿऋओह(छकवध.रझॵऋ(packageManager.getPackageInfo("com.dika.mobile", 134217728))) : packageManager.getPackageInfo("com.dika.mobile", 64).signatures;
            if (signatureArr != null && signatureArr.length > 0) {
                for (Signature signature : signatureArr) {
                    arrayList.add(Integer.valueOf(signature.hashCode()));
                    Log.d("获取signatureCode", "hashCode:" + signature.hashCode());
                }
            }
        } catch (Exception e) {
            षग़य़ख.दॾउऑ(e, new StringBuilder("exception_logging e.message="), "Utils");
        }
        BasicConfig basicConfig = BasicConfig.INSTANCE;
        basicConfig.setAppContext(getApplicationContext());
        basicConfig.setApplication(this);
        basicConfig.updateLanguageContext(com.juxiao.androidx.international.utils.ओथऱछ.षग़य़ख(this));
        Context appContext = basicConfig.getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "context");
        Locale locale = appContext.getResources().getConfiguration().locale;
        String country = locale.getCountry();
        Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
        Intrinsics.checkNotNullParameter(country, "<set-?>");
        ॺलऎऑ.ळउॷठ = country;
        String language = "zh";
        if (!locale.getLanguage().equals("zh")) {
            language = locale.getLanguage();
            Intrinsics.ञड़ख़ॡ(language);
        } else if (!locale.getCountry().equals("CN")) {
            language = locale.getCountry().equals("TW") ? "tw" : "hk";
        }
        Intrinsics.checkNotNullParameter(language, "<set-?>");
        ॺलऎऑ.ॺटॸऎ = language;
        try {
            new WebView(this).destroy();
        } catch (Exception e2) {
            षग़य़ख.घसथॼ("exception_logging e.message=", e2.getMessage(), "DikaLiveApplication");
        }
        ॿशऔठ.ॿशऔठ(this);
        ईॽॺड r0 = (ईॽॺड) ॿशऔठ.ॺलऎऑ().षग़य़ख(ईॽॺड.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getInstance(...)");
        r0.ओथऱछ.ॺटॸऎ();
        r0.थछबॼ = (ऄफॠॸ.ओथऱछ) r0.ओथऱछ.षग़य़ख(ञड़ख़ॡ.class);
        r0.ईॽॺड.getClass();
        BaseApplication.INSTANCE.onCreate(this);
        if (SystemUtil.inMainProcess(this)) {
            File file = null;
            File externalFilesDir = getExternalFilesDir((String) null);
            StorageUtil.init(this, externalFilesDir != null ? externalFilesDir.getAbsolutePath() : null);
            LogUtil.init(this);
            LogUtil.setLevelForConsole(LogLevel.LEVEL_NONE);
            Intrinsics.checkNotNullParameter(this, "context");
            int i2 = Build.VERSION.SDK_INT;
            if (i2 < 30) {
                LogUtil.i("ProcessExitLogger", "当前系统不支持 ApplicationExitInfo，sdk=" + i2);
            } else {
                try {
                    Context applicationContext = getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    ॺलऎऑ.ळउॷठ(applicationContext);
                } catch (Throwable th) {
                    LogUtil.e("ProcessExitLogger", "读取历史进程退出原因失败", th);
                    LogUtil.flushToDisk();
                }
            }
            BranchTrackManager.initiate(this);
            registerActivityLifecycleCallbacks(this.f٤);
            registerActivityLifecycleCallbacks(this.f٥);
            registerActivityLifecycleCallbacks(this.f٢);
            registerActivityLifecycleCallbacks(this.f٣);
            FirebaseStatisticManager.init(this);
            Intrinsics.checkNotNullParameter(this, "context");
            AppsFlyerLib.getInstance().init("qUTjuMxQGVmyJALknzfAxd", (AppsFlyerConversionListener) null, this);
            AppsFlyerLib.getInstance().start(this);
            Intrinsics.checkNotNullParameter(this, "context");
            MMKV.ऍरछय(getApplicationContext(), इॡॵग.ऍरछय(getFilesDir().getAbsolutePath(), "/mmkv"));
            MMKVLogLevel mMKVLogLevel = MMKVLogLevel.LevelNone;
            Intrinsics.checkNotNullParameter(mMKVLogLevel, "logLevel");
            MMKV.ङछॿश(mMKVLogLevel);
            Intrinsics.checkNotNullParameter("K8f#p2qR9sT6wX3zN", "cryptKey");
            com.bumptech.glide.इॡॵग.रझॵऋ = "K8f#p2qR9sT6wX3zN";
            com.dika.mobile.utils.ॺलऎऑ r1 = new com.dika.mobile.utils.ॺलऎऑ();
            Intrinsics.checkNotNullParameter(r1, "serializer");
            com.bumptech.glide.इॡॵग.ॿशऔठ = r1;
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            Configuration configuration = resources.getConfiguration();
            Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
            LoginInfo nIMLoginInfo = DemoCache.getNIMLoginInfo();
            SDKOptions sDKOptions = new SDKOptions();
            sDKOptions.sessionReadAck = true;
            sDKOptions.asyncInitSDK = true;
            sDKOptions.disableAwake = true;
            MixPushConfig mixPushConfig = new MixPushConfig();
            mixPushConfig.fcmCertificateName = "gcm_wooya";
            sDKOptions.mixPushConfig = mixPushConfig;
            StatusBarNotificationConfig statusBarNotificationConfig = new StatusBarNotificationConfig();
            statusBarNotificationConfig.notificationEntrance = NimMiddleProcessActivity.class;
            statusBarNotificationConfig.ledARGB = -16711936;
            statusBarNotificationConfig.ledOnMs = 1000;
            statusBarNotificationConfig.ledOffMs = 1500;
            statusBarNotificationConfig.notificationSound = "android.resource://com.netease.nim.demo/raw/msg";
            sDKOptions.statusBarNotificationConfig = statusBarNotificationConfig;
            sDKOptions.messageNotifierCustomization = this.f١;
            sDKOptions.appKey = "3e25e058c1389db581401906d378bfa1";
            try {
                str = StorageUtil.getDirectoryByDirType(StorageType.TYPE_FILE) + "/nim";
            } catch (ArrayIndexOutOfBoundsException e3) {
                षग़य़ख.घसथॼ("NIMClient init options exception : ", e3.getMessage(), "DikaLiveApplication");
                str = null;
            }
            sDKOptions.sdkStorageRootPath = str;
            sDKOptions.preloadAttach = true;
            sDKOptions.thumbnailSize = इईजऐ.षग़य़ख.घसथॼ(this) >> 1;
            NIMClient.init(this, nIMLoginInfo, sDKOptions);
            android.support.v4.media.session.ईॽॺड.षग़य़ख = new ङछॿश(new ॵॺपॷ(14), 1);
            if (ऴइसआ.षग़य़ख.थछबॼ) {
                throw new IllegalArgumentException("You cannot set the tag id more than once or change the tag id after the first request has been made");
            }
            ऴइसआ.षग़य़ख.ऍरछय = R.id.ayk;
            NimUIKit.init$default((UserInfoProvider) null, (ContactProvider) null, 3, (Object) null);
            BasicConfig.INSTANCE.setChannel("google_play");
            Env.Companion.getInstance().init();
            try {
                HttpResponseCache.install(new File(getCacheDir(), "http"), 268435456L);
            } catch (Exception e4) {
                षग़य़ख.घसथॼ("exception_logging e.message=", e4.getMessage(), "DikaLiveApplication");
            }
            CoreFactory.registerCoreClass(IAuthCore.class, AuthCoreImpl.class);
            CoreFactory.registerCoreClass(IRealmCore.class, RealmCoreImpl.class);
            CoreFactory.registerCoreClass(INetEaseLoginCore.class, NetEaseLoginCoreImpl.class);
            CoreFactory.registerCoreClass(IIMFriendCore.class, IMFriendCoreImpl.class);
            CoreFactory.registerCoreClass(IIMMessageCore.class, IMMessageCoreImpl.class);
            CoreFactory.registerCoreClass(IUserCore.class, UserCoreImpl.class);
            CoreFactory.registerCoreClass(IUserDbCore.class, UserDbCoreImpl.class);
            CoreFactory.registerCoreClass(IFileCore.class, FileStorageCoreImpl.class);
            CoreFactory.registerCoreClass(IIMRoomCore.class, IMRoomCoreImpl.class);
            CoreFactory.registerCoreClass(IGiftCore.class, GiftCoreImpl.class);
            CoreFactory.registerCoreClass(IFaceCore.class, FaceCoreImpl.class);
            CoreFactory.registerCoreClass(ISysMsgCore.class, SysMsgCoreImpl.class);
            CoreFactory.registerCoreClass(IPraiseCore.class, PraiseCoreImpl.class);
            CoreFactory.registerCoreClass(IPlayerCore.class, PlayerCoreImpl.class);
            CoreFactory.registerCoreClass(IPlayerDbCore.class, PlayerDbCoreImpl.class);
            CoreFactory.registerCoreClass(IPhoneCallStateCore.class, PhoneCallStateCoreImpl.class);
            CoreFactory.registerCoreClass(INotificationCore.class, NotificationCoreImpl.class);
            CoreFactory.registerCoreClass(VersionsCore.class, VersionsCoreImpl.class);
            CoreFactory.registerCoreClass(IPayCore.class, PayCoreImpl.class);
            CoreFactory.registerCoreClass(IShareCore.class, ShareCoreImpl.class);
            CoreFactory.registerCoreClass(IAppInfoCore.class, AppInfoImpl.class);
            CoreFactory.registerCoreClass(IRoomAttentionCore.class, RoomAttentionCoreImpl.class);
            CoreFactory.registerCoreClass(IPhotoCore.class, PhotoCoreImpl.class);
            CoreFactory.registerCoreClass(IVipCore.class, VipCoreImpl.class);
            CoreFactory.registerCoreClass(IThemeCore.class, ThemeCoreImpl.class);
            CoreFactory.registerCoreClass(IVideoCall.class, VideoCallImpl.class);
            CoreManager.getCore(IRealmCore.class);
            CoreManager.getCore(IUserCore.class);
            CoreManager.getCore(INetEaseLoginCore.class);
            CoreManager.getCore(IGiftCore.class);
            CoreManager.getCore(IFaceCore.class);
            CoreManager.getCore(IPayCore.class);
            CoreManager.getCore(IIMMessageCore.class);
            CoreManager.getCore(ISysMsgCore.class).registSystemMessageObserver(true);
            CoreManager.getCore(INetEaseLoginCore.class).registerAuthServiceObserver(true);
            CoreManager.getCore(INotificationCore.class).observeCustomNotification(true);
            CoreManager.getCore(IVideoCall.class);
            AppGlobalVariable.INSTANCE.initOnlineAssets();
            if (!DemoCache.isInitTuring()) {
                Intrinsics.checkNotNullParameter(this, "applicationContext");
                दऄरळ.ओथऱछ r2 = new दऄरळ.ओथऱछ(9);
                new HashMap();
                Context applicationContext2 = getApplicationContext();
                ऎख़ऄॸ.ओथऱछ r10 = new ऎख़ऄॸ.ओथऱछ(this);
                भॷणघ.ओथऱछ r11 = new भॷणघ.ओथऱछ(this, 26);
                HashMap map = new HashMap();
                मळझॵ r13 = new मळझॵ();
                r13.इॡॵग = 0;
                r13.ईॽॺड = null;
                r13.रझॵऋ = "";
                r13.ॿशऔठ = new HashMap();
                r13.ळउॷठ = "";
                r13.ॺटॸऎ = true;
                r13.छकवध = false;
                r13.थछबॼ = true;
                r13.ऍरछय = true;
                r13.ङछॿश = 200000L;
                r13.अधबह = 60000L;
                r13.छऎएध = 3;
                r13.दॾउऑ = false;
                ऐसधर.षग़य़ख(applicationContext2);
                r13.ङछॿश = 5000;
                r13.अधबह = 60000L;
                r13.छऎएध = 3;
                r13.रझॵऋ = "google";
                r13.ॿशऔठ = map;
                r13.इॡॵग = 400035;
                r13.ळउॷठ = "";
                r13.थछबॼ = true;
                r13.ॺटॸऎ = true;
                r13.छकवध = false;
                r13.ऍरछय = true;
                r13.षग़य़ख = r2;
                r13.ञड़ख़ॡ = r10;
                r13.ॺलऎऑ = r11;
                r13.ईॽॺड = new String[]{"https://www.turingfraud.net:30013"};
                ArrayList arrayList2 = new ArrayList();
                for (String str2 : r13.ईॽॺड) {
                    if (str2 != null && !str2.isEmpty()) {
                        arrayList2.add(str2);
                    }
                }
                String[] strArr = arrayList2.isEmpty() ? null : (String[]) arrayList2.toArray(new String[0]);
                r13.ईॽॺड = strArr;
                if (strArr == null) {
                    r13.ईॽॺड = new String[]{""};
                }
                if (r13.ओथऱछ == null) {
                    String[] strArr2 = r13.ईॽॺड;
                    ओठउख r3 = new ओठउख(strArr2);
                    if (strArr2.length > 1) {
                        ळउझऱ.ओथऱछ.submit(new ढ़ऩक़ख़(r3, 26));
                    }
                    r13.ओथऱछ = r3;
                } else {
                    r13.दॾउऑ = true;
                }
                AtomicBoolean atomicBoolean = घढ़ऄऐ.ञड़ख़ॡ;
                synchronized (atomicBoolean) {
                    try {
                        if (atomicBoolean.get()) {
                            file = null;
                        } else {
                            int i3 = r13.इॡॵग;
                            if (i3 > 0) {
                                ॺलऎऑ.रझॵऋ = i3;
                            }
                            if (ॺलऎऑ.रझॵऋ == 0) {
                                Log.e("TuringFdJava", "please input valid channel!");
                                i = -10018;
                                file = null;
                            } else {
                                synchronized (मळझॵ.class) {
                                    मळझॵ.ढऒॶख़ = r13;
                                }
                                Log.i("TuringFdJava", घढ़ऄऐ.षग़य़ख());
                                AtomicReference atomicReference = चऐऎर.ओथऱछ;
                                if (TextUtils.isEmpty((CharSequence) null)) {
                                    file = null;
                                } else {
                                    AtomicReference atomicReference2 = चऐऎर.ओथऱछ;
                                    synchronized (atomicReference2) {
                                        file = null;
                                        atomicReference2.set((Object) null);
                                    }
                                }
                                System.currentTimeMillis();
                                AtomicBoolean atomicBoolean2 = घढ़ऄऐ.षग़य़ख;
                                if (!atomicBoolean2.get()) {
                                    TextUtils.isEmpty("");
                                    try {
                                        if (TextUtils.isEmpty("")) {
                                            System.loadLibrary("turingpri_mini");
                                        } else {
                                            System.load("");
                                        }
                                        z = true;
                                    } catch (Throwable th2) {
                                        Log.w("TuringFdJava", th2);
                                        z = false;
                                    }
                                    atomicBoolean2.set(z);
                                    if (!z) {
                                        Log.e("TuringFdJava", "load so failure");
                                    }
                                    i = atomicBoolean2.get() ? 0 : -10001;
                                }
                                if (i == 0) {
                                    i = घढ़ऄऐ.ञड़ख़ॡ();
                                    if (i == 0) {
                                        घढ़ऄऐ.ॺलऎऑ(r13);
                                        घढ़ऄऐ.ओथऱछ(r13);
                                        atomicBoolean.set(true);
                                    }
                                }
                            }
                        }
                        i = 0;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                if (i == 0) {
                    Log.d("TuringSDK", "初始化成功");
                } else {
                    com.netease.nimlib.abtest.ईॽॺड.ङछॿश(i, "初始化失败:ret=", "TuringSDK");
                }
            }
            SvgaUrlDecoder svgaUrlDecoder = new SvgaUrlDecoder();
            Intrinsics.checkNotNullParameter(this, "context");
            try {
                if (HttpResponseCache.getInstalled() == null) {
                    HttpResponseCache.install(new File(getCacheDir(), "http"), 268435456L);
                }
            } catch (Exception e5) {
                e5.printStackTrace();
            }
            Intrinsics.checkNotNullParameter(this, "context");
            if ("/".equals(औठशन.ओथऱछ.घसथॼ()) || !new File(औठशन.ओथऱछ.घसथॼ()).exists()) {
                औठशन.ओथऱछ.ञड़ख़ॡ = इॡॵग.ऍरछय(getCacheDir().getAbsolutePath(), "/svga/");
                File file2 = new File(औठशन.ओथऱछ.घसथॼ());
                if (!file2.exists()) {
                    file = file2;
                }
                if (file != null) {
                    file.mkdirs();
                }
            }
            com.opensource.svgaplayer.cache.ॺलऎऑ.ॺलऎऑ = 16;
            ((com.opensource.svgaplayer.cache.ञड़ख़ॡ) ((com.opensource.svgaplayer.cache.ॺलऎऑ) com.opensource.svgaplayer.cache.ॺलऎऑ.ञड़ख़ॡ.getValue()).षग़य़ख.getValue()).resize(16);
            com.opensource.svgaplayer.cache.षग़य़ख.ॺलऎऑ = 16;
            ((com.opensource.svgaplayer.cache.ओथऱछ) ((com.opensource.svgaplayer.cache.षग़य़ख) com.opensource.svgaplayer.cache.षग़य़ख.ञड़ख़ॡ.getValue()).षग़य़ख.getValue()).resize(16);
            Intrinsics.checkNotNullParameter(svgaUrlDecoder, "decoder");
            ॵढ़ऋच.षग़य़ख.ओथऱछ = svgaUrlDecoder;
            Intrinsics.checkNotNullParameter(this, "context");
            if (ढऒॶख़.ॺलऎऑ == null) {
                ढऒॶख़.ॺलऎऑ = new ढऒॶख़(this);
            }
            com.hl.cocos.manager.षग़य़ख.ॿशऔठ.getClass();
            Intrinsics.checkNotNullParameter(this, "context");
            com.hl.cocos.manager.षग़य़ख.ॺटॸऎ = इॡॵग.ऍरछय(getFilesDir().getAbsolutePath(), "/cocos/");
            try {
                kotlin.छकवध r4 = Result.Companion;
                Intrinsics.checkNotNullParameter(this, "application");
                MonitorManager.initCommonConfig(new CommonConfig.Builder().setApplication(this).setVersionNameInvoker(new शळफ़ऒ(4)).setDebugMode(false).setSdkVersionMatch(true).build());
                MonitorManager.onApplicationCreate();
                CoreManager.addClient(com.dika.mobile.monitor.ञड़ख़ॡ.ओथऱछ);
                LogUtil.i("DikaLiveApplication", "KOOM 初始化并启动成功");
                LogUtil.flushToDisk();
                obj = Result.constructor-impl(Unit.ओथऱछ);
            } catch (Throwable th4) {
                kotlin.छकवध r5 = Result.Companion;
                obj = Result.constructor-impl(थछबॼ.ओथऱछ(th4));
            }
            Throwable th5 = Result.exceptionOrNull-impl(obj);
            if (th5 != null) {
                LogUtil.e("DikaLiveApplication", "KOOM 初始化或启动失败", th5);
                LogUtil.flushToDisk();
            }
        }
    }

    public final void onLowMemory() {
        super/*android.app.Application*/.onLowMemory();
        com.bumptech.glide.ञड़ख़ॡ.ओथऱछ(this).onLowMemory();
        ((com.opensource.svgaplayer.cache.ञड़ख़ॡ) ((com.opensource.svgaplayer.cache.ॺलऎऑ) com.opensource.svgaplayer.cache.ॺलऎऑ.ञड़ख़ॡ.getValue()).षग़य़ख.getValue()).evictAll();
        ((com.opensource.svgaplayer.cache.ओथऱछ) ((com.opensource.svgaplayer.cache.षग़य़ख) com.opensource.svgaplayer.cache.षग़य़ख.ञड़ख़ॡ.getValue()).षग़य़ख.getValue()).evictAll();
    }

    public final void onTrimMemory(int i) {
        super/*android.app.Application*/.onTrimMemory(i);
        com.bumptech.glide.ञड़ख़ॡ.ओथऱछ(this).ॺलऎऑ(i);
    }
}