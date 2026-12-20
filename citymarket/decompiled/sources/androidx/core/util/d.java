package androidx.core.util;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final Object f2997a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2998b;

    public d(Object obj, Object obj2) {
        this.f2997a = obj;
        this.f2998b = obj2;
    }

    public static d a(Object obj, Object obj2) {
        return new d(obj, obj2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return c.a(dVar.f2997a, this.f2997a) && c.a(dVar.f2998b, this.f2998b);
    }

    public int hashCode() {
        Object obj = this.f2997a;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f2998b;
        return hashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f2997a + " " + this.f2998b + "}";
    }
}
