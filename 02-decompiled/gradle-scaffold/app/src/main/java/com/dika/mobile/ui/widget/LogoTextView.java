package com.dika.mobile.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.helpers.ञड़ख़ॡ;
import रॾकङ.षग़य़ख;

@Metadata
public final class LogoTextView extends AppCompatTextView {

    public final boolean f٧٠٧٣;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogoTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, षग़य़ख.ऍरछय);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.f٧٠٧٣ = typedArrayObtainStyledAttributes.getBoolean(0, false);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (!ञड़ख़ॡ.अरचॶ(context) || this.f٧٠٧٣) {
            setTypeface(Typeface.createFromAsset(context.getAssets(), "enterFont/logotff.ttf"));
        } else {
            setTypeface(Typeface.create("sans-serif-black", 0));
        }
    }
}