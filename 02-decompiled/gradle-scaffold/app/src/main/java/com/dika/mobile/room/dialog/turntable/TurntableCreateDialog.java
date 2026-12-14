package com.dika.mobile.room.dialog.turntable;

import com.dika.mobile.R;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.dika.mobile.base.fragment.AbstractC١٤٤٦;
import com.dika.mobile.base.fragment.AbstractC١٤٥٣;
import com.dika.mobile.room.dialog.turntable.TurntableCreateDialog;
import com.dika.mobile.room.model.C١٦٢٧;
import com.dika.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateConfig;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.ङऎअइ;
import kotlin.ॺटॸऎ;
import p٠١٧.C٢٤٣٣;
import p٠٦٤.C٢٧٤٢;
import p٢٥٧.AbstractC٣٧٤٧;
import p٢٨٤.AbstractC٣٨٦٨;

@Metadata
public final class TurntableCreateDialog extends AbstractC١٤٤٦ {

    public AppCompatImageView f٥٧٦٤;

    public final Object f٥٧٦٥;

    public TextView f٥٧٦٦;

    public final Object f٥٧٦٧;

    public final Object f٥٧٦٨;

    public LinearLayout f٥٧٦٩;

    public AppCompatImageView f٥٧٧٠;

    public AppCompatImageView f٥٧٧١;

    public AbstractC٣٧٤٧ f٥٧٧٢;

    public RecyclerView f٥٧٧٣;

    public TextView f٥٧٧٤;

    public RecyclerView f٥٧٧٥;

    public String f٥٧٧٦;

    public AppCompatImageView f٥٧٧٧;

    public final Object f٥٧٧٨;

    public boolean f٥٧٧٩;

    public String f٥٧٨٠;

    public TurntableCreateConfig f٥٧٨١;

    public AppCompatImageView f٥٧٨٢;

    public TurntableCreateInfo f٥٧٨٣;

    public AppCompatImageView f٥٧٨٤;

    @Metadata
    public static final class EntranceFeeAdapter extends BaseQuickAdapter<String, BaseViewHolder> {

        public String f٥٧٨٥;

        public EntranceFeeAdapter() {
            super(R.layout.k0);
            this.f٥٧٨٥ = "0";
        }

        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        public final void convert(BaseViewHolder baseViewHolder, String str) {
            String str2 = str;
            Intrinsics.checkNotNullParameter(baseViewHolder, "helper");
            if (str2 == null) {
                return;
            }
            baseViewHolder.setText(R.id.b8j, (CharSequence) str2);
            baseViewHolder.setBackgroundColor(R.id.afm, AbstractC٣٨٦٨.getColor(this.mContext, Intrinsics.ओथऱछ(this.f٥٧٨٥, str2) ? R.color.c9 : R.color.fr));
        }
    }

    @Metadata
    public static final class MaxPlayerAdapter extends BaseQuickAdapter<String, BaseViewHolder> {

        public String f٥٧٨٦;

        public MaxPlayerAdapter() {
            super(R.layout.k1);
            this.f٥٧٨٦ = "0";
        }

        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        public final void convert(BaseViewHolder baseViewHolder, String str) {
            String str2 = str;
            Intrinsics.checkNotNullParameter(baseViewHolder, "helper");
            if (str2 == null) {
                return;
            }
            baseViewHolder.setText(R.id.b8j, (CharSequence) str2);
            baseViewHolder.setBackgroundColor(R.id.afm, AbstractC٣٨٦٨.getColor(this.mContext, Intrinsics.ओथऱछ(this.f٥٧٨٦, str2) ? R.color.c9 : R.color.fr));
        }
    }

    public TurntableCreateDialog() {
        C٢٧٤٢ r0 = new C٢٧٤٢(28);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f٥٧٦٨ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, r0);
        this.f٥٧٧٨ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٢٧٤٢(29));
        this.f٥٧٦٥ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٢٧٤٢(26));
        this.f٥٧٦٧ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٢٧٤٢(27));
        this.f٥٧٧٦ = "0";
        this.f٥٧٨٠ = "0";
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00a6 A[EDGE_INSN: B:21:0x00a6->B:22:0x00a7 BREAK  A[LOOP:0: B:12:0x0084->B:18:0x009f]] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, kotlin.ॿशऔठ] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, kotlin.ॿशऔठ] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final void initiate() {
        int i;
        this.f٥٧٨١ = DemoCache.readTurntableCreateConfig();
        TurntableCreateInfo turntableCreateInfo = this.f٥٧٨٣;
        if (turntableCreateInfo == null) {
            Intrinsics.थछबॼ("turntableCreateInfo");
            throw null;
        }
        ?? r2 = this.f٥٧٦٥;
        ((List) r2.getValue()).clear();
        ?? r3 = this.f٥٧٦٧;
        ((List) r3.getValue()).clear();
        List list = (List) r2.getValue();
        List golds = turntableCreateInfo.getGolds();
        Intrinsics.checkNotNullExpressionValue(golds, "getGolds(...)");
        list.addAll(golds);
        List list2 = (List) r3.getValue();
        List people = turntableCreateInfo.getPeople();
        Intrinsics.checkNotNullExpressionValue(people, "getPeople(...)");
        list2.addAll(people);
        ((EntranceFeeAdapter) this.f٥٧٦٨.getValue()).setNewData((List) r2.getValue());
        ((MaxPlayerAdapter) this.f٥٧٧٨.getValue()).setNewData((List) r3.getValue());
        List golds2 = turntableCreateInfo.getGolds();
        int i2 = 0;
        if (golds2 == null) {
            i = 0;
            break;
        }
        if (golds2.size() <= 0) {
            golds2 = null;
        }
        if (golds2 == null) {
            i = 0;
            break;
        }
        int size = turntableCreateInfo.getGolds().size();
        i = 0;
        while (true) {
            if (i >= size) {
                i = 0;
                break;
            }
            String str = (String) turntableCreateInfo.getGolds().get(i);
            TurntableCreateConfig turntableCreateConfig = this.f٥٧٨١;
            if (turntableCreateConfig == null) {
                Intrinsics.थछबॼ("turntableCreateConfig");
                throw null;
            }
            if (ङऎअइ.ॺटॸऎ(str, turntableCreateConfig.getEntranceFee(), true)) {
                break;
            } else {
                i++;
            }
        }
        Object obj = turntableCreateInfo.getGolds().get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        m٥٤٥٩((String) obj);
        List people2 = turntableCreateInfo.getPeople();
        if (people2 != null) {
            if (people2.size() <= 0) {
                people2 = null;
            }
            if (people2 != null) {
                int size2 = turntableCreateInfo.getPeople().size();
                for (int i3 = 0; i3 < size2; i3++) {
                    String str2 = (String) turntableCreateInfo.getPeople().get(i3);
                    TurntableCreateConfig turntableCreateConfig2 = this.f٥٧٨١;
                    if (turntableCreateConfig2 == null) {
                        Intrinsics.थछबॼ("turntableCreateConfig");
                        throw null;
                    }
                    if (ङऎअइ.ॺटॸऎ(str2, turntableCreateConfig2.getMaxPlayer(), true)) {
                        i2 = i3;
                        break;
                    }
                }
            }
        }
        Object obj2 = turntableCreateInfo.getPeople().get(i2);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        m٥٤٥٨((String) obj2);
        TurntableCreateConfig turntableCreateConfig3 = this.f٥٧٨١;
        if (turntableCreateConfig3 == null) {
            Intrinsics.थछबॼ("turntableCreateConfig");
            throw null;
        }
        boolean sign = turntableCreateConfig3.getSign();
        this.f٥٧٧٩ = sign;
        AppCompatImageView appCompatImageView = this.f٥٧٦٤;
        if (appCompatImageView == null) {
            Intrinsics.थछबॼ("icSelected");
            throw null;
        }
        appCompatImageView.setImageResource(sign ? R.mipmap.js : R.mipmap.jx);
    }

    public final void m٥٤٥٧() {
        TurntableCreateConfig turntableCreateConfig = this.f٥٧٨١;
        if (turntableCreateConfig == null) {
            Intrinsics.थछबॼ("turntableCreateConfig");
            throw null;
        }
        turntableCreateConfig.setEntranceFee(this.f٥٧٧٦);
        turntableCreateConfig.setMaxPlayer(this.f٥٧٨٠);
        turntableCreateConfig.setSign(this.f٥٧٧٩);
        TurntableCreateConfig turntableCreateConfig2 = this.f٥٧٨١;
        if (turntableCreateConfig2 != null) {
            DemoCache.saveTurntableCreateConfig(turntableCreateConfig2);
        } else {
            Intrinsics.थछबॼ("turntableCreateConfig");
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final void m٥٤٥٨(String str) {
        this.f٥٧٨٠ = str;
        TextView textView = this.f٥٧٦٦;
        if (textView == null) {
            Intrinsics.थछबॼ("tvMaxPlayer");
            throw null;
        }
        textView.setText(str);
        MaxPlayerAdapter maxPlayerAdapter = (MaxPlayerAdapter) this.f٥٧٧٨.getValue();
        maxPlayerAdapter.getClass();
        Intrinsics.checkNotNullParameter(str, "people");
        maxPlayerAdapter.f٥٧٨٦ = str;
        maxPlayerAdapter.notifyDataSetChanged();
        RecyclerView recyclerView = this.f٥٧٧٣;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        } else {
            Intrinsics.थछबॼ("rvMaxPlayer");
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final void m٥٤٥٩(String str) {
        this.f٥٧٧٦ = str;
        TextView textView = this.f٥٧٧٤;
        if (textView == null) {
            Intrinsics.थछबॼ("tvEntranceFee");
            throw null;
        }
        textView.setText(str);
        EntranceFeeAdapter entranceFeeAdapter = (EntranceFeeAdapter) this.f٥٧٦٨.getValue();
        entranceFeeAdapter.getClass();
        Intrinsics.checkNotNullParameter(str, "gold");
        entranceFeeAdapter.f٥٧٨٥ = str;
        entranceFeeAdapter.notifyDataSetChanged();
        RecyclerView recyclerView = this.f٥٧٧٥;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        } else {
            Intrinsics.थछबॼ("rvEntranceFee");
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [java.lang.Object, kotlin.ॿशऔठ] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final void mo١١٣٩٧(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f٥٧٨٤ = view.findViewById(R.id.g0);
        this.f٥٧٧٧ = view.findViewById(R.id.btn_close);
        this.f٥٧٨٢ = view.findViewById(R.id.btn_rule);
        this.f٥٧٧١ = view.findViewById(R.id.kn);
        this.f٥٧٧٤ = view.findViewById(R.id.b5m);
        this.f٥٧٦٦ = view.findViewById(R.id.b7p);
        this.f٥٧٦٩ = view.findViewById(R.id.kd);
        this.f٥٧٦٤ = view.findViewById(R.id.a41);
        this.f٥٧٧٠ = view.findViewById(R.id.lc);
        this.f٥٧٧٥ = view.findViewById(R.id.at_);
        this.f٥٧٧٣ = view.findViewById(R.id.atf);
        RecyclerView recyclerView = this.f٥٧٧٥;
        if (recyclerView == null) {
            Intrinsics.थछबॼ("rvEntranceFee");
            throw null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager());
        EntranceFeeAdapter entranceFeeAdapter = (EntranceFeeAdapter) this.f٥٧٦٨.getValue();
        final int i = 0;
        entranceFeeAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener(this) { // from class: ढठफ़ऌ.षग़य़ख

            public final /* synthetic */ TurntableCreateDialog f١١٨٩٦;

            {
                this.f١١٨٩٦ = this;
            }

            /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
            /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object, kotlin.ॿशऔठ] */
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                String str;
                String str2;
                switch (i) {
                    case 0:
                        TurntableCreateDialog turntableCreateDialog = this.f١١٨٩٦;
                        List<String> data = ((TurntableCreateDialog.EntranceFeeAdapter) turntableCreateDialog.f٥٧٦٨.getValue()).getData();
                        Intrinsics.ञड़ख़ॡ(data);
                        if (data.isEmpty() || i2 < 0 || i2 >= data.size()) {
                            data = null;
                        }
                        if (data != null && (str = (String) data.get(i2)) != null) {
                            turntableCreateDialog.m٥٤٥٩(str);
                            break;
                        }
                        break;
                    default:
                        TurntableCreateDialog turntableCreateDialog2 = this.f١١٨٩٦;
                        List<String> data2 = ((TurntableCreateDialog.MaxPlayerAdapter) turntableCreateDialog2.f٥٧٧٨.getValue()).getData();
                        Intrinsics.ञड़ख़ॡ(data2);
                        if (data2.isEmpty() || i2 < 0 || i2 >= data2.size()) {
                            data2 = null;
                        }
                        if (data2 != null && (str2 = (String) data2.get(i2)) != null) {
                            turntableCreateDialog2.m٥٤٥٨(str2);
                            break;
                        }
                        break;
                }
            }
        });
        recyclerView.setAdapter(entranceFeeAdapter);
        RecyclerView recyclerView2 = this.f٥٧٧٣;
        if (recyclerView2 == null) {
            Intrinsics.थछबॼ("rvMaxPlayer");
            throw null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager());
        MaxPlayerAdapter maxPlayerAdapter = (MaxPlayerAdapter) this.f٥٧٧٨.getValue();
        final int i2 = 1;
        maxPlayerAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener(this) { // from class: ढठफ़ऌ.षग़य़ख

            public final /* synthetic */ TurntableCreateDialog f١١٨٩٦;

            {
                this.f١١٨٩٦ = this;
            }

            /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
            /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object, kotlin.ॿशऔठ] */
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i3) {
                String str;
                String str2;
                switch (i2) {
                    case 0:
                        TurntableCreateDialog turntableCreateDialog = this.f١١٨٩٦;
                        List<String> data = ((TurntableCreateDialog.EntranceFeeAdapter) turntableCreateDialog.f٥٧٦٨.getValue()).getData();
                        Intrinsics.ञड़ख़ॡ(data);
                        if (data.isEmpty() || i3 < 0 || i3 >= data.size()) {
                            data = null;
                        }
                        if (data != null && (str = (String) data.get(i3)) != null) {
                            turntableCreateDialog.m٥٤٥٩(str);
                            break;
                        }
                        break;
                    default:
                        TurntableCreateDialog turntableCreateDialog2 = this.f١١٨٩٦;
                        List<String> data2 = ((TurntableCreateDialog.MaxPlayerAdapter) turntableCreateDialog2.f٥٧٧٨.getValue()).getData();
                        Intrinsics.ञड़ख़ॡ(data2);
                        if (data2.isEmpty() || i3 < 0 || i3 >= data2.size()) {
                            data2 = null;
                        }
                        if (data2 != null && (str2 = (String) data2.get(i3)) != null) {
                            turntableCreateDialog2.m٥٤٥٨(str2);
                            break;
                        }
                        break;
                }
            }
        });
        recyclerView2.setAdapter(maxPlayerAdapter);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final boolean mo١١٣٩٨() {
        return false;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final void mo١١٣٦٩(Bundle bundle) {
        TurntableCreateInfo turntableCreateInfo = bundle != null ? (TurntableCreateInfo) bundle.getParcelable("TURNTABLE_CREATE_INFO") : null;
        if (turntableCreateInfo != null) {
            this.f٥٧٨٣ = turntableCreateInfo;
        } else {
            dismiss();
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final void mo١١٣٧١() {
        AppCompatImageView appCompatImageView = this.f٥٧٨٤;
        if (appCompatImageView == null) {
            Intrinsics.थछबॼ("bg");
            throw null;
        }
        final int i = 0;
        appCompatImageView.setOnClickListener(new View.OnClickListener(this) { // from class: ढठफ़ऌ.ओथऱछ

            public final /* synthetic */ TurntableCreateDialog f١١٨٨٣;

            {
                this.f١١٨٨٣ = this;
            }

            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        TurntableCreateDialog turntableCreateDialog = this.f١١٨٨٣;
                        RecyclerView recyclerView = turntableCreateDialog.f٥٧٧٥;
                        if (recyclerView == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ङछॿश(recyclerView);
                        RecyclerView recyclerView2 = turntableCreateDialog.f٥٧٧٣;
                        if (recyclerView2 != null) {
                            ॺलऎऑ.ङछॿश(recyclerView2);
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 1:
                        TurntableCreateDialog turntableCreateDialog2 = this.f١١٨٨٣;
                        turntableCreateDialog2.m٥٤٥٧();
                        turntableCreateDialog2.dismiss();
                        return;
                    case 2:
                        AbstractC٣٧٤٧ r10 = this.f١١٨٨٣.f٥٧٧٢;
                        if (r10 != null) {
                            r10.showDialogFragment((AbstractC١٤٥٣) C٢٤٣٣.m٨٢٩٩(BaseUrl.getGameTurntableRuleUrl()));
                            return;
                        }
                        return;
                    case 3:
                        AbstractC٣٧٤٧ r11 = this.f١١٨٨٣.f٥٧٧٢;
                        if (r11 != null) {
                            r11.showDialogFragment((AbstractC١٤٥٣) C٢٤٣٣.m٨٢٩٩(BaseUrl.getGameTurntableRankUrl()));
                            return;
                        }
                        return;
                    case 4:
                        TurntableCreateDialog turntableCreateDialog3 = this.f١١٨٨٣;
                        RecyclerView recyclerView3 = turntableCreateDialog3.f٥٧٧٥;
                        if (recyclerView3 == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ओठउख(recyclerView3, !(recyclerView3.getVisibility() == 0));
                        RecyclerView recyclerView4 = turntableCreateDialog3.f٥٧٧٣;
                        if (recyclerView4 != null) {
                            ॺलऎऑ.ङछॿश(recyclerView4);
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 5:
                        TurntableCreateDialog turntableCreateDialog4 = this.f١١٨٨٣;
                        RecyclerView recyclerView5 = turntableCreateDialog4.f٥٧٧٥;
                        if (recyclerView5 == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ङछॿश(recyclerView5);
                        RecyclerView recyclerView6 = turntableCreateDialog4.f٥٧٧٣;
                        if (recyclerView6 != null) {
                            ॺलऎऑ.ओठउख(recyclerView6, !(recyclerView6.getVisibility() == 0));
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 6:
                        TurntableCreateDialog turntableCreateDialog5 = this.f١١٨٨٣;
                        AbstractC٣٧٤٧ r0 = turntableCreateDialog5.f٥٧٧٢;
                        if (r0 != null) {
                            String str = turntableCreateDialog5.f٥٧٧٦;
                            String str2 = turntableCreateDialog5.f٥٧٨٠;
                            boolean z = turntableCreateDialog5.f٥٧٧٩;
                            ((BaseRoomDetailPresenter) r0.getMvpPresenter()).f٦٠٣٤.getClass();
                            if (C١٦٢٧.m٥٥٩٥() != null) {
                                r0.getDialogManager().अधबह();
                                BaseRoomDetailPresenter baseRoomDetailPresenter = (BaseRoomDetailPresenter) r0.getMvpPresenter();
                                long j = r0.f١٣٤٠٩;
                                ((BaseRoomDetailPresenter) r0.getMvpPresenter()).f٦٠٣٤.getClass();
                                baseRoomDetailPresenter.m٥٦٩٠(j, C١٦٢٧.m٥٥٩٥().getRoomId(), str, str2, z);
                            }
                        }
                        turntableCreateDialog5.m٥٤٥٧();
                        turntableCreateDialog5.dismiss();
                        return;
                    default:
                        TurntableCreateDialog turntableCreateDialog6 = this.f١١٨٨٣;
                        boolean z2 = turntableCreateDialog6.f٥٧٧٩;
                        turntableCreateDialog6.f٥٧٧٩ = !z2;
                        AppCompatImageView appCompatImageView2 = turntableCreateDialog6.f٥٧٦٤;
                        if (appCompatImageView2 != null) {
                            appCompatImageView2.setImageResource(!z2 ? R.mipmap.js : R.mipmap.jx);
                            return;
                        } else {
                            Intrinsics.थछबॼ("icSelected");
                            throw null;
                        }
                }
            }
        });
        AppCompatImageView appCompatImageView2 = this.f٥٧٧٧;
        if (appCompatImageView2 == null) {
            Intrinsics.थछबॼ("btnClose");
            throw null;
        }
        final int i2 = 1;
        appCompatImageView2.setOnClickListener(new View.OnClickListener(this) { // from class: ढठफ़ऌ.ओथऱछ

            public final /* synthetic */ TurntableCreateDialog f١١٨٨٣;

            {
                this.f١١٨٨٣ = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        TurntableCreateDialog turntableCreateDialog = this.f١١٨٨٣;
                        RecyclerView recyclerView = turntableCreateDialog.f٥٧٧٥;
                        if (recyclerView == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ङछॿश(recyclerView);
                        RecyclerView recyclerView2 = turntableCreateDialog.f٥٧٧٣;
                        if (recyclerView2 != null) {
                            ॺलऎऑ.ङछॿश(recyclerView2);
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 1:
                        TurntableCreateDialog turntableCreateDialog2 = this.f١١٨٨٣;
                        turntableCreateDialog2.m٥٤٥٧();
                        turntableCreateDialog2.dismiss();
                        return;
                    case 2:
                        AbstractC٣٧٤٧ r10 = this.f١١٨٨٣.f٥٧٧٢;
                        if (r10 != null) {
                            r10.showDialogFragment((AbstractC١٤٥٣) C٢٤٣٣.m٨٢٩٩(BaseUrl.getGameTurntableRuleUrl()));
                            return;
                        }
                        return;
                    case 3:
                        AbstractC٣٧٤٧ r11 = this.f١١٨٨٣.f٥٧٧٢;
                        if (r11 != null) {
                            r11.showDialogFragment((AbstractC١٤٥٣) C٢٤٣٣.m٨٢٩٩(BaseUrl.getGameTurntableRankUrl()));
                            return;
                        }
                        return;
                    case 4:
                        TurntableCreateDialog turntableCreateDialog3 = this.f١١٨٨٣;
                        RecyclerView recyclerView3 = turntableCreateDialog3.f٥٧٧٥;
                        if (recyclerView3 == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ओठउख(recyclerView3, !(recyclerView3.getVisibility() == 0));
                        RecyclerView recyclerView4 = turntableCreateDialog3.f٥٧٧٣;
                        if (recyclerView4 != null) {
                            ॺलऎऑ.ङछॿश(recyclerView4);
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 5:
                        TurntableCreateDialog turntableCreateDialog4 = this.f١١٨٨٣;
                        RecyclerView recyclerView5 = turntableCreateDialog4.f٥٧٧٥;
                        if (recyclerView5 == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ङछॿश(recyclerView5);
                        RecyclerView recyclerView6 = turntableCreateDialog4.f٥٧٧٣;
                        if (recyclerView6 != null) {
                            ॺलऎऑ.ओठउख(recyclerView6, !(recyclerView6.getVisibility() == 0));
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 6:
                        TurntableCreateDialog turntableCreateDialog5 = this.f١١٨٨٣;
                        AbstractC٣٧٤٧ r0 = turntableCreateDialog5.f٥٧٧٢;
                        if (r0 != null) {
                            String str = turntableCreateDialog5.f٥٧٧٦;
                            String str2 = turntableCreateDialog5.f٥٧٨٠;
                            boolean z = turntableCreateDialog5.f٥٧٧٩;
                            ((BaseRoomDetailPresenter) r0.getMvpPresenter()).f٦٠٣٤.getClass();
                            if (C١٦٢٧.m٥٥٩٥() != null) {
                                r0.getDialogManager().अधबह();
                                BaseRoomDetailPresenter baseRoomDetailPresenter = (BaseRoomDetailPresenter) r0.getMvpPresenter();
                                long j = r0.f١٣٤٠٩;
                                ((BaseRoomDetailPresenter) r0.getMvpPresenter()).f٦٠٣٤.getClass();
                                baseRoomDetailPresenter.m٥٦٩٠(j, C١٦٢٧.m٥٥٩٥().getRoomId(), str, str2, z);
                            }
                        }
                        turntableCreateDialog5.m٥٤٥٧();
                        turntableCreateDialog5.dismiss();
                        return;
                    default:
                        TurntableCreateDialog turntableCreateDialog6 = this.f١١٨٨٣;
                        boolean z2 = turntableCreateDialog6.f٥٧٧٩;
                        turntableCreateDialog6.f٥٧٧٩ = !z2;
                        AppCompatImageView appCompatImageView3 = turntableCreateDialog6.f٥٧٦٤;
                        if (appCompatImageView3 != null) {
                            appCompatImageView3.setImageResource(!z2 ? R.mipmap.js : R.mipmap.jx);
                            return;
                        } else {
                            Intrinsics.थछबॼ("icSelected");
                            throw null;
                        }
                }
            }
        });
        AppCompatImageView appCompatImageView3 = this.f٥٧٨٢;
        if (appCompatImageView3 == null) {
            Intrinsics.थछबॼ("btnRule");
            throw null;
        }
        final int i3 = 2;
        appCompatImageView3.setOnClickListener(new View.OnClickListener(this) { // from class: ढठफ़ऌ.ओथऱछ

            public final /* synthetic */ TurntableCreateDialog f١١٨٨٣;

            {
                this.f١١٨٨٣ = this;
            }

            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        TurntableCreateDialog turntableCreateDialog = this.f١١٨٨٣;
                        RecyclerView recyclerView = turntableCreateDialog.f٥٧٧٥;
                        if (recyclerView == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ङछॿश(recyclerView);
                        RecyclerView recyclerView2 = turntableCreateDialog.f٥٧٧٣;
                        if (recyclerView2 != null) {
                            ॺलऎऑ.ङछॿश(recyclerView2);
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 1:
                        TurntableCreateDialog turntableCreateDialog2 = this.f١١٨٨٣;
                        turntableCreateDialog2.m٥٤٥٧();
                        turntableCreateDialog2.dismiss();
                        return;
                    case 2:
                        AbstractC٣٧٤٧ r10 = this.f١١٨٨٣.f٥٧٧٢;
                        if (r10 != null) {
                            r10.showDialogFragment((AbstractC١٤٥٣) C٢٤٣٣.m٨٢٩٩(BaseUrl.getGameTurntableRuleUrl()));
                            return;
                        }
                        return;
                    case 3:
                        AbstractC٣٧٤٧ r11 = this.f١١٨٨٣.f٥٧٧٢;
                        if (r11 != null) {
                            r11.showDialogFragment((AbstractC١٤٥٣) C٢٤٣٣.m٨٢٩٩(BaseUrl.getGameTurntableRankUrl()));
                            return;
                        }
                        return;
                    case 4:
                        TurntableCreateDialog turntableCreateDialog3 = this.f١١٨٨٣;
                        RecyclerView recyclerView3 = turntableCreateDialog3.f٥٧٧٥;
                        if (recyclerView3 == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ओठउख(recyclerView3, !(recyclerView3.getVisibility() == 0));
                        RecyclerView recyclerView4 = turntableCreateDialog3.f٥٧٧٣;
                        if (recyclerView4 != null) {
                            ॺलऎऑ.ङछॿश(recyclerView4);
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 5:
                        TurntableCreateDialog turntableCreateDialog4 = this.f١١٨٨٣;
                        RecyclerView recyclerView5 = turntableCreateDialog4.f٥٧٧٥;
                        if (recyclerView5 == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ङछॿश(recyclerView5);
                        RecyclerView recyclerView6 = turntableCreateDialog4.f٥٧٧٣;
                        if (recyclerView6 != null) {
                            ॺलऎऑ.ओठउख(recyclerView6, !(recyclerView6.getVisibility() == 0));
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 6:
                        TurntableCreateDialog turntableCreateDialog5 = this.f١١٨٨٣;
                        AbstractC٣٧٤٧ r0 = turntableCreateDialog5.f٥٧٧٢;
                        if (r0 != null) {
                            String str = turntableCreateDialog5.f٥٧٧٦;
                            String str2 = turntableCreateDialog5.f٥٧٨٠;
                            boolean z = turntableCreateDialog5.f٥٧٧٩;
                            ((BaseRoomDetailPresenter) r0.getMvpPresenter()).f٦٠٣٤.getClass();
                            if (C١٦٢٧.m٥٥٩٥() != null) {
                                r0.getDialogManager().अधबह();
                                BaseRoomDetailPresenter baseRoomDetailPresenter = (BaseRoomDetailPresenter) r0.getMvpPresenter();
                                long j = r0.f١٣٤٠٩;
                                ((BaseRoomDetailPresenter) r0.getMvpPresenter()).f٦٠٣٤.getClass();
                                baseRoomDetailPresenter.m٥٦٩٠(j, C١٦٢٧.m٥٥٩٥().getRoomId(), str, str2, z);
                            }
                        }
                        turntableCreateDialog5.m٥٤٥٧();
                        turntableCreateDialog5.dismiss();
                        return;
                    default:
                        TurntableCreateDialog turntableCreateDialog6 = this.f١١٨٨٣;
                        boolean z2 = turntableCreateDialog6.f٥٧٧٩;
                        turntableCreateDialog6.f٥٧٧٩ = !z2;
                        AppCompatImageView appCompatImageView4 = turntableCreateDialog6.f٥٧٦٤;
                        if (appCompatImageView4 != null) {
                            appCompatImageView4.setImageResource(!z2 ? R.mipmap.js : R.mipmap.jx);
                            return;
                        } else {
                            Intrinsics.थछबॼ("icSelected");
                            throw null;
                        }
                }
            }
        });
        AppCompatImageView appCompatImageView4 = this.f٥٧٧١;
        if (appCompatImageView4 == null) {
            Intrinsics.थछबॼ("btnRank");
            throw null;
        }
        final int i4 = 3;
        appCompatImageView4.setOnClickListener(new View.OnClickListener(this) { // from class: ढठफ़ऌ.ओथऱछ

            public final /* synthetic */ TurntableCreateDialog f١١٨٨٣;

            {
                this.f١١٨٨٣ = this;
            }

            public final void onClick(View view) {
                switch (i4) {
                    case 0:
                        TurntableCreateDialog turntableCreateDialog = this.f١١٨٨٣;
                        RecyclerView recyclerView = turntableCreateDialog.f٥٧٧٥;
                        if (recyclerView == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ङछॿश(recyclerView);
                        RecyclerView recyclerView2 = turntableCreateDialog.f٥٧٧٣;
                        if (recyclerView2 != null) {
                            ॺलऎऑ.ङछॿश(recyclerView2);
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 1:
                        TurntableCreateDialog turntableCreateDialog2 = this.f١١٨٨٣;
                        turntableCreateDialog2.m٥٤٥٧();
                        turntableCreateDialog2.dismiss();
                        return;
                    case 2:
                        AbstractC٣٧٤٧ r10 = this.f١١٨٨٣.f٥٧٧٢;
                        if (r10 != null) {
                            r10.showDialogFragment((AbstractC١٤٥٣) C٢٤٣٣.m٨٢٩٩(BaseUrl.getGameTurntableRuleUrl()));
                            return;
                        }
                        return;
                    case 3:
                        AbstractC٣٧٤٧ r11 = this.f١١٨٨٣.f٥٧٧٢;
                        if (r11 != null) {
                            r11.showDialogFragment((AbstractC١٤٥٣) C٢٤٣٣.m٨٢٩٩(BaseUrl.getGameTurntableRankUrl()));
                            return;
                        }
                        return;
                    case 4:
                        TurntableCreateDialog turntableCreateDialog3 = this.f١١٨٨٣;
                        RecyclerView recyclerView3 = turntableCreateDialog3.f٥٧٧٥;
                        if (recyclerView3 == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ओठउख(recyclerView3, !(recyclerView3.getVisibility() == 0));
                        RecyclerView recyclerView4 = turntableCreateDialog3.f٥٧٧٣;
                        if (recyclerView4 != null) {
                            ॺलऎऑ.ङछॿश(recyclerView4);
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 5:
                        TurntableCreateDialog turntableCreateDialog4 = this.f١١٨٨٣;
                        RecyclerView recyclerView5 = turntableCreateDialog4.f٥٧٧٥;
                        if (recyclerView5 == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ङछॿश(recyclerView5);
                        RecyclerView recyclerView6 = turntableCreateDialog4.f٥٧٧٣;
                        if (recyclerView6 != null) {
                            ॺलऎऑ.ओठउख(recyclerView6, !(recyclerView6.getVisibility() == 0));
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 6:
                        TurntableCreateDialog turntableCreateDialog5 = this.f١١٨٨٣;
                        AbstractC٣٧٤٧ r0 = turntableCreateDialog5.f٥٧٧٢;
                        if (r0 != null) {
                            String str = turntableCreateDialog5.f٥٧٧٦;
                            String str2 = turntableCreateDialog5.f٥٧٨٠;
                            boolean z = turntableCreateDialog5.f٥٧٧٩;
                            ((BaseRoomDetailPresenter) r0.getMvpPresenter()).f٦٠٣٤.getClass();
                            if (C١٦٢٧.m٥٥٩٥() != null) {
                                r0.getDialogManager().अधबह();
                                BaseRoomDetailPresenter baseRoomDetailPresenter = (BaseRoomDetailPresenter) r0.getMvpPresenter();
                                long j = r0.f١٣٤٠٩;
                                ((BaseRoomDetailPresenter) r0.getMvpPresenter()).f٦٠٣٤.getClass();
                                baseRoomDetailPresenter.m٥٦٩٠(j, C١٦٢٧.m٥٥٩٥().getRoomId(), str, str2, z);
                            }
                        }
                        turntableCreateDialog5.m٥٤٥٧();
                        turntableCreateDialog5.dismiss();
                        return;
                    default:
                        TurntableCreateDialog turntableCreateDialog6 = this.f١١٨٨٣;
                        boolean z2 = turntableCreateDialog6.f٥٧٧٩;
                        turntableCreateDialog6.f٥٧٧٩ = !z2;
                        AppCompatImageView appCompatImageView5 = turntableCreateDialog6.f٥٧٦٤;
                        if (appCompatImageView5 != null) {
                            appCompatImageView5.setImageResource(!z2 ? R.mipmap.js : R.mipmap.jx);
                            return;
                        } else {
                            Intrinsics.थछबॼ("icSelected");
                            throw null;
                        }
                }
            }
        });
        TextView textView = this.f٥٧٧٤;
        if (textView == null) {
            Intrinsics.थछबॼ("tvEntranceFee");
            throw null;
        }
        final int i5 = 4;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: ढठफ़ऌ.ओथऱछ

            public final /* synthetic */ TurntableCreateDialog f١١٨٨٣;

            {
                this.f١١٨٨٣ = this;
            }

            public final void onClick(View view) {
                switch (i5) {
                    case 0:
                        TurntableCreateDialog turntableCreateDialog = this.f١١٨٨٣;
                        RecyclerView recyclerView = turntableCreateDialog.f٥٧٧٥;
                        if (recyclerView == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ङछॿश(recyclerView);
                        RecyclerView recyclerView2 = turntableCreateDialog.f٥٧٧٣;
                        if (recyclerView2 != null) {
                            ॺलऎऑ.ङछॿश(recyclerView2);
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 1:
                        TurntableCreateDialog turntableCreateDialog2 = this.f١١٨٨٣;
                        turntableCreateDialog2.m٥٤٥٧();
                        turntableCreateDialog2.dismiss();
                        return;
                    case 2:
                        AbstractC٣٧٤٧ r10 = this.f١١٨٨٣.f٥٧٧٢;
                        if (r10 != null) {
                            r10.showDialogFragment((AbstractC١٤٥٣) C٢٤٣٣.m٨٢٩٩(BaseUrl.getGameTurntableRuleUrl()));
                            return;
                        }
                        return;
                    case 3:
                        AbstractC٣٧٤٧ r11 = this.f١١٨٨٣.f٥٧٧٢;
                        if (r11 != null) {
                            r11.showDialogFragment((AbstractC١٤٥٣) C٢٤٣٣.m٨٢٩٩(BaseUrl.getGameTurntableRankUrl()));
                            return;
                        }
                        return;
                    case 4:
                        TurntableCreateDialog turntableCreateDialog3 = this.f١١٨٨٣;
                        RecyclerView recyclerView3 = turntableCreateDialog3.f٥٧٧٥;
                        if (recyclerView3 == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ओठउख(recyclerView3, !(recyclerView3.getVisibility() == 0));
                        RecyclerView recyclerView4 = turntableCreateDialog3.f٥٧٧٣;
                        if (recyclerView4 != null) {
                            ॺलऎऑ.ङछॿश(recyclerView4);
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 5:
                        TurntableCreateDialog turntableCreateDialog4 = this.f١١٨٨٣;
                        RecyclerView recyclerView5 = turntableCreateDialog4.f٥٧٧٥;
                        if (recyclerView5 == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ङछॿश(recyclerView5);
                        RecyclerView recyclerView6 = turntableCreateDialog4.f٥٧٧٣;
                        if (recyclerView6 != null) {
                            ॺलऎऑ.ओठउख(recyclerView6, !(recyclerView6.getVisibility() == 0));
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 6:
                        TurntableCreateDialog turntableCreateDialog5 = this.f١١٨٨٣;
                        AbstractC٣٧٤٧ r0 = turntableCreateDialog5.f٥٧٧٢;
                        if (r0 != null) {
                            String str = turntableCreateDialog5.f٥٧٧٦;
                            String str2 = turntableCreateDialog5.f٥٧٨٠;
                            boolean z = turntableCreateDialog5.f٥٧٧٩;
                            ((BaseRoomDetailPresenter) r0.getMvpPresenter()).f٦٠٣٤.getClass();
                            if (C١٦٢٧.m٥٥٩٥() != null) {
                                r0.getDialogManager().अधबह();
                                BaseRoomDetailPresenter baseRoomDetailPresenter = (BaseRoomDetailPresenter) r0.getMvpPresenter();
                                long j = r0.f١٣٤٠٩;
                                ((BaseRoomDetailPresenter) r0.getMvpPresenter()).f٦٠٣٤.getClass();
                                baseRoomDetailPresenter.m٥٦٩٠(j, C١٦٢٧.m٥٥٩٥().getRoomId(), str, str2, z);
                            }
                        }
                        turntableCreateDialog5.m٥٤٥٧();
                        turntableCreateDialog5.dismiss();
                        return;
                    default:
                        TurntableCreateDialog turntableCreateDialog6 = this.f١١٨٨٣;
                        boolean z2 = turntableCreateDialog6.f٥٧٧٩;
                        turntableCreateDialog6.f٥٧٧٩ = !z2;
                        AppCompatImageView appCompatImageView5 = turntableCreateDialog6.f٥٧٦٤;
                        if (appCompatImageView5 != null) {
                            appCompatImageView5.setImageResource(!z2 ? R.mipmap.js : R.mipmap.jx);
                            return;
                        } else {
                            Intrinsics.थछबॼ("icSelected");
                            throw null;
                        }
                }
            }
        });
        TextView textView2 = this.f٥٧٦٦;
        if (textView2 == null) {
            Intrinsics.थछबॼ("tvMaxPlayer");
            throw null;
        }
        final int i6 = 5;
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: ढठफ़ऌ.ओथऱछ

            public final /* synthetic */ TurntableCreateDialog f١١٨٨٣;

            {
                this.f١١٨٨٣ = this;
            }

            public final void onClick(View view) {
                switch (i6) {
                    case 0:
                        TurntableCreateDialog turntableCreateDialog = this.f١١٨٨٣;
                        RecyclerView recyclerView = turntableCreateDialog.f٥٧٧٥;
                        if (recyclerView == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ङछॿश(recyclerView);
                        RecyclerView recyclerView2 = turntableCreateDialog.f٥٧٧٣;
                        if (recyclerView2 != null) {
                            ॺलऎऑ.ङछॿश(recyclerView2);
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 1:
                        TurntableCreateDialog turntableCreateDialog2 = this.f١١٨٨٣;
                        turntableCreateDialog2.m٥٤٥٧();
                        turntableCreateDialog2.dismiss();
                        return;
                    case 2:
                        AbstractC٣٧٤٧ r10 = this.f١١٨٨٣.f٥٧٧٢;
                        if (r10 != null) {
                            r10.showDialogFragment((AbstractC١٤٥٣) C٢٤٣٣.m٨٢٩٩(BaseUrl.getGameTurntableRuleUrl()));
                            return;
                        }
                        return;
                    case 3:
                        AbstractC٣٧٤٧ r11 = this.f١١٨٨٣.f٥٧٧٢;
                        if (r11 != null) {
                            r11.showDialogFragment((AbstractC١٤٥٣) C٢٤٣٣.m٨٢٩٩(BaseUrl.getGameTurntableRankUrl()));
                            return;
                        }
                        return;
                    case 4:
                        TurntableCreateDialog turntableCreateDialog3 = this.f١١٨٨٣;
                        RecyclerView recyclerView3 = turntableCreateDialog3.f٥٧٧٥;
                        if (recyclerView3 == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ओठउख(recyclerView3, !(recyclerView3.getVisibility() == 0));
                        RecyclerView recyclerView4 = turntableCreateDialog3.f٥٧٧٣;
                        if (recyclerView4 != null) {
                            ॺलऎऑ.ङछॿश(recyclerView4);
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 5:
                        TurntableCreateDialog turntableCreateDialog4 = this.f١١٨٨٣;
                        RecyclerView recyclerView5 = turntableCreateDialog4.f٥٧٧٥;
                        if (recyclerView5 == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ङछॿश(recyclerView5);
                        RecyclerView recyclerView6 = turntableCreateDialog4.f٥٧٧٣;
                        if (recyclerView6 != null) {
                            ॺलऎऑ.ओठउख(recyclerView6, !(recyclerView6.getVisibility() == 0));
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 6:
                        TurntableCreateDialog turntableCreateDialog5 = this.f١١٨٨٣;
                        AbstractC٣٧٤٧ r0 = turntableCreateDialog5.f٥٧٧٢;
                        if (r0 != null) {
                            String str = turntableCreateDialog5.f٥٧٧٦;
                            String str2 = turntableCreateDialog5.f٥٧٨٠;
                            boolean z = turntableCreateDialog5.f٥٧٧٩;
                            ((BaseRoomDetailPresenter) r0.getMvpPresenter()).f٦٠٣٤.getClass();
                            if (C١٦٢٧.m٥٥٩٥() != null) {
                                r0.getDialogManager().अधबह();
                                BaseRoomDetailPresenter baseRoomDetailPresenter = (BaseRoomDetailPresenter) r0.getMvpPresenter();
                                long j = r0.f١٣٤٠٩;
                                ((BaseRoomDetailPresenter) r0.getMvpPresenter()).f٦٠٣٤.getClass();
                                baseRoomDetailPresenter.m٥٦٩٠(j, C١٦٢٧.m٥٥٩٥().getRoomId(), str, str2, z);
                            }
                        }
                        turntableCreateDialog5.m٥٤٥٧();
                        turntableCreateDialog5.dismiss();
                        return;
                    default:
                        TurntableCreateDialog turntableCreateDialog6 = this.f١١٨٨٣;
                        boolean z2 = turntableCreateDialog6.f٥٧٧٩;
                        turntableCreateDialog6.f٥٧٧٩ = !z2;
                        AppCompatImageView appCompatImageView5 = turntableCreateDialog6.f٥٧٦٤;
                        if (appCompatImageView5 != null) {
                            appCompatImageView5.setImageResource(!z2 ? R.mipmap.js : R.mipmap.jx);
                            return;
                        } else {
                            Intrinsics.थछबॼ("icSelected");
                            throw null;
                        }
                }
            }
        });
        AppCompatImageView appCompatImageView5 = this.f٥٧٧٠;
        if (appCompatImageView5 == null) {
            Intrinsics.थछबॼ("btnStart");
            throw null;
        }
        final int i7 = 6;
        appCompatImageView5.setOnClickListener(new View.OnClickListener(this) { // from class: ढठफ़ऌ.ओथऱछ

            public final /* synthetic */ TurntableCreateDialog f١١٨٨٣;

            {
                this.f١١٨٨٣ = this;
            }

            public final void onClick(View view) {
                switch (i7) {
                    case 0:
                        TurntableCreateDialog turntableCreateDialog = this.f١١٨٨٣;
                        RecyclerView recyclerView = turntableCreateDialog.f٥٧٧٥;
                        if (recyclerView == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ङछॿश(recyclerView);
                        RecyclerView recyclerView2 = turntableCreateDialog.f٥٧٧٣;
                        if (recyclerView2 != null) {
                            ॺलऎऑ.ङछॿश(recyclerView2);
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 1:
                        TurntableCreateDialog turntableCreateDialog2 = this.f١١٨٨٣;
                        turntableCreateDialog2.m٥٤٥٧();
                        turntableCreateDialog2.dismiss();
                        return;
                    case 2:
                        AbstractC٣٧٤٧ r10 = this.f١١٨٨٣.f٥٧٧٢;
                        if (r10 != null) {
                            r10.showDialogFragment((AbstractC١٤٥٣) C٢٤٣٣.m٨٢٩٩(BaseUrl.getGameTurntableRuleUrl()));
                            return;
                        }
                        return;
                    case 3:
                        AbstractC٣٧٤٧ r11 = this.f١١٨٨٣.f٥٧٧٢;
                        if (r11 != null) {
                            r11.showDialogFragment((AbstractC١٤٥٣) C٢٤٣٣.m٨٢٩٩(BaseUrl.getGameTurntableRankUrl()));
                            return;
                        }
                        return;
                    case 4:
                        TurntableCreateDialog turntableCreateDialog3 = this.f١١٨٨٣;
                        RecyclerView recyclerView3 = turntableCreateDialog3.f٥٧٧٥;
                        if (recyclerView3 == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ओठउख(recyclerView3, !(recyclerView3.getVisibility() == 0));
                        RecyclerView recyclerView4 = turntableCreateDialog3.f٥٧٧٣;
                        if (recyclerView4 != null) {
                            ॺलऎऑ.ङछॿश(recyclerView4);
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 5:
                        TurntableCreateDialog turntableCreateDialog4 = this.f١١٨٨٣;
                        RecyclerView recyclerView5 = turntableCreateDialog4.f٥٧٧٥;
                        if (recyclerView5 == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ङछॿश(recyclerView5);
                        RecyclerView recyclerView6 = turntableCreateDialog4.f٥٧٧٣;
                        if (recyclerView6 != null) {
                            ॺलऎऑ.ओठउख(recyclerView6, !(recyclerView6.getVisibility() == 0));
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 6:
                        TurntableCreateDialog turntableCreateDialog5 = this.f١١٨٨٣;
                        AbstractC٣٧٤٧ r0 = turntableCreateDialog5.f٥٧٧٢;
                        if (r0 != null) {
                            String str = turntableCreateDialog5.f٥٧٧٦;
                            String str2 = turntableCreateDialog5.f٥٧٨٠;
                            boolean z = turntableCreateDialog5.f٥٧٧٩;
                            ((BaseRoomDetailPresenter) r0.getMvpPresenter()).f٦٠٣٤.getClass();
                            if (C١٦٢٧.m٥٥٩٥() != null) {
                                r0.getDialogManager().अधबह();
                                BaseRoomDetailPresenter baseRoomDetailPresenter = (BaseRoomDetailPresenter) r0.getMvpPresenter();
                                long j = r0.f١٣٤٠٩;
                                ((BaseRoomDetailPresenter) r0.getMvpPresenter()).f٦٠٣٤.getClass();
                                baseRoomDetailPresenter.m٥٦٩٠(j, C١٦٢٧.m٥٥٩٥().getRoomId(), str, str2, z);
                            }
                        }
                        turntableCreateDialog5.m٥٤٥٧();
                        turntableCreateDialog5.dismiss();
                        return;
                    default:
                        TurntableCreateDialog turntableCreateDialog6 = this.f١١٨٨٣;
                        boolean z2 = turntableCreateDialog6.f٥٧٧٩;
                        turntableCreateDialog6.f٥٧٧٩ = !z2;
                        AppCompatImageView appCompatImageView6 = turntableCreateDialog6.f٥٧٦٤;
                        if (appCompatImageView6 != null) {
                            appCompatImageView6.setImageResource(!z2 ? R.mipmap.js : R.mipmap.jx);
                            return;
                        } else {
                            Intrinsics.थछबॼ("icSelected");
                            throw null;
                        }
                }
            }
        });
        LinearLayout linearLayout = this.f٥٧٦٩;
        if (linearLayout == null) {
            Intrinsics.थछबॼ("btnJoin");
            throw null;
        }
        final int i8 = 7;
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: ढठफ़ऌ.ओथऱछ

            public final /* synthetic */ TurntableCreateDialog f١١٨٨٣;

            {
                this.f١١٨٨٣ = this;
            }

            public final void onClick(View view) {
                switch (i8) {
                    case 0:
                        TurntableCreateDialog turntableCreateDialog = this.f١١٨٨٣;
                        RecyclerView recyclerView = turntableCreateDialog.f٥٧٧٥;
                        if (recyclerView == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ङछॿश(recyclerView);
                        RecyclerView recyclerView2 = turntableCreateDialog.f٥٧٧٣;
                        if (recyclerView2 != null) {
                            ॺलऎऑ.ङछॿश(recyclerView2);
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 1:
                        TurntableCreateDialog turntableCreateDialog2 = this.f١١٨٨٣;
                        turntableCreateDialog2.m٥٤٥٧();
                        turntableCreateDialog2.dismiss();
                        return;
                    case 2:
                        AbstractC٣٧٤٧ r10 = this.f١١٨٨٣.f٥٧٧٢;
                        if (r10 != null) {
                            r10.showDialogFragment((AbstractC١٤٥٣) C٢٤٣٣.m٨٢٩٩(BaseUrl.getGameTurntableRuleUrl()));
                            return;
                        }
                        return;
                    case 3:
                        AbstractC٣٧٤٧ r11 = this.f١١٨٨٣.f٥٧٧٢;
                        if (r11 != null) {
                            r11.showDialogFragment((AbstractC١٤٥٣) C٢٤٣٣.m٨٢٩٩(BaseUrl.getGameTurntableRankUrl()));
                            return;
                        }
                        return;
                    case 4:
                        TurntableCreateDialog turntableCreateDialog3 = this.f١١٨٨٣;
                        RecyclerView recyclerView3 = turntableCreateDialog3.f٥٧٧٥;
                        if (recyclerView3 == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ओठउख(recyclerView3, !(recyclerView3.getVisibility() == 0));
                        RecyclerView recyclerView4 = turntableCreateDialog3.f٥٧٧٣;
                        if (recyclerView4 != null) {
                            ॺलऎऑ.ङछॿश(recyclerView4);
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 5:
                        TurntableCreateDialog turntableCreateDialog4 = this.f١١٨٨٣;
                        RecyclerView recyclerView5 = turntableCreateDialog4.f٥٧٧٥;
                        if (recyclerView5 == null) {
                            Intrinsics.थछबॼ("rvEntranceFee");
                            throw null;
                        }
                        ॺलऎऑ.ङछॿश(recyclerView5);
                        RecyclerView recyclerView6 = turntableCreateDialog4.f٥٧٧٣;
                        if (recyclerView6 != null) {
                            ॺलऎऑ.ओठउख(recyclerView6, !(recyclerView6.getVisibility() == 0));
                            return;
                        } else {
                            Intrinsics.थछबॼ("rvMaxPlayer");
                            throw null;
                        }
                    case 6:
                        TurntableCreateDialog turntableCreateDialog5 = this.f١١٨٨٣;
                        AbstractC٣٧٤٧ r0 = turntableCreateDialog5.f٥٧٧٢;
                        if (r0 != null) {
                            String str = turntableCreateDialog5.f٥٧٧٦;
                            String str2 = turntableCreateDialog5.f٥٧٨٠;
                            boolean z = turntableCreateDialog5.f٥٧٧٩;
                            ((BaseRoomDetailPresenter) r0.getMvpPresenter()).f٦٠٣٤.getClass();
                            if (C١٦٢٧.m٥٥٩٥() != null) {
                                r0.getDialogManager().अधबह();
                                BaseRoomDetailPresenter baseRoomDetailPresenter = (BaseRoomDetailPresenter) r0.getMvpPresenter();
                                long j = r0.f١٣٤٠٩;
                                ((BaseRoomDetailPresenter) r0.getMvpPresenter()).f٦٠٣٤.getClass();
                                baseRoomDetailPresenter.m٥٦٩٠(j, C١٦٢٧.m٥٥٩٥().getRoomId(), str, str2, z);
                            }
                        }
                        turntableCreateDialog5.m٥٤٥٧();
                        turntableCreateDialog5.dismiss();
                        return;
                    default:
                        TurntableCreateDialog turntableCreateDialog6 = this.f١١٨٨٣;
                        boolean z2 = turntableCreateDialog6.f٥٧٧٩;
                        turntableCreateDialog6.f٥٧٧٩ = !z2;
                        AppCompatImageView appCompatImageView6 = turntableCreateDialog6.f٥٧٦٤;
                        if (appCompatImageView6 != null) {
                            appCompatImageView6.setImageResource(!z2 ? R.mipmap.js : R.mipmap.jx);
                            return;
                        } else {
                            Intrinsics.थछबॼ("icSelected");
                            throw null;
                        }
                }
            }
        });
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final int mo١١٣٩٩() {
        return R.layout.fq;
    }
}