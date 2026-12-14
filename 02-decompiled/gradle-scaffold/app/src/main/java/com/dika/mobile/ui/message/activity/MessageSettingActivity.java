package com.dika.mobile.ui.message.activity;

import android.os.Bundle;
import android.view.View;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.ui.me.model.C١٦٥١;
import com.dika.mobile.ui.message.activity.MessageSettingActivity;
import com.dika.mobile.ui.message.presenter.MessageSettingPresenter;
import com.hi.dhl.binding.databind.ओथऱछ;
import com.tongdaxing.erban.databinding.ActivityMessageSettingBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.UriProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p١٩٦.C٣٤١٨;
import p٢٧٤.InterfaceC٣٨٢٠;

@CreatePresenter(MessageSettingPresenter.class)
@Metadata
public final class MessageSettingActivity extends AbstractViewOnClickListenerC١٤٤٣ implements InterfaceC٣٨٢٠ {

    public static final /* synthetic */ ऴइवम[] f٦٨٧٢;

    public final ओथऱछ f٦٨٧٣ = new ओथऱछ(this, R.layout.b0);

    public int f٦٨٧٤;

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(MessageSettingActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityMessageSettingBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٦٨٧٢ = new ऴइवम[]{propertyReference1Impl};
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        back(m٦٤٤٨().toolbar);
        final int i = 0;
        m٦٤٤٨().llAll.setOnClickListener(new View.OnClickListener(this) { // from class: ज़घॸॴ.षग़य़ख

            public final /* synthetic */ MessageSettingActivity f١٣٦٥٤;

            {
                this.f١٣٦٥٤ = this;
            }

            public final void onClick(View view) {
                MessageSettingActivity messageSettingActivity = this.f١٣٦٥٤;
                switch (i) {
                    case 0:
                        messageSettingActivity.f٦٨٧٤ = 0;
                        messageSettingActivity.m٦٤٤٩(0);
                        break;
                    case 1:
                        messageSettingActivity.f٦٨٧٤ = 1;
                        messageSettingActivity.m٦٤٤٩(1);
                        break;
                    case 2:
                        messageSettingActivity.f٦٨٧٤ = 2;
                        messageSettingActivity.m٦٤٤٩(2);
                        break;
                    default:
                        ऴइवम[] r1 = MessageSettingActivity.f٦٨٧٢;
                        messageSettingActivity.getDialogManager().ऍरछय(messageSettingActivity.getString(R.string.gift_wall_edit_post_tips), true, new C٣٤١٨(messageSettingActivity, 24));
                        break;
                }
            }
        });
        final int i2 = 1;
        m٦٤٤٨().llFriend.setOnClickListener(new View.OnClickListener(this) { // from class: ज़घॸॴ.षग़य़ख

            public final /* synthetic */ MessageSettingActivity f١٣٦٥٤;

            {
                this.f١٣٦٥٤ = this;
            }

            public final void onClick(View view) {
                MessageSettingActivity messageSettingActivity = this.f١٣٦٥٤;
                switch (i2) {
                    case 0:
                        messageSettingActivity.f٦٨٧٤ = 0;
                        messageSettingActivity.m٦٤٤٩(0);
                        break;
                    case 1:
                        messageSettingActivity.f٦٨٧٤ = 1;
                        messageSettingActivity.m٦٤٤٩(1);
                        break;
                    case 2:
                        messageSettingActivity.f٦٨٧٤ = 2;
                        messageSettingActivity.m٦٤٤٩(2);
                        break;
                    default:
                        ऴइवम[] r1 = MessageSettingActivity.f٦٨٧٢;
                        messageSettingActivity.getDialogManager().ऍरछय(messageSettingActivity.getString(R.string.gift_wall_edit_post_tips), true, new C٣٤١٨(messageSettingActivity, 24));
                        break;
                }
            }
        });
        final int i3 = 2;
        m٦٤٤٨().llFollow.setOnClickListener(new View.OnClickListener(this) { // from class: ज़घॸॴ.षग़य़ख

            public final /* synthetic */ MessageSettingActivity f١٣٦٥٤;

            {
                this.f١٣٦٥٤ = this;
            }

            public final void onClick(View view) {
                MessageSettingActivity messageSettingActivity = this.f١٣٦٥٤;
                switch (i3) {
                    case 0:
                        messageSettingActivity.f٦٨٧٤ = 0;
                        messageSettingActivity.m٦٤٤٩(0);
                        break;
                    case 1:
                        messageSettingActivity.f٦٨٧٤ = 1;
                        messageSettingActivity.m٦٤٤٩(1);
                        break;
                    case 2:
                        messageSettingActivity.f٦٨٧٤ = 2;
                        messageSettingActivity.m٦٤٤٩(2);
                        break;
                    default:
                        ऴइवम[] r1 = MessageSettingActivity.f٦٨٧٢;
                        messageSettingActivity.getDialogManager().ऍरछय(messageSettingActivity.getString(R.string.gift_wall_edit_post_tips), true, new C٣٤١٨(messageSettingActivity, 24));
                        break;
                }
            }
        });
        final int i4 = 3;
        m٦٤٤٨().toolbar.setOnRightBtnClickListener(new View.OnClickListener(this) { // from class: ज़घॸॴ.षग़य़ख

            public final /* synthetic */ MessageSettingActivity f١٣٦٥٤;

            {
                this.f١٣٦٥٤ = this;
            }

            public final void onClick(View view) {
                MessageSettingActivity messageSettingActivity = this.f١٣٦٥٤;
                switch (i4) {
                    case 0:
                        messageSettingActivity.f٦٨٧٤ = 0;
                        messageSettingActivity.m٦٤٤٩(0);
                        break;
                    case 1:
                        messageSettingActivity.f٦٨٧٤ = 1;
                        messageSettingActivity.m٦٤٤٩(1);
                        break;
                    case 2:
                        messageSettingActivity.f٦٨٧٤ = 2;
                        messageSettingActivity.m٦٤٤٩(2);
                        break;
                    default:
                        ऴइवम[] r1 = MessageSettingActivity.f٦٨٧٢;
                        messageSettingActivity.getDialogManager().ऍरछय(messageSettingActivity.getString(R.string.gift_wall_edit_post_tips), true, new C٣٤١٨(messageSettingActivity, 24));
                        break;
                }
            }
        });
        final MessageSettingPresenter messageSettingPresenter = (MessageSettingPresenter) getMvpPresenter();
        messageSettingPresenter.getClass();
        HttpRequestCallBack<Integer> httpRequestCallBack = new HttpRequestCallBack<Integer>() { // from class: com.dika.mobile.ui.message.presenter.MessageSettingPresenter$getMessageSetting$1
            public final void onFailure(int i5, String str) {
                AbstractC٠٩٨٦.m٢٩١٧(i5, "onFailure code=", ", msg=", str, "MessageSettingPresenter");
                InterfaceC٣٨٢٠ r4 = (InterfaceC٣٨٢٠) messageSettingPresenter.getMvpView();
                if (r4 != null) {
                    r4.toast(str);
                }
            }

            public final void onSuccess(String str, Object obj) {
                InterfaceC٣٨٢٠ r1;
                Integer num = (Integer) obj;
                if (num == null || (r1 = (InterfaceC٣٨٢٠) messageSettingPresenter.getMvpView()) == null) {
                    return;
                }
                int iIntValue = num.intValue();
                MessageSettingActivity messageSettingActivity = (MessageSettingActivity) r1;
                messageSettingActivity.f٦٨٧٤ = iIntValue;
                messageSettingActivity.m٦٤٤٩(iIntValue);
            }
        };
        C١٦٥١ r4 = messageSettingPresenter.f٦٩٢٥;
        r4.getRequest(UriProvider.userMsgRestrict(), r4.getDefaultParams(), httpRequestCallBack);
    }

    public final ActivityMessageSettingBinding m٦٤٤٨() {
        return this.f٦٨٧٣.ओथऱछ(this, f٦٨٧٢[0]);
    }

    public final void m٦٤٤٩(int i) {
        m٦٤٤٨().ivAll.setImageResource(i == 0 ? R.mipmap.a58 : R.drawable.ik);
        m٦٤٤٨().ivFriend.setImageResource(1 == i ? R.mipmap.a58 : R.drawable.ik);
        m٦٤٤٨().ivFollow.setImageResource(2 == i ? R.mipmap.a58 : R.drawable.ik);
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}