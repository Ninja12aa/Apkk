package V7;

import Q7.A;
import Q7.AbstractC0243w;
import Q7.C0;
import Q7.C0242v;
import Q7.E;
import Q7.L;
import Q7.X;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import x7.C1498g;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class h extends L implements B7.d, InterfaceC1572f {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7125u = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* renamed from: d, reason: collision with root package name */
    public final A f7126d;

    /* renamed from: e, reason: collision with root package name */
    public final B7.c f7127e;

    /* renamed from: f, reason: collision with root package name */
    public Object f7128f;

    /* renamed from: t, reason: collision with root package name */
    public final Object f7129t;

    public h(A a2, B7.c cVar) {
        super(-1);
        this.f7126d = a2;
        this.f7127e = cVar;
        this.f7128f = a.f7114c;
        this.f7129t = a.k(cVar.getContext());
    }

    @Override // Q7.L
    public final void b(Object obj, CancellationException cancellationException) {
        if (obj instanceof AbstractC0243w) {
            ((AbstractC0243w) obj).getClass();
            throw null;
        }
    }

    @Override // B7.d
    public final B7.d getCallerFrame() {
        B7.c cVar = this.f7127e;
        if (cVar != null) {
            return cVar;
        }
        return null;
    }

    @Override // z7.InterfaceC1572f
    public final z7.k getContext() {
        return this.f7127e.getContext();
    }

    @Override // Q7.L
    public final Object i() {
        Object obj = this.f7128f;
        this.f7128f = a.f7114c;
        return obj;
    }

    @Override // z7.InterfaceC1572f
    public final void resumeWith(Object obj) {
        B7.c cVar = this.f7127e;
        z7.k context = cVar.getContext();
        Throwable a2 = C1498g.a(obj);
        Object c0242v = a2 == null ? obj : new C0242v(a2, false);
        A a4 = this.f7126d;
        if (a4.d()) {
            this.f7128f = c0242v;
            this.f5528c = 0;
            a4.c(context, this);
            return;
        }
        X a6 = C0.a();
        if (a6.f5545c >= 4294967296L) {
            this.f7128f = c0242v;
            this.f5528c = 0;
            y7.e eVar = a6.f5547e;
            if (eVar == null) {
                eVar = new y7.e();
                a6.f5547e = eVar;
            }
            eVar.addLast(this);
            return;
        }
        a6.g(true);
        try {
            z7.k context2 = cVar.getContext();
            Object l = a.l(context2, this.f7129t);
            try {
                cVar.resumeWith(obj);
                while (a6.i()) {
                }
            } finally {
                a.f(context2, l);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f7126d + ", " + E.u(this.f7127e) + ']';
    }

    @Override // Q7.L
    public final InterfaceC1572f d() {
        return this;
    }
}
