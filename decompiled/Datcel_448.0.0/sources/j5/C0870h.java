package j5;

/* renamed from: j5.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0870h {

    /* renamed from: a, reason: collision with root package name */
    public final Object f13395a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f13396b;

    public C0870h(Object obj, Object obj2) {
        this.f13395a = obj;
        this.f13396b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0870h.class != obj.getClass()) {
            return false;
        }
        C0870h c0870h = (C0870h) obj;
        Object obj2 = c0870h.f13395a;
        Object obj3 = this.f13395a;
        if (obj3 == null ? obj2 != null : !obj3.equals(obj2)) {
            return false;
        }
        Object obj4 = c0870h.f13396b;
        Object obj5 = this.f13396b;
        return obj5 == null ? obj4 == null : obj5.equals(obj4);
    }

    public final int hashCode() {
        Object obj = this.f13395a;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f13396b;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "Pair(" + this.f13395a + "," + this.f13396b + ")";
    }
}
