package com.dika.mobile.room.dialog.level;

import com.dika.mobile.R;

import android.app.Application;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.AbstractC٠٦٠٧;
import androidx.fragment.app.C٠٦١١;
import androidx.work.impl.constraints.C١٠٢٤;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤;
import com.dika.mobile.room.avroom.dialog.game.CountDownTimerC١٤٦٩;
import com.dika.mobile.room.avroom.fragment.level.RoomLevelContributionFragment;
import com.dika.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢;
import com.tencent.bugly.proguard.ङऎअइ;
import com.tongdaxing.erban.databinding.DialogLayoutRoomLevelBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.base.षग़य़ख;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.erban.libcommon.glide.रझॵऋ;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelGoldRewardGearVO;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelGoldRewardVO;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelNewInfo;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelTaskVo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.zhpan.bannerview.BannerViewPager;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import org.slf4j.helpers.ञड़ख़ॡ;
import p٠٥٦.C٢٦٩٥;
import p٢٠٣.C٣٤٧٦;
import p٢٠٣.C٣٤٧٧;
import p٢٠٣.RunnableC٣٤٧٥;
import p٢٤٢.C٣٦٨٥;
import ऴञॡई.ओथऱछ;

@CreatePresenter(BaseRoomDetailPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: isRoomOwner
 * Key Role Branches:
 *   - L164 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner()) {
 */
public final class RoomLevelDialog extends AbstractKeyEventCallbackC١٤٤٤<InterfaceC١٦٣٢, BaseRoomDetailPresenter<InterfaceC١٦٣٢>> implements InterfaceC١٦٣٢ {

    public static final C٣٦٨٥ f٥٧٠٥;

    public static final /* synthetic */ ऴइवम[] f٥٧٠٦;

    public RunnableC٣٤٧٥ f٥٧٠٧;

    public RunnableC٣٤٧٥ f٥٧٠٨;

    public CountDownTimerC١٤٦٩ f٥٧٠٩;

    public RoomLevelGoldRewardVO f٥٧١٠;

    public final ङऎअइ f٥٧١١ = new ङऎअइ(new C١٠٢٤(this, 27));

    public boolean f٥٧١٢;

    public RunnableC٣٤٧٥ f٥٧١٣;

    public List f٥٧١٤;

    public boolean f٥٧١٥;

    public int f٥٧١٦;

    public int f٥٧١٧;

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(RoomLevelDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogLayoutRoomLevelBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٥٧٠٦ = new ऴइवम[]{propertyReference1Impl};
        f٥٧٠٥ = new C٣٦٨٥();
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final int getRootLayoutId() {
        return R.layout.ea;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initiate() throws IllegalStateException, IllegalArgumentException {
        RunnableC٣٤٧٥ r0 = new RunnableC٣٤٧٥(this, 0);
        this.f٥٧١٣ = r0;
        m٥٤١٩().bgTask.post(r0);
        AbstractC٠٦٠٧ childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        C٠٦١١ r1 = new C٠٦١١(childFragmentManager);
        r1.m٢٠٤٨(R.id.f_contribution, new RoomLevelContributionFragment(), null);
        r1.m٢٠٤١(false);
        BannerViewPager bannerViewPager = m٥٤١٩().bTask;
        Application application = AbstractC١٢٩٥.m٣٥١٦();
        Intrinsics.checkNotNullExpressionValue(application, "getApp(...)");
        bannerViewPager.ळउॷठ(ञड़ख़ॡ.अरचॶ(application));
        bannerViewPager.अधबह = new C٢٦٩٥(3);
        bannerViewPager.रझॵऋ(getLifecycle());
        bannerViewPager.थछबॼ();
        bannerViewPager.छऎएध = new C٣٤٧٦(this, 0);
        BannerViewPager bannerViewPager2 = m٥٤١٩().bReward;
        Application application2 = AbstractC١٢٩٥.m٣٥١٦();
        Intrinsics.checkNotNullExpressionValue(application2, "getApp(...)");
        bannerViewPager2.ळउॷठ(ञड़ख़ॡ.अरचॶ(application2));
        bannerViewPager2.अधबह = new C٢٦٩٥(2);
        bannerViewPager2.रझॵऋ(getLifecycle());
        bannerViewPager2.थछबॼ();
        bannerViewPager2.छऎएध = new C٣٤٧٦(this, 1);
        ओथऱछ r2 = ((षग़य़ख) this).ॿशऔठ;
        ((BaseRoomDetailPresenter) r2.ओथऱछ()).m٥٦٨٩();
        ((BaseRoomDetailPresenter) r2.ओथऱछ()).m٥٦٩٦();
        ((BaseRoomDetailPresenter) r2.ओथऱछ()).m٥٦٩٧();
        m٥٤١٧();
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final void onDestroyView() {
        RunnableC٣٤٧٥ r0 = this.f٥٧١٣;
        if (r0 != null) {
            m٥٤١٩().bgTask.removeCallbacks(r0);
        }
        this.f٥٧١٣ = null;
        RunnableC٣٤٧٥ r1 = this.f٥٧٠٧;
        if (r1 != null) {
            m٥٤١٩().bTask.removeCallbacks(r1);
        }
        this.f٥٧٠٧ = null;
        RunnableC٣٤٧٥ r2 = this.f٥٧٠٨;
        if (r2 != null) {
            m٥٤١٩().bReward.removeCallbacks(r2);
        }
        this.f٥٧٠٨ = null;
        CountDownTimerC١٤٦٩ r3 = this.f٥٧٠٩;
        if (r3 != null) {
            r3.cancel();
        }
        this.f٥٧٠٩ = null;
        super.onDestroyView();
    }

    public final void onSetListener() {
        ॺलऎऑ.दॾउऑ(m٥٤١٩().blankTask, new C٣٤٧٧(this, 2));
        ॺलऎऑ.दॾउऑ(m٥٤١٩().btnRule, new C٣٤٧٧(this, 3));
        ॺलऎऑ.दॾउऑ(m٥٤١٩().btnRecord, new C٣٤٧٧(this, 4));
        ॺलऎऑ.दॾउऑ(m٥٤١٩().tabTask, new C٣٤٧٧(this, 5));
        ॺलऎऑ.दॾउऑ(m٥٤١٩().tabReward, new C٣٤٧٧(this, 6));
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public final void onShowRoomLevelDialog() {
        dismiss();
    }

    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧١٩(RoomLevelNewInfo roomLevelNewInfo) {
        if (roomLevelNewInfo != null) {
            रझॵऋ.थछबॼ(m٥٤١٩().ivWeek, roomLevelNewInfo.getCurrentLevelIcon());
            m٥٤١٩().tvTodayReward.setText(StringUtils.decimalFormatDown(roomLevelNewInfo.getTodayGoldReward()));
            if (AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
                m٥٤١٩().tvRoomOwnerReward.setText(StringUtils.decimalFormatDown(roomLevelNewInfo.getRoomOwnerGoldReward()));
                ॺलऎऑ.ढऒॶख़(m٥٤١٩().gRoomOwnerReward);
            } else {
                ॺलऎऑ.ङछॿश(m٥٤١٩().gRoomOwnerReward);
            }
            if (roomLevelNewInfo.getMyGoldReward() > 0.0d) {
                m٥٤١٩().tvUserReward.setText(StringUtils.decimalFormatDown(roomLevelNewInfo.getMyGoldReward()));
                ॺलऎऑ.ढऒॶख़(m٥٤١٩().gUserReward);
            } else {
                ॺलऎऑ.ङछॿश(m٥٤١٩().gUserReward);
            }
            CountDownTimerC١٤٦٩ r0 = this.f٥٧٠٩;
            if (r0 != null) {
                r0.cancel();
            }
            this.f٥٧٠٩ = null;
            CountDownTimerC١٤٦٩ r5 = new CountDownTimerC١٤٦٩(this, roomLevelNewInfo.getCountdown(), 6);
            this.f٥٧٠٩ = r5;
            r5.start();
        }
    }

    public final void m٥٤١٧() {
        m٥٤١٩().tabTask.setBackgroundResource(R.mipmap.gm);
        m٥٤١٩().tabReward.setBackgroundResource(0);
        ॺलऎऑ.ढऒॶख़(m٥٤١٩().gTask);
        ॺलऎऑ.ङछॿश(m٥٤١٩().gReward);
        if (this.f٥٧١٢) {
            return;
        }
        this.f٥٧١٢ = true;
        RunnableC٣٤٧٥ r0 = this.f٥٧٠٧;
        if (r0 != null) {
            m٥٤١٩().bTask.removeCallbacks(r0);
        }
        RunnableC٣٤٧٥ r1 = new RunnableC٣٤٧٥(this, 2);
        this.f٥٧٠٧ = r1;
        m٥٤١٩().bTask.post(r1);
    }

    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧٢٦(List list) {
        Group group = m٥٤١٩().gTask;
        Intrinsics.checkNotNullExpressionValue(group, "gTask");
        int i = 0;
        if (group.getVisibility() != 0) {
            this.f٥٧١٢ = false;
            this.f٥٧١٤ = list;
            return;
        }
        this.f٥٧١٢ = true;
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                this.f٥٧١٦ = list.size();
                m٥٤١٩().bTask.ञड़ख़ॡ(list);
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    } else if (!((RoomLevelTaskVo) it.next()).isUnlocked()) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i == -1) {
                    i = this.f٥٧١٦ - 1;
                }
                m٥٤١٩().bTask.setCurrentItem(i);
                m٥٤١٩().tvTaskNum.setText((i + 1) + "/" + this.f٥٧١٦);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DialogLayoutRoomLevelBinding m٥٤١٩() {
        return this.f٥٧١١.ॿऋओह(this, f٥٧٠٦[0]);
    }

    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧٣٤(RoomLevelGoldRewardVO roomLevelGoldRewardVO) {
        Group group = m٥٤١٩().gReward;
        Intrinsics.checkNotNullExpressionValue(group, "gReward");
        int i = 0;
        if (group.getVisibility() != 0) {
            this.f٥٧١٥ = false;
            this.f٥٧١٠ = roomLevelGoldRewardVO;
            return;
        }
        this.f٥٧١٥ = true;
        if (roomLevelGoldRewardVO != null) {
            roomLevelGoldRewardVO.dealGearList();
            List gearList = roomLevelGoldRewardVO.getGearList();
            if (gearList != null) {
                if (gearList.isEmpty()) {
                    gearList = null;
                }
                if (gearList != null) {
                    this.f٥٧١٧ = gearList.size();
                    m٥٤١٩().bReward.ञड़ख़ॡ(gearList);
                    Iterator it = gearList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                            break;
                        } else if (!((RoomLevelGoldRewardGearVO) it.next()).isUnlocked()) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (i == -1) {
                        i = this.f٥٧١٧ - 1;
                    }
                    m٥٤١٩().bReward.setCurrentItem(i);
                    m٥٤١٩().tvRewardNum.setText((i + 1) + "/" + this.f٥٧١٧);
                }
            }
        }
    }
}