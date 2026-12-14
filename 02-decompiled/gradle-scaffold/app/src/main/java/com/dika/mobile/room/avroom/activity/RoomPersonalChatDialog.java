package com.dika.mobile.room.avroom.activity;

import com.dika.mobile.R;

import android.os.Bundle;
import android.support.v4.media.session.AbstractC٠٠٠٠;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.AbstractC٠٦٠٧;
import androidx.fragment.app.C٠٦١١;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.presenter.find.FindSquarePresenter;
import com.dika.mobile.presenter.find.IFindSquareView;
import com.dika.mobile.room.avroom.other.C١٥١٣;
import com.dika.mobile.room.avroom.other.InterfaceC١٥٠٩;
import com.dika.mobile.room.dialog.PersonalChatFragment;
import com.dika.mobile.ui.message.fragment.C١٧٠٤;
import com.tongdaxing.erban.databinding.ActivityRoomChatBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import p٠٦٤.C٢٧٣٧;
import p٠٨٥.C٢٨٥٤;
import p١٣٦.ViewOnClickListenerC٣١٣٥;
import p١٩٦.C٣٤١٨;
import p١٩٧.C٣٤٢٧;
import आॻख़ऱ.ईॽॺड;
import झढ़घॡ.ओथऱछ;

@CreatePresenter(FindSquarePresenter.class)
@Metadata
public final class RoomPersonalChatDialog extends AbstractViewOnClickListenerC١٤٤٣ implements IFindSquareView, InterfaceC١٥٠٩ {

    public static final /* synthetic */ int f٤٣١٦ = 0;

    public ActivityRoomChatBinding f٤٣١٧;

    public final C١٧٠٤ f٤٣١٩ = new C١٧٠٤();

    public final Object f٤٣١٨ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٢٧٣٧(this, 15));

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) throws IllegalStateException, IllegalArgumentException {
        super.onCreate(bundle);
        ActivityRoomChatBinding activityRoomChatBindingInflate = ActivityRoomChatBinding.inflate(getLayoutInflater());
        this.f٤٣١٧ = activityRoomChatBindingInflate;
        setContentView(activityRoomChatBindingInflate.getRoot());
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        window.getDecorView().setPadding(0, 0, 0, 0);
        attributes.width = -1;
        attributes.height = -1;
        window.setWindowAnimations(R.style.a3t);
        attributes.gravity = 80;
        window.setAttributes(attributes);
        window.setSoftInputMode(16);
        C١٥١٣.f٤٧٢٩.getClass();
        ईॽॺड.अधबह(this, this);
        AbstractC٠٦٠٧ supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        C٠٦١١ r0 = new C٠٦١١(supportFragmentManager);
        Intrinsics.checkNotNullExpressionValue(r0, "beginTransaction(...)");
        String stringExtra = getIntent().getStringExtra("BUNDLE_SESSION_ID");
        if (TextUtils.isEmpty(stringExtra)) {
            r0.mo٢٠٥١(R.id.vu, this.f٤٣١٩, null, 1);
        } else {
            ओथऱछ personalChatFragment = new PersonalChatFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putString("account", stringExtra);
            personalChatFragment.setArguments(bundle2);
            r0.mo٢٠٥١(R.id.vu, personalChatFragment, null, 1);
        }
        r0.m٢٠٤١(true);
        IMNetEaseManager.get().subscribeChatRoomEventObservable(new C٣٤١٨(this, 3), this);
        ActivityRoomChatBinding activityRoomChatBinding = this.f٤٣١٧;
        if (activityRoomChatBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        ॺलऎऑ.दॾउऑ(activityRoomChatBinding.btnBack, new C٣٤٢٧(this, 0));
        ActivityRoomChatBinding activityRoomChatBinding2 = this.f٤٣١٧;
        if (activityRoomChatBinding2 != null) {
            activityRoomChatBinding2.blank.setOnClickListener(new ViewOnClickListenerC٣١٣٥(this, 12));
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() throws IllegalStateException {
        AbstractC٠٦٠٧ supportFragmentManager = getSupportFragmentManager();
        C٠٦١١ r0 = AbstractC٠٠٠٠.m٢٧(supportFragmentManager, supportFragmentManager);
        r0.m٢٠٤٣(this.f٤٣١٩);
        r0.m٢٠٤١(true);
        super.onDestroy();
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.f٤٣١٩.isVisible()) {
            return super.onKeyDown(i, keyEvent);
        }
        m٤١٧٤();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٤١٧٤() {
        ActivityRoomChatBinding activityRoomChatBinding = this.f٤٣١٧;
        if (activityRoomChatBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        ॺलऎऑ.ढऒॶख़(activityRoomChatBinding.toolbar);
        ActivityRoomChatBinding activityRoomChatBinding2 = this.f٤٣١٧;
        if (activityRoomChatBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        ॺलऎऑ.ङछॿश(activityRoomChatBinding2.btnBack);
        ActivityRoomChatBinding activityRoomChatBinding3 = this.f٤٣١٧;
        if (activityRoomChatBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        ॺलऎऑ.ङछॿश(activityRoomChatBinding3.nickName);
        if (getSupportFragmentManager().m١٩٨٢()) {
            return;
        }
        if (!this.f٤٣١٩.isAdded()) {
            finish();
        }
        try {
            getSupportFragmentManager().m١٩٨٩();
        } catch (Exception e) {
            AbstractC٠٩٨٦.m٢٩٢٥("exception_logging e.message=", e.getMessage(), "RoomPersonalChatDialog");
        }
    }

    public final void m٤١٧٥(int i) {
        ActivityRoomChatBinding activityRoomChatBinding = this.f٤٣١٧;
        if (activityRoomChatBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        C٢٨٥٤ layoutParams = activityRoomChatBinding.bg.getLayoutParams();
        Intrinsics.ॺलऎऑ(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        C٢٨٥٤ r0 = layoutParams;
        ((ViewGroup.MarginLayoutParams) r0).bottomMargin = i;
        ActivityRoomChatBinding activityRoomChatBinding2 = this.f٤٣١٧;
        if (activityRoomChatBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityRoomChatBinding2.bg.setLayoutParams(r0);
        ActivityRoomChatBinding activityRoomChatBinding3 = this.f٤٣١٧;
        if (activityRoomChatBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        C٢٨٥٤ layoutParams2 = activityRoomChatBinding3.flRoomChatContainer.getLayoutParams();
        Intrinsics.ॺलऎऑ(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        C٢٨٥٤ r1 = layoutParams2;
        ((ViewGroup.MarginLayoutParams) r1).bottomMargin = i;
        ActivityRoomChatBinding activityRoomChatBinding4 = this.f٤٣١٧;
        if (activityRoomChatBinding4 != null) {
            activityRoomChatBinding4.flRoomChatContainer.setLayoutParams(r1);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // com.dika.mobile.room.avroom.other.InterfaceC١٥٠٩
    public final void mo١٠٧٣٤(int i) {
        m٤١٧٥(0);
    }

    @Override // com.dika.mobile.room.avroom.other.InterfaceC١٥٠٩
    public final void mo١٠٧٤١(int i) {
        m٤١٧٥(i);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}