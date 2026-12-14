package com.dika.mobile.ui.me.user.activity;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.C٠٦٨٤;
import androidx.lifecycle.C٠٧٢٨;
import androidx.lifecycle.InterfaceC٠٦٨٣;
import com.juxiao.androidx.widget.AppToolBar;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.databinding.ActivityShareToFansBinding;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel;
import com.tongdaxing.xchat_core.share.ShareMemberInfo;
import com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p٠٢٢.AbstractC٢٥٠٩;
import p١٥٢.AbstractC٣١٩٠;

@Metadata
public final class ShareToFansActivity extends AbstractActivityC١٦٨١ implements ItemListViewWrapperDelegate<ShareMemberInfo> {

    public static final /* synthetic */ int f٦٦٠٢ = 0;

    public C١٦٧٢ f٦٦٠٣;

    public boolean f٦٦٠٤;

    public final C٠٧٢٨ f٦٦٠٥;

    public ShareToFansActivity() {
        super(0);
        final Function0 function0 = null;
        this.f٦٦٠٥ = new C٠٧٢٨(kotlin.jvm.internal.छऎएध.ओथऱछ(ShareViewModel.class), new Function0<C٠٦٨٤>() { // from class: com.dika.mobile.ui.me.user.activity.ShareToFansActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            public final C٠٦٨٤ m٦٢٣١invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<InterfaceC٠٦٨٣>() { // from class: com.dika.mobile.ui.me.user.activity.ShareToFansActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            public final InterfaceC٠٦٨٣ m٦٢٣٠invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<AbstractC٢٥٠٩>() { // from class: com.dika.mobile.ui.me.user.activity.ShareToFansActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final AbstractC٢٥٠٩ invoke() {
                AbstractC٢٥٠٩ r0;
                Function0 function1 = function0;
                return (function1 == null || (r0 = (AbstractC٢٥٠٩) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : r0;
            }
        });
    }

    @Override // com.tongdaxing.xchat_core.base.BaseMvvmActivity
    public final Class getBindingClass() {
        return ActivityShareToFansBinding.class;
    }

    @Override // com.tongdaxing.xchat_core.base.BaseMvvmActivity
    public final void initiate() throws IllegalStateException, IllegalArgumentException {
        AppToolBar appToolBar = getMBinding().toolbar;
        Intrinsics.checkNotNullExpressionValue(appToolBar, "toolbar");
        back(appToolBar);
        View root = getMBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        C١٦٧٢ r0 = new C١٦٧٢(this, root);
        r0.set_itemListViewWrapperDelegate(this);
        r0.doLoadNextPageData();
        this.f٦٦٠٣ = r0;
        C٠٧٢٨ r1 = this.f٦٦٠٥;
        ((ShareViewModel) r1.getValue()).get_shareMemberList().m٢١٧٤(this, new C١٦٥٥(new C١٦٥٢(this, 1), 1));
        ((ShareViewModel) r1.getValue()).get_uiState().m٢١٧٤(this, new C١٦٥٥(new C١٦٥٢(this, 0), 1));
        AppCompatTextView appCompatTextView = getMBinding().tvSearch;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new ViewOnClickListenerC١٦٦٥(appCompatTextView, this));
        }
        DrawableTextView drawableTextView = getMBinding().tvShare;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new ViewOnClickListenerC١٦٥٧(drawableTextView, this));
        }
    }

    public final void listViewControllerOnItemChildSelected(Object obj, int i, View view) {
        ItemListViewWrapperDelegate.DefaultImpls.listViewControllerOnItemChildSelected(this, (ShareMemberInfo) obj, i, view);
    }

    public final void listViewControllerOnItemSelected(Object obj, int i) {
        ShareMemberInfo shareMemberInfo = (ShareMemberInfo) obj;
        Intrinsics.checkNotNullParameter(shareMemberInfo, "item");
        C١٦٧٢ r0 = this.f٦٦٠٣;
        if (r0 == null) {
            Intrinsics.थछबॼ("_itemListViewWrapper");
            throw null;
        }
        r0.notifyItemChanged(shareMemberInfo, i);
        C١٦٧٢ r4 = this.f٦٦٠٣;
        if (r4 == null) {
            Intrinsics.थछबॼ("_itemListViewWrapper");
            throw null;
        }
        this.f٦٦٠٤ = r4.f٦٦٨٤ > 0;
        getMBinding().tvShare.setAlpha(this.f٦٦٠٤ ? 1.0f : 0.5f);
    }

    public final void refreshOrLoadMore(int i) {
        ((ShareViewModel) this.f٦٦٠٥.getValue()).getFansList(i, AbstractC٣١٩٠.m٩٨٠٤(getMBinding().etSearchInput));
    }
}