package Z4;

import B2.v;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final p f8149a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8150b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8151c;

    public h(int i9, int i10, Class cls) {
        this(p.a(cls), i9, i10);
    }

    public static h a(Class cls) {
        return new h(0, 1, cls);
    }

    public static h b(Class cls) {
        return new h(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f8149a.equals(hVar.f8149a) && this.f8150b == hVar.f8150b && this.f8151c == hVar.f8151c;
    }

    public final int hashCode() {
        return ((((this.f8149a.hashCode() ^ 1000003) * 1000003) ^ this.f8150b) * 1000003) ^ this.f8151c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f8149a);
        sb.append(", type=");
        int i9 = this.f8150b;
        sb.append(i9 == 1 ? "required" : i9 == 0 ? "optional" : "set");
        sb.append(", injection=");
        int i10 = this.f8151c;
        if (i10 == 0) {
            str = "direct";
        } else if (i10 == 1) {
            str = "provider";
        } else {
            if (i10 != 2) {
                throw new AssertionError(h.e.i(i10, "Unsupported injection: "));
            }
            str = "deferred";
        }
        return v.n(sb, str, "}");
    }

    public h(p pVar, int i9, int i10) {
        AbstractC1404c.b(pVar, "Null dependency anInterface.");
        this.f8149a = pVar;
        this.f8150b = i9;
        this.f8151c = i10;
    }
}
