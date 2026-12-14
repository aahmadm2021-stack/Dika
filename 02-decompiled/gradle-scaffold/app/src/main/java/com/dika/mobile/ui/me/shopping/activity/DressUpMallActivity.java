package com.dika.mobile.ui.me.shopping.activity;

import android.animation.ValueAnimator;
import android.content.ComponentCallbacks;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.C٠٣٠٥;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.presenter.shopping.DressUpPresenter;
import com.dika.mobile.ui.me.shopping.activity.DressUpMallActivity;
import com.dika.mobile.ui.me.shopping.activity.DressUpMallBackpackActivity;
import com.dika.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity;
import com.dika.mobile.ui.me.shopping.fragment.DressUpMallItemFragment;
import com.dika.mobile.ui.widget.AnimationPlayerView;
import com.dika.mobile.ui.widget.magicindicator.MagicIndicator;
import com.tongdaxing.erban.databinding.ActivityDressUpMallBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.mall.IMallCoreClient;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.play.VoiceManager;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import java.util.List;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import kotlin.ॿशऔठ;
import p٠٣١.C٢٥٧٩;
import p٠٣١.C٢٥٨٢;
import p٠٣٦.InterfaceC٢٦٣٣;
import p٠٦٤.C٢٧٣٧;
import p١٥٢.AbstractC٣١٩٠;
import p١٥٦.C٣١٩٦;
import p٢١٧.C٣٥٣٠;
import p٢٣٦.C٣٦٣٦;
import p٢٤٤.InterfaceC٣٧٠٦;
import p٢٩٠.InterfaceC٣٩٠٥;
import p٣٠٢.C٤٠١٨;
import p٣٢٥.InterfaceC٤١٧٢;
import p٣٢٦.C٤١٨٧;
import p٣٣١.C٤٢١١;
import ढमणऎ.रझॵऋ;
import ॹचनऌ.ॺलऎऑ;

@CreatePresenter(DressUpPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 */
public final class DressUpMallActivity extends AbstractViewOnClickListenerC١٤٤٣ implements InterfaceC٢٦٣٣, InterfaceC٣٩٠٥, InterfaceC٣٧٠٦, InterfaceC٤١٧٢ {

    public static final /* synthetic */ int f٦٥٢٧ = 0;

    public final Object f٦٥٢٨;

    public String f٦٥٢٩;

    public final Object f٦٥٣٠;

    public final ॿशऔठ f٦٥٣١ = ॺटॸऎ.षग़य़ख(new C٤٠١٨(this, 8));

    public String f٦٥٣٢;

    public String f٦٥٣٣;

    public boolean f٦٥٣٤;

    public DressUpMallActivity() {
        C٣٦٣٦ r0 = new C٣٦٣٦(18);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f٦٥٣٠ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, r0);
        this.f٦٥٢٨ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٢٧٣٧(this, 24));
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final boolean blackStatusBar() {
        return false;
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 200 && i2 == -1 && intent != null) {
            int intExtra = intent.getIntExtra("DRESS_TYPE", 0);
            for (ComponentCallbacks componentCallbacks : m٦١٣٠()) {
                Intrinsics.ॺलऎऑ(componentCallbacks, "null cannot be cast to non-null type com.dika.mobile.ui.me.shopping.fragment.DressUpMallItemFragment");
                DressUpMallItemFragment dressUpMallItemFragment = (DressUpMallItemFragment) componentCallbacks;
                if (dressUpMallItemFragment.m٦١٦٠().f١٣٣٤٠ == intExtra) {
                    ((DressUpPresenter) dressUpMallItemFragment.getMvpPresenter()).getDressUpData(dressUpMallItemFragment.m٦١٦٠().f١٣٣٤٠, true);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m٦١٣٤().hwIv.m٦٥٥٦(getResources().getDimensionPixelOffset(R.dimen.gh));
        UserInfo cacheLoginUserInfo = CoreManager.getCore(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo != null) {
            m٦١٣٤().hwIv.setupWearPreviewView(cacheLoginUserInfo);
            m٦١٣٤().hwIv.m٦٥٥٥();
        }
        final int i = 0;
        m٦١٣٤().ivMy.setOnClickListener(new View.OnClickListener(this) { // from class: ॵॶबभ.ओथऱछ

            public final /* synthetic */ DressUpMallActivity f١٤٠٣٩;

            {
                this.f١٤٠٣٩ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                DressUpInfo dressUpInfo;
                DressUpInfo dressUpInfo2;
                DressUpMallActivity dressUpMallActivity = this.f١٤٠٣٩;
                switch (i) {
                    case 0:
                        int i2 = DressUpMallActivity.f٦٥٢٧;
                        DressUpMallBackpackActivity.f٦٥٣٥.getClass();
                        Intrinsics.checkNotNullParameter(dressUpMallActivity, "context");
                        dressUpMallActivity.startActivity(new Intent(dressUpMallActivity, DressUpMallBackpackActivity.class));
                        break;
                    case 1:
                        int i3 = DressUpMallActivity.f٦٥٢٧;
                        dressUpMallActivity.showDialogFragment(new C٤١٨٧());
                        break;
                    case 2:
                        int i4 = DressUpMallActivity.f٦٥٢٧;
                        DressUpMallItemFragment dressUpMallItemFragment = (DressUpMallItemFragment) dressUpMallActivity.m٦١٣٠().get(dressUpMallActivity.m٦١٣٤().vpShop.getCurrentItem());
                        if (dressUpMallItemFragment != null && (dressUpInfo = dressUpMallItemFragment.f٦٥٦٨) != null) {
                            int i5 = dressUpMallItemFragment.m٦١٦٠().f١٣٣٤٠;
                            String dressUpName = dressUpInfo.getDressUpName(i5);
                            String strValueOf = String.valueOf(dressUpInfo.getDressUpId(i5));
                            C٣٥٣٠ r4 = GiveAwayGoodsActivity.f٦٥٤٢;
                            Intrinsics.ञड़ख़ॡ(dressUpName);
                            r4.getClass();
                            Intrinsics.checkNotNullParameter(dressUpMallActivity, "context");
                            Intrinsics.checkNotNullParameter(dressUpName, "dressName");
                            Intrinsics.checkNotNullParameter(strValueOf, "dressId");
                            Intent intent = new Intent(dressUpMallActivity, GiveAwayGoodsActivity.class);
                            intent.putExtra("DRESS_TYPE", i5);
                            intent.putExtra("DRESS_NAME", dressUpName);
                            intent.putExtra("DRESS_ID", strValueOf);
                            dressUpMallActivity.startActivity(intent);
                            break;
                        }
                        break;
                    default:
                        int i6 = DressUpMallActivity.f٦٥٢٧;
                        DressUpMallItemFragment dressUpMallItemFragment2 = (DressUpMallItemFragment) dressUpMallActivity.m٦١٣٠().get(dressUpMallActivity.m٦١٣٤().vpShop.getCurrentItem());
                        if (dressUpMallItemFragment2 != null && (dressUpInfo2 = dressUpMallItemFragment2.f٦٥٦٨) != null) {
                            dressUpMallItemFragment2.m٦١٧٠(dressUpInfo2);
                            break;
                        }
                        break;
                }
            }
        });
        final int i2 = 1;
        m٦١٣٤().ivRules.setOnClickListener(new View.OnClickListener(this) { // from class: ॵॶबभ.ओथऱछ

            public final /* synthetic */ DressUpMallActivity f١٤٠٣٩;

            {
                this.f١٤٠٣٩ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                DressUpInfo dressUpInfo;
                DressUpInfo dressUpInfo2;
                DressUpMallActivity dressUpMallActivity = this.f١٤٠٣٩;
                switch (i2) {
                    case 0:
                        int i3 = DressUpMallActivity.f٦٥٢٧;
                        DressUpMallBackpackActivity.f٦٥٣٥.getClass();
                        Intrinsics.checkNotNullParameter(dressUpMallActivity, "context");
                        dressUpMallActivity.startActivity(new Intent(dressUpMallActivity, DressUpMallBackpackActivity.class));
                        break;
                    case 1:
                        int i4 = DressUpMallActivity.f٦٥٢٧;
                        dressUpMallActivity.showDialogFragment(new C٤١٨٧());
                        break;
                    case 2:
                        int i5 = DressUpMallActivity.f٦٥٢٧;
                        DressUpMallItemFragment dressUpMallItemFragment = (DressUpMallItemFragment) dressUpMallActivity.m٦١٣٠().get(dressUpMallActivity.m٦١٣٤().vpShop.getCurrentItem());
                        if (dressUpMallItemFragment != null && (dressUpInfo = dressUpMallItemFragment.f٦٥٦٨) != null) {
                            int i6 = dressUpMallItemFragment.m٦١٦٠().f١٣٣٤٠;
                            String dressUpName = dressUpInfo.getDressUpName(i6);
                            String strValueOf = String.valueOf(dressUpInfo.getDressUpId(i6));
                            C٣٥٣٠ r4 = GiveAwayGoodsActivity.f٦٥٤٢;
                            Intrinsics.ञड़ख़ॡ(dressUpName);
                            r4.getClass();
                            Intrinsics.checkNotNullParameter(dressUpMallActivity, "context");
                            Intrinsics.checkNotNullParameter(dressUpName, "dressName");
                            Intrinsics.checkNotNullParameter(strValueOf, "dressId");
                            Intent intent = new Intent(dressUpMallActivity, GiveAwayGoodsActivity.class);
                            intent.putExtra("DRESS_TYPE", i6);
                            intent.putExtra("DRESS_NAME", dressUpName);
                            intent.putExtra("DRESS_ID", strValueOf);
                            dressUpMallActivity.startActivity(intent);
                            break;
                        }
                        break;
                    default:
                        int i7 = DressUpMallActivity.f٦٥٢٧;
                        DressUpMallItemFragment dressUpMallItemFragment2 = (DressUpMallItemFragment) dressUpMallActivity.m٦١٣٠().get(dressUpMallActivity.m٦١٣٤().vpShop.getCurrentItem());
                        if (dressUpMallItemFragment2 != null && (dressUpInfo2 = dressUpMallItemFragment2.f٦٥٦٨) != null) {
                            dressUpMallItemFragment2.m٦١٧٠(dressUpInfo2);
                            break;
                        }
                        break;
                }
            }
        });
        m٦١٣٤().animateImageview.m٦٥٢٨(this);
        MagicIndicator magicIndicator = m٦١٣٤().miDressType;
        C٤٢١١ r0 = new C٤٢١١(this);
        C٢٥٧٩ r1 = new C٢٥٧٩((List) this.f٦٥٣٠.getValue(), 2);
        r1.f١٠١٥٨ = this;
        r0.setAdapter(r1);
        magicIndicator.setNavigator(r0);
        ॺलऎऑ r5 = m٦١٣٤().vpShop;
        r5.setAdapter(new C٣١٩٦(getSupportFragmentManager(), m٦١٣٠()));
        r5.setOffscreenPageLimit(m٦١٣٠().size());
        r5.setOnPageChangeListener(new C٢٥٨٢(r5, this, 1));
        नखऴॴ.ईॽॺड(m٦١٣٤().miDressType, m٦١٣٤().vpShop);
        back(m٦١٣٤().toolbar);
        final int i3 = 2;
        m٦١٣٤().give.setOnClickListener(new View.OnClickListener(this) { // from class: ॵॶबभ.ओथऱछ

            public final /* synthetic */ DressUpMallActivity f١٤٠٣٩;

            {
                this.f١٤٠٣٩ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                DressUpInfo dressUpInfo;
                DressUpInfo dressUpInfo2;
                DressUpMallActivity dressUpMallActivity = this.f١٤٠٣٩;
                switch (i3) {
                    case 0:
                        int i4 = DressUpMallActivity.f٦٥٢٧;
                        DressUpMallBackpackActivity.f٦٥٣٥.getClass();
                        Intrinsics.checkNotNullParameter(dressUpMallActivity, "context");
                        dressUpMallActivity.startActivity(new Intent(dressUpMallActivity, DressUpMallBackpackActivity.class));
                        break;
                    case 1:
                        int i5 = DressUpMallActivity.f٦٥٢٧;
                        dressUpMallActivity.showDialogFragment(new C٤١٨٧());
                        break;
                    case 2:
                        int i6 = DressUpMallActivity.f٦٥٢٧;
                        DressUpMallItemFragment dressUpMallItemFragment = (DressUpMallItemFragment) dressUpMallActivity.m٦١٣٠().get(dressUpMallActivity.m٦١٣٤().vpShop.getCurrentItem());
                        if (dressUpMallItemFragment != null && (dressUpInfo = dressUpMallItemFragment.f٦٥٦٨) != null) {
                            int i7 = dressUpMallItemFragment.m٦١٦٠().f١٣٣٤٠;
                            String dressUpName = dressUpInfo.getDressUpName(i7);
                            String strValueOf = String.valueOf(dressUpInfo.getDressUpId(i7));
                            C٣٥٣٠ r4 = GiveAwayGoodsActivity.f٦٥٤٢;
                            Intrinsics.ञड़ख़ॡ(dressUpName);
                            r4.getClass();
                            Intrinsics.checkNotNullParameter(dressUpMallActivity, "context");
                            Intrinsics.checkNotNullParameter(dressUpName, "dressName");
                            Intrinsics.checkNotNullParameter(strValueOf, "dressId");
                            Intent intent = new Intent(dressUpMallActivity, GiveAwayGoodsActivity.class);
                            intent.putExtra("DRESS_TYPE", i7);
                            intent.putExtra("DRESS_NAME", dressUpName);
                            intent.putExtra("DRESS_ID", strValueOf);
                            dressUpMallActivity.startActivity(intent);
                            break;
                        }
                        break;
                    default:
                        int i8 = DressUpMallActivity.f٦٥٢٧;
                        DressUpMallItemFragment dressUpMallItemFragment2 = (DressUpMallItemFragment) dressUpMallActivity.m٦١٣٠().get(dressUpMallActivity.m٦١٣٤().vpShop.getCurrentItem());
                        if (dressUpMallItemFragment2 != null && (dressUpInfo2 = dressUpMallItemFragment2.f٦٥٦٨) != null) {
                            dressUpMallItemFragment2.m٦١٧٠(dressUpInfo2);
                            break;
                        }
                        break;
                }
            }
        });
        final int i4 = 3;
        m٦١٣٤().buy.setOnClickListener(new View.OnClickListener(this) { // from class: ॵॶबभ.ओथऱछ

            public final /* synthetic */ DressUpMallActivity f١٤٠٣٩;

            {
                this.f١٤٠٣٩ = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                DressUpInfo dressUpInfo;
                DressUpInfo dressUpInfo2;
                DressUpMallActivity dressUpMallActivity = this.f١٤٠٣٩;
                switch (i4) {
                    case 0:
                        int i5 = DressUpMallActivity.f٦٥٢٧;
                        DressUpMallBackpackActivity.f٦٥٣٥.getClass();
                        Intrinsics.checkNotNullParameter(dressUpMallActivity, "context");
                        dressUpMallActivity.startActivity(new Intent(dressUpMallActivity, DressUpMallBackpackActivity.class));
                        break;
                    case 1:
                        int i6 = DressUpMallActivity.f٦٥٢٧;
                        dressUpMallActivity.showDialogFragment(new C٤١٨٧());
                        break;
                    case 2:
                        int i7 = DressUpMallActivity.f٦٥٢٧;
                        DressUpMallItemFragment dressUpMallItemFragment = (DressUpMallItemFragment) dressUpMallActivity.m٦١٣٠().get(dressUpMallActivity.m٦١٣٤().vpShop.getCurrentItem());
                        if (dressUpMallItemFragment != null && (dressUpInfo = dressUpMallItemFragment.f٦٥٦٨) != null) {
                            int i8 = dressUpMallItemFragment.m٦١٦٠().f١٣٣٤٠;
                            String dressUpName = dressUpInfo.getDressUpName(i8);
                            String strValueOf = String.valueOf(dressUpInfo.getDressUpId(i8));
                            C٣٥٣٠ r4 = GiveAwayGoodsActivity.f٦٥٤٢;
                            Intrinsics.ञड़ख़ॡ(dressUpName);
                            r4.getClass();
                            Intrinsics.checkNotNullParameter(dressUpMallActivity, "context");
                            Intrinsics.checkNotNullParameter(dressUpName, "dressName");
                            Intrinsics.checkNotNullParameter(strValueOf, "dressId");
                            Intent intent = new Intent(dressUpMallActivity, GiveAwayGoodsActivity.class);
                            intent.putExtra("DRESS_TYPE", i8);
                            intent.putExtra("DRESS_NAME", dressUpName);
                            intent.putExtra("DRESS_ID", strValueOf);
                            dressUpMallActivity.startActivity(intent);
                            break;
                        }
                        break;
                    default:
                        int i9 = DressUpMallActivity.f٦٥٢٧;
                        DressUpMallItemFragment dressUpMallItemFragment2 = (DressUpMallItemFragment) dressUpMallActivity.m٦١٣٠().get(dressUpMallActivity.m٦١٣٤().vpShop.getCurrentItem());
                        if (dressUpMallItemFragment2 != null && (dressUpInfo2 = dressUpMallItemFragment2.f٦٥٦٨) != null) {
                            dressUpMallItemFragment2.m٦١٧٠(dressUpInfo2);
                            break;
                        }
                        break;
                }
            }
        });
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        super.onDestroy();
        m٦١٣٤().animateImageview.m٦٥٣١();
        VoiceManager.releaseAndStop();
    }

    @CoreEvent(coreClientClass = IMallCoreClient.class)
    public final void onSelectMallGoods() {
        DressUpInfo dressUpInfo;
        DressUpMallItemFragment dressUpMallItemFragment = (DressUpMallItemFragment) m٦١٣٠().get(m٦١٣٤().vpShop.getCurrentItem());
        int i = R.string.buy_for_myself;
        if (dressUpMallItemFragment == null || (dressUpInfo = dressUpMallItemFragment.f٦٥٦٨) == null) {
            m٦١٣٤().tvCarPrice.setText("");
            m٦١٣٤().buy.setText(getString(R.string.buy_for_myself));
            return;
        }
        AppCompatTextView appCompatTextView = m٦١٣٤().tvCarPrice;
        Locale locale = Locale.ENGLISH;
        String string = getString(R.string.valid_period);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        appCompatTextView.setText(AbstractC٣١٩٠.m٩٧٩٩(new Object[]{Integer.valueOf(dressUpInfo.getGoldPrice()), dressUpInfo.getEffectiveTime()}, 2, locale, string, "format(...)"));
        AppCompatTextView appCompatTextView2 = m٦١٣٤().buy;
        if (dressUpInfo.isPurchased() || dressUpInfo.isPurchasedAndWear()) {
            i = R.string.txt_renewal_fee;
        }
        appCompatTextView2.setText(getString(i));
    }

    @Override // p٣٢٥.InterfaceC٤١٧٢
    public final void mo١١٣٢٩() {
        runOnUiThread(new रझॵऋ(this, 13));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final List m٦١٣٠() {
        return (List) this.f٦٥٢٨.getValue();
    }

    public final void m٦١٣١() {
        m٦١٣٤().hwIv.m٦٥٥٥();
        m٦١٣٤().voiceWave.setSvga(DESUtils.DESAndBase64DecryptByCar(this.f٦٥٢٩));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(new int[]{0, 0, 50, 100, 150});
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.setRepeatMode(2);
        valueAnimatorOfInt.setRepeatCount(-1);
        valueAnimatorOfInt.setDuration(3000L);
        valueAnimatorOfInt.addUpdateListener(new C٠٣٠٥(this, 6));
        valueAnimatorOfInt.start();
    }

    @Override // p٢٤٤.InterfaceC٣٧٠٦
    public final void mo١٠٥٧٢(DressUpInfo dressUpInfo, int i) {
        Intrinsics.checkNotNullParameter(dressUpInfo, "dressUpInfo");
        if (i == 0) {
            Intrinsics.checkNotNullParameter(dressUpInfo, "dressUpInfo");
            this.f٦٥٣٢ = dressUpInfo.getPicUrl();
            this.f٦٥٣٣ = dressUpInfo.getVggUrl();
            m٦١٣٤().hwIv.m٦٥٥٢(this.f٦٥٣٢, this.f٦٥٣٣);
            return;
        }
        if (i != 1) {
            if (i != 5) {
                return;
            }
            Intrinsics.checkNotNullParameter(dressUpInfo, "dressUpInfo");
            this.f٦٥٢٩ = dressUpInfo.getVggUrl();
            m٦١٣١();
            return;
        }
        Intrinsics.checkNotNullParameter(dressUpInfo, "dressUpInfo");
        if (this.f٦٥٣٤) {
            toast(R.string.txt_dress_up_car_try);
            return;
        }
        this.f٦٥٣٤ = true;
        if (dressUpInfo.isHasVapPic()) {
            String vapUrl = dressUpInfo.getVapUrl();
            Intrinsics.checkNotNullExpressionValue(vapUrl, "getVapUrl(...)");
            if (vapUrl.length() > 0) {
                AnimationPlayerView.m٦٥٢١(m٦١٣٤().animateImageview, dressUpInfo.getVapUrl(), null, null, dressUpInfo.getVoiceUrl(), null, 22);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٦١٣٤().animateImageview);
                return;
            }
        }
        if (dressUpInfo.isHasVggPic()) {
            String vggUrl = dressUpInfo.getVggUrl();
            Intrinsics.checkNotNullExpressionValue(vggUrl, "getVggUrl(...)");
            if (vggUrl.length() > 0) {
                String strDESAndBase64DecryptByCar = DESUtils.DESAndBase64DecryptByCar(dressUpInfo.getVggUrl());
                if (strDESAndBase64DecryptByCar != null) {
                    AnimationPlayerView.m٦٥٢١(m٦١٣٤().animateImageview, null, strDESAndBase64DecryptByCar, null, dressUpInfo.getVoiceUrl(), null, 21);
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٦١٣٤().animateImageview);
                    return;
                } else {
                    toast("decode car url is error.");
                    this.f٦٥٣٤ = false;
                    m٦١٣٤().animateImageview.m٦٥٢٩();
                    return;
                }
            }
        }
        toast("decode car url is error.");
        this.f٦٥٣٤ = false;
        m٦١٣٤().animateImageview.m٦٥٢٩();
    }

    public final ActivityDressUpMallBinding m٦١٣٤() {
        return (ActivityDressUpMallBinding) this.f٦٥٣١.getValue();
    }

    @Override // p٢٩٠.InterfaceC٣٩٠٥
    public final void mo١١٠٨٣(int i) {
        m٦١٣٤().vpShop.setCurrentItem(i);
        onSelectMallGoods();
    }

    @Override // p٣٢٥.InterfaceC٤١٧٢
    public final void mo١١٣٣٠() {
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}