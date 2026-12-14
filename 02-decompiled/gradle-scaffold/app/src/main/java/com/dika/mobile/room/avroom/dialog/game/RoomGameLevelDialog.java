package com.dika.mobile.room.avroom.dialog.game;

import com.dika.mobile.R;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.dika.mobile.base.fragment.AbstractC١٤٥١;
import com.dika.mobile.base.fragment.ViewOnClickListenerC١٤٤٨;
import com.dika.mobile.room.presenter.game.GamePresenter;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.DialogGameLevelBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.bean.room.game.GameSeasonInfo;
import com.tongdaxing.xchat_framework.util.util.thread.ThreadUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p٢٦٤.InterfaceC٣٧٩٠;

@CreatePresenter(GamePresenter.class)
@Metadata
public final class RoomGameLevelDialog extends AbstractC١٤٥١<InterfaceC٣٧٩٠, GamePresenter> implements InterfaceC٣٧٩٠ {

    public static final ॠडउऎ.ॺलऎऑ f٤٤٥٦;

    public static final /* synthetic */ ऴइवम[] f٤٤٥٧;

    public final com.hi.dhl.binding.databind.षग़य़ख f٤٤٥٩ = new com.hi.dhl.binding.databind.षग़य़ख(DialogGameLevelBinding.class, this);

    public String f٤٤٦٠ = "";

    public String f٤٤٥٨ = "";

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(RoomGameLevelDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogGameLevelBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٤٤٥٧ = new ऴइवम[]{propertyReference1Impl};
        f٤٤٥٦ = new ॠडउऎ.ॺलऎऑ(8);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void onDestroyView() {
        super.onDestroyView();
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.छकवध(m٤٢٩٠().svgaMedal);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠١() {
        ((GamePresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).m٥٧٥٤(this.f٤٤٦٠);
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
    public final DialogGameLevelBinding m٤٢٩٠() {
        return this.f٤٤٥٩.ओथऱछ(this, f٤٤٥٧[0]);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031  */
    @Override // p٢٦٤.InterfaceC٣٧٩٠
    public final void mo١٠٨٧٣(final GameSeasonInfo gameSeasonInfo) {
        if (gameSeasonInfo == null) {
            dismiss();
            return;
        }
        String medalSvgaUrl = gameSeasonInfo.getMedalSvgaUrl();
        if (medalSvgaUrl == null) {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.छकवध(m٤٢٩٠().svgaMedal);
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ॿशऔठ(m٤٢٩٠().medal, gameSeasonInfo.getMedalUrl());
            Unit unit = Unit.ओथऱछ;
        } else {
            String str = medalSvgaUrl.length() > 0 ? medalSvgaUrl : null;
            if (str != null) {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٤٢٩٠().svgaMedal);
                final int i = 0;
                SVGAImageView.ईॽॺड(m٤٢٩٠().svgaMedal, str, (com.opensource.svgaplayer.ॺलऎऑ) null, new Function1(this) { // from class: com.dika.mobile.room.avroom.dialog.game.ॺलऎऑ

                    public final /* synthetic */ RoomGameLevelDialog f٤٤٧٤;

                    {
                        this.f٤٤٧٤ = this;
                    }

                    public final Object invoke(Object obj) {
                        final GameSeasonInfo gameSeasonInfo2 = gameSeasonInfo;
                        final RoomGameLevelDialog roomGameLevelDialog = this.f٤٤٧٤;
                        SVGAImageView sVGAImageView = (SVGAImageView) obj;
                        switch (i) {
                            case 0:
                                ॠडउऎ.ॺलऎऑ r3 = RoomGameLevelDialog.f٤٤٥٦;
                                Intrinsics.checkNotNullParameter(sVGAImageView, "it");
                                final int i2 = 1;
                                ThreadUtil.runOnUiThread(new Runnable() { // from class: com.dika.mobile.room.avroom.dialog.game.ईॽॺड
                                    public final void run() {
                                        GameSeasonInfo gameSeasonInfo3 = gameSeasonInfo2;
                                        RoomGameLevelDialog roomGameLevelDialog2 = roomGameLevelDialog;
                                        switch (i2) {
                                            case 0:
                                                ॠडउऎ.ॺलऎऑ r2 = RoomGameLevelDialog.f٤٤٥٦;
                                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.छकवध(roomGameLevelDialog2.m٤٢٩٠().svgaHonor);
                                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ॿशऔठ(roomGameLevelDialog2.m٤٢٩٠().honor, gameSeasonInfo3.getTitleUrl());
                                                break;
                                            default:
                                                ॠडउऎ.ॺलऎऑ r4 = RoomGameLevelDialog.f٤٤٥٦;
                                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.छकवध(roomGameLevelDialog2.m٤٢٩٠().svgaMedal);
                                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ॿशऔठ(roomGameLevelDialog2.m٤٢٩٠().medal, gameSeasonInfo3.getMedalUrl());
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                ॠडउऎ.ॺलऎऑ r4 = RoomGameLevelDialog.f٤٤٥٦;
                                Intrinsics.checkNotNullParameter(sVGAImageView, "it");
                                final int i3 = 0;
                                ThreadUtil.runOnUiThread(new Runnable() { // from class: com.dika.mobile.room.avroom.dialog.game.ईॽॺड
                                    public final void run() {
                                        GameSeasonInfo gameSeasonInfo3 = gameSeasonInfo2;
                                        RoomGameLevelDialog roomGameLevelDialog2 = roomGameLevelDialog;
                                        switch (i3) {
                                            case 0:
                                                ॠडउऎ.ॺलऎऑ r2 = RoomGameLevelDialog.f٤٤٥٦;
                                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.छकवध(roomGameLevelDialog2.m٤٢٩٠().svgaHonor);
                                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ॿशऔठ(roomGameLevelDialog2.m٤٢٩٠().honor, gameSeasonInfo3.getTitleUrl());
                                                break;
                                            default:
                                                ॠडउऎ.ॺलऎऑ r5 = RoomGameLevelDialog.f٤٤٥٦;
                                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.छकवध(roomGameLevelDialog2.m٤٢٩٠().svgaMedal);
                                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ॿशऔठ(roomGameLevelDialog2.m٤٢٩٠().medal, gameSeasonInfo3.getMedalUrl());
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                        return Unit.ओथऱछ;
                    }
                }, (Function1) null, 10);
            } else {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.छकवध(m٤٢٩٠().svgaMedal);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ॿशऔठ(m٤٢٩٠().medal, gameSeasonInfo.getMedalUrl());
                Unit unit2 = Unit.ओथऱछ;
            }
        }
        String titleSvgaUrl = gameSeasonInfo.getTitleSvgaUrl();
        if (titleSvgaUrl != null) {
            String str2 = titleSvgaUrl.length() > 0 ? titleSvgaUrl : null;
            if (str2 != null) {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٤٢٩٠().svgaHonor);
                final int i2 = 1;
                SVGAImageView.ईॽॺड(m٤٢٩٠().svgaHonor, str2, (com.opensource.svgaplayer.ॺलऎऑ) null, new Function1(this) { // from class: com.dika.mobile.room.avroom.dialog.game.ॺलऎऑ

                    public final /* synthetic */ RoomGameLevelDialog f٤٤٧٤;

                    {
                        this.f٤٤٧٤ = this;
                    }

                    public final Object invoke(Object obj) {
                        final GameSeasonInfo gameSeasonInfo2 = gameSeasonInfo;
                        final RoomGameLevelDialog roomGameLevelDialog = this.f٤٤٧٤;
                        SVGAImageView sVGAImageView = (SVGAImageView) obj;
                        switch (i2) {
                            case 0:
                                ॠडउऎ.ॺलऎऑ r3 = RoomGameLevelDialog.f٤٤٥٦;
                                Intrinsics.checkNotNullParameter(sVGAImageView, "it");
                                final int i3 = 1;
                                ThreadUtil.runOnUiThread(new Runnable() { // from class: com.dika.mobile.room.avroom.dialog.game.ईॽॺड
                                    public final void run() {
                                        GameSeasonInfo gameSeasonInfo3 = gameSeasonInfo2;
                                        RoomGameLevelDialog roomGameLevelDialog2 = roomGameLevelDialog;
                                        switch (i3) {
                                            case 0:
                                                ॠडउऎ.ॺलऎऑ r2 = RoomGameLevelDialog.f٤٤٥٦;
                                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.छकवध(roomGameLevelDialog2.m٤٢٩٠().svgaHonor);
                                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ॿशऔठ(roomGameLevelDialog2.m٤٢٩٠().honor, gameSeasonInfo3.getTitleUrl());
                                                break;
                                            default:
                                                ॠडउऎ.ॺलऎऑ r5 = RoomGameLevelDialog.f٤٤٥٦;
                                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.छकवध(roomGameLevelDialog2.m٤٢٩٠().svgaMedal);
                                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ॿशऔठ(roomGameLevelDialog2.m٤٢٩٠().medal, gameSeasonInfo3.getMedalUrl());
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                ॠडउऎ.ॺलऎऑ r4 = RoomGameLevelDialog.f٤٤٥٦;
                                Intrinsics.checkNotNullParameter(sVGAImageView, "it");
                                final int i4 = 0;
                                ThreadUtil.runOnUiThread(new Runnable() { // from class: com.dika.mobile.room.avroom.dialog.game.ईॽॺड
                                    public final void run() {
                                        GameSeasonInfo gameSeasonInfo3 = gameSeasonInfo2;
                                        RoomGameLevelDialog roomGameLevelDialog2 = roomGameLevelDialog;
                                        switch (i4) {
                                            case 0:
                                                ॠडउऎ.ॺलऎऑ r2 = RoomGameLevelDialog.f٤٤٥٦;
                                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.छकवध(roomGameLevelDialog2.m٤٢٩٠().svgaHonor);
                                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ॿशऔठ(roomGameLevelDialog2.m٤٢٩٠().honor, gameSeasonInfo3.getTitleUrl());
                                                break;
                                            default:
                                                ॠडउऎ.ॺलऎऑ r5 = RoomGameLevelDialog.f٤٤٥٦;
                                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.छकवध(roomGameLevelDialog2.m٤٢٩٠().svgaMedal);
                                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ॿशऔठ(roomGameLevelDialog2.m٤٢٩٠().medal, gameSeasonInfo3.getMedalUrl());
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                        return Unit.ओथऱछ;
                    }
                }, (Function1) null, 10);
                return;
            }
        }
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.छकवध(m٤٢٩٠().svgaHonor);
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ॿशऔठ(m٤٢٩٠().honor, gameSeasonInfo.getTitleUrl());
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.db;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٣(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        m٤٢٩٠().blankClose.setOnClickListener(new ViewOnClickListenerC١٤٤٨(this, 8));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٤٢٩٠().icRule, new C١٤٦٥(this, 0));
        m٤٢٩٠().tvNick.setText(this.f٤٤٥٨);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٥(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "arguments");
        this.f٤٤٦٠ = bundle.getString("gameInfoUid", "");
        this.f٤٤٥٨ = bundle.getString("gameInfoNick", "");
    }
}