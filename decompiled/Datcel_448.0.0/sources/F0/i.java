package F0;

import O0.C0195f;
import O0.C0196g;
import O0.D;
import O0.u;
import O0.v;
import O0.z;
import S0.B;
import S0.h0;
import android.net.Uri;
import java.io.IOException;
import java.net.BindException;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import x4.AbstractC1451L;

/* loaded from: classes.dex */
public final class i implements W0.i, h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2142a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2143b;

    public /* synthetic */ i(Object obj, int i9) {
        this.f2142a = i9;
        this.f2143b = obj;
    }

    @Override // S0.h0
    public void a() {
        O0.s sVar = (O0.s) this.f2143b;
        sVar.f4934b.post(new O0.p(sVar, 1));
    }

    public void c(b bVar) {
        boolean z8 = bVar instanceof u;
        O0.s sVar = (O0.s) this.f2143b;
        if (!z8 || sVar.f4932I) {
            sVar.f4944y = bVar;
        } else {
            O0.s.e(sVar);
        }
    }

    public void e(long j9, AbstractC1451L abstractC1451L) {
        C0195f c0195f;
        ArrayList arrayList = new ArrayList(abstractC1451L.size());
        for (int i9 = 0; i9 < abstractC1451L.size(); i9++) {
            String path = ((D) abstractC1451L.get(i9)).f4785c.getPath();
            path.getClass();
            arrayList.add(path);
        }
        for (int i10 = 0; i10 < ((O0.s) this.f2143b).f4938f.size(); i10++) {
            if (!arrayList.contains(((O0.q) ((O0.s) this.f2143b).f4938f.get(i10)).f4915b.f4842b.f4957b.getPath())) {
                v vVar = (v) ((O0.s) this.f2143b).f4939t.f2012b;
                vVar.f4955z = false;
                vVar.x();
                if (((O0.s) this.f2143b).f()) {
                    O0.s sVar = (O0.s) this.f2143b;
                    sVar.f4927D = true;
                    sVar.f4924A = -9223372036854775807L;
                    sVar.f4945z = -9223372036854775807L;
                    sVar.f4925B = -9223372036854775807L;
                }
            }
        }
        for (int i11 = 0; i11 < abstractC1451L.size(); i11++) {
            D d4 = (D) abstractC1451L.get(i11);
            O0.s sVar2 = (O0.s) this.f2143b;
            Uri uri = d4.f4785c;
            int i12 = 0;
            while (true) {
                ArrayList arrayList2 = sVar2.f4937e;
                if (i12 >= arrayList2.size()) {
                    c0195f = null;
                    break;
                }
                if (!((O0.r) arrayList2.get(i12)).f4921d) {
                    O0.q qVar = ((O0.r) arrayList2.get(i12)).f4918a;
                    if (qVar.f4915b.f4842b.f4957b.equals(uri)) {
                        c0195f = qVar.f4915b;
                        break;
                    }
                }
                i12++;
            }
            if (c0195f != null) {
                long j10 = d4.f4783a;
                if (j10 != -9223372036854775807L) {
                    C0196g c0196g = c0195f.f4848u;
                    c0196g.getClass();
                    if (!c0196g.f4860h) {
                        c0195f.f4848u.f4861i = j10;
                    }
                }
                int i13 = d4.f4784b;
                C0196g c0196g2 = c0195f.f4848u;
                c0196g2.getClass();
                if (!c0196g2.f4860h) {
                    c0195f.f4848u.f4862j = i13;
                }
                if (((O0.s) this.f2143b).f()) {
                    O0.s sVar3 = (O0.s) this.f2143b;
                    if (sVar3.f4924A == sVar3.f4945z) {
                        long j11 = d4.f4783a;
                        c0195f.f4851x = j9;
                        c0195f.f4852y = j11;
                    }
                }
            }
        }
        if (!((O0.s) this.f2143b).f()) {
            O0.s sVar4 = (O0.s) this.f2143b;
            long j12 = sVar4.f4925B;
            if (j12 == -9223372036854775807L || !sVar4.f4932I) {
                return;
            }
            sVar4.u(j12);
            ((O0.s) this.f2143b).f4925B = -9223372036854775807L;
            return;
        }
        O0.s sVar5 = (O0.s) this.f2143b;
        long j13 = sVar5.f4924A;
        long j14 = sVar5.f4945z;
        if (j13 == j14) {
            sVar5.f4924A = -9223372036854775807L;
            sVar5.f4945z = -9223372036854775807L;
        } else {
            sVar5.f4924A = -9223372036854775807L;
            sVar5.u(j14);
        }
    }

    public void f(String str, IOException iOException) {
        ((O0.s) this.f2143b).f4943x = iOException == null ? new IOException(str) : new IOException(str, iOException);
    }

    @Override // W0.i
    public final void i(W0.k kVar, long j9, long j10, boolean z8) {
        switch (this.f2142a) {
            case 0:
                ((j) this.f2143b).z((W0.q) kVar, j10);
                break;
            case 1:
                break;
            case 2:
                break;
        }
    }

    @Override // W0.i
    public final I1.f p(W0.k kVar, long j9, long j10, IOException iOException, int i9) {
        switch (this.f2142a) {
            case 0:
                W0.q qVar = (W0.q) kVar;
                j jVar = (j) this.f2143b;
                jVar.getClass();
                long j11 = qVar.f7225a;
                Uri uri = qVar.f7228d.f3c;
                jVar.f2147D.g(new B(j10), qVar.f7227c, iOException, true);
                jVar.f2177z.getClass();
                jVar.A(iOException);
                break;
            case 1:
                C0195f c0195f = (C0195f) kVar;
                O0.s sVar = (O0.s) this.f2143b;
                if (!sVar.f4929F) {
                    sVar.f4943x = iOException;
                } else if (iOException.getCause() instanceof BindException) {
                    int i10 = sVar.f4931H;
                    sVar.f4931H = i10 + 1;
                    if (i10 < 3) {
                        break;
                    }
                } else {
                    sVar.f4944y = new b(c0195f.f4842b.f4957b.toString(), iOException);
                }
                break;
            case 2:
                if (!((z) this.f2143b).f4972f) {
                    A0.l lVar = ((z) this.f2143b).f4967a;
                }
                break;
            default:
                ((f) this.f2143b).f2130a.A(iOException);
                break;
        }
        return W0.n.f7220e;
    }

    @Override // W0.i
    public final void r(W0.k kVar, long j9, long j10) {
        boolean z8;
        switch (this.f2142a) {
            case 0:
                W0.q qVar = (W0.q) kVar;
                j jVar = (j) this.f2143b;
                jVar.getClass();
                long j11 = qVar.f7225a;
                Uri uri = qVar.f7228d.f3c;
                B b9 = new B(j10);
                jVar.f2177z.getClass();
                jVar.f2147D.d(b9, qVar.f7227c);
                jVar.f2167Y = ((Long) qVar.f7230f).longValue() - j9;
                jVar.B(true);
                return;
            case 1:
                C0195f c0195f = (C0195f) kVar;
                O0.s sVar = (O0.s) this.f2143b;
                if (sVar.s() == 0) {
                    if (sVar.f4932I) {
                        return;
                    }
                    O0.s.e(sVar);
                    return;
                }
                int i9 = 0;
                while (true) {
                    ArrayList arrayList = sVar.f4937e;
                    if (i9 < arrayList.size()) {
                        O0.r rVar = (O0.r) arrayList.get(i9);
                        if (rVar.f4918a.f4915b == c0195f) {
                            rVar.a();
                        } else {
                            i9++;
                        }
                    }
                }
                sVar.f4936d.f4893B = 1;
                return;
            case 2:
                return;
            default:
                f fVar = (f) this.f2143b;
                synchronized (X0.b.f7334b) {
                    z8 = X0.b.f7335c;
                }
                if (z8) {
                    fVar.b();
                    return;
                } else {
                    fVar.f2130a.A(new IOException(new ConcurrentModificationException()));
                    return;
                }
        }
    }

    private final void b(W0.k kVar, long j9, long j10, boolean z8) {
    }
}
