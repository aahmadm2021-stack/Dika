package com.turingfd.sdk.pri_mini;

import com.yalantis.ucrop.view.CropImageView;

public final class Peach extends Norma {
    public int a = 0;
    public float b = CropImageView.DEFAULT_ASPECT_RATIO;
    public float c = CropImageView.DEFAULT_ASPECT_RATIO;
    public float d = CropImageView.DEFAULT_ASPECT_RATIO;
    public float e = CropImageView.DEFAULT_ASPECT_RATIO;

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٣٩ r4) {
        r4.m١٦٤(this.a, 0);
        r4.m١٦٢(this.b, 1);
        r4.m١٦٢(this.c, 2);
        float f = this.d;
        if (f != CropImageView.DEFAULT_ASPECT_RATIO) {
            r4.m١٦٢(f, 3);
        }
        float f2 = this.e;
        if (f2 != CropImageView.DEFAULT_ASPECT_RATIO) {
            r4.m١٦٢(f2, 4);
        }
    }

    @Override // com.turingfd.sdk.pri_mini.Norma
    public void a(C٠٠٥٧ r5) {
        this.a = r5.m٢٤٣(this.a, 0, true);
        this.b = r5.m٢٣٥(this.b, 1, true);
        this.c = r5.m٢٣٥(this.c, 2, true);
        this.d = r5.m٢٣٥(this.d, 3, false);
        this.e = r5.m٢٣٥(this.e, 4, false);
    }
}