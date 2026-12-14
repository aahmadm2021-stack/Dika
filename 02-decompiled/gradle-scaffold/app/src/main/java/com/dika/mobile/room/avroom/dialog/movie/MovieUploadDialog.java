package com.dika.mobile.room.avroom.dialog.movie;

import android.R;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.dika.mobile.base.fragment.AbstractC١٤٥١;
import com.dika.mobile.room.presenter.movie.InterfaceC١٦٤٠;
import com.dika.mobile.room.presenter.movie.MoviePresenter;
import com.hi.dhl.binding.databind.षग़य़ख;
import com.tongdaxing.erban.databinding.LayoutDialogRoomMovieUploadBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p٠٣٧.C٢٦٣٤;
import p٠٨١.C٢٨٣٨;
import ॠडउऎ.ॺलऎऑ;

@CreatePresenter(MoviePresenter.class)
@Metadata
public final class MovieUploadDialog extends AbstractC١٤٥١<InterfaceC١٦٤٠, MoviePresenter> implements InterfaceC١٦٤٠ {

    public static final /* synthetic */ ऴइवम[] f٤٤٧٩;

    public static final ॺलऎऑ f٤٤٨٠;

    public final षग़य़ख f٤٤٨١ = new षग़य़ख(LayoutDialogRoomMovieUploadBinding.class, this);

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(MovieUploadDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/LayoutDialogRoomMovieUploadBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٤٤٧٩ = new ऴइवम[]{propertyReference1Impl};
        f٤٤٨٠ = new ॺलऎऑ(24);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        addDisposable(IMNetEaseManager.get().getChatRoomEventObservable().ॺलऎऑ(new C٢٦٣٤(new C٢٨٣٨(this, 4), 9), io.reactivex.internal.functions.षग़य़ख.ॺलऎऑ, io.reactivex.internal.functions.षग़य़ख.षग़य़ख));
        Dialog dialog = getDialog();
        Intrinsics.ञड़ख़ॡ(dialog);
        Window window = dialog.getWindow();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getActivity());
        Intrinsics.ञड़ख़ॡ(window);
        View viewInflate = layoutInflaterFrom.inflate(R.layout.md, window.findViewById(R.id.content), false);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setWindowAnimations(R.style.a3t);
        window.setGravity(17);
        mo٦١٤٥(window);
        setCancelable(false);
        return viewInflate;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦١٤٥(Window window) {
        super.mo٦١٤٥(window);
        window.setLayout(-1, -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LayoutDialogRoomMovieUploadBinding m٤٣١٥() {
        return this.f٤٤٨١.ओथऱछ(this, f٤٤٧٩[0]);
    }

    @Override // com.dika.mobile.room.presenter.movie.InterfaceC١٦٤٠
    public final void mo٥٧٥٧() {
        m٤٣١٥().btnUpload.setEnabled(true);
        m٤٣١٥().blankClose.setEnabled(true);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.md;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٣(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        m٤٣١٥().tvTip.setText(this.f٤١٩٣.getString(com.tongdaxing.xchat_core.R.string.room_mode_movie_upload_tip_1) + "\n" + this.f٤١٩٣.getString(com.tongdaxing.xchat_core.R.string.room_mode_movie_upload_tip_2) + "\n" + this.f٤١٩٣.getString(com.tongdaxing.xchat_core.R.string.room_mode_movie_upload_tip_3) + "\n" + this.f٤١٩٣.getString(com.tongdaxing.xchat_core.R.string.room_mode_movie_upload_tip_4) + "\n" + this.f٤١٩٣.getString(com.tongdaxing.xchat_core.R.string.room_mode_movie_upload_tip_5));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٤٣١٥().btnCopy, new C٢٨٣٨(this, 0));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٤٣١٥().btnUpload, new C٢٨٣٨(this, 1));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٤٣١٥().btnCancel, new C٢٨٣٨(this, 2));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٤٣١٥().blankClose, new C٢٨٣٨(this, 3));
    }
}