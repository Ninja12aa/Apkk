package I0;

import B2.v;
import S0.j0;
import java.util.ArrayList;
import java.util.Iterator;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class n implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f3120a;

    /* renamed from: b, reason: collision with root package name */
    public final r f3121b;

    /* renamed from: c, reason: collision with root package name */
    public int f3122c = -1;

    public n(r rVar, int i9) {
        this.f3121b = rVar;
        this.f3120a = i9;
    }

    @Override // S0.j0
    public final void a() {
        int i9 = this.f3122c;
        r rVar = this.f3121b;
        if (i9 == -2) {
            rVar.f();
            throw new F0.b(v.k("Unable to bind a sample queue to TrackGroup with MIME type ", rVar.f3155V.a(this.f3120a).f16807d[0].f16970n, "."));
        }
        if (i9 == -1) {
            rVar.G();
        } else if (i9 != -3) {
            rVar.G();
            rVar.f3143I[i9].w();
        }
    }

    public final void b() {
        AbstractC1506a.c(this.f3122c == -1);
        r rVar = this.f3121b;
        rVar.f();
        rVar.f3157X.getClass();
        int[] iArr = rVar.f3157X;
        int i9 = this.f3120a;
        int i10 = iArr[i9];
        if (i10 == -1) {
            if (rVar.f3156W.contains(rVar.f3155V.a(i9))) {
                i10 = -3;
            }
            i10 = -2;
        } else {
            boolean[] zArr = rVar.f3161a0;
            if (!zArr[i10]) {
                zArr[i10] = true;
            }
            i10 = -2;
        }
        this.f3122c = i10;
    }

    public final boolean c() {
        int i9 = this.f3122c;
        return (i9 == -1 || i9 == -3 || i9 == -2) ? false : true;
    }

    @Override // S0.j0
    public final boolean f() {
        if (this.f3122c == -3) {
            return true;
        }
        if (!c()) {
            return false;
        }
        int i9 = this.f3122c;
        r rVar = this.f3121b;
        return !rVar.E() && rVar.f3143I[i9].u(rVar.f3171g0);
    }

    @Override // S0.j0
    public final int g(A0.l lVar, B0.g gVar, int i9) {
        C1372o c1372o;
        if (this.f3122c == -3) {
            gVar.i(4);
            return -4;
        }
        if (c()) {
            int i10 = this.f3122c;
            r rVar = this.f3121b;
            if (!rVar.E()) {
                ArrayList arrayList = rVar.f3135A;
                int i11 = 0;
                if (!arrayList.isEmpty()) {
                    int i12 = 0;
                    loop0: while (i12 < arrayList.size() - 1) {
                        int i13 = ((k) arrayList.get(i12)).f3082x;
                        int length = rVar.f3143I.length;
                        for (int i14 = 0; i14 < length; i14++) {
                            if (rVar.f3161a0[i14] && rVar.f3143I[i14].y() == i13) {
                                break loop0;
                            }
                        }
                        i12++;
                    }
                    AbstractC1527v.R(arrayList, 0, i12);
                    k kVar = (k) arrayList.get(0);
                    C1372o c1372o2 = kVar.f6379d;
                    if (!c1372o2.equals(rVar.f3153T)) {
                        rVar.f3180x.b(rVar.f3162b, c1372o2, kVar.f6380e, kVar.f6381f, kVar.f6382t);
                    }
                    rVar.f3153T = c1372o2;
                }
                if (arrayList.isEmpty() || ((k) arrayList.get(0)).h()) {
                    int z8 = rVar.f3143I[i10].z(lVar, gVar, i9, rVar.f3171g0);
                    if (z8 == -5) {
                        C1372o c1372o3 = (C1372o) lVar.f51c;
                        c1372o3.getClass();
                        if (i10 == rVar.f3149O) {
                            int l = D3.c.l(rVar.f3143I[i10].y());
                            while (i11 < arrayList.size() && ((k) arrayList.get(i11)).f3082x != l) {
                                i11++;
                            }
                            if (i11 < arrayList.size()) {
                                c1372o = ((k) arrayList.get(i11)).f6379d;
                            } else {
                                c1372o = rVar.f3152S;
                                c1372o.getClass();
                            }
                            c1372o3 = c1372o3.d(c1372o);
                        }
                        lVar.f51c = c1372o3;
                    }
                    return z8;
                }
            }
        }
        return -3;
    }

    @Override // S0.j0
    public final int h(long j9) {
        Object next;
        Object obj;
        if (!c()) {
            return 0;
        }
        int i9 = this.f3122c;
        r rVar = this.f3121b;
        if (rVar.E()) {
            return 0;
        }
        q qVar = rVar.f3143I[i9];
        int s5 = qVar.s(j9, rVar.f3171g0);
        ArrayList arrayList = rVar.f3135A;
        if (arrayList != null) {
            if (!arrayList.isEmpty()) {
                obj = arrayList.get(arrayList.size() - 1);
            }
            obj = null;
        } else {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                do {
                    next = it.next();
                } while (it.hasNext());
                obj = next;
            }
            obj = null;
        }
        k kVar = (k) obj;
        if (kVar != null && !kVar.h()) {
            s5 = Math.min(s5, kVar.g(i9) - qVar.q());
        }
        qVar.E(s5);
        return s5;
    }
}
