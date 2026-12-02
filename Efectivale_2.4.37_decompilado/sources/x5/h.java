package x5;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.NotCompleted;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class h extends z implements CancellableContinuation, CoroutineStackFrame {

    /* renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f15487j = AtomicIntegerFieldUpdater.newUpdater(h.class, "_decision");

    /* renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f15488k = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_state");

    @NotNull
    private volatile /* synthetic */ int _decision;

    @NotNull
    private volatile /* synthetic */ Object _state;

    /* renamed from: g, reason: collision with root package name */
    private final Continuation f15489g;

    /* renamed from: h, reason: collision with root package name */
    private final CoroutineContext f15490h;

    /* renamed from: i, reason: collision with root package name */
    private DisposableHandle f15491i;

    public h(Continuation continuation, int i6) {
        super(i6);
        this.f15489g = continuation;
        this.f15490h = continuation.getContext();
        this._decision = 0;
        this._state = d.f15481b;
    }

    private final void A() {
        kotlinx.coroutines.internal.b bVar;
        Throwable m6;
        Continuation continuation = this.f15489g;
        if (continuation instanceof kotlinx.coroutines.internal.b) {
            bVar = (kotlinx.coroutines.internal.b) continuation;
        } else {
            bVar = null;
        }
        if (bVar != null && (m6 = bVar.m(this)) != null) {
            n();
            l(m6);
        }
    }

    private final void B(Object obj, int i6, Function1 function1) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof NotCompleted) {
                Object obj3 = obj;
                int i7 = i6;
                Function1 function12 = function1;
                if (androidx.concurrent.futures.b.a(f15488k, this, obj2, D((NotCompleted) obj2, obj3, i7, function12, null))) {
                    o();
                    p(i7);
                    return;
                } else {
                    obj = obj3;
                    i6 = i7;
                    function1 = function12;
                }
            } else {
                Object obj4 = obj;
                Function1 function13 = function1;
                if (obj2 instanceof i) {
                    i iVar = (i) obj2;
                    if (iVar.b()) {
                        if (function13 != null) {
                            k(function13, iVar.f15503a);
                            return;
                        }
                        return;
                    }
                }
                h(obj4);
                throw new g5.d();
            }
        }
    }

    static /* synthetic */ void C(h hVar, Object obj, int i6, Function1 function1, int i7, Object obj2) {
        if (obj2 == null) {
            if ((i7 & 4) != 0) {
                function1 = null;
            }
            hVar.B(obj, i6, function1);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
    }

    private final Object D(NotCompleted notCompleted, Object obj, int i6, Function1 function1, Object obj2) {
        f fVar;
        if (obj instanceof l) {
            return obj;
        }
        if ((!a0.b(i6) && obj2 == null) || (function1 == null && !(notCompleted instanceof f) && obj2 == null)) {
            return obj;
        }
        if (notCompleted instanceof f) {
            fVar = (f) notCompleted;
        } else {
            fVar = null;
        }
        return new k(obj, fVar, function1, obj2, null, 16, null);
    }

    private final boolean E() {
        do {
            int i6 = this._decision;
            if (i6 != 0) {
                if (i6 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f15487j.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean F() {
        do {
            int i6 = this._decision;
            if (i6 != 0) {
                if (i6 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f15487j.compareAndSet(this, 0, 1));
        return true;
    }

    private final Void h(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    private final void i(Function1 function1, Throwable th) {
        try {
            function1.invoke(th);
        } catch (Throwable th2) {
            t.a(getContext(), new o("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    private final boolean m(Throwable th) {
        if (!v()) {
            return false;
        }
        return ((kotlinx.coroutines.internal.b) this.f15489g).k(th);
    }

    private final void o() {
        if (!v()) {
            n();
        }
    }

    private final void p(int i6) {
        if (E()) {
            return;
        }
        a0.a(this, i6);
    }

    private final String t() {
        Object s6 = s();
        if (s6 instanceof NotCompleted) {
            return "Active";
        }
        if (s6 instanceof i) {
            return "Cancelled";
        }
        return "Completed";
    }

    private final DisposableHandle u() {
        Job job = (Job) getContext().m(Job.f13408d);
        if (job == null) {
            return null;
        }
        DisposableHandle a7 = Job.a.a(job, true, false, new j(this), 2, null);
        this.f15491i = a7;
        return a7;
    }

    private final boolean v() {
        if (a0.c(this.f15520f) && ((kotlinx.coroutines.internal.b) this.f15489g).j()) {
            return true;
        }
        return false;
    }

    private final f w(Function1 function1) {
        if (function1 instanceof f) {
            return (f) function1;
        }
        return new i0(function1);
    }

    private final void x(Function1 function1, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + function1 + ", already has " + obj).toString());
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    public void a(Function1 function1) {
        f w6 = w(function1);
        while (true) {
            Object obj = this._state;
            if (obj instanceof d) {
                if (androidx.concurrent.futures.b.a(f15488k, this, obj, w6)) {
                    return;
                }
            } else if (obj instanceof f) {
                x(function1, obj);
            } else {
                if (obj instanceof l) {
                    l lVar = (l) obj;
                    if (!lVar.a()) {
                        x(function1, obj);
                    }
                    if (obj instanceof i) {
                        i(function1, lVar.f15503a);
                        return;
                    }
                    return;
                }
                if (obj instanceof k) {
                    k kVar = (k) obj;
                    if (kVar.f15498b != null) {
                        x(function1, obj);
                    }
                    if (kVar.c()) {
                        i(function1, kVar.f15501e);
                        return;
                    } else {
                        if (androidx.concurrent.futures.b.a(f15488k, this, obj, k.b(kVar, null, w6, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (androidx.concurrent.futures.b.a(f15488k, this, obj, new k(obj, w6, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    @Override // x5.z
    public void b(Object obj, Throwable th) {
        Throwable th2;
        while (true) {
            Object obj2 = this._state;
            if (!(obj2 instanceof NotCompleted)) {
                if (!(obj2 instanceof l)) {
                    if (obj2 instanceof k) {
                        k kVar = (k) obj2;
                        if (!kVar.c()) {
                            Throwable th3 = th;
                            th2 = th3;
                            if (androidx.concurrent.futures.b.a(f15488k, this, obj2, k.b(kVar, null, null, null, null, th3, 15, null))) {
                                kVar.d(this, th2);
                                return;
                            }
                        } else {
                            throw new IllegalStateException("Must be called at most once");
                        }
                    } else {
                        th2 = th;
                        if (androidx.concurrent.futures.b.a(f15488k, this, obj2, new k(obj2, null, null, null, th2, 14, null))) {
                            return;
                        }
                    }
                    th = th2;
                } else {
                    return;
                }
            } else {
                throw new IllegalStateException("Not completed");
            }
        }
    }

    @Override // x5.z
    public final Continuation c() {
        return this.f15489g;
    }

    @Override // x5.z
    public Throwable d(Object obj) {
        Throwable d6 = super.d(obj);
        if (d6 != null) {
            return d6;
        }
        return null;
    }

    @Override // x5.z
    public Object e(Object obj) {
        if (obj instanceof k) {
            return ((k) obj).f15497a;
        }
        return obj;
    }

    @Override // x5.z
    public Object g() {
        return s();
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.f15489g;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        return this.f15490h;
    }

    public final void j(f fVar, Throwable th) {
        try {
            fVar.a(th);
        } catch (Throwable th2) {
            t.a(getContext(), new o("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(Function1 function1, Throwable th) {
        try {
            function1.invoke(th);
        } catch (Throwable th2) {
            t.a(getContext(), new o("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public boolean l(Throwable th) {
        Object obj;
        boolean z6;
        f fVar;
        do {
            obj = this._state;
            if (!(obj instanceof NotCompleted)) {
                return false;
            }
            z6 = obj instanceof f;
        } while (!androidx.concurrent.futures.b.a(f15488k, this, obj, new i(this, th, z6)));
        if (z6) {
            fVar = (f) obj;
        } else {
            fVar = null;
        }
        if (fVar != null) {
            j(fVar, th);
        }
        o();
        p(this.f15520f);
        return true;
    }

    public final void n() {
        DisposableHandle disposableHandle = this.f15491i;
        if (disposableHandle == null) {
            return;
        }
        disposableHandle.dispose();
        this.f15491i = p0.f15506b;
    }

    public Throwable q(Job job) {
        return job.B();
    }

    public final Object r() {
        Job job;
        boolean v6 = v();
        if (F()) {
            if (this.f15491i == null) {
                u();
            }
            if (v6) {
                A();
            }
            return k5.b.c();
        }
        if (v6) {
            A();
        }
        Object s6 = s();
        if (!(s6 instanceof l)) {
            if (a0.b(this.f15520f) && (job = (Job) getContext().m(Job.f13408d)) != null && !job.R()) {
                CancellationException B = job.B();
                b(s6, B);
                throw B;
            }
            return e(s6);
        }
        throw ((l) s6).f15503a;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        C(this, p.b(obj, this), this.f15520f, null, 4, null);
    }

    public final Object s() {
        return this._state;
    }

    public String toString() {
        return y() + '(' + v.c(this.f15489g) + "){" + t() + "}@" + v.b(this);
    }

    protected String y() {
        return "CancellableContinuation";
    }

    public final void z(Throwable th) {
        if (m(th)) {
            return;
        }
        l(th);
        o();
    }
}
