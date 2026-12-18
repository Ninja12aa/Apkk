package j$.util;

/* loaded from: classes2.dex */
public final class d0 {

    /* renamed from: c, reason: collision with root package name */
    public static final d0 f12444c = new d0();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f12445a;

    /* renamed from: b, reason: collision with root package name */
    public final double f12446b;

    public d0() {
        this.f12445a = false;
        this.f12446b = Double.NaN;
    }

    public d0(double d6) {
        this.f12445a = true;
        this.f12446b = d6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        boolean z6 = d0Var.f12445a;
        boolean z7 = this.f12445a;
        return (z7 && z6) ? Double.compare(this.f12446b, d0Var.f12446b) == 0 : z7 == z6;
    }

    public final int hashCode() {
        if (!this.f12445a) {
            return 0;
        }
        long doubleToLongBits = Double.doubleToLongBits(this.f12446b);
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    public final String toString() {
        if (this.f12445a) {
            return "OptionalDouble[" + this.f12446b + "]";
        }
        return "OptionalDouble.empty";
    }
}
