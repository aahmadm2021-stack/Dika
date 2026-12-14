package com.dika.mobile.room.dialog.videoLiveTask;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import androidx.recyclerview.widget.C٠٧٧١;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.constraints.C١٠٢٤;
import com.blankj.utilcode.util.C١٣٠٧;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤;
import com.dika.mobile.room.avroom.adapter.video.VideoLiveRewardListAdapter;
import com.dika.mobile.room.avroom.adapter.video.VideoLiveTaskListAdapter;
import com.dika.mobile.room.avroom.dialog.game.CountDownTimerC١٤٦٩;
import com.dika.mobile.room.dialog.videoLiveTask.VideoLiveTaskDialog;
import com.dika.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢;
import com.dika.mobile.ui.web.js.RunnableC١٧١٤;
import com.tencent.bugly.proguard.ङऎअइ;
import com.tongdaxing.erban.databinding.DialogVideoLiveTaskBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.room.videoLiveTask.VideoLiveTaskInfo;
import com.tongdaxing.xchat_core.bean.room.videoLiveTask.VideoLiveTaskItemInfo;
import com.tongdaxing.xchat_core.bean.room.videoLiveTask.VideoLiveTaskRewardInfo;
import com.tongdaxing.xchat_core.bean.room.videoLiveTask.VideoLiveTaskRewardItemInfo;
import com.tongdaxing.xchat_core.bean.room.videoLiveTask.VideoLiveTaskSubInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.IRoomCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import kotlin.text.StringsKt;
import kotlin.ॺटॸऎ;
import p١٤٥.RunnableC٣١٦٤;
import p١٥٥.C٣١٩٣;
import p١٨٢.C٣٣٢٦;
import p١٨٢.C٣٣٢٧;
import p١٨٢.C٣٣٣١;
import p١٨٢.C٣٣٣٢;
import p١٨٢.C٣٣٣٥;
import p١٨٢.C٣٣٣٦;
import p١٨٢.InterpolatorC٣٣٣٣;
import p٢٥٧.AbstractC٣٧٤٧;
import णॵझऒ.षग़य़ख;
import ऴञॡई.ओथऱछ;
import ॶॹय़ढ़.अधबह;

@CreatePresenter(BaseRoomDetailPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Video Live Room (Camera / Stream), Host / Room Owner vs Audience
 * Domain Role Signals: isRoomOwner
 * Key Role Branches:
 *   - L216 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner()) {
 */
public final class VideoLiveTaskDialog extends AbstractKeyEventCallbackC١٤٤٤<InterfaceC١٦٣٢, BaseRoomDetailPresenter<InterfaceC١٦٣٢>> implements InterfaceC١٦٣٢, BaseQuickAdapter.OnItemChildClickListener, BaseQuickAdapter.OnItemClickListener {

    public static final InterpolatorC٣٣٣٣ f٥٧٨٧;

    public static final InterpolatorC٣٣٣٣ f٥٧٨٨;

    public static final /* synthetic */ ऴइवम[] f٥٧٨٩;

    public static final षग़य़ख f٥٧٩٠;

    public CountDownTimerC١٤٦٩ f٥٧٩١;

    public boolean f٥٧٩٢;

    public final Object f٥٧٩٣;

    public final ङऎअइ f٥٧٩٤ = new ङऎअइ(new C١٠٢٤(this, 22));

    public C٣٣٢٧ f٥٧٩٥;

    public final Object f٥٧٩٦;

    public final थछबॼ f٥٧٩٧;

    public int f٥٧٩٨;

    public RunnableC٣١٦٤ f٥٧٩٩;

    /* JADX WARN: Type inference failed for: r1v2, types: [फऎअॿ.षग़य़ख] */
    /* JADX WARN: Type inference failed for: r1v3, types: [फऎअॿ.षग़य़ख] */
    static {
        final int i = 1;
        final int i2 = 0;
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(VideoLiveTaskDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogVideoLiveTaskBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٥٧٨٩ = new ऴइवम[]{propertyReference1Impl, new MutablePropertyReference1Impl(VideoLiveTaskDialog.class, "_delegate", "get_delegate()Lcom/dika/mobile/room/dialog/videoLiveTask/VideoLiveTaskDelegate;", 0)};
        f٥٧٩٠ = new षग़य़ख(28);
        f٥٧٨٧ = new Interpolator() { // from class: फऎअॿ.षग़य़ख
            public final float getInterpolation(float f) {
                switch (i2) {
                    case 0:
                        षग़य़ख r2 = VideoLiveTaskDialog.f٥٧٩٠;
                        float f2 = अधबह.षग़य़ख(f, 0.0f, 1.0f);
                        return f2 < 0.5f ? 4.0f * f2 * f2 * f2 : 1.0f - (((float) Math.pow((f2 * (-2.0f)) + 2.0f, 3)) / 2.0f);
                    default:
                        षग़य़ख r3 = VideoLiveTaskDialog.f٥٧٩٠;
                        float f3 = 1.0f - अधबह.षग़य़ख(f, 0.0f, 1.0f);
                        return 1.0f - (f3 * f3);
                }
            }
        };
        f٥٧٨٨ = new Interpolator() { // from class: फऎअॿ.षग़य़ख
            public final float getInterpolation(float f) {
                switch (i) {
                    case 0:
                        षग़य़ख r2 = VideoLiveTaskDialog.f٥٧٩٠;
                        float f2 = अधबह.षग़य़ख(f, 0.0f, 1.0f);
                        return f2 < 0.5f ? 4.0f * f2 * f2 * f2 : 1.0f - (((float) Math.pow((f2 * (-2.0f)) + 2.0f, 3)) / 2.0f);
                    default:
                        षग़य़ख r3 = VideoLiveTaskDialog.f٥٧٩٠;
                        float f3 = 1.0f - अधबह.षग़य़ख(f, 0.0f, 1.0f);
                        return 1.0f - (f3 * f3);
                }
            }
        };
    }

    public VideoLiveTaskDialog() {
        C٣١٩٣ r0 = new C٣١٩٣(12);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f٥٧٩٣ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, r0);
        this.f٥٧٩٦ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٣١٩٣(13));
        this.f٥٧٩٧ = new थछबॼ();
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final int getRootLayoutId() {
        return R.layout.fw;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final void initiate() {
        this.f٥٧٩٢ = DemoCache.hasShowVideoLiveAni(String.valueOf(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid()));
        m٥٤٧١().rewardList.setAdapter(m٥٤٦٩());
        m٥٤٧١().rewardList.addOnScrollListener(new C٠٧٧١(this, 3));
        m٥٤٦٩().setOnItemClickListener(this);
        RecyclerView recyclerView = m٥٤٧١().taskList;
        ?? r1 = this.f٥٧٩٦;
        recyclerView.setAdapter((VideoLiveTaskListAdapter) r1.getValue());
        ((VideoLiveTaskListAdapter) r1.getValue()).setOnItemChildClickListener(this);
        ओथऱछ r0 = ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ;
        ((BaseRoomDetailPresenter) r0.ओथऱछ()).m٥٦٧١();
        ((BaseRoomDetailPresenter) r0.ओथऱछ()).m٥٦٩٤();
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final void onDestroyView() {
        RunnableC٣١٦٤ r0 = this.f٥٧٩٩;
        if (r0 != null) {
            m٥٤٧١().rewardList.removeCallbacks(r0);
        }
        this.f٥٧٩٩ = null;
        C٣٣٢٧ r1 = this.f٥٧٩٥;
        if (r1 != null) {
            ValueAnimator valueAnimator = r1.f١٢٤١٠;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            r1.f١٢٤١٠ = null;
            r1.setVisibility(4);
            r1.f١٢٤٠٨ = 1.0f;
            r1.setAlpha(1.0f);
            r1.invalidate();
        }
        C٣٣٢٧ r2 = this.f٥٧٩٥;
        if (r2 != null) {
            m٥٤٧١().getRoot().getOverlay().remove(r2);
        }
        this.f٥٧٩٥ = null;
        CountDownTimerC١٤٦٩ r3 = this.f٥٧٩١;
        if (r3 != null) {
            r3.cancel();
        }
        this.f٥٧٩١ = null;
        super.onDestroyView();
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        VideoLiveTaskItemInfo videoLiveTaskItemInfo;
        List<VideoLiveTaskItemInfo> data = ((VideoLiveTaskListAdapter) this.f٥٧٩٦.getValue()).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (videoLiveTaskItemInfo = (VideoLiveTaskItemInfo) data.get(i)) == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.lk) {
            if (numValueOf != null && numValueOf.intValue() == R.id.a3z) {
                ((BaseRoomDetailPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٦٥٤(videoLiveTaskItemInfo.getMissionId());
                return;
            }
            return;
        }
        if (AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
            if (videoLiveTaskItemInfo.getMissionId() == 1 || videoLiveTaskItemInfo.getMissionId() == 8) {
                return;
            }
            AbstractC٣٧٤٧ r4 = m٥٤٦٥();
            if (r4 != null) {
                r4.m١٠٦٩٢(videoLiveTaskItemInfo.getMissionId());
            }
            dismiss();
            return;
        }
        AbstractC٣٧٤٧ r3 = m٥٤٦٥();
        if (r3 != null) {
            C٣٣٢٦.f١٢٤٠٥.getClass();
            C٣٣٢٦ r5 = new C٣٣٢٦();
            Intrinsics.checkNotNullParameter(r3, "delegate");
            r5.f١٢٤٠٦ = r3;
            r3.showDialogFragment(r5);
        }
        dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) throws IllegalStateException {
        VideoLiveTaskRewardItemInfo videoLiveTaskRewardItemInfo;
        List<VideoLiveTaskRewardItemInfo> data = m٥٤٦٩().getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (videoLiveTaskRewardItemInfo = (VideoLiveTaskRewardItemInfo) data.get(i)) == null) {
            return;
        }
        int status = videoLiveTaskRewardItemInfo.getStatus();
        if (status == 0) {
            C١٣٠٧.m٣٥٤١(getString(R.string.video_live_reward_can_not_receive), new Object[0]);
            return;
        }
        if (status != 1) {
            if (status != 2) {
                return;
            }
            C١٣٠٧.m٣٥٤١(getString(R.string.video_live_reward_received), new Object[0]);
            return;
        }
        AbstractC٣٧٤٧ r5 = m٥٤٦٥();
        if (r5 != null) {
            int missionId = videoLiveTaskRewardItemInfo.getMissionId();
            int gold = videoLiveTaskRewardItemInfo.getGold();
            C٣٣٣٦.f١٢٤٣٧.getClass();
            C٣٣٣٦ r0 = new C٣٣٣٦();
            Bundle bundle = new Bundle();
            bundle.putInt("missionId", missionId);
            bundle.putInt("gold", gold);
            r0.setArguments(bundle);
            Intrinsics.checkNotNullParameter(r5, "delegate");
            r0.f١٢٤٣٨ = r5;
            r5.showDialogFragment(r0);
        }
    }

    public final void onSetListener() {
        ॺलऎऑ.दॾउऑ(m٥٤٧١().blankClose, new C٣٣٣٥(this, 0));
        ॺलऎऑ.दॾउऑ(m٥٤٧١().icRule, new C٣٣٣٥(this, 1));
    }

    @CoreEvent(coreClientClass = IRoomCoreClient.class)
    public final void onUpdateVideoLiveTaskReward() {
        ((BaseRoomDetailPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٦٩٤();
    }

    public final AbstractC٣٧٤٧ m٥٤٦٥() {
        return (AbstractC٣٧٤٧) this.f٥٧٩٧.ओथऱछ(this, f٥٧٨٩[1]);
    }

    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧٠٧(int i, List list) throws IllegalStateException {
        AbstractC٣٧٤٧ r0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        if (list != null) {
            if ((!list.isEmpty() ? list : null) != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (str != null && str.length() != 0) {
                        spannableStringBuilder.append(str);
                        spannableStringBuilder.append("\n\n");
                    }
                }
            }
        }
        String string = spannableStringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String str2 = StringsKt.ऌझअच(string, "\n\n");
        if (str2.length() <= 0 || (r0 = m٥٤٦٥()) == null) {
            return;
        }
        C٣٣٣٢.f١٢٤٢٦.getClass();
        Intrinsics.checkNotNullParameter(str2, "content");
        C٣٣٣٢ r2 = new C٣٣٣٢();
        Bundle bundle = new Bundle();
        bundle.putInt("missionId", i);
        bundle.putString("content", str2);
        r2.setArguments(bundle);
        r0.showDialogFragment(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧١٥(VideoLiveTaskInfo videoLiveTaskInfo) {
        if (videoLiveTaskInfo != null) {
            for (VideoLiveTaskItemInfo videoLiveTaskItemInfo : videoLiveTaskInfo.getMissionList()) {
                switch (videoLiveTaskItemInfo.getMissionId()) {
                    case 1:
                        videoLiveTaskItemInfo.setTaskTitle(getString(R.string.video_live_task_1));
                        videoLiveTaskItemInfo.setIcRes(R.mipmap.wa);
                        VideoLiveTaskSubInfo videoLiveTaskSubInfo = (VideoLiveTaskSubInfo) videoLiveTaskItemInfo.getSubTask().get(0);
                        String smartNumber = StringUtils.formatSmartNumber(videoLiveTaskSubInfo.getProcess());
                        String smartNumber2 = StringUtils.formatSmartNumber(videoLiveTaskSubInfo.getTotalProcess());
                        videoLiveTaskSubInfo.setProcessStr(getString(R.string.video_live_task_unit_1, smartNumber, smartNumber2));
                        videoLiveTaskSubInfo.setTitle(getString(R.string.video_live_task_1_1, smartNumber2));
                        break;
                    case 2:
                        videoLiveTaskItemInfo.setTaskTitle(getString(R.string.video_live_task_2));
                        videoLiveTaskItemInfo.setIcRes(R.mipmap.w7);
                        VideoLiveTaskSubInfo videoLiveTaskSubInfo2 = (VideoLiveTaskSubInfo) videoLiveTaskItemInfo.getSubTask().get(0);
                        String smartNumber3 = StringUtils.formatSmartNumber(videoLiveTaskSubInfo2.getProcess());
                        String smartNumber4 = StringUtils.formatSmartNumber(videoLiveTaskSubInfo2.getTotalProcess());
                        videoLiveTaskSubInfo2.setProcessStr(getString(R.string.video_live_task_unit_2, smartNumber3, smartNumber4));
                        videoLiveTaskSubInfo2.setTitle(getString(R.string.video_live_task_2_1, smartNumber4));
                        break;
                    case 3:
                        videoLiveTaskItemInfo.setTaskTitle(getString(R.string.video_live_task_3));
                        videoLiveTaskItemInfo.setIcRes(R.mipmap.w1);
                        VideoLiveTaskSubInfo videoLiveTaskSubInfo3 = (VideoLiveTaskSubInfo) videoLiveTaskItemInfo.getSubTask().get(0);
                        String smartNumber5 = StringUtils.formatSmartNumber(videoLiveTaskSubInfo3.getProcess());
                        String smartNumber6 = StringUtils.formatSmartNumber(videoLiveTaskSubInfo3.getTotalProcess());
                        videoLiveTaskSubInfo3.setProcessStr(getString(R.string.video_live_task_unit_3, smartNumber5, smartNumber6));
                        videoLiveTaskSubInfo3.setTitle(getString(R.string.video_live_task_3_1, smartNumber6));
                        VideoLiveTaskSubInfo videoLiveTaskSubInfo4 = (VideoLiveTaskSubInfo) videoLiveTaskItemInfo.getSubTask().get(1);
                        String smartNumber7 = StringUtils.formatSmartNumber(videoLiveTaskSubInfo4.getProcess());
                        String smartNumber8 = StringUtils.formatSmartNumber(videoLiveTaskSubInfo4.getTotalProcess());
                        videoLiveTaskSubInfo4.setProcessStr(getString(R.string.video_live_task_unit_5, smartNumber7, smartNumber8));
                        videoLiveTaskSubInfo4.setTitle(getString(R.string.video_live_task_3_2, smartNumber8));
                        break;
                    case 4:
                        videoLiveTaskItemInfo.setTaskTitle(getString(R.string.video_live_task_4));
                        videoLiveTaskItemInfo.setIcRes(R.mipmap.w3);
                        VideoLiveTaskSubInfo videoLiveTaskSubInfo5 = (VideoLiveTaskSubInfo) videoLiveTaskItemInfo.getSubTask().get(0);
                        String smartNumber9 = StringUtils.formatSmartNumber(videoLiveTaskSubInfo5.getProcess());
                        String smartNumber10 = StringUtils.formatSmartNumber(videoLiveTaskSubInfo5.getTotalProcess());
                        videoLiveTaskSubInfo5.setProcessStr(getString(R.string.video_live_task_unit_4, smartNumber9, smartNumber10));
                        videoLiveTaskSubInfo5.setTitle(getString(R.string.video_live_task_4_1, smartNumber10));
                        VideoLiveTaskSubInfo videoLiveTaskSubInfo6 = (VideoLiveTaskSubInfo) videoLiveTaskItemInfo.getSubTask().get(1);
                        String smartNumber11 = StringUtils.formatSmartNumber(videoLiveTaskSubInfo6.getProcess());
                        String smartNumber12 = StringUtils.formatSmartNumber(videoLiveTaskSubInfo6.getTotalProcess());
                        videoLiveTaskSubInfo6.setProcessStr(getString(R.string.video_live_task_unit_4, smartNumber11, smartNumber12));
                        videoLiveTaskSubInfo6.setTitle(getString(R.string.video_live_task_4_2, smartNumber12));
                        break;
                    case 5:
                        videoLiveTaskItemInfo.setTaskTitle(getString(R.string.video_live_task_5));
                        videoLiveTaskItemInfo.setIcRes(R.mipmap.w6);
                        VideoLiveTaskSubInfo videoLiveTaskSubInfo7 = (VideoLiveTaskSubInfo) videoLiveTaskItemInfo.getSubTask().get(0);
                        String smartNumber13 = StringUtils.formatSmartNumber(videoLiveTaskSubInfo7.getProcess());
                        String smartNumber14 = StringUtils.formatSmartNumber(videoLiveTaskSubInfo7.getTotalProcess());
                        videoLiveTaskSubInfo7.setProcessStr(getString(R.string.video_live_task_unit_4, smartNumber13, smartNumber14));
                        videoLiveTaskSubInfo7.setTitle(getString(R.string.video_live_task_5_1, smartNumber14));
                        VideoLiveTaskSubInfo videoLiveTaskSubInfo8 = (VideoLiveTaskSubInfo) videoLiveTaskItemInfo.getSubTask().get(1);
                        String smartNumber15 = StringUtils.formatSmartNumber(videoLiveTaskSubInfo8.getProcess());
                        String smartNumber16 = StringUtils.formatSmartNumber(videoLiveTaskSubInfo8.getTotalProcess());
                        videoLiveTaskSubInfo8.setProcessStr(getString(R.string.video_live_task_unit_5, smartNumber15, smartNumber16));
                        videoLiveTaskSubInfo8.setTitle(getString(R.string.video_live_task_5_2, smartNumber16));
                        break;
                    case 6:
                        videoLiveTaskItemInfo.setTaskTitle(getString(R.string.video_live_task_6));
                        videoLiveTaskItemInfo.setIcRes(R.mipmap.w8);
                        VideoLiveTaskSubInfo videoLiveTaskSubInfo9 = (VideoLiveTaskSubInfo) videoLiveTaskItemInfo.getSubTask().get(0);
                        String smartNumber17 = StringUtils.formatSmartNumber(videoLiveTaskSubInfo9.getProcess());
                        String smartNumber18 = StringUtils.formatSmartNumber(videoLiveTaskSubInfo9.getTotalProcess());
                        videoLiveTaskSubInfo9.setProcessStr(getString(R.string.video_live_task_unit_4, smartNumber17, smartNumber18));
                        videoLiveTaskSubInfo9.setTitle(getString(R.string.video_live_task_6_1, smartNumber18));
                        VideoLiveTaskSubInfo videoLiveTaskSubInfo10 = (VideoLiveTaskSubInfo) videoLiveTaskItemInfo.getSubTask().get(1);
                        String smartNumber19 = StringUtils.formatSmartNumber(videoLiveTaskSubInfo10.getProcess());
                        String smartNumber20 = StringUtils.formatSmartNumber(videoLiveTaskSubInfo10.getTotalProcess());
                        videoLiveTaskSubInfo10.setProcessStr(smartNumber19 + "/" + smartNumber20);
                        videoLiveTaskSubInfo10.setTitle(getString(R.string.video_live_task_6_2, smartNumber20));
                        break;
                    case 7:
                        videoLiveTaskItemInfo.setTaskTitle(getString(R.string.video_live_task_7));
                        videoLiveTaskItemInfo.setIcRes(R.mipmap.w5);
                        VideoLiveTaskSubInfo videoLiveTaskSubInfo11 = (VideoLiveTaskSubInfo) videoLiveTaskItemInfo.getSubTask().get(0);
                        String smartNumber21 = StringUtils.formatSmartNumber(videoLiveTaskSubInfo11.getProcess());
                        String smartNumber22 = StringUtils.formatSmartNumber(videoLiveTaskSubInfo11.getTotalProcess());
                        videoLiveTaskSubInfo11.setProcessStr(getString(R.string.video_live_task_unit_4, smartNumber21, smartNumber22));
                        videoLiveTaskSubInfo11.setTitle(getString(R.string.video_live_task_7_1, smartNumber22));
                        break;
                    case 8:
                        videoLiveTaskItemInfo.setTaskTitle(getString(R.string.video_live_task_8));
                        videoLiveTaskItemInfo.setIcRes(R.mipmap.w0);
                        VideoLiveTaskSubInfo videoLiveTaskSubInfo12 = (VideoLiveTaskSubInfo) videoLiveTaskItemInfo.getSubTask().get(0);
                        videoLiveTaskSubInfo12.setProcessStr(getString(R.string.video_live_task_unit_6, StringUtils.formatSmartNumber(videoLiveTaskSubInfo12.getProcess()), StringUtils.formatSmartNumber(videoLiveTaskSubInfo12.getTotalProcess())));
                        videoLiveTaskSubInfo12.setTitle(getString(R.string.video_live_task_8_1));
                        break;
                }
            }
            ((VideoLiveTaskListAdapter) this.f٥٧٩٦.getValue()).setNewData(videoLiveTaskInfo.getMissionList());
            CountDownTimerC١٤٦٩ r0 = this.f٥٧٩١;
            if (r0 != null) {
                r0.cancel();
            }
            this.f٥٧٩١ = null;
            CountDownTimerC١٤٦٩ r9 = new CountDownTimerC١٤٦٩(this, videoLiveTaskInfo.getCountdown(), 5);
            this.f٥٧٩١ = r9;
            r9.start();
        }
    }

    public final void m٥٤٦٨(int i) throws IllegalStateException, IllegalArgumentException {
        AbstractC٠٧٦٨ layoutManager = m٥٤٧١().rewardList.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        RecyclerView recyclerView = m٥٤٧١().rewardList;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "rewardList");
        int iComputeHorizontalScrollRange = recyclerView.computeHorizontalScrollRange() - recyclerView.computeHorizontalScrollExtent();
        if (iComputeHorizontalScrollRange <= 0) {
            return;
        }
        int i2 = ((int) अधबह.षग़य़ख(((i + 0.5f) * (recyclerView.computeHorizontalScrollRange() / m٥٤٦٩().getItemCount())) - (recyclerView.computeHorizontalScrollExtent() / 2.0f), 0.0f, iComputeHorizontalScrollRange)) - recyclerView.computeHorizontalScrollOffset();
        int i3 = recyclerView.getLayoutDirection() == 1 ? -i2 : i2;
        int i4 = this.f٥٧٩٨;
        Integer numValueOf = i4 > 0 ? Integer.valueOf(i4) : null;
        if (numValueOf != null) {
            iComputeHorizontalScrollRange = numValueOf.intValue();
        }
        int i5 = अधबह.ञड़ख़ॡ((int) ((((long) Math.abs(i2)) * 900) / ((long) iComputeHorizontalScrollRange)), 1, DescriptorProtos$Edition.EDITION_LEGACY_VALUE);
        C٣٣٣١ r3 = new C٣٣٣١(linearLayoutManager, i);
        if (i3 != 0) {
            recyclerView.addOnScrollListener(r3);
            recyclerView.smoothScrollBy(i3, 0, f٥٧٨٨, i5);
        } else {
            View viewFindViewByPosition = linearLayoutManager.findViewByPosition(i);
            if (viewFindViewByPosition != null) {
                recyclerView.scrollBy(((linearLayoutManager.getDecoratedMeasuredWidth(viewFindViewByPosition) / 2) + linearLayoutManager.getDecoratedLeft(viewFindViewByPosition)) - ((((linearLayoutManager.getWidth() - linearLayoutManager.getPaddingLeft()) - linearLayoutManager.getPaddingRight()) / 2) + linearLayoutManager.getPaddingLeft()), 0);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final VideoLiveRewardListAdapter m٥٤٦٩() {
        return (VideoLiveRewardListAdapter) this.f٥٧٩٣.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0092 A[PHI: r8
      0x0092: PHI (r8v17 java.lang.Integer) = (r8v8 java.lang.Integer), (r8v11 java.lang.Integer) binds: [B:24:0x0090, B:38:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧٢٤(VideoLiveTaskRewardInfo videoLiveTaskRewardInfo) {
        List rewardList;
        int i;
        if (videoLiveTaskRewardInfo == null || (rewardList = videoLiveTaskRewardInfo.getRewardList()) == null) {
            return;
        }
        if (rewardList.isEmpty()) {
            rewardList = null;
        }
        if (rewardList != null) {
            m٥٤٦٩().setNewData(rewardList);
            int size = rewardList.size();
            int finishCount = videoLiveTaskRewardInfo.getFinishCount();
            m٥٤٧١().seekBar.setMaxStepCount(size);
            m٥٤٧١().seekBar.setCurrentStep(finishCount);
            m٥٤٧١().tvReward.setText(getString(R.string.video_live_task_count, Integer.valueOf(finishCount), Integer.valueOf(size)));
            if (this.f٥٧٩٢) {
                return;
            }
            this.f٥٧٩٢ = true;
            DemoCache.saveShowVideoLiveAni(String.valueOf(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid()));
            Iterator it = rewardList.iterator();
            int iIntValue = 0;
            int i2 = 0;
            while (true) {
                i = -1;
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (((VideoLiveTaskRewardItemInfo) it.next()).getStatus() == 1) {
                    break;
                } else {
                    i2++;
                }
            }
            Integer numValueOf = Integer.valueOf(i2);
            if (i2 < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                Iterator it2 = rewardList.iterator();
                int i3 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i3 = -1;
                        break;
                    } else if (((VideoLiveTaskRewardItemInfo) it2.next()).getStatus() == 2) {
                        break;
                    } else {
                        i3++;
                    }
                }
                numValueOf = Integer.valueOf(i3);
                if (i3 < 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    Iterator it3 = rewardList.iterator();
                    int i4 = 0;
                    while (it3.hasNext()) {
                        if (((VideoLiveTaskRewardItemInfo) it3.next()).getStatus() == 0) {
                            i = i4;
                            break;
                        }
                        i4++;
                    }
                    Integer numValueOf2 = i >= 0 ? Integer.valueOf(i) : null;
                    if (numValueOf2 != null) {
                        iIntValue = numValueOf2.intValue();
                    }
                }
            }
            m٥٤٧١().rewardList.post(new RunnableC١٧١٤(this, iIntValue, 10));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DialogVideoLiveTaskBinding m٥٤٧١() {
        return this.f٥٧٩٤.ॿऋओह(this, f٥٧٨٩[0]);
    }
}