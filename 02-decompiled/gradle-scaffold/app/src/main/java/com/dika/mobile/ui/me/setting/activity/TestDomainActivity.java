package com.dika.mobile.ui.me.setting.activity;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.AbstractC٠٨٥٩;
import androidx.recyclerview.widget.C٠٨١٥;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.dika.mobile.ui.me.setting.adapter.DomainAdapter;
import com.tongdaxing.erban.databinding.ActivityTestDomainBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.DomainInfo;
import com.tongdaxing.xchat_framework.EnvCache;
import com.tongdaxing.xchat_framework.im.ping.PingNativeManger;
import io.reactivex.disposables.षग़य़ख;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import p١٢١.C٣٠٧٠;
import p١٨٩.InterfaceC٣٣٨٧;
import p٢٣٦.C٣٦٣٦;
import p٢٦٠.ViewOnClickListenerC٣٧٦٧;

@CreatePresenter(MinePresenter.class)
@Metadata
public final class TestDomainActivity extends AbstractViewOnClickListenerC١٤٤٣ implements InterfaceC٣٣٨٧ {

    public static final /* synthetic */ int f٦٥٢١ = 0;

    public ActivityTestDomainBinding f٦٥٢٢;

    public षग़य़ख f٦٥٢٣;

    public final Object f٦٥٢٤ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٣٦٣٦(27));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityTestDomainBinding activityTestDomainBindingInflate = ActivityTestDomainBinding.inflate(getLayoutInflater());
        this.f٦٥٢٢ = activityTestDomainBindingInflate;
        setContentView(activityTestDomainBindingInflate.getRoot());
        ActivityTestDomainBinding activityTestDomainBinding = this.f٦٥٢٢;
        if (activityTestDomainBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        back(activityTestDomainBinding.toolbar);
        ActivityTestDomainBinding activityTestDomainBinding2 = this.f٦٥٢٢;
        if (activityTestDomainBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityTestDomainBinding2.btnRefresh.setOnClickListener(new ViewOnClickListenerC٣٧٦٧(this, 8));
        ActivityTestDomainBinding activityTestDomainBinding3 = this.f٦٥٢٢;
        if (activityTestDomainBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        RecyclerView recyclerView = activityTestDomainBinding3.list;
        AbstractC٠٨٥٩ itemAnimator = recyclerView.getItemAnimator();
        C٠٨١٥ r2 = itemAnimator instanceof C٠٨١٥ ? (C٠٨١٥) itemAnimator : null;
        if (r2 != null) {
            r2.f٢٠٧٣ = false;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter((DomainAdapter) this.f٦٥٢٤.getValue());
        ActivityTestDomainBinding activityTestDomainBinding4 = this.f٦٥٢٢;
        if (activityTestDomainBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        ॺलऎऑ.ढऒॶख़(activityTestDomainBinding4.loading);
        ActivityTestDomainBinding activityTestDomainBinding5 = this.f٦٥٢٢;
        if (activityTestDomainBinding5 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        ॺलऎऑ.ङछॿश(activityTestDomainBinding5.btnRefresh);
        m٦١٢٧();
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        षग़य़ख r0 = this.f٦٥٢٣;
        if (r0 != null) {
            if (r0.isDisposed()) {
                r0 = null;
            }
            if (r0 != null) {
                r0.dispose();
            }
        }
        this.f٦٥٢٣ = null;
        super.onDestroy();
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final void m٦١٢٧() {
        this.f٦٥٢٣ = PingNativeManger.getPingObservable(new C٣٠٧٠(this, 20));
        ArrayList arrayList = new ArrayList();
        DomainInfo domainInfo = new DomainInfo();
        domainInfo.setTitle(getString(R.string.test_network_title_api));
        domainInfo.setType(0);
        domainInfo.setLevelType(0);
        List<String> releaseApiDomain = EnvCache.readReleaseApiDomain();
        Intrinsics.checkNotNullExpressionValue(releaseApiDomain, "readReleaseApiDomain(...)");
        for (String str : releaseApiDomain) {
            DomainInfo domainInfo2 = new DomainInfo();
            domainInfo2.setDomainUrl(str);
            domainInfo2.setType(0);
            domainInfo2.setLevelType(1);
            domainInfo.addSubItem(domainInfo2);
        }
        arrayList.add(domainInfo);
        DomainInfo domainInfo3 = new DomainInfo();
        domainInfo3.setTitle(getString(R.string.test_network_title_im));
        domainInfo3.setType(1);
        domainInfo3.setLevelType(0);
        List<String> releaseIMDomain = EnvCache.readReleaseIMDomain();
        Intrinsics.checkNotNullExpressionValue(releaseIMDomain, "readReleaseIMDomain(...)");
        for (String str2 : releaseIMDomain) {
            DomainInfo domainInfo4 = new DomainInfo();
            domainInfo4.setDomainUrl(str2);
            domainInfo4.setType(1);
            domainInfo4.setLevelType(1);
            domainInfo3.addSubItem(domainInfo4);
        }
        arrayList.add(domainInfo3);
        DomainInfo domainInfo5 = new DomainInfo();
        domainInfo5.setTitle(getString(R.string.test_network_title_res));
        domainInfo5.setType(2);
        domainInfo5.setLevelType(0);
        List<String> releaseResDomain = EnvCache.readReleaseResDomain();
        Intrinsics.checkNotNullExpressionValue(releaseResDomain, "readReleaseResDomain(...)");
        for (String str3 : releaseResDomain) {
            DomainInfo domainInfo6 = new DomainInfo();
            domainInfo6.setDomainUrl(str3);
            domainInfo6.setType(2);
            domainInfo6.setLevelType(1);
            domainInfo5.addSubItem(domainInfo6);
        }
        arrayList.add(domainInfo5);
        ((DomainAdapter) this.f٦٥٢٤.getValue()).setNewData(arrayList);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}