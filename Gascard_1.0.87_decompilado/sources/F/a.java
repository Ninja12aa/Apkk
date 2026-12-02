package F;

import G5.i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements e {

    /* renamed from: a, reason: collision with root package name */
    public final D.c f928a;

    public a(D.c cVar) {
        this.f928a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a) && i.a(this.f928a, ((a) obj).f928a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f928a.hashCode();
    }

    public final String toString() {
        return "Supported(resolvedFeatureGroup=" + this.f928a + ')';
    }
}
