package com.google.firebase.components;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    private final Class f10344a;

    /* renamed from: b, reason: collision with root package name */
    private final int f10345b;

    /* renamed from: c, reason: collision with root package name */
    private final int f10346c;

    private n(Class cls, int i6, int i7) {
        this.f10344a = (Class) a0.c(cls, "Null dependency anInterface.");
        this.f10345b = i6;
        this.f10346c = i7;
    }

    public static n a(Class cls) {
        return new n(cls, 0, 2);
    }

    private static String b(int i6) {
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 == 2) {
                    return "deferred";
                }
                throw new AssertionError("Unsupported injection: " + i6);
            }
            return "provider";
        }
        return "direct";
    }

    public static n h(Class cls) {
        return new n(cls, 0, 0);
    }

    public static n i(Class cls) {
        return new n(cls, 0, 1);
    }

    public static n j(Class cls) {
        return new n(cls, 1, 0);
    }

    public static n k(Class cls) {
        return new n(cls, 1, 1);
    }

    public static n l(Class cls) {
        return new n(cls, 2, 0);
    }

    public Class c() {
        return this.f10344a;
    }

    public boolean d() {
        if (this.f10346c == 2) {
            return true;
        }
        return false;
    }

    public boolean e() {
        if (this.f10346c == 0) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f10344a == nVar.f10344a && this.f10345b == nVar.f10345b && this.f10346c == nVar.f10346c) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        if (this.f10345b == 1) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (this.f10345b == 2) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f10344a.hashCode() ^ 1000003) * 1000003) ^ this.f10345b) * 1000003) ^ this.f10346c;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f10344a);
        sb.append(", type=");
        int i6 = this.f10345b;
        if (i6 == 1) {
            str = "required";
        } else if (i6 == 0) {
            str = "optional";
        } else {
            str = "set";
        }
        sb.append(str);
        sb.append(", injection=");
        sb.append(b(this.f10346c));
        sb.append("}");
        return sb.toString();
    }
}
