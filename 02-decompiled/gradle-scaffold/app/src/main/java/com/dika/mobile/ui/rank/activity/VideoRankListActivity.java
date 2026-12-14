package com.dika.mobile.ui.rank.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.presenter.rankinglist.IRankingListView;
import com.dika.mobile.presenter.rankinglist.RankingListPresenter;
import com.dika.mobile.ui.widget.magicindicator.MagicIndicator;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ॺटॸऎ;
import p٠١٦.C٢٤٣١;
import p٠٦٤.C٢٧٣٧;
import p٠٦٤.C٢٧٤٢;
import p١٥٦.C٣١٩٦;
import p٢٧٥.InterfaceC٣٨٢٦;
import p٣٣١.C٤٢١١;
import आॵडड़.षग़य़ख;
import ॹचनऌ.ॺलऎऑ;

@CreatePresenter(RankingListPresenter.class)
@Metadata
public final class VideoRankListActivity extends AbstractViewOnClickListenerC١٤٤٣ implements IRankingListView, InterfaceC٣٨٢٦ {

    public static final /* synthetic */ int f٦٩٣١ = 0;

    public final Object f٦٩٣٢;

    public final Object f٦٩٣٣;

    public AppToolBar f٦٩٣٤;

    public ॺलऎऑ f٦٩٣٥;

    public long f٦٩٣٦;

    public MagicIndicator f٦٩٣٧;

    public VideoRankListActivity() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f٦٩٣٢ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٢٧٤٢(16));
        this.f٦٩٣٣ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٢٧٣٧(this, 6));
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final boolean blackStatusBar() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.bx);
        Intent intent = getIntent();
        this.f٦٩٣٦ = intent != null ? intent.getLongExtra("queryUid", 0L) : 0L;
        C٤٢١١ r6 = new C٤٢١١(this);
        ?? r1 = this.f٦٩٣٢;
        C٢٤٣١ r0 = new C٢٤٣١((List) r1.getValue(), 3);
        r0.f٩٤٨٧ = this;
        r6.setAdapter(r0);
        r6.setAdjustMode(true);
        MagicIndicator magicIndicatorFindViewById = findViewById(R.id.a6h);
        magicIndicatorFindViewById.setNavigator(r6);
        this.f٦٩٣٧ = magicIndicatorFindViewById;
        ॺलऎऑ r2 = findViewById(R.id.viewpager);
        r2.setAdapter(new C٣١٩٦(getSupportFragmentManager(), (List) this.f٦٩٣٣.getValue()));
        r2.setOffscreenPageLimit(((List) r1.getValue()).size());
        this.f٦٩٣٥ = r2;
        LinearLayout titleContainer = r6.getTitleContainer();
        if (titleContainer != null) {
            titleContainer.setShowDividers(2);
        }
        नखऴॴ.ईॽॺड(this.f٦٩٣٧, this.f٦٩٣٥);
        AppToolBar appToolBarFindViewById = findViewById(R.id.toolbar);
        this.f٦٩٣٤ = appToolBarFindViewById;
        back(appToolBarFindViewById);
        AppToolBar appToolBar = this.f٦٩٣٤;
        if (appToolBar != null) {
            appToolBar.post(new षग़य़ख(this, 19));
        }
    }

    @Override // p٢٧٥.InterfaceC٣٨٢٦
    public final void mo١٠٩٤١(int i) {
        ॺलऎऑ r0 = this.f٦٩٣٥;
        if (r0 != null) {
            r0.setCurrentItem(i);
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}