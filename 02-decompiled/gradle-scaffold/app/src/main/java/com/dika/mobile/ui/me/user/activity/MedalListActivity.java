package com.dika.mobile.ui.me.user.activity;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.C٠٦٨٤;
import androidx.lifecycle.C٠٧٢٨;
import androidx.lifecycle.InterfaceC٠٦٨٣;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.coroutines.C٠٨٧٠;
import androidx.work.impl.C١١٠٤;
import com.dika.mobile.base.fragment.ViewOnClickListenerC١٤٤٨;
import com.dika.mobile.room.dialog.C١٥٩٥;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.dika.mobile.ui.me.user.adapter.MedalWearListAdapter;
import com.dika.mobile.ui.me.user.fragment.MedalListFragment;
import com.juxiao.androidx.widget.AppToolBar;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.databinding.ActivityMedalListBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.base.BaseMvvmActivity;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p٠١٦.C٢٤٣١;
import p٠٢٢.AbstractC٢٥٠٩;
import p٠٤١.C٢٦٦٣;
import p١٧٨.C٣٣١٢;
import p٣١٤.C٤٠٨٩;
import p٣٣١.C٤٢١١;

@CreatePresenter(MinePresenter.class)
@Metadata
public final class MedalListActivity extends BaseMvvmActivity implements लनघय.षग़य़ख {

    public static final /* synthetic */ int f٦٥٨٥ = 0;

    public final C٠٧٢٨ f٦٥٨٦;

    public final ArrayList f٦٥٨٧;

    public final Object f٦٥٨٨;

    public final Object f٦٥٨٩;

    public C٤٠٨٩ f٦٥٩٠;

    public final Object f٦٥٩١ = new Object();

    public boolean f٦٥٩٢ = false;

    public volatile ॾॴगऩ.षग़य़ख f٦٥٩٣;

    public MedalListActivity() {
        addOnContextAvailableListener(new C١٦٦٠(this, 0));
        C١٥٩٥ r0 = new C١٥٩٥(9);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f٦٥٨٨ = kotlin.ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, r0);
        this.f٦٥٨٩ = kotlin.ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٠٨٧٠(this, 7));
        final Function0 function0 = null;
        this.f٦٥٨٦ = new C٠٧٢٨(kotlin.jvm.internal.छऎएध.ओथऱछ(C٢٦٦٣.class), new Function0<C٠٦٨٤>() { // from class: com.dika.mobile.ui.me.user.activity.MedalListActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            public final C٠٦٨٤ m٦٢١٨invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<InterfaceC٠٦٨٣>() { // from class: com.dika.mobile.ui.me.user.activity.MedalListActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            public final InterfaceC٠٦٨٣ m٦٢١٧invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<AbstractC٢٥٠٩>() { // from class: com.dika.mobile.ui.me.user.activity.MedalListActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final AbstractC٢٥٠٩ invoke() {
                AbstractC٢٥٠٩ r1;
                Function0 function1 = function0;
                return (function1 == null || (r1 = (AbstractC٢٥٠٩) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : r1;
            }
        });
        this.f٦٥٨٧ = new ArrayList(2);
    }

    @Override // com.tongdaxing.xchat_core.base.BaseMvvmActivity
    public final boolean blackStatusBar() {
        return false;
    }

    @Override // com.tongdaxing.xchat_core.base.BaseMvvmActivity
    public final Class getBindingClass() {
        return ActivityMedalListBinding.class;
    }

    @Override // androidx.activity.AbstractActivityC٠٠٣٣, androidx.lifecycle.InterfaceC٠٧٠٩
    public final InterfaceC٠٦٨٣ getDefaultViewModelProviderFactory() {
        return औठशन.ओथऱछ.ढऒॶख़(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // com.tongdaxing.xchat_core.base.BaseMvvmActivity
    public final void initiate() throws IllegalStateException, IllegalArgumentException {
        AppToolBar appToolBar = getMBinding().toolbar;
        Intrinsics.checkNotNullExpressionValue(appToolBar, "toolbar");
        back(appToolBar);
        getMBinding().toolbar.setOnRightImgBtnClickListener(new C١١٠٤(this, 12));
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new TabInfo(1, R.string.medal_type_1));
        arrayList.add(new TabInfo(2, R.string.medal_type_2));
        ArrayList arrayList2 = this.f٦٥٨٧;
        long j = m٦٢١٦();
        Bundle bundle = new Bundle();
        bundle.putInt("TYPE", 1);
        bundle.putLong("UID", j);
        झढ़घॡ.ओथऱछ medalListFragment = new MedalListFragment();
        medalListFragment.setArguments(bundle);
        arrayList2.add(medalListFragment);
        long j2 = m٦٢١٦();
        Bundle bundle2 = new Bundle();
        bundle2.putInt("TYPE", 2);
        bundle2.putLong("UID", j2);
        झढ़घॡ.ओथऱछ medalListFragment2 = new MedalListFragment();
        medalListFragment2.setArguments(bundle2);
        arrayList2.add(medalListFragment2);
        C٢٤٣١ r4 = new C٢٤٣١(arrayList, 0);
        r4.f٩٤٨٧ = this;
        C٤٢١١ r0 = new C٤٢١١(this);
        r0.setAdapter(r4);
        r0.setAdjustMode(true);
        getMBinding().tabIndicator.setNavigator(r0);
        getMBinding().viewPager.setAdapter(new C٣٣١٢(getSupportFragmentManager(), arrayList2));
        getMBinding().viewPager.setOffscreenPageLimit(2);
        com.turingfd.sdk.pri_mini.नखऴॴ.ईॽॺड(getMBinding().tabIndicator, getMBinding().viewPager);
        RecyclerView recyclerView = getMBinding().medalList;
        Context context = recyclerView.getContext();
        Intrinsics.ञड़ख़ॡ(context);
        recyclerView.setLayoutManager(new MedalListActivity$initiate$2$1(context, 5));
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setAdapter(m٦٢١٣());
        recyclerView.setHasFixedSize(true);
        recyclerView.addItemDecoration(new SpacingDecoration(recyclerView.getResources().getDimensionPixelOffset(R.dimen.dp_7), recyclerView.getResources().getDimensionPixelOffset(R.dimen.dp_5), false));
        C٠٧٢٨ r1 = this.f٦٥٨٦;
        if (((C٢٦٦٣) r1.getValue()).isMyself(m٦٢١٦())) {
            getMBinding().groupWear.setVisibility(0);
            IUserCore core = CoreManager.getCore(IUserCore.class);
            UserInfo cacheUserInfoByUid = core != null ? core.getCacheUserInfoByUid(m٦٢١٦(), true) : null;
            if (cacheUserInfoByUid != null) {
                com.tongdaxing.erban.libcommon.glide.रझॵऋ.ईॽॺड(getMBinding().avatar, cacheUserInfoByUid.getAvatar(), 0, 0, 12);
            } else {
                CoreManager.getCore(IUserCore.class).requestUserInfo(m٦٢١٦());
            }
            getMBinding().tvWear.setOnClickListener(new ViewOnClickListenerC١٤٤٨(this, 15));
            ((C٢٦٦٣) r1.getValue()).f١٠٣٨٦.m٢١٧٤(this, new C١٦٥٥(new C١٦٨٦(this, 1), 0));
            ((C٢٦٦٣) r1.getValue()).f١٠٣٨٢.m٢١٧٤(this, new C١٦٥٥(new C١٦٨٦(this, 2), 0));
        } else {
            getMBinding().groupWear.setVisibility(8);
        }
        ((C٢٦٦٣) r1.getValue()).f١٠٣٨٧.इॡॵग(this, new C١٦٥٥(new C١٦٨٦(this, 0), 0));
    }

    @Override // com.tongdaxing.xchat_core.base.BaseMvvmActivity, androidx.fragment.app.AbstractActivityC٠٦٤٤, androidx.activity.AbstractActivityC٠٠٣٣, p٠٧٢.AbstractActivityC٢٧٩٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getApplication() instanceof लनघय.षग़य़ख) {
            C٤٠٨٩ r2 = m٦٢١٤().षग़य़ख();
            this.f٦٥٩٠ = r2;
            if (r2.m١١٢٢٦()) {
                this.f٦٥٩٠.f١٤١٧٧ = getDefaultViewModelCreationExtras();
            }
        }
    }

    @Override // com.tongdaxing.xchat_core.base.BaseMvvmActivity, p٠٢٠.AbstractActivityC٢٤٩٤, androidx.fragment.app.AbstractActivityC٠٦٤٤
    public final void onDestroy() {
        super.onDestroy();
        C٤٠٨٩ r0 = this.f٦٥٩٠;
        if (r0 != null) {
            r0.f١٤١٧٧ = null;
        }
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.getUid() != m٦٢١٦()) {
                userInfo = null;
            }
            if (userInfo != null) {
                com.tongdaxing.erban.libcommon.glide.रझॵऋ.ईॽॺड(getMBinding().avatar, userInfo.getAvatar(), 0, 0, 12);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final MedalWearListAdapter m٦٢١٣() {
        return (MedalWearListAdapter) this.f٦٥٨٨.getValue();
    }

    public final ॾॴगऩ.षग़य़ख m٦٢١٤() {
        if (this.f٦٥٩٣ == null) {
            synchronized (this.f٦٥٩١) {
                try {
                    if (this.f٦٥٩٣ == null) {
                        this.f٦٥٩٣ = new ॾॴगऩ.षग़य़ख(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f٦٥٩٣;
    }

    public final Object m٦٢١٥() {
        return m٦٢١٤().ढऒॶख़();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final long m٦٢١٦() {
        return ((Number) this.f٦٥٨٩.getValue()).longValue();
    }
}