package com.hl.cocos.container;

import com.hl.cocos.bean.ModularInfo;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.थछबॼ;

public final class C٠٣٥٥ {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final C٠٣٥٤ m٨٤٦(ModularInfo modularInfo, ContinuationImpl continuationImpl) throws IllegalStateException {
        CocosWebViewGameDialog$Companion$startGame$1 cocosWebViewGameDialog$Companion$startGame$1;
        if (continuationImpl instanceof CocosWebViewGameDialog$Companion$startGame$1) {
            cocosWebViewGameDialog$Companion$startGame$1 = (CocosWebViewGameDialog$Companion$startGame$1) continuationImpl;
            int i = cocosWebViewGameDialog$Companion$startGame$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cocosWebViewGameDialog$Companion$startGame$1.label = i - Integer.MIN_VALUE;
            } else {
                cocosWebViewGameDialog$Companion$startGame$1 = new CocosWebViewGameDialog$Companion$startGame$1(this, continuationImpl);
            }
        } else {
            cocosWebViewGameDialog$Companion$startGame$1 = new CocosWebViewGameDialog$Companion$startGame$1(this, continuationImpl);
        }
        Object obj = cocosWebViewGameDialog$Companion$startGame$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = cocosWebViewGameDialog$Companion$startGame$1.label;
        if (i2 == 0) {
            थछबॼ.षग़य़ख(obj);
            modularInfo.getConf();
            throw null;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C٠٣٥٤ r5 = (C٠٣٥٤) cocosWebViewGameDialog$Companion$startGame$1.L$0;
        थछबॼ.षग़य़ख(obj);
        return r5;
    }
}