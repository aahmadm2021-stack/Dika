package com.dika.mobile.ui.me.user.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import androidx.room.coroutines.C٠٨٧٠;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.base.fragment.ViewOnClickListenerC١٤٤٨;
import com.dika.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.dika.mobile.ui.me.user.activity.UserInfoActivity;
import com.dika.mobile.ui.me.user.adapter.DressUpWallAdapter;
import com.dika.mobile.ui.widget.AnimationPlayerView;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.databinding.ActivityUserInfoBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import p٠١٨.AbstractC٢٤٤٠;
import p١١٤.C٣٠٣٣;
import p١٨٩.InterfaceC٣٣٨٧;
import p٢١١.C٣٥١١;

@CreatePresenter(MinePresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 */
public final class UserInfoDressUpListFragment extends AbstractC١٤٥٠<DressUpWallAdapter, InterfaceC٣٣٨٧, MinePresenter> implements InterfaceC٣٣٨٧, BaseQuickAdapter.OnItemClickListener {

    public int f٦٧٤٨;

    public long f٦٧٤٩;

    public boolean f٦٧٥٠;

    public UserInfoActivity f٦٧٥١;

    public final Object f٦٧٥٢ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٠٨٧٠(this, 9));

    public static C٣٠٣٣ m٦٣٢٠(UserInfoDressUpListFragment userInfoDressUpListFragment) {
        Context context = userInfoDressUpListFragment.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new C٣٠٣٣(context);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        super.onDestroyView();
        DressUpWallAdapter dressUpWallAdapter = (DressUpWallAdapter) this.f٤١٨٨;
        if (dressUpWallAdapter != null) {
            dressUpWallAdapter.removeFooterView(m٦٣٢٣());
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        this.f٦٧٥٠ = bundle != null ? bundle.getBoolean("IS_PREVIEW", false) : false;
        this.f٦٧٤٨ = bundle != null ? bundle.getInt("DRESS_TYPE", 0) : 0;
        this.f٦٧٤٩ = bundle != null ? bundle.getLong("UID", 0L) : 0L;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) throws IllegalStateException, IllegalArgumentException {
        if (m٤٠٠٥() || this.f٦٧٥٠) {
            return;
        }
        DressUpInfo dressUpInfo = (DressUpInfo) ((DressUpWallAdapter) this.f٤١٨٨).getData().get(i);
        UserInfoActivity userInfoActivity = this.f٦٧٥١;
        if (userInfoActivity != null) {
            Intrinsics.ञड़ख़ॡ(dressUpInfo);
            int i2 = this.f٦٧٤٨;
            Intrinsics.checkNotNullParameter(dressUpInfo, "dressUpInfo");
            if (i2 == 0) {
                C٣٥١١.f١٢٨٠١.getClass();
                Intrinsics.checkNotNullParameter(dressUpInfo, "dressUpInfo");
                C٣٥١١ r12 = new C٣٥١١();
                Bundle bundle = new Bundle();
                bundle.putParcelable("HEAD_WEAR_DETAIL_INFO", dressUpInfo);
                r12.setArguments(bundle);
                userInfoActivity.showDialogFragment(r12);
                return;
            }
            if (i2 != 1) {
                return;
            }
            if (dressUpInfo.isHasVapPic()) {
                String vapUrl = dressUpInfo.getVapUrl();
                Intrinsics.checkNotNullExpressionValue(vapUrl, "getVapUrl(...)");
                if (vapUrl.length() > 0) {
                    ActivityUserInfoBinding activityUserInfoBinding = userInfoActivity.f٦٦٢٧;
                    if (activityUserInfoBinding == null) {
                        Intrinsics.थछबॼ("_binding");
                        throw null;
                    }
                    ॺलऎऑ.ढऒॶख़(activityUserInfoBinding.animateImageview);
                    ActivityUserInfoBinding activityUserInfoBinding2 = userInfoActivity.f٦٦٢٧;
                    if (activityUserInfoBinding2 != null) {
                        AnimationPlayerView.m٦٥٢١(activityUserInfoBinding2.animateImageview, dressUpInfo.getVapUrl(), null, null, dressUpInfo.getVoiceUrl(), null, 22);
                        return;
                    } else {
                        Intrinsics.थछबॼ("_binding");
                        throw null;
                    }
                }
            }
            if (dressUpInfo.isHasVggPic()) {
                String vggUrl = dressUpInfo.getVggUrl();
                Intrinsics.checkNotNullExpressionValue(vggUrl, "getVggUrl(...)");
                if (vggUrl.length() > 0) {
                    ActivityUserInfoBinding activityUserInfoBinding3 = userInfoActivity.f٦٦٢٧;
                    if (activityUserInfoBinding3 == null) {
                        Intrinsics.थछबॼ("_binding");
                        throw null;
                    }
                    ॺलऎऑ.ढऒॶख़(activityUserInfoBinding3.animateImageview);
                    ActivityUserInfoBinding activityUserInfoBinding4 = userInfoActivity.f٦٦٢٧;
                    if (activityUserInfoBinding4 != null) {
                        AnimationPlayerView.m٦٥٢١(activityUserInfoBinding4.animateImageview, null, DESUtils.DESAndBase64DecryptByCar(dressUpInfo.getVggUrl()), null, dressUpInfo.getVoiceUrl(), dressUpInfo.getCarCustomize(), 5);
                    } else {
                        Intrinsics.थछबॼ("_binding");
                        throw null;
                    }
                }
            }
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        ((MinePresenter) getMvpPresenter()).m٦٠٧٣(this.f٦٧٤٨, String.valueOf(this.f٦٧٤٩));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f٤١٩٠.setPadding(AbstractC٢٤٤٠.m٨٣٣٩(requireContext(), 20.0f), 0, AbstractC٢٤٤٠.m٨٣٣٩(requireContext(), 20.0f), 0);
        this.f٤١٩٠.addItemDecoration(new SpacingDecoration(getResources().getDimensionPixelOffset(R.dimen.dp_16), getResources().getDimensionPixelOffset(R.dimen.dp_12), false));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final boolean mo٦٤٨٤() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٦٣٢٢(List list) throws IllegalStateException {
        hideStatus();
        this.f٤١٨٧.setRefreshing(false);
        ((DressUpWallAdapter) this.f٤١٨٨).loadMoreComplete();
        if (list == null || list.isEmpty()) {
            ॺलऎऑ.ढऒॶख़(m٦٣٢٣());
            if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                C٣٠٣٣ r0 = m٦٣٢٣();
                String string = getString(R.string.receive_gifts_empty);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                r0.m٩٥٠٣(string);
            } else {
                m٦٣٢٣().m٩٥٠٢();
            }
        } else {
            ॺलऎऑ.ङछॿश(m٦٣٢٣());
        }
        ((DressUpWallAdapter) this.f٤١٨٨).setNewData(list);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final C٣٠٣٣ m٦٣٢٣() {
        return (C٣٠٣٣) this.f٦٧٥٢.getValue();
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠٠٩٨(List list) throws IllegalStateException {
        m٦٣٢٢(list);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        ((MinePresenter) getMvpPresenter()).m٦٠٧٣(this.f٦٧٤٨, String.valueOf(this.f٦٧٤٩));
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١١١(List list) throws IllegalStateException {
        m٦٣٢٢(list);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final AbstractC٠٧٦٨ mo٦٤٦٤() {
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new NoBugGridLayoutManager(context, 4);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
        ((DressUpWallAdapter) this.f٤١٨٨).setOnItemClickListener(this);
        m٦٣٢٣().setOnClickListener(new ViewOnClickListenerC١٤٤٨(this, 22));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        DressUpWallAdapter dressUpWallAdapter = new DressUpWallAdapter(this.f٦٧٤٨);
        ॺलऎऑ.ङछॿश(m٦٣٢٣());
        dressUpWallAdapter.addFooterView(m٦٣٢٣());
        return dressUpWallAdapter;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٥() {
    }
}