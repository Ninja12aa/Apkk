package j$.util;

/* loaded from: classes2.dex */
public final class f0 {

    /* renamed from: c, reason: collision with root package name */
    public static final f0 f12460c = new f0();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f12461a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12462b;

    public f0() {
        this.f12461a = false;
        this.f12462b = 0L;
    }

    public f0(long j6) {
        this.f12461a = true;
        this.f12462b = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        boolean z6 = f0Var.f12461a;
        boolean z7 = this.f12461a;
        return (z7 && z6) ? this.f12462b == f0Var.f12462b : z7 == z6;
    }

    public final int hashCode() {
        if (!this.f12461a) {
            return 0;
        }
        long j6 = this.f12462b;
        return (int) (j6 ^ (j6 >>> 32));
    }

    public final String toString() {
        if (this.f12461a) {
            return "OptionalLong[" + this.f12462b + "]";
        }
        return "OptionalLong.empty";
    }
}
