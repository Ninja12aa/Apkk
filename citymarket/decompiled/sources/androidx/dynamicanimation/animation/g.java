package androidx.dynamicanimation.animation;

import androidx.dynamicanimation.animation.b;

/* loaded from: classes.dex */
public final class g extends b {
    private h A;
    private float B;
    private boolean C;

    public g(Object obj, f fVar) {
        super(obj, fVar);
        this.A = null;
        this.B = Float.MAX_VALUE;
        this.C = false;
    }

    private void o() {
        h hVar = this.A;
        if (hVar == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double a10 = hVar.a();
        if (a10 > this.f3327g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (a10 < this.f3328h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    @Override // androidx.dynamicanimation.animation.b
    public void j() {
        o();
        this.A.g(e());
        super.j();
    }

    @Override // androidx.dynamicanimation.animation.b
    boolean l(long j10) {
        h hVar;
        double d10;
        double d11;
        long j11;
        if (this.C) {
            float f10 = this.B;
            if (f10 != Float.MAX_VALUE) {
                this.A.e(f10);
                this.B = Float.MAX_VALUE;
            }
            this.f3322b = this.A.a();
            this.f3321a = 0.0f;
            this.C = false;
            return true;
        }
        if (this.B != Float.MAX_VALUE) {
            this.A.a();
            j11 = j10 / 2;
            b.o h10 = this.A.h(this.f3322b, this.f3321a, j11);
            this.A.e(this.B);
            this.B = Float.MAX_VALUE;
            hVar = this.A;
            d10 = h10.f3333a;
            d11 = h10.f3334b;
        } else {
            hVar = this.A;
            d10 = this.f3322b;
            d11 = this.f3321a;
            j11 = j10;
        }
        b.o h11 = hVar.h(d10, d11, j11);
        this.f3322b = h11.f3333a;
        this.f3321a = h11.f3334b;
        float max = Math.max(this.f3322b, this.f3328h);
        this.f3322b = max;
        float min = Math.min(max, this.f3327g);
        this.f3322b = min;
        if (!n(min, this.f3321a)) {
            return false;
        }
        this.f3322b = this.A.a();
        this.f3321a = 0.0f;
        return true;
    }

    public void m(float f10) {
        if (f()) {
            this.B = f10;
            return;
        }
        if (this.A == null) {
            this.A = new h(f10);
        }
        this.A.e(f10);
        j();
    }

    boolean n(float f10, float f11) {
        return this.A.c(f10, f11);
    }

    public g p(h hVar) {
        this.A = hVar;
        return this;
    }
}
