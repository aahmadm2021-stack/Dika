package com.dika.mobile.ui.widget;

import com.dika.mobile.R;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.AbstractC١٢٩٥;
import com.bumptech.glide.AbstractC١٤٣٤;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import p٠٩٠.RunnableC٢٩٠٢;
import रॾकङ.षग़य़ख;

@Metadata
public final class PrettyIDView extends AppCompatTextView {

    public final Handler f٧٠٨٥;

    public final Paint f٧٠٨٦;

    public final float f٧٠٨٧;

    public final RunnableC٢٩٠٢ f٧٠٨٨;

    public LinearGradient f٧٠٨٩;

    public final float f٧٠٩٠;

    public final Matrix f٧٠٩١;

    public final float f٧٠٩٢;

    public float f٧٠٩٣;

    public final long f٧٠٩٤;

    public float f٧٠٩٥;

    public final int f٧٠٩٦;

    public final boolean f٧٠٩٧;

    public boolean f٧٠٩٨;

    public boolean f٧٠٩٩;

    public final int f٧١٠٠;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrettyIDView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f٧٠٩٦ = -16777216;
        this.f٧١٠٠ = -1;
        this.f٧٠٩٢ = 80.0f;
        this.f٧٠٩٤ = 20L;
        this.f٧٠٨٧ = 1.0f;
        this.f٧٠٩٠ = 10.0f;
        this.f٧٠٨٥ = new Handler(Looper.getMainLooper());
        this.f٧٠٩١ = new Matrix();
        this.f٧٠٩٨ = true;
        this.f٧٠٨٦ = new Paint(1);
        setLayerType(1, (Paint) null);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, षग़य़ख.घसथॼ);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.f٧٠٩٦ = typedArrayObtainStyledAttributes.getColor(2, -16777216);
            this.f٧١٠٠ = typedArrayObtainStyledAttributes.getColor(0, -1);
            this.f٧٠٩٧ = typedArrayObtainStyledAttributes.getBoolean(1, false);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f٧٠٨٨ = new RunnableC٢٩٠٢(this, 14);
    }

    public static /* synthetic */ void m٦٥٣٩(PrettyIDView prettyIDView, Long l, boolean z, Integer num, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        prettyIDView.m٦٥٤١(l, z, num, false);
    }

    public static String m٦٥٤٠(long j, boolean z) {
        if (!z) {
            return String.valueOf(j);
        }
        return new Regex(".").replace(String.valueOf(j), "*");
    }

    public final boolean isFocused() {
        return true;
    }

    public final void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        boolean z = getVisibility() == 0;
        this.f٧٠٩٨ = z;
        if (this.f٧٠٩٩ && z) {
            Handler handler = this.f٧٠٨٥;
            RunnableC٢٩٠٢ r1 = this.f٧٠٨٨;
            handler.removeCallbacks(r1);
            handler.post(r1);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView
    public final void onDetachedFromWindow() {
        this.f٧٠٨٥.removeCallbacks(this.f٧٠٨٨);
        invalidate();
        super.onDetachedFromWindow();
    }

    public final void onDraw(Canvas canvas) throws ClassCastException {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        getPaint().setShader((Shader) null);
        super/*android.view.View*/.onDraw(canvas);
        if (!this.f٧٠٩٩ || !this.f٧٠٩٨ || this.f٧٠٨٩ == null || getLayout() == null) {
            return;
        }
        CharSequence text = getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() > 0) {
            Layout layout = getLayout();
            Intrinsics.ञड़ख़ॡ(layout);
            String string = getText().toString();
            float lineLeft = layout.getLineLeft(0) + getTotalPaddingLeft();
            float lineBaseline = layout.getLineBaseline(0) + getTotalPaddingTop();
            Matrix matrix = this.f٧٠٩١;
            matrix.reset();
            float f = this.f٧٠٩٠;
            matrix.postRotate(f);
            float f2 = this.f٧٠٩٥;
            double d = f;
            matrix.postTranslate(f2, (((float) Math.sin((float) Math.toRadians(d))) / ((float) Math.cos((float) Math.toRadians(d)))) * f2);
            LinearGradient linearGradient = this.f٧٠٨٩;
            if (linearGradient != null) {
                linearGradient.setLocalMatrix(matrix);
            }
            Paint paint = this.f٧٠٨٦;
            paint.set(getPaint());
            paint.setColor(-1);
            paint.setShader(this.f٧٠٨٩);
            canvas.drawText(string, lineLeft, lineBaseline, paint);
        }
    }

    public final void onFocusChanged(boolean z, int i, Rect rect) {
        if (z) {
            super/*android.view.View*/.onFocusChanged(z, i, rect);
        }
    }

    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super/*android.view.View*/.onSizeChanged(i, i2, i3, i4);
        double d = this.f٧٠٩٠;
        this.f٧٠٩٣ = Math.abs((((float) Math.sin((float) Math.toRadians(d))) / ((float) Math.cos((float) Math.toRadians(d)))) * i2) + i;
        this.f٧٠٩٥ = -this.f٧٠٩٢;
        this.f٧٠٨٩ = new LinearGradient(0.0f, 0.0f, getWidth(), 0.0f, new int[]{-43434, -8951, -8519688, -12039681, -9032705}, (float[]) null, Shader.TileMode.REPEAT);
    }

    public final void onVisibilityChanged(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "changedView");
        super/*android.view.View*/.onVisibilityChanged(view, i);
        boolean z = i == 0;
        this.f٧٠٩٨ = z;
        if (this.f٧٠٩٩) {
            RunnableC٢٩٠٢ r3 = this.f٧٠٨٨;
            Handler handler = this.f٧٠٨٥;
            if (z) {
                handler.removeCallbacks(r3);
                handler.post(r3);
            } else {
                handler.removeCallbacks(r3);
                invalidate();
            }
        }
    }

    public final void onWindowFocusChanged(boolean z) {
        if (z) {
            super/*android.view.View*/.onWindowFocusChanged(z);
        }
    }

    public final void setShimmerEnabled(boolean z) {
        if (z == this.f٧٠٩٩) {
            return;
        }
        this.f٧٠٩٩ = z;
        RunnableC٢٩٠٢ r0 = this.f٧٠٨٨;
        Handler handler = this.f٧٠٨٥;
        float f = this.f٧٠٩٢;
        if (z) {
            this.f٧٠٩٥ = -f;
            handler.removeCallbacks(r0);
            handler.post(r0);
        } else {
            handler.removeCallbacks(r0);
            this.f٧٠٩٥ = -f;
            getPaint().setShader((Shader) null);
            invalidate();
        }
    }

    /* JADX WARN: Code duplicated, block: B:93:0x02c9  */
    public final void m٦٥٤١(Long l, boolean z, Integer num, boolean z2) {
        Integer num2;
        boolean z3 = this.f٧٠٩٧;
        if (!z || num == null) {
            num2 = null;
        } else if (z3) {
            if (num.intValue() == -2) {
                num2 = null;
            } else if (num.intValue() == -1) {
                num2 = R.drawable.o2;
            } else if (new IntRange(0, 9, 1).षग़य़ख(num.intValue())) {
                num2 = null;
            } else if (new IntRange(10, 12, 1).षग़य़ख(num.intValue())) {
                num2 = R.drawable.o3;
            } else if (new IntRange(13, 15, 1).षग़य़ख(num.intValue())) {
                num2 = R.drawable.o7;
            } else if (new IntRange(16, 18, 1).षग़य़ख(num.intValue())) {
                num2 = R.drawable.o8;
            } else if (new IntRange(19, 20, 1).षग़य़ख(num.intValue())) {
                num2 = R.drawable.o9;
            } else if (new IntRange(21, 23, 1).षग़य़ख(num.intValue())) {
                num2 = R.drawable.o_;
            } else if (new IntRange(24, 29, 1).षग़य़ख(num.intValue())) {
                num2 = R.drawable.oa;
            } else if (new IntRange(30, 37, 1).षग़य़ख(num.intValue())) {
                num2 = R.drawable.ob;
            } else if (new IntRange(38, 43, 1).षग़य़ख(num.intValue())) {
                num2 = R.drawable.oc;
            } else if (new IntRange(44, 51, 1).षग़य़ख(num.intValue())) {
                num2 = R.drawable.od;
            } else if (new IntRange(52, 58, 1).षग़य़ख(num.intValue())) {
                num2 = R.drawable.o4;
            } else {
                num2 = new IntRange(59, 70, 1).षग़य़ख(num.intValue()) ? R.drawable.o5 : R.drawable.o6;
            }
        } else if (num.intValue() == -2) {
            num2 = null;
        } else if (num.intValue() == -1) {
            num2 = R.drawable.np;
        } else if (new IntRange(0, 9, 1).षग़य़ख(num.intValue())) {
            num2 = null;
        } else if (new IntRange(10, 12, 1).षग़य़ख(num.intValue())) {
            num2 = R.drawable.nq;
        } else if (new IntRange(13, 15, 1).षग़य़ख(num.intValue())) {
            num2 = R.drawable.nu;
        } else if (new IntRange(16, 18, 1).षग़य़ख(num.intValue())) {
            num2 = R.drawable.nv;
        } else if (new IntRange(19, 20, 1).षग़य़ख(num.intValue())) {
            num2 = R.drawable.nw;
        } else if (new IntRange(21, 23, 1).षग़य़ख(num.intValue())) {
            num2 = R.drawable.nx;
        } else if (new IntRange(24, 29, 1).षग़य़ख(num.intValue())) {
            num2 = R.drawable.ny;
        } else if (new IntRange(30, 37, 1).षग़य़ख(num.intValue())) {
            num2 = R.drawable.nz;
        } else if (new IntRange(38, 43, 1).षग़य़ख(num.intValue())) {
            num2 = R.drawable.o0;
        } else if (new IntRange(44, 51, 1).षग़य़ख(num.intValue())) {
            num2 = R.drawable.o1;
        } else if (new IntRange(52, 58, 1).षग़य़ख(num.intValue())) {
            num2 = R.drawable.nr;
        } else {
            num2 = new IntRange(59, 70, 1).षग़य़ख(num.intValue()) ? R.drawable.ns : R.drawable.nt;
        }
        if (num2 != null) {
            int iIntValue = num2.intValue();
            if (l != null) {
                setText(String.valueOf(m٦٥٤٠(l.longValue(), z2)));
            }
            setBackgroundResource(iIntValue);
            setTextColor(this.f٧١٠٠);
            this.f٧٠٩٩ = false;
            return;
        }
        if (num != null && num.intValue() == -2) {
            if (l != null) {
                setText(String.valueOf(m٦٥٤٠(l.longValue(), z2)));
            }
            setTextColor(this.f٧٠٩٦);
            setShimmerEnabled(true);
            setTypeface(Typeface.defaultFromStyle(1));
            Drawable drawable = AbstractC١٤٣٤.m٣٩٣٩(getContext(), R.mipmap.a6e);
            int i = (int) ((z3 ? 14 : 18) * getResources().getDisplayMetrics().density);
            if (drawable != null) {
                drawable.setBounds(0, 0, i, i);
            }
            setCompoundDrawables(drawable, null, null, null);
            setCompoundDrawablePadding(AbstractC١٢٩٥.m٣٥١١(2.0f));
        } else {
            if (l != null) {
                setText("ID:" + m٦٥٤٠(l.longValue(), z2));
            }
            setTextColor(this.f٧٠٩٦);
            this.f٧٠٩٩ = false;
        }
        setBackgroundResource(0);
        setPadding(0, 0, 0, 0);
    }
}