package ia;

import java.util.concurrent.CancellationException;
import n9.n;

/* loaded from: classes3.dex */
public abstract class r0 extends kotlinx.coroutines.scheduling.h {

    /* renamed from: c, reason: collision with root package name */
    public int f29430c;

    public r0(int i10) {
        this.f29430c = i10;
    }

    public abstract void a(Object obj, Throwable th);

    public abstract r9.d b();

    public Throwable c(Object obj) {
        x xVar = obj instanceof x ? (x) obj : null;
        if (xVar != null) {
            return xVar.f29452a;
        }
        return null;
    }

    public Object d(Object obj) {
        return obj;
    }

    public final void e(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            n9.b.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        aa.k.c(th);
        g0.a(b().getContext(), new k0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object f();

    @Override // java.lang.Runnable
    public final void run() {
        Object a10;
        Object a11;
        Object a12;
        kotlinx.coroutines.scheduling.i iVar = this.f30419b;
        try {
            kotlinx.coroutines.internal.d dVar = (kotlinx.coroutines.internal.d) b();
            r9.d dVar2 = dVar.f30339e;
            Object obj = dVar.f30341g;
            r9.g context = dVar2.getContext();
            Object c10 = kotlinx.coroutines.internal.a0.c(context, obj);
            if (c10 != kotlinx.coroutines.internal.a0.f30327a) {
                c0.f(dVar2, context, c10);
            }
            try {
                r9.g context2 = dVar2.getContext();
                Object f10 = f();
                Throwable c11 = c(f10);
                k1 k1Var = (c11 == null && s0.b(this.f29430c)) ? (k1) context2.c(k1.U2) : null;
                if (k1Var != null && !k1Var.isActive()) {
                    CancellationException k10 = k1Var.k();
                    a(f10, k10);
                    n.a aVar = n9.n.f31755a;
                    a11 = n9.n.a(n9.o.a(k10));
                } else if (c11 != null) {
                    n.a aVar2 = n9.n.f31755a;
                    a11 = n9.n.a(n9.o.a(c11));
                } else {
                    n.a aVar3 = n9.n.f31755a;
                    a11 = n9.n.a(d(f10));
                }
                dVar2.i(a11);
                n9.u uVar = n9.u.f31761a;
                kotlinx.coroutines.internal.a0.a(context, c10);
                try {
                    iVar.a();
                    a12 = n9.n.a(n9.u.f31761a);
                } catch (Throwable th) {
                    n.a aVar4 = n9.n.f31755a;
                    a12 = n9.n.a(n9.o.a(th));
                }
                e(null, n9.n.b(a12));
            } catch (Throwable th2) {
                kotlinx.coroutines.internal.a0.a(context, c10);
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                n.a aVar5 = n9.n.f31755a;
                iVar.a();
                a10 = n9.n.a(n9.u.f31761a);
            } catch (Throwable th4) {
                n.a aVar6 = n9.n.f31755a;
                a10 = n9.n.a(n9.o.a(th4));
            }
            e(th3, n9.n.b(a10));
        }
    }
}
