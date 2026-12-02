package j$.util;

/* loaded from: classes2.dex */
public final class d0 {

    /* renamed from: c, reason: collision with root package name */
    public static final d0 f12447c = new d0();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f12448a;

    /* renamed from: b, reason: collision with root package name */
    public final double f12449b;

    public d0() {
        this.f12448a = false;
        this.f12449b = Double.NaN;
    }

    public d0(double d6) {
        this.f12448a = true;
        this.f12449b = d6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        boolean z6 = d0Var.f12448a;
        boolean z7 = this.f12448a;
        return (z7 && z6) ? Double.compare(this.f12449b, d0Var.f12449b) == 0 : z7 == z6;
    }

    public final int hashCode() {
        if (!this.f12448a) {
            return 0;
        }
        long doubleToLongBits = Double.doubleToLongBits(this.f12449b);
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    public final String toString() {
        if (this.f12448a) {
            return "OptionalDouble[" + this.f12449b + "]";
        }
        return "OptionalDouble.empty";
    }
}
