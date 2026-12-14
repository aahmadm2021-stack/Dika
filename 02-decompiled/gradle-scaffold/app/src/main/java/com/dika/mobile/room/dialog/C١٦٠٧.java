package com.dika.mobile.room.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebChromeClient;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.constraints.C١٠٢٤;
import com.dika.mobile.room.avroom.adapter.func.RoomBannerAdapter;
import com.dika.mobile.ui.web.js.C١٧١٠;
import com.juxiao.library_utils.log.LogUtil;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tencent.bugly.proguard.ङऎअइ;
import com.tongdaxing.erban.databinding.DialogLayoutRoomBannerBinding;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.redpacket.ActionDialogInfo;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_framework.util.util.JavaUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import p٠١٧.C٢٤٣٣;
import p٠١٨.AbstractC٢٤٤٠;
import p٠٨٥.C٢٨٥٤;

@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Bomb / LuckyBox Trigger & Claim
 * Detected Roles: Bomb / LuckyBox / Red-Packet Mechanics
 * Domain Role Signals: redpacket
 */
public final class C١٦٠٧ extends C٢٤٣٣ {

    public static final /* synthetic */ kotlin.reflect.ऴइवम[] f٥٨٣٨;

    public static final ऱॠटऄ.ॺलऎऑ f٥٨٣٩;

    public ArrayList f٥٨٤٠;

    public int f٥٨٤١;

    public int f٥٨٤٤;

    public float f٥٨٤٦;

    public boolean f٥٨٤٧;

    public final String f٥٨٤٣ = "RoomBannerDialog";

    public final ङऎअइ f٥٨٤٢ = new ङऎअइ(new C١٠٢٤(this, 4));

    public final Object f٥٨٤٥ = kotlin.ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C١٥٩٥(0));

    static {
        kotlin.reflect.ऴइवम propertyReference1Impl = new PropertyReference1Impl(C١٦٠٧.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogLayoutRoomBannerBinding;", 0);
        kotlin.jvm.internal.छऎएध.ओथऱछ.getClass();
        f٥٨٣٨ = new kotlin.reflect.ऴइवम[]{propertyReference1Impl};
        f٥٨٣٩ = new ऱॠटऄ.ॺलऎऑ(9);
    }

    @Override // p٠١٧.C٢٤٣٣, com.dika.mobile.base.fragment.AbstractC١٤٥٣
    public final int mo٨٥٦١() {
        return R.layout.e8;
    }

    public final boolean m٥٤٨٧(MotionEvent motionEvent) {
        if (motionEvent != null) {
            int action = motionEvent.getAction();
            int i = 0;
            if (action == 0) {
                this.f٥٨٤٦ = motionEvent.getY();
                C٢٨٥٤ layoutParams = m٥٤٨٨().icon.getLayoutParams();
                Intrinsics.ॺलऎऑ(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                this.f٥٨٤٧ = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin == this.f٥٨٤١;
            } else {
                if (action == 1) {
                    this.f٥٨٤٦ = 0.0f;
                    return false;
                }
                if (action == 2) {
                    C٢٨٥٤ layoutParams2 = m٥٤٨٨().icon.getLayoutParams();
                    Intrinsics.ॺलऎऑ(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    C٢٨٥٤ r1 = layoutParams2;
                    float y = motionEvent.getY() - this.f٥٨٤٦;
                    if (y > 80.0f && this.f٥٨٤٧) {
                        dismiss();
                        return false;
                    }
                    int i2 = (int) (((ViewGroup.MarginLayoutParams) r1).topMargin + y);
                    if (i2 > 0 && i2 < (i = this.f٥٨٤١)) {
                        i = i2;
                    }
                    ((ViewGroup.MarginLayoutParams) r1).topMargin = i;
                    m٥٤٨٨().icon.setLayoutParams(r1);
                    return true;
                }
            }
        }
        return true;
    }

    public final DialogLayoutRoomBannerBinding m٥٤٨٨() {
        return this.f٥٨٤٢.ॿऋओह(this, f٥٨٣٨[0]);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final void m٥٤٨٩(int i) {
        ActionDialogInfo actionDialogInfo;
        List list = this.f٥٨٤٠;
        if (list != null) {
            String skipUrl = null;
            if (list.size() <= i) {
                list = null;
            }
            if (list != null) {
                this.f٥٨٤٤ = i;
                RoomBannerAdapter roomBannerAdapter = (RoomBannerAdapter) this.f٥٨٤٥.getValue();
                roomBannerAdapter.f٤٣٥٢ = this.f٥٨٤٤;
                roomBannerAdapter.notifyDataSetChanged();
                ActionDialogInfo actionDialogInfo2 = (ActionDialogInfo) list.get(this.f٥٨٤٤);
                if (actionDialogInfo2.getSkipType() == 3) {
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٨٨().webview);
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٨٨().gEnterRoom);
                    com.tongdaxing.erban.libcommon.glide.रझॵऋ.छऎएध(m٥٤٨٨().pic, 0);
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٨٨().pic);
                    ArrayList arrayList = this.f٥٨٤٠;
                    if (arrayList != null && (actionDialogInfo = (ActionDialogInfo) arrayList.get(this.f٥٨٤٤)) != null) {
                        skipUrl = actionDialogInfo.getSkipUrl();
                    }
                    this.f٩٥٠٠ = skipUrl;
                    LogUtil.d(this.f٥٨٤٣, com.netease.nimlib.abtest.ईॽॺड.रझॵऋ("webUrl:", skipUrl));
                    this.f٩٤٩٩.loadUrl(this.f٩٥٠٠);
                    return;
                }
                if (actionDialogInfo2.getSkipType() == 1 || actionDialogInfo2.getSkipType() == 4) {
                    hideStatus();
                    this.f٩٤٩٩.loadUrl("about:blank");
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٨٨().webview);
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٨٨().gEnterRoom);
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٨٨().pic);
                    com.tongdaxing.erban.libcommon.glide.रझॵऋ.घसथॼ(m٥٤٨٨().pic, actionDialogInfo2.getAlertWinPic());
                    return;
                }
                hideStatus();
                this.f٩٤٩٩.loadUrl("about:blank");
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٤٨٨().webview);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٨٨().gEnterRoom);
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٤٨٨().pic);
                com.tongdaxing.erban.libcommon.glide.रझॵऋ.घसथॼ(m٥٤٨٨().pic, actionDialogInfo2.getAlertWinPic());
            }
        }
    }

    @Override // p٠١٧.C٢٤٣٣, com.dika.mobile.base.fragment.AbstractC١٤٥٣
    public final int mo٨٥٦٢() {
        return 80;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00aa  */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // p٠١٧.C٢٤٣٣, com.dika.mobile.base.fragment.AbstractC١٤٥٣
    public final void mo٨٥٦٣(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Dimens dimens = Dimens.INSTANCE;
        dimens.getScreenWidth();
        this.f٥٨٤١ = ((int) (((double) dimens.getScreenHeight()) * 0.33d)) - AbstractC٢٤٤٠.m٨٣٣٩(this.f٤١٩٤, 93.0f);
        C٢٨٥٤ layoutParams = m٥٤٨٨().icon.getLayoutParams();
        Intrinsics.ॺलऎऑ(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        C٢٨٥٤ r6 = layoutParams;
        ((ViewGroup.MarginLayoutParams) r6).topMargin = this.f٥٨٤١;
        m٥٤٨٨().icon.setLayoutParams(r6);
        RecyclerView recyclerView = m٥٤٨٨().rvModel;
        recyclerView.setHasFixedSize(true);
        recyclerView.addItemDecoration(new SpacingDecoration(recyclerView.getResources().getDimensionPixelOffset(R.dimen.dp_8), 0, false));
        ?? r0 = this.f٥٨٤٥;
        recyclerView.setAdapter((RoomBannerAdapter) r0.getValue());
        this.f٩٤٩٩ = m٥٤٨٨().webview;
        ArrayList arrayList = this.f٥٨٤٠;
        if (arrayList == null) {
            dismiss();
        } else {
            if (arrayList.size() <= 0) {
                arrayList = null;
            }
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ActionDialogInfo) obj).dealUrl();
                }
                ((RoomBannerAdapter) r0.getValue()).setNewData(arrayList);
                if (this.f٥٨٤٤ > arrayList.size()) {
                    this.f٥٨٤٤ = 0;
                }
                m٥٤٨٩(this.f٥٨٤٤);
            } else {
                dismiss();
            }
        }
        this.f٩٤٩٩.getSettings().setJavaScriptEnabled(true);
        this.f٩٤٩٩.getSettings().setUseWideViewPort(true);
        this.f٩٤٩٩.getSettings().setTextZoom(100);
        this.f٩٤٩٩.addJavascriptInterface(new C١٧١٠(this), "androidJsObj");
        this.f٩٤٩٩.setWebViewClient(new C١٦١٢(this, 0));
        this.f٩٤٩٩.setWebChromeClient(new WebChromeClient());
        this.f٩٤٩٩.getSettings().setUserAgentString(this.f٩٤٩٩.getSettings().getUserAgentString() + "dikaAppAndroid");
    }

    @Override // p٠١٧.C٢٤٣٣, com.dika.mobile.base.fragment.AbstractC١٤٥٣
    public final void mo٨٥٦٤(Bundle bundle) {
        if (bundle != null) {
            this.f٥٨٤٠ = bundle.getParcelableArrayList("data");
            this.f٥٨٤٤ = bundle.getInt("index");
        }
        ArrayList arrayList = this.f٥٨٤٠;
        if (arrayList != null) {
            if (arrayList.size() <= 0) {
                arrayList = null;
            }
            if (arrayList != null) {
                return;
            }
        }
        dismiss();
        Unit unit = Unit.ओथऱछ;
    }

    @Override // p٠١٧.C٢٤٣٣, com.dika.mobile.base.fragment.AbstractC١٤٥٣
    public final void mo٨٥٦٥(Window window) {
        window.setLayout(-1, -1);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // p٠١٧.C٢٤٣٣, com.dika.mobile.base.fragment.AbstractC١٤٥٣
    public final void mo٨٣١٨() {
        final int i = 0;
        m٥٤٨٨().blankClick.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.dika.mobile.room.dialog.ञड़ख़ॡ

            public final /* synthetic */ C١٦٠٧ f٥٨٢٢;

            {
                this.f٥٨٢٢ = this;
            }

            public final boolean onTouch(View view, MotionEvent motionEvent) {
                C١٦٠٧ r2 = this.f٥٨٢٢;
                switch (i) {
                    case 0:
                        ऱॠटऄ.ॺलऎऑ r0 = C١٦٠٧.f٥٨٣٩;
                        break;
                    default:
                        ऱॠटऄ.ॺलऎऑ r1 = C١٦٠٧.f٥٨٣٩;
                        break;
                }
                return r2.m٥٤٨٧(motionEvent);
            }
        });
        final int i2 = 1;
        m٥٤٨٨().rvModel.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.dika.mobile.room.dialog.ञड़ख़ॡ

            public final /* synthetic */ C١٦٠٧ f٥٨٢٢;

            {
                this.f٥٨٢٢ = this;
            }

            public final boolean onTouch(View view, MotionEvent motionEvent) {
                C١٦٠٧ r2 = this.f٥٨٢٢;
                switch (i2) {
                    case 0:
                        ऱॠटऄ.ॺलऎऑ r0 = C١٦٠٧.f٥٨٣٩;
                        break;
                    default:
                        ऱॠटऄ.ॺलऎऑ r1 = C١٦٠٧.f٥٨٣٩;
                        break;
                }
                return r2.m٥٤٨٧(motionEvent);
            }
        });
        m٥٤٨٨().rvModel.requestDisallowInterceptTouchEvent(true);
        final int i3 = 0;
        m٥٤٨٨().blank.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.room.dialog.ॺलऎऑ

            public final /* synthetic */ C١٦٠٧ f٥٨٥٦;

            {
                this.f٥٨٥٦ = this;
            }

            public final void onClick(View view) {
                C١٦٠٧ r11 = this.f٥٨٥٦;
                switch (i3) {
                    case 0:
                        ऱॠटऄ.ॺलऎऑ r0 = C١٦٠٧.f٥٨٣٩;
                        r11.dismiss();
                        break;
                    default:
                        List list = r11.f٥٨٤٠;
                        if (list != null) {
                            int size = list.size();
                            int i4 = r11.f٥٨٤٤;
                            if (size <= i4) {
                                list = null;
                            }
                            if (list != null) {
                                ActionDialogInfo actionDialogInfo = (ActionDialogInfo) list.get(i4);
                                if (actionDialogInfo.getSkipType() == 2) {
                                    r11.dismiss();
                                    Context context = r11.f٤١٩٤;
                                    Intrinsics.checkNotNullExpressionValue(context, "mContext");
                                    यईमज.ओथऱछ.छबऩआ(context, JavaUtil.str2long(actionDialogInfo.getSkipUrl()), 3, 0, 120);
                                } else if (actionDialogInfo.getSkipType() == 5) {
                                    r11.dismiss();
                                    Context context2 = r11.f٤١٩٤;
                                    Intrinsics.checkNotNullExpressionValue(context2, "mContext");
                                    यईमज.ओथऱछ.छबऩआ(context2, JavaUtil.str2long(actionDialogInfo.getSkipUrl()), 6, 0, 120);
                                } else if (actionDialogInfo.getSkipType() == 6) {
                                    r11.dismiss();
                                    Context context3 = r11.f٤١٩٤;
                                    Intrinsics.checkNotNullExpressionValue(context3, "mContext");
                                    यईमज.ओथऱछ.छबऩआ(context3, JavaUtil.str2long(actionDialogInfo.getSkipUrl()), 8, 0, 120);
                                }
                            }
                        }
                        break;
                }
            }
        });
        ((RoomBannerAdapter) this.f٥٨٤٥.getValue()).setOnItemClickListener(new C١٥٩٤(this, 0));
        final int i4 = 1;
        m٥٤٨٨().btnEnterRoom.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.room.dialog.ॺलऎऑ

            public final /* synthetic */ C١٦٠٧ f٥٨٥٦;

            {
                this.f٥٨٥٦ = this;
            }

            public final void onClick(View view) {
                C١٦٠٧ r11 = this.f٥٨٥٦;
                switch (i4) {
                    case 0:
                        ऱॠटऄ.ॺलऎऑ r0 = C١٦٠٧.f٥٨٣٩;
                        r11.dismiss();
                        break;
                    default:
                        List list = r11.f٥٨٤٠;
                        if (list != null) {
                            int size = list.size();
                            int i5 = r11.f٥٨٤٤;
                            if (size <= i5) {
                                list = null;
                            }
                            if (list != null) {
                                ActionDialogInfo actionDialogInfo = (ActionDialogInfo) list.get(i5);
                                if (actionDialogInfo.getSkipType() == 2) {
                                    r11.dismiss();
                                    Context context = r11.f٤١٩٤;
                                    Intrinsics.checkNotNullExpressionValue(context, "mContext");
                                    यईमज.ओथऱछ.छबऩआ(context, JavaUtil.str2long(actionDialogInfo.getSkipUrl()), 3, 0, 120);
                                } else if (actionDialogInfo.getSkipType() == 5) {
                                    r11.dismiss();
                                    Context context2 = r11.f٤١٩٤;
                                    Intrinsics.checkNotNullExpressionValue(context2, "mContext");
                                    यईमज.ओथऱछ.छबऩआ(context2, JavaUtil.str2long(actionDialogInfo.getSkipUrl()), 6, 0, 120);
                                } else if (actionDialogInfo.getSkipType() == 6) {
                                    r11.dismiss();
                                    Context context3 = r11.f٤١٩٤;
                                    Intrinsics.checkNotNullExpressionValue(context3, "mContext");
                                    यईमज.ओथऱछ.छबऩआ(context3, JavaUtil.str2long(actionDialogInfo.getSkipUrl()), 8, 0, 120);
                                }
                            }
                        }
                        break;
                }
            }
        });
    }
}