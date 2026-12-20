package ia;

import ia.k1;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class m extends r0 implements l, t9.e {

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f29407g = AtomicIntegerFieldUpdater.newUpdater(m.class, "_decision");

    /* renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f29408h = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_state");
    private volatile /* synthetic */ int _decision;
    private volatile /* synthetic */ Object _state;

    /* renamed from: d, reason: collision with root package name */
    private final r9.d f29409d;

    /* renamed from: e, reason: collision with root package name */
    private final r9.g f29410e;

    /* renamed from: f, reason: collision with root package name */
    private u0 f29411f;

    public m(r9.d dVar, int i10) {
        super(i10);
        this.f29409d = dVar;
        this.f29410e = dVar.getContext();
        this._decision = 0;
        this._state = d.f29382a;
    }

    private final j A(z9.l lVar) {
        return lVar instanceof j ? (j) lVar : new h1(lVar);
    }

    private final void B(z9.l lVar, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + lVar + ", already has " + obj).toString());
    }

    private final void E() {
        Throwable o10;
        r9.d dVar = this.f29409d;
        kotlinx.coroutines.internal.d dVar2 = dVar instanceof kotlinx.coroutines.internal.d ? (kotlinx.coroutines.internal.d) dVar : null;
        if (dVar2 == null || (o10 = dVar2.o(this)) == null) {
            return;
        }
        p();
        n(o10);
    }

    private final void F(Object obj, int i10, z9.l lVar) {
        Object obj2;
        do {
            obj2 = this._state;
            if (!(obj2 instanceof w1)) {
                if (obj2 instanceof o) {
                    o oVar = (o) obj2;
                    if (oVar.c()) {
                        if (lVar != null) {
                            l(lVar, oVar.f29452a);
                            return;
                        }
                        return;
                    }
                }
                h(obj);
                throw new n9.d();
            }
        } while (!androidx.work.impl.utils.futures.b.a(f29408h, this, obj2, H((w1) obj2, obj, i10, lVar, null)));
        q();
        r(i10);
    }

    static /* synthetic */ void G(m mVar, Object obj, int i10, z9.l lVar, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i11 & 4) != 0) {
            lVar = null;
        }
        mVar.F(obj, i10, lVar);
    }

    private final Object H(w1 w1Var, Object obj, int i10, z9.l lVar, Object obj2) {
        if (obj instanceof x) {
            return obj;
        }
        if (!s0.b(i10) && obj2 == null) {
            return obj;
        }
        if (lVar == null && !(w1Var instanceof j) && obj2 == null) {
            return obj;
        }
        return new w(obj, w1Var instanceof j ? (j) w1Var : null, lVar, obj2, null, 16, null);
    }

    private final boolean I() {
        do {
            int i10 = this._decision;
            if (i10 != 0) {
                if (i10 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f29407g.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean J() {
        do {
            int i10 = this._decision;
            if (i10 != 0) {
                if (i10 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!f29407g.compareAndSet(this, 0, 1));
        return true;
    }

    private final Void h(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    private final void k(z9.l lVar, Throwable th) {
        try {
            lVar.j(th);
        } catch (Throwable th2) {
            g0.a(getContext(), new a0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    private final boolean o(Throwable th) {
        if (z()) {
            return ((kotlinx.coroutines.internal.d) this.f29409d).l(th);
        }
        return false;
    }

    private final void q() {
        if (z()) {
            return;
        }
        p();
    }

    private final void r(int i10) {
        if (I()) {
            return;
        }
        s0.a(this, i10);
    }

    private final String v() {
        Object u10 = u();
        return u10 instanceof w1 ? "Active" : u10 instanceof o ? "Cancelled" : "Completed";
    }

    private final u0 x() {
        k1 k1Var = (k1) getContext().c(k1.U2);
        if (k1Var == null) {
            return null;
        }
        u0 d10 = k1.a.d(k1Var, true, false, new p(this), 2, null);
        this.f29411f = d10;
        return d10;
    }

    private final boolean z() {
        return s0.c(this.f29430c) && ((kotlinx.coroutines.internal.d) this.f29409d).k();
    }

    protected String C() {
        return "CancellableContinuation";
    }

    public final void D(Throwable th) {
        if (o(th)) {
            return;
        }
        n(th);
        q();
    }

    @Override // ia.r0
    public void a(Object obj, Throwable th) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof w1) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof x) {
                return;
            }
            if (obj2 instanceof w) {
                w wVar = (w) obj2;
                if (!(!wVar.c())) {
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                if (androidx.work.impl.utils.futures.b.a(f29408h, this, obj2, w.b(wVar, null, null, null, null, th, 15, null))) {
                    wVar.d(this, th);
                    return;
                }
            } else if (androidx.work.impl.utils.futures.b.a(f29408h, this, obj2, new w(obj2, null, null, null, th, 14, null))) {
                return;
            }
        }
    }

    @Override // ia.r0
    public final r9.d b() {
        return this.f29409d;
    }

    @Override // ia.r0
    public Throwable c(Object obj) {
        Throwable c10 = super.c(obj);
        if (c10 != null) {
            return c10;
        }
        return null;
    }

    @Override // ia.r0
    public Object d(Object obj) {
        return obj instanceof w ? ((w) obj).f29445a : obj;
    }

    @Override // ia.r0
    public Object f() {
        return u();
    }

    @Override // t9.e
    public t9.e g() {
        r9.d dVar = this.f29409d;
        if (dVar instanceof t9.e) {
            return (t9.e) dVar;
        }
        return null;
    }

    @Override // r9.d
    public r9.g getContext() {
        return this.f29410e;
    }

    @Override // r9.d
    public void i(Object obj) {
        G(this, b0.b(obj, this), this.f29430c, null, 4, null);
    }

    public final void j(j jVar, Throwable th) {
        try {
            jVar.a(th);
        } catch (Throwable th2) {
            g0.a(getContext(), new a0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void l(z9.l lVar, Throwable th) {
        try {
            lVar.j(th);
        } catch (Throwable th2) {
            g0.a(getContext(), new a0("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    @Override // ia.l
    public void m(z9.l lVar) {
        j A = A(lVar);
        while (true) {
            Object obj = this._state;
            if (obj instanceof d) {
                if (androidx.work.impl.utils.futures.b.a(f29408h, this, obj, A)) {
                    return;
                }
            } else if (obj instanceof j) {
                B(lVar, obj);
            } else {
                boolean z10 = obj instanceof x;
                if (z10) {
                    x xVar = (x) obj;
                    if (!xVar.b()) {
                        B(lVar, obj);
                    }
                    if (obj instanceof o) {
                        if (!z10) {
                            xVar = null;
                        }
                        k(lVar, xVar != null ? xVar.f29452a : null);
                        return;
                    }
                    return;
                }
                if (obj instanceof w) {
                    w wVar = (w) obj;
                    if (wVar.f29446b != null) {
                        B(lVar, obj);
                    }
                    if (wVar.c()) {
                        k(lVar, wVar.f29449e);
                        return;
                    } else {
                        if (androidx.work.impl.utils.futures.b.a(f29408h, this, obj, w.b(wVar, null, A, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (androidx.work.impl.utils.futures.b.a(f29408h, this, obj, new w(obj, A, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    public boolean n(Throwable th) {
        Object obj;
        boolean z10;
        do {
            obj = this._state;
            if (!(obj instanceof w1)) {
                return false;
            }
            z10 = obj instanceof j;
        } while (!androidx.work.impl.utils.futures.b.a(f29408h, this, obj, new o(this, th, z10)));
        j jVar = z10 ? (j) obj : null;
        if (jVar != null) {
            j(jVar, th);
        }
        q();
        r(this.f29430c);
        return true;
    }

    public final void p() {
        u0 u0Var = this.f29411f;
        if (u0Var == null) {
            return;
        }
        u0Var.a();
        this.f29411f = v1.f29444a;
    }

    public Throwable s(k1 k1Var) {
        return k1Var.k();
    }

    public final Object t() {
        k1 k1Var;
        Object c10;
        boolean z10 = z();
        if (J()) {
            if (this.f29411f == null) {
                x();
            }
            if (z10) {
                E();
            }
            c10 = s9.d.c();
            return c10;
        }
        if (z10) {
            E();
        }
        Object u10 = u();
        if (u10 instanceof x) {
            throw ((x) u10).f29452a;
        }
        if (!s0.b(this.f29430c) || (k1Var = (k1) getContext().c(k1.U2)) == null || k1Var.isActive()) {
            return d(u10);
        }
        CancellationException k10 = k1Var.k();
        a(u10, k10);
        throw k10;
    }

    public String toString() {
        return C() + PolyshapeWriter.KEY_ARG_START + l0.c(this.f29409d) + "){" + v() + "}@" + l0.b(this);
    }

    public final Object u() {
        return this._state;
    }

    public void w() {
        u0 x10 = x();
        if (x10 != null && y()) {
            x10.a();
            this.f29411f = v1.f29444a;
        }
    }

    public boolean y() {
        return !(u() instanceof w1);
    }
}
