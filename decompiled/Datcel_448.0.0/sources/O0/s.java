package O0;

import C0.Y;
import C0.z0;
import S0.j0;
import S0.t0;
import android.net.Uri;
import android.os.Handler;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import javax.net.SocketFactory;
import v0.C1353P;
import v0.C1372o;
import x4.AbstractC1444E;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import x4.i0;
import x4.n0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class s implements S0.H {

    /* renamed from: A, reason: collision with root package name */
    public long f4924A;

    /* renamed from: B, reason: collision with root package name */
    public long f4925B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f4926C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f4927D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f4928E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f4929F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f4930G;

    /* renamed from: H, reason: collision with root package name */
    public int f4931H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f4932I;

    /* renamed from: a, reason: collision with root package name */
    public final W0.e f4933a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f4934b = AbstractC1527v.n(null);

    /* renamed from: c, reason: collision with root package name */
    public final F0.i f4935c;

    /* renamed from: d, reason: collision with root package name */
    public final n f4936d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f4937e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f4938f;

    /* renamed from: t, reason: collision with root package name */
    public final E0.x f4939t;

    /* renamed from: u, reason: collision with root package name */
    public final InterfaceC0193d f4940u;

    /* renamed from: v, reason: collision with root package name */
    public S0.G f4941v;

    /* renamed from: w, reason: collision with root package name */
    public i0 f4942w;

    /* renamed from: x, reason: collision with root package name */
    public IOException f4943x;

    /* renamed from: y, reason: collision with root package name */
    public F0.b f4944y;

    /* renamed from: z, reason: collision with root package name */
    public long f4945z;

    public s(W0.e eVar, InterfaceC0193d interfaceC0193d, Uri uri, E0.x xVar, String str, SocketFactory socketFactory) {
        this.f4933a = eVar;
        this.f4940u = interfaceC0193d;
        this.f4939t = xVar;
        F0.i iVar = new F0.i(this, 1);
        this.f4935c = iVar;
        this.f4936d = new n(iVar, iVar, str, uri, socketFactory);
        this.f4937e = new ArrayList();
        this.f4938f = new ArrayList();
        this.f4924A = -9223372036854775807L;
        this.f4945z = -9223372036854775807L;
        this.f4925B = -9223372036854775807L;
    }

    public static void a(s sVar) {
        sVar.f4926C = true;
        int i9 = 0;
        while (true) {
            ArrayList arrayList = sVar.f4937e;
            if (i9 >= arrayList.size()) {
                return;
            }
            sVar.f4926C = ((r) arrayList.get(i9)).f4921d & sVar.f4926C;
            i9++;
        }
    }

    public static void d(s sVar) {
        if (sVar.f4928E || sVar.f4929F) {
            return;
        }
        int i9 = 0;
        int i10 = 0;
        while (true) {
            ArrayList arrayList = sVar.f4937e;
            if (i10 >= arrayList.size()) {
                sVar.f4929F = true;
                AbstractC1451L D8 = AbstractC1451L.D(arrayList);
                AbstractC1484t.d(4, "initialCapacity");
                Object[] objArr = new Object[4];
                int i11 = 0;
                while (i9 < D8.size()) {
                    S0.i0 i0Var = ((r) D8.get(i9)).f4920c;
                    String num = Integer.toString(i9);
                    C1372o t5 = i0Var.t();
                    t5.getClass();
                    C1353P c1353p = new C1353P(num, t5);
                    int i12 = i11 + 1;
                    int e9 = AbstractC1444E.e(objArr.length, i12);
                    if (e9 > objArr.length) {
                        objArr = Arrays.copyOf(objArr, e9);
                    }
                    objArr[i11] = c1353p;
                    i9++;
                    i11 = i12;
                }
                sVar.f4942w = AbstractC1451L.B(i11, objArr);
                S0.G g2 = sVar.f4941v;
                g2.getClass();
                g2.f(sVar);
                return;
            }
            if (((r) arrayList.get(i10)).f4920c.t() == null) {
                return;
            } else {
                i10++;
            }
        }
    }

    public static void e(s sVar) {
        sVar.f4932I = true;
        n nVar = sVar.f4936d;
        nVar.getClass();
        try {
            nVar.close();
            z zVar = new z(new A0.l(nVar));
            nVar.f4906v = zVar;
            zVar.a(nVar.c(nVar.f4905u));
            nVar.f4908x = null;
            nVar.f4895D = false;
            nVar.f4892A = null;
        } catch (IOException e9) {
            nVar.f4899b.c(new F0.b(e9));
        }
        InterfaceC0193d g2 = sVar.f4940u.g();
        if (g2 == null) {
            sVar.f4944y = new F0.b("No fallback data channel factory for TCP retry");
            return;
        }
        ArrayList arrayList = sVar.f4937e;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        ArrayList arrayList3 = sVar.f4938f;
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            r rVar = (r) arrayList.get(i9);
            if (rVar.f4921d) {
                arrayList2.add(rVar);
            } else {
                q qVar = rVar.f4918a;
                r rVar2 = new r(sVar, qVar.f4914a, i9, g2);
                arrayList2.add(rVar2);
                q qVar2 = rVar2.f4918a;
                rVar2.f4919b.f(qVar2.f4915b, sVar.f4935c, 0);
                if (arrayList3.contains(qVar)) {
                    arrayList4.add(qVar2);
                }
            }
        }
        AbstractC1451L D8 = AbstractC1451L.D(arrayList);
        arrayList.clear();
        arrayList.addAll(arrayList2);
        arrayList3.clear();
        arrayList3.addAll(arrayList4);
        for (int i10 = 0; i10 < D8.size(); i10++) {
            ((r) D8.get(i10)).a();
        }
    }

    @Override // S0.l0
    public final boolean c() {
        if (this.f4926C) {
            return false;
        }
        int i9 = this.f4936d.f4893B;
        return i9 == 2 || i9 == 1;
    }

    public final boolean f() {
        return this.f4924A != -9223372036854775807L;
    }

    public final void g() {
        ArrayList arrayList;
        boolean z8 = true;
        int i9 = 0;
        while (true) {
            arrayList = this.f4938f;
            if (i9 >= arrayList.size()) {
                break;
            }
            z8 &= ((q) arrayList.get(i9)).f4916c != null;
            i9++;
        }
        if (z8 && this.f4930G) {
            n nVar = this.f4936d;
            nVar.f4902e.addAll(arrayList);
            nVar.b();
        }
    }

    @Override // S0.H
    public final void k(S0.G g2, long j9) {
        n nVar = this.f4936d;
        this.f4941v = g2;
        try {
            nVar.getClass();
            try {
                nVar.f4906v.a(nVar.c(nVar.f4905u));
                Uri uri = nVar.f4905u;
                String str = nVar.f4908x;
                D0.k kVar = nVar.f4904t;
                kVar.q(kVar.k(4, str, n0.f17576t, uri));
            } catch (IOException e9) {
                AbstractC1527v.g(nVar.f4906v);
                throw e9;
            }
        } catch (IOException e10) {
            this.f4943x = e10;
            AbstractC1527v.g(nVar);
        }
    }

    @Override // S0.l0
    public final long l() {
        return s();
    }

    @Override // S0.H
    public final long m() {
        if (!this.f4927D) {
            return -9223372036854775807L;
        }
        this.f4927D = false;
        return 0L;
    }

    @Override // S0.H
    public final t0 n() {
        AbstractC1506a.i(this.f4929F);
        i0 i0Var = this.f4942w;
        i0Var.getClass();
        return new t0((C1353P[]) i0Var.toArray(new C1353P[0]));
    }

    @Override // S0.l0
    public final boolean o(Y y8) {
        return c();
    }

    @Override // S0.H
    public final long q(V0.r[] rVarArr, boolean[] zArr, j0[] j0VarArr, boolean[] zArr2, long j9) {
        ArrayList arrayList;
        for (int i9 = 0; i9 < rVarArr.length; i9++) {
            if (j0VarArr[i9] != null && (rVarArr[i9] == null || !zArr[i9])) {
                j0VarArr[i9] = null;
            }
        }
        ArrayList arrayList2 = this.f4938f;
        arrayList2.clear();
        int i10 = 0;
        while (true) {
            int length = rVarArr.length;
            arrayList = this.f4937e;
            if (i10 >= length) {
                break;
            }
            V0.r rVar = rVarArr[i10];
            if (rVar != null) {
                C1353P h9 = rVar.h();
                i0 i0Var = this.f4942w;
                i0Var.getClass();
                int indexOf = i0Var.indexOf(h9);
                r rVar2 = (r) arrayList.get(indexOf);
                rVar2.getClass();
                arrayList2.add(rVar2.f4918a);
                if (this.f4942w.contains(h9) && j0VarArr[i10] == null) {
                    j0VarArr[i10] = new L0.w(this, indexOf);
                    zArr2[i10] = true;
                }
            }
            i10++;
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            r rVar3 = (r) arrayList.get(i11);
            if (!arrayList2.contains(rVar3.f4918a)) {
                rVar3.a();
            }
        }
        this.f4930G = true;
        if (j9 != 0) {
            this.f4945z = j9;
            this.f4924A = j9;
            this.f4925B = j9;
        }
        g();
        return j9;
    }

    @Override // S0.l0
    public final long s() {
        if (!this.f4926C) {
            ArrayList arrayList = this.f4937e;
            if (!arrayList.isEmpty()) {
                long j9 = this.f4945z;
                if (j9 != -9223372036854775807L) {
                    return j9;
                }
                boolean z8 = true;
                long j10 = Long.MAX_VALUE;
                for (int i9 = 0; i9 < arrayList.size(); i9++) {
                    r rVar = (r) arrayList.get(i9);
                    if (!rVar.f4921d) {
                        j10 = Math.min(j10, rVar.f4920c.n());
                        z8 = false;
                    }
                }
                if (z8 || j10 == Long.MIN_VALUE) {
                    return 0L;
                }
                return j10;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // S0.H
    public final void t() {
        IOException iOException = this.f4943x;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // S0.H
    public final long u(long j9) {
        if (s() == 0 && !this.f4932I) {
            this.f4925B = j9;
            return j9;
        }
        v(j9);
        this.f4945z = j9;
        if (f()) {
            n nVar = this.f4936d;
            int i9 = nVar.f4893B;
            if (i9 != 1) {
                if (i9 != 2) {
                    throw new IllegalStateException();
                }
                this.f4924A = j9;
                nVar.d(j9);
                return j9;
            }
        } else {
            int i10 = 0;
            while (true) {
                ArrayList arrayList = this.f4937e;
                if (i10 >= arrayList.size()) {
                    break;
                }
                if (((r) arrayList.get(i10)).f4920c.D(j9, this.f4926C)) {
                    i10++;
                } else {
                    this.f4924A = j9;
                    if (this.f4926C) {
                        for (int i11 = 0; i11 < this.f4937e.size(); i11++) {
                            r rVar = (r) this.f4937e.get(i11);
                            AbstractC1506a.i(rVar.f4921d);
                            rVar.f4921d = false;
                            a(rVar.f4923f);
                            rVar.f4919b.f(rVar.f4918a.f4915b, rVar.f4923f.f4935c, 0);
                        }
                        if (this.f4932I) {
                            this.f4936d.e(AbstractC1527v.Y(j9));
                        } else {
                            this.f4936d.d(j9);
                        }
                    } else {
                        this.f4936d.d(j9);
                    }
                    for (int i12 = 0; i12 < this.f4937e.size(); i12++) {
                        r rVar2 = (r) this.f4937e.get(i12);
                        if (!rVar2.f4921d) {
                            C0196g c0196g = rVar2.f4918a.f4915b.f4848u;
                            c0196g.getClass();
                            synchronized (c0196g.f4857e) {
                                c0196g.f4863k = true;
                            }
                            rVar2.f4920c.B(false);
                            rVar2.f4920c.f6094t = j9;
                        }
                    }
                }
            }
        }
        return j9;
    }

    @Override // S0.H
    public final void v(long j9) {
        if (f()) {
            return;
        }
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f4937e;
            if (i9 >= arrayList.size()) {
                return;
            }
            r rVar = (r) arrayList.get(i9);
            if (!rVar.f4921d) {
                rVar.f4920c.g(j9, true);
            }
            i9++;
        }
    }

    @Override // S0.l0
    public final void x(long j9) {
    }

    @Override // S0.H
    public final long b(long j9, z0 z0Var) {
        return j9;
    }
}
