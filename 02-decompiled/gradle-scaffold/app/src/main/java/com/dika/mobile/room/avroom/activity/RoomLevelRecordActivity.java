package com.dika.mobile.room.avroom.activity;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.activity.AbstractC١٤٤٢;
import com.dika.mobile.room.avroom.adapter.level.RoomLevelRecordAdapter;
import com.dika.mobile.room.avroom.adapter.level.RoomLevelTimeAdapter;
import com.dika.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢;
import com.juxiao.androidx.widget.DrawableTextView;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelGearRewardRecordItemVO;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelGearRewardRecordVO;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelTimeInfo;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import p٠٦٤.C٢٧٣٧;
import p١٥٥.C٣١٩٣;
import p١٩٦.C٣٤١٨;
import p١٩٧.C٣٤٢٣;
import p٢٠٥.C٣٤٨٤;

@CreatePresenter(BaseRoomDetailPresenter.class)
@Metadata
public final class RoomLevelRecordActivity extends AbstractC١٤٤٢ implements InterfaceC١٦٣٢ {

    public static final /* synthetic */ int f٤٣٠٤ = 0;

    public DrawableTextView f٤٣٠٥;

    public final Object f٤٣٠٦;

    public final Object f٤٣٠٧;

    public Group f٤٣٠٨;

    public final Object f٤٣٠٩;

    public TextView f٤٣١٠;

    public View f٤٣١١;

    public RecyclerView f٤٣١٢;

    public RoomLevelTimeInfo f٤٣١٣;

    public RoomLevelGearRewardRecordVO f٤٣١٤;

    public RoomLevelRecordActivity() {
        C٢٧٣٧ r0 = new C٢٧٣٧(this, 14);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f٤٣٠٩ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, r0);
        this.f٤٣١٣ = new RoomLevelTimeInfo();
        this.f٤٣٠٦ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٣١٩٣(18));
        this.f٤٣٠٧ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new C٣١٩٣(19));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onDestroy() {
        ((RoomLevelRecordAdapter) this.f٤١٦٨).removeHeaderView((C٣٤٨٤) this.f٤٣٠٩.getValue());
        super.onDestroy();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RoomLevelGearRewardRecordItemVO roomLevelGearRewardRecordItemVO;
        List data = ((RoomLevelRecordAdapter) this.f٤١٦٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (roomLevelGearRewardRecordItemVO = (RoomLevelGearRewardRecordItemVO) data.get(i)) == null) {
            return;
        }
        RoomLevelGearRewardRecordItemVO roomLevelGearRewardRecordItemVO2 = roomLevelGearRewardRecordItemVO.getUid() > 0 ? roomLevelGearRewardRecordItemVO : null;
        if (roomLevelGearRewardRecordItemVO2 != null) {
            ऐसधर.यॿळप(this, roomLevelGearRewardRecordItemVO2.getUid());
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final String mo٦٤٤٠() {
        String string = getString(R.string.room_level_record_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤١() {
        ((BaseRoomDetailPresenter) getMvpPresenter()).m٥٦٨٢(this.f٤٣١٣.getApiDate());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final RoomLevelTimeAdapter m٤١٥٩() {
        return (RoomLevelTimeAdapter) this.f٤٣٠٧.getValue();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final boolean mo٦١٠٣() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.room.presenter.base.InterfaceC١٦٣٢
    public final void mo٥٧٠٩(RoomLevelGearRewardRecordVO roomLevelGearRewardRecordVO) throws IllegalStateException, IllegalArgumentException {
        Iterable<RoomLevelGearRewardRecordItemVO> recordList;
        this.f٤٣١٤ = roomLevelGearRewardRecordVO;
        ArrayList arrayList = new ArrayList();
        if (roomLevelGearRewardRecordVO != null && (recordList = roomLevelGearRewardRecordVO.getRecordList()) != null) {
            if (recordList.size() <= 0) {
                recordList = null;
            }
            if (recordList != null) {
                RoomLevelGearRewardRecordItemVO roomLevelGearRewardRecordItemVO = new RoomLevelGearRewardRecordItemVO();
                roomLevelGearRewardRecordItemVO.setItemType(1);
                roomLevelGearRewardRecordItemVO.setName(getString(R.string.room_level_info_room_owner_reward));
                arrayList.add(roomLevelGearRewardRecordItemVO);
                for (RoomLevelGearRewardRecordItemVO roomLevelGearRewardRecordItemVO2 : recordList) {
                    arrayList.add(roomLevelGearRewardRecordItemVO2);
                    if (roomLevelGearRewardRecordItemVO2.getRewardType() == 1) {
                        RoomLevelGearRewardRecordItemVO roomLevelGearRewardRecordItemVO3 = new RoomLevelGearRewardRecordItemVO();
                        roomLevelGearRewardRecordItemVO3.setItemType(1);
                        roomLevelGearRewardRecordItemVO3.setName(getString(R.string.room_level_info_top10));
                        arrayList.add(roomLevelGearRewardRecordItemVO3);
                    }
                }
            }
        }
        m٣٩٨٦(arrayList);
        RoomLevelGearRewardRecordVO roomLevelGearRewardRecordVO2 = this.f٤٣١٤;
        if (roomLevelGearRewardRecordVO2 != null) {
            roomLevelGearRewardRecordVO2.setRecordList(arrayList);
        }
        ((C٣٤٨٤) this.f٤٣٠٩.getValue()).setHeadInfo(roomLevelGearRewardRecordVO != null ? roomLevelGearRewardRecordVO.getHeadInfo() : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٢() {
        ?? r4;
        this.f٤٣٠٥ = findViewById(R.id.ge);
        this.f٤٣١٠ = findViewById(R.id.tv_current_time);
        this.f٤٣١٢ = findViewById(R.id.time_list);
        this.f٤٣١١ = findViewById(R.id.blank_time);
        this.f٤٣٠٨ = (Group) findViewById(R.id.ys);
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 1;
        while (true) {
            r4 = this.f٤٣٠٦;
            if (i >= 8) {
                break;
            }
            RoomLevelTimeInfo roomLevelTimeInfo = new RoomLevelTimeInfo();
            long j = jCurrentTimeMillis - (((long) i) * 86400000);
            roomLevelTimeInfo.setApiDate(TimeUtils.getDateTimeStringWithZone(j, "yyyy-MM-dd", "GMT+3"));
            roomLevelTimeInfo.setShowDate(TimeUtils.getDateTimeStringWithZone(j, "MM.dd", "GMT+3"));
            ((List) r4.getValue()).add(roomLevelTimeInfo);
            i++;
        }
        RoomLevelTimeInfo roomLevelTimeInfo2 = (RoomLevelTimeInfo) ((List) r4.getValue()).get(0);
        this.f٤٣١٣ = roomLevelTimeInfo2;
        TextView textView = this.f٤٣١٠;
        if (textView == null) {
            Intrinsics.थछबॼ("mTvCurrentTime");
            throw null;
        }
        textView.setText(roomLevelTimeInfo2.getShowDate());
        RecyclerView recyclerView = this.f٤٣١٢;
        if (recyclerView == null) {
            Intrinsics.थछबॼ("mTimeList");
            throw null;
        }
        recyclerView.setAdapter(m٤١٥٩());
        RoomLevelTimeAdapter roomLevelTimeAdapter = m٤١٥٩();
        RoomLevelTimeInfo roomLevelTimeInfo3 = this.f٤٣١٣;
        roomLevelTimeAdapter.getClass();
        Intrinsics.checkNotNullParameter(roomLevelTimeInfo3, "date");
        roomLevelTimeAdapter.f٤٣٦٣ = roomLevelTimeInfo3;
        m٤١٥٩().setOnItemClickListener(new C٣٤١٨(this, 2));
        m٤١٥٩().setNewData((List) r4.getValue());
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final int mo٦٤٤٣() {
        return R.layout.be;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٦() {
        DrawableTextView drawableTextView = this.f٤٣٠٥;
        if (drawableTextView == null) {
            Intrinsics.थछबॼ("mBgCurrentTime");
            throw null;
        }
        ॺलऎऑ.दॾउऑ(drawableTextView, new C٣٤٢٣(this, 0));
        View view = this.f٤٣١١;
        if (view == null) {
            Intrinsics.थछबॼ("mBlankTime");
            throw null;
        }
        ॺलऎऑ.दॾउऑ(view, new C٣٤٢٣(this, 1));
        ((RoomLevelRecordAdapter) this.f٤١٦٨).setOnItemClickListener(this);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final BaseQuickAdapter mo٦٤٤٧() {
        RoomLevelRecordAdapter roomLevelRecordAdapter = new RoomLevelRecordAdapter();
        roomLevelRecordAdapter.addHeaderView((C٣٤٨٤) this.f٤٣٠٩.getValue());
        return roomLevelRecordAdapter;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final boolean mo٦١٠٧() {
        return false;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}