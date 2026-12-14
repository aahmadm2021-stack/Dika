package com.dika.mobile.ui.widget;

import com.dika.mobile.R;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tongdaxing.erban.databinding.LayoutWidgetSexBinding;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
public final class UserSexView extends ConstraintLayout {

    public LayoutWidgetSexBinding f٧١٣٨;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserSexView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutWidgetSexBinding layoutWidgetSexBindingInflate = LayoutWidgetSexBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(layoutWidgetSexBindingInflate, "inflate(...)");
        this.f٧١٣٨ = layoutWidgetSexBindingInflate;
    }

    public final LayoutWidgetSexBinding getViewBinding() {
        return this.f٧١٣٨;
    }

    public final void setViewBinding(LayoutWidgetSexBinding layoutWidgetSexBinding) {
        Intrinsics.checkNotNullParameter(layoutWidgetSexBinding, "<set-?>");
        this.f٧١٣٨ = layoutWidgetSexBinding;
    }

    public final void m٦٥٥٠(int i, int i2) {
        ॺलऎऑ.ओठउख(this.f٧١٣٨.dtMaleBg, i == 1);
        ॺलऎऑ.ओठउख(this.f٧١٣٨.dtFemaleBg, i == 2);
        this.f٧١٣٨.ivGender.setImageResource(i == 1 ? R.mipmap.vp : R.mipmap.v6);
        this.f٧١٣٨.tvAge.setText(String.valueOf(i2));
    }
}