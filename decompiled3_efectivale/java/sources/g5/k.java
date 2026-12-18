package g5;

import java.io.Serializable;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class k implements Serializable {

    /* renamed from: b, reason: collision with root package name */
    private final Object f11903b;

    /* renamed from: e, reason: collision with root package name */
    private final Object f11904e;

    public k(Object obj, Object obj2) {
        this.f11903b = obj;
        this.f11904e = obj2;
    }

    public final Object a() {
        return this.f11903b;
    }

    public final Object b() {
        return this.f11904e;
    }

    public final Object c() {
        return this.f11903b;
    }

    public final Object d() {
        return this.f11904e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (s5.h.a(this.f11903b, kVar.f11903b) && s5.h.a(this.f11904e, kVar.f11904e)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        Object obj = this.f11903b;
        int i6 = 0;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        int i7 = hashCode * 31;
        Object obj2 = this.f11904e;
        if (obj2 != null) {
            i6 = obj2.hashCode();
        }
        return i7 + i6;
    }

    public String toString() {
        return '(' + this.f11903b + ", " + this.f11904e + ')';
    }
}
