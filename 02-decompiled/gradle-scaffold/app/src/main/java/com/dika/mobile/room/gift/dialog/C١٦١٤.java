package com.dika.mobile.room.gift.dialog;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.dika.mobile.base.fragment.AbstractC١٤٤٦;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.gift.LuckyDrawGetRewardItemInfo;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import kotlin.Metadata;
import kotlin.Unit;

@Metadata
public final class C١٦١٤ extends AbstractC١٤٤٦ {

    public final int f٥٩٠٣ = AbstractC١٢٩٥.m٣٥١١(120.0f);

    public LuckyDrawGetRewardItemInfo f٥٩٠٤;

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final void mo١١٣٧٨(Window window) {
        window.setLayout(-1, -2);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final void mo١١٣٩٧(View view) {
        DrawableTextView drawableTextViewFindViewById;
        TextView textViewFindViewById;
        if (view != null && (textViewFindViewById = view.findViewById(R.id.je)) != null) {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(textViewFindViewById, new C١٦١٣(this, 0));
        }
        LuckyDrawGetRewardItemInfo luckyDrawGetRewardItemInfo = this.f٥٩٠٤;
        if (luckyDrawGetRewardItemInfo != null) {
            ImageView imageView = view != null ? (ImageView) view.findViewById(R.id.ic_icon) : null;
            String str = luckyDrawGetRewardItemInfo.icon;
            int i = this.f٥٩٠٣;
            com.tongdaxing.erban.libcommon.glide.रझॵऋ.ओठउख(imageView, str, i, i);
            com.tongdaxing.erban.libcommon.glide.रझॵऋ.थछबॼ(view != null ? (ImageView) view.findViewById(R.id.a2o) : null, AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.bg_lucky_draw_reward_dec));
            if (view == null || (drawableTextViewFindViewById = view.findViewById(R.id.bc7)) == null) {
                return;
            }
            drawableTextViewFindViewById.setText(String.valueOf(luckyDrawGetRewardItemInfo.goldValue));
        }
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
        LuckyDrawGetRewardItemInfo luckyDrawGetRewardItemInfo = (LuckyDrawGetRewardItemInfo) JsonParser.fromJson(str, LuckyDrawGetRewardItemInfo.class);
        this.f٥٩٠٤ = luckyDrawGetRewardItemInfo;
        if (luckyDrawGetRewardItemInfo == null) {
            dismiss();
            Unit unit = Unit.ओथऱछ;
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final int mo١١٣٩٩() {
        return R.layout.f2;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٤٦
    public final void mo١١٣٧١() {
    }
}