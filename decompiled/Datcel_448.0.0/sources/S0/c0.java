package S0;

import C0.C0030x;
import android.os.Looper;
import v0.AbstractC1352O;
import v0.C1372o;
import v0.C1378u;
import v0.C1381x;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import z5.C1563d;

/* loaded from: classes.dex */
public final class c0 extends AbstractC0251a {

    /* renamed from: A, reason: collision with root package name */
    public boolean f6017A = true;

    /* renamed from: B, reason: collision with root package name */
    public long f6018B = -9223372036854775807L;

    /* renamed from: C, reason: collision with root package name */
    public boolean f6019C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f6020D;

    /* renamed from: E, reason: collision with root package name */
    public A0.B f6021E;

    /* renamed from: F, reason: collision with root package name */
    public C1381x f6022F;

    /* renamed from: u, reason: collision with root package name */
    public final A0.l f6023u;

    /* renamed from: v, reason: collision with root package name */
    public final C0030x f6024v;

    /* renamed from: w, reason: collision with root package name */
    public final H0.j f6025w;

    /* renamed from: x, reason: collision with root package name */
    public final C1563d f6026x;

    /* renamed from: y, reason: collision with root package name */
    public final int f6027y;

    /* renamed from: z, reason: collision with root package name */
    public final C1372o f6028z;

    public c0(C1381x c1381x, A0.l lVar, C0030x c0030x, H0.j jVar, C1563d c1563d, int i9, C1372o c1372o) {
        this.f6022F = c1381x;
        this.f6023u = lVar;
        this.f6024v = c0030x;
        this.f6025w = jVar;
        this.f6026x = c1563d;
        this.f6027y = i9;
        this.f6028z = c1372o;
    }

    @Override // S0.AbstractC0251a
    public final H b(J j9, W0.e eVar, long j10) {
        A0.h t5 = this.f6023u.t();
        A0.B b9 = this.f6021E;
        if (b9 != null) {
            ((A0.m) t5).i(b9);
        }
        C1378u c1378u = j().f17010b;
        c1378u.getClass();
        AbstractC1506a.j(this.f5967t);
        s3.k kVar = new s3.k((a1.t) this.f6024v.f1037b);
        H0.f fVar = new H0.f(this.f5964d.f2489c, 0, j9);
        H0.f a2 = a(j9);
        long M8 = AbstractC1527v.M(c1378u.f17007f);
        return new a0(c1378u.f17002a, t5, kVar, this.f6025w, fVar, this.f6026x, a2, this, eVar, this.f6027y, this.f6028z, M8, null);
    }

    @Override // S0.AbstractC0251a
    public final synchronized C1381x j() {
        return this.f6022F;
    }

    @Override // S0.AbstractC0251a
    public final void n(A0.B b9) {
        this.f6021E = b9;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        D0.o oVar = this.f5967t;
        AbstractC1506a.j(oVar);
        H0.j jVar = this.f6025w;
        jVar.d(myLooper, oVar);
        jVar.a();
        x();
    }

    @Override // S0.AbstractC0251a
    public final void q(H h9) {
        a0 a0Var = (a0) h9;
        if (a0Var.f5978J) {
            for (i0 i0Var : a0Var.f5975G) {
                i0Var.h();
                L5.c cVar = i0Var.f6084h;
                if (cVar != null) {
                    cVar.U(i0Var.f6081e);
                    i0Var.f6084h = null;
                    i0Var.f6083g = null;
                }
            }
        }
        a0Var.f6007y.e(a0Var);
        a0Var.f5972D.removeCallbacksAndMessages(null);
        a0Var.f5973E = null;
        a0Var.f5997b0 = true;
    }

    @Override // S0.AbstractC0251a
    public final void t() {
        this.f6025w.release();
    }

    @Override // S0.AbstractC0251a
    public final synchronized void w(C1381x c1381x) {
        this.f6022F = c1381x;
    }

    public final void x() {
        AbstractC1352O q0Var = new q0(this.f6018B, this.f6019C, this.f6020D, j());
        if (this.f6017A) {
            q0Var = new O0.t(q0Var, 1);
        }
        o(q0Var);
    }

    public final void y(long j9, a1.C c3, boolean z8) {
        if (j9 == -9223372036854775807L) {
            j9 = this.f6018B;
        }
        boolean g2 = c3.g();
        if (!this.f6017A && this.f6018B == j9 && this.f6019C == g2 && this.f6020D == z8) {
            return;
        }
        this.f6018B = j9;
        this.f6019C = g2;
        this.f6020D = z8;
        this.f6017A = false;
        x();
    }

    @Override // S0.AbstractC0251a
    public final void l() {
    }
}
