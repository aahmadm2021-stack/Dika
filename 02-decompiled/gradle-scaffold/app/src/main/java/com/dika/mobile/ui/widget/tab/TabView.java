package com.dika.mobile.ui.widget.tab;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.AbstractC٠٧٢٣;
import androidx.lifecycle.InterfaceC٠٧٢٠;
import com.dika.mobile.utils.C١٧٢١;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.sdk.msg.model.RecentContact;
import com.tongdaxing.erban.databinding.LayoutWidgetTabBinding;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.im.login.INetEaseLoginClient;
import com.tongdaxing.xchat_core.im.message.IIMMessageCore;
import com.tongdaxing.xchat_core.im.message.IIMMessageCoreClient;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import kotlinx.coroutines.मळझॵ;

@Metadata
public final class TabView extends ConstraintLayout {

    public static final /* synthetic */ ऴइवम[] f٧١٦٨;

    public final LayoutWidgetTabBinding f٧١٦٩;

    public int f٧١٧٠;

    public final C١٧٢١ f٧١٧١;

    public final थछबॼ f٧١٧٢;

    static {
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(TabView.class, "_delegate", "get_delegate()Lcom/dika/mobile/ui/widget/tab/TabViewDelegate;", 0);
        छऎएध.ओथऱछ.getClass();
        f٧١٦٨ = new ऴइवम[]{mutablePropertyReference1Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f٧١٧١ = new C١٧٢١();
        this.f٧١٧٢ = new थछबॼ();
        LayoutWidgetTabBinding layoutWidgetTabBindingInflate = LayoutWidgetTabBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(layoutWidgetTabBindingInflate, "inflate(...)");
        this.f٧١٦٩ = layoutWidgetTabBindingInflate;
        this.f٧١٧٠ = -1;
        final int i = 0;
        layoutWidgetTabBindingInflate.mainRoomTab.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.widget.tab.ओथऱछ

            public final /* synthetic */ TabView f٧١٧٤;

            {
                this.f٧١٧٤ = this;
            }

            public final void onClick(View view) {
                TabView tabView = this.f٧١٧٤;
                switch (i) {
                    case 0:
                        ऴइवम[] r0 = TabView.f٧١٦٨;
                        tabView.m٦٥٦٤(0);
                        break;
                    case 1:
                        ऴइवम[] r1 = TabView.f٧١٦٨;
                        tabView.m٦٥٦٤(1);
                        break;
                    default:
                        ऴइवम[] r2 = TabView.f٧١٦٨;
                        tabView.m٦٥٦٤(2);
                        break;
                }
            }
        });
        final int i2 = 1;
        layoutWidgetTabBindingInflate.mainMsgTab.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.widget.tab.ओथऱछ

            public final /* synthetic */ TabView f٧١٧٤;

            {
                this.f٧١٧٤ = this;
            }

            public final void onClick(View view) {
                TabView tabView = this.f٧١٧٤;
                switch (i2) {
                    case 0:
                        ऴइवम[] r0 = TabView.f٧١٦٨;
                        tabView.m٦٥٦٤(0);
                        break;
                    case 1:
                        ऴइवम[] r1 = TabView.f٧١٦٨;
                        tabView.m٦٥٦٤(1);
                        break;
                    default:
                        ऴइवम[] r2 = TabView.f٧١٦٨;
                        tabView.m٦٥٦٤(2);
                        break;
                }
            }
        });
        final int i3 = 2;
        layoutWidgetTabBindingInflate.mainMeTab.setOnClickListener(new View.OnClickListener(this) { // from class: com.dika.mobile.ui.widget.tab.ओथऱछ

            public final /* synthetic */ TabView f٧١٧٤;

            {
                this.f٧١٧٤ = this;
            }

            public final void onClick(View view) {
                TabView tabView = this.f٧١٧٤;
                switch (i3) {
                    case 0:
                        ऴइवम[] r0 = TabView.f٧١٦٨;
                        tabView.m٦٥٦٤(0);
                        break;
                    case 1:
                        ऴइवम[] r1 = TabView.f٧١٦٨;
                        tabView.m٦٥٦٤(1);
                        break;
                    default:
                        ऴइवम[] r2 = TabView.f٧١٦٨;
                        tabView.m٦٥٦٤(2);
                        break;
                }
            }
        });
    }

    public final InterfaceC١٧١٧ get_delegate() {
        return (InterfaceC١٧١٧) this.f٧١٧٢.ओथऱछ(this, f٧١٦٨[0]);
    }

    public final void onAttachedToWindow() {
        CoreManager.addClient(this);
        super/*android.view.View*/.onAttachedToWindow();
        m٦٥٦٣();
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onCurrentUserInfoUpdate(UserInfo userInfo) {
        m٦٥٦٣();
    }

    public final void onDetachedFromWindow() {
        C١٧٢١ r0 = this.f٧١٧١;
        मळझॵ r1 = r0.f٧١٨٦;
        if (r1 != null) {
            r1.cancel((CancellationException) null);
        }
        r0.f٧١٨٦ = null;
        CoreManager.removeClient(this);
        setBackgroundResource(0);
        set_delegate(null);
        super/*android.view.View*/.onDetachedFromWindow();
    }

    @CoreEvent(coreClientClass = INetEaseLoginClient.class)
    public final void onImLoginSuccess(LoginInfo loginInfo) {
        m٦٥٦٣();
    }

    @CoreEvent(coreClientClass = IIMMessageCoreClient.class)
    public final void onReceiveRecentContactChanged(List<? extends RecentContact> list) {
        m٦٥٦٣();
    }

    public final void setPreview(boolean z) {
        LayoutWidgetTabBinding layoutWidgetTabBinding = this.f٧١٦٩;
        layoutWidgetTabBinding.bg.setPreview(z);
        layoutWidgetTabBinding.mainRoomTab.setPreview(z);
        layoutWidgetTabBinding.mainMsgTab.setPreview(z);
        layoutWidgetTabBinding.mainMeTab.setPreview(z);
    }

    public final void set_delegate(InterfaceC١٧١٧ r3) {
        this.f٧١٧٢.षग़य़ख(this, f٧١٦٨[0], r3);
    }

    public final void m٦٥٦٣() {
        InterfaceC٠٧٢٠ r0 = AbstractC٠٧٢٣.m٢٢١٣(this);
        IIMMessageCore core = CoreManager.getCore(IIMMessageCore.class);
        LayoutWidgetTabBinding layoutWidgetTabBinding = this.f٧١٦٩;
        if (r0 == null || core == null) {
            layoutWidgetTabBinding.mainMsgTab.setTipCount(0);
        } else {
            this.f٧١٧١.m٦٥٨٣(r0, core, new TabView$queryUnreadMsg$1(layoutWidgetTabBinding.mainMsgTab));
        }
    }

    public final void m٦٥٦٤(int i) {
        if (this.f٧١٧٠ == i) {
            return;
        }
        LayoutWidgetTabBinding layoutWidgetTabBinding = this.f٧١٦٩;
        layoutWidgetTabBinding.mainRoomTab.m٦٥٦٢(i == 0);
        layoutWidgetTabBinding.mainMsgTab.m٦٥٦٢(i == 1);
        layoutWidgetTabBinding.mainMeTab.m٦٥٦٢(i == 2);
        InterfaceC١٧١٧ r0 = get_delegate();
        if (r0 != null) {
            r0.mo٦٥٦٥(i);
        }
        this.f٧١٧٠ = i;
    }
}