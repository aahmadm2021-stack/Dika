package com.dika.mobile.ui.me.shopping.dialog;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.blankj.utilcode.util.AbstractC١٢٩٨;
import com.bumptech.glide.AbstractC١٤١٧;
import com.dika.mobile.base.fragment.AbstractC١٤٥١;
import com.dika.mobile.room.dialog.C١٦١٠;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.dika.mobile.ui.me.shopping.dialog.DressUpPreviewUserInfoDialog;
import com.dika.mobile.ui.me.shopping.fragment.DressUpMallItemFragment;
import com.dika.mobile.ui.me.user.widget.UserDialogInfoView;
import com.dika.mobile.ui.widget.WearPreviewView;
import com.opensource.svgaplayer.SVGAImageView;
import com.tencent.bugly.proguard.ङऎअइ;
import com.tongdaxing.erban.databinding.DialogUserInfoPreviewBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.base.षग़य़ख;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.relationship.RelationshipShowInfo;
import com.tongdaxing.xchat_core.bean.relationship.RelationshipUserShowInfo;
import com.tongdaxing.xchat_core.bean.room.RoomUserRoleBean;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.operators.single.ॺलऎऑ;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p٠١٨.AbstractC٢٤٤٠;
import p١٥٢.C٣١٨٩;
import p١٨٩.InterfaceC٣٣٨٧;
import p٢١١.C٣٥٠٩;
import p٣٠٢.C٤٠١٨;
import p٣٢٦.C٤١٨٣;
import p٣٢٦.C٤١٨٦;
import ढमणऎ.रझॵऋ;
import ऴञॡई.ओथऱछ;
import ॶऄॡढ.ईॽॺड;
import ॽएऐल.फ़घझओ;

@CreatePresenter(MinePresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Self / Owner View, Host / Room Owner vs Audience, Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Self / Owner View Signals: getCurrentUserId
 * Domain Role Signals: isRoomOwner, headwearUrl, headwearVggUrl
 */
public final class DressUpPreviewUserInfoDialog extends AbstractC١٤٥١<InterfaceC٣٣٨٧, MinePresenter> implements InterfaceC٣٣٨٧ {

    public static final /* synthetic */ ऴइवम[] f٦٥٥٦;

    public static final C٣٥٠٩ f٦٥٥٧;

    public long f٦٥٥٨;

    public boolean f٦٥٦٠;

    public UserInfo f٦٥٦١;

    public DressUpMallItemFragment f٦٥٦٣;

    public DressUpInfo f٦٥٦٤;

    public final ङऎअइ f٦٥٥٩ = new ङऎअइ(new C٤٠١٨(this, 12));

    public final boolean f٦٥٦٢ = true;

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(DressUpPreviewUserInfoDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogUserInfoPreviewBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٦٥٥٦ = new ऴइवम[]{propertyReference1Impl};
        f٦٥٥٧ = new C٣٥٠٩();
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void onDestroyView() {
        m٦١٤٧().ivNobleFrameBg.setImageDrawable(null);
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (UIUtils.isValidContext(getContext()) && userInfo != null) {
            if (this.f٦٥٥٨ != userInfo.getUid()) {
                userInfo = null;
            }
            if (userInfo != null) {
                m٦١٤٨(userInfo);
                this.f٦٥٦١ = userInfo;
                UserInfo userInfo2 = userInfo.isGuildManager() ? userInfo : null;
                ओथऱछ r5 = ((षग़य़ख) this).ॿशऔठ;
                if (userInfo2 != null) {
                    ((MinePresenter) r5.ओथऱछ()).m٦٠٧٢(this.f٦٥٥٨);
                } else {
                    ((MinePresenter) r5.ओथऱछ()).m٦٠٨٣(this.f٦٥٥٨);
                }
            }
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠١() {
        UserInfo userInfoRequestUserInfo = ((MinePresenter) ((षग़य़ख) this).ॿशऔठ.ओथऱछ()).requestUserInfo(this.f٦٥٥٨, true);
        if (userInfoRequestUserInfo != null) {
            m٦١٤٨(userInfoRequestUserInfo);
            if (!this.f٦٥٦٠) {
                this.f٦٥٦٠ = true;
                ॺलऎऑ r2 = new ॺलऎऑ(new ॺलऎऑ(new ॺलऎऑ(new ॺलऎऑ(new ॺलऎऑ(फ़घझओ.ओथऱछ(Boolean.TRUE), new ईॽॺड(new C٤١٨٣(this, 6), 8), 0), new ईॽॺड(new C٤١٨٣(this, 0), 9), 0), new ईॽॺड(new C٤١٨٣(this, 1), 10), 0), new ईॽॺड(new C٤١٨٣(this, 2), 11), 0), new ईॽॺड(new C٤١٨٣(this, 3), 12), 0);
                ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new ईॽॺड(new C٤١٨٦(0), 13), new ईॽॺड(new C٣١٨٩(29), 7));
                r2.ञड़ख़ॡ(consumerSingleObserver);
                addDisposable(consumerSingleObserver);
            }
        } else {
            userInfoRequestUserInfo = null;
        }
        this.f٦٥٦١ = userInfoRequestUserInfo;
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
    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠٠٩٢(RoomUserRoleBean roomUserRoleBean) {
        if (UIUtils.isValidContext(getContext()) && roomUserRoleBean != null) {
            m٦١٤٧().vInfo.setUserRoomRole(AvRoomDataManager.get().isAudioRoom() && roomUserRoleBean.isRoomAdmin());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DialogUserInfoPreviewBinding m٦١٤٧() {
        return this.f٦٥٥٩.ॿऋओह(this, f٦٥٥٦[0]);
    }

    public final void m٦١٤٨(UserInfo userInfo) {
        m٦١٤٧().ivAvatar.setupWearPreviewView(userInfo);
        m٦١٤٧().vInfo.setupUserInfo(userInfo);
        DressUpInfo dressUpInfo = this.f٦٥٦٤;
        if (dressUpInfo == null) {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(m٦١٤٧().ivNobleFrameBg, 0);
            AbstractC١٢٩٨.m٣٥٣٨(new रझॵऋ(this, 17));
            return;
        }
        com.tongdaxing.erban.libcommon.glide.रझॵऋ.फ़घझओ(m٦١٤٧().ivNobleFrameBg, dressUpInfo.getBackgroundPicUrl(), AbstractC٢٤٤٠.m٨٣٣١(this.f٤١٩٣));
        String strDESAndBase64DecryptByCar = DESUtils.DESAndBase64DecryptByCar(dressUpInfo.getVggUrl());
        String picUrl = dressUpInfo.getPicUrl();
        if (picUrl == null || picUrl.length() == 0) {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(m٦١٤٧().ivFrame, 0);
        } else {
            com.tongdaxing.erban.libcommon.glide.रझॵऋ.थछबॼ(m٦١٤٧().ivFrame, picUrl);
        }
        if (strDESAndBase64DecryptByCar == null || strDESAndBase64DecryptByCar.length() == 0) {
            AbstractC١٢٩٨.m٣٥٣٨(new रझॵऋ(this, 17));
        } else {
            SVGAImageView.ईॽॺड(m٦١٤٧().ivNobleFrame, strDESAndBase64DecryptByCar, (com.opensource.svgaplayer.ॺलऎऑ) null, new C٤١٨٣(this, 4), new C٤١٨٣(this, 5), 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٠٩(List list) {
        Intrinsics.checkNotNullParameter(list, "datas");
        if (UIUtils.isValidContext(getContext())) {
            m٦١٤٧().vInfo.setWearMedals(list);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.fv;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٣(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f٦٥٥٨ = ((MinePresenter) ((षग़य़ख) this).ॿशऔठ.ओथऱछ()).getCurrentUserId();
        UserDialogInfoView userDialogInfoView = m٦١٤٧().vInfo;
        long j = this.f٦٥٥٨;
        boolean z = this.f٦٥٦٢;
        userDialogInfoView.f٦٧٨٥ = z;
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ओठउख(userDialogInfoView.f٦٧٨٨.groupNumber, z || AvRoomDataManager.get().isRoomOwner(j));
        DressUpInfo dressUpInfo = this.f٦٥٦٤;
        if (dressUpInfo != null) {
            m٦١٤٧().btnBuy.setText(getString((dressUpInfo.isPurchased() || dressUpInfo.isPurchasedAndWear()) ? R.string.txt_renewal_fee : R.string.buy_for_myself));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١١٦(long j) {
        if (UIUtils.isValidContext(getContext())) {
            नखऴॴ.ॿशऔठ(j, new C١٦١٠(this, j, 1));
        }
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١١٨(RelationshipShowInfo relationshipShowInfo) {
        if (relationshipShowInfo == null) {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٦١٤٧().gShowRelationship);
            return;
        }
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٦١٤٧().gShowRelationship);
        RelationshipUserShowInfo recDto = relationshipShowInfo.getRecDto();
        if (recDto != null) {
            WearPreviewView wearPreviewView = m٦١٤٧().ivAvatarR;
            String avatar = recDto.getAvatar();
            String headwearUrl = recDto.getHeadwearUrl();
            String headwearVggUrl = recDto.getHeadwearVggUrl();
            recDto.getGender();
            wearPreviewView.m٦٥٥٧(avatar, headwearUrl, headwearVggUrl, recDto.getHeadwearCustomize());
        }
        m٦١٤٧().icRelationship.setImageResource(AbstractC١٤١٧.m٣٨٦٧(relationshipShowInfo.getBindType()));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٥(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "arguments");
        DressUpInfo parcelable = bundle.getParcelable("data");
        this.f٦٥٦٤ = parcelable;
        if (parcelable == null) {
            dismiss();
            Unit unit = Unit.ओथऱछ;
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٧() {
        final int i = 0;
        m٦١٤٧().viewBlankClose.setOnClickListener(new View.OnClickListener(this) { // from class: ॺसधऎ.इॡॵग

            public final /* synthetic */ DressUpPreviewUserInfoDialog f١٤٤٠٥;

            {
                this.f١٤٤٠٥ = this;
            }

            public final void onClick(View view) {
                DressUpInfo dressUpInfo;
                DressUpPreviewUserInfoDialog dressUpPreviewUserInfoDialog = this.f١٤٤٠٥;
                switch (i) {
                    case 0:
                        C٣٥٠٩ r0 = DressUpPreviewUserInfoDialog.f٦٥٥٧;
                        dressUpPreviewUserInfoDialog.dismiss();
                        break;
                    case 1:
                        C٣٥٠٩ r1 = DressUpPreviewUserInfoDialog.f٦٥٥٧;
                        dressUpPreviewUserInfoDialog.dismiss();
                        break;
                    case 2:
                        C٣٥٠٩ r2 = DressUpPreviewUserInfoDialog.f٦٥٥٧;
                        dressUpPreviewUserInfoDialog.dismiss();
                        break;
                    default:
                        DressUpMallItemFragment dressUpMallItemFragment = dressUpPreviewUserInfoDialog.f٦٥٦٣;
                        if (dressUpMallItemFragment != null && (dressUpInfo = dressUpPreviewUserInfoDialog.f٦٥٦٤) != null) {
                            dressUpMallItemFragment.m٦١٧٠(dressUpInfo);
                        }
                        dressUpPreviewUserInfoDialog.dismiss();
                        break;
                }
            }
        });
        final int i2 = 1;
        m٦١٤٧().viewClose.setOnClickListener(new View.OnClickListener(this) { // from class: ॺसधऎ.इॡॵग

            public final /* synthetic */ DressUpPreviewUserInfoDialog f١٤٤٠٥;

            {
                this.f١٤٤٠٥ = this;
            }

            public final void onClick(View view) {
                DressUpInfo dressUpInfo;
                DressUpPreviewUserInfoDialog dressUpPreviewUserInfoDialog = this.f١٤٤٠٥;
                switch (i2) {
                    case 0:
                        C٣٥٠٩ r0 = DressUpPreviewUserInfoDialog.f٦٥٥٧;
                        dressUpPreviewUserInfoDialog.dismiss();
                        break;
                    case 1:
                        C٣٥٠٩ r1 = DressUpPreviewUserInfoDialog.f٦٥٥٧;
                        dressUpPreviewUserInfoDialog.dismiss();
                        break;
                    case 2:
                        C٣٥٠٩ r2 = DressUpPreviewUserInfoDialog.f٦٥٥٧;
                        dressUpPreviewUserInfoDialog.dismiss();
                        break;
                    default:
                        DressUpMallItemFragment dressUpMallItemFragment = dressUpPreviewUserInfoDialog.f٦٥٦٣;
                        if (dressUpMallItemFragment != null && (dressUpInfo = dressUpPreviewUserInfoDialog.f٦٥٦٤) != null) {
                            dressUpMallItemFragment.m٦١٧٠(dressUpInfo);
                        }
                        dressUpPreviewUserInfoDialog.dismiss();
                        break;
                }
            }
        });
        final int i3 = 2;
        m٦١٤٧().btnCancel.setOnClickListener(new View.OnClickListener(this) { // from class: ॺसधऎ.इॡॵग

            public final /* synthetic */ DressUpPreviewUserInfoDialog f١٤٤٠٥;

            {
                this.f١٤٤٠٥ = this;
            }

            public final void onClick(View view) {
                DressUpInfo dressUpInfo;
                DressUpPreviewUserInfoDialog dressUpPreviewUserInfoDialog = this.f١٤٤٠٥;
                switch (i3) {
                    case 0:
                        C٣٥٠٩ r0 = DressUpPreviewUserInfoDialog.f٦٥٥٧;
                        dressUpPreviewUserInfoDialog.dismiss();
                        break;
                    case 1:
                        C٣٥٠٩ r1 = DressUpPreviewUserInfoDialog.f٦٥٥٧;
                        dressUpPreviewUserInfoDialog.dismiss();
                        break;
                    case 2:
                        C٣٥٠٩ r2 = DressUpPreviewUserInfoDialog.f٦٥٥٧;
                        dressUpPreviewUserInfoDialog.dismiss();
                        break;
                    default:
                        DressUpMallItemFragment dressUpMallItemFragment = dressUpPreviewUserInfoDialog.f٦٥٦٣;
                        if (dressUpMallItemFragment != null && (dressUpInfo = dressUpPreviewUserInfoDialog.f٦٥٦٤) != null) {
                            dressUpMallItemFragment.m٦١٧٠(dressUpInfo);
                        }
                        dressUpPreviewUserInfoDialog.dismiss();
                        break;
                }
            }
        });
        final int i4 = 3;
        m٦١٤٧().btnBuy.setOnClickListener(new View.OnClickListener(this) { // from class: ॺसधऎ.इॡॵग

            public final /* synthetic */ DressUpPreviewUserInfoDialog f١٤٤٠٥;

            {
                this.f١٤٤٠٥ = this;
            }

            public final void onClick(View view) {
                DressUpInfo dressUpInfo;
                DressUpPreviewUserInfoDialog dressUpPreviewUserInfoDialog = this.f١٤٤٠٥;
                switch (i4) {
                    case 0:
                        C٣٥٠٩ r0 = DressUpPreviewUserInfoDialog.f٦٥٥٧;
                        dressUpPreviewUserInfoDialog.dismiss();
                        break;
                    case 1:
                        C٣٥٠٩ r1 = DressUpPreviewUserInfoDialog.f٦٥٥٧;
                        dressUpPreviewUserInfoDialog.dismiss();
                        break;
                    case 2:
                        C٣٥٠٩ r2 = DressUpPreviewUserInfoDialog.f٦٥٥٧;
                        dressUpPreviewUserInfoDialog.dismiss();
                        break;
                    default:
                        DressUpMallItemFragment dressUpMallItemFragment = dressUpPreviewUserInfoDialog.f٦٥٦٣;
                        if (dressUpMallItemFragment != null && (dressUpInfo = dressUpPreviewUserInfoDialog.f٦٥٦٤) != null) {
                            dressUpMallItemFragment.m٦١٧٠(dressUpInfo);
                        }
                        dressUpPreviewUserInfoDialog.dismiss();
                        break;
                }
            }
        });
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final boolean mo٦١٥٦() {
        return true;
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٢٢(List list) {
        m٦١٤٧().vInfo.setHonorList(list);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦١٥٨() {
        return 80;
    }
}