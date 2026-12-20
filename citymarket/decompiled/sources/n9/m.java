package n9;

import java.io.Serializable;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public final class m implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final Object f31753a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f31754b;

    public m(Object obj, Object obj2) {
        this.f31753a = obj;
        this.f31754b = obj2;
    }

    public final Object a() {
        return this.f31753a;
    }

    public final Object b() {
        return this.f31754b;
    }

    public final Object c() {
        return this.f31753a;
    }

    public final Object d() {
        return this.f31754b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return aa.k.a(this.f31753a, mVar.f31753a) && aa.k.a(this.f31754b, mVar.f31754b);
    }

    public int hashCode() {
        Object obj = this.f31753a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f31754b;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return PolyshapeWriter.KEY_ARG_START + this.f31753a + ", " + this.f31754b + PolyshapeWriter.KEY_ARG_END;
    }
}
