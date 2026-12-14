package com.dika.mobile.ui.search;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.presenter.home.IRoomSearchView;
import com.dika.mobile.presenter.home.SearchRoomPresenter;
import com.dika.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.dika.mobile.ui.me.user.activity.C١٦٦٨;
import com.hi.dhl.binding.databind.ओथऱछ;
import com.tongdaxing.erban.databinding.ActivitySearchRoomBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import kotlin.ॺटॸऎ;
import org.slf4j.helpers.ञड़ख़ॡ;
import p٠٤٩.C٢٦٧٧;
import p١٥٢.AbstractC٣١٩٠;
import p١٥٥.C٣١٩٣;
import p١٩٦.C٣٤١٨;
import p٢١٧.C٣٥٢٧;
import p٢٣٦.C٣٦٣٤;
import p٢٣٦.C٣٦٣٦;

@CreatePresenter(SearchRoomPresenter.class)
@Metadata
public final class SearchActivity extends AbstractViewOnClickListenerC١٤٤٣ implements IRoomSearchView {

    public static final /* synthetic */ ऴइवम[] f٦٩٥٦;

    public static final C٣٥٢٧ f٦٩٥٧;

    public String f٦٩٥٨;

    public final Object f٦٩٥٩;

    public final Object f٦٩٦٠;

    public final ओथऱछ f٦٩٦١;

    public final Object f٦٩٦٢;

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(SearchActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivitySearchRoomBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٦٩٥٦ = new ऴइवम[]{propertyReference1Impl};
        f٦٩٥٧ = new C٣٥٢٧();
    }

    public SearchActivity() {
        C٣١٩٣ r0 = new C٣١٩٣(29);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f٦٩٥٩ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, r0);
        this.f٦٩٦٢ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٣٦٣٦(0));
        this.f٦٩٦٠ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٣٦٣٦(1));
        this.f٦٩٦١ = new ओथऱछ(this, R.layout.bk);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RecyclerView recyclerView = m٦٤٩٢().recyclerView;
        recyclerView.setLayoutManager(new NoBugLinearLayoutManager(this, 1));
        ?? r0 = this.f٦٩٦٠;
        recyclerView.setAdapter((SearchAdapter) r0.getValue());
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemAnimator(null);
        ॺलऎऑ.दॾउऑ(m٦٤٩٢().ivBack, new C٣٦٣٤(this, 0));
        ॺलऎऑ.दॾउऑ(m٦٤٩٢().ivSearchClearHistory, new C٣٦٣٤(this, 1));
        ॺलऎऑ.दॾउऑ(m٦٤٩٢().tvCancel, new C٣٦٣٤(this, 2));
        ((SearchAdapter) r0.getValue()).f٦٩٦٣ = new C٣٤١٨(this, 12);
        m٦٤٩١();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.presenter.home.IRoomSearchView
    public final void onSearchRoomListResult(List list) throws IllegalStateException, IllegalArgumentException {
        ?? r0 = this.f٦٩٦٠;
        if (list != null && !list.isEmpty()) {
            hideStatus();
            ((SearchAdapter) r0.getValue()).setNewData(list);
            return;
        }
        ((SearchAdapter) r0.getValue()).setNewData(null);
        if (NetworkUtils.isNetworkAvailable(this)) {
            showNoData(getString(R.string.search_no_data));
        } else {
            showNetworkErr();
        }
    }

    public final void m٦٤٩١() {
        m٦٤٩٤().clear();
        String[] strArrKey_names = m٦٤٩٣().key_names();
        ArrayList arrayList = new ArrayList(strArrKey_names.length);
        for (String str : strArrKey_names) {
            if (str != null && str.length() != 0) {
                m٦٤٩٤().add(str);
            }
            arrayList.add(Unit.ओथऱछ);
        }
        if (m٦٤٩٤().size() <= 0) {
            m٦٤٩٢().groupSearchHistory.setVisibility(8);
            return;
        }
        List list = m٦٤٩٤();
        Intrinsics.checkNotNullParameter(list, "<this>");
        Collections.reverse(list);
        m٦٤٩٢().groupSearchHistory.setVisibility(0);
        C١٦٦٨ r1 = new C١٦٦٨(this, m٦٤٩٤());
        if (ञड़ख़ॡ.अरचॶ(this)) {
            m٦٤٩٢().flowSearch.setGravity(1);
        }
        m٦٤٩٢().flowSearch.setAdapter(r1);
        m٦٤٩٢().flowSearch.setOnTagClickListener(new C٢٦٧٧(this));
    }

    public final ActivitySearchRoomBinding m٦٤٩٢() {
        return this.f٦٩٦١.ओथऱछ(this, f٦٩٥٦[0]);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final Json m٦٤٩٣() {
        return (Json) this.f٦٩٥٩.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final List m٦٤٩٤() {
        return (List) this.f٦٩٦٢.getValue();
    }

    public final void m٦٤٩٥() {
        String str = AbstractC٣١٩٠.m٩٨٠٤(m٦٤٩٢().searchEdit);
        if (str.length() == 0 || str.equals(this.f٦٩٥٨)) {
            return;
        }
        hideIME();
        showLoading(0, 0);
        this.f٦٩٥٨ = str;
        ((SearchRoomPresenter) getMvpPresenter()).roomSearch(str);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}