package Z4;

import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final Class f8164a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f8165b;

    public p(Class cls, Class cls2) {
        this.f8164a = cls;
        this.f8165b = cls2;
    }

    public static p a(Class cls) {
        return new p(o.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        if (this.f8165b.equals(pVar.f8165b)) {
            return this.f8164a.equals(pVar.f8164a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8164a.hashCode() + (this.f8165b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.f8165b;
        Class cls2 = this.f8164a;
        if (cls2 == o.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + StringUtils.SPACE + cls.getName();
    }
}
