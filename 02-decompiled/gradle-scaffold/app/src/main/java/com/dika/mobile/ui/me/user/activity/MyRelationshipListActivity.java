package com.dika.mobile.ui.me.user.activity;

import android.content.Context;
import android.content.Intent;
import android.support.v4.media.session.AbstractC٠٠٠٠;
import android.view.View;
import androidx.fragment.app.AbstractC٠٦٠٧;
import androidx.fragment.app.C٠٦١١;
import com.blankj.utilcode.util.AbstractC١٣١٠;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.activity.AbstractC١٤٤٢;
import com.dika.mobile.base.fragment.ViewOnClickListenerC١٤٤٨;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.dika.mobile.ui.me.user.adapter.MyRelationshipAdapter;
import com.dika.mobile.ui.me.user.fragment.C١٦٩١;
import com.juxiao.androidx.widget.AppToolBar;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.relationship.RelationshipInfo;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p١٨٩.InterfaceC٣٣٨٧;

@CreatePresenter(MinePresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: getCurrentUserId
 */
public final class MyRelationshipListActivity extends AbstractC١٤٤٢ implements InterfaceC٣٣٨٧ {

    public static final /* synthetic */ int f٦٦٠١ = 0;

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<RelationshipInfo> data;
        final RelationshipInfo relationshipInfo;
        MyRelationshipAdapter myRelationshipAdapter = (MyRelationshipAdapter) this.f٤١٦٨;
        if (myRelationshipAdapter == null || (data = myRelationshipAdapter.getData()) == null || (relationshipInfo = (RelationshipInfo) data.get(i)) == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.ed) {
            ऐसधर.यॿळप(this, relationshipInfo.getRecDto().getUid());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.k2) {
            if (relationshipInfo.isShow()) {
                return;
            }
            अईय़ल.ईॽॺड dialogManager = getDialogManager();
            String string = getString(R.string.relationship_display_tip);
            String string2 = getString(R.string.relationship_display_content);
            final int i2 = 0;
            अईय़ल.ॺलऎऑ r7 = new अईय़ल.ॺलऎऑ(this) { // from class: com.dika.mobile.ui.me.user.activity.ळउॷठ

                public final /* synthetic */ MyRelationshipListActivity f٦٦٩٩;

                {
                    this.f٦٦٩٩ = this;
                }

                public final void m٦٢٩٢() {
                    RelationshipInfo relationshipInfo2 = relationshipInfo;
                    MyRelationshipListActivity myRelationshipListActivity = this.f٦٦٩٩;
                    switch (i2) {
                        case 0:
                            int i3 = MyRelationshipListActivity.f٦٦٠١;
                            ((MinePresenter) myRelationshipListActivity.getMvpPresenter()).m٦٠٧٨(relationshipInfo2.getRecDto().getUid());
                            break;
                        default:
                            int i4 = MyRelationshipListActivity.f٦٦٠١;
                            ((MinePresenter) myRelationshipListActivity.getMvpPresenter()).m٦٠٦٥(relationshipInfo2.getRecDto().getUid());
                            break;
                    }
                }
            };
            Context context = dialogManager.षग़य़ख;
            dialogManager.छकवध(string, string2, context.getString(R.string.ensure), context.getString(R.string.la), true, r7);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_cancel) {
            अईय़ल.ईॽॺड dialogManager2 = getDialogManager();
            String string3 = getString(R.string.relationship_cancel_tip);
            String string4 = getString(R.string.relationship_cancel_content);
            final int i3 = 1;
            अईय़ल.ॺलऎऑ r9 = new अईय़ल.ॺलऎऑ(this) { // from class: com.dika.mobile.ui.me.user.activity.ळउॷठ

                public final /* synthetic */ MyRelationshipListActivity f٦٦٩٩;

                {
                    this.f٦٦٩٩ = this;
                }

                public final void m٦٢٩٢() {
                    RelationshipInfo relationshipInfo2 = relationshipInfo;
                    MyRelationshipListActivity myRelationshipListActivity = this.f٦٦٩٩;
                    switch (i3) {
                        case 0:
                            int i4 = MyRelationshipListActivity.f٦٦٠١;
                            ((MinePresenter) myRelationshipListActivity.getMvpPresenter()).m٦٠٧٨(relationshipInfo2.getRecDto().getUid());
                            break;
                        default:
                            int i5 = MyRelationshipListActivity.f٦٦٠١;
                            ((MinePresenter) myRelationshipListActivity.getMvpPresenter()).m٦٠٦٥(relationshipInfo2.getRecDto().getUid());
                            break;
                    }
                }
            };
            Context context2 = dialogManager2.षग़य़ख;
            dialogManager2.छकवध(string3, string4, context2.getString(R.string.ensure), context2.getString(R.string.la), true, r9);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.ju) {
            String str = AbstractC١٣١٠.m٣٥٤٣().रझॵऋ(relationshipInfo);
            Intrinsics.checkNotNullExpressionValue(str, "toJson(...)");
            Intrinsics.checkNotNullParameter(this, "context");
            Intrinsics.checkNotNullParameter(str, "data");
            Intent intent = new Intent(this, MyRelationshipChangeActivity.class);
            intent.putExtra("data", str);
            startActivity(intent);
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onReloadData() {
        ((MinePresenter) getMvpPresenter()).m٦٠٧٥(this.f٤١٦٩, this.f٤١٧٠, ((MinePresenter) getMvpPresenter()).getCurrentUserId());
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onUpdateMyRelationship() {
        mo٨٨٤٣();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void showNoData(int i, CharSequence charSequence) throws IllegalStateException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        if (checkActivityValid()) {
            View viewFindViewById = findViewById(R.id.status_layout);
            if (viewFindViewById == null || viewFindViewById.getId() == -1) {
                LogUtil.d(((com.tongdaxing.erban.libcommon.base.ओथऱछ) this).TAG, "xuwakao, had not set layout id ");
                return;
            }
            ॴशणऔ.ओथऱछ r4 = new C١٦٩١();
            r4.रझॵऋ = getLoadListener();
            AbstractC٠٦٠٧ supportFragmentManager = getSupportFragmentManager();
            C٠٦١١ r0 = AbstractC٠٠٠٠.m٢٧(supportFragmentManager, supportFragmentManager);
            r0.m٢٠٤٨(viewFindViewById.getId(), r4, "STATUS_TAG");
            r0.m٢٠٤١(true);
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final String mo٦٤٤٠() {
        String string = getString(R.string.relationship_my_list_tittle);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤١() {
        ((MinePresenter) getMvpPresenter()).m٦٠٧٥(this.f٤١٦٩, this.f٤١٧٠, ((MinePresenter) getMvpPresenter()).getCurrentUserId());
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٢() {
        this.f٤١٦٥.getLayoutParams();
        this.f٤١٦٥.setPadding(0, 0, 0, Dimens.INSTANCE.getNewInsetsBottom());
        this.f٤١٧٠ = 10;
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٠٣(List list) throws IllegalStateException, IllegalArgumentException {
        m٣٩٦٧(getString(R.string.relationship_my_empty), 0, list);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٤() {
        ((MinePresenter) getMvpPresenter()).m٦٠٧٥(this.f٤١٦٩, this.f٤١٧٠, ((MinePresenter) getMvpPresenter()).getCurrentUserId());
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٥(AppToolBar appToolBar) {
        Intrinsics.checkNotNullParameter(appToolBar, "toolbar");
        appToolBar.setRightBtnImage(R.mipmap.ub);
        appToolBar.setRightImageBtnVisibility(0);
        appToolBar.setOnRightBtnClickListener(new ViewOnClickListenerC١٤٤٨(this, 18));
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٦() {
        ((MyRelationshipAdapter) this.f٤١٦٨).setOnItemChildClickListener(this);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final BaseQuickAdapter mo٦٤٤٧() {
        return new MyRelationshipAdapter();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}