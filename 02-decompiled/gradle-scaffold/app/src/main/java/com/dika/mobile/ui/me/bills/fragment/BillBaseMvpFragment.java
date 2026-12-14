package com.dika.mobile.ui.me.bills.fragment;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.C٠٧٧١;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.room.avroom.fragment.video.C١٥٠٣;
import com.dika.mobile.ui.me.bills.adapter.BillFilterPopupItemAdapter;
import com.dika.mobile.ui.me.bills.adapter.BillRecordAdapter;
import com.dika.mobile.ui.me.wallet.presenter.ChargePresenter;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.bills.BillListInfo;
import com.tongdaxing.xchat_core.bean.bills.BillSubMenu;
import com.tongdaxing.xchat_core.constant.Dimens;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ॺटॸऎ;
import p٠١٨.AbstractC٢٤٤٠;
import p٠٦٤.C٢٧٣٧;
import p١٢١.C٣٠٧٠;
import p١٩٥.C٣٤١٣;
import p١٩٥.C٣٤١٦;
import p١٩٦.C٣٤١٨;
import p٢٤٥.InterfaceC٣٧٠٨;
import p٢٥٠.C٣٧٢٤;
import p٢٥٠.ViewOnClickListenerC٣٧٢٣;
import p٢٨٤.AbstractC٣٨٦٨;
import ऊवॺङ.षग़य़ख;
import ॺॵॶॴ.ओथऱछ;

@CreatePresenter(ChargePresenter.class)
@Metadata
public final class BillBaseMvpFragment extends AbstractC١٤٥٠<BillRecordAdapter, InterfaceC٣٧٠٨, ChargePresenter> implements ओथऱछ, InterfaceC٣٧٠٨ {

    public AppCompatImageView f٦٣٩٢;

    public boolean f٦٣٩٤;

    public BillSubMenu f٦٣٩٦;

    public AppCompatImageView f٦٣٩٧;

    public ArrayList f٦٣٩٩;

    public int f٦٤٠٠;

    public boolean f٦٤٠١;

    public षग़य़ख f٦٤٠٣;

    public long f٦٣٩٨ = System.currentTimeMillis();

    public final Object f٦٣٩٣ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٢٧٣٧(this, 20));

    public final HashMap f٦٣٩٥ = new HashMap();

    public final BillFilterPopupItemAdapter f٦٤٠٢ = new BillFilterPopupItemAdapter();

    /* JADX WARN: Multi-variable type inference failed */
    public static void m٦٠١٣(BillBaseMvpFragment billBaseMvpFragment) {
        billBaseMvpFragment.getClass();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ArrayList arrayList = billBaseMvpFragment.f٦٣٩٩;
        if (arrayList == null) {
            return;
        }
        objectRef.element = arrayList;
        if (billBaseMvpFragment.f٦٤٠٣ == null) {
            Dimens dimens = Dimens.INSTANCE;
            int height = billBaseMvpFragment.mView.findViewById(R.id.aw0).getHeight() - ((dimens.getDecorViewPaddingBottom() > 0 || dimens.getNewInsetsBottom() <= 0) ? 0 : dimens.getNewInsetsBottom());
            int width = billBaseMvpFragment.mView.findViewById(R.id.aw0).getWidth() - billBaseMvpFragment.requireContext().getResources().getDimensionPixelOffset(R.dimen.dp_28);
            Context context = billBaseMvpFragment.getContext();
            षग़य़ख r4 = new षग़य़ख(context);
            r4.ऍरछय = R.anim.u;
            int i = AbstractC١٢٩٥.m٣٥١٣();
            r4.ळउॷठ = null;
            r4.ॺटॸऎ = R.layout.fc;
            r4.छकवध = i;
            r4.थछबॼ = height;
            r4.अधबह = true;
            r4.ञड़ख़ॡ();
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            RecyclerView recyclerView = r4.इॡॵग(R.id.at3);
            objectRef2.element = recyclerView;
            recyclerView.setLayoutManager(new GridLayoutManager(3));
            RecyclerView recyclerView2 = (RecyclerView) objectRef2.element;
            BillFilterPopupItemAdapter billFilterPopupItemAdapter = billBaseMvpFragment.f٦٤٠٢;
            recyclerView2.setAdapter(billFilterPopupItemAdapter);
            ((RecyclerView) objectRef2.element).addItemDecoration(new C٣٤١٣(context.getResources().getDimension(R.dimen.ev), context.getResources().getDimension(R.dimen.dp_24), width, false));
            billFilterPopupItemAdapter.setNewData((List) objectRef.element);
            billFilterPopupItemAdapter.setOnItemClickListener(new C١٥٠٣(billBaseMvpFragment, objectRef, objectRef2, 11));
            r4.इॡॵग(R.id.bdt).setOnClickListener(new ViewOnClickListenerC٣٧٢٣(billBaseMvpFragment, 3));
            r4.ओठउख = new C٣٤١٨(r4, 17);
            r4.ङछॿश = new C٣٧٢٤(r4, 0);
            billBaseMvpFragment.f٦٤٠٣ = r4;
        }
        षग़य़ख r5 = billBaseMvpFragment.f٦٤٠٣;
        if (r5 != null) {
            r5.रझॵऋ(billBaseMvpFragment.mView.findViewById(R.id.a9s), 2, 0, 0, 0);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.g9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f٦٤٠٠ = arguments != null ? arguments.getInt("BILL_MENU_TYPE", 0) : 0;
        Bundle arguments2 = getArguments();
        ArrayList parcelableArrayList = arguments2 != null ? arguments2.getParcelableArrayList("BILL_MENU_SUB_MENU") : null;
        this.f٦٣٩٩ = parcelableArrayList;
        if (parcelableArrayList != null) {
            if (parcelableArrayList.isEmpty()) {
                parcelableArrayList = null;
            }
            if (parcelableArrayList != null) {
                ArrayList arrayList = this.f٦٣٩٩;
                this.f٦٣٩٦ = arrayList != null ? (BillSubMenu) arrayList.get(0) : null;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        Object value = this.f٦٣٩٣.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ॶज़ॻट.ओथऱछ) value).ओथऱछ.ढऒॶख़ = null;
        RecyclerView recyclerView = this.f٤١٩٠;
        if (recyclerView != null) {
            recyclerView.clearOnScrollListeners();
        }
        this.f٦٣٩٥.clear();
        super.onDestroyView();
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        String subTypeKey;
        ChargePresenter chargePresenter = (ChargePresenter) getMvpPresenter();
        int i = this.f٤١٨٥;
        long j = this.f٦٣٩٨;
        int i2 = this.f٦٤٠٠;
        BillSubMenu billSubMenu = this.f٦٣٩٦;
        if (billSubMenu == null || (subTypeKey = billSubMenu.getSubTypeKey()) == null) {
            subTypeKey = "";
        }
        String str = subTypeKey;
        BillSubMenu billSubMenu2 = this.f٦٣٩٦;
        chargePresenter.m٦٤١٣(j, i, i2, billSubMenu2 != null ? billSubMenu2.getSubType() : 0, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٢٤٥.InterfaceC٣٧٠٨
    public final void mo١٠٥٧٧(BillListInfo billListInfo) {
        if (this.f٤١٨٥ == 1) {
            this.f٦٣٩٥.clear();
        }
        if (billListInfo != null) {
            Map datePaySumMap = billListInfo.getDatePaySumMap();
            if (datePaySumMap != null) {
                ArrayList arrayList = new ArrayList(datePaySumMap.size());
                for (Map.Entry entry : datePaySumMap.entrySet()) {
                    this.f٦٤٠١ = true;
                    arrayList.add((Long) this.f٦٣٩٥.put(entry.getKey(), entry.getValue()));
                }
            } else {
                this.f٦٤٠١ = false;
            }
            billListInfo.dealData();
            m٤٠١٥(getString(R.string.bill_no_data_text), 0, billListInfo.getBillList());
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0049  */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٥() {
        AppCompatImageView appCompatImageViewFindViewById = this.mView.findViewById(R.id.a_4);
        appCompatImageViewFindViewById.setOnClickListener(new ViewOnClickListenerC٣٧٢٣(this, 0));
        this.f٦٣٩٧ = appCompatImageViewFindViewById;
        this.mView.findViewById(R.id.b4y).setOnClickListener(new ViewOnClickListenerC٣٧٢٣(this, 1));
        this.f٦٣٩٢ = this.mView.findViewById(R.id.a9s);
        ArrayList arrayList = this.f٦٣٩٩;
        if (arrayList == null) {
            ॺलऎऑ.ङछॿश(this.f٦٣٩٢);
        } else {
            if (arrayList.size() <= 0) {
                arrayList = null;
            }
            if (arrayList != null) {
                ॺलऎऑ.ढऒॶख़(this.f٦٣٩٢);
            } else {
                ॺलऎऑ.ङछॿश(this.f٦٣٩٢);
            }
        }
        AppCompatImageView appCompatImageView = this.f٦٣٩٢;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new ViewOnClickListenerC٣٧٢٣(this, 2));
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٦() {
        String subTypeKey;
        ChargePresenter chargePresenter = (ChargePresenter) getMvpPresenter();
        int i = this.f٤١٨٥;
        long j = this.f٦٣٩٨;
        int i2 = this.f٦٤٠٠;
        BillSubMenu billSubMenu = this.f٦٣٩٦;
        if (billSubMenu == null || (subTypeKey = billSubMenu.getSubTypeKey()) == null) {
            subTypeKey = "";
        }
        String str = subTypeKey;
        BillSubMenu billSubMenu2 = this.f٦٣٩٦;
        chargePresenter.m٦٤١٣(j, i, i2, billSubMenu2 != null ? billSubMenu2.getSubType() : 0, str);
    }

    public final void m٦٠١٧(long j) {
        this.f٤١٨٥ = 1;
        Calendar calendar = Calendar.getInstance();
        if (j > calendar.getTimeInMillis()) {
            this.f٦٣٩٨ = calendar.getTimeInMillis();
        } else {
            this.f٦٣٩٨ = j;
        }
        m٤٠٠٦();
        onLazyLoadData();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        String subTypeKey;
        ChargePresenter chargePresenter = (ChargePresenter) getMvpPresenter();
        int i = this.f٤١٨٥;
        long j = this.f٦٣٩٨;
        int i2 = this.f٦٤٠٠;
        BillSubMenu billSubMenu = this.f٦٣٩٦;
        if (billSubMenu == null || (subTypeKey = billSubMenu.getSubTypeKey()) == null) {
            subTypeKey = "";
        }
        String str = subTypeKey;
        BillSubMenu billSubMenu2 = this.f٦٣٩٦;
        chargePresenter.m٦٤١٣(j, i, i2, billSubMenu2 != null ? billSubMenu2.getSubType() : 0, str);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
        this.f٤١٩٠.addOnScrollListener(new C٠٧٧١(this, 5));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٦٥() {
        RecyclerView recyclerView = this.f٤١٩٠;
        C٣٤١٦ r2 = new C٣٤١٦(new C٣٠٧٠(this, 13));
        r2.f١٢٦٠٣ = AbstractC٢٤٤٠.m٨٣٣٩(this.mContext, 45.0f);
        int color = AbstractC٣٨٦٨.getColor(this.mContext, R.color.colorPrimaryDark);
        r2.f١٢٥٩٩ = color;
        r2.f١٢٦٠٢.setColor(color);
        recyclerView.addItemDecoration(r2);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new BillRecordAdapter(context);
    }
}