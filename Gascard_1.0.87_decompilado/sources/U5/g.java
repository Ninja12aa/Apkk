package U5;

import P5.AbstractC0603x;
import P5.B;
import P5.C0594n;
import P5.D;
import P5.K;
import P5.k0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s5.AbstractC1680h;
import t5.C1727f;
import x5.AbstractC1903c;
import x5.InterfaceC1904d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g extends D implements InterfaceC1904d, v5.e {

    /* renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4503a0 = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_reusableCancellableContinuation$volatile");

    /* renamed from: Q, reason: collision with root package name */
    public final P5.r f4504Q;

    /* renamed from: X, reason: collision with root package name */
    public final AbstractC1903c f4505X;

    /* renamed from: Y, reason: collision with root package name */
    public Object f4506Y;

    /* renamed from: Z, reason: collision with root package name */
    public final Object f4507Z;
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    public g(P5.r rVar, AbstractC1903c abstractC1903c) {
        super(-1);
        this.f4504Q = rVar;
        this.f4505X = abstractC1903c;
        this.f4506Y = b.f4492b;
        this.f4507Z = b.l(abstractC1903c.getContext());
    }

    @Override // x5.InterfaceC1904d
    public final InterfaceC1904d d() {
        return this.f4505X;
    }

    @Override // v5.e
    public final v5.j getContext() {
        return this.f4505X.getContext();
    }

    @Override // P5.D
    public final Object j() {
        Object obj = this.f4506Y;
        this.f4506Y = b.f4492b;
        return obj;
    }

    @Override // v5.e
    public final void resumeWith(Object obj) {
        Object c0594n;
        v5.j context;
        Object m6;
        Throwable a6 = AbstractC1680h.a(obj);
        if (a6 == null) {
            c0594n = obj;
        } else {
            c0594n = new C0594n(a6, false);
        }
        P5.r rVar = this.f4504Q;
        AbstractC1903c abstractC1903c = this.f4505X;
        v5.j context2 = abstractC1903c.getContext();
        try {
            if (rVar.P(context2)) {
                this.f4506Y = c0594n;
                this.f3750M = 0;
                b.i(rVar, abstractC1903c.getContext(), this);
                return;
            }
            K a7 = k0.a();
            if (a7.f3758M >= 4294967296L) {
                this.f4506Y = c0594n;
                this.f3750M = 0;
                C1727f c1727f = a7.f3760X;
                if (c1727f == null) {
                    c1727f = new C1727f();
                    a7.f3760X = c1727f;
                }
                c1727f.addLast(this);
                return;
            }
            a7.T(true);
            try {
                context = abstractC1903c.getContext();
                m6 = b.m(context, this.f4507Z);
            } catch (Throwable th) {
                try {
                    h(th);
                } finally {
                    a7.R(true);
                }
            }
            try {
                abstractC1903c.resumeWith(obj);
                do {
                } while (a7.V());
            } finally {
                b.g(context, m6);
            }
        } catch (Throwable th2) {
            throw new B(th2, rVar, context2);
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f4504Q + ", " + AbstractC0603x.l(this.f4505X) + ']';
    }

    @Override // P5.D
    public final v5.e c() {
        return this;
    }
}
