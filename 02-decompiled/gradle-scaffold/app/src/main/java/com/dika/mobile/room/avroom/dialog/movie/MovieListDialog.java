package com.dika.mobile.room.avroom.dialog.movie;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.blankj.utilcode.util.C١٣٠٧;
import com.bumptech.glide.load.engine.C١٣٥٤;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥١;
import com.dika.mobile.base.fragment.AbstractC١٤٥٥;
import com.dika.mobile.room.avroom.adapter.movie.RoomMovieAdapter;
import com.dika.mobile.room.model.C١٦٢٩;
import com.dika.mobile.room.presenter.movie.InterfaceC١٦٤٠;
import com.dika.mobile.room.presenter.movie.MoviePresenter;
import com.dika.mobile.room.presenter.movie.MoviePresenter$getRoomMovieList$1;
import com.hi.dhl.binding.databind.षग़य़ख;
import com.netease.nimlib.abtest.ईॽॺड;
import com.tongdaxing.erban.databinding.LayoutDialogRoomMovieListBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.room.movie.RoomMovieInfo;
import com.tongdaxing.xchat_core.bean.room.movie.RoomMovieListInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p٠٢٠.C٢٤٧١;
import p٠٣٧.C٢٦٣٤;
import p٠٨١.C٢٨٣٩;
import p٠٨١.C٢٨٤٠;
import p٢٤٢.C٣٦٨٥;
import ऱॠटऄ.ॺलऎऑ;

@CreatePresenter(MoviePresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: isRoomOwner
 * Key Role Branches:
 *   - L82 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) {
 *   - L105 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) {
 *   - L233 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) {
 */
public final class MovieListDialog extends AbstractC١٤٥٥<RoomMovieAdapter, InterfaceC١٦٤٠, MoviePresenter> implements InterfaceC١٦٤٠ {

    public static final ॺलऎऑ f٤٤٧٥;

    public static final /* synthetic */ ऴइवम[] f٤٤٧٦;

    public final षग़य़ख f٤٤٧٧ = new षग़य़ख(LayoutDialogRoomMovieListBinding.class, this);

    public int f٤٤٧٨;

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(MovieListDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/LayoutDialogRoomMovieListBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٤٤٧٦ = new ऴइवम[]{propertyReference1Impl};
        f٤٤٧٥ = new ॺलऎऑ(24);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        addDisposable(IMNetEaseManager.get().getChatRoomEventObservable().ॺलऎऑ(new C٢٦٣٤(new C٢٨٣٩(this, 0), 8), io.reactivex.internal.functions.षग़य़ख.ॺलऎऑ, io.reactivex.internal.functions.षग़य़ख.षग़य़ख));
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) throws IllegalStateException, IllegalArgumentException {
        List<RoomMovieInfo> data;
        RoomMovieInfo roomMovieInfo;
        RoomMovieAdapter roomMovieAdapter = (RoomMovieAdapter) this.f٤١٩٨;
        if (roomMovieAdapter == null || (data = roomMovieAdapter.getData()) == null || (roomMovieInfo = (RoomMovieInfo) data.get(i)) == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.je) {
            if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) { // [ROLE: Host / Master / Slave]
                C٣٦٨٥ r5 = C٢٨٤٠.f١٠٨٦٧;
                String string = getString(R.string.room_mode_movie_list_delete_title);
                String string2 = getString(R.string.room_mode_movie_list_delete_hint);
                String string3 = getString(R.string.confirm);
                r5.getClass();
                C٢٨٤٠ r6 = C٣٦٨٥.m١٠٥٢٨(string, string2, string3);
                C١٣٥٤ r0 = new C١٣٥٤(this, i, roomMovieInfo);
                Intrinsics.checkNotNullParameter(r0, "delegate");
                r6.f١٠٨٧١ = r0;
                m٤٣٠٥(r6);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RoomMovieInfo item;
        RoomMovieAdapter roomMovieAdapter = (RoomMovieAdapter) this.f٤١٩٨;
        if (roomMovieAdapter == null || (item = roomMovieAdapter.getItem(i)) == null || item.getStatus() != 0) {
            return;
        }
        if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) { // [ROLE: Host / Master / Slave]
            RoomMovieInfo currentRoomMovieInfo = AvRoomDataManager.get().getCurrentRoomMovieInfo();
            if (currentRoomMovieInfo != null && currentRoomMovieInfo.getId() == item.getId()) {
                toast(R.string.room_mode_movie_currently_playing);
                return;
            }
            final MoviePresenter moviePresenter = (MoviePresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ();
            if (moviePresenter != null) {
                ((C١٦٢٩) moviePresenter.f٦١٧٩.getValue()).m٥٦٠٤(1, item.getId(), -1, new HttpRequestCallBack<RoomMovieInfo>() { // from class: com.dika.mobile.room.presenter.movie.MoviePresenter$processRoomMovie$1
                    public final void onFailure(int i2, String str) {
                        AbstractC٠٩٨٦.m٢٩١٧(i2, "onFailure code=", ", msg=", str, "MoviePresenter");
                        if (((InterfaceC١٦٤٠) moviePresenter.getMvpView()) != null) {
                            C١٣٠٧.m٣٥٤٠(1, str);
                        }
                    }

                    public final void onFinish() {
                        com.tongdaxing.erban.libcommon.base.ॺलऎऑ r0 = (InterfaceC١٦٤٠) moviePresenter.getMvpView();
                        if (r0 != null) {
                            ((AbstractC١٤٥١) r0).dismissDialog();
                        }
                    }

                    public final void onSuccess(String str, Object obj) {
                        RoomMovieInfo roomMovieInfo = (RoomMovieInfo) obj;
                        MoviePresenter moviePresenter2 = moviePresenter;
                        com.tongdaxing.erban.libcommon.base.ॺलऎऑ r0 = (InterfaceC١٦٤٠) moviePresenter2.getMvpView();
                        if (r0 != null) {
                            ((AbstractC١٤٥١) r0).toast(R.string.movie_play_next_success);
                        }
                        InterfaceC١٦٤٠ r3 = (InterfaceC١٦٤٠) moviePresenter2.getMvpView();
                        if (r3 != null) {
                            r3.m٥٧٥٩();
                        }
                        AvRoomDataManager.get().setCurrentRoomMovieInfo(roomMovieInfo);
                        ईॽॺड.ऍरछय(152, IMNetEaseManager.get().getChatRoomEventObservable());
                    }
                });
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠١() {
        MoviePresenter moviePresenter = (MoviePresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ();
        ((C١٦٢٩) moviePresenter.f٦١٧٩.getValue()).m٥٦٠٣(new MoviePresenter$getRoomMovieList$1(moviePresenter));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٢٩() {
        ((RoomMovieAdapter) this.f٤١٩٨).setOnItemChildClickListener(this);
        ((RoomMovieAdapter) this.f٤١٩٨).setOnItemClickListener(this);
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٤٣٠٧().btnDelete, new C٢٨٣٩(this, 1));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٤٣٠٧().btnUpload, new C٢٨٣٩(this, 2));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٤٣٠٧().blankClose, new C٢٨٣٩(this, 3));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦١٤٥(Window window) {
        super.mo٦١٤٥(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes != null) {
            attributes.dimAmount = 0.0f;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣١() {
        MoviePresenter moviePresenter = (MoviePresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ();
        ((C١٦٢٩) moviePresenter.f٦١٧٩.getValue()).m٥٦٠٣(new MoviePresenter$getRoomMovieList$1(moviePresenter));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final BaseQuickAdapter mo٥٥٣٢() {
        return new RoomMovieAdapter();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final boolean mo٥٥٣٣() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٤٣٠٥(C٢٤٧١ r3) throws IllegalStateException, IllegalArgumentException {
        if (UIUtils.checkActivityValid(getActivity())) {
            r3.show(getChildFragmentManager(), r3.getClass().getSimpleName());
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.mc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LayoutDialogRoomMovieListBinding m٤٣٠٧() {
        return this.f٤٤٧٧.ओथऱछ(this, f٤٤٧٦[0]);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٦() {
        MoviePresenter moviePresenter = (MoviePresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ();
        ((C١٦٢٩) moviePresenter.f٦١٧٩.getValue()).m٥٦٠٣(new MoviePresenter$getRoomMovieList$1(moviePresenter));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.presenter.movie.InterfaceC١٦٤٠
    public final void mo٥٧٦٠(RoomMovieListInfo roomMovieListInfo) throws IllegalStateException, IllegalArgumentException {
        List list;
        int size = 0;
        m٤٠٤٢(getString(R.string.room_mode_movie_list_empty), 0, roomMovieListInfo != null ? roomMovieListInfo.getList() : null);
        this.f٤٤٧٨ = roomMovieListInfo != null ? roomMovieListInfo.getUploadLimit() : 0;
        TextView textView = m٤٣٠٧().tvNum;
        if (roomMovieListInfo != null && (list = roomMovieListInfo.getList()) != null) {
            size = list.size();
        }
        textView.setText(size + "/" + this.f٤٤٧٨);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final boolean mo٦١٥٦() {
        return true;
    }

    public final void m٤٣١١() {
        if (AvRoomDataManager.get().isRoomOwner() || AvRoomDataManager.get().isRoomAdmin()) { // [ROLE: Host / Master / Slave]
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٤٣٠٧().btnUpload);
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٤٣٠٧().btnDelete);
        } else {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٤٣٠٧().btnUpload);
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٤٣٠٧().btnDelete);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٨(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        m٤٣١١();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦١٥٨() {
        return 80;
    }
}