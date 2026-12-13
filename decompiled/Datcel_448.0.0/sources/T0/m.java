package T0;

import A0.A;
import R2.C;
import S0.i0;
import a1.I;
import a1.n;
import v0.C1372o;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class m extends a {

    /* renamed from: B, reason: collision with root package name */
    public final int f6427B;

    /* renamed from: C, reason: collision with root package name */
    public final C1372o f6428C;

    /* renamed from: D, reason: collision with root package name */
    public long f6429D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f6430E;

    public m(A0.h hVar, A0.k kVar, C1372o c1372o, int i9, Object obj, long j9, long j10, long j11, int i10, C1372o c1372o2) {
        super(hVar, kVar, c1372o, i9, obj, j9, j10, -9223372036854775807L, -9223372036854775807L, j11);
        this.f6427B = i10;
        this.f6428C = c1372o2;
    }

    @Override // W0.k
    public final void a() {
        A a2 = this.f6384v;
        C c3 = this.f6356z;
        AbstractC1506a.j(c3);
        for (i0 i0Var : (i0[]) c3.f5718c) {
            if (i0Var.f6075F != 0) {
                i0Var.f6075F = 0L;
                i0Var.f6100z = true;
            }
        }
        I n2 = c3.n(this.f6427B);
        n2.c(this.f6428C);
        try {
            long z8 = a2.z(this.f6377b.a(this.f6429D));
            if (z8 != -1) {
                z8 += this.f6429D;
            }
            n nVar = new n(this.f6384v, this.f6429D, z8);
            for (int i9 = 0; i9 != -1; i9 = n2.a(nVar, com.google.android.gms.common.api.f.API_PRIORITY_OTHER, true)) {
                this.f6429D += i9;
            }
            n2.b(this.f6382t, 1, (int) this.f6429D, 0, null);
            D2.e.g(a2);
            this.f6430E = true;
        } catch (Throwable th) {
            D2.e.g(a2);
            throw th;
        }
    }

    @Override // T0.k
    public final boolean d() {
        return this.f6430E;
    }

    @Override // W0.k
    public final void b() {
    }
}
