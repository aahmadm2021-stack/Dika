package com.dika.mobile.ui.message.activity;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.presenter.message.MainMessagePresenter;
import com.dika.mobile.presenter.message.MainMessageView;
import com.dika.mobile.ui.message.activity.VisitorsListActivity;
import com.dika.mobile.ui.message.fragment.VisitorsListFragment;
import com.tongdaxing.erban.databinding.ActivityMyVisitorsListBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p١٢٧.C٣٠٨٩;
import p١٥٦.C٣١٩٦;
import ऱधसर.ओथऱछ;

@CreatePresenter(MainMessagePresenter.class)
@Metadata
public final class VisitorsListActivity extends AbstractViewOnClickListenerC١٤٤٣ implements MainMessageView {

    public static final /* synthetic */ ऴइवम[] f٦٨٧٥;

    public static final ओथऱछ f٦٨٧٦;

    public final com.hi.dhl.binding.databind.ओथऱछ f٦٨٧٧ = new com.hi.dhl.binding.databind.ओथऱछ(this, R.layout.b4);

    public Integer f٦٨٧٨;

    public Integer f٦٨٧٩;

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(VisitorsListActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityMyVisitorsListBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٦٨٧٥ = new ऴइवम[]{propertyReference1Impl};
        f٦٨٧٦ = new ओथऱछ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) throws IllegalStateException {
        super.onCreate(bundle);
        back(m٦٤٥٠().toolbar);
        this.f٦٨٧٩ = Integer.valueOf(getColor(R.color.mm_theme));
        this.f٦٨٧٨ = Integer.valueOf(getColor(R.color.tv_theme_black));
        ArrayList arrayList = new ArrayList();
        झढ़घॡ.ओथऱछ visitorsListFragment = new VisitorsListFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putInt("bundle_type", 1);
        visitorsListFragment.setArguments(bundle2);
        arrayList.add(visitorsListFragment);
        झढ़घॡ.ओथऱछ visitorsListFragment2 = new VisitorsListFragment();
        Bundle bundle3 = new Bundle();
        bundle3.putInt("bundle_type", 2);
        visitorsListFragment2.setArguments(bundle3);
        arrayList.add(visitorsListFragment2);
        m٦٤٥٠().viewPager.setAdapter(new C٣١٩٦(getSupportFragmentManager(), arrayList));
        m٦٤٥٠().viewPager.setOffscreenPageLimit(2);
        m٦٤٥٠().viewPager.addOnPageChangeListener(new C٣٠٨٩(this, 2));
        final int i = 0;
        m٦٤٥٠().btnWhoVisits.setOnClickListener(new View.OnClickListener(this) { // from class: ज़घॸॴ.ञड़ख़ॡ

            public final /* synthetic */ VisitorsListActivity f١٣٦٥٢;

            {
                this.f١٣٦٥٢ = this;
            }

            public final void onClick(View view) {
                VisitorsListActivity visitorsListActivity = this.f١٣٦٥٢;
                switch (i) {
                    case 0:
                        ओथऱछ r0 = VisitorsListActivity.f٦٨٧٦;
                        visitorsListActivity.m٦٤٥١(0);
                        break;
                    default:
                        ओथऱछ r1 = VisitorsListActivity.f٦٨٧٦;
                        visitorsListActivity.m٦٤٥١(1);
                        break;
                }
            }
        });
        final int i2 = 1;
        m٦٤٥٠().btnMyVisit.setOnClickListener(new View.OnClickListener(this) { // from class: ज़घॸॴ.ञड़ख़ॡ

            public final /* synthetic */ VisitorsListActivity f١٣٦٥٢;

            {
                this.f١٣٦٥٢ = this;
            }

            public final void onClick(View view) {
                VisitorsListActivity visitorsListActivity = this.f١٣٦٥٢;
                switch (i2) {
                    case 0:
                        ओथऱछ r0 = VisitorsListActivity.f٦٨٧٦;
                        visitorsListActivity.m٦٤٥١(0);
                        break;
                    default:
                        ओथऱछ r1 = VisitorsListActivity.f٦٨٧٦;
                        visitorsListActivity.m٦٤٥١(1);
                        break;
                }
            }
        });
        m٦٤٥١(0);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        m٦٤٥٠().viewPager.clearOnPageChangeListeners();
        super.onDestroy();
    }

    public final ActivityMyVisitorsListBinding m٦٤٥٠() {
        return this.f٦٨٧٧.ओथऱछ(this, f٦٨٧٥[0]);
    }

    public final void m٦٤٥١(int i) {
        if (i == 0) {
            m٦٤٥٠().btnWhoVisits.setBackgroundResource(R.drawable.s1);
            Integer num = this.f٦٨٧٩;
            if (num != null) {
                m٦٤٥٠().btnWhoVisits.setTextColor(num.intValue());
            }
            m٦٤٥٠().btnMyVisit.setBackground((Drawable) null);
            Integer num2 = this.f٦٨٧٨;
            if (num2 != null) {
                m٦٤٥٠().btnMyVisit.setTextColor(num2.intValue());
            }
        } else {
            m٦٤٥٠().btnWhoVisits.setBackground((Drawable) null);
            Integer num3 = this.f٦٨٧٨;
            if (num3 != null) {
                m٦٤٥٠().btnWhoVisits.setTextColor(num3.intValue());
            }
            m٦٤٥٠().btnMyVisit.setBackgroundResource(R.drawable.s1);
            Integer num4 = this.f٦٨٧٩;
            if (num4 != null) {
                m٦٤٥٠().btnMyVisit.setTextColor(num4.intValue());
            }
        }
        m٦٤٥٠().viewPager.setCurrentItem(i, true);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}