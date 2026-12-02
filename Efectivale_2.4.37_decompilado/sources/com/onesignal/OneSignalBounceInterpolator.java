package com.onesignal;

import android.view.animation.Interpolator;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
