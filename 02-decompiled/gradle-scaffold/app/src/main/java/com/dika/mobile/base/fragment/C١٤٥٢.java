package com.dika.mobile.base.fragment;

import android.R;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.v4.media.session.AbstractC٠٠٠٠;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.AbstractC٠٦٠٧;
import androidx.fragment.app.C٠٦١١;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.tongdaxing.xchat_core.constant.Dimens;
import p٠٢٠.C٢٤٧١;
import p٠٧٥.C٢٨٢٢;

public class C١٤٥٢ extends C٢٤٧١ {
    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC٠٦٤٧
    public final void dismiss() {
        try {
            super.dismissAllowingStateLoss();
        } catch (Exception e) {
            AbstractC٠٩٨٦.m٢٩٣٤(e, new StringBuilder("exception_logging e.message="), "BaseDialogFragment");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window = getDialog().getWindow();
        View viewInflate = LayoutInflater.from(getActivity()).inflate(mo٩١٥٧(), window.findViewById(R.id.content), false);
        setCancelable(this instanceof C٢٨٢٢);
        window.setWindowAnimations(R.style.a3s);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setGravity(mo٩١٥٦());
        Dimens dimens = Dimens.INSTANCE;
        if (dimens.getDecorViewPaddingBottom() <= 0 && dimens.getDecorViewPaddingBottom() <= 0 && dimens.getNewInsetsBottom() > 0) {
            window.setLayout(-1, dimens.getScreenHeight());
        } else {
            window.setLayout(-1, -1);
        }
        if (dimens.getDecorViewPaddingBottom() <= 0 && dimens.getNewInsetsBottom() > 0) {
            viewInflate.setPadding(0, 0, 0, dimens.getStatusBarHeight());
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC٠٦٤٧
    public final void show(AbstractC٠٦٠٧ r3, String str) {
        C٠٦١١ r4 = AbstractC٠٠٠٠.m٢٧(r3, r3);
        r4.f١٥٨٤ = 4097;
        r4.mo٢٠٥١(0, this, str, 1);
        r4.m٢٠٤٩(null);
        r4.m٢٠٤١(true);
    }

    public int mo٩١٥٦() {
        return 17;
    }

    public int mo٩١٥٧() {
        return 0;
    }
}