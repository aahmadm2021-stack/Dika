package com.dika.mobile.room.dialog;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.HandlerC١٢٨٨;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٥;
import com.dika.mobile.presenter.rank.RankListPresenter;
import com.dika.mobile.presenter.rankinglist.IRankingListView;
import com.dika.mobile.room.avroom.adapter.func.RoomHourRankListAdapter;
import com.dika.mobile.room.avroom.fragment.video.C١٤٨٨;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.rank.RankInfo;
import com.tongdaxing.xchat_core.bean.rank.RankItemInfo;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٢١٢.C٣٥١٥;

@CreatePresenter(RankListPresenter.class)
@Metadata
public final class RoomHourRankListDialog extends AbstractC١٤٥٥<RoomHourRankListAdapter, IRankingListView, RankListPresenter> implements IRankingListView {

    public TextView f٥٦٤٤;

    public long f٥٦٤٥;

    public View f٥٦٤٦;

    public AppCompatTextView f٥٦٤٨;

    public long f٥٦٤٩;

    public final Object f٥٦٥٠ = kotlin.ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C١٥٩٨(this, 2));

    public final HandlerC١٢٨٨ f٥٦٤٧ = new HandlerC١٢٨٨(this, Looper.getMainLooper(), 2);

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void onDestroyView() {
        this.f٥٦٤٧.removeCallbacksAndMessages((Object) null);
        super.onDestroyView();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.presenter.rankinglist.IRankingListView
    public final void onGetHourRankListResult(RankInfo rankInfo) throws IllegalStateException, IllegalArgumentException {
        long countdown = rankInfo != null ? rankInfo.getCountdown() : 0L;
        long now = rankInfo != null ? rankInfo.getNow() : 0L;
        List rankVoList = rankInfo != null ? rankInfo.getRankVoList() : null;
        this.f٥٦٤٥ = countdown;
        this.f٥٦٤٩ = now;
        boolean z = countdown > 0 && now > 0;
        HandlerC١٢٨٨ r1 = this.f٥٦٤٧;
        r1.removeCallbacksAndMessages((Object) null);
        if (z) {
            AppCompatTextView appCompatTextView = this.f٥٦٤٨;
            if (appCompatTextView != null) {
                appCompatTextView.setText(this.f٤١٩٣.getString(R.string.rank_list_item_countdown, new Object[]{TimeUtils.secondToMS(this.f٥٦٤٥)}));
            }
            r1.sendMessageDelayed(Message.obtain(r1), 1000L);
        } else {
            AppCompatTextView appCompatTextView2 = this.f٥٦٤٨;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setText(this.f٤١٩٣.getString(R.string.rank_list_item_countdown, new Object[]{TimeUtils.getDateTimeString(this.f٥٦٤٩, "MM-dd HH:mm:ss")}));
            }
            r1.removeCallbacksAndMessages((Object) null);
        }
        m٤٠٤٨(rankVoList);
        ((C٣٥١٥) this.f٥٦٥٠.getValue()).setHeadInfo(rankInfo != null ? rankInfo.getLastTop1() : null);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RankItemInfo rankItemInfo;
        if (m٤٠٥٥()) {
            return;
        }
        List<RankItemInfo> data = ((RoomHourRankListAdapter) this.f٤١٩٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (rankItemInfo = (RankItemInfo) data.get(i)) == null) {
            return;
        }
        if (!rankItemInfo.isRoomOpenFlag()) {
            ऐसधर.यॿळप(this.f٤١٩٣, rankItemInfo.getUid());
            return;
        }
        Context context = this.f٤١٩٣;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        यईमज.ओथऱछ.छबऩआ(context, rankItemInfo.getUid(), rankItemInfo.getLivingRoomType(), 0, 120);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٢٩() {
        View view = this.f٥٦٤٦;
        if (view != null) {
            view.setOnClickListener(new ViewOnClickListenerC١٦٠٩(this, 1));
        }
        TextView textView = this.f٥٦٤٤;
        if (textView != null) {
            textView.setOnClickListener(new C١٤٨٨(this, 4));
        }
        ((RoomHourRankListAdapter) this.f٤١٩٨).setOnItemClickListener(this);
        ((RoomHourRankListAdapter) this.f٤١٩٨).setOnItemChildClickListener(this);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦١٤٥(Window window) {
        super.mo٦١٤٥(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes != null) {
            attributes.dimAmount = 0.0f;
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣١() {
        ((RankListPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).getHourRankList();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final BaseQuickAdapter mo٥٥٣٢() {
        RoomHourRankListAdapter roomHourRankListAdapter = new RoomHourRankListAdapter();
        roomHourRankListAdapter.addHeaderView((C٣٥١٥) this.f٥٦٥٠.getValue());
        return roomHourRankListAdapter;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final boolean mo٥٥٣٣() {
        return false;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٤() {
        ((RankListPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).getHourRankList();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥, com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.e_;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٦() {
        ((RankListPresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).getHourRankList();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final boolean mo٦١٥٦() {
        return true;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٥
    public final void mo٥٥٣٨(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f٥٦٤٦ = view.findViewById(R.id.i6);
        this.f٥٦٤٨ = view.findViewById(R.id.b4p);
        this.f٥٦٤٤ = view.findViewById(R.id.tv_rule);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦١٥٨() {
        return 80;
    }
}