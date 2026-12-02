package j$.util;

/* renamed from: j$.util.g, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1209g {

    /* renamed from: c, reason: collision with root package name */
    public static final C1209g f10887c = new C1209g();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f10888a;

    /* renamed from: b, reason: collision with root package name */
    public final long f10889b;

    public C1209g() {
        this.f10888a = false;
        this.f10889b = 0L;
    }

    public C1209g(long j) {
        this.f10888a = true;
        this.f10889b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1209g)) {
            return false;
        }
        C1209g c1209g = (C1209g) obj;
        boolean z3 = c1209g.f10888a;
        boolean z4 = this.f10888a;
        return (z4 && z3) ? this.f10889b == c1209g.f10889b : z4 == z3;
    }

    public final int hashCode() {
        if (!this.f10888a) {
            return 0;
        }
        long j = this.f10889b;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        if (this.f10888a) {
            return "OptionalLong[" + this.f10889b + "]";
        }
        return "OptionalLong.empty";
    }
}
