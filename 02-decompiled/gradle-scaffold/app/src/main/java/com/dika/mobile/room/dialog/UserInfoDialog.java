package com.dika.mobile.room.dialog;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.room.C٠٩٤٨;
import androidx.work.impl.constraints.C١٠٢٤;
import com.blankj.utilcode.util.AbstractC١٢٩٨;
import com.blankj.utilcode.util.C١٣٠٧;
import com.bumptech.glide.AbstractC١٤١٧;
import com.dika.mobile.base.fragment.AbstractC١٤٥١;
import com.dika.mobile.ui.me.presenter.MinePresenter;
import com.dika.mobile.ui.me.user.widget.UserDialogInfoView;
import com.dika.mobile.ui.widget.WearPreviewView;
import com.opensource.svgaplayer.SVGAImageView;
import com.tencent.bugly.proguard.ङऎअइ;
import com.tongdaxing.erban.databinding.DialogUserInfoBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.relationship.RelationshipShowInfo;
import com.tongdaxing.xchat_core.bean.relationship.RelationshipUserShowInfo;
import com.tongdaxing.xchat_core.bean.room.RoomUserRoleBean;
import com.tongdaxing.xchat_core.bean.user.LaborInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.bean.user.VipDetailInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.praise.IPraiseClient;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import com.tongdaxing.xchat_framework.util.util.VipResUtil;
import com.turingfd.sdk.pri_mini.नखऴॴ;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import p٠١٨.AbstractC٢٤٤٠;
import p١٨٩.InterfaceC٣٣٨٧;
import p٢٤٢.C٣٦٨٥;
import ॽएऐल.फ़घझओ;

@CreatePresenter(MinePresenter.class)
@Metadata
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Host / Room Owner vs Audience, Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Domain Role Signals: isRoomOwner, headwearUrl, headwearVggUrl
 */
public final class UserInfoDialog extends AbstractC١٤٥١<InterfaceC٣٣٨٧, MinePresenter> implements InterfaceC٣٣٨٧ {

    public static final /* synthetic */ kotlin.reflect.ऴइवम[] f٥٦٥١;

    public static final C٣٦٨٥ f٥٦٥٢;

    public UserInfo f٥٦٥٣;

    public long f٥٦٥٤;

    public boolean f٥٦٥٦;

    public boolean f٥٦٥٧;

    public long f٥٦٥٩;

    public boolean f٥٦٦٠;

    public boolean f٥٦٦١;

    public boolean f٥٦٦٢;

    public RelationshipShowInfo f٥٦٦٣;

    public final ङऎअइ f٥٦٥٥ = new ङऎअइ(new C١٠٢٤(this, 5));

    public final com.tongdaxing.erban.libcommon.ext.थछबॼ f٥٦٥٨ = new com.tongdaxing.erban.libcommon.ext.थछबॼ();

    static {
        kotlin.reflect.ऴइवम propertyReference1Impl = new PropertyReference1Impl(UserInfoDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogUserInfoBinding;", 0);
        kotlin.jvm.internal.दॾउऑ r2 = kotlin.jvm.internal.छऎएध.ओथऱछ;
        r2.getClass();
        kotlin.reflect.ऴइवम mutablePropertyReference1Impl = new MutablePropertyReference1Impl(UserInfoDialog.class, "_delegate", "get_delegate()Lcom/dika/mobile/room/dialog/UserInfoDialogDelegate;", 0);
        r2.getClass();
        f٥٦٥١ = new kotlin.reflect.ऴइवम[]{propertyReference1Impl, mutablePropertyReference1Impl};
        f٥٦٥٢ = new C٣٦٨٥();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CoreEvent(coreClientClass = IPraiseClient.class)
    public final void onCanceledPraise(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "uid");
        if (UIUtils.isValidContext(getContext())) {
            this.f٥٦٥٧ = false;
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٣٤٧().ivAttention);
            long j = this.f٥٦٥٤;
            if (j > 0) {
                this.f٥٦٥٤ = j - 1;
            }
            m٥٣٤٧().vInfo.setFansNum(this.f٥٦٥٤);
            C١٣٠٧.m٣٥٤٠(1, getResources().getString(R.string.cancel_attention_success));
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void onDestroyView() {
        m٥٣٤٧().ivNobleFrameBg.setImageDrawable(null);
        m٥٣٤٧().ivNobleFrameVipBg.setImageDrawable((Drawable) null);
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void onGetLaborInfoSuccess(LaborInfo laborInfo) {
        if (UIUtils.isValidContext(getContext())) {
            m٥٣٤٧().vInfo.setLaborInfo(laborInfo);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CoreEvent(coreClientClass = IPraiseClient.class)
    public final void onIsLiked(boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, "uid");
        if (UIUtils.isValidContext(getContext())) {
            this.f٥٦٥٧ = z;
            if (z) {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٣٤٧().ivAttention);
            } else {
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٣٤٧().ivAttention);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CoreEvent(coreClientClass = IPraiseClient.class)
    public final void onPraise(String str) {
        Intrinsics.checkNotNullParameter(str, "likedUid");
        if (UIUtils.isValidContext(getContext())) {
            this.f٥٦٥٧ = true;
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٣٤٧().ivAttention);
            this.f٥٦٥٤++;
            m٥٣٤٧().vInfo.setFansNum(this.f٥٦٥٤);
            C١٣٠٧.m٣٥٤٠(1, getResources().getString(R.string.attention_success_tip));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (UIUtils.isValidContext(getContext()) && userInfo != null) {
            if (this.f٥٦٥٩ != userInfo.getUid()) {
                userInfo = null;
            }
            if (userInfo != null) {
                this.f٥٦٥٣ = userInfo;
                m٥٣٤٦();
                m٥٣٤٤(userInfo, true);
                UserInfo userInfo2 = this.f٥٦٥٣;
                ऴञॡई.ओथऱछ r0 = ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ;
                if (userInfo2 != null) {
                    if ((userInfo2.isGuildManager() ? userInfo2 : null) != null) {
                        ((MinePresenter) r0.ओथऱछ()).m٦٠٧٢(this.f٥٦٥٩);
                        return;
                    }
                }
                ((MinePresenter) r0.ओथऱछ()).m٦٠٨٣(this.f٥٦٥٩);
            }
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠١() {
        UserInfo userInfoRequestUserInfo = ((MinePresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).requestUserInfo(this.f٥٦٥٩, true);
        if (userInfoRequestUserInfo != null) {
            m٥٣٤٤(userInfoRequestUserInfo, false);
            m٥٣٤٦();
        } else {
            userInfoRequestUserInfo = null;
        }
        this.f٥٦٥٣ = userInfoRequestUserInfo;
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
            m٥٣٤٧().vInfo.setUserRoomRole(AvRoomDataManager.get().isAudioRoom() && roomUserRoleBean.isRoomAdmin());
        }
    }

    public final void m٥٣٤٣() {
        AbstractC١٢٩٨.m٣٥٣٨(new Runnable() { // from class: com.dika.mobile.room.dialog.ङछॿश
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.fragment.app.Fragment, androidx.fragment.app.ऴइवम, com.dika.mobile.room.dialog.UserInfoDialog] */
            public final void run() {
                C٣٦٨٥ r0 = UserInfoDialog.f٥٦٥٢;
                ?? r1 = this.f٥٨١٨;
                if (!UIUtils.isValidContext(r1.getContext()) || r1.getDialog() == null || !r1.getDialog().isShowing() || r1.isRemoving()) {
                    return;
                }
                SVGAExtKt.release$default(r1.m٥٣٤٧().ivNobleFrame, false, 1, (Object) null);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:66:0x013d  */
    /* JADX WARN: Code duplicated, block: B:80:0x016e  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b4  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void m٥٣٤٤(UserInfo userInfo, boolean z) {
        Object obj;
        Object obj2;
        String str;
        final int i = 1;
        int i2 = 2;
        m٥٣٤٧().ivAvatar.setupWearPreviewView(userInfo);
        m٥٣٤٧().vInfo.setupUserInfo(userInfo);
        final int i3 = 0;
        if (z) {
            if (userInfo.hasInfoCard()) {
                String infoCardBackgroundPicUrl = userInfo.getInfoCardBackgroundPicUrl();
                final String infoCardUrl = userInfo.getInfoCardUrl();
                String infoCardVggUrl = userInfo.getInfoCardVggUrl();
                com.tongdaxing.erban.libcommon.glide.रझॵऋ.छऎएध(m٥٣٤٧().ivNobleFrameVipBg, 0);
                int i4 = AbstractC٢٤٤٠.m٨٣٣١(this.f٤١٩٣);
                if (infoCardBackgroundPicUrl == null || infoCardBackgroundPicUrl.length() == 0) {
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(m٥٣٤٧().ivNobleFrameBg, 0);
                } else {
                    com.tongdaxing.erban.libcommon.glide.रझॵऋ.फ़घझओ(m٥٣٤٧().ivNobleFrameBg, infoCardBackgroundPicUrl, i4);
                }
                if (infoCardVggUrl == null) {
                    m٥٣٤٣();
                    if (infoCardUrl == null) {
                        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(m٥٣٤٧().ivFrame, 0);
                        Unit unit = Unit.ओथऱछ;
                    } else {
                        if (infoCardUrl.length() > 0) {
                            str = infoCardUrl;
                        } else {
                            str = null;
                        }
                        if (str != null || com.tongdaxing.erban.libcommon.glide.रझॵऋ.थछबॼ(m٥٣٤٧().ivFrame, infoCardUrl) == null) {
                            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(m٥٣٤٧().ivFrame, 0);
                            Unit unit2 = Unit.ओथऱछ;
                        }
                    }
                } else {
                    if (infoCardVggUrl.length() <= 0) {
                        infoCardVggUrl = null;
                    }
                    if (infoCardVggUrl != null) {
                        String strDESAndBase64DecryptByCar = DESUtils.DESAndBase64DecryptByCar(infoCardVggUrl);
                        if (strDESAndBase64DecryptByCar == null || strDESAndBase64DecryptByCar.length() == 0) {
                            m٥٣٤٣();
                            if (infoCardUrl == null) {
                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(m٥٣٤٧().ivFrame, 0);
                                Unit unit3 = Unit.ओथऱछ;
                            } else {
                                if ((infoCardUrl.length() > 0 ? infoCardUrl : null) == null || com.tongdaxing.erban.libcommon.glide.रझॵऋ.थछबॼ(m٥٣٤٧().ivFrame, infoCardUrl) == null) {
                                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(m٥٣٤٧().ivFrame, 0);
                                    Unit unit4 = Unit.ओथऱछ;
                                }
                            }
                        } else {
                            SVGAImageView.ईॽॺड(m٥٣٤٧().ivNobleFrame, strDESAndBase64DecryptByCar, (com.opensource.svgaplayer.ॺलऎऑ) null, new Function1(this) { // from class: com.dika.mobile.room.dialog.थछबॼ

                                public final /* synthetic */ UserInfoDialog f٥٨٣٣;

                                {
                                    this.f٥٨٣٣ = this;
                                }

                                /* JADX WARN: Code duplicated, block: B:11:0x002c  */
                                /* JADX WARN: Code duplicated, block: B:21:0x0055  */
                                public final Object invoke(Object obj3) {
                                    String str2 = infoCardUrl;
                                    UserInfoDialog userInfoDialog = this.f٥٨٣٣;
                                    SVGAImageView sVGAImageView = (SVGAImageView) obj3;
                                    switch (i3) {
                                        case 0:
                                            C٣٦٨٥ r5 = UserInfoDialog.f٥٦٥٢;
                                            Intrinsics.checkNotNullParameter(sVGAImageView, "it");
                                            userInfoDialog.m٥٣٤٣();
                                            if (str2 == null) {
                                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(userInfoDialog.m٥٣٤٧().ivFrame, 0);
                                            } else {
                                                if ((str2.length() > 0 ? str2 : null) != null) {
                                                    com.tongdaxing.erban.libcommon.glide.रझॵऋ.थछबॼ(userInfoDialog.m٥٣٤٧().ivFrame, str2);
                                                } else {
                                                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(userInfoDialog.m٥٣٤٧().ivFrame, 0);
                                                }
                                            }
                                            break;
                                        default:
                                            C٣٦٨٥ r6 = UserInfoDialog.f٥٦٥٢;
                                            Intrinsics.checkNotNullParameter(sVGAImageView, "it");
                                            userInfoDialog.m٥٣٤٣();
                                            if (str2 == null) {
                                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(userInfoDialog.m٥٣٤٧().ivFrame, 0);
                                            } else {
                                                String str3 = str2.length() > 0 ? str2 : null;
                                                if (str3 != null) {
                                                    com.tongdaxing.erban.libcommon.glide.रझॵऋ.थछबॼ(userInfoDialog.m٥٣٤٧().ivFrame, str3);
                                                } else {
                                                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(userInfoDialog.m٥٣٤٧().ivFrame, 0);
                                                }
                                            }
                                            break;
                                    }
                                    return Unit.ओथऱछ;
                                }
                            }, new C١٦٠١(this, i2), 2);
                        }
                    } else {
                        m٥٣٤٣();
                        if (infoCardUrl == null) {
                            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(m٥٣٤٧().ivFrame, 0);
                            Unit unit5 = Unit.ओथऱछ;
                        } else {
                            if (infoCardUrl.length() > 0) {
                                str = infoCardUrl;
                            } else {
                                str = null;
                            }
                            if (str != null) {
                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(m٥٣٤٧().ivFrame, 0);
                                Unit unit6 = Unit.ओथऱछ;
                            } else {
                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(m٥٣٤٧().ivFrame, 0);
                                Unit unit7 = Unit.ओथऱछ;
                            }
                        }
                    }
                }
            } else {
                VipDetailInfo vip = userInfo.getVip();
                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(m٥٣٤٧().ivNobleFrameBg, 0);
                if (vip != null) {
                    int vipNobleFrameBackgroundResources = VipResUtil.getVipNobleFrameBackgroundResources(vip.getVipGrade());
                    String resourceOnlinePathById = vipNobleFrameBackgroundResources > 0 ? AppGlobalVariable.INSTANCE.getResourceOnlinePathById(vipNobleFrameBackgroundResources) : "";
                    int vipNobleFrameResource = VipResUtil.getVipNobleFrameResource(vip.getVipGrade());
                    String resourceOnlinePathById2 = vipNobleFrameResource > 0 ? AppGlobalVariable.INSTANCE.getResourceOnlinePathById(vipNobleFrameResource) : "";
                    int vipNobleFramePicResource = VipResUtil.getVipNobleFramePicResource(vip.getVipGrade());
                    final String resourceOnlinePathById3 = vipNobleFramePicResource > 0 ? AppGlobalVariable.INSTANCE.getResourceOnlinePathById(vipNobleFramePicResource) : "";
                    if (resourceOnlinePathById == null) {
                        com.tongdaxing.erban.libcommon.glide.रझॵऋ.छऎएध(m٥٣٤٧().ivNobleFrameVipBg, 0);
                    } else {
                        if (resourceOnlinePathById.length() <= 0) {
                            resourceOnlinePathById = null;
                        }
                        if (resourceOnlinePathById == null || com.tongdaxing.erban.libcommon.glide.रझॵऋ.थछबॼ(m٥٣٤٧().ivNobleFrameVipBg, resourceOnlinePathById) == null) {
                            com.tongdaxing.erban.libcommon.glide.रझॵऋ.छऎएध(m٥٣٤٧().ivNobleFrameVipBg, 0);
                        }
                    }
                    if (resourceOnlinePathById2 == null || resourceOnlinePathById2.length() == 0) {
                        m٥٣٤٣();
                        if (resourceOnlinePathById3 == null) {
                            obj2 = obj;
                            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(m٥٣٤٧().ivFrame, 0);
                            obj2 = Unit.ओथऱछ;
                        } else {
                            if (resourceOnlinePathById3.length() <= 0) {
                                resourceOnlinePathById3 = null;
                            }
                            if (resourceOnlinePathById3 == null || (obj = com.tongdaxing.erban.libcommon.glide.रझॵऋ.थछबॼ(m٥٣٤٧().ivFrame, resourceOnlinePathById3)) == null) {
                                obj2 = obj;
                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(m٥٣٤٧().ivFrame, 0);
                                obj2 = Unit.ओथऱछ;
                            }
                        }
                    } else {
                        SVGAImageView sVGAImageView = m٥٣٤٧().ivNobleFrame;
                        if (resourceOnlinePathById3 == null) {
                            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(m٥٣٤٧().ivFrame, 0);
                            Unit unit8 = Unit.ओथऱछ;
                        } else {
                            String str2 = resourceOnlinePathById3.length() > 0 ? resourceOnlinePathById3 : null;
                            if (str2 == null || com.tongdaxing.erban.libcommon.glide.रझॵऋ.थछबॼ(m٥٣٤٧().ivFrame, str2) == null) {
                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(m٥٣٤٧().ivFrame, 0);
                                Unit unit9 = Unit.ओथऱछ;
                            }
                        }
                        SVGAImageView.ईॽॺड(sVGAImageView, resourceOnlinePathById2, (com.opensource.svgaplayer.ॺलऎऑ) null, new Function1(this) { // from class: com.dika.mobile.room.dialog.थछबॼ

                            public final /* synthetic */ UserInfoDialog f٥٨٣٣;

                            {
                                this.f٥٨٣٣ = this;
                            }

                            /* JADX WARN: Code duplicated, block: B:11:0x002c  */
                            /* JADX WARN: Code duplicated, block: B:21:0x0055  */
                            public final Object invoke(Object obj3) {
                                String str3 = resourceOnlinePathById3;
                                UserInfoDialog userInfoDialog = this.f٥٨٣٣;
                                SVGAImageView sVGAImageView2 = (SVGAImageView) obj3;
                                switch (i) {
                                    case 0:
                                        C٣٦٨٥ r5 = UserInfoDialog.f٥٦٥٢;
                                        Intrinsics.checkNotNullParameter(sVGAImageView2, "it");
                                        userInfoDialog.m٥٣٤٣();
                                        if (str3 == null) {
                                            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(userInfoDialog.m٥٣٤٧().ivFrame, 0);
                                        } else {
                                            if ((str3.length() > 0 ? str3 : null) != null) {
                                                com.tongdaxing.erban.libcommon.glide.रझॵऋ.थछबॼ(userInfoDialog.m٥٣٤٧().ivFrame, str3);
                                            } else {
                                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(userInfoDialog.m٥٣٤٧().ivFrame, 0);
                                            }
                                        }
                                        break;
                                    default:
                                        C٣٦٨٥ r6 = UserInfoDialog.f٥٦٥٢;
                                        Intrinsics.checkNotNullParameter(sVGAImageView2, "it");
                                        userInfoDialog.m٥٣٤٣();
                                        if (str3 == null) {
                                            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(userInfoDialog.m٥٣٤٧().ivFrame, 0);
                                        } else {
                                            String str4 = str3.length() > 0 ? str3 : null;
                                            if (str4 != null) {
                                                com.tongdaxing.erban.libcommon.glide.रझॵऋ.थछबॼ(userInfoDialog.m٥٣٤٧().ivFrame, str4);
                                            } else {
                                                com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(userInfoDialog.m٥٣٤٧().ivFrame, 0);
                                            }
                                        }
                                        break;
                                }
                                return Unit.ओथऱछ;
                            }
                        }, new C١٦٠١(this, 10), 2);
                        obj2 = sVGAImageView;
                    }
                    if (obj2 == null) {
                        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(m٥٣٤٧().ivFrame, 0);
                        m٥٣٤٣();
                        Unit unit10 = Unit.ओथऱछ;
                    }
                } else {
                    com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.रझॵऋ(m٥٣٤٧().ivFrame, 0);
                    m٥٣٤٣();
                    Unit unit11 = Unit.ओथऱछ;
                }
            }
        }
        if (userInfo.isBlock()) {
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.gz);
            com.tongdaxing.erban.libcommon.glide.रझॵऋ.ओठउख(m٥٣٤٧().icBan, AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_ban), dimensionPixelOffset, dimensionPixelOffset);
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٣٤٧().icBan);
            Paint paint = new Paint();
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            m٥٣٤٧().dtBackground.setLayerType(2, paint);
            m٥٣٤٧().ivNobleFrameBg.setLayerType(2, paint);
            m٥٣٤٧().ivNobleFrameVipBg.setLayerType(2, paint);
            m٥٣٤٧().ivFrame.setLayerType(2, paint);
            m٥٣٤٧().ivNobleFrame.setLayerType(2, paint);
            m٥٣٤٧().ivAvatar.setLayerType(2, paint);
            m٥٣٤٧().ivOperate.setLayerType(2, paint);
            m٥٣٤٧().vInfo.setLayerType(2, paint);
            m٥٣٤٧().ivAttention.setLayerType(0, (Paint) null);
            m٥٣٤٧().ivAtUser.setLayerType(2, paint);
            m٥٣٤٧().ivUserHome.setLayerType(2, paint);
            m٥٣٤٧().ivSendGift.setLayerType(2, paint);
        } else {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٣٤٧().icBan);
            m٥٣٤٧().dtBackground.setLayerType(0, (Paint) null);
            m٥٣٤٧().ivNobleFrameBg.setLayerType(0, (Paint) null);
            m٥٣٤٧().ivNobleFrameVipBg.setLayerType(0, (Paint) null);
            m٥٣٤٧().ivFrame.setLayerType(0, (Paint) null);
            m٥٣٤٧().ivNobleFrame.setLayerType(0, (Paint) null);
            m٥٣٤٧().ivAvatar.setLayerType(0, (Paint) null);
            m٥٣٤٧().ivOperate.setLayerType(0, (Paint) null);
            m٥٣٤٧().vInfo.setLayerType(0, (Paint) null);
            m٥٣٤٧().ivAttention.setLayerType(0, (Paint) null);
            m٥٣٤٧().ivAtUser.setLayerType(0, (Paint) null);
            m٥٣٤٧().ivUserHome.setLayerType(0, (Paint) null);
            m٥٣٤٧().ivSendGift.setLayerType(0, (Paint) null);
        }
        if (this.f٥٦٦٠) {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٣٤٧().btnCall);
            return;
        }
        if (!userInfo.isShowCallButton()) {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٣٤٧().btnCall);
            return;
        }
        if (!this.f٥٦٥٦) {
            this.f٥٦٥٦ = true;
            FirebaseStatisticManager.onFirebaseEvent("show_video_call_btn_2");
        }
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٣٤٧().btnCall);
        m٥٣٤٧().tvCallPrice.setText(StringUtils.transformToK(userInfo.getCallPrice(), 1));
    }

    public final InterfaceC١٦٠٠ m٥٣٤٥() {
        return (InterfaceC١٦٠٠) this.f٥٦٥٨.ओथऱछ(this, f٥٦٥١[1]);
    }

    public final void m٥٣٤٦() {
        if (this.f٥٦٦٢) {
            return;
        }
        this.f٥٦٦٢ = true;
        io.reactivex.internal.operators.single.ॺलऎऑ r1 = new io.reactivex.internal.operators.single.ॺलऎऑ(new io.reactivex.internal.operators.single.ॺलऎऑ(new io.reactivex.internal.operators.single.ॺलऎऑ(new io.reactivex.internal.operators.single.ॺलऎऑ(new io.reactivex.internal.operators.single.ॺलऎऑ(new io.reactivex.internal.operators.single.ॺलऎऑ(फ़घझओ.ओथऱछ(Boolean.TRUE), new C١٥٩٤(new C١٦٠١(this, 3), 4), 0), new C١٥٩٤(new C١٥٩٦(this.f٥٦٦٠, this), 5), 0), new C١٥٩٤(new C١٦٠١(this, 6), 6), 0), new C١٥٩٤(new C١٦٠١(this, 7), 7), 0), new C١٥٩٤(new C١٦٠١(this, 8), 8), 0), new C١٥٩٤(new C١٦٠١(this, 4), 1), 0);
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new C١٥٩٤(new C٠٩٤٨(25), 2), new C١٥٩٤(new C٠٩٤٨(26), 3));
        r1.ञड़ख़ॡ(consumerSingleObserver);
        addDisposable(consumerSingleObserver);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DialogUserInfoBinding m٥٣٤٧() {
        return this.f٥٦٥٥.ॿऋओह(this, f٥٦٥١[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٠٩(List list) {
        Intrinsics.checkNotNullParameter(list, "datas");
        if (UIUtils.isValidContext(getContext())) {
            m٥٣٤٧().vInfo.setWearMedals(list);
        }
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦٣٠٢() {
        return R.layout.fu;
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٣(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        UserDialogInfoView userDialogInfoView = m٥٣٤٧().vInfo;
        long j = this.f٥٦٥٩;
        boolean z = this.f٥٦٦٠;
        userDialogInfoView.f٦٧٨٥ = z;
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ओठउख(userDialogInfoView.f٦٧٨٨.groupNumber, z || AvRoomDataManager.get().isRoomOwner(j));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ओठउख(m٥٣٤٧().ivOperate, !this.f٥٦٦٠);
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ओठउख(m٥٣٤٧().ivAttention, !this.f٥٦٦٠);
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ओठउख(m٥٣٤٧().ivAtUser, !this.f٥٦٦٠);
        if (this.f٥٦٦٠) {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ओठउख(m٥٣٤٧().btnCall, false);
        }
        if (this.f٥٦٦١) {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٣٤٧().ivSendGift);
        } else if (AvRoomDataManager.get().isVideoLiveRoom()) {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ओठउख(m٥٣٤٧().ivSendGift, AvRoomDataManager.get().isRoomOwner(this.f٥٦٥٩) && !this.f٥٦٦٠);
        } else {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ओठउख(m٥٣٤٧().ivSendGift, !this.f٥٦٦٠);
        }
        m٥٣٤٧().ivUserHome.setImageResource(this.f٥٦٦٠ ? R.mipmap.vo : R.mipmap.vq);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١١٦(long j) {
        if (UIUtils.isValidContext(getContext())) {
            नखऴॴ.ॿशऔठ(j, new C١٦١٠(this, j, 0));
        }
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١١٨(RelationshipShowInfo relationshipShowInfo) {
        this.f٥٦٦٣ = relationshipShowInfo;
        if (relationshipShowInfo == null) {
            com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ङछॿश(m٥٣٤٧().gShowRelationship);
            return;
        }
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.ढऒॶख़(m٥٣٤٧().gShowRelationship);
        RelationshipUserShowInfo recDto = relationshipShowInfo.getRecDto();
        if (recDto != null) {
            WearPreviewView wearPreviewView = m٥٣٤٧().ivAvatarR;
            String avatar = recDto.getAvatar();
            String headwearUrl = recDto.getHeadwearUrl();
            String headwearVggUrl = recDto.getHeadwearVggUrl();
            recDto.getGender();
            wearPreviewView.m٦٥٥٧(avatar, headwearUrl, headwearVggUrl, recDto.getHeadwearCustomize());
        }
        m٥٣٤٧().icRelationship.setImageResource(AbstractC١٤١٧.m٣٨٦٧(relationshipShowInfo.getBindType()));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٥(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "arguments");
        this.f٥٦٥٩ = bundle.getLong("USER_ID", 0L);
        this.f٥٦٦٠ = ((MinePresenter) ((com.tongdaxing.erban.libcommon.base.षग़य़ख) this).ॿशऔठ.ओथऱछ()).isMyself(this.f٥٦٥٩);
        this.f٥٦٦١ = bundle.getBoolean("FORCE_HIDE_GIFT", false);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final void mo٦٣٠٧() {
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٥٣٤٧().ivOperate, new C١٦٠١(this, 5));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٥٣٤٧().ivUserHome, new C١٦٠١(this, 18));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٥٣٤٧().ivAtUser, new C١٦٠١(this, 23));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٥٣٤٧().ivAttention, new C١٦٠١(this, 24));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٥٣٤٧().ivSendGift, new C١٦٠١(this, 25));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٥٣٤٧().viewClose, new C١٦٠١(this, 26));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٥٣٤٧().viewBlankClose, new C١٦٠١(this, 27));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٥٣٤٧().ivAvatar, new C١٦٠١(this, 28));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٥٣٤٧().ivAvatarR, new C١٦٠١(this, 0));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٥٣٤٧().vInfo.getViewGuild(), new C١٦٠١(this, 1));
        com.tongdaxing.erban.libcommon.ext.ॺलऎऑ.दॾउऑ(m٥٣٤٧().btnCall, new C١٦٠١(this, 9));
        m٥٣٤٧().vInfo.m٦٣٥٦(new C١٥٩٢(this));
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final boolean mo٦١٥٦() {
        return true;
    }

    @Override // p١٨٩.InterfaceC٣٣٨٧
    public final void mo١٠١٢٢(List list) {
        m٥٣٤٧().vInfo.setHonorList(list);
    }

    @Override // com.dika.mobile.base.fragment.AbstractC١٤٥١
    public final int mo٦١٥٨() {
        return 80;
    }
}