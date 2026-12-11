package M;

import java.util.List;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final n f2378a;

    /* renamed from: b, reason: collision with root package name */
    public final List f2379b;

    public c(n nVar, List list) {
        if (nVar == null) {
            throw new NullPointerException("Null surfaceEdge");
        }
        this.f2378a = nVar;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.f2379b = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f2378a.equals(cVar.f2378a) && this.f2379b.equals(cVar.f2379b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f2378a.hashCode() ^ 1000003) * 1000003) ^ this.f2379b.hashCode();
    }

    public final String toString() {
        return "In{surfaceEdge=" + this.f2378a + ", outConfigs=" + this.f2379b + "}";
    }
}
