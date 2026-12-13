package S0;

/* loaded from: classes.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public final Object f5898a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5899b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5900c;

    /* renamed from: d, reason: collision with root package name */
    public final long f5901d;

    /* renamed from: e, reason: collision with root package name */
    public final int f5902e;

    public J(Object obj) {
        this(obj, -1L);
    }

    public final J a(Object obj) {
        if (this.f5898a.equals(obj)) {
            return this;
        }
        return new J(obj, this.f5899b, this.f5900c, this.f5901d, this.f5902e);
    }

    public final boolean b() {
        return this.f5899b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j9 = (J) obj;
        return this.f5898a.equals(j9.f5898a) && this.f5899b == j9.f5899b && this.f5900c == j9.f5900c && this.f5901d == j9.f5901d && this.f5902e == j9.f5902e;
    }

    public final int hashCode() {
        return ((((((((this.f5898a.hashCode() + 527) * 31) + this.f5899b) * 31) + this.f5900c) * 31) + ((int) this.f5901d)) * 31) + this.f5902e;
    }

    public J(Object obj, long j9) {
        this(obj, -1, -1, j9, -1);
    }

    public J(Object obj, long j9, int i9) {
        this(obj, -1, -1, j9, i9);
    }

    public J(Object obj, int i9, int i10, long j9, int i11) {
        this.f5898a = obj;
        this.f5899b = i9;
        this.f5900c = i10;
        this.f5901d = j9;
        this.f5902e = i11;
    }
}
