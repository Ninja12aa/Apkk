package p261q7;

import M7.a;

/* JADX INFO: compiled from: Dependency.java */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s<?> f35241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35243c;

    private i(Class<?> cls, int i10, int i11) {
        this((s<?>) s.a(cls), i10, i11);
    }

    private i(s<?> sVar, int i10, int i11) {
        r.a(sVar, "Null dependency anInterface.");
        this.f35241a = sVar;
        this.f35242b = i10;
        this.f35243c = i11;
    }

    public static i a(Class<?> cls) {
        return new i(cls, 0, 2);
    }

    @Deprecated
    public static i b() {
        return new i((Class<?>) a.class, 0, 0);
    }

    public static i c(Class<?> cls) {
        return new i(cls, 0, 1);
    }

    public static i d(s<?> sVar) {
        return new i(sVar, 0, 1);
    }

    public static i e(Class<?> cls) {
        return new i(cls, 1, 0);
    }

    public static i f(s<?> sVar) {
        return new i(sVar, 1, 0);
    }

    public static i g(Class<?> cls) {
        return new i(cls, 1, 1);
    }

    public static i h(s<?> sVar) {
        return new i(sVar, 1, 1);
    }

    public static i i(Class<?> cls) {
        return new i(cls, 2, 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f35241a.equals(iVar.f35241a) && this.f35242b == iVar.f35242b && this.f35243c == iVar.f35243c;
    }

    public final int hashCode() {
        return ((((this.f35241a.hashCode() ^ 1000003) * 1000003) ^ this.f35242b) * 1000003) ^ this.f35243c;
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder("Dependency{anInterface=");
        sb2.append(this.f35241a);
        sb2.append(", type=");
        int i10 = this.f35242b;
        if (i10 == 1) {
            str = "required";
        } else {
            str = i10 == 0 ? "optional" : "set";
        }
        sb2.append(str);
        sb2.append(", injection=");
        int i11 = this.f35243c;
        if (i11 == 0) {
            str2 = "direct";
        } else if (i11 == 1) {
            str2 = "provider";
        } else {
            if (i11 != 2) {
                throw new AssertionError(Dc.a.k(i11, "Unsupported injection: "));
            }
            str2 = "deferred";
        }
        return p246p8.a.h(str2, "}", sb2);
    }
}
