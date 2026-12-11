package N;

import M.n;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final n f2482a;

    /* renamed from: b, reason: collision with root package name */
    public final n f2483b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f2484c;

    public b(n nVar, n nVar2, ArrayList arrayList) {
        if (nVar == null) {
            throw new NullPointerException("Null primarySurfaceEdge");
        }
        this.f2482a = nVar;
        if (nVar2 == null) {
            throw new NullPointerException("Null secondarySurfaceEdge");
        }
        this.f2483b = nVar2;
        this.f2484c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f2482a.equals(bVar.f2482a) && this.f2483b.equals(bVar.f2483b) && this.f2484c.equals(bVar.f2484c);
    }

    public final int hashCode() {
        return ((((this.f2482a.hashCode() ^ 1000003) * 1000003) ^ this.f2483b.hashCode()) * 1000003) ^ this.f2484c.hashCode();
    }

    public final String toString() {
        return "In{primarySurfaceEdge=" + this.f2482a + ", secondarySurfaceEdge=" + this.f2483b + ", outConfigs=" + this.f2484c + "}";
    }
}
