package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlinx.coroutines.CancellableContinuation;
import org.jetbrains.annotations.NotNull;
import x5.c0;
import x5.q0;
import x5.v;
import x5.z;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b extends z implements CoroutineStackFrame, Continuation {

    /* renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f13413k = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_reusableCancellableContinuation");

    @NotNull
    private volatile /* synthetic */ Object _reusableCancellableContinuation;

    /* renamed from: g, reason: collision with root package name */
    public final x5.r f13414g;

    /* renamed from: h, reason: collision with root package name */
    public final Continuation f13415h;

    /* renamed from: i, reason: collision with root package name */
    public Object f13416i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f13417j;

    public b(x5.r rVar, Continuation continuation) {
        super(-1);
        n nVar;
        this.f13414g = rVar;
        this.f13415h = continuation;
        nVar = c.f13418a;
        this.f13416i = nVar;
        this.f13417j = r.b(getContext());
        this._reusableCancellableContinuation = null;
    }

    private final x5.h i() {
        Object obj = this._reusableCancellableContinuation;
        if (obj instanceof x5.h) {
            return (x5.h) obj;
        }
        return null;
    }

    @Override // x5.z
    public void b(Object obj, Throwable th) {
        if (obj instanceof x5.m) {
            ((x5.m) obj).f15505b.invoke(th);
        }
    }

    @Override // x5.z
    public Object g() {
        n nVar;
        Object obj = this.f13416i;
        nVar = c.f13418a;
        this.f13416i = nVar;
        return obj;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.f13415h;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        return this.f13415h.getContext();
    }

    public final void h() {
        do {
        } while (this._reusableCancellableContinuation == c.f13419b);
    }

    public final boolean j() {
        if (this._reusableCancellableContinuation != null) {
            return true;
        }
        return false;
    }

    public final boolean k(Throwable th) {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            n nVar = c.f13419b;
            if (s5.h.a(obj, nVar)) {
                if (androidx.concurrent.futures.b.a(f13413k, this, nVar, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (androidx.concurrent.futures.b.a(f13413k, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void l() {
        h();
        x5.h i6 = i();
        if (i6 != null) {
            i6.n();
        }
    }

    public final Throwable m(CancellableContinuation cancellableContinuation) {
        n nVar;
        do {
            Object obj = this._reusableCancellableContinuation;
            nVar = c.f13419b;
            if (obj != nVar) {
                if (obj instanceof Throwable) {
                    if (androidx.concurrent.futures.b.a(f13413k, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!androidx.concurrent.futures.b.a(f13413k, this, nVar, cancellableContinuation));
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        CoroutineContext context = this.f13415h.getContext();
        Object c7 = x5.p.c(obj, null, 1, null);
        if (this.f13414g.t0(context)) {
            this.f13416i = c7;
            this.f15520f = 0;
            this.f13414g.m0(context, this);
            return;
        }
        c0 a7 = q0.f15507a.a();
        if (a7.B0()) {
            this.f13416i = c7;
            this.f15520f = 0;
            a7.x0(this);
            return;
        }
        a7.z0(true);
        try {
            CoroutineContext context2 = getContext();
            Object c8 = r.c(context2, this.f13417j);
            try {
                this.f13415h.resumeWith(obj);
                g5.r rVar = g5.r.f11914a;
                do {
                } while (a7.D0());
            } finally {
                r.a(context2, c8);
            }
        } catch (Throwable th) {
            try {
                f(th, null);
            } finally {
                a7.v0(true);
            }
        }
    }

    public String toString() {
        return "DispatchedContinuation[" + this.f13414g + ", " + v.c(this.f13415h) + ']';
    }

    @Override // x5.z
    public Continuation c() {
        return this;
    }
}
