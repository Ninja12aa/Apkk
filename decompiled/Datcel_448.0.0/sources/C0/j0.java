package C0;

import android.util.Pair;
import java.io.IOException;
import y0.C1525t;

/* loaded from: classes.dex */
public final class j0 implements S0.P, H0.g {

    /* renamed from: a, reason: collision with root package name */
    public final l0 f921a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m0 f922b;

    public j0(m0 m0Var, l0 l0Var) {
        this.f922b = m0Var;
        this.f921a = l0Var;
    }

    @Override // S0.P
    public final void D(int i9, S0.J j9, S0.B b9, P0.g gVar) {
        Pair a2 = a(i9, j9);
        if (a2 != null) {
            ((C1525t) this.f922b.f958j).c(new g0(this, a2, b9, gVar, 0));
        }
    }

    public final Pair a(int i9, S0.J j9) {
        S0.J j10;
        l0 l0Var = this.f921a;
        S0.J j11 = null;
        if (j9 != null) {
            int i10 = 0;
            while (true) {
                if (i10 >= l0Var.f944c.size()) {
                    j10 = null;
                    break;
                }
                if (((S0.J) l0Var.f944c.get(i10)).f5901d == j9.f5901d) {
                    Object obj = l0Var.f943b;
                    int i11 = AbstractC0006a.f788d;
                    j10 = j9.a(Pair.create(obj, j9.f5898a));
                    break;
                }
                i10++;
            }
            if (j10 == null) {
                return null;
            }
            j11 = j10;
        }
        return Pair.create(Integer.valueOf(i9 + l0Var.f945d), j11);
    }

    @Override // S0.P
    public final void d(int i9, S0.J j9, S0.B b9, P0.g gVar) {
        Pair a2 = a(i9, j9);
        if (a2 != null) {
            ((C1525t) this.f922b.f958j).c(new g0(this, a2, b9, gVar, 1));
        }
    }

    @Override // S0.P
    public final void f(int i9, S0.J j9, final S0.B b9, final P0.g gVar, final IOException iOException, final boolean z8) {
        final Pair a2 = a(i9, j9);
        if (a2 != null) {
            ((C1525t) this.f922b.f958j).c(new Runnable() { // from class: C0.i0
                @Override // java.lang.Runnable
                public final void run() {
                    D0.f fVar = (D0.f) j0.this.f922b.f957i;
                    Pair pair = a2;
                    fVar.f(((Integer) pair.first).intValue(), (S0.J) pair.second, b9, gVar, iOException, z8);
                }
            });
        }
    }

    @Override // S0.P
    public final void n(int i9, S0.J j9, final S0.B b9, final P0.g gVar, final int i10) {
        final Pair a2 = a(i9, j9);
        if (a2 != null) {
            ((C1525t) this.f922b.f958j).c(new Runnable() { // from class: C0.h0
                @Override // java.lang.Runnable
                public final void run() {
                    D0.f fVar = (D0.f) j0.this.f922b.f957i;
                    Pair pair = a2;
                    fVar.n(((Integer) pair.first).intValue(), (S0.J) pair.second, b9, gVar, i10);
                }
            });
        }
    }

    @Override // S0.P
    public final void u(int i9, S0.J j9, P0.g gVar) {
        Pair a2 = a(i9, j9);
        if (a2 != null) {
            ((C1525t) this.f922b.f958j).c(new f0(this, a2, gVar, 1));
        }
    }

    @Override // S0.P
    public final void v(int i9, S0.J j9, P0.g gVar) {
        Pair a2 = a(i9, j9);
        if (a2 != null) {
            ((C1525t) this.f922b.f958j).c(new f0(this, a2, gVar, 0));
        }
    }
}
