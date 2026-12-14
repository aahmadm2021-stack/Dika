package com.tongdaxing.erban.libcommon.pictureselector;

import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.activity.result.इॡॵग;
import androidx.activity.result.ङछॿश;
import androidx.activity.result.षग़य़ख;
import androidx.fragment.app.टभॼध;
import androidx.fragment.app.यॿळप;
import androidx.lifecycle.उऌमड़;
import androidx.lifecycle.ऊॽऄर;
import androidx.lifecycle.ओथऱछ;
import androidx.lifecycle.थणतख़;
import androidx.lifecycle.ॵडवऎ;
import com.google.firebase.messaging.C٠٠٥١;
import com.luck.picture.lib.config.PictureMimeType;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.team.viewholder.TeamMemberHolder;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.tongdaxing.erban.libcommon.pictureselector.SystemPhotoPickerActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.छऎएध;
import kotlin.jvm.internal.रझॵऋ;
import ईगॶम.ञड़ख़ॡ;
import ञड़ख़ॡ.ईॽॺड;
import ञड़ख़ॡ.ॺलऎऑ;

public class SystemPhotoPickerActivity extends यॿळप {

    public static final /* synthetic */ int f٢٠٨١ = 0;

    public C٠٧٦١ f٢٠٨٢;

    public View f٢٠٨٣;

    public static class C٠٧٦١ extends ओथऱछ {

        public boolean f٢٠٨٤;

        public final ExecutorService f٢٠٨٥;

        public final ॵडवऎ f٢٠٨٦;

        public ArrayList f٢٠٨٧;

        public C٠٧٦١(Application application) {
            super(application);
            this.f٢٠٨٦ = new ॵडवऎ();
            this.f٢٠٨٥ = Executors.newSingleThreadExecutor();
        }

        public final void onCleared() {
            this.f٢٠٨٥.shutdownNow();
        }
    }

    public static File m٢٧١٢(Application application, Uri uri, String str) throws IOException {
        File file = new File(application.getFilesDir(), "selected_media");
        if (!file.isDirectory() && !file.mkdirs()) {
            throw new IOException("无法创建媒体目录");
        }
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
        if (extensionFromMimeType == null) {
            extensionFromMimeType = "bin";
        }
        File fileCreateTempFile = File.createTempFile("selected_", FileAttachment.KEY_DOT.concat(extensionFromMimeType), file);
        try {
            InputStream inputStreamOpenInputStream = application.getContentResolver().openInputStream(uri);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    if (inputStreamOpenInputStream == null) {
                        throw new IOException("无法读取所选媒体");
                    }
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int i = inputStreamOpenInputStream.read(bArr);
                        if (i == -1) {
                            if (fileCreateTempFile.length() == 0) {
                                throw new IOException("所选媒体为空");
                            }
                            fileOutputStream.close();
                            inputStreamOpenInputStream.close();
                            return fileCreateTempFile;
                        }
                        if (Thread.currentThread().isInterrupted()) {
                            throw new IOException("已取消媒体读取");
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (Exception e) {
            fileCreateTempFile.delete();
            throw new IOException(e);
        }
    }

    public static Intent m٢٧١٣(int i, Context context, boolean z, boolean z2) {
        return new Intent(context, SystemPhotoPickerActivity.class).putExtra("max", Math.max(1, i)).putExtra(PictureMimeType.MIME_TYPE_PREFIX_VIDEO, z).putExtra("gif", z2);
    }

    public final void onCreate(Bundle bundle) throws IllegalArgumentException {
        इॡॵग r0;
        super.onCreate(bundle);
        FrameLayout frameLayout = new FrameLayout(this);
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_progress_dialog, frameLayout, false);
        this.f٢٠٨٣ = viewInflate;
        viewInflate.findViewById(R.id.loading_progress).setIndeterminate(true);
        frameLayout.addView(this.f٢٠٨٣);
        setContentView(frameLayout);
        Intrinsics.checkNotNullParameter(this, TeamMemberHolder.OWNER);
        ऊॽऄर viewModelStore = getViewModelStore();
        Intrinsics.checkNotNullParameter(this, TeamMemberHolder.OWNER);
        उऌमड़ defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        Intrinsics.checkNotNullParameter(this, TeamMemberHolder.OWNER);
        ञड़ख़ॡ defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        Intrinsics.checkNotNullParameter(viewModelStore, "store");
        Intrinsics.checkNotNullParameter(defaultViewModelProviderFactory, "factory");
        Intrinsics.checkNotNullParameter(defaultViewModelCreationExtras, "defaultCreationExtras");
        C٠٠٥١ r5 = new C٠٠٥١(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
        Intrinsics.checkNotNullParameter(C٠٧٦١.class, "modelClass");
        Intrinsics.checkNotNullParameter(C٠٧٦١.class, "<this>");
        रझॵऋ r1 = छऎएध.ओथऱछ(C٠٧٦١.class);
        Intrinsics.checkNotNullParameter(r1, "modelClass");
        Intrinsics.checkNotNullParameter(r1, "modelClass");
        String str = r1.षग़य़ख();
        if (str == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        C٠٧٦١ r2 = r5.m١١٤(r1, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        this.f٢٠٨٢ = r2;
        this.f٢٠٨٣.setVisibility(r2.f٢٠٨٤ ? 0 : 8);
        int intExtra = getIntent().getIntExtra("max", 1);
        boolean booleanExtra = getIntent().getBooleanExtra(PictureMimeType.MIME_TYPE_PREFIX_VIDEO, false);
        if (intExtra > 1) {
            final int i = 0;
            r0 = registerForActivityResult(new ञड़ख़ॡ.ञड़ख़ॡ(intExtra), new षग़य़ख(this) { // from class: गऔथऌ.ईॽॺड

                public final /* synthetic */ SystemPhotoPickerActivity f٢٥٢٣;

                {
                    this.f٢٥٢٣ = this;
                }

                public final void onActivityResult(Object obj) {
                    SystemPhotoPickerActivity systemPhotoPickerActivity = this.f٢٥٢٣;
                    switch (i) {
                        case 0:
                            int i2 = SystemPhotoPickerActivity.f٢٠٨١;
                            systemPhotoPickerActivity.m٢٧١٤((List) obj);
                            break;
                        default:
                            Uri uri = (Uri) obj;
                            int i3 = SystemPhotoPickerActivity.f٢٠٨١;
                            systemPhotoPickerActivity.getClass();
                            systemPhotoPickerActivity.m٢٧١٤(uri == null ? Collections.EMPTY_LIST : Collections.singletonList(uri));
                            break;
                    }
                }
            });
        } else {
            final int i2 = 1;
            r0 = registerForActivityResult(new टभॼध(1), new षग़य़ख(this) { // from class: गऔथऌ.ईॽॺड

                public final /* synthetic */ SystemPhotoPickerActivity f٢٥٢٣;

                {
                    this.f٢٥٢٣ = this;
                }

                public final void onActivityResult(Object obj) {
                    SystemPhotoPickerActivity systemPhotoPickerActivity = this.f٢٥٢٣;
                    switch (i2) {
                        case 0:
                            int i3 = SystemPhotoPickerActivity.f٢٠٨١;
                            systemPhotoPickerActivity.m٢٧١٤((List) obj);
                            break;
                        default:
                            Uri uri = (Uri) obj;
                            int i4 = SystemPhotoPickerActivity.f٢٠٨١;
                            systemPhotoPickerActivity.getClass();
                            systemPhotoPickerActivity.m٢٧١٤(uri == null ? Collections.EMPTY_LIST : Collections.singletonList(uri));
                            break;
                    }
                }
            });
        }
        this.f٢٠٨٢.f٢٠٨٦.इॡॵग(this, new थणतख़() { // from class: गऔथऌ.रझॵऋ
            public final void onChanged(Object obj) {
                ArrayList arrayList = (ArrayList) obj;
                SystemPhotoPickerActivity systemPhotoPickerActivity = this.f٢٥٢٦;
                systemPhotoPickerActivity.f٢٠٨٣.setVisibility(8);
                if (arrayList.isEmpty()) {
                    Toast.makeText(systemPhotoPickerActivity, R.string.photo_picker_failed, 1).show();
                    systemPhotoPickerActivity.setResult(0);
                } else {
                    systemPhotoPickerActivity.setResult(-1, new Intent().setData(Uri.fromFile(new File((String) arrayList.get(0)))).putStringArrayListExtra("photo_picker_paths", arrayList));
                }
                systemPhotoPickerActivity.finish();
            }
        });
        if (bundle != null) {
            if (this.f٢٠٨٢.f٢٠٨٤ || !bundle.containsKey("uris")) {
                return;
            }
            m٢٧١٤(bundle.getParcelableArrayList("uris"));
            return;
        }
        try {
            ॺलऎऑ r7 = ॺलऎऑ.ओथऱछ;
            ईॽॺड r3 = booleanExtra ? ईॽॺड.ओथऱछ : ञड़ख़ॡ.इॡॵग.ओथऱछ;
            Intrinsics.checkNotNullParameter(r3, "mediaType");
            ङछॿश r4 = new ङछॿश();
            r4.ओथऱछ = r7;
            Intrinsics.checkNotNullParameter(r3, "<set-?>");
            r4.ओथऱछ = r3;
            r0.ओथऱछ(r4);
        } catch (ActivityNotFoundException unused) {
            this.f٢٠٨٢.f٢٠٨٦.छकवध(new ArrayList());
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        super/*androidx.activity.अधबह*/.onSaveInstanceState(bundle);
        ArrayList arrayList = this.f٢٠٨٢.f٢٠٨٧;
        if (arrayList != null) {
            bundle.putParcelableArrayList("uris", arrayList);
        }
    }

    public final void m٢٧١٤(final List list) {
        int intExtra = getIntent().getIntExtra("max", 1);
        if (list == null || list.isEmpty()) {
            setResult(0);
            finish();
            return;
        }
        if (list.size() > intExtra) {
            Toast.makeText(this, getString(R.string.photo_picker_limit, new Object[]{Integer.valueOf(intExtra)}), 1).show();
            finish();
            return;
        }
        this.f٢٠٨٣.setVisibility(0);
        final C٠٧٦١ r0 = this.f٢٠٨٢;
        final boolean booleanExtra = getIntent().getBooleanExtra(PictureMimeType.MIME_TYPE_PREFIX_VIDEO, false);
        final boolean booleanExtra2 = getIntent().getBooleanExtra("gif", false);
        if (r0.f٢٠٨٤) {
            return;
        }
        r0.f٢٠٨٤ = true;
        r0.f٢٠٨٧ = new ArrayList(list);
        r0.f٢٠٨٥.execute(new Runnable() { // from class: गऔथऌ.ॿशऔठ
            public final void run() throws IOException {
                List list2 = list;
                SystemPhotoPickerActivity.C٠٧٦١ r2 = r0;
                r2.getClass();
                Application application = ((ओथऱछ) r2).ओथऱछ;
                ArrayList arrayList = new ArrayList();
                try {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Uri uri = (Uri) it.next();
                            Intrinsics.ॺलऎऑ(application, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
                            String type = application.getContentResolver().getType(uri);
                            if (type == null) {
                                break;
                            }
                            if (!type.startsWith(booleanExtra ? "video/" : "image/") || (!booleanExtra2 && "image/gif".equals(type))) {
                                break;
                            }
                            Intrinsics.ॺलऎऑ(application, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
                            arrayList.add(SystemPhotoPickerActivity.m٢٧١٢(application, uri, type).getAbsolutePath());
                        }
                        r2.f٢٠٨٦.ळउॷठ(arrayList);
                        return;
                    }
                    throw new IOException("不支持的媒体类型");
                } catch (Exception unused) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        new File((String) obj).delete();
                    }
                    arrayList.clear();
                }
            }
        });
    }
}