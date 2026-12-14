package com.dika.mobile.room.gift.dialog;

import com.dika.mobile.R;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import com.dika.mobile.base.fragment.AbstractC١٤٤٦;
import kotlin.Metadata;

@Metadata
public final class C١٦٢٠ extends AbstractC١٤٤٦ {
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final void mo١١٣٧٨(Window window) {
        window.setLayout(-1, -2);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final void mo١١٣٩٧(View view) {
        ImageView imageViewFindViewById;
        if (view == null || (imageViewFindViewById = view.findViewById(R.id.btn_close)) == null) {
            return;
        }
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(imageViewFindViewById, new C١٦١٨(this, 0));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final boolean mo١١٣٩٨() {
        return true;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final int mo١١٣٩٩() {
        return R.layout.f1;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final void mo١١٣٧١() {
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final void mo١١٣٦٩(Bundle bundle) {
    }
}