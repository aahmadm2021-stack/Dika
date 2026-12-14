package com.dika.mobile;

import com.dika.mobile.ui.me.model.C١٦٥١;
import com.netease.nimlib.sdk.msg.MsgService;
import com.tongdaxing.xchat_core.mvi.repository.RoomInfoRepository;
import com.tongdaxing.xchat_core.mvi.repository.ShareRepository;
import com.tongdaxing.xchat_core.mvi.repository.UserInfoRepository;
import com.tongdaxing.xchat_core.mvi.repository.UserRelationRepository;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel_Factory;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel_MembersInjector;
import com.tongdaxing.xchat_core.mvi.viewmodels.UserRelationViewModel;
import com.tongdaxing.xchat_core.mvi.viewmodels.UserRelationViewModel_Factory;
import com.tongdaxing.xchat_core.mvi.viewmodels.UserRelationViewModel_MembersInjector;
import com.tongdaxing.xchat_core.state.UiState;
import p٠٤١.C٢٦٦٣;

public final class C١٧٢٨ implements dagger.internal.ॺलऎऑ {

    public final C١٧٢٧ f٧٢٠٢;

    public final int f٧٢٠٣;

    public final C١٧٣٦ f٧٢٠٤;

    public C١٧٢٨(C١٧٢٧ r1, C١٧٣٦ r2, int i) {
        this.f٧٢٠٢ = r1;
        this.f٧٢٠٤ = r2;
        this.f٧٢٠٣ = i;
    }

    public final Object get() throws AssertionError {
        C١٧٣٦ r0 = this.f٧٢٠٤;
        C١٧٢٧ r1 = this.f٧٢٠٢;
        int i = this.f٧٢٠٣;
        if (i == 0) {
            C٢٦٦٣ r2 = new C٢٦٦٣((C١٦٥١) r1.f٧١٩٩.get());
            r0.getClass();
            r2.f١٠٣٨٥ = new UiState();
            return r2;
        }
        if (i == 1) {
            ShareViewModel shareViewModelNewInstance = ShareViewModel_Factory.newInstance((MsgService) r1.f٧١٩٧.get(), (ShareRepository) r1.f٧١٩٤.get(), (UserInfoRepository) r1.f٧١٩٥.get(), (RoomInfoRepository) r1.f٧١٩٨.get());
            r0.getClass();
            ShareViewModel_MembersInjector.injectUiState(shareViewModelNewInstance, new UiState());
            return shareViewModelNewInstance;
        }
        if (i != 2) {
            throw new AssertionError(i);
        }
        UserRelationViewModel userRelationViewModelNewInstance = UserRelationViewModel_Factory.newInstance((UserRelationRepository) r1.f٧٢٠١.get());
        r0.getClass();
        UserRelationViewModel_MembersInjector.injectUiState(userRelationViewModelNewInstance, new UiState());
        return userRelationViewModelNewInstance;
    }
}