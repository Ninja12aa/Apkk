package com.genexus.android.core.usercontrols.image;

/* loaded from: classes.dex */
public class a implements b {
    @Override // com.genexus.android.core.usercontrols.image.b
    public double a(double d10, double d11, double d12, double d13) {
        double d14;
        double d15 = d10 / (d13 / 2.0d);
        double d16 = d12 / 2.0d;
        if (d15 < 1.0d) {
            d14 = d16 * d15 * d15 * d15;
        } else {
            double d17 = d15 - 2.0d;
            d14 = d16 * ((d17 * d17 * d17) + 2.0d);
        }
        return d14 + d11;
    }

    @Override // com.genexus.android.core.usercontrols.image.b
    public double b(double d10, double d11, double d12, double d13) {
        double d14 = (d10 / d13) - 1.0d;
        return (d12 * ((d14 * d14 * d14) + 1.0d)) + d11;
    }
}
