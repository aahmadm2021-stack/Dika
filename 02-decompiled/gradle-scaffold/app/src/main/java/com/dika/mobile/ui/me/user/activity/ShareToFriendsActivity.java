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
public final class ShareToFriendsActivity extends AbstractActivityC١٦٨١ implements ItemListViewWrapperDelegate<ShareMemberInfo> {

    public static final /* synthetic */ int f٦٦٠٦ = 0;

    public C١٦٨٤ f٦٦٠٧;

    public boolean f٦٦٠٨;

    public final C٠٧٢٨ f٦٦٠٩;

    public ShareToFriendsActivity() {
        super(1);
        final Function0 function0 = null;
        this.f٦٦٠٩ = new C٠٧٢٨(kotlin.jvm.internal.छऎएध.ओथऱछ(ShareViewModel.class), new Function0<C٠٦٨٤>() { // from class: com.dika.mobile.ui.me.user.activity.ShareToFriendsActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            public final C٠٦٨٤ m٦٢٣٤invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<InterfaceC٠٦٨٣>() { // from class: com.dika.mobile.ui.me.user.activity.ShareToFriendsActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            public final InterfaceC٠٦٨٣ m٦٢٣٣invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<AbstractC٢٥٠٩>() { // from class: com.dika.mobile.ui.me.user.activity.ShareToFriendsActivity$special$$inlined$viewModels$default$3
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
        DrawableTextView drawableTextView = getMBinding().tvShare;
        if (drawableTextView != null) {
            drawableTextView.setSelected(false);
        }
        View root = getMBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        C١٦٨٤ r0 = new C١٦٨٤(this, root);
        r0.set_itemListViewWrapperDelegate(this);
        r0.doLoadNextPageData();
        this.f٦٦٠٧ = r0;
        C٠٧٢٨ r1 = this.f٦٦٠٩;
        ((ShareViewModel) r1.getValue()).get_shareMemberList().m٢١٧٤(this, new C١٦٥٥(new C١٦٥٣(this, 1), 2));
        ((ShareViewModel) r1.getValue()).get_uiState().m٢١٧٤(this, new C١٦٥٥(new C١٦٥٣(this, 0), 2));
        AppCompatTextView appCompatTextView = getMBinding().tvSearch;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new ViewOnClickListenerC١٦٧٠(appCompatTextView, this));
        }
        DrawableTextView drawableTextView2 = getMBinding().tvShare;
        if (drawableTextView2 != null) {
            drawableTextView2.setOnClickListener(new ViewOnClickListenerC١٦٦١(drawableTextView2, this));
        }
    }

    public final void listViewControllerOnItemChildSelected(Object obj, int i, View view) {
        ItemListViewWrapperDelegate.DefaultImpls.listViewControllerOnItemChildSelected(this, (ShareMemberInfo) obj, i, view);
    }

    public final void listViewControllerOnItemSelected(Object obj, int i) {
        ShareMemberInfo shareMemberInfo = (ShareMemberInfo) obj;
        Intrinsics.checkNotNullParameter(shareMemberInfo, "item");
        C١٦٨٤ r0 = this.f٦٦٠٧;
        if (r0 == null) {
            Intrinsics.थछबॼ("_itemListViewWrapper");
            throw null;
        }
        r0.notifyItemChanged(shareMemberInfo, i);
        C١٦٨٤ r4 = this.f٦٦٠٧;
        if (r4 == null) {
            Intrinsics.थछबॼ("_itemListViewWrapper");
            throw null;
        }
        this.f٦٦٠٨ = r4.f٦٧١١ > 0;
        getMBinding().tvShare.setAlpha(this.f٦٦٠٨ ? 1.0f : 0.5f);
    }

    public final void refreshOrLoadMore(int i) {
        ((ShareViewModel) this.f٦٦٠٩.getValue()).getShareFriendsList(i, AbstractC٣١٩٠.m٩٨٠٤(getMBinding().etSearchInput));
    }
}