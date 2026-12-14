package com.dika.mobile.ui.me.setting.activity;

import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.activity.AbstractC١٤٤٢;
import com.dika.mobile.model.C١٤٦١;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.dika.mobile.ui.me.setting.adapter.LanguageAdapter;
import com.juxiao.androidx.international.utils.ओथऱछ;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.setting.ILanguageClient;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.config.BasicConfig;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import p٠١٥.AbstractC٢٤٢٧;
import p١٨٩.InterfaceC٣٣٨٧;
import p٢٣٦.C٣٦٣٦;
import ढमणऎ.रझॵऋ;
import ॽजऋॡ.षग़य़ख;

@CreatePresenter(MinePresenter.class)
@Metadata
public final class LanguageActivity extends AbstractC١٤٤٢ implements InterfaceC٣٣٨٧ {

    public static final /* synthetic */ int f٦٥٠٥ = 0;

    public final Object f٦٥٠٦ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٣٦٣٦(this));

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        षग़य़ख r2;
        if (m٣٩٧٤()) {
            return;
        }
        List<षग़य़ख> data = ((LanguageAdapter) this.f٤١٦٨).getData();
        if (i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (r2 = (षग़य़ख) data.get(i)) == null) {
            return;
        }
        षग़य़ख r3 = StringUtils.isNotEmpty(r2.getLanguageCode()) ? r2 : null;
        if (r3 != null) {
            String languageCode = r3.getLanguageCode();
            Intrinsics.ञड़ख़ॡ(languageCode);
            getDialogManager().अधबह();
            ((MinePresenter) getMvpPresenter()).m٦٠٩٩(languageCode);
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final String mo٦٤٤٠() {
        String string = getString(R.string.menu_language);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤١() {
        m٦١٠٢();
        ((LanguageAdapter) this.f٤١٦٨).setNewData((List) this.f٦٥٠٦.getValue());
        ((LanguageAdapter) this.f٤١٦٨).disableLoadMoreIfNotFullPage(this.f٤١٦٥);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final void m٦١٠٢() {
        String str = AbstractC٢٤٢٧.m٨٢٤٣(this);
        if (StringUtils.isEmpty(str)) {
            str = ओथऱछ.इॡॵग();
        }
        for (षग़य़ख r2 : (List) this.f٦٥٠٦.getValue()) {
            r2.setSelect(Objects.equals(r2.getLanguageCode(), str));
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final boolean mo٦١٠٣() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠٠٩٩(String str) {
        Intrinsics.checkNotNullParameter(str, "updateLanguageCode");
        Intrinsics.checkNotNullParameter(this, "context");
        Intrinsics.checkNotNullParameter(str, "value");
        SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("internal_share_data", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("userLanguage", str);
        Method method = com.juxiao.androidx.international.utils.षग़य़ख.ओथऱछ;
        Intrinsics.checkNotNullParameter(editorEdit, "editor");
        if (com.juxiao.androidx.international.utils.षग़य़ख.ओथऱछ != null) {
            editorEdit.apply();
        } else {
            editorEdit.commit();
        }
        Locale locale = ओथऱछ.ञड़ख़ॡ(str);
        ओथऱछ.ईॽॺड(this, locale);
        BasicConfig.INSTANCE.updateLanguageContext(locale);
        Configuration configuration = new Configuration();
        configuration.setLocale(locale);
        Resources resources = AbstractC١٢٩٥.m٣٥١٦().getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        CoreManager.notifyClients(ILanguageClient.class, "languageModify", new Object[0]);
        m٦١٠٢();
        ((LanguageAdapter) this.f٤١٦٨).notifyItemRangeChanged(0, ((List) this.f٦٥٠٦.getValue()).size());
        DemoCache.resetSplashImageCount();
        C١٤٦١.m٤٠٧٠().f٤٢٢٥ = 0;
        this.f٤١٦٥.postDelayed(new रझॵऋ(this, 15), 200L);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final void mo٦٤٤٦() {
        ((LanguageAdapter) this.f٤١٦٨).setOnItemClickListener(this);
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final BaseQuickAdapter mo٦٤٤٧() {
        return new LanguageAdapter();
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢
    public final boolean mo٦١٠٧() {
        return false;
    }

    @Override // com.dika.mobile.base.activity.AbstractC١٤٤٢, com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}