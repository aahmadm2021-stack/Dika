package com.dika.mobile.ui.me.user.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.dika.mobile.base.fragment.AbstractC١٤٥١;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.base.षग़य़ख;
import com.tongdaxing.erban.libcommon.glide.रझॵऋ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.user.MedalDetailInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_core.manager.svg.SVGAParserManager;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p١٣٦.ViewOnClickListenerC٣١٣٥;
import p١٨٩.InterfaceC٣٣٨٧;

@CreatePresenter(MinePresenter.class)
@Metadata
public final class MedalInfoDetailDialog extends AbstractC١٤٥١<InterfaceC٣٣٨٧, MinePresenter> implements InterfaceC٣٣٨٧ {

    public TextView f٦٧٣٦;

    public int f٦٧٣٧;

    public SVGAImageView f٦٧٣٨;

    public String f٦٧٣٩ = "";

    public TextView f٦٧٤٠;

    public DrawableTextView f٦٧٤١;

    public long f٦٧٤٢;

    public View f٦٧٤٣;

    public int f٦٧٤٤;

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void onDestroyView() {
        super.onDestroyView();
        SVGAImageView sVGAImageView = this.f٦٧٣٨;
        if (sVGAImageView != null) {
            SVGAExtKt.release$default(sVGAImageView, false, 1, (Object) null);
        } else {
            Intrinsics.थछबॼ("ivMedal");
            throw null;
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠١() {
        if (this.f٦٧٣٩.length() == 0) {
            dismiss();
            return;
        }
        ((MinePresenter) ((षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٦٠٨٨(this.f٦٧٤٤, this.f٦٧٤٢, this.f٦٧٣٩);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.f3;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٣(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f٦٧٣٨ = view.findViewById(R.id.a_u);
        this.f٦٧٤٠ = view.findViewById(R.id.b8b);
        this.f٦٧٣٦ = view.findViewById(R.id.bas);
        this.f٦٧٤١ = view.findViewById(R.id.b51);
        this.f٦٧٤٣ = view.findViewById(R.id.asm);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٤() {
        return 0;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٥(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "arguments");
        this.f٦٧٤٢ = bundle.getLong("UID");
        this.f٦٧٣٩ = bundle.getString("MEDAL_ID", "");
        this.f٦٧٤٤ = bundle.getInt("MEDAL_GRADE", 0);
        this.f٦٧٣٧ = bundle.getInt("MEDAL_TYPE");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٢١(MedalDetailInfo medalDetailInfo) {
        Intrinsics.checkNotNullParameter(medalDetailInfo, "detailInfo");
        TextView textView = this.f٦٧٤٠;
        if (textView == null) {
            Intrinsics.थछबॼ("tvName");
            throw null;
        }
        textView.setText(medalDetailInfo.getName());
        DrawableTextView drawableTextView = this.f٦٧٤١;
        if (drawableTextView == null) {
            Intrinsics.थछबॼ("dtDesc");
            throw null;
        }
        drawableTextView.setText(medalDetailInfo.getDetail());
        if (this.f٦٧٣٧ == 1 || medalDetailInfo.getTime() <= 0 || !((MinePresenter) ((षग़य़ख) this).ॿशऔठ.ओथऱछ()).isMyself(this.f٦٧٤٢)) {
            TextView textView2 = this.f٦٧٣٦;
            if (textView2 == null) {
                Intrinsics.थछबॼ("tvTime");
                throw null;
            }
            textView2.setVisibility(4);
        } else {
            TextView textView3 = this.f٦٧٣٦;
            if (textView3 == null) {
                Intrinsics.थछबॼ("tvTime");
                throw null;
            }
            textView3.setVisibility(0);
            String string = this.f٤١٩٣.getString(R.string.medal_out_time, new Object[]{TimeUtils.getDateTimeString(medalDetailInfo.getTime(), "yyyy-MM-dd")});
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            TextView textView4 = this.f٦٧٣٦;
            if (textView4 == null) {
                Intrinsics.थछबॼ("tvTime");
                throw null;
            }
            textView4.setText(string);
        }
        if (TextUtils.isEmpty(medalDetailInfo.getVggUrl())) {
            SVGAImageView sVGAImageView = this.f٦٧٣٨;
            if (sVGAImageView != null) {
                रझॵऋ.इरउच(sVGAImageView, medalDetailInfo.getUrl(), 320);
                return;
            } else {
                Intrinsics.थछबॼ("ivMedal");
                throw null;
            }
        }
        int dimensionPixelOffset = (int) (((double) getResources().getDimensionPixelOffset(R.dimen.h6)) * 0.5d);
        SVGAImageView sVGAImageView2 = this.f٦٧٣٨;
        if (sVGAImageView2 != null) {
            SVGAExtKt.loadValueWithDynamic$default(sVGAImageView2, medalDetailInfo.getMedalCustomize(), medalDetailInfo.getVggUrl(), true, false, (SVGAParserManager.SVGAParserManagerCallback) null, dimensionPixelOffset, dimensionPixelOffset, 0, 152, (Object) null);
        } else {
            Intrinsics.थछबॼ("ivMedal");
            throw null;
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٧() {
        View view = this.f٦٧٤٣;
        if (view != null) {
            view.setOnClickListener(new ViewOnClickListenerC٣١٣٥(this, 16));
        } else {
            Intrinsics.थछबॼ("rootView");
            throw null;
        }
    }
}