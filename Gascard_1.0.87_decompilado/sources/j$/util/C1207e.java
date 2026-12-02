package j$.util;

/* renamed from: j$.util.e, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1207e {

    /* renamed from: c, reason: collision with root package name */
    public static final C1207e f10881c = new C1207e();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f10882a;

    /* renamed from: b, reason: collision with root package name */
    public final double f10883b;

    public C1207e() {
        this.f10882a = false;
        this.f10883b = Double.NaN;
    }

    public C1207e(double d6) {
        this.f10882a = true;
        this.f10883b = d6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1207e)) {
            return false;
        }
        C1207e c1207e = (C1207e) obj;
        boolean z3 = c1207e.f10882a;
        boolean z4 = this.f10882a;
        return (z4 && z3) ? Double.compare(this.f10883b, c1207e.f10883b) == 0 : z4 == z3;
    }

    public final int hashCode() {
        if (!this.f10882a) {
            return 0;
        }
        long doubleToLongBits = Double.doubleToLongBits(this.f10883b);
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    public final String toString() {
        if (this.f10882a) {
            return "OptionalDouble[" + this.f10883b + "]";
        }
        return "OptionalDouble.empty";
    }
}
