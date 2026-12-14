package com.dika.mobile;

import com.dika.mobile.ui.me.model.C١٦٥١;
import com.tongdaxing.xchat_core.api.ServerApi;
import com.tongdaxing.xchat_core.mvi.di.NetworkModule_ProvideCommonServiceFactory;
import com.tongdaxing.xchat_core.mvi.di.NimServiceModule_ProvidesMsgServiceFactory;
import com.tongdaxing.xchat_core.mvi.repository.RoomInfoRepository;
import com.tongdaxing.xchat_core.mvi.repository.ShareRepository;
import com.tongdaxing.xchat_core.mvi.repository.UserInfoRepository;
import com.tongdaxing.xchat_core.mvi.repository.UserRelationRepository;

public final class C١٧٤٠ implements dagger.internal.ॺलऎऑ {

    public final C١٧٢٧ f٧٢٢٨;

    public final int f٧٢٢٩;

    public C١٧٤٠(C١٧٢٧ r1, int i) {
        this.f٧٢٢٨ = r1;
        this.f٧٢٢٩ = i;
    }

    public final Object get() throws AssertionError {
        C١٧٢٧ r0 = this.f٧٢٢٨;
        int i = this.f٧٢٢٩;
        switch (i) {
            case 0:
                return new C١٦٥١();
            case 1:
                return NimServiceModule_ProvidesMsgServiceFactory.providesMsgService();
            case 2:
                return new ShareRepository((ServerApi) r0.f٧٢٠٠.get());
            case 3:
                return NetworkModule_ProvideCommonServiceFactory.provideCommonService();
            case 4:
                return new UserInfoRepository((ServerApi) r0.f٧٢٠٠.get());
            case 5:
                return new RoomInfoRepository((ServerApi) r0.f٧٢٠٠.get());
            case 6:
                return new UserRelationRepository((ServerApi) r0.f٧٢٠٠.get());
            default:
                throw new AssertionError(i);
        }
    }
}