package com.dika.mobile.room.gift.dialog;

import com.dika.mobile.R;

import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٥;
import com.dika.mobile.presenter.gift.ILuckyDrawView;
import com.dika.mobile.presenter.gift.LuckyDrawPresenter;
import com.dika.mobile.room.gift.adapter.LuckyDrawRecordAdapter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@CreatePresenter(LuckyDrawPresenter.class)
@Metadata
public final class LuckyDrawRecordDialog extends AbstractC١٤٥٥<LuckyDrawRecordAdapter, ILuckyDrawView, LuckyDrawPresenter> implements ILuckyDrawView {

    public ImageView f٥٩٠٠;

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٢٩() {
        ImageView imageView = this.f٥٩٠٠;
        if (imageView != null) {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(imageView, new C١٦٢١(this, 0));
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦١٤٥(Window window) {
        super.mo٦١٤٥(window);
        window.setLayout(-1, -2);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣١() {
        ((LuckyDrawPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).getLuckyDrawRecord(this.f٤٢٠٣, 100);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final BaseQuickAdapter mo٥٥٣٢() {
        return new LuckyDrawRecordAdapter();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final boolean mo٥٥٣٣() {
        return false;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٤() {
        ((LuckyDrawPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).getLuckyDrawRecord(this.f٤٢٠٣, 100);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.f0;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٦() {
        ((LuckyDrawPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).getLuckyDrawRecord(this.f٤٢٠٣, 100);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final boolean mo٦١٥٦() {
        return true;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٨(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f٥٩٠٠ = view.findViewById(R.id.btn_close);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦١٥٨() {
        return 17;
    }
}