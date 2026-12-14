package com.dika.mobile.ui.example;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.InterfaceC٠٦٨٣;
import com.dika.mobile.presenter.home.IHomeView;
import com.dika.mobile.ui.example.DebugToolActivity;
import com.dika.mobile.ui.example.lazyFragment.DebugLazyFragmentActivity;
import com.dika.mobile.ui.me.user.activity.C١٦٦٠;
import com.tongdaxing.erban.databinding.ActivityDebugToolBinding;
import com.tongdaxing.xchat_core.base.BaseMvvmActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٣١٤.C٤٠٨٩;
import औठशन.ओथऱछ;
import लनघय.षग़य़ख;

@Metadata
public final class DebugToolActivity extends BaseMvvmActivity implements IHomeView, षग़य़ख {

    public static final /* synthetic */ int f٦٢٥١ = 0;

    public C٤٠٨٩ f٦٢٥٢;

    public final Object f٦٢٥٣ = new Object();

    public boolean f٦٢٥٤ = false;

    public volatile ॾॴगऩ.षग़य़ख f٦٢٥٥;

    public DebugToolActivity() {
        addOnContextAvailableListener(new C١٦٦٠(this, 9));
    }

    @Override // com.tongdaxing.xchat_core.base.BaseMvvmActivity
    public final Class getBindingClass() {
        return ActivityDebugToolBinding.class;
    }

    @Override // androidx.activity.AbstractActivityC٠٠٣٣, androidx.lifecycle.InterfaceC٠٧٠٩
    public final InterfaceC٠٦٨٣ getDefaultViewModelProviderFactory() {
        return ओथऱछ.ढऒॶख़(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // com.tongdaxing.xchat_core.base.BaseMvvmActivity
    public final void initiate() {
        final int i = 0;
        getMBinding().toolbar.setOnBackBtnListener(new View.OnClickListener(this) { // from class: ऱमडऒ.ओथऱछ

            public final /* synthetic */ DebugToolActivity f١٢٨١٩;

            {
                this.f١٢٨١٩ = this;
            }

            public final void onClick(View view) {
                DebugToolActivity debugToolActivity = this.f١٢٨١٩;
                switch (i) {
                    case 0:
                        int i2 = DebugToolActivity.f٦٢٥١;
                        debugToolActivity.finish();
                        break;
                    default:
                        int i3 = DebugToolActivity.f٦٢٥١;
                        Intrinsics.checkNotNullParameter(debugToolActivity, "context");
                        debugToolActivity.startActivity(new Intent(debugToolActivity, DebugLazyFragmentActivity.class));
                        break;
                }
            }
        });
        final int i2 = 1;
        getMBinding().showLazyFragment.setOnClickListener(new View.OnClickListener(this) { // from class: ऱमडऒ.ओथऱछ

            public final /* synthetic */ DebugToolActivity f١٢٨١٩;

            {
                this.f١٢٨١٩ = this;
            }

            public final void onClick(View view) {
                DebugToolActivity debugToolActivity = this.f١٢٨١٩;
                switch (i2) {
                    case 0:
                        int i3 = DebugToolActivity.f٦٢٥١;
                        debugToolActivity.finish();
                        break;
                    default:
                        int i4 = DebugToolActivity.f٦٢٥١;
                        Intrinsics.checkNotNullParameter(debugToolActivity, "context");
                        debugToolActivity.startActivity(new Intent(debugToolActivity, DebugLazyFragmentActivity.class));
                        break;
                }
            }
        });
    }

    @Override // com.tongdaxing.xchat_core.base.BaseMvvmActivity, androidx.fragment.app.AbstractActivityC٠٦٤٤, androidx.activity.AbstractActivityC٠٠٣٣, p٠٧٢.AbstractActivityC٢٧٩٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getApplication() instanceof षग़य़ख) {
            C٤٠٨٩ r2 = m٥٨٣٦().षग़य़ख();
            this.f٦٢٥٢ = r2;
            if (r2.m١١٢٢٦()) {
                this.f٦٢٥٢.f١٤١٧٧ = getDefaultViewModelCreationExtras();
            }
        }
    }

    @Override // com.tongdaxing.xchat_core.base.BaseMvvmActivity, p٠٢٠.AbstractActivityC٢٤٩٤, androidx.fragment.app.AbstractActivityC٠٦٤٤
    public final void onDestroy() {
        super.onDestroy();
        C٤٠٨٩ r0 = this.f٦٢٥٢;
        if (r0 != null) {
            r0.f١٤١٧٧ = null;
        }
    }

    public final ॾॴगऩ.षग़य़ख m٥٨٣٦() {
        if (this.f٦٢٥٥ == null) {
            synchronized (this.f٦٢٥٣) {
                try {
                    if (this.f٦٢٥٥ == null) {
                        this.f٦٢٥٥ = new ॾॴगऩ.षग़य़ख(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f٦٢٥٥;
    }

    public final Object m٥٨٣٧() {
        return m٥٨٣٦().ढऒॶख़();
    }
}