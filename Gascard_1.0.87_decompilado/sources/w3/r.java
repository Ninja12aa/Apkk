package w3;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final Class f13980a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f13981b;

    public r(Class cls, Class cls2) {
        this.f13980a = cls;
        this.f13981b = cls2;
    }

    public static r a(Class cls) {
        return new r(q.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r.class != obj.getClass()) {
            return false;
        }
        r rVar = (r) obj;
        if (!this.f13981b.equals(rVar.f13981b)) {
            return false;
        }
        return this.f13980a.equals(rVar.f13980a);
    }

    public final int hashCode() {
        return this.f13980a.hashCode() + (this.f13981b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.f13981b;
        Class cls2 = this.f13980a;
        if (cls2 == q.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
