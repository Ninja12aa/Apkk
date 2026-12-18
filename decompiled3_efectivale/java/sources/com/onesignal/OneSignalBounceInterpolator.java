package com.onesignal;

import android.view.animation.Interpolator;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class OneSignalBounceInterpolator implements Interpolator {
    private double mAmplitude;
    private double mFrequency;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OneSignalBounceInterpolator(double d6, double d7) {
        this.mAmplitude = d6;
        this.mFrequency = d7;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f6) {
        return (float) ((Math.pow(2.718281828459045d, (-f6) / this.mAmplitude) * (-1.0d) * Math.cos(this.mFrequency * f6)) + 1.0d);
    }
}
