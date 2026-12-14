package com.tongdaxing.xchat_core.constant;

import com.bumptech.glide.इॡॵग;
import com.tongdaxing.erban.libcommon.net.C٠٧٥٦;
import com.tongdaxing.erban.libcommon.net.C٠٧٦٠;
import com.tongdaxing.erban.libcommon.net.rxnet.client.RxNetHelper;
import com.tongdaxing.erban.libcommon.net.rxnet.model.HttpParams;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_framework.UriConfig;
import java.io.InputStream;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import kotlin.ॿशऔठ;
import शथॿफ.षग़य़ख;

@Metadata
public final class Env {
    private static final String TAG = "Env";
    public static final Companion Companion = new Companion(null);
    private static final ॿशऔठ _instance$delegate = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.SYNCHRONIZED, new षग़य़ख(16));

    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Env get_instance() {
            return (Env) Env._instance$delegate.getValue();
        }

        public final Env getInstance() {
            return get_instance();
        }

        private Companion() {
        }
    }

    public static final Env _instance_delegate$lambda$2() {
        return new Env();
    }

    public static final Env getInstance() {
        return Companion.getInstance();
    }

    public final String getCurrentContext() {
        UriSetting uriSetting = UriSetting.Release;
        return "线上环境";
    }

    public final void init() {
        UriSetting uriSetting = UriSetting.Release;
        UriConfig.isRelease = true;
        UriProvider.init(UriSetting.Release);
        Object obj = C٠٧٦٠.f٢٠٧٨;
        इॡॵग.ऍरछय().getClass();
        HttpParams httpParams = new HttpParams();
        RxNetHelper.Companion companion = RxNetHelper.Companion;
        String str = UriConfig.JAVA_WEB_URL;
        Intrinsics.checkNotNullExpressionValue(str, "JAVA_WEB_URL");
        companion.setBaseUrl(str);
        companion.setMHttpParams(httpParams);
        companion.setHostnameVerifier(new C٠٧٥٦());
        RxNetHelper.Companion.certificates$default(companion, null, null, new InputStream[0], 3, null);
        C٠٧٦٠.m٢٧١٠(इॡॵग.ऍरछय(), null, 3);
    }

    public final boolean isEnvRelease() {
        return true;
    }

    public final UriSetting transformEnvUriSettings() {
        EnvInfo envConfig = DemoCache.readEnvConfig();
        if (envConfig == null) {
            return UriSetting.Test;
        }
        UriSetting env = envConfig.getEnv();
        UriSetting uriSetting = UriSetting.Release;
        return env == uriSetting ? UriSetting.Test : uriSetting;
    }
}