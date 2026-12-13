package v1;

import A0.n;
import S0.d0;
import a1.AbstractC0350b;
import a1.C;
import a1.I;
import a1.q;
import a1.r;
import a1.s;
import a1.u;
import java.util.Arrays;
import p7.C1073K;
import v0.C1342E;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class d implements q {

    /* renamed from: a, reason: collision with root package name */
    public s f17056a;

    /* renamed from: b, reason: collision with root package name */
    public h f17057b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f17058c;

    @Override // a1.q
    public final void a(long j9, long j10) {
        h hVar = this.f17057b;
        if (hVar != null) {
            n nVar = hVar.f17069a;
            e eVar = (e) nVar.f66d;
            eVar.f17059a = 0;
            eVar.f17060b = 0L;
            eVar.f17061c = 0;
            eVar.f17062d = 0;
            eVar.f17063e = 0;
            ((C1521p) nVar.f67e).G(0);
            nVar.f64b = -1;
            nVar.f63a = false;
            if (j9 == 0) {
                hVar.d(!hVar.l);
                return;
            }
            if (hVar.f17076h != 0) {
                long j11 = (hVar.f17077i * j10) / 1000000;
                hVar.f17073e = j11;
                f fVar = hVar.f17072d;
                String str = AbstractC1527v.f17731a;
                fVar.f(j11);
                hVar.f17076h = 2;
            }
        }
    }

    public final boolean b(a1.n nVar) {
        boolean z8;
        e eVar = new e();
        if (eVar.a(nVar, true) && (eVar.f17059a & 2) == 2) {
            int min = Math.min(eVar.f17063e, 8);
            C1521p c1521p = new C1521p(min);
            nVar.t(c1521p.f17717a, 0, min, false);
            c1521p.J(0);
            if (c1521p.a() >= 5 && c1521p.x() == 127 && c1521p.z() == 1179402563) {
                this.f17057b = new c();
                return true;
            }
            c1521p.J(0);
            try {
                z8 = AbstractC0350b.A(1, c1521p, true);
            } catch (C1342E unused) {
                z8 = false;
            }
            if (z8) {
                this.f17057b = new i();
            } else {
                c1521p.J(0);
                if (g.e(c1521p, g.f17066o)) {
                    this.f17057b = new g();
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0180 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0181  */
    @Override // a1.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(r rVar, u uVar) {
        int i9;
        C1521p c1521p;
        byte[] bArr;
        AbstractC1506a.j(this.f17056a);
        if (this.f17057b == null) {
            a1.n nVar = (a1.n) rVar;
            if (!b(nVar)) {
                throw C1342E.a(null, "Failed to determine bitstream type");
            }
            nVar.f8370f = 0;
        }
        if (!this.f17058c) {
            I w9 = this.f17056a.w(0, 1);
            this.f17056a.j();
            h hVar = this.f17057b;
            hVar.f17071c = this.f17056a;
            hVar.f17070b = w9;
            hVar.d(true);
            this.f17058c = true;
        }
        h hVar2 = this.f17057b;
        AbstractC1506a.j(hVar2.f17070b);
        String str = AbstractC1527v.f17731a;
        int i10 = hVar2.f17076h;
        n nVar2 = hVar2.f17069a;
        if (i10 != 0) {
            if (i10 == 1) {
                ((a1.n) rVar).k((int) hVar2.f17074f, false);
                hVar2.f17076h = 2;
                return 0;
            }
            if (i10 != 2) {
                if (i10 == 3) {
                    return -1;
                }
                throw new IllegalStateException();
            }
            a1.n nVar3 = (a1.n) rVar;
            long b9 = hVar2.f17072d.b(nVar3);
            if (b9 >= 0) {
                uVar.f8384a = b9;
                return 1;
            }
            if (b9 < -1) {
                hVar2.a(-(b9 + 2));
            }
            if (!hVar2.l) {
                C a2 = hVar2.f17072d.a();
                AbstractC1506a.j(a2);
                hVar2.f17071c.h(a2);
                I i11 = hVar2.f17070b;
                a2.k();
                i11.getClass();
                hVar2.l = true;
            }
            if (hVar2.f17079k <= 0 && !nVar2.b(nVar3)) {
                hVar2.f17076h = 3;
                return -1;
            }
            hVar2.f17079k = 0L;
            C1521p c1521p2 = (C1521p) nVar2.f67e;
            long b10 = hVar2.b(c1521p2);
            if (b10 >= 0) {
                long j9 = hVar2.f17075g;
                if (j9 + b10 >= hVar2.f17073e) {
                    hVar2.f17070b.d(c1521p2, c1521p2.f17719c, 0);
                    hVar2.f17070b.b((j9 * 1000000) / hVar2.f17077i, 1, c1521p2.f17719c, 0, null);
                    hVar2.f17073e = -1L;
                }
            }
            hVar2.f17075g += b10;
            return 0;
        }
        while (true) {
            a1.n nVar4 = (a1.n) rVar;
            if (!nVar2.b(nVar4)) {
                hVar2.f17076h = 3;
                return -1;
            }
            long j10 = nVar4.f8368d;
            long j11 = hVar2.f17074f;
            hVar2.f17079k = j10 - j11;
            l5.g gVar = hVar2.f17078j;
            C1521p c1521p3 = (C1521p) nVar2.f67e;
            if (hVar2.c(c1521p3, j11, gVar)) {
                hVar2.f17074f = ((a1.n) rVar).f8368d;
            } else {
                C1372o c1372o = (C1372o) hVar2.f17078j.f14178b;
                hVar2.f17077i = c1372o.f16950G;
                if (!hVar2.m) {
                    hVar2.f17070b.c(c1372o);
                    hVar2.m = true;
                }
                d0 d0Var = (d0) hVar2.f17078j.f14179c;
                if (d0Var != null) {
                    hVar2.f17072d = d0Var;
                } else {
                    long j12 = ((a1.n) rVar).f8367c;
                    if (j12 != -1) {
                        e eVar = (e) nVar2.f66d;
                        i9 = 2;
                        c1521p = c1521p3;
                        hVar2.f17072d = new b(hVar2, hVar2.f17074f, j12, eVar.f17062d + eVar.f17063e, eVar.f17060b, (eVar.f17059a & 4) != 0);
                        hVar2.f17076h = i9;
                        bArr = c1521p.f17717a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        c1521p.H(Arrays.copyOf(bArr, Math.max(65025, c1521p.f17719c)), c1521p.f17719c);
                        return 0;
                    }
                    hVar2.f17072d = new C1073K();
                }
                i9 = 2;
                c1521p = c1521p3;
                hVar2.f17076h = i9;
                bArr = c1521p.f17717a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // a1.q
    public final boolean i(r rVar) {
        try {
            return b((a1.n) rVar);
        } catch (C1342E unused) {
            return false;
        }
    }

    @Override // a1.q
    public final void l(s sVar) {
        this.f17056a = sVar;
    }

    @Override // a1.q
    public final void release() {
    }
}
