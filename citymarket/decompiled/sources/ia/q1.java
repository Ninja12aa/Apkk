package ia;

import ia.k1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.internal.l;
import r9.g;

/* loaded from: classes3.dex */
public class q1 implements k1, s, x1 {

    /* renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f29420a = AtomicReferenceFieldUpdater.newUpdater(q1.class, Object.class, "_state");
    private volatile /* synthetic */ Object _parentHandle;
    private volatile /* synthetic */ Object _state;

    private static final class a extends m {

        /* renamed from: i, reason: collision with root package name */
        private final q1 f29421i;

        public a(r9.d dVar, q1 q1Var) {
            super(dVar, 1);
            this.f29421i = q1Var;
        }

        @Override // ia.m
        protected String C() {
            return "AwaitContinuation";
        }

        @Override // ia.m
        public Throwable s(k1 k1Var) {
            Throwable d10;
            Object Y = this.f29421i.Y();
            return (!(Y instanceof c) || (d10 = ((c) Y).d()) == null) ? Y instanceof x ? ((x) Y).f29452a : k1Var.k() : d10;
        }
    }

    private static final class b extends p1 {

        /* renamed from: e, reason: collision with root package name */
        private final q1 f29422e;

        /* renamed from: f, reason: collision with root package name */
        private final c f29423f;

        /* renamed from: g, reason: collision with root package name */
        private final r f29424g;

        /* renamed from: h, reason: collision with root package name */
        private final Object f29425h;

        public b(q1 q1Var, c cVar, r rVar, Object obj) {
            this.f29422e = q1Var;
            this.f29423f = cVar;
            this.f29424g = rVar;
            this.f29425h = obj;
        }

        @Override // z9.l
        public /* bridge */ /* synthetic */ Object j(Object obj) {
            v((Throwable) obj);
            return n9.u.f31761a;
        }

        @Override // ia.z
        public void v(Throwable th) {
            this.f29422e.H(this.f29423f, this.f29424g, this.f29425h);
        }
    }

    private static final class c implements f1 {
        private volatile /* synthetic */ Object _exceptionsHolder = null;
        private volatile /* synthetic */ int _isCompleting;
        private volatile /* synthetic */ Object _rootCause;

        /* renamed from: a, reason: collision with root package name */
        private final u1 f29426a;

        public c(u1 u1Var, boolean z10, Throwable th) {
            this.f29426a = u1Var;
            this._isCompleting = z10 ? 1 : 0;
            this._rootCause = th;
        }

        private final ArrayList b() {
            return new ArrayList(4);
        }

        private final Object c() {
            return this._exceptionsHolder;
        }

        private final void k(Object obj) {
            this._exceptionsHolder = obj;
        }

        public final void a(Throwable th) {
            Throwable d10 = d();
            if (d10 == null) {
                l(th);
                return;
            }
            if (th == d10) {
                return;
            }
            Object c10 = c();
            if (c10 == null) {
                k(th);
                return;
            }
            if (c10 instanceof Throwable) {
                if (th == c10) {
                    return;
                }
                ArrayList b10 = b();
                b10.add(c10);
                b10.add(th);
                k(b10);
                return;
            }
            if (c10 instanceof ArrayList) {
                ((ArrayList) c10).add(th);
                return;
            }
            throw new IllegalStateException(("State is " + c10).toString());
        }

        public final Throwable d() {
            return (Throwable) this._rootCause;
        }

        @Override // ia.f1
        public u1 e() {
            return this.f29426a;
        }

        public final boolean f() {
            return d() != null;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
        public final boolean g() {
            return this._isCompleting;
        }

        public final boolean h() {
            kotlinx.coroutines.internal.w wVar;
            Object c10 = c();
            wVar = r1.f29435e;
            return c10 == wVar;
        }

        public final List i(Throwable th) {
            ArrayList arrayList;
            kotlinx.coroutines.internal.w wVar;
            Object c10 = c();
            if (c10 == null) {
                arrayList = b();
            } else if (c10 instanceof Throwable) {
                ArrayList b10 = b();
                b10.add(c10);
                arrayList = b10;
            } else {
                if (!(c10 instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + c10).toString());
                }
                arrayList = (ArrayList) c10;
            }
            Throwable d10 = d();
            if (d10 != null) {
                arrayList.add(0, d10);
            }
            if (th != null && !aa.k.a(th, d10)) {
                arrayList.add(th);
            }
            wVar = r1.f29435e;
            k(wVar);
            return arrayList;
        }

        @Override // ia.f1
        public boolean isActive() {
            return d() == null;
        }

        public final void j(boolean z10) {
            this._isCompleting = z10 ? 1 : 0;
        }

        public final void l(Throwable th) {
            this._rootCause = th;
        }

        public String toString() {
            return "Finishing[cancelling=" + f() + ", completing=" + g() + ", rootCause=" + d() + ", exceptions=" + c() + ", list=" + e() + ']';
        }
    }

    public static final class d extends l.a {

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ q1 f29427d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f29428e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(kotlinx.coroutines.internal.l lVar, q1 q1Var, Object obj) {
            super(lVar);
            this.f29427d = q1Var;
            this.f29428e = obj;
        }

        @Override // kotlinx.coroutines.internal.c
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object g(kotlinx.coroutines.internal.l lVar) {
            if (this.f29427d.Y() == this.f29428e) {
                return null;
            }
            return kotlinx.coroutines.internal.k.a();
        }
    }

    public q1(boolean z10) {
        this._state = z10 ? r1.f29437g : r1.f29436f;
        this._parentHandle = null;
    }

    private final Object A(Object obj) {
        kotlinx.coroutines.internal.w wVar;
        Object A0;
        kotlinx.coroutines.internal.w wVar2;
        do {
            Object Y = Y();
            if (!(Y instanceof f1) || ((Y instanceof c) && ((c) Y).g())) {
                wVar = r1.f29431a;
                return wVar;
            }
            A0 = A0(Y, new x(I(obj), false, 2, null));
            wVar2 = r1.f29433c;
        } while (A0 == wVar2);
        return A0;
    }

    private final Object A0(Object obj, Object obj2) {
        kotlinx.coroutines.internal.w wVar;
        kotlinx.coroutines.internal.w wVar2;
        if (!(obj instanceof f1)) {
            wVar2 = r1.f29431a;
            return wVar2;
        }
        if ((!(obj instanceof w0) && !(obj instanceof p1)) || (obj instanceof r) || (obj2 instanceof x)) {
            return B0((f1) obj, obj2);
        }
        if (y0((f1) obj, obj2)) {
            return obj2;
        }
        wVar = r1.f29433c;
        return wVar;
    }

    private final boolean B(Throwable th) {
        if (d0()) {
            return true;
        }
        boolean z10 = th instanceof CancellationException;
        q W = W();
        return (W == null || W == v1.f29444a) ? z10 : W.d(th) || z10;
    }

    private final Object B0(f1 f1Var, Object obj) {
        kotlinx.coroutines.internal.w wVar;
        kotlinx.coroutines.internal.w wVar2;
        kotlinx.coroutines.internal.w wVar3;
        u1 U = U(f1Var);
        if (U == null) {
            wVar3 = r1.f29433c;
            return wVar3;
        }
        c cVar = f1Var instanceof c ? (c) f1Var : null;
        if (cVar == null) {
            cVar = new c(U, false, null);
        }
        aa.u uVar = new aa.u();
        synchronized (cVar) {
            if (cVar.g()) {
                wVar2 = r1.f29431a;
                return wVar2;
            }
            cVar.j(true);
            if (cVar != f1Var && !androidx.work.impl.utils.futures.b.a(f29420a, this, f1Var, cVar)) {
                wVar = r1.f29433c;
                return wVar;
            }
            boolean f10 = cVar.f();
            x xVar = obj instanceof x ? (x) obj : null;
            if (xVar != null) {
                cVar.a(xVar.f29452a);
            }
            Throwable d10 = Boolean.valueOf(true ^ f10).booleanValue() ? cVar.d() : null;
            uVar.f547a = d10;
            n9.u uVar2 = n9.u.f31761a;
            if (d10 != null) {
                k0(U, d10);
            }
            r K = K(f1Var);
            return (K == null || !C0(cVar, K, obj)) ? J(cVar, obj) : r1.f29432b;
        }
    }

    private final boolean C0(c cVar, r rVar, Object obj) {
        while (k1.a.d(rVar.f29429e, false, false, new b(this, cVar, rVar, obj), 1, null) == v1.f29444a) {
            rVar = j0(rVar);
            if (rVar == null) {
                return false;
            }
        }
        return true;
    }

    private final void E(f1 f1Var, Object obj) {
        q W = W();
        if (W != null) {
            W.a();
            s0(v1.f29444a);
        }
        x xVar = obj instanceof x ? (x) obj : null;
        Throwable th = xVar != null ? xVar.f29452a : null;
        if (!(f1Var instanceof p1)) {
            u1 e10 = f1Var.e();
            if (e10 != null) {
                l0(e10, th);
                return;
            }
            return;
        }
        try {
            ((p1) f1Var).v(th);
        } catch (Throwable th2) {
            a0(new a0("Exception in completion handler " + f1Var + " for " + this, th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(c cVar, r rVar, Object obj) {
        r j02 = j0(rVar);
        if (j02 == null || !C0(cVar, j02, obj)) {
            u(J(cVar, obj));
        }
    }

    private final Throwable I(Object obj) {
        if (obj == null || (obj instanceof Throwable)) {
            Throwable th = (Throwable) obj;
            return th == null ? new l1(C(), null, this) : th;
        }
        if (obj != null) {
            return ((x1) obj).M();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
    }

    private final Object J(c cVar, Object obj) {
        boolean f10;
        Throwable R;
        x xVar = obj instanceof x ? (x) obj : null;
        Throwable th = xVar != null ? xVar.f29452a : null;
        synchronized (cVar) {
            f10 = cVar.f();
            List i10 = cVar.i(th);
            R = R(cVar, i10);
            if (R != null) {
                t(R, i10);
            }
        }
        if (R != null && R != th) {
            obj = new x(R, false, 2, null);
        }
        if (R != null && (B(R) || Z(R))) {
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            }
            ((x) obj).b();
        }
        if (!f10) {
            m0(R);
        }
        n0(obj);
        androidx.work.impl.utils.futures.b.a(f29420a, this, cVar, r1.g(obj));
        E(cVar, obj);
        return obj;
    }

    private final r K(f1 f1Var) {
        r rVar = f1Var instanceof r ? (r) f1Var : null;
        if (rVar != null) {
            return rVar;
        }
        u1 e10 = f1Var.e();
        if (e10 != null) {
            return j0(e10);
        }
        return null;
    }

    private final Throwable Q(Object obj) {
        x xVar = obj instanceof x ? (x) obj : null;
        if (xVar != null) {
            return xVar.f29452a;
        }
        return null;
    }

    private final Throwable R(c cVar, List list) {
        Object obj = null;
        if (list.isEmpty()) {
            if (cVar.f()) {
                return new l1(C(), null, this);
            }
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (!(((Throwable) next) instanceof CancellationException)) {
                obj = next;
                break;
            }
        }
        Throwable th = (Throwable) obj;
        return th != null ? th : (Throwable) list.get(0);
    }

    private final u1 U(f1 f1Var) {
        u1 e10 = f1Var.e();
        if (e10 != null) {
            return e10;
        }
        if (f1Var instanceof w0) {
            return new u1();
        }
        if (f1Var instanceof p1) {
            q0((p1) f1Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + f1Var).toString());
    }

    private final Object e0(Object obj) {
        kotlinx.coroutines.internal.w wVar;
        kotlinx.coroutines.internal.w wVar2;
        kotlinx.coroutines.internal.w wVar3;
        kotlinx.coroutines.internal.w wVar4;
        kotlinx.coroutines.internal.w wVar5;
        kotlinx.coroutines.internal.w wVar6;
        Throwable th = null;
        while (true) {
            Object Y = Y();
            if (Y instanceof c) {
                synchronized (Y) {
                    if (((c) Y).h()) {
                        wVar2 = r1.f29434d;
                        return wVar2;
                    }
                    boolean f10 = ((c) Y).f();
                    if (obj != null || !f10) {
                        if (th == null) {
                            th = I(obj);
                        }
                        ((c) Y).a(th);
                    }
                    Throwable d10 = f10 ^ true ? ((c) Y).d() : null;
                    if (d10 != null) {
                        k0(((c) Y).e(), d10);
                    }
                    wVar = r1.f29431a;
                    return wVar;
                }
            }
            if (!(Y instanceof f1)) {
                wVar3 = r1.f29434d;
                return wVar3;
            }
            if (th == null) {
                th = I(obj);
            }
            f1 f1Var = (f1) Y;
            if (!f1Var.isActive()) {
                Object A0 = A0(Y, new x(th, false, 2, null));
                wVar5 = r1.f29431a;
                if (A0 == wVar5) {
                    throw new IllegalStateException(("Cannot happen in " + Y).toString());
                }
                wVar6 = r1.f29433c;
                if (A0 != wVar6) {
                    return A0;
                }
            } else if (z0(f1Var, th)) {
                wVar4 = r1.f29431a;
                return wVar4;
            }
        }
    }

    private final p1 h0(z9.l lVar, boolean z10) {
        p1 p1Var;
        if (z10) {
            p1Var = lVar instanceof m1 ? (m1) lVar : null;
            if (p1Var == null) {
                p1Var = new i1(lVar);
            }
        } else {
            p1Var = lVar instanceof p1 ? (p1) lVar : null;
            if (p1Var == null) {
                p1Var = new j1(lVar);
            }
        }
        p1Var.x(this);
        return p1Var;
    }

    private final r j0(kotlinx.coroutines.internal.l lVar) {
        while (lVar.q()) {
            lVar = lVar.p();
        }
        while (true) {
            lVar = lVar.o();
            if (!lVar.q()) {
                if (lVar instanceof r) {
                    return (r) lVar;
                }
                if (lVar instanceof u1) {
                    return null;
                }
            }
        }
    }

    private final void k0(u1 u1Var, Throwable th) {
        m0(th);
        a0 a0Var = null;
        for (kotlinx.coroutines.internal.l lVar = (kotlinx.coroutines.internal.l) u1Var.m(); !aa.k.a(lVar, u1Var); lVar = lVar.o()) {
            if (lVar instanceof m1) {
                p1 p1Var = (p1) lVar;
                try {
                    p1Var.v(th);
                } catch (Throwable th2) {
                    if (a0Var != null) {
                        n9.b.a(a0Var, th2);
                    } else {
                        a0Var = new a0("Exception in completion handler " + p1Var + " for " + this, th2);
                        n9.u uVar = n9.u.f31761a;
                    }
                }
            }
        }
        if (a0Var != null) {
            a0(a0Var);
        }
        B(th);
    }

    private final void l0(u1 u1Var, Throwable th) {
        a0 a0Var = null;
        for (kotlinx.coroutines.internal.l lVar = (kotlinx.coroutines.internal.l) u1Var.m(); !aa.k.a(lVar, u1Var); lVar = lVar.o()) {
            if (lVar instanceof p1) {
                p1 p1Var = (p1) lVar;
                try {
                    p1Var.v(th);
                } catch (Throwable th2) {
                    if (a0Var != null) {
                        n9.b.a(a0Var, th2);
                    } else {
                        a0Var = new a0("Exception in completion handler " + p1Var + " for " + this, th2);
                        n9.u uVar = n9.u.f31761a;
                    }
                }
            }
        }
        if (a0Var != null) {
            a0(a0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [ia.e1] */
    private final void p0(w0 w0Var) {
        u1 u1Var = new u1();
        if (!w0Var.isActive()) {
            u1Var = new e1(u1Var);
        }
        androidx.work.impl.utils.futures.b.a(f29420a, this, w0Var, u1Var);
    }

    private final void q0(p1 p1Var) {
        p1Var.g(new u1());
        androidx.work.impl.utils.futures.b.a(f29420a, this, p1Var, p1Var.o());
    }

    private final boolean s(Object obj, u1 u1Var, p1 p1Var) {
        int u10;
        d dVar = new d(p1Var, this, obj);
        do {
            u10 = u1Var.p().u(p1Var, u1Var, dVar);
            if (u10 == 1) {
                return true;
            }
        } while (u10 != 2);
        return false;
    }

    private final void t(Throwable th, List list) {
        if (list.size() <= 1) {
            return;
        }
        Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Throwable th2 = (Throwable) it.next();
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && newSetFromMap.add(th2)) {
                n9.b.a(th, th2);
            }
        }
    }

    private final int t0(Object obj) {
        w0 w0Var;
        if (!(obj instanceof w0)) {
            if (!(obj instanceof e1)) {
                return 0;
            }
            if (!androidx.work.impl.utils.futures.b.a(f29420a, this, obj, ((e1) obj).e())) {
                return -1;
            }
            o0();
            return 1;
        }
        if (((w0) obj).isActive()) {
            return 0;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f29420a;
        w0Var = r1.f29437g;
        if (!androidx.work.impl.utils.futures.b.a(atomicReferenceFieldUpdater, this, obj, w0Var)) {
            return -1;
        }
        o0();
        return 1;
    }

    private final String u0(Object obj) {
        if (!(obj instanceof c)) {
            return obj instanceof f1 ? ((f1) obj).isActive() ? "Active" : "New" : obj instanceof x ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        return cVar.f() ? "Cancelling" : cVar.g() ? "Completing" : "Active";
    }

    private final Object w(r9.d dVar) {
        r9.d b10;
        Object c10;
        b10 = s9.c.b(dVar);
        a aVar = new a(b10, this);
        aVar.w();
        n.a(aVar, c0(new y1(aVar)));
        Object t10 = aVar.t();
        c10 = s9.d.c();
        if (t10 == c10) {
            t9.h.c(dVar);
        }
        return t10;
    }

    public static /* synthetic */ CancellationException w0(q1 q1Var, Throwable th, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        return q1Var.v0(th, str);
    }

    private final boolean y0(f1 f1Var, Object obj) {
        if (!androidx.work.impl.utils.futures.b.a(f29420a, this, f1Var, r1.g(obj))) {
            return false;
        }
        m0(null);
        n0(obj);
        E(f1Var, obj);
        return true;
    }

    private final boolean z0(f1 f1Var, Throwable th) {
        u1 U = U(f1Var);
        if (U == null) {
            return false;
        }
        if (!androidx.work.impl.utils.futures.b.a(f29420a, this, f1Var, new c(U, false, th))) {
            return false;
        }
        k0(U, th);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String C() {
        return "Job was cancelled";
    }

    public boolean D(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return y(th) && S();
    }

    @Override // ia.s
    public final void G(x1 x1Var) {
        y(x1Var);
    }

    public final Object L() {
        Object Y = Y();
        if (!(!(Y instanceof f1))) {
            throw new IllegalStateException("This job has not completed yet".toString());
        }
        if (Y instanceof x) {
            throw ((x) Y).f29452a;
        }
        return r1.h(Y);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    @Override // ia.x1
    public CancellationException M() {
        CancellationException cancellationException;
        Object Y = Y();
        if (Y instanceof c) {
            cancellationException = ((c) Y).d();
        } else if (Y instanceof x) {
            cancellationException = ((x) Y).f29452a;
        } else {
            if (Y instanceof f1) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + Y).toString());
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        if (cancellationException2 != null) {
            return cancellationException2;
        }
        return new l1("Parent job is " + u0(Y), cancellationException, this);
    }

    @Override // ia.k1
    public final boolean O() {
        return !(Y() instanceof f1);
    }

    public boolean S() {
        return true;
    }

    public boolean T() {
        return false;
    }

    @Override // ia.k1
    public void V(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new l1(C(), null, this);
        }
        z(cancellationException);
    }

    public final q W() {
        return (q) this._parentHandle;
    }

    public final Object Y() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof kotlinx.coroutines.internal.s)) {
                return obj;
            }
            ((kotlinx.coroutines.internal.s) obj).c(this);
        }
    }

    protected boolean Z(Throwable th) {
        return false;
    }

    @Override // r9.g.b, r9.g
    public Object a(Object obj, z9.p pVar) {
        return k1.a.b(this, obj, pVar);
    }

    public void a0(Throwable th) {
        throw th;
    }

    @Override // r9.g.b, r9.g
    public r9.g b(g.c cVar) {
        return k1.a.e(this, cVar);
    }

    protected final void b0(k1 k1Var) {
        if (k1Var == null) {
            s0(v1.f29444a);
            return;
        }
        k1Var.start();
        q n10 = k1Var.n(this);
        s0(n10);
        if (O()) {
            n10.a();
            s0(v1.f29444a);
        }
    }

    @Override // r9.g.b, r9.g
    public g.b c(g.c cVar) {
        return k1.a.c(this, cVar);
    }

    public final u0 c0(z9.l lVar) {
        return p(false, true, lVar);
    }

    protected boolean d0() {
        return false;
    }

    public final boolean f0(Object obj) {
        Object A0;
        kotlinx.coroutines.internal.w wVar;
        kotlinx.coroutines.internal.w wVar2;
        do {
            A0 = A0(Y(), obj);
            wVar = r1.f29431a;
            if (A0 == wVar) {
                return false;
            }
            if (A0 == r1.f29432b) {
                return true;
            }
            wVar2 = r1.f29433c;
        } while (A0 == wVar2);
        u(A0);
        return true;
    }

    public final Object g0(Object obj) {
        Object A0;
        kotlinx.coroutines.internal.w wVar;
        kotlinx.coroutines.internal.w wVar2;
        do {
            A0 = A0(Y(), obj);
            wVar = r1.f29431a;
            if (A0 == wVar) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, Q(obj));
            }
            wVar2 = r1.f29433c;
        } while (A0 == wVar2);
        return A0;
    }

    @Override // r9.g.b
    public final g.c getKey() {
        return k1.U2;
    }

    @Override // r9.g
    public r9.g h(r9.g gVar) {
        return k1.a.f(this, gVar);
    }

    public String i0() {
        return l0.a(this);
    }

    @Override // ia.k1
    public boolean isActive() {
        Object Y = Y();
        return (Y instanceof f1) && ((f1) Y).isActive();
    }

    @Override // ia.k1
    public final CancellationException k() {
        Object Y = Y();
        if (!(Y instanceof c)) {
            if (Y instanceof f1) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (Y instanceof x) {
                return w0(this, ((x) Y).f29452a, null, 1, null);
            }
            return new l1(l0.a(this) + " has completed normally", null, this);
        }
        Throwable d10 = ((c) Y).d();
        if (d10 != null) {
            CancellationException v02 = v0(d10, l0.a(this) + " is cancelling");
            if (v02 != null) {
                return v02;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    protected void m0(Throwable th) {
    }

    @Override // ia.k1
    public final q n(s sVar) {
        return (q) k1.a.d(this, true, false, new r(sVar), 2, null);
    }

    protected void n0(Object obj) {
    }

    protected void o0() {
    }

    @Override // ia.k1
    public final u0 p(boolean z10, boolean z11, z9.l lVar) {
        p1 h02 = h0(lVar, z10);
        while (true) {
            Object Y = Y();
            if (Y instanceof w0) {
                w0 w0Var = (w0) Y;
                if (!w0Var.isActive()) {
                    p0(w0Var);
                } else if (androidx.work.impl.utils.futures.b.a(f29420a, this, Y, h02)) {
                    return h02;
                }
            } else {
                if (!(Y instanceof f1)) {
                    if (z11) {
                        x xVar = Y instanceof x ? (x) Y : null;
                        lVar.j(xVar != null ? xVar.f29452a : null);
                    }
                    return v1.f29444a;
                }
                u1 e10 = ((f1) Y).e();
                if (e10 != null) {
                    u0 u0Var = v1.f29444a;
                    if (z10 && (Y instanceof c)) {
                        synchronized (Y) {
                            try {
                                r3 = ((c) Y).d();
                                if (r3 != null) {
                                    if ((lVar instanceof r) && !((c) Y).g()) {
                                    }
                                    n9.u uVar = n9.u.f31761a;
                                }
                                if (s(Y, e10, h02)) {
                                    if (r3 == null) {
                                        return h02;
                                    }
                                    u0Var = h02;
                                    n9.u uVar2 = n9.u.f31761a;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    if (r3 != null) {
                        if (z11) {
                            lVar.j(r3);
                        }
                        return u0Var;
                    }
                    if (s(Y, e10, h02)) {
                        return h02;
                    }
                } else {
                    if (Y == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    }
                    q0((p1) Y);
                }
            }
        }
    }

    public final void r0(p1 p1Var) {
        Object Y;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        w0 w0Var;
        do {
            Y = Y();
            if (!(Y instanceof p1)) {
                if (!(Y instanceof f1) || ((f1) Y).e() == null) {
                    return;
                }
                p1Var.r();
                return;
            }
            if (Y != p1Var) {
                return;
            }
            atomicReferenceFieldUpdater = f29420a;
            w0Var = r1.f29437g;
        } while (!androidx.work.impl.utils.futures.b.a(atomicReferenceFieldUpdater, this, Y, w0Var));
    }

    public final void s0(q qVar) {
        this._parentHandle = qVar;
    }

    @Override // ia.k1
    public final boolean start() {
        int t02;
        do {
            t02 = t0(Y());
            if (t02 == 0) {
                return false;
            }
        } while (t02 != 1);
        return true;
    }

    public String toString() {
        return x0() + '@' + l0.b(this);
    }

    protected void u(Object obj) {
    }

    public final Object v(r9.d dVar) {
        Object Y;
        do {
            Y = Y();
            if (!(Y instanceof f1)) {
                if (Y instanceof x) {
                    throw ((x) Y).f29452a;
                }
                return r1.h(Y);
            }
        } while (t0(Y) < 0);
        return w(dVar);
    }

    protected final CancellationException v0(Throwable th, String str) {
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        if (cancellationException == null) {
            if (str == null) {
                str = C();
            }
            cancellationException = new l1(str, th, this);
        }
        return cancellationException;
    }

    public final boolean x(Throwable th) {
        return y(th);
    }

    public final String x0() {
        return i0() + '{' + u0(Y()) + '}';
    }

    public final boolean y(Object obj) {
        Object obj2;
        kotlinx.coroutines.internal.w wVar;
        kotlinx.coroutines.internal.w wVar2;
        kotlinx.coroutines.internal.w wVar3;
        obj2 = r1.f29431a;
        if (T() && (obj2 = A(obj)) == r1.f29432b) {
            return true;
        }
        wVar = r1.f29431a;
        if (obj2 == wVar) {
            obj2 = e0(obj);
        }
        wVar2 = r1.f29431a;
        if (obj2 == wVar2 || obj2 == r1.f29432b) {
            return true;
        }
        wVar3 = r1.f29434d;
        if (obj2 == wVar3) {
            return false;
        }
        u(obj2);
        return true;
    }

    public void z(Throwable th) {
        y(th);
    }
}
