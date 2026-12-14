package com.dika.mobile.room.dialog.roomModel;

import android.view.View;
import androidx.work.impl.constraints.C١٠٢٤;
import com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤;
import com.dika.mobile.room.dialog.roomModel.RoomModelMusicModeDialog;
import com.tencent.bugly.proguard.ङऎअइ;
import com.tongdaxing.erban.databinding.DialogLayoutRoomModelMusicModeBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.base.षग़य़ख;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.erban.libcommon.glide.रझॵऋ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.presenter.RoomModelPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomModelView;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.छऎएध;
import kotlin.reflect.ऴइवम;
import p٢٨٤.AbstractC٣٨٦٨;
import णडहऐ.ओथऱछ;

@CreatePresenter(RoomModelPresenter.class)
@Metadata
public final class RoomModelMusicModeDialog extends AbstractKeyEventCallbackC١٤٤٤<IRoomModelView, RoomModelPresenter> implements IRoomModelView {

    public static final ओथऱछ f٥٧٥٨;

    public static final /* synthetic */ ऴइवम[] f٥٧٥٩;

    public int f٥٧٦٢ = 1;

    public final ङऎअइ f٥٧٦١ = new ङऎअइ(new C١٠٢٤(this, 12));

    public int f٥٧٦٣ = -1;

    public int f٥٧٦٠ = -1;

    static {
        ऴइवम propertyReference1Impl = new PropertyReference1Impl(RoomModelMusicModeDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogLayoutRoomModelMusicModeBinding;", 0);
        छऎएध.ओथऱछ.getClass();
        f٥٧٥٩ = new ऴइवम[]{propertyReference1Impl};
        f٥٧٥٨ = new ओथऱछ(19);
    }

    @Override // com.dika.mobile.base.fragment.AbstractKeyEventCallbackC١٤٤٤
    public final int getRootLayoutId() {
        return R.layout.ej;
    }

    public final void initiate() {
        this.f٥٧٦٣ = AbstractC٣٨٦٨.getColor(this.f٤١٧٩, R.color.mm_theme);
        this.f٥٧٦٠ = AbstractC٣٨٦٨.getColor(this.f٤١٧٩, R.color.tv_theme_gray_dark);
        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
        this.f٥٧٦٢ = roomInfo != null ? roomInfo.getLightMode() : 1;
        m٥٤٥٥();
        रझॵऋ.दॾउऑ(m٥٤٥٦().icon1, R.mipmap.a0n, R.dimen.dp_16);
        रझॵऋ.दॾउऑ(m٥٤٥٦().icon2, R.mipmap.a0o, R.dimen.dp_16);
        रझॵऋ.दॾउऑ(m٥٤٥٦().icon3, R.mipmap.a0p, R.dimen.dp_16);
    }

    public final void onSelectRoomModelLightModeSuccess() {
        dismiss();
    }

    public final void onSetListener() {
        final int i = 0;
        m٥٤٥٦().blankClose.setOnClickListener(new View.OnClickListener(this) { // from class: उऑॻऴ.थछबॼ

            public final /* synthetic */ RoomModelMusicModeDialog f١٠٠١٢;

            {
                this.f١٠٠١٢ = this;
            }

            public final void onClick(View view) {
                RoomModelMusicModeDialog roomModelMusicModeDialog = this.f١٠٠١٢;
                switch (i) {
                    case 0:
                        ओथऱछ r5 = RoomModelMusicModeDialog.f٥٧٥٨;
                        roomModelMusicModeDialog.dismiss();
                        break;
                    case 1:
                        roomModelMusicModeDialog.f٥٧٦٢ = 1;
                        roomModelMusicModeDialog.m٥٤٥٥();
                        break;
                    case 2:
                        roomModelMusicModeDialog.f٥٧٦٢ = 2;
                        roomModelMusicModeDialog.m٥٤٥٥();
                        break;
                    case 3:
                        roomModelMusicModeDialog.f٥٧٦٢ = 3;
                        roomModelMusicModeDialog.m٥٤٥٥();
                        break;
                    case 4:
                        ओथऱछ r6 = RoomModelMusicModeDialog.f٥٧٥٨;
                        roomModelMusicModeDialog.dismiss();
                        break;
                    default:
                        int i2 = roomModelMusicModeDialog.f٥٧٦٢;
                        if (i2 == 1) {
                            FirebaseStatisticManager.onFirebaseEvent("click_k_mode_default_count");
                        } else if (i2 == 2) {
                            FirebaseStatisticManager.onFirebaseEvent("click_k_mode_lyrical_count");
                        } else if (i2 == 3) {
                            FirebaseStatisticManager.onFirebaseEvent("click_k_mode_rock_count");
                        }
                        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
                        if (roomInfo != null) {
                            ((षग़य़ख) roomModelMusicModeDialog).ॿशऔठ.ओथऱछ().selectRoomModelLightMode(roomInfo.getRoomId(), roomModelMusicModeDialog.f٥٧٦٢);
                        }
                        break;
                }
            }
        });
        final int i2 = 1;
        m٥٤٥٦().icon1.setOnClickListener(new View.OnClickListener(this) { // from class: उऑॻऴ.थछबॼ

            public final /* synthetic */ RoomModelMusicModeDialog f١٠٠١٢;

            {
                this.f١٠٠١٢ = this;
            }

            public final void onClick(View view) {
                RoomModelMusicModeDialog roomModelMusicModeDialog = this.f١٠٠١٢;
                switch (i2) {
                    case 0:
                        ओथऱछ r5 = RoomModelMusicModeDialog.f٥٧٥٨;
                        roomModelMusicModeDialog.dismiss();
                        break;
                    case 1:
                        roomModelMusicModeDialog.f٥٧٦٢ = 1;
                        roomModelMusicModeDialog.m٥٤٥٥();
                        break;
                    case 2:
                        roomModelMusicModeDialog.f٥٧٦٢ = 2;
                        roomModelMusicModeDialog.m٥٤٥٥();
                        break;
                    case 3:
                        roomModelMusicModeDialog.f٥٧٦٢ = 3;
                        roomModelMusicModeDialog.m٥٤٥٥();
                        break;
                    case 4:
                        ओथऱछ r6 = RoomModelMusicModeDialog.f٥٧٥٨;
                        roomModelMusicModeDialog.dismiss();
                        break;
                    default:
                        int i3 = roomModelMusicModeDialog.f٥٧٦٢;
                        if (i3 == 1) {
                            FirebaseStatisticManager.onFirebaseEvent("click_k_mode_default_count");
                        } else if (i3 == 2) {
                            FirebaseStatisticManager.onFirebaseEvent("click_k_mode_lyrical_count");
                        } else if (i3 == 3) {
                            FirebaseStatisticManager.onFirebaseEvent("click_k_mode_rock_count");
                        }
                        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
                        if (roomInfo != null) {
                            ((षग़य़ख) roomModelMusicModeDialog).ॿशऔठ.ओथऱछ().selectRoomModelLightMode(roomInfo.getRoomId(), roomModelMusicModeDialog.f٥٧٦٢);
                        }
                        break;
                }
            }
        });
        final int i3 = 2;
        m٥٤٥٦().icon2.setOnClickListener(new View.OnClickListener(this) { // from class: उऑॻऴ.थछबॼ

            public final /* synthetic */ RoomModelMusicModeDialog f١٠٠١٢;

            {
                this.f١٠٠١٢ = this;
            }

            public final void onClick(View view) {
                RoomModelMusicModeDialog roomModelMusicModeDialog = this.f١٠٠١٢;
                switch (i3) {
                    case 0:
                        ओथऱछ r5 = RoomModelMusicModeDialog.f٥٧٥٨;
                        roomModelMusicModeDialog.dismiss();
                        break;
                    case 1:
                        roomModelMusicModeDialog.f٥٧٦٢ = 1;
                        roomModelMusicModeDialog.m٥٤٥٥();
                        break;
                    case 2:
                        roomModelMusicModeDialog.f٥٧٦٢ = 2;
                        roomModelMusicModeDialog.m٥٤٥٥();
                        break;
                    case 3:
                        roomModelMusicModeDialog.f٥٧٦٢ = 3;
                        roomModelMusicModeDialog.m٥٤٥٥();
                        break;
                    case 4:
                        ओथऱछ r6 = RoomModelMusicModeDialog.f٥٧٥٨;
                        roomModelMusicModeDialog.dismiss();
                        break;
                    default:
                        int i4 = roomModelMusicModeDialog.f٥٧٦٢;
                        if (i4 == 1) {
                            FirebaseStatisticManager.onFirebaseEvent("click_k_mode_default_count");
                        } else if (i4 == 2) {
                            FirebaseStatisticManager.onFirebaseEvent("click_k_mode_lyrical_count");
                        } else if (i4 == 3) {
                            FirebaseStatisticManager.onFirebaseEvent("click_k_mode_rock_count");
                        }
                        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
                        if (roomInfo != null) {
                            ((षग़य़ख) roomModelMusicModeDialog).ॿशऔठ.ओथऱछ().selectRoomModelLightMode(roomInfo.getRoomId(), roomModelMusicModeDialog.f٥٧٦٢);
                        }
                        break;
                }
            }
        });
        final int i4 = 3;
        m٥٤٥٦().icon3.setOnClickListener(new View.OnClickListener(this) { // from class: उऑॻऴ.थछबॼ

            public final /* synthetic */ RoomModelMusicModeDialog f١٠٠١٢;

            {
                this.f١٠٠١٢ = this;
            }

            public final void onClick(View view) {
                RoomModelMusicModeDialog roomModelMusicModeDialog = this.f١٠٠١٢;
                switch (i4) {
                    case 0:
                        ओथऱछ r5 = RoomModelMusicModeDialog.f٥٧٥٨;
                        roomModelMusicModeDialog.dismiss();
                        break;
                    case 1:
                        roomModelMusicModeDialog.f٥٧٦٢ = 1;
                        roomModelMusicModeDialog.m٥٤٥٥();
                        break;
                    case 2:
                        roomModelMusicModeDialog.f٥٧٦٢ = 2;
                        roomModelMusicModeDialog.m٥٤٥٥();
                        break;
                    case 3:
                        roomModelMusicModeDialog.f٥٧٦٢ = 3;
                        roomModelMusicModeDialog.m٥٤٥٥();
                        break;
                    case 4:
                        ओथऱछ r6 = RoomModelMusicModeDialog.f٥٧٥٨;
                        roomModelMusicModeDialog.dismiss();
                        break;
                    default:
                        int i5 = roomModelMusicModeDialog.f٥٧٦٢;
                        if (i5 == 1) {
                            FirebaseStatisticManager.onFirebaseEvent("click_k_mode_default_count");
                        } else if (i5 == 2) {
                            FirebaseStatisticManager.onFirebaseEvent("click_k_mode_lyrical_count");
                        } else if (i5 == 3) {
                            FirebaseStatisticManager.onFirebaseEvent("click_k_mode_rock_count");
                        }
                        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
                        if (roomInfo != null) {
                            ((षग़य़ख) roomModelMusicModeDialog).ॿशऔठ.ओथऱछ().selectRoomModelLightMode(roomInfo.getRoomId(), roomModelMusicModeDialog.f٥٧٦٢);
                        }
                        break;
                }
            }
        });
        final int i5 = 4;
        m٥٤٥٦().btnCancel.setOnClickListener(new View.OnClickListener(this) { // from class: उऑॻऴ.थछबॼ

            public final /* synthetic */ RoomModelMusicModeDialog f١٠٠١٢;

            {
                this.f١٠٠١٢ = this;
            }

            public final void onClick(View view) {
                RoomModelMusicModeDialog roomModelMusicModeDialog = this.f١٠٠١٢;
                switch (i5) {
                    case 0:
                        ओथऱछ r5 = RoomModelMusicModeDialog.f٥٧٥٨;
                        roomModelMusicModeDialog.dismiss();
                        break;
                    case 1:
                        roomModelMusicModeDialog.f٥٧٦٢ = 1;
                        roomModelMusicModeDialog.m٥٤٥٥();
                        break;
                    case 2:
                        roomModelMusicModeDialog.f٥٧٦٢ = 2;
                        roomModelMusicModeDialog.m٥٤٥٥();
                        break;
                    case 3:
                        roomModelMusicModeDialog.f٥٧٦٢ = 3;
                        roomModelMusicModeDialog.m٥٤٥٥();
                        break;
                    case 4:
                        ओथऱछ r6 = RoomModelMusicModeDialog.f٥٧٥٨;
                        roomModelMusicModeDialog.dismiss();
                        break;
                    default:
                        int i6 = roomModelMusicModeDialog.f٥٧٦٢;
                        if (i6 == 1) {
                            FirebaseStatisticManager.onFirebaseEvent("click_k_mode_default_count");
                        } else if (i6 == 2) {
                            FirebaseStatisticManager.onFirebaseEvent("click_k_mode_lyrical_count");
                        } else if (i6 == 3) {
                            FirebaseStatisticManager.onFirebaseEvent("click_k_mode_rock_count");
                        }
                        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
                        if (roomInfo != null) {
                            ((षग़य़ख) roomModelMusicModeDialog).ॿशऔठ.ओथऱछ().selectRoomModelLightMode(roomInfo.getRoomId(), roomModelMusicModeDialog.f٥٧٦٢);
                        }
                        break;
                }
            }
        });
        final int i6 = 5;
        m٥٤٥٦().btnOk.setOnClickListener(new View.OnClickListener(this) { // from class: उऑॻऴ.थछबॼ

            public final /* synthetic */ RoomModelMusicModeDialog f١٠٠١٢;

            {
                this.f١٠٠١٢ = this;
            }

            public final void onClick(View view) {
                RoomModelMusicModeDialog roomModelMusicModeDialog = this.f١٠٠١٢;
                switch (i6) {
                    case 0:
                        ओथऱछ r5 = RoomModelMusicModeDialog.f٥٧٥٨;
                        roomModelMusicModeDialog.dismiss();
                        break;
                    case 1:
                        roomModelMusicModeDialog.f٥٧٦٢ = 1;
                        roomModelMusicModeDialog.m٥٤٥٥();
                        break;
                    case 2:
                        roomModelMusicModeDialog.f٥٧٦٢ = 2;
                        roomModelMusicModeDialog.m٥٤٥٥();
                        break;
                    case 3:
                        roomModelMusicModeDialog.f٥٧٦٢ = 3;
                        roomModelMusicModeDialog.m٥٤٥٥();
                        break;
                    case 4:
                        ओथऱछ r6 = RoomModelMusicModeDialog.f٥٧٥٨;
                        roomModelMusicModeDialog.dismiss();
                        break;
                    default:
                        int i7 = roomModelMusicModeDialog.f٥٧٦٢;
                        if (i7 == 1) {
                            FirebaseStatisticManager.onFirebaseEvent("click_k_mode_default_count");
                        } else if (i7 == 2) {
                            FirebaseStatisticManager.onFirebaseEvent("click_k_mode_lyrical_count");
                        } else if (i7 == 3) {
                            FirebaseStatisticManager.onFirebaseEvent("click_k_mode_rock_count");
                        }
                        RoomInfo roomInfo = AvRoomDataManager.get().getRoomInfo();
                        if (roomInfo != null) {
                            ((षग़य़ख) roomModelMusicModeDialog).ॿशऔठ.ओथऱछ().selectRoomModelLightMode(roomInfo.getRoomId(), roomModelMusicModeDialog.f٥٧٦٢);
                        }
                        break;
                }
            }
        });
    }

    public final void m٥٤٥٥() {
        int i = this.f٥٧٦٢;
        if (i == 1) {
            ॺलऎऑ.ढऒॶख़(m٥٤٥٦().bgSelect1);
            ॺलऎऑ.अधबह(m٥٤٥٦().bgSelect2);
            ॺलऎऑ.अधबह(m٥٤٥٦().bgSelect3);
            ॺलऎऑ.ङछॿश(m٥٤٥٦().mask1);
            ॺलऎऑ.ढऒॶख़(m٥٤٥٦().mask2);
            ॺलऎऑ.ढऒॶख़(m٥٤٥٦().mask3);
            m٥٤٥٦().name1.setTextColor(this.f٥٧٦٣);
            m٥٤٥٦().name2.setTextColor(this.f٥٧٦٠);
            m٥٤٥٦().name3.setTextColor(this.f٥٧٦٠);
            return;
        }
        if (i == 2) {
            ॺलऎऑ.अधबह(m٥٤٥٦().bgSelect1);
            ॺलऎऑ.ढऒॶख़(m٥٤٥٦().bgSelect2);
            ॺलऎऑ.अधबह(m٥٤٥٦().bgSelect3);
            ॺलऎऑ.ढऒॶख़(m٥٤٥٦().mask1);
            ॺलऎऑ.ङछॿश(m٥٤٥٦().mask2);
            ॺलऎऑ.ढऒॶख़(m٥٤٥٦().mask3);
            m٥٤٥٦().name1.setTextColor(this.f٥٧٦٠);
            m٥٤٥٦().name2.setTextColor(this.f٥٧٦٣);
            m٥٤٥٦().name3.setTextColor(this.f٥٧٦٠);
            return;
        }
        if (i != 3) {
            return;
        }
        ॺलऎऑ.अधबह(m٥٤٥٦().bgSelect1);
        ॺलऎऑ.अधबह(m٥٤٥٦().bgSelect2);
        ॺलऎऑ.ढऒॶख़(m٥٤٥٦().bgSelect3);
        ॺलऎऑ.ढऒॶख़(m٥٤٥٦().mask1);
        ॺलऎऑ.ढऒॶख़(m٥٤٥٦().mask2);
        ॺलऎऑ.ङछॿश(m٥٤٥٦().mask3);
        m٥٤٥٦().name1.setTextColor(this.f٥٧٦٠);
        m٥٤٥٦().name2.setTextColor(this.f٥٧٦٠);
        m٥٤٥٦().name3.setTextColor(this.f٥٧٦٣);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DialogLayoutRoomModelMusicModeBinding m٥٤٥٦() {
        return this.f٥٧٦١.ॿऋओह(this, f٥٧٥٩[0]);
    }
}