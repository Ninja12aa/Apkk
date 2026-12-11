package x1;

/* renamed from: x1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1863j {

    /* renamed from: a, reason: collision with root package name */
    public final Long f12533a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f12534b;

    public C1863j(Long l6, a0 a0Var) {
        this.f12533a = l6;
        this.f12534b = a0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1863j)) {
            return false;
        }
        C1863j c1863j = (C1863j) obj;
        return kotlin.jvm.internal.l.a(this.f12533a, c1863j.f12533a) && this.f12534b == c1863j.f12534b;
    }

    public final int hashCode() {
        Long l6 = this.f12533a;
        int hashCode = (l6 == null ? 0 : l6.hashCode()) * 31;
        a0 a0Var = this.f12534b;
        return hashCode + (a0Var != null ? a0Var.hashCode() : 0);
    }

    public final String toString() {
        return "AndroidVideoOptions(bitrate=" + this.f12533a + ", fallbackStrategy=" + this.f12534b + ')';
    }
}
