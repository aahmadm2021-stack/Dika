package com.dika.mobile.ui.login.activity;

import android.content.Intent;
import android.view.View;
import android.widget.EditText;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.activity.AbstractC١٤٤٢;
import com.dika.mobile.presenter.login.ILoginMvpView;
import com.dika.mobile.presenter.login.LoginPresenter;
import com.dika.mobile.room.avroom.widget.room.C١٥٧٩;
import com.dika.mobile.ui.login.adapter.SelectCountryAdapter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p٠١٨.AbstractC٢٤٤٠;
import p٢٦٠.ViewOnClickListenerC٣٧٦٧;

@CreatePresenter(LoginPresenter.class)
@Metadata
public final class SelectCountryActivity extends AbstractC١٤٤٢ implements ILoginMvpView {

    public static final /* synthetic */ int f٦٣٨٠ = 0;

    public EditText f٦٣٨١;

    public List f٦٣٨٢;

    public static boolean m٥٩٩٢(String str, String str2) {
        if (str == null) {
            return false;
        }
        return StringsKt.इरउच(str, str2, true);
    }

    @Override // com.dika.mobile.presenter.login.ILoginMvpView
    public final void onGetCountryListResult(List list) throws IllegalStateException, IllegalArgumentException {
        this.f٦٣٨٢ = list;
        m٣٩٨٦(list);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CountryInfo countryInfo;
        List<CountryInfo> data = ((SelectCountryAdapter) this.f٤١٦٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (countryInfo = (CountryInfo) data.get(i)) == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("selectedCountry", countryInfo);
        setResult(-1, intent);
        finish();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onReloadData() {
        ((LoginPresenter) getMvpPresenter()).getCountryList();
    }

    public final void m٥٩٩٣() throws IllegalStateException, IllegalArgumentException {
        if (!AbstractC٢٤٤٠.m٨٣٤٨(this.f٦٣٨٢)) {
            m٣٩٨٦(this.f٦٣٨٢);
            return;
        }
        List<CountryInfo> countryInfo = DemoCache.readCountryInfo();
        this.f٦٣٨٢ = countryInfo;
        if (AbstractC٢٤٤٠.m٨٣٤٨(countryInfo)) {
            ((LoginPresenter) getMvpPresenter()).getCountryList();
        } else {
            m٣٩٨٦(this.f٦٣٨٢);
        }
    }

    public final void m٥٩٩٤(String str) {
        ArrayList arrayList;
        if (str == null || str.length() == 0) {
            m٣٩٨٦(this.f٦٣٨٢);
            return;
        }
        List list = this.f٦٣٨٢;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                CountryInfo countryInfo = (CountryInfo) obj;
                if (m٥٩٩٢(countryInfo.getCountryName(), str) || m٥٩٩٢(countryInfo.getCountryNameAr(), str) || m٥٩٩٢(countryInfo.getCountryNameCn(), str) || m٥٩٩٢(countryInfo.getCountryNameVi(), str) || m٥٩٩٢(countryInfo.getCountryNameIn(), str) || m٥٩٩٢(countryInfo.getCountryNameEs(), str) || m٥٩٩٢(countryInfo.getCountryNameTw(), str) || m٥٩٩٢(countryInfo.getCountryNamePt(), str) || m٥٩٩٢(countryInfo.getCountryNameTh(), str)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        m٣٩٨٦(arrayList);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final String mo٦٤٤٠() {
        String string = getString(R.string.please_select_country);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٥٩٩٦() throws IllegalStateException, IllegalArgumentException {
        FirebaseStatisticManager.onFirebaseEvent("access_countrypage");
        m٥٩٩٣();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٢() {
        EditText editTextFindViewById = findViewById(R.id.et_search);
        this.f٦٣٨١ = editTextFindViewById;
        if (editTextFindViewById == null) {
            Intrinsics.थछबॼ("etSearch");
            throw null;
        }
        editTextFindViewById.setOnEditorActionListener(new C١٥٧٩(this, 3));
        findViewById(R.id.jd).setOnClickListener(new ViewOnClickListenerC٣٧٦٧(this, 9));
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final int mo٦٤٤٣() {
        return R.layout.as;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٤() throws IllegalStateException, IllegalArgumentException {
        m٥٩٩٣();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٦() {
        ((SelectCountryAdapter) this.f٤١٦٨).setOnItemClickListener(this);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final BaseQuickAdapter mo٦٤٤٧() {
        return new SelectCountryAdapter();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final boolean mo٦١٠٧() {
        return false;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}