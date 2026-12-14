package com.dika.mobile.ui.me.user.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.AbstractC٠٧٣٦;
import androidx.room.C٠٩٤٨;
import androidx.viewpager2.widget.C١٠٠٥;
import androidx.viewpager2.widget.ViewPager2;
import androidx.work.C١١٦٧;
import androidx.work.impl.C١١٠٤;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.dika.mobile.ui.me.user.fragment.UserInfoDressUpListFragment;
import com.dika.mobile.ui.me.user.fragment.UserInfoGiftListFragment;
import com.dika.mobile.ui.me.user.fragment.UserInfoMedalListFragment;
import com.dika.mobile.ui.me.user.widget.MyRelationshipView;
import com.dika.mobile.ui.me.user.widget.UserInfoHeadView;
import com.dika.mobile.ui.me.user.widget.UserLiveView;
import com.dika.mobile.ui.message.activity.AttentionListActivity;
import com.dika.mobile.ui.message.activity.FansListActivity;
import com.dika.mobile.ui.message.activity.VisitorsListActivity;
import com.dika.mobile.ui.rank.activity.VideoRankListActivity;
import com.dika.mobile.ui.wallet.activity.WalletActivity;
import com.dika.mobile.ui.web.activity.CommonWebViewActivity;
import com.dika.mobile.ui.widget.AnimationPlayerView;
import com.dika.mobile.ui.widget.FloatingScreenView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.InterfaceC٢٢٠٣;
import com.tongdaxing.erban.databinding.ActivityUserInfoBinding;
import com.tongdaxing.erban.databinding.ItemUserInfoHeadBinding;
import com.tongdaxing.erban.databinding.LayoutWidgetMyrelationshipViewBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.bean.relationship.RelationshipShowInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_core.bean.user.InRoomInfo;
import com.tongdaxing.xchat_core.bean.user.LaborInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.bean.user.VipDetailInfo;
import com.tongdaxing.xchat_core.bean.user.WearMedalBean;
import com.tongdaxing.xchat_core.bean.vip.VipGradeInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.im.friend.IIMFriendCore;
import com.tongdaxing.xchat_core.manager.play.VoiceManager;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.praise.IPraiseClient;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_core.vip.IVipClient;
import com.tongdaxing.xchat_core.vip.IVipCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p٠١٥.AbstractC٢٤٢٧;
import p٠١٦.C٢٤٣١;
import p١٨٩.InterfaceC٣٣٨٧;
import p٢٠٤.C٣٤٨١;
import p٢٠٤.InterfaceC٣٤٨٠;
import p٢٧٥.InterfaceC٣٨٢٦;
import p٢٨٤.AbstractC٣٨٦٨;
import p٣٢٥.InterfaceC٤١٧٢;
import p٣٢٥.RunnableC٤١٨١;
import p٣٢٩.C٤٢٠٠;
import p٣٣١.C٤٢١١;

@CreatePresenter(MinePresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Dual-Mode (Self/Owner vs Other-User/Visitor)
 * Detected Roles: Self vs Other User (Owner vs Visitor), Host / Room Owner vs Audience, Store Buyer / Gifter vs Wearer (Frames & Entrances), VIP / Noble / CP Couple / Paid Access
 * Self / Owner View Signals: getCurrentUserId, wallet, WalletActivity
 * Other-User / Visitor Signals: ivFollow
 * Domain Role Signals: isRoomOwner, headwear, carUrl, vipGrade
 * Key Role Branches:
 *   - L931 [VIP / CP / Paid]: if (vipGrade2 <= vipGrade) {
 *   - L957 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner()) {
 *   - L1004 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner()) {
 *   - L1434 [Store / Equip / Wear]: if (carUrl.length() > 0) {
 */
public final class UserInfoActivity extends AbstractViewOnClickListenerC١٤٤٣ implements InterfaceC٣٣٨٧, InterfaceC٣٤٨٠, InterfaceC٤١٧٢, InterfaceC٣٨٢٦, InterfaceC٢٢٠٣ {

    public static final /* synthetic */ int f٦٦١٠ = 0;

    public boolean f٦٦١١;

    public boolean f٦٦١٢;

    public C٤٢٠٠ f٦٦١٣;

    public boolean f٦٦١٤;

    public int f٦٦١٥;

    public VipGradeInfo f٦٦١٦;

    public boolean f٦٦١٧;

    public boolean f٦٦١٨;

    public boolean f٦٦١٩;

    public boolean f٦٦٢٠;

    public boolean f٦٦٢١;

    public long f٦٦٢٢;

    public final ArrayList f٦٦٢٣ = new ArrayList(4);

    public DressUpInfo f٦٦٢٤;

    public boolean f٦٦٢٥;

    public boolean f٦٦٢٦;

    public ActivityUserInfoBinding f٦٦٢٧;

    public UserInfo f٦٦٢٨;

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final boolean blackStatusBar() {
        return false;
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (i == 10 && i2 == -1) {
            ((MinePresenter) getMvpPresenter()).m٦٠٥٦(((MinePresenter) getMvpPresenter()).getCurrentUserId(), true);
        }
        super.onActivityResult(i, i2, intent);
    }

    @CoreEvent(coreClientClass = IPraiseClient.class)
    public final void onCanceledPraise(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "likedUid");
        ActivityUserInfoBinding activityUserInfoBinding = this.f٦٦٢٧;
        if (activityUserInfoBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserInfoBinding.cardFollow.setEnabled(true);
        getDialogManager().षग़य़ख();
        if (z) {
            toast(getString(R.string.cancel_attention_success));
        }
        if (!Intrinsics.ओथऱछ(str, String.valueOf(this.f٦٦٢٢))) {
            str = null;
        }
        if (str != null) {
            m٦٢٤٣(false);
        }
    }

    @CoreEvent(coreClientClass = IPraiseClient.class)
    public final void onCanceledPraiseFaith(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "cancelUid");
        ActivityUserInfoBinding activityUserInfoBinding = this.f٦٦٢٧;
        if (activityUserInfoBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserInfoBinding.cardFollow.setEnabled(true);
        getDialogManager().षग़य़ख();
        toast(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4, types: [androidx.fragment.app.Fragment, com.dika.mobile.ui.me.user.fragment.UserInfoDressUpListFragment, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7, types: [androidx.fragment.app.Fragment, com.dika.mobile.ui.me.user.fragment.UserInfoDressUpListFragment, java.lang.Object] */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) throws IllegalStateException {
        DressUpInfo dressUpInfo;
        super.onCreate(bundle);
        org.slf4j.helpers.ञड़ख़ॡ.अरचॶ(this);
        if (!DemoCache.readIsCanScreenShoot()) {
            getWindow().setFlags(8192, 8192);
        }
        ActivityUserInfoBinding activityUserInfoBindingInflate = ActivityUserInfoBinding.inflate(getLayoutInflater());
        this.f٦٦٢٧ = activityUserInfoBindingInflate;
        setContentView(activityUserInfoBindingInflate.getRoot());
        this.f٦٦٢٢ = getIntent().getLongExtra("USER_ID", 0L);
        this.f٦٦١٩ = getIntent().getBooleanExtra("IS_PREVIEW", false);
        this.f٦٦١٥ = getIntent().getIntExtra("PREVIEW_DRESS_UP_TYPE", 0);
        this.f٦٦٢٤ = (DressUpInfo) JsonParser.parseJsonObject(getIntent().getStringExtra("PREVIEW_DRESS_UP_INFO"), DressUpInfo.class);
        this.f٦٦١٤ = ((MinePresenter) getMvpPresenter()).isMyself(this.f٦٦٢٢);
        boolean z = this.f٦٦١٩;
        if (z) {
            if (this.f٦٦١٥ == 8) {
                ActivityUserInfoBinding activityUserInfoBinding = this.f٦٦٢٧;
                if (activityUserInfoBinding == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                UserInfoHeadView userInfoHeadView = activityUserInfoBinding.headView;
                DressUpInfo dressUpInfo2 = this.f٦٦٢٤;
                String backgroundPicUrl = dressUpInfo2 != null ? dressUpInfo2.getBackgroundPicUrl() : null;
                DressUpInfo dressUpInfo3 = this.f٦٦٢٤;
                String picUrl = dressUpInfo3 != null ? dressUpInfo3.getPicUrl() : null;
                DressUpInfo dressUpInfo4 = this.f٦٦٢٤;
                String vggUrl = dressUpInfo4 != null ? dressUpInfo4.getVggUrl() : null;
                userInfoHeadView.f٦٨٠٠ = z;
                userInfoHeadView.f٦٧٩٤ = backgroundPicUrl;
                userInfoHeadView.f٦٧٩٢ = picUrl;
                userInfoHeadView.f٦٧٩٣ = vggUrl;
            }
            IUserCore core = CoreManager.getCore(IUserCore.class);
            UserInfo cacheUserInfoByUid = core != null ? core.getCacheUserInfoByUid(this.f٦٦٢٢, false) : null;
            this.f٦٦٢٨ = cacheUserInfoByUid;
            if (cacheUserInfoByUid != null) {
                m٦٢٤٢();
                m٦٢٥٨(this.f٦٦٢٨);
                m٦٢٥٩(this.f٦٦٢٨);
            }
        } else {
            IUserCore core2 = CoreManager.getCore(IUserCore.class);
            if (core2 != null) {
                core2.requestUserInfoWithVisit(this.f٦٦٢٢);
            }
        }
        ActivityUserInfoBinding activityUserInfoBinding2 = this.f٦٦٢٧;
        if (activityUserInfoBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserInfoBinding2.toolbar.setRightBtnImage(this.f٦٦١٤ ? R.mipmap.mp : R.mipmap.vv);
        ActivityUserInfoBinding activityUserInfoBinding3 = this.f٦٦٢٧;
        if (activityUserInfoBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserInfoBinding3.toolbar.setOnRightImgBtnClickListener(new C١٦٨٢(this, 0));
        ActivityUserInfoBinding activityUserInfoBinding4 = this.f٦٦٢٧;
        if (activityUserInfoBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        back(activityUserInfoBinding4.toolbar);
        if (this.f٦٦١٤ || this.f٦٦١٩) {
            ActivityUserInfoBinding activityUserInfoBinding5 = this.f٦٦٢٧;
            if (activityUserInfoBinding5 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(activityUserInfoBinding5.cardChat);
            ActivityUserInfoBinding activityUserInfoBinding6 = this.f٦٦٢٧;
            if (activityUserInfoBinding6 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(activityUserInfoBinding6.cardFollow);
            ActivityUserInfoBinding activityUserInfoBinding7 = this.f٦٦٢٧;
            if (activityUserInfoBinding7 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(activityUserInfoBinding7.cardCall);
        } else {
            ActivityUserInfoBinding activityUserInfoBinding8 = this.f٦٦٢٧;
            if (activityUserInfoBinding8 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(activityUserInfoBinding8.cardChat);
            ActivityUserInfoBinding activityUserInfoBinding9 = this.f٦٦٢٧;
            if (activityUserInfoBinding9 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(activityUserInfoBinding9.cardFollow);
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new TabInfo(1, R.string.menu_medal));
        arrayList.add(new TabInfo(2, R.string.headwear));
        arrayList.add(new TabInfo(3, R.string.car));
        arrayList.add(new TabInfo(4, R.string.gift));
        ArrayList arrayList2 = this.f٦٦٢٣;
        boolean z2 = this.f٦٦١٩;
        long j = this.f٦٦٢٢;
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("IS_PREVIEW", z2);
        bundle2.putLong("UID", j);
        झढ़घॡ.ओथऱछ userInfoMedalListFragment = new UserInfoMedalListFragment();
        userInfoMedalListFragment.setArguments(bundle2);
        arrayList2.add(userInfoMedalListFragment);
        boolean z3 = this.f٦٦١٩;
        long j2 = this.f٦٦٢٢;
        Bundle bundle3 = new Bundle();
        bundle3.putBoolean("IS_PREVIEW", z3);
        bundle3.putInt("DRESS_TYPE", 0);
        bundle3.putLong("UID", j2);
        ?? userInfoDressUpListFragment = new UserInfoDressUpListFragment();
        userInfoDressUpListFragment.setArguments(bundle3);
        Intrinsics.checkNotNullParameter(this, "delegate");
        userInfoDressUpListFragment.f٦٧٥١ = this;
        arrayList2.add((Object) userInfoDressUpListFragment);
        boolean z4 = this.f٦٦١٩;
        long j3 = this.f٦٦٢٢;
        Bundle bundle4 = new Bundle();
        bundle4.putBoolean("IS_PREVIEW", z4);
        bundle4.putInt("DRESS_TYPE", 1);
        bundle4.putLong("UID", j3);
        ?? userInfoDressUpListFragment2 = new UserInfoDressUpListFragment();
        userInfoDressUpListFragment2.setArguments(bundle4);
        Intrinsics.checkNotNullParameter(this, "delegate");
        userInfoDressUpListFragment2.f٦٧٥١ = this;
        arrayList2.add((Object) userInfoDressUpListFragment2);
        boolean z5 = this.f٦٦١٤;
        boolean z6 = this.f٦٦١٩;
        long j4 = this.f٦٦٢٢;
        Bundle bundle5 = new Bundle();
        bundle5.putBoolean("IS_MYSELF", z5);
        bundle5.putBoolean("IS_PREVIEW", z6);
        bundle5.putLong("UID", j4);
        झढ़घॡ.ओथऱछ userInfoGiftListFragment = new UserInfoGiftListFragment();
        userInfoGiftListFragment.setArguments(bundle5);
        arrayList2.add(userInfoGiftListFragment);
        C٢٤٣١ r2 = new C٢٤٣١(arrayList, 1);
        r2.f٩٤٨٧ = this;
        C٤٢١١ r1 = new C٤٢١١(this);
        r1.setAdapter(r2);
        r1.setAdjustMode(true);
        ActivityUserInfoBinding activityUserInfoBinding10 = this.f٦٦٢٧;
        if (activityUserInfoBinding10 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserInfoBinding10.tabIndicator.setNavigator(r1);
        ActivityUserInfoBinding activityUserInfoBinding11 = this.f٦٦٢٧;
        if (activityUserInfoBinding11 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        ViewPager2 viewPager2 = activityUserInfoBinding11.vpContent;
        Intrinsics.checkNotNullParameter(this, "fragmentActivity");
        Intrinsics.checkNotNullParameter(arrayList2, "fragments");
        C١٦٧٤ r3 = new C١٦٧٤(this);
        r3.f٦٦٨٨ = arrayList2;
        viewPager2.setAdapter(r3);
        ActivityUserInfoBinding activityUserInfoBinding12 = this.f٦٦٢٧;
        if (activityUserInfoBinding12 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserInfoBinding12.vpContent.setOffscreenPageLimit(2);
        ActivityUserInfoBinding activityUserInfoBinding13 = this.f٦٦٢٧;
        if (activityUserInfoBinding13 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserInfoBinding13.vpContent.m٢٩٥٠(new C١٠٠٥(activityUserInfoBinding13.tabIndicator, 2));
        if (this.f٦٦١٤) {
            ActivityUserInfoBinding activityUserInfoBinding14 = this.f٦٦٢٧;
            if (activityUserInfoBinding14 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityUserInfoBinding14.headView.setVisitorNewVisible(!DemoCache.readHasClickUserVisitors());
            CoreManager.getCore(IVipCore.class).getVipGrade(((com.tongdaxing.erban.libcommon.base.ओथऱछ) this).TAG, 1);
        } else {
            ActivityUserInfoBinding activityUserInfoBinding15 = this.f٦٦٢٧;
            if (activityUserInfoBinding15 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityUserInfoBinding15.headView.setVisitorNewVisible(false);
        }
        ActivityUserInfoBinding activityUserInfoBinding16 = this.f٦٦٢٧;
        if (activityUserInfoBinding16 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ओठउख(activityUserInfoBinding16.gPreview, this.f٦٦١٩);
        ActivityUserInfoBinding activityUserInfoBinding17 = this.f٦٦٢٧;
        if (activityUserInfoBinding17 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        TextView textView = activityUserInfoBinding17.btnBuy;
        DressUpInfo dressUpInfo5 = this.f٦٦٢٤;
        textView.setText(getString(((dressUpInfo5 == null || !dressUpInfo5.isPurchased()) && ((dressUpInfo = this.f٦٦٢٤) == null || !dressUpInfo.isPurchasedAndWear())) ? R.string.buy_for_myself : R.string.txt_renewal_fee));
        if (this.f٦٦١٩) {
            ActivityUserInfoBinding activityUserInfoBinding18 = this.f٦٦٢٧;
            if (activityUserInfoBinding18 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            final int i = 0;
            activityUserInfoBinding18.btnBuy.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.me.user.activity.भधगप

                public final /* synthetic */ UserInfoActivity f٦٦٩٠;

                {
                    this.f٦٦٩٠ = this;
                }

                public final void onClick(View view) {
                    UserInfoActivity userInfoActivity = this.f٦٦٩٠;
                    switch (i) {
                        case 0:
                            DressUpInfo dressUpInfo6 = userInfoActivity.f٦٦٢٤;
                            if (dressUpInfo6 != null) {
                                String string = userInfoActivity.getString(R.string.buy_mail_item, new Object[]{String.valueOf(dressUpInfo6.getGoldPrice()), dressUpInfo6.getDressUpName(userInfoActivity.f٦٦١٥), dressUpInfo6.getEffectiveTime()});
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                userInfoActivity.getDialogManager().ऍरछय(string, true, new C١١٦٧(5, userInfoActivity, dressUpInfo6));
                                return;
                            }
                            return;
                        case 1:
                            int i2 = UserInfoActivity.f٦٦١٠;
                            userInfoActivity.finish();
                            return;
                        case 2:
                            UserInfo userInfo = userInfoActivity.f٦٦٢٨;
                            if ((userInfo == null || !userInfo.isBlock()) && !userInfoActivity.f٦٦٢١) {
                                ActivityUserInfoBinding activityUserInfoBinding19 = userInfoActivity.f٦٦٢٧;
                                if (activityUserInfoBinding19 != null) {
                                    activityUserInfoBinding19.animateImageview.m٦٥٢٩();
                                    return;
                                } else {
                                    Intrinsics.थछबॼ("_binding");
                                    throw null;
                                }
                            }
                            return;
                        default:
                            Context context = this.f٦٦٩٠;
                            UserInfo userInfo2 = context.f٦٦٢٨;
                            if (userInfo2 == null || !userInfo2.isBlock()) {
                                MinePresenter minePresenter = (MinePresenter) context.getMvpPresenter();
                                MinePresenter minePresenter2 = (MinePresenter) context.getMvpPresenter();
                                long j5 = context.f٦٦٢٢;
                                minePresenter2.getClass();
                                minePresenter.m٦٠٨٤(context, CoreManager.getCore(IIMFriendCore.class).isMyFriend(String.valueOf(j5)), context.f٦٦٢٢, false);
                                return;
                            }
                            return;
                    }
                }
            });
            ActivityUserInfoBinding activityUserInfoBinding19 = this.f٦٦٢٧;
            if (activityUserInfoBinding19 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            final int i2 = 1;
            activityUserInfoBinding19.btnCancel.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.me.user.activity.भधगप

                public final /* synthetic */ UserInfoActivity f٦٦٩٠;

                {
                    this.f٦٦٩٠ = this;
                }

                public final void onClick(View view) {
                    UserInfoActivity userInfoActivity = this.f٦٦٩٠;
                    switch (i2) {
                        case 0:
                            DressUpInfo dressUpInfo6 = userInfoActivity.f٦٦٢٤;
                            if (dressUpInfo6 != null) {
                                String string = userInfoActivity.getString(R.string.buy_mail_item, new Object[]{String.valueOf(dressUpInfo6.getGoldPrice()), dressUpInfo6.getDressUpName(userInfoActivity.f٦٦١٥), dressUpInfo6.getEffectiveTime()});
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                userInfoActivity.getDialogManager().ऍरछय(string, true, new C١١٦٧(5, userInfoActivity, dressUpInfo6));
                                return;
                            }
                            return;
                        case 1:
                            int i3 = UserInfoActivity.f٦٦١٠;
                            userInfoActivity.finish();
                            return;
                        case 2:
                            UserInfo userInfo = userInfoActivity.f٦٦٢٨;
                            if ((userInfo == null || !userInfo.isBlock()) && !userInfoActivity.f٦٦٢١) {
                                ActivityUserInfoBinding activityUserInfoBinding110 = userInfoActivity.f٦٦٢٧;
                                if (activityUserInfoBinding110 != null) {
                                    activityUserInfoBinding110.animateImageview.m٦٥٢٩();
                                    return;
                                } else {
                                    Intrinsics.थछबॼ("_binding");
                                    throw null;
                                }
                            }
                            return;
                        default:
                            Context context = this.f٦٦٩٠;
                            UserInfo userInfo2 = context.f٦٦٢٨;
                            if (userInfo2 == null || !userInfo2.isBlock()) {
                                MinePresenter minePresenter = (MinePresenter) context.getMvpPresenter();
                                MinePresenter minePresenter2 = (MinePresenter) context.getMvpPresenter();
                                long j5 = context.f٦٦٢٢;
                                minePresenter2.getClass();
                                minePresenter.m٦٠٨٤(context, CoreManager.getCore(IIMFriendCore.class).isMyFriend(String.valueOf(j5)), context.f٦٦٢٢, false);
                                return;
                            }
                            return;
                    }
                }
            });
            return;
        }
        ActivityUserInfoBinding activityUserInfoBinding20 = this.f٦٦٢٧;
        if (activityUserInfoBinding20 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserInfoBinding20.animateImageview.m٦٥٢٨(this);
        ActivityUserInfoBinding activityUserInfoBinding21 = this.f٦٦٢٧;
        if (activityUserInfoBinding21 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i3 = 2;
        activityUserInfoBinding21.animateImageview.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.me.user.activity.भधगप

            public final /* synthetic */ UserInfoActivity f٦٦٩٠;

            {
                this.f٦٦٩٠ = this;
            }

            public final void onClick(View view) {
                UserInfoActivity userInfoActivity = this.f٦٦٩٠;
                switch (i3) {
                    case 0:
                        DressUpInfo dressUpInfo6 = userInfoActivity.f٦٦٢٤;
                        if (dressUpInfo6 != null) {
                            String string = userInfoActivity.getString(R.string.buy_mail_item, new Object[]{String.valueOf(dressUpInfo6.getGoldPrice()), dressUpInfo6.getDressUpName(userInfoActivity.f٦٦١٥), dressUpInfo6.getEffectiveTime()});
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            userInfoActivity.getDialogManager().ऍरछय(string, true, new C١١٦٧(5, userInfoActivity, dressUpInfo6));
                            return;
                        }
                        return;
                    case 1:
                        int i4 = UserInfoActivity.f٦٦١٠;
                        userInfoActivity.finish();
                        return;
                    case 2:
                        UserInfo userInfo = userInfoActivity.f٦٦٢٨;
                        if ((userInfo == null || !userInfo.isBlock()) && !userInfoActivity.f٦٦٢١) {
                            ActivityUserInfoBinding activityUserInfoBinding110 = userInfoActivity.f٦٦٢٧;
                            if (activityUserInfoBinding110 != null) {
                                activityUserInfoBinding110.animateImageview.m٦٥٢٩();
                                return;
                            } else {
                                Intrinsics.थछबॼ("_binding");
                                throw null;
                            }
                        }
                        return;
                    default:
                        Context context = this.f٦٦٩٠;
                        UserInfo userInfo2 = context.f٦٦٢٨;
                        if (userInfo2 == null || !userInfo2.isBlock()) {
                            MinePresenter minePresenter = (MinePresenter) context.getMvpPresenter();
                            MinePresenter minePresenter2 = (MinePresenter) context.getMvpPresenter();
                            long j5 = context.f٦٦٢٢;
                            minePresenter2.getClass();
                            minePresenter.m٦٠٨٤(context, CoreManager.getCore(IIMFriendCore.class).isMyFriend(String.valueOf(j5)), context.f٦٦٢٢, false);
                            return;
                        }
                        return;
                }
            }
        });
        ActivityUserInfoBinding activityUserInfoBinding22 = this.f٦٦٢٧;
        if (activityUserInfoBinding22 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(activityUserInfoBinding22.cardFollow, new C١٦٨٨(this, 6));
        ActivityUserInfoBinding activityUserInfoBinding23 = this.f٦٦٢٧;
        if (activityUserInfoBinding23 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i4 = 3;
        activityUserInfoBinding23.cardChat.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.me.user.activity.भधगप

            public final /* synthetic */ UserInfoActivity f٦٦٩٠;

            {
                this.f٦٦٩٠ = this;
            }

            public final void onClick(View view) {
                UserInfoActivity userInfoActivity = this.f٦٦٩٠;
                switch (i4) {
                    case 0:
                        DressUpInfo dressUpInfo6 = userInfoActivity.f٦٦٢٤;
                        if (dressUpInfo6 != null) {
                            String string = userInfoActivity.getString(R.string.buy_mail_item, new Object[]{String.valueOf(dressUpInfo6.getGoldPrice()), dressUpInfo6.getDressUpName(userInfoActivity.f٦٦١٥), dressUpInfo6.getEffectiveTime()});
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            userInfoActivity.getDialogManager().ऍरछय(string, true, new C١١٦٧(5, userInfoActivity, dressUpInfo6));
                            return;
                        }
                        return;
                    case 1:
                        int i5 = UserInfoActivity.f٦٦١٠;
                        userInfoActivity.finish();
                        return;
                    case 2:
                        UserInfo userInfo = userInfoActivity.f٦٦٢٨;
                        if ((userInfo == null || !userInfo.isBlock()) && !userInfoActivity.f٦٦٢١) {
                            ActivityUserInfoBinding activityUserInfoBinding110 = userInfoActivity.f٦٦٢٧;
                            if (activityUserInfoBinding110 != null) {
                                activityUserInfoBinding110.animateImageview.m٦٥٢٩();
                                return;
                            } else {
                                Intrinsics.थछबॼ("_binding");
                                throw null;
                            }
                        }
                        return;
                    default:
                        Context context = this.f٦٦٩٠;
                        UserInfo userInfo2 = context.f٦٦٢٨;
                        if (userInfo2 == null || !userInfo2.isBlock()) {
                            MinePresenter minePresenter = (MinePresenter) context.getMvpPresenter();
                            MinePresenter minePresenter2 = (MinePresenter) context.getMvpPresenter();
                            long j5 = context.f٦٦٢٢;
                            minePresenter2.getClass();
                            minePresenter.m٦٠٨٤(context, CoreManager.getCore(IIMFriendCore.class).isMyFriend(String.valueOf(j5)), context.f٦٦٢٢, false);
                            return;
                        }
                        return;
                }
            }
        });
        ActivityUserInfoBinding activityUserInfoBinding24 = this.f٦٦٢٧;
        if (activityUserInfoBinding24 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(activityUserInfoBinding24.cardCall, new C١٦٨٨(this, 7));
        ActivityUserInfoBinding activityUserInfoBinding25 = this.f٦٦٢٧;
        if (activityUserInfoBinding25 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        UserInfoHeadView userInfoHeadView2 = activityUserInfoBinding25.headView;
        userInfoHeadView2.m٦٣٦٣();
        userInfoHeadView2.m٦٣٦٢();
        Intrinsics.checkNotNullParameter(this, "delegate");
        userInfoHeadView2.f٦٧٩٧ = this;
        userInfoHeadView2.getVoiceBar().f٧١٠٢ = this;
        ActivityUserInfoBinding activityUserInfoBinding26 = this.f٦٦٢٧;
        if (activityUserInfoBinding26 != null) {
            activityUserInfoBinding26.appbarView.m٧٦١٣(this);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onCurrentUserInfoUpdate(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.getUid() != this.f٦٦٢٢) {
                userInfo = null;
            }
            if (userInfo != null) {
                this.f٦٦٢٨ = userInfo;
                m٦٢٤٢();
                m٦٢٥٢();
                m٦٢٥٨(userInfo);
            }
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        super.onDestroy();
        VoiceManager.releaseAndStop();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void onGetLaborInfoSuccess(LaborInfo laborInfo) {
        ActivityUserInfoBinding activityUserInfoBinding = this.f٦٦٢٧;
        if (activityUserInfoBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        UserInfoHeadView userInfoHeadView = activityUserInfoBinding.headView;
        boolean zIsMyself = ((MinePresenter) getMvpPresenter()).isMyself(this.f٦٦٢٢);
        ItemUserInfoHeadBinding itemUserInfoHeadBinding = userInfoHeadView.f٦٧٩٨;
        if (laborInfo == null) {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(itemUserInfoHeadBinding.tvGuildTitle);
        } else {
            if (((zIsMyself || laborInfo.getStatus() == 2 || laborInfo.getStatus() == 4 || laborInfo.getAuthStatus() == 2) ? laborInfo : null) != null) {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(itemUserInfoHeadBinding.tvGuildTitle);
            } else {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(itemUserInfoHeadBinding.tvGuildTitle);
            }
        }
        itemUserInfoHeadBinding.viewGuild.m٦٣٥٧(laborInfo, zIsMyself);
    }

    @CoreEvent(coreClientClass = IVipClient.class)
    public final void onGetVipGrade(String str, int i, VipGradeInfo vipGradeInfo) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Intrinsics.checkNotNullParameter(vipGradeInfo, "vipGradeInfo");
        if (Intrinsics.ओथऱछ(str, ((com.tongdaxing.erban.libcommon.base.ओथऱछ) this).TAG) && i == 1) {
            this.f٦٦١٦ = vipGradeInfo;
        }
    }

    @CoreEvent(coreClientClass = IPraiseClient.class)
    public final void onIsLiked(boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, "uid");
        if (!kotlin.text.ङऎअइ.ॺटॸऎ(str, String.valueOf(this.f٦٦٢٢), false)) {
            str = null;
        }
        if (str != null) {
            m٦٢٤٣(z);
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onPause() {
        super.onPause();
        ऩॠओय.षग़य़ख.इॡॵग.ऴइवम().ॺलऎऑ();
    }

    @CoreEvent(coreClientClass = IPraiseClient.class)
    public final void onPraise(String str) {
        Intrinsics.checkNotNullParameter(str, "likedUid");
        ActivityUserInfoBinding activityUserInfoBinding = this.f٦٦٢٧;
        if (activityUserInfoBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserInfoBinding.cardFollow.setEnabled(true);
        getDialogManager().षग़य़ख();
        if (!Intrinsics.ओथऱछ(str, String.valueOf(this.f٦٦٢٢))) {
            str = null;
        }
        if (str != null) {
            if (this.f٦٦١٨) {
                toast(getString(R.string.attention_success_tip));
            }
            m٦٢٤٣(true);
        }
    }

    @CoreEvent(coreClientClass = IPraiseClient.class)
    public final void onPraiseFaith(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "praiseUid");
        ActivityUserInfoBinding activityUserInfoBinding = this.f٦٦٢٧;
        if (activityUserInfoBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserInfoBinding.cardFollow.setEnabled(true);
        getDialogManager().षग़य़ख();
        toast(str);
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.getUid() != this.f٦٦٢٢) {
                userInfo = null;
            }
            if (userInfo != null) {
                this.f٦٦٢٨ = userInfo;
                m٦٢٤٢();
                m٦٢٥٢();
                m٦٢٥٨(userInfo);
                m٦٢٥٩(userInfo);
            }
        }
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfoWithVisit(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.getUid() != this.f٦٦٢٢) {
                userInfo = null;
            }
            if (userInfo != null) {
                this.f٦٦٢٨ = userInfo;
                m٦٢٤٢();
                m٦٢٥٢();
                m٦٢٥٨(userInfo);
                m٦٢٥٩(userInfo);
            }
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onResume() {
        super.onResume();
        this.f٦٦١٨ = true;
    }

    public final void onStop() {
        super.onStop();
        this.f٦٦١٨ = false;
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onUpdateMyRelationship() {
        io.reactivex.internal.operators.single.ॺलऎऑ r0 = new io.reactivex.internal.operators.single.ॺलऎऑ(new io.reactivex.internal.operators.single.ॺलऎऑ(ॽएऐल.फ़घझओ.ओथऱछ(Boolean.TRUE), new C١١٠٤(new C١٦٨٨(this, 8), 17), 0), new C١١٠٤(new C١٦٨٨(this, 9), 18), 0);
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new C١١٠٤(new C٠٩٤٨(29), 20), new C١١٠٤(new C١٦٦٧(0), 21));
        r0.ञड़ख़ॡ(consumerSingleObserver);
        addDisposable(consumerSingleObserver);
    }

    @Override // p٣٢٥.InterfaceC٤١٧٢
    public final void mo١١٣٢٩() {
        runOnUiThread(new RunnableC١٦٨٣(this, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٦٢٣٧(boolean z) {
        if (!z) {
            ActivityUserInfoBinding activityUserInfoBinding = this.f٦٦٢٧;
            if (activityUserInfoBinding == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityUserInfoBinding.content.setLayerType(0, (Paint) null);
            ActivityUserInfoBinding activityUserInfoBinding2 = this.f٦٦٢٧;
            if (activityUserInfoBinding2 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityUserInfoBinding2.cardChat.setLayerType(0, (Paint) null);
            ActivityUserInfoBinding activityUserInfoBinding3 = this.f٦٦٢٧;
            if (activityUserInfoBinding3 != null) {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(activityUserInfoBinding3.icBan);
                return;
            } else {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
        }
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.gz);
        ActivityUserInfoBinding activityUserInfoBinding4 = this.f٦٦٢٧;
        if (activityUserInfoBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.glide.रझॵऋ.ओठउख(activityUserInfoBinding4.icBan, AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_ban), dimensionPixelOffset, dimensionPixelOffset);
        ActivityUserInfoBinding activityUserInfoBinding5 = this.f٦٦٢٧;
        if (activityUserInfoBinding5 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(activityUserInfoBinding5.icBan);
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        ActivityUserInfoBinding activityUserInfoBinding6 = this.f٦٦٢٧;
        if (activityUserInfoBinding6 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserInfoBinding6.content.setLayerType(2, paint);
        ActivityUserInfoBinding activityUserInfoBinding7 = this.f٦٦٢٧;
        if (activityUserInfoBinding7 != null) {
            activityUserInfoBinding7.cardChat.setLayerType(2, paint);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠٠٨٨() throws IllegalStateException, IllegalArgumentException {
        C٤٢٠٠ r0 = this.f٦٦١٣;
        if (r0 != null) {
            if (!r0.isAdded()) {
                r0 = null;
            }
            if (r0 != null) {
                r0.dismissAllowingStateLoss();
            }
        }
    }

    public final void m٦٢٣٩(int i) throws IllegalStateException, IllegalArgumentException {
        VipGradeInfo vipGradeInfo;
        VipDetailInfo vip;
        UserInfo userInfo;
        UserInfo userInfo2;
        boolean zIsMyself = ((MinePresenter) getMvpPresenter()).isMyself(this.f٦٦٢٢);
        switch (i) {
            case R.id.a0c:
                UserInfo userInfo3 = this.f٦٦٢٨;
                if ((userInfo3 == null || !userInfo3.isBlock()) && zIsMyself) {
                    startActivity(new Intent(this, FansListActivity.class));
                    return;
                }
                return;
            case R.id.a0d:
                UserInfo userInfo4 = this.f٦٦٢٨;
                if ((userInfo4 == null || !userInfo4.isBlock()) && zIsMyself) {
                    startActivity(new Intent(this, AttentionListActivity.class));
                    return;
                }
                return;
            case R.id.a0f:
                UserInfo userInfo5 = this.f٦٦٢٨;
                if ((userInfo5 == null || !userInfo5.isBlock()) && zIsMyself && (vipGradeInfo = this.f٦٦١٦) != null) {
                    DemoCache.clickUserVisitors();
                    ActivityUserInfoBinding activityUserInfoBinding = this.f٦٦٢٧;
                    if (activityUserInfoBinding == null) {
                        Intrinsics.थछबॼ("_binding");
                        throw null;
                    }
                    int vipGrade = 0;
                    activityUserInfoBinding.headView.setVisitorNewVisible(false);
                    int vipGrade2 = vipGradeInfo.getVipGrade();
                    UserInfo userInfo6 = this.f٦٦٢٨;
                    if (userInfo6 != null && (vip = userInfo6.getVip()) != null) {
                        vipGrade = vip.getVipGrade();
                    }
                    if (vipGrade2 <= vipGrade) { // [ROLE: VIP / CP / Paid]
                        VisitorsListActivity.f٦٨٧٦.getClass();
                        Intrinsics.checkNotNullParameter(this, "context");
                        startActivity(new Intent(this, VisitorsListActivity.class));
                        return;
                    } else {
                        C٣٤٨١ r1 = new C٣٤٨١(this.f٦٦١٦, 1);
                        r1.f١٢٧١٨ = this;
                        showDialogFragment(r1);
                        return;
                    }
                }
                return;
            case R.id.a1z:
                UserInfo userInfo7 = this.f٦٦٢٨;
                if ((userInfo7 == null || !userInfo7.isBlock()) && (userInfo = this.f٦٦٢٨) != null) {
                    RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                    long uid = userInfo.getUid();
                    if (currentRoomInfo == null) {
                        m٦٢٤١(uid, 3);
                        return;
                    }
                    if (!currentRoomInfo.isVideoRoom()) {
                        m٦٢٤١(uid, 3);
                        return;
                    }
                    if (AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
                        toast(R.string.on_live_can_not_skip_room);
                        return;
                    } else if (AvRoomDataManager.get().isOwnerOnMic()) {
                        toast(R.string.connect_to_anchor_can_not_skip);
                        return;
                    } else {
                        m٦٢٤١(uid, 3);
                        return;
                    }
                }
                return;
            case R.id.ab9:
                UserInfo userInfo8 = this.f٦٦٢٨;
                if ((userInfo8 == null || !userInfo8.isBlock()) && zIsMyself) {
                    Intrinsics.checkNotNullParameter(this, "context");
                    startActivity(new Intent(this, MyRelationshipListActivity.class));
                    return;
                }
                return;
            case R.id.ac8:
                UserInfo userInfo9 = this.f٦٦٢٨;
                if (userInfo9 == null || !userInfo9.isBlock()) {
                    long j = this.f٦٦٢٢;
                    Intrinsics.checkNotNullParameter(this, "context");
                    Intent intent = new Intent(this, VideoRankListActivity.class);
                    intent.putExtra("queryUid", j);
                    startActivity(intent);
                    return;
                }
                return;
            case R.id.supporter_rank_view:
                UserInfo userInfo10 = this.f٦٦٢٨;
                if (userInfo10 == null || !userInfo10.isBlock()) {
                    long j2 = this.f٦٦٢٢;
                    Intrinsics.checkNotNullParameter(this, "context");
                    Intent intent2 = new Intent(this, VideoRankListActivity.class);
                    intent2.putExtra("queryUid", j2);
                    startActivity(intent2);
                    return;
                }
                return;
            case R.id.b2c:
                UserInfo userInfo11 = this.f٦٦٢٨;
                if ((userInfo11 == null || !userInfo11.isBlock()) && (userInfo2 = this.f٦٦٢٨) != null) {
                    RoomInfo currentRoomInfo2 = AvRoomDataManager.get().getCurrentRoomInfo();
                    if (currentRoomInfo2 != null && currentRoomInfo2.isVideoRoom()) {
                        if (AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
                            toast(R.string.on_live_can_not_skip_room);
                            return;
                        } else if (AvRoomDataManager.get().isOwnerOnMic()) {
                            toast(R.string.connect_to_anchor_can_not_skip);
                            return;
                        }
                    }
                    ((MinePresenter) getMvpPresenter()).m٦٠٦٦(String.valueOf(userInfo2.getUid()));
                    return;
                }
                return;
            case R.id.bep:
                UserInfo userInfo12 = this.f٦٦٢٨;
                if (userInfo12 == null || !userInfo12.isBlock()) {
                    int i2 = CommonWebViewActivity.f٦٩٧٤;
                    AbstractC٢٤٢٧.m٨٢٤٢(this, BaseUrl.getGuildRankUrl());
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠٠٩٥() {
        finish();
        boolean z = (2 & 4) == 0;
        int i = (2 & 8) != 0 ? 0 : 13;
        Intrinsics.checkNotNullParameter(this, "context");
        Intent intent = new Intent(this, WalletActivity.class);
        intent.putExtra("RECHARGE_TYPE", 0);
        intent.putExtra("RECHARGE_REFRESH", false);
        intent.putExtra("RECHARGE_INSUFFICIENT_BALANCE", z);
        intent.putExtra("RECHARGE_INITIATE_CODE", i);
        startActivity(intent);
    }

    public final void m٦٢٤١(long j, int i) {
        ActivityUserInfoBinding activityUserInfoBinding = this.f٦٦٢٧;
        if (activityUserInfoBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserInfoBinding.headView.getVoiceBar().getClass();
        ऩॠओय.षग़य़ख.इॡॵग.ऴइवम().ॺलऎऑ();
        यईमज.ओथऱछ.छबऩआ(this, j, i, 0, 120);
    }

    public final void m٦٢٤٢() {
        if (this.f٦٦٢٥) {
            return;
        }
        this.f٦٦٢٥ = true;
        io.reactivex.internal.operators.single.ॺलऎऑ r1 = new io.reactivex.internal.operators.single.ॺलऎऑ(new io.reactivex.internal.operators.single.ॺलऎऑ(new io.reactivex.internal.operators.single.ॺलऎऑ(new io.reactivex.internal.operators.single.ॺलऎऑ(new io.reactivex.internal.operators.single.ॺलऎऑ(new io.reactivex.internal.operators.single.ॺलऎऑ(new io.reactivex.internal.operators.single.ॺलऎऑ(ॽएऐल.फ़घझओ.ओथऱछ(Boolean.TRUE), new C١١٠٤(new C١٦٨٨(this, 0), 25), 0), new C١١٠٤(new C١٦٨٨(this, 1), 13), 0), new C١١٠٤(new C١٦٨٨(this, 2), 14), 0), new C١١٠٤(new C١٦٨٨(this, 3), 15), 0), new C١١٠٤(new C١٦٨٨(this, 4), 16), 0), new C١١٠٤(new C١٦٨٨(this, 5), 19), 0), new C١١٠٤(new C١٦٨٨(this, 12), 22), 0);
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new C١١٠٤(new C١٦٦٧(1), 23), new C١١٠٤(new C١٦٦٧(2), 24));
        r1.ञड़ख़ॡ(consumerSingleObserver);
        addDisposable(consumerSingleObserver);
    }

    public final void m٦٢٤٣(boolean z) {
        this.f٦٦٢٠ = z;
        ActivityUserInfoBinding activityUserInfoBinding = this.f٦٦٢٧;
        if (activityUserInfoBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityUserInfoBinding.tvFollow.setText(getString(z ? R.string.has_attention : R.string.attention));
        ActivityUserInfoBinding activityUserInfoBinding2 = this.f٦٦٢٧;
        if (activityUserInfoBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        AppCompatTextView appCompatTextView = activityUserInfoBinding2.tvFollow;
        int i = R.color.color_15073F_100;
        appCompatTextView.setTextColor(AbstractC٣٨٦٨.getColor(this, z ? R.color.bo : R.color.white));
        ActivityUserInfoBinding activityUserInfoBinding3 = this.f٦٦٢٧;
        if (activityUserInfoBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        CardView cardView = activityUserInfoBinding3.cardFollow;
        if (z) {
            i = R.color.db;
        }
        cardView.setCardBackgroundColor(AbstractC٣٨٦٨.getColor(this, i));
        ActivityUserInfoBinding activityUserInfoBinding4 = this.f٦٦٢٧;
        if (activityUserInfoBinding4 != null) {
            activityUserInfoBinding4.ivFollow.setImageResource(z ? R.mipmap.v3 : R.mipmap.vs);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٠٢(InRoomInfo inRoomInfo) {
        if (inRoomInfo != null) {
            m٦٢٤١(inRoomInfo.getInRoomUid(), inRoomInfo.getInRoomType());
            return;
        }
        toast(R.string.not_in_room);
        ActivityUserInfoBinding activityUserInfoBinding = this.f٦٦٢٧;
        if (activityUserInfoBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        UserLiveView trackLive = activityUserInfoBinding.headView.getTrackLive();
        trackLive.f٦٨٠١.ivWave.setImageDrawable(null);
        trackLive.setVisibility(8);
        UserInfo userInfo = this.f٦٦٢٨;
        if (userInfo != null) {
            userInfo.setInRoomUid(0L);
            userInfo.setInRoomType(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٠٣(List list) {
        String avatar;
        ActivityUserInfoBinding activityUserInfoBinding = this.f٦٦٢٧;
        if (activityUserInfoBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        UserInfoHeadView userInfoHeadView = activityUserInfoBinding.headView;
        boolean zIsMyself = ((MinePresenter) getMvpPresenter()).isMyself(this.f٦٦٢٢);
        ItemUserInfoHeadBinding itemUserInfoHeadBinding = userInfoHeadView.f٦٧٩٨;
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                itemUserInfoHeadBinding.relationshipView.setupMyRelationshipView(list);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(itemUserInfoHeadBinding.tvRelationshipTitle);
                if (zIsMyself) {
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(itemUserInfoHeadBinding.ivRelationshipNext);
                    return;
                } else {
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(itemUserInfoHeadBinding.ivRelationshipNext);
                    return;
                }
            }
        }
        if (!zIsMyself) {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(itemUserInfoHeadBinding.relationshipView);
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(itemUserInfoHeadBinding.tvRelationshipTitle);
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(itemUserInfoHeadBinding.ivRelationshipNext);
            return;
        }
        MyRelationshipView myRelationshipView = itemUserInfoHeadBinding.relationshipView;
        UserInfo userInfo = userInfoHeadView.f٦٧٩٥;
        if (userInfo == null || (avatar = userInfo.getAvatar()) == null) {
            avatar = "";
        }
        UserInfo userInfo2 = userInfoHeadView.f٦٧٩٥;
        if (userInfo2 != null) {
            userInfo2.getGender();
        }
        myRelationshipView.getClass();
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        myRelationshipView.setVisibility(0);
        LayoutWidgetMyrelationshipViewBinding layoutWidgetMyrelationshipViewBinding = myRelationshipView.f٦٧٧٤;
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(layoutWidgetMyrelationshipViewBinding.gExpand);
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(layoutWidgetMyrelationshipViewBinding.gContract);
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(layoutWidgetMyrelationshipViewBinding.btnC);
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(layoutWidgetMyrelationshipViewBinding.listC);
        com.tongdaxing.erban.libcommon.glide.रझॵऋ.इॡॵग(layoutWidgetMyrelationshipViewBinding.avatarC1, avatar, true, AbstractC١٢٩٥.m٣٥١١(37.0f));
        com.tongdaxing.erban.libcommon.glide.रझॵऋ.छऎएध(layoutWidgetMyrelationshipViewBinding.avatarC2, R.mipmap.a2a);
        com.tongdaxing.erban.libcommon.glide.रझॵऋ.थछबॼ(layoutWidgetMyrelationshipViewBinding.bgC, AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.bg_myrelationship_cp_bs));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(layoutWidgetMyrelationshipViewBinding.iconNonC);
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(layoutWidgetMyrelationshipViewBinding.iconC);
        layoutWidgetMyrelationshipViewBinding.tvTimeC.setBackgroundResource(R.mipmap.dr);
        layoutWidgetMyrelationshipViewBinding.tvTimeC.setText(myRelationshipView.getContext().getString(R.string.relationship_non_time));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(itemUserInfoHeadBinding.tvRelationshipTitle);
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(itemUserInfoHeadBinding.ivRelationshipNext);
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٠٥(boolean z) {
        this.f٦٦٢٦ = z;
    }

    @Override // p٣٢٥.InterfaceC٤١٧٢
    public final void mo١١٣٣٠() {
        runOnUiThread(new RunnableC١٦٨٣(this, 0));
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٠٧(List list) {
        ActivityUserInfoBinding activityUserInfoBinding = this.f٦٦٢٧;
        if (activityUserInfoBinding != null) {
            activityUserInfoBinding.headView.setSupporterList(list);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٠٩(List list) {
        Intrinsics.checkNotNullParameter(list, "datas");
        List<WearMedalBean> list2 = CollectionsKt.ऌझअच(5, list);
        ActivityUserInfoBinding activityUserInfoBinding = this.f٦٦٢٧;
        if (activityUserInfoBinding != null) {
            activityUserInfoBinding.headView.setupGiftBadgeView(list2);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // com.google.android.material.appbar.InterfaceC٢٢٠٣
    public final void mo٩٩٦٢(AppBarLayout appBarLayout, int i) {
        if (appBarLayout != null) {
            boolean z = ((float) (-i)) / ((float) appBarLayout.getTotalScrollRange()) >= 0.99f;
            ActivityUserInfoBinding activityUserInfoBinding = this.f٦٦٢٧;
            if (activityUserInfoBinding != null) {
                activityUserInfoBinding.toolbarBg.setBackgroundResource(z ? R.drawable.ej : R.drawable.ei);
            } else {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
        }
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١١٤() {
        Intent intent = new Intent();
        intent.putExtra("DRESS_TYPE", this.f٦٦١٥);
        Unit unit = Unit.ओथऱछ;
        setResult(-1, intent);
        finish();
    }

    public final void m٦٢٥٢() {
        UserInfo userInfo = this.f٦٦٢٨;
        if (userInfo != null) {
            if (!userInfo.isGuildManager()) {
                userInfo = null;
            }
            if (userInfo != null) {
                ((MinePresenter) getMvpPresenter()).m٦٠٧٢(this.f٦٦٢٢);
                return;
            }
        }
        ((MinePresenter) getMvpPresenter()).m٦٠٨٣(this.f٦٦٢٢);
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١١٧() {
        UserInfo userInfo = this.f٦٦٢٨;
        if (userInfo != null) {
            userInfo.setBlock(true);
        }
        m٦٢٣٧(true);
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١١٨(RelationshipShowInfo relationshipShowInfo) {
        ActivityUserInfoBinding activityUserInfoBinding = this.f٦٦٢٧;
        if (activityUserInfoBinding != null) {
            activityUserInfoBinding.headView.setupRelationshipShow(relationshipShowInfo);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٢٢(List list) {
        ActivityUserInfoBinding activityUserInfoBinding = this.f٦٦٢٧;
        if (activityUserInfoBinding != null) {
            activityUserInfoBinding.headView.setHonorList(list);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // p٢٠٤.InterfaceC٣٤٨٠
    public final void mo١٠٢٢٦() {
        if (((MinePresenter) getMvpPresenter()).isMyself(this.f٦٦٢٢)) {
            CoreManager.getCore(IUserCore.class).requestUserInfo(this.f٦٦٢٢);
        }
    }

    @Override // p٢٧٥.InterfaceC٣٨٢٦
    public final void mo١٠٩٤١(int i) {
        ActivityUserInfoBinding activityUserInfoBinding = this.f٦٦٢٧;
        if (activityUserInfoBinding != null) {
            activityUserInfoBinding.vpContent.setCurrentItem(i);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٦٢٥٨(UserInfo userInfo) {
        String picUrl;
        if (userInfo == null) {
            return;
        }
        boolean zIsMyself = ((MinePresenter) getMvpPresenter()).isMyself(this.f٦٦٢٢);
        ActivityUserInfoBinding activityUserInfoBinding = this.f٦٦٢٧;
        if (activityUserInfoBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        UserInfoHeadView userInfoHeadView = activityUserInfoBinding.headView;
        AbstractC٠٧٣٦ lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        userInfoHeadView.m٦٣٦٥(userInfo, zIsMyself, lifecycle);
        m٦٢٣٧(userInfo.isBlock());
        if (this.f٦٦١٩ && this.f٦٦١٥ == 7) {
            DressUpInfo dressUpInfo = this.f٦٦٢٤;
            if (dressUpInfo != null && (picUrl = dressUpInfo.getPicUrl()) != null) {
                if (picUrl.length() <= 0) {
                    picUrl = null;
                }
                if (picUrl != null) {
                    ActivityUserInfoBinding activityUserInfoBinding2 = this.f٦٦٢٧;
                    if (activityUserInfoBinding2 == null) {
                        Intrinsics.थछबॼ("_binding");
                        throw null;
                    }
                    FloatingScreenView floatingScreenView = activityUserInfoBinding2.floatScreenView;
                    floatingScreenView.getClass();
                    Intrinsics.checkNotNullParameter(picUrl, "url");
                    floatingScreenView.f٧٠٦٥ = picUrl;
                    floatingScreenView.f٧٠٥٤ = System.currentTimeMillis();
                    RunnableC٤١٨١ r1 = floatingScreenView.f٧٠٥٩;
                    floatingScreenView.removeCallbacks(r1);
                    floatingScreenView.postDelayed(r1, 10000 / ((long) 15));
                }
            }
        } else {
            String floatScreenUrl = userInfo.getFloatScreenUrl();
            if (floatScreenUrl != null) {
                if (floatScreenUrl.length() <= 0) {
                    floatScreenUrl = null;
                }
                if (floatScreenUrl != null) {
                    ActivityUserInfoBinding activityUserInfoBinding3 = this.f٦٦٢٧;
                    if (activityUserInfoBinding3 == null) {
                        Intrinsics.थछबॼ("_binding");
                        throw null;
                    }
                    FloatingScreenView floatingScreenView2 = activityUserInfoBinding3.floatScreenView;
                    floatingScreenView2.getClass();
                    Intrinsics.checkNotNullParameter(floatScreenUrl, "url");
                    floatingScreenView2.f٧٠٦٥ = floatScreenUrl;
                    floatingScreenView2.f٧٠٥٤ = System.currentTimeMillis();
                    RunnableC٤١٨١ r2 = floatingScreenView2.f٧٠٥٩;
                    floatingScreenView2.removeCallbacks(r2);
                    floatingScreenView2.postDelayed(r2, 10000 / ((long) 15));
                }
            }
        }
        if (zIsMyself || this.f٦٦١٩) {
            ActivityUserInfoBinding activityUserInfoBinding4 = this.f٦٦٢٧;
            if (activityUserInfoBinding4 != null) {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(activityUserInfoBinding4.cardCall);
                return;
            } else {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
        }
        if (!userInfo.isShowCallButton()) {
            ActivityUserInfoBinding activityUserInfoBinding5 = this.f٦٦٢٧;
            if (activityUserInfoBinding5 != null) {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(activityUserInfoBinding5.cardCall);
                return;
            } else {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
        }
        if (!this.f٦٦١٢) {
            this.f٦٦١٢ = true;
            FirebaseStatisticManager.onFirebaseEvent("show_video_call_btn_1");
        }
        ActivityUserInfoBinding activityUserInfoBinding6 = this.f٦٦٢٧;
        if (activityUserInfoBinding6 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(activityUserInfoBinding6.cardCall);
        ActivityUserInfoBinding activityUserInfoBinding7 = this.f٦٦٢٧;
        if (activityUserInfoBinding7 != null) {
            activityUserInfoBinding7.tvCallPrice.setText(StringUtils.transformToK(userInfo.getCallPrice(), 1));
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    public final void m٦٢٥٩(UserInfo userInfo) {
        if (this.f٦٦١٩ || this.f٦٦١١ || userInfo == null || userInfo.isBlock()) {
            return;
        }
        if (userInfo.getCarVapUrl() != null) {
            String carVapUrl = userInfo.getCarVapUrl();
            Intrinsics.checkNotNullExpressionValue(carVapUrl, "getCarVapUrl(...)");
            if (carVapUrl.length() > 0) {
                this.f٦٦١١ = true;
                this.f٦٦١٧ = true;
                ActivityUserInfoBinding activityUserInfoBinding = this.f٦٦٢٧;
                if (activityUserInfoBinding == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(activityUserInfoBinding.animateImageview);
                ActivityUserInfoBinding activityUserInfoBinding2 = this.f٦٦٢٧;
                if (activityUserInfoBinding2 != null) {
                    AnimationPlayerView.m٦٥٢١(activityUserInfoBinding2.animateImageview, userInfo.getCarVapUrl(), null, null, userInfo.getCarVoiceUrl(), userInfo.getCarCustomize(), 6);
                    return;
                } else {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
            }
        }
        if (userInfo.getCarUrl() != null) {
            String carUrl = userInfo.getCarUrl();
            Intrinsics.checkNotNullExpressionValue(carUrl, "getCarUrl(...)");
            if (carUrl.length() > 0) { // [ROLE: Store / Equip / Wear]
                this.f٦٦١١ = true;
                this.f٦٦١٧ = true;
                ActivityUserInfoBinding activityUserInfoBinding3 = this.f٦٦٢٧;
                if (activityUserInfoBinding3 == null) {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(activityUserInfoBinding3.animateImageview);
                ActivityUserInfoBinding activityUserInfoBinding4 = this.f٦٦٢٧;
                if (activityUserInfoBinding4 != null) {
                    AnimationPlayerView.m٦٥٢١(activityUserInfoBinding4.animateImageview, null, DESUtils.DESAndBase64DecryptByCar(userInfo.getCarUrl()), null, userInfo.getCarVoiceUrl(), userInfo.getCarCustomize(), 5);
                } else {
                    Intrinsics.थछबॼ("_binding");
                    throw null;
                }
            }
        }
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٢٣() {
        CoreManager.getCore(IUserCore.class).requestUserInfo(this.f٦٦٢٢);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}