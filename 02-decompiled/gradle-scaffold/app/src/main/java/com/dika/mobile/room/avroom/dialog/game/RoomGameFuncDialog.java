package com.dika.mobile.room.avroom.dialog.game;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC٠٦٤٧;
import androidx.lifecycle.AbstractC٠٧٢٣;
import androidx.recyclerview.widget.AbstractC٠٨٥٩;
import androidx.recyclerview.widget.C٠٨١٥;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.coroutines.C٠٨٧٠;
import androidx.swiperefreshlayout.widget.RunnableC٠٩٦٤;
import androidx.work.impl.constraints.C١٠٢٤;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥١;
import com.dika.mobile.base.fragment.ViewOnClickListenerC١٤٤٨;
import com.dika.mobile.room.avroom.adapter.func.RoomFuncListAdapter;
import com.dika.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment;
import com.dika.mobile.room.egg.PlantBeansDialog;
import com.dika.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.dika.mobile.room.presenter.game.GamePresenter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.FixedWidthGridSpacingDecoration;
import com.tencent.bugly.proguard.ङऎअइ;
import com.tongdaxing.erban.databinding.DialogRoomGameFuncBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.erban.libcommon.glide.रझॵऋ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.appsflyer.AppsFlyerEvent;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.room.game.GameCocosConfigBean;
import com.tongdaxing.xchat_core.bean.room.game.GameSeasonInfo;
import com.tongdaxing.xchat_core.listener.SkipRoomInterceptorDelegate;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.jvm.internal.दॾउऑ;
import kotlin.reflect.ऴइवम;
import kotlin.ॺटॸऎ;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.पखऊय;
import p٠١٥.AbstractC٢٤٢٧;
import p٠١٨.AbstractC٢٤٤٠;
import p٢٤٢.C٣٦٨٥;
import p٢٥٧.AbstractC٣٧٤٧;
import p٢٦٤.InterfaceC٣٧٩٠;
import p٣١١.C٤٠٦٠;

@CreatePresenter(GamePresenter.class)
@Metadata
public final class RoomGameFuncDialog extends AbstractC١٤٥١<InterfaceC٣٧٩٠, GamePresenter> implements InterfaceC٣٧٩٠, BaseQuickAdapter.OnItemClickListener {

    public static final C٣٦٨٥ f٤٤٤٥;

    public static final /* synthetic */ ऴइवम[] f٤٤٤٦;

    public List f٤٤٤٧;

    public CountDownTimerC١٤٦٩ f٤٤٥٠;

    public int f٤٤٥٣;

    public float f٤٤٥٥;

    public final ङऎअइ f٤٤٤٩ = new ङऎअइ(new C١٠٢٤(this, 1));

    public final थछबॼ f٤٤٥١ = new थछबॼ();

    public final Object f٤٤٥٢ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٠٨٧٠(this, 3));

    public String f٤٤٥٤ = "";

    public boolean f٤٤٤٨ = true;

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(RoomGameFuncDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogRoomGameFuncBinding;", 0);
        दॾउऑ r2 = छऎएध.ओथऱछ;
        r2.getClass();
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(RoomGameFuncDialog.class, "_delegate", "get_delegate()Lcom/dika/mobile/room/avroom/dialog/game/RoomGameFuncDialogDelegate;", 0);
        r2.getClass();
        f٤٤٤٦ = new ऴइवम[]{propertyReference1Impl, mutablePropertyReference1Impl};
        f٤٤٤٥ = new C٣٦٨٥();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void onDestroyView() {
        CountDownTimerC١٤٦٩ r0 = this.f٤٤٥٠;
        if (r0 != null) {
            r0.cancel();
        }
        this.f٤٤٥٠ = null;
        super.onDestroyView();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0090  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) throws IllegalStateException {
        GameCocosConfigBean gameCocosConfigBean;
        AbstractC٣٧٤٧ r4;
        ?? r3 = this.f٤٤٥٢;
        if (AbstractC٢٤٤٠.m٨٣٤٨(((RoomFuncListAdapter) r3.getValue()).getData()) || (gameCocosConfigBean = (GameCocosConfigBean) ((RoomFuncListAdapter) r3.getValue()).getData().get(i)) == null) {
            return;
        }
        Context context = this.f٤١٩٣;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        नखऴॴ.ऌझअच(context, AppsFlyerEvent.play_game);
        if (gameCocosConfigBean.getShowType() == 2) {
            int gameMark = gameCocosConfigBean.getGameMark();
            if (gameMark == 1) {
                AbstractC٣٧٤٧ r5 = m٤٢٨٤();
                if (r5 != null) {
                    PlantBeansDialog.f٥٨٦٠.getClass();
                    r5.showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) new PlantBeansDialog());
                }
            } else if (gameMark == 6) {
                AbstractC٣٧٤٧ r6 = m٤٢٨٤();
                if (r6 != null) {
                    C٤٠٦٠.f١٤٠٩٠.getClass();
                    C٤٠٦٠ r7 = new C٤٠٦٠();
                    r7.f١٤٠٩٧.षग़य़ख(r7, C٤٠٦٠.f١٤٠٨٩[0], r6);
                    r6.showDialogFragment(r7);
                }
            } else if (gameMark == 9) {
                SkipRoomInterceptorDelegate skipRoomInterceptorDelegate = m٤٢٨٤();
                if (skipRoomInterceptorDelegate != null) {
                    ((BaseRoomDetailPresenter) skipRoomInterceptorDelegate.getMvpPresenter()).getClass();
                    if (BaseRoomDetailPresenter.m٥٦٣٥()) {
                        ((BaseRoomDetailPresenter) skipRoomInterceptorDelegate.getMvpPresenter()).m٥٧٠١();
                    } else {
                        ((BaseRoomDetailPresenter) skipRoomInterceptorDelegate.getMvpPresenter()).getClass();
                        if (BaseRoomDetailPresenter.m٥٦٤٦()) {
                            ((BaseRoomDetailPresenter) skipRoomInterceptorDelegate.getMvpPresenter()).m٥٧٠١();
                        } else {
                            skipRoomInterceptorDelegate.toast(skipRoomInterceptorDelegate.getString(R.string.home_truntable_tip));
                        }
                    }
                }
            } else if (gameMark == 13 && (r4 = m٤٢٨٤()) != null) {
                FirebaseStatisticManager.onFirebaseEvent("voice_pk_entry_click");
                ((AudioRoomDetailFragment) r4).m٤٤٠٣(false);
            }
        } else {
            पखऊय.ॿऋओह(AbstractC٠٧٢٣.m٢٢١٤(this), (CoroutineContext) null, (CoroutineStart) null, new RoomGameFuncDialog$onItemClick$1$1(this, gameCocosConfigBean, null), 3);
        }
        FirebaseStatisticManager.onFirebaseEvent("click_room_game_" + gameCocosConfigBean.getGameMark());
        dismiss();
    }

    public final void onResume() {
        super.onResume();
        if (this.f٤٤٤٨) {
            this.f٤٤٤٨ = false;
        } else {
            mo٦٣٠١();
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠١() {
        ((GamePresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٧٥٤(String.valueOf(((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid()));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦١٤٥(Window window) {
        super.mo٦١٤٥(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes != null) {
            attributes.dimAmount = 0.0f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DialogRoomGameFuncBinding m٤٢٨١() {
        return this.f٤٤٤٩.ॿऋओह(this, f٤٤٤٦[0]);
    }

    @Override // p٢٦٤.InterfaceC٣٧٩٠
    public final void mo١٠٨٧٣(GameSeasonInfo gameSeasonInfo) {
        if (gameSeasonInfo != null) {
            m٤٢٨١().tvProgress.setText(gameSeasonInfo.getExp());
            m٤٢٨١().tvLevel.setText("Lv." + gameSeasonInfo.getLevel());
            this.f٤٤٥٥ = gameSeasonInfo.getProcessPersent();
            if (gameSeasonInfo.getSpeedUpTimestamp() > 0) {
                m٤٢٨٣(true);
                CountDownTimerC١٤٦٩ r0 = new CountDownTimerC١٤٦٩(this, gameSeasonInfo.getSpeedUpTimestamp(), 0);
                this.f٤٤٥٠ = r0;
                r0.start();
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٤٢٨١().tvTime);
            } else {
                CountDownTimerC١٤٦٩ r1 = this.f٤٤٥٠;
                if (r1 != null) {
                    r1.cancel();
                }
                this.f٤٤٥٠ = null;
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٤٢٨١().tvTime);
                m٤٢٨٣(false);
            }
            String medalUrl2 = gameSeasonInfo.getMedalUrl2();
            Intrinsics.checkNotNullExpressionValue(medalUrl2, "getMedalUrl2(...)");
            if (medalUrl2.length() > 0) {
                रझॵऋ.ओठउख(m٤٢٨١().levelIcon, gameSeasonInfo.getMedalUrl2(), AbstractC٢٤٤٠.m٨٣٣٩(AbstractC١٢٩٥.m٣٥١٦(), 65.0f), AbstractC٢٤٤٠.m٨٣٣٩(AbstractC١٢٩٥.m٣٥١٦(), 67.0f));
            } else {
                m٤٢٨١().levelIcon.setImageResource(0);
            }
            m٤٢٨١().redDot.setVisibility(gameSeasonInfo.isRedPot() ? 0 : 8);
        }
    }

    public final void m٤٢٨٣(boolean z) {
        int i;
        int i2 = (int) (this.f٤٤٥٣ * this.f٤٤٥٥);
        int i3 = AbstractC٢٤٤٠.m٨٣٣٩(AbstractC١٢٩٥.m٣٥١٦(), 13.0f);
        m٤٢٨١().bgProgressBar.getLayoutParams().width = i2;
        DrawableTextView drawableTextView = m٤٢٨١().bgProgressBar;
        drawableTextView.getLayoutParams().width = i2;
        if (i2 < 15) {
            drawableTextView.setVisibility(8);
        } else {
            drawableTextView.setVisibility(0);
        }
        int i4 = i2 + i3;
        if (z) {
            i = i4 - AbstractC٢٤٤٠.m٨٣٣٩(AbstractC١٢٩٥.m٣٥١٦(), 22.0f);
            if (i < AbstractC٢٤٤٠.m٨٣٣٩(AbstractC١٢٩٥.m٣٥١٦(), 1.0f)) {
                i = AbstractC٢٤٤٠.m٨٣٣٩(AbstractC١٢٩٥.m٣٥١٦(), 1.0f);
            }
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٤٢٨١().icProressFire);
        } else {
            int i5 = i4 - AbstractC٢٤٤٠.m٨٣٣٩(AbstractC١٢٩٥.m٣٥١٦(), 17.0f);
            if (i5 > i3) {
                i3 = i5;
            }
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٤٢٨١().icProressFire);
            i = i3;
        }
        m٤٢٨١().blankStart.getLayoutParams().width = i;
    }

    public final AbstractC٣٧٤٧ m٤٢٨٤() {
        return (AbstractC٣٧٤٧) this.f٤٤٥١.ओथऱछ(this, f٤٤٤٦[1]);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.ff;
    }

    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٣(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = this.f٤١٩٣;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        String str = AbstractC٢٤٢٧.m٨٢٤٣(context);
        this.f٤٤٥٤ = str;
        if (StringUtils.isEmpty(str)) {
            this.f٤٤٥٤ = com.juxiao.androidx.international.utils.ओथऱछ.इॡॵग();
        }
        ?? r6 = this.f٤٤٥٢;
        RoomFuncListAdapter roomFuncListAdapter = (RoomFuncListAdapter) r6.getValue();
        String str2 = this.f٤٤٥٤;
        roomFuncListAdapter.getClass();
        Intrinsics.checkNotNullParameter(str2, "code");
        RecyclerView recyclerView = m٤٢٨١().roomMoreG;
        AbstractC٠٨٥٩ itemAnimator = recyclerView.getItemAnimator();
        C٠٨١٥ r0 = itemAnimator instanceof C٠٨١٥ ? (C٠٨١٥) itemAnimator : null;
        if (r0 != null) {
            r0.f٢٠٧٣ = false;
        }
        recyclerView.getContext();
        recyclerView.setLayoutManager(new GridLayoutManager(4));
        recyclerView.setAdapter((RoomFuncListAdapter) r6.getValue());
        recyclerView.addItemDecoration(new FixedWidthGridSpacingDecoration(4, AbstractC٢٤٤٠.m٨٣٣٩(AbstractC١٢٩٥.m٣٥١٦(), 74.0f), AbstractC٢٤٤٠.m٨٣٣١(recyclerView.getContext()) - AbstractC٢٤٤٠.m٨٣٣٩(AbstractC١٢٩٥.m٣٥١٦(), 40.0f)));
        m٤٢٨١().blankClose.setOnClickListener(new ViewOnClickListenerC١٤٤٨(this, 7));
        m٤٢٨١().bgProgress.post(new RunnableC٠٩٦٤(this, 4));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٤٢٨١().icRule, new C١٤٦٧(this, 0));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٤٢٨١().levelIcon, new C١٤٦٧(this, 1));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٤٢٨١().icProgressReward, new C١٤٦٧(this, 2));
    }
}