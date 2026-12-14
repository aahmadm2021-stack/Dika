package com.dika.mobile.ui.home.fragment.country;

import com.dika.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import androidx.work.impl.model.C١٠٥٨;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.presenter.home.HomePresenter;
import com.dika.mobile.presenter.home.IHomeView;
import com.dika.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.dika.mobile.ui.home.adpater.ContinentsDetailInfoAdapter;
import com.netease.nimlib.abtest.ईॽॺड;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p٠١٨.AbstractC٢٤٤٠;
import p٠٦٤.InterfaceC٢٧٣٥;
import णॵझऒ.षग़य़ख;

@CreatePresenter(HomePresenter.class)
@Metadata
public final class ContinentsDetailInfoFragment extends AbstractC١٤٥٠<ContinentsDetailInfoAdapter, IHomeView, HomePresenter> implements IHomeView, BaseQuickAdapter.OnItemClickListener {

    public static final /* synthetic */ ऴइवम[] f٦٣١٢;

    public static final षग़य़ख f٦٣١٣;

    public String f٦٣١٤;

    public final थछबॼ f٦٣١٥ = new थछबॼ();

    public ArrayList f٦٣١٦ = new ArrayList();

    public String f٦٣١٧;

    static {
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(ContinentsDetailInfoFragment.class, "_delegate", "get_delegate()Lcom/dika/mobile/ui/home/dialog/RoomContinentsListDialogDelegate;", 0);
        छऎएध.ओथऱछ.getClass();
        f٦٣١٢ = new ऴइवम[]{mutablePropertyReference1Impl};
        f٦٣١٣ = new षग़य़ख(23);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        this.f٦٣١٧ = (String) C١٠٥٨.m٣٠٥٤("", "last_click_home_country_" + this.f٦٣١٤);
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        ArrayList arrayList = this.f٦٣١٦;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f٦٣١٦ = null;
        super.onDestroyView();
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        ArrayList arrayList;
        ArrayList parcelableArrayList = bundle != null ? bundle.getParcelableArrayList("COUNTRY_LIST") : null;
        if (parcelableArrayList != null && (arrayList = this.f٦٣١٦) != null) {
            arrayList.addAll(parcelableArrayList);
        }
        this.f٦٣١٤ = bundle != null ? bundle.getString("CONTINENT_NAME") : null;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CountryInfo countryInfo;
        List<CountryInfo> data = ((ContinentsDetailInfoAdapter) this.f٤١٨٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (countryInfo = (CountryInfo) data.get(i)) == null) {
            return;
        }
        InterfaceC٢٧٣٥ r2 = (InterfaceC٢٧٣٥) this.f٦٣١٥.ओथऱछ(this, f٦٣١٢[0]);
        if (r2 != null) {
            r2.mo٨٩٧٤(countryInfo);
        }
        String str = ईॽॺड.रझॵऋ("last_click_home_country_", this.f٦٣١٤);
        String countryName = countryInfo.getCountryName();
        Intrinsics.checkNotNullExpressionValue(countryName, "getCountryName(...)");
        C١٠٥٨.m٣٠٧٠(str, countryName);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final boolean mo٦٤٨٤() {
        return false;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٥() {
        int i = AbstractC٢٤٤٠.m٨٣٣٩(this.mContext, 6.0f);
        this.f٤١٩٠.setPadding(i, 0, i, 0);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final boolean mo٦٤٠٦() {
        return false;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final AbstractC٠٧٦٨ mo٦٤٦٤() {
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new NoBugGridLayoutManager(context, 3);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
        ((ContinentsDetailInfoAdapter) this.f٤١٨٨).setOnItemClickListener(this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٠٩() {
        Object obj;
        ArrayList arrayList = this.f٦٣١٦;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                if (((CountryInfo) obj2).isHot()) {
                    arrayList2.add(obj2);
                }
            }
            if (arrayList2.size() < 2) {
                CountryInfo countryInfo = (CountryInfo) CollectionsKt.सग़मब(1, arrayList);
                if (countryInfo != null) {
                    countryInfo.setHot(true);
                }
                CountryInfo countryInfo2 = (CountryInfo) CollectionsKt.सग़मब(2, arrayList);
                if (countryInfo2 != null) {
                    countryInfo2.setHot(true);
                }
            }
            String str = this.f٦٣١٧;
            if (str != null && str.length() != 0) {
                int size2 = arrayList.size();
                int i2 = 0;
                do {
                    if (i2 >= size2) {
                        obj = null;
                        break;
                    } else {
                        obj = arrayList.get(i2);
                        i2++;
                    }
                } while (!Intrinsics.ओथऱछ(((CountryInfo) obj).getCountryName(), this.f٦٣١٧));
                CountryInfo countryInfo3 = (CountryInfo) obj;
                if (countryInfo3 != null) {
                    String countryIcon = countryInfo3.getCountryIcon();
                    CountryInfo countryInfo4 = countryIcon == null || countryIcon.length() == 0 ? null : countryInfo3;
                    if (countryInfo4 != null) {
                        arrayList.remove(countryInfo4);
                        arrayList.add(1, countryInfo4);
                    }
                }
            }
        }
        m٤٠١٣(this.f٦٣١٦);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        String str = this.f٦٣١٧;
        if (str == null) {
            str = "";
        }
        Intrinsics.checkNotNullParameter(str, "lastClickCountryName");
        return new ContinentsDetailInfoAdapter(R.layout.g_);
    }
}