package androidx.dynamicanimation.animation;

import androidx.dynamicanimation.animation.b;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    double f3336a;

    /* renamed from: b, reason: collision with root package name */
    double f3337b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f3338c;

    /* renamed from: d, reason: collision with root package name */
    private double f3339d;

    /* renamed from: e, reason: collision with root package name */
    private double f3340e;

    /* renamed from: f, reason: collision with root package name */
    private double f3341f;

    /* renamed from: g, reason: collision with root package name */
    private double f3342g;

    /* renamed from: h, reason: collision with root package name */
    private double f3343h;

    /* renamed from: i, reason: collision with root package name */
    private double f3344i;

    /* renamed from: j, reason: collision with root package name */
    private final b.o f3345j;

    public h() {
        this.f3336a = Math.sqrt(1500.0d);
        this.f3337b = 0.5d;
        this.f3338c = false;
        this.f3344i = Double.MAX_VALUE;
        this.f3345j = new b.o();
    }

    private void b() {
        if (this.f3338c) {
            return;
        }
        if (this.f3344i == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d10 = this.f3337b;
        if (d10 > 1.0d) {
            double d11 = this.f3336a;
            this.f3341f = ((-d10) * d11) + (d11 * Math.sqrt((d10 * d10) - 1.0d));
            double d12 = this.f3337b;
            double d13 = this.f3336a;
            this.f3342g = ((-d12) * d13) - (d13 * Math.sqrt((d12 * d12) - 1.0d));
        } else if (d10 >= 0.0d && d10 < 1.0d) {
            this.f3343h = this.f3336a * Math.sqrt(1.0d - (d10 * d10));
        }
        this.f3338c = true;
    }

    public float a() {
        return (float) this.f3344i;
    }

    public boolean c(float f10, float f11) {
        return ((double) Math.abs(f11)) < this.f3340e && ((double) Math.abs(f10 - a())) < this.f3339d;
    }

    public h d(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f3337b = f10;
        this.f3338c = false;
        return this;
    }

    public h e(float f10) {
        this.f3344i = f10;
        return this;
    }

    public h f(float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f3336a = Math.sqrt(f10);
        this.f3338c = false;
        return this;
    }

    void g(double d10) {
        double abs = Math.abs(d10);
        this.f3339d = abs;
        this.f3340e = abs * 62.5d;
    }

    b.o h(double d10, double d11, long j10) {
        double cos;
        double d12;
        b();
        double d13 = j10 / 1000.0d;
        double d14 = d10 - this.f3344i;
        double d15 = this.f3337b;
        if (d15 > 1.0d) {
            double d16 = this.f3342g;
            double d17 = this.f3341f;
            double d18 = d14 - (((d16 * d14) - d11) / (d16 - d17));
            double d19 = ((d14 * d16) - d11) / (d16 - d17);
            d12 = (Math.pow(2.718281828459045d, d16 * d13) * d18) + (Math.pow(2.718281828459045d, this.f3341f * d13) * d19);
            double d20 = this.f3342g;
            double pow = d18 * d20 * Math.pow(2.718281828459045d, d20 * d13);
            double d21 = this.f3341f;
            cos = pow + (d19 * d21 * Math.pow(2.718281828459045d, d21 * d13));
        } else if (d15 == 1.0d) {
            double d22 = this.f3336a;
            double d23 = d11 + (d22 * d14);
            double d24 = d14 + (d23 * d13);
            d12 = Math.pow(2.718281828459045d, (-d22) * d13) * d24;
            double pow2 = d24 * Math.pow(2.718281828459045d, (-this.f3336a) * d13);
            double d25 = this.f3336a;
            cos = (d23 * Math.pow(2.718281828459045d, (-d25) * d13)) + (pow2 * (-d25));
        } else {
            double d26 = 1.0d / this.f3343h;
            double d27 = this.f3336a;
            double d28 = d26 * ((d15 * d27 * d14) + d11);
            double pow3 = Math.pow(2.718281828459045d, (-d15) * d27 * d13) * ((Math.cos(this.f3343h * d13) * d14) + (Math.sin(this.f3343h * d13) * d28));
            double d29 = this.f3336a;
            double d30 = this.f3337b;
            double d31 = (-d29) * pow3 * d30;
            double pow4 = Math.pow(2.718281828459045d, (-d30) * d29 * d13);
            double d32 = this.f3343h;
            double sin = (-d32) * d14 * Math.sin(d32 * d13);
            double d33 = this.f3343h;
            cos = d31 + (pow4 * (sin + (d28 * d33 * Math.cos(d33 * d13))));
            d12 = pow3;
        }
        b.o oVar = this.f3345j;
        oVar.f3333a = (float) (d12 + this.f3344i);
        oVar.f3334b = (float) cos;
        return oVar;
    }

    public h(float f10) {
        this.f3336a = Math.sqrt(1500.0d);
        this.f3337b = 0.5d;
        this.f3338c = false;
        this.f3344i = Double.MAX_VALUE;
        this.f3345j = new b.o();
        this.f3344i = f10;
    }
}
