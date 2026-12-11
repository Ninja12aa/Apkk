package V;

import B.AbstractC0020i;

/* renamed from: V.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0191g {

    /* renamed from: a, reason: collision with root package name */
    public final C0192h f3342a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3343b;

    public C0191g(C0192h c0192h, int i5) {
        if (c0192h == null) {
            throw new NullPointerException("Null quality");
        }
        this.f3342a = c0192h;
        this.f3343b = i5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0191g) {
            C0191g c0191g = (C0191g) obj;
            if (this.f3342a.equals(c0191g.f3342a) && this.f3343b == c0191g.f3343b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f3342a.hashCode() ^ 1000003) * 1000003) ^ this.f3343b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QualityRatio{quality=");
        sb.append(this.f3342a);
        sb.append(", aspectRatio=");
        return AbstractC0020i.k(sb, this.f3343b, "}");
    }
}
