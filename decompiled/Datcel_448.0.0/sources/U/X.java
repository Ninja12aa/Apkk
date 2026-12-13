package U;

import android.view.animation.Interpolator;

/* loaded from: classes.dex */
public abstract class X {

    /* renamed from: a, reason: collision with root package name */
    public final int f6651a;

    /* renamed from: b, reason: collision with root package name */
    public float f6652b;

    /* renamed from: c, reason: collision with root package name */
    public final Interpolator f6653c;

    /* renamed from: d, reason: collision with root package name */
    public final long f6654d;

    public X(int i9, Interpolator interpolator, long j9) {
        this.f6651a = i9;
        this.f6653c = interpolator;
        this.f6654d = j9;
    }

    public long a() {
        return this.f6654d;
    }

    public float b() {
        Interpolator interpolator = this.f6653c;
        return interpolator != null ? interpolator.getInterpolation(this.f6652b) : this.f6652b;
    }

    public int c() {
        return this.f6651a;
    }

    public void d(float f9) {
        this.f6652b = f9;
    }
}
