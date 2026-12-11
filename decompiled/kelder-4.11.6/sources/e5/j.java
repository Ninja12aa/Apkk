package e5;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: b, reason: collision with root package name */
    public static final i f8787b = new i();

    /* renamed from: a, reason: collision with root package name */
    public final Object f8788a;

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return kotlin.jvm.internal.l.a(this.f8788a, ((j) obj).f8788a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f8788a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f8788a;
        if (obj instanceof h) {
            return ((h) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
