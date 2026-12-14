package com.dika.mobile.ui.me.shopping.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.coordinatorlayout.widget.C٠٢٦٣;
import androidx.credentials.AbstractC٠٣٩٤;
import androidx.fragment.app.AbstractActivityC٠٦٤٤;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC٠٦٤٧;
import androidx.recyclerview.widget.AbstractC٠٧٦٨;
import androidx.recyclerview.widget.AbstractC٠٨٢٧;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dika.mobile.base.fragment.AbstractC١٤٥٠;
import com.dika.mobile.presenter.shopping.DressUpPresenter;
import com.dika.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.dika.mobile.ui.ThemePreViewActivity;
import com.dika.mobile.ui.me.shopping.adapter.DressUpMallItemAdapter;
import com.dika.mobile.ui.me.shopping.dialog.DressUpPreviewUserInfoDialog;
import com.dika.mobile.ui.me.user.activity.UserInfoActivity;
import com.dika.mobile.ui.wallet.activity.WalletActivity;
import com.hi.dhl.binding.databind.षग़य़ख;
import com.juxiao.library_utils.log.LogUtil;
import com.netease.nimlib.abtest.ईॽॺड;
import com.tongdaxing.erban.databinding.FragmentDressUpMallBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.base.ञड़ख़ॡ;
import com.tongdaxing.erban.libcommon.ext.थछबॼ;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.initial.UserClientConfigure;
import com.tongdaxing.xchat_core.bean.mall.IMallCoreClient;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_core.theme.IThemeCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.jvm.internal.दॾउऑ;
import kotlin.reflect.ऴइवम;
import p٠١٨.AbstractC٢٤٤٠;
import p٠٣٦.InterfaceC٢٦٣٣;
import p٢١١.C٣٥٠٩;
import p٢٣٧.C٣٦٣٧;
import p٢٤٤.C٣٧٠٧;
import p٢٤٤.InterfaceC٣٧٠٦;
import p٣٢٦.C٤١٨٨;
import p٣٢٦.C٤١٨٩;

@CreatePresenter(DressUpPresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Self / Owner View Signals: wallet, WalletActivity
 */
public final class DressUpMallItemFragment extends AbstractC١٤٥٠<DressUpMallItemAdapter, InterfaceC٢٦٣٣, DressUpPresenter> implements InterfaceC٢٦٣٣, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener {

    public static final C٣٥٠٩ f٦٥٦٥;

    public static final /* synthetic */ ऴइवम[] f٦٥٦٦;

    public final थछबॼ f٦٥٦٧;

    public DressUpInfo f٦٥٦٨;

    public C٣٧٠٧ f٦٥٦٩;

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(DressUpMallItemFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentDressUpMallBinding;", 0);
        दॾउऑ r2 = छऎएध.ओथऱछ;
        r2.getClass();
        ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(DressUpMallItemFragment.class, "_delegate", "get_delegate()Lcom/dika/mobile/ui/me/shopping/fragment/DressUpMallItemFragmentDelegate;", 0);
        r2.getClass();
        f٦٥٦٦ = new ऴइवम[]{propertyReference1Impl, mutablePropertyReference1Impl};
        f٦٥٦٥ = new C٣٥٠٩();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DressUpMallItemFragment() {
        new षग़य़ख(FragmentDressUpMallBinding.class, this);
        this.f٦٥٦٧ = new थछबॼ();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final int getRootLayoutId() {
        return R.layout.gb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            C٣٧٠٧ r1 = new C٣٧٠٧(arguments.getInt("DATA_DRESS_TYPE", 0), arguments.getBoolean("DATA_IS_BACK_PACK", false));
            Intrinsics.checkNotNullParameter(r1, "<set-?>");
            this.f٦٥٦٩ = r1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bf  */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠, com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onDestroyView() {
        int i;
        int i2;
        if (m٦١٦٠().f١٣٣٤١) {
            int iIntValue = -1;
            DressUpInfo dressUpInfoValueOf = null;
            if (m٦١٦٠().f١٣٣٤٠ == 6) {
                DressUpMallItemAdapter dressUpMallItemAdapter = (DressUpMallItemAdapter) this.f٤١٨٨;
                int i3 = dressUpMallItemAdapter.f٦٥٥٤;
                if (i3 != -2) {
                    if (i3 != -1) {
                        List<DressUpInfo> data = dressUpMallItemAdapter.getData();
                        Intrinsics.ञड़ख़ॡ(data);
                        if (data.isEmpty() || (i2 = dressUpMallItemAdapter.f٦٥٥٤) < 0 || i2 >= data.size()) {
                            data = null;
                        }
                        DressUpInfo dressUpInfo = data != null ? (DressUpInfo) data.get(dressUpMallItemAdapter.f٦٥٥٤) : null;
                        DressUpInfo dressUpInfo2 = dressUpMallItemAdapter.f٦٥٥٠;
                        if (dressUpInfo2 != null) {
                            int i4 = dressUpMallItemAdapter.f٦٥٥٢;
                            if (!Intrinsics.ओथऱछ(Integer.valueOf(dressUpInfo2.getDressUpId(i4)), dressUpInfo != null ? Integer.valueOf(dressUpInfo.getDressUpId(i4)) : null)) {
                                if (dressUpInfo == null) {
                                    dressUpInfoValueOf = new DressUpInfo();
                                    dressUpInfoValueOf.setThemeId(-1);
                                } else {
                                    dressUpInfoValueOf = dressUpInfo;
                                }
                            }
                        } else if (dressUpInfo == null) {
                            dressUpInfoValueOf = new DressUpInfo();
                            dressUpInfoValueOf.setThemeId(-1);
                        } else {
                            dressUpInfoValueOf = dressUpInfo;
                        }
                    } else if (dressUpMallItemAdapter.f٦٥٥٠ != null) {
                        dressUpInfoValueOf = new DressUpInfo();
                        dressUpInfoValueOf.setThemeId(-1);
                    }
                }
                if (dressUpInfoValueOf != null) {
                    DressUpPresenter dressUpPresenter = (DressUpPresenter) getMvpPresenter();
                    int themeId = dressUpInfoValueOf.getThemeId();
                    String zipUrl = dressUpInfoValueOf.getZipUrl();
                    if (zipUrl == null) {
                        zipUrl = "";
                    }
                    String themeName = dressUpInfoValueOf.getThemeName();
                    dressUpPresenter.onChangeDressUpThemeState(themeId, zipUrl, themeName != null ? themeName : "");
                } else {
                    LogUtil.d(((ञड़ख़ॡ) this).TAG, "onDestroyView -- selectDressUpId : -2");
                }
            } else {
                DressUpMallItemAdapter dressUpMallItemAdapter2 = (DressUpMallItemAdapter) this.f٤١٨٨;
                int i5 = dressUpMallItemAdapter2.f٦٥٥٤;
                if (i5 == -2) {
                    iIntValue = -2;
                } else if (i5 != -1) {
                    List<DressUpInfo> data2 = dressUpMallItemAdapter2.getData();
                    Intrinsics.ञड़ख़ॡ(data2);
                    if (data2.isEmpty() || (i = dressUpMallItemAdapter2.f٦٥٥٤) < 0 || i >= data2.size()) {
                        data2 = null;
                    }
                    DressUpInfo dressUpInfo3 = data2 != null ? (DressUpInfo) data2.get(dressUpMallItemAdapter2.f٦٥٥٤) : null;
                    DressUpInfo dressUpInfo4 = dressUpMallItemAdapter2.f٦٥٥٠;
                    int i6 = dressUpMallItemAdapter2.f٦٥٥٢;
                    if (dressUpInfo4 != null) {
                        Integer numValueOf = Integer.valueOf(dressUpInfo4.getDressUpId(i6));
                        dressUpInfoValueOf = dressUpInfo3 != null ? Integer.valueOf(dressUpInfo3.getDressUpId(i6)) : null;
                        if (Intrinsics.ओथऱछ(numValueOf, dressUpInfoValueOf)) {
                            iIntValue = -2;
                        } else if (dressUpInfoValueOf != null) {
                            iIntValue = dressUpInfoValueOf.intValue();
                        }
                    } else if (dressUpInfo3 != null) {
                        iIntValue = dressUpInfo3.getDressUpId(i6);
                    }
                } else if (dressUpMallItemAdapter2.f٦٥٥٠ == null) {
                    iIntValue = -2;
                }
                if (iIntValue == -2) {
                    ईॽॺड.ङऎअइ(iIntValue, "onDestroyView -- selectDressUpId : ", ((ञड़ख़ॡ) this).TAG);
                } else {
                    ((DressUpPresenter) getMvpPresenter()).onChangeDressUpState(m٦١٦٠().f١٣٣٤٠, iIntValue);
                }
            }
        }
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13, types: [androidx.fragment.app.Fragment, androidx.fragment.app.ऴइवम, com.dika.mobile.ui.me.shopping.dialog.DressUpPreviewUserInfoDialog] */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) throws IllegalStateException {
        DressUpInfo dressUpInfo;
        String picUrl;
        List<DressUpInfo> data = ((DressUpMallItemAdapter) this.f٤١٨٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (dressUpInfo = (DressUpInfo) data.get(i)) == null) {
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.aoz) {
            if (numValueOf != null && numValueOf.intValue() == R.id.jc) {
                m٦١٧٠(dressUpInfo);
                return;
            }
            return;
        }
        switch (m٦١٦٠().f١٣٣٤٠) {
            case 0:
                InterfaceC٣٧٠٦ r6 = m٦١٦٦();
                if (r6 != null) {
                    r6.mo١٠٥٧٢(dressUpInfo, m٦١٦٠().f١٣٣٤٠);
                }
                break;
            case 1:
                InterfaceC٣٧٠٦ r7 = m٦١٦٦();
                if (r7 != null) {
                    r7.mo١٠٥٧٢(dressUpInfo, m٦١٦٠().f١٣٣٤٠);
                }
                break;
            case 2:
                C٤١٨٩.f١٤٤١٩.getClass();
                Intrinsics.checkNotNullParameter(dressUpInfo, "dressUpInfo");
                C٤١٨٩ r8 = new C٤١٨٩();
                Bundle bundle = new Bundle();
                bundle.putParcelable("data", dressUpInfo);
                r8.setArguments(bundle);
                r8.f١٤٤٢٢ = this;
                showDialogFragment(r8);
                break;
            case 3:
                C٤١٨٨.f١٤٤١٤.getClass();
                Intrinsics.checkNotNullParameter(dressUpInfo, "dressUpInfo");
                C٤١٨٨ r9 = new C٤١٨٨();
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("data", dressUpInfo);
                r9.setArguments(bundle2);
                r9.f١٤٤١٥ = this;
                showDialogFragment(r9);
                break;
            case 4:
                DressUpPreviewUserInfoDialog.f٦٥٥٧.getClass();
                Intrinsics.checkNotNullParameter(dressUpInfo, "dressUpInfo");
                ?? dressUpPreviewUserInfoDialog = new DressUpPreviewUserInfoDialog();
                Bundle bundle3 = new Bundle();
                bundle3.putParcelable("data", dressUpInfo);
                dressUpPreviewUserInfoDialog.setArguments(bundle3);
                dressUpPreviewUserInfoDialog.f٦٥٦٣ = this;
                showDialogFragment((DialogInterfaceOnCancelListenerC٠٦٤٧) dressUpPreviewUserInfoDialog);
                break;
            case 5:
                InterfaceC٣٧٠٦ r10 = m٦١٦٦();
                if (r10 != null) {
                    r10.mo١٠٥٧٢(dressUpInfo, m٦١٦٠().f١٣٣٤٠);
                }
                break;
            case 6:
                if (UIUtils.checkActivityValid(requireActivity())) {
                    int i2 = ThemePreViewActivity.f٦٢٤٦;
                    AbstractActivityC٠٦٤٤ r11 = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(r11, "requireActivity(...)");
                    Intrinsics.checkNotNullParameter(r11, "context");
                    Intrinsics.checkNotNullParameter(dressUpInfo, "dressUpInfo");
                    Intent intent = new Intent(r11, ThemePreViewActivity.class);
                    intent.putExtra("DRESS_UP_INFO", JsonParser.toJson(dressUpInfo));
                    r11.startActivityForResult(intent, AbstractC٠٨٢٧.DEFAULT_DRAG_ANIMATION_DURATION);
                }
                break;
            case 7:
                if (UIUtils.checkActivityValid(requireActivity()) && (picUrl = dressUpInfo.getPicUrl()) != null) {
                    if ((picUrl.length() > 0 ? picUrl : null) != null) {
                        int i3 = UserInfoActivity.f٦٦١٠;
                        AbstractActivityC٠٦٤٤ r12 = requireActivity();
                        Intrinsics.checkNotNullExpressionValue(r12, "requireActivity(...)");
                        AbstractC٠٣٩٤.m١٢١٧(r12, ((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid(), 7, dressUpInfo);
                    }
                    break;
                }
                break;
            case 8:
                if (UIUtils.checkActivityValid(requireActivity()) && dressUpInfo.hasHomeDecoration()) {
                    int i4 = UserInfoActivity.f٦٦١٠;
                    AbstractActivityC٠٦٤٤ r13 = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(r13, "requireActivity(...)");
                    AbstractC٠٣٩٤.m١٢١٧(r13, ((IAuthCore) CoreManager.getCore(IAuthCore.class)).getCurrentUid(), 8, dressUpInfo);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b9  */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        DressUpInfo dressUpInfo;
        List<DressUpInfo> data = ((DressUpMallItemAdapter) this.f٤١٨٨).getData();
        Intrinsics.ञड़ख़ॡ(data);
        List<DressUpInfo> list = null;
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (dressUpInfo = (DressUpInfo) data.get(i)) == null) {
            return;
        }
        if (m٦١٦٠().f١٣٣٤١) {
            this.f٦٥٦٨ = dressUpInfo;
            CoreManager.notifyClients(IMallCoreClient.class, "onSelectMallGoods", new Object[0]);
            DressUpMallItemAdapter dressUpMallItemAdapter = (DressUpMallItemAdapter) this.f٤١٨٨;
            dressUpMallItemAdapter.getClass();
            Intrinsics.checkNotNullParameter(dressUpInfo, "item");
            List<DressUpInfo> data2 = dressUpMallItemAdapter.getData();
            Intrinsics.ञड़ख़ॡ(data2);
            if (!data2.isEmpty() && i >= 0 && i < data2.size()) {
                list = data2;
            }
            if (list == null || ((DressUpInfo) list.get(i)) == null) {
                return;
            }
            int i2 = dressUpMallItemAdapter.f٦٥٥٤;
            if (i == i2) {
                dressUpMallItemAdapter.f٦٥٥٤ = -1;
                dressUpMallItemAdapter.notifyItemChanged(i);
                return;
            } else {
                dressUpMallItemAdapter.f٦٥٥٤ = i;
                dressUpMallItemAdapter.f٦٥٥٣ = i;
                dressUpMallItemAdapter.notifyItemChanged(i);
                dressUpMallItemAdapter.notifyItemChanged(i2);
                return;
            }
        }
        this.f٦٥٦٨ = dressUpInfo;
        if (((DressUpMallItemAdapter) this.f٤١٨٨).f٦٥٥٣ == i) {
            LogUtil.d(((ञड़ख़ॡ) this).TAG, "click the same item.");
            return;
        }
        this.f٦٥٦٨ = dressUpInfo;
        CoreManager.notifyClients(IMallCoreClient.class, "onSelectMallGoods", new Object[0]);
        DressUpMallItemAdapter dressUpMallItemAdapter2 = (DressUpMallItemAdapter) this.f٤١٨٨;
        dressUpMallItemAdapter2.getClass();
        Intrinsics.checkNotNullParameter(dressUpInfo, "item");
        List<DressUpInfo> data3 = dressUpMallItemAdapter2.getData();
        if (i != dressUpMallItemAdapter2.f٦٥٥٣) {
            Intrinsics.ञड़ख़ॡ(data3);
            if (data3.isEmpty() || i < 0 || i >= data3.size()) {
                data3 = null;
            }
        } else {
            data3 = null;
        }
        if (data3 != null && ((DressUpInfo) data3.get(i)) != null) {
            int i3 = dressUpMallItemAdapter2.f٦٥٥٣;
            dressUpMallItemAdapter2.f٦٥٥٣ = i;
            dressUpMallItemAdapter2.notifyItemChanged(i);
            dressUpMallItemAdapter2.notifyItemChanged(i3);
        }
        List<DressUpInfo> list2 = m٦١٦٦();
        if (list2 != null) {
            list = (m٦١٦٠().f١٣٣٤٠ == 0 || m٦١٦٠().f١٣٣٤٠ == 5) ? list2 : null;
            if (list != null) {
                list.mo١٠٥٧٢(dressUpInfo, m٦١٦٠().f١٣٣٤٠);
            }
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٥
    public final void onLazyLoadData() {
        DressUpPresenter.getDressUpData$default((DressUpPresenter) getMvpPresenter(), m٦١٦٠().f١٣٣٤٠, false, 2, null);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final boolean mo٦٤٨٤() {
        return false;
    }

    public final C٣٧٠٧ m٦١٦٠() {
        C٣٧٠٧ r0 = this.f٦٥٦٩;
        if (r0 != null) {
            return r0;
        }
        Intrinsics.थछबॼ("_uiModel");
        throw null;
    }

    public final void m٦١٦١(InterfaceC٣٧٠٦ r3) {
        this.f٦٥٦٧.षग़य़ख(this, f٦٥٦٦[1], r3);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٥() {
        int i = AbstractC٢٤٤٠.m٨٣٣٩(this.mContext, 6.0f);
        this.f٤١٩٠.setPadding(i, 0, i, 0);
    }

    @Override // p٠٣٦.InterfaceC٢٦٣٣
    public final void mo٨٨٣٧() {
        int i = WalletActivity.f٦٩٦٤;
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        आॻख़ऱ.ईॽॺड.फ़घझओ(context, 13, 2);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٦() {
        DressUpPresenter.getDressUpData$default((DressUpPresenter) getMvpPresenter(), m٦١٦٠().f١٣٣٤٠, false, 2, null);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٧() {
        DressUpPresenter.getDressUpData$default((DressUpPresenter) getMvpPresenter(), m٦١٦٠().f١٣٣٤٠, false, 2, null);
    }

    public final InterfaceC٣٧٠٦ m٦١٦٦() {
        return (InterfaceC٣٧٠٦) this.f٦٥٦٧.ओथऱछ(this, f٦٥٦٦[1]);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    @Override // p٠٣٦.InterfaceC٢٦٣٣
    public final void mo٨٨٣٨(List list) {
        String zipUrl;
        String themeName;
        int dressUpId;
        DressUpInfo dressUpInfo;
        int i;
        if (list == null) {
            m٤٠١٣(list);
            return;
        }
        boolean z = true;
        if (m٦١٦٠().f١٣٣٤١) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((DressUpInfo) obj).getIsPurse() != 0) {
                    arrayList.add(obj);
                }
            }
            List<DressUpInfo> list2 = CollectionsKt.घॻऎॠ(new C٠٢٦٣(14), arrayList);
            Iterator it = list2.iterator();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                dressUpId = -2;
                if (!it.hasNext()) {
                    dressUpInfo = null;
                    i3 = -2;
                    break;
                } else {
                    int i4 = i3 + 1;
                    dressUpInfo = (DressUpInfo) it.next();
                    if (dressUpInfo.isPurchasedAndWear()) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
            }
            DressUpMallItemAdapter dressUpMallItemAdapter = (DressUpMallItemAdapter) this.f٤١٨٨;
            int i5 = dressUpMallItemAdapter.f٦٥٥٤;
            if (i5 != -2) {
                if (i5 != -1) {
                    List<DressUpInfo> data = dressUpMallItemAdapter.getData();
                    Intrinsics.ञड़ख़ॡ(data);
                    if (data.isEmpty() || (i = dressUpMallItemAdapter.f٦٥٥٤) < 0 || i >= data.size()) {
                        data = null;
                    }
                    DressUpInfo dressUpInfo2 = data != null ? (DressUpInfo) data.get(dressUpMallItemAdapter.f٦٥٥٤) : null;
                    if (dressUpInfo2 != null) {
                        dressUpId = dressUpInfo2.getDressUpId(dressUpMallItemAdapter.f٦٥٥٢);
                    } else {
                        dressUpId = -1;
                    }
                } else if (dressUpMallItemAdapter.f٦٥٥٠ != null) {
                    dressUpId = -1;
                }
            }
            if (dressUpInfo == null && dressUpId >= 0) {
                for (DressUpInfo dressUpInfo3 : list2) {
                    int i6 = i2 + 1;
                    if (dressUpInfo3.getDressUpId(m٦١٦٠().f١٣٣٤٠) == dressUpId) {
                        i3 = i2;
                        dressUpInfo = dressUpInfo3;
                        break;
                    }
                    i2 = i6;
                }
            }
            DressUpMallItemAdapter dressUpMallItemAdapter2 = (DressUpMallItemAdapter) this.f٤١٨٨;
            dressUpMallItemAdapter2.f٦٥٥٤ = i3;
            if (dressUpInfo != null && dressUpInfo.isPurchasedAndWear()) {
                dressUpMallItemAdapter2.f٦٥٥٠ = dressUpInfo;
            }
            m٤٠١٣(list2);
        } else {
            m٤٠١٣(list);
        }
        if (m٦١٦٠().f١٣٣٤٠ != 6 || list.size() <= 0) {
            return;
        }
        UserClientConfigure userClientConfigure = DemoCache.readUserClientConfigure();
        Iterator it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                DressUpInfo dressUpInfo4 = (DressUpInfo) it2.next();
                if (dressUpInfo4.isPurchasedAndWear()) {
                    zipUrl = dressUpInfo4.getZipUrl();
                    themeName = dressUpInfo4.getThemeName();
                    break;
                }
            } else {
                zipUrl = "";
                themeName = "";
                break;
            }
        }
        if (userClientConfigure == null) {
            userClientConfigure = new UserClientConfigure();
        } else {
            z = Intrinsics.ओथऱछ(userClientConfigure.getThemeZipUrl(), zipUrl);
        }
        if (z) {
            userClientConfigure.setThemeZipUrl(zipUrl);
            DemoCache.saveUserClientConfigure(userClientConfigure);
        }
        CoreManager.getCore(IThemeCore.class).getDressThemeSkinUrl(zipUrl, themeName);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final AbstractC٠٧٦٨ mo٦٤٦٤() {
        Context context = this.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return new NoBugGridLayoutManager(context, 2);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final void mo٦٤٨٩() {
        ((DressUpMallItemAdapter) this.f٤١٨٨).setOnItemClickListener(this);
        ((DressUpMallItemAdapter) this.f٤١٨٨).setOnItemChildClickListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m٦١٧٠(DressUpInfo dressUpInfo) {
        String string = getString(R.string.buy_mail_item, String.valueOf(dressUpInfo.getGoldPrice()), dressUpInfo.getDressUpName(m٦١٦٠().f١٣٣٤٠), dressUpInfo.getEffectiveTime());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        getDialogManager().ऍरछय(string, true, new C٣٦٣٧(2, this, dressUpInfo));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥٠
    public final BaseQuickAdapter mo٦٤٩٠() {
        return new DressUpMallItemAdapter(m٦١٦٠().f١٣٣٤٠, m٦١٦٠().f١٣٣٤١);
    }
}