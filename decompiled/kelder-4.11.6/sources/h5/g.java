package h5;

import c5.AbstractC0767v;
import c5.C;
import c5.C0762p;
import c5.L;
import c5.k0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class g extends C implements K4.d, I4.f {

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f9923Z = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_reusableCancellableContinuation$volatile");

    /* renamed from: V, reason: collision with root package name */
    public final c5.r f9924V;

    /* renamed from: W, reason: collision with root package name */
    public final K4.c f9925W;

    /* renamed from: X, reason: collision with root package name */
    public Object f9926X;

    /* renamed from: Y, reason: collision with root package name */
    public final Object f9927Y;
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    public g(c5.r rVar, K4.c cVar) {
        super(-1);
        this.f9924V = rVar;
        this.f9925W = cVar;
        this.f9926X = b.f9912b;
        this.f9927Y = b.m(cVar.getContext());
    }

    @Override // K4.d
    public final K4.d getCallerFrame() {
        return this.f9925W;
    }

    @Override // I4.f
    public final I4.k getContext() {
        return this.f9925W.getContext();
    }

    @Override // c5.C
    public final Object i() {
        Object obj = this.f9926X;
        this.f9926X = b.f9912b;
        return obj;
    }

    @Override // I4.f
    public final void resumeWith(Object obj) {
        Throwable a3 = F4.j.a(obj);
        Object c0762p = a3 == null ? obj : new C0762p(a3, false);
        K4.c cVar = this.f9925W;
        I4.k context = cVar.getContext();
        c5.r rVar = this.f9924V;
        if (b.j(rVar, context)) {
            this.f9926X = c0762p;
            this.f6561U = 0;
            b.i(rVar, cVar.getContext(), this);
            return;
        }
        L a6 = k0.a();
        if (a6.f6574U >= 4294967296L) {
            this.f9926X = c0762p;
            this.f6561U = 0;
            G4.i iVar = a6.f6576W;
            if (iVar == null) {
                iVar = new G4.i();
                a6.f6576W = iVar;
            }
            iVar.addLast(this);
            return;
        }
        a6.B(true);
        try {
            I4.k context2 = cVar.getContext();
            Object n4 = b.n(context2, this.f9927Y);
            try {
                cVar.resumeWith(obj);
                while (a6.D()) {
                }
            } finally {
                b.g(context2, n4);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f9924V + ", " + AbstractC0767v.p(this.f9925W) + ']';
    }

    @Override // c5.C
    public final I4.f d() {
        return this;
    }
}
