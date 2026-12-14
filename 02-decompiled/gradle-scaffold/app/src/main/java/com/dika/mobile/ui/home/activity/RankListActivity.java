package com.dika.mobile.ui.home.activity;

import android.animation.ObjectAnimator;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.AbstractC٠٦٠٧;
import androidx.recyclerview.widget.AbstractC٠٨٥٩;
import androidx.recyclerview.widget.C٠٨١٥;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.model.C١٠٥٨;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.presenter.rank.RankListPresenter;
import com.dika.mobile.presenter.rankinglist.IRankingListView;
import com.dika.mobile.ui.home.activity.RankListActivity;
import com.dika.mobile.ui.home.adpater.RankContributeAreaAdapter;
import com.dika.mobile.ui.web.activity.CommonWebViewActivity;
import com.tongdaxing.erban.databinding.ActivityRankContributeListBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.rank.RankRegionInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.constant.Constants;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ओठउख;
import kotlin.collections.फ़घझओ;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import org.slf4j.helpers.ञड़ख़ॡ;
import p٠١٥.AbstractC٢٤٢٧;
import p٠٣٧.C٢٦٤٠;
import p١٣٩.C٣١٥١;
import p١٧٤.AbstractC٣٢٩٧;
import p١٧٨.C٣٣١٢;
import p٢٣٦.C٣٦٣٦;
import p٢٥٠.C٣٧٢٤;
import p٢٧٥.C٣٨٢٤;
import p٢٧٥.InterfaceC٣٨٢٦;
import p٣٣١.C٤٢١١;
import ऊवॺङ.षग़य़ख;
import ॶऄॡढ.ईॽॺड;
import ॹचनऌ.ॺलऎऑ;

@CreatePresenter(RankListPresenter.class)
@Metadata
public final class RankListActivity extends AbstractViewOnClickListenerC١٤٤٣ implements IRankingListView, InterfaceC٣٨٢٦ {

    public static final /* synthetic */ int f٦٢٩٤ = 0;

    public final Object f٦٢٩٥;

    public final Object f٦٢٩٦;

    public final Object f٦٢٩٧;

    public ActivityRankContributeListBinding f٦٢٩٨;

    public RankRegionInfo f٦٢٩٩;

    public ArrayList f٦٣٠٠;

    public int f٦٣٠١;

    public RankListActivity() {
        final int i = 0;
        Function0 function0 = new Function0(this) { // from class: ॶधऴऔ.षग़य़ख

            public final /* synthetic */ RankListActivity f١٤٠٤٣;

            {
                this.f١٤٠٤٣ = this;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kotlin.ॿशऔठ] */
            public final Object invoke() {
                int i2 = 0;
                RankListActivity rankListActivity = this.f١٤٠٤٣;
                int i3 = 1;
                switch (i) {
                    case 0:
                        int i4 = RankListActivity.f٦٢٩٤;
                        षग़य़ख r4 = new षग़य़ख(rankListActivity);
                        r4.ळउॷठ = null;
                        r4.ॺटॸऎ = R.layout.e5;
                        r4.अधबह = true;
                        r4.ञड़ख़ॡ();
                        RecyclerView recyclerView = r4.इॡॵग(R.id.atc);
                        recyclerView.setLayoutManager(new LinearLayoutManager());
                        AbstractC٠٨٥٩ itemAnimator = recyclerView.getItemAnimator();
                        C٠٨١٥ r0 = itemAnimator instanceof C٠٨١٥ ? (C٠٨١٥) itemAnimator : null;
                        if (r0 != null) {
                            r0.f٢٠٧٣ = false;
                        }
                        recyclerView.setAdapter((RankContributeAreaAdapter) rankListActivity.f٦٢٩٧.getValue());
                        recyclerView.setHasFixedSize(true);
                        r4.ङछॿश = new C٣٧٢٤(rankListActivity, i3);
                        return r4;
                    default:
                        int i5 = RankListActivity.f٦٢٩٤;
                        List list = Constants.rankAreaList;
                        if (list != null) {
                            ArrayList arrayList = new ArrayList(फ़घझओ.ॺटॸऎ(list, 10));
                            for (Object obj : list) {
                                int i6 = i2 + 1;
                                if (i2 < 0) {
                                    ओठउख.ळउॷठ();
                                    throw null;
                                }
                                RankRegionInfo rankRegionInfo = (RankRegionInfo) obj;
                                RankRegionInfo rankRegionInfo2 = rankListActivity.f٦٢٩٩;
                                if (rankRegionInfo2 != null && rankRegionInfo.getRankRegion() == rankRegionInfo2.getRankRegion()) {
                                    rankListActivity.f٦٣٠١ = i2;
                                }
                                arrayList.add(Unit.ओथऱछ);
                                i2 = i6;
                            }
                        }
                        List list2 = Constants.rankAreaList;
                        Intrinsics.checkNotNullExpressionValue(list2, "rankAreaList");
                        int i7 = rankListActivity.f٦٣٠١;
                        Intrinsics.checkNotNullParameter(list2, "data");
                        RankContributeAreaAdapter rankContributeAreaAdapter = new RankContributeAreaAdapter(R.layout.e4, list2);
                        rankContributeAreaAdapter.f٦٣٠٢ = i7;
                        rankContributeAreaAdapter.setOnItemClickListener(new ईॽॺड(rankListActivity, 1));
                        return rankContributeAreaAdapter;
                }
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f٦٢٩٦ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, function0);
        final int i2 = 1;
        this.f٦٢٩٧ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new Function0(this) { // from class: ॶधऴऔ.षग़य़ख

            public final /* synthetic */ RankListActivity f١٤٠٤٣;

            {
                this.f١٤٠٤٣ = this;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kotlin.ॿशऔठ] */
            public final Object invoke() {
                int i3 = 0;
                RankListActivity rankListActivity = this.f١٤٠٤٣;
                int i4 = 1;
                switch (i2) {
                    case 0:
                        int i5 = RankListActivity.f٦٢٩٤;
                        षग़य़ख r4 = new षग़य़ख(rankListActivity);
                        r4.ळउॷठ = null;
                        r4.ॺटॸऎ = R.layout.e5;
                        r4.अधबह = true;
                        r4.ञड़ख़ॡ();
                        RecyclerView recyclerView = r4.इॡॵग(R.id.atc);
                        recyclerView.setLayoutManager(new LinearLayoutManager());
                        AbstractC٠٨٥٩ itemAnimator = recyclerView.getItemAnimator();
                        C٠٨١٥ r0 = itemAnimator instanceof C٠٨١٥ ? (C٠٨١٥) itemAnimator : null;
                        if (r0 != null) {
                            r0.f٢٠٧٣ = false;
                        }
                        recyclerView.setAdapter((RankContributeAreaAdapter) rankListActivity.f٦٢٩٧.getValue());
                        recyclerView.setHasFixedSize(true);
                        r4.ङछॿश = new C٣٧٢٤(rankListActivity, i4);
                        return r4;
                    default:
                        int i6 = RankListActivity.f٦٢٩٤;
                        List list = Constants.rankAreaList;
                        if (list != null) {
                            ArrayList arrayList = new ArrayList(फ़घझओ.ॺटॸऎ(list, 10));
                            for (Object obj : list) {
                                int i7 = i3 + 1;
                                if (i3 < 0) {
                                    ओठउख.ळउॷठ();
                                    throw null;
                                }
                                RankRegionInfo rankRegionInfo = (RankRegionInfo) obj;
                                RankRegionInfo rankRegionInfo2 = rankListActivity.f٦٢٩٩;
                                if (rankRegionInfo2 != null && rankRegionInfo.getRankRegion() == rankRegionInfo2.getRankRegion()) {
                                    rankListActivity.f٦٣٠١ = i3;
                                }
                                arrayList.add(Unit.ओथऱछ);
                                i3 = i7;
                            }
                        }
                        List list2 = Constants.rankAreaList;
                        Intrinsics.checkNotNullExpressionValue(list2, "rankAreaList");
                        int i8 = rankListActivity.f٦٣٠١;
                        Intrinsics.checkNotNullParameter(list2, "data");
                        RankContributeAreaAdapter rankContributeAreaAdapter = new RankContributeAreaAdapter(R.layout.e4, list2);
                        rankContributeAreaAdapter.f٦٣٠٢ = i8;
                        rankContributeAreaAdapter.setOnItemClickListener(new ईॽॺड(rankListActivity, 1));
                        return rankContributeAreaAdapter;
                }
            }
        });
        this.f٦٢٩٥ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٣٦٣٦(21));
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final boolean blackStatusBar() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0172  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, kotlin.ॿशऔठ] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) throws IllegalStateException {
        super.onCreate(bundle);
        ActivityRankContributeListBinding activityRankContributeListBindingInflate = ActivityRankContributeListBinding.inflate(getLayoutInflater());
        this.f٦٢٩٨ = activityRankContributeListBindingInflate;
        setContentView(activityRankContributeListBindingInflate.getRoot());
        int i = 1;
        if (!AbstractC٣٢٩٧.f١٢٣٤٧) {
            AbstractC٣٢٩٧.f١٢٣٤٧ = true;
            AbstractC٣٢٩٧.f١٢٣٤٨.post(AbstractC٣٢٩٧.f١٢٣٤٩);
        }
        try {
            RankRegionInfo rankRegionInfo = (RankRegionInfo) JsonParser.fromJson((String) C١٠٥٨.m٣٠٥٤("", "last_click_rank_area"), RankRegionInfo.class);
            this.f٦٢٩٩ = rankRegionInfo;
            if (rankRegionInfo != null) {
                ActivityRankContributeListBinding activityRankContributeListBinding = this.f٦٢٩٨;
                if (activityRankContributeListBinding == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                activityRankContributeListBinding.tvAreaName.setText(rankRegionInfo.getDisplayName(this));
            }
        } catch (Exception unused) {
        }
        if (this.f٦٢٩٩ == null) {
            this.f٦٢٩٩ = new RankRegionInfo(-1, (String) null, R.string.global, 2, (DefaultConstructorMarker) null);
        }
        ActivityRankContributeListBinding activityRankContributeListBinding2 = this.f٦٢٩٨;
        if (activityRankContributeListBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i2 = 0;
        activityRankContributeListBinding2.tvAreaName.setOnClickListener(new View.OnClickListener(this) { // from class: ॶधऴऔ.ओथऱछ

            public final /* synthetic */ RankListActivity f١٤٠٤١;

            {
                this.f١٤٠٤١ = this;
            }

            public final void onClick(View view) {
                RankListActivity rankListActivity = this.f١٤٠٤١;
                switch (i2) {
                    case 0:
                        int i3 = RankListActivity.f٦٢٩٤;
                        rankListActivity.m٥٨٩٥();
                        break;
                    case 1:
                        int i4 = RankListActivity.f٦٢٩٤;
                        rankListActivity.m٥٨٩٥();
                        break;
                    case 2:
                        int i5 = RankListActivity.f٦٢٩٤;
                        FirebaseStatisticManager.onFirebaseEvent("click_reward");
                        int i6 = CommonWebViewActivity.f٦٩٧٤;
                        AbstractC٢٤٢٧.m٨٢٤٢(rankListActivity, BaseUrl.getRankListRuleUrl());
                        break;
                    default:
                        int i7 = RankListActivity.f٦٢٩٤;
                        rankListActivity.finish();
                        break;
                }
            }
        });
        ActivityRankContributeListBinding activityRankContributeListBinding3 = this.f٦٢٩٨;
        if (activityRankContributeListBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i3 = 1;
        activityRankContributeListBinding3.ivFlip.setOnClickListener(new View.OnClickListener(this) { // from class: ॶधऴऔ.ओथऱछ

            public final /* synthetic */ RankListActivity f١٤٠٤١;

            {
                this.f١٤٠٤١ = this;
            }

            public final void onClick(View view) {
                RankListActivity rankListActivity = this.f١٤٠٤١;
                switch (i3) {
                    case 0:
                        int i4 = RankListActivity.f٦٢٩٤;
                        rankListActivity.m٥٨٩٥();
                        break;
                    case 1:
                        int i5 = RankListActivity.f٦٢٩٤;
                        rankListActivity.m٥٨٩٥();
                        break;
                    case 2:
                        int i6 = RankListActivity.f٦٢٩٤;
                        FirebaseStatisticManager.onFirebaseEvent("click_reward");
                        int i7 = CommonWebViewActivity.f٦٩٧٤;
                        AbstractC٢٤٢٧.m٨٢٤٢(rankListActivity, BaseUrl.getRankListRuleUrl());
                        break;
                    default:
                        int i8 = RankListActivity.f٦٢٩٤;
                        rankListActivity.finish();
                        break;
                }
            }
        });
        ActivityRankContributeListBinding activityRankContributeListBinding4 = this.f٦٢٩٨;
        if (activityRankContributeListBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i4 = 2;
        activityRankContributeListBinding4.ivReward.setOnClickListener(new View.OnClickListener(this) { // from class: ॶधऴऔ.ओथऱछ

            public final /* synthetic */ RankListActivity f١٤٠٤١;

            {
                this.f١٤٠٤١ = this;
            }

            public final void onClick(View view) {
                RankListActivity rankListActivity = this.f١٤٠٤١;
                switch (i4) {
                    case 0:
                        int i5 = RankListActivity.f٦٢٩٤;
                        rankListActivity.m٥٨٩٥();
                        break;
                    case 1:
                        int i6 = RankListActivity.f٦٢٩٤;
                        rankListActivity.m٥٨٩٥();
                        break;
                    case 2:
                        int i7 = RankListActivity.f٦٢٩٤;
                        FirebaseStatisticManager.onFirebaseEvent("click_reward");
                        int i8 = CommonWebViewActivity.f٦٩٧٤;
                        AbstractC٢٤٢٧.m٨٢٤٢(rankListActivity, BaseUrl.getRankListRuleUrl());
                        break;
                    default:
                        int i9 = RankListActivity.f٦٢٩٤;
                        rankListActivity.finish();
                        break;
                }
            }
        });
        ActivityRankContributeListBinding activityRankContributeListBinding5 = this.f٦٢٩٨;
        if (activityRankContributeListBinding5 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i5 = 3;
        activityRankContributeListBinding5.imageBack.setOnClickListener(new View.OnClickListener(this) { // from class: ॶधऴऔ.ओथऱछ

            public final /* synthetic */ RankListActivity f١٤٠٤١;

            {
                this.f١٤٠٤١ = this;
            }

            public final void onClick(View view) {
                RankListActivity rankListActivity = this.f١٤٠٤١;
                switch (i5) {
                    case 0:
                        int i6 = RankListActivity.f٦٢٩٤;
                        rankListActivity.m٥٨٩٥();
                        break;
                    case 1:
                        int i7 = RankListActivity.f٦٢٩٤;
                        rankListActivity.m٥٨٩٥();
                        break;
                    case 2:
                        int i8 = RankListActivity.f٦٢٩٤;
                        FirebaseStatisticManager.onFirebaseEvent("click_reward");
                        int i9 = CommonWebViewActivity.f٦٩٧٤;
                        AbstractC٢٤٢٧.m٨٢٤٢(rankListActivity, BaseUrl.getRankListRuleUrl());
                        break;
                    default:
                        int i10 = RankListActivity.f٦٢٩٤;
                        rankListActivity.finish();
                        break;
                }
            }
        });
        ?? r3 = this.f٦٢٩٥;
        C٣٨٢٤ r2 = new C٣٨٢٤((List) r3.getValue(), 0);
        r2.f١٣٦٦٦ = this;
        r2.f١٣٦٦٤ = R.color.a_2;
        r2.f١٣٦٦٩ = Typeface.DEFAULT_BOLD;
        r2.f١٣٦٧٠ = R.color.white;
        r2.f١٣٦٦٥ = R.color.white;
        r2.f١٣٦٧٤ = 22.0f;
        r2.f١٣٦٧٣ = 1.0f;
        r2.f١٣٦٧٥ = 16.0f;
        r2.f١٣٦٧١ = 2.0f;
        r2.f١٣٦٦٧ = 16;
        C٤٢١١ r4 = new C٤٢١١(this);
        r4.setAdapter(r2);
        ActivityRankContributeListBinding activityRankContributeListBinding6 = this.f٦٢٩٨;
        if (activityRankContributeListBinding6 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityRankContributeListBinding6.magicIndicator.setNavigator(r4);
        ActivityRankContributeListBinding activityRankContributeListBinding7 = this.f٦٢٩٨;
        if (activityRankContributeListBinding7 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        ॺलऎऑ r13 = activityRankContributeListBinding7.viewPager;
        r13.addOnPageChangeListener(new C٢٦٤٠(this, 4));
        AbstractC٠٦٠٧ supportFragmentManager = getSupportFragmentManager();
        ArrayList arrayList = this.f٦٣٠٠;
        if (arrayList == null || arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(3);
            C٣١٥١ r9 = new C٣١٥١();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("BUNDLE_RANK_TYPE", 2);
            r9.setArguments(bundle2);
            arrayList2.add(r9);
            C٣١٥١ r10 = new C٣١٥١();
            Bundle bundle3 = new Bundle();
            bundle3.putInt("BUNDLE_RANK_TYPE", 1);
            r10.setArguments(bundle3);
            arrayList2.add(r10);
            C٣١٥١ r11 = new C٣١٥١();
            Bundle bundle4 = new Bundle();
            bundle4.putInt("BUNDLE_RANK_TYPE", 12);
            r11.setArguments(bundle4);
            arrayList2.add(r11);
            this.f٦٣٠٠ = arrayList2;
        }
        ArrayList arrayList3 = this.f٦٣٠٠;
        Intrinsics.ञड़ख़ॡ(arrayList3);
        r13.setAdapter(new C٣٣١٢(supportFragmentManager, arrayList3, 0));
        r13.setOffscreenPageLimit(((List) r3.getValue()).size());
        int intExtra = getIntent().getIntExtra("type", 0);
        if (intExtra != 1) {
            if (intExtra == 2) {
                i = 0;
            } else if (intExtra == 5) {
                i = 3;
            } else if (intExtra != 12) {
                i = 0;
            } else {
                i = 2;
            }
        }
        r13.setCurrentItem(i);
        m٥٨٩٢();
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        ArrayList arrayList = AbstractC٣٢٩٧.f١٢٣٤٦;
        AbstractC٣٢٩٧.f١٢٣٤٧ = false;
        AbstractC٣٢٩٧.f١٢٣٤٨.removeCallbacks(AbstractC٣٢٩٧.f١٢٣٤٩);
        AbstractC٣٢٩٧.f١٢٣٤٦.clear();
        super.onDestroy();
    }

    @Override // com.dika.mobile.presenter.rankinglist.IRankingListView
    public final void onGetRankAreaListResult() {
        m٥٨٩٧();
    }

    public final void m٥٨٩٢() {
        String str;
        int i = m٥٨٩٤();
        if (i == 1) {
            str = "click_charm";
        } else if (i == 2) {
            str = "click_wealth";
        } else if (i == 4) {
            str = "click_agency";
        } else if (i != 5) {
            str = i != 12 ? "" : "click_room";
        } else {
            str = "click_game";
        }
        if (str.length() == 0) {
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent(str);
    }

    public final void m٥٨٩٣(boolean z) {
        ActivityRankContributeListBinding activityRankContributeListBinding = this.f٦٢٩٨;
        if (activityRankContributeListBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(activityRankContributeListBinding.ivFlip, "rotation", new float[]{z ? 0.0f : 180.0f, z ? 180.0f : 0.0f});
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.start();
    }

    public final int m٥٨٩٤() {
        ActivityRankContributeListBinding activityRankContributeListBinding = this.f٦٢٩٨;
        if (activityRankContributeListBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        int currentItem = activityRankContributeListBinding.viewPager.getCurrentItem();
        if (currentItem == 0) {
            return 2;
        }
        if (currentItem != 1) {
            return currentItem != 2 ? 5 : 12;
        }
        return 1;
    }

    public final void m٥٨٩٥() {
        List list = Constants.rankAreaList;
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                m٥٨٩٧();
                return;
            }
        }
        getDialogManager().अधबह();
        ((RankListPresenter) getMvpPresenter()).getRankAreaList();
    }

    @Override // p٢٧٥.InterfaceC٣٨٢٦
    public final void mo١٠٩٤١(int i) {
        ActivityRankContributeListBinding activityRankContributeListBinding = this.f٦٢٩٨;
        if (activityRankContributeListBinding != null) {
            activityRankContributeListBinding.viewPager.setCurrentItem(i);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final void m٥٨٩٧() {
        m٥٨٩٣(true);
        षग़य़ख r1 = (षग़य़ख) this.f٦٢٩٦.getValue();
        ActivityRankContributeListBinding activityRankContributeListBinding = this.f٦٢٩٨;
        if (activityRankContributeListBinding != null) {
            r1.रझॵऋ(activityRankContributeListBinding.tvAreaName, 2, ञड़ख़ॡ.अरचॶ(this) ? 3 : 4, ञड़ख़ॡ.अरचॶ(this) ? -40 : 40, 20);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}