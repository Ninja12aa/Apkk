package u;

/* renamed from: u.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1763d {

    /* renamed from: a, reason: collision with root package name */
    public final int f11940a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11941b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f11942c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f11943d;

    public C1763d(int i5, int i6, boolean z2, boolean z6) {
        this.f11940a = i5;
        this.f11941b = i6;
        this.f11942c = z2;
        this.f11943d = z6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1763d) {
            C1763d c1763d = (C1763d) obj;
            if (this.f11940a == c1763d.f11940a && this.f11941b == c1763d.f11941b && this.f11942c == c1763d.f11942c && this.f11943d == c1763d.f11943d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f11940a ^ 1000003) * 1000003) ^ this.f11941b) * 1000003) ^ (this.f11942c ? 1231 : 1237)) * 1000003) ^ (this.f11943d ? 1231 : 1237);
    }

    public final String toString() {
        return "FeatureSettings{cameraMode=" + this.f11940a + ", requiredMaxBitDepth=" + this.f11941b + ", previewStabilizationOn=" + this.f11942c + ", ultraHdrOn=" + this.f11943d + "}";
    }
}
