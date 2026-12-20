package ia;

import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final Object f29456a;

    /* renamed from: b, reason: collision with root package name */
    public final z9.l f29457b;

    public y(Object obj, z9.l lVar) {
        this.f29456a = obj;
        this.f29457b = lVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return aa.k.a(this.f29456a, yVar.f29456a) && aa.k.a(this.f29457b, yVar.f29457b);
    }

    public int hashCode() {
        Object obj = this.f29456a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.f29457b.hashCode();
    }

    public String toString() {
        return "CompletedWithCancellation(result=" + this.f29456a + ", onCancellation=" + this.f29457b + PolyshapeWriter.KEY_ARG_END;
    }
}
