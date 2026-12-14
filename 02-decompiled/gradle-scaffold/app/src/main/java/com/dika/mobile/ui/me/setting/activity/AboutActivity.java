package com.dika.mobile.ui.me.setting.activity;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.hi.dhl.binding.databind.ओथऱछ;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p١٥٢.AbstractC٣١٩٠;
import p١٨٩.InterfaceC٣٣٨٧;
import p٢١١.C٣٥٠٨;

@CreatePresenter(MinePresenter.class)
@Metadata
public final class AboutActivity extends AbstractViewOnClickListenerC١٤٤٣ implements InterfaceC٣٣٨٧ {

    public static final /* synthetic */ ऴइवम[] f٦٤٩٩;

    public static final C٣٥٠٨ f٦٥٠٠;

    public final ओथऱछ f٦٥٠١ = new ओथऱछ(this, R.layout.a2);

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(AboutActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityAboutBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٦٤٩٩ = new ऴइवम[]{propertyReference1Impl};
        f٦٥٠٠ = new C٣٥٠٨();
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ऴइवम[] r6 = f٦٤٩٩;
        ऴइवम r1 = r6[0];
        ओथऱछ r2 = this.f٦٥٠١;
        back(r2.ओथऱछ(this, r1).toolbar);
        String str = AbstractC١٢٩٥.m٣٥٢٤();
        Intrinsics.checkNotNullExpressionValue(str, "getAppVersionName(...)");
        AppCompatTextView appCompatTextView = r2.ओथऱछ(this, r6[0]).versions;
        Locale locale = Locale.getDefault();
        String string = getString(R.string.about_version_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        appCompatTextView.setText(AbstractC٣١٩٠.m٩٧٩٩(new Object[]{str}, 1, locale, string, "format(...)"));
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}