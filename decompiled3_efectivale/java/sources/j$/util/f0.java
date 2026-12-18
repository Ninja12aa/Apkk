package j$.util;

/* loaded from: classes2.dex */
public final class f0 {

    /* renamed from: c, reason: collision with root package name */
    public static final f0 f12457c = new f0();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f12458a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12459b;

    public f0() {
        this.f12458a = false;
        this.f12459b = 0L;
    }

    public f0(long j6) {
        this.f12458a = true;
        this.f12459b = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        boolean z6 = f0Var.f12458a;
        boolean z7 = this.f12458a;
        return (z7 && z6) ? this.f12459b == f0Var.f12459b : z7 == z6;
    }

    public final int hashCode() {
        if (!this.f12458a) {
            return 0;
        }
        long j6 = this.f12459b;
        return (int) (j6 ^ (j6 >>> 32));
    }

    public final String toString() {
        if (this.f12458a) {
            return "OptionalLong[" + this.f12459b + "]";
        }
        return "OptionalLong.empty";
    }
}
