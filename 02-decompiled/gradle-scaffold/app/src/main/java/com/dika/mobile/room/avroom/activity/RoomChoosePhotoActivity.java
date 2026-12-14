package com.dika.mobile.room.avroom.activity;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.viewpager.widget.AbstractC٠٩٨٦;
import com.blankj.utilcode.util.C١٣٠٧;
import com.dika.mobile.room.avroom.activity.RoomChoosePhotoActivity;
import com.jph.takephoto.app.TakePhotoMvpActivity;
import com.jph.takephoto.model.TResult;
import com.tongdaxing.erban.libcommon.base.factory.CreatePresenter;
import com.tongdaxing.erban.libcommon.base.ओथऱछ;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.bean.CheckImageInfo;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.room.presenter.RoomChoosePhotoPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomChoosePhotoView;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.ओठउख;
import kotlin.jvm.internal.Intrinsics;
import p١٩٧.C٣٤٢٦;
import ॼॴतअ.षग़य़ख;

@CreatePresenter(RoomChoosePhotoPresenter.class)
@Metadata
public final class RoomChoosePhotoActivity extends TakePhotoMvpActivity<IRoomChoosePhotoView, RoomChoosePhotoPresenter<IRoomChoosePhotoView>> implements IRoomChoosePhotoView {

    public static final /* synthetic */ int f٤٢٩٣ = 0;

    public final C٣٤٢٦ f٤٢٩٤ = new C٣٤٢٦(this, 0);

    public String f٤٢٩٥;

    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void checkImagesResult(String str, CheckImageInfo checkImageInfo) {
        Intrinsics.checkNotNullParameter(str, "imageUrl");
        Intrinsics.checkNotNullParameter(checkImageInfo, "checkImageInfo");
        if (checkImageInfo.getSuggestion() == 0) {
            IMNetEaseManager.get().sendImageMsg(str);
        } else {
            String errmsg = checkImageInfo.getErrmsg();
            if (errmsg == null) {
                C١٣٠٧.m٣٥٤١(getString(R.string.check_image_error), new Object[0]);
            } else {
                if (errmsg.length() <= 0) {
                    errmsg = null;
                }
                if (errmsg != null) {
                    C١٣٠٧.m٣٥٤١(errmsg, new Object[0]);
                } else {
                    C١٣٠٧.m٣٥٤١(getString(R.string.check_image_error), new Object[0]);
                }
            }
        }
        getDialogManager().षग़य़ख();
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        super.onCreate(bundle);
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new षग़य़ख(getString(R.string.take_pic_upload), new C٣٤٢٦(this, 1)));
        arrayList.add(new षग़य़ख(getString(R.string.local_album), new C٣٤٢٦(this, 2)));
        getDialogManager().ळउॷठ(arrayList, new षग़य़ख(getString(R.string.la), new C٣٤٢٦(this, 3)));
        getDialogManager().ओथऱछ.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: भॻओम.ॺलऎऑ
            public final void onCancel(DialogInterface dialogInterface) {
                int i = RoomChoosePhotoActivity.f٤٢٩٣;
                this.f١٢٦٢٨.finish();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public final void onUpload(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "requestTag");
        if (Intrinsics.ओथऱछ(str, ((ओथऱछ) this).TAG)) {
            try {
                new File(this.f٤٢٩٥).delete();
            } catch (Exception e) {
                AbstractC٠٩٨٦.m٢٩٢٥("exception_logging e.message=", e.getMessage(), "RoomChoosePhotoActivity");
            }
            if (str2 != null) {
                String str3 = str2.length() > 0 ? str2 : null;
                if (str3 != null) {
                    ओठउख.ॺलऎऑ(new String[]{str3});
                    getMvpPresenter().checkImages(str2);
                    return;
                }
            }
            getDialogManager().षग़य़ख();
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public final void onUploadFail(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "requestTag");
        if (Intrinsics.ओथऱछ(str, ((ओथऱछ) this).TAG)) {
            toast(getString(R.string.upload_failed));
            getDialogManager().षग़य़ख();
            finish();
        }
    }

    public final void takeCancel() {
        super.takeCancel();
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void takeFail(TResult tResult, String str) {
        super.takeFail(tResult, str);
        toast(getString(R.string.picker_image_error));
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void takeSuccess(TResult tResult) {
        if (tResult == null) {
            toast(getString(R.string.picker_image_error));
            finish();
            return;
        }
        this.f٤٢٩٥ = tResult.getImage().getCompressPath();
        getDialogManager().अधबह();
        IFileCore core = CoreManager.getCore(IFileCore.class);
        File file = new File(tResult.getImage().getCompressPath());
        String str = ((ओथऱछ) this).TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        core.upload(file, (String) null, str, 1);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
    }
}