package x1;

/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f12509a;

    /* renamed from: b, reason: collision with root package name */
    public final c0 f12510b;

    /* renamed from: c, reason: collision with root package name */
    public final C1863j f12511c;

    /* renamed from: d, reason: collision with root package name */
    public final K f12512d;

    public b0(boolean z2, c0 c0Var, C1863j c1863j, K k6) {
        this.f12509a = z2;
        this.f12510b = c0Var;
        this.f12511c = c1863j;
        this.f12512d = k6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f12509a == b0Var.f12509a && this.f12510b == b0Var.f12510b && kotlin.jvm.internal.l.a(this.f12511c, b0Var.f12511c) && kotlin.jvm.internal.l.a(this.f12512d, b0Var.f12512d);
    }

    public final int hashCode() {
        int hashCode = Boolean.hashCode(this.f12509a) * 31;
        c0 c0Var = this.f12510b;
        int hashCode2 = (hashCode + (c0Var == null ? 0 : c0Var.hashCode())) * 31;
        C1863j c1863j = this.f12511c;
        int hashCode3 = (hashCode2 + (c1863j == null ? 0 : c1863j.hashCode())) * 31;
        K k6 = this.f12512d;
        return hashCode3 + (k6 != null ? k6.hashCode() : 0);
    }

    public final String toString() {
        return "VideoOptions(enableAudio=" + this.f12509a + ", quality=" + this.f12510b + ", android=" + this.f12511c + ", ios=" + this.f12512d + ')';
    }
}
