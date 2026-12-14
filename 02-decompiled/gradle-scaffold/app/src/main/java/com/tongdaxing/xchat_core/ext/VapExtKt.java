package com.tongdaxing.xchat_core.ext;

import android.content.Context;
import androidx.room.coroutines.इॡॵग;
import androidx.work.impl.model.ञड़ख़ॡ;
import com.opensource.svgaplayer.C٠٦١٨;
import com.tencent.qgame.animplayer.AnimView;
import com.tongdaxing.erban.libcommon.ext.AbstractC٠٧٣٣;
import com.tongdaxing.xchat_core.bean.SVGADynamicEntityInfo;
import com.tongdaxing.xchat_core.manager.vap.VapFetchResource;
import com.tongdaxing.xchat_core.manager.vap.VapManager;
import com.tongdaxing.xchat_core.manager.vap.VapManagerDelegate;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata
public final class VapExtKt {
    public static final void loadValueWithDynamic(AnimView animView, List<? extends SVGADynamicEntityInfo> list, String str, boolean z, Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "shouldHandleResult");
        if (animView == null) {
            return;
        }
        if (!z || str == null || str.length() == 0) {
            animView.setVisibility(8);
        } else {
            loadVapFile(str, function0, new ञड़ख़ॡ(11, animView, list), new इॡॵग(animView, 21));
        }
    }

    public static /* synthetic */ void loadValueWithDynamic$default(AnimView animView, List list, String str, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            function0 = new C٠٦١٨(8);
        }
        loadValueWithDynamic(animView, list, str, z, function0);
    }

    public static final boolean loadValueWithDynamic$lambda$0() {
        return true;
    }

    public static final Unit loadValueWithDynamic$lambda$1(AnimView animView, List list, File file) {
        Intrinsics.checkNotNullParameter(file, "vapFile");
        AbstractC٠٧٣٣.m٢٥٦٧(animView);
        Context context = animView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        animView.setFetchResource(new VapFetchResource(context, list));
        animView.m٢٠٢٩(file);
        return Unit.ओथऱछ;
    }

    public static final Unit loadValueWithDynamic$lambda$2(AnimView animView) {
        AbstractC٠٧٣٣.m٢٥٦٣(animView);
        return Unit.ओथऱछ;
    }

    public static final void loadVapFile(String str, final Function0<Boolean> function0, final Function1<? super File, Unit> function1, final Function0<Unit> function2) {
        Intrinsics.checkNotNullParameter(function0, "shouldHandleResult");
        Intrinsics.checkNotNullParameter(function1, "onReady");
        Intrinsics.checkNotNullParameter(function2, "onUnavailable");
        if (str == null || str.length() == 0) {
            function2.invoke();
        } else {
            VapManager.INSTANCE.downloadVap(str, new VapManagerDelegate() { // from class: com.tongdaxing.xchat_core.ext.VapExtKt.loadVapFile.3
                @Override // com.tongdaxing.xchat_core.manager.vap.VapManagerDelegate
                public void onDownloadFail(String str2) {
                    Intrinsics.checkNotNullParameter(str2, "url");
                    if (((Boolean) function0.invoke()).booleanValue()) {
                        function2.invoke();
                    }
                }

                @Override // com.tongdaxing.xchat_core.manager.vap.VapManagerDelegate
                public void onDownloadProgress(String str2) {
                    Intrinsics.checkNotNullParameter(str2, "url");
                }

                @Override // com.tongdaxing.xchat_core.manager.vap.VapManagerDelegate
                public void onDownloadSuccess(String str2) {
                    Intrinsics.checkNotNullParameter(str2, "url");
                    if (((Boolean) function0.invoke()).booleanValue()) {
                        String strGeneratorFilePath = VapManager.INSTANCE.generatorFilePath(str2);
                        if (StringUtils.isEmpty(strGeneratorFilePath)) {
                            function2.invoke();
                            return;
                        }
                        File file = new File(strGeneratorFilePath);
                        if (file.exists()) {
                            function1.invoke(file);
                        } else {
                            function2.invoke();
                        }
                    }
                }
            });
        }
    }

    public static /* synthetic */ void loadVapFile$default(String str, Function0 function0, Function1 function1, Function0 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = new C٠٦١٨(6);
        }
        if ((i & 8) != 0) {
            function2 = new C٠٦١٨(7);
        }
        loadVapFile(str, function0, function1, function2);
    }

    public static final boolean loadVapFile$lambda$3() {
        return true;
    }
}