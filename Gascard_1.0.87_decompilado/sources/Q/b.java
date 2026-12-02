package Q;

import P.l;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final l f3832a;

    /* renamed from: b, reason: collision with root package name */
    public final l f3833b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f3834c;

    public b(l lVar, l lVar2, ArrayList arrayList) {
        if (lVar != null) {
            this.f3832a = lVar;
            if (lVar2 != null) {
                this.f3833b = lVar2;
                this.f3834c = arrayList;
                return;
            }
            throw new NullPointerException("Null secondarySurfaceEdge");
        }
        throw new NullPointerException("Null primarySurfaceEdge");
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f3832a.equals(bVar.f3832a) && this.f3833b.equals(bVar.f3833b) && this.f3834c.equals(bVar.f3834c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((this.f3832a.hashCode() ^ 1000003) * 1000003) ^ this.f3833b.hashCode()) * 1000003) ^ this.f3834c.hashCode();
    }

    public final String toString() {
        return "In{primarySurfaceEdge=" + this.f3832a + ", secondarySurfaceEdge=" + this.f3833b + ", outConfigs=" + this.f3834c + "}";
    }
}
