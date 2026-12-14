package com.dika.mobile.ui.find.fragment;

import com.dika.mobile.R;

import android.app.Application;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.AbstractActivityC٠٦٤٤;
import androidx.lifecycle.AbstractC٠٧٣٦;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥;
import com.dika.mobile.room.avroom.widget.room.ViewOnClickListenerC١٥٧٢;
import com.dika.mobile.ui.find.activity.GiftBroadcastListActivity;
import com.dika.mobile.ui.find.fragment.FindInfomationFragment;
import com.dika.mobile.ui.find.presenter.FindInfomationPresenter;
import com.dika.mobile.ui.widget.AdBannerViewPager;
import com.dika.mobile.ui.widget.theme.ThemeView;
import com.tongdaxing.erban.databinding.FragmentFindInfomationBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.bean.find.GiftBroadcastInfo;
import com.tongdaxing.xchat_core.bean.home.BannerMergeInfo;
import com.tongdaxing.xchat_core.bean.im.broadcast.bean.GiftBroadcastMessage;
import com.tongdaxing.xchat_core.bean.im.broadcast.core.IGiftBroadcastCoreClient;
import com.tongdaxing.xchat_core.find.FindInfomationModel;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import com.zhpan.bannerview.BannerViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.helpers.ञड़ख़ॡ;
import p٠١٨.AbstractC٢٤٤٠;
import p٠٣٩.C٢٦٦٠;
import p٠٨٥.C٢٨٥٤;
import p١٣٦.ViewOnClickListenerC٣١٣٥;
import p٣٠٣.InterfaceC٤٠٢٦;
import मऑबअ.ओथऱछ;

@CreatePresenter(FindInfomationPresenter.class)
@Metadata
public final class FindInfomationFragment extends AbstractKeyEventCallbackC١٤٤٥<InterfaceC٤٠٢٦, FindInfomationPresenter> implements InterfaceC٤٠٢٦ {

    public FragmentFindInfomationBinding f٦٢٨١;

    public boolean f٦٢٨٢;

    public boolean f٦٢٨٣;

    public List f٦٢٨٤ = new ArrayList();

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentFindInfomationBinding fragmentFindInfomationBindingInflate = FragmentFindInfomationBinding.inflate(layoutInflater, viewGroup, false);
        this.f٦٢٨١ = fragmentFindInfomationBindingInflate;
        View root = fragmentFindInfomationBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.gf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initiate() {
        View view;
        BannerViewPager bannerViewPager;
        BannerViewPager bannerViewPager2;
        FragmentFindInfomationBinding fragmentFindInfomationBinding;
        AppCompatTextView appCompatTextView;
        View view2;
        View view3;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        FragmentFindInfomationBinding fragmentFindInfomationBinding2 = this.f٦٢٨١;
        C٢٨٥٤ r0 = (C٢٨٥٤) ((fragmentFindInfomationBinding2 == null || (appCompatTextView3 = fragmentFindInfomationBinding2.tvDiscoveries) == null) ? null : appCompatTextView3.getLayoutParams());
        if (r0 != null) {
            ((ViewGroup.MarginLayoutParams) r0).topMargin = AbstractC٢٤٤٠.m٨٣٤٥(AbstractC١٢٩٥.m٣٥١٦());
        }
        FragmentFindInfomationBinding fragmentFindInfomationBinding3 = this.f٦٢٨١;
        if (fragmentFindInfomationBinding3 != null && (appCompatTextView2 = fragmentFindInfomationBinding3.tvDiscoveries) != null) {
            appCompatTextView2.setLayoutParams(r0);
        }
        if (this.f٦٢٨٢) {
            FragmentFindInfomationBinding fragmentFindInfomationBinding4 = this.f٦٢٨١;
            if (fragmentFindInfomationBinding4 != null && (view3 = fragmentFindInfomationBinding4.blank) != null) {
                view3.setVisibility(0);
            }
            FragmentFindInfomationBinding fragmentFindInfomationBinding5 = this.f٦٢٨١;
            if (fragmentFindInfomationBinding5 != null && (view2 = fragmentFindInfomationBinding5.blank) != null) {
                view2.setOnClickListener(new ViewOnClickListenerC١٥٧٢(2));
            }
        } else {
            FragmentFindInfomationBinding fragmentFindInfomationBinding6 = this.f٦٢٨١;
            if (fragmentFindInfomationBinding6 != null && (view = fragmentFindInfomationBinding6.blank) != null) {
                view.setVisibility(8);
            }
        }
        if (!this.f٦٢٨٢ && (fragmentFindInfomationBinding = this.f٦٢٨١) != null && (appCompatTextView = fragmentFindInfomationBinding.tvExerciseMore) != null) {
            appCompatTextView.setOnClickListener(new ViewOnClickListenerC٣١٣٥(this, 21));
        }
        FragmentFindInfomationBinding fragmentFindInfomationBinding7 = this.f٦٢٨١;
        if (fragmentFindInfomationBinding7 != null && (bannerViewPager2 = fragmentFindInfomationBinding7.bDiscoveries1) != null) {
            Application application = AbstractC١٢٩٥.m٣٥١٦();
            Intrinsics.checkNotNullExpressionValue(application, "getApp(...)");
            bannerViewPager2.ळउॷठ(ञड़ख़ॡ.अरचॶ(application));
            C٢٦٦٠ r4 = new C٢٦٦٠();
            if (!this.f٦٢٨٢) {
                r4.f١٠٣٧٣.षग़य़ख(r4, C٢٦٦٠.f١٠٣٧٢[0], this);
            }
            bannerViewPager2.अधबह = r4;
            bannerViewPager2.रझॵऋ(getLifecycle());
            bannerViewPager2.थछबॼ();
            if (!this.f٦٢٨٢) {
                final int i = 0;
                bannerViewPager2.ॿशऔठ(new ओथऱछ(this) { // from class: ऴॿवक़.ओथऱछ

                    public final /* synthetic */ FindInfomationFragment f١٣٠٠٤;

                    {
                        this.f١٣٠٠٤ = this;
                    }

                    public final void m١٠٤٢٦(int i2) throws IllegalStateException {
                        झढ़घॡ.ओथऱछ r1 = this.f١٣٠٠٤;
                        switch (i) {
                            case 0:
                                FirebaseStatisticManager.onFirebaseEvent("view_gift_broadcast_list");
                                if (UIUtils.checkActivityValid(r1.requireActivity())) {
                                    int i3 = GiftBroadcastListActivity.f٦٢٧٠;
                                    AbstractActivityC٠٦٤٤ r2 = r1.requireActivity();
                                    Intrinsics.checkNotNullExpressionValue(r2, "requireActivity(...)");
                                    ऱधसर.ओथऱछ.षग़य़ख(r2);
                                }
                                break;
                            default:
                                FirebaseStatisticManager.onFirebaseEvent("view_gift_broadcast_list");
                                if (UIUtils.checkActivityValid(r1.requireActivity())) {
                                    int i4 = GiftBroadcastListActivity.f٦٢٧٠;
                                    AbstractActivityC٠٦٤٤ r3 = r1.requireActivity();
                                    Intrinsics.checkNotNullExpressionValue(r3, "requireActivity(...)");
                                    ऱधसर.ओथऱछ.षग़य़ख(r3);
                                }
                                break;
                        }
                    }
                });
            }
        }
        FragmentFindInfomationBinding fragmentFindInfomationBinding8 = this.f٦٢٨١;
        if (fragmentFindInfomationBinding8 != null && (bannerViewPager = fragmentFindInfomationBinding8.bDiscoveries2) != null) {
            Application application2 = AbstractC١٢٩٥.m٣٥١٦();
            Intrinsics.checkNotNullExpressionValue(application2, "getApp(...)");
            bannerViewPager.ळउॷठ(ञड़ख़ॡ.अरचॶ(application2));
            C٢٦٦٠ r3 = new C٢٦٦٠();
            if (!this.f٦٢٨٢) {
                r3.f١٠٣٧٣.षग़य़ख(r3, C٢٦٦٠.f١٠٣٧٢[0], this);
            }
            bannerViewPager.अधबह = r3;
            bannerViewPager.रझॵऋ(getLifecycle());
            bannerViewPager.थछबॼ();
            if (!this.f٦٢٨٢) {
                final int i2 = 1;
                bannerViewPager.ॿशऔठ(new ओथऱछ(this) { // from class: ऴॿवक़.ओथऱछ

                    public final /* synthetic */ FindInfomationFragment f١٣٠٠٤;

                    {
                        this.f١٣٠٠٤ = this;
                    }

                    public final void m١٠٤٢٦(int i3) throws IllegalStateException {
                        झढ़घॡ.ओथऱछ r1 = this.f١٣٠٠٤;
                        switch (i2) {
                            case 0:
                                FirebaseStatisticManager.onFirebaseEvent("view_gift_broadcast_list");
                                if (UIUtils.checkActivityValid(r1.requireActivity())) {
                                    int i4 = GiftBroadcastListActivity.f٦٢٧٠;
                                    AbstractActivityC٠٦٤٤ r2 = r1.requireActivity();
                                    Intrinsics.checkNotNullExpressionValue(r2, "requireActivity(...)");
                                    ऱधसर.ओथऱछ.षग़य़ख(r2);
                                }
                                break;
                            default:
                                FirebaseStatisticManager.onFirebaseEvent("view_gift_broadcast_list");
                                if (UIUtils.checkActivityValid(r1.requireActivity())) {
                                    int i5 = GiftBroadcastListActivity.f٦٢٧٠;
                                    AbstractActivityC٠٦٤٤ r5 = r1.requireActivity();
                                    Intrinsics.checkNotNullExpressionValue(r5, "requireActivity(...)");
                                    ऱधसर.ओथऱछ.षग़य़ख(r5);
                                }
                                break;
                        }
                    }
                });
            }
        }
        FragmentFindInfomationBinding fragmentFindInfomationBinding9 = this.f٦٢٨١;
        ॺलऎऑ.ढऒॶख़(fragmentFindInfomationBinding9 != null ? fragmentFindInfomationBinding9.gLoadDiscoveries : null);
        FragmentFindInfomationBinding fragmentFindInfomationBinding10 = this.f٦٢٨١;
        ॺलऎऑ.ढऒॶख़(fragmentFindInfomationBinding10 != null ? fragmentFindInfomationBinding10.gLoadExercise : null);
    }

    public final void onDestroy() {
        super.onDestroy();
        this.f٦٢٨١ = null;
    }

    public final void onFindViews() {
        ThemeView themeView;
        super.onFindViews();
        FragmentFindInfomationBinding fragmentFindInfomationBinding = this.f٦٢٨١;
        if (fragmentFindInfomationBinding == null || (themeView = fragmentFindInfomationBinding.themeHead) == null) {
            return;
        }
        themeView.setPreview(this.f٦٢٨٢);
    }

    @CoreEvent(coreClientClass = IGiftBroadcastCoreClient.class)
    public final void onGetGiftBroadcastMessage(GiftBroadcastMessage giftBroadcastMessage) {
        List giftBroadcastInfos;
        if (this.f٦٢٨٢ || giftBroadcastMessage == null || (giftBroadcastInfos = giftBroadcastMessage.getGiftBroadcastInfos()) == null) {
            return;
        }
        if (giftBroadcastInfos.isEmpty()) {
            giftBroadcastInfos = null;
        }
        if (giftBroadcastInfos != null) {
            m٥٨٦٤(giftBroadcastInfos);
        }
    }

    public final void onHiddenChanged(boolean z) {
        if (z) {
            return;
        }
        ((FindInfomationPresenter) getMvpPresenter()).m٥٨٩١(0, 20, 0L);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onInitArguments(Bundle bundle) {
        this.f٦٢٨٢ = bundle != null ? bundle.getBoolean("IS_PREVIEW", false) : false;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        ((FindInfomationPresenter) getMvpPresenter()).m٥٨٩١(0, 20, 0L);
        final FindInfomationPresenter findInfomationPresenter = (FindInfomationPresenter) getMvpPresenter();
        ((FindInfomationModel) findInfomationPresenter.f٦٢٨٩.getValue()).getActivityBannerMerge(new HttpRequestCallBack<BannerMergeInfo>() { // from class: com.dika.mobile.ui.find.presenter.FindInfomationPresenter$getActivityBannerMerge$1
            public final void onFailure(int i, String str) {
                AbstractC٠٩٨٦.m٢٩١٧(i, "onFailure code=", ", msg=", str, "FindInfomationPresenter");
                InterfaceC٤٠٢٦ r4 = (InterfaceC٤٠٢٦) findInfomationPresenter.getMvpView();
                if (r4 != null) {
                    r4.mo١١١٥٣(null);
                }
            }

            public final void onSuccess(String str, Object obj) {
                BannerMergeInfo bannerMergeInfo = (BannerMergeInfo) obj;
                InterfaceC٤٠٢٦ r1 = (InterfaceC٤٠٢٦) findInfomationPresenter.getMvpView();
                if (r1 != null) {
                    r1.mo١١١٥٣(bannerMergeInfo);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onResume() {
        super.onResume();
        if (this.f٦٢٨٢ && isVisible() && !this.f٦٢٨٣) {
            this.f٦٢٨٣ = true;
            ((FindInfomationPresenter) getMvpPresenter()).m٥٨٩١(0, 20, 0L);
        }
    }

    @Override // p٣٠٣.InterfaceC٤٠٢٦
    public final void mo١١١٥٠(List list) {
        m٥٨٦٤(list);
    }

    public final void m٥٨٦٤(List list) {
        FragmentFindInfomationBinding fragmentFindInfomationBinding = this.f٦٢٨١;
        FragmentFindInfomationBinding fragmentFindInfomationBinding2 = null;
        ॺलऎऑ.ङछॿश(fragmentFindInfomationBinding != null ? fragmentFindInfomationBinding.gLoadDiscoveries : null);
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                if (!this.f٦٢٨٤.isEmpty()) {
                    for (GiftBroadcastInfo giftBroadcastInfo : list) {
                        Iterator it = this.f٦٢٨٤.iterator();
                        do {
                            if (!it.hasNext()) {
                                arrayList.add(giftBroadcastInfo);
                                break;
                            }
                        } while (!giftBroadcastInfo.equals((GiftBroadcastInfo) it.next()));
                    }
                } else {
                    arrayList.addAll(list);
                }
            }
        }
        arrayList.addAll(this.f٦٢٨٤);
        List listSubList = arrayList.subList(0, Math.min(arrayList.size(), 20));
        this.f٦٢٨٤ = listSubList;
        if (listSubList.isEmpty()) {
            listSubList = null;
        }
        if (listSubList != null) {
            FragmentFindInfomationBinding fragmentFindInfomationBinding3 = this.f٦٢٨١;
            if (fragmentFindInfomationBinding3 != null) {
                ॺलऎऑ.ङछॿश(fragmentFindInfomationBinding3.nDiscoveries);
                ॺलऎऑ.ढऒॶख़(fragmentFindInfomationBinding3.bDiscoveries1);
                if (listSubList.size() > 1) {
                    ॺलऎऑ.ढऒॶख़(fragmentFindInfomationBinding3.bDiscoveries2);
                } else {
                    ॺलऎऑ.ङछॿश(fragmentFindInfomationBinding3.bDiscoveries2);
                }
                int size = (listSubList.size() % 2) + (listSubList.size() / 2);
                fragmentFindInfomationBinding3.bDiscoveries1.ञड़ख़ॡ(listSubList.subList(0, size));
                fragmentFindInfomationBinding3.bDiscoveries2.ञड़ख़ॡ(listSubList.subList(size, listSubList.size()));
                fragmentFindInfomationBinding2 = fragmentFindInfomationBinding3;
            }
            if (fragmentFindInfomationBinding2 != null) {
                return;
            }
        }
        FragmentFindInfomationBinding fragmentFindInfomationBinding4 = this.f٦٢٨١;
        if (fragmentFindInfomationBinding4 != null) {
            ॺलऎऑ.ङछॿश(fragmentFindInfomationBinding4.bDiscoveries1);
            ॺलऎऑ.ङछॿश(fragmentFindInfomationBinding4.bDiscoveries2);
            ॺलऎऑ.ढऒॶख़(fragmentFindInfomationBinding4.nDiscoveries);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p٣٠٣.InterfaceC٤٠٢٦
    public final void mo١١١٥٣(BannerMergeInfo bannerMergeInfo) {
        FragmentFindInfomationBinding fragmentFindInfomationBinding = this.f٦٢٨١;
        FragmentFindInfomationBinding fragmentFindInfomationBinding2 = null;
        ॺलऎऑ.ङछॿश(fragmentFindInfomationBinding != null ? fragmentFindInfomationBinding.gLoadExercise : null);
        if (bannerMergeInfo != null) {
            List tempActivityBanner = bannerMergeInfo.getTempActivityBanner();
            Intrinsics.checkNotNullExpressionValue(tempActivityBanner, "getTempActivityBanner(...)");
            if (tempActivityBanner.isEmpty()) {
                List longTermActivityBanner = bannerMergeInfo.getLongTermActivityBanner();
                Intrinsics.checkNotNullExpressionValue(longTermActivityBanner, "getLongTermActivityBanner(...)");
                if (longTermActivityBanner.isEmpty()) {
                    bannerMergeInfo = null;
                }
            }
            if (bannerMergeInfo != null) {
                FragmentFindInfomationBinding fragmentFindInfomationBinding3 = this.f٦٢٨١;
                if (fragmentFindInfomationBinding3 != null) {
                    ॺलऎऑ.ङछॿश(fragmentFindInfomationBinding3.nExercise);
                    List tempActivityBanner2 = bannerMergeInfo.getTempActivityBanner();
                    Intrinsics.checkNotNullExpressionValue(tempActivityBanner2, "getTempActivityBanner(...)");
                    if (tempActivityBanner2.isEmpty()) {
                        ॺलऎऑ.ङछॿश(fragmentFindInfomationBinding3.tvExerciseStatus1);
                        ॺलऎऑ.ङछॿश(fragmentFindInfomationBinding3.bExercise1);
                    } else {
                        ॺलऎऑ.ढऒॶख़(fragmentFindInfomationBinding3.tvExerciseStatus1);
                        ॺलऎऑ.ढऒॶख़(fragmentFindInfomationBinding3.bExercise1);
                        AdBannerViewPager adBannerViewPager = fragmentFindInfomationBinding3.bExercise1;
                        AbstractC٠٧٣٦ lifecycle = getLifecycle();
                        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                        adBannerViewPager.m٦٥١٩(lifecycle, bannerMergeInfo.getTempActivityBanner(), this.f٦٢٨٢);
                    }
                    List longTermActivityBanner2 = bannerMergeInfo.getLongTermActivityBanner();
                    Intrinsics.checkNotNullExpressionValue(longTermActivityBanner2, "getLongTermActivityBanner(...)");
                    if (longTermActivityBanner2.isEmpty()) {
                        ॺलऎऑ.ङछॿश(fragmentFindInfomationBinding3.tvExerciseStatus2);
                        ॺलऎऑ.ङछॿश(fragmentFindInfomationBinding3.bExercise2);
                    } else {
                        ॺलऎऑ.ढऒॶख़(fragmentFindInfomationBinding3.tvExerciseStatus2);
                        ॺलऎऑ.ढऒॶख़(fragmentFindInfomationBinding3.bExercise2);
                        AdBannerViewPager adBannerViewPager2 = fragmentFindInfomationBinding3.bExercise2;
                        AbstractC٠٧٣٦ lifecycle2 = getLifecycle();
                        Intrinsics.checkNotNullExpressionValue(lifecycle2, "<get-lifecycle>(...)");
                        adBannerViewPager2.m٦٥١٩(lifecycle2, bannerMergeInfo.getLongTermActivityBanner(), this.f٦٢٨٢);
                    }
                    fragmentFindInfomationBinding2 = fragmentFindInfomationBinding3;
                }
                if (fragmentFindInfomationBinding2 != null) {
                    return;
                }
            }
        }
        FragmentFindInfomationBinding fragmentFindInfomationBinding4 = this.f٦٢٨١;
        if (fragmentFindInfomationBinding4 != null) {
            ॺलऎऑ.ङछॿश(fragmentFindInfomationBinding4.tvExerciseStatus1);
            ॺलऎऑ.ङछॿश(fragmentFindInfomationBinding4.tvExerciseStatus2);
            ॺलऎऑ.ङछॿश(fragmentFindInfomationBinding4.bExercise1);
            ॺलऎऑ.ङछॿश(fragmentFindInfomationBinding4.bExercise2);
            ॺलऎऑ.ढऒॶख़(fragmentFindInfomationBinding4.nExercise);
        }
    }

    @Override // p٣٠٣.InterfaceC٤٠٢٦
    public final void mo١١١٥١(List list) {
    }

    @Override // p٣٠٣.InterfaceC٤٠٢٦
    public final void mo١١١٥٢(List list) {
    }
}