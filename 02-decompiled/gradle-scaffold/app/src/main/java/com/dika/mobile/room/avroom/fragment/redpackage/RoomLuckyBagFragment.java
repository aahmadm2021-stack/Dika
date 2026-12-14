package com.dika.mobile.room.avroom.fragment.redpackage;

import androidx.appcompat.widget.AppCompatTextView;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥;
import com.dika.mobile.presenter.redpackage.IRedPackageView;
import com.dika.mobile.presenter.redpackage.RedPackagePresenter;
import com.dika.mobile.room.avroom.widget.redpackage.LuckyBagTypeView;
import com.juxiao.androidx.widget.षग़य़ख;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.xchat_core.R;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p٠٤٩.C٢٦٧٧;
import p١٥٢.AbstractC٣١٩٠;
import ऱॠटऄ.ॺलऎऑ;

@CreatePresenter(RedPackagePresenter.class)
@Metadata
public final class RoomLuckyBagFragment extends AbstractKeyEventCallbackC١٤٤٥<IRedPackageView, RedPackagePresenter> implements IRedPackageView {

    public static final /* synthetic */ ऴइवम[] f٤٦٠٣;

    public static final ॺलऎऑ f٤٦٠٤;

    public final थछबॼ f٤٦٠٥ = new थछबॼ();

    public LuckyBagTypeView f٤٦٠٦;

    public AppCompatTextView f٤٦٠٧;

    public AppCompatTextView f٤٦٠٨;

    public LuckyBagTypeView f٤٦٠٩;

    static {
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(RoomLuckyBagFragment.class, "_roomDelegate", "get_roomDelegate()Lcom/dika/mobile/room/dialog/packet/RoomLuckyBagDialogDelegate;", 0);
        छऎएध.ओथऱछ.getClass();
        f٤٦٠٣ = new ऴइवम[]{mutablePropertyReference1Impl};
        f٤٦٠٤ = new ॺलऎऑ(21);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.hg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initiate() {
        LuckyBagTypeView luckyBagTypeView = this.f٤٦٠٩;
        if (luckyBagTypeView != null) {
            luckyBagTypeView.setupLuckyBagTypeView(((RedPackagePresenter) getMvpPresenter()).getLuckyBagNum());
        }
        List<String> roomLuckyBagGolds = ((RedPackagePresenter) getMvpPresenter()).getRoomLuckyBagGolds();
        LuckyBagTypeView luckyBagTypeView2 = this.f٤٦٠٦;
        if (luckyBagTypeView2 != null) {
            luckyBagTypeView2.setupLuckyBagTypeView(roomLuckyBagGolds);
        }
        AppCompatTextView appCompatTextView = this.f٤٦٠٨;
        if (appCompatTextView != null) {
            Locale locale = Locale.US;
            String string = getString(R.string.tv_send_redpackage_handing_fee_tips);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            appCompatTextView.setText(AbstractC٣١٩٠.m٩٧٩٩(new Object[]{Integer.valueOf(((RedPackagePresenter) getMvpPresenter()).doCalculateHandingFee((String) roomLuckyBagGolds.get(0)))}, 1, locale, string, "format(...)"));
        }
    }

    public final void onFindViews() {
        this.f٤٦٠٦ = this.mView.findViewById(R.id.agg);
        this.f٤٦٠٩ = this.mView.findViewById(R.id.agh);
        this.f٤٦٠٨ = this.mView.findViewById(R.id.b6w);
        this.f٤٦٠٧ = this.mView.findViewById(R.id.b_y);
    }

    public final void onSetListener() {
        AppCompatTextView appCompatTextView = this.f٤٦٠٧;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new षग़य़ख(this, 16));
        }
        LuckyBagTypeView luckyBagTypeView = this.f٤٦٠٦;
        if (luckyBagTypeView != null) {
            luckyBagTypeView.setOnItemSelectListener(new C٢٦٧٧(this));
        }
    }
}