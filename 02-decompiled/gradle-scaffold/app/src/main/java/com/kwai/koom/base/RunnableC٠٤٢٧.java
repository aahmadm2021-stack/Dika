package com.kwai.koom.base;

import io.agora.beautyapi.faceunity.FaceUnityBeautyAPIImpl;
import kotlin.jvm.functions.Function0;

public final /* synthetic */ class RunnableC٠٤٢٧ implements Runnable {

    public final /* synthetic */ int f١٢٦٩;

    public final /* synthetic */ Function0 f١٢٧٠;

    public /* synthetic */ RunnableC٠٤٢٧(int i, Function0 function0) {
        this.f١٢٦٩ = i;
        this.f١٢٧٠ = function0;
    }

    public final void run() {
        switch (this.f١٢٦٩) {
            case 0:
                this.f١٢٧٠.invoke();
                break;
            case 1:
                this.f١٢٧٠.invoke();
                break;
            case 2:
                Monitor_ThreadKt.async$lambda$2(this.f١٢٧٠);
                break;
            case 3:
                this.f١٢٧٠.invoke();
                break;
            case 4:
                this.f١٢٧٠.invoke();
                break;
            default:
                FaceUnityBeautyAPIImpl.थछबॼ(this.f١٢٧٠);
                break;
        }
    }
}