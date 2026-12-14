package com.dika.mobile.room.avroom.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import androidx.work.C١١٦٧;
import com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣;
import com.dika.mobile.room.avroom.activity.CustomRoomBackgroundActivity;
import com.dika.mobile.room.model.C١٦٢٨;
import com.dika.mobile.room.presenter.audio.CustomRoomBackgroundPresenter;
import com.dika.mobile.ui.wallet.activity.WalletActivity;
import com.luck.picture.lib.entity.LocalMedia;
import com.tongdaxing.erban.databinding.ActivityCustomRoomBackgroundBinding;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.base.ओथऱछ;
import com.tongdaxing.erban.libcommon.ext.ॺलऎऑ;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.bean.room.background.CustomBackgroundInfo;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.photo.IPhotoCore;
import com.tongdaxing.xchat_core.photo.IPhotoCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;
import p٠٦٤.C٢٧٣٧;
import p١٠٥.C٢٩٧٢;
import p١٠٥.C٢٩٧٥;
import p١٠٥.InterfaceC٢٩٧٤;
import p١٩٣.InterfaceC٣٤٠٨;

@CreatePresenter(CustomRoomBackgroundPresenter.class)
@Metadata
public final class CustomRoomBackgroundActivity extends AbstractViewOnClickListenerC١٤٤٣ implements InterfaceC٣٤٠٨, InterfaceC٢٩٧٤ {

    public static final /* synthetic */ int f٤٢٨٧ = 0;

    public final Object f٤٢٨٨ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new C٢٧٣٧(this, 13));

    public ActivityCustomRoomBackgroundBinding f٤٢٨٩;

    public CustomBackgroundInfo f٤٢٩٠;

    public long f٤٢٩١;

    public File f٤٢٩٢;

    public static void m٤١٤٢(CustomRoomBackgroundActivity customRoomBackgroundActivity, File file) {
        customRoomBackgroundActivity.getDialogManager().अधबह();
        IFileCore core = CoreManager.getCore(IFileCore.class);
        String str = ((ओथऱछ) customRoomBackgroundActivity).TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        core.upload(file, (String) null, str, 1);
    }

    public static void m٤١٤٣(CustomRoomBackgroundActivity customRoomBackgroundActivity) {
        IPhotoCore core = CoreManager.getCore(IPhotoCore.class);
        if (core != null) {
            core.pickFromGallery(customRoomBackgroundActivity, ((ओथऱछ) customRoomBackgroundActivity).TAG);
        }
    }

    public static void m٤١٤٤(CustomRoomBackgroundActivity customRoomBackgroundActivity) {
        IPhotoCore core = CoreManager.getCore(IPhotoCore.class);
        if (core != null) {
            core.pickFromCamera(customRoomBackgroundActivity, ((ओथऱछ) customRoomBackgroundActivity).TAG);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        long longExtra = getIntent().getLongExtra("ROOM_ID", 0L);
        this.f٤٢٩١ = longExtra;
        if (longExtra <= 0) {
            finish();
            return;
        }
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBindingInflate = ActivityCustomRoomBackgroundBinding.inflate(getLayoutInflater());
        this.f٤٢٨٩ = activityCustomRoomBackgroundBindingInflate;
        setContentView(activityCustomRoomBackgroundBindingInflate.getRoot());
        getDialogManager().अधबह();
        final CustomRoomBackgroundPresenter customRoomBackgroundPresenter = (CustomRoomBackgroundPresenter) getMvpPresenter();
        long j = this.f٤٢٩١;
        C١٦٢٨ r2 = (C١٦٢٨) customRoomBackgroundPresenter.f٦٠١٥.getValue();
        HttpRequestCallBack<CustomBackgroundInfo> httpRequestCallBack = new HttpRequestCallBack<CustomBackgroundInfo>() { // from class: com.dika.mobile.room.presenter.audio.CustomRoomBackgroundPresenter$getCustomInfo$1
            public final void onFailure(int i, String str) {
                AbstractC٠٩٨٦.m٢٩١٧(i, "onFailure code=", ", msg=", str, "CustomRoomBackgroundPresenter");
                InterfaceC٣٤٠٨ r4 = (InterfaceC٣٤٠٨) customRoomBackgroundPresenter.getMvpView();
                if (r4 != null) {
                    r4.dismissDialog();
                    r4.toast(str);
                    r4.finish();
                }
            }

            public final void onSuccess(String str, Object obj) {
                CustomBackgroundInfo customBackgroundInfo = (CustomBackgroundInfo) obj;
                InterfaceC٣٤٠٨ r1 = (InterfaceC٣٤٠٨) customRoomBackgroundPresenter.getMvpView();
                if (r1 != null) {
                    r1.dismissDialog();
                    if (customBackgroundInfo != null) {
                        r1.mo١٠١٤٩(customBackgroundInfo);
                    } else {
                        r1.toast(R.string.data_exception);
                        r1.finish();
                    }
                }
            }
        };
        r2.getClass();
        Intrinsics.checkNotNullParameter(httpRequestCallBack, "callBack");
        Map defaultParams = r2.getDefaultParams();
        Intrinsics.ञड़ख़ॡ(defaultParams);
        defaultParams.put("roomId", String.valueOf(j));
        r2.getRequest(UriProvider.getCustomInfo(), defaultParams, httpRequestCallBack);
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding = this.f٤٢٨٩;
        if (activityCustomRoomBackgroundBinding == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        back(activityCustomRoomBackgroundBinding.toolbar);
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding2 = this.f٤٢٨٩;
        if (activityCustomRoomBackgroundBinding2 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i = 0;
        activityCustomRoomBackgroundBinding2.ivUploadState.setOnClickListener(new View.OnClickListener(this) { // from class: भॻओम.ओथऱछ

            public final /* synthetic */ CustomRoomBackgroundActivity f١٢٦١٦;

            {
                this.f١٢٦١٦ = this;
            }

            public final void onClick(View view) {
                CustomRoomBackgroundActivity customRoomBackgroundActivity = this.f١٢٦١٦;
                switch (i) {
                    case 0:
                        int i2 = CustomRoomBackgroundActivity.f٤٢٨٧;
                        customRoomBackgroundActivity.m٤١٤٥();
                        break;
                    case 1:
                        int i3 = CustomRoomBackgroundActivity.f٤٢٨٧;
                        customRoomBackgroundActivity.m٤١٤٥();
                        break;
                    case 2:
                        int i4 = CustomRoomBackgroundActivity.f٤٢٨٧;
                        customRoomBackgroundActivity.m٤١٤٥();
                        break;
                    default:
                        CustomBackgroundInfo customBackgroundInfo = customRoomBackgroundActivity.f٤٢٩٠;
                        if (customBackgroundInfo != null && customBackgroundInfo.isSign()) {
                            File file = customRoomBackgroundActivity.f٤٢٩٢;
                            if (file == null) {
                                customRoomBackgroundActivity.toast(R.string.please_slelct_image);
                            } else {
                                customRoomBackgroundActivity.getDialogManager().ऍरछय(Html.fromHtml(customRoomBackgroundActivity.getString(R.string.upload_confirm, new Object[]{String.valueOf(customBackgroundInfo.getPrice())})).toString(), true, new C١١٦٧(26, customRoomBackgroundActivity, file));
                            }
                        }
                        break;
                }
            }
        });
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding3 = this.f٤٢٨٩;
        if (activityCustomRoomBackgroundBinding3 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i2 = 1;
        activityCustomRoomBackgroundBinding3.tvUploadState.setOnClickListener(new View.OnClickListener(this) { // from class: भॻओम.ओथऱछ

            public final /* synthetic */ CustomRoomBackgroundActivity f١٢٦١٦;

            {
                this.f١٢٦١٦ = this;
            }

            public final void onClick(View view) {
                CustomRoomBackgroundActivity customRoomBackgroundActivity = this.f١٢٦١٦;
                switch (i2) {
                    case 0:
                        int i3 = CustomRoomBackgroundActivity.f٤٢٨٧;
                        customRoomBackgroundActivity.m٤١٤٥();
                        break;
                    case 1:
                        int i4 = CustomRoomBackgroundActivity.f٤٢٨٧;
                        customRoomBackgroundActivity.m٤١٤٥();
                        break;
                    case 2:
                        int i5 = CustomRoomBackgroundActivity.f٤٢٨٧;
                        customRoomBackgroundActivity.m٤١٤٥();
                        break;
                    default:
                        CustomBackgroundInfo customBackgroundInfo = customRoomBackgroundActivity.f٤٢٩٠;
                        if (customBackgroundInfo != null && customBackgroundInfo.isSign()) {
                            File file = customRoomBackgroundActivity.f٤٢٩٢;
                            if (file == null) {
                                customRoomBackgroundActivity.toast(R.string.please_slelct_image);
                            } else {
                                customRoomBackgroundActivity.getDialogManager().ऍरछय(Html.fromHtml(customRoomBackgroundActivity.getString(R.string.upload_confirm, new Object[]{String.valueOf(customBackgroundInfo.getPrice())})).toString(), true, new C١١٦٧(26, customRoomBackgroundActivity, file));
                            }
                        }
                        break;
                }
            }
        });
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding4 = this.f٤٢٨٩;
        if (activityCustomRoomBackgroundBinding4 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i3 = 2;
        activityCustomRoomBackgroundBinding4.ivReviewUpload.setOnClickListener(new View.OnClickListener(this) { // from class: भॻओम.ओथऱछ

            public final /* synthetic */ CustomRoomBackgroundActivity f١٢٦١٦;

            {
                this.f١٢٦١٦ = this;
            }

            public final void onClick(View view) {
                CustomRoomBackgroundActivity customRoomBackgroundActivity = this.f١٢٦١٦;
                switch (i3) {
                    case 0:
                        int i4 = CustomRoomBackgroundActivity.f٤٢٨٧;
                        customRoomBackgroundActivity.m٤١٤٥();
                        break;
                    case 1:
                        int i5 = CustomRoomBackgroundActivity.f٤٢٨٧;
                        customRoomBackgroundActivity.m٤١٤٥();
                        break;
                    case 2:
                        int i6 = CustomRoomBackgroundActivity.f٤٢٨٧;
                        customRoomBackgroundActivity.m٤١٤٥();
                        break;
                    default:
                        CustomBackgroundInfo customBackgroundInfo = customRoomBackgroundActivity.f٤٢٩٠;
                        if (customBackgroundInfo != null && customBackgroundInfo.isSign()) {
                            File file = customRoomBackgroundActivity.f٤٢٩٢;
                            if (file == null) {
                                customRoomBackgroundActivity.toast(R.string.please_slelct_image);
                            } else {
                                customRoomBackgroundActivity.getDialogManager().ऍरछय(Html.fromHtml(customRoomBackgroundActivity.getString(R.string.upload_confirm, new Object[]{String.valueOf(customBackgroundInfo.getPrice())})).toString(), true, new C١١٦٧(26, customRoomBackgroundActivity, file));
                            }
                        }
                        break;
                }
            }
        });
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding5 = this.f٤٢٨٩;
        if (activityCustomRoomBackgroundBinding5 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        final int i4 = 3;
        activityCustomRoomBackgroundBinding5.tvUpload.setOnClickListener(new View.OnClickListener(this) { // from class: भॻओम.ओथऱछ

            public final /* synthetic */ CustomRoomBackgroundActivity f١٢٦١٦;

            {
                this.f١٢٦١٦ = this;
            }

            public final void onClick(View view) {
                CustomRoomBackgroundActivity customRoomBackgroundActivity = this.f١٢٦١٦;
                switch (i4) {
                    case 0:
                        int i5 = CustomRoomBackgroundActivity.f٤٢٨٧;
                        customRoomBackgroundActivity.m٤١٤٥();
                        break;
                    case 1:
                        int i6 = CustomRoomBackgroundActivity.f٤٢٨٧;
                        customRoomBackgroundActivity.m٤١٤٥();
                        break;
                    case 2:
                        int i7 = CustomRoomBackgroundActivity.f٤٢٨٧;
                        customRoomBackgroundActivity.m٤١٤٥();
                        break;
                    default:
                        CustomBackgroundInfo customBackgroundInfo = customRoomBackgroundActivity.f٤٢٩٠;
                        if (customBackgroundInfo != null && customBackgroundInfo.isSign()) {
                            File file = customRoomBackgroundActivity.f٤٢٩٢;
                            if (file == null) {
                                customRoomBackgroundActivity.toast(R.string.please_slelct_image);
                            } else {
                                customRoomBackgroundActivity.getDialogManager().ऍरछय(Html.fromHtml(customRoomBackgroundActivity.getString(R.string.upload_confirm, new Object[]{String.valueOf(customBackgroundInfo.getPrice())})).toString(), true, new C١١٦٧(26, customRoomBackgroundActivity, file));
                            }
                        }
                        break;
                }
            }
        });
    }

    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public final void onPhotoCancel(String str) {
        Intrinsics.checkNotNullParameter(str, "requestTag");
    }

    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public final void onPhotoResult(String str, ArrayList<LocalMedia> arrayList) throws IllegalStateException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(str, "requestTag");
        if (Intrinsics.ओथऱछ(str, ((ओथऱछ) this).TAG)) {
            if (arrayList == null || arrayList.isEmpty() || arrayList.get(0) == null) {
                toast(getString(R.string.picker_image_error));
                return;
            }
            LocalMedia localMedia = (LocalMedia) arrayList.get(0);
            if (localMedia == null) {
                toast(getString(R.string.picker_image_error));
                return;
            }
            String availablePath = localMedia.getAvailablePath();
            if (availablePath.equals(localMedia.getPath())) {
                String realPath = localMedia.getRealPath();
                availablePath = (realPath == null || realPath.length() == 0) ? localMedia.getPath() : localMedia.getRealPath();
            }
            this.f٤٢٩٢ = new File(availablePath);
            C٢٩٧٥.f١١٤١٠.getClass();
            C٢٩٧٥ r3 = new C٢٩٧٥();
            r3.f١١٤١٢.षग़य़ख(r3, C٢٩٧٥.f١١٤١١[0], this);
            showDialogFragment(r3);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public final void onUpload(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "requestTag");
        if (Intrinsics.ओथऱछ(str, ((ओथऱछ) this).TAG)) {
            if (str2 != null) {
                if (str2.length() <= 0) {
                    str2 = null;
                }
                if (str2 != null) {
                    final CustomRoomBackgroundPresenter customRoomBackgroundPresenter = (CustomRoomBackgroundPresenter) getMvpPresenter();
                    long j = this.f٤٢٩١;
                    customRoomBackgroundPresenter.getClass();
                    Intrinsics.checkNotNullParameter(str2, "roomBackgroundPath");
                    C١٦٢٨ r2 = (C١٦٢٨) customRoomBackgroundPresenter.f٦٠١٥.getValue();
                    HttpRequestCallBack<Object> httpRequestCallBack = new HttpRequestCallBack<Object>() { // from class: com.dika.mobile.room.presenter.audio.CustomRoomBackgroundPresenter$uploadCustomRoomBackgroundPath$1
                        public final void onFailure(int i2, String str3) {
                            AbstractC٠٩٨٦.m٢٩١٧(i2, "onFailure code=", ", msg=", str3, "CustomRoomBackgroundPresenter");
                            InterfaceC٣٤٠٨ r0 = (InterfaceC٣٤٠٨) customRoomBackgroundPresenter.getMvpView();
                            if (r0 != null) {
                                r0.dismissDialog();
                                r0.toast(str3);
                                if (i2 == 2103) {
                                    r0.mo١٠١٤٦();
                                }
                            }
                        }

                        public final void onSuccess(String str3, Object obj) {
                            InterfaceC٣٤٠٨ r1 = (InterfaceC٣٤٠٨) customRoomBackgroundPresenter.getMvpView();
                            if (r1 != null) {
                                r1.dismissDialog();
                                r1.toast(R.string.upload_success);
                                r1.mo١٠١٤٧();
                            }
                        }
                    };
                    r2.getClass();
                    Intrinsics.checkNotNullParameter(str2, "roomBackgroundPath");
                    Intrinsics.checkNotNullParameter(httpRequestCallBack, "callBack");
                    Map defaultParams = r2.getDefaultParams();
                    Intrinsics.ञड़ख़ॡ(defaultParams);
                    defaultParams.put("roomId", String.valueOf(j));
                    defaultParams.put("chart", str2);
                    r2.postRequest(UriProvider.uploadCustom(), defaultParams, httpRequestCallBack);
                    return;
                }
            }
            onUploadFail(str, i);
        }
    }

    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public final void onUploadFail(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "requestTag");
        if (Intrinsics.ओथऱछ(str, ((ओथऱछ) this).TAG)) {
            getDialogManager().षग़य़ख();
            toast(R.string.upload_failed);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    public final void m٤١٤٥() {
        CustomBackgroundInfo customBackgroundInfo = this.f٤٢٩٠;
        if (customBackgroundInfo != null && customBackgroundInfo.isSign()) {
            getDialogManager().रझॵऋ(getString(R.string.la), (ArrayList) this.f٤٢٨٨.getValue());
        }
    }

    @Override // p١٩٣.InterfaceC٣٤٠٨
    public final void mo١٠١٤٦() {
        boolean z = (2 & 4) == 0;
        int i = (2 & 8) != 0 ? 0 : 12;
        Intrinsics.checkNotNullParameter(this, "context");
        Intent intent = new Intent(this, WalletActivity.class);
        intent.putExtra("RECHARGE_TYPE", 0);
        intent.putExtra("RECHARGE_REFRESH", false);
        intent.putExtra("RECHARGE_INSUFFICIENT_BALANCE", z);
        intent.putExtra("RECHARGE_INITIATE_CODE", i);
        startActivity(intent);
    }

    @Override // p١٩٣.InterfaceC٣٤٠٨
    public final void mo١٠١٤٧() throws IllegalStateException, IllegalArgumentException {
        showDialogFragment(new C٢٩٧٢());
        CustomBackgroundInfo customBackgroundInfo = this.f٤٢٩٠;
        if (customBackgroundInfo == null) {
            return;
        }
        customBackgroundInfo.setSign(false);
        m٤١٤٩();
    }

    @Override // p١٩٣.InterfaceC٣٤٠٨
    public final void mo١٠١٤٩(CustomBackgroundInfo customBackgroundInfo) {
        Intrinsics.checkNotNullParameter(customBackgroundInfo, "customBackgroundInfo");
        this.f٤٢٩٠ = customBackgroundInfo;
        m٤١٤٩();
    }

    public final void m٤١٤٩() {
        CustomBackgroundInfo customBackgroundInfo = this.f٤٢٩٠;
        if (customBackgroundInfo == null) {
            return;
        }
        if (customBackgroundInfo.isSign()) {
            ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding = this.f٤٢٨٩;
            if (activityCustomRoomBackgroundBinding == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityCustomRoomBackgroundBinding.tvUploadPrice.setText(getString(R.string.upload_price_day, new Object[]{customBackgroundInfo.getPrice(), customBackgroundInfo.getDay()}));
            ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding2 = this.f٤٢٨٩;
            if (activityCustomRoomBackgroundBinding2 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            ॺलऎऑ.ढऒॶख़(activityCustomRoomBackgroundBinding2.tvUploadPrice);
            ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding3 = this.f٤٢٨٩;
            if (activityCustomRoomBackgroundBinding3 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityCustomRoomBackgroundBinding3.ivUploadState.setImageResource(R.mipmap.uw);
            ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding4 = this.f٤٢٨٩;
            if (activityCustomRoomBackgroundBinding4 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            activityCustomRoomBackgroundBinding4.tvUploadState.setText(getString(R.string.upload_tips));
            ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding5 = this.f٤٢٨٩;
            if (activityCustomRoomBackgroundBinding5 == null) {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
            ॺलऎऑ.ङछॿश(activityCustomRoomBackgroundBinding5.ivReviewUpload);
            ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding6 = this.f٤٢٨٩;
            if (activityCustomRoomBackgroundBinding6 != null) {
                activityCustomRoomBackgroundBinding6.ivReviewUpload.setImageDrawable(null);
                return;
            } else {
                Intrinsics.थछबॼ("_binding");
                throw null;
            }
        }
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding7 = this.f٤٢٨٩;
        if (activityCustomRoomBackgroundBinding7 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        ॺलऎऑ.ढऒॶख़(activityCustomRoomBackgroundBinding7.viewCustomBackground);
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding8 = this.f٤٢٨٩;
        if (activityCustomRoomBackgroundBinding8 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        ॺलऎऑ.ढऒॶख़(activityCustomRoomBackgroundBinding8.groupUploadState);
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding9 = this.f٤٢٨٩;
        if (activityCustomRoomBackgroundBinding9 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        ॺलऎऑ.ङछॿश(activityCustomRoomBackgroundBinding9.tvUploadPrice);
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding10 = this.f٤٢٨٩;
        if (activityCustomRoomBackgroundBinding10 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityCustomRoomBackgroundBinding10.tvUploadTitle.setText(getString(R.string.in_audit));
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding11 = this.f٤٢٨٩;
        if (activityCustomRoomBackgroundBinding11 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        ॺलऎऑ.ङछॿश(activityCustomRoomBackgroundBinding11.tvUploadPrice);
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding12 = this.f٤٢٨٩;
        if (activityCustomRoomBackgroundBinding12 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityCustomRoomBackgroundBinding12.ivUploadState.setImageResource(R.mipmap.j4);
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding13 = this.f٤٢٨٩;
        if (activityCustomRoomBackgroundBinding13 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        activityCustomRoomBackgroundBinding13.tvUploadState.setText(getString(R.string.image_in_audit));
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding14 = this.f٤٢٨٩;
        if (activityCustomRoomBackgroundBinding14 == null) {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
        ॺलऎऑ.ङछॿश(activityCustomRoomBackgroundBinding14.ivReviewUpload);
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding15 = this.f٤٢٨٩;
        if (activityCustomRoomBackgroundBinding15 != null) {
            activityCustomRoomBackgroundBinding15.ivReviewUpload.setImageDrawable(null);
        } else {
            Intrinsics.थछबॼ("_binding");
            throw null;
        }
    }

    @Override // com.dika.mobile.base.activity.AbstractViewOnClickListenerC١٤٤٣
    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}