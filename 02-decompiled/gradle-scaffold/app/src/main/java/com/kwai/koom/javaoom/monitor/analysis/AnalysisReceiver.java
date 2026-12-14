package com.kwai.koom.javaoom.monitor.analysis;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata
public final class AnalysisReceiver extends ResultReceiver {
    public static final Companion Companion = new Companion(null);
    public static final int RESULT_CODE_FAIL = 1002;
    public static final int RESULT_CODE_OK = 1001;
    private ResultCallBack mResultCallBack;

    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata
    public interface ResultCallBack {
        void onError();

        void onSuccess();
    }

    public AnalysisReceiver() {
        super((Handler) null);
    }

    public void onReceiveResult(int i, Bundle bundle) {
        super.onReceiveResult(i, bundle);
        ResultCallBack resultCallBack = this.mResultCallBack;
        if (resultCallBack != null) {
            if (i == 1001) {
                Intrinsics.ञड़ख़ॡ(resultCallBack);
                resultCallBack.onSuccess();
            } else {
                Intrinsics.ञड़ख़ॡ(resultCallBack);
                resultCallBack.onError();
            }
        }
    }

    public final void setResultCallBack(ResultCallBack resultCallBack) {
        this.mResultCallBack = resultCallBack;
    }
}