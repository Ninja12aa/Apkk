package Q7;

import java.util.concurrent.CancellationException;
import x7.C1498g;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public abstract class L extends X7.i {

    /* renamed from: c, reason: collision with root package name */
    public int f5528c;

    public L(int i9) {
        super(0L, X7.k.f7635g);
        this.f5528c = i9;
    }

    public abstract void b(Object obj, CancellationException cancellationException);

    public abstract InterfaceC1572f d();

    public Throwable f(Object obj) {
        C0242v c0242v = obj instanceof C0242v ? (C0242v) obj : null;
        if (c0242v != null) {
            return c0242v.f5616a;
        }
        return null;
    }

    public final void h(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            android.support.v4.media.session.b.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        kotlin.jvm.internal.k.c(th);
        E.l(new H7.a("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th), d().getContext());
    }

    public abstract Object i();

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        r7 = (Q7.InterfaceC0226g0) r7.get(Q7.B.f5504b);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Object obj = C1502k.f17666a;
        J2.D d4 = this.f7627b;
        try {
            InterfaceC1572f d7 = d();
            kotlin.jvm.internal.k.d(d7, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            V7.h hVar = (V7.h) d7;
            B7.c cVar = hVar.f7127e;
            Object obj2 = hVar.f7129t;
            z7.k context = cVar.getContext();
            Object l = V7.a.l(context, obj2);
            G0 w9 = l != V7.a.f7117f ? E.w(cVar, context, l) : null;
            try {
                z7.k context2 = cVar.getContext();
                Object i9 = i();
                Throwable f9 = f(i9);
                if (f9 == null) {
                    int i10 = this.f5528c;
                    boolean z8 = true;
                    if (i10 != 1 && i10 != 2) {
                        z8 = false;
                    }
                }
                InterfaceC0226g0 interfaceC0226g0 = null;
                if (interfaceC0226g0 != null && !interfaceC0226g0.isActive()) {
                    CancellationException cancellationException = interfaceC0226g0.getCancellationException();
                    b(i9, cancellationException);
                    cVar.resumeWith(p8.a.e(cancellationException));
                } else if (f9 != null) {
                    cVar.resumeWith(p8.a.e(f9));
                } else {
                    cVar.resumeWith(g(i9));
                }
                if (w9 == null || w9.R()) {
                    V7.a.f(context, l);
                }
                try {
                    d4.getClass();
                } catch (Throwable th) {
                    obj = p8.a.e(th);
                }
                h(null, C1498g.a(obj));
            } catch (Throwable th2) {
                if (w9 == null || w9.R()) {
                    V7.a.f(context, l);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                d4.getClass();
            } catch (Throwable th4) {
                obj = p8.a.e(th4);
            }
            h(th3, C1498g.a(obj));
        }
    }

    public Object g(Object obj) {
        return obj;
    }
}
