package com.juxiao.library_utils;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.provider.MediaStore;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.Base64;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import androidx.work.ञठऐॻ;
import com.netease.nim.uikit.robot.parser.elements.base.ElementTag;
import io.reactivex.internal.operators.observable.ॿशऔठ;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ॽएऐल.अधबह;
import ॽएऐल.ङछॿश;

@Metadata
public final class ImageUtils {
    public static final ImageUtils INSTANCE = new ImageUtils();
    private static final Canvas sCanvas = new Canvas();

    private ImageUtils() {
    }

    private final int calculateInSampleSize(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        if (i3 <= i2 && i4 <= i) {
            return 1;
        }
        int i5 = 2;
        int i6 = i3 / 2;
        int i7 = i4 / 2;
        while (i6 / i5 >= i2 && i7 / i5 >= i) {
            i5 *= 2;
        }
        return i5;
    }

    private final Bitmap createBitmapSafely(int i, int i2, Bitmap.Config config, int i3) {
        Bitmap bitmapCreateBitmap;
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(i, i2, config);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        } catch (OutOfMemoryError e) {
            e.printStackTrace();
            if (i3 > 0) {
                System.gc();
                return createBitmapSafely(i, i2, config, i3 - 1);
            }
            bitmapCreateBitmap = null;
        }
        if (bitmapCreateBitmap != null) {
            return bitmapCreateBitmap;
        }
        Intrinsics.थछबॼ("bitmap");
        throw null;
    }

    public static /* synthetic */ Bitmap generateBitmapFromText$default(ImageUtils imageUtils, Context context, String str, float f, int i, Object obj) {
        if ((i & 4) != 0) {
            f = 20.0f;
        }
        return imageUtils.generateBitmapFromText(context, str, f);
    }

    public static final void saveDecoderView2Bitmap$lambda$1(View view, File file, अधबह r5) {
        Intrinsics.checkNotNullParameter(view, "$drawView");
        Intrinsics.checkNotNullParameter(file, "$outputFile");
        Intrinsics.checkNotNullParameter(r5, "it");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Drawable background = view.getBackground();
        if (background != null) {
            background.draw(canvas);
        } else {
            canvas.drawColor(-1);
        }
        view.draw(canvas);
        try {
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            r5.onNext(file);
        } catch (IOException e) {
            e.printStackTrace();
            r5.onError(e);
        }
    }

    public final boolean addImageToGallery(String str, Context context, String str2) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str2, "mimeType");
        if (!new File(str).exists()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        }
        contentValues.put("mime_type", str2);
        contentValues.put("_data", str);
        context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        return true;
    }

    public final Bitmap convert(String str) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(str, "base64Str");
        String strSubstring = str.substring(StringsKt.पखऊय(str, ",", 0, false, 6) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        byte[] bArrDecode = Base64.decode(strSubstring, 0);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeByteArray, "decodeByteArray(...)");
        return bitmapDecodeByteArray;
    }

    public final Bitmap createBitmapFromView(View view) {
        BitmapDrawable drawable;
        Intrinsics.checkNotNullParameter(view, "view");
        if ((view instanceof ImageView) && (drawable = ((ImageView) view).getDrawable()) != null && (drawable instanceof BitmapDrawable)) {
            Bitmap bitmap = drawable.getBitmap();
            Intrinsics.checkNotNullExpressionValue(bitmap, "getBitmap(...)");
            return bitmap;
        }
        view.clearFocus();
        Bitmap bitmapCreateBitmapSafely = createBitmapSafely(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888, 1);
        Canvas canvas = sCanvas;
        synchronized (canvas) {
            canvas.setBitmap(bitmapCreateBitmapSafely);
            view.draw(canvas);
            canvas.setBitmap((Bitmap) null);
            Unit unit = Unit.ओथऱछ;
        }
        return bitmapCreateBitmapSafely;
    }

    public final Bitmap generateBitmapFromText(Context context, String str, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, ElementTag.ELEMENT_LABEL_TEXT);
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(-1);
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setAlpha(255);
        textPaint.setTextSize((int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics()));
        textPaint.setAntiAlias(true);
        textPaint.setTextAlign(Paint.Align.LEFT);
        textPaint.setStrokeWidth(5.0f);
        float f2 = (int) ((-textPaint.ascent()) + 1.0f);
        Rect rect = new Rect();
        textPaint.getTextBounds(str, 0, str.length(), rect);
        int iWidth = rect.width() + 20;
        int iMeasureText = (int) textPaint.measureText(str);
        if (iWidth > iMeasureText) {
            iWidth = iMeasureText;
        }
        StaticLayout staticLayout = new StaticLayout(str, 0, str.length(), textPaint, iMeasureText, Layout.Alignment.ALIGN_NORMAL, 2.0f, 2.0f, false);
        int iDescent = ((int) (textPaint.descent() + f2 + 3.0f)) * staticLayout.getLineCount();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, config);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        if (iWidth > 0 && iDescent > 0) {
            bitmapCreateBitmap = Bitmap.createBitmap(iWidth, iDescent, config);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0);
        staticLayout.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final ङछॿश saveDecoderView2Bitmap(File file, View view) {
        Intrinsics.checkNotNullParameter(file, "outputFile");
        Intrinsics.checkNotNullParameter(view, "drawView");
        ॿशऔठ r3 = new ॿशऔठ(new ञठऐॻ(8, view, file), 0);
        Intrinsics.checkNotNullExpressionValue(r3, "create(...)");
        return r3;
    }

    public final String convert(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }
}