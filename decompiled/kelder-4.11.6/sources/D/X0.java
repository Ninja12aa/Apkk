package D;

/* loaded from: classes.dex */
public final class X0 implements B.t0 {

    /* renamed from: b, reason: collision with root package name */
    public final long f1024b;

    /* renamed from: c, reason: collision with root package name */
    public final B.t0 f1025c;

    public X0(long j, B.t0 t0Var) {
        v0.e.b(j >= 0, "Timeout must be non-negative.");
        this.f1024b = j;
        this.f1025c = t0Var;
    }

    @Override // B.t0
    public final B.s0 a(G g2) {
        B.s0 a3 = this.f1025c.a(g2);
        long j = this.f1024b;
        if (j > 0) {
            if (g2.f910b >= j - a3.f274a) {
                return B.s0.f271d;
            }
        }
        return a3;
    }

    @Override // B.t0
    public final long b() {
        return this.f1024b;
    }
}
