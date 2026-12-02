package H;

import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class S0 implements B.v0 {

    /* renamed from: b, reason: collision with root package name */
    public final long f1226b;

    /* renamed from: c, reason: collision with root package name */
    public final B.v0 f1227c;

    public S0(long j, B.v0 v0Var) {
        boolean z3;
        if (j >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC1394c.a("Timeout must be non-negative.", z3);
        this.f1226b = j;
        this.f1227c = v0Var;
    }

    @Override // B.v0
    public final B.u0 a(H h6) {
        B.u0 a6 = this.f1227c.a(h6);
        long j = this.f1226b;
        if (j > 0 && h6.f1171b >= j - a6.f321a) {
            return B.u0.f318d;
        }
        return a6;
    }

    @Override // B.v0
    public final long b() {
        return this.f1226b;
    }
}
