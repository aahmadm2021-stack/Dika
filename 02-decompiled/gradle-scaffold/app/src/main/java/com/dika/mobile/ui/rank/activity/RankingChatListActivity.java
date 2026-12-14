package com.dika.mobile.ui.rank.activity;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.bumptech.glide.AbstractC١٤٣٤;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.presenter.rankinglist.IRankingListView;
import com.dika.mobile.presenter.rankinglist.RankingListPresenter;
import com.dika.mobile.ui.rank.activity.RankingChatListActivity;
import com.dika.mobile.ui.rank.fragment.RankingChatListFragment;
import com.tongdaxing.erban.databinding.ActivityRankingChatListBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.ranges.IntRange;
import kotlin.reflect.ऴइवम;
import kotlin.text.StringsKt;
import p١٢٧.C٣٠٨٩;
import p١٢٧.C٣٠٩٠;
import p١٥٦.C٣١٩٦;
import p٢٨٤.AbstractC٣٨٦٨;
import णडहऐ.ओथऱछ;
import ॶॹय़ढ़.अधबह;

@CreatePresenter(RankingListPresenter.class)
@Metadata
public final class RankingChatListActivity extends AbstractViewOnClickListenerC١٤٤٣ implements IRankingListView {

    public static final /* synthetic */ ऴइवम[] f٦٩٢٨;

    public static final ओथऱछ f٦٩٢٩;

    public final com.hi.dhl.binding.databind.ओथऱछ f٦٩٣٠ = new com.hi.dhl.binding.databind.ओथऱछ(this, R.layout.b_);

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(RankingChatListActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityRankingChatListBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٦٩٢٨ = new ऴइवम[]{propertyReference1Impl};
        f٦٩٢٩ = new ओथऱछ(26);
    }

    public static ArrayList m٦٤٧١(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (true) {
            int i = StringsKt.पखऊय(str, str2, length, false, 4);
            if (i == -1) {
                return arrayList;
            }
            arrayList.add(अधबह.रझॵऋ(i, str2.length() + i));
            length = i + str2.length();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) throws IllegalStateException {
        super.onCreate(bundle);
        back(m٦٤٧٣().toolbar);
        ArrayList arrayList = new ArrayList();
        RankingChatListFragment.f٦٩٤٣.getClass();
        झढ़घॡ.ओथऱछ rankingChatListFragment = new RankingChatListFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putInt("bundle_type", 2);
        rankingChatListFragment.setArguments(bundle2);
        arrayList.add(rankingChatListFragment);
        झढ़घॡ.ओथऱछ rankingChatListFragment2 = new RankingChatListFragment();
        Bundle bundle3 = new Bundle();
        bundle3.putInt("bundle_type", 1);
        rankingChatListFragment2.setArguments(bundle3);
        arrayList.add(rankingChatListFragment2);
        m٦٤٧٣().viewPager.setAdapter(new C٣١٩٦(getSupportFragmentManager(), arrayList));
        m٦٤٧٣().viewPager.setOffscreenPageLimit(2);
        final int i = 0;
        m٦٤٧٣().viewPager.addOnPageChangeListener(new C٣٠٨٩(this, i));
        m٦٤٧٣().topRankingBt.setOnClickListener(new View.OnClickListener(this) { // from class: टचआॸ.ओथऱछ

            public final /* synthetic */ RankingChatListActivity f١١٦٤٦;

            {
                this.f١١٦٤٦ = this;
            }

            public final void onClick(View view) {
                RankingChatListActivity rankingChatListActivity = this.f١١٦٤٦;
                switch (i) {
                    case 0:
                        ओथऱछ r0 = RankingChatListActivity.f٦٩٢٩;
                        rankingChatListActivity.m٦٤٧٢(0);
                        break;
                    default:
                        ओथऱछ r1 = RankingChatListActivity.f٦٩٢٩;
                        rankingChatListActivity.m٦٤٧٢(1);
                        break;
                }
            }
        });
        final int i2 = 1;
        m٦٤٧٣().charmRankingBt.setOnClickListener(new View.OnClickListener(this) { // from class: टचआॸ.ओथऱछ

            public final /* synthetic */ RankingChatListActivity f١١٦٤٦;

            {
                this.f١١٦٤٦ = this;
            }

            public final void onClick(View view) {
                RankingChatListActivity rankingChatListActivity = this.f١١٦٤٦;
                switch (i2) {
                    case 0:
                        ओथऱछ r0 = RankingChatListActivity.f٦٩٢٩;
                        rankingChatListActivity.m٦٤٧٢(0);
                        break;
                    default:
                        ओथऱछ r1 = RankingChatListActivity.f٦٩٢٩;
                        rankingChatListActivity.m٦٤٧٢(1);
                        break;
                }
            }
        });
        m٦٤٧٢(0);
        String string = getString(R.string.rank_chat_hint);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string);
        Drawable drawable = AbstractC١٤٣٤.m٣٩٣٩(m٦٤٧٣().tvHint.getContext(), R.mipmap.kg);
        Drawable drawable2 = AbstractC١٤٣٤.m٣٩٣٩(m٦٤٧٣().tvHint.getContext(), R.mipmap.a68);
        int i3 = AbstractC١٢٩٥.m٣٥١١(12.0f);
        for (IntRange intRange : m٦٤٧١(string, "金币")) {
            if (drawable != null) {
                drawable.setBounds(0, 0, i3, i3);
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                spannableString.setSpan(new C٣٠٩٠(drawable), ((kotlin.ranges.ओथऱछ) intRange).रझॵऋ, ((kotlin.ranges.ओथऱछ) intRange).ॿशऔठ + 1, 17);
            }
        }
        ArrayList arrayList2 = m٦٤٧١(string, "爱心");
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            IntRange intRange2 = (IntRange) obj;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, i3, i3);
                Intrinsics.checkNotNullParameter(drawable2, "drawable");
                spannableString.setSpan(new C٣٠٩٠(drawable2), ((kotlin.ranges.ओथऱछ) intRange2).रझॵऋ, ((kotlin.ranges.ओथऱछ) intRange2).ॿशऔठ + 1, 17);
            }
        }
        m٦٤٧٣().tvHint.setText(spannableString);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        m٦٤٧٣().viewPager.clearOnPageChangeListeners();
        super.onDestroy();
    }

    public final void m٦٤٧٢(int i) {
        boolean z = i == 0;
        m٦٤٧٣().topRankingBt.setBackgroundResource(z ? R.drawable.e3 : R.drawable.e2);
        m٦٤٧٣().charmRankingBt.setBackgroundResource(z ? R.drawable.e2 : R.drawable.e3);
        AppCompatTextView appCompatTextView = m٦٤٧٣().charmRankingBt;
        int i2 = R.color.tv_theme_black;
        appCompatTextView.setTextColor(AbstractC٣٨٦٨.getColor(this, z ? R.color.a9t : R.color.a8u));
        AppCompatTextView appCompatTextView2 = m٦٤٧٣().topRankingBt;
        if (!z) {
            i2 = R.color.a9t;
        }
        appCompatTextView2.setTextColor(AbstractC٣٨٦٨.getColor(this, i2));
        m٦٤٧٣().viewPager.setCurrentItem(i, true);
    }

    public final ActivityRankingChatListBinding m٦٤٧٣() {
        return this.f٦٩٣٠.ओथऱछ(this, f٦٩٢٨[0]);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}