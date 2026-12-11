package x1;

/* loaded from: classes.dex */
public final class Z {

    /* renamed from: a, reason: collision with root package name */
    public final double f12495a;

    /* renamed from: b, reason: collision with root package name */
    public final double f12496b;

    public Z(double d4, double d6) {
        this.f12495a = d4;
        this.f12496b = d6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z)) {
            return false;
        }
        Z z2 = (Z) obj;
        return Double.compare(this.f12495a, z2.f12495a) == 0 && Double.compare(this.f12496b, z2.f12496b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f12496b) + (Double.hashCode(this.f12495a) * 31);
    }

    public final String toString() {
        return "PreviewSize(width=" + this.f12495a + ", height=" + this.f12496b + ')';
    }
}
