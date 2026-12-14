package com.dika.mobile.ui.me.setting.activity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.dika.mobile.ui.me.setting.activity.SettingActivity;
import com.dika.mobile.ui.me.wallet.activity.BinderPhoneActivity;
import com.hi.dhl.binding.databind.ओथऱछ;
import com.tongdaxing.erban.databinding.ActivitySettingsBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.initial.UserClientConfigure;
import com.tongdaxing.xchat_core.bean.user.CheckUpdataBean;
import com.tongdaxing.xchat_core.setting.ILanguageClient;
import com.tongdaxing.xchat_core.user.VersionsCore;
import com.tongdaxing.xchat_core.user.VersionsCoreClient;
import com.tongdaxing.xchat_framework.UriConfig;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p١٨٩.InterfaceC٣٣٨٧;
import p٣١٠.C٤٠٥٦;
import p٣١٠.DialogInterfaceOnClickListenerC٤٠٥٠;

@CreatePresenter(MinePresenter.class)
@Metadata
public final class SettingActivity extends AbstractViewOnClickListenerC١٤٤٣ implements InterfaceC٣٣٨٧ {

    public static final /* synthetic */ ऴइवम[] f٦٥١٧;

    public boolean f٦٥١٨;

    public final ओथऱछ f٦٥١٩ = new ओथऱछ(this, R.layout.bn);

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(SettingActivity.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/ActivitySettingsBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٦٥١٧ = new ऴइवम[]{propertyReference1Impl};
    }

    @CoreEvent(coreClientClass = ILanguageClient.class)
    public final void languageModify() {
        finish();
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        UserClientConfigure userClientConfigure;
        super.onCreate(bundle);
        back(m٦١٢١().toolbar);
        CoreManager.getCore(VersionsCore.class).checkVersion();
        m٦١٢١().versionTv.setText("V" + AbstractC١٢٩٥.m٣٥٢٤());
        if (UriConfig.isRelease && (userClientConfigure = DemoCache.readUserClientConfigure()) != null && userClientConfigure.isShowDomainPage()) {
            ॺलऎऑ.ढऒॶख़(m٦١٢١().testDomain);
        } else {
            ॺलऎऑ.ङछॿश(m٦١٢١().testDomain);
        }
        ॺलऎऑ.दॾउऑ(m٦١٢١().tvLanguage, new C٤٠٥٦(this, 0));
        ॺलऎऑ.दॾउऑ(m٦١٢١().bindingLl, new C٤٠٥٦(this, 10));
        ॺलऎऑ.दॾउऑ(m٦١٢١().clearCacheLl, new C٤٠٥٦(this, 11));
        ॺलऎऑ.दॾउऑ(m٦١٢١().aboutMeLl, new C٤٠٥٦(this, 12));
        ॺलऎऑ.दॾउऑ(m٦١٢١().userAgreementLl, new C٤٠٥٦(this, 13));
        ॺलऎऑ.दॾउऑ(m٦١٢١().childSafetyLl, new C٤٠٥٦(this, 14));
        ॺलऎऑ.दॾउऑ(m٦١٢١().logoutTv, new C٤٠٥٦(this, 15));
        ॺलऎऑ.दॾउऑ(m٦١٢١().rlyPassword, new C٤٠٥٦(this, 16));
        ॺलऎऑ.दॾउऑ(m٦١٢١().testDomain, new C٤٠٥٦(this, 17));
    }

    @CoreEvent(coreClientClass = VersionsCoreClient.class)
    public final void onVersionUpdateDialog(final CheckUpdataBean checkUpdataBean) {
        if (checkUpdataBean == null) {
            return;
        }
        m٦١٢١().versionTv.setText(checkUpdataBean.getVersion());
        if (checkUpdataBean.getStatus() == 1) {
            toast(getString(R.string.setting_is_latest_version));
            return;
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(this, 5).setTitle(getString(R.string.app_update_remind)).setMessage(TextUtils.isEmpty(checkUpdataBean.getUpdateVersionDesc()) ? checkUpdataBean.getVersionDesc() : checkUpdataBean.getUpdateVersionDesc()).setPositiveButton(getString(R.string.app_update_btn), new DialogInterface.OnClickListener() { // from class: ॶहख़फ़.थछबॼ
            public final void onClick(DialogInterface dialogInterface, int i) {
                ऴइवम[] r2 = SettingActivity.f٦٥١٧;
                String downloadUrl = checkUpdataBean.getDownloadUrl();
                if (TextUtils.isEmpty(downloadUrl)) {
                    downloadUrl = "https://www.baidu.com/";
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(downloadUrl));
                this.startActivity(intent);
            }
        }).setNegativeButton(getString(R.string.la), new DialogInterfaceOnClickListenerC٤٠٥٠()).create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.setCancelable(true);
        alertDialogCreate.show();
    }

    public final ActivitySettingsBinding m٦١٢١() {
        return this.f٦٥١٩.ओथऱछ(this, f٦٥١٧[0]);
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠٠٩٧(String str) {
        getDialogManager().षग़य़ख();
        toast(str);
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٠٠() {
        if (!this.f٦٥١٨) {
            ((MinePresenter) getMvpPresenter()).m٦٠٨٩();
            return;
        }
        getDialogManager().षग़य़ख();
        Intrinsics.checkNotNullParameter(this, "context");
        Intent intent = new Intent(this, BinderPhoneActivity.class);
        intent.putExtra("hasBand", 1);
        startActivity(intent);
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٠١(boolean z) {
        Intrinsics.checkNotNullParameter(this, "context");
        Intent intent = new Intent(this, ResetPwdActivity.class);
        intent.putExtra("IS_SET_PASSWORD", z);
        startActivity(intent);
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١١٢() {
        Intrinsics.checkNotNullParameter(this, "context");
        startActivity(new Intent(this, BinderPhoneActivity.class));
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١١٩(int i) {
        getDialogManager().षग़य़ख();
        if (i == 1) {
            Intrinsics.checkNotNullParameter(this, "context");
            startActivity(new Intent(this, ResetBindPhoneActivity.class));
        } else if (i == 2 || i == 3) {
            Intrinsics.checkNotNullParameter(this, "context");
            Intent intent = new Intent(this, ResetPwdActivity.class);
            intent.putExtra("IS_SET_PASSWORD", false);
            startActivity(intent);
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}