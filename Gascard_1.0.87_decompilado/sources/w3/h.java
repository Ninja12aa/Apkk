package w3;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final r f13965a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13966b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13967c;

    public h(int i6, int i7, Class cls) {
        this(r.a(cls), i6, i7);
    }

    public static h a(Class cls) {
        return new h(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f13965a.equals(hVar.f13965a) && this.f13966b == hVar.f13966b && this.f13967c == hVar.f13967c) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f13965a.hashCode() ^ 1000003) * 1000003) ^ this.f13966b) * 1000003) ^ this.f13967c;
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f13965a);
        sb.append(", type=");
        int i6 = this.f13966b;
        if (i6 == 1) {
            str = "required";
        } else if (i6 == 0) {
            str = "optional";
        } else {
            str = "set";
        }
        sb.append(str);
        sb.append(", injection=");
        int i7 = this.f13967c;
        if (i7 != 0) {
            if (i7 != 1) {
                if (i7 == 2) {
                    str2 = "deferred";
                } else {
                    throw new AssertionError(AbstractC0025m0.i(i7, "Unsupported injection: "));
                }
            } else {
                str2 = "provider";
            }
        } else {
            str2 = "direct";
        }
        return AbstractC0025m0.o(sb, str2, "}");
    }

    public h(r rVar, int i6, int i7) {
        this.f13965a = rVar;
        this.f13966b = i6;
        this.f13967c = i7;
    }
}
