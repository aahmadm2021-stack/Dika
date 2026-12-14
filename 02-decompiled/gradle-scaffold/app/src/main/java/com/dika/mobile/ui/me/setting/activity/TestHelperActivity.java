package com.dika.mobile.ui.me.setting.activity;

import com.dika.mobile.R;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.ViewOnClickListenerC١٤٣٧;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.hi.dhl.binding.databind.ओथऱछ;
import com.tongdaxing.erban.databinding.ActivityTestHelperBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.DemoCache;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p١٥٢.C٣١٨٩;
import p١٨٩.InterfaceC٣٣٨٧;
import p٣١٠.C٤٠٤٨;

@CreatePresenter(MinePresenter.class)
@Metadata
public final class TestHelperActivity extends AbstractViewOnClickListenerC١٤٤٣ implements InterfaceC٣٣٨٧ {

    public static final /* synthetic */ ऴइवम[] f٦٥٢٥;

    public final ओथऱछ f٦٥٢٦ = new ओथऱछ(this, R.layout.br);

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(TestHelperActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityTestHelperBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٦٥٢٥ = new ऴइवम[]{propertyReference1Impl};
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        back(m٦١٢٨().toolbar);
        ॺलऎऑ.दॾउऑ(m٦١٢٨().testTimeout, new C٣١٨٩(23));
        ॺलऎऑ.दॾउऑ(m٦١٢٨().testKoomDump, new C٤٠٤٨(this, 0));
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        boolean debugBoolKey = DemoCache.getDebugBoolKey("close_pip");
        booleanRef.element = debugBoolKey;
        m٦١٢٨().testPip.setText(debugBoolKey ? "点击切换画中画功能开关：当前关闭" : "点击切换画中画功能开关：当前开启");
        m٦١٢٨().testPip.setOnClickListener(new ViewOnClickListenerC١٤٣٧(10, booleanRef, this));
    }

    public final ActivityTestHelperBinding m٦١٢٨() {
        return this.f٦٥٢٦.ओथऱछ(this, f٦٥٢٥[0]);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}