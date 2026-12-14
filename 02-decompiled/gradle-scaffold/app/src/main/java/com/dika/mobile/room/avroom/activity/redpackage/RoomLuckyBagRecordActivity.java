package com.dika.mobile.room.avroom.activity.redpackage;

import android.content.Intent;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.activity.AbstractC١٤٤٢;
import com.dika.mobile.presenter.redpackage.IRedPackageView;
import com.dika.mobile.presenter.redpackage.RedPackagePresenter;
import com.dika.mobile.room.avroom.adapter.packet.RoomLuckyBagRecordAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo;
import com.turingfd.sdk.pri_mini.ऐसधर;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p٢٨٤.AbstractC٣٨٦٨;

@CreatePresenter(RedPackagePresenter.class)
@Metadata
public final class RoomLuckyBagRecordActivity extends AbstractC١٤٤٢ implements IRedPackageView {

    public static final /* synthetic */ int f٤٣٤٩ = 0;

    public String f٤٣٥١ = "";

    public String f٤٣٥٠ = "";

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final boolean blackStatusBar() {
        return false;
    }

    @Override // com.dika.mobile.presenter.redpackage.IRedPackageView
    public final void onGetRoomLuckyDetailListResult(List list) throws IllegalStateException, IllegalArgumentException {
        m٣٩٨٦(list);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LuckyBagInfo luckyBagInfo;
        if (m٣٩٧٤()) {
            return;
        }
        List data = ((RoomLuckyBagRecordAdapter) this.f٤١٦٨).getData();
        if (i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (luckyBagInfo = (LuckyBagInfo) data.get(i)) == null) {
            return;
        }
        ऐसधर.यॿळप(this, luckyBagInfo.getUid());
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onReloadData() {
        ((RedPackagePresenter) getMvpPresenter()).getRoomLuckyDetailList(this.f٤٣٥١, this.f٤٣٥٠, this.f٤١٦٩);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final String mo٦٤٤٠() {
        String string = getString(R.string.lucky_bag_detail);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤١() {
        this.f٤١٦٦.setRefreshing(true);
        ((RedPackagePresenter) getMvpPresenter()).getRoomLuckyDetailList(this.f٤٣٥١, this.f٤٣٥٠, this.f٤١٦٩);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٢٠٧(Intent intent) {
        String stringExtra;
        String stringExtra2;
        String str = "";
        if (intent == null || (stringExtra = intent.getStringExtra("LUCKY_BAG_ID")) == null) {
            stringExtra = "";
        }
        this.f٤٣٥١ = stringExtra;
        if (intent != null && (stringExtra2 = intent.getStringExtra("LUCKY_BAG_TYPE")) != null) {
            str = stringExtra2;
        }
        this.f٤٣٥٠ = str;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٤() {
        ((RedPackagePresenter) getMvpPresenter()).getRoomLuckyDetailList(this.f٤٣٥١, this.f٤٣٥٠, this.f٤١٦٩);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٥(AppToolBar appToolBar) {
        TextPaint paint;
        Intrinsics.checkNotNullParameter(appToolBar, "toolbar");
        appToolBar.setLeftImgRes(R.drawable.bitmap_icon_arrow_left_white);
        TextView tvTitle = appToolBar.getTvTitle();
        if (tvTitle != null && (paint = tvTitle.getPaint()) != null) {
            paint.setTypeface(Typeface.DEFAULT_BOLD);
        }
        appToolBar.setTitleColor(AbstractC٣٨٦٨.getColor(this, R.color.white));
        appToolBar.setBackgroundColor(AbstractC٣٨٦٨.getColor(this, R.color.ns));
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٦() {
        ((RoomLuckyBagRecordAdapter) this.f٤١٦٨).setOnItemClickListener(this);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final BaseQuickAdapter mo٦٤٤٧() {
        return new RoomLuckyBagRecordAdapter();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}