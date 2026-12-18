package p4;

import java.lang.reflect.Type;
import k4.b;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    final Class f14335a;

    /* renamed from: b, reason: collision with root package name */
    final Type f14336b;

    /* renamed from: c, reason: collision with root package name */
    final int f14337c;

    a(Type type) {
        Type b7 = b.b((Type) k4.a.b(type));
        this.f14336b = b7;
        this.f14335a = b.k(b7);
        this.f14337c = b7.hashCode();
    }

    public static a a(Class cls) {
        return new a(cls);
    }

    public static a b(Type type) {
        return new a(type);
    }

    public final Class c() {
        return this.f14335a;
    }

    public final Type d() {
        return this.f14336b;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof a) && b.f(this.f14336b, ((a) obj).f14336b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f14337c;
    }

    public final String toString() {
        return b.u(this.f14336b);
    }
}
