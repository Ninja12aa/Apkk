package kotlinx.coroutines.internal;

import ia.b2;
import ia.l0;
import ia.r0;
import ia.x0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes3.dex */
public final class d extends r0 implements t9.e, r9.d {

    /* renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f30337h = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_reusableCancellableContinuation");
    private volatile /* synthetic */ Object _reusableCancellableContinuation;

    /* renamed from: d, reason: collision with root package name */
    public final ia.d0 f30338d;

    /* renamed from: e, reason: collision with root package name */
    public final r9.d f30339e;

    /* renamed from: f, reason: collision with root package name */
    public Object f30340f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f30341g;

    public d(ia.d0 d0Var, r9.d dVar) {
        super(-1);
        w wVar;
        this.f30338d = d0Var;
        this.f30339e = dVar;
        wVar = e.f30346a;
        this.f30340f = wVar;
        this.f30341g = a0.b(getContext());
        this._reusableCancellableContinuation = null;
    }

    private final ia.m j() {
        Object obj = this._reusableCancellableContinuation;
        if (obj instanceof ia.m) {
            return (ia.m) obj;
        }
        return null;
    }

    @Override // ia.r0
    public void a(Object obj, Throwable th) {
        if (obj instanceof ia.y) {
            ((ia.y) obj).f29457b.j(th);
        }
    }

    @Override // ia.r0
    public r9.d b() {
        return this;
    }

    @Override // ia.r0
    public Object f() {
        w wVar;
        Object obj = this.f30340f;
        wVar = e.f30346a;
        this.f30340f = wVar;
        return obj;
    }

    @Override // t9.e
    public t9.e g() {
        r9.d dVar = this.f30339e;
        if (dVar instanceof t9.e) {
            return (t9.e) dVar;
        }
        return null;
    }

    @Override // r9.d
    public r9.g getContext() {
        return this.f30339e.getContext();
    }

    public final void h() {
        while (this._reusableCancellableContinuation == e.f30347b) {
        }
    }

    @Override // r9.d
    public void i(Object obj) {
        r9.g context = this.f30339e.getContext();
        Object d10 = ia.b0.d(obj, null, 1, null);
        if (this.f30338d.i(context)) {
            this.f30340f = d10;
            this.f29430c = 0;
            this.f30338d.g(context, this);
            return;
        }
        x0 b10 = b2.f29373a.b();
        if (b10.d0()) {
            this.f30340f = d10;
            this.f29430c = 0;
            b10.J(this);
            return;
        }
        b10.a0(true);
        try {
            r9.g context2 = getContext();
            Object c10 = a0.c(context2, this.f30341g);
            try {
                this.f30339e.i(obj);
                n9.u uVar = n9.u.f31761a;
                while (b10.u0()) {
                }
            } finally {
                a0.a(context2, c10);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final boolean k() {
        return this._reusableCancellableContinuation != null;
    }

    public final boolean l(Throwable th) {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            w wVar = e.f30347b;
            if (aa.k.a(obj, wVar)) {
                if (androidx.work.impl.utils.futures.b.a(f30337h, this, wVar, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (androidx.work.impl.utils.futures.b.a(f30337h, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void n() {
        h();
        ia.m j10 = j();
        if (j10 != null) {
            j10.p();
        }
    }

    public final Throwable o(ia.l lVar) {
        w wVar;
        do {
            Object obj = this._reusableCancellableContinuation;
            wVar = e.f30347b;
            if (obj != wVar) {
                if (obj instanceof Throwable) {
                    if (androidx.work.impl.utils.futures.b.a(f30337h, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!androidx.work.impl.utils.futures.b.a(f30337h, this, wVar, lVar));
        return null;
    }

    public String toString() {
        return "DispatchedContinuation[" + this.f30338d + ", " + l0.c(this.f30339e) + ']';
    }
}
