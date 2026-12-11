package V;

import B.AbstractC0020i;

/* renamed from: V.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0187c {

    /* renamed from: c, reason: collision with root package name */
    public static final C0187c f3332c = new C0187c(C0192h.j, 0);

    /* renamed from: a, reason: collision with root package name */
    public final C0192h f3333a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3334b;

    public C0187c(C0192h c0192h, int i5) {
        if (c0192h == null) {
            throw new NullPointerException("Null fallbackQuality");
        }
        this.f3333a = c0192h;
        this.f3334b = i5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0187c)) {
            return false;
        }
        C0187c c0187c = (C0187c) obj;
        return this.f3333a.equals(c0187c.f3333a) && this.f3334b == c0187c.f3334b;
    }

    public final int hashCode() {
        return ((this.f3333a.hashCode() ^ 1000003) * 1000003) ^ this.f3334b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RuleStrategy{fallbackQuality=");
        sb.append(this.f3333a);
        sb.append(", fallbackRule=");
        return AbstractC0020i.k(sb, this.f3334b, "}");
    }
}
