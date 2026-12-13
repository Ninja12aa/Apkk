package U;

import android.view.WindowInsetsAnimation;

/* loaded from: classes.dex */
public final class W extends X {

    /* renamed from: e, reason: collision with root package name */
    public final WindowInsetsAnimation f6650e;

    public W(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.f6650e = windowInsetsAnimation;
    }

    @Override // U.X
    public final long a() {
        long durationMillis;
        durationMillis = this.f6650e.getDurationMillis();
        return durationMillis;
    }

    @Override // U.X
    public final float b() {
        float interpolatedFraction;
        interpolatedFraction = this.f6650e.getInterpolatedFraction();
        return interpolatedFraction;
    }

    @Override // U.X
    public final int c() {
        int typeMask;
        typeMask = this.f6650e.getTypeMask();
        return typeMask;
    }

    @Override // U.X
    public final void d(float f9) {
        this.f6650e.setFraction(f9);
    }
}
