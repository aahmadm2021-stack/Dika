package com.dika.mobile.room.egg;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.work.impl.model.C١٠٥٨;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤;
import com.dika.mobile.presenter.egg.IPlantBeanView;
import com.dika.mobile.presenter.egg.PlantBeanPresenter;
import com.dika.mobile.room.egg.PlantBeansDialog;
import com.dika.mobile.room.egg.adapter.PlantRewardRecordAdapter;
import com.dika.mobile.ui.wallet.activity.WalletHalfScreenActivity;
import com.hi.dhl.binding.databind.षग़य़ख;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.DialogPlantBeanBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.gift.EggGiftInfo;
import com.tongdaxing.xchat_core.bean.room.DrawCfg;
import com.tongdaxing.xchat_core.pay.IPayCore;
import com.tongdaxing.xchat_core.pay.IPayCoreClient;
import com.tongdaxing.xchat_core.pay.bean.WalletInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.io.Serializable;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p٠١٨.AbstractC٢٤٤٠;
import p٠٢٩.C٢٥٥٨;
import p٠٤٩.C٢٦٧٧;
import p٠٧٥.C٢٨٢٢;
import p٠٧٥.C٢٨٢٥;
import p١٣٦.C٣١٣٣;
import p١٥٢.AbstractC٣١٩٠;
import p٢١١.C٣٥١٠;
import p٢٤٢.C٣٦٨٥;
import णडहऐ.ओथऱछ;

@CreatePresenter(PlantBeanPresenter.class)
@Metadata
public final class PlantBeansDialog extends AbstractKeyEventCallbackC١٤٤٤<IPlantBeanView, PlantBeanPresenter> implements IPlantBeanView {

    public static final /* synthetic */ ऴइवम[] f٥٨٥٩;

    public static final C٣٥١٠ f٥٨٦٠;

    public C٢٨٢٢ f٥٨٦١;

    public boolean f٥٨٦٢;

    public int f٥٨٦٣;

    public double f٥٨٦٤;

    public boolean f٥٨٦٥;

    public final षग़य़ख f٥٨٦٦ = new षग़य़ख(DialogPlantBeanBinding.class, this);

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(PlantBeansDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogPlantBeanBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٥٨٥٩ = new ऴइवम[]{propertyReference1Impl};
        f٥٨٦٠ = new C٣٥١٠();
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final int getRootLayoutId() {
        return R.layout.f_;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initiate() {
        CoreManager.getCore(IPayCore.class).getWalletInfo();
        WalletInfo currentWalletInfo = CoreManager.getCore(IPayCore.class).getCurrentWalletInfo();
        this.f٥٨٦٤ = currentWalletInfo != null ? currentWalletInfo.getGoldNum() : 0.0d;
        TextView textView = m٥٤٩٧().tvGold;
        Locale locale = Locale.US;
        String string = getString(R.string.gold_num_text_mantissa_0);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        textView.setText(AbstractC٣١٩٠.m٩٧٩٩(new Object[]{Double.valueOf(this.f٥٨٦٤)}, 1, locale, string, "format(...)"));
        this.f٥٨٦٢ = ((Boolean) C١٠٥٨.m٣٠٥٤(Boolean.TRUE, "KEY_PLANT_BEAN_ANIM")).booleanValue();
        m٥٤٩٧().tvAnimSetting.setSelected(!this.f٥٨٦٢);
        ((PlantBeanPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).getPoundCfg();
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final void onDestroyView() {
        C١٠٥٨.m٣٠٧٠("KEY_PLANT_BEAN_ANIM", Boolean.valueOf(this.f٥٨٦٢));
        if (m٥٤٩٧().svgaSeed != null) {
            SVGAImageView sVGAImageView = m٥٤٩٧().svgaSeed;
            sVGAImageView.setCallback((com.opensource.svgaplayer.षग़य़ख) null);
            sVGAImageView.ञड़ख़ॡ();
            sVGAImageView.ङछॿश();
        }
        super.onDestroyView();
    }

    @CoreEvent(coreClientClass = IPayCoreClient.class)
    public final void onGetWalletInfo(WalletInfo walletInfo) {
        m٥٥٠٠(walletInfo);
    }

    public final void onResume() {
        super.onResume();
        CoreManager.getCore(IPayCore.class).getWalletInfo();
    }

    public final void onSetListener() {
        final int i = 0;
        m٥٤٩٧().ivRechargeBg.setOnClickListener(new View.OnClickListener(this) { // from class: ग़ख़वॻ.ओथऱछ

            public final /* synthetic */ PlantBeansDialog f١٣٦١٢;

            {
                this.f١٣٦١٢ = this;
            }

            public final void onClick(View view) throws IllegalStateException {
                PlantBeansDialog plantBeansDialog = this.f١٣٦١٢;
                switch (i) {
                    case 0:
                        C٣٥١٠ r0 = PlantBeansDialog.f٥٨٦٠;
                        int i2 = WalletHalfScreenActivity.f٦٩٦٨;
                        Context context = plantBeansDialog.f٤١٧٩;
                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                        ओथऱछ.भधगप(context, 0, 14);
                        plantBeansDialog.m٥٤٩٨();
                        break;
                    case 1:
                        C٣٥١٠ r1 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(0);
                        break;
                    case 2:
                        C٣٥١٠ r5 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 3:
                        C٣٥١٠ r6 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 4:
                        C٣٥١٠ r7 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٧().tvAnimSetting.setSelected(!plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected());
                        plantBeansDialog.f٥٨٦٢ = !plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected();
                        break;
                    case 5:
                        C٣٥١٠ r8 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(1);
                        break;
                    case 6:
                        C٣٥١٠ r9 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(2);
                        break;
                    case 7:
                        C٣٥١٠ r10 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(4);
                        break;
                    case 8:
                        C٣٥١٠ r11 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(5);
                        break;
                    case 9:
                        C٣٥١٠ r12 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(3);
                        break;
                    case 10:
                        C٣٥١٠ r13 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(2);
                        break;
                    default:
                        C٣٥١٠ r14 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(1);
                        break;
                }
            }
        });
        final int i2 = 5;
        m٥٤٩٧().ivNutritionOnce.setOnClickListener(new View.OnClickListener(this) { // from class: ग़ख़वॻ.ओथऱछ

            public final /* synthetic */ PlantBeansDialog f١٣٦١٢;

            {
                this.f١٣٦١٢ = this;
            }

            public final void onClick(View view) throws IllegalStateException {
                PlantBeansDialog plantBeansDialog = this.f١٣٦١٢;
                switch (i2) {
                    case 0:
                        C٣٥١٠ r0 = PlantBeansDialog.f٥٨٦٠;
                        int i3 = WalletHalfScreenActivity.f٦٩٦٨;
                        Context context = plantBeansDialog.f٤١٧٩;
                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                        ओथऱछ.भधगप(context, 0, 14);
                        plantBeansDialog.m٥٤٩٨();
                        break;
                    case 1:
                        C٣٥١٠ r1 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(0);
                        break;
                    case 2:
                        C٣٥١٠ r5 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 3:
                        C٣٥١٠ r6 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 4:
                        C٣٥١٠ r7 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٧().tvAnimSetting.setSelected(!plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected());
                        plantBeansDialog.f٥٨٦٢ = !plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected();
                        break;
                    case 5:
                        C٣٥١٠ r8 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(1);
                        break;
                    case 6:
                        C٣٥١٠ r9 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(2);
                        break;
                    case 7:
                        C٣٥١٠ r10 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(4);
                        break;
                    case 8:
                        C٣٥١٠ r11 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(5);
                        break;
                    case 9:
                        C٣٥١٠ r12 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(3);
                        break;
                    case 10:
                        C٣٥١٠ r13 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(2);
                        break;
                    default:
                        C٣٥١٠ r14 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(1);
                        break;
                }
            }
        });
        final int i3 = 6;
        m٥٤٩٧().ivNutrition10Times.setOnClickListener(new View.OnClickListener(this) { // from class: ग़ख़वॻ.ओथऱछ

            public final /* synthetic */ PlantBeansDialog f١٣٦١٢;

            {
                this.f١٣٦١٢ = this;
            }

            public final void onClick(View view) throws IllegalStateException {
                PlantBeansDialog plantBeansDialog = this.f١٣٦١٢;
                switch (i3) {
                    case 0:
                        C٣٥١٠ r0 = PlantBeansDialog.f٥٨٦٠;
                        int i4 = WalletHalfScreenActivity.f٦٩٦٨;
                        Context context = plantBeansDialog.f٤١٧٩;
                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                        ओथऱछ.भधगप(context, 0, 14);
                        plantBeansDialog.m٥٤٩٨();
                        break;
                    case 1:
                        C٣٥١٠ r1 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(0);
                        break;
                    case 2:
                        C٣٥١٠ r5 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 3:
                        C٣٥١٠ r6 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 4:
                        C٣٥١٠ r7 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٧().tvAnimSetting.setSelected(!plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected());
                        plantBeansDialog.f٥٨٦٢ = !plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected();
                        break;
                    case 5:
                        C٣٥١٠ r8 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(1);
                        break;
                    case 6:
                        C٣٥١٠ r9 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(2);
                        break;
                    case 7:
                        C٣٥١٠ r10 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(4);
                        break;
                    case 8:
                        C٣٥١٠ r11 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(5);
                        break;
                    case 9:
                        C٣٥١٠ r12 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(3);
                        break;
                    case 10:
                        C٣٥١٠ r13 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(2);
                        break;
                    default:
                        C٣٥١٠ r14 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(1);
                        break;
                }
            }
        });
        final int i4 = 7;
        m٥٤٩٧().ivNutrition50Times.setOnClickListener(new View.OnClickListener(this) { // from class: ग़ख़वॻ.ओथऱछ

            public final /* synthetic */ PlantBeansDialog f١٣٦١٢;

            {
                this.f١٣٦١٢ = this;
            }

            public final void onClick(View view) throws IllegalStateException {
                PlantBeansDialog plantBeansDialog = this.f١٣٦١٢;
                switch (i4) {
                    case 0:
                        C٣٥١٠ r0 = PlantBeansDialog.f٥٨٦٠;
                        int i5 = WalletHalfScreenActivity.f٦٩٦٨;
                        Context context = plantBeansDialog.f٤١٧٩;
                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                        ओथऱछ.भधगप(context, 0, 14);
                        plantBeansDialog.m٥٤٩٨();
                        break;
                    case 1:
                        C٣٥١٠ r1 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(0);
                        break;
                    case 2:
                        C٣٥١٠ r5 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 3:
                        C٣٥١٠ r6 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 4:
                        C٣٥١٠ r7 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٧().tvAnimSetting.setSelected(!plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected());
                        plantBeansDialog.f٥٨٦٢ = !plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected();
                        break;
                    case 5:
                        C٣٥١٠ r8 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(1);
                        break;
                    case 6:
                        C٣٥١٠ r9 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(2);
                        break;
                    case 7:
                        C٣٥١٠ r10 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(4);
                        break;
                    case 8:
                        C٣٥١٠ r11 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(5);
                        break;
                    case 9:
                        C٣٥١٠ r12 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(3);
                        break;
                    case 10:
                        C٣٥١٠ r13 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(2);
                        break;
                    default:
                        C٣٥١٠ r14 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(1);
                        break;
                }
            }
        });
        final int i5 = 8;
        m٥٤٩٧().ivNutrition100Times.setOnClickListener(new View.OnClickListener(this) { // from class: ग़ख़वॻ.ओथऱछ

            public final /* synthetic */ PlantBeansDialog f١٣٦١٢;

            {
                this.f١٣٦١٢ = this;
            }

            public final void onClick(View view) throws IllegalStateException {
                PlantBeansDialog plantBeansDialog = this.f١٣٦١٢;
                switch (i5) {
                    case 0:
                        C٣٥١٠ r0 = PlantBeansDialog.f٥٨٦٠;
                        int i6 = WalletHalfScreenActivity.f٦٩٦٨;
                        Context context = plantBeansDialog.f٤١٧٩;
                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                        ओथऱछ.भधगप(context, 0, 14);
                        plantBeansDialog.m٥٤٩٨();
                        break;
                    case 1:
                        C٣٥١٠ r1 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(0);
                        break;
                    case 2:
                        C٣٥١٠ r5 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 3:
                        C٣٥١٠ r6 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 4:
                        C٣٥١٠ r7 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٧().tvAnimSetting.setSelected(!plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected());
                        plantBeansDialog.f٥٨٦٢ = !plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected();
                        break;
                    case 5:
                        C٣٥١٠ r8 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(1);
                        break;
                    case 6:
                        C٣٥١٠ r9 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(2);
                        break;
                    case 7:
                        C٣٥١٠ r10 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(4);
                        break;
                    case 8:
                        C٣٥١٠ r11 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(5);
                        break;
                    case 9:
                        C٣٥١٠ r12 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(3);
                        break;
                    case 10:
                        C٣٥١٠ r13 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(2);
                        break;
                    default:
                        C٣٥١٠ r14 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(1);
                        break;
                }
            }
        });
        final int i6 = 9;
        m٥٤٩٧().ivRule.setOnClickListener(new View.OnClickListener(this) { // from class: ग़ख़वॻ.ओथऱछ

            public final /* synthetic */ PlantBeansDialog f١٣٦١٢;

            {
                this.f١٣٦١٢ = this;
            }

            public final void onClick(View view) throws IllegalStateException {
                PlantBeansDialog plantBeansDialog = this.f١٣٦١٢;
                switch (i6) {
                    case 0:
                        C٣٥١٠ r0 = PlantBeansDialog.f٥٨٦٠;
                        int i7 = WalletHalfScreenActivity.f٦٩٦٨;
                        Context context = plantBeansDialog.f٤١٧٩;
                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                        ओथऱछ.भधगप(context, 0, 14);
                        plantBeansDialog.m٥٤٩٨();
                        break;
                    case 1:
                        C٣٥١٠ r1 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(0);
                        break;
                    case 2:
                        C٣٥١٠ r5 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 3:
                        C٣٥١٠ r6 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 4:
                        C٣٥١٠ r7 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٧().tvAnimSetting.setSelected(!plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected());
                        plantBeansDialog.f٥٨٦٢ = !plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected();
                        break;
                    case 5:
                        C٣٥١٠ r8 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(1);
                        break;
                    case 6:
                        C٣٥١٠ r9 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(2);
                        break;
                    case 7:
                        C٣٥١٠ r10 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(4);
                        break;
                    case 8:
                        C٣٥١٠ r11 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(5);
                        break;
                    case 9:
                        C٣٥١٠ r12 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(3);
                        break;
                    case 10:
                        C٣٥١٠ r13 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(2);
                        break;
                    default:
                        C٣٥١٠ r14 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(1);
                        break;
                }
            }
        });
        final int i7 = 10;
        m٥٤٩٧().ivRecord.setOnClickListener(new View.OnClickListener(this) { // from class: ग़ख़वॻ.ओथऱछ

            public final /* synthetic */ PlantBeansDialog f١٣٦١٢;

            {
                this.f١٣٦١٢ = this;
            }

            public final void onClick(View view) throws IllegalStateException {
                PlantBeansDialog plantBeansDialog = this.f١٣٦١٢;
                switch (i7) {
                    case 0:
                        C٣٥١٠ r0 = PlantBeansDialog.f٥٨٦٠;
                        int i8 = WalletHalfScreenActivity.f٦٩٦٨;
                        Context context = plantBeansDialog.f٤١٧٩;
                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                        ओथऱछ.भधगप(context, 0, 14);
                        plantBeansDialog.m٥٤٩٨();
                        break;
                    case 1:
                        C٣٥١٠ r1 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(0);
                        break;
                    case 2:
                        C٣٥١٠ r5 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 3:
                        C٣٥١٠ r6 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 4:
                        C٣٥١٠ r7 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٧().tvAnimSetting.setSelected(!plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected());
                        plantBeansDialog.f٥٨٦٢ = !plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected();
                        break;
                    case 5:
                        C٣٥١٠ r8 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(1);
                        break;
                    case 6:
                        C٣٥١٠ r9 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(2);
                        break;
                    case 7:
                        C٣٥١٠ r10 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(4);
                        break;
                    case 8:
                        C٣٥١٠ r11 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(5);
                        break;
                    case 9:
                        C٣٥١٠ r12 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(3);
                        break;
                    case 10:
                        C٣٥١٠ r13 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(2);
                        break;
                    default:
                        C٣٥١٠ r14 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(1);
                        break;
                }
            }
        });
        final int i8 = 11;
        m٥٤٩٧().ivRank.setOnClickListener(new View.OnClickListener(this) { // from class: ग़ख़वॻ.ओथऱछ

            public final /* synthetic */ PlantBeansDialog f١٣٦١٢;

            {
                this.f١٣٦١٢ = this;
            }

            public final void onClick(View view) throws IllegalStateException {
                PlantBeansDialog plantBeansDialog = this.f١٣٦١٢;
                switch (i8) {
                    case 0:
                        C٣٥١٠ r0 = PlantBeansDialog.f٥٨٦٠;
                        int i9 = WalletHalfScreenActivity.f٦٩٦٨;
                        Context context = plantBeansDialog.f٤١٧٩;
                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                        ओथऱछ.भधगप(context, 0, 14);
                        plantBeansDialog.m٥٤٩٨();
                        break;
                    case 1:
                        C٣٥١٠ r1 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(0);
                        break;
                    case 2:
                        C٣٥١٠ r5 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 3:
                        C٣٥١٠ r6 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 4:
                        C٣٥١٠ r7 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٧().tvAnimSetting.setSelected(!plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected());
                        plantBeansDialog.f٥٨٦٢ = !plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected();
                        break;
                    case 5:
                        C٣٥١٠ r8 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(1);
                        break;
                    case 6:
                        C٣٥١٠ r9 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(2);
                        break;
                    case 7:
                        C٣٥١٠ r10 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(4);
                        break;
                    case 8:
                        C٣٥١٠ r11 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(5);
                        break;
                    case 9:
                        C٣٥١٠ r12 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(3);
                        break;
                    case 10:
                        C٣٥١٠ r13 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(2);
                        break;
                    default:
                        C٣٥١٠ r14 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(1);
                        break;
                }
            }
        });
        final int i9 = 1;
        m٥٤٩٧().ivReward.setOnClickListener(new View.OnClickListener(this) { // from class: ग़ख़वॻ.ओथऱछ

            public final /* synthetic */ PlantBeansDialog f١٣٦١٢;

            {
                this.f١٣٦١٢ = this;
            }

            public final void onClick(View view) throws IllegalStateException {
                PlantBeansDialog plantBeansDialog = this.f١٣٦١٢;
                switch (i9) {
                    case 0:
                        C٣٥١٠ r0 = PlantBeansDialog.f٥٨٦٠;
                        int i10 = WalletHalfScreenActivity.f٦٩٦٨;
                        Context context = plantBeansDialog.f٤١٧٩;
                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                        ओथऱछ.भधगप(context, 0, 14);
                        plantBeansDialog.m٥٤٩٨();
                        break;
                    case 1:
                        C٣٥١٠ r1 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(0);
                        break;
                    case 2:
                        C٣٥١٠ r5 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 3:
                        C٣٥١٠ r6 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 4:
                        C٣٥١٠ r7 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٧().tvAnimSetting.setSelected(!plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected());
                        plantBeansDialog.f٥٨٦٢ = !plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected();
                        break;
                    case 5:
                        C٣٥١٠ r8 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(1);
                        break;
                    case 6:
                        C٣٥١٠ r9 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(2);
                        break;
                    case 7:
                        C٣٥١٠ r10 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(4);
                        break;
                    case 8:
                        C٣٥١٠ r11 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(5);
                        break;
                    case 9:
                        C٣٥١٠ r12 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(3);
                        break;
                    case 10:
                        C٣٥١٠ r13 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(2);
                        break;
                    default:
                        C٣٥١٠ r14 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(1);
                        break;
                }
            }
        });
        final int i10 = 2;
        m٥٤٩٧().ivClose.setOnClickListener(new View.OnClickListener(this) { // from class: ग़ख़वॻ.ओथऱछ

            public final /* synthetic */ PlantBeansDialog f١٣٦١٢;

            {
                this.f١٣٦١٢ = this;
            }

            public final void onClick(View view) throws IllegalStateException {
                PlantBeansDialog plantBeansDialog = this.f١٣٦١٢;
                switch (i10) {
                    case 0:
                        C٣٥١٠ r0 = PlantBeansDialog.f٥٨٦٠;
                        int i11 = WalletHalfScreenActivity.f٦٩٦٨;
                        Context context = plantBeansDialog.f٤١٧٩;
                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                        ओथऱछ.भधगप(context, 0, 14);
                        plantBeansDialog.m٥٤٩٨();
                        break;
                    case 1:
                        C٣٥١٠ r1 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(0);
                        break;
                    case 2:
                        C٣٥١٠ r5 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 3:
                        C٣٥١٠ r6 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 4:
                        C٣٥١٠ r7 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٧().tvAnimSetting.setSelected(!plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected());
                        plantBeansDialog.f٥٨٦٢ = !plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected();
                        break;
                    case 5:
                        C٣٥١٠ r8 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(1);
                        break;
                    case 6:
                        C٣٥١٠ r9 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(2);
                        break;
                    case 7:
                        C٣٥١٠ r10 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(4);
                        break;
                    case 8:
                        C٣٥١٠ r11 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(5);
                        break;
                    case 9:
                        C٣٥١٠ r12 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(3);
                        break;
                    case 10:
                        C٣٥١٠ r13 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(2);
                        break;
                    default:
                        C٣٥١٠ r14 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(1);
                        break;
                }
            }
        });
        final int i11 = 3;
        m٥٤٩٧().blankClose.setOnClickListener(new View.OnClickListener(this) { // from class: ग़ख़वॻ.ओथऱछ

            public final /* synthetic */ PlantBeansDialog f١٣٦١٢;

            {
                this.f١٣٦١٢ = this;
            }

            public final void onClick(View view) throws IllegalStateException {
                PlantBeansDialog plantBeansDialog = this.f١٣٦١٢;
                switch (i11) {
                    case 0:
                        C٣٥١٠ r0 = PlantBeansDialog.f٥٨٦٠;
                        int i12 = WalletHalfScreenActivity.f٦٩٦٨;
                        Context context = plantBeansDialog.f٤١٧٩;
                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                        ओथऱछ.भधगप(context, 0, 14);
                        plantBeansDialog.m٥٤٩٨();
                        break;
                    case 1:
                        C٣٥١٠ r1 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(0);
                        break;
                    case 2:
                        C٣٥١٠ r5 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 3:
                        C٣٥١٠ r6 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 4:
                        C٣٥١٠ r7 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٧().tvAnimSetting.setSelected(!plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected());
                        plantBeansDialog.f٥٨٦٢ = !plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected();
                        break;
                    case 5:
                        C٣٥١٠ r8 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(1);
                        break;
                    case 6:
                        C٣٥١٠ r9 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(2);
                        break;
                    case 7:
                        C٣٥١٠ r10 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(4);
                        break;
                    case 8:
                        C٣٥١٠ r11 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(5);
                        break;
                    case 9:
                        C٣٥١٠ r12 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(3);
                        break;
                    case 10:
                        C٣٥١٠ r13 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(2);
                        break;
                    default:
                        C٣٥١٠ r14 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(1);
                        break;
                }
            }
        });
        final int i12 = 4;
        m٥٤٩٧().tvAnimSetting.setOnClickListener(new View.OnClickListener(this) { // from class: ग़ख़वॻ.ओथऱछ

            public final /* synthetic */ PlantBeansDialog f١٣٦١٢;

            {
                this.f١٣٦١٢ = this;
            }

            public final void onClick(View view) throws IllegalStateException {
                PlantBeansDialog plantBeansDialog = this.f١٣٦١٢;
                switch (i12) {
                    case 0:
                        C٣٥١٠ r0 = PlantBeansDialog.f٥٨٦٠;
                        int i13 = WalletHalfScreenActivity.f٦٩٦٨;
                        Context context = plantBeansDialog.f٤١٧٩;
                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                        ओथऱछ.भधगप(context, 0, 14);
                        plantBeansDialog.m٥٤٩٨();
                        break;
                    case 1:
                        C٣٥١٠ r1 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(0);
                        break;
                    case 2:
                        C٣٥١٠ r5 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 3:
                        C٣٥١٠ r6 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.dismiss();
                        break;
                    case 4:
                        C٣٥١٠ r7 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٧().tvAnimSetting.setSelected(!plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected());
                        plantBeansDialog.f٥٨٦٢ = !plantBeansDialog.m٥٤٩٧().tvAnimSetting.isSelected();
                        break;
                    case 5:
                        C٣٥١٠ r8 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(1);
                        break;
                    case 6:
                        C٣٥١٠ r9 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(2);
                        break;
                    case 7:
                        C٣٥١٠ r10 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(4);
                        break;
                    case 8:
                        C٣٥١٠ r11 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٩(5);
                        break;
                    case 9:
                        C٣٥١٠ r12 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(3);
                        break;
                    case 10:
                        C٣٥١٠ r13 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(2);
                        break;
                    default:
                        C٣٥١٠ r14 = PlantBeansDialog.f٥٨٦٠;
                        plantBeansDialog.m٥٤٩٥(1);
                        break;
                }
            }
        });
    }

    @CoreEvent(coreClientClass = IPayCoreClient.class)
    public final void onWalletInfoUpdate(WalletInfo walletInfo) {
        m٥٥٠٠(walletInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.presenter.egg.IPlantBeanView
    public final void refreshGold() {
        double d;
        int i = this.f٥٨٦٣;
        if (i == 1) {
            d = 1000.0d;
        } else if (i == 2) {
            d = 10000.0d;
        } else if (i != 4) {
            d = i != 5 ? 0.0d : 100000.0d;
        } else {
            d = 50000.0d;
        }
        this.f٥٨٦٤ -= d;
        CoreManager.getCore(IPayCore.class).minusGold(d);
        TextView textView = m٥٤٩٧().tvGold;
        Locale locale = Locale.US;
        String string = getString(R.string.gold_num_text_mantissa_0);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        textView.setText(AbstractC٣١٩٠.m٩٧٩٩(new Object[]{Double.valueOf(this.f٥٨٦٤)}, 1, locale, string, "format(...)"));
        CoreManager.getCore(IPayCore.class).getWalletInfo();
    }

    @Override // com.dika.mobile.presenter.egg.IPlantBeanView
    public final void showPoundEggErrorAndToast(String str) {
        toast(str);
        m٥٤٩٨();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.presenter.egg.IPlantBeanView
    public final void showPoundEggReward(List list, boolean z) throws IllegalStateException {
        if (getContext() == null) {
            return;
        }
        if (AbstractC٢٤٤٠.m٨٣٤٨(list)) {
            m٥٤٩٨();
            return;
        }
        if (z) {
            m٥٥٠١(list, true);
            return;
        }
        int i = this.f٥٨٦٣;
        if (i == 3 || i == 1) {
            m٥٥٠١(list, false);
        } else {
            m٥٤٩٦(list);
        }
    }

    @Override // com.dika.mobile.presenter.egg.IPlantBeanView
    public final void showRechargeDialog() {
        int i = WalletHalfScreenActivity.f٦٩٦٨;
        Context context = this.f٤١٧٩;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        ओथऱछ.भधगप(context, 9, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٥٤٩٥(int i) throws IllegalStateException {
        C٢٨٢٥.f١٠٧٩٣.getClass();
        C٢٨٢٥ r0 = new C٢٨٢٥();
        Bundle bundle = new Bundle();
        bundle.putInt("KEY_TYPE", i);
        r0.setArguments(bundle);
        r0.show(getChildFragmentManager(), (String) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٥٤٩٦(List list) throws IllegalStateException {
        m٥٤٩٨();
        C٢٨٢٢ r0 = this.f٥٨٦١;
        if (r0 != null) {
            PlantRewardRecordAdapter plantRewardRecordAdapter = r0.f١٠٧٨٧;
            if (plantRewardRecordAdapter != null) {
                plantRewardRecordAdapter.setNewData(list);
                return;
            }
            return;
        }
        C٣٦٨٥ r1 = C٢٨٢٢.f١٠٧٨٤;
        int i = this.f٥٨٦٣;
        r1.getClass();
        C٢٨٢٢ r2 = new C٢٨٢٢();
        Bundle bundle = new Bundle();
        bundle.putSerializable("KEY_LIST", (Serializable) list);
        bundle.putInt("KEY_TYPE", i);
        r2.setArguments(bundle);
        C٢٦٧٧ r5 = new C٢٦٧٧(this);
        Intrinsics.checkNotNullParameter(r5, "listener");
        r2.f١٠٧٨٥ = r5;
        this.f٥٨٦١ = r2;
        r2.show(getChildFragmentManager(), (String) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DialogPlantBeanBinding m٥٤٩٧() {
        return this.f٥٨٦٦.ओथऱछ(this, f٥٨٥٩[0]);
    }

    public final void m٥٤٩٨() {
        this.f٥٨٦٥ = false;
        Log.d(((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).रझॵऋ, "onLotterySuccess: finishLottery");
    }

    public final void m٥٤٩٩(int i) {
        if (this.f٥٨٦٥) {
            toast(R.string.waiting);
            return;
        }
        this.f٥٨٦٣ = i;
        this.f٥٨٦٥ = true;
        ऴञॡई.ओथऱछ r0 = ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ;
        if (i == 3) {
            ((PlantBeanPresenter) r0.ओथऱछ()).poundEggFree(this.f٥٨٦٢);
        } else {
            ((PlantBeanPresenter) r0.ओथऱछ()).getPoundEggFreeReward(i, this.f٥٨٦٢);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٥٥٠٠(WalletInfo walletInfo) {
        this.f٥٨٦٤ = walletInfo != null ? walletInfo.getGoldNum() : 0.0d;
        TextView textView = m٥٤٩٧().tvGold;
        Locale locale = Locale.US;
        String string = getString(R.string.gold_num_text_mantissa_0);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        textView.setText(AbstractC٣١٩٠.m٩٧٩٩(new Object[]{Double.valueOf(this.f٥٨٦٤)}, 1, locale, string, "format(...)"));
    }

    public final void m٥٥٠١(List list, boolean z) {
        if (list == null || list.isEmpty() || ((EggGiftInfo) list.get(0)).getGiftId() == 0) {
            m٥٤٩٨();
            return;
        }
        ॺलऎऑ.ढऒॶख़(m٥٤٩٧().svgaSeed);
        m٥٤٩٧().svgaSeed.setCallback(new C٢٥٥٨(this, z, list));
        SVGAImageView.ईॽॺड(m٥٤٩٧().svgaSeed, "roomPlant/plantbean.svga", new com.opensource.svgaplayer.ॺलऎऑ(0, 0, 1, 31, false), (Function1) null, new C٣١٣٣(list, 11), 4);
    }

    @Override // com.dika.mobile.presenter.egg.IPlantBeanView
    public final void refreshCfg(DrawCfg drawCfg) {
    }

    @Override // com.dika.mobile.presenter.egg.IPlantBeanView
    public final void showPoundEggFreeBtn(boolean z) {
    }

    @Override // com.dika.mobile.presenter.egg.IPlantBeanView
    public final void showPoundEggFreeTimes(int i) {
    }
}