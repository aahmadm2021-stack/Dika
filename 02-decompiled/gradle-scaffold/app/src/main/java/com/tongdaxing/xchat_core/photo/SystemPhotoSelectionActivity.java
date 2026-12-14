package com.tongdaxing.xchat_core.photo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.एग़ड़इ;
import androidx.fragment.app.यॿळप;
import com.luck.picture.lib.R;
import com.luck.picture.lib.basic.PictureCommonFragment;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.config.SelectorConfig;
import com.luck.picture.lib.config.SelectorProviders;
import com.luck.picture.lib.entity.LocalMedia;
import com.tongdaxing.erban.libcommon.pictureselector.SystemPhotoPickerActivity;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.util.ArrayList;
import java.util.Arrays;
import गऔथऌ.इॡॵग;
import गऔथऌ.ओथऱछ;
import गऔथऌ.ॺलऎऑ;

public class SystemPhotoSelectionActivity extends यॿळप {

    public static class SelectionFragment extends PictureCommonFragment {
        private static final int PICK = 701;
        private String phase = "picker";

        public int getResourceId() {
            return R.layout.ps_empty;
        }

        public void onActivityResult(int i, int i2, Intent intent) {
            if (i != 701) {
                super.onActivityResult(i, i2, intent);
                if (i2 != -1) {
                    onKeyBackFragmentFinish();
                    return;
                }
                return;
            }
            ArrayList stringArrayListExtra = intent == null ? null : intent.getStringArrayListExtra("photo_picker_paths");
            if (i2 != -1 || stringArrayListExtra == null || stringArrayListExtra.isEmpty()) {
                onKeyBackFragmentFinish();
                return;
            }
            int size = stringArrayListExtra.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = stringArrayListExtra.get(i3);
                i3++;
                ((PictureCommonFragment) this).selectorConfig.addSelectResult(buildLocalMedia((String) obj));
            }
            dispatchTransformResult();
        }

        public void onCompress(ArrayList<LocalMedia> arrayList) {
            this.phase = "compress";
            super.onCompress(arrayList);
        }

        public void onCrop(ArrayList<LocalMedia> arrayList) {
            this.phase = "crop";
            super.onCrop(arrayList);
        }

        public void onExitPictureSelector() {
            dismissLoading();
            requireActivity().finish();
            SelectorProviders.getInstance().destroy();
        }

        public void onSaveInstanceState(Bundle bundle) {
            super/*androidx.fragment.app.Fragment*/.onSaveInstanceState(bundle);
            bundle.putParcelableArrayList("selected", ((PictureCommonFragment) this).selectorConfig.getSelectedResult());
            bundle.putString("phase", this.phase);
        }

        public void onViewCreated(View view, Bundle bundle) {
            super.onViewCreated(view, bundle);
            if (bundle == null) {
                Intent intent = requireActivity().getIntent();
                startActivityForResult(SystemPhotoPickerActivity.क़ॾऌॡ(intent.getIntExtra("max", 1), requireContext(), intent.getBooleanExtra("video", false), intent.getBooleanExtra("gif", false)), 701);
                return;
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("selected");
            if (parcelableArrayList != null) {
                ((PictureCommonFragment) this).selectorConfig.addAllSelectResult(parcelableArrayList);
            }
            String string = bundle.getString("phase", "picker");
            this.phase = string;
            if ("compress".equals(string)) {
                onCompress(((PictureCommonFragment) this).selectorConfig.getSelectedResult());
            }
        }
    }

    public static void start(Context context, int i, boolean z, boolean z2, boolean z3, int i2, int i3, String str) {
        Intent intentPutExtra = new Intent(context, SystemPhotoSelectionActivity.class).putExtra("max", Math.max(1, i)).putExtra("video", z).putExtra("gif", z2).putExtra("compress", z3).putExtra("cropX", i2).putExtra("cropY", i3).putExtra("tag", str);
        if (!(context instanceof Activity)) {
            intentPutExtra.addFlags(268435456);
        }
        context.startActivity(intentPutExtra);
    }

    public void onBackPressed() {
        SelectionFragment selectionFragment = getSupportFragmentManager().सग़मब(android.R.id.content);
        if (selectionFragment instanceof SelectionFragment) {
            selectionFragment.onKeyBackFragmentFinish();
        } else {
            super/*androidx.activity.अधबह*/.onBackPressed();
        }
    }

    public void onCreate(Bundle bundle) {
        SelectorConfig selectorConfig = new SelectorConfig();
        Intent intent = getIntent();
        boolean booleanExtra = intent.getBooleanExtra("video", false);
        selectorConfig.chooseMode = booleanExtra ? SelectMimeType.ofVideo() : SelectMimeType.ofImage();
        int intExtra = intent.getIntExtra("max", 1);
        selectorConfig.maxSelectNum = intExtra;
        selectorConfig.maxVideoSelectNum = intExtra;
        selectorConfig.selectionMode = intExtra == 1 ? 1 : 2;
        selectorConfig.language = ओथऱछ.ओथऱछ(this);
        selectorConfig.isGif = intent.getBooleanExtra("gif", false);
        selectorConfig.isOpenClickSound = false;
        selectorConfig.isCameraRotateImage = false;
        if (intent.getBooleanExtra("compress", false)) {
            selectorConfig.compressFileEngine = ओथऱछ.ओथऱछ;
            selectorConfig.isCompressEngine = true;
        }
        if (intent.getIntExtra("cropX", 0) > 0 && intent.getIntExtra("cropY", 0) > 0) {
            इॡॵग r7 = ॺलऎऑ.ओथऱछ;
            int intExtra2 = intent.getIntExtra("cropX", 1);
            int intExtra3 = intent.getIntExtra("cropY", 1);
            r7.ओथऱछ = intExtra2;
            r7.षग़य़ख = intExtra3;
            selectorConfig.cropFileEngine = r7;
            selectorConfig.skipCropList.addAll(Arrays.asList(new String[]{"image/gif", "image/webp"}));
        }
        PhotoCoreImpl photoCoreImpl = (PhotoCoreImpl) CoreManager.getCore(IPhotoCore.class);
        String stringExtra = intent.getStringExtra("tag");
        selectorConfig.onResultCallListener = booleanExtra ? photoCoreImpl.getVideoResultListener(stringExtra) : photoCoreImpl.getResultListener(stringExtra);
        SelectorProviders.getInstance().addSelectorConfigQueue(selectorConfig);
        super.onCreate(bundle);
        if (bundle == null) {
            एग़ड़इ supportFragmentManager = getSupportFragmentManager();
            androidx.fragment.app.ओथऱछ r9 = android.support.v4.media.session.इॡॵग.ॺलऎऑ(supportFragmentManager, supportFragmentManager);
            r9.ॺलऎऑ(android.R.id.content, new SelectionFragment(), (String) null, 1);
            r9.रझॵऋ(false);
        }
    }
}