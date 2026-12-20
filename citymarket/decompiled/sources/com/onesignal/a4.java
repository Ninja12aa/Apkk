package com.onesignal;

import android.view.animation.Interpolator;

/* loaded from: classes3.dex */
class a4 implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    private double f24917a;

    /* renamed from: b, reason: collision with root package name */
    private double f24918b;

    a4(double d10, double d11) {
        this.f24917a = d10;
        this.f24918b = d11;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f10) {
        return (float) ((Math.pow(2.718281828459045d, (-f10) / this.f24917a) * (-1.0d) * Math.cos(this.f24918b * f10)) + 1.0d);
    }
}
