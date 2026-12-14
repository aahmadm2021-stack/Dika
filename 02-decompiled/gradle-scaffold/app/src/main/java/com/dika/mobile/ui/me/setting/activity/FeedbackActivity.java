package com.dika.mobile.ui.me.setting.activity;

import com.dika.mobile.R;

import android.os.Bundle;
import android.view.View;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.hi.dhl.binding.databind.ओथऱछ;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p١٨٩.InterfaceC٣٣٨٧;
import p٢١١.C٣٥٠٩;
import p٢٦٠.ViewOnClickListenerC٣٧٦٧;
import p٣١٠.C٤٠٤٩;

@CreatePresenter(MinePresenter.class)
@Metadata
public final class FeedbackActivity extends AbstractViewOnClickListenerC١٤٤٣ implements InterfaceC٣٣٨٧ {

    public static final /* synthetic */ ऴइवम[] f٦٥٠٢;

    public static final C٣٥٠٩ f٦٥٠٣;

    public final ओथऱछ f٦٥٠٤ = new ओथऱछ(this, R.layout.ad);

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(FeedbackActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityFeedbackBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٦٥٠٢ = new ऴइवम[]{propertyReference1Impl};
        f٦٥٠٣ = new C٣٥٠٩();
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ऴइवम[] r6 = f٦٥٠٢;
        ऴइवम r1 = r6[0];
        ओथऱछ r2 = this.f٦٥٠٤;
        r2.ओथऱछ(this, r1).toolbar.setOnBackBtnListener(new ViewOnClickListenerC٣٧٦٧(this, 7));
        ॺलऎऑ.दॾउऑ(r2.ओथऱछ(this, r6[0]).btnCommit, new C٤٠٤٩(this, 0));
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}