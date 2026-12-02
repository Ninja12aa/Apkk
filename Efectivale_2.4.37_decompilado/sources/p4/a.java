package p4;

import java.lang.reflect.Type;
import k4.b;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    final Class f14338a;

    /* renamed from: b, reason: collision with root package name */
    final Type f14339b;

    /* renamed from: c, reason: collision with root package name */
    final int f14340c;

    a(Type type) {
        Type b7 = b.b((Type) k4.a.b(type));
        this.f14339b = b7;
        this.f14338a = b.k(b7);
        this.f14340c = b7.hashCode();
    }

    public static a a(Class cls) {
        return new a(cls);
    }

    public static a b(Type type) {
        return new a(type);
    }

    public final Class c() {
        return this.f14338a;
    }

    public final Type d() {
        return this.f14339b;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof a) && b.f(this.f14339b, ((a) obj).f14339b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f14340c;
    }

    public final String toString() {
        return b.u(this.f14339b);
    }
}
