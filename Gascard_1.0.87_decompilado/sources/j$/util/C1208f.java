package j$.util;

/* renamed from: j$.util.f, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1208f {

    /* renamed from: c, reason: collision with root package name */
    public static final C1208f f10884c = new C1208f();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f10885a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10886b;

    public C1208f() {
        this.f10885a = false;
        this.f10886b = 0;
    }

    public C1208f(int i6) {
        this.f10885a = true;
        this.f10886b = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1208f)) {
            return false;
        }
        C1208f c1208f = (C1208f) obj;
        boolean z3 = c1208f.f10885a;
        boolean z4 = this.f10885a;
        return (z4 && z3) ? this.f10886b == c1208f.f10886b : z4 == z3;
    }

    public final int hashCode() {
        if (this.f10885a) {
            return this.f10886b;
        }
        return 0;
    }

    public final String toString() {
        if (this.f10885a) {
            return "OptionalInt[" + this.f10886b + "]";
        }
        return "OptionalInt.empty";
    }
}
