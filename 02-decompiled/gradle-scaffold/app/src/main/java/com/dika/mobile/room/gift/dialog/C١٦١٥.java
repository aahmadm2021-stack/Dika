package com.dika.mobile.room.gift.dialog;

import com.dika.mobile.R;

import android.os.Bundle;
import android.view.View;
import com.dika.mobile.base.fragment.AbstractC١٤٤٩;
import com.dika.mobile.base.fragment.ViewOnClickListenerC١٤٤٨;
import com.tongdaxing.erban.databinding.DialogLackOfCandyBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;

@Metadata
public final class C١٦١٥ extends AbstractC١٤٤٩ {

    public static final /* synthetic */ ऴइवम[] f٥٩٠٥;

    public static final णडहऐ.ओथऱछ f٥٩٠٦;

    public final com.hi.dhl.binding.databind.षग़य़ख f٥٩٠٧ = new com.hi.dhl.binding.databind.षग़य़ख(DialogLackOfCandyBinding.class, this);

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(C١٦١٥.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogLackOfCandyBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٥٩٠٥ = new ऴइवम[]{propertyReference1Impl};
        f٥٩٠٦ = new णडहऐ.ओथऱछ(10);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f٥٩٠٧.ओथऱछ(this, f٥٩٠٥[0]).tvMission.setOnClickListener(new ViewOnClickListenerC١٤٤٨(this, 11));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٩
    public final int mo١٠٣٠٦() {
        return R.layout.dg;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٩
    public final int mo١٠٣٠٧() {
        return 17;
    }
}