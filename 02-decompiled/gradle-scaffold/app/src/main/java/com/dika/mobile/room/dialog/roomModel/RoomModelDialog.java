package com.dika.mobile.room.dialog.roomModel;

import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.C٠٩٤٥;
import androidx.work.impl.constraints.C١٠٢٤;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٤٦;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤;
import com.dika.mobile.room.avroom.adapter.roomModel.RoomModelListAdapter;
import com.dika.mobile.room.avroom.adapter.roomModel.RoomModelRenewalAdapter;
import com.dika.mobile.room.avroom.adapter.roomModel.RoomModelSeatAdapter;
import com.dika.mobile.room.dialog.roomModel.RoomModelDialog;
import com.dika.mobile.ui.wallet.activity.WalletHalfScreenActivity;
import com.dika.mobile.ui.widget.AnimationPlayerView;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tencent.bugly.proguard.ङऎअइ;
import com.tongdaxing.erban.databinding.DialogLayoutRoomModelBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.base.षग़य़ख;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelItemInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelRenewalInfo;
import com.tongdaxing.xchat_core.bean.room.roomModel.RoomModelUserInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.ninepatch.ओथऱछ;
import com.tongdaxing.xchat_core.room.presenter.RoomModelPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomModelView;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import io.reactivex.internal.observers.LambdaObserver;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import kotlin.ॺटॸऎ;
import p٠٢٦.CountDownTimerC٢٥٣٦;
import p٠٢٦.C٢٥٢١;
import p٠٢٦.C٢٥٢٨;
import p٠٢٦.C٢٥٣٢;
import आॻख़ऱ.ईॽॺड;
import ॠडउऎ.ॺलऎऑ;

@CreatePresenter(RoomModelPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Self / Owner View Signals: wallet, WalletHalfScreenActivity
 * Domain Role Signals: isRoomOwner
 * Key Role Branches:
 *   - L648 [Host / Master / Slave]: if (roomModelUserInfo2 == null || !roomModelUserInfo2.isRoomOwner()) {
 *   - L671 [Host / Master / Slave]: if (roomModelUserInfo3 == null || !roomModelUserInfo3.isRoomOwner()) {
 *   - L685 [Host / Master / Slave]: if (roomModelUserInfo4 == null || !roomModelUserInfo4.isRoomOwner()) {
 */
public final class RoomModelDialog extends AbstractKeyEventCallbackC١٤٤٤<IRoomModelView, RoomModelPresenter> implements IRoomModelView, View.OnClickListener {

    public static final ईॽॺड f٥٧٤٠;

    public static final /* synthetic */ ऴइवम[] f٥٧٤١;

    public final Object f٥٧٤٢;

    public long f٥٧٤٣;

    public RoomModelInfo f٥٧٤٤;

    public final Object f٥٧٤٥;

    public boolean f٥٧٤٦;

    public boolean f٥٧٤٧;

    public long f٥٧٤٨;

    public final ङऎअइ f٥٧٤٩ = new ङऎअइ(new C١٠٢٤(this, 11));

    public RoomModelUserInfo f٥٧٥٠;

    public Object f٥٧٥١;

    public final Object f٥٧٥٢;

    public CountDownTimerC٢٥٣٦ f٥٧٥٣;

    public CountDownTimerC٢٥٣٦ f٥٧٥٤;

    public int f٥٧٥٥;

    public LambdaObserver f٥٧٥٦;

    public RoomModelItemInfo f٥٧٥٧;

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(RoomModelDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogLayoutRoomModelBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٥٧٤١ = new ऴइवम[]{propertyReference1Impl};
        f٥٧٤٠ = new ईॽॺड();
    }

    public RoomModelDialog() {
        ओथऱछ r0 = new ओथऱछ(16);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f٥٧٤٥ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, r0);
        this.f٥٧٥٢ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new ओथऱछ(17));
        this.f٥٧٤٢ = ॺटॸऎ.ओथऱछ(lazyThreadSafetyMode, new ओथऱछ(18));
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final int getRootLayoutId() {
        return R.layout.eh;
    }

    public final void initiate() {
        RecyclerView recyclerView = m٥٤٤٩().rvModel;
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(m٥٤٤٦());
        RecyclerView recyclerView2 = m٥٤٤٩().rvSeats;
        recyclerView2.setHasFixedSize(true);
        recyclerView2.addItemDecoration(new SpacingDecoration(recyclerView2.getResources().getDimensionPixelOffset(R.dimen.m2), 0, false));
        recyclerView2.setAdapter(m٥٤٥٤());
        RecyclerView recyclerView3 = m٥٤٤٩().rvRenewal;
        recyclerView3.setHasFixedSize(true);
        recyclerView3.addItemDecoration(new SpacingDecoration(recyclerView3.getResources().getDimensionPixelOffset(R.dimen.m2), 0, false));
        recyclerView3.setAdapter(m٥٤٤٨());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v33, types: [java.lang.Object, उऑॻऴ.छकवध] */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.lang.Object, उऑॻऴ.छकवध] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.lang.Object, उऑॻऴ.छकवध] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.Object, उऑॻऴ.छकवध] */
    public void onClick(View view) throws IllegalStateException {
        int iIntValue;
        int i;
        if (Intrinsics.ओथऱछ(view, m٥٤٤٩().blankView)) {
            dismiss();
            return;
        }
        if (Intrinsics.ओथऱछ(view, m٥٤٤٩().icRule)) {
            ?? r9 = this.f٥٧٥١;
            if (r9 != 0) {
                r9.mo٨٥٦٧(BaseUrl.ROOM_MODEL_RULE_TYPE_NORMAL);
            }
            dismiss();
            return;
        }
        if (Intrinsics.ओथऱछ(view, m٥٤٤٩().ruleFreeTime)) {
            ?? r10 = this.f٥٧٥١;
            if (r10 != 0) {
                r10.mo٨٥٦٧(BaseUrl.ROOM_MODEL_RULE_TYPE_FREE_TIME);
                return;
            }
            return;
        }
        if (Intrinsics.ओथऱछ(view, m٥٤٤٩().ruleRemain)) {
            ?? r11 = this.f٥٧٥١;
            if (r11 != 0) {
                r11.mo٨٥٦٧(BaseUrl.ROOM_MODEL_RULE_TYPE_EXTRA_TIME);
                return;
            }
            return;
        }
        if (Intrinsics.ओथऱछ(view, m٥٤٤٩().icRenewal)) {
            RoomModelItemInfo roomModelItemInfo = this.f٥٧٥٧;
            if (roomModelItemInfo != null) {
                C٢٥٢٨.f١٠٠٠٦.getClass();
                Intrinsics.checkNotNullParameter(roomModelItemInfo, "roomModel");
                C٢٥٢٨ r0 = new C٢٥٢٨();
                Bundle bundle = new Bundle();
                bundle.putSerializable("data", roomModelItemInfo);
                r0.setArguments(bundle);
                r0.f١٠٠٠٧ = this;
                m٥٤٤٧(r0);
                return;
            }
            return;
        }
        if (Intrinsics.ओथऱछ(view, m٥٤٤٩().btnUse) || Intrinsics.ओथऱछ(view, m٥٤٤٩().btnFreeUse)) {
            RoomModelItemInfo roomModelItemInfo2 = this.f٥٧٥٧;
            if (roomModelItemInfo2 != null) {
                i = roomModelItemInfo2.roomMode;
                iIntValue = ((Number) roomModelItemInfo2.seats.get(roomModelItemInfo2.selectedSeatsIndex)).intValue();
            } else {
                iIntValue = 0;
                i = 0;
            }
            RoomModelUserInfo roomModelUserInfo = this.f٥٧٥٠;
            if ((roomModelUserInfo != null ? roomModelUserInfo.getRoomId() : 0L) <= 0 || i <= 0 || iIntValue <= 0) {
                return;
            }
            RoomModelUserInfo roomModelUserInfo2 = this.f٥٧٥٠;
            if (roomModelUserInfo2 != null && !roomModelUserInfo2.isUpdate()) {
                ?? r1 = this.f٥٧٥١;
                if (r1 != 0) {
                    r1.mo٨٥٦٦(i, iIntValue);
                }
                dismiss();
                return;
            }
            RoomModelUserInfo roomModelUserInfo3 = this.f٥٧٥٠;
            boolean z = roomModelUserInfo3 != null && i == roomModelUserInfo3.getRoomMode();
            if (z) {
                RoomModelUserInfo roomModelUserInfo4 = this.f٥٧٥٠;
                if (iIntValue > (roomModelUserInfo4 != null ? roomModelUserInfo4.getSeatCount() : 0)) {
                    RoomModelUserInfo roomModelUserInfo5 = this.f٥٧٥٠;
                    if (roomModelUserInfo5 != null) {
                        long roomId = roomModelUserInfo5.getRoomId();
                        Number numberValueOf = roomId > 0 ? Long.valueOf(roomId) : null;
                        if (numberValueOf != null) {
                            long jLongValue = numberValueOf.longValue();
                            FirebaseStatisticManager.onFirebaseEvent("click_room_mode_" + i);
                            ((षग़य़ख) this).ॿशऔठ.ओथऱछ().selectRoomModel(jLongValue, i, iIntValue);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            String string = getString(!z ? R.string.room_model_update_model_tip : R.string.room_model_update_seat_tip);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C٢٥٢١ r2 = ॺलऎऑ.अरचॶ(C٢٥٢١.f٩٩٨٥, string, (String) null, 5);
            C٢٥٣٢ r3 = new C٢٥٣٢(this, i, iIntValue, 1);
            Intrinsics.checkNotNullParameter(r3, "delegate");
            r2.f٩٩٨٩ = r3;
            m٥٤٤٧(r2);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        this.f٥٧٥٦ = IMNetEaseManager.get().getChatRoomEventObservable().ॺलऎऑ(new com.tongdaxing.xchat_core.manager.music.षग़य़ख(new C٠٩٤٥(this, 20), 20), io.reactivex.internal.functions.षग़य़ख.ॺलऎऑ, io.reactivex.internal.functions.षग़य़ख.षग़य़ख);
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final void onDestroyView() {
        super.onDestroyView();
        io.reactivex.disposables.षग़य़ख r0 = this.f٥٧٥٦;
        if (r0 != null) {
            if (r0.isDisposed()) {
                r0 = null;
            }
            if (r0 != null) {
                r0.dispose();
            }
        }
        this.f٥٧٥٦ = null;
        m٥٤٥١();
    }

    public final void onGetRoomModelInfoResult(RoomModelInfo roomModelInfo) {
        List list;
        if (roomModelInfo != null) {
            List list2 = roomModelInfo.modeInfoList;
            Intrinsics.checkNotNullExpressionValue(list2, "modeInfoList");
            RoomModelItemInfo roomModelItemInfo = null;
            if ((!list2.isEmpty() ? roomModelInfo : null) != null) {
                RoomModelUserInfo roomModelUserInfo = this.f٥٧٥٠;
                if (roomModelUserInfo != null) {
                    if (roomModelUserInfo.getRoomMode() == -1) {
                        roomModelUserInfo.setRoomMode(roomModelInfo.selectedRoomMode);
                    }
                    if (roomModelUserInfo.getSeatCount() == -1) {
                        roomModelUserInfo.setSeatCount(roomModelInfo.seats);
                    }
                }
                this.f٥٧٤٤ = roomModelInfo;
                List list3 = roomModelInfo.modeInfoList;
                Intrinsics.checkNotNullExpressionValue(list3, "modeInfoList");
                Iterator it = list3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    RoomModelItemInfo roomModelItemInfo2 = (RoomModelItemInfo) it.next();
                    roomModelItemInfo2.dealData();
                    RoomModelUserInfo roomModelUserInfo2 = this.f٥٧٥٠;
                    if (roomModelUserInfo2 != null && roomModelUserInfo2.getRoomMode() == roomModelItemInfo2.roomMode) {
                        long j = roomModelItemInfo2.monthFreeTimestamp;
                        if (j == -1) {
                            m٥٤٥١();
                        } else {
                            this.f٥٧٤٨ = j;
                            this.f٥٧٤٣ = roomModelItemInfo2.extraTimestamp;
                        }
                        if (!this.f٥٧٤٦) {
                            this.f٥٧٥٥ = roomModelInfo.modeInfoList.indexOf(roomModelItemInfo2);
                            List list4 = roomModelItemInfo2.seats;
                            RoomModelUserInfo roomModelUserInfo3 = this.f٥٧٥٠;
                            int iIndexOf = list4.indexOf(Integer.valueOf(roomModelUserInfo3 != null ? roomModelUserInfo3.getSeatCount() : 0));
                            roomModelItemInfo2.selectedSeatsIndex = iIndexOf >= 0 ? iIndexOf : 0;
                            this.f٥٧٥٧ = roomModelItemInfo2;
                        }
                    }
                }
                if (this.f٥٧٤٦) {
                    RoomModelItemInfo roomModelItemInfo3 = this.f٥٧٥٧;
                    int selectedSeatsIndex = roomModelItemInfo3 != null ? roomModelItemInfo3.getSelectedSeatsIndex() : 0;
                    RoomModelItemInfo roomModelItemInfo4 = this.f٥٧٥٧;
                    int selectedRenewalIndex = roomModelItemInfo4 != null ? roomModelItemInfo4.getSelectedRenewalIndex() : 0;
                    RoomModelItemInfo roomModelItemInfo5 = (RoomModelItemInfo) roomModelInfo.modeInfoList.get(this.f٥٧٥٥);
                    this.f٥٧٥٧ = roomModelItemInfo5;
                    if (roomModelItemInfo5 != null) {
                        roomModelItemInfo5.selectedSeatsIndex = selectedSeatsIndex;
                    }
                    if (roomModelItemInfo5 != null) {
                        roomModelItemInfo5.selectedRenewalIndex = selectedRenewalIndex;
                    }
                }
                if (this.f٥٧٥٧ == null) {
                    RoomModelInfo roomModelInfo2 = this.f٥٧٤٤;
                    if (roomModelInfo2 != null && (list = roomModelInfo2.modeInfoList) != null) {
                        roomModelItemInfo = (RoomModelItemInfo) list.get(0);
                    }
                    this.f٥٧٥٧ = roomModelItemInfo;
                }
                this.f٥٧٤٦ = false;
                m٥٤٤٦().setNewData(roomModelInfo.modeInfoList);
                RoomModelListAdapter roomModelListAdapter = m٥٤٤٦();
                roomModelListAdapter.f٤٣٩٠ = this.f٥٧٥٥;
                roomModelListAdapter.notifyDataSetChanged();
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().loading);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٤٩().cDetail);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٤٩().rvModel);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٤٩().rvSeats);
                m٥٤٥٠();
                m٥٤٥٢();
                RoomModelUserInfo roomModelUserInfo4 = this.f٥٧٥٠;
                if (roomModelUserInfo4 == null || !roomModelUserInfo4.isRoomOpen()) {
                    return;
                }
                m٥٤٥٣();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003e  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final void onInitArguments(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            RoomModelUserInfo serializable = arguments.getSerializable("userInfo");
            RoomModelUserInfo roomModelUserInfo = serializable instanceof RoomModelUserInfo ? serializable : null;
            this.f٥٧٥٠ = roomModelUserInfo;
            if (roomModelUserInfo != null) {
                Number numberValueOf = Long.valueOf(roomModelUserInfo.getRoomId());
                Number number = numberValueOf.longValue() > 0 ? numberValueOf : null;
                if (number != null) {
                    ((षग़य़ख) this).ॿशऔठ.ओथऱछ().getRoomModelInfo(number.longValue());
                } else {
                    dismiss();
                }
            } else {
                dismiss();
            }
        }
        this.f٥٧٤٧ = DemoCache.readHasClick30Mic();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onRoomModelClickRenewalBtn(RoomModelRenewalInfo roomModelRenewalInfo) {
        if (roomModelRenewalInfo != null) {
            Locale locale = Locale.US;
            String string = this.f٤١٧٩.getString(R.string.room_model_buy_content);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(locale, string, Arrays.copyOf(new Object[]{String.valueOf(roomModelRenewalInfo.price), this.f٤١٧٩.getString(roomModelRenewalInfo.roomModeNameRes), this.f٤١٧٩.getString(roomModelRenewalInfo.nameRes)}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            Spanned spannedFromHtml = Html.fromHtml(str);
            C٢٥٢١ r1 = ॺलऎऑ.अरचॶ(C٢٥٢١.f٩٩٨٥, (String) null, getString(R.string.buy_for_myself), 3);
            Intrinsics.ञड़ख़ॡ(spannedFromHtml);
            Intrinsics.checkNotNullParameter(spannedFromHtml, "span");
            r1.f٩٩٨٦ = spannedFromHtml;
            C٢٥٣٢ r2 = new C٢٥٣٢(this, roomModelRenewalInfo.roomMode, roomModelRenewalInfo.purchaseType, 0);
            Intrinsics.checkNotNullParameter(r2, "delegate");
            r1.f٩٩٨٩ = r2;
            m٥٤٤٧(r1);
        }
    }

    public final void onRoomModelPurchaseSuccess() {
        RoomModelUserInfo roomModelUserInfo = this.f٥٧٥٠;
        if (roomModelUserInfo != null) {
            Number numberValueOf = Long.valueOf(roomModelUserInfo.getRoomId());
            if (numberValueOf.longValue() <= 0) {
                numberValueOf = null;
            }
            if (numberValueOf != null) {
                long jLongValue = numberValueOf.longValue();
                this.f٥٧٤٦ = true;
                ((षग़य़ख) this).ॿशऔठ.ओथऱछ().getRoomModelInfo(jLongValue);
            }
        }
    }

    public final void onSetListener() {
        m٥٤٤٩().blankView.setOnClickListener(this);
        m٥٤٤٩().icRule.setOnClickListener(this);
        m٥٤٤٩().ruleFreeTime.setOnClickListener(this);
        m٥٤٤٩().ruleRemain.setOnClickListener(this);
        m٥٤٤٩().icRenewal.setOnClickListener(this);
        m٥٤٤٩().btnUse.setOnClickListener(this);
        m٥٤٤٩().btnFreeUse.setOnClickListener(this);
        final int i = 0;
        m٥٤٤٦().setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener(this) { // from class: उऑॻऴ.ॿशऔठ

            public final /* synthetic */ RoomModelDialog f١٠٠٣٧;

            {
                this.f١٠٠٣٧ = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                List list;
                RoomModelItemInfo roomModelItemInfo;
                Integer num;
                List list2;
                RoomModelItemInfo roomModelItemInfo2;
                switch (i) {
                    case 0:
                        RoomModelDialog roomModelDialog = this.f١٠٠٣٧;
                        roomModelDialog.f٥٧٥٥ = i2;
                        roomModelDialog.f٥٧٥٧ = (RoomModelItemInfo) roomModelDialog.m٥٤٤٦().getData().get(i2);
                        roomModelDialog.m٥٤٥٠();
                        roomModelDialog.m٥٤٥٢();
                        break;
                    case 1:
                        RoomModelDialog roomModelDialog2 = this.f١٠٠٣٧;
                        RoomModelInfo roomModelInfo = roomModelDialog2.f٥٧٤٤;
                        boolean z = false;
                        if (roomModelInfo != null && (list = roomModelInfo.modeInfoList) != null && (roomModelItemInfo = (RoomModelItemInfo) list.get(roomModelDialog2.f٥٧٥٥)) != null) {
                            if (roomModelItemInfo.roomMode == 1 && (num = (Integer) roomModelItemInfo.seats.get(i2)) != null && num.intValue() == 31 && !roomModelDialog2.f٥٧٤٧) {
                                z = true;
                            }
                            roomModelItemInfo.selectedSeatsIndex = i2;
                            roomModelDialog2.f٥٧٥٧ = roomModelItemInfo;
                        }
                        RoomModelSeatAdapter roomModelSeatAdapter = roomModelDialog2.m٥٤٥٤();
                        roomModelSeatAdapter.f٤٣٩٦ = i2;
                        roomModelSeatAdapter.notifyDataSetChanged();
                        roomModelDialog2.m٥٤٥٢();
                        if (z) {
                            DemoCache.click30Mic();
                            roomModelDialog2.f٥٧٤٧ = true;
                            roomModelDialog2.m٥٤٤٦().notifyDataSetChanged();
                        }
                        break;
                    default:
                        RoomModelDialog roomModelDialog3 = this.f١٠٠٣٧;
                        RoomModelInfo roomModelInfo2 = roomModelDialog3.f٥٧٤٤;
                        if (roomModelInfo2 != null && (list2 = roomModelInfo2.modeInfoList) != null && (roomModelItemInfo2 = (RoomModelItemInfo) list2.get(roomModelDialog3.f٥٧٥٥)) != null) {
                            roomModelItemInfo2.selectedRenewalIndex = i2;
                            roomModelDialog3.f٥٧٥٧ = roomModelItemInfo2;
                        }
                        RoomModelRenewalAdapter roomModelRenewalAdapter = roomModelDialog3.m٥٤٤٨();
                        roomModelRenewalAdapter.f٤٣٩٣ = i2;
                        roomModelRenewalAdapter.notifyDataSetChanged();
                        roomModelDialog3.onRoomModelClickRenewalBtn((RoomModelRenewalInfo) roomModelDialog3.m٥٤٤٨().getData().get(i2));
                        break;
                }
            }
        });
        final int i2 = 1;
        m٥٤٥٤().setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener(this) { // from class: उऑॻऴ.ॿशऔठ

            public final /* synthetic */ RoomModelDialog f١٠٠٣٧;

            {
                this.f١٠٠٣٧ = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) {
                List list;
                RoomModelItemInfo roomModelItemInfo;
                Integer num;
                List list2;
                RoomModelItemInfo roomModelItemInfo2;
                switch (i2) {
                    case 0:
                        RoomModelDialog roomModelDialog = this.f١٠٠٣٧;
                        roomModelDialog.f٥٧٥٥ = i3;
                        roomModelDialog.f٥٧٥٧ = (RoomModelItemInfo) roomModelDialog.m٥٤٤٦().getData().get(i3);
                        roomModelDialog.m٥٤٥٠();
                        roomModelDialog.m٥٤٥٢();
                        break;
                    case 1:
                        RoomModelDialog roomModelDialog2 = this.f١٠٠٣٧;
                        RoomModelInfo roomModelInfo = roomModelDialog2.f٥٧٤٤;
                        boolean z = false;
                        if (roomModelInfo != null && (list = roomModelInfo.modeInfoList) != null && (roomModelItemInfo = (RoomModelItemInfo) list.get(roomModelDialog2.f٥٧٥٥)) != null) {
                            if (roomModelItemInfo.roomMode == 1 && (num = (Integer) roomModelItemInfo.seats.get(i3)) != null && num.intValue() == 31 && !roomModelDialog2.f٥٧٤٧) {
                                z = true;
                            }
                            roomModelItemInfo.selectedSeatsIndex = i3;
                            roomModelDialog2.f٥٧٥٧ = roomModelItemInfo;
                        }
                        RoomModelSeatAdapter roomModelSeatAdapter = roomModelDialog2.m٥٤٥٤();
                        roomModelSeatAdapter.f٤٣٩٦ = i3;
                        roomModelSeatAdapter.notifyDataSetChanged();
                        roomModelDialog2.m٥٤٥٢();
                        if (z) {
                            DemoCache.click30Mic();
                            roomModelDialog2.f٥٧٤٧ = true;
                            roomModelDialog2.m٥٤٤٦().notifyDataSetChanged();
                        }
                        break;
                    default:
                        RoomModelDialog roomModelDialog3 = this.f١٠٠٣٧;
                        RoomModelInfo roomModelInfo2 = roomModelDialog3.f٥٧٤٤;
                        if (roomModelInfo2 != null && (list2 = roomModelInfo2.modeInfoList) != null && (roomModelItemInfo2 = (RoomModelItemInfo) list2.get(roomModelDialog3.f٥٧٥٥)) != null) {
                            roomModelItemInfo2.selectedRenewalIndex = i3;
                            roomModelDialog3.f٥٧٥٧ = roomModelItemInfo2;
                        }
                        RoomModelRenewalAdapter roomModelRenewalAdapter = roomModelDialog3.m٥٤٤٨();
                        roomModelRenewalAdapter.f٤٣٩٣ = i3;
                        roomModelRenewalAdapter.notifyDataSetChanged();
                        roomModelDialog3.onRoomModelClickRenewalBtn((RoomModelRenewalInfo) roomModelDialog3.m٥٤٤٨().getData().get(i3));
                        break;
                }
            }
        });
        final int i3 = 2;
        m٥٤٤٨().setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener(this) { // from class: उऑॻऴ.ॿशऔठ

            public final /* synthetic */ RoomModelDialog f١٠٠٣٧;

            {
                this.f١٠٠٣٧ = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i4) {
                List list;
                RoomModelItemInfo roomModelItemInfo;
                Integer num;
                List list2;
                RoomModelItemInfo roomModelItemInfo2;
                switch (i3) {
                    case 0:
                        RoomModelDialog roomModelDialog = this.f١٠٠٣٧;
                        roomModelDialog.f٥٧٥٥ = i4;
                        roomModelDialog.f٥٧٥٧ = (RoomModelItemInfo) roomModelDialog.m٥٤٤٦().getData().get(i4);
                        roomModelDialog.m٥٤٥٠();
                        roomModelDialog.m٥٤٥٢();
                        break;
                    case 1:
                        RoomModelDialog roomModelDialog2 = this.f١٠٠٣٧;
                        RoomModelInfo roomModelInfo = roomModelDialog2.f٥٧٤٤;
                        boolean z = false;
                        if (roomModelInfo != null && (list = roomModelInfo.modeInfoList) != null && (roomModelItemInfo = (RoomModelItemInfo) list.get(roomModelDialog2.f٥٧٥٥)) != null) {
                            if (roomModelItemInfo.roomMode == 1 && (num = (Integer) roomModelItemInfo.seats.get(i4)) != null && num.intValue() == 31 && !roomModelDialog2.f٥٧٤٧) {
                                z = true;
                            }
                            roomModelItemInfo.selectedSeatsIndex = i4;
                            roomModelDialog2.f٥٧٥٧ = roomModelItemInfo;
                        }
                        RoomModelSeatAdapter roomModelSeatAdapter = roomModelDialog2.m٥٤٥٤();
                        roomModelSeatAdapter.f٤٣٩٦ = i4;
                        roomModelSeatAdapter.notifyDataSetChanged();
                        roomModelDialog2.m٥٤٥٢();
                        if (z) {
                            DemoCache.click30Mic();
                            roomModelDialog2.f٥٧٤٧ = true;
                            roomModelDialog2.m٥٤٤٦().notifyDataSetChanged();
                        }
                        break;
                    default:
                        RoomModelDialog roomModelDialog3 = this.f١٠٠٣٧;
                        RoomModelInfo roomModelInfo2 = roomModelDialog3.f٥٧٤٤;
                        if (roomModelInfo2 != null && (list2 = roomModelInfo2.modeInfoList) != null && (roomModelItemInfo2 = (RoomModelItemInfo) list2.get(roomModelDialog3.f٥٧٥٥)) != null) {
                            roomModelItemInfo2.selectedRenewalIndex = i4;
                            roomModelDialog3.f٥٧٥٧ = roomModelItemInfo2;
                        }
                        RoomModelRenewalAdapter roomModelRenewalAdapter = roomModelDialog3.m٥٤٤٨();
                        roomModelRenewalAdapter.f٤٣٩٣ = i4;
                        roomModelRenewalAdapter.notifyDataSetChanged();
                        roomModelDialog3.onRoomModelClickRenewalBtn((RoomModelRenewalInfo) roomModelDialog3.m٥٤٤٨().getData().get(i4));
                        break;
                }
            }
        });
    }

    public final void showRoomModelRechargeTipDialog() {
        int i = WalletHalfScreenActivity.f٦٩٦٨;
        Context context = this.f٤١٧٩;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        णडहऐ.ओथऱछ.भधगप(context, 10, 2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final RoomModelListAdapter m٥٤٤٦() {
        return (RoomModelListAdapter) this.f٥٧٤٥.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٥٤٤٧(AbstractC١٤٤٦ r3) {
        if (UIUtils.checkActivityValid(getActivity())) {
            r3.show(getChildFragmentManager(), r3.getClass().getSimpleName());
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final RoomModelRenewalAdapter m٥٤٤٨() {
        return (RoomModelRenewalAdapter) this.f٥٧٤٢.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DialogLayoutRoomModelBinding m٥٤٤٩() {
        return this.f٥٧٤٩.ॿऋओह(this, f٥٧٤١[0]);
    }

    public final void m٥٤٥٠() {
        RoomModelListAdapter roomModelListAdapter = m٥٤٤٦();
        roomModelListAdapter.f٤٣٩٠ = this.f٥٧٥٥;
        roomModelListAdapter.notifyDataSetChanged();
        RoomModelItemInfo roomModelItemInfo = this.f٥٧٥٧;
        if (roomModelItemInfo != null) {
            AnimationPlayerView.m٦٥٢١(m٥٤٤٩().icDetail, roomModelItemInfo.vapUrl, roomModelItemInfo.vggUrl, roomModelItemInfo.picUrl, null, null, 24);
            m٥٤٥٤().f٤٣٩٥ = roomModelItemInfo.roomMode;
            m٥٤٥٤().setNewData(roomModelItemInfo.seats);
            RoomModelSeatAdapter roomModelSeatAdapter = m٥٤٥٤();
            roomModelSeatAdapter.f٤٣٩٦ = roomModelItemInfo.selectedSeatsIndex;
            roomModelSeatAdapter.notifyDataSetChanged();
            if (roomModelItemInfo.monthFreeTimestamp == -1) {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().gRuleFreeTime);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().gRuleRemain);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().icRenewal);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().rvRenewal);
                return;
            }
            RoomModelUserInfo roomModelUserInfo = this.f٥٧٥٠;
            if (roomModelUserInfo != null && roomModelItemInfo.roomMode == roomModelUserInfo.getRoomMode()) {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٤٩().gRuleFreeTime);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٤٩().gRuleRemain);
                RoomModelUserInfo roomModelUserInfo2 = this.f٥٧٥٠;
                if (roomModelUserInfo2 == null || !roomModelUserInfo2.isRoomOwner()) { // [ROLE: Host / Master / Slave]
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().icRenewal);
                } else {
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٤٩().icRenewal);
                }
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().rvRenewal);
                m٥٤٤٩().tvFreeTime.setText(TimeUtils.secondToTime(roomModelItemInfo.monthFreeTimestamp));
                m٥٤٤٩().tvRemain.setText(TimeUtils.secondToTime(roomModelItemInfo.extraTimestamp));
                return;
            }
            long j = roomModelItemInfo.monthFreeTimestamp;
            if (j == roomModelItemInfo.originalMonthFreeTimestamp) {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().gRuleFreeTime);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().gRuleRemain);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().icRenewal);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().rvRenewal);
                m٥٤٤٩().btnFreeUse.setText(this.f٤١٧٩.getString(R.string.room_model_free_use, new Object[]{String.valueOf(roomModelItemInfo.originalMonthFreeTimestamp / ((long) 3600000))}));
                return;
            }
            if (j != 0 || roomModelItemInfo.extraTimestamp != 0) {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٤٩().gRuleFreeTime);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٤٩().gRuleRemain);
                RoomModelUserInfo roomModelUserInfo3 = this.f٥٧٥٠;
                if (roomModelUserInfo3 == null || !roomModelUserInfo3.isRoomOwner()) { // [ROLE: Host / Master / Slave]
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().icRenewal);
                } else {
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٤٩().icRenewal);
                }
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().rvRenewal);
                m٥٤٤٩().tvFreeTime.setText(TimeUtils.secondToTime(roomModelItemInfo.monthFreeTimestamp));
                m٥٤٤٩().tvRemain.setText(TimeUtils.secondToTime(roomModelItemInfo.extraTimestamp));
                return;
            }
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٤٩().gRuleFreeTime);
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٤٩().gRuleRemain);
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().icRenewal);
            RoomModelUserInfo roomModelUserInfo4 = this.f٥٧٥٠;
            if (roomModelUserInfo4 == null || !roomModelUserInfo4.isRoomOwner()) { // [ROLE: Host / Master / Slave]
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().rvRenewal);
            } else {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٤٩().rvRenewal);
                m٥٤٤٨().setNewData(roomModelItemInfo.roomModelRenewalInfos);
                RoomModelRenewalAdapter roomModelRenewalAdapter = m٥٤٤٨();
                roomModelRenewalAdapter.f٤٣٩٣ = roomModelItemInfo.selectedRenewalIndex;
                roomModelRenewalAdapter.notifyDataSetChanged();
            }
            m٥٤٤٩().tvFreeTime.setText(TimeUtils.secondToTime(roomModelItemInfo.monthFreeTimestamp));
            m٥٤٤٩().tvRemain.setText(TimeUtils.secondToTime(roomModelItemInfo.extraTimestamp));
        }
    }

    public final void m٥٤٥١() {
        this.f٥٧٤٨ = 0L;
        this.f٥٧٤٣ = 0L;
        CountDownTimerC٢٥٣٦ r0 = this.f٥٧٥٤;
        if (r0 != null) {
            r0.cancel();
        }
        this.f٥٧٥٤ = null;
        CountDownTimerC٢٥٣٦ r1 = this.f٥٧٥٣;
        if (r1 != null) {
            r1.cancel();
        }
        this.f٥٧٥٣ = null;
    }

    public final void m٥٤٥٢() {
        Integer num;
        RoomModelItemInfo roomModelItemInfo = this.f٥٧٥٧;
        if (roomModelItemInfo != null) {
            RoomModelUserInfo roomModelUserInfo = this.f٥٧٥٠;
            int seatCount = roomModelUserInfo != null ? roomModelUserInfo.getSeatCount() : 0;
            if (roomModelItemInfo.monthFreeTimestamp == -1) {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().btnFreeUse);
                RoomModelUserInfo roomModelUserInfo2 = this.f٥٧٥٠;
                if (roomModelUserInfo2 == null || roomModelItemInfo.roomMode != roomModelUserInfo2.getRoomMode() || (num = (Integer) roomModelItemInfo.seats.get(roomModelItemInfo.selectedSeatsIndex)) == null || seatCount != num.intValue()) {
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٤٩().btnUse);
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().btnInUse);
                    return;
                } else {
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().btnUse);
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٤٩().btnInUse);
                    return;
                }
            }
            RoomModelUserInfo roomModelUserInfo3 = this.f٥٧٥٠;
            if (roomModelUserInfo3 != null && roomModelItemInfo.roomMode == roomModelUserInfo3.getRoomMode()) {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().btnFreeUse);
                Integer num2 = (Integer) roomModelItemInfo.seats.get(roomModelItemInfo.selectedSeatsIndex);
                if (num2 != null && seatCount == num2.intValue()) {
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().btnUse);
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٤٩().btnInUse);
                    return;
                } else {
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٤٩().btnUse);
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().btnInUse);
                    return;
                }
            }
            long j = roomModelItemInfo.monthFreeTimestamp;
            if (j == roomModelItemInfo.originalMonthFreeTimestamp) {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().btnUse);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().btnInUse);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٤٩().btnFreeUse);
            } else if (j == 0 && roomModelItemInfo.extraTimestamp == 0) {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().btnUse);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().btnFreeUse);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().btnInUse);
            } else {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٤٩().btnUse);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().btnFreeUse);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٤٩().btnInUse);
            }
        }
    }

    public final void m٥٤٥٣() {
        if (this.f٥٧٤٨ > 0) {
            CountDownTimerC٢٥٣٦ r0 = this.f٥٧٥٤;
            if (r0 != null) {
                r0.cancel();
            }
            this.f٥٧٥٤ = null;
            CountDownTimerC٢٥٣٦ r2 = new CountDownTimerC٢٥٣٦(this, this.f٥٧٤٨, 1);
            this.f٥٧٥٤ = r2;
            r2.start();
            return;
        }
        if (this.f٥٧٤٣ <= 0) {
            m٥٤٥١();
            return;
        }
        CountDownTimerC٢٥٣٦ r1 = this.f٥٧٥٣;
        if (r1 != null) {
            r1.cancel();
        }
        this.f٥٧٥٣ = null;
        CountDownTimerC٢٥٣٦ r3 = new CountDownTimerC٢٥٣٦(this, this.f٥٧٤٣, 0);
        this.f٥٧٥٣ = r3;
        r3.start();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final RoomModelSeatAdapter m٥٤٥٤() {
        return (RoomModelSeatAdapter) this.f٥٧٥٢.getValue();
    }
}