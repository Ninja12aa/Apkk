package B;

import u.AbstractC1781v;

/* renamed from: B.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0014f {

    /* renamed from: a, reason: collision with root package name */
    public final int f210a;

    /* renamed from: b, reason: collision with root package name */
    public final C0016g f211b;

    public C0014f(int i5, C0016g c0016g) {
        if (i5 == 0) {
            throw new NullPointerException("Null type");
        }
        this.f210a = i5;
        this.f211b = c0016g;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0014f)) {
            return false;
        }
        C0014f c0014f = (C0014f) obj;
        if (!AbstractC1781v.a(this.f210a, c0014f.f210a)) {
            return false;
        }
        C0016g c0016g = c0014f.f211b;
        C0016g c0016g2 = this.f211b;
        return c0016g2 == null ? c0016g == null : c0016g2.equals(c0016g);
    }

    public final int hashCode() {
        int j = (AbstractC1781v.j(this.f210a) ^ 1000003) * 1000003;
        C0016g c0016g = this.f211b;
        return j ^ (c0016g == null ? 0 : c0016g.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CameraState{type=");
        int i5 = this.f210a;
        sb.append(i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? i5 != 5 ? "null" : "CLOSED" : "CLOSING" : "OPEN" : "OPENING" : "PENDING_OPEN");
        sb.append(", error=");
        sb.append(this.f211b);
        sb.append("}");
        return sb.toString();
    }
}
