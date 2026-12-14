package com.juxiao.screen;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.ॺलऎऑ;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.ढऒॶख़;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ॺटॸऎ;

@Metadata
public final class ConstraintRootView extends ConstraintLayout implements InterfaceC٠٤٢٥ {

    public int f١٢٣٧;

    public InterfaceC٠٤٢٤ f١٢٣٨;

    public boolean f١٢٣٩;

    public int f١٢٤٠;

    public boolean f١٢٤١;

    public final Object f١٢٤٢;

    public final int f١٢٤٣;

    public InterfaceC٠٤٢٣ f١٢٤٤;

    public int f١٢٤٥;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintRootView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "resources");
        this.f١٢٤٣ = resources.getDisplayMetrics().widthPixels;
        this.f١٢٤٢ = ॺटॸऎ.ओथऱछ(LazyThreadSafetyMode.NONE, new Function0<ValueAnimator>() { // from class: com.juxiao.screen.ConstraintRootView$mEndAnimator$2
            public final ValueAnimator m٩٦٣invoke() {
                return ValueAnimator.ofFloat(new float[]{0.0f, 1.0f}).setDuration(200L);
            }
        });
        getMEndAnimator().addUpdateListener(new ढऒॶख़(this, 5));
        getMEndAnimator().addListener(new ॺलऎऑ(this, 5));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.ॿशऔठ] */
    private final ValueAnimator getMEndAnimator() {
        return (ValueAnimator) this.f١٢٤٢.getValue();
    }

    public int getClearSide() {
        return this.f١٢٣٧;
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        InterfaceC٠٤٢٣ r0 = this.f١٢٤٤;
        if (r0 == null) {
            return super/*android.view.View*/.onTouchEvent(motionEvent);
        }
        if (!r0.mo٣٦٧٨()) {
            int x = (int) motionEvent.getX();
            int action = motionEvent.getAction() & 255;
            if (action == 0) {
                this.f١٢٣٩ = getMEndAnimator().isRunning();
                this.f١٢٤٥ = x;
            } else if (action == 2 && m٩٦١(this.f١٢٤٥, x) && !this.f١٢٣٩) {
                this.f١٢٤١ = true;
                return true;
            }
        }
        return super/*android.view.ViewGroup*/.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x006c  */
    /* JADX WARN: Code duplicated, block: B:35:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int iAbs;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        InterfaceC٠٤٢٣ r0 = this.f١٢٤٤;
        if (r0 == null) {
            return super/*android.view.View*/.onTouchEvent(motionEvent);
        }
        if (!r0.mo٣٦٧٨()) {
            int x = (int) motionEvent.getX();
            int i3 = x - this.f١٢٤٥;
            int action = motionEvent.getAction() & 255;
            int i4 = this.f١٢٤٣;
            if (action == 1) {
                if (m٩٦١(this.f١٢٤٥, x) && this.f١٢٤١) {
                    iAbs = Math.abs(i3);
                    if (this.f١٢٣٧ == 1) {
                        i = iAbs - 50;
                    } else {
                        i = i4 - (iAbs - 50);
                    }
                    this.f١٢٤٥ = i;
                    int iAbs2 = Math.abs(i3);
                    i2 = this.f١٢٣٧;
                    if (i2 != 1 && iAbs2 > i4 / 3) {
                        this.f١٢٤٠ = i4;
                    } else if (i2 == 0 && iAbs2 > i4 / 3) {
                        this.f١٢٤٠ = 0;
                    }
                    getMEndAnimator().start();
                }
            } else if (action != 2) {
                if (action == 5) {
                    if (m٩٦١(this.f١٢٤٥, x)) {
                        iAbs = Math.abs(i3);
                        if (this.f١٢٣٧ == 1) {
                            i = iAbs - 50;
                        } else {
                            i = i4 - (iAbs - 50);
                        }
                        this.f١٢٤٥ = i;
                        int iAbs3 = Math.abs(i3);
                        i2 = this.f١٢٣٧;
                        if (i2 != 1) {
                            if (i2 == 0) {
                                this.f١٢٤٠ = 0;
                            }
                        } else if (i2 == 0) {
                            this.f١٢٤٠ = 0;
                        }
                        getMEndAnimator().start();
                    }
                }
            } else if (m٩٦١(this.f١٢٤٥, x) && this.f١٢٤١) {
                int iAbs4 = Math.abs(i3);
                int i5 = this.f١٢٣٧ == 1 ? iAbs4 - 50 : i4 - (iAbs4 - 50);
                if (getClearSide() == 0) {
                    r0.mo٣٦٨٢(i5);
                }
                com.google.android.material.internal.ओथऱछ r1 = this.f١٢٣٨;
                if (r1 != null) {
                    r1.जरॽऎ(i5);
                }
                return true;
            }
        }
        return super/*android.view.View*/.onTouchEvent(motionEvent);
    }

    @Override // com.juxiao.screen.InterfaceC٠٤٢٥
    public void setClearSide(int i) {
        this.f١٢٣٧ = i;
    }

    @Override // com.juxiao.screen.InterfaceC٠٤٢٥
    public void setIClearEvent(InterfaceC٠٤٢٣ r1) {
        this.f١٢٤٤ = r1;
    }

    @Override // com.juxiao.screen.InterfaceC٠٤٢٥
    public void setIPositionCallBack(InterfaceC٠٤٢٤ r1) {
        this.f١٢٣٨ = r1;
    }

    public final boolean m٩٦١(int i, int i2) {
        if (this.f١٢٣٧ == 1) {
            return i2 - i > 50;
        }
        return i - i2 > 50;
    }

    public final void m٩٦٢() {
        this.f١٢٣٨ = null;
        this.f١٢٤٤ = null;
        getMEndAnimator().removeAllUpdateListeners();
        getMEndAnimator().removeAllListeners();
        getMEndAnimator().end();
        getMEndAnimator().cancel();
    }

    private static /* synthetic */ void getMOrientation$annotations() {
    }
}