package p1;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    Object f32557a;

    /* renamed from: b, reason: collision with root package name */
    Object f32558b;

    private static boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public void b(Object obj, Object obj2) {
        this.f32557a = obj;
        this.f32558b = obj2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof androidx.core.util.d)) {
            return false;
        }
        androidx.core.util.d dVar = (androidx.core.util.d) obj;
        return a(dVar.f2997a, this.f32557a) && a(dVar.f2998b, this.f32558b);
    }

    public int hashCode() {
        Object obj = this.f32557a;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f32558b;
        return hashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f32557a + " " + this.f32558b + "}";
    }
}
