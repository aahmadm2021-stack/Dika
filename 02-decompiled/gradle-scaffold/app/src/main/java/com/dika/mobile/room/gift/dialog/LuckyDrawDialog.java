package com.dika.mobile.room.gift.dialog;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.RunnableC٠١٧٤;
import androidx.lifecycle.AbstractC٠٧٢٣;
import androidx.lifecycle.InterfaceC٠٧٢٠;
import androidx.room.RunnableC٠٩١٢;
import androidx.viewpager2.widget.ViewPager2;
import androidx.work.impl.constraints.C١٠٢٤;
import androidx.work.impl.utils.C١٠٧٩;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤;
import com.dika.mobile.presenter.gift.ILuckyDrawView;
import com.dika.mobile.presenter.gift.LuckyDrawPresenter;
import com.dika.mobile.room.dialog.C١٥٩٥;
import com.dika.mobile.room.gift.adapter.LuckyDrawBannerAdapter;
import com.dika.mobile.room.gift.constants.GiftType;
import com.dika.mobile.room.gift.widget.LuckyDrawRewardItemView;
import com.tencent.bugly.proguard.ङऎअइ;
import com.tongdaxing.erban.databinding.DialogLuckyDrawBinding;
import com.tongdaxing.erban.databinding.LayoutWidgetLuckyDrawRewardBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.gift.IGiftCore;
import com.tongdaxing.xchat_core.bean.gift.IGiftCoreClient;
import com.tongdaxing.xchat_core.bean.gift.LuckyDrawGetRewardInfo;
import com.tongdaxing.xchat_core.bean.gift.LuckyDrawGetRewardItemInfo;
import com.tongdaxing.xchat_core.bean.gift.LuckyDrawGiftRewardInfo;
import com.tongdaxing.xchat_core.bean.gift.LuckyDrawInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.अरचॶ;
import kotlin.collections.ओठउख;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.jvm.internal.दॾउऑ;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.reflect.ऴइवम;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.पखऊय;
import kotlinx.coroutines.मळझॵ;
import p٠٢٠.C٢٤٧١;
import p٢٥٧.AbstractC٣٧٤٧;
import ॶॹय़ढ़.अधबह;

@CreatePresenter(LuckyDrawPresenter.class)
@Metadata
public final class LuckyDrawDialog extends AbstractKeyEventCallbackC١٤٤٤<ILuckyDrawView, LuckyDrawPresenter> implements ILuckyDrawView {

    public static final /* synthetic */ ऴइवम[] f٥٨٨٥;

    public static final णॵझऒ.षग़य़ख f٥٨٨٦;

    public List f٥٨٨٧;

    public मळझॵ f٥٨٩٢;

    public int f٥٨٩٤;

    public RunnableC٠٩١٢ f٥٨٩٦;

    public C١٠٧٩ f٥٨٩٧;

    public boolean f٥٨٩٩;

    public final थछबॼ f٥٨٩٣ = new थछबॼ();

    public final ङऎअइ f٥٨٩٠ = new ङऎअइ(new C١٠٢٤(this, 7));

    public int f٥٨٩٥ = -1;

    public final Handler f٥٨٨٩ = new Handler(Looper.getMainLooper());

    public final long f٥٨٩٨ = 100;

    public final Object f٥٨٨٨ = kotlin.ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C١٥٩٥(1));

    public final RunnableC٠١٧٤ f٥٨٩١ = new RunnableC٠١٧٤(this, 12);

    static {
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(LuckyDrawDialog.class, "_delegate", "get_delegate()Lcom/dika/mobile/room/gift/dialog/LuckyDrawDialogDelegate;", 0);
        दॾउऑ r2 = छऎएध.ओथऱछ;
        r2.getClass();
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(LuckyDrawDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogLuckyDrawBinding;", 0);
        r2.getClass();
        f٥٨٨٥ = new ऴइवम[]{mutablePropertyReference1Impl, propertyReference1Impl};
        f٥٨٨٦ = new णॵझऒ.षग़य़ख(10);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final int getRootLayoutId() {
        return R.layout.ey;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final void initiate() {
        Iterator it = m٥٥٢٦().iterator();
        while (it.hasNext()) {
            ((LuckyDrawRewardItemView) it.next()).m٥٥٩٤(false);
        }
        this.f٥٨٩٥ = -1;
        com.tongdaxing.erban.libcommon.glide.रझॵऋ.थछबॼ(m٥٥٢٤().bg, AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.bg_lucky_draw_game));
        m٥٥٢٤().vpBanner.setUserInputEnabled(false);
        m٥٥٢٤().vpBanner.setAdapter((LuckyDrawBannerAdapter) this.f٥٨٨٨.getValue());
        ऴञॡई.ओथऱछ r0 = ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ;
        ((LuckyDrawPresenter) r0.ओथऱछ()).getLuckyDrawInfo();
        ((LuckyDrawPresenter) r0.ओथऱछ()).getLuckyDrawBroadcast();
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final void onDestroyView() {
        this.f٥٨٩٩ = false;
        this.f٥٨٩٤ = 0;
        this.f٥٨٩٧ = null;
        Handler handler = this.f٥٨٨٩;
        handler.removeCallbacks(this.f٥٨٩١);
        RunnableC٠٩١٢ r2 = this.f٥٨٩٦;
        if (r2 != null) {
            handler.removeCallbacks(r2);
        }
        this.f٥٨٩٦ = null;
        मळझॵ r1 = this.f٥٨٩٢;
        if (r1 != null) {
            r1.cancel((CancellationException) null);
        }
        this.f٥٨٩٢ = null;
        super.onDestroyView();
    }

    @Override // com.dika.mobile.presenter.gift.ILuckyDrawView
    public final void onDrawLuckyDraw(LuckyDrawGetRewardInfo luckyDrawGetRewardInfo) {
        Object next;
        Integer numValueOf;
        Integer numValueOf2;
        if (luckyDrawGetRewardInfo == null) {
            m٥٥٢٧(true);
            return;
        }
        m٥٥٢٤().btnTicket.f٥٩٩١.tvTicketNum.setText(String.valueOf(luckyDrawGetRewardInfo.tickets));
        List list = luckyDrawGetRewardInfo.results;
        if (list == null || list.isEmpty()) {
            return;
        }
        List list2 = luckyDrawGetRewardInfo.results;
        Intrinsics.checkNotNullExpressionValue(list2, "results");
        Iterator it = list2.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int i = ((LuckyDrawGetRewardItemInfo) next).goldValue;
                do {
                    Object next2 = it.next();
                    int i2 = ((LuckyDrawGetRewardItemInfo) next2).goldValue;
                    if (i < i2) {
                        next = next2;
                        i = i2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        LuckyDrawGetRewardItemInfo luckyDrawGetRewardItemInfo = (LuckyDrawGetRewardItemInfo) next;
        int prizeId = luckyDrawGetRewardItemInfo != null ? luckyDrawGetRewardItemInfo.getPrizeId() : 0;
        List list3 = this.f٥٨٨٧;
        if (list3 != null) {
            Iterator it2 = list3.iterator();
            int i3 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i3 = -1;
                    break;
                } else if (((LuckyDrawGiftRewardInfo) it2.next()).prizeId == prizeId) {
                    break;
                } else {
                    i3++;
                }
            }
            numValueOf = Integer.valueOf(i3);
        } else {
            numValueOf = null;
        }
        List list4 = luckyDrawGetRewardInfo.results;
        if (list4 != null) {
            Iterator it3 = list4.iterator();
            int i4 = 0;
            while (true) {
                if (!it3.hasNext()) {
                    i4 = -1;
                    break;
                } else if (((LuckyDrawGetRewardItemInfo) it3.next()).rewardType == 6) {
                    break;
                } else {
                    i4++;
                }
            }
            numValueOf2 = Integer.valueOf(i4);
        } else {
            numValueOf2 = null;
        }
        if (numValueOf2 != null && numValueOf2.intValue() >= 0) {
            CoreManager.getCore(IGiftCore.class).requestPackageGiftList();
        }
        C١٠٧٩ r4 = new C١٠٧٩(5, this, luckyDrawGetRewardInfo);
        if (numValueOf == null || numValueOf.intValue() < 0) {
            r4.invoke();
            return;
        }
        int iIntValue = numValueOf.intValue();
        if (iIntValue < 0 || iIntValue >= m٥٥٢٦().size()) {
            return;
        }
        this.f٥٨٩٩ = false;
        this.f٥٨٩٤ = 0;
        this.f٥٨٩٧ = null;
        Handler handler = this.f٥٨٨٩;
        RunnableC٠١٧٤ r6 = this.f٥٨٩١;
        handler.removeCallbacks(r6);
        RunnableC٠٩١٢ r7 = this.f٥٨٩٦;
        if (r7 != null) {
            handler.removeCallbacks(r7);
        }
        this.f٥٨٩٦ = null;
        int size = m٥٥٢٦().size();
        int i5 = this.f٥٨٩٥;
        if (i5 >= 0 && i5 < size) {
            ((LuckyDrawRewardItemView) m٥٥٢٦().get(this.f٥٨٩٥)).m٥٥٩٤(false);
        }
        this.f٥٨٩٥ = -1;
        m٥٥٢٥(0);
        this.f٥٨٩٤ = (m٥٥٢٦().size() * अधबह.इॡॵग(Random.Default, new IntRange(1, 2, 1))) + iIntValue;
        this.f٥٨٩٧ = r4;
        this.f٥٨٩٩ = true;
        handler.postDelayed(r6, this.f٥٨٩٨);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.presenter.gift.ILuckyDrawView
    public final void onGetLuckyDrawBroadcast(List list) throws IllegalStateException {
        मळझॵ r0 = this.f٥٨٩٢;
        if (r0 != null) {
            r0.cancel((CancellationException) null);
        }
        this.f٥٨٩٢ = null;
        ((LuckyDrawBannerAdapter) this.f٥٨٨٨.getValue()).setNewData(new ArrayList(list));
        boolean z = list == null || list.isEmpty();
        ImageView imageView = m٥٥٢٤().bgBanner;
        Intrinsics.checkNotNullExpressionValue(imageView, "bgBanner");
        imageView.setVisibility(!z ? 0 : 8);
        ViewPager2 viewPager2 = m٥٥٢٤().vpBanner;
        Intrinsics.checkNotNullExpressionValue(viewPager2, "vpBanner");
        viewPager2.setVisibility(z ? 8 : 0);
        if (z) {
            return;
        }
        int size = list.size();
        m٥٥٢٤().vpBanner.m٢٩٤٧(size == 1 ? 0 : 1073741823 - (1073741823 % size), false);
        if (list.size() > 1) {
            मळझॵ r8 = this.f٥٨٩٢;
            if (r8 != null) {
                r8.cancel((CancellationException) null);
            }
            InterfaceC٠٧٢٠ viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            this.f٥٨٩٢ = पखऊय.ॿऋओह(AbstractC٠٧٢٣.m٢٢١٤(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new LuckyDrawDialog$startBanner$1(this, null), 3);
        }
    }

    @Override // com.dika.mobile.presenter.gift.ILuckyDrawView
    public final void onGetLuckyDrawInfo(LuckyDrawInfo luckyDrawInfo) {
        if (luckyDrawInfo != null) {
            m٥٥٢٤().btnTicket.f٥٩٩١.tvTicketNum.setText(String.valueOf(luckyDrawInfo.tickets));
            List list = luckyDrawInfo.prizes;
            Intrinsics.checkNotNullExpressionValue(list, "prizes");
            ArrayList arrayList = अरचॶ.षग़य़ख(list);
            this.f٥٨٨٧ = arrayList;
            ArrayList arrayList2 = arrayList;
            int size = arrayList2.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                int i3 = i + 1;
                if (i < 0) {
                    ओठउख.ळउॷठ();
                    throw null;
                }
                LuckyDrawGiftRewardInfo luckyDrawGiftRewardInfo = (LuckyDrawGiftRewardInfo) obj;
                LuckyDrawRewardItemView luckyDrawRewardItemView = (LuckyDrawRewardItemView) m٥٥٢٦().get(i);
                luckyDrawRewardItemView.getClass();
                Intrinsics.checkNotNullParameter(luckyDrawGiftRewardInfo, "data");
                LayoutWidgetLuckyDrawRewardBinding layoutWidgetLuckyDrawRewardBinding = luckyDrawRewardItemView.f٥٩٩٠;
                ImageView imageView = layoutWidgetLuckyDrawRewardBinding.ivReward;
                String str = luckyDrawGiftRewardInfo.icon;
                int i4 = luckyDrawRewardItemView.f٥٩٨٩;
                com.tongdaxing.erban.libcommon.glide.रझॵऋ.ओठउख(imageView, str, i4, i4);
                layoutWidgetLuckyDrawRewardBinding.tvValue.setText(String.valueOf(luckyDrawGiftRewardInfo.goldValue));
                i = i3;
            }
        }
    }

    public final void onSetListener() {
        final int i = 0;
        m٥٥٢٤().btnClose.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.room.gift.dialog.ञड़ख़ॡ

            public final /* synthetic */ LuckyDrawDialog f٥٩٠٩;

            {
                this.f٥٩٠٩ = this;
            }

            /* JADX WARN: Type inference failed for: r5v1, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.room.gift.dialog.LuckyDrawDialog, java.lang.Object] */
            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                ?? r5 = this.f٥٩٠٩;
                switch (i) {
                    case 0:
                        णॵझऒ.षग़य़ख r0 = LuckyDrawDialog.f٥٨٨٦;
                        r5.dismissAllowingStateLoss();
                        break;
                    case 1:
                        णॵझऒ.षग़य़ख r1 = LuckyDrawDialog.f٥٨٨٦;
                        r5.dismissAllowingStateLoss();
                        break;
                    default:
                        णॵझऒ.षग़य़ख r2 = LuckyDrawDialog.f٥٨٨٦;
                        r5.dismissAllowingStateLoss();
                        ऴइवम[] r3 = LuckyDrawDialog.f٥٨٨٥;
                        ऴइवम r4 = r3[0];
                        थछबॼ r6 = r5.f٥٨٩٣;
                        if (((AbstractC٣٧٤٧) r6.ओथऱछ((Object) r5, r4)) == null) {
                            CoreManager.notifyClients(IGiftCoreClient.class, "onShowGiftSelector", new Object[]{Integer.valueOf(GiftType.LuckyDraw.getValue())});
                        } else {
                            AbstractC٣٧٤٧ r7 = (AbstractC٣٧٤٧) r6.ओथऱछ((Object) r5, r3[0]);
                            if (r7 != null) {
                                r7.m١٠٧٣٥();
                            }
                        }
                        break;
                }
            }
        });
        final int i2 = 1;
        m٥٥٢٤().blankClose.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.room.gift.dialog.ञड़ख़ॡ

            public final /* synthetic */ LuckyDrawDialog f٥٩٠٩;

            {
                this.f٥٩٠٩ = this;
            }

            /* JADX WARN: Type inference failed for: r5v1, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.room.gift.dialog.LuckyDrawDialog, java.lang.Object] */
            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                ?? r5 = this.f٥٩٠٩;
                switch (i2) {
                    case 0:
                        णॵझऒ.षग़य़ख r0 = LuckyDrawDialog.f٥٨٨٦;
                        r5.dismissAllowingStateLoss();
                        break;
                    case 1:
                        णॵझऒ.षग़य़ख r1 = LuckyDrawDialog.f٥٨٨٦;
                        r5.dismissAllowingStateLoss();
                        break;
                    default:
                        णॵझऒ.षग़य़ख r2 = LuckyDrawDialog.f٥٨٨٦;
                        r5.dismissAllowingStateLoss();
                        ऴइवम[] r3 = LuckyDrawDialog.f٥٨٨٥;
                        ऴइवम r4 = r3[0];
                        थछबॼ r6 = r5.f٥٨٩٣;
                        if (((AbstractC٣٧٤٧) r6.ओथऱछ((Object) r5, r4)) == null) {
                            CoreManager.notifyClients(IGiftCoreClient.class, "onShowGiftSelector", new Object[]{Integer.valueOf(GiftType.LuckyDraw.getValue())});
                        } else {
                            AbstractC٣٧٤٧ r7 = (AbstractC٣٧٤٧) r6.ओथऱछ((Object) r5, r3[0]);
                            if (r7 != null) {
                                r7.m١٠٧٣٥();
                            }
                        }
                        break;
                }
            }
        });
        final int i3 = 2;
        m٥٥٢٤().btnTicket.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.room.gift.dialog.ञड़ख़ॡ

            public final /* synthetic */ LuckyDrawDialog f٥٩٠٩;

            {
                this.f٥٩٠٩ = this;
            }

            /* JADX WARN: Type inference failed for: r5v1, types: [androidx.fragment.app.ऴइवम, com.dika.mobile.room.gift.dialog.LuckyDrawDialog, java.lang.Object] */
            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                ?? r5 = this.f٥٩٠٩;
                switch (i3) {
                    case 0:
                        णॵझऒ.षग़य़ख r0 = LuckyDrawDialog.f٥٨٨٦;
                        r5.dismissAllowingStateLoss();
                        break;
                    case 1:
                        णॵझऒ.षग़य़ख r1 = LuckyDrawDialog.f٥٨٨٦;
                        r5.dismissAllowingStateLoss();
                        break;
                    default:
                        णॵझऒ.षग़य़ख r2 = LuckyDrawDialog.f٥٨٨٦;
                        r5.dismissAllowingStateLoss();
                        ऴइवम[] r3 = LuckyDrawDialog.f٥٨٨٥;
                        ऴइवम r4 = r3[0];
                        थछबॼ r6 = r5.f٥٨٩٣;
                        if (((AbstractC٣٧٤٧) r6.ओथऱछ((Object) r5, r4)) == null) {
                            CoreManager.notifyClients(IGiftCoreClient.class, "onShowGiftSelector", new Object[]{Integer.valueOf(GiftType.LuckyDraw.getValue())});
                        } else {
                            AbstractC٣٧٤٧ r7 = (AbstractC٣٧٤٧) r6.ओथऱछ((Object) r5, r3[0]);
                            if (r7 != null) {
                                r7.m١٠٧٣٥();
                            }
                        }
                        break;
                }
            }
        });
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٥٥٢٤().btnTime1, new C١٦١٩(this, 5));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٥٥٢٤().btnTime10, new C١٦١٩(this, 6));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٥٥٢٤().btnTime50, new C١٦١٩(this, 7));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٥٥٢٤().btnRecord, new C١٦١٩(this, 8));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٥٥٢٤().btnRule, new C١٦١٩(this, 9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DialogLuckyDrawBinding m٥٥٢٤() {
        return this.f٥٨٩٠.ॿऋओह(this, f٥٨٨٥[1]);
    }

    public final void m٥٥٢٥(int i) {
        if (i < 0 || i >= m٥٥٢٦().size() || i == this.f٥٨٩٥) {
            return;
        }
        int size = m٥٥٢٦().size();
        int i2 = this.f٥٨٩٥;
        if (i2 >= 0 && i2 < size) {
            ((LuckyDrawRewardItemView) m٥٥٢٦().get(this.f٥٨٩٥)).m٥٥٩٤(false);
        }
        ((LuckyDrawRewardItemView) m٥٥٢٦().get(i)).m٥٥٩٤(true);
        this.f٥٨٩٥ = i;
    }

    public final List m٥٥٢٦() {
        return ओठउख.ईॽॺड(new LuckyDrawRewardItemView[]{m٥٥٢٤().btnReward1, m٥٥٢٤().btnReward2, m٥٥٢٤().btnReward3, m٥٥٢٤().btnReward4, m٥٥٢٤().btnReward5, m٥٥٢٤().btnReward6, m٥٥٢٤().btnReward7, m٥٥٢٤().btnReward8, m٥٥٢٤().btnReward9, m٥٥٢٤().btnReward10, m٥٥٢٤().btnReward11, m٥٥٢٤().btnReward12});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٥٥٢٧(boolean z) {
        setCancelable(z);
        m٥٥٢٤().blankClose.setEnabled(z);
        m٥٥٢٤().btnClose.setEnabled(z);
        m٥٥٢٤().btnTicket.setEnabled(z);
        m٥٥٢٤().btnTime1.setEnabled(z);
        m٥٥٢٤().btnTime10.setEnabled(z);
        m٥٥٢٤().btnTime50.setEnabled(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٥٥٢٨(C٢٤٧١ r3) throws IllegalStateException, IllegalArgumentException {
        if (UIUtils.checkActivityValid(getActivity())) {
            r3.show(getChildFragmentManager(), r3.getClass().getSimpleName());
        }
    }
}