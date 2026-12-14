package com.dika.mobile.room.gift.dialog;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.dika.mobile.base.fragment.AbstractC١٤٤٦;
import com.dika.mobile.room.dialog.C١٥٩٥;
import com.dika.mobile.room.gift.adapter.LuckyDrawRewardAdapter;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.gift.LuckyDrawGetRewardInfo;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;

@Metadata
public final class C١٦٢٢ extends AbstractC١٤٤٦ {

    public List f٥٩١٨;

    public final Object f٥٩١٩ = kotlin.ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C١٥٩٥(2));

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final void mo١١٣٧٨(Window window) {
        window.setLayout(-1, -2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final void mo١١٣٩٧(View view) {
        TextView textViewFindViewById;
        if (view != null && (textViewFindViewById = view.findViewById(R.id.je)) != null) {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(textViewFindViewById, new C١٦١٧(this, 0));
        }
        RecyclerView recyclerViewFindViewById = view != null ? view.findViewById(R.id.atn) : null;
        ?? r0 = this.f٥٩١٩;
        if (recyclerViewFindViewById != null) {
            recyclerViewFindViewById.getContext();
            recyclerViewFindViewById.setLayoutManager(new GridLayoutManager(3));
            recyclerViewFindViewById.addItemDecoration(new SpacingDecoration(recyclerViewFindViewById.getResources().getDimensionPixelOffset(R.dimen.dp_4), recyclerViewFindViewById.getResources().getDimensionPixelOffset(R.dimen.dp_5), false));
            recyclerViewFindViewById.setAdapter((LuckyDrawRewardAdapter) r0.getValue());
            recyclerViewFindViewById.setHasFixedSize(true);
        }
        ((LuckyDrawRewardAdapter) r0.getValue()).setNewData(this.f٥٩١٨);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final boolean mo١١٣٩٨() {
        return true;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final void mo١١٣٦٩(Bundle bundle) {
        String string;
        String str = "";
        if (bundle != null && (string = bundle.getString("data", "")) != null) {
            str = string;
        }
        LuckyDrawGetRewardInfo luckyDrawGetRewardInfo = (LuckyDrawGetRewardInfo) JsonParser.fromJson(str, LuckyDrawGetRewardInfo.class);
        List list = luckyDrawGetRewardInfo != null ? luckyDrawGetRewardInfo.results : null;
        this.f٥٩١٨ = list;
        if (list == null || list.isEmpty()) {
            dismiss();
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final int mo١١٣٩٩() {
        return R.layout.ez;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final void mo١١٣٧١() {
    }
}