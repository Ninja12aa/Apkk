package G0;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final long f2365a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2366b;

    public q(long j9, long j10) {
        this.f2365a = j9;
        this.f2366b = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q.class == obj.getClass()) {
            q qVar = (q) obj;
            if (this.f2365a == qVar.f2365a && this.f2366b == qVar.f2366b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f2365a) * 31) + ((int) this.f2366b);
    }
}
