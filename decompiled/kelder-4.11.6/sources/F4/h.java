package F4;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class h implements Serializable {

    /* renamed from: S, reason: collision with root package name */
    public final Object f1646S;

    /* renamed from: T, reason: collision with root package name */
    public final Object f1647T;

    public h(Object obj, Object obj2) {
        this.f1646S = obj;
        this.f1647T = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.l.a(this.f1646S, hVar.f1646S) && kotlin.jvm.internal.l.a(this.f1647T, hVar.f1647T);
    }

    public final int hashCode() {
        Object obj = this.f1646S;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f1647T;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f1646S + ", " + this.f1647T + ')';
    }
}
