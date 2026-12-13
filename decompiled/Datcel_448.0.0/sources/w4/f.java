package w4;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public final class f implements e, Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    public final List f17294a;

    public f(List list) {
        this.f17294a = list;
    }

    @Override // w4.e
    public final boolean apply(Object obj) {
        int i9 = 0;
        while (true) {
            List list = this.f17294a;
            if (i9 >= list.size()) {
                return true;
            }
            if (!((e) list.get(i9)).apply(obj)) {
                return false;
            }
            i9++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f17294a.equals(((f) obj).f17294a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f17294a.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean z8 = true;
        for (Object obj : this.f17294a) {
            if (!z8) {
                sb.append(',');
            }
            sb.append(obj);
            z8 = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
