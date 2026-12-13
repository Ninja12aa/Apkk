package Q0;

import A0.B;
import A0.h;
import C0.Y;
import C0.z0;
import H0.j;
import I0.f;
import S0.C0264n;
import S0.G;
import S0.H;
import S0.j0;
import S0.k0;
import S0.l0;
import S0.t0;
import T0.g;
import V0.r;
import W0.e;
import W0.o;
import java.util.AbstractList;
import java.util.ArrayList;
import org.apache.tika.utils.StringUtils;
import p7.C1073K;
import v0.AbstractC1341D;
import v0.C1353P;
import v0.C1371n;
import v0.C1372o;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import x4.C1448I;
import x4.i0;
import z5.C1563d;

/* loaded from: classes.dex */
public final class b implements H, k0 {

    /* renamed from: A, reason: collision with root package name */
    public C0264n f5384A;

    /* renamed from: a, reason: collision with root package name */
    public final f f5385a;

    /* renamed from: b, reason: collision with root package name */
    public final B f5386b;

    /* renamed from: c, reason: collision with root package name */
    public final o f5387c;

    /* renamed from: d, reason: collision with root package name */
    public final j f5388d;

    /* renamed from: e, reason: collision with root package name */
    public final H0.f f5389e;

    /* renamed from: f, reason: collision with root package name */
    public final C1563d f5390f;

    /* renamed from: t, reason: collision with root package name */
    public final H0.f f5391t;

    /* renamed from: u, reason: collision with root package name */
    public final e f5392u;

    /* renamed from: v, reason: collision with root package name */
    public final t0 f5393v;

    /* renamed from: w, reason: collision with root package name */
    public final i4.e f5394w;

    /* renamed from: x, reason: collision with root package name */
    public G f5395x;

    /* renamed from: y, reason: collision with root package name */
    public R0.c f5396y;

    /* renamed from: z, reason: collision with root package name */
    public g[] f5397z;

    public b(R0.c cVar, f fVar, B b9, i4.e eVar, j jVar, H0.f fVar2, C1563d c1563d, H0.f fVar3, o oVar, e eVar2) {
        this.f5396y = cVar;
        this.f5385a = fVar;
        this.f5386b = b9;
        this.f5387c = oVar;
        this.f5388d = jVar;
        this.f5389e = fVar2;
        this.f5390f = c1563d;
        this.f5391t = fVar3;
        this.f5392u = eVar2;
        this.f5394w = eVar;
        C1353P[] c1353pArr = new C1353P[cVar.f5681f.length];
        int i9 = 0;
        while (true) {
            R0.b[] bVarArr = cVar.f5681f;
            if (i9 >= bVarArr.length) {
                this.f5393v = new t0(c1353pArr);
                this.f5397z = new g[0];
                eVar.getClass();
                C1448I c1448i = AbstractC1451L.f17499b;
                i0 i0Var = i0.f17552e;
                this.f5384A = new C0264n(i0Var, i0Var);
                return;
            }
            C1372o[] c1372oArr = bVarArr[i9].f5671j;
            C1372o[] c1372oArr2 = new C1372o[c1372oArr.length];
            for (int i10 = 0; i10 < c1372oArr.length; i10++) {
                C1372o c1372o = c1372oArr[i10];
                C1371n a2 = c1372o.a();
                a2.f16919N = jVar.c(c1372o);
                C1372o c1372o2 = new C1372o(a2);
                if (fVar.f3030b && ((C1073K) fVar.f3032d).e(c1372o2)) {
                    C1371n a4 = c1372o2.a();
                    a4.m = AbstractC1341D.n("application/x-media3-cues");
                    a4.f16916K = ((C1073K) fVar.f3032d).c(c1372o2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(c1372o2.f16970n);
                    String str = c1372o2.f16969k;
                    sb.append(str != null ? StringUtils.SPACE.concat(str) : StringUtils.EMPTY);
                    a4.f16929j = sb.toString();
                    a4.f16935r = Long.MAX_VALUE;
                    c1372o2 = new C1372o(a4);
                }
                c1372oArr2[i10] = c1372o2;
            }
            c1353pArr[i9] = new C1353P(Integer.toString(i9), c1372oArr2);
            i9++;
        }
    }

    @Override // S0.H
    public final long b(long j9, z0 z0Var) {
        for (g gVar : this.f5397z) {
            if (gVar.f6402a == 2) {
                return gVar.f6406e.b(j9, z0Var);
            }
        }
        return j9;
    }

    @Override // S0.l0
    public final boolean c() {
        return this.f5384A.c();
    }

    @Override // S0.k0
    public final void i(l0 l0Var) {
        G g2 = this.f5395x;
        g2.getClass();
        g2.i(this);
    }

    @Override // S0.H
    public final void k(G g2, long j9) {
        this.f5395x = g2;
        g2.f(this);
    }

    @Override // S0.l0
    public final long l() {
        return this.f5384A.l();
    }

    @Override // S0.H
    public final long m() {
        return -9223372036854775807L;
    }

    @Override // S0.H
    public final t0 n() {
        return this.f5393v;
    }

    @Override // S0.l0
    public final boolean o(Y y8) {
        return this.f5384A.o(y8);
    }

    @Override // S0.H
    public final long q(r[] rVarArr, boolean[] zArr, j0[] j0VarArr, boolean[] zArr2, long j9) {
        int i9;
        r rVar;
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 < rVarArr.length) {
            j0 j0Var = j0VarArr[i10];
            if (j0Var != null) {
                g gVar = (g) j0Var;
                r rVar2 = rVarArr[i10];
                if (rVar2 == null || !zArr[i10]) {
                    gVar.C(null);
                    j0VarArr[i10] = null;
                } else {
                    ((a) gVar.f6406e).f5380e = rVar2;
                    arrayList.add(gVar);
                }
            }
            if (j0VarArr[i10] != null || (rVar = rVarArr[i10]) == null) {
                i9 = i10;
            } else {
                int b9 = this.f5393v.b(rVar.h());
                R0.c cVar = this.f5396y;
                f fVar = this.f5385a;
                h t5 = ((A0.g) fVar.f3031c).t();
                B b10 = this.f5386b;
                if (b10 != null) {
                    t5.i(b10);
                }
                a aVar = new a(this.f5387c, cVar, b9, rVar, t5, (C1073K) fVar.f3032d, fVar.f3030b);
                i9 = i10;
                g gVar2 = new g(this.f5396y.f5681f[b9].f5662a, null, null, aVar, this, this.f5392u, j9, this.f5388d, this.f5389e, this.f5390f, this.f5391t, false);
                arrayList.add(gVar2);
                j0VarArr[i9] = gVar2;
                zArr2[i9] = true;
            }
            i10 = i9 + 1;
        }
        g[] gVarArr = new g[arrayList.size()];
        this.f5397z = gVarArr;
        arrayList.toArray(gVarArr);
        AbstractList u6 = AbstractC1484t.u(arrayList, new D4.B(23));
        this.f5394w.getClass();
        this.f5384A = new C0264n(arrayList, u6);
        return j9;
    }

    @Override // S0.l0
    public final long s() {
        return this.f5384A.s();
    }

    @Override // S0.H
    public final void t() {
        this.f5387c.a();
    }

    @Override // S0.H
    public final long u(long j9) {
        for (g gVar : this.f5397z) {
            gVar.D(j9);
        }
        return j9;
    }

    @Override // S0.H
    public final void v(long j9) {
        for (g gVar : this.f5397z) {
            gVar.v(j9);
        }
    }

    @Override // S0.l0
    public final void x(long j9) {
        this.f5384A.x(j9);
    }
}
