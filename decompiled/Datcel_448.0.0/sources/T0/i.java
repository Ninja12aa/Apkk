package T0;

import A0.A;
import R2.C;
import S0.i0;
import a1.I;
import a1.n;
import v0.AbstractC1341D;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.C1521p;

/* loaded from: classes.dex */
public final class i extends a {

    /* renamed from: B, reason: collision with root package name */
    public final int f6415B;

    /* renamed from: C, reason: collision with root package name */
    public final long f6416C;

    /* renamed from: D, reason: collision with root package name */
    public final d f6417D;

    /* renamed from: E, reason: collision with root package name */
    public long f6418E;

    /* renamed from: F, reason: collision with root package name */
    public volatile boolean f6419F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f6420G;

    public i(A0.h hVar, A0.k kVar, C1372o c1372o, int i9, Object obj, long j9, long j10, long j11, long j12, long j13, int i10, long j14, d dVar) {
        super(hVar, kVar, c1372o, i9, obj, j9, j10, j11, j12, j13);
        this.f6415B = i10;
        this.f6416C = j14;
        this.f6417D = dVar;
    }

    @Override // W0.k
    public final void a() {
        C c3 = this.f6356z;
        AbstractC1506a.j(c3);
        if (this.f6418E == 0) {
            long j9 = this.f6416C;
            for (i0 i0Var : (i0[]) c3.f5718c) {
                if (i0Var.f6075F != j9) {
                    i0Var.f6075F = j9;
                    i0Var.f6100z = true;
                }
            }
            d dVar = this.f6417D;
            long j10 = this.f6354x;
            long j11 = j10 == -9223372036854775807L ? -9223372036854775807L : j10 - this.f6416C;
            long j12 = this.f6355y;
            dVar.a(c3, j11, j12 != -9223372036854775807L ? j12 - this.f6416C : -9223372036854775807L);
        }
        try {
            A0.k a2 = this.f6377b.a(this.f6418E);
            A a4 = this.f6384v;
            n nVar = new n(a4, a2.f44e, a4.z(a2));
            while (!this.f6419F) {
                try {
                    int d4 = this.f6417D.f6367a.d(nVar, d.f6366w);
                    AbstractC1506a.i(d4 != 1);
                    if (!(d4 == 0)) {
                        break;
                    }
                } finally {
                    this.f6418E = nVar.f8368d - this.f6377b.f44e;
                }
            }
            C1372o c1372o = this.f6379d;
            if (AbstractC1341D.k(c1372o.m)) {
                int i9 = c1372o.f16956M;
                int i10 = c1372o.f16957N;
                if ((i9 > 1 || i10 > 1) && i9 != -1 && i10 != -1) {
                    I n2 = c3.n(4);
                    int i11 = i9 * i10;
                    long j13 = (this.f6383u - this.f6382t) / i11;
                    for (int i12 = 1; i12 < i11; i12++) {
                        n2.d(new C1521p(), 0, 0);
                        n2.b(i12 * j13, 0, 0, 0, null);
                    }
                }
            }
            D2.e.g(this.f6384v);
            this.f6420G = !this.f6419F;
        } catch (Throwable th) {
            D2.e.g(this.f6384v);
            throw th;
        }
    }

    @Override // W0.k
    public final void b() {
        this.f6419F = true;
    }

    @Override // T0.k
    public final long c() {
        return this.f6425w + this.f6415B;
    }

    @Override // T0.k
    public final boolean d() {
        return this.f6420G;
    }
}
