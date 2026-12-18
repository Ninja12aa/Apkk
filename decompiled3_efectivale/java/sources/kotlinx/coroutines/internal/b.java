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

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class b extends z implements CoroutineStackFrame, Continuation {

    /* renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f13410k = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_reusableCancellableContinuation");

    @NotNull
    private volatile /* synthetic */ Object _reusableCancellableContinuation;

    /* renamed from: g, reason: collision with root package name */
    public final x5.r f13411g;

    /* renamed from: h, reason: collision with root package name */
    public final Continuation f13412h;

    /* renamed from: i, reason: collision with root package name */
    public Object f13413i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f13414j;

    public b(x5.r rVar, Continuation continuation) {
        super(-1);
        n nVar;
        this.f13411g = rVar;
        this.f13412h = continuation;
        nVar = c.f13415a;
        this.f13413i = nVar;
        this.f13414j = r.b(getContext());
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
            ((x5.m) obj).f15491b.invoke(th);
        }
    }

    @Override // x5.z
    public Object g() {
        n nVar;
        Object obj = this.f13413i;
        nVar = c.f13415a;
        this.f13413i = nVar;
        return obj;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.f13412h;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        return this.f13412h.getContext();
    }

    public final void h() {
        do {
        } while (this._reusableCancellableContinuation == c.f13416b);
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
            n nVar = c.f13416b;
            if (s5.h.a(obj, nVar)) {
                if (androidx.concurrent.futures.b.a(f13410k, this, nVar, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (androidx.concurrent.futures.b.a(f13410k, this, obj, null)) {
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
            nVar = c.f13416b;
            if (obj != nVar) {
                if (obj instanceof Throwable) {
                    if (androidx.concurrent.futures.b.a(f13410k, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!androidx.concurrent.futures.b.a(f13410k, this, nVar, cancellableContinuation));
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        CoroutineContext context = this.f13412h.getContext();
        Object c7 = x5.p.c(obj, null, 1, null);
        if (this.f13411g.t0(context)) {
            this.f13413i = c7;
            this.f15506f = 0;
            this.f13411g.m0(context, this);
            return;
        }
        c0 a7 = q0.f15493a.a();
        if (a7.B0()) {
            this.f13413i = c7;
            this.f15506f = 0;
            a7.x0(this);
            return;
        }
        a7.z0(true);
        try {
            CoroutineContext context2 = getContext();
            Object c8 = r.c(context2, this.f13414j);
            try {
                this.f13412h.resumeWith(obj);
                g5.r rVar = g5.r.f11911a;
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
        return "DispatchedContinuation[" + this.f13411g + ", " + v.c(this.f13412h) + ']';
    }

    @Override // x5.z
    public Continuation c() {
        return this;
    }
}
