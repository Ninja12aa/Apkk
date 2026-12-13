package H1;

import a1.C0355g;
import a1.K;
import android.util.SparseArray;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import y0.AbstractC1506a;
import y0.C1521p;
import y0.C1526u;

/* loaded from: classes.dex */
public final class B implements a1.q {

    /* renamed from: e, reason: collision with root package name */
    public boolean f2504e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f2505f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f2506g;

    /* renamed from: h, reason: collision with root package name */
    public long f2507h;

    /* renamed from: i, reason: collision with root package name */
    public y f2508i;

    /* renamed from: j, reason: collision with root package name */
    public a1.s f2509j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f2510k;

    /* renamed from: a, reason: collision with root package name */
    public final C1526u f2500a = new C1526u(0);

    /* renamed from: c, reason: collision with root package name */
    public final C1521p f2502c = new C1521p(4096);

    /* renamed from: b, reason: collision with root package name */
    public final SparseArray f2501b = new SparseArray();

    /* renamed from: d, reason: collision with root package name */
    public final z f2503d = new z(0);

    @Override // a1.q
    public final void a(long j9, long j10) {
        long j11;
        C1526u c1526u = this.f2500a;
        synchronized (c1526u) {
            j11 = c1526u.f17728b;
        }
        boolean z8 = j11 == -9223372036854775807L;
        if (!z8) {
            long d4 = c1526u.d();
            z8 = (d4 == -9223372036854775807L || d4 == 0 || d4 == j10) ? false : true;
        }
        if (z8) {
            c1526u.f(j10);
        }
        y yVar = this.f2508i;
        if (yVar != null) {
            yVar.d(j10);
        }
        int i9 = 0;
        while (true) {
            SparseArray sparseArray = this.f2501b;
            if (i9 >= sparseArray.size()) {
                return;
            }
            A a2 = (A) sparseArray.valueAt(i9);
            a2.f2498f = false;
            a2.f2493a.a();
            i9++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    @Override // a1.q
    public final int d(a1.r rVar, a1.u uVar) {
        int i9;
        ?? r22;
        C1521p c1521p;
        InterfaceC0051i interfaceC0051i;
        AbstractC1506a.j(this.f2509j);
        long j9 = ((a1.n) rVar).f8367c;
        int i10 = (j9 > (-1L) ? 1 : (j9 == (-1L) ? 0 : -1));
        long j10 = -9223372036854775807L;
        z zVar = this.f2503d;
        if (i10 != 0 && !zVar.f2810d) {
            boolean z8 = zVar.f2812f;
            C1521p c1521p2 = zVar.f2809c;
            if (!z8) {
                a1.n nVar = (a1.n) rVar;
                long j11 = nVar.f8367c;
                int min = (int) Math.min(20000L, j11);
                long j12 = j11 - min;
                if (nVar.f8368d != j12) {
                    uVar.f8384a = j12;
                    return 1;
                }
                c1521p2.G(min);
                nVar.f8370f = 0;
                nVar.t(c1521p2.f17717a, 0, min, false);
                int i11 = c1521p2.f17718b;
                int i12 = c1521p2.f17719c - 4;
                while (true) {
                    if (i12 < i11) {
                        break;
                    }
                    if (z.b(c1521p2.f17717a, i12) == 442) {
                        c1521p2.J(i12 + 4);
                        long c3 = z.c(c1521p2);
                        if (c3 != -9223372036854775807L) {
                            j10 = c3;
                            break;
                        }
                    }
                    i12--;
                }
                zVar.f2814h = j10;
                zVar.f2812f = true;
                return 0;
            }
            if (zVar.f2814h == -9223372036854775807L) {
                zVar.a((a1.n) rVar);
                return 0;
            }
            if (zVar.f2811e) {
                long j13 = zVar.f2813g;
                if (j13 == -9223372036854775807L) {
                    zVar.a((a1.n) rVar);
                    return 0;
                }
                C1526u c1526u = zVar.f2808b;
                zVar.f2815i = c1526u.c(zVar.f2814h) - c1526u.b(j13);
                zVar.a((a1.n) rVar);
                return 0;
            }
            a1.n nVar2 = (a1.n) rVar;
            int min2 = (int) Math.min(20000L, nVar2.f8367c);
            long j14 = 0;
            if (nVar2.f8368d != j14) {
                uVar.f8384a = j14;
                return 1;
            }
            c1521p2.G(min2);
            nVar2.f8370f = 0;
            nVar2.t(c1521p2.f17717a, 0, min2, false);
            int i13 = c1521p2.f17718b;
            int i14 = c1521p2.f17719c;
            while (true) {
                if (i13 >= i14 - 3) {
                    break;
                }
                if (z.b(c1521p2.f17717a, i13) == 442) {
                    c1521p2.J(i13 + 4);
                    long c9 = z.c(c1521p2);
                    if (c9 != -9223372036854775807L) {
                        j10 = c9;
                        break;
                    }
                }
                i13++;
            }
            zVar.f2813g = j10;
            zVar.f2811e = true;
            return 0;
        }
        if (this.f2510k) {
            i9 = i10;
            r22 = 0;
        } else {
            this.f2510k = true;
            long j15 = zVar.f2815i;
            if (j15 != -9223372036854775807L) {
                i9 = i10;
                r22 = 0;
                y yVar = new y(new C0355g(0), new A0.l(zVar.f2808b), j15, j15 + 1, 0L, j9, 188L, PipesIterator.DEFAULT_QUEUE_SIZE);
                this.f2508i = yVar;
                this.f2509j.h(yVar.f2803a);
            } else {
                i9 = i10;
                r22 = 0;
                this.f2509j.h(new a1.v(j15));
            }
        }
        y yVar2 = this.f2508i;
        if (yVar2 != null && yVar2.f2805c != null) {
            return yVar2.b((a1.n) rVar, uVar);
        }
        a1.n nVar3 = (a1.n) rVar;
        nVar3.f8370f = r22;
        long u6 = i9 != 0 ? j9 - nVar3.u() : -1L;
        if (u6 != -1 && u6 < 4) {
            return -1;
        }
        C1521p c1521p3 = this.f2502c;
        if (!nVar3.t(c1521p3.f17717a, r22, 4, true)) {
            return -1;
        }
        c1521p3.J(r22);
        int k2 = c1521p3.k();
        if (k2 == 441) {
            return -1;
        }
        if (k2 == 442) {
            nVar3.t(c1521p3.f17717a, r22, 10, r22);
            c1521p3.J(9);
            nVar3.k((c1521p3.x() & 7) + 14, r22);
            return r22;
        }
        if (k2 == 443) {
            nVar3.t(c1521p3.f17717a, r22, 2, r22);
            c1521p3.J(r22);
            nVar3.k(c1521p3.D() + 6, r22);
            return r22;
        }
        if (((k2 & (-256)) >> 8) != 1) {
            nVar3.k(1, r22);
            return r22;
        }
        int i15 = k2 & 255;
        SparseArray sparseArray = this.f2501b;
        A a2 = (A) sparseArray.get(i15);
        if (!this.f2504e) {
            if (a2 == null) {
                if (i15 == 189) {
                    interfaceC0051i = new C0044b("video/mp2p");
                    this.f2505f = true;
                    this.f2507h = nVar3.f8368d;
                } else if ((k2 & 224) == 192) {
                    interfaceC0051i = new u(null, r22, "video/mp2p");
                    this.f2505f = true;
                    this.f2507h = nVar3.f8368d;
                } else if ((k2 & 240) == 224) {
                    interfaceC0051i = new k(null, "video/mp2p");
                    this.f2506g = true;
                    this.f2507h = nVar3.f8368d;
                } else {
                    interfaceC0051i = null;
                }
                if (interfaceC0051i != null) {
                    interfaceC0051i.d(this.f2509j, new H(i15, 256));
                    a2 = new A(interfaceC0051i, this.f2500a);
                    sparseArray.put(i15, a2);
                }
            }
            if (nVar3.f8368d > ((this.f2505f && this.f2506g) ? this.f2507h + 8192 : 1048576L)) {
                this.f2504e = true;
                this.f2509j.j();
            }
        }
        nVar3.t(c1521p3.f17717a, r22, 2, r22);
        c1521p3.J(r22);
        int D8 = c1521p3.D() + 6;
        if (a2 == null) {
            nVar3.k(D8, r22);
            return r22;
        }
        c1521p3.G(D8);
        nVar3.d(c1521p3.f17717a, r22, D8, r22);
        c1521p3.J(6);
        K k8 = a2.f2495c;
        c1521p3.i(k8.f8279b, r22, 3);
        k8.q(r22);
        k8.t(8);
        a2.f2496d = k8.h();
        a2.f2497e = k8.h();
        k8.t(6);
        c1521p3.i(k8.f8279b, r22, k8.i(8));
        k8.q(r22);
        a2.f2499g = 0L;
        if (a2.f2496d) {
            k8.t(4);
            k8.t(1);
            k8.t(1);
            long i16 = (k8.i(3) << 30) | (k8.i(15) << 15) | k8.i(15);
            k8.t(1);
            boolean z9 = a2.f2498f;
            C1526u c1526u2 = a2.f2494b;
            if (z9 || !a2.f2497e) {
                c1521p = c1521p3;
            } else {
                k8.t(4);
                k8.t(1);
                c1521p = c1521p3;
                k8.t(1);
                k8.t(1);
                c1526u2.b((k8.i(15) << 15) | (k8.i(3) << 30) | k8.i(15));
                a2.f2498f = true;
            }
            a2.f2499g = c1526u2.b(i16);
        } else {
            c1521p = c1521p3;
        }
        long j16 = a2.f2499g;
        InterfaceC0051i interfaceC0051i2 = a2.f2493a;
        interfaceC0051i2.f(4, j16);
        interfaceC0051i2.c(c1521p);
        interfaceC0051i2.e(false);
        c1521p.I(c1521p.f17717a.length);
        return 0;
    }

    @Override // a1.q
    public final boolean i(a1.r rVar) {
        byte[] bArr = new byte[14];
        a1.n nVar = (a1.n) rVar;
        nVar.t(bArr, 0, 14, false);
        if (442 == (((bArr[0] & ForkServer.ERROR) << 24) | ((bArr[1] & ForkServer.ERROR) << 16) | ((bArr[2] & ForkServer.ERROR) << 8) | (bArr[3] & ForkServer.ERROR)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            nVar.b(bArr[13] & 7, false);
            nVar.t(bArr, 0, 3, false);
            if (1 == (((bArr[0] & ForkServer.ERROR) << 16) | ((bArr[1] & ForkServer.ERROR) << 8) | (bArr[2] & ForkServer.ERROR))) {
                return true;
            }
        }
        return false;
    }

    @Override // a1.q
    public final void l(a1.s sVar) {
        this.f2509j = sVar;
    }

    @Override // a1.q
    public final void release() {
    }
}
