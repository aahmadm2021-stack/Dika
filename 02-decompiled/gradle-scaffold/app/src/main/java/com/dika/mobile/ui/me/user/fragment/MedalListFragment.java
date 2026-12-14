package com.dika.mobile.ui.me.user.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC٠٦٤٧;
import androidx.lifecycle.C٠٦٨٤;
import androidx.lifecycle.C٠٧٢٨;
import androidx.lifecycle.C٠٧٣٩;
import androidx.lifecycle.InterfaceC٠٦٨٣;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.dika.mobile.ui.me.user.activity.C١٦٥٥;
import com.dika.mobile.ui.me.user.adapter.MedalListAdapter;
import com.dika.mobile.ui.me.user.dialog.MedalInfoDetailDialog;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.user.MedalInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.छऎएध;
import kotlin.jvm.internal.रझॵऋ;
import p٠١٨.AbstractC٢٤٤٠;
import p٠٢٢.AbstractC٢٥٠٩;
import p٠٤١.C٢٦٦٣;
import p١٨٩.InterfaceC٣٣٨٧;

@CreatePresenter(MinePresenter.class)
@Metadata
public final class MedalListFragment extends AbstractC١٤٥٠<MedalListAdapter, InterfaceC٣٣٨٧, MinePresenter> implements InterfaceC٣٣٨٧, BaseQuickAdapter.OnItemClickListener {

    public final C٠٧٢٨ f٦٧٤٥;

    public int f٦٧٤٦;

    public long f٦٧٤٧;

    /* JADX WARN: Multi-variable type inference failed */
    public MedalListFragment() {
        रझॵऋ r0 = छऎएध.ओथऱछ(C٢٦٦٣.class);
        Function0<C٠٦٨٤> function0 = new Function0<C٠٦٨٤>() { // from class: com.dika.mobile.ui.me.user.fragment.MedalListFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            public final C٠٦٨٤ m٦٣١٧invoke() throws IllegalStateException {
                C٠٦٨٤ viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        };
        final Function0 function1 = null;
        Function0<AbstractC٢٥٠٩> function2 = new Function0<AbstractC٢٥٠٩>() { // from class: com.dika.mobile.ui.me.user.fragment.MedalListFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final AbstractC٢٥٠٩ invoke() {
                AbstractC٢٥٠٩ r1;
                Function0 function3 = function1;
                if (function3 != null && (r1 = (AbstractC٢٥٠٩) function3.invoke()) != null) {
                    return r1;
                }
                AbstractC٢٥٠٩ defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        };
        Function0<InterfaceC٠٦٨٣> function3 = new Function0<InterfaceC٠٦٨٣>() { // from class: com.dika.mobile.ui.me.user.fragment.MedalListFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            public final InterfaceC٠٦٨٣ m٦٣١٩invoke() {
                InterfaceC٠٦٨٣ defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        };
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter(r0, "viewModelClass");
        Intrinsics.checkNotNullParameter(function0, "storeProducer");
        Intrinsics.checkNotNullParameter(function2, "extrasProducer");
        this.f٦٧٤٥ = new C٠٧٢٨(r0, function0, function3, function2);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        this.f٦٧٤٦ = bundle != null ? bundle.getInt("TYPE", 0) : 0;
        this.f٦٧٤٧ = bundle != null ? bundle.getLong("UID", 0L) : 0L;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) throws IllegalStateException {
        Object next;
        if (m٤٠٠٥()) {
            return;
        }
        MedalInfo medalInfo = (MedalInfo) ((MedalListAdapter) this.f٤١٨٨).getData().get(i);
        C٠٧٢٨ r7 = this.f٦٧٤٥;
        if (!Intrinsics.ओथऱछ(((C٢٦٦٣) r7.getValue()).f١٠٣٨٢.m٢١٨٢(), Boolean.TRUE)) {
            if (medalInfo != null) {
                long j = this.f٦٧٤٧;
                String strValueOf = String.valueOf(medalInfo.getId());
                int grade = medalInfo.getGrade();
                int type = medalInfo.getType();
                Bundle bundle = new Bundle();
                bundle.putLong("UID", j);
                if (strValueOf == null) {
                    strValueOf = "";
                }
                bundle.putString("MEDAL_ID", strValueOf);
                bundle.putInt("MEDAL_GRADE", grade);
                bundle.putInt("MEDAL_TYPE", type);
                झढ़घॡ.ओथऱछ medalInfoDetailDialog = new MedalInfoDetailDialog();
                medalInfoDetailDialog.setArguments(bundle);
                showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) medalInfoDetailDialog);
                return;
            }
            return;
        }
        C٢٦٦٣ r8 = (C٢٦٦٣) r7.getValue();
        r8.getClass();
        if (medalInfo == null) {
            return;
        }
        boolean zIsHave = medalInfo.isHave();
        ओभळज़.षग़य़ख r0 = r8.f١٠٣٨١;
        if (!zIsHave) {
            r0.छकवध(r8.m٨٨٧٠().toast(R.string.wear_medal_have_error));
            return;
        }
        C٠٧٣٩ r9 = r8.f١٠٣٧٦;
        List list = (List) r9.m٢١٨٢();
        if (list != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((MedalInfo) next).getId() != medalInfo.getId());
            MedalInfo medalInfo2 = (MedalInfo) next;
            if (medalInfo2 != null) {
                List list2 = (List) r9.m٢١٨٢();
                if (list2 != null) {
                    list2.remove(medalInfo2);
                }
                r9.mo٢٢٧٦(r9.m٢١٨٢());
                r8.m٨٨٦٩();
                return;
            }
            List list3 = (List) r9.m٢١٨٢();
            if (list3 != null && list3.size() == r8.f١٠٣٧٨) {
                r0.छकवध(r8.m٨٨٧٠().toast(R.string.wear_medal_error));
                return;
            }
            List list4 = (List) r9.m٢١٨٢();
            if (list4 != null) {
                list4.add(medalInfo);
            }
            r9.mo٢٢٧٦(r9.m٢١٨٢());
            r8.m٨٨٦٩();
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final boolean mo٦٤٨٤() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٥() throws IllegalStateException, IllegalArgumentException {
        int i = AbstractC٢٤٤٠.m٨٣٣٩(this.mContext, 9.0f);
        this.f٤١٩٠.setPadding(i, 0, i, 0);
        C٠٧٢٨ r0 = this.f٦٧٤٥;
        ((C٢٦٦٣) r0.getValue()).f١٠٣٨٢.m٢١٧٤(this, new C١٦٥٥(new C١٦٩٠(this, 0), 3));
        ((C٢٦٦٣) r0.getValue()).f١٠٣٧٧.m٢١٧٤(this, new C١٦٥٥(new C١٦٩٠(this, 1), 3));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٦() {
        mo٦٤٠٩();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        mo٦٤٠٩();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١١٠(List list) {
        m٤٠١٥(getString(R.string.medal_no_data), 0, list);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final AbstractC٠٧٦٨ mo٦٤٦٤() {
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new NoBugGridLayoutManager(context, 2);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
        ((MedalListAdapter) this.f٤١٨٨).setOnItemClickListener(this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٠٩() {
        ((MinePresenter) getMvpPresenter()).m٦٠٦٣(this.f٦٧٤٦, this.f٦٧٤٧);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        return new MedalListAdapter();
    }
}